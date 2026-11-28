.class public Lcom/auraudio/music/tools/AudioOptionTool;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;,
        Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;,
        Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;,
        Lcom/auraudio/music/tools/AudioOptionTool$ShowSoftInputRunnable;,
        Lcom/auraudio/music/tools/AudioOptionTool$OnResult;,
        Lcom/auraudio/music/tools/AudioOptionTool$AudioOptionCallback;
    }
.end annotation


# static fields
.field public static final ADD_TO_PLAYLIST_FINISH:Ljava/lang/String; = "ADD_TO_PLAYLIST_FINISH"

.field public static final REQUESTEDORIENTATION:Ljava/lang/String; = "RequestedOrientation"

.field private static final TAG:Ljava/lang/String; = "AudioOptionTool"

.field private static _charsets:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private static audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field private static currentMediaListCount:I

.field private static isAddPromptShowing:Z

.field private static isBatchProcessing:Z

.field private static lastUpdateSortDialogTime:J

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static mAddAdapter:Landroid/widget/Adapter;

.field private static mAddDialog:LP6/A;

.field private static mAddToDbDialog:LP6/A;

.field private static volatile mAudioOptionTool:Lcom/auraudio/music/tools/AudioOptionTool;

.field private static mDialogActivityRef:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Activity;",
            ">;"
        }
    .end annotation
.end field

.field private static mFormatV:Landroid/widget/TextView;

.field private static mHandler:Landroid/os/Handler;

.field protected static mLoaddingDialog:Landroid/app/Dialog;

.field private static mMap_ItemModel:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;"
        }
    .end annotation
.end field

.field private static mOnSampleRateUpdateListener:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

.field private static mOpenItemModelCache:Z

.field private static mPath:Ljava/lang/String;

.field private static mSaFramat:I

.field private static mSamplerate_name:Landroid/widget/TextView;

.field private static mSamplerate_values:Landroid/widget/TextView;

.field private static mSongInfoDialog:LP6/A;

.field private static mSortDialog:LP6/v1;

.field private static mTrueMmq:Z

.field private static final pendingAddQueue:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final pendingSortList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation
.end field

.field private static final randomIndexList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private static final showSoftInputRunnable:Lcom/auraudio/music/tools/AudioOptionTool$ShowSoftInputRunnable;

.field private static sortHandler:Landroid/os/Handler;

.field private static final sortRunnable:Ljava/lang/Runnable;

.field private static sortThread:Landroid/os/HandlerThread;

.field private static volatile suspendTriggerSort:Z

.field private static final updateUIMessageRunnable:Ljava/lang/Runnable;


# instance fields
.field private mCabllbacks:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/AudioOptionTool$AudioOptionCallback;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, Lcom/auraudio/music/tools/AudioOptionTool;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    new-instance v0, Lcom/auraudio/music/tools/AudioOptionTool$1;

    .line 10
    .line 11
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, Lcom/auraudio/music/tools/AudioOptionTool$1;-><init>(Landroid/os/Looper;)V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mHandler:Landroid/os/Handler;

    .line 19
    .line 20
    new-instance v0, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    sput-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->pendingAddQueue:Ljava/util/List;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    sput-boolean v0, Lcom/auraudio/music/tools/AudioOptionTool;->isAddPromptShowing:Z

    .line 29
    .line 30
    sput-boolean v0, Lcom/auraudio/music/tools/AudioOptionTool;->isBatchProcessing:Z

    .line 31
    .line 32
    sput-boolean v0, Lcom/auraudio/music/tools/AudioOptionTool;->suspendTriggerSort:Z

    .line 33
    .line 34
    new-instance v1, Lcom/auraudio/music/tools/AudioOptionTool$ShowSoftInputRunnable;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-direct {v1, v2}, Lcom/auraudio/music/tools/AudioOptionTool$ShowSoftInputRunnable;-><init>(Lcom/auraudio/music/tools/AudioOptionTool$1;)V

    .line 38
    .line 39
    .line 40
    sput-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->showSoftInputRunnable:Lcom/auraudio/music/tools/AudioOptionTool$ShowSoftInputRunnable;

    .line 41
    .line 42
    new-instance v1, Ljava/util/HashMap;

    .line 43
    .line 44
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 45
    .line 46
    .line 47
    sput-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->mMap_ItemModel:Ljava/util/Map;

    .line 48
    .line 49
    sput-boolean v0, Lcom/auraudio/music/tools/AudioOptionTool;->mOpenItemModelCache:Z

    .line 50
    .line 51
    sput v0, Lcom/auraudio/music/tools/AudioOptionTool;->currentMediaListCount:I

    .line 52
    .line 53
    new-instance v0, Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 56
    .line 57
    .line 58
    sput-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->randomIndexList:Ljava/util/List;

    .line 59
    .line 60
    new-instance v0, Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-static {v0}, Ljava/util/Collections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sput-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->pendingSortList:Ljava/util/List;

    .line 70
    .line 71
    new-instance v0, Lcom/auraudio/music/tools/AudioOptionTool$30;

    .line 72
    .line 73
    invoke-direct {v0}, Lcom/auraudio/music/tools/AudioOptionTool$30;-><init>()V

    .line 74
    .line 75
    .line 76
    sput-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->sortRunnable:Ljava/lang/Runnable;

    .line 77
    .line 78
    const-wide/16 v0, 0x0

    .line 79
    .line 80
    sput-wide v0, Lcom/auraudio/music/tools/AudioOptionTool;->lastUpdateSortDialogTime:J

    .line 81
    .line 82
    new-instance v0, Lcom/auraudio/music/tools/I;

    .line 83
    .line 84
    invoke-direct {v0}, Lcom/auraudio/music/tools/I;-><init>()V

    .line 85
    .line 86
    .line 87
    sput-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->updateUIMessageRunnable:Ljava/lang/Runnable;

    .line 88
    .line 89
    return-void
.end method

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
    iput-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool;->mCabllbacks:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic A(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$downloadSong$8(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static synthetic a()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$addSongListToDBInBackground$16()V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/AudioOptionTool;Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/tools/AudioOptionTool;->addSongToList(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/tools/AudioOptionTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/auraudio/music/tools/AudioOptionTool;->addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->cancelDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200()LP6/A;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1300(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/tools/AudioOptionTool;->showAudioInfo(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;LP6/A;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/AudioOptionTool;->showAudioInfoForSonyAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;LP6/A;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Landroid/content/Context;LP6/A;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/tools/AudioOptionTool;->showAudioInfoForTidalAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Landroid/content/Context;LP6/A;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1600(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Landroid/content/Context;LP6/A;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/auraudio/music/tools/AudioOptionTool;->showAudioInfoForMediaInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Landroid/content/Context;LP6/A;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1700(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;LP6/A;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/auraudio/music/tools/AudioOptionTool;->showAudioInfoForSonyLocalAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;LP6/A;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1800(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/tools/AudioOptionTool;->showAudioInfoForTidal(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/hiby/music/sdk/MediaInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1900(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/tools/AudioOptionTool;->showAudioInfoForQobuz(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/hiby/music/sdk/MediaInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/tools/AudioOptionTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/auraudio/music/tools/AudioOptionTool;->addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2000()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$2100(Landroid/content/Context;LP6/A;Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/auraudio/music/tools/AudioOptionTool;->showAudioInfoForMediaInfo(Landroid/content/Context;LP6/A;Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2200()I
    .locals 1

    .line 1
    sget v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSaFramat:I

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$2300(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->updataFormateValueAndSampleName(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2400()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$2500(F)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->updataSmplerateValuesShow(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2600(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->updataSmplerateValuesShow(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2700()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mOnSampleRateUpdateListener:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$2800()Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->pendingSortList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$2900()Ljava/lang/Runnable;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->updateUIMessageRunnable:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$300()Landroid/os/Handler;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$3000(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->checkIsDownloadActivity(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600()LP6/A;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mAddDialog:LP6/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$602(LP6/A;)LP6/A;
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mAddDialog:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->getPlaylistNameList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$800(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/auraudio/music/tools/AudioOptionTool;->updataPlaylistDialog(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->getPlaylistList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static addSongListToDB(Ljava/lang/String;)V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    new-instance v2, Ljava/io/File;

    .line 4
    .line 5
    invoke-direct {v2, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {v2}, Lcom/auraudio/music/tools/AudioOptionTool;->isExistsMetaed(Ljava/io/File;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    new-instance p0, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const-string v4, ".iso"

    .line 36
    .line 37
    invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_3

    .line 42
    .line 43
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-interface {v3, v4}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    if-eqz v3, :cond_a

    .line 56
    .line 57
    :goto_0
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-ge v0, v4, :cond_a

    .line 62
    .line 63
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    if-eqz v4, :cond_2

    .line 68
    .line 69
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    check-cast v4, Lcom/hiby/music/sdk/MediaInfo;

    .line 74
    .line 75
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-interface {p0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    :cond_2
    add-int/2addr v0, v1

    .line 83
    goto :goto_0

    .line 84
    :cond_3
    const-string v4, ".cue"

    .line 85
    .line 86
    invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-eqz v3, :cond_5

    .line 91
    .line 92
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getCueAudioFileMediaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    if-nez v0, :cond_4

    .line 105
    .line 106
    const-string p0, "cue has no audio file yet"

    .line 107
    .line 108
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-static {}, La5/e;->h()La5/e;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-virtual {p0}, La5/e;->f()V

    .line 116
    .line 117
    .line 118
    new-instance p0, Lcom/auraudio/music/database/entity/local/CueFile;

    .line 119
    .line 120
    invoke-direct {p0}, Lcom/auraudio/music/database/entity/local/CueFile;-><init>()V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    iput-object v0, p0, Lcom/auraudio/music/database/entity/local/CueFile;->path:Ljava/lang/String;

    .line 128
    .line 129
    invoke-static {}, La5/e;->h()La5/e;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v0, p0}, La5/e;->i(Lcom/auraudio/music/database/entity/local/CueFile;)J

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getCueAudioList(Ljava/lang/String;)Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    if-eqz v0, :cond_a

    .line 150
    .line 151
    invoke-interface {p0, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 152
    .line 153
    .line 154
    goto/16 :goto_3

    .line 155
    .line 156
    :cond_5
    invoke-static {}, La5/e;->h()La5/e;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    const/16 v4, 0x3e8

    .line 161
    .line 162
    invoke-virtual {v3, v0, v4}, La5/e;->l(II)Ljava/util/List;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    const/4 v4, 0x0

    .line 171
    :cond_6
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    if-eqz v5, :cond_8

    .line 176
    .line 177
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v5

    .line 181
    check-cast v5, Lcom/auraudio/music/database/entity/local/CueFile;

    .line 182
    .line 183
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    iget-object v7, v5, Lcom/auraudio/music/database/entity/local/CueFile;->path:Ljava/lang/String;

    .line 188
    .line 189
    invoke-interface {v6, v7}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getCueAudioFileMediaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 190
    .line 191
    .line 192
    move-result-object v6

    .line 193
    if-eqz v6, :cond_6

    .line 194
    .line 195
    invoke-static {}, La5/e;->h()La5/e;

    .line 196
    .line 197
    .line 198
    move-result-object v7

    .line 199
    iget-wide v8, v5, Lcom/auraudio/music/database/entity/BaseModel;->id:J

    .line 200
    .line 201
    invoke-virtual {v7, v8, v9}, La5/e;->g(J)J

    .line 202
    .line 203
    .line 204
    iget-object v6, v6, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 205
    .line 206
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v7

    .line 210
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v6

    .line 214
    if-eqz v6, :cond_7

    .line 215
    .line 216
    const/4 v4, 0x1

    .line 217
    :cond_7
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 218
    .line 219
    .line 220
    move-result-object v6

    .line 221
    iget-object v5, v5, Lcom/auraudio/music/database/entity/local/CueFile;->path:Ljava/lang/String;

    .line 222
    .line 223
    invoke-interface {v6, v5}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getCueAudioList(Ljava/lang/String;)Ljava/util/List;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    if-eqz v5, :cond_6

    .line 228
    .line 229
    invoke-interface {p0, v5}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 230
    .line 231
    .line 232
    goto :goto_1

    .line 233
    :cond_8
    if-nez v4, :cond_a

    .line 234
    .line 235
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v4

    .line 243
    invoke-virtual {v3, v4}, Lcom/hiby/music/sdk/SmartAv;->native_getEmbeddedCue(Ljava/lang/String;)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v3

    .line 247
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 248
    .line 249
    .line 250
    move-result v4

    .line 251
    if-nez v4, :cond_9

    .line 252
    .line 253
    :try_start_0
    invoke-static {v3}, Lvd/b;->p(Ljava/lang/String;)Lvd/c;

    .line 254
    .line 255
    .line 256
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 257
    goto :goto_2

    .line 258
    :catch_0
    move-exception v0

    .line 259
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 260
    .line 261
    .line 262
    const/4 v0, 0x0

    .line 263
    :goto_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 264
    .line 265
    .line 266
    move-result-object v3

    .line 267
    invoke-interface {v3, v0, v2, v1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getCueAudioList(Lvd/c;Ljava/io/File;Z)Ljava/util/List;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    if-eqz v0, :cond_a

    .line 272
    .line 273
    invoke-interface {p0, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 274
    .line 275
    .line 276
    goto :goto_3

    .line 277
    :cond_9
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 278
    .line 279
    .line 280
    move-result-object v3

    .line 281
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v4

    .line 285
    invoke-interface {v3, v4}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfoSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    if-eqz v3, :cond_a

    .line 290
    .line 291
    new-instance v4, Lcom/activeandroid/query/Delete;

    .line 292
    .line 293
    invoke-direct {v4}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 294
    .line 295
    .line 296
    const-class v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 297
    .line 298
    invoke-virtual {v4, v5}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 299
    .line 300
    .line 301
    move-result-object v4

    .line 302
    const-string v5, "Path=?"

    .line 303
    .line 304
    iget-object v6, v3, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 305
    .line 306
    new-array v1, v1, [Ljava/lang/Object;

    .line 307
    .line 308
    aput-object v6, v1, v0

    .line 309
    .line 310
    invoke-virtual {v4, v5, v1}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 315
    .line 316
    .line 317
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    invoke-virtual {v2}, Ljava/io/File;->lastModified()J

    .line 322
    .line 323
    .line 324
    move-result-wide v3

    .line 325
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastmodified:J

    .line 326
    .line 327
    invoke-virtual {v2}, Ljava/io/File;->lastModified()J

    .line 328
    .line 329
    .line 330
    move-result-wide v3

    .line 331
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->createTime:J

    .line 332
    .line 333
    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    :cond_a
    :goto_3
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 337
    .line 338
    .line 339
    move-result v0

    .line 340
    if-nez v0, :cond_b

    .line 341
    .line 342
    invoke-static {v2}, Lcom/auraudio/music/tools/AudioOptionTool;->saveFilePathToMetaed(Ljava/io/File;)V

    .line 343
    .line 344
    .line 345
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist;->addNewRecentAddFile(Ljava/util/List;)V

    .line 346
    .line 347
    .line 348
    :cond_b
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 349
    .line 350
    .line 351
    move-result v0

    .line 352
    if-nez v0, :cond_c

    .line 353
    .line 354
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->pendingSortList:Ljava/util/List;

    .line 355
    .line 356
    monitor-enter v0

    .line 357
    :try_start_1
    invoke-interface {v0, p0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 358
    .line 359
    .line 360
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 361
    sget-boolean p0, Lcom/auraudio/music/tools/AudioOptionTool;->suspendTriggerSort:Z

    .line 362
    .line 363
    if-nez p0, :cond_c

    .line 364
    .line 365
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->triggerSort()V

    .line 366
    .line 367
    .line 368
    goto :goto_4

    .line 369
    :catchall_0
    move-exception p0

    .line 370
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 371
    throw p0

    .line 372
    :cond_c
    :goto_4
    return-void
.end method

.method public static addSongListToDBInBackground(Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->pendingAddQueue:Ljava/util/List;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-interface {v0, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    new-instance p0, Lcom/auraudio/music/tools/z;

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/tools/z;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p0
.end method

.method private addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;",
            ")V"
        }
    .end annotation

    .line 16
    new-instance v7, Lcom/auraudio/music/tools/AudioOptionTool$8;

    move-object v0, v7

    move-object v1, p0

    move-object v2, p4

    move-object v3, p2

    move-object v4, p3

    move-object v5, p1

    move-object v6, p5

    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/tools/AudioOptionTool$8;-><init>(Lcom/auraudio/music/tools/AudioOptionTool;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V

    invoke-static {p2, p4, v7}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioMapInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;)V

    return-void
.end method

.method private addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/event/ComeFrom;",
            ")V"
        }
    .end annotation

    .line 15
    new-instance v8, Lcom/auraudio/music/tools/AudioOptionTool$7;

    move-object v0, v8

    move-object v1, p0

    move-object v2, p4

    move-object v3, p2

    move-object v4, p3

    move-object v5, p5

    move-object v6, p6

    move-object v7, p1

    invoke-direct/range {v0 .. v7}, Lcom/auraudio/music/tools/AudioOptionTool$7;-><init>(Lcom/auraudio/music/tools/AudioOptionTool;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Landroid/content/Context;)V

    invoke-static {p2, p4, v8}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioMapInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;)V

    return-void
.end method

.method private addSongToList(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 3

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/tools/AudioOptionTool$4;

    new-instance v2, Ljava/lang/ref/WeakReference;

    check-cast p1, Landroid/app/Activity;

    invoke-direct {v2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/tools/AudioOptionTool$4;-><init>(Lcom/auraudio/music/tools/AudioOptionTool;Ljava/lang/ref/WeakReference;)V

    invoke-interface {v0, p2, p3, p4, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->addToPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    return-void
.end method

.method public static synthetic b(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$downloadSong$9(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    return-void
.end method

.method public static synthetic c(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$showAddConfirmDialogIfNeeded$19(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static calculateAudioFilePosition(Lcom/auraudio/music/smartplayer/medialist/MediaList;)I
    .locals 5

    .line 1
    const/4 v0, -0x1

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->isRandomMode()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    if-ge v3, v4, :cond_7

    .line 16
    .line 17
    invoke-static {p0, v3}, Lcom/auraudio/music/tools/AudioOptionTool;->checkIsVisibleAudioFile(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-eqz v4, :cond_6

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    add-int/lit8 v0, v0, -0x1

    .line 28
    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    goto/16 :goto_4

    .line 33
    .line 34
    :cond_1
    if-nez v1, :cond_2

    .line 35
    .line 36
    return v3

    .line 37
    :cond_2
    :try_start_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    sget v4, Lcom/auraudio/music/tools/AudioOptionTool;->currentMediaListCount:I

    .line 42
    .line 43
    if-ne v4, v1, :cond_3

    .line 44
    .line 45
    sget-object v4, Lcom/auraudio/music/tools/AudioOptionTool;->randomIndexList:Ljava/util/List;

    .line 46
    .line 47
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_4

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :catchall_0
    move-exception v1

    .line 55
    goto :goto_2

    .line 56
    :cond_3
    :goto_1
    sput v1, Lcom/auraudio/music/tools/AudioOptionTool;->currentMediaListCount:I

    .line 57
    .line 58
    sget-object v4, Lcom/auraudio/music/tools/AudioOptionTool;->randomIndexList:Ljava/util/List;

    .line 59
    .line 60
    invoke-interface {v4}, Ljava/util/List;->clear()V

    .line 61
    .line 62
    .line 63
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->generateRandomIndexList(I)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-interface {v4, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 68
    .line 69
    .line 70
    :cond_4
    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->randomIndexList:Ljava/util/List;

    .line 71
    .line 72
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    check-cast v4, Ljava/lang/Integer;

    .line 77
    .line 78
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    invoke-interface {v1, v2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    invoke-static {p0, v4}, Lcom/auraudio/music/tools/AudioOptionTool;->checkIsVisibleAudioFile(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Z

    .line 86
    .line 87
    .line 88
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    if-eqz p0, :cond_5

    .line 90
    .line 91
    move v3, v4

    .line 92
    :cond_5
    move v0, v3

    .line 93
    goto :goto_3

    .line 94
    :goto_2
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    new-instance v1, Ljava/util/Random;

    .line 98
    .line 99
    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1, v0}, Ljava/util/Random;->nextInt(I)I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    sub-int/2addr v0, v3

    .line 107
    add-int/lit8 v0, v0, 0x1

    .line 108
    .line 109
    rem-int/2addr v1, v0

    .line 110
    add-int/2addr v1, v3

    .line 111
    invoke-static {p0, v1}, Lcom/auraudio/music/tools/AudioOptionTool;->checkIsVisibleAudioFile(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Z

    .line 112
    .line 113
    .line 114
    move-result p0

    .line 115
    if-eqz p0, :cond_5

    .line 116
    .line 117
    move v0, v1

    .line 118
    :goto_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 121
    .line 122
    .line 123
    const-string v1, "###random playPosition:"

    .line 124
    .line 125
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    invoke-static {p0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    goto :goto_4

    .line 139
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 140
    .line 141
    goto/16 :goto_0

    .line 142
    .line 143
    :cond_7
    :goto_4
    return v0
.end method

.method private static calculateAudioInfoPosition(Lcom/auraudio/music/smartplayer/medialist/MediaList;)I
    .locals 3

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-gtz v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x1

    .line 16
    if-ne v0, v2, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->isRandomMode()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    return v1

    .line 26
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    add-int/lit8 v0, p0, -0x1

    .line 31
    .line 32
    new-instance v1, Ljava/util/Random;

    .line 33
    .line 34
    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v0}, Ljava/util/Random;->nextInt(I)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    rem-int v1, v0, p0

    .line 42
    .line 43
    :goto_0
    return v1

    .line 44
    :cond_3
    :goto_1
    const/4 p0, -0x1

    .line 45
    return p0
.end method

.method private static cancelDialog()V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Message;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput v1, v0, Landroid/os/Message;->arg1:I

    .line 8
    .line 9
    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->mHandler:Landroid/os/Handler;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private static checkCueFile(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method private static checkIsDownloadActivity(Landroid/content/Context;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "ADD_TO_PLAYLIST_FINISH"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private static checkIsVisibleAudioFile(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Z
    .locals 6

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->checkIsAudioFile(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    instance-of p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 15
    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    return v0

    .line 19
    :cond_1
    check-cast p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    return v0

    .line 32
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {v2}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/tools/HiddenFoldersStorage;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getAllPaths()Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    :cond_3
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_7

    .line 53
    .line 54
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    check-cast v3, Ljava/lang/String;

    .line 59
    .line 60
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-eqz v4, :cond_4

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_4
    sget-object v4, Ljava/io/File;->separator:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    xor-int/2addr v5, v0

    .line 74
    if-eqz v5, :cond_5

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-eqz v3, :cond_3

    .line 85
    .line 86
    return v1

    .line 87
    :catchall_0
    move-exception p0

    .line 88
    goto :goto_1

    .line 89
    :cond_5
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    if-nez v5, :cond_6

    .line 94
    .line 95
    new-instance v5, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    invoke-virtual {p1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 111
    .line 112
    .line 113
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 114
    if-eqz v3, :cond_3

    .line 115
    .line 116
    :cond_6
    return v1

    .line 117
    :goto_1
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 118
    .line 119
    .line 120
    :cond_7
    return v0
.end method

.method public static checkResult(Landroid/content/Context;ILcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "StringFormatInvalid",
            "StringFormatMatches"
        }
    .end annotation

    .line 1
    const/4 p2, -0x2

    .line 2
    if-ne p1, p2, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    const v0, 0x7f130479

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p2, p0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p2, -0x1

    .line 20
    if-ne p1, p2, :cond_1

    .line 21
    .line 22
    new-instance p2, Ljava/lang/Exception;

    .line 23
    .line 24
    invoke-direct {p2}, Ljava/lang/Exception;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    const v0, 0x7f1302af

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p2, p0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    if-nez p1, :cond_2

    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    const v0, 0x7f13062d

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-static {p2, p0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const/4 v1, 0x1

    .line 71
    new-array v1, v1, [Ljava/lang/Object;

    .line 72
    .line 73
    const/4 v2, 0x0

    .line 74
    aput-object v0, v1, v2

    .line 75
    .line 76
    const v0, 0x7f130696

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-static {p2, p0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    :goto_0
    if-lez p1, :cond_3

    .line 87
    .line 88
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->getInstance()Lcom/auraudio/music/tools/AudioOptionTool;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->notifyAddSongCount(I)V

    .line 93
    .line 94
    .line 95
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    new-instance p1, LH4/D;

    .line 100
    .line 101
    sget-object p2, LH4/D;->d:Ljava/lang/String;

    .line 102
    .line 103
    const/4 v0, 0x3

    .line 104
    invoke-direct {p1, p2, v0}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, p1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    if-eqz p0, :cond_3

    .line 119
    .line 120
    const-string p0, "1#1@[08]"

    .line 121
    .line 122
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->removeCache(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 123
    .line 124
    .line 125
    invoke-static {p0}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_media_reset_data(Ljava/lang/String;)I

    .line 126
    .line 127
    .line 128
    const-string p0, "1#0@[02]"

    .line 129
    .line 130
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->removeCache(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 131
    .line 132
    .line 133
    invoke-static {p0}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_media_reset_data(Ljava/lang/String;)I

    .line 134
    .line 135
    .line 136
    :cond_3
    return-void
.end method

.method public static checkShowPath(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p0, :cond_5

    .line 2
    .line 3
    const-string v0, ""

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-static {p0}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->isSmbProxyUrl(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-static {p0}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->stripPath(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const-string p1, "[common]"

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_4

    .line 30
    .line 31
    const/16 p1, 0x8

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->SMB_START_STRING:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_3

    .line 44
    .line 45
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getCharacterPosition(Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->SMB_START_STRING:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-virtual {p0, v0, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    const-string p1, "@"

    .line 64
    .line 65
    invoke-virtual {v0, p1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    const/4 v1, -0x1

    .line 70
    if-eq p1, v1, :cond_2

    .line 71
    .line 72
    add-int/lit8 p1, p1, 0x1

    .line 73
    .line 74
    invoke-virtual {v0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 81
    .line 82
    .line 83
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->SMB_START_STRING:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    :cond_3
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->removeCredentialsString(Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    :cond_4
    :goto_0
    return-object p0

    .line 103
    :cond_5
    :goto_1
    return-object p1
.end method

.method public static createplaylistNoAddSong(Landroid/content/Context;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/AudioOptionTool$11;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/tools/AudioOptionTool$11;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {p0, v0, v1, v2}, Lcom/auraudio/music/tools/AudioOptionTool;->showCreatePlaylistDialog(Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;ZZ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$showCharsetsDialog$21(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Landroid/view/View;)V

    return-void
.end method

.method public static deleteFromList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 3
    invoke-static {p0, p1, v0}, Lcom/auraudio/music/tools/AudioOptionTool;->deleteFromList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    return-void
.end method

.method public static deleteFromList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 4
    new-instance p0, Lcom/auraudio/music/tools/AudioOptionTool$16;

    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/tools/AudioOptionTool$16;-><init>(Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    invoke-static {p1, p2, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioMapInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;)V

    return-void
.end method

.method public static dismissLoaddingDialog()V
    .locals 5

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mLoaddingDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mLoaddingDialog:Landroid/app/Dialog;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/app/Dialog;->getOwnerActivity()Landroid/app/Activity;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->mLoaddingDialog:Landroid/app/Dialog;

    .line 27
    .line 28
    invoke-virtual {v1}, Landroid/app/Dialog;->dismiss()V

    .line 29
    .line 30
    .line 31
    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->mHandler:Landroid/os/Handler;

    .line 32
    .line 33
    new-instance v2, Lcom/auraudio/music/tools/AudioOptionTool$26;

    .line 34
    .line 35
    invoke-direct {v2, v0}, Lcom/auraudio/music/tools/AudioOptionTool$26;-><init>(Landroid/app/Activity;)V

    .line 36
    .line 37
    .line 38
    const-wide/16 v3, 0x3e8

    .line 39
    .line 40
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 41
    .line 42
    .line 43
    :cond_1
    const/4 v0, 0x0

    .line 44
    sput-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mLoaddingDialog:Landroid/app/Dialog;

    .line 45
    .line 46
    :cond_2
    :goto_0
    return-void
.end method

.method public static dismissSortDialog()V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSortDialog:LP6/v1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    invoke-virtual {v0}, LP6/v1;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method private static downloadMainAudioFile(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/lang/String;Ljava/util/Map;)I
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)I"
        }
    .end annotation

    .line 1
    const-string v0, "."

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    const-string v3, ".cue"

    .line 9
    .line 10
    invoke-virtual {v2, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_6

    .line 15
    .line 16
    instance-of p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaPath;

    .line 17
    .line 18
    if-eqz p1, :cond_6

    .line 19
    .line 20
    sget-object p1, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_AudioFile:[Ljava/lang/String;

    .line 21
    .line 22
    array-length v2, p1

    .line 23
    const/4 v3, 0x0

    .line 24
    :goto_0
    if-ge v3, v2, :cond_6

    .line 25
    .line 26
    aget-object v4, p1, v3

    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->getWebDavClient()Lc7/m;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    new-instance v6, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    invoke-virtual {p0, v1, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    new-instance v6, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v5}, Lc7/m;->w()Lc7/n;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    invoke-virtual {v7}, Lc7/n;->e()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    invoke-virtual {v5, v6}, Lc7/m;->exists(Ljava/lang/String;)Z

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    if-eqz v6, :cond_5

    .line 90
    .line 91
    new-instance p0, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v5}, Lc7/m;->w()Lc7/n;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1}, Lc7/n;->e()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    const-string p1, ""

    .line 115
    .line 116
    invoke-interface {p3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    :cond_0
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    if-eqz v2, :cond_1

    .line 129
    .line 130
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    check-cast v2, Ljava/util/Map$Entry;

    .line 135
    .line 136
    const-string v3, "Authorization"

    .line 137
    .line 138
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v5

    .line 142
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    if-eqz v3, :cond_0

    .line 147
    .line 148
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    check-cast p1, Ljava/lang/String;

    .line 153
    .line 154
    goto :goto_1

    .line 155
    :catchall_0
    move-exception p0

    .line 156
    goto :goto_3

    .line 157
    :cond_1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-nez v0, :cond_2

    .line 162
    .line 163
    new-instance v0, Ljava/lang/StringBuilder;

    .line 164
    .line 165
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    const-string p0, "?Authorization="

    .line 172
    .line 173
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    :cond_2
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    invoke-static {v4}, Lcom/auraudio/music/tools/Util;->getFileName(Ljava/lang/String;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    invoke-static {v0}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-virtual {p1, p0, p2, v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->download(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    invoke-interface {p3}, Ljava/util/Map;->isEmpty()Z

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    if-nez p1, :cond_4

    .line 204
    .line 205
    invoke-interface {p3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    :cond_3
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 214
    .line 215
    .line 216
    move-result p2

    .line 217
    if-eqz p2, :cond_4

    .line 218
    .line 219
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object p2

    .line 223
    check-cast p2, Ljava/util/Map$Entry;

    .line 224
    .line 225
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object p3

    .line 229
    check-cast p3, Ljava/lang/CharSequence;

    .line 230
    .line 231
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 232
    .line 233
    .line 234
    move-result p3

    .line 235
    if-nez p3, :cond_3

    .line 236
    .line 237
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object p3

    .line 241
    check-cast p3, Ljava/lang/String;

    .line 242
    .line 243
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object p2

    .line 247
    check-cast p2, Ljava/lang/String;

    .line 248
    .line 249
    invoke-virtual {p0, p3, p2}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 250
    .line 251
    .line 252
    goto :goto_2

    .line 253
    :cond_4
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->build()Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 254
    .line 255
    .line 256
    move-result-object p0

    .line 257
    new-instance p1, Lcom/auraudio/music/tools/AudioOptionTool$24;

    .line 258
    .line 259
    invoke-direct {p1}, Lcom/auraudio/music/tools/AudioOptionTool$24;-><init>()V

    .line 260
    .line 261
    .line 262
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->start(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;)I

    .line 263
    .line 264
    .line 265
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 266
    return p0

    .line 267
    :cond_5
    add-int/lit8 v3, v3, 0x1

    .line 268
    .line 269
    goto/16 :goto_0

    .line 270
    .line 271
    :goto_3
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 272
    .line 273
    .line 274
    :cond_6
    return v1
.end method

.method public static downloadSong(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 1

    .line 1
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object v0

    instance-of v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 3
    new-instance p2, Ljava/lang/Thread;

    new-instance v0, Lcom/auraudio/music/tools/G;

    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/tools/G;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V

    invoke-direct {p2, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    :cond_0
    return-void
.end method

.method public static downloadSong(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 6
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/AudioOptionTool;->downloadSongImpl(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    return-void
.end method

.method public static downloadSong(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/auraudio/music/smartplayer/event/ComeFrom;",
            ")V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 7
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcom/auraudio/music/tools/S;

    invoke-direct {v1, p0, p1, p2, p3}, Lcom/auraudio/music/tools/S;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public static downloadSong(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/auraudio/music/smartplayer/event/ComeFrom;",
            "Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;",
            ")V"
        }
    .end annotation

    .line 8
    new-instance p4, Ljava/lang/Thread;

    new-instance v0, Lcom/auraudio/music/tools/a0;

    invoke-direct {v0, p0, p1, p2, p3}, Lcom/auraudio/music/tools/a0;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    invoke-direct {p4, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    invoke-virtual {p4}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public static downloadSong(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 8

    .line 4
    new-instance v0, Ljava/lang/Thread;

    new-instance v7, Lcom/auraudio/music/tools/F;

    move-object v1, v7

    move-object v2, p1

    move-object v3, p0

    move-object v4, p2

    move-object v5, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/tools/F;-><init>(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    invoke-direct {v0, v7}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public static downloadSong2(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/auraudio/music/smartplayer/event/ComeFrom;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/tools/AudioOptionTool;->downloadSongForComeFromImpl2(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static downloadSongForComeFromImpl(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/auraudio/music/smartplayer/event/ComeFrom;",
            ")V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 p3, 0x0

    .line 2
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    check-cast v0, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->downloadUrl()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lcom/auraudio/music/helpers/NetworkHelper;->checkInnerIP(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    invoke-static {p0}, Lcom/auraudio/music/helpers/NetworkHelper;->checkConnectedAvailable(Landroid/content/Context;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_0

    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    new-instance v1, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_4

    .line 61
    .line 62
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    check-cast v3, Ljava/lang/Integer;

    .line 67
    .line 68
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 77
    .line 78
    if-nez v3, :cond_2

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/FileTools;->getInstance()Lcom/auraudio/music/tools/FileTools;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    invoke-virtual {v4, v5, p0}, Lcom/auraudio/music/tools/FileTools;->downloadFileIsExist(Ljava/lang/String;Landroid/content/Context;)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_3

    .line 94
    .line 95
    add-int/lit8 v0, v0, -0x1

    .line 96
    .line 97
    add-int/lit8 p3, p3, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_3
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-static {v4}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->getDownloadPathForNetDisk(Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->downloadUrl()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    invoke-static {p0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v8

    .line 120
    const-string v9, "OnlineDisk"

    .line 121
    .line 122
    const-string v10, "dlna"

    .line 123
    .line 124
    invoke-virtual/range {v5 .. v10}, Lcom/auraudio/music/dingfang/download/DownloadClient;->addDownloadTask(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    if-eqz v3, :cond_1

    .line 129
    .line 130
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 131
    .line 132
    .line 133
    goto :goto_0

    .line 134
    :catch_0
    move-exception v3

    .line 135
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 136
    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_4
    if-eqz v0, :cond_7

    .line 140
    .line 141
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    if-eqz p1, :cond_5

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_5
    invoke-static {p0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->tryStartDownloadForComeFrom()V

    .line 153
    .line 154
    .line 155
    const p1, 0x7f13062c

    .line 156
    .line 157
    .line 158
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 163
    .line 164
    .line 165
    move-result p2

    .line 166
    if-ge v0, p2, :cond_6

    .line 167
    .line 168
    new-instance p2, Ljava/lang/StringBuilder;

    .line 169
    .line 170
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    const-string p1, "("

    .line 177
    .line 178
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    const p1, 0x7f1304bc

    .line 182
    .line 183
    .line 184
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    const-string p1, ")"

    .line 192
    .line 193
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    :cond_6
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    return-void

    .line 204
    :cond_7
    :goto_1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 205
    .line 206
    .line 207
    move-result p1

    .line 208
    if-ne p3, p1, :cond_8

    .line 209
    .line 210
    const p1, 0x7f130229

    .line 211
    .line 212
    .line 213
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    goto :goto_2

    .line 221
    :cond_8
    const p1, 0x7f130210

    .line 222
    .line 223
    .line 224
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    :goto_2
    return-void
.end method

.method private static downloadSongForComeFromImpl2(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;)Ljava/util/List;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/auraudio/music/smartplayer/event/ComeFrom;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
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
    const/4 v1, 0x0

    .line 7
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    check-cast v2, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 22
    .line 23
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->downloadUrl()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-static {v2}, Lcom/auraudio/music/helpers/NetworkHelper;->checkInnerIP(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_0

    .line 40
    .line 41
    invoke-static {p0}, Lcom/auraudio/music/helpers/NetworkHelper;->checkConnectedAvailable(Landroid/content/Context;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_0

    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    :cond_1
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_6

    .line 61
    .line 62
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Ljava/lang/Integer;

    .line 67
    .line 68
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    invoke-virtual {p1, v4}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    check-cast v4, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 77
    .line 78
    if-nez v4, :cond_2

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/FileTools;->getInstance()Lcom/auraudio/music/tools/FileTools;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    invoke-virtual {v5, v6, p0}, Lcom/auraudio/music/tools/FileTools;->downloadFileIsExist(Ljava/lang/String;Landroid/content/Context;)Z

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    if-eqz v5, :cond_3

    .line 94
    .line 95
    :goto_1
    add-int/lit8 v2, v2, -0x1

    .line 96
    .line 97
    add-int/lit8 v1, v1, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_3
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    invoke-static {v5}, Lh5/i;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->downloadUrl()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 113
    .line 114
    .line 115
    move-result-object v7

    .line 116
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v8

    .line 120
    new-instance v9, Lcom/auraudio/music/tools/N;

    .line 121
    .line 122
    invoke-direct {v9, p3}, Lcom/auraudio/music/tools/N;-><init>(Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v7, v6, v5, v8, v9}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->checkExists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/dingfang/libdownload/Downloader$IUrlPathCompare;)Z

    .line 126
    .line 127
    .line 128
    move-result v7

    .line 129
    if-eqz v7, :cond_4

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_4
    invoke-static {v6}, Lcom/auraudio/music/tools/UrlUtil;->getAuthorizationFromUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v7

    .line 136
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 137
    .line 138
    .line 139
    move-result-object v8

    .line 140
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v9

    .line 144
    invoke-virtual {v8, v6, v5, v9}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->download(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    invoke-virtual {v6}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->build()Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    new-instance v8, Lcom/auraudio/music/tools/AudioOptionTool$23;

    .line 153
    .line 154
    invoke-direct {v8}, Lcom/auraudio/music/tools/AudioOptionTool$23;-><init>()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v6, v8}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->start(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;)I

    .line 158
    .line 159
    .line 160
    move-result v6

    .line 161
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 166
    .line 167
    .line 168
    :try_start_1
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v6

    .line 172
    invoke-virtual {v6}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v8

    .line 176
    const-string v9, ".cue"

    .line 177
    .line 178
    invoke-virtual {v8, v9}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 179
    .line 180
    .line 181
    move-result v8

    .line 182
    if-eqz v8, :cond_1

    .line 183
    .line 184
    new-instance v8, Ljava/util/HashMap;

    .line 185
    .line 186
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 187
    .line 188
    .line 189
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 190
    .line 191
    .line 192
    move-result v9

    .line 193
    if-nez v9, :cond_5

    .line 194
    .line 195
    const-string v9, "Authorization"

    .line 196
    .line 197
    invoke-interface {v8, v9, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    goto :goto_2

    .line 201
    :catchall_0
    move-exception v4

    .line 202
    goto :goto_3

    .line 203
    :cond_5
    :goto_2
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->mediaPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    invoke-static {v6, v4, v5, v8}, Lcom/auraudio/music/tools/AudioOptionTool;->downloadMainAudioFile(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/lang/String;Ljava/util/Map;)I

    .line 208
    .line 209
    .line 210
    move-result v4

    .line 211
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 212
    .line 213
    .line 214
    move-result-object v4

    .line 215
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 216
    .line 217
    .line 218
    goto/16 :goto_0

    .line 219
    .line 220
    :goto_3
    :try_start_2
    invoke-static {v4}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 221
    .line 222
    .line 223
    goto/16 :goto_0

    .line 224
    .line 225
    :catch_0
    move-exception v4

    .line 226
    invoke-static {v4}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 227
    .line 228
    .line 229
    goto/16 :goto_0

    .line 230
    .line 231
    :cond_6
    if-nez v2, :cond_8

    .line 232
    .line 233
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 234
    .line 235
    .line 236
    move-result p1

    .line 237
    if-ne v1, p1, :cond_7

    .line 238
    .line 239
    new-instance p1, Lcom/auraudio/music/tools/O;

    .line 240
    .line 241
    invoke-direct {p1, p0}, Lcom/auraudio/music/tools/O;-><init>(Landroid/content/Context;)V

    .line 242
    .line 243
    .line 244
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 245
    .line 246
    .line 247
    goto :goto_4

    .line 248
    :cond_7
    new-instance p1, Lcom/auraudio/music/tools/P;

    .line 249
    .line 250
    invoke-direct {p1, p0}, Lcom/auraudio/music/tools/P;-><init>(Landroid/content/Context;)V

    .line 251
    .line 252
    .line 253
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 254
    .line 255
    .line 256
    :goto_4
    return-object v0

    .line 257
    :cond_8
    new-instance p1, Ljava/lang/StringBuilder;

    .line 258
    .line 259
    const p3, 0x7f13062c

    .line 260
    .line 261
    .line 262
    invoke-static {p0, p3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p3

    .line 266
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 270
    .line 271
    .line 272
    move-result p2

    .line 273
    if-ge v2, p2, :cond_9

    .line 274
    .line 275
    new-instance p2, Ljava/lang/StringBuilder;

    .line 276
    .line 277
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 278
    .line 279
    .line 280
    const-string p3, "("

    .line 281
    .line 282
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    const p3, 0x7f1304bc

    .line 286
    .line 287
    .line 288
    invoke-static {p0, p3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object p3

    .line 292
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 293
    .line 294
    .line 295
    const-string p3, ")"

    .line 296
    .line 297
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 298
    .line 299
    .line 300
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object p2

    .line 304
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    :cond_9
    new-instance p2, Lcom/auraudio/music/tools/Q;

    .line 308
    .line 309
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/tools/Q;-><init>(Landroid/content/Context;Ljava/lang/StringBuilder;)V

    .line 310
    .line 311
    .line 312
    invoke-static {p2}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 313
    .line 314
    .line 315
    return-object v0
.end method

.method public static downloadSongForPathBaseAudioInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_5

    .line 14
    .line 15
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Ljava/lang/Integer;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 30
    .line 31
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->uri()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const-string v4, "baidu.com"

    .line 36
    .line 37
    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_0

    .line 42
    .line 43
    invoke-static {v3}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-static {v4}, Lcom/auraudio/music/tools/Util;->getFileName(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    goto :goto_1

    .line 52
    :cond_0
    invoke-static {v3}, Lcom/auraudio/music/tools/Util;->getFileName(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    :goto_1
    const-string v5, "[common]"

    .line 57
    .line 58
    invoke-virtual {v3, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-eqz v6, :cond_1

    .line 63
    .line 64
    invoke-static {v3, v5}, Lcom/auraudio/music/tools/Util;->deleteString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    :cond_1
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/FileTools;->getInstance()Lcom/auraudio/music/tools/FileTools;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {v5, v2, p0}, Lcom/auraudio/music/tools/FileTools;->downloadFileIsExist(Ljava/lang/String;Landroid/content/Context;)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_2

    .line 81
    .line 82
    :goto_2
    add-int/lit8 v0, v0, -0x1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsUseNewDownloadManagerForDingFan()Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_4

    .line 90
    .line 91
    invoke-static {v4}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->getDownloadPathForNetDisk(Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    invoke-virtual {v5, v3, v2, v4}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->checkExists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    if-eqz v5, :cond_3

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_3
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    invoke-virtual {v5, v3, v2, v4}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->download(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->build()Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    new-instance v3, Lcom/auraudio/music/tools/AudioOptionTool$25;

    .line 119
    .line 120
    invoke-direct {v3}, Lcom/auraudio/music/tools/AudioOptionTool$25;-><init>()V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v2, v3}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->start(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;)I

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :catch_0
    move-exception v2

    .line 128
    goto :goto_3

    .line 129
    :cond_4
    new-instance v2, Lh5/g;

    .line 130
    .line 131
    invoke-direct {v2}, Lh5/g;-><init>()V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2, v2, p0, v3, v4}, Lh5/g;->c(Lh5/g;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 135
    .line 136
    .line 137
    goto/16 :goto_0

    .line 138
    .line 139
    :goto_3
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 140
    .line 141
    .line 142
    goto/16 :goto_0

    .line 143
    .line 144
    :cond_5
    if-nez v0, :cond_6

    .line 145
    .line 146
    const p1, 0x7f130210

    .line 147
    .line 148
    .line 149
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_6
    const p1, 0x7f13062c

    .line 158
    .line 159
    .line 160
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 165
    .line 166
    .line 167
    move-result p2

    .line 168
    if-ge v0, p2, :cond_7

    .line 169
    .line 170
    new-instance p2, Ljava/lang/StringBuilder;

    .line 171
    .line 172
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    const-string p1, "("

    .line 179
    .line 180
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const p1, 0x7f1304bc

    .line 184
    .line 185
    .line 186
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    const-string p1, ")"

    .line 194
    .line 195
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    :cond_7
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    :goto_4
    return-void
.end method

.method private static downloadSongImpl(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    check-cast v1, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->downloadUrl()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v1}, Lcom/auraudio/music/helpers/NetworkHelper;->checkInnerIP(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    invoke-static {p0}, Lcom/auraudio/music/helpers/NetworkHelper;->checkConnectedAvailable(Landroid/content/Context;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_0

    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_4

    .line 56
    .line 57
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    check-cast v3, Ljava/lang/Integer;

    .line 62
    .line 63
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    instance-of v4, v4, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 72
    .line 73
    if-eqz v4, :cond_1

    .line 74
    .line 75
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 80
    .line 81
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/FileTools;->getInstance()Lcom/auraudio/music/tools/FileTools;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    invoke-virtual {v4, v5, p0}, Lcom/auraudio/music/tools/FileTools;->downloadFileIsExist(Ljava/lang/String;Landroid/content/Context;)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_2

    .line 94
    .line 95
    add-int/lit8 v1, v1, -0x1

    .line 96
    .line 97
    add-int/lit8 v0, v0, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsUseNewDownloadManagerForDingFan()Z

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    if-eqz v4, :cond_3

    .line 105
    .line 106
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    invoke-static {v4}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->getDownloadPathForNetDisk(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    invoke-static {p0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->downloadUrl()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    const-string v7, "OnlineDisk"

    .line 127
    .line 128
    invoke-virtual {v5, v4, v6, v3, v7}, Lcom/auraudio/music/dingfang/download/DownloadClient;->addDownloadTask(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :catch_0
    move-exception v3

    .line 133
    goto :goto_1

    .line 134
    :cond_3
    new-instance v4, Lh5/g;

    .line 135
    .line 136
    invoke-direct {v4}, Lh5/g;-><init>()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->downloadUrl()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v5

    .line 143
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    invoke-virtual {v4, v4, p0, v5, v3}, Lh5/g;->c(Lh5/g;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 148
    .line 149
    .line 150
    goto :goto_0

    .line 151
    :goto_1
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 152
    .line 153
    .line 154
    goto :goto_0

    .line 155
    :cond_4
    if-nez v1, :cond_6

    .line 156
    .line 157
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    if-ne v0, p1, :cond_5

    .line 162
    .line 163
    const p1, 0x7f130229

    .line 164
    .line 165
    .line 166
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_5
    const p1, 0x7f130210

    .line 175
    .line 176
    .line 177
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    goto :goto_2

    .line 185
    :cond_6
    const p1, 0x7f13062c

    .line 186
    .line 187
    .line 188
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 193
    .line 194
    .line 195
    move-result p2

    .line 196
    if-ge v1, p2, :cond_7

    .line 197
    .line 198
    new-instance p2, Ljava/lang/StringBuilder;

    .line 199
    .line 200
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    const-string p1, "("

    .line 207
    .line 208
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    const p1, 0x7f1304bc

    .line 212
    .line 213
    .line 214
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    const-string p1, ")"

    .line 222
    .line 223
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object p1

    .line 230
    :cond_7
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    :goto_2
    return-void
.end method

.method public static synthetic e(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$showSongInfo$5(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic f()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$showCreatePlaylistDialog$0()V

    return-void
.end method

.method public static synthetic g(Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$showAddConfirmDialogIfNeeded$17(Ljava/util/List;)V

    return-void
.end method

.method private static generateRandomIndexList(I)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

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
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 21
    .line 22
    new-instance v3, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v4, "mindex:"

    .line 28
    .line 29
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v2, p0, -0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 46
    .line 47
    const-string v2, "Audi null"

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    move v2, p0

    .line 54
    :goto_0
    new-array v3, v2, [I

    .line 55
    .line 56
    const/4 v4, 0x0

    .line 57
    const/4 v5, 0x0

    .line 58
    :goto_1
    add-int/lit8 v6, p0, -0x1

    .line 59
    .line 60
    if-ge v4, v6, :cond_2

    .line 61
    .line 62
    if-ne v4, v0, :cond_1

    .line 63
    .line 64
    add-int/lit8 v5, v5, 0x1

    .line 65
    .line 66
    :cond_1
    aput v5, v3, v4

    .line 67
    .line 68
    add-int/lit8 v5, v5, 0x1

    .line 69
    .line 70
    add-int/lit8 v4, v4, 0x1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    new-array p0, v6, [I

    .line 74
    .line 75
    new-instance v0, Ljava/util/Random;

    .line 76
    .line 77
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    .line 78
    .line 79
    .line 80
    const/4 v4, 0x0

    .line 81
    :goto_2
    if-ge v4, v6, :cond_3

    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/util/Random;->nextInt()I

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    add-int/lit8 v7, v2, -0x1

    .line 88
    .line 89
    rem-int/2addr v5, v2

    .line 90
    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    aget v5, v3, v2

    .line 95
    .line 96
    aput v5, p0, v4

    .line 97
    .line 98
    aget v5, v3, v7

    .line 99
    .line 100
    aput v5, v3, v2

    .line 101
    .line 102
    add-int/lit8 v4, v4, 0x1

    .line 103
    .line 104
    move v2, v7

    .line 105
    goto :goto_2

    .line 106
    :cond_3
    new-instance v0, Ljava/util/ArrayList;

    .line 107
    .line 108
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 109
    .line 110
    .line 111
    :goto_3
    if-ge v1, v6, :cond_4

    .line 112
    .line 113
    aget v2, p0, v1

    .line 114
    .line 115
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    add-int/lit8 v1, v1, 0x1

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_4
    return-object v0
.end method

.method private static getAllPlaylistPersist(Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getAllPlaylistPersist()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x3

    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-interface {v1, v2, v3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->OnResume(ILjava/util/List;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/AudioOptionTool;->getPlaylistNameList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-static {p0, v0, v1, p1, v2}, Lcom/auraudio/music/tools/AudioOptionTool;->updataPlaylistDialog(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;Z)V

    .line 24
    .line 25
    .line 26
    new-instance v1, Lcom/auraudio/music/tools/AudioOptionTool$9;

    .line 27
    .line 28
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool$9;-><init>(Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/tools/AudioOptionTool;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mAudioOptionTool:Lcom/auraudio/music/tools/AudioOptionTool;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/tools/AudioOptionTool;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->mAudioOptionTool:Lcom/auraudio/music/tools/AudioOptionTool;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/tools/AudioOptionTool;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/tools/AudioOptionTool;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->mAudioOptionTool:Lcom/auraudio/music/tools/AudioOptionTool;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mAudioOptionTool:Lcom/auraudio/music/tools/AudioOptionTool;

    .line 27
    .line 28
    return-object v0
.end method

.method public static getItemModel(ILcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/model/ItemModel;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mMap_ItemModel:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mMap_ItemModel:Ljava/util/Map;

    .line 7
    .line 8
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    sget-object p1, Lcom/auraudio/music/tools/AudioOptionTool;->mMap_ItemModel:Ljava/util/Map;

    .line 19
    .line 20
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 32
    .line 33
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/OptionMenuUtils;->getAudioInfoInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 38
    .line 39
    .line 40
    sget-boolean p1, Lcom/auraudio/music/tools/AudioOptionTool;->mOpenItemModelCache:Z

    .line 41
    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    sget-object p1, Lcom/auraudio/music/tools/AudioOptionTool;->mMap_ItemModel:Ljava/util/Map;

    .line 45
    .line 46
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-interface {p1, p0, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    :cond_1
    move-object p0, v0

    .line 54
    :goto_0
    return-object p0
.end method

.method private static getPlaylistList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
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
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getFavPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    :cond_0
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    :cond_1
    const/4 v1, 0x0

    .line 39
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-ge v1, v2, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 50
    .line 51
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    add-int/lit8 v1, v1, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    return-object v0
.end method

.method private static getPlaylistNameList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            ")",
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
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const v1, 0x7f130448

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-ge p0, v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 32
    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v2, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getPlaylistDisplayName(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    const-string v1, ""

    .line 49
    .line 50
    :goto_1
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    add-int/lit8 p0, p0, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    return-object v0
.end method

.method public static getSongCount(Lcom/auraudio/music/smartplayer/medialist/MediaList;)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_3

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    instance-of v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 19
    .line 20
    if-eqz v2, :cond_2

    .line 21
    .line 22
    :try_start_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_3

    .line 31
    .line 32
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 37
    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 41
    .line 42
    .line 43
    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    if-nez v1, :cond_1

    .line 45
    .line 46
    add-int/lit8 v0, v0, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catch_0
    move-exception p0

    .line 50
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    instance-of v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 55
    .line 56
    if-eqz v1, :cond_3

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    :cond_3
    :goto_1
    return v0
.end method

.method public static synthetic h(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$showSongInfo$6(Landroid/view/View;)V

    return-void
.end method

.method private static hasMetaEncodingSupported(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    sget-object v2, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    return v0

    .line 25
    :catch_0
    move-exception p0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_2

    .line 32
    .line 33
    const-string v1, "http://"

    .line 34
    .line 35
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_2

    .line 40
    .line 41
    const-string v1, "https://"

    .line 42
    .line 43
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_2

    .line 48
    .line 49
    const-string v1, "[common]"

    .line 50
    .line 51
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    if-nez p0, :cond_2

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 62
    .line 63
    if-eq p0, v1, :cond_1

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 70
    .line 71
    if-eq p0, p1, :cond_1

    .line 72
    .line 73
    const/4 v0, 0x1

    .line 74
    :cond_1
    return v0

    .line 75
    :goto_0
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    :cond_2
    return v0
.end method

.method public static synthetic i(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$downloadSongForComeFromImpl2$14(Landroid/content/Context;)V

    return-void
.end method

.method private static initContentUI(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;)V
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
    new-instance v1, Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter;

    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter;-><init>(Landroid/content/Context;)V

    sput-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->mAddAdapter:Landroid/widget/Adapter;

    .line 16
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object p0

    const/high16 v1, 0x1000000

    invoke-virtual {p0, v1, v1}, Landroid/view/Window;->setFlags(II)V

    .line 17
    sget-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mAddAdapter:Landroid/widget/Adapter;

    check-cast p0, Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter;

    invoke-static {p2}, Lcom/auraudio/music/tools/AudioOptionTool;->getPlaylistList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter;->setDatas(Ljava/util/List;)V

    .line 18
    sget-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mAddAdapter:Landroid/widget/Adapter;

    check-cast p0, Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter;

    invoke-virtual {v0, p0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 19
    new-instance p0, Lcom/auraudio/music/tools/AudioOptionTool$10;

    invoke-direct {p0, p3, p2, p1}, Lcom/auraudio/music/tools/AudioOptionTool$10;-><init>(Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;Lcom/auraudio/music/smartplayer/medialist/MediaList;LP6/A;)V

    invoke-virtual {v0, p0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    return-void
.end method

.method private static initContentUI(Landroid/content/Context;LP6/A;ZLcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;Landroid/widget/EditText;)V
    .locals 9

    .line 1
    const v0, 0x7f130338

    .line 2
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p4, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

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
    const-string v2, "40"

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
    new-instance v3, Lcom/auraudio/music/tools/AudioOptionTool$12;

    invoke-direct {v3, p4, v0, p0}, Lcom/auraudio/music/tools/AudioOptionTool$12;-><init>(Landroid/widget/EditText;Landroid/widget/TextView;Landroid/content/Context;)V

    invoke-virtual {p4, v3}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 10
    new-instance v0, Lcom/auraudio/music/tools/A;

    invoke-direct {v0, p1}, Lcom/auraudio/music/tools/A;-><init>(LP6/A;)V

    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 11
    new-instance v0, Lcom/auraudio/music/tools/B;

    move-object v3, v0

    move-object v4, p4

    move-object v5, p0

    move v6, p2

    move-object v7, p3

    move-object v8, p1

    invoke-direct/range {v3 .. v8}, Lcom/auraudio/music/tools/B;-><init>(Landroid/widget/EditText;Landroid/content/Context;ZLcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;LP6/A;)V

    invoke-virtual {v2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private static initSampleRateChangeListener(Ljava/lang/String;)V
    .locals 1

    .line 1
    sput-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mPath:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mOnSampleRateUpdateListener:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/tools/AudioOptionTool$28;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/AudioOptionTool$28;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mOnSampleRateUpdateListener:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 17
    .line 18
    :cond_0
    invoke-static {}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mOnSampleRateUpdateListener:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 27
    .line 28
    invoke-interface {p0, v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->setOnMmqUIUpdateListener(Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-interface {p0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->onActivityResume()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method private static initSampleRateShow(Landroid/content/Context;LP6/A;Landroid/view/View;Ljava/lang/String;IJ)V
    .locals 0

    .line 1
    invoke-static {p0, p2, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->initUI(Landroid/content/Context;Landroid/view/View;LP6/A;)V

    .line 2
    .line 3
    .line 4
    sput p4, Lcom/auraudio/music/tools/AudioOptionTool;->mSaFramat:I

    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p2, p3}, Lcom/auraudio/music/tools/MmqStateTools;->selectMusicIsplaying(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    invoke-static {p3}, Lcom/auraudio/music/tools/AudioOptionTool;->initSampleRateChangeListener(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance p0, Lcom/auraudio/music/tools/AudioOptionTool$27;

    .line 26
    .line 27
    invoke-direct {p0}, Lcom/auraudio/music/tools/AudioOptionTool$27;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, p0}, LP6/A;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    sget-boolean p1, Lcom/auraudio/music/tools/AudioOptionTool;->mTrueMmq:Z

    .line 35
    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const p2, 0x7f1303cf

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    const p2, 0x7f1304af

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/AudioOptionTool;->updataFormateValueAndSampleName(Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    long-to-float p0, p5

    .line 64
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->updataSmplerateValuesShow(F)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    const p2, 0x7f130739

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-static {p4, p1}, Lcom/hiby/music/sdk/MediaInfo;->saFormatToString(ILjava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    const p2, 0x7f1305b3

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/AudioOptionTool;->updataFormateValueAndSampleName(Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    long-to-float p0, p5

    .line 98
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->updataSmplerateValuesShow(F)V

    .line 99
    .line 100
    .line 101
    :goto_0
    return-void
.end method

.method private static initUI(Landroid/content/Context;Landroid/view/View;LP6/A;)V
    .locals 3

    .line 1
    const v0, 0x7f0a0753

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSamplerate_name:Landroid/widget/TextView;

    .line 11
    .line 12
    const v0, 0x7f0a0752

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/TextView;

    .line 20
    .line 21
    sput-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSamplerate_values:Landroid/widget/TextView;

    .line 22
    .line 23
    const v0, 0x7f0a0376

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/TextView;

    .line 31
    .line 32
    new-instance v1, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const v2, 0x7f1302da

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string p0, ":"

    .line 52
    .line 53
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 61
    .line 62
    .line 63
    const p0, 0x7f0a0374

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    check-cast p0, Landroid/widget/TextView;

    .line 71
    .line 72
    sput-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mFormatV:Landroid/widget/TextView;

    .line 73
    .line 74
    new-instance p0, Lcom/auraudio/music/tools/AudioOptionTool$29;

    .line 75
    .line 76
    invoke-direct {p0}, Lcom/auraudio/music/tools/AudioOptionTool$29;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2, p0}, LP6/A;->P(LP6/A$g;)V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method private static isExistsMetaed(Ljava/io/File;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {}, La5/g;->f()La5/g;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v1, p0}, La5/g;->i(Ljava/lang/String;)Lcom/auraudio/music/database/entity/local/MetaFileModel;

    .line 11
    .line 12
    .line 13
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    :cond_0
    return v0

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return v0
.end method

.method private static isRandomMode()Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool$33;->$SwitchMap$com$hiby$music$smartplayer$meta$PlayMode:[I

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    aget v0, v1, v0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    return v0

    .line 22
    :cond_0
    return v1
.end method

.method public static synthetic j(Lcom/auraudio/music/smartplayer/event/ComeFrom;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$downloadSongForComeFromImpl2$12(Lcom/auraudio/music/smartplayer/event/ComeFrom;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static synthetic k()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->showAddConfirmDialogIfNeeded()V

    return-void
.end method

.method public static synthetic l(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$downloadSong$10(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    return-void
.end method

.method private static synthetic lambda$addSongListToDBInBackground$16()V
    .locals 6

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/AudioOptionTool;->isAddPromptShowing:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    sget-boolean v0, Lcom/auraudio/music/tools/AudioOptionTool;->isBatchProcessing:Z

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mAddToDbDialog:LP6/A;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->pendingAddQueue:Ljava/util/List;

    .line 20
    .line 21
    monitor-enter v0

    .line 22
    :try_start_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    :try_start_1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mAddToDbDialog:LP6/A;

    .line 28
    .line 29
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const v2, 0x7f0a08fb

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Landroid/widget/TextView;

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getTopActivity()Landroid/app/Activity;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    if-eqz v2, :cond_0

    .line 49
    .line 50
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-nez v3, :cond_0

    .line 55
    .line 56
    :goto_0
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    goto :goto_1

    .line 61
    :cond_0
    sget-object v2, Lcom/auraudio/music/tools/AudioOptionTool;->mAddToDbDialog:LP6/A;

    .line 62
    .line 63
    invoke-virtual {v2}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    goto :goto_0

    .line 68
    :goto_1
    const/4 v3, 0x1

    .line 69
    new-array v3, v3, [Ljava/lang/Object;

    .line 70
    .line 71
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    const/4 v5, 0x0

    .line 76
    aput-object v4, v3, v5

    .line 77
    .line 78
    const/high16 v4, 0x7f110000

    .line 79
    .line 80
    invoke-virtual {v2, v4, v1, v3}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :catchall_0
    move-exception v1

    .line 89
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 90
    throw v1

    .line 91
    :cond_1
    sget-boolean v0, Lcom/auraudio/music/tools/AudioOptionTool;->isAddPromptShowing:Z

    .line 92
    .line 93
    if-nez v0, :cond_2

    .line 94
    .line 95
    sget-boolean v0, Lcom/auraudio/music/tools/AudioOptionTool;->isBatchProcessing:Z

    .line 96
    .line 97
    if-nez v0, :cond_2

    .line 98
    .line 99
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->showAddConfirmDialogIfNeeded()V

    .line 100
    .line 101
    .line 102
    :catchall_1
    :cond_2
    :goto_2
    return-void
.end method

.method private static synthetic lambda$downloadSong$10(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/tools/AudioOptionTool;->downloadSongForComeFromImpl(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$downloadSong$11(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/tools/AudioOptionTool;->downloadSong2(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$downloadSong$7(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->downloadUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->mediaPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p0, v0, v1, v2, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->downloadSong(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private static synthetic lambda$downloadSong$8(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 3

    .line 1
    const-string v0, "https://pcs.baidu.com"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {p0}, Lcom/auraudio/music/tools/BdNetDiskUtil;->parseParamsFromUrl(Ljava/lang/String;)Ljava/util/Map;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "path"

    .line 14
    .line 15
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {p1}, Lcom/auraudio/music/tools/BdNetDiskUtil;->parseParamsFromUrl(Ljava/lang/String;)Ljava/util/Map;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    return p0

    .line 36
    :cond_0
    const-string v0, ".sharepoint.com"

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    return p0

    .line 49
    :cond_1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iget-object v0, v0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->defaultUrlPathCompare:Lcom/auraudio/music/dingfang/libdownload/Downloader$IUrlPathCompare;

    .line 54
    .line 55
    invoke-interface {v0, p0, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$IUrlPathCompare;->isSamePth(Ljava/lang/String;Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    return p0
.end method

.method private static synthetic lambda$downloadSong$9(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 3

    .line 1
    :try_start_0
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/auraudio/music/helpers/NetworkHelper;->checkInnerIP(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/helpers/NetworkHelper;->checkConnectedAvailable(Landroid/content/Context;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :catch_0
    move-exception p0

    .line 23
    goto/16 :goto_0

    .line 24
    .line 25
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/FileTools;->getInstance()Lcom/auraudio/music/tools/FileTools;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, p2, p1}, Lcom/auraudio/music/tools/FileTools;->downloadFileIsExist(Ljava/lang/String;Landroid/content/Context;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    const p0, 0x7f1302b8

    .line 36
    .line 37
    .line 38
    invoke-static {p1, p0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsUseNewDownloadManagerForDingFan()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_6

    .line 51
    .line 52
    invoke-static {p2}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->getDownloadPathForNetDisk(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    new-instance v0, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-static {v1}, Lh5/i;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v1, "/"

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    new-instance v2, Lcom/auraudio/music/tools/H;

    .line 85
    .line 86
    invoke-direct {v2}, Lcom/auraudio/music/tools/H;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1, p0, v0, p2, v2}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->checkExists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/dingfang/libdownload/Downloader$IUrlPathCompare;)Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_2

    .line 94
    .line 95
    const p0, 0x7f130229

    .line 96
    .line 97
    .line 98
    invoke-static {p1, p0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_2
    invoke-static {p0}, Lcom/auraudio/music/tools/UrlUtil;->getAuthorizationFromUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-virtual {v2, p0, v0, p2}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->download(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 119
    .line 120
    .line 121
    move-result p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 122
    const-string v2, "Authorization"

    .line 123
    .line 124
    if-nez p2, :cond_3

    .line 125
    .line 126
    :try_start_1
    invoke-virtual {p0, v2, v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 127
    .line 128
    .line 129
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->build()Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    new-instance p2, Lcom/auraudio/music/tools/AudioOptionTool$22;

    .line 134
    .line 135
    invoke-direct {p2}, Lcom/auraudio/music/tools/AudioOptionTool$22;-><init>()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0, p2}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->start(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;)I

    .line 139
    .line 140
    .line 141
    if-eqz p3, :cond_5

    .line 142
    .line 143
    invoke-virtual {p3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    const-string p2, ".cue"

    .line 148
    .line 149
    invoke-virtual {p0, p2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 150
    .line 151
    .line 152
    move-result p0

    .line 153
    if-eqz p0, :cond_5

    .line 154
    .line 155
    new-instance p0, Ljava/util/HashMap;

    .line 156
    .line 157
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 158
    .line 159
    .line 160
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 161
    .line 162
    .line 163
    move-result p2

    .line 164
    if-nez p2, :cond_4

    .line 165
    .line 166
    invoke-interface {p0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    :cond_4
    invoke-static {p3, p4, v0, p0}, Lcom/auraudio/music/tools/AudioOptionTool;->downloadMainAudioFile(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/lang/String;Ljava/util/Map;)I

    .line 170
    .line 171
    .line 172
    :cond_5
    const p0, 0x7f13062c

    .line 173
    .line 174
    .line 175
    invoke-static {p1, p0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    goto :goto_1

    .line 183
    :cond_6
    new-instance p3, Lh5/g;

    .line 184
    .line 185
    invoke-direct {p3}, Lh5/g;-><init>()V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p3, p3, p1, p0, p2}, Lh5/g;->c(Lh5/g;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 189
    .line 190
    .line 191
    goto :goto_1

    .line 192
    :goto_0
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 193
    .line 194
    .line 195
    :goto_1
    return-void
.end method

.method private static synthetic lambda$downloadSongForComeFromImpl2$12(Lcom/auraudio/music/smartplayer/event/ComeFrom;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 3

    .line 1
    const-string v0, "https://pcs.baidu.com"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/tools/BdNetDiskUtil;->parseParamsFromUrl(Ljava/lang/String;)Ljava/util/Map;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "path"

    .line 14
    .line 15
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {p2}, Lcom/auraudio/music/tools/BdNetDiskUtil;->parseParamsFromUrl(Ljava/lang/String;)Ljava/util/Map;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    return p0

    .line 36
    :cond_0
    const-string v0, ".sharepoint.com"

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    return p0

    .line 49
    :cond_1
    if-eqz p0, :cond_3

    .line 50
    .line 51
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->OneDrive2:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 52
    .line 53
    if-ne p0, v0, :cond_3

    .line 54
    .line 55
    const-string p0, "?"

    .line 56
    .line 57
    invoke-virtual {p1, p0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    const/4 v1, -0x1

    .line 62
    if-eq v0, v1, :cond_2

    .line 63
    .line 64
    invoke-virtual {p2, p0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    if-eq p0, v1, :cond_2

    .line 69
    .line 70
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p2, p0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    return p0

    .line 83
    :cond_2
    const/4 p0, 0x0

    .line 84
    return p0

    .line 85
    :cond_3
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    iget-object p0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->defaultUrlPathCompare:Lcom/auraudio/music/dingfang/libdownload/Downloader$IUrlPathCompare;

    .line 90
    .line 91
    invoke-interface {p0, p1, p2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$IUrlPathCompare;->isSamePth(Ljava/lang/String;Ljava/lang/String;)Z

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    return p0
.end method

.method private static synthetic lambda$downloadSongForComeFromImpl2$13(Landroid/content/Context;)V
    .locals 1

    .line 1
    const v0, 0x7f130229

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private static synthetic lambda$downloadSongForComeFromImpl2$14(Landroid/content/Context;)V
    .locals 1

    .line 1
    const v0, 0x7f130210

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private static synthetic lambda$downloadSongForComeFromImpl2$15(Landroid/content/Context;Ljava/lang/StringBuilder;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static synthetic lambda$initContentUI$2(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->cancel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$initContentUI$3(Ljava/lang/String;ZLcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;Landroid/content/Context;LP6/A;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/tools/AudioOptionTool$13;

    .line 6
    .line 7
    invoke-direct {v1, p2, p3, p4}, Lcom/auraudio/music/tools/AudioOptionTool$13;-><init>(Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;Landroid/content/Context;LP6/A;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, p0, p1, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->createPlaylist(Ljava/lang/String;ZLcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private static synthetic lambda$initContentUI$4(Landroid/widget/EditText;Landroid/content/Context;ZLcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;LP6/A;Landroid/view/View;)V
    .locals 6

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
    move-result-object v1

    .line 9
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-nez p0, :cond_2

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-static {v1}, Lcom/auraudio/music/tools/StringUtilities;->containsEmoji(Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    const p2, 0x7f130518

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/Thread;

    .line 48
    .line 49
    new-instance p5, Lcom/auraudio/music/tools/U;

    .line 50
    .line 51
    move-object v0, p5

    .line 52
    move v2, p2

    .line 53
    move-object v3, p3

    .line 54
    move-object v4, p1

    .line 55
    move-object v5, p4

    .line 56
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/tools/U;-><init>(Ljava/lang/String;ZLcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;Landroid/content/Context;LP6/A;)V

    .line 57
    .line 58
    .line 59
    invoke-direct {p0, p5}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_2
    :goto_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    const p2, 0x7f130338

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method private static synthetic lambda$showAddConfirmDialogIfNeeded$17(Ljava/util/List;)V
    .locals 3

    .line 1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-le v0, v2, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    if-eqz v0, :cond_1

    .line 13
    .line 14
    sput-boolean v2, Lcom/auraudio/music/tools/AudioOptionTool;->suspendTriggerSort:Z

    .line 15
    .line 16
    :cond_1
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Ljava/lang/String;

    .line 31
    .line 32
    :try_start_0
    invoke-static {v2}, Lcom/auraudio/music/tools/AudioOptionTool;->addSongListToDB(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :catchall_0
    nop

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    if-eqz v0, :cond_3

    .line 39
    .line 40
    sput-boolean v1, Lcom/auraudio/music/tools/AudioOptionTool;->suspendTriggerSort:Z

    .line 41
    .line 42
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->triggerSort()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 43
    .line 44
    .line 45
    :catchall_1
    :cond_3
    sput-boolean v1, Lcom/auraudio/music/tools/AudioOptionTool;->isBatchProcessing:Z

    .line 46
    .line 47
    new-instance p0, Lcom/auraudio/music/tools/V;

    .line 48
    .line 49
    invoke-direct {p0}, Lcom/auraudio/music/tools/V;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-static {p0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method private static synthetic lambda$showAddConfirmDialogIfNeeded$18(LP6/A;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    sput-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mAddToDbDialog:LP6/A;

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    sput-boolean p0, Lcom/auraudio/music/tools/AudioOptionTool;->isAddPromptShowing:Z

    .line 9
    .line 10
    sget-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->pendingAddQueue:Ljava/util/List;

    .line 11
    .line 12
    monitor-enter p0

    .line 13
    :try_start_0
    new-instance p1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {p1, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p0}, Ljava/util/List;->clear()V

    .line 19
    .line 20
    .line 21
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    const/4 p0, 0x1

    .line 23
    sput-boolean p0, Lcom/auraudio/music/tools/AudioOptionTool;->isBatchProcessing:Z

    .line 24
    .line 25
    new-instance p0, Ljava/lang/Thread;

    .line 26
    .line 27
    new-instance v0, Lcom/auraudio/music/tools/E;

    .line 28
    .line 29
    invoke-direct {v0, p1}, Lcom/auraudio/music/tools/E;-><init>(Ljava/util/List;)V

    .line 30
    .line 31
    .line 32
    invoke-direct {p0, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    throw p1
.end method

.method private static synthetic lambda$showAddConfirmDialogIfNeeded$19(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    sput-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mAddToDbDialog:LP6/A;

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    sput-boolean p0, Lcom/auraudio/music/tools/AudioOptionTool;->isAddPromptShowing:Z

    .line 9
    .line 10
    sget-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->pendingAddQueue:Ljava/util/List;

    .line 11
    .line 12
    monitor-enter p0

    .line 13
    :try_start_0
    invoke-interface {p0}, Ljava/util/List;->clear()V

    .line 14
    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw p1
.end method

.method private static synthetic lambda$showCharsetsDialog$21(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->style()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->style()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->albumArtist()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->albumArtist()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->addSongListToDBInBackground(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method private static synthetic lambda$showCharsetsDialog$22(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/app/Activity;LP6/n$d;)V
    .locals 4

    .line 1
    iget-object v0, p3, LP6/n$d;->b:Ljava/lang/String;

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
    new-instance v0, Lcom/auraudio/music/database/entity/local/AudioModel;

    .line 11
    .line 12
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/AudioModel;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p0, v0, Lcom/auraudio/music/database/entity/local/AudioModel;->uri:Ljava/lang/String;

    .line 16
    .line 17
    iget-object p3, p3, LP6/n$d;->b:Ljava/lang/String;

    .line 18
    .line 19
    iput-object p3, v0, Lcom/auraudio/music/database/entity/local/AudioModel;->metaEncoding:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {}, La5/d;->c()La5/d;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    invoke-virtual {p3, v0}, La5/d;->e(Lcom/auraudio/music/database/entity/local/AudioModel;)Lcom/auraudio/music/database/entity/local/AudioModel;

    .line 26
    .line 27
    .line 28
    new-instance p3, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 29
    .line 30
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Ljava/lang/String;

    .line 37
    .line 38
    invoke-direct {p3, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {p0}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->isSmbUri(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_5

    .line 50
    .line 51
    invoke-static {p0}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->isSmbProxyUrl(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_1

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_1
    invoke-static {}, La5/f;->e()La5/f;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v1, p0}, La5/f;->h(Ljava/lang/String;)Lcom/auraudio/music/database/entity/local/MetaMediaInfo;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-eqz p0, :cond_2

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->a()Lcom/hiby/music/sdk/MediaInfo;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    goto :goto_0

    .line 73
    :cond_2
    const/4 p0, 0x0

    .line 74
    :goto_0
    if-nez p0, :cond_3

    .line 75
    .line 76
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-interface {v0, p0}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfoSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    :cond_3
    if-nez p0, :cond_4

    .line 85
    .line 86
    new-instance p0, Ljava/lang/Exception;

    .line 87
    .line 88
    const-string p1, "targetMediaInfo is null"

    .line 89
    .line 90
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_4
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 98
    .line 99
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    sget-object v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 108
    .line 109
    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-direct {v0, p0, v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 114
    .line 115
    .line 116
    new-instance p0, Lcom/auraudio/music/tools/W;

    .line 117
    .line 118
    invoke-direct {p0, v0, p1, p3}, Lcom/auraudio/music/tools/W;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 119
    .line 120
    .line 121
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->getInstance()Lcom/auraudio/music/tools/AudioOptionTool;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->dismisSongInfoDialog()V

    .line 126
    .line 127
    .line 128
    :try_start_0
    invoke-static {p2, v0, p0}, Lcom/auraudio/music/tools/AudioOptionTool;->showSongInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/view/View$OnClickListener;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :catchall_0
    move-exception p0

    .line 133
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 134
    .line 135
    .line 136
    :goto_1
    return-void

    .line 137
    :cond_5
    :goto_2
    invoke-static {p0}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->getHttpProxyUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    const-string p1, "[common]"

    .line 142
    .line 143
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 144
    .line 145
    .line 146
    const-string p0, "\u6682\u4e0d\u652f\u6301smb\u7f16\u7801\u4fee\u6539"

    .line 147
    .line 148
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    return-void
.end method

.method private static synthetic lambda$showCreatePlaylistDialog$0()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->showSoftInputRunnable:Lcom/auraudio/music/tools/AudioOptionTool$ShowSoftInputRunnable;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-wide/16 v2, 0x1f4

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private static synthetic lambda$showCreatePlaylistDialog$1(Landroid/widget/EditText;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->showSoftInputRunnable:Lcom/auraudio/music/tools/AudioOptionTool$ShowSoftInputRunnable;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "input_method"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-virtual {v0, p0, v1}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method private static synthetic lambda$showSongInfo$23(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p0, Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->showCharsetsDialog(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static synthetic lambda$showSongInfo$24(Landroid/view/View$OnClickListener;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->getInstance()Lcom/auraudio/music/tools/AudioOptionTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/AudioOptionTool;->dismisSongInfoDialog()V

    .line 6
    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-interface {p0, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method private static synthetic lambda$showSongInfo$25(Landroid/view/View;)V
    .locals 0

    .line 1
    sget-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static synthetic lambda$showSongInfo$5(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p0, Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->showCharsetsDialog(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static synthetic lambda$showSongInfo$6(Landroid/view/View;)V
    .locals 0

    .line 1
    sget-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static synthetic lambda$static$20()V
    .locals 4

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LH4/D;

    .line 6
    .line 7
    sget-object v2, LH4/D;->l:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v3, -0x1

    .line 10
    invoke-direct {v1, v2, v3}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic m(Landroid/view/View$OnClickListener;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$showSongInfo$24(Landroid/view/View$OnClickListener;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic n(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$showAddConfirmDialogIfNeeded$18(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private notifyRemoveFromDB(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool;->mCabllbacks:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/auraudio/music/tools/AudioOptionTool$OnResult;

    .line 20
    .line 21
    invoke-interface {v1, p1}, Lcom/auraudio/music/tools/AudioOptionTool$OnResult;->removeFromDB(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method

.method public static notifySystemToScan(Ljava/lang/String;Landroid/content/Context;)V
    .locals 3

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "filePath==="

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Landroid/content/Intent;

    .line 24
    .line 25
    const-string v1, "android.intent.action.MEDIA_SCANNER_SCAN_FILE"

    .line 26
    .line 27
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v1, Ljava/io/File;

    .line 31
    .line 32
    invoke-direct {v1, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v1}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {v0, p0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public static synthetic o(Landroid/widget/EditText;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$showCreatePlaylistDialog$1(Landroid/widget/EditText;)V

    return-void
.end method

.method public static onConfigurationChanged(Landroid/content/res/Configuration;Landroid/content/Context;)V
    .locals 1

    .line 1
    sget-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    sget-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    .line 12
    .line 13
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 18
    .line 19
    invoke-static {p0, p1, v0}, Lcom/auraudio/music/tools/AudioOptionTool;->showSongInfo(ILandroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public static onEditTextTextChange(Landroid/widget/EditText;I)V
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
    invoke-static {v0}, Lcom/auraudio/music/tools/AudioOptionTool;->stringFilter(Ljava/lang/String;)Ljava/lang/String;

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
    invoke-static {v0}, Lcom/auraudio/music/tools/AudioOptionTool;->stringFilterInCreatePlaylist(Ljava/lang/String;)Ljava/lang/String;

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

.method public static synthetic p(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$downloadSong$7(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V

    return-void
.end method

.method public static playRamdomForFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)I
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    if-eqz p0, :cond_5

    .line 3
    .line 4
    if-eqz p1, :cond_5

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-gtz v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x1

    .line 14
    if-eq p2, v1, :cond_3

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    if-eq p2, v1, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->calculateAudioInfoPosition(Lcom/auraudio/music/smartplayer/medialist/MediaList;)I

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    if-eq p2, v0, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->playTrack(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 27
    .line 28
    .line 29
    :cond_2
    move v0, p2

    .line 30
    goto :goto_0

    .line 31
    :cond_3
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->calculateAudioFilePosition(Lcom/auraudio/music/smartplayer/medialist/MediaList;)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eq p1, v0, :cond_4

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->play(I)V

    .line 38
    .line 39
    .line 40
    :cond_4
    move v0, p1

    .line 41
    :cond_5
    :goto_0
    return v0
.end method

.method public static playRandomAllSongs(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-gtz v0, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

    .line 17
    .line 18
    if-nez v1, :cond_2

    .line 19
    .line 20
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 21
    .line 22
    if-nez v1, :cond_2

    .line 23
    .line 24
    return-void

    .line 25
    :cond_2
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 26
    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->playRandomForMediaFile(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_3
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->playRandomForNormal(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    return-void
.end method

.method private static playRandomForMediaFile(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->calculateAudioFilePosition(Lcom/auraudio/music/smartplayer/medialist/MediaList;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, -0x1

    .line 6
    if-eq p0, v0, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "media_explorer"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->hasFeature(Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->feature(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/Feature;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;->func()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->play(I)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method private static playRandomForNormal(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->calculateAudioInfoPosition(Lcom/auraudio/music/smartplayer/medialist/MediaList;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->play()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public static synthetic q(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$downloadSongForComeFromImpl2$13(Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic r(Landroid/widget/EditText;Landroid/content/Context;ZLcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$initContentUI$4(Landroid/widget/EditText;Landroid/content/Context;ZLcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static readableAudioQuality(I)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "2 "

    .line 2
    .line 3
    const-string v1, "3"

    .line 4
    .line 5
    const-string v2, "0"

    .line 6
    .line 7
    const-string v3, "1"

    .line 8
    .line 9
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    aget-object p0, v0, p0

    .line 14
    .line 15
    return-object p0
.end method

.method public static removeFromList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301f0

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Lcom/auraudio/music/tools/AudioOptionTool;->showLoaddingDialog(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 2
    new-instance p0, Ljava/lang/Thread;

    new-instance v0, Lcom/auraudio/music/tools/AudioOptionTool$14;

    invoke-direct {v0, p1, p2}, Lcom/auraudio/music/tools/AudioOptionTool$14;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    invoke-direct {p0, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 3
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public static removeFromList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;Z)V"
        }
    .end annotation

    .line 4
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    const v0, 0x7f1301f0

    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p3

    const/4 v0, 0x0

    invoke-static {p0, p3, v0}, Lcom/auraudio/music/tools/AudioOptionTool;->showLoaddingDialog(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 5
    new-instance p0, Ljava/lang/Thread;

    new-instance p3, Lcom/auraudio/music/tools/AudioOptionTool$15;

    invoke-direct {p3, p2, p1}, Lcom/auraudio/music/tools/AudioOptionTool$15;-><init>(Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    invoke-direct {p0, p3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 6
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public static synthetic s(Ljava/lang/String;ZLcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;Landroid/content/Context;LP6/A;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$initContentUI$3(Ljava/lang/String;ZLcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;Landroid/content/Context;LP6/A;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static saveFilePathToMetaed(Ljava/io/File;)V
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, Lcom/auraudio/music/database/entity/local/MetaFileModel;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/MetaFileModel;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    iput-object p0, v0, Lcom/auraudio/music/database/entity/local/MetaFileModel;->filePath:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {}, La5/g;->f()La5/g;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0, v0}, La5/g;->h(Lcom/auraudio/music/database/entity/local/MetaFileModel;)Lcom/auraudio/music/database/entity/local/MetaFileModel;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void
.end method

.method private static setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "\u3000"

    .line 10
    .line 11
    const-string v2, ""

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private static showAddConfirmDialogIfNeeded()V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-boolean v1, Lcom/auraudio/music/tools/AudioOptionTool;->isAddPromptShowing:Z

    .line 3
    .line 4
    if-nez v1, :cond_3

    .line 5
    .line 6
    sget-boolean v1, Lcom/auraudio/music/tools/AudioOptionTool;->isBatchProcessing:Z

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto/16 :goto_0

    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getTopActivity()Landroid/app/Activity;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_3

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    sget-object v2, Lcom/auraudio/music/tools/AudioOptionTool;->pendingAddQueue:Ljava/util/List;

    .line 26
    .line 27
    monitor-enter v2

    .line 28
    :try_start_0
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    if-nez v3, :cond_2

    .line 34
    .line 35
    return-void

    .line 36
    :cond_2
    sput-boolean v0, Lcom/auraudio/music/tools/AudioOptionTool;->isAddPromptShowing:Z

    .line 37
    .line 38
    new-instance v2, LP6/A;

    .line 39
    .line 40
    const v4, 0x7f140154

    .line 41
    .line 42
    .line 43
    const/16 v5, 0x63

    .line 44
    .line 45
    invoke-direct {v2, v1, v4, v5}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 46
    .line 47
    .line 48
    sput-object v2, Lcom/auraudio/music/tools/AudioOptionTool;->mAddToDbDialog:LP6/A;

    .line 49
    .line 50
    invoke-virtual {v2, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 51
    .line 52
    .line 53
    const v4, 0x7f0d00d4

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2, v4}, LP6/A;->o(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2}, LP6/A;->s()Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    const v5, 0x7f0a08fb

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    check-cast v5, Landroid/widget/TextView;

    .line 71
    .line 72
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    new-array v0, v0, [Ljava/lang/Object;

    .line 81
    .line 82
    const/4 v7, 0x0

    .line 83
    aput-object v6, v0, v7

    .line 84
    .line 85
    const/high16 v6, 0x7f110000

    .line 86
    .line 87
    invoke-virtual {v1, v6, v3, v0}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 92
    .line 93
    .line 94
    const v0, 0x7f0a08d1

    .line 95
    .line 96
    .line 97
    invoke-virtual {v4, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Landroid/widget/TextView;

    .line 102
    .line 103
    const v1, 0x7f0a08d2

    .line 104
    .line 105
    .line 106
    invoke-virtual {v4, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    check-cast v1, Landroid/widget/TextView;

    .line 111
    .line 112
    const v3, 0x7f13049c

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(I)V

    .line 116
    .line 117
    .line 118
    const v3, 0x7f1300ec

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(I)V

    .line 122
    .line 123
    .line 124
    new-instance v3, Lcom/auraudio/music/tools/K;

    .line 125
    .line 126
    invoke-direct {v3, v2}, Lcom/auraudio/music/tools/K;-><init>(LP6/A;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 130
    .line 131
    .line 132
    new-instance v0, Lcom/auraudio/music/tools/T;

    .line 133
    .line 134
    invoke-direct {v0, v2}, Lcom/auraudio/music/tools/T;-><init>(LP6/A;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2}, LP6/A;->show()V

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :catchall_0
    move-exception v0

    .line 145
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 146
    throw v0

    .line 147
    :cond_3
    :goto_0
    return-void
.end method

.method private static showAudioInfo(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;I)V
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v8

    .line 9
    const v1, 0x7f130737

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v9

    .line 16
    iget-object v4, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 17
    .line 18
    iget v5, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    .line 19
    .line 20
    iget-wide v6, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    .line 21
    .line 22
    move-object v1, p0

    .line 23
    move-object v2, p1

    .line 24
    move-object v3, v8

    .line 25
    invoke-static/range {v1 .. v7}, Lcom/auraudio/music/tools/AudioOptionTool;->initSampleRateShow(Landroid/content/Context;LP6/A;Landroid/view/View;Ljava/lang/String;IJ)V

    .line 26
    .line 27
    .line 28
    const p1, 0x7f0a05be

    .line 29
    .line 30
    .line 31
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Landroid/widget/TextView;

    .line 36
    .line 37
    new-instance v1, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const v2, 0x7f130635

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v2, ":"

    .line 53
    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 62
    .line 63
    .line 64
    const p1, 0x7f0a05bd

    .line 65
    .line 66
    .line 67
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Landroid/widget/TextView;

    .line 72
    .line 73
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->name:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 76
    .line 77
    .line 78
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/AudioOptionTool;->textViewCopyListener(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 79
    .line 80
    .line 81
    const p1, 0x7f0a0097

    .line 82
    .line 83
    .line 84
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    check-cast p1, Landroid/widget/TextView;

    .line 89
    .line 90
    new-instance v1, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 93
    .line 94
    .line 95
    const v3, 0x7f130012

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 113
    .line 114
    .line 115
    const p1, 0x7f0a007d

    .line 116
    .line 117
    .line 118
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p1, Landroid/widget/TextView;

    .line 123
    .line 124
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->album:Ljava/lang/String;

    .line 125
    .line 126
    const-string v3, ""

    .line 127
    .line 128
    if-eqz v1, :cond_0

    .line 129
    .line 130
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->filterAlbumSign(Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    iget-object v4, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->album:Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    if-nez v4, :cond_0

    .line 141
    .line 142
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->AlbumDBName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 143
    .line 144
    invoke-static {p0, v4}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v4

    .line 152
    if-eqz v4, :cond_1

    .line 153
    .line 154
    :cond_0
    move-object v1, v9

    .line 155
    :cond_1
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 156
    .line 157
    .line 158
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/AudioOptionTool;->textViewCopyListener(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 159
    .line 160
    .line 161
    const p1, 0x7f0a00ba

    .line 162
    .line 163
    .line 164
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    check-cast p1, Landroid/widget/TextView;

    .line 169
    .line 170
    new-instance v1, Ljava/lang/StringBuilder;

    .line 171
    .line 172
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 173
    .line 174
    .line 175
    const v4, 0x7f130013

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 193
    .line 194
    .line 195
    const p1, 0x7f0a00b9

    .line 196
    .line 197
    .line 198
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    check-cast p1, Landroid/widget/TextView;

    .line 203
    .line 204
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    .line 205
    .line 206
    if-eqz v1, :cond_3

    .line 207
    .line 208
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    if-nez v1, :cond_3

    .line 213
    .line 214
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 215
    .line 216
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    iget-object v4, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    .line 221
    .line 222
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    if-eqz v1, :cond_2

    .line 227
    .line 228
    goto :goto_0

    .line 229
    :cond_2
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    .line 230
    .line 231
    goto :goto_1

    .line 232
    :cond_3
    :goto_0
    move-object v1, v9

    .line 233
    :goto_1
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 234
    .line 235
    .line 236
    const p1, 0x7f0a0a3b

    .line 237
    .line 238
    .line 239
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    check-cast p1, Landroid/widget/TextView;

    .line 244
    .line 245
    new-instance v1, Ljava/lang/StringBuilder;

    .line 246
    .line 247
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 248
    .line 249
    .line 250
    const v4, 0x7f13001f

    .line 251
    .line 252
    .line 253
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v4

    .line 257
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 268
    .line 269
    .line 270
    const p1, 0x7f0a0a3a

    .line 271
    .line 272
    .line 273
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    check-cast p1, Landroid/widget/TextView;

    .line 278
    .line 279
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->year:Ljava/lang/String;

    .line 280
    .line 281
    if-eqz v1, :cond_5

    .line 282
    .line 283
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v1

    .line 287
    if-eqz v1, :cond_4

    .line 288
    .line 289
    goto :goto_2

    .line 290
    :cond_4
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->year:Ljava/lang/String;

    .line 291
    .line 292
    goto :goto_3

    .line 293
    :cond_5
    :goto_2
    move-object v1, v9

    .line 294
    :goto_3
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 295
    .line 296
    .line 297
    const p1, 0x7f0a0843

    .line 298
    .line 299
    .line 300
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 301
    .line 302
    .line 303
    move-result-object p1

    .line 304
    check-cast p1, Landroid/widget/TextView;

    .line 305
    .line 306
    new-instance v1, Ljava/lang/StringBuilder;

    .line 307
    .line 308
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 309
    .line 310
    .line 311
    const v4, 0x7f13001c

    .line 312
    .line 313
    .line 314
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v4

    .line 318
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 329
    .line 330
    .line 331
    const p1, 0x7f0a0841

    .line 332
    .line 333
    .line 334
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 335
    .line 336
    .line 337
    move-result-object p1

    .line 338
    check-cast p1, Landroid/widget/TextView;

    .line 339
    .line 340
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->style:Ljava/lang/String;

    .line 341
    .line 342
    if-eqz v1, :cond_7

    .line 343
    .line 344
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 345
    .line 346
    .line 347
    move-result v1

    .line 348
    if-nez v1, :cond_7

    .line 349
    .line 350
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->StyleDBNAME:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 351
    .line 352
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v1

    .line 356
    iget-object v4, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->style:Ljava/lang/String;

    .line 357
    .line 358
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v1

    .line 362
    if-eqz v1, :cond_6

    .line 363
    .line 364
    goto :goto_4

    .line 365
    :cond_6
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->style:Ljava/lang/String;

    .line 366
    .line 367
    goto :goto_5

    .line 368
    :cond_7
    :goto_4
    move-object v1, v9

    .line 369
    :goto_5
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 370
    .line 371
    .line 372
    const p1, 0x7f0a0493

    .line 373
    .line 374
    .line 375
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 376
    .line 377
    .line 378
    move-result-object p1

    .line 379
    check-cast p1, Landroid/widget/TextView;

    .line 380
    .line 381
    new-instance v1, Ljava/lang/StringBuilder;

    .line 382
    .line 383
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 384
    .line 385
    .line 386
    const v4, 0x7f13001d

    .line 387
    .line 388
    .line 389
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v4

    .line 393
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 394
    .line 395
    .line 396
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 397
    .line 398
    .line 399
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 404
    .line 405
    .line 406
    const p1, 0x7f0a0492

    .line 407
    .line 408
    .line 409
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 410
    .line 411
    .line 412
    move-result-object p1

    .line 413
    check-cast p1, Landroid/widget/TextView;

    .line 414
    .line 415
    iget v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->length:I

    .line 416
    .line 417
    int-to-long v4, v1

    .line 418
    invoke-static {v4, v5}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 423
    .line 424
    .line 425
    const p1, 0x7f0a07c4

    .line 426
    .line 427
    .line 428
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 429
    .line 430
    .line 431
    move-result-object p1

    .line 432
    check-cast p1, Landroid/widget/TextView;

    .line 433
    .line 434
    new-instance v1, Ljava/lang/StringBuilder;

    .line 435
    .line 436
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 437
    .line 438
    .line 439
    const v4, 0x7f13001b

    .line 440
    .line 441
    .line 442
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v4

    .line 446
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 447
    .line 448
    .line 449
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 450
    .line 451
    .line 452
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 457
    .line 458
    .line 459
    const p1, 0x7f0a07c3

    .line 460
    .line 461
    .line 462
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 463
    .line 464
    .line 465
    move-result-object p1

    .line 466
    check-cast p1, Landroid/widget/TextView;

    .line 467
    .line 468
    new-instance v1, Ljava/text/DecimalFormat;

    .line 469
    .line 470
    const-string v4, "#0.00"

    .line 471
    .line 472
    invoke-direct {v1, v4}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 473
    .line 474
    .line 475
    iget-wide v4, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->size:J

    .line 476
    .line 477
    const-wide/16 v6, 0x0

    .line 478
    .line 479
    cmp-long v10, v4, v6

    .line 480
    .line 481
    if-nez v10, :cond_8

    .line 482
    .line 483
    move-object v1, v9

    .line 484
    goto :goto_6

    .line 485
    :cond_8
    long-to-float v4, v4

    .line 486
    const/high16 v5, 0x44800000    # 1024.0f

    .line 487
    .line 488
    div-float/2addr v4, v5

    .line 489
    div-float/2addr v4, v5

    .line 490
    float-to-double v4, v4

    .line 491
    invoke-virtual {v1, v4, v5}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object v1

    .line 495
    new-instance v4, Ljava/lang/StringBuilder;

    .line 496
    .line 497
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 498
    .line 499
    .line 500
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 501
    .line 502
    .line 503
    const-string v1, " MB"

    .line 504
    .line 505
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 506
    .line 507
    .line 508
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object v1

    .line 512
    :goto_6
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 513
    .line 514
    .line 515
    const p1, 0x7f0a00e9

    .line 516
    .line 517
    .line 518
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 519
    .line 520
    .line 521
    move-result-object p1

    .line 522
    check-cast p1, Landroid/widget/TextView;

    .line 523
    .line 524
    new-instance v1, Ljava/lang/StringBuilder;

    .line 525
    .line 526
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 527
    .line 528
    .line 529
    const v4, 0x7f1300cf

    .line 530
    .line 531
    .line 532
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 533
    .line 534
    .line 535
    move-result-object v4

    .line 536
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 537
    .line 538
    .line 539
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 540
    .line 541
    .line 542
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object v1

    .line 546
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 547
    .line 548
    .line 549
    const p1, 0x7f0a00e7

    .line 550
    .line 551
    .line 552
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 553
    .line 554
    .line 555
    move-result-object p1

    .line 556
    check-cast p1, Landroid/widget/TextView;

    .line 557
    .line 558
    new-instance v1, Ljava/lang/StringBuilder;

    .line 559
    .line 560
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 561
    .line 562
    .line 563
    iget-wide v4, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->bitRate:J

    .line 564
    .line 565
    const-wide/16 v6, 0x3e8

    .line 566
    .line 567
    div-long/2addr v4, v6

    .line 568
    invoke-virtual {v1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 569
    .line 570
    .line 571
    const-string v4, " kbps"

    .line 572
    .line 573
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 574
    .line 575
    .line 576
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 577
    .line 578
    .line 579
    move-result-object v1

    .line 580
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 581
    .line 582
    .line 583
    const p1, 0x7f0a0755

    .line 584
    .line 585
    .line 586
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 587
    .line 588
    .line 589
    move-result-object p1

    .line 590
    check-cast p1, Landroid/widget/TextView;

    .line 591
    .line 592
    new-instance v1, Ljava/lang/StringBuilder;

    .line 593
    .line 594
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 595
    .line 596
    .line 597
    const v4, 0x7f130014

    .line 598
    .line 599
    .line 600
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 601
    .line 602
    .line 603
    move-result-object v4

    .line 604
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 605
    .line 606
    .line 607
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 608
    .line 609
    .line 610
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 611
    .line 612
    .line 613
    move-result-object v1

    .line 614
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 615
    .line 616
    .line 617
    const p1, 0x7f0a0754

    .line 618
    .line 619
    .line 620
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 621
    .line 622
    .line 623
    move-result-object p1

    .line 624
    check-cast p1, Landroid/widget/TextView;

    .line 625
    .line 626
    new-instance v1, Ljava/lang/StringBuilder;

    .line 627
    .line 628
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 629
    .line 630
    .line 631
    iget v4, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 632
    .line 633
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 634
    .line 635
    .line 636
    iget v4, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 637
    .line 638
    const/4 v5, 0x1

    .line 639
    if-le v4, v5, :cond_9

    .line 640
    .line 641
    const-string v4, " bits"

    .line 642
    .line 643
    goto :goto_7

    .line 644
    :cond_9
    const-string v4, " bit"

    .line 645
    .line 646
    :goto_7
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 647
    .line 648
    .line 649
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    move-result-object v1

    .line 653
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 654
    .line 655
    .line 656
    const p1, 0x7f0a0165

    .line 657
    .line 658
    .line 659
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 660
    .line 661
    .line 662
    move-result-object p1

    .line 663
    check-cast p1, Landroid/widget/TextView;

    .line 664
    .line 665
    new-instance v1, Ljava/lang/StringBuilder;

    .line 666
    .line 667
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 668
    .line 669
    .line 670
    const v4, 0x7f130015

    .line 671
    .line 672
    .line 673
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 674
    .line 675
    .line 676
    move-result-object v4

    .line 677
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 678
    .line 679
    .line 680
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 681
    .line 682
    .line 683
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 684
    .line 685
    .line 686
    move-result-object v1

    .line 687
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 688
    .line 689
    .line 690
    const p1, 0x7f0a015e

    .line 691
    .line 692
    .line 693
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 694
    .line 695
    .line 696
    move-result-object p1

    .line 697
    check-cast p1, Landroid/widget/TextView;

    .line 698
    .line 699
    new-instance v1, Ljava/lang/StringBuilder;

    .line 700
    .line 701
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 702
    .line 703
    .line 704
    iget v4, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->channel:I

    .line 705
    .line 706
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 707
    .line 708
    .line 709
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 710
    .line 711
    .line 712
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 713
    .line 714
    .line 715
    move-result-object v1

    .line 716
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 717
    .line 718
    .line 719
    const p1, 0x7f0a0659

    .line 720
    .line 721
    .line 722
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 723
    .line 724
    .line 725
    move-result-object p1

    .line 726
    check-cast p1, Landroid/widget/TextView;

    .line 727
    .line 728
    new-instance v1, Ljava/lang/StringBuilder;

    .line 729
    .line 730
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 731
    .line 732
    .line 733
    const v4, 0x7f13001a

    .line 734
    .line 735
    .line 736
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 737
    .line 738
    .line 739
    move-result-object v4

    .line 740
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 741
    .line 742
    .line 743
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 744
    .line 745
    .line 746
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 747
    .line 748
    .line 749
    move-result-object v1

    .line 750
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 751
    .line 752
    .line 753
    const p1, 0x7f0a0657

    .line 754
    .line 755
    .line 756
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 757
    .line 758
    .line 759
    move-result-object p1

    .line 760
    check-cast p1, Landroid/widget/TextView;

    .line 761
    .line 762
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 763
    .line 764
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 765
    .line 766
    .line 767
    move-result v4

    .line 768
    if-nez v4, :cond_a

    .line 769
    .line 770
    const-string v4, "http://127.0.0.1"

    .line 771
    .line 772
    invoke-virtual {v1, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 773
    .line 774
    .line 775
    move-result v4

    .line 776
    if-eqz v4, :cond_a

    .line 777
    .line 778
    const-string v4, "?path="

    .line 779
    .line 780
    invoke-virtual {v1, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 781
    .line 782
    .line 783
    move-result v4

    .line 784
    if-eqz v4, :cond_a

    .line 785
    .line 786
    goto :goto_8

    .line 787
    :cond_a
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 788
    .line 789
    .line 790
    move-result v4

    .line 791
    if-nez v4, :cond_b

    .line 792
    .line 793
    const-string v4, "http"

    .line 794
    .line 795
    invoke-virtual {v1, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 796
    .line 797
    .line 798
    move-result v4

    .line 799
    if-eqz v4, :cond_b

    .line 800
    .line 801
    move-object v1, v9

    .line 802
    :cond_b
    :goto_8
    invoke-static {v1, v9}, Lcom/auraudio/music/tools/AudioOptionTool;->checkShowPath(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 803
    .line 804
    .line 805
    move-result-object v1

    .line 806
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 807
    .line 808
    .line 809
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/AudioOptionTool;->textViewCopyListener(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 810
    .line 811
    .line 812
    const p0, 0x7f0a01b2

    .line 813
    .line 814
    .line 815
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 816
    .line 817
    .line 818
    move-result-object p0

    .line 819
    check-cast p0, Landroid/widget/TextView;

    .line 820
    .line 821
    const/16 p1, 0x8

    .line 822
    .line 823
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 824
    .line 825
    .line 826
    const p0, 0x7f0a08be

    .line 827
    .line 828
    .line 829
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 830
    .line 831
    .line 832
    move-result-object p0

    .line 833
    check-cast p0, Landroid/widget/TextView;

    .line 834
    .line 835
    new-instance p1, Ljava/lang/StringBuilder;

    .line 836
    .line 837
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 838
    .line 839
    .line 840
    const v1, 0x7f1306ed

    .line 841
    .line 842
    .line 843
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 844
    .line 845
    .line 846
    move-result-object v1

    .line 847
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 848
    .line 849
    .line 850
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 851
    .line 852
    .line 853
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 854
    .line 855
    .line 856
    move-result-object p1

    .line 857
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 858
    .line 859
    .line 860
    const p0, 0x7f0a08bd

    .line 861
    .line 862
    .line 863
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 864
    .line 865
    .line 866
    move-result-object p0

    .line 867
    check-cast p0, Landroid/widget/TextView;

    .line 868
    .line 869
    new-instance p1, Ljava/lang/StringBuilder;

    .line 870
    .line 871
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 872
    .line 873
    .line 874
    iget v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->trackno:I

    .line 875
    .line 876
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 877
    .line 878
    .line 879
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 880
    .line 881
    .line 882
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 883
    .line 884
    .line 885
    move-result-object p1

    .line 886
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 887
    .line 888
    .line 889
    const p0, 0x7f0a0265

    .line 890
    .line 891
    .line 892
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 893
    .line 894
    .line 895
    move-result-object p0

    .line 896
    check-cast p0, Landroid/widget/TextView;

    .line 897
    .line 898
    new-instance p1, Ljava/lang/StringBuilder;

    .line 899
    .line 900
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 901
    .line 902
    .line 903
    const v1, 0x7f130202

    .line 904
    .line 905
    .line 906
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 907
    .line 908
    .line 909
    move-result-object v1

    .line 910
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 911
    .line 912
    .line 913
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 914
    .line 915
    .line 916
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 917
    .line 918
    .line 919
    move-result-object p1

    .line 920
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 921
    .line 922
    .line 923
    const p0, 0x7f0a0264

    .line 924
    .line 925
    .line 926
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 927
    .line 928
    .line 929
    move-result-object p0

    .line 930
    check-cast p0, Landroid/widget/TextView;

    .line 931
    .line 932
    new-instance p1, Ljava/lang/StringBuilder;

    .line 933
    .line 934
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 935
    .line 936
    .line 937
    iget v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->diskno:I

    .line 938
    .line 939
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 940
    .line 941
    .line 942
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 943
    .line 944
    .line 945
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 946
    .line 947
    .line 948
    move-result-object p1

    .line 949
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 950
    .line 951
    .line 952
    const p0, 0x7f0a067d

    .line 953
    .line 954
    .line 955
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 956
    .line 957
    .line 958
    move-result-object p0

    .line 959
    check-cast p0, Landroid/widget/TextView;

    .line 960
    .line 961
    new-instance p1, Ljava/lang/StringBuilder;

    .line 962
    .line 963
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 964
    .line 965
    .line 966
    const v1, 0x7f130496

    .line 967
    .line 968
    .line 969
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 970
    .line 971
    .line 972
    move-result-object v1

    .line 973
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 974
    .line 975
    .line 976
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 977
    .line 978
    .line 979
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 980
    .line 981
    .line 982
    move-result-object p1

    .line 983
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 984
    .line 985
    .line 986
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 987
    .line 988
    .line 989
    const p0, 0x7f0a00a2

    .line 990
    .line 991
    .line 992
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 993
    .line 994
    .line 995
    move-result-object p0

    .line 996
    check-cast p0, Landroid/widget/TextView;

    .line 997
    .line 998
    invoke-static {p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 999
    .line 1000
    .line 1001
    move-result-object p1

    .line 1002
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1003
    .line 1004
    .line 1005
    const p0, 0x7f0a0832

    .line 1006
    .line 1007
    .line 1008
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 1009
    .line 1010
    .line 1011
    move-result-object p0

    .line 1012
    check-cast p0, Landroid/widget/TextView;

    .line 1013
    .line 1014
    new-instance p1, Ljava/lang/StringBuilder;

    .line 1015
    .line 1016
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 1017
    .line 1018
    .line 1019
    const p3, 0x7f13065c

    .line 1020
    .line 1021
    .line 1022
    invoke-virtual {v0, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 1023
    .line 1024
    .line 1025
    move-result-object p3

    .line 1026
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1027
    .line 1028
    .line 1029
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1030
    .line 1031
    .line 1032
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1033
    .line 1034
    .line 1035
    move-result-object p1

    .line 1036
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1037
    .line 1038
    .line 1039
    const p0, 0x7f0a0831

    .line 1040
    .line 1041
    .line 1042
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 1043
    .line 1044
    .line 1045
    move-result-object p0

    .line 1046
    check-cast p0, Landroid/widget/TextView;

    .line 1047
    .line 1048
    iget p1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->startLocation:I

    .line 1049
    .line 1050
    int-to-long v3, p1

    .line 1051
    invoke-static {v3, v4}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 1052
    .line 1053
    .line 1054
    move-result-object p1

    .line 1055
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1056
    .line 1057
    .line 1058
    const p0, 0x7f0a06c9

    .line 1059
    .line 1060
    .line 1061
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 1062
    .line 1063
    .line 1064
    move-result-object p0

    .line 1065
    check-cast p0, Landroid/widget/TextView;

    .line 1066
    .line 1067
    new-instance p1, Ljava/lang/StringBuilder;

    .line 1068
    .line 1069
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 1070
    .line 1071
    .line 1072
    const p3, 0x7f130563

    .line 1073
    .line 1074
    .line 1075
    invoke-virtual {v0, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 1076
    .line 1077
    .line 1078
    move-result-object p3

    .line 1079
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1080
    .line 1081
    .line 1082
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1083
    .line 1084
    .line 1085
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1086
    .line 1087
    .line 1088
    move-result-object p1

    .line 1089
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1090
    .line 1091
    .line 1092
    const p0, 0x7f0a06c8

    .line 1093
    .line 1094
    .line 1095
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 1096
    .line 1097
    .line 1098
    move-result-object p0

    .line 1099
    check-cast p0, Landroid/widget/TextView;

    .line 1100
    .line 1101
    iget p1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->quality:I

    .line 1102
    .line 1103
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->readableAudioQuality(I)Ljava/lang/String;

    .line 1104
    .line 1105
    .line 1106
    move-result-object p1

    .line 1107
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1108
    .line 1109
    .line 1110
    const p0, 0x7f0a007f

    .line 1111
    .line 1112
    .line 1113
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 1114
    .line 1115
    .line 1116
    move-result-object p0

    .line 1117
    check-cast p0, Landroid/widget/TextView;

    .line 1118
    .line 1119
    new-instance p1, Ljava/lang/StringBuilder;

    .line 1120
    .line 1121
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 1122
    .line 1123
    .line 1124
    const p3, 0x7f130066

    .line 1125
    .line 1126
    .line 1127
    invoke-virtual {v0, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 1128
    .line 1129
    .line 1130
    move-result-object p3

    .line 1131
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1132
    .line 1133
    .line 1134
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1135
    .line 1136
    .line 1137
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1138
    .line 1139
    .line 1140
    move-result-object p1

    .line 1141
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1142
    .line 1143
    .line 1144
    const p0, 0x7f0a007e

    .line 1145
    .line 1146
    .line 1147
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 1148
    .line 1149
    .line 1150
    move-result-object p0

    .line 1151
    check-cast p0, Landroid/widget/TextView;

    .line 1152
    .line 1153
    const-string p1, "sDefaultsAlbumArtistName"

    .line 1154
    .line 1155
    iget-object p3, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->albumArtist:Ljava/lang/String;

    .line 1156
    .line 1157
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1158
    .line 1159
    .line 1160
    move-result p1

    .line 1161
    if-eqz p1, :cond_c

    .line 1162
    .line 1163
    goto :goto_9

    .line 1164
    :cond_c
    iget-object v9, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->albumArtist:Ljava/lang/String;

    .line 1165
    .line 1166
    :goto_9
    invoke-virtual {p0, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1167
    .line 1168
    .line 1169
    return-void
.end method

.method private static showAudioInfoForMediaInfo(Landroid/content/Context;LP6/A;Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)V
    .locals 10

    .line 2
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    if-eqz v0, :cond_0

    const-string v1, "universal"

    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 3
    :cond_0
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 4
    :cond_1
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    const v1, 0x7f1301d7

    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    if-nez v0, :cond_3

    .line 5
    :cond_2
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 6
    :cond_3
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    const v1, 0x7f1301d8

    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    if-nez v0, :cond_5

    .line 7
    :cond_4
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 8
    :cond_5
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    const v1, 0x7f1301d6

    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    if-nez v0, :cond_7

    .line 9
    :cond_6
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->albumArtist()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 10
    :cond_7
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    const v1, 0x7f1301d9

    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    if-nez v0, :cond_9

    .line 11
    :cond_8
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->style()Ljava/lang/String;

    move-result-object p3

    iput-object p3, p2, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 12
    :cond_9
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    .line 13
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    move-result-object v7

    const v0, 0x7f130737

    .line 14
    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v8

    .line 15
    iget-object v3, p2, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    iget v4, p2, Lcom/hiby/music/sdk/MediaInfo;->saFormat:I

    iget-wide v5, p2, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    move-object v0, p0

    move-object v1, p1

    move-object v2, v7

    invoke-static/range {v0 .. v6}, Lcom/auraudio/music/tools/AudioOptionTool;->initSampleRateShow(Landroid/content/Context;LP6/A;Landroid/view/View;Ljava/lang/String;IJ)V

    const p1, 0x7f0a05be

    .line 16
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const v1, 0x7f130635

    invoke-virtual {p3, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p1, 0x7f0a05bd

    .line 19
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 20
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/AudioOptionTool;->textViewCopyListener(Landroid/widget/TextView;Landroid/content/Context;)V

    const p1, 0x7f0a0097

    .line 22
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 23
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const v2, 0x7f130012

    invoke-virtual {p3, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 24
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p1, 0x7f0a007d

    .line 25
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 26
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    const-string v2, ""

    if-eqz v0, :cond_a

    .line 27
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->filterAlbumSign(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 28
    iget-object v3, p2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 29
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a

    sget-object v3, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->AlbumDBName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 30
    invoke-static {p0, v3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    move-result-object v3

    .line 31
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    :cond_a
    move-object v0, v8

    .line 32
    :cond_b
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/AudioOptionTool;->textViewCopyListener(Landroid/widget/TextView;Landroid/content/Context;)V

    const p1, 0x7f0a00ba

    .line 34
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const v3, 0x7f130013

    invoke-virtual {p3, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 36
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p1, 0x7f0a00b9

    .line 37
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 38
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    if-eqz v0, :cond_d

    .line 39
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d

    sget-object v0, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 40
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    move-result-object v0

    iget-object v3, p2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 41
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    goto :goto_0

    :cond_c
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    goto :goto_1

    :cond_d
    :goto_0
    move-object v0, v8

    .line 42
    :goto_1
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p1, 0x7f0a0a3b

    .line 43
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 44
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const v3, 0x7f13001f

    invoke-virtual {p3, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 45
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p1, 0x7f0a0a3a

    .line 46
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 47
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    if-eqz v0, :cond_f

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_e

    goto :goto_2

    :cond_e
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    goto :goto_3

    :cond_f
    :goto_2
    move-object v0, v8

    .line 48
    :goto_3
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p1, 0x7f0a0843

    .line 49
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 50
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const v3, 0x7f13001c

    invoke-virtual {p3, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 51
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p1, 0x7f0a0841

    .line 52
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 53
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    if-eqz v0, :cond_11

    .line 54
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_11

    sget-object v0, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->StyleDBNAME:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 55
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    move-result-object v0

    iget-object v3, p2, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 56
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_10

    goto :goto_4

    :cond_10
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    goto :goto_5

    :cond_11
    :goto_4
    move-object v0, v8

    .line 57
    :goto_5
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p1, 0x7f0a0493

    .line 58
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 59
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const v3, 0x7f13001d

    invoke-virtual {p3, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 60
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p1, 0x7f0a0492

    .line 61
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 62
    iget v0, p2, Lcom/hiby/music/sdk/MediaInfo;->length:I

    int-to-long v3, v0

    invoke-static {v3, v4}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p1, 0x7f0a07c4

    .line 63
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 64
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const v3, 0x7f13001b

    invoke-virtual {p3, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 65
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p1, 0x7f0a07c3

    .line 66
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 67
    new-instance v0, Ljava/text/DecimalFormat;

    const-string v3, "#0.00"

    invoke-direct {v0, v3}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 68
    iget-wide v3, p2, Lcom/hiby/music/sdk/MediaInfo;->size:J

    const-wide/16 v5, 0x0

    cmp-long v9, v3, v5

    if-nez v9, :cond_12

    move-object v0, v8

    goto :goto_6

    :cond_12
    long-to-float v3, v3

    const/high16 v4, 0x44800000    # 1024.0f

    div-float/2addr v3, v4

    div-float/2addr v3, v4

    float-to-double v3, v3

    .line 69
    invoke-virtual {v0, v3, v4}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    move-result-object v0

    .line 70
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " MB"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 71
    :goto_6
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p1, 0x7f0a00e9

    .line 72
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 73
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const v3, 0x7f1300cf

    invoke-virtual {p3, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 74
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p1, 0x7f0a00e7

    .line 75
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 76
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-wide v3, p2, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    const-wide/16 v5, 0x3e8

    div-long/2addr v3, v5

    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v3, " kbps"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p1, 0x7f0a0755

    .line 77
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 78
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const v3, 0x7f130014

    invoke-virtual {p3, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 79
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p1, 0x7f0a0754

    .line 80
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 81
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget v3, p2, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    iget v3, p2, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    const/4 v4, 0x1

    if-le v3, v4, :cond_13

    const-string v3, " bits"

    goto :goto_7

    :cond_13
    const-string v3, " bit"

    :goto_7
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p1, 0x7f0a0165

    .line 82
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 83
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const v3, 0x7f130015

    invoke-virtual {p3, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 84
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p1, 0x7f0a015e

    .line 85
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 86
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget v3, p2, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p1, 0x7f0a0659

    .line 87
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 88
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const v3, 0x7f13001a

    invoke-virtual {p3, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 89
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p1, 0x7f0a0657

    .line 90
    invoke-virtual {v7, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 91
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 92
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_14

    const-string v3, "http"

    invoke-virtual {v0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_14

    move-object v0, v8

    .line 93
    :cond_14
    invoke-static {v0, v8}, Lcom/auraudio/music/tools/AudioOptionTool;->checkShowPath(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 94
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/AudioOptionTool;->textViewCopyListener(Landroid/widget/TextView;Landroid/content/Context;)V

    const p0, 0x7f0a01b2

    .line 95
    invoke-virtual {v7, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    const/16 p1, 0x8

    .line 96
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    const p0, 0x7f0a08be

    .line 97
    invoke-virtual {v7, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 98
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const v0, 0x7f1306ed

    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 99
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a08bd

    .line 100
    invoke-virtual {v7, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 101
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget v0, p2, Lcom/hiby/music/sdk/MediaInfo;->trackNo:I

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0265

    .line 102
    invoke-virtual {v7, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 103
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const v0, 0x7f130202

    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 104
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a0264

    .line 105
    invoke-virtual {v7, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 106
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget v0, p2, Lcom/hiby/music/sdk/MediaInfo;->diskNo:I

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a067d

    .line 107
    invoke-virtual {v7, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 108
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const v0, 0x7f130496

    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 109
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a00a2

    .line 110
    invoke-virtual {v7, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    if-gez p4, :cond_15

    const/4 p4, 0x0

    .line 111
    :cond_15
    invoke-static {p4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0832

    .line 112
    invoke-virtual {v7, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 113
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const p4, 0x7f13065c

    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 114
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a0831

    .line 115
    invoke-virtual {v7, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 116
    iget p1, p2, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    int-to-long v2, p1

    invoke-static {v2, v3}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a06c9

    .line 117
    invoke-virtual {v7, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 118
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const p4, 0x7f130563

    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 119
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a06c8

    .line 120
    invoke-virtual {v7, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 121
    iget p1, p2, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->readableAudioQuality(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a007f

    .line 122
    invoke-virtual {v7, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 123
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const p4, 0x7f130066

    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 124
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a007e

    .line 125
    invoke-virtual {v7, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 126
    iget-object p1, p2, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    if-nez p1, :cond_16

    goto :goto_8

    :cond_16
    move-object v8, p1

    :goto_8
    invoke-virtual {p0, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private static showAudioInfoForMediaInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Landroid/content/Context;LP6/A;I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->getInstance()Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/tools/AudioOptionTool$20;

    invoke-direct {v1, p2, p3, p0, p4}, Lcom/auraudio/music/tools/AudioOptionTool$20;-><init>(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)V

    invoke-virtual {v0, p0, p1, v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->getOnlineAudioMeta(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;)V

    return-void
.end method

.method private static showAudioInfoForQobuz(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v8

    .line 9
    const v1, 0x7f130737

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v9

    .line 16
    move-object v10, p2

    .line 17
    check-cast v10, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    .line 18
    .line 19
    iget-object v4, p3, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 20
    .line 21
    iget v5, p3, Lcom/hiby/music/sdk/MediaInfo;->saFormat:I

    .line 22
    .line 23
    iget-wide v6, p3, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 24
    .line 25
    move-object v1, p0

    .line 26
    move-object v2, p1

    .line 27
    move-object v3, v8

    .line 28
    invoke-static/range {v1 .. v7}, Lcom/auraudio/music/tools/AudioOptionTool;->initSampleRateShow(Landroid/content/Context;LP6/A;Landroid/view/View;Ljava/lang/String;IJ)V

    .line 29
    .line 30
    .line 31
    const p1, 0x7f0a05be

    .line 32
    .line 33
    .line 34
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Landroid/widget/TextView;

    .line 39
    .line 40
    new-instance v1, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    const v2, 0x7f130635

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v2, ":"

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 68
    .line 69
    .line 70
    const p1, 0x7f0a05bd

    .line 71
    .line 72
    .line 73
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Landroid/widget/TextView;

    .line 78
    .line 79
    iget-object v1, v10, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->name:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    .line 83
    .line 84
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/AudioOptionTool;->textViewCopyListener(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 85
    .line 86
    .line 87
    const p1, 0x7f0a0097

    .line 88
    .line 89
    .line 90
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Landroid/widget/TextView;

    .line 95
    .line 96
    new-instance v1, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    .line 100
    .line 101
    const v3, 0x7f130012

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 119
    .line 120
    .line 121
    const p1, 0x7f0a007d

    .line 122
    .line 123
    .line 124
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    check-cast p1, Landroid/widget/TextView;

    .line 129
    .line 130
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    const-string v3, ""

    .line 135
    .line 136
    if-eqz v1, :cond_0

    .line 137
    .line 138
    iget-object v1, v10, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->album:Ljava/lang/String;

    .line 139
    .line 140
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->filterAlbumSign(Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    iget-object v4, v10, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->album:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    if-nez v4, :cond_0

    .line 151
    .line 152
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->AlbumDBName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 153
    .line 154
    invoke-static {p0, v4}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v4

    .line 162
    if-eqz v4, :cond_1

    .line 163
    .line 164
    :cond_0
    move-object v1, v9

    .line 165
    :cond_1
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 166
    .line 167
    .line 168
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/AudioOptionTool;->textViewCopyListener(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 169
    .line 170
    .line 171
    const p1, 0x7f0a00ba

    .line 172
    .line 173
    .line 174
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    check-cast p1, Landroid/widget/TextView;

    .line 179
    .line 180
    new-instance v1, Ljava/lang/StringBuilder;

    .line 181
    .line 182
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 183
    .line 184
    .line 185
    const v4, 0x7f130013

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 203
    .line 204
    .line 205
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 206
    .line 207
    .line 208
    const p1, 0x7f0a00b9

    .line 209
    .line 210
    .line 211
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    check-cast p1, Landroid/widget/TextView;

    .line 216
    .line 217
    iget-object v1, v10, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->artist:Ljava/lang/String;

    .line 218
    .line 219
    if-eqz v1, :cond_3

    .line 220
    .line 221
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-nez v1, :cond_3

    .line 226
    .line 227
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 228
    .line 229
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p2

    .line 237
    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result p2

    .line 241
    if-eqz p2, :cond_2

    .line 242
    .line 243
    goto :goto_0

    .line 244
    :cond_2
    iget-object p2, v10, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->artist:Ljava/lang/String;

    .line 245
    .line 246
    goto :goto_1

    .line 247
    :cond_3
    :goto_0
    move-object p2, v9

    .line 248
    :goto_1
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 249
    .line 250
    .line 251
    const p1, 0x7f0a0a3b

    .line 252
    .line 253
    .line 254
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    check-cast p1, Landroid/widget/TextView;

    .line 259
    .line 260
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 261
    .line 262
    .line 263
    move-result-object p2

    .line 264
    check-cast p2, Landroid/view/View;

    .line 265
    .line 266
    const/16 v1, 0x8

    .line 267
    .line 268
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 269
    .line 270
    .line 271
    new-instance p2, Ljava/lang/StringBuilder;

    .line 272
    .line 273
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 274
    .line 275
    .line 276
    const v4, 0x7f13001f

    .line 277
    .line 278
    .line 279
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v4

    .line 283
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object p2

    .line 293
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 294
    .line 295
    .line 296
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 297
    .line 298
    .line 299
    const p1, 0x7f0a0a3a

    .line 300
    .line 301
    .line 302
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    check-cast p1, Landroid/widget/TextView;

    .line 307
    .line 308
    const p1, 0x7f0a0843

    .line 309
    .line 310
    .line 311
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 312
    .line 313
    .line 314
    move-result-object p1

    .line 315
    check-cast p1, Landroid/widget/TextView;

    .line 316
    .line 317
    new-instance p2, Ljava/lang/StringBuilder;

    .line 318
    .line 319
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 320
    .line 321
    .line 322
    const v4, 0x7f13001c

    .line 323
    .line 324
    .line 325
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v4

    .line 329
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object p2

    .line 339
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 340
    .line 341
    .line 342
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 343
    .line 344
    .line 345
    const p1, 0x7f0a0841

    .line 346
    .line 347
    .line 348
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 349
    .line 350
    .line 351
    move-result-object p1

    .line 352
    check-cast p1, Landroid/widget/TextView;

    .line 353
    .line 354
    iget-object p2, p3, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 355
    .line 356
    if-eqz p2, :cond_5

    .line 357
    .line 358
    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result p2

    .line 362
    if-nez p2, :cond_5

    .line 363
    .line 364
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->StyleDBNAME:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 365
    .line 366
    invoke-static {p0, p2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object p0

    .line 370
    iget-object p2, p3, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 371
    .line 372
    invoke-virtual {p0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result p0

    .line 376
    if-eqz p0, :cond_4

    .line 377
    .line 378
    goto :goto_2

    .line 379
    :cond_4
    iget-object p0, p3, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 380
    .line 381
    goto :goto_3

    .line 382
    :cond_5
    :goto_2
    move-object p0, v9

    .line 383
    :goto_3
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 384
    .line 385
    .line 386
    const p0, 0x7f0a0493

    .line 387
    .line 388
    .line 389
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 390
    .line 391
    .line 392
    move-result-object p0

    .line 393
    check-cast p0, Landroid/widget/TextView;

    .line 394
    .line 395
    new-instance p1, Ljava/lang/StringBuilder;

    .line 396
    .line 397
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 398
    .line 399
    .line 400
    const p2, 0x7f13001d

    .line 401
    .line 402
    .line 403
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object p2

    .line 407
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 411
    .line 412
    .line 413
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object p1

    .line 417
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 418
    .line 419
    .line 420
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 421
    .line 422
    .line 423
    const p0, 0x7f0a0492

    .line 424
    .line 425
    .line 426
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 427
    .line 428
    .line 429
    move-result-object p0

    .line 430
    check-cast p0, Landroid/widget/TextView;

    .line 431
    .line 432
    iget p1, p3, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 433
    .line 434
    int-to-long p1, p1

    .line 435
    invoke-static {p1, p2}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object p1

    .line 439
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 440
    .line 441
    .line 442
    const p0, 0x7f0a07c4

    .line 443
    .line 444
    .line 445
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 446
    .line 447
    .line 448
    move-result-object p0

    .line 449
    check-cast p0, Landroid/widget/TextView;

    .line 450
    .line 451
    new-instance p1, Ljava/lang/StringBuilder;

    .line 452
    .line 453
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 454
    .line 455
    .line 456
    const p2, 0x7f13001b

    .line 457
    .line 458
    .line 459
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object p2

    .line 463
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 464
    .line 465
    .line 466
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 467
    .line 468
    .line 469
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object p1

    .line 473
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 474
    .line 475
    .line 476
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 477
    .line 478
    .line 479
    const p0, 0x7f0a07c3

    .line 480
    .line 481
    .line 482
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 483
    .line 484
    .line 485
    move-result-object p0

    .line 486
    check-cast p0, Landroid/widget/TextView;

    .line 487
    .line 488
    new-instance p1, Ljava/text/DecimalFormat;

    .line 489
    .line 490
    const-string p2, "#0.00"

    .line 491
    .line 492
    invoke-direct {p1, p2}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 493
    .line 494
    .line 495
    iget-wide v4, p3, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 496
    .line 497
    const-wide/16 v6, 0x0

    .line 498
    .line 499
    cmp-long p2, v4, v6

    .line 500
    .line 501
    if-nez p2, :cond_6

    .line 502
    .line 503
    move-object p1, v9

    .line 504
    goto :goto_4

    .line 505
    :cond_6
    long-to-float p2, v4

    .line 506
    const/high16 v4, 0x44800000    # 1024.0f

    .line 507
    .line 508
    div-float/2addr p2, v4

    .line 509
    div-float/2addr p2, v4

    .line 510
    float-to-double v4, p2

    .line 511
    invoke-virtual {p1, v4, v5}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object p1

    .line 515
    new-instance p2, Ljava/lang/StringBuilder;

    .line 516
    .line 517
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 518
    .line 519
    .line 520
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 521
    .line 522
    .line 523
    const-string p1, " MB"

    .line 524
    .line 525
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 526
    .line 527
    .line 528
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object p1

    .line 532
    :goto_4
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 533
    .line 534
    .line 535
    const p0, 0x7f0a00e9

    .line 536
    .line 537
    .line 538
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 539
    .line 540
    .line 541
    move-result-object p0

    .line 542
    check-cast p0, Landroid/widget/TextView;

    .line 543
    .line 544
    new-instance p1, Ljava/lang/StringBuilder;

    .line 545
    .line 546
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 547
    .line 548
    .line 549
    const p2, 0x7f1300cf

    .line 550
    .line 551
    .line 552
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object p2

    .line 556
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 557
    .line 558
    .line 559
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 560
    .line 561
    .line 562
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 563
    .line 564
    .line 565
    move-result-object p1

    .line 566
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 567
    .line 568
    .line 569
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 570
    .line 571
    .line 572
    const p0, 0x7f0a00e7

    .line 573
    .line 574
    .line 575
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 576
    .line 577
    .line 578
    move-result-object p0

    .line 579
    check-cast p0, Landroid/widget/TextView;

    .line 580
    .line 581
    new-instance p1, Ljava/lang/StringBuilder;

    .line 582
    .line 583
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 584
    .line 585
    .line 586
    iget-wide v4, p3, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 587
    .line 588
    const-wide/16 v6, 0x3e8

    .line 589
    .line 590
    div-long/2addr v4, v6

    .line 591
    invoke-virtual {p1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 592
    .line 593
    .line 594
    const-string p2, " kbps"

    .line 595
    .line 596
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 597
    .line 598
    .line 599
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 600
    .line 601
    .line 602
    move-result-object p1

    .line 603
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 604
    .line 605
    .line 606
    const p0, 0x7f0a0755

    .line 607
    .line 608
    .line 609
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 610
    .line 611
    .line 612
    move-result-object p0

    .line 613
    check-cast p0, Landroid/widget/TextView;

    .line 614
    .line 615
    new-instance p1, Ljava/lang/StringBuilder;

    .line 616
    .line 617
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 618
    .line 619
    .line 620
    const p2, 0x7f130014

    .line 621
    .line 622
    .line 623
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    move-result-object p2

    .line 627
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 628
    .line 629
    .line 630
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 631
    .line 632
    .line 633
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 634
    .line 635
    .line 636
    move-result-object p1

    .line 637
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 638
    .line 639
    .line 640
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 641
    .line 642
    .line 643
    const p0, 0x7f0a0754

    .line 644
    .line 645
    .line 646
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 647
    .line 648
    .line 649
    move-result-object p0

    .line 650
    check-cast p0, Landroid/widget/TextView;

    .line 651
    .line 652
    new-instance p1, Ljava/lang/StringBuilder;

    .line 653
    .line 654
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 655
    .line 656
    .line 657
    iget p2, p3, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 658
    .line 659
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 660
    .line 661
    .line 662
    iget p2, p3, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 663
    .line 664
    const/4 v4, 0x1

    .line 665
    if-le p2, v4, :cond_7

    .line 666
    .line 667
    const-string p2, " bits"

    .line 668
    .line 669
    goto :goto_5

    .line 670
    :cond_7
    const-string p2, " bit"

    .line 671
    .line 672
    :goto_5
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 673
    .line 674
    .line 675
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 676
    .line 677
    .line 678
    move-result-object p1

    .line 679
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 680
    .line 681
    .line 682
    const p0, 0x7f0a0165

    .line 683
    .line 684
    .line 685
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 686
    .line 687
    .line 688
    move-result-object p0

    .line 689
    check-cast p0, Landroid/widget/TextView;

    .line 690
    .line 691
    new-instance p1, Ljava/lang/StringBuilder;

    .line 692
    .line 693
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 694
    .line 695
    .line 696
    const p2, 0x7f130015

    .line 697
    .line 698
    .line 699
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 700
    .line 701
    .line 702
    move-result-object p2

    .line 703
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 704
    .line 705
    .line 706
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 707
    .line 708
    .line 709
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 710
    .line 711
    .line 712
    move-result-object p1

    .line 713
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 714
    .line 715
    .line 716
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 717
    .line 718
    .line 719
    const p0, 0x7f0a015e

    .line 720
    .line 721
    .line 722
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 723
    .line 724
    .line 725
    move-result-object p0

    .line 726
    check-cast p0, Landroid/widget/TextView;

    .line 727
    .line 728
    new-instance p1, Ljava/lang/StringBuilder;

    .line 729
    .line 730
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 731
    .line 732
    .line 733
    iget p2, p3, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 734
    .line 735
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 736
    .line 737
    .line 738
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 739
    .line 740
    .line 741
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 742
    .line 743
    .line 744
    move-result-object p1

    .line 745
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 746
    .line 747
    .line 748
    const p0, 0x7f0a0659

    .line 749
    .line 750
    .line 751
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 752
    .line 753
    .line 754
    move-result-object p0

    .line 755
    check-cast p0, Landroid/widget/TextView;

    .line 756
    .line 757
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 758
    .line 759
    .line 760
    move-result-object p0

    .line 761
    check-cast p0, Landroid/view/View;

    .line 762
    .line 763
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 764
    .line 765
    .line 766
    const p0, 0x7f0a08be

    .line 767
    .line 768
    .line 769
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 770
    .line 771
    .line 772
    move-result-object p0

    .line 773
    check-cast p0, Landroid/widget/TextView;

    .line 774
    .line 775
    new-instance p1, Ljava/lang/StringBuilder;

    .line 776
    .line 777
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 778
    .line 779
    .line 780
    const p2, 0x7f1306ed

    .line 781
    .line 782
    .line 783
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 784
    .line 785
    .line 786
    move-result-object p2

    .line 787
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 788
    .line 789
    .line 790
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 791
    .line 792
    .line 793
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 794
    .line 795
    .line 796
    move-result-object p1

    .line 797
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 798
    .line 799
    .line 800
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 801
    .line 802
    .line 803
    const p0, 0x7f0a08bd

    .line 804
    .line 805
    .line 806
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 807
    .line 808
    .line 809
    move-result-object p0

    .line 810
    check-cast p0, Landroid/widget/TextView;

    .line 811
    .line 812
    new-instance p1, Ljava/lang/StringBuilder;

    .line 813
    .line 814
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 815
    .line 816
    .line 817
    iget p2, p3, Lcom/hiby/music/sdk/MediaInfo;->trackNo:I

    .line 818
    .line 819
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 820
    .line 821
    .line 822
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 823
    .line 824
    .line 825
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 826
    .line 827
    .line 828
    move-result-object p1

    .line 829
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 830
    .line 831
    .line 832
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 833
    .line 834
    .line 835
    const p0, 0x7f0a0265

    .line 836
    .line 837
    .line 838
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 839
    .line 840
    .line 841
    move-result-object p0

    .line 842
    check-cast p0, Landroid/widget/TextView;

    .line 843
    .line 844
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 845
    .line 846
    .line 847
    move-result-object p0

    .line 848
    check-cast p0, Landroid/view/View;

    .line 849
    .line 850
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 851
    .line 852
    .line 853
    const p0, 0x7f0a0832

    .line 854
    .line 855
    .line 856
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 857
    .line 858
    .line 859
    move-result-object p0

    .line 860
    check-cast p0, Landroid/widget/TextView;

    .line 861
    .line 862
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 863
    .line 864
    .line 865
    move-result-object p0

    .line 866
    check-cast p0, Landroid/view/View;

    .line 867
    .line 868
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 869
    .line 870
    .line 871
    const p0, 0x7f0a06c9

    .line 872
    .line 873
    .line 874
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 875
    .line 876
    .line 877
    move-result-object p0

    .line 878
    check-cast p0, Landroid/widget/TextView;

    .line 879
    .line 880
    new-instance p1, Ljava/lang/StringBuilder;

    .line 881
    .line 882
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 883
    .line 884
    .line 885
    const p2, 0x7f130563

    .line 886
    .line 887
    .line 888
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 889
    .line 890
    .line 891
    move-result-object p2

    .line 892
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 893
    .line 894
    .line 895
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 896
    .line 897
    .line 898
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 899
    .line 900
    .line 901
    move-result-object p1

    .line 902
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 903
    .line 904
    .line 905
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 906
    .line 907
    .line 908
    const p0, 0x7f0a06c8

    .line 909
    .line 910
    .line 911
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 912
    .line 913
    .line 914
    move-result-object p0

    .line 915
    check-cast p0, Landroid/widget/TextView;

    .line 916
    .line 917
    iget p1, p3, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 918
    .line 919
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->readableAudioQuality(I)Ljava/lang/String;

    .line 920
    .line 921
    .line 922
    move-result-object p1

    .line 923
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 924
    .line 925
    .line 926
    const p0, 0x7f0a007f

    .line 927
    .line 928
    .line 929
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 930
    .line 931
    .line 932
    move-result-object p0

    .line 933
    check-cast p0, Landroid/widget/TextView;

    .line 934
    .line 935
    new-instance p1, Ljava/lang/StringBuilder;

    .line 936
    .line 937
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 938
    .line 939
    .line 940
    const p2, 0x7f130066

    .line 941
    .line 942
    .line 943
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 944
    .line 945
    .line 946
    move-result-object p2

    .line 947
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 948
    .line 949
    .line 950
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 951
    .line 952
    .line 953
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 954
    .line 955
    .line 956
    move-result-object p1

    .line 957
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 958
    .line 959
    .line 960
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 961
    .line 962
    .line 963
    const p0, 0x7f0a007e

    .line 964
    .line 965
    .line 966
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 967
    .line 968
    .line 969
    move-result-object p0

    .line 970
    check-cast p0, Landroid/widget/TextView;

    .line 971
    .line 972
    const-string p1, "sDefaultsAlbumArtistName"

    .line 973
    .line 974
    iget-object p2, p3, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 975
    .line 976
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 977
    .line 978
    .line 979
    move-result p1

    .line 980
    if-eqz p1, :cond_8

    .line 981
    .line 982
    goto :goto_6

    .line 983
    :cond_8
    iget-object v9, p3, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 984
    .line 985
    :goto_6
    invoke-virtual {p0, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 986
    .line 987
    .line 988
    return-void
.end method

.method private static showAudioInfoForSonyAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;LP6/A;)V
    .locals 10

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    .line 2
    invoke-virtual {p2}, LP6/A;->s()Landroid/view/View;

    move-result-object p2

    const v1, 0x7f130737

    .line 3
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 4
    move-object v2, p0

    check-cast v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    const v3, 0x7f0a05be

    .line 5
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    .line 6
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const v5, 0x7f130635

    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ":"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v3, 0x7f0a05bd

    .line 7
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    .line 8
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    invoke-virtual {v3, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 9
    invoke-static {v3, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->textViewCopyListener(Landroid/widget/TextView;Landroid/content/Context;)V

    const p0, 0x7f0a0097

    .line 10
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 11
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v4, 0x7f130012

    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a007d

    .line 12
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 13
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->album:Ljava/lang/String;

    const-string v4, ""

    if-eqz v3, :cond_0

    .line 14
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/Util;->filterAlbumSign(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 15
    iget-object v6, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->album:Ljava/lang/String;

    .line 16
    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_0

    sget-object v6, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->AlbumDBName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 17
    invoke-static {p1, v6}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    move-result-object v6

    .line 18
    invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    :cond_0
    move-object v3, v1

    .line 19
    :cond_1
    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->textViewCopyListener(Landroid/widget/TextView;Landroid/content/Context;)V

    const p0, 0x7f0a00ba

    .line 21
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 22
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f13063b

    invoke-virtual {p1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a00b9

    .line 23
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 24
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->artist:Ljava/lang/String;

    if-eqz v3, :cond_3

    .line 25
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    sget-object v3, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 26
    invoke-static {p1, v3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    move-result-object p1

    iget-object v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->artist:Ljava/lang/String;

    .line 27
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    iget-object p1, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->artist:Ljava/lang/String;

    goto :goto_1

    :cond_3
    :goto_0
    move-object p1, v1

    .line 28
    :goto_1
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0a3b

    .line 29
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    check-cast p0, Landroid/view/View;

    const/16 p1, 0x8

    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    const p0, 0x7f0a0843

    .line 31
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 32
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f1307d0

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0841

    .line 33
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 34
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->workName:Ljava/lang/String;

    if-eqz v3, :cond_5

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    goto :goto_2

    .line 35
    :cond_4
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->workName:Ljava/lang/String;

    goto :goto_3

    :cond_5
    :goto_2
    move-object v3, v1

    .line 36
    :goto_3
    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0493

    .line 37
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 38
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f13001d

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0492

    .line 39
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 40
    iget v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->duration:I

    int-to-long v6, v3

    invoke-static {v6, v7}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a07c4

    .line 41
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 42
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f13001b

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a07c3

    .line 43
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 44
    new-instance v3, Ljava/text/DecimalFormat;

    const-string v6, "#0.00"

    invoke-direct {v3, v6}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 45
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->length()I

    move-result v6

    if-nez v6, :cond_6

    move-object v3, v1

    goto :goto_4

    .line 46
    :cond_6
    iget-object v6, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->size:Ljava/lang/Long;

    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    long-to-float v6, v6

    const/high16 v7, 0x44800000    # 1024.0f

    div-float/2addr v6, v7

    div-float/2addr v6, v7

    float-to-double v6, v6

    invoke-virtual {v3, v6, v7}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    move-result-object v3

    .line 47
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " MB"

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 48
    :goto_4
    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a00e9

    .line 49
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 50
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f1300cf

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a00e7

    .line 51
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 52
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->size:Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    const-wide/16 v8, 0x8

    mul-long v6, v6, v8

    iget v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->duration:I

    int-to-long v8, v3

    div-long/2addr v6, v8

    .line 53
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v6, " kbps"

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0753

    .line 54
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 55
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f1305b3

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0752

    .line 56
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 57
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-wide v6, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->sampleRate:J

    long-to-double v6, v6

    const-wide v8, 0x408f400000000000L    # 1000.0

    div-double/2addr v6, v8

    invoke-virtual {v3, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v6, " kHz"

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0755

    .line 58
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 59
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f130014

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0754

    .line 60
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 61
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget v6, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->sampleSize:I

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, " bits"

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0165

    .line 62
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 63
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f130015

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a015e

    .line 64
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 65
    const-string v3, "2"

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0376

    .line 66
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 67
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f1302da

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0374

    .line 68
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 69
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->format:Ljava/lang/String;

    if-eqz v3, :cond_8

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_7

    goto :goto_5

    .line 70
    :cond_7
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->format:Ljava/lang/String;

    goto :goto_6

    :cond_8
    :goto_5
    move-object v3, v1

    .line 71
    :goto_6
    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0659

    .line 72
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 73
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    check-cast p0, Landroid/view/View;

    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    const p0, 0x7f0a01b2

    .line 74
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 75
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    const p0, 0x7f0a08be

    .line 76
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 77
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f1306ed

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a08bd

    .line 78
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 79
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget v6, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->trackNumber:I

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0265

    .line 80
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 81
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f130202

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0264

    .line 82
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 83
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget v6, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->cdNo:I

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0832

    .line 84
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 85
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    check-cast p0, Landroid/view/View;

    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    const p0, 0x7f0a06c9

    .line 86
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 87
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    invoke-virtual {v3, p1}, Landroid/view/View;->setVisibility(I)V

    .line 88
    const-string p1, "HiRes:"

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a06c8

    .line 89
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 90
    iget-boolean p1, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->hiresFlag:Z

    if-eqz p1, :cond_9

    const-string p1, "true"

    goto :goto_7

    :cond_9
    const-string p1, "false"

    :goto_7
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a007f

    .line 91
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 92
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const v3, 0x7f1301a1

    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a007e

    .line 93
    invoke-virtual {p2, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 94
    iget-object p1, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->composer:Ljava/lang/String;

    if-eqz p1, :cond_b

    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_a

    goto :goto_8

    .line 95
    :cond_a
    iget-object v1, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->composer:Ljava/lang/String;

    .line 96
    :cond_b
    :goto_8
    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private static showAudioInfoForSonyLocalAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;LP6/A;I)V
    .locals 11

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    .line 2
    invoke-virtual {p3}, LP6/A;->s()Landroid/view/View;

    move-result-object p3

    const v1, 0x7f130737

    .line 3
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 4
    move-object v2, p0

    check-cast v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    const v3, 0x7f0a05be

    .line 5
    invoke-virtual {p3, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    .line 6
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const v5, 0x7f130635

    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ":"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 7
    invoke-static {v3}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const v3, 0x7f0a05bd

    .line 8
    invoke-virtual {p3, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    .line 9
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    invoke-virtual {v3, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    invoke-static {v3, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->textViewCopyListener(Landroid/widget/TextView;Landroid/content/Context;)V

    const p0, 0x7f0a0097

    .line 11
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 12
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v4, 0x7f130012

    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 13
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a007d

    .line 14
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 15
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->album:Ljava/lang/String;

    const-string v4, ""

    if-eqz v3, :cond_0

    .line 16
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/Util;->filterAlbumSign(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 17
    iget-object v6, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->album:Ljava/lang/String;

    .line 18
    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_0

    sget-object v6, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->AlbumDBName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 19
    invoke-static {p1, v6}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    move-result-object v6

    .line 20
    invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    :cond_0
    move-object v3, v1

    .line 21
    :cond_1
    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 22
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->textViewCopyListener(Landroid/widget/TextView;Landroid/content/Context;)V

    const p0, 0x7f0a00ba

    .line 23
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 24
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f13063b

    invoke-virtual {p1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 25
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a00b9

    .line 26
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 27
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->artist:Ljava/lang/String;

    if-eqz v3, :cond_3

    .line 28
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    sget-object v3, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 29
    invoke-static {p1, v3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    move-result-object p1

    iget-object v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->artist:Ljava/lang/String;

    .line 30
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    iget-object p1, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->artist:Ljava/lang/String;

    goto :goto_1

    :cond_3
    :goto_0
    move-object p1, v1

    .line 31
    :goto_1
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 32
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a0a3b

    .line 33
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    check-cast p0, Landroid/view/View;

    const/16 p1, 0x8

    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    const p0, 0x7f0a0843

    .line 35
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 36
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f1307d0

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 37
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a0841

    .line 38
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 39
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->workName:Ljava/lang/String;

    if-eqz v3, :cond_5

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    goto :goto_2

    .line 40
    :cond_4
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->workName:Ljava/lang/String;

    goto :goto_3

    :cond_5
    :goto_2
    move-object v3, v1

    .line 41
    :goto_3
    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0493

    .line 42
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 43
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f13001d

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 44
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a0492

    .line 45
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 46
    iget v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->duration:I

    int-to-long v6, v3

    invoke-static {v6, v7}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a07c4

    .line 47
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 48
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f13001b

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 49
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a07c3

    .line 50
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 51
    new-instance v3, Ljava/text/DecimalFormat;

    const-string v6, "#0.00"

    invoke-direct {v3, v6}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 52
    iget v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->duration:I

    if-nez v3, :cond_6

    move-object v3, v1

    goto :goto_4

    .line 53
    :cond_6
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v6, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->size:Ljava/lang/String;

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " MB"

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 54
    :goto_4
    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a00e9

    .line 55
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 56
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f1300cf

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 57
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a00e7

    .line 58
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 59
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->size:Ljava/lang/String;

    invoke-static {v3}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v6

    const-wide/high16 v8, 0x4090000000000000L    # 1024.0

    mul-double v6, v6, v8

    mul-double v6, v6, v8

    const-wide/high16 v8, 0x4020000000000000L    # 8.0

    mul-double v6, v6, v8

    iget v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->duration:I

    int-to-double v8, v3

    div-double/2addr v6, v8

    double-to-long v6, v6

    .line 60
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v6, " kbps"

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 61
    iget-object p0, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->sampleRate:Ljava/lang/String;

    const/4 v3, 0x0

    if-eqz p0, :cond_8

    const-string v6, "/"

    invoke-virtual {p0, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p0

    if-eqz p0, :cond_8

    .line 62
    iget-object p0, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->sampleRate:Ljava/lang/String;

    invoke-virtual {p0, v6}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    .line 63
    array-length p2, p0

    const/4 v6, 0x2

    if-lt p2, v6, :cond_7

    .line 64
    aget-object p2, p0, v3

    const/4 v6, 0x1

    .line 65
    aget-object p0, p0, v6

    goto :goto_5

    .line 66
    :cond_7
    const-string p2, "44.1kHz"

    const-string p0, "24bits"

    goto :goto_5

    .line 67
    :cond_8
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    move-result-object v6

    iget-wide v6, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    long-to-double v6, v6

    const-wide v8, 0x408f400000000000L    # 1000.0

    div-double/2addr v6, v8

    invoke-virtual {p0, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v6, " kHz"

    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 68
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    move-result-object p2

    iget p2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    invoke-virtual {v6, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, " bits"

    invoke-virtual {v6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    move-object v10, p2

    move-object p2, p0

    move-object p0, v10

    :goto_5
    const v6, 0x7f0a0753

    .line 69
    invoke-virtual {p3, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/TextView;

    .line 70
    iget-object v7, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->format:Ljava/lang/String;

    const-string v8, "MQA"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_9

    .line 71
    const-string v7, "QRFS:"

    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_6

    .line 72
    :cond_9
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const v8, 0x7f1305b3

    invoke-virtual {v0, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_6
    const v6, 0x7f0a0752

    .line 73
    invoke-virtual {p3, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/TextView;

    .line 74
    invoke-virtual {v6, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p2, 0x7f0a0755

    .line 75
    invoke-virtual {p3, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/TextView;

    .line 76
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const v7, 0x7f130014

    invoke-virtual {v0, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p2, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 77
    invoke-static {p2}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p2, 0x7f0a0754

    .line 78
    invoke-virtual {p3, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/TextView;

    .line 79
    invoke-virtual {p2, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0165

    .line 80
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 81
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f130015

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a015e

    .line 83
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 84
    const-string p2, "2"

    invoke-virtual {p0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0376

    .line 85
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 86
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f1302da

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 87
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a0374

    .line 88
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 89
    iget-object p2, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->format:Ljava/lang/String;

    if-eqz p2, :cond_b

    invoke-virtual {p2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_a

    goto :goto_7

    .line 90
    :cond_a
    iget-object p2, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->format:Ljava/lang/String;

    goto :goto_8

    :cond_b
    :goto_7
    move-object p2, v1

    .line 91
    :goto_8
    invoke-virtual {p0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0659

    .line 92
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 93
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    check-cast p0, Landroid/view/View;

    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    const p0, 0x7f0a01b2

    .line 94
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 95
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    const p0, 0x7f0a08be

    .line 96
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 97
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p2

    check-cast p2, Landroid/view/View;

    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 98
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f1306ed

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 99
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a08bd

    .line 100
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 101
    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0265

    .line 102
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 103
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p2

    check-cast p2, Landroid/view/View;

    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 104
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f130202

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 105
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a0264

    .line 106
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 107
    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a067d

    .line 108
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 109
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const v6, 0x7f130496

    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 110
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    const p0, 0x7f0a00a2

    .line 111
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    if-gez p4, :cond_c

    const/4 p4, 0x0

    .line 112
    :cond_c
    invoke-static {p4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a0832

    .line 113
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 114
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    check-cast p0, Landroid/view/View;

    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    const p0, 0x7f0a06c9

    .line 115
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 116
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p2

    check-cast p2, Landroid/view/View;

    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 117
    const-string p1, "HiRes:"

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a06c8

    .line 118
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 119
    const-string p1, "\u662f"

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a007f

    .line 120
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 121
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const p2, 0x7f1301a1

    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const p0, 0x7f0a007e

    .line 122
    invoke-virtual {p3, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Landroid/widget/TextView;

    .line 123
    iget-object p1, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->composer:Ljava/lang/String;

    if-eqz p1, :cond_e

    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_d

    goto :goto_9

    .line 124
    :cond_d
    iget-object v1, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->composer:Ljava/lang/String;

    .line 125
    :cond_e
    :goto_9
    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private static showAudioInfoForTidal(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v8

    .line 9
    const v1, 0x7f130737

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v9

    .line 16
    move-object v10, p2

    .line 17
    check-cast v10, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 18
    .line 19
    iget-object v4, p3, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 20
    .line 21
    iget v5, p3, Lcom/hiby/music/sdk/MediaInfo;->saFormat:I

    .line 22
    .line 23
    iget-wide v6, p3, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 24
    .line 25
    move-object v1, p0

    .line 26
    move-object v2, p1

    .line 27
    move-object v3, v8

    .line 28
    invoke-static/range {v1 .. v7}, Lcom/auraudio/music/tools/AudioOptionTool;->initSampleRateShow(Landroid/content/Context;LP6/A;Landroid/view/View;Ljava/lang/String;IJ)V

    .line 29
    .line 30
    .line 31
    const p1, 0x7f0a05be

    .line 32
    .line 33
    .line 34
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Landroid/widget/TextView;

    .line 39
    .line 40
    new-instance v1, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    const v2, 0x7f130635

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v2, ":"

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 68
    .line 69
    .line 70
    const p1, 0x7f0a05bd

    .line 71
    .line 72
    .line 73
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Landroid/widget/TextView;

    .line 78
    .line 79
    iget-object v1, v10, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->name:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    .line 83
    .line 84
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/AudioOptionTool;->textViewCopyListener(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 85
    .line 86
    .line 87
    const p1, 0x7f0a0097

    .line 88
    .line 89
    .line 90
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Landroid/widget/TextView;

    .line 95
    .line 96
    new-instance v1, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    .line 100
    .line 101
    const v3, 0x7f130012

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 119
    .line 120
    .line 121
    const p1, 0x7f0a007d

    .line 122
    .line 123
    .line 124
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    check-cast p1, Landroid/widget/TextView;

    .line 129
    .line 130
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    const-string v3, ""

    .line 135
    .line 136
    if-eqz v1, :cond_0

    .line 137
    .line 138
    iget-object v1, v10, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->album:Ljava/lang/String;

    .line 139
    .line 140
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->filterAlbumSign(Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    iget-object v4, v10, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->album:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    if-nez v4, :cond_0

    .line 151
    .line 152
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->AlbumDBName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 153
    .line 154
    invoke-static {p0, v4}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v4

    .line 162
    if-eqz v4, :cond_1

    .line 163
    .line 164
    :cond_0
    move-object v1, v9

    .line 165
    :cond_1
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 166
    .line 167
    .line 168
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/AudioOptionTool;->textViewCopyListener(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 169
    .line 170
    .line 171
    const p1, 0x7f0a00ba

    .line 172
    .line 173
    .line 174
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    check-cast p1, Landroid/widget/TextView;

    .line 179
    .line 180
    new-instance v1, Ljava/lang/StringBuilder;

    .line 181
    .line 182
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 183
    .line 184
    .line 185
    const v4, 0x7f130013

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 203
    .line 204
    .line 205
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 206
    .line 207
    .line 208
    const p1, 0x7f0a00b9

    .line 209
    .line 210
    .line 211
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    check-cast p1, Landroid/widget/TextView;

    .line 216
    .line 217
    iget-object v1, v10, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->artist:Ljava/lang/String;

    .line 218
    .line 219
    if-eqz v1, :cond_3

    .line 220
    .line 221
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-nez v1, :cond_3

    .line 226
    .line 227
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 228
    .line 229
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p2

    .line 237
    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result p2

    .line 241
    if-eqz p2, :cond_2

    .line 242
    .line 243
    goto :goto_0

    .line 244
    :cond_2
    iget-object p2, v10, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->artist:Ljava/lang/String;

    .line 245
    .line 246
    goto :goto_1

    .line 247
    :cond_3
    :goto_0
    move-object p2, v9

    .line 248
    :goto_1
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 249
    .line 250
    .line 251
    const p1, 0x7f0a0a3b

    .line 252
    .line 253
    .line 254
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    check-cast p1, Landroid/widget/TextView;

    .line 259
    .line 260
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 261
    .line 262
    .line 263
    move-result-object p2

    .line 264
    check-cast p2, Landroid/view/View;

    .line 265
    .line 266
    const/16 v1, 0x8

    .line 267
    .line 268
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 269
    .line 270
    .line 271
    new-instance p2, Ljava/lang/StringBuilder;

    .line 272
    .line 273
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 274
    .line 275
    .line 276
    const v4, 0x7f13001f

    .line 277
    .line 278
    .line 279
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v4

    .line 283
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object p2

    .line 293
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 294
    .line 295
    .line 296
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 297
    .line 298
    .line 299
    const p1, 0x7f0a0a3a

    .line 300
    .line 301
    .line 302
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    check-cast p1, Landroid/widget/TextView;

    .line 307
    .line 308
    const p1, 0x7f0a0843

    .line 309
    .line 310
    .line 311
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 312
    .line 313
    .line 314
    move-result-object p1

    .line 315
    check-cast p1, Landroid/widget/TextView;

    .line 316
    .line 317
    new-instance p2, Ljava/lang/StringBuilder;

    .line 318
    .line 319
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 320
    .line 321
    .line 322
    const v4, 0x7f13001c

    .line 323
    .line 324
    .line 325
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v4

    .line 329
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object p2

    .line 339
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 340
    .line 341
    .line 342
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 343
    .line 344
    .line 345
    const p1, 0x7f0a0841

    .line 346
    .line 347
    .line 348
    invoke-virtual {v8, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 349
    .line 350
    .line 351
    move-result-object p1

    .line 352
    check-cast p1, Landroid/widget/TextView;

    .line 353
    .line 354
    iget-object p2, p3, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 355
    .line 356
    if-eqz p2, :cond_5

    .line 357
    .line 358
    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result p2

    .line 362
    if-nez p2, :cond_5

    .line 363
    .line 364
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->StyleDBNAME:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 365
    .line 366
    invoke-static {p0, p2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object p0

    .line 370
    iget-object p2, p3, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 371
    .line 372
    invoke-virtual {p0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result p0

    .line 376
    if-eqz p0, :cond_4

    .line 377
    .line 378
    goto :goto_2

    .line 379
    :cond_4
    iget-object p0, p3, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 380
    .line 381
    goto :goto_3

    .line 382
    :cond_5
    :goto_2
    move-object p0, v9

    .line 383
    :goto_3
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 384
    .line 385
    .line 386
    const p0, 0x7f0a0493

    .line 387
    .line 388
    .line 389
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 390
    .line 391
    .line 392
    move-result-object p0

    .line 393
    check-cast p0, Landroid/widget/TextView;

    .line 394
    .line 395
    new-instance p1, Ljava/lang/StringBuilder;

    .line 396
    .line 397
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 398
    .line 399
    .line 400
    const p2, 0x7f13001d

    .line 401
    .line 402
    .line 403
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object p2

    .line 407
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 411
    .line 412
    .line 413
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object p1

    .line 417
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 418
    .line 419
    .line 420
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 421
    .line 422
    .line 423
    const p0, 0x7f0a0492

    .line 424
    .line 425
    .line 426
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 427
    .line 428
    .line 429
    move-result-object p0

    .line 430
    check-cast p0, Landroid/widget/TextView;

    .line 431
    .line 432
    iget p1, p3, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 433
    .line 434
    int-to-long p1, p1

    .line 435
    invoke-static {p1, p2}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object p1

    .line 439
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 440
    .line 441
    .line 442
    const p0, 0x7f0a07c4

    .line 443
    .line 444
    .line 445
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 446
    .line 447
    .line 448
    move-result-object p0

    .line 449
    check-cast p0, Landroid/widget/TextView;

    .line 450
    .line 451
    new-instance p1, Ljava/lang/StringBuilder;

    .line 452
    .line 453
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 454
    .line 455
    .line 456
    const p2, 0x7f13001b

    .line 457
    .line 458
    .line 459
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object p2

    .line 463
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 464
    .line 465
    .line 466
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 467
    .line 468
    .line 469
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object p1

    .line 473
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 474
    .line 475
    .line 476
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 477
    .line 478
    .line 479
    const p0, 0x7f0a07c3

    .line 480
    .line 481
    .line 482
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 483
    .line 484
    .line 485
    move-result-object p0

    .line 486
    check-cast p0, Landroid/widget/TextView;

    .line 487
    .line 488
    new-instance p1, Ljava/text/DecimalFormat;

    .line 489
    .line 490
    const-string p2, "#0.00"

    .line 491
    .line 492
    invoke-direct {p1, p2}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 493
    .line 494
    .line 495
    iget-wide v4, p3, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 496
    .line 497
    const-wide/16 v6, 0x0

    .line 498
    .line 499
    cmp-long p2, v4, v6

    .line 500
    .line 501
    if-nez p2, :cond_6

    .line 502
    .line 503
    move-object p1, v9

    .line 504
    goto :goto_4

    .line 505
    :cond_6
    long-to-float p2, v4

    .line 506
    const/high16 v4, 0x44800000    # 1024.0f

    .line 507
    .line 508
    div-float/2addr p2, v4

    .line 509
    div-float/2addr p2, v4

    .line 510
    float-to-double v4, p2

    .line 511
    invoke-virtual {p1, v4, v5}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object p1

    .line 515
    new-instance p2, Ljava/lang/StringBuilder;

    .line 516
    .line 517
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 518
    .line 519
    .line 520
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 521
    .line 522
    .line 523
    const-string p1, " MB"

    .line 524
    .line 525
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 526
    .line 527
    .line 528
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object p1

    .line 532
    :goto_4
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 533
    .line 534
    .line 535
    const p0, 0x7f0a00e9

    .line 536
    .line 537
    .line 538
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 539
    .line 540
    .line 541
    move-result-object p0

    .line 542
    check-cast p0, Landroid/widget/TextView;

    .line 543
    .line 544
    new-instance p1, Ljava/lang/StringBuilder;

    .line 545
    .line 546
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 547
    .line 548
    .line 549
    const p2, 0x7f1300cf

    .line 550
    .line 551
    .line 552
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object p2

    .line 556
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 557
    .line 558
    .line 559
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 560
    .line 561
    .line 562
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 563
    .line 564
    .line 565
    move-result-object p1

    .line 566
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 567
    .line 568
    .line 569
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 570
    .line 571
    .line 572
    const p0, 0x7f0a00e7

    .line 573
    .line 574
    .line 575
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 576
    .line 577
    .line 578
    move-result-object p0

    .line 579
    check-cast p0, Landroid/widget/TextView;

    .line 580
    .line 581
    new-instance p1, Ljava/lang/StringBuilder;

    .line 582
    .line 583
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 584
    .line 585
    .line 586
    iget-wide v4, p3, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 587
    .line 588
    const-wide/16 v6, 0x3e8

    .line 589
    .line 590
    div-long/2addr v4, v6

    .line 591
    invoke-virtual {p1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 592
    .line 593
    .line 594
    const-string p2, " kbps"

    .line 595
    .line 596
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 597
    .line 598
    .line 599
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 600
    .line 601
    .line 602
    move-result-object p1

    .line 603
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 604
    .line 605
    .line 606
    const p0, 0x7f0a0755

    .line 607
    .line 608
    .line 609
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 610
    .line 611
    .line 612
    move-result-object p0

    .line 613
    check-cast p0, Landroid/widget/TextView;

    .line 614
    .line 615
    new-instance p1, Ljava/lang/StringBuilder;

    .line 616
    .line 617
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 618
    .line 619
    .line 620
    const p2, 0x7f130014

    .line 621
    .line 622
    .line 623
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    move-result-object p2

    .line 627
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 628
    .line 629
    .line 630
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 631
    .line 632
    .line 633
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 634
    .line 635
    .line 636
    move-result-object p1

    .line 637
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 638
    .line 639
    .line 640
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 641
    .line 642
    .line 643
    const p0, 0x7f0a0754

    .line 644
    .line 645
    .line 646
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 647
    .line 648
    .line 649
    move-result-object p0

    .line 650
    check-cast p0, Landroid/widget/TextView;

    .line 651
    .line 652
    new-instance p1, Ljava/lang/StringBuilder;

    .line 653
    .line 654
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 655
    .line 656
    .line 657
    iget p2, p3, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 658
    .line 659
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 660
    .line 661
    .line 662
    iget p2, p3, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 663
    .line 664
    const/4 v4, 0x1

    .line 665
    if-le p2, v4, :cond_7

    .line 666
    .line 667
    const-string p2, " bits"

    .line 668
    .line 669
    goto :goto_5

    .line 670
    :cond_7
    const-string p2, " bit"

    .line 671
    .line 672
    :goto_5
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 673
    .line 674
    .line 675
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 676
    .line 677
    .line 678
    move-result-object p1

    .line 679
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 680
    .line 681
    .line 682
    const p0, 0x7f0a0165

    .line 683
    .line 684
    .line 685
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 686
    .line 687
    .line 688
    move-result-object p0

    .line 689
    check-cast p0, Landroid/widget/TextView;

    .line 690
    .line 691
    new-instance p1, Ljava/lang/StringBuilder;

    .line 692
    .line 693
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 694
    .line 695
    .line 696
    const p2, 0x7f130015

    .line 697
    .line 698
    .line 699
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 700
    .line 701
    .line 702
    move-result-object p2

    .line 703
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 704
    .line 705
    .line 706
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 707
    .line 708
    .line 709
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 710
    .line 711
    .line 712
    move-result-object p1

    .line 713
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 714
    .line 715
    .line 716
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 717
    .line 718
    .line 719
    const p0, 0x7f0a015e

    .line 720
    .line 721
    .line 722
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 723
    .line 724
    .line 725
    move-result-object p0

    .line 726
    check-cast p0, Landroid/widget/TextView;

    .line 727
    .line 728
    new-instance p1, Ljava/lang/StringBuilder;

    .line 729
    .line 730
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 731
    .line 732
    .line 733
    iget p2, p3, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 734
    .line 735
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 736
    .line 737
    .line 738
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 739
    .line 740
    .line 741
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 742
    .line 743
    .line 744
    move-result-object p1

    .line 745
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 746
    .line 747
    .line 748
    const p0, 0x7f0a0659

    .line 749
    .line 750
    .line 751
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 752
    .line 753
    .line 754
    move-result-object p0

    .line 755
    check-cast p0, Landroid/widget/TextView;

    .line 756
    .line 757
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 758
    .line 759
    .line 760
    move-result-object p0

    .line 761
    check-cast p0, Landroid/view/View;

    .line 762
    .line 763
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 764
    .line 765
    .line 766
    const p0, 0x7f0a08be

    .line 767
    .line 768
    .line 769
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 770
    .line 771
    .line 772
    move-result-object p0

    .line 773
    check-cast p0, Landroid/widget/TextView;

    .line 774
    .line 775
    new-instance p1, Ljava/lang/StringBuilder;

    .line 776
    .line 777
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 778
    .line 779
    .line 780
    const p2, 0x7f1306ed

    .line 781
    .line 782
    .line 783
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 784
    .line 785
    .line 786
    move-result-object p2

    .line 787
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 788
    .line 789
    .line 790
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 791
    .line 792
    .line 793
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 794
    .line 795
    .line 796
    move-result-object p1

    .line 797
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 798
    .line 799
    .line 800
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 801
    .line 802
    .line 803
    const p0, 0x7f0a08bd

    .line 804
    .line 805
    .line 806
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 807
    .line 808
    .line 809
    move-result-object p0

    .line 810
    check-cast p0, Landroid/widget/TextView;

    .line 811
    .line 812
    new-instance p1, Ljava/lang/StringBuilder;

    .line 813
    .line 814
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 815
    .line 816
    .line 817
    iget p2, p3, Lcom/hiby/music/sdk/MediaInfo;->trackNo:I

    .line 818
    .line 819
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 820
    .line 821
    .line 822
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 823
    .line 824
    .line 825
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 826
    .line 827
    .line 828
    move-result-object p1

    .line 829
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 830
    .line 831
    .line 832
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 833
    .line 834
    .line 835
    const p0, 0x7f0a0265

    .line 836
    .line 837
    .line 838
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 839
    .line 840
    .line 841
    move-result-object p0

    .line 842
    check-cast p0, Landroid/widget/TextView;

    .line 843
    .line 844
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 845
    .line 846
    .line 847
    move-result-object p0

    .line 848
    check-cast p0, Landroid/view/View;

    .line 849
    .line 850
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 851
    .line 852
    .line 853
    const p0, 0x7f0a0832

    .line 854
    .line 855
    .line 856
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 857
    .line 858
    .line 859
    move-result-object p0

    .line 860
    check-cast p0, Landroid/widget/TextView;

    .line 861
    .line 862
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 863
    .line 864
    .line 865
    move-result-object p0

    .line 866
    check-cast p0, Landroid/view/View;

    .line 867
    .line 868
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 869
    .line 870
    .line 871
    const p0, 0x7f0a06c9

    .line 872
    .line 873
    .line 874
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 875
    .line 876
    .line 877
    move-result-object p0

    .line 878
    check-cast p0, Landroid/widget/TextView;

    .line 879
    .line 880
    new-instance p1, Ljava/lang/StringBuilder;

    .line 881
    .line 882
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 883
    .line 884
    .line 885
    const p2, 0x7f130563

    .line 886
    .line 887
    .line 888
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 889
    .line 890
    .line 891
    move-result-object p2

    .line 892
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 893
    .line 894
    .line 895
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 896
    .line 897
    .line 898
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 899
    .line 900
    .line 901
    move-result-object p1

    .line 902
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 903
    .line 904
    .line 905
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 906
    .line 907
    .line 908
    const p0, 0x7f0a06c8

    .line 909
    .line 910
    .line 911
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 912
    .line 913
    .line 914
    move-result-object p0

    .line 915
    check-cast p0, Landroid/widget/TextView;

    .line 916
    .line 917
    iget p1, p3, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 918
    .line 919
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->readableAudioQuality(I)Ljava/lang/String;

    .line 920
    .line 921
    .line 922
    move-result-object p1

    .line 923
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 924
    .line 925
    .line 926
    const p0, 0x7f0a007f

    .line 927
    .line 928
    .line 929
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 930
    .line 931
    .line 932
    move-result-object p0

    .line 933
    check-cast p0, Landroid/widget/TextView;

    .line 934
    .line 935
    new-instance p1, Ljava/lang/StringBuilder;

    .line 936
    .line 937
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 938
    .line 939
    .line 940
    const p2, 0x7f130066

    .line 941
    .line 942
    .line 943
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 944
    .line 945
    .line 946
    move-result-object p2

    .line 947
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 948
    .line 949
    .line 950
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 951
    .line 952
    .line 953
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 954
    .line 955
    .line 956
    move-result-object p1

    .line 957
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 958
    .line 959
    .line 960
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 961
    .line 962
    .line 963
    const p0, 0x7f0a007e

    .line 964
    .line 965
    .line 966
    invoke-virtual {v8, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 967
    .line 968
    .line 969
    move-result-object p0

    .line 970
    check-cast p0, Landroid/widget/TextView;

    .line 971
    .line 972
    const-string p1, "sDefaultsAlbumArtistName"

    .line 973
    .line 974
    iget-object p2, p3, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 975
    .line 976
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 977
    .line 978
    .line 979
    move-result p1

    .line 980
    if-eqz p1, :cond_8

    .line 981
    .line 982
    goto :goto_6

    .line 983
    :cond_8
    iget-object v9, p3, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 984
    .line 985
    :goto_6
    invoke-virtual {p0, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 986
    .line 987
    .line 988
    return-void
.end method

.method private static showAudioInfoForTidalAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Landroid/content/Context;LP6/A;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->getInstance()Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/tools/AudioOptionTool$19;

    .line 6
    .line 7
    invoke-direct {v1, p2, p0, p3}, Lcom/auraudio/music/tools/AudioOptionTool$19;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LP6/A;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p0, p1, v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->getOnlineAudioMeta(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private static showCharsetsDialog(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {}, LX4/a;->d()LX4/a;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1, v0}, LX4/a;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v2, LP6/n;

    .line 18
    .line 19
    invoke-direct {v2, p0}, LP6/n;-><init>(Landroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Lcom/auraudio/music/tools/M;

    .line 23
    .line 24
    invoke-direct {v3, v0, p1, p0}, Lcom/auraudio/music/tools/M;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/app/Activity;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, v3}, LP6/n;->setOnSelectedListener(LP6/n$e;)V

    .line 28
    .line 29
    .line 30
    const p1, 0x7f13015c

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {v2, p0, v1}, LP6/n;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public static showCreatePlaylistDialog(Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;ZZ)V
    .locals 2

    .line 1
    new-instance p2, Ljava/lang/Exception;

    .line 2
    .line 3
    invoke-direct {p2}, Ljava/lang/Exception;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 7
    .line 8
    .line 9
    new-instance p2, LP6/A;

    .line 10
    .line 11
    const v0, 0x7f140154

    .line 12
    .line 13
    .line 14
    const/16 v1, 0x60

    .line 15
    .line 16
    invoke-direct {p2, p0, v0, v1}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-virtual {p2, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 21
    .line 22
    .line 23
    const v0, 0x7f0d00c9

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2, v0}, LP6/A;->o(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2}, LP6/A;->s()Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const v1, 0x7f0a02bf

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Landroid/widget/EditText;

    .line 41
    .line 42
    invoke-static {p0, p2, p3, p1, v0}, Lcom/auraudio/music/tools/AudioOptionTool;->initContentUI(Landroid/content/Context;LP6/A;ZLcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;Landroid/widget/EditText;)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->showSoftInputRunnable:Lcom/auraudio/music/tools/AudioOptionTool$ShowSoftInputRunnable;

    .line 46
    .line 47
    invoke-virtual {p0, v0, p2}, Lcom/auraudio/music/tools/AudioOptionTool$ShowSoftInputRunnable;->setComponent(Landroid/widget/EditText;Landroid/app/Dialog;)V

    .line 48
    .line 49
    .line 50
    new-instance p0, Lcom/auraudio/music/tools/J;

    .line 51
    .line 52
    invoke-direct {p0}, Lcom/auraudio/music/tools/J;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, p0}, LP6/A;->setOnDialogShowListener(LP6/A$f;)V

    .line 56
    .line 57
    .line 58
    new-instance p0, Lcom/auraudio/music/tools/L;

    .line 59
    .line 60
    invoke-direct {p0, v0}, Lcom/auraudio/music/tools/L;-><init>(Landroid/widget/EditText;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2, p0}, LP6/A;->P(LP6/A$g;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p2}, LP6/A;->show()V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method private static showDefaultInfo(Landroid/content/Context;LP6/A;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const v0, 0x7f13035a

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const v1, 0x7f0a05be

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Landroid/widget/TextView;

    .line 24
    .line 25
    new-instance v2, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const v3, 0x7f130635

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v3, ":"

    .line 41
    .line 42
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 53
    .line 54
    .line 55
    const v1, 0x7f0a05bd

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Landroid/widget/TextView;

    .line 63
    .line 64
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 65
    .line 66
    .line 67
    const v1, 0x7f0a0097

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Landroid/widget/TextView;

    .line 75
    .line 76
    new-instance v2, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    const v4, 0x7f130012

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 99
    .line 100
    .line 101
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 102
    .line 103
    .line 104
    const v1, 0x7f0a007d

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    check-cast v1, Landroid/widget/TextView;

    .line 112
    .line 113
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 114
    .line 115
    .line 116
    const v1, 0x7f0a00ba

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    check-cast v1, Landroid/widget/TextView;

    .line 124
    .line 125
    new-instance v2, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 128
    .line 129
    .line 130
    const v4, 0x7f130013

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 148
    .line 149
    .line 150
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 151
    .line 152
    .line 153
    const v1, 0x7f0a00b9

    .line 154
    .line 155
    .line 156
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    check-cast v1, Landroid/widget/TextView;

    .line 161
    .line 162
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 163
    .line 164
    .line 165
    const v1, 0x7f0a0a3b

    .line 166
    .line 167
    .line 168
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    check-cast v1, Landroid/widget/TextView;

    .line 173
    .line 174
    new-instance v2, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    .line 178
    .line 179
    const v4, 0x7f13001f

    .line 180
    .line 181
    .line 182
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 197
    .line 198
    .line 199
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 200
    .line 201
    .line 202
    const v1, 0x7f0a0a3a

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    check-cast v1, Landroid/widget/TextView;

    .line 210
    .line 211
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 212
    .line 213
    .line 214
    const v1, 0x7f0a0843

    .line 215
    .line 216
    .line 217
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    check-cast v1, Landroid/widget/TextView;

    .line 222
    .line 223
    new-instance v2, Ljava/lang/StringBuilder;

    .line 224
    .line 225
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 226
    .line 227
    .line 228
    const v4, 0x7f13001c

    .line 229
    .line 230
    .line 231
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 246
    .line 247
    .line 248
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 249
    .line 250
    .line 251
    const v1, 0x7f0a0841

    .line 252
    .line 253
    .line 254
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    check-cast v1, Landroid/widget/TextView;

    .line 259
    .line 260
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 261
    .line 262
    .line 263
    const v1, 0x7f0a0493

    .line 264
    .line 265
    .line 266
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    check-cast v1, Landroid/widget/TextView;

    .line 271
    .line 272
    new-instance v2, Ljava/lang/StringBuilder;

    .line 273
    .line 274
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 275
    .line 276
    .line 277
    const v4, 0x7f13001d

    .line 278
    .line 279
    .line 280
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v4

    .line 284
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 295
    .line 296
    .line 297
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 298
    .line 299
    .line 300
    const v1, 0x7f0a0492

    .line 301
    .line 302
    .line 303
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 304
    .line 305
    .line 306
    move-result-object v1

    .line 307
    check-cast v1, Landroid/widget/TextView;

    .line 308
    .line 309
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 310
    .line 311
    .line 312
    const v1, 0x7f0a07c4

    .line 313
    .line 314
    .line 315
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    check-cast v1, Landroid/widget/TextView;

    .line 320
    .line 321
    new-instance v2, Ljava/lang/StringBuilder;

    .line 322
    .line 323
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 324
    .line 325
    .line 326
    const v4, 0x7f13001b

    .line 327
    .line 328
    .line 329
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v4

    .line 333
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 344
    .line 345
    .line 346
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 347
    .line 348
    .line 349
    const v1, 0x7f0a07c3

    .line 350
    .line 351
    .line 352
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 353
    .line 354
    .line 355
    move-result-object v1

    .line 356
    check-cast v1, Landroid/widget/TextView;

    .line 357
    .line 358
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 359
    .line 360
    .line 361
    const v1, 0x7f0a00e9

    .line 362
    .line 363
    .line 364
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    check-cast v1, Landroid/widget/TextView;

    .line 369
    .line 370
    new-instance v2, Ljava/lang/StringBuilder;

    .line 371
    .line 372
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 373
    .line 374
    .line 375
    const v4, 0x7f1300cf

    .line 376
    .line 377
    .line 378
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v4

    .line 382
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 383
    .line 384
    .line 385
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 386
    .line 387
    .line 388
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v2

    .line 392
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 393
    .line 394
    .line 395
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 396
    .line 397
    .line 398
    const v1, 0x7f0a00e7

    .line 399
    .line 400
    .line 401
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 402
    .line 403
    .line 404
    move-result-object v1

    .line 405
    check-cast v1, Landroid/widget/TextView;

    .line 406
    .line 407
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 408
    .line 409
    .line 410
    const v1, 0x7f0a0755

    .line 411
    .line 412
    .line 413
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 414
    .line 415
    .line 416
    move-result-object v1

    .line 417
    check-cast v1, Landroid/widget/TextView;

    .line 418
    .line 419
    new-instance v2, Ljava/lang/StringBuilder;

    .line 420
    .line 421
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 422
    .line 423
    .line 424
    const v4, 0x7f130014

    .line 425
    .line 426
    .line 427
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v4

    .line 431
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 432
    .line 433
    .line 434
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 435
    .line 436
    .line 437
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v2

    .line 441
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 442
    .line 443
    .line 444
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 445
    .line 446
    .line 447
    const v1, 0x7f0a0754

    .line 448
    .line 449
    .line 450
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 451
    .line 452
    .line 453
    move-result-object v1

    .line 454
    check-cast v1, Landroid/widget/TextView;

    .line 455
    .line 456
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 457
    .line 458
    .line 459
    const v1, 0x7f0a0165

    .line 460
    .line 461
    .line 462
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 463
    .line 464
    .line 465
    move-result-object v1

    .line 466
    check-cast v1, Landroid/widget/TextView;

    .line 467
    .line 468
    new-instance v2, Ljava/lang/StringBuilder;

    .line 469
    .line 470
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 471
    .line 472
    .line 473
    const v4, 0x7f130015

    .line 474
    .line 475
    .line 476
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v4

    .line 480
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 481
    .line 482
    .line 483
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 484
    .line 485
    .line 486
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object v2

    .line 490
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 491
    .line 492
    .line 493
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 494
    .line 495
    .line 496
    const v1, 0x7f0a015e

    .line 497
    .line 498
    .line 499
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 500
    .line 501
    .line 502
    move-result-object v1

    .line 503
    check-cast v1, Landroid/widget/TextView;

    .line 504
    .line 505
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 506
    .line 507
    .line 508
    const v1, 0x7f0a0376

    .line 509
    .line 510
    .line 511
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 512
    .line 513
    .line 514
    move-result-object v1

    .line 515
    check-cast v1, Landroid/widget/TextView;

    .line 516
    .line 517
    new-instance v2, Ljava/lang/StringBuilder;

    .line 518
    .line 519
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 520
    .line 521
    .line 522
    const v4, 0x7f1302da

    .line 523
    .line 524
    .line 525
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v4

    .line 529
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 530
    .line 531
    .line 532
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 533
    .line 534
    .line 535
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 536
    .line 537
    .line 538
    move-result-object v2

    .line 539
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 540
    .line 541
    .line 542
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 543
    .line 544
    .line 545
    const v1, 0x7f0a0374

    .line 546
    .line 547
    .line 548
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 549
    .line 550
    .line 551
    move-result-object v1

    .line 552
    check-cast v1, Landroid/widget/TextView;

    .line 553
    .line 554
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 555
    .line 556
    .line 557
    const v1, 0x7f0a0659

    .line 558
    .line 559
    .line 560
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    check-cast v1, Landroid/widget/TextView;

    .line 565
    .line 566
    new-instance v2, Ljava/lang/StringBuilder;

    .line 567
    .line 568
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 569
    .line 570
    .line 571
    const v4, 0x7f13001a

    .line 572
    .line 573
    .line 574
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 575
    .line 576
    .line 577
    move-result-object v4

    .line 578
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 579
    .line 580
    .line 581
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 582
    .line 583
    .line 584
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 585
    .line 586
    .line 587
    move-result-object v2

    .line 588
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 589
    .line 590
    .line 591
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 592
    .line 593
    .line 594
    const v1, 0x7f0a0657

    .line 595
    .line 596
    .line 597
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 598
    .line 599
    .line 600
    move-result-object v1

    .line 601
    check-cast v1, Landroid/widget/TextView;

    .line 602
    .line 603
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 604
    .line 605
    .line 606
    const v1, 0x7f0a01b2

    .line 607
    .line 608
    .line 609
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 610
    .line 611
    .line 612
    move-result-object v1

    .line 613
    check-cast v1, Landroid/widget/TextView;

    .line 614
    .line 615
    const/16 v2, 0x8

    .line 616
    .line 617
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 618
    .line 619
    .line 620
    const v1, 0x7f0a08be

    .line 621
    .line 622
    .line 623
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 624
    .line 625
    .line 626
    move-result-object v1

    .line 627
    check-cast v1, Landroid/widget/TextView;

    .line 628
    .line 629
    new-instance v2, Ljava/lang/StringBuilder;

    .line 630
    .line 631
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 632
    .line 633
    .line 634
    const v4, 0x7f1306ed

    .line 635
    .line 636
    .line 637
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object v4

    .line 641
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 642
    .line 643
    .line 644
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 645
    .line 646
    .line 647
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 648
    .line 649
    .line 650
    move-result-object v2

    .line 651
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 652
    .line 653
    .line 654
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 655
    .line 656
    .line 657
    const v1, 0x7f0a08bd

    .line 658
    .line 659
    .line 660
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 661
    .line 662
    .line 663
    move-result-object v1

    .line 664
    check-cast v1, Landroid/widget/TextView;

    .line 665
    .line 666
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 667
    .line 668
    .line 669
    const v1, 0x7f0a0265

    .line 670
    .line 671
    .line 672
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 673
    .line 674
    .line 675
    move-result-object v1

    .line 676
    check-cast v1, Landroid/widget/TextView;

    .line 677
    .line 678
    new-instance v2, Ljava/lang/StringBuilder;

    .line 679
    .line 680
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 681
    .line 682
    .line 683
    const v4, 0x7f130202

    .line 684
    .line 685
    .line 686
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v4

    .line 690
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 691
    .line 692
    .line 693
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 694
    .line 695
    .line 696
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 697
    .line 698
    .line 699
    move-result-object v2

    .line 700
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 701
    .line 702
    .line 703
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 704
    .line 705
    .line 706
    const v1, 0x7f0a0264

    .line 707
    .line 708
    .line 709
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 710
    .line 711
    .line 712
    move-result-object v1

    .line 713
    check-cast v1, Landroid/widget/TextView;

    .line 714
    .line 715
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 716
    .line 717
    .line 718
    const v1, 0x7f0a067d

    .line 719
    .line 720
    .line 721
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 722
    .line 723
    .line 724
    move-result-object v1

    .line 725
    check-cast v1, Landroid/widget/TextView;

    .line 726
    .line 727
    new-instance v2, Ljava/lang/StringBuilder;

    .line 728
    .line 729
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 730
    .line 731
    .line 732
    const v4, 0x7f130496

    .line 733
    .line 734
    .line 735
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 736
    .line 737
    .line 738
    move-result-object v4

    .line 739
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 740
    .line 741
    .line 742
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 743
    .line 744
    .line 745
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 746
    .line 747
    .line 748
    move-result-object v2

    .line 749
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 750
    .line 751
    .line 752
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 753
    .line 754
    .line 755
    const v1, 0x7f0a00a2

    .line 756
    .line 757
    .line 758
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 759
    .line 760
    .line 761
    move-result-object v1

    .line 762
    check-cast v1, Landroid/widget/TextView;

    .line 763
    .line 764
    const-string v2, "0"

    .line 765
    .line 766
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 767
    .line 768
    .line 769
    const v1, 0x7f0a0832

    .line 770
    .line 771
    .line 772
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 773
    .line 774
    .line 775
    move-result-object v1

    .line 776
    check-cast v1, Landroid/widget/TextView;

    .line 777
    .line 778
    new-instance v2, Ljava/lang/StringBuilder;

    .line 779
    .line 780
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 781
    .line 782
    .line 783
    const v4, 0x7f13065c

    .line 784
    .line 785
    .line 786
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 787
    .line 788
    .line 789
    move-result-object v4

    .line 790
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 791
    .line 792
    .line 793
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 794
    .line 795
    .line 796
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 797
    .line 798
    .line 799
    move-result-object v2

    .line 800
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 801
    .line 802
    .line 803
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 804
    .line 805
    .line 806
    const v1, 0x7f0a0831

    .line 807
    .line 808
    .line 809
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 810
    .line 811
    .line 812
    move-result-object v1

    .line 813
    check-cast v1, Landroid/widget/TextView;

    .line 814
    .line 815
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 816
    .line 817
    .line 818
    const v1, 0x7f0a06c9

    .line 819
    .line 820
    .line 821
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 822
    .line 823
    .line 824
    move-result-object v1

    .line 825
    check-cast v1, Landroid/widget/TextView;

    .line 826
    .line 827
    new-instance v2, Ljava/lang/StringBuilder;

    .line 828
    .line 829
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 830
    .line 831
    .line 832
    const v4, 0x7f130563

    .line 833
    .line 834
    .line 835
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 836
    .line 837
    .line 838
    move-result-object v4

    .line 839
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 840
    .line 841
    .line 842
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 843
    .line 844
    .line 845
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 846
    .line 847
    .line 848
    move-result-object v2

    .line 849
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 850
    .line 851
    .line 852
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 853
    .line 854
    .line 855
    const v1, 0x7f0a06c8

    .line 856
    .line 857
    .line 858
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 859
    .line 860
    .line 861
    move-result-object v1

    .line 862
    check-cast v1, Landroid/widget/TextView;

    .line 863
    .line 864
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 865
    .line 866
    .line 867
    const v1, 0x7f0a007f

    .line 868
    .line 869
    .line 870
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 871
    .line 872
    .line 873
    move-result-object v1

    .line 874
    check-cast v1, Landroid/widget/TextView;

    .line 875
    .line 876
    new-instance v2, Ljava/lang/StringBuilder;

    .line 877
    .line 878
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 879
    .line 880
    .line 881
    const v4, 0x7f130066

    .line 882
    .line 883
    .line 884
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 885
    .line 886
    .line 887
    move-result-object p0

    .line 888
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 889
    .line 890
    .line 891
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 892
    .line 893
    .line 894
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 895
    .line 896
    .line 897
    move-result-object p0

    .line 898
    invoke-virtual {v1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 899
    .line 900
    .line 901
    invoke-static {v1}, Lcom/auraudio/music/tools/AudioOptionTool;->setContentDescriptionWithoutWhiteSymbol(Landroid/widget/TextView;)V

    .line 902
    .line 903
    .line 904
    const p0, 0x7f0a007e

    .line 905
    .line 906
    .line 907
    invoke-virtual {p1, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 908
    .line 909
    .line 910
    move-result-object p0

    .line 911
    check-cast p0, Landroid/widget/TextView;

    .line 912
    .line 913
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 914
    .line 915
    .line 916
    return-void
.end method

.method public static showKeyboard(Landroid/widget/EditText;Landroid/app/Dialog;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const-string v1, "input_method"

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    invoke-virtual {p0, p1}, Landroid/view/View;->setFocusable(Z)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->requestFocus()Z

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Landroid/view/inputmethod/InputMethodManager;

    .line 33
    .line 34
    invoke-virtual {p1, p0, v0}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Landroid/view/inputmethod/InputMethodManager;

    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p1, p0, v0}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 53
    .line 54
    .line 55
    :cond_1
    :goto_0
    return-void
.end method

.method public static showLoaddingDialog(Landroid/content/Context;Ljava/lang/String;Z)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mLoaddingDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0, p1}, LP6/K;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Dialog;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sput-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mLoaddingDialog:Landroid/app/Dialog;

    .line 10
    .line 11
    :cond_0
    sget-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mLoaddingDialog:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Dialog;->isShowing()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_2

    .line 18
    .line 19
    sget-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mLoaddingDialog:Landroid/app/Dialog;

    .line 20
    .line 21
    const p2, 0x7f0a08e6

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p2}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Landroid/widget/TextView;

    .line 29
    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void

    .line 36
    :cond_2
    sget-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mLoaddingDialog:Landroid/app/Dialog;

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 39
    .line 40
    .line 41
    sget-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mLoaddingDialog:Landroid/app/Dialog;

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/app/Dialog;->getOwnerActivity()Landroid/app/Activity;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    if-eqz p0, :cond_3

    .line 48
    .line 49
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-nez p1, :cond_3

    .line 54
    .line 55
    sget-object p1, Lcom/auraudio/music/tools/AudioOptionTool;->mLoaddingDialog:Landroid/app/Dialog;

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 58
    .line 59
    .line 60
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->getInstance()Lcom/auraudio/music/tools/AudioOptionTool;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1, p0}, Lcom/auraudio/music/tools/AudioOptionTool;->forbindScreenRotate(Landroid/app/Activity;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    return-void
.end method

.method public static showSongInfo(ILandroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 6

    .line 1
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "###showSongInfo audio->"

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    if-nez p1, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    if-eqz p0, :cond_7

    if-nez p2, :cond_1

    goto/16 :goto_3

    .line 3
    :cond_1
    new-instance p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;-><init>(Landroid/content/Context;)V

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->queryPlayCountByDisplayName(Ljava/lang/String;)I

    move-result p0

    .line 4
    sput-object p2, Lcom/auraudio/music/tools/AudioOptionTool;->audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isMmqEncoding()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_2

    const/4 v0, 0x1

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_0
    sput-boolean v0, Lcom/auraudio/music/tools/AudioOptionTool;->mTrueMmq:Z

    .line 6
    new-instance v0, LP6/A;

    const v3, 0x7f140154

    const/16 v4, 0x61

    invoke-direct {v0, p1, v3, v4}, LP6/A;-><init>(Landroid/content/Context;II)V

    sput-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    .line 7
    invoke-virtual {v0, v2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 8
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    const v3, 0x7f0d00b4

    invoke-virtual {v0, v3}, LP6/A;->n(I)V

    .line 9
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    iget-object v0, v0, LP6/A;->i:Landroid/view/View;

    const v3, 0x7f0a091d

    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    .line 10
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 11
    invoke-static {v3, p2}, Lcom/auraudio/music/tools/AudioOptionTool;->hasMetaEncodingSupported(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    move-result v4

    const/16 v5, 0x8

    if-eqz v4, :cond_3

    const/4 v4, 0x0

    goto :goto_1

    :cond_3
    const/16 v4, 0x8

    .line 12
    :goto_1
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 13
    invoke-virtual {v0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v4

    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setFlags(I)V

    .line 14
    invoke-virtual {v0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v4

    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 15
    new-instance v4, Lcom/auraudio/music/tools/C;

    invoke-direct {v4, p1, p2}, Lcom/auraudio/music/tools/C;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 16
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    const v4, 0x7f130631

    .line 17
    invoke-static {p1, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ","

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const v5, 0x7f130102

    invoke-static {p1, v5}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 19
    new-instance v4, Lcom/auraudio/music/tools/D;

    invoke-direct {v4}, Lcom/auraudio/music/tools/D;-><init>()V

    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 20
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 21
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    move-result-object v0

    const v4, 0x7f0a03e7

    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    .line 22
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object v4

    const v5, 0x7f08023e

    invoke-virtual {v4, v0, v5}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 23
    new-instance v4, Lcom/auraudio/music/tools/AudioOptionTool$17;

    invoke-direct {v4}, Lcom/auraudio/music/tools/AudioOptionTool$17;-><init>()V

    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 24
    :cond_4
    instance-of v0, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    if-eqz v0, :cond_5

    .line 25
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    invoke-static {p2, p1, v0}, Lcom/auraudio/music/tools/AudioOptionTool;->showAudioInfoForSonyAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;LP6/A;)V

    goto :goto_2

    .line 26
    :cond_5
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AudioOptionTool;->showDefaultInfo(Landroid/content/Context;LP6/A;)V

    const/4 v1, 0x1

    .line 27
    :goto_2
    move-object v0, p1

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    move-result v2

    if-nez v2, :cond_6

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_6

    .line 28
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    invoke-virtual {v0}, LP6/A;->show()V

    if-nez v1, :cond_6

    return-void

    .line 29
    :cond_6
    new-instance v0, Lcom/auraudio/music/tools/AudioOptionTool$18;

    invoke-direct {v0, p1, p2, p0, v3}, Lcom/auraudio/music/tools/AudioOptionTool$18;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;ILjava/lang/String;)V

    invoke-static {p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->cook(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V

    :cond_7
    :goto_3
    return-void
.end method

.method public static showSongInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/view/View$OnClickListener;)V
    .locals 7

    .line 30
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "###showSongInfo audio->"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    if-nez p0, :cond_0

    return-void

    .line 31
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    if-eqz v0, :cond_6

    if-nez p1, :cond_1

    goto/16 :goto_2

    .line 32
    :cond_1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;-><init>(Landroid/content/Context;)V

    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->queryPlayCountByDisplayName(Ljava/lang/String;)I

    move-result v0

    .line 33
    sput-object p1, Lcom/auraudio/music/tools/AudioOptionTool;->audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isMmqEncoding()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-ne v1, v3, :cond_2

    const/4 v1, 0x1

    goto :goto_0

    :cond_2
    const/4 v1, 0x0

    :goto_0
    sput-boolean v1, Lcom/auraudio/music/tools/AudioOptionTool;->mTrueMmq:Z

    .line 35
    new-instance v1, LP6/A;

    const v4, 0x7f140154

    const/16 v5, 0x61

    invoke-direct {v1, p0, v4, v5}, LP6/A;-><init>(Landroid/content/Context;II)V

    sput-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    .line 36
    invoke-virtual {v1, v3}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 37
    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    const v4, 0x7f0d00b5

    invoke-virtual {v1, v4}, LP6/A;->n(I)V

    .line 38
    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    iget-object v1, v1, LP6/A;->i:Landroid/view/View;

    const v4, 0x7f0a091d

    invoke-virtual {v1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    .line 39
    sget-object v4, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    iget-object v4, v4, LP6/A;->i:Landroid/view/View;

    const v5, 0x7f0a091f

    invoke-virtual {v4, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/TextView;

    .line 40
    invoke-virtual {v1}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v5

    const/16 v6, 0x8

    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setFlags(I)V

    .line 41
    invoke-virtual {v1}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v5

    invoke-virtual {v5, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 42
    invoke-virtual {v4}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v5

    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setFlags(I)V

    .line 43
    invoke-virtual {v4}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v5

    invoke-virtual {v5, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 44
    new-instance v5, Lcom/auraudio/music/tools/X;

    invoke-direct {v5, p0, p1}, Lcom/auraudio/music/tools/X;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    invoke-virtual {v1, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 45
    new-instance v1, Lcom/auraudio/music/tools/Y;

    invoke-direct {v1, p2}, Lcom/auraudio/music/tools/Y;-><init>(Landroid/view/View$OnClickListener;)V

    invoke-virtual {v4, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 46
    sget-object p2, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    iget-object p2, p2, LP6/A;->f:Landroid/widget/TextView;

    const v1, 0x7f130631

    .line 47
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, ","

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const v4, 0x7f130102

    invoke-static {p0, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 49
    new-instance v1, Lcom/auraudio/music/tools/Z;

    invoke-direct {v1}, Lcom/auraudio/music/tools/Z;-><init>()V

    invoke-virtual {p2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 50
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    move-result p2

    if-eqz p2, :cond_3

    .line 51
    sget-object p2, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    invoke-virtual {p2}, LP6/A;->s()Landroid/view/View;

    move-result-object p2

    const v1, 0x7f0a03e7

    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/ImageView;

    .line 52
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object v1

    const v4, 0x7f08023e

    invoke-virtual {v1, p2, v4}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 53
    new-instance v1, Lcom/auraudio/music/tools/AudioOptionTool$31;

    invoke-direct {v1}, Lcom/auraudio/music/tools/AudioOptionTool$31;-><init>()V

    invoke-virtual {p2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 54
    :cond_3
    instance-of p2, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    if-eqz p2, :cond_4

    .line 55
    sget-object p2, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    invoke-static {p1, p0, p2}, Lcom/auraudio/music/tools/AudioOptionTool;->showAudioInfoForSonyAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;LP6/A;)V

    goto :goto_1

    .line 56
    :cond_4
    sget-object p2, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    invoke-static {p0, p2}, Lcom/auraudio/music/tools/AudioOptionTool;->showDefaultInfo(Landroid/content/Context;LP6/A;)V

    const/4 v2, 0x1

    .line 57
    :goto_1
    move-object p2, p0

    check-cast p2, Landroid/app/Activity;

    invoke-virtual {p2}, Landroid/app/Activity;->isDestroyed()Z

    move-result v1

    if-nez v1, :cond_5

    invoke-virtual {p2}, Landroid/app/Activity;->isFinishing()Z

    move-result p2

    if-nez p2, :cond_5

    .line 58
    sget-object p2, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    invoke-virtual {p2}, LP6/A;->show()V

    if-nez v2, :cond_5

    return-void

    .line 59
    :cond_5
    new-instance p2, Lcom/auraudio/music/tools/AudioOptionTool$32;

    invoke-direct {p2, p0, v0}, Lcom/auraudio/music/tools/AudioOptionTool$32;-><init>(Landroid/content/Context;I)V

    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->cook(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V

    :cond_6
    :goto_2
    return-void
.end method

.method public static showSortDialog(II)V
    .locals 7

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sget-wide v2, Lcom/auraudio/music/tools/AudioOptionTool;->lastUpdateSortDialogTime:J

    .line 6
    .line 7
    sub-long v2, v0, v2

    .line 8
    .line 9
    const-wide/16 v4, 0xc8

    .line 10
    .line 11
    cmp-long v6, v2, v4

    .line 12
    .line 13
    if-gez v6, :cond_0

    .line 14
    .line 15
    if-ge p0, p1, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    sput-wide v0, Lcom/auraudio/music/tools/AudioOptionTool;->lastUpdateSortDialogTime:J

    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getTopActivity()Landroid/app/Activity;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_5

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_5

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_1
    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->mSortDialog:LP6/v1;

    .line 40
    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->mDialogActivityRef:Ljava/lang/ref/WeakReference;

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Landroid/app/Activity;

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    move-object v1, v2

    .line 56
    :goto_0
    if-eq v1, v0, :cond_3

    .line 57
    .line 58
    :try_start_0
    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->mSortDialog:LP6/v1;

    .line 59
    .line 60
    invoke-virtual {v1}, LP6/v1;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :catchall_0
    move-exception v1

    .line 65
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 66
    .line 67
    .line 68
    :goto_1
    sput-object v2, Lcom/auraudio/music/tools/AudioOptionTool;->mSortDialog:LP6/v1;

    .line 69
    .line 70
    :cond_3
    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->mSortDialog:LP6/v1;

    .line 71
    .line 72
    if-nez v1, :cond_4

    .line 73
    .line 74
    new-instance v1, LP6/v1;

    .line 75
    .line 76
    invoke-direct {v1, v0}, LP6/v1;-><init>(Landroid/content/Context;)V

    .line 77
    .line 78
    .line 79
    sput-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->mSortDialog:LP6/v1;

    .line 80
    .line 81
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 82
    .line 83
    invoke-direct {v1, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    sput-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->mDialogActivityRef:Ljava/lang/ref/WeakReference;

    .line 87
    .line 88
    :cond_4
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSortDialog:LP6/v1;

    .line 89
    .line 90
    const v1, 0x7f1301d4

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v1}, LP6/v1;->l(I)V

    .line 94
    .line 95
    .line 96
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSortDialog:LP6/v1;

    .line 97
    .line 98
    invoke-virtual {v0}, LP6/v1;->m()V

    .line 99
    .line 100
    .line 101
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSortDialog:LP6/v1;

    .line 102
    .line 103
    invoke-virtual {v0, p1}, LP6/v1;->k(I)V

    .line 104
    .line 105
    .line 106
    sget-object p1, Lcom/auraudio/music/tools/AudioOptionTool;->mSortDialog:LP6/v1;

    .line 107
    .line 108
    invoke-virtual {p1, p0}, LP6/v1;->n(I)V

    .line 109
    .line 110
    .line 111
    :cond_5
    :goto_2
    return-void
.end method

.method public static stringFilter(Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/regex/PatternSyntaxException;
        }
    .end annotation

    .line 1
    const-string v0, "[`~!@#$%^&*()+=|{}\':;\',\\[\\].<>/?~\uff01@#\uffe5%\u2026\u2026&*\uff08\uff09\u2014\u2014+|{}\u3010\u3011\u2018\uff1b\uff1a\u201d\u201c\u2019\u3002\uff0c\u3001\uff1f]"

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

.method public static synthetic t(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$downloadSong$11(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    return-void
.end method

.method public static textViewCopyListener(Landroid/widget/TextView;Landroid/content/Context;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 3
    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/tools/AudioOptionTool$21;

    .line 6
    .line 7
    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/tools/AudioOptionTool$21;-><init>(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private static declared-synchronized triggerSort()V
    .locals 5

    .line 1
    const-class v0, Lcom/auraudio/music/tools/AudioOptionTool;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->sortThread:Landroid/os/HandlerThread;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, Landroid/os/HandlerThread;

    .line 9
    .line 10
    const-string v2, "AudioSortThread"

    .line 11
    .line 12
    invoke-direct {v1, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sput-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->sortThread:Landroid/os/HandlerThread;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 18
    .line 19
    .line 20
    new-instance v1, Landroid/os/Handler;

    .line 21
    .line 22
    sget-object v2, Lcom/auraudio/music/tools/AudioOptionTool;->sortThread:Landroid/os/HandlerThread;

    .line 23
    .line 24
    invoke-virtual {v2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 29
    .line 30
    .line 31
    sput-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->sortHandler:Landroid/os/Handler;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    :goto_0
    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->sortHandler:Landroid/os/Handler;

    .line 37
    .line 38
    sget-object v2, Lcom/auraudio/music/tools/AudioOptionTool;->sortRunnable:Ljava/lang/Runnable;

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 41
    .line 42
    .line 43
    sget-object v1, Lcom/auraudio/music/tools/AudioOptionTool;->sortHandler:Landroid/os/Handler;

    .line 44
    .line 45
    const-wide/16 v3, 0x3e8

    .line 46
    .line 47
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    .line 50
    monitor-exit v0

    .line 51
    return-void

    .line 52
    :goto_1
    monitor-exit v0

    .line 53
    throw v1
.end method

.method public static synthetic u(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$showSongInfo$23(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/view/View;)V

    return-void
.end method

.method private static updataFormateValueAndSampleName(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mFormatV:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mSamplerate_name:Landroid/widget/TextView;

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p1, ": "

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private static updataPlaylistDialog(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;",
            "Z)V"
        }
    .end annotation

    .line 1
    if-nez p4, :cond_0

    .line 2
    .line 3
    sget-object p4, Lcom/auraudio/music/tools/AudioOptionTool;->mAddDialog:LP6/A;

    .line 4
    .line 5
    if-nez p4, :cond_1

    .line 6
    .line 7
    :cond_0
    new-instance p4, LP6/A;

    .line 8
    .line 9
    const v0, 0x7f14016a

    .line 10
    .line 11
    .line 12
    const/16 v1, 0x62

    .line 13
    .line 14
    invoke-direct {p4, p0, v0, v1}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 15
    .line 16
    .line 17
    sput-object p4, Lcom/auraudio/music/tools/AudioOptionTool;->mAddDialog:LP6/A;

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-virtual {p4, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 21
    .line 22
    .line 23
    sget-object p4, Lcom/auraudio/music/tools/AudioOptionTool;->mAddDialog:LP6/A;

    .line 24
    .line 25
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    invoke-virtual {p4, p2}, LP6/A;->O(I)V

    .line 30
    .line 31
    .line 32
    sget-object p2, Lcom/auraudio/music/tools/AudioOptionTool;->mAddDialog:LP6/A;

    .line 33
    .line 34
    const p4, 0x7f0d00e5

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, p4}, LP6/A;->m(I)V

    .line 38
    .line 39
    .line 40
    sget-object p2, Lcom/auraudio/music/tools/AudioOptionTool;->mAddDialog:LP6/A;

    .line 41
    .line 42
    invoke-static {p0, p2, p1, p3}, Lcom/auraudio/music/tools/AudioOptionTool;->initContentUI(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    sget-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mAddDialog:LP6/A;

    .line 46
    .line 47
    if-eqz p0, :cond_2

    .line 48
    .line 49
    invoke-virtual {p0}, Landroid/app/Dialog;->isShowing()Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    if-nez p0, :cond_2

    .line 54
    .line 55
    sget-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mAddDialog:LP6/A;

    .line 56
    .line 57
    invoke-virtual {p0}, LP6/A;->show()V

    .line 58
    .line 59
    .line 60
    :cond_2
    sget-object p0, Lcom/auraudio/music/tools/AudioOptionTool;->mAddAdapter:Landroid/widget/Adapter;

    .line 61
    .line 62
    if-eqz p0, :cond_3

    .line 63
    .line 64
    check-cast p0, Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter;

    .line 65
    .line 66
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->getPlaylistList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter;->setDatas(Ljava/util/List;)V

    .line 71
    .line 72
    .line 73
    :cond_3
    return-void
.end method

.method private static updataSmplerateValuesShow(F)V
    .locals 6

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSamplerate_values:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    float-to-double v2, p0

    const-wide v4, 0x408f400000000000L    # 1000.0

    div-double/2addr v2, v4

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string p0, " kHz"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private static updataSmplerateValuesShow(Ljava/lang/String;)V
    .locals 1

    .line 2
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSamplerate_values:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public static userNameStringFilter(Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/regex/PatternSyntaxException;
        }
    .end annotation

    .line 1
    const-string v0, "[\\\\:|\"*\\[\\]<>/\uff1f]"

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

.method public static synthetic v(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$showSongInfo$25(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$initContentUI$2(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$static$20()V

    return-void
.end method

.method public static synthetic y(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/app/Activity;LP6/n$d;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$showCharsetsDialog$22(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/app/Activity;LP6/n$d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z(Landroid/content/Context;Ljava/lang/StringBuilder;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->lambda$downloadSongForComeFromImpl2$15(Landroid/content/Context;Ljava/lang/StringBuilder;)V

    return-void
.end method


# virtual methods
.method public addListener(Lcom/auraudio/music/tools/AudioOptionTool$AudioOptionCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool;->mCabllbacks:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addSongToFav(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlaylistName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getFavPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    new-instance v3, Lcom/auraudio/music/tools/AudioOptionTool$2;

    .line 22
    .line 23
    new-instance v4, Ljava/lang/ref/WeakReference;

    .line 24
    .line 25
    check-cast p1, Landroid/app/Activity;

    .line 26
    .line 27
    invoke-direct {v4, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {v3, p0, v4}, Lcom/auraudio/music/tools/AudioOptionTool$2;-><init>(Lcom/auraudio/music/tools/AudioOptionTool;Ljava/lang/ref/WeakReference;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v1, v0, p2, v2, v3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->addToPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 1

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    sget-object p3, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;->OTHER:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;

    invoke-virtual {p0, p1, p2, v0, p3}, Lcom/auraudio/music/tools/AudioOptionTool;->addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V

    return-void
.end method

.method public addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;ILcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V
    .locals 1

    .line 10
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    invoke-virtual {p0, p1, p2, v0, p4}, Lcom/auraudio/music/tools/AudioOptionTool;->addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V

    return-void
.end method

.method public addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V
    .locals 3

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    .line 4
    :goto_0
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    move-result v2

    if-ge v1, v2, :cond_0

    .line 5
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, v0, p3}, Lcom/auraudio/music/tools/AudioOptionTool;->addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V

    return-void
.end method

.method public addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;",
            ")V"
        }
    .end annotation

    .line 13
    new-instance v6, Lcom/auraudio/music/tools/AudioOptionTool$5;

    move-object v0, v6

    move-object v1, p0

    move-object v2, p2

    move-object v3, p3

    move-object v4, p1

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/tools/AudioOptionTool$5;-><init>(Lcom/auraudio/music/tools/AudioOptionTool;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V

    invoke-virtual {p0, p1, v6}, Lcom/auraudio/music/tools/AudioOptionTool;->showPlaylistContentDialog(Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;)V

    return-void
.end method

.method public addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/event/ComeFrom;",
            ")V"
        }
    .end annotation

    .line 14
    new-instance v7, Lcom/auraudio/music/tools/AudioOptionTool$6;

    move-object v0, v7

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/tools/AudioOptionTool$6;-><init>(Lcom/auraudio/music/tools/AudioOptionTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    invoke-virtual {p0, p1, v7}, Lcom/auraudio/music/tools/AudioOptionTool;->showPlaylistContentDialog(Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;)V

    return-void
.end method

.method public addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/AudioOptionTool$3;

    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/tools/AudioOptionTool$3;-><init>(Lcom/auraudio/music/tools/AudioOptionTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/tools/AudioOptionTool;->showPlaylistContentDialog(Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;)V

    return-void
.end method

.method public dismisSongInfoDialog()V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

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
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mSongInfoDialog:LP6/A;

    .line 12
    .line 13
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public forbindScreenRotate(Landroid/app/Activity;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDefaultLandScreen()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getLanShowValue(Landroid/content/Context;Z)Z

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
    invoke-virtual {p1}, Landroid/app/Activity;->getRequestedOrientation()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, "RequestedOrientation"

    .line 21
    .line 22
    invoke-virtual {v1, v2, v0, p1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 23
    .line 24
    .line 25
    const-string v0, "window"

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroid/view/WindowManager;

    .line 32
    .line 33
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Landroid/view/Display;->getRotation()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    const/4 v1, 0x1

    .line 42
    if-eqz v0, :cond_4

    .line 43
    .line 44
    if-eq v0, v1, :cond_3

    .line 45
    .line 46
    const/4 v1, 0x2

    .line 47
    if-eq v0, v1, :cond_2

    .line 48
    .line 49
    const/4 v1, 0x3

    .line 50
    if-eq v0, v1, :cond_1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/16 v0, 0x8

    .line 54
    .line 55
    invoke-virtual {p1, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    const/16 v0, 0x9

    .line 60
    .line 61
    invoke-virtual {p1, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    const/4 v0, 0x0

    .line 66
    invoke-virtual {p1, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_4
    invoke-virtual {p1, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 71
    .line 72
    .line 73
    :goto_0
    return-void
.end method

.method public isShowLodingDialog()Z
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/AudioOptionTool;->mLoaddingDialog:Landroid/app/Dialog;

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
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public notifyAddSongCount(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool;->mCabllbacks:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/auraudio/music/tools/AudioOptionTool$OnResult;

    .line 20
    .line 21
    invoke-interface {v1, p1}, Lcom/auraudio/music/tools/AudioOptionTool$OnResult;->updateNum(I)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method

.method public notifyUpdateView()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool;->mCabllbacks:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/auraudio/music/tools/AudioOptionTool$OnResult;

    .line 20
    .line 21
    invoke-interface {v1}, Lcom/auraudio/music/tools/AudioOptionTool$OnResult;->updateView()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method

.method public openScreenRotate(Landroid/app/Activity;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDefaultLandScreen()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getLanShowValue(Landroid/content/Context;Z)Z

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "RequestedOrientation"

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-virtual {p1, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public removeAll()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool;->mCabllbacks:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, v0}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeListener(Lcom/auraudio/music/tools/AudioOptionTool$AudioOptionCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool;->mCabllbacks:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public showPlaylistContentDialog(Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/AudioOptionTool;->getAllPlaylistPersist(Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
