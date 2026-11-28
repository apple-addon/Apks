.class public Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$NotifyThread;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyGetEnsureDialogCallback;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestSAFCallback;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$ICueFileEncoding;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MoveFileResult;
    }
.end annotation


# static fields
.field public static final KEY_PERMISSION_PATH:Ljava/lang/String; = "key_file_permissions_json"

.field private static LOADIND_RETRY_WAIT_TIME:J = 0x1f4L

.field private static final MSG_NOTIFY_FOLDER_CONTENT_CHANGED:I = 0x1

.field private static final MSG_NOTIFY_INVALID_CACHE:I = 0x2

.field private static final RC_FILE_PERMISSION:I = 0x2711

.field private static final RC_FILE_PERMISSION_USING_RX:I = 0x2712

.field private static filterStartwords:[Ljava/lang/String;

.field private static filterStartwordsTV:[Ljava/lang/String;

.field private static volatile sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

.field private static sMediaFileFilter:Ljava/io/FilenameFilter;

.field private static specialDircetory:[Ljava/lang/String;

.field private static supportStartwords:[Ljava/lang/String;


# instance fields
.field private cueFileEncoding:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$ICueFileEncoding;

.field private isMounted:Z

.field private isSdMount:Ljava/lang/String;

.field private mCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mCache2:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mClients:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;",
            ">;"
        }
    .end annotation
.end field

.field private mEnsureDialog:Landroid/app/Dialog;

.field private mExtraData:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;",
            ">;"
        }
    .end annotation
.end field

.field private mFilterFolders:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

.field private mFilterModeCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mFilterModeCache2:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;",
            ">;"
        }
    .end annotation
.end field

.field private final mFilterModeLoadingAudioPath:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final mFilterModeLoadingPath:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field mGetEnsureDialogCallback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;

.field private mH:Landroid/os/Handler;

.field private final mLoadingAudioPath:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final mLoadingPath:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mPath2Observer:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;",
            ">;"
        }
    .end annotation
.end field

.field private mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

.field public mRxFilePermission:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

.field private mThread:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$NotifyThread;

.field private mTv_Cancel:Landroid/widget/TextView;

.field private mTv_Ensure:Landroid/widget/TextView;

.field private mUseSAF:Z

.field private mdeleteDireictryMusicAudioCount:I

.field private sActivity:Landroid/app/Activity;


# direct methods
.method static constructor <clinit>()V
    .locals 20

    .line 1
    const-string v0, "."

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->filterStartwords:[Ljava/lang/String;

    .line 8
    .line 9
    const-string v18, "Record"

    .line 10
    .line 11
    const-string v19, "Call"

    .line 12
    .line 13
    const-string v1, "Pictures"

    .line 14
    .line 15
    const-string v2, "DCIM"

    .line 16
    .line 17
    const-string v3, "."

    .line 18
    .line 19
    const-string v4, "LOST.DIR"

    .line 20
    .line 21
    const-string v5, "system"

    .line 22
    .line 23
    const-string v6, "Sdk"

    .line 24
    .line 25
    const-string v7, "360"

    .line 26
    .line 27
    const-string v8, "youku"

    .line 28
    .line 29
    const-string v9, "360Log"

    .line 30
    .line 31
    const-string v10, "tudou"

    .line 32
    .line 33
    const-string v11, "QQLive"

    .line 34
    .line 35
    const-string v12, "91PandaReader"

    .line 36
    .line 37
    const-string v13, "Amap"

    .line 38
    .line 39
    const-string v14, "Movies"

    .line 40
    .line 41
    const-string v15, "Android"

    .line 42
    .line 43
    const-string v16, "Iplayer"

    .line 44
    .line 45
    const-string v17, "iplayer"

    .line 46
    .line 47
    filled-new-array/range {v1 .. v19}, [Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->filterStartwordsTV:[Ljava/lang/String;

    .line 52
    .line 53
    const-string v0, "Android"

    .line 54
    .line 55
    const-string v1, "data"

    .line 56
    .line 57
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->supportStartwords:[Ljava/lang/String;

    .line 62
    .line 63
    const-string v0, "cn.kuwo.player"

    .line 64
    .line 65
    const-string v1, "fm.xiami.main"

    .line 66
    .line 67
    const-string v2, "com.netease.cloudmusic"

    .line 68
    .line 69
    const-string v3, "com.tencent.qqmusic"

    .line 70
    .line 71
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->specialDircetory:[Ljava/lang/String;

    .line 76
    .line 77
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$1;

    .line 78
    .line 79
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$1;-><init>()V

    .line 80
    .line 81
    .line 82
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sMediaFileFilter:Ljava/io/FilenameFilter;

    .line 83
    .line 84
    return-void
.end method

.method private constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mUseSAF:Z

    .line 6
    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingPath:Ljava/util/List;

    .line 13
    .line 14
    new-instance v1, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingAudioPath:Ljava/util/List;

    .line 20
    .line 21
    new-instance v1, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingPath:Ljava/util/List;

    .line 27
    .line 28
    new-instance v1, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingAudioPath:Ljava/util/List;

    .line 34
    .line 35
    new-instance v1, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mClients:Ljava/util/List;

    .line 41
    .line 42
    new-instance v1, Ljava/util/HashMap;

    .line 43
    .line 44
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mExtraData:Ljava/util/Map;

    .line 48
    .line 49
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 50
    .line 51
    const/4 v2, 0x3

    .line 52
    const/4 v3, 0x0

    .line 53
    invoke-direct {v1, p0, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;ILcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$1;)V

    .line 54
    .line 55
    .line 56
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 57
    .line 58
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 59
    .line 60
    invoke-direct {v1, p0, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;ILcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$1;)V

    .line 61
    .line 62
    .line 63
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 64
    .line 65
    new-instance v1, Ljava/util/HashMap;

    .line 66
    .line 67
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 68
    .line 69
    .line 70
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mPath2Observer:Ljava/util/HashMap;

    .line 71
    .line 72
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mdeleteDireictryMusicAudioCount:I

    .line 73
    .line 74
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 75
    .line 76
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRxFilePermission:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 80
    .line 81
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 82
    .line 83
    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache2:Ljava/util/Map;

    .line 87
    .line 88
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 89
    .line 90
    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 91
    .line 92
    .line 93
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache2:Ljava/util/Map;

    .line 94
    .line 95
    iput-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isSdMount:Ljava/lang/String;

    .line 96
    .line 97
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isMounted:Z

    .line 98
    .line 99
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$NotifyThread;

    .line 100
    .line 101
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$NotifyThread;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)V

    .line 102
    .line 103
    .line 104
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mThread:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$NotifyThread;

    .line 105
    .line 106
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 107
    .line 108
    .line 109
    new-instance v0, Landroid/os/Handler;

    .line 110
    .line 111
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mThread:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$NotifyThread;

    .line 112
    .line 113
    invoke-virtual {v1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mThread:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$NotifyThread;

    .line 118
    .line 119
    invoke-direct {v0, v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 120
    .line 121
    .line 122
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mH:Landroid/os/Handler;

    .line 123
    .line 124
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyGetEnsureDialogCallback;

    .line 125
    .line 126
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 127
    .line 128
    invoke-direct {v1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyGetEnsureDialogCallback;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 132
    .line 133
    .line 134
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRxFilePermission:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 135
    .line 136
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->setEnsureDialogCallback(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$GetEnsureDialogCallback;)V

    .line 137
    .line 138
    .line 139
    return-void
.end method

.method private ChangeMusicFromCatch(Ljava/util/List;Ljava/lang/String;I)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;",
            "Ljava/lang/String;",
            "I)",
            "Ljava/util/List<",
            "Ljava/util/HashMap;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    new-instance v1, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-direct {p0, v3, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->startToChangeMusicCount(Ljava/util/HashMap;Ljava/lang/String;I)Ljava/util/HashMap;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-nez p1, :cond_1

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_1
    return-object v1

    .line 41
    :cond_2
    return-object v0
.end method

.method public static synthetic a(Ljava/util/List;Ljava/io/File;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->lambda$loadFileForFilterMode$0(Ljava/util/List;Ljava/io/File;)Z

    move-result p0

    return p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->handleFolderContentChanged(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1500(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$1802(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1900(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)Landroid/app/Dialog;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mEnsureDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->handleInvalidateCache()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mClients:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mExtraData:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mPath2Observer:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mH:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)Landroid/app/Dialog;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getEnsureDialog(Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)Landroid/app/Dialog;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private acquirePermission(Ljava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;)V
    .locals 7
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    if-eqz p1, :cond_6

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_0
    sget v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_FAILED:I

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, "key_file_permissions_json"

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getGsonMapper()Lcom/google/gson/Gson;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    new-instance v4, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$13;

    .line 35
    .line 36
    invoke-direct {v4, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$13;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v4}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    :try_start_0
    invoke-virtual {v2, v1, v4}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Ljava/util/List;

    .line 48
    .line 49
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_2

    .line 58
    .line 59
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;

    .line 64
    .line 65
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;->access$1600(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    if-nez v4, :cond_1

    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;->access$1600(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    if-eqz v4, :cond_1

    .line 88
    .line 89
    sget v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_OK:I

    .line 90
    .line 91
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;->access$1700(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isUriPermissionGranted(Landroid/net/Uri;)Z

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    if-eqz v5, :cond_1

    .line 104
    .line 105
    invoke-virtual {v4}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;->access$1600(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v6

    .line 117
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    add-int/lit8 v6, v6, 0x1

    .line 122
    .line 123
    invoke-virtual {v5, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    invoke-static {v4, v1, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    new-instance v5, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 132
    .line 133
    new-instance v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    .line 134
    .line 135
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;->access$1600(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-direct {v6, v4, v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;-><init>(Landroid/net/Uri;Ljava/lang/String;Landroid/net/Uri;)V

    .line 140
    .line 141
    .line 142
    invoke-direct {v5, v0, p1, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;-><init>(ILjava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;)V

    .line 143
    .line 144
    .line 145
    invoke-interface {p2, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;->onResult(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :catch_0
    move-exception v0

    .line 150
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 151
    .line 152
    .line 153
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 154
    .line 155
    sget v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_FAILED:I

    .line 156
    .line 157
    invoke-direct {v0, v1, p1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;-><init>(ILjava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;)V

    .line 158
    .line 159
    .line 160
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;->onResult(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;)V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :cond_2
    sget v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_FAILED:I

    .line 165
    .line 166
    if-ne v0, v1, :cond_5

    .line 167
    .line 168
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sActivity:Landroid/app/Activity;

    .line 169
    .line 170
    if-nez v0, :cond_3

    .line 171
    .line 172
    const-string p1, "tag-f sActivity is null"

    .line 173
    .line 174
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    return-void

    .line 178
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 179
    .line 180
    if-eqz v0, :cond_4

    .line 181
    .line 182
    new-instance p1, Ljava/lang/StringBuilder;

    .line 183
    .line 184
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 185
    .line 186
    .line 187
    const-string p2, "tag-f request not null ! current request path is : "

    .line 188
    .line 189
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 193
    .line 194
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->file:Ljava/io/File;

    .line 195
    .line 196
    invoke-virtual {p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    return-void

    .line 211
    :cond_4
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 212
    .line 213
    invoke-direct {v0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;-><init>(Ljava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;)V

    .line 214
    .line 215
    .line 216
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 217
    .line 218
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$14;

    .line 219
    .line 220
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$14;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)V

    .line 221
    .line 222
    .line 223
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$15;

    .line 224
    .line 225
    invoke-direct {v1, p0, p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$15;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;Ljava/io/File;)V

    .line 226
    .line 227
    .line 228
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getEnsureDialog(Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)Landroid/app/Dialog;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 233
    .line 234
    .line 235
    :cond_5
    return-void

    .line 236
    :cond_6
    :goto_0
    const-string p1, "tag-f unexist file."

    .line 237
    .line 238
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    return-void
.end method

.method public static synthetic b(Ljava/util/List;Ljava/io/File;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->lambda$loadFileForFilterMode2$1(Ljava/util/List;Ljava/io/File;)Z

    move-result p0

    return p0
.end method

.method private static buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;
    .locals 2
    .annotation build Landroid/annotation/TargetApi;
        value = 0x15
    .end annotation

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    sget-object v0, Ljava/io/File;->separator:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const-string p1, ""

    .line 51
    .line 52
    :goto_0
    invoke-static {p0, p1}, Landroid/provider/DocumentsContract;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.method private changeMusicCount(Ljava/util/HashMap;Ljava/util/ArrayList;)Ljava/util/HashMap;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Ljava/lang/String;

    .line 13
    .line 14
    iget v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mdeleteDireictryMusicAudioCount:I

    .line 15
    .line 16
    invoke-direct {p0, p1, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->startToChangeMusicCount(Ljava/util/HashMap;Ljava/lang/String;I)Ljava/util/HashMap;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-object p1
.end method

.method private checkSdCardMounted(Ljava/lang/String;)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageUtils;->initSDcardList(Landroid/content/Context;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Ljava/io/File;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 p1, 0x0

    .line 38
    :goto_0
    return p1
.end method

.method private continueAllWatching()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mPath2Observer:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;

    .line 22
    .line 23
    invoke-virtual {v1}, Landroid/os/FileObserver;->startWatching()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method private copyImpl(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    new-instance p1, Ljava/io/File;

    .line 13
    .line 14
    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0, p1}, Lorg/apache/commons/io/FileUtils;->copyDirectoryToDirectory(Ljava/io/File;Ljava/io/File;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catch_0
    move-exception p1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance p1, Ljava/io/File;

    .line 24
    .line 25
    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v0, p1}, Lorg/apache/commons/io/FileUtils;->copyFileToDirectory(Ljava/io/File;Ljava/io/File;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    :goto_0
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    return p1
.end method

.method private copyOrMoveFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)Z
    .locals 10

    .line 1
    const-string v0, "meta_path"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/String;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    move-object v1, p1

    .line 19
    check-cast v1, Ljava/lang/String;

    .line 20
    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    return p1

    .line 25
    :cond_1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    if-nez p2, :cond_2

    .line 33
    .line 34
    return p1

    .line 35
    :cond_2
    new-instance v0, Ljava/io/File;

    .line 36
    .line 37
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v2}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    const/4 v4, 0x0

    .line 53
    if-eqz p3, :cond_3

    .line 54
    .line 55
    if-nez v3, :cond_3

    .line 56
    .line 57
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRxFilePermission:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 58
    .line 59
    new-instance v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;

    .line 60
    .line 61
    invoke-direct {v6, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v5, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->requestSync(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    iget v6, v5, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->resultCode:I

    .line 69
    .line 70
    if-eqz v6, :cond_4

    .line 71
    .line 72
    return p1

    .line 73
    :cond_3
    move-object v5, v4

    .line 74
    :cond_4
    invoke-virtual {p2, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-nez v2, :cond_5

    .line 79
    .line 80
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRxFilePermission:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 81
    .line 82
    new-instance v7, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;

    .line 83
    .line 84
    invoke-direct {v7, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v6, v7}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->requestSync(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    iget v7, v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->resultCode:I

    .line 92
    .line 93
    if-eqz v7, :cond_6

    .line 94
    .line 95
    return p1

    .line 96
    :cond_5
    move-object v6, v4

    .line 97
    :cond_6
    const/4 v7, 0x1

    .line 98
    if-eqz v2, :cond_7

    .line 99
    .line 100
    invoke-direct {p0, v1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->copyImpl(Ljava/lang/String;Ljava/lang/String;)Z

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    if-eqz p2, :cond_c

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_7
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getFileMiMeType(Ljava/lang/String;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    iget-object v2, v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    .line 112
    .line 113
    iget-object v8, v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->parentTreeUri:Landroid/net/Uri;

    .line 114
    .line 115
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->parentTreePath:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v9

    .line 121
    if-eqz v9, :cond_8

    .line 122
    .line 123
    const-string p2, ""

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_8
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    add-int/2addr v2, v7

    .line 131
    invoke-virtual {p2, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    :goto_0
    invoke-virtual {v8}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-static {v8, v2, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    invoke-static {v2, p2, v1, v8}, Landroid/provider/DocumentsContract;->createDocument(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 156
    .line 157
    .line 158
    move-result-object v4
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 159
    goto :goto_1

    .line 160
    :catch_0
    move-exception p2

    .line 161
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 162
    .line 163
    .line 164
    :goto_1
    if-eqz v4, :cond_c

    .line 165
    .line 166
    if-eqz p4, :cond_9

    .line 167
    .line 168
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mH:Landroid/os/Handler;

    .line 169
    .line 170
    iget-object p2, v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->file:Ljava/io/File;

    .line 171
    .line 172
    invoke-virtual {p2}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    invoke-virtual {p1, v7, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 181
    .line 182
    .line 183
    :cond_9
    :goto_2
    if-eqz p3, :cond_b

    .line 184
    .line 185
    if-eqz v3, :cond_a

    .line 186
    .line 187
    invoke-static {v0}, Lorg/apache/commons/io/FileUtils;->deleteQuietly(Ljava/io/File;)Z

    .line 188
    .line 189
    .line 190
    goto :goto_3

    .line 191
    :cond_a
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    iget-object p2, v5, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    .line 200
    .line 201
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->fileUri:Landroid/net/Uri;

    .line 202
    .line 203
    invoke-static {p1, p2}, Landroid/provider/DocumentsContract;->deleteDocument(Landroid/content/ContentResolver;Landroid/net/Uri;)Z
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 204
    .line 205
    .line 206
    goto :goto_3

    .line 207
    :catch_1
    move-exception p1

    .line 208
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 209
    .line 210
    .line 211
    :cond_b
    :goto_3
    return v7

    .line 212
    :cond_c
    return p1
.end method

.method private deleteFromLocalSaveFile(Ljava/lang/String;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "filestructure.txt"

    .line 16
    .line 17
    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->readData(Ljava/io/File;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->getInstances()Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->getNeedtoChangeMusicCountPath(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v3, Lorg/json/JSONObject;

    .line 36
    .line 37
    new-instance v4, Lorg/json/JSONObject;

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-direct {v4, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {p0, v4, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->toDeleteStringOfJSong(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/HashMap;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-direct {p0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->changeMusicCount(Ljava/util/HashMap;Ljava/util/ArrayList;)Ljava/util/HashMap;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-direct {v3, v1}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    const-string v2, "\\/"

    .line 62
    .line 63
    const-string v3, "/"

    .line 64
    .line 65
    invoke-virtual {v1, v2, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    if-eqz v1, :cond_1

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 76
    .line 77
    .line 78
    invoke-direct {p0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->writeData(Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->getInstances()Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->reFreshFilterRootFolder()V

    .line 86
    .line 87
    .line 88
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->notifySdCardChanged(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :catch_0
    move-exception p1

    .line 97
    const-string v0, "tag-d delete isDirectory is faile JSONException "

    .line 98
    .line 99
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 103
    .line 104
    .line 105
    :cond_1
    :goto_0
    return-void
.end method

.method private static documentTreeUriToPath(Landroid/net/Uri;)Ljava/lang/String;
    .locals 12
    .annotation build Landroid/annotation/TargetApi;
        value = 0x18
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/b;->a(Landroid/net/Uri;)Z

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
    return-object v1

    .line 9
    :cond_0
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v2, "storage"

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/os/storage/StorageManager;

    .line 20
    .line 21
    const-class v2, Landroid/os/storage/StorageManager;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/Class;->getMethods()[Ljava/lang/reflect/Method;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    array-length v3, v2

    .line 28
    const/4 v4, 0x0

    .line 29
    move-object v6, v1

    .line 30
    const/4 v5, 0x0

    .line 31
    :goto_0
    if-ge v5, v3, :cond_2

    .line 32
    .line 33
    aget-object v7, v2, v5

    .line 34
    .line 35
    invoke-virtual {v7}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v8

    .line 39
    const-string v9, "getVolumeList"

    .line 40
    .line 41
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    if-eqz v8, :cond_1

    .line 46
    .line 47
    invoke-virtual {v7}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 48
    .line 49
    .line 50
    move-result v8

    .line 51
    invoke-static {v8}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    if-nez v8, :cond_1

    .line 56
    .line 57
    move-object v6, v7

    .line 58
    goto :goto_1

    .line 59
    :catch_0
    move-exception v0

    .line 60
    goto/16 :goto_4

    .line 61
    .line 62
    :cond_1
    :goto_1
    add-int/lit8 v5, v5, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    const-string v2, "android.os.storage.StorageVolume"

    .line 66
    .line 67
    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    const-string v3, "mPath"

    .line 72
    .line 73
    invoke-virtual {v2, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    const/4 v5, 0x1

    .line 78
    invoke-virtual {v3, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 79
    .line 80
    .line 81
    const-string v7, "getState"

    .line 82
    .line 83
    new-array v8, v4, [Ljava/lang/Class;

    .line 84
    .line 85
    invoke-virtual {v2, v7, v8}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    const-string v8, "getUuid"

    .line 90
    .line 91
    new-array v9, v4, [Ljava/lang/Class;

    .line 92
    .line 93
    invoke-virtual {v2, v8, v9}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    if-eqz v6, :cond_5

    .line 98
    .line 99
    new-array v8, v4, [Ljava/lang/Object;

    .line 100
    .line 101
    invoke-virtual {v6, v0, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, [Ljava/lang/Object;

    .line 106
    .line 107
    array-length v6, v0

    .line 108
    const/4 v8, 0x0

    .line 109
    :goto_2
    if-ge v8, v6, :cond_5

    .line 110
    .line 111
    aget-object v9, v0, v8

    .line 112
    .line 113
    new-array v10, v4, [Ljava/lang/Object;

    .line 114
    .line 115
    invoke-virtual {v7, v9, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v10

    .line 119
    check-cast v10, Ljava/lang/String;

    .line 120
    .line 121
    const-string v11, "mounted"

    .line 122
    .line 123
    invoke-virtual {v11, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v10

    .line 127
    if-eqz v10, :cond_4

    .line 128
    .line 129
    new-array v10, v4, [Ljava/lang/Object;

    .line 130
    .line 131
    invoke-virtual {v2, v9, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v10

    .line 135
    check-cast v10, Ljava/lang/String;

    .line 136
    .line 137
    invoke-static {p0}, Landroid/provider/DocumentsContract;->getTreeDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v11

    .line 141
    invoke-static {v11}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getTagForDocId(Ljava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v11

    .line 145
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 146
    .line 147
    .line 148
    move-result v10

    .line 149
    if-nez v10, :cond_4

    .line 150
    .line 151
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 152
    .line 153
    .line 154
    move-result v10

    .line 155
    if-nez v10, :cond_4

    .line 156
    .line 157
    invoke-virtual {v3, v9}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    check-cast v0, Ljava/io/File;

    .line 162
    .line 163
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {p0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    const-string v3, ":"

    .line 172
    .line 173
    invoke-virtual {v2, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    array-length v3, v2

    .line 178
    const/4 v4, 0x2

    .line 179
    if-ne v3, v4, :cond_3

    .line 180
    .line 181
    aget-object v3, v2, v5

    .line 182
    .line 183
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    if-nez v3, :cond_3

    .line 188
    .line 189
    new-instance v3, Ljava/lang/StringBuilder;

    .line 190
    .line 191
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    sget-object v0, Ljava/io/File;->separator:Ljava/lang/String;

    .line 198
    .line 199
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    aget-object v0, v2, v5

    .line 203
    .line 204
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 211
    goto :goto_3

    .line 212
    :cond_3
    move-object v1, v0

    .line 213
    goto :goto_3

    .line 214
    :cond_4
    add-int/lit8 v8, v8, 0x1

    .line 215
    .line 216
    goto :goto_2

    .line 217
    :cond_5
    :goto_3
    return-object v1

    .line 218
    :goto_4
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 219
    .line 220
    .line 221
    new-instance v0, Ljava/lang/StringBuilder;

    .line 222
    .line 223
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 224
    .line 225
    .line 226
    const-string v2, "documentTreeUriToPath uri "

    .line 227
    .line 228
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    const-string p0, " failed."

    .line 239
    .line 240
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    return-object v1
.end method

.method private ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mExtraData:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;->setPath(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    return-void
.end method

.method private ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->findObserver(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;

    .line 8
    .line 9
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mPath2Observer:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {v1, p2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/os/FileObserver;->startWatching()V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->printObserver()V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->addClient(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private findCache(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 8
    .line 9
    return-object p1
.end method

.method private findObserver(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mPath2Observer:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;

    .line 8
    .line 9
    return-object p1
.end method

.method private fix(Lcom/hiby/music/sdk/MediaInfo;Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 2

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 10
    .line 11
    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object p2, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 15
    .line 16
    if-nez p2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iput-object p2, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 23
    .line 24
    :cond_1
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    iput-wide v0, p1, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 29
    .line 30
    :cond_2
    return-object p1
.end method

.method private generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;
    .locals 15

    .line 1
    new-instance v14, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 2
    .line 3
    const/4 v12, 0x0

    .line 4
    const/4 v13, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v7, 0x0

    .line 9
    const/4 v8, 0x1

    .line 10
    const/4 v11, 0x0

    .line 11
    move-object v0, v14

    .line 12
    move-object/from16 v1, p1

    .line 13
    .line 14
    move-object/from16 v2, p2

    .line 15
    .line 16
    move-object/from16 v6, p3

    .line 17
    .line 18
    move-object/from16 v9, p4

    .line 19
    .line 20
    move-object/from16 v10, p5

    .line 21
    .line 22
    invoke-direct/range {v0 .. v13}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;IILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-object v14
.end method

.method private getCueAudioFile(Lvd/j;Ljava/io/File;)Ljava/io/File;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_4

    .line 3
    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    goto/16 :goto_0

    .line 7
    .line 8
    :cond_0
    invoke-virtual {p1}, Lvd/j;->b()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_4

    .line 13
    .line 14
    invoke-virtual {p1}, Lvd/j;->b()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/Util;->replaceFileExtension(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    :cond_1
    new-instance v2, Ljava/io/File;

    .line 41
    .line 42
    new-instance v3, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v4, "/"

    .line 55
    .line 56
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_2

    .line 74
    .line 75
    return-object v2

    .line 76
    :cond_2
    invoke-virtual {p1}, Lvd/j;->b()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    if-eqz v1, :cond_3

    .line 85
    .line 86
    new-instance v2, Ljava/io/File;

    .line 87
    .line 88
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-static {v3, v1}, Lcom/auraudio/music/smartplayer/utils/Util;->replaceFileExtension(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-eqz v1, :cond_3

    .line 104
    .line 105
    return-object v2

    .line 106
    :cond_3
    new-instance v1, Ljava/io/File;

    .line 107
    .line 108
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->cueFileTypeToExtension:Ljava/util/HashMap;

    .line 113
    .line 114
    invoke-virtual {p1}, Lvd/j;->c()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {v2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p1, Ljava/lang/String;

    .line 123
    .line 124
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/utils/Util;->replaceFileExtension(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-direct {v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    if-eqz p1, :cond_4

    .line 136
    .line 137
    return-object v1

    .line 138
    :cond_4
    :goto_0
    return-object v0
.end method

.method public static getDataColumn(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;
    .locals 8

    .line 1
    const-string v0, "_data"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    const/4 v7, 0x0

    .line 8
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v6, 0x0

    .line 13
    move-object v2, p1

    .line 14
    move-object v4, p2

    .line 15
    move-object v5, p3

    .line 16
    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 17
    .line 18
    .line 19
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    :try_start_1
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    invoke-interface {p0, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 37
    .line 38
    .line 39
    return-object p1

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    move-object v7, p0

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    if-eqz p0, :cond_1

    .line 44
    .line 45
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-object v7

    .line 49
    :catchall_1
    move-exception p1

    .line 50
    :goto_0
    if-eqz v7, :cond_2

    .line 51
    .line 52
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 53
    .line 54
    .line 55
    :cond_2
    throw p1
.end method

.method private getEnsureDialog(Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)Landroid/app/Dialog;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mGetEnsureDialogCallback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;->getEnsureDialog()Landroid/app/Dialog;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mEnsureDialog:Landroid/app/Dialog;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mGetEnsureDialogCallback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;->getEnsureTextView()Landroid/widget/TextView;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mTv_Ensure:Landroid/widget/TextView;

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mGetEnsureDialogCallback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;->getCancelTextView()Landroid/widget/TextView;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mTv_Cancel:Landroid/widget/TextView;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mGetEnsureDialogCallback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;

    .line 26
    .line 27
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;->getTitleTextView()Landroid/widget/TextView;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sActivity:Landroid/app/Activity;

    .line 32
    .line 33
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->tips:I

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sActivity:Landroid/app/Activity;

    .line 47
    .line 48
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->grant_authorization:I

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mGetEnsureDialogCallback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;

    .line 59
    .line 60
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;->getContentTextView()Landroid/widget/TextView;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mTv_Ensure:Landroid/widget/TextView;

    .line 68
    .line 69
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sActivity:Landroid/app/Activity;

    .line 70
    .line 71
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->select:I

    .line 76
    .line 77
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mTv_Cancel:Landroid/widget/TextView;

    .line 85
    .line 86
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sActivity:Landroid/app/Activity;

    .line 87
    .line 88
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->cancle:I

    .line 93
    .line 94
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mTv_Ensure:Landroid/widget/TextView;

    .line 102
    .line 103
    if-eqz v0, :cond_0

    .line 104
    .line 105
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$17;

    .line 106
    .line 107
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$17;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Landroid/view/View$OnClickListener;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 111
    .line 112
    .line 113
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mTv_Cancel:Landroid/widget/TextView;

    .line 114
    .line 115
    if-eqz p1, :cond_1

    .line 116
    .line 117
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$18;

    .line 118
    .line 119
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$18;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Landroid/view/View$OnClickListener;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 123
    .line 124
    .line 125
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mEnsureDialog:Landroid/app/Dialog;

    .line 126
    .line 127
    return-object p1
.end method

.method private getFileMiMeType(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "audio/*"

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    :goto_0
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    .line 12
    .line 13
    array-length v3, v2

    .line 14
    if-ge v1, v3, :cond_2

    .line 15
    .line 16
    aget-object v2, v2, v1

    .line 17
    .line 18
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    sget-object p1, Lcom/auraudio/music/smartplayer/utils/RecorderL;->mimeTypeArray_File:[Ljava/lang/String;

    .line 25
    .line 26
    aget-object v0, p1, v1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    :goto_1
    return-object v0
.end method

.method private declared-synchronized getFilterRootFolder()Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->getInstances()Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->getFilterRootFolder()Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterFolders:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-object v0

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    monitor-exit p0

    .line 16
    throw v0
.end method

.method private getFolderByPath(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;Ljava/util/List;Z)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;Z)",
            "Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->getFolder()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_2

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result p4

    .line 11
    if-lez p4, :cond_2

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result p4

    .line 21
    if-eqz p4, :cond_2

    .line 22
    .line 23
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p4

    .line 27
    check-cast p4, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 28
    .line 29
    iget-object v0, p4, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    iget-object v0, p4, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    return-object p4

    .line 46
    :cond_1
    const/4 v0, 0x0

    .line 47
    invoke-direct {p0, p4, p2, p3, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getFolderByPath(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;Ljava/util/List;Z)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 48
    .line 49
    .line 50
    move-result-object p4

    .line 51
    if-eqz p4, :cond_0

    .line 52
    .line 53
    return-object p4

    .line 54
    :cond_2
    const/4 p1, 0x0

    .line 55
    return-object p1
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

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
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 27
    .line 28
    return-object v0
.end method

.method public static getPath(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;
    .locals 7
    .annotation build Landroid/annotation/TargetApi;
        value = 0x18
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    invoke-static {p0, p1}, Landroid/provider/DocumentsContract;->isDocumentUri(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_2

    .line 9
    .line 10
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/b;->a(Landroid/net/Uri;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "content"

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-static {p0, p1, v2, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getDataColumn(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_1
    const-string p0, "file"

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_b

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_2
    :goto_0
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isExternalStorageDocument(Landroid/net/Uri;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    const-string v3, ":"

    .line 56
    .line 57
    const-string v4, "tag-f wtf?! non documenturi or treeuri : "

    .line 58
    .line 59
    const/4 v5, 0x1

    .line 60
    const/4 v6, 0x0

    .line 61
    if-eqz v1, :cond_5

    .line 62
    .line 63
    invoke-static {p0, p1}, Landroid/provider/DocumentsContract;->isDocumentUri(Landroid/content/Context;Landroid/net/Uri;)Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-eqz p0, :cond_3

    .line 68
    .line 69
    :try_start_0
    invoke-static {p1}, Landroid/provider/DocumentsContract;->getDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    invoke-virtual {p0, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    aget-object p1, p0, v6

    .line 78
    .line 79
    const-string v0, "primary"

    .line 80
    .line 81
    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_b

    .line 86
    .line 87
    new-instance p1, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v0, "/"

    .line 100
    .line 101
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    aget-object p0, p0, v5

    .line 105
    .line 106
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    return-object p0

    .line 114
    :catch_0
    move-exception p0

    .line 115
    new-instance v0, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 138
    .line 139
    .line 140
    return-object v2

    .line 141
    :cond_3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/b;->a(Landroid/net/Uri;)Z

    .line 142
    .line 143
    .line 144
    move-result p0

    .line 145
    if-eqz p0, :cond_4

    .line 146
    .line 147
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->documentTreeUriToPath(Landroid/net/Uri;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    return-object p0

    .line 152
    :cond_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    return-object v2

    .line 175
    :cond_5
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isDownloadsDocument(Landroid/net/Uri;)Z

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    if-eqz v1, :cond_7

    .line 180
    .line 181
    :try_start_1
    invoke-static {p1}, Landroid/provider/DocumentsContract;->getDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    .line 185
    const/16 v3, 0x1a

    .line 186
    .line 187
    if-ge v0, v3, :cond_6

    .line 188
    .line 189
    const-string p1, "content://downloads/public_downloads"

    .line 190
    .line 191
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 196
    .line 197
    .line 198
    move-result-wide v0

    .line 199
    invoke-static {p1, v0, v1}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    :cond_6
    invoke-static {p0, p1, v2, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getDataColumn(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    return-object p0

    .line 208
    :catch_1
    move-exception p0

    .line 209
    new-instance v0, Ljava/lang/StringBuilder;

    .line 210
    .line 211
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 232
    .line 233
    .line 234
    return-object v2

    .line 235
    :cond_7
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isMediaDocument(Landroid/net/Uri;)Z

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    if-eqz v0, :cond_b

    .line 240
    .line 241
    :try_start_2
    invoke-static {p1}, Landroid/provider/DocumentsContract;->getDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    invoke-virtual {p1, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object p1

    .line 249
    aget-object v0, p1, v6

    .line 250
    .line 251
    const-string v1, "image"

    .line 252
    .line 253
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v1

    .line 257
    if-eqz v1, :cond_8

    .line 258
    .line 259
    sget-object v0, Landroid/provider/MediaStore$Images$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 260
    .line 261
    goto :goto_1

    .line 262
    :catchall_0
    move-exception p0

    .line 263
    goto :goto_2

    .line 264
    :cond_8
    const-string v1, "video"

    .line 265
    .line 266
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    if-eqz v1, :cond_9

    .line 271
    .line 272
    sget-object v0, Landroid/provider/MediaStore$Video$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 273
    .line 274
    goto :goto_1

    .line 275
    :cond_9
    const-string v1, "audio"

    .line 276
    .line 277
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v0

    .line 281
    if-eqz v0, :cond_a

    .line 282
    .line 283
    sget-object v0, Landroid/provider/MediaStore$Audio$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 284
    .line 285
    goto :goto_1

    .line 286
    :cond_a
    move-object v0, v2

    .line 287
    :goto_1
    new-array v1, v5, [Ljava/lang/String;

    .line 288
    .line 289
    aget-object p1, p1, v5

    .line 290
    .line 291
    aput-object p1, v1, v6

    .line 292
    .line 293
    const-string p1, "_id=?"

    .line 294
    .line 295
    invoke-static {p0, v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getDataColumn(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 299
    return-object p0

    .line 300
    :goto_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 301
    .line 302
    .line 303
    :cond_b
    return-object v2
.end method

.method private getRootPathList()Ljava/util/List;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/io/File;",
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
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v2, "storage"

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroid/os/storage/StorageManager;

    .line 17
    .line 18
    const-class v2, Landroid/os/storage/StorageManager;

    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/Class;->getMethods()[Ljava/lang/reflect/Method;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    array-length v3, v2

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    :goto_0
    if-ge v6, v3, :cond_1

    .line 29
    .line 30
    aget-object v7, v2, v6

    .line 31
    .line 32
    invoke-virtual {v7}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v8

    .line 36
    const-string v9, "getVolumeList"

    .line 37
    .line 38
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v8

    .line 42
    if-eqz v8, :cond_0

    .line 43
    .line 44
    invoke-virtual {v7}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    invoke-static {v8}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 49
    .line 50
    .line 51
    move-result v8

    .line 52
    if-nez v8, :cond_0

    .line 53
    .line 54
    move-object v5, v7

    .line 55
    goto :goto_1

    .line 56
    :catch_0
    move-exception v1

    .line 57
    goto :goto_3

    .line 58
    :cond_0
    :goto_1
    add-int/lit8 v6, v6, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    const-string v2, "android.os.storage.StorageVolume"

    .line 62
    .line 63
    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    const-string v3, "mPath"

    .line 68
    .line 69
    invoke-virtual {v2, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    const/4 v6, 0x1

    .line 74
    invoke-virtual {v3, v6}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 75
    .line 76
    .line 77
    const-string v6, "getState"

    .line 78
    .line 79
    new-array v7, v4, [Ljava/lang/Class;

    .line 80
    .line 81
    invoke-virtual {v2, v6, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    if-eqz v5, :cond_3

    .line 86
    .line 87
    new-array v6, v4, [Ljava/lang/Object;

    .line 88
    .line 89
    invoke-virtual {v5, v1, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    check-cast v1, [Ljava/lang/Object;

    .line 94
    .line 95
    array-length v5, v1

    .line 96
    const/4 v6, 0x0

    .line 97
    :goto_2
    if-ge v6, v5, :cond_3

    .line 98
    .line 99
    aget-object v7, v1, v6

    .line 100
    .line 101
    new-array v8, v4, [Ljava/lang/Object;

    .line 102
    .line 103
    invoke-virtual {v2, v7, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    check-cast v8, Ljava/lang/String;

    .line 108
    .line 109
    const-string v9, "mounted"

    .line 110
    .line 111
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v8

    .line 115
    if-eqz v8, :cond_2

    .line 116
    .line 117
    invoke-virtual {v3, v7}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v7

    .line 121
    check-cast v7, Ljava/io/File;

    .line 122
    .line 123
    invoke-interface {v0, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 124
    .line 125
    .line 126
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :goto_3
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 130
    .line 131
    .line 132
    :cond_3
    return-object v0
.end method

.method private getStartLocationOfCueTrack(Lvd/p;)I
    .locals 1

    .line 1
    invoke-virtual {p1}, Lvd/p;->d()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    add-int/lit8 v0, v0, -0x1

    .line 19
    .line 20
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lvd/k;

    .line 25
    .line 26
    invoke-virtual {p1}, Lvd/k;->b()Lvd/o;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lvd/o;->b()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    mul-int/lit8 v0, v0, 0x3c

    .line 35
    .line 36
    invoke-virtual {p1}, Lvd/k;->b()Lvd/o;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Lvd/o;->c()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    add-int/2addr v0, p1

    .line 45
    mul-int/lit16 v0, v0, 0x3e8

    .line 46
    .line 47
    return v0

    .line 48
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 49
    return p1
.end method

.method private getSubDirectoryFile(Ljava/util/List;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/io/File;",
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
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sMediaFileFilter:Ljava/io/FilenameFilter;

    .line 14
    .line 15
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Ljava/io/File;

    .line 20
    .line 21
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/FileTool;->getDirectoryAllFile(Ljava/io/FilenameFilter;Ljava/io/File;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 26
    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-object v0
.end method

.method private static getTagForDocId(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const/16 v0, 0x3a

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    :try_start_0
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->indexOf(II)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    return-object p0

    .line 14
    :catch_0
    move-exception p0

    .line 15
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method private handleFileDataForCue(Lvd/j;Ljava/io/File;Lvd/c;IZ)Ljava/util/ArrayList;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lvd/j;",
            "Ljava/io/File;",
            "Lvd/c;",
            "IZ)",
            "Ljava/util/ArrayList<",
            "Lcom/hiby/music/sdk/MediaInfo;",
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
    if-eqz p5, :cond_0

    .line 7
    .line 8
    move-object p5, p2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getCueAudioFile(Lvd/j;Ljava/io/File;)Ljava/io/File;

    .line 11
    .line 12
    .line 13
    move-result-object p5

    .line 14
    :goto_0
    const/4 v1, 0x0

    .line 15
    if-nez p5, :cond_1

    .line 16
    .line 17
    return-object v1

    .line 18
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {p5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfoSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    if-nez v2, :cond_2

    .line 31
    .line 32
    return-object v1

    .line 33
    :cond_2
    const/4 v3, 0x1

    .line 34
    add-int/2addr p4, v3

    .line 35
    invoke-virtual {p1}, Lvd/j;->e()Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    move-object v4, v1

    .line 44
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-eqz v5, :cond_12

    .line 49
    .line 50
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Lvd/p;

    .line 55
    .line 56
    new-instance v5, Lcom/hiby/music/sdk/MediaInfo;

    .line 57
    .line 58
    invoke-direct {v5}, Lcom/hiby/music/sdk/MediaInfo;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    invoke-virtual {v1}, Lvd/p;->m()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    iput-object v7, v5, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {p3}, Lvd/c;->n()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    iput-object v7, v5, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 76
    .line 77
    if-nez v7, :cond_5

    .line 78
    .line 79
    iget-object v7, v2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 80
    .line 81
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    if-nez v7, :cond_4

    .line 86
    .line 87
    sget v7, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 88
    .line 89
    invoke-virtual {v6, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    iget-object v8, v2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    if-eqz v7, :cond_3

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_3
    iget-object v7, v2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 103
    .line 104
    iput-object v7, v5, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_4
    :goto_2
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    sget v8, Lcom/auraudio/music/smartplayer/R$string;->db_album_name:I

    .line 112
    .line 113
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    iput-object v7, v5, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_5
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 121
    .line 122
    .line 123
    move-result v7

    .line 124
    if-nez v7, :cond_6

    .line 125
    .line 126
    iget-object v7, v5, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 127
    .line 128
    sget v8, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 129
    .line 130
    invoke-virtual {v6, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v7

    .line 138
    if-eqz v7, :cond_7

    .line 139
    .line 140
    :cond_6
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    sget v8, Lcom/auraudio/music/smartplayer/R$string;->db_album_name:I

    .line 145
    .line 146
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    iput-object v7, v5, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 151
    .line 152
    :cond_7
    :goto_3
    iget-object v7, v5, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 153
    .line 154
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 155
    .line 156
    .line 157
    move-result-object v8

    .line 158
    sget v9, Lcom/auraudio/music/smartplayer/R$string;->db_album_name:I

    .line 159
    .line 160
    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v8

    .line 164
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v7

    .line 168
    if-nez v7, :cond_8

    .line 169
    .line 170
    new-instance v7, Ljava/lang/StringBuilder;

    .line 171
    .line 172
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 173
    .line 174
    .line 175
    iget-object v8, v5, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 176
    .line 177
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    sget-object v8, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 181
    .line 182
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {p2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 186
    .line 187
    .line 188
    move-result-object v8

    .line 189
    invoke-virtual {v8}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v8

    .line 193
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v7

    .line 200
    iput-object v7, v5, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 201
    .line 202
    :cond_8
    iget-object v7, v2, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 203
    .line 204
    iput-object v7, v5, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 205
    .line 206
    invoke-virtual {v1}, Lvd/p;->i()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v7

    .line 210
    if-eqz v7, :cond_9

    .line 211
    .line 212
    invoke-virtual {v1}, Lvd/p;->i()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v7

    .line 216
    goto :goto_4

    .line 217
    :cond_9
    invoke-virtual {p3}, Lvd/c;->l()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v7

    .line 221
    :goto_4
    iput-object v7, v5, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 222
    .line 223
    if-nez v7, :cond_c

    .line 224
    .line 225
    iget-object v7, v2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 226
    .line 227
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 228
    .line 229
    .line 230
    move-result v7

    .line 231
    if-nez v7, :cond_b

    .line 232
    .line 233
    sget v7, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 234
    .line 235
    invoke-virtual {v6, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v7

    .line 239
    iget-object v8, v2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 240
    .line 241
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v7

    .line 245
    if-eqz v7, :cond_a

    .line 246
    .line 247
    goto :goto_5

    .line 248
    :cond_a
    iget-object v7, v2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 249
    .line 250
    iput-object v7, v5, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 251
    .line 252
    goto :goto_6

    .line 253
    :cond_b
    :goto_5
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 254
    .line 255
    .line 256
    move-result-object v7

    .line 257
    sget v8, Lcom/auraudio/music/smartplayer/R$string;->db_artist_name:I

    .line 258
    .line 259
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v7

    .line 263
    iput-object v7, v5, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 264
    .line 265
    goto :goto_6

    .line 266
    :cond_c
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 267
    .line 268
    .line 269
    move-result v7

    .line 270
    if-nez v7, :cond_d

    .line 271
    .line 272
    iget-object v7, v5, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 273
    .line 274
    sget v8, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 275
    .line 276
    invoke-virtual {v6, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v8

    .line 280
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v7

    .line 284
    if-eqz v7, :cond_e

    .line 285
    .line 286
    :cond_d
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 287
    .line 288
    .line 289
    move-result-object v7

    .line 290
    sget v8, Lcom/auraudio/music/smartplayer/R$string;->db_artist_name:I

    .line 291
    .line 292
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v7

    .line 296
    iput-object v7, v5, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 297
    .line 298
    :cond_e
    :goto_6
    invoke-virtual {p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v7

    .line 302
    iput-object v7, v5, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    .line 303
    .line 304
    iget-wide v7, v2, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 305
    .line 306
    iput-wide v7, v5, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 307
    .line 308
    iget-wide v7, v2, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 309
    .line 310
    iput-wide v7, v5, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 311
    .line 312
    iget v7, v2, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 313
    .line 314
    iput v7, v5, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 315
    .line 316
    iget v7, v2, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 317
    .line 318
    iput v7, v5, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 319
    .line 320
    iget-wide v7, v2, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 321
    .line 322
    iput-wide v7, v5, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 323
    .line 324
    iget-object v7, v2, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 325
    .line 326
    iput-object v7, v5, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 327
    .line 328
    iget v7, v2, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 329
    .line 330
    iput v7, v5, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 331
    .line 332
    iget-object v7, v2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 333
    .line 334
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 335
    .line 336
    .line 337
    move-result v7

    .line 338
    if-nez v7, :cond_10

    .line 339
    .line 340
    sget v7, Lcom/auraudio/music/smartplayer/R$string;->libunknow:I

    .line 341
    .line 342
    invoke-virtual {v6, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v7

    .line 346
    iget-object v8, v2, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 347
    .line 348
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 349
    .line 350
    .line 351
    move-result v7

    .line 352
    if-eqz v7, :cond_f

    .line 353
    .line 354
    goto :goto_7

    .line 355
    :cond_f
    iget-object v6, v2, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 356
    .line 357
    iput-object v6, v5, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 358
    .line 359
    goto :goto_8

    .line 360
    :cond_10
    :goto_7
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 361
    .line 362
    .line 363
    move-result-object v6

    .line 364
    sget v7, Lcom/auraudio/music/smartplayer/R$string;->db_style_name:I

    .line 365
    .line 366
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v6

    .line 370
    iput-object v6, v5, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 371
    .line 372
    :goto_8
    iget-object v6, v2, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    .line 373
    .line 374
    iput-object v6, v5, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    .line 375
    .line 376
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getStartLocationOfCueTrack(Lvd/p;)I

    .line 377
    .line 378
    .line 379
    move-result v1

    .line 380
    iput v1, v5, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 381
    .line 382
    iput v3, v5, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 383
    .line 384
    iput v3, v5, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    .line 385
    .line 386
    invoke-virtual {p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v1

    .line 390
    iput-object v1, v5, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    .line 391
    .line 392
    if-eqz v4, :cond_11

    .line 393
    .line 394
    iget v1, v5, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 395
    .line 396
    iget v6, v4, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 397
    .line 398
    sub-int/2addr v1, v6

    .line 399
    iput v1, v4, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 400
    .line 401
    :cond_11
    add-int/lit8 v1, p4, 0x1

    .line 402
    .line 403
    iput p4, v5, Lcom/hiby/music/sdk/MediaInfo;->index:I

    .line 404
    .line 405
    iput p4, v5, Lcom/hiby/music/sdk/MediaInfo;->trackNo:I

    .line 406
    .line 407
    invoke-virtual {p5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object p4

    .line 411
    invoke-direct {p0, v5, p4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->fix(Lcom/hiby/music/sdk/MediaInfo;Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 412
    .line 413
    .line 414
    move-result-object v4

    .line 415
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move p4, v1

    .line 419
    move-object v1, v4

    .line 420
    goto/16 :goto_1

    .line 421
    .line 422
    :cond_12
    if-eqz v1, :cond_13

    .line 423
    .line 424
    iget p1, v2, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 425
    .line 426
    iget p2, v1, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 427
    .line 428
    sub-int/2addr p1, p2

    .line 429
    iput p1, v1, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 430
    .line 431
    :cond_13
    return-object v0
.end method

.method private handleFolderContentChanged(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p1, "tag-n handleFolderContentChanged got null path."

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->invalidateFileCache(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->printClient()V

    .line 17
    .line 18
    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mClients:Ljava/util/List;

    .line 22
    .line 23
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;

    .line 41
    .line 42
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mExtraData:Ljava/util/Map;

    .line 43
    .line 44
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;

    .line 49
    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;->path:Ljava/lang/String;

    .line 53
    .line 54
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-nez v3, :cond_1

    .line 59
    .line 60
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;->path:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_1

    .line 67
    .line 68
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;->onModify()V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    return-void
.end method

.method private handleInvalidateCache()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->printClient()V

    .line 12
    .line 13
    .line 14
    new-instance v0, Ljava/util/ArrayList;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mClients:Ljava/util/List;

    .line 17
    .line 18
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;

    .line 36
    .line 37
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mExtraData:Ljava/util/Map;

    .line 38
    .line 39
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;

    .line 44
    .line 45
    if-eqz v2, :cond_0

    .line 46
    .line 47
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;->onModify()V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->clearPlaylistTaskCache()V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method private handleMutilFileDataCue(Ljava/io/File;Lvd/c;Z)Ljava/util/ArrayList;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Lvd/c;",
            "Z)",
            "Ljava/util/ArrayList<",
            "Lcom/hiby/music/sdk/MediaInfo;",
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
    invoke-virtual {p2}, Lvd/c;->h()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x0

    .line 24
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_3

    .line 29
    .line 30
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    move-object v4, v3

    .line 35
    check-cast v4, Lvd/j;

    .line 36
    .line 37
    move-object v3, p0

    .line 38
    move-object v5, p1

    .line 39
    move-object v6, p2

    .line 40
    move v7, v2

    .line 41
    move v8, p3

    .line 42
    invoke-direct/range {v3 .. v8}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->handleFileDataForCue(Lvd/j;Ljava/io/File;Lvd/c;IZ)Ljava/util/ArrayList;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_2

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    add-int/2addr v2, v4

    .line 60
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_3
    :goto_1
    return-object v0
.end method

.method private invalidateFileCache(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/util/LruCache;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroid/util/LruCache;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache2:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache2:Ljava/util/Map;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private isAllowedDir(Ljava/io/File;Z)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_1

    .line 3
    .line 4
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->filterStartwordsTV:[Ljava/lang/String;

    .line 5
    .line 6
    array-length v1, p2

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_4

    .line 9
    .line 10
    aget-object v3, p2, v2

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-virtual {v4, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    return v0

    .line 23
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    const-string v1, "."

    .line 31
    .line 32
    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    if-eqz p2, :cond_2

    .line 37
    .line 38
    return v0

    .line 39
    :cond_2
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->filterStartwords:[Ljava/lang/String;

    .line 40
    .line 41
    array-length v1, p2

    .line 42
    const/4 v2, 0x0

    .line 43
    :goto_1
    if-ge v2, v1, :cond_4

    .line 44
    .line 45
    aget-object v3, p2, v2

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v4, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_3

    .line 56
    .line 57
    return v0

    .line 58
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_4
    invoke-virtual {p1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->supportStartwords:[Ljava/lang/String;

    .line 70
    .line 71
    const/4 v3, 0x1

    .line 72
    aget-object v2, v2, v3

    .line 73
    .line 74
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_5

    .line 79
    .line 80
    if-eqz p2, :cond_5

    .line 81
    .line 82
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->supportStartwords:[Ljava/lang/String;

    .line 87
    .line 88
    aget-object v2, v2, v0

    .line 89
    .line 90
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-nez v1, :cond_5

    .line 95
    .line 96
    return v0

    .line 97
    :cond_5
    if-eqz p2, :cond_9

    .line 98
    .line 99
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->supportStartwords:[Ljava/lang/String;

    .line 104
    .line 105
    aget-object v2, v2, v0

    .line 106
    .line 107
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    if-eqz v1, :cond_6

    .line 112
    .line 113
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->supportStartwords:[Ljava/lang/String;

    .line 118
    .line 119
    aget-object v2, v2, v3

    .line 120
    .line 121
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-nez v1, :cond_6

    .line 126
    .line 127
    return v0

    .line 128
    :cond_6
    invoke-virtual {p2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    if-eqz v1, :cond_9

    .line 133
    .line 134
    invoke-virtual {p2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->supportStartwords:[Ljava/lang/String;

    .line 143
    .line 144
    aget-object v2, v2, v0

    .line 145
    .line 146
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-eqz v1, :cond_9

    .line 151
    .line 152
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->supportStartwords:[Ljava/lang/String;

    .line 157
    .line 158
    aget-object v1, v1, v3

    .line 159
    .line 160
    invoke-virtual {p2, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 161
    .line 162
    .line 163
    move-result p2

    .line 164
    if-eqz p2, :cond_9

    .line 165
    .line 166
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->specialDircetory:[Ljava/lang/String;

    .line 167
    .line 168
    array-length v1, p2

    .line 169
    const/4 v2, 0x0

    .line 170
    :goto_2
    if-ge v2, v1, :cond_8

    .line 171
    .line 172
    aget-object v4, p2, v2

    .line 173
    .line 174
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    invoke-virtual {v5, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 179
    .line 180
    .line 181
    move-result v4

    .line 182
    if-eqz v4, :cond_7

    .line 183
    .line 184
    const/4 v0, 0x1

    .line 185
    goto :goto_3

    .line 186
    :cond_7
    add-int/lit8 v2, v2, 0x1

    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_8
    :goto_3
    return v0

    .line 190
    :cond_9
    invoke-virtual {p1}, Ljava/io/File;->canRead()Z

    .line 191
    .line 192
    .line 193
    move-result p1

    .line 194
    if-nez p1, :cond_a

    .line 195
    .line 196
    return v0

    .line 197
    :cond_a
    return v3
.end method

.method private static isCueExists(Ljava/util/List;Ljava/io/File;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/io/File;",
            ")Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "."

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {p1, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v1, ".cue"

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-nez p1, :cond_0

    .line 38
    .line 39
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->iscontainsIgnoreCase(Ljava/util/List;Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-eqz p0, :cond_0

    .line 44
    .line 45
    const/4 v2, 0x1

    .line 46
    :cond_0
    return v2
.end method

.method public static isDownloadsDocument(Landroid/net/Uri;)Z
    .locals 1

    .line 1
    const-string v0, "com.android.providers.downloads.documents"

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static isExternalStorageDocument(Landroid/net/Uri;)Z
    .locals 1

    .line 1
    const-string v0, "com.android.externalstorage.documents"

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static isMediaDocument(Landroid/net/Uri;)Z
    .locals 1

    .line 1
    const-string v0, "com.android.providers.media.documents"

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static isUriPermissionGranted(Landroid/net/Uri;)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/ContentResolver;->getPersistedUriPermissions()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Landroid/content/UriPermission;

    .line 28
    .line 29
    invoke-virtual {v1}, Landroid/content/UriPermission;->getUri()Landroid/net/Uri;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1, p0}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :cond_1
    const/4 p0, 0x0

    .line 42
    return p0
.end method

.method private static iscontainsIgnoreCase(Ljava/util/List;Ljava/lang/String;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")Z"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    return v0
.end method

.method private static synthetic lambda$loadFileForFilterMode$0(Ljava/util/List;Ljava/io/File;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    return v2

    .line 17
    :cond_0
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v3, "cue"

    .line 26
    .line 27
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    :cond_1
    sget-object p0, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    .line 37
    .line 38
    array-length p1, p0

    .line 39
    const/4 v1, 0x0

    .line 40
    :goto_0
    if-ge v1, p1, :cond_3

    .line 41
    .line 42
    aget-object v3, p0, v1

    .line 43
    .line 44
    invoke-virtual {v0, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_2

    .line 49
    .line 50
    const/4 p0, 0x1

    .line 51
    return p0

    .line 52
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    return v2
.end method

.method private static synthetic lambda$loadFileForFilterMode2$1(Ljava/util/List;Ljava/io/File;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    return v2

    .line 17
    :cond_0
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v3, "cue"

    .line 26
    .line 27
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    :cond_1
    sget-object p0, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    .line 37
    .line 38
    array-length p1, p0

    .line 39
    const/4 v1, 0x0

    .line 40
    :goto_0
    if-ge v1, p1, :cond_3

    .line 41
    .line 42
    aget-object v3, p0, v1

    .line 43
    .line 44
    invoke-virtual {v0, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_2

    .line 49
    .line 50
    const/4 p0, 0x1

    .line 51
    return p0

    .line 52
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    return v2
.end method

.method private loadAudioForFileList(Ljava/util/List;ILcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;I",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;",
            ")",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->loadAudioForFileList(Ljava/util/List;ILcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    move-result-object p1

    return-object p1
.end method

.method private loadAudioForFileList(Ljava/util/List;ILcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 25
    .param p4    # Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;I",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;",
            ")",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;"
        }
    .end annotation

    move-object/from16 v7, p0

    move-object/from16 v0, p1

    .line 2
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    move-result v1

    .line 3
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 4
    new-instance v9, Landroid/util/SparseArray;

    invoke-direct {v9}, Landroid/util/SparseArray;-><init>()V

    .line 5
    new-instance v10, Landroid/util/SparseArray;

    invoke-direct {v10}, Landroid/util/SparseArray;-><init>()V

    .line 6
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    const/4 v2, 0x0

    .line 7
    :goto_0
    const-string v13, "cue"

    const/4 v14, 0x0

    if-ge v2, v1, :cond_2

    if-eqz p4, :cond_0

    .line 8
    invoke-interface/range {p4 .. p4}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;->isCanceled()Z

    move-result v3

    if-eqz v3, :cond_0

    .line 9
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v14, v14, v14}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 10
    :cond_0
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/io/File;

    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 11
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_1

    invoke-virtual {v3, v13}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 12
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/io/File;

    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v11, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 13
    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v15

    .line 14
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, -0x1

    const/4 v6, 0x0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Ljava/io/File;

    if-eqz p4, :cond_3

    .line 15
    invoke-interface/range {p4 .. p4}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;->isCanceled()Z

    move-result v2

    if-eqz v2, :cond_3

    .line 16
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v14, v14, v14}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    :cond_3
    add-int/lit8 v17, v1, 0x1

    .line 17
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v1

    .line 18
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    move-result-object v2

    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/hiby/music/sdk/SmartAv;->native_getEmbeddedCue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 19
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    const-string v4, " failed."

    const-string v14, "Parse cue "

    if-nez v3, :cond_4

    const-string v3, "m3u"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5

    const-string v3, "m3u8"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    goto :goto_2

    :cond_4
    move-object/from16 p1, v0

    move-object/from16 v19, v5

    move-object v12, v9

    move-object/from16 v22, v11

    move-object/from16 v23, v13

    move-wide/from16 v20, v15

    move-object v9, v4

    move v11, v6

    goto/16 :goto_10

    .line 20
    :cond_5
    :goto_2
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 21
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 22
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 23
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/M3UHandler;->getInstance()Lcom/auraudio/music/smartplayer/utils/M3UHandler;

    move-result-object v12

    invoke-virtual {v12, v5}, Lcom/auraudio/music/smartplayer/utils/M3UHandler;->readM3UFile(Ljava/io/File;)Lcom/auraudio/music/smartplayer/utils/M3UHandler$M3UBean;

    move-result-object v12

    .line 24
    iget-object v12, v12, Lcom/auraudio/music/smartplayer/utils/M3UHandler$M3UBean;->mList_SongFile:Ljava/util/List;

    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v12
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_9

    move-object/from16 p1, v0

    move v0, v6

    :goto_3
    :try_start_1
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v18

    if-eqz v18, :cond_d

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v18
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_8

    move/from16 v19, v6

    :try_start_2
    move-object/from16 v6, v18

    check-cast v6, Ljava/io/File;

    .line 25
    invoke-virtual {v6}, Ljava/io/File;->exists()Z

    move-result v18
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_7

    if-eqz v18, :cond_c

    move-object/from16 v18, v12

    .line 26
    :try_start_3
    invoke-virtual {v6}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v12
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_4

    move-wide/from16 v20, v15

    :try_start_4
    const-string v15, ".iso"

    invoke-virtual {v12, v15}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_7

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_7

    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v12

    invoke-virtual {v6}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v15

    invoke-interface {v12, v15}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    move-result-object v12

    .line 28
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_4
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_6

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lcom/hiby/music/sdk/MediaInfo;

    move-object/from16 v16, v12

    .line 29
    new-instance v12, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    move-object/from16 v22, v11

    :try_start_5
    sget-object v11, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    move-object/from16 v23, v13

    :try_start_6
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v13
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1

    move-object/from16 v24, v9

    :try_start_7
    invoke-virtual/range {p3 .. p3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v9

    invoke-direct {v12, v15, v11, v13, v9}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 30
    invoke-interface {v3, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    invoke-virtual {v10, v0, v12}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v0, v0, 0x1

    move-object/from16 v12, v16

    move-object/from16 v11, v22

    move-object/from16 v13, v23

    move-object/from16 v9, v24

    goto :goto_4

    :catch_0
    :goto_5
    nop

    move-object v13, v3

    move/from16 v11, v19

    move-object/from16 v19, v5

    goto/16 :goto_d

    :catch_1
    move-object/from16 v24, v9

    goto :goto_5

    :catch_2
    move-object/from16 v24, v9

    :goto_6
    move-object/from16 v23, v13

    goto :goto_5

    :catch_3
    move-object/from16 v24, v9

    move-object/from16 v22, v11

    goto :goto_6

    :cond_6
    move-object/from16 v24, v9

    move-object/from16 v22, v11

    move-object/from16 v23, v13

    .line 32
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v16, v1

    move-object v15, v2

    move-object v13, v3

    move-object v9, v4

    move/from16 v11, v19

    :goto_7
    move-object/from16 v19, v5

    goto/16 :goto_a

    :cond_7
    move-object/from16 v24, v9

    move-object/from16 v22, v11

    move-object/from16 v23, v13

    .line 33
    invoke-virtual {v6}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v9

    const-string v11, ".cue"

    invoke-virtual {v9, v11}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_a

    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_a

    .line 34
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    move-result-object v9

    invoke-virtual {v9, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getCueEncoding(Ljava/io/File;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v6, v9}, Lvd/b;->m(Ljava/io/File;Ljava/lang/String;)Lvd/c;

    move-result-object v9

    if-eqz v9, :cond_9

    .line 35
    invoke-virtual {v9}, Lvd/c;->c()Ljava/util/List;

    move-result-object v11

    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    move-result v11

    if-nez v11, :cond_9

    const/4 v11, 0x0

    .line 36
    invoke-direct {v7, v6, v9, v11}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->handleMutilFileDataCue(Ljava/io/File;Lvd/c;Z)Ljava/util/ArrayList;

    move-result-object v9

    .line 37
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_8
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_8

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lcom/hiby/music/sdk/MediaInfo;

    .line 38
    new-instance v13, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    sget-object v15, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v11

    move-object/from16 v16, v2

    invoke-virtual/range {p3 .. p3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    invoke-direct {v13, v12, v15, v11, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 39
    invoke-interface {v3, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 40
    invoke-virtual {v10, v0, v13}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v0, v0, 0x1

    move-object/from16 v2, v16

    const/4 v11, 0x0

    goto :goto_8

    :cond_8
    move-object/from16 v16, v2

    .line 41
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_9
    move-object v13, v3

    move-object v9, v4

    move-object/from16 v15, v16

    move/from16 v11, v19

    move-object/from16 v16, v1

    goto :goto_7

    .line 42
    :cond_9
    new-instance v1, Ljava/io/IOException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_a
    move-object/from16 v16, v2

    .line 43
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v2

    invoke-virtual {v6}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v9

    invoke-interface {v2, v9}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfoIgnoreMmq(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    move-result-object v2

    if-eqz v2, :cond_b

    .line 44
    invoke-virtual {v6}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v7, v2, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->fix(Lcom/hiby/music/sdk/MediaInfo;Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 45
    :cond_b
    new-instance v6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    sget-object v9, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v11

    invoke-virtual/range {p3 .. p3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v12

    invoke-direct {v6, v2, v9, v11, v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 46
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    invoke-virtual {v10, v0, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    add-int/lit8 v0, v0, 0x1

    goto :goto_9

    :catch_4
    move-object/from16 v24, v9

    move-object/from16 v22, v11

    move-object/from16 v23, v13

    move-wide/from16 v20, v15

    goto/16 :goto_5

    :cond_c
    move-object/from16 v24, v9

    move-object/from16 v22, v11

    move-object/from16 v18, v12

    move-object/from16 v23, v13

    move-wide/from16 v20, v15

    move-object/from16 v16, v2

    .line 48
    :try_start_8
    invoke-virtual/range {p3 .. p3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    invoke-virtual {v6}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v6}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v6

    sget-object v11, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v12
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_6

    move-object v13, v1

    move-object/from16 v1, p0

    move-object/from16 v15, v16

    move-object/from16 v16, v13

    move-object v13, v3

    move-object v3, v9

    move-object v9, v4

    move-object v4, v6

    move-object v6, v5

    move-object v5, v11

    move/from16 v11, v19

    move-object/from16 v19, v6

    move-object v6, v12

    :try_start_9
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object v1

    .line 49
    invoke-interface {v13, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 50
    invoke-virtual {v10, v0, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_5

    add-int/lit8 v0, v0, 0x1

    :goto_a
    move-object v4, v9

    move v6, v11

    move-object v3, v13

    move-object v2, v15

    move-object/from16 v1, v16

    move-object/from16 v12, v18

    move-object/from16 v5, v19

    move-wide/from16 v15, v20

    move-object/from16 v11, v22

    move-object/from16 v13, v23

    move-object/from16 v9, v24

    goto/16 :goto_3

    :catch_5
    :goto_b
    nop

    goto :goto_d

    :catch_6
    move-object v13, v3

    move/from16 v11, v19

    :goto_c
    move-object/from16 v19, v5

    goto :goto_b

    :catch_7
    move-object/from16 v24, v9

    move-object/from16 v22, v11

    move-object/from16 v23, v13

    move-wide/from16 v20, v15

    move/from16 v11, v19

    move-object v13, v3

    goto :goto_c

    :catch_8
    move-object/from16 v19, v5

    move-object/from16 v24, v9

    move-object/from16 v22, v11

    move-object/from16 v23, v13

    move-wide/from16 v20, v15

    move-object v13, v3

    move v11, v6

    goto :goto_b

    :cond_d
    move-object/from16 v24, v9

    move-object/from16 v22, v11

    move-object/from16 v23, v13

    move-wide/from16 v20, v15

    move-object v13, v3

    move v11, v6

    goto :goto_e

    :catch_9
    move-object/from16 p1, v0

    move-object/from16 v19, v5

    move-object/from16 v24, v9

    move-object/from16 v22, v11

    move-object/from16 v23, v13

    move-wide/from16 v20, v15

    move-object v13, v3

    move v11, v6

    nop

    move v0, v11

    .line 51
    :goto_d
    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_e

    .line 52
    invoke-virtual/range {p3 .. p3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    invoke-virtual/range {v19 .. v19}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    .line 53
    invoke-virtual/range {v19 .. v19}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v4

    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-virtual/range {v19 .. v19}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v6

    move-object/from16 v1, p0

    .line 54
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object v1

    .line 55
    invoke-interface {v13, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 56
    invoke-virtual {v10, v0, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v0, v0, 0x1

    .line 57
    :cond_e
    :goto_e
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v1, v11, v13}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    .line 58
    invoke-interface {v8, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int v2, p2, v17

    move-object/from16 v12, v24

    .line 59
    invoke-virtual {v12, v2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v6, v0

    :goto_f
    move-object/from16 v13, v22

    move-object/from16 v0, v23

    goto/16 :goto_13

    .line 60
    :goto_10
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_11

    const-string v0, "iso"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    .line 61
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v0

    invoke-virtual/range {v19 .. v19}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    if-nez v0, :cond_f

    .line 62
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 63
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v1, v11, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    .line 64
    invoke-interface {v8, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int v0, p2, v17

    .line 65
    invoke-virtual {v12, v0, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move-object/from16 v13, v22

    move-object/from16 v0, v23

    goto :goto_12

    .line 66
    :cond_f
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 67
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v6, v11

    :goto_11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_10

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/hiby/music/sdk/MediaInfo;

    .line 68
    new-instance v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-virtual/range {p3 .. p3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v4

    invoke-direct {v3, v2, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 69
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 70
    invoke-virtual {v10, v6, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_11

    .line 71
    :cond_10
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v11, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    .line 72
    invoke-interface {v8, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int v1, p2, v17

    .line 73
    invoke-virtual {v12, v1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_f

    :cond_11
    move-object/from16 v0, v23

    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_12

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_13

    :cond_12
    move-object/from16 v15, v19

    move-object/from16 v13, v22

    goto/16 :goto_15

    :cond_13
    move-object/from16 v15, v19

    move-object/from16 v13, v22

    .line 75
    invoke-static {v13, v15}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isCueExists(Ljava/util/List;Ljava/io/File;)Z

    move-result v1

    if-eqz v1, :cond_14

    :goto_12
    move v6, v11

    :goto_13
    move-object v9, v12

    move-object v11, v13

    move/from16 v1, v17

    move-wide/from16 v15, v20

    const/4 v14, 0x0

    move-object v13, v0

    move-object/from16 v0, p1

    goto/16 :goto_1

    .line 76
    :cond_14
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 77
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v1

    invoke-virtual {v15}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfoIgnoreMmq(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    move-result-object v1

    if-eqz v1, :cond_15

    .line 78
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-virtual/range {p3 .. p3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v3

    invoke-direct {v2, v1, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 79
    invoke-virtual {v15}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v7, v1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->fix(Lcom/hiby/music/sdk/MediaInfo;Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    goto :goto_14

    .line 80
    :cond_15
    invoke-virtual/range {p3 .. p3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    invoke-virtual {v15}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v15}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v4

    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    const/4 v6, 0x0

    move-object/from16 v1, p0

    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object v2

    .line 81
    :goto_14
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isMmqEncoding()I

    move-result v1

    if-nez v1, :cond_16

    .line 82
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    move-result-object v1

    invoke-virtual {v15}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lcom/auraudio/music/tools/MmqStateTools;->isMmqMusicBaseToPath(Ljava/lang/String;)Z

    move-result v1

    .line 83
    invoke-virtual {v2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->setMmqEncoding(I)V

    .line 84
    :cond_16
    invoke-interface {v9, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 85
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v1, v11, v9}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    .line 86
    invoke-interface {v8, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int v3, p2, v17

    .line 87
    invoke-virtual {v12, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 88
    invoke-virtual {v10, v11, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v6, v11, 0x1

    goto :goto_13

    .line 89
    :goto_15
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 90
    :try_start_a
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_17

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_17

    .line 91
    invoke-virtual {v7, v15}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getCueEncoding(Ljava/io/File;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v15, v1}, Lvd/b;->m(Ljava/io/File;Ljava/lang/String;)Lvd/c;

    move-result-object v1

    goto :goto_16

    :catchall_0
    move-exception v0

    goto :goto_18

    :catch_a
    move v6, v11

    goto :goto_19

    .line 92
    :cond_17
    invoke-virtual {v7, v15}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getCueEncoding(Ljava/io/File;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Lvd/b;->q(Ljava/lang/String;Ljava/lang/String;)Lvd/c;

    move-result-object v1

    :goto_16
    if-eqz v1, :cond_18

    .line 93
    invoke-virtual {v1}, Lvd/c;->c()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_18

    .line 94
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    xor-int/lit8 v2, v2, 0x1

    invoke-direct {v7, v15, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->handleMutilFileDataCue(Ljava/io/File;Lvd/c;Z)Ljava/util/ArrayList;

    move-result-object v1

    .line 95
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    move v6, v11

    :goto_17
    :try_start_b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_19

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/hiby/music/sdk/MediaInfo;

    .line 96
    new-instance v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-virtual {v15}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v9

    invoke-virtual/range {p3 .. p3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v14

    invoke-direct {v4, v2, v5, v9, v14}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 97
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 98
    invoke-virtual {v10, v6, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    add-int/lit8 v6, v6, 0x1

    goto :goto_17

    .line 99
    :cond_18
    :try_start_c
    new-instance v1, Ljava/io/IOException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_a
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 100
    :goto_18
    throw v0

    .line 101
    :catch_b
    :cond_19
    :goto_19
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v1, v11, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    .line 102
    invoke-interface {v8, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int v2, p2, v17

    .line 103
    invoke-virtual {v12, v2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto/16 :goto_13

    :cond_1a
    move-object v12, v9

    move-wide/from16 v20, v15

    .line 104
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v8, v12, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 105
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "loadAudioFiles, took:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sub-long v2, v2, v20

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    return-object v0
.end method

.method private moveImpl(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/io/File;

    .line 7
    .line 8
    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p2, 0x1

    .line 12
    invoke-static {v0, p1, p2}, Lorg/apache/commons/io/FileUtils;->moveToDirectory(Ljava/io/File;Ljava/io/File;Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    return p2

    .line 16
    :catch_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method private static notifyFilePermissionRequestFailed(I)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;

    .line 11
    .line 12
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 13
    .line 14
    sget v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_FAILED:I

    .line 15
    .line 16
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->file:Ljava/io/File;

    .line 17
    .line 18
    invoke-direct {v2, v3, p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;-><init>(ILjava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;->onResult(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 29
    .line 30
    return-void
.end method

.method public static onActivityResult(IILandroid/content/Intent;)V
    .locals 8

    .line 1
    const/16 v0, 0x2a

    .line 2
    .line 3
    if-eq p0, v0, :cond_8

    .line 4
    .line 5
    const/16 v0, 0x2711

    .line 6
    .line 7
    if-eq p0, v0, :cond_0

    .line 8
    .line 9
    const/16 v0, 0x2712

    .line 10
    .line 11
    if-eq p0, v0, :cond_8

    .line 12
    .line 13
    goto/16 :goto_3

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p2}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 24
    .line 25
    if-nez p0, :cond_1

    .line 26
    .line 27
    sget p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_FAILED:I

    .line 28
    .line 29
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->notifyFilePermissionRequestFailed(I)V

    .line 30
    .line 31
    .line 32
    const-string p0, "tag-f uri is null."

    .line 33
    .line 34
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    if-nez p1, :cond_2

    .line 39
    .line 40
    sget p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_FAILED:I

    .line 41
    .line 42
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->notifyFilePermissionRequestFailed(I)V

    .line 43
    .line 44
    .line 45
    const-string p0, "tag-f no request found."

    .line 46
    .line 47
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-static {p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getPath(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    sget p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_FAILED:I

    .line 66
    .line 67
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->notifyFilePermissionRequestFailed(I)V

    .line 68
    .line 69
    .line 70
    new-instance p1, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    .line 74
    .line 75
    const-string p2, "tag-f invalid uri : "

    .line 76
    .line 77
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-static {v0, p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentsUtils;->saveTreeUri(Landroid/content/Context;Ljava/lang/String;Landroid/net/Uri;)Z

    .line 100
    .line 101
    .line 102
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->file:Ljava/io/File;

    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {v0, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-nez v0, :cond_4

    .line 113
    .line 114
    sget p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_FAILED:I

    .line 115
    .line 116
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->notifyFilePermissionRequestFailed(I)V

    .line 117
    .line 118
    .line 119
    const-string p0, "tag-f wrong path."

    .line 120
    .line 121
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    const/4 v1, 0x3

    .line 134
    invoke-virtual {v0, p0, v1}, Landroid/content/ContentResolver;->takePersistableUriPermission(Landroid/net/Uri;I)V

    .line 135
    .line 136
    .line 137
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    const-string v1, "key_file_permissions_json"

    .line 146
    .line 147
    const/4 v2, 0x0

    .line 148
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getGsonMapper()Lcom/google/gson/Gson;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    if-eqz v3, :cond_6

    .line 157
    .line 158
    new-instance v5, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$16;

    .line 159
    .line 160
    invoke-direct {v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$16;-><init>()V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v5}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    :try_start_0
    invoke-virtual {v4, v3, v5}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v5

    .line 171
    check-cast v5, Ljava/util/List;

    .line 172
    .line 173
    new-instance v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;

    .line 174
    .line 175
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    invoke-direct {v6, v7, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-interface {v5, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v7

    .line 186
    if-nez v7, :cond_5

    .line 187
    .line 188
    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    goto :goto_0

    .line 192
    :catch_0
    move-exception v4

    .line 193
    goto :goto_1

    .line 194
    :cond_5
    :goto_0
    invoke-virtual {v4, v5}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 198
    goto :goto_2

    .line 199
    :goto_1
    invoke-static {v4}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 200
    .line 201
    .line 202
    goto :goto_2

    .line 203
    :cond_6
    new-instance v5, Ljava/util/ArrayList;

    .line 204
    .line 205
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 206
    .line 207
    .line 208
    :try_start_1
    invoke-virtual {v4, v5}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 212
    goto :goto_2

    .line 213
    :catch_1
    move-exception v4

    .line 214
    invoke-static {v4}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 215
    .line 216
    .line 217
    :goto_2
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 222
    .line 223
    .line 224
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 225
    .line 226
    .line 227
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;

    .line 228
    .line 229
    if-eqz v0, :cond_7

    .line 230
    .line 231
    invoke-virtual {p0}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->file:Ljava/io/File;

    .line 236
    .line 237
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 242
    .line 243
    .line 244
    move-result v3

    .line 245
    add-int/lit8 v3, v3, 0x1

    .line 246
    .line 247
    invoke-virtual {v1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    invoke-static {p0, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;

    .line 256
    .line 257
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 258
    .line 259
    sget v4, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_OK:I

    .line 260
    .line 261
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->file:Ljava/io/File;

    .line 262
    .line 263
    new-instance v5, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    .line 264
    .line 265
    invoke-direct {v5, p0, p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;-><init>(Landroid/net/Uri;Ljava/lang/String;Landroid/net/Uri;)V

    .line 266
    .line 267
    .line 268
    invoke-direct {v3, v4, p1, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;-><init>(ILjava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;)V

    .line 269
    .line 270
    .line 271
    invoke-interface {v1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;->onResult(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;)V

    .line 272
    .line 273
    .line 274
    :cond_7
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 275
    .line 276
    .line 277
    move-result-object p0

    .line 278
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 279
    .line 280
    goto :goto_3

    .line 281
    :cond_8
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRxFilePermission:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 286
    .line 287
    invoke-virtual {v0, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->onRequestResult(IILandroid/content/Intent;)V

    .line 288
    .line 289
    .line 290
    :goto_3
    return-void
.end method

.method private parseHMArray(Lorg/json/JSONArray;Ljava/lang/String;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONArray;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/util/HashMap;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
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
    :goto_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_3

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lorg/json/JSONObject;

    .line 18
    .line 19
    if-eqz v2, :cond_2

    .line 20
    .line 21
    invoke-virtual {p0, v2, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isTagetPath(Lorg/json/JSONObject;Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    invoke-direct {p0, v2, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->toDeleteStringOfJSong(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/HashMap;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    const-string v3, "folder"

    .line 36
    .line 37
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    const-string v4, "audioCount"

    .line 42
    .line 43
    if-nez v3, :cond_1

    .line 44
    .line 45
    const-string v3, "audioCountIncludingChildren"

    .line 46
    .line 47
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    invoke-static {v2, v4}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    add-int/2addr v3, v2

    .line 56
    iput v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mdeleteDireictryMusicAudioCount:I

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    invoke-static {v2, v4}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    iput v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mdeleteDireictryMusicAudioCount:I

    .line 64
    .line 65
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-nez p1, :cond_4

    .line 73
    .line 74
    const/4 p1, 0x0

    .line 75
    return-object p1

    .line 76
    :cond_4
    return-object v0
.end method

.method private pauseAllWatching()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mPath2Observer:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;

    .line 22
    .line 23
    invoke-virtual {v1}, Landroid/os/FileObserver;->stopWatching()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method private printCache()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/LruCache;->snapshot()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method private printClient()V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mClients:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mExtraData:Ljava/util/Map;

    .line 25
    .line 26
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method private printObserver()V
    .locals 0

    return-void
.end method

.method private sortFileByLastModifited(Ljava/util/List;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    return-object p1

    .line 9
    :cond_0
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/FileTool;->sortListForLastModifitedFast(Ljava/util/List;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method private startToChangeMusicCount(Ljava/util/HashMap;Ljava/lang/String;I)Ljava/util/HashMap;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "I)",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "folder"

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    check-cast v2, Ljava/util/List;

    .line 13
    .line 14
    invoke-direct {p0, v2, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ChangeMusicFromCatch(Ljava/util/List;Ljava/lang/String;I)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v1, "audioCount"

    .line 22
    .line 23
    invoke-virtual {p1, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    const-string v1, "path"

    .line 31
    .line 32
    invoke-virtual {p1, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    const-string v1, "audioCountIncludingChildren"

    .line 48
    .line 49
    if-eqz p2, :cond_0

    .line 50
    .line 51
    invoke-virtual {p1, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Ljava/lang/Integer;

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    sub-int/2addr p1, p3

    .line 62
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    invoke-virtual {p1, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Ljava/lang/Integer;

    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    :goto_0
    return-object v0
.end method

.method private toDeleteStringOfJSong(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/HashMap;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "folder"

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-direct {p0, v2, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->parseHMArray(Lorg/json/JSONArray;Ljava/lang/String;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    :cond_0
    const-string v1, "audioCount"

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    :cond_1
    const-string v1, "audioCountIncludingChildren"

    .line 47
    .line 48
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-nez v2, :cond_2

    .line 53
    .line 54
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    :cond_2
    const-string v1, "path"

    .line 66
    .line 67
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-nez v2, :cond_4

    .line 72
    .line 73
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    if-eqz p2, :cond_3

    .line 82
    .line 83
    const/4 p1, 0x0

    .line 84
    return-object p1

    .line 85
    :cond_3
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    :cond_4
    return-object v0
.end method

.method private writeData(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Ljava/io/File;

    .line 3
    .line 4
    const-string v2, "filestructure.txt"

    .line 5
    .line 6
    invoke-direct {v1, p2, v2}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    new-instance p2, Ljava/io/OutputStreamWriter;

    .line 10
    .line 11
    new-instance v2, Ljava/io/FileOutputStream;

    .line 12
    .line 13
    invoke-direct {v2, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p2, v2}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 17
    .line 18
    .line 19
    :try_start_1
    invoke-virtual {p2, p1}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2}, Ljava/io/OutputStreamWriter;->flush()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    .line 24
    .line 25
    :try_start_2
    invoke-virtual {p2}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :catch_0
    move-exception p1

    .line 30
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    move-object v0, p2

    .line 36
    goto :goto_2

    .line 37
    :catch_1
    move-exception p1

    .line 38
    move-object v0, p2

    .line 39
    goto :goto_0

    .line 40
    :catchall_1
    move-exception p1

    .line 41
    goto :goto_2

    .line 42
    :catch_2
    move-exception p1

    .line 43
    :goto_0
    :try_start_3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 44
    .line 45
    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    :try_start_4
    invoke-virtual {v0}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 49
    .line 50
    .line 51
    :cond_0
    :goto_1
    return-void

    .line 52
    :goto_2
    if-eqz v0, :cond_1

    .line 53
    .line 54
    :try_start_5
    invoke-virtual {v0}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3

    .line 55
    .line 56
    .line 57
    goto :goto_3

    .line 58
    :catch_3
    move-exception p2

    .line 59
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    :goto_3
    throw p1
.end method


# virtual methods
.method public CopyOrMoveFileForSAF(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)Z
    .locals 11

    .line 1
    const-string v0, "meta_path"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/String;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/lang/String;

    .line 19
    .line 20
    :cond_0
    const/4 v2, 0x0

    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    return v2

    .line 24
    :cond_1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    if-nez p2, :cond_2

    .line 32
    .line 33
    return v2

    .line 34
    :cond_2
    new-instance v3, Ljava/io/File;

    .line 35
    .line 36
    invoke-direct {v3, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->canWrite(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    const/4 v5, 0x1

    .line 44
    if-eqz v4, :cond_4

    .line 45
    .line 46
    if-eqz p3, :cond_3

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    check-cast v4, Ljava/lang/String;

    .line 53
    .line 54
    invoke-direct {p0, v4, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->moveImpl(Ljava/lang/String;Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_3

    .line 59
    .line 60
    return v5

    .line 61
    :cond_3
    if-nez p3, :cond_4

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Ljava/lang/String;

    .line 68
    .line 69
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->copyImpl(Ljava/lang/String;Ljava/lang/String;)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-eqz p1, :cond_4

    .line 74
    .line 75
    return v5

    .line 76
    :cond_4
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {v1, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    const/4 v4, 0x0

    .line 89
    if-eqz p3, :cond_5

    .line 90
    .line 91
    if-nez v0, :cond_5

    .line 92
    .line 93
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRxFilePermission:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 94
    .line 95
    new-instance v7, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;

    .line 96
    .line 97
    invoke-direct {v7, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v6, v7}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->requestSync(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    iget v7, v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->resultCode:I

    .line 105
    .line 106
    if-eqz v7, :cond_6

    .line 107
    .line 108
    return v2

    .line 109
    :cond_5
    move-object v6, v4

    .line 110
    :cond_6
    invoke-virtual {p2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-nez p1, :cond_7

    .line 115
    .line 116
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->checkSdCardMounted(Ljava/lang/String;)Z

    .line 117
    .line 118
    .line 119
    move-result v7

    .line 120
    if-nez v7, :cond_7

    .line 121
    .line 122
    return v2

    .line 123
    :cond_7
    if-nez p1, :cond_8

    .line 124
    .line 125
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->createFolderForSAF(Ljava/lang/String;)Z

    .line 126
    .line 127
    .line 128
    iget-object v7, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRxFilePermission:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 129
    .line 130
    new-instance v8, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;

    .line 131
    .line 132
    invoke-direct {v8, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v7, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->requestSync(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 136
    .line 137
    .line 138
    move-result-object v7

    .line 139
    iget v8, v7, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->resultCode:I

    .line 140
    .line 141
    if-eqz v8, :cond_9

    .line 142
    .line 143
    return v2

    .line 144
    :cond_8
    move-object v7, v4

    .line 145
    :cond_9
    if-eqz p1, :cond_a

    .line 146
    .line 147
    invoke-direct {p0, v1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->copyImpl(Ljava/lang/String;Ljava/lang/String;)Z

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    if-eqz p1, :cond_e

    .line 152
    .line 153
    goto/16 :goto_3

    .line 154
    .line 155
    :cond_a
    if-nez v0, :cond_b

    .line 156
    .line 157
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    iget-object v8, v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    .line 162
    .line 163
    iget-object v8, v8, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->fileUri:Landroid/net/Uri;

    .line 164
    .line 165
    invoke-static {p1, v8}, Lr0/a;->i(Landroid/content/Context;Landroid/net/Uri;)Lr0/a;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    goto :goto_0

    .line 170
    :cond_b
    new-instance p1, Ljava/io/File;

    .line 171
    .line 172
    invoke-direct {p1, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-static {p1}, Lr0/a;->h(Ljava/io/File;)Lr0/a;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    :goto_0
    sget-object v8, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 180
    .line 181
    new-instance v9, Ljava/lang/StringBuilder;

    .line 182
    .line 183
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 184
    .line 185
    .line 186
    const-string v10, "tag-n debug 3-7 DocumentFile.fromFile(new File(path)) "

    .line 187
    .line 188
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1}, Lr0/a;->n()Landroid/net/Uri;

    .line 192
    .line 193
    .line 194
    move-result-object v10

    .line 195
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v9

    .line 202
    invoke-virtual {v8, v9}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    iget-object v8, v7, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    .line 206
    .line 207
    iget-object v9, v8, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->parentTreeUri:Landroid/net/Uri;

    .line 208
    .line 209
    iget-object v8, v8, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->parentTreePath:Ljava/lang/String;

    .line 210
    .line 211
    invoke-virtual {p2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v10

    .line 215
    if-eqz v10, :cond_c

    .line 216
    .line 217
    const-string p2, ""

    .line 218
    .line 219
    goto :goto_1

    .line 220
    :cond_c
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 221
    .line 222
    .line 223
    move-result v8

    .line 224
    add-int/2addr v8, v5

    .line 225
    invoke-virtual {p2, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    :goto_1
    invoke-virtual {v9}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v8

    .line 233
    invoke-static {v9, v8, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 234
    .line 235
    .line 236
    move-result-object p2

    .line 237
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getFileMiMeType(Ljava/lang/String;)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 242
    .line 243
    .line 244
    move-result-object v8

    .line 245
    invoke-virtual {v8}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 246
    .line 247
    .line 248
    move-result-object v8

    .line 249
    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v9

    .line 253
    invoke-static {v8, p2, v1, v9}, Landroid/provider/DocumentsContract;->createDocument(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 254
    .line 255
    .line 256
    move-result-object v4
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 257
    goto :goto_2

    .line 258
    :catch_0
    move-exception p2

    .line 259
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 260
    .line 261
    .line 262
    :goto_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 263
    .line 264
    .line 265
    move-result-object p2

    .line 266
    invoke-static {p2, v4}, Lr0/a;->i(Landroid/content/Context;Landroid/net/Uri;)Lr0/a;

    .line 267
    .line 268
    .line 269
    move-result-object p2

    .line 270
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    invoke-static {v1, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentFileUtils;->copyDocument(Landroid/content/Context;Lr0/a;Lr0/a;)Z

    .line 275
    .line 276
    .line 277
    move-result p1

    .line 278
    if-eqz p1, :cond_d

    .line 279
    .line 280
    if-eqz p4, :cond_d

    .line 281
    .line 282
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mH:Landroid/os/Handler;

    .line 283
    .line 284
    iget-object p4, v7, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->file:Ljava/io/File;

    .line 285
    .line 286
    invoke-virtual {p4}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object p4

    .line 290
    invoke-virtual {p2, v5, p4}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 291
    .line 292
    .line 293
    move-result-object p2

    .line 294
    invoke-virtual {p2}, Landroid/os/Message;->sendToTarget()V

    .line 295
    .line 296
    .line 297
    :cond_d
    if-nez p1, :cond_f

    .line 298
    .line 299
    :cond_e
    return v2

    .line 300
    :cond_f
    :goto_3
    if-eqz p3, :cond_11

    .line 301
    .line 302
    if-eqz v0, :cond_10

    .line 303
    .line 304
    invoke-static {v3}, Lorg/apache/commons/io/FileUtils;->deleteQuietly(Ljava/io/File;)Z

    .line 305
    .line 306
    .line 307
    goto :goto_4

    .line 308
    :cond_10
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    iget-object p2, v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    .line 317
    .line 318
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->fileUri:Landroid/net/Uri;

    .line 319
    .line 320
    invoke-static {p1, p2}, Landroid/provider/DocumentsContract;->deleteDocument(Landroid/content/ContentResolver;Landroid/net/Uri;)Z
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 321
    .line 322
    .line 323
    goto :goto_4

    .line 324
    :catch_1
    move-exception p1

    .line 325
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 326
    .line 327
    .line 328
    :cond_11
    :goto_4
    return v5
.end method

.method public checkMountSdCard(Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isSdMount:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isMounted:Z

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isSdMount:Ljava/lang/String;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isMounted:Z

    .line 14
    .line 15
    :goto_0
    return-void
.end method

.method public clearCache()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache2:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache2:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public copyFileSync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->copyOrMoveFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)Z

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public createFolderForSAF(Ljava/lang/String;)Z
    .locals 5
    .annotation build Landroid/annotation/TargetApi;
        value = 0x15
    .end annotation

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    return v1

    .line 21
    :cond_1
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_2

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->createFolderForSAF(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    :cond_2
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRxFilePermission:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 45
    .line 46
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;

    .line 47
    .line 48
    invoke-direct {v3, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->requestSync(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    iget v3, v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->resultCode:I

    .line 56
    .line 57
    if-nez v3, :cond_4

    .line 58
    .line 59
    iget-object v1, v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    .line 60
    .line 61
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->parentTreeUri:Landroid/net/Uri;

    .line 62
    .line 63
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->parentTreePath:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    const/4 v4, 0x1

    .line 70
    if-eqz v3, :cond_3

    .line 71
    .line 72
    const-string p1, ""

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    add-int/2addr v1, v4

    .line 80
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    :goto_0
    invoke-virtual {v2}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-static {v2, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    const-string v2, "vnd.android.document/directory"

    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {v1, p1, v2, v0}, Landroid/provider/DocumentsContract;->createDocument(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :catch_0
    move-exception p1

    .line 111
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 112
    .line 113
    .line 114
    :goto_1
    return v4

    .line 115
    :cond_4
    return v1
.end method

.method public deleteFielsRx(Ljava/util/List;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;)",
            "Lja/B<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lja/B;->fromIterable(Ljava/lang/Iterable;)Lja/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$8;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$8;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lja/B;->flatMap(Lra/o;)Lja/B;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$7;

    .line 23
    .line 24
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$7;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$6;

    .line 32
    .line 33
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$6;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v0}, Lja/B;->filter(Lra/r;)Lja/B;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$5;

    .line 41
    .line 42
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$5;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Lja/B;->filter(Lra/r;)Lja/B;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$4;

    .line 50
    .line 51
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$4;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v0}, Lja/B;->filter(Lra/r;)Lja/B;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$3;

    .line 67
    .line 68
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$3;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v0}, Lja/B;->concatMap(Lra/o;)Lja/B;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$2;

    .line 84
    .line 85
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    return-object p1
.end method

.method public deleteFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z
    .locals 0

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->mediaPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Z

    move-result p1

    return p1
.end method

.method public deleteFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Z
    .locals 2

    .line 1
    const-string v0, "meta_path"

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_0

    .line 2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 3
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    move-object v1, p1

    check-cast v1, Ljava/lang/String;

    .line 4
    :cond_0
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFile(Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public deleteFile(Ljava/lang/String;)Z
    .locals 3

    .line 6
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 7
    const-string p1, "tag-f deleteFile path is null"

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    const/4 p1, 0x0

    return p1

    .line 8
    :cond_0
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->toString()Ljava/lang/String;

    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    .line 10
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lorg/apache/commons/io/FileUtils;->deleteQuietly(Ljava/io/File;)Z

    return v1

    .line 11
    :cond_1
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 12
    iget-boolean v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mUseSAF:Z

    if-nez v2, :cond_2

    .line 13
    invoke-static {v0}, Lorg/apache/commons/io/FileUtils;->deleteQuietly(Ljava/io/File;)Z

    .line 14
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 15
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mUseSAF:Z

    .line 16
    :cond_2
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mUseSAF:Z

    if-eqz v0, :cond_3

    .line 17
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRxFilePermission:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->request(Ljava/lang/String;)Lja/B;

    move-result-object p1

    .line 18
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    .line 19
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$12;

    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$12;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)V

    .line 20
    invoke-virtual {p1, v0}, Lja/B;->subscribe(Lra/g;)Loa/c;

    :cond_3
    return v1
.end method

.method public deleteFileRx(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ")",
            "Lja/B<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFileRx(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public deleteFileRx(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)Lja/B;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            "Z)",
            "Lja/B<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;",
            ">;"
        }
    .end annotation

    .line 3
    const-string v0, "meta_path"

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_0

    .line 4
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 5
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/lang/String;

    :cond_0
    const/4 v0, 0x0

    if-nez v1, :cond_1

    .line 6
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;

    sget v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_FAILED:I

    invoke-direct {p2, v1, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;-><init>(ILcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/lang/String;)V

    invoke-static {p2}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object p1

    return-object p1

    .line 7
    :cond_1
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    move-result-object v2

    invoke-virtual {v2}, Ljava/io/File;->toString()Ljava/lang/String;

    move-result-object v2

    .line 8
    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_2

    .line 9
    new-instance p2, Ljava/io/File;

    invoke-direct {p2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-static {p2}, Lorg/apache/commons/io/FileUtils;->deleteQuietly(Ljava/io/File;)Z

    .line 10
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;

    sget v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_OK:I

    invoke-direct {p2, v1, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;-><init>(ILcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/lang/String;)V

    invoke-static {p2}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object v0

    goto :goto_0

    .line 11
    :cond_2
    new-instance v2, Ljava/io/File;

    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 12
    iget-boolean v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mUseSAF:Z

    if-nez v3, :cond_3

    .line 13
    invoke-static {v2}, Lorg/apache/commons/io/FileUtils;->deleteQuietly(Ljava/io/File;)Z

    .line 14
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    move-result v2

    if-eqz v2, :cond_3

    const/4 v2, 0x1

    .line 15
    iput-boolean v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mUseSAF:Z

    .line 16
    :cond_3
    iget-boolean v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mUseSAF:Z

    if-eqz v2, :cond_4

    .line 17
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRxFilePermission:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->request(Ljava/lang/String;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$11;

    invoke-direct {v1, p0, p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$11;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;ZLcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 18
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object v0

    :cond_4
    :goto_0
    return-object v0
.end method

.method public deleteFileSync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)Z
    .locals 5

    .line 1
    const-string v0, "meta_path"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/String;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    move-object v1, p1

    .line 19
    check-cast v1, Ljava/lang/String;

    .line 20
    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    return p1

    .line 25
    :cond_1
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    new-instance p1, Ljava/io/File;

    .line 40
    .line 41
    invoke-direct {p1, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteQuietly(Ljava/io/File;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFromLocalSaveFile(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    return p1

    .line 54
    :cond_3
    new-instance v0, Ljava/io/File;

    .line 55
    .line 56
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-boolean v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mUseSAF:Z

    .line 60
    .line 61
    const/4 v3, 0x1

    .line 62
    if-nez v2, :cond_5

    .line 63
    .line 64
    invoke-static {v0}, Lorg/apache/commons/io/FileUtils;->deleteQuietly(Ljava/io/File;)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    iput-boolean v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mUseSAF:Z

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_4
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFromLocalSaveFile(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    return v2

    .line 81
    :cond_5
    :goto_0
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mUseSAF:Z

    .line 82
    .line 83
    if-eqz v0, :cond_8

    .line 84
    .line 85
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRxFilePermission:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 86
    .line 87
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;

    .line 88
    .line 89
    invoke-direct {v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->requestSync(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    iget v2, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->resultCode:I

    .line 97
    .line 98
    if-nez v2, :cond_8

    .line 99
    .line 100
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    .line 109
    .line 110
    iget-object v4, v4, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->fileUri:Landroid/net/Uri;

    .line 111
    .line 112
    invoke-static {v2, v4}, Landroid/provider/DocumentsContract;->deleteDocument(Landroid/content/ContentResolver;Landroid/net/Uri;)Z

    .line 113
    .line 114
    .line 115
    move-result v2
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 116
    const-string v4, "tag-f delete "

    .line 117
    .line 118
    if-eqz v2, :cond_7

    .line 119
    .line 120
    :try_start_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    .line 129
    .line 130
    iget-object v4, v4, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->fileUri:Landroid/net/Uri;

    .line 131
    .line 132
    invoke-virtual {v4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    invoke-static {v4}, Landroid/net/Uri;->decode(Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v4, " success."

    .line 144
    .line 145
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    if-eqz p2, :cond_6

    .line 156
    .line 157
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mH:Landroid/os/Handler;

    .line 158
    .line 159
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->file:Ljava/io/File;

    .line 160
    .line 161
    invoke-virtual {v0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {p2, v3, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    invoke-virtual {p2}, Landroid/os/Message;->sendToTarget()V

    .line 170
    .line 171
    .line 172
    goto :goto_1

    .line 173
    :catch_0
    move-exception p2

    .line 174
    goto :goto_2

    .line 175
    :cond_6
    :goto_1
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFromLocalSaveFile(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    return v3

    .line 179
    :cond_7
    new-instance p2, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    .line 188
    .line 189
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->fileUri:Landroid/net/Uri;

    .line 190
    .line 191
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-static {v0}, Landroid/net/Uri;->decode(Ljava/lang/String;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    const-string v0, " failed."

    .line 203
    .line 204
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object p2

    .line 211
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    .line 212
    .line 213
    .line 214
    goto :goto_3

    .line 215
    :goto_2
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 216
    .line 217
    .line 218
    :cond_8
    :goto_3
    return p1
.end method

.method public deleteFiles(Ljava/util/List;)Lja/B;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;)",
            "Lja/B<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->pauseAllWatching()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_6

    .line 27
    .line 28
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 33
    .line 34
    const-string v3, "meta_path"

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    check-cast v4, Ljava/lang/String;

    .line 41
    .line 42
    if-nez v4, :cond_0

    .line 43
    .line 44
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    move-object v4, v2

    .line 52
    check-cast v4, Ljava/lang/String;

    .line 53
    .line 54
    :cond_0
    if-nez v4, :cond_1

    .line 55
    .line 56
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 57
    .line 58
    invoke-static {v2}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    new-instance v2, Ljava/io/File;

    .line 67
    .line 68
    invoke-direct {v2, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-interface {v1, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-nez v3, :cond_2

    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    :cond_2
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v2}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-virtual {v4, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_3

    .line 101
    .line 102
    new-instance v2, Ljava/io/File;

    .line 103
    .line 104
    invoke-direct {v2, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-static {v2}, Lorg/apache/commons/io/FileUtils;->deleteQuietly(Ljava/io/File;)Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-static {v2}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    goto :goto_1

    .line 120
    :cond_3
    iget-boolean v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mUseSAF:Z

    .line 121
    .line 122
    if-nez v2, :cond_4

    .line 123
    .line 124
    new-instance v2, Ljava/io/File;

    .line 125
    .line 126
    invoke-direct {v2, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-static {v2}, Lorg/apache/commons/io/FileUtils;->deleteQuietly(Ljava/io/File;)Z

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    if-eqz v2, :cond_4

    .line 137
    .line 138
    const/4 v2, 0x1

    .line 139
    iput-boolean v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mUseSAF:Z

    .line 140
    .line 141
    :cond_4
    iget-boolean v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mUseSAF:Z

    .line 142
    .line 143
    if-eqz v2, :cond_5

    .line 144
    .line 145
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRxFilePermission:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 146
    .line 147
    invoke-virtual {v2, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->request(Ljava/lang/String;)Lja/B;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$9;

    .line 152
    .line 153
    invoke-direct {v3, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$9;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v2, v3}, Lja/B;->map(Lra/o;)Lja/B;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    goto :goto_1

    .line 161
    :cond_5
    const/4 v2, 0x0

    .line 162
    :goto_1
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    goto/16 :goto_0

    .line 166
    .line 167
    :cond_6
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->continueAllWatching()V

    .line 168
    .line 169
    .line 170
    invoke-static {v0}, Lja/B;->fromIterable(Ljava/lang/Iterable;)Lja/B;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-static {p1}, Lja/B;->concat(Lja/G;)Lja/B;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$10;

    .line 179
    .line 180
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$10;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Ljava/util/List;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p1, v0}, Lja/B;->doOnComplete(Lra/a;)Lja/B;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    return-object p1
.end method

.method public deleteQuietly(Ljava/io/File;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    :try_start_0
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-static {p1}, Lorg/apache/commons/io/FileUtils;->cleanDirectory(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    :catch_0
    :cond_1
    :try_start_1
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 21
    .line 22
    .line 23
    move-result p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 24
    return p1

    .line 25
    :cond_2
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :catch_1
    return v0
.end method

.method public getAudioCountForSdcard(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)I
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getFilterRootFolder()Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->getFolder()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->getFolder()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 38
    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v3, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_1

    .line 48
    .line 49
    iget v2, v2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 50
    .line 51
    add-int/2addr v1, v2

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    :goto_1
    return v1
.end method

.method public getCueEncoding(Ljava/io/File;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->cueFileEncoding:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$ICueFileEncoding;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$ICueFileEncoding;->getEncoding(Ljava/io/File;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return-object p1
.end method

.method public getMountedPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isSdMount:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public invalidFilterCache()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterFolders:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public isMounted()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isMounted:Z

    .line 2
    .line 3
    return v0
.end method

.method public isTagetPath(Lorg/json/JSONObject;Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "path"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 8

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->showHidden()Z

    .line 6
    .line 7
    .line 8
    const-string v1, "meta_path"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Ljava/lang/String;

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 19
    .line 20
    .line 21
    const-string v1, "meta_path"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    move-object v1, v0

    .line 28
    check-cast v1, Ljava/lang/String;

    .line 29
    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    if-nez v1, :cond_1

    .line 32
    .line 33
    const-string p1, "tag-n loadAudioInfo path is null"

    .line 34
    .line 35
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 39
    .line 40
    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 41
    .line 42
    .line 43
    return-object p1

    .line 44
    :cond_1
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isSdMount:Ljava/lang/String;

    .line 45
    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_2

    .line 53
    .line 54
    const-string p1, "tag-n loadAudioInfo path is mounted"

    .line 55
    .line 56
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 60
    .line 61
    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 62
    .line 63
    .line 64
    return-object p1

    .line 65
    :cond_2
    new-instance v2, Ljava/io/File;

    .line 66
    .line 67
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2}, Ljava/io/File;->canRead()Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-nez v3, :cond_3

    .line 75
    .line 76
    new-instance p1, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    const-string p2, "tag-n loadAudioInfo path access failed : "

    .line 82
    .line 83
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 101
    .line 102
    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 103
    .line 104
    .line 105
    return-object p1

    .line 106
    :cond_3
    invoke-virtual {v2}, Ljava/io/File;->isDirectory()Z

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-eqz v3, :cond_a

    .line 111
    .line 112
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->ignoreCache()Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingAudioPath:Ljava/util/List;

    .line 117
    .line 118
    monitor-enter v4

    .line 119
    if-nez v3, :cond_5

    .line 120
    .line 121
    :try_start_0
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 122
    .line 123
    invoke-virtual {v3, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 128
    .line 129
    if-eqz v3, :cond_4

    .line 130
    .line 131
    iget-object v5, v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->audioDatas:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 132
    .line 133
    if-eqz v5, :cond_4

    .line 134
    .line 135
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    iget-object p1, v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->audioDatas:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 142
    .line 143
    monitor-exit v4

    .line 144
    return-object p1

    .line 145
    :catchall_0
    move-exception p1

    .line 146
    goto/16 :goto_3

    .line 147
    .line 148
    :cond_4
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingAudioPath:Ljava/util/List;

    .line 149
    .line 150
    invoke-interface {v3, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 154
    if-eqz v3, :cond_5

    .line 155
    .line 156
    :try_start_1
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingAudioPath:Ljava/util/List;

    .line 157
    .line 158
    invoke-virtual {v3}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 159
    .line 160
    .line 161
    goto :goto_1

    .line 162
    :catch_0
    move-exception v3

    .line 163
    :try_start_2
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 164
    .line 165
    .line 166
    :goto_1
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 167
    .line 168
    invoke-virtual {v3, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 173
    .line 174
    :try_start_3
    sget-wide v5, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->LOADIND_RETRY_WAIT_TIME:J

    .line 175
    .line 176
    invoke-static {v5, v6}, Ljava/lang/Thread;->sleep(J)V
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 177
    .line 178
    .line 179
    goto :goto_0

    .line 180
    :catch_1
    move-exception v3

    .line 181
    :try_start_4
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 182
    .line 183
    .line 184
    goto :goto_0

    .line 185
    :cond_5
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingAudioPath:Ljava/util/List;

    .line 186
    .line 187
    invoke-interface {v3, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    if-nez v3, :cond_6

    .line 192
    .line 193
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingAudioPath:Ljava/util/List;

    .line 194
    .line 195
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    :cond_6
    monitor-exit v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 199
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->loadFileList(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;)Ljava/util/Map;

    .line 200
    .line 201
    .line 202
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 203
    .line 204
    invoke-virtual {v3, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 209
    .line 210
    if-nez v3, :cond_7

    .line 211
    .line 212
    new-instance p1, Ljava/lang/StringBuilder;

    .line 213
    .line 214
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 215
    .line 216
    .line 217
    const-string p2, "tag-n cache is null  for path : "

    .line 218
    .line 219
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingAudioPath:Ljava/util/List;

    .line 233
    .line 234
    monitor-enter v4

    .line 235
    :try_start_5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingAudioPath:Ljava/util/List;

    .line 236
    .line 237
    invoke-interface {p1, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingAudioPath:Ljava/util/List;

    .line 241
    .line 242
    invoke-virtual {p1}, Ljava/lang/Object;->notifyAll()V

    .line 243
    .line 244
    .line 245
    monitor-exit v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 246
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 247
    .line 248
    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 249
    .line 250
    .line 251
    return-object p1

    .line 252
    :catchall_1
    move-exception p1

    .line 253
    :try_start_6
    monitor-exit v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 254
    throw p1

    .line 255
    :cond_7
    iget-object v4, v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->fileDatas:Ljava/util/Map;

    .line 256
    .line 257
    if-eqz v4, :cond_9

    .line 258
    .line 259
    invoke-interface {v4}, Ljava/util/Map;->isEmpty()Z

    .line 260
    .line 261
    .line 262
    move-result v5

    .line 263
    if-eqz v5, :cond_8

    .line 264
    .line 265
    goto :goto_2

    .line 266
    :cond_8
    const-string v0, "file_list"

    .line 267
    .line 268
    invoke-interface {v4, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    check-cast v0, Ljava/util/List;

    .line 273
    .line 274
    const-string v5, "dir_list"

    .line 275
    .line 276
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v4

    .line 280
    check-cast v4, Ljava/util/List;

    .line 281
    .line 282
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 283
    .line 284
    .line 285
    move-result v4

    .line 286
    goto :goto_4

    .line 287
    :cond_9
    :goto_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 288
    .line 289
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 290
    .line 291
    .line 292
    const-string p2, "tag-n allFileList is null, no file list found for path : "

    .line 293
    .line 294
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 298
    .line 299
    .line 300
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object p1

    .line 304
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingAudioPath:Ljava/util/List;

    .line 308
    .line 309
    monitor-enter p1

    .line 310
    :try_start_7
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingAudioPath:Ljava/util/List;

    .line 311
    .line 312
    invoke-interface {p2, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingAudioPath:Ljava/util/List;

    .line 316
    .line 317
    invoke-virtual {p2}, Ljava/lang/Object;->notifyAll()V

    .line 318
    .line 319
    .line 320
    monitor-exit p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 321
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 322
    .line 323
    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 324
    .line 325
    .line 326
    return-object p1

    .line 327
    :catchall_2
    move-exception p2

    .line 328
    :try_start_8
    monitor-exit p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 329
    throw p2

    .line 330
    :goto_3
    :try_start_9
    monitor-exit v4
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 331
    throw p1

    .line 332
    :cond_a
    new-instance v3, Ljava/util/ArrayList;

    .line 333
    .line 334
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 335
    .line 336
    .line 337
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    const/4 v4, 0x0

    .line 341
    move-object v7, v3

    .line 342
    move-object v3, v0

    .line 343
    move-object v0, v7

    .line 344
    :goto_4
    invoke-direct {p0, v0, v4, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->loadAudioForFileList(Ljava/util/List;ILcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 345
    .line 346
    .line 347
    move-result-object p2

    .line 348
    invoke-virtual {v2}, Ljava/io/File;->isDirectory()Z

    .line 349
    .line 350
    .line 351
    move-result v0

    .line 352
    if-eqz v0, :cond_b

    .line 353
    .line 354
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 355
    .line 356
    .line 357
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    if-eqz v3, :cond_b

    .line 361
    .line 362
    invoke-virtual {v3, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->setAudioDatas(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V

    .line 363
    .line 364
    .line 365
    :cond_b
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingAudioPath:Ljava/util/List;

    .line 366
    .line 367
    monitor-enter p1

    .line 368
    :try_start_a
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingAudioPath:Ljava/util/List;

    .line 369
    .line 370
    invoke-interface {v0, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingAudioPath:Ljava/util/List;

    .line 374
    .line 375
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 376
    .line 377
    .line 378
    monitor-exit p1

    .line 379
    return-object p2

    .line 380
    :catchall_3
    move-exception p2

    .line 381
    monitor-exit p1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 382
    throw p2
.end method

.method public loadAudioInfo2(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->loadAudioInfo2(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    move-result-object p1

    return-object p1
.end method

.method public loadAudioInfo2(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 7
    .param p3    # Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 2
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v0

    .line 3
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->showHidden()Z

    .line 4
    const-string v1, "meta_path"

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 6
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    :cond_0
    const/4 v0, 0x0

    if-nez v2, :cond_1

    .line 7
    const-string p1, "tag-n loadAudioInfo path is null"

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 8
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object p1

    .line 9
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isSdMount:Ljava/lang/String;

    if-eqz v1, :cond_2

    invoke-virtual {v2, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 10
    const-string p1, "tag-n loadAudioInfo path is mounted"

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 11
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object p1

    .line 12
    :cond_2
    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 13
    invoke-virtual {v1}, Ljava/io/File;->canRead()Z

    move-result v3

    if-nez v3, :cond_3

    .line 14
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "tag-n loadAudioInfo path access failed : "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 15
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object p1

    .line 16
    :cond_3
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    move-result v3

    if-eqz v3, :cond_9

    .line 17
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->ignoreCache()Z

    move-result v3

    if-nez v3, :cond_4

    .line 18
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache2:Ljava/util/Map;

    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    if-eqz v3, :cond_4

    .line 19
    iget-object v4, v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->audioDatas:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    if-eqz v4, :cond_4

    .line 20
    invoke-direct {p0, p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 21
    invoke-direct {p0, p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 22
    iget-object p1, v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->audioDatas:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    return-object p1

    .line 23
    :cond_4
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->loadFileList2(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Ljava/util/Map;

    if-eqz p3, :cond_5

    .line 24
    invoke-interface {p3}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;->isCanceled()Z

    move-result v3

    if-eqz v3, :cond_5

    .line 25
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object p1

    .line 26
    :cond_5
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache2:Ljava/util/Map;

    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    if-nez v3, :cond_6

    .line 27
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "tag-n cache is null  for path : "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 28
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache2:Ljava/util/Map;

    invoke-interface {p1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object p1

    .line 30
    :cond_6
    iget-object v4, v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->fileDatas:Ljava/util/Map;

    if-eqz v4, :cond_8

    .line 31
    invoke-interface {v4}, Ljava/util/Map;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_7

    goto :goto_0

    .line 32
    :cond_7
    const-string v5, "file_list"

    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 33
    const-string v6, "dir_list"

    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    goto :goto_1

    .line 34
    :cond_8
    :goto_0
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "tag-n allFileList is null, no file list found for path : "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 35
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache2:Ljava/util/Map;

    invoke-interface {p1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object p1

    .line 37
    :cond_9
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 38
    invoke-interface {v5, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/4 v4, 0x0

    move-object v3, v0

    .line 39
    :goto_1
    invoke-direct {p0, v5, v4, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->loadAudioForFileList(Ljava/util/List;ILcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    move-result-object p2

    if-eqz p3, :cond_a

    .line 40
    invoke-interface {p3}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;->isCanceled()Z

    move-result p3

    if-eqz p3, :cond_a

    .line 41
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache2:Ljava/util/Map;

    invoke-interface {p1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object p1

    .line 43
    :cond_a
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    move-result p3

    if-eqz p3, :cond_b

    .line 44
    invoke-direct {p0, p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 45
    invoke-direct {p0, p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    if-eqz v3, :cond_b

    .line 46
    invoke-virtual {v3, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->setAudioDatas(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V

    :cond_b
    return-object p2
.end method

.method public loadAudioInfoForFilterMode(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 8

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->showHidden()Z

    .line 6
    .line 7
    .line 8
    const-string v1, "meta_path"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Ljava/lang/String;

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 19
    .line 20
    .line 21
    const-string v1, "meta_path"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    move-object v1, v0

    .line 28
    check-cast v1, Ljava/lang/String;

    .line 29
    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    if-nez v1, :cond_1

    .line 32
    .line 33
    const-string p1, "tag-n loadAudioInfoForFilterMode path is null"

    .line 34
    .line 35
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 39
    .line 40
    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 41
    .line 42
    .line 43
    return-object p1

    .line 44
    :cond_1
    new-instance v2, Ljava/io/File;

    .line 45
    .line 46
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/io/File;->canRead()Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-nez v3, :cond_2

    .line 54
    .line 55
    new-instance p1, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string p2, "tag-n loadAudioInfoForFilterMode path access failed : "

    .line 61
    .line 62
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 80
    .line 81
    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 82
    .line 83
    .line 84
    return-object p1

    .line 85
    :cond_2
    invoke-virtual {v2}, Ljava/io/File;->isDirectory()Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-eqz v3, :cond_9

    .line 90
    .line 91
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->ignoreCache()Z

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingAudioPath:Ljava/util/List;

    .line 96
    .line 97
    monitor-enter v4

    .line 98
    if-nez v3, :cond_4

    .line 99
    .line 100
    :try_start_0
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 101
    .line 102
    invoke-virtual {v3, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 107
    .line 108
    if-eqz v3, :cond_3

    .line 109
    .line 110
    iget-object v5, v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->audioDatas:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 111
    .line 112
    if-eqz v5, :cond_3

    .line 113
    .line 114
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    iget-object p1, v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->audioDatas:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 121
    .line 122
    monitor-exit v4

    .line 123
    return-object p1

    .line 124
    :catchall_0
    move-exception p1

    .line 125
    goto/16 :goto_3

    .line 126
    .line 127
    :cond_3
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingAudioPath:Ljava/util/List;

    .line 128
    .line 129
    invoke-interface {v3, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 133
    if-eqz v3, :cond_4

    .line 134
    .line 135
    :try_start_1
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingAudioPath:Ljava/util/List;

    .line 136
    .line 137
    invoke-virtual {v3}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 138
    .line 139
    .line 140
    goto :goto_1

    .line 141
    :catch_0
    move-exception v3

    .line 142
    :try_start_2
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 143
    .line 144
    .line 145
    :goto_1
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 146
    .line 147
    invoke-virtual {v3, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 152
    .line 153
    :try_start_3
    sget-wide v5, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->LOADIND_RETRY_WAIT_TIME:J

    .line 154
    .line 155
    invoke-static {v5, v6}, Ljava/lang/Thread;->sleep(J)V
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 156
    .line 157
    .line 158
    goto :goto_0

    .line 159
    :catch_1
    move-exception v3

    .line 160
    :try_start_4
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 161
    .line 162
    .line 163
    goto :goto_0

    .line 164
    :cond_4
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingAudioPath:Ljava/util/List;

    .line 165
    .line 166
    invoke-interface {v3, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    if-nez v3, :cond_5

    .line 171
    .line 172
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingAudioPath:Ljava/util/List;

    .line 173
    .line 174
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    :cond_5
    monitor-exit v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 178
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->loadFileForFilterMode(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;)Ljava/util/Map;

    .line 179
    .line 180
    .line 181
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 182
    .line 183
    invoke-virtual {v3, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 188
    .line 189
    if-nez v3, :cond_6

    .line 190
    .line 191
    new-instance p1, Ljava/lang/StringBuilder;

    .line 192
    .line 193
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 194
    .line 195
    .line 196
    const-string p2, "tag-n cache is null  for path : "

    .line 197
    .line 198
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingAudioPath:Ljava/util/List;

    .line 212
    .line 213
    monitor-enter v4

    .line 214
    :try_start_5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingAudioPath:Ljava/util/List;

    .line 215
    .line 216
    invoke-interface {p1, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingAudioPath:Ljava/util/List;

    .line 220
    .line 221
    invoke-virtual {p1}, Ljava/lang/Object;->notifyAll()V

    .line 222
    .line 223
    .line 224
    monitor-exit v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 225
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 226
    .line 227
    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 228
    .line 229
    .line 230
    return-object p1

    .line 231
    :catchall_1
    move-exception p1

    .line 232
    :try_start_6
    monitor-exit v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 233
    throw p1

    .line 234
    :cond_6
    iget-object v4, v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->fileDatas:Ljava/util/Map;

    .line 235
    .line 236
    if-eqz v4, :cond_8

    .line 237
    .line 238
    invoke-interface {v4}, Ljava/util/Map;->isEmpty()Z

    .line 239
    .line 240
    .line 241
    move-result v5

    .line 242
    if-eqz v5, :cond_7

    .line 243
    .line 244
    goto :goto_2

    .line 245
    :cond_7
    const-string v0, "file_list"

    .line 246
    .line 247
    invoke-interface {v4, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    check-cast v0, Ljava/util/List;

    .line 252
    .line 253
    const-string v5, "dir_list"

    .line 254
    .line 255
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    check-cast v4, Ljava/util/List;

    .line 260
    .line 261
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 262
    .line 263
    .line 264
    move-result v4

    .line 265
    goto :goto_4

    .line 266
    :cond_8
    :goto_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 267
    .line 268
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 269
    .line 270
    .line 271
    const-string p2, "tag-n allFileList is null, no file list found for path : "

    .line 272
    .line 273
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingAudioPath:Ljava/util/List;

    .line 287
    .line 288
    monitor-enter p1

    .line 289
    :try_start_7
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingAudioPath:Ljava/util/List;

    .line 290
    .line 291
    invoke-interface {p2, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingAudioPath:Ljava/util/List;

    .line 295
    .line 296
    invoke-virtual {p2}, Ljava/lang/Object;->notifyAll()V

    .line 297
    .line 298
    .line 299
    monitor-exit p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 300
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 301
    .line 302
    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 303
    .line 304
    .line 305
    return-object p1

    .line 306
    :catchall_2
    move-exception p2

    .line 307
    :try_start_8
    monitor-exit p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 308
    throw p2

    .line 309
    :goto_3
    :try_start_9
    monitor-exit v4
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 310
    throw p1

    .line 311
    :cond_9
    new-instance v3, Ljava/util/ArrayList;

    .line 312
    .line 313
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 314
    .line 315
    .line 316
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    const/4 v4, 0x0

    .line 320
    move-object v7, v3

    .line 321
    move-object v3, v0

    .line 322
    move-object v0, v7

    .line 323
    :goto_4
    invoke-direct {p0, v0, v4, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->loadAudioForFileList(Ljava/util/List;ILcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 324
    .line 325
    .line 326
    move-result-object p2

    .line 327
    invoke-virtual {v2}, Ljava/io/File;->isDirectory()Z

    .line 328
    .line 329
    .line 330
    move-result v0

    .line 331
    if-eqz v0, :cond_a

    .line 332
    .line 333
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    if-eqz v3, :cond_a

    .line 340
    .line 341
    invoke-virtual {v3, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->setAudioDatas(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V

    .line 342
    .line 343
    .line 344
    :cond_a
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingAudioPath:Ljava/util/List;

    .line 345
    .line 346
    monitor-enter p1

    .line 347
    :try_start_a
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingAudioPath:Ljava/util/List;

    .line 348
    .line 349
    invoke-interface {v0, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingAudioPath:Ljava/util/List;

    .line 353
    .line 354
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 355
    .line 356
    .line 357
    monitor-exit p1

    .line 358
    return-object p2

    .line 359
    :catchall_3
    move-exception p2

    .line 360
    monitor-exit p1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 361
    throw p2
.end method

.method public loadAudioInfoForFilterMode2(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 7

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->showHidden()Z

    .line 6
    .line 7
    .line 8
    const-string v1, "meta_path"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    check-cast v2, Ljava/lang/String;

    .line 15
    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    move-object v2, v0

    .line 26
    check-cast v2, Ljava/lang/String;

    .line 27
    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    if-nez v2, :cond_1

    .line 30
    .line 31
    const-string p1, "tag-n loadAudioInfoForFilterMode path is null"

    .line 32
    .line 33
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 37
    .line 38
    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 39
    .line 40
    .line 41
    return-object p1

    .line 42
    :cond_1
    new-instance v1, Ljava/io/File;

    .line 43
    .line 44
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/io/File;->canRead()Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-nez v3, :cond_2

    .line 52
    .line 53
    new-instance p1, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string p2, "tag-n loadAudioInfoForFilterMode path access failed : "

    .line 59
    .line 60
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 78
    .line 79
    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 80
    .line 81
    .line 82
    return-object p1

    .line 83
    :cond_2
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_7

    .line 88
    .line 89
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->ignoreCache()Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-nez v3, :cond_3

    .line 94
    .line 95
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache2:Ljava/util/Map;

    .line 96
    .line 97
    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 102
    .line 103
    if-eqz v3, :cond_3

    .line 104
    .line 105
    iget-object v4, v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->audioDatas:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 106
    .line 107
    if-eqz v4, :cond_3

    .line 108
    .line 109
    invoke-direct {p0, p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-direct {p0, p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object p1, v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->audioDatas:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 116
    .line 117
    return-object p1

    .line 118
    :cond_3
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->loadFileForFilterMode2(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;)Ljava/util/Map;

    .line 119
    .line 120
    .line 121
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache2:Ljava/util/Map;

    .line 122
    .line 123
    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 128
    .line 129
    if-nez v3, :cond_4

    .line 130
    .line 131
    new-instance p1, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    .line 135
    .line 136
    const-string p2, "tag-n cache is null  for path : "

    .line 137
    .line 138
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache2:Ljava/util/Map;

    .line 152
    .line 153
    invoke-interface {p1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 157
    .line 158
    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 159
    .line 160
    .line 161
    return-object p1

    .line 162
    :cond_4
    iget-object v4, v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->fileDatas:Ljava/util/Map;

    .line 163
    .line 164
    if-eqz v4, :cond_6

    .line 165
    .line 166
    invoke-interface {v4}, Ljava/util/Map;->isEmpty()Z

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    if-eqz v5, :cond_5

    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_5
    const-string v0, "file_list"

    .line 174
    .line 175
    invoke-interface {v4, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    check-cast v0, Ljava/util/List;

    .line 180
    .line 181
    const-string v5, "dir_list"

    .line 182
    .line 183
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    check-cast v4, Ljava/util/List;

    .line 188
    .line 189
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 190
    .line 191
    .line 192
    move-result v4

    .line 193
    goto :goto_1

    .line 194
    :cond_6
    :goto_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 195
    .line 196
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 197
    .line 198
    .line 199
    const-string p2, "tag-n allFileList is null, no file list found for path : "

    .line 200
    .line 201
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache2:Ljava/util/Map;

    .line 215
    .line 216
    invoke-interface {p1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 220
    .line 221
    invoke-direct {p1, v0, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Ljava/util/List;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    .line 222
    .line 223
    .line 224
    return-object p1

    .line 225
    :cond_7
    new-instance v3, Ljava/util/ArrayList;

    .line 226
    .line 227
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 228
    .line 229
    .line 230
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    const/4 v4, 0x0

    .line 234
    move-object v6, v3

    .line 235
    move-object v3, v0

    .line 236
    move-object v0, v6

    .line 237
    :goto_1
    invoke-direct {p0, v0, v4, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->loadAudioForFileList(Ljava/util/List;ILcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 238
    .line 239
    .line 240
    move-result-object p2

    .line 241
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    if-eqz v0, :cond_8

    .line 246
    .line 247
    invoke-direct {p0, p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    invoke-direct {p0, p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    if-eqz v3, :cond_8

    .line 254
    .line 255
    invoke-virtual {v3, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->setAudioDatas(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V

    .line 256
    .line 257
    .line 258
    :cond_8
    return-object p2
.end method

.method public loadFileForFilterMode(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;)Ljava/util/Map;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "meta_path"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Ljava/lang/String;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 16
    .line 17
    .line 18
    const-string v1, "meta_path"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    move-object v1, v0

    .line 25
    check-cast v1, Ljava/lang/String;

    .line 26
    .line 27
    :cond_0
    if-nez v1, :cond_1

    .line 28
    .line 29
    const-string p1, "tag-n loadFileForFilterMode failed because path is null;"

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance p1, Ljava/util/HashMap;

    .line 35
    .line 36
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 37
    .line 38
    .line 39
    return-object p1

    .line 40
    :cond_1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->ignoreCache()Z

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingPath:Ljava/util/List;

    .line 45
    .line 46
    monitor-enter v0

    .line 47
    if-nez p2, :cond_4

    .line 48
    .line 49
    :try_start_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 50
    .line 51
    invoke-virtual {p2, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 56
    .line 57
    if-eqz p2, :cond_2

    .line 58
    .line 59
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->fileDatas:Ljava/util/Map;

    .line 66
    .line 67
    monitor-exit v0

    .line 68
    return-object p1

    .line 69
    :catchall_0
    move-exception p1

    .line 70
    goto/16 :goto_4

    .line 71
    .line 72
    :cond_2
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingPath:Ljava/util/List;

    .line 73
    .line 74
    invoke-interface {p2, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    if-eqz p2, :cond_4

    .line 79
    .line 80
    :try_start_1
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingPath:Ljava/util/List;

    .line 81
    .line 82
    invoke-virtual {p2}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :catch_0
    move-exception p2

    .line 87
    :try_start_2
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    :goto_1
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 91
    .line 92
    invoke-virtual {p2, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 97
    .line 98
    if-eqz p2, :cond_3

    .line 99
    .line 100
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iget-object p1, p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->fileDatas:Ljava/util/Map;

    .line 107
    .line 108
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 109
    return-object p1

    .line 110
    :cond_3
    :try_start_3
    sget-wide v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->LOADIND_RETRY_WAIT_TIME:J

    .line 111
    .line 112
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :catch_1
    move-exception p2

    .line 117
    :try_start_4
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_4
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingPath:Ljava/util/List;

    .line 122
    .line 123
    invoke-interface {p2, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    if-nez p2, :cond_5

    .line 128
    .line 129
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingPath:Ljava/util/List;

    .line 130
    .line 131
    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    :cond_5
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 135
    new-instance p2, Ljava/util/HashMap;

    .line 136
    .line 137
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getFilterRootFolder()Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    if-eqz v0, :cond_9

    .line 145
    .line 146
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getRootPathList()Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    const/4 v3, 0x1

    .line 151
    invoke-direct {p0, v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getFolderByPath(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;Ljava/util/List;Z)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    if-eqz v0, :cond_9

    .line 156
    .line 157
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->getFolder()Ljava/util/List;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    new-instance v2, Ljava/util/ArrayList;

    .line 162
    .line 163
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 164
    .line 165
    .line 166
    new-instance v3, Ljava/util/ArrayList;

    .line 167
    .line 168
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 169
    .line 170
    .line 171
    new-instance v4, Ljava/util/ArrayList;

    .line 172
    .line 173
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 174
    .line 175
    .line 176
    new-instance v5, Ljava/util/ArrayList;

    .line 177
    .line 178
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 179
    .line 180
    .line 181
    if-eqz v0, :cond_6

    .line 182
    .line 183
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 188
    .line 189
    .line 190
    move-result v6

    .line 191
    if-eqz v6, :cond_6

    .line 192
    .line 193
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    check-cast v6, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 198
    .line 199
    new-instance v7, Ljava/io/File;

    .line 200
    .line 201
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->getPath()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    invoke-direct {v7, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    invoke-interface {v2, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_6
    new-instance v0, Ljava/io/File;

    .line 213
    .line 214
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    new-instance v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/c;

    .line 218
    .line 219
    invoke-direct {v6, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/c;-><init>(Ljava/util/List;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v0, v6}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    array-length v6, v0

    .line 227
    const/4 v7, 0x0

    .line 228
    :goto_3
    if-ge v7, v6, :cond_8

    .line 229
    .line 230
    aget-object v8, v0, v7

    .line 231
    .line 232
    invoke-static {v5, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isCueExists(Ljava/util/List;Ljava/io/File;)Z

    .line 233
    .line 234
    .line 235
    move-result v9

    .line 236
    if-nez v9, :cond_7

    .line 237
    .line 238
    invoke-interface {v3, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    :cond_7
    add-int/lit8 v7, v7, 0x1

    .line 242
    .line 243
    goto :goto_3

    .line 244
    :cond_8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;)Ljava/util/List;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 253
    .line 254
    .line 255
    move-result-object v3

    .line 256
    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;)Ljava/util/List;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    invoke-interface {v4, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 261
    .line 262
    .line 263
    invoke-interface {v4, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 264
    .line 265
    .line 266
    const-string v3, "file_list"

    .line 267
    .line 268
    invoke-interface {p2, v3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    const-string v0, "dir_list"

    .line 272
    .line 273
    invoke-interface {p2, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    const-string v0, "everything"

    .line 277
    .line 278
    invoke-interface {p2, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 282
    .line 283
    invoke-direct {v0, p0, v1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Ljava/lang/String;Ljava/util/Map;)V

    .line 284
    .line 285
    .line 286
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    invoke-direct {p0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 293
    .line 294
    invoke-virtual {p1, v1, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->printCache()V

    .line 298
    .line 299
    .line 300
    :cond_9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingPath:Ljava/util/List;

    .line 301
    .line 302
    monitor-enter p1

    .line 303
    :try_start_5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingPath:Ljava/util/List;

    .line 304
    .line 305
    invoke-interface {v0, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeLoadingPath:Ljava/util/List;

    .line 309
    .line 310
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 311
    .line 312
    .line 313
    monitor-exit p1

    .line 314
    return-object p2

    .line 315
    :catchall_1
    move-exception p2

    .line 316
    monitor-exit p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 317
    throw p2

    .line 318
    :goto_4
    :try_start_6
    monitor-exit v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 319
    throw p1
.end method

.method public loadFileForFilterMode2(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;)Ljava/util/Map;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "meta_path"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    check-cast v2, Ljava/lang/String;

    .line 12
    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    move-object v2, v0

    .line 23
    check-cast v2, Ljava/lang/String;

    .line 24
    .line 25
    :cond_0
    if-nez v2, :cond_1

    .line 26
    .line 27
    const-string p1, "tag-n loadFileForFilterMode failed because path is null;"

    .line 28
    .line 29
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    new-instance p1, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->ignoreCache()Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-nez p2, :cond_2

    .line 43
    .line 44
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache2:Ljava/util/Map;

    .line 45
    .line 46
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 51
    .line 52
    if-eqz p2, :cond_2

    .line 53
    .line 54
    invoke-direct {p0, p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-direct {p0, p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->fileDatas:Ljava/util/Map;

    .line 61
    .line 62
    return-object p1

    .line 63
    :cond_2
    new-instance p2, Ljava/util/HashMap;

    .line 64
    .line 65
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getFilterRootFolder()Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-eqz v0, :cond_7

    .line 73
    .line 74
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getRootPathList()Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    const/4 v3, 0x1

    .line 79
    invoke-direct {p0, v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getFolderByPath(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;Ljava/util/List;Z)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    if-eqz v0, :cond_7

    .line 84
    .line 85
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->getFolder()Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    new-instance v1, Ljava/util/ArrayList;

    .line 90
    .line 91
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 92
    .line 93
    .line 94
    new-instance v3, Ljava/util/ArrayList;

    .line 95
    .line 96
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 97
    .line 98
    .line 99
    new-instance v4, Ljava/util/ArrayList;

    .line 100
    .line 101
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 102
    .line 103
    .line 104
    new-instance v5, Ljava/util/ArrayList;

    .line 105
    .line 106
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 107
    .line 108
    .line 109
    if-eqz v0, :cond_3

    .line 110
    .line 111
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 116
    .line 117
    .line 118
    move-result v6

    .line 119
    if-eqz v6, :cond_3

    .line 120
    .line 121
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    check-cast v6, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 126
    .line 127
    new-instance v7, Ljava/io/File;

    .line 128
    .line 129
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->getPath()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    invoke-direct {v7, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-interface {v1, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_3
    new-instance v0, Ljava/io/File;

    .line 141
    .line 142
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    new-instance v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/d;

    .line 146
    .line 147
    invoke-direct {v6, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/d;-><init>(Ljava/util/List;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0, v6}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    array-length v6, v0

    .line 155
    const/4 v7, 0x0

    .line 156
    :goto_1
    if-ge v7, v6, :cond_5

    .line 157
    .line 158
    aget-object v8, v0, v7

    .line 159
    .line 160
    invoke-static {v5, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isCueExists(Ljava/util/List;Ljava/io/File;)Z

    .line 161
    .line 162
    .line 163
    move-result v9

    .line 164
    if-nez v9, :cond_4

    .line 165
    .line 166
    invoke-interface {v3, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    :cond_4
    add-int/lit8 v7, v7, 0x1

    .line 170
    .line 171
    goto :goto_1

    .line 172
    :cond_5
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;)Ljava/util/List;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-virtual {v3, v1}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;)Ljava/util/List;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-interface {v4, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 189
    .line 190
    .line 191
    invoke-interface {v4, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 192
    .line 193
    .line 194
    const-string v3, "file_list"

    .line 195
    .line 196
    invoke-interface {p2, v3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    const-string v0, "dir_list"

    .line 200
    .line 201
    invoke-interface {p2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    const-string v0, "everything"

    .line 205
    .line 206
    invoke-interface {p2, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 210
    .line 211
    invoke-direct {v0, p0, v2, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Ljava/lang/String;Ljava/util/Map;)V

    .line 212
    .line 213
    .line 214
    invoke-direct {p0, p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-direct {p0, p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache2:Ljava/util/Map;

    .line 221
    .line 222
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    const/16 v1, 0x1e

    .line 227
    .line 228
    if-le p1, v1, :cond_6

    .line 229
    .line 230
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache2:Ljava/util/Map;

    .line 231
    .line 232
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 233
    .line 234
    .line 235
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mFilterModeCache2:Ljava/util/Map;

    .line 236
    .line 237
    invoke-interface {p1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->printCache()V

    .line 241
    .line 242
    .line 243
    :cond_7
    return-object p2
.end method

.method public loadFileList(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;)Ljava/util/Map;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;>;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 6
    .line 7
    .line 8
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->showHidden()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const-string v4, "meta_path"

    .line 17
    .line 18
    invoke-virtual {v0, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    check-cast v4, Ljava/lang/String;

    .line 23
    .line 24
    if-nez v4, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 27
    .line 28
    .line 29
    const-string v4, "meta_path"

    .line 30
    .line 31
    invoke-virtual {v0, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    move-object v4, v0

    .line 36
    check-cast v4, Ljava/lang/String;

    .line 37
    .line 38
    :cond_0
    if-nez v4, :cond_1

    .line 39
    .line 40
    const-string v0, "tag-n loadFileList failed because path is null;"

    .line 41
    .line 42
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    new-instance v0, Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    return-object v0

    .line 51
    :cond_1
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->ignoreCache()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    iget-object v5, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingPath:Ljava/util/List;

    .line 56
    .line 57
    monitor-enter v5

    .line 58
    if-nez v0, :cond_4

    .line 59
    .line 60
    :try_start_0
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 61
    .line 62
    invoke-virtual {v0, v4}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 67
    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    invoke-direct {v1, v2, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-direct {v1, v2, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->fileDatas:Ljava/util/Map;

    .line 77
    .line 78
    monitor-exit v5

    .line 79
    return-object v0

    .line 80
    :catchall_0
    move-exception v0

    .line 81
    goto/16 :goto_a

    .line 82
    .line 83
    :cond_2
    :goto_0
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingPath:Ljava/util/List;

    .line 84
    .line 85
    invoke-interface {v0, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    if-eqz v0, :cond_4

    .line 90
    .line 91
    :try_start_1
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingPath:Ljava/util/List;

    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :catch_0
    move-exception v0

    .line 98
    :try_start_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 99
    .line 100
    .line 101
    :goto_1
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 102
    .line 103
    invoke-virtual {v0, v4}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 108
    .line 109
    if-eqz v0, :cond_3

    .line 110
    .line 111
    invoke-direct {v1, v2, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-direct {v1, v2, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->fileDatas:Ljava/util/Map;

    .line 118
    .line 119
    monitor-exit v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 120
    return-object v0

    .line 121
    :cond_3
    :try_start_3
    sget-wide v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->LOADIND_RETRY_WAIT_TIME:J

    .line 122
    .line 123
    invoke-static {v6, v7}, Ljava/lang/Thread;->sleep(J)V
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :catch_1
    move-exception v0

    .line 128
    :try_start_4
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_4
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingPath:Ljava/util/List;

    .line 133
    .line 134
    invoke-interface {v0, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-nez v0, :cond_5

    .line 139
    .line 140
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingPath:Ljava/util/List;

    .line 141
    .line 142
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    :cond_5
    monitor-exit v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 146
    new-instance v0, Ljava/io/File;

    .line 147
    .line 148
    invoke-direct {v0, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    new-instance v5, Ljava/util/HashMap;

    .line 152
    .line 153
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 154
    .line 155
    .line 156
    new-instance v6, Ljava/util/ArrayList;

    .line 157
    .line 158
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 159
    .line 160
    .line 161
    new-instance v7, Ljava/util/ArrayList;

    .line 162
    .line 163
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 164
    .line 165
    .line 166
    new-instance v8, Ljava/util/ArrayList;

    .line 167
    .line 168
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 169
    .line 170
    .line 171
    new-instance v9, Ljava/util/ArrayList;

    .line 172
    .line 173
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 174
    .line 175
    .line 176
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 177
    .line 178
    .line 179
    :try_start_5
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 180
    .line 181
    .line 182
    move-result v10

    .line 183
    if-eqz v10, :cond_12

    .line 184
    .line 185
    invoke-virtual {v0}, Ljava/io/File;->canRead()Z

    .line 186
    .line 187
    .line 188
    move-result v10

    .line 189
    if-nez v10, :cond_6

    .line 190
    .line 191
    goto/16 :goto_8

    .line 192
    .line 193
    :cond_6
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 194
    .line 195
    .line 196
    move-result-object v0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    .line 197
    if-eqz v0, :cond_c

    .line 198
    .line 199
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 200
    .line 201
    .line 202
    move-result v11

    .line 203
    array-length v12, v0

    .line 204
    const/4 v13, 0x0

    .line 205
    :goto_2
    if-ge v13, v12, :cond_c

    .line 206
    .line 207
    aget-object v14, v0, v13

    .line 208
    .line 209
    iget-object v15, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isSdMount:Ljava/lang/String;

    .line 210
    .line 211
    if-eqz v15, :cond_8

    .line 212
    .line 213
    invoke-virtual {v4, v15}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 214
    .line 215
    .line 216
    move-result v15

    .line 217
    if-eqz v15, :cond_8

    .line 218
    .line 219
    const-string v14, "tag-n loadAudioInfo listFile path is mounted"

    .line 220
    .line 221
    invoke-static {v14}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    :cond_7
    :goto_3
    move-object/from16 v16, v0

    .line 225
    .line 226
    move/from16 v17, v3

    .line 227
    .line 228
    goto :goto_4

    .line 229
    :cond_8
    invoke-virtual {v14}, Ljava/io/File;->isHidden()Z

    .line 230
    .line 231
    .line 232
    move-result v15

    .line 233
    if-eqz v15, :cond_9

    .line 234
    .line 235
    if-nez v3, :cond_9

    .line 236
    .line 237
    goto :goto_3

    .line 238
    :cond_9
    invoke-virtual {v14}, Ljava/io/File;->isDirectory()Z

    .line 239
    .line 240
    .line 241
    move-result v15

    .line 242
    if-eqz v15, :cond_a

    .line 243
    .line 244
    invoke-direct {v1, v14, v11}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isAllowedDir(Ljava/io/File;Z)Z

    .line 245
    .line 246
    .line 247
    move-result v15

    .line 248
    if-eqz v15, :cond_7

    .line 249
    .line 250
    invoke-interface {v6, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    goto :goto_3

    .line 254
    :cond_a
    invoke-virtual {v14}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v15

    .line 258
    invoke-static {v15}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v15

    .line 262
    invoke-virtual {v15}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v15

    .line 266
    sget-object v10, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sMediaFileFilter:Ljava/io/FilenameFilter;

    .line 267
    .line 268
    move-object/from16 v16, v0

    .line 269
    .line 270
    invoke-virtual {v14}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    move/from16 v17, v3

    .line 275
    .line 276
    invoke-virtual {v14}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    invoke-interface {v10, v0, v3}, Ljava/io/FilenameFilter;->accept(Ljava/io/File;Ljava/lang/String;)Z

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    if-eqz v0, :cond_b

    .line 285
    .line 286
    invoke-interface {v7, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    const-string v0, "cue"

    .line 290
    .line 291
    invoke-virtual {v0, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v0

    .line 295
    if-eqz v0, :cond_b

    .line 296
    .line 297
    invoke-virtual {v14}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    invoke-interface {v9, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    :cond_b
    :goto_4
    add-int/lit8 v13, v13, 0x1

    .line 305
    .line 306
    move-object/from16 v0, v16

    .line 307
    .line 308
    move/from16 v3, v17

    .line 309
    .line 310
    goto :goto_2

    .line 311
    :cond_c
    new-instance v0, Ljava/util/ArrayList;

    .line 312
    .line 313
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 314
    .line 315
    .line 316
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 317
    .line 318
    .line 319
    move-result-object v3

    .line 320
    :cond_d
    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 321
    .line 322
    .line 323
    move-result v10

    .line 324
    if-eqz v10, :cond_e

    .line 325
    .line 326
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v10

    .line 330
    check-cast v10, Ljava/io/File;

    .line 331
    .line 332
    invoke-static {v9, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isCueExists(Ljava/util/List;Ljava/io/File;)Z

    .line 333
    .line 334
    .line 335
    move-result v11

    .line 336
    if-eqz v11, :cond_d

    .line 337
    .line 338
    invoke-interface {v0, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    goto :goto_5

    .line 342
    :cond_e
    invoke-interface {v7, v0}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 343
    .line 344
    .line 345
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    invoke-virtual {v0, v7}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;)Ljava/util/List;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 354
    .line 355
    .line 356
    move-result-object v3

    .line 357
    invoke-virtual {v3, v6}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;)Ljava/util/List;

    .line 358
    .line 359
    .line 360
    move-result-object v3

    .line 361
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 362
    .line 363
    .line 364
    move-result-object v6

    .line 365
    const-string v7, "show_subdirectory_audio"

    .line 366
    .line 367
    invoke-virtual {v6, v7}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 368
    .line 369
    .line 370
    move-result-object v6

    .line 371
    check-cast v6, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    .line 372
    .line 373
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 374
    .line 375
    .line 376
    move-result-object v7

    .line 377
    const-string v9, "order_by_last_modified_time"

    .line 378
    .line 379
    invoke-virtual {v7, v9}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 380
    .line 381
    .line 382
    move-result-object v7

    .line 383
    const/4 v9, 0x1

    .line 384
    if-eqz v6, :cond_f

    .line 385
    .line 386
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v6

    .line 390
    check-cast v6, Ljava/lang/Integer;

    .line 391
    .line 392
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 393
    .line 394
    .line 395
    move-result v6

    .line 396
    if-ne v6, v9, :cond_f

    .line 397
    .line 398
    const/4 v6, 0x1

    .line 399
    goto :goto_6

    .line 400
    :cond_f
    const/4 v6, 0x0

    .line 401
    :goto_6
    if-eqz v7, :cond_10

    .line 402
    .line 403
    const/4 v10, 0x1

    .line 404
    goto :goto_7

    .line 405
    :cond_10
    const/4 v10, 0x0

    .line 406
    :goto_7
    if-eqz v6, :cond_11

    .line 407
    .line 408
    const-string v6, "FileIoManager"

    .line 409
    .line 410
    const-string v7, "Load the files for the subfolders."

    .line 411
    .line 412
    invoke-static {v6, v7}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 413
    .line 414
    .line 415
    invoke-direct {v1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getSubDirectoryFile(Ljava/util/List;)Ljava/util/List;

    .line 416
    .line 417
    .line 418
    move-result-object v6

    .line 419
    invoke-interface {v0, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 420
    .line 421
    .line 422
    if-eqz v10, :cond_11

    .line 423
    .line 424
    const-string v6, "FileIoManager"

    .line 425
    .line 426
    const-string v7, "Start sorting by file last modification time."

    .line 427
    .line 428
    invoke-static {v6, v7}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 429
    .line 430
    .line 431
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sortFileByLastModifited(Ljava/util/List;)Ljava/util/List;

    .line 432
    .line 433
    .line 434
    move-result-object v6

    .line 435
    const-string v7, "FileIoManager"

    .line 436
    .line 437
    const-string v9, "Sort completed."

    .line 438
    .line 439
    invoke-static {v7, v9}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 440
    .line 441
    .line 442
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 443
    .line 444
    .line 445
    invoke-interface {v0, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 446
    .line 447
    .line 448
    :cond_11
    invoke-interface {v8, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 449
    .line 450
    .line 451
    invoke-interface {v8, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 452
    .line 453
    .line 454
    const-string v6, "file_list"

    .line 455
    .line 456
    invoke-interface {v5, v6, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    const-string v0, "dir_list"

    .line 460
    .line 461
    invoke-interface {v5, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 462
    .line 463
    .line 464
    const-string v0, "everything"

    .line 465
    .line 466
    invoke-interface {v5, v0, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 467
    .line 468
    .line 469
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 470
    .line 471
    invoke-direct {v0, v1, v4, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Ljava/lang/String;Ljava/util/Map;)V

    .line 472
    .line 473
    .line 474
    invoke-direct {v1, v2, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 475
    .line 476
    .line 477
    invoke-direct {v1, v2, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 478
    .line 479
    .line 480
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 481
    .line 482
    invoke-virtual {v2, v4, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingPath:Ljava/util/List;

    .line 486
    .line 487
    monitor-enter v2

    .line 488
    :try_start_6
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingPath:Ljava/util/List;

    .line 489
    .line 490
    invoke-interface {v0, v4}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingPath:Ljava/util/List;

    .line 494
    .line 495
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 496
    .line 497
    .line 498
    monitor-exit v2

    .line 499
    return-object v5

    .line 500
    :catchall_1
    move-exception v0

    .line 501
    monitor-exit v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 502
    throw v0

    .line 503
    :catch_2
    move-exception v0

    .line 504
    goto :goto_9

    .line 505
    :cond_12
    :goto_8
    :try_start_7
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingPath:Ljava/util/List;

    .line 506
    .line 507
    monitor-enter v2
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2

    .line 508
    :try_start_8
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingPath:Ljava/util/List;

    .line 509
    .line 510
    invoke-interface {v0, v4}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 511
    .line 512
    .line 513
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingPath:Ljava/util/List;

    .line 514
    .line 515
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 516
    .line 517
    .line 518
    monitor-exit v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 519
    :try_start_9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 520
    .line 521
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 522
    .line 523
    .line 524
    const-string v2, "loadFileList can\'t access "

    .line 525
    .line 526
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 527
    .line 528
    .line 529
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 530
    .line 531
    .line 532
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 533
    .line 534
    .line 535
    move-result-object v0

    .line 536
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 537
    .line 538
    .line 539
    new-instance v0, Ljava/util/HashMap;

    .line 540
    .line 541
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_2

    .line 542
    .line 543
    .line 544
    return-object v0

    .line 545
    :catchall_2
    move-exception v0

    .line 546
    :try_start_a
    monitor-exit v2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 547
    :try_start_b
    throw v0
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_2

    .line 548
    :goto_9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 549
    .line 550
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 551
    .line 552
    .line 553
    const-string v3, "###err->"

    .line 554
    .line 555
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 556
    .line 557
    .line 558
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object v0

    .line 562
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 563
    .line 564
    .line 565
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v0

    .line 569
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 570
    .line 571
    .line 572
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingPath:Ljava/util/List;

    .line 573
    .line 574
    monitor-enter v2

    .line 575
    :try_start_c
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingPath:Ljava/util/List;

    .line 576
    .line 577
    invoke-interface {v0, v4}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 578
    .line 579
    .line 580
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mLoadingPath:Ljava/util/List;

    .line 581
    .line 582
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 583
    .line 584
    .line 585
    monitor-exit v2
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 586
    new-instance v0, Ljava/util/HashMap;

    .line 587
    .line 588
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 589
    .line 590
    .line 591
    return-object v0

    .line 592
    :catchall_3
    move-exception v0

    .line 593
    :try_start_d
    monitor-exit v2
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_3

    .line 594
    throw v0

    .line 595
    :goto_a
    :try_start_e
    monitor-exit v5
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    .line 596
    throw v0
.end method

.method public loadFileList2(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;)Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;>;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->loadFileList2(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Ljava/util/Map;

    move-result-object p1

    return-object p1
.end method

.method public loadFileList2(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Ljava/util/Map;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;>;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    .line 2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 3
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v2

    .line 4
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->showHidden()Z

    move-result v3

    .line 5
    const-string v4, "meta_path"

    invoke-virtual {v2, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    if-nez v5, :cond_0

    .line 6
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 7
    invoke-virtual {v2, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Ljava/lang/String;

    :cond_0
    if-nez v5, :cond_1

    .line 8
    const-string v0, "tag-n loadFileList failed because path is null;"

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 9
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    return-object v0

    .line 10
    :cond_1
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;->ignoreCache()Z

    move-result v2

    if-nez v2, :cond_2

    .line 11
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache2:Ljava/util/Map;

    invoke-interface {v2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    if-eqz v2, :cond_2

    .line 12
    invoke-direct {v1, v0, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 13
    invoke-direct {v1, v0, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 14
    iget-object v0, v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->fileDatas:Ljava/util/Map;

    return-object v0

    .line 15
    :cond_2
    new-instance v2, Ljava/io/File;

    invoke-direct {v2, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 16
    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 17
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 18
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 19
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 20
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 21
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 22
    :try_start_0
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    move-result v10

    if-nez v10, :cond_3

    .line 23
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache2:Ljava/util/Map;

    invoke-interface {v0, v5}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "loadFileList can\'t access "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 25
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    return-object v0

    :catch_0
    move-exception v0

    goto/16 :goto_4

    .line 26
    :cond_3
    invoke-virtual {v2}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v2, :cond_a

    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    move-result v10

    .line 28
    array-length v11, v2

    const/4 v12, 0x0

    :goto_0
    if-ge v12, v11, :cond_a

    aget-object v13, v2, v12

    if-eqz p3, :cond_4

    .line 29
    invoke-interface/range {p3 .. p3}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;->isCanceled()Z

    move-result v14

    if-eqz v14, :cond_4

    .line 30
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache2:Ljava/util/Map;

    invoke-interface {v0, v5}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    return-object v0

    .line 32
    :cond_4
    iget-object v14, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isSdMount:Ljava/lang/String;

    if-eqz v14, :cond_6

    invoke-virtual {v5, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v14

    if-eqz v14, :cond_6

    .line 33
    const-string v13, "tag-n loadAudioInfo listFile path is mounted"

    invoke-static {v13}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    :cond_5
    :goto_1
    move-object/from16 v16, v2

    move/from16 v17, v3

    goto :goto_2

    .line 34
    :cond_6
    invoke-virtual {v13}, Ljava/io/File;->isHidden()Z

    move-result v14

    if-eqz v14, :cond_7

    if-nez v3, :cond_7

    goto :goto_1

    .line 35
    :cond_7
    invoke-virtual {v13}, Ljava/io/File;->isDirectory()Z

    move-result v14

    if-eqz v14, :cond_8

    .line 36
    invoke-direct {v1, v13, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isAllowedDir(Ljava/io/File;Z)Z

    move-result v14

    if-eqz v14, :cond_5

    .line 37
    invoke-interface {v6, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 38
    :cond_8
    invoke-virtual {v13}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v14

    invoke-static {v14}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    .line 39
    invoke-virtual {v14}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v14

    .line 40
    sget-object v15, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sMediaFileFilter:Ljava/io/FilenameFilter;

    move-object/from16 v16, v2

    invoke-virtual {v13}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v2

    move/from16 v17, v3

    invoke-virtual {v13}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v15, v2, v3}, Ljava/io/FilenameFilter;->accept(Ljava/io/File;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_9

    .line 41
    invoke-interface {v7, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 42
    const-string v2, "cue"

    invoke-virtual {v2, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_9

    .line 43
    invoke-virtual {v13}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v9, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_9
    :goto_2
    add-int/lit8 v12, v12, 0x1

    move-object/from16 v2, v16

    move/from16 v3, v17

    goto :goto_0

    .line 44
    :cond_a
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 45
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_b
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/io/File;

    if-eqz p3, :cond_c

    .line 46
    invoke-interface/range {p3 .. p3}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;->isCanceled()Z

    move-result v11

    if-eqz v11, :cond_c

    .line 47
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache2:Ljava/util/Map;

    invoke-interface {v0, v5}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    return-object v0

    .line 49
    :cond_c
    invoke-static {v9, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isCueExists(Ljava/util/List;Ljava/io/File;)Z

    move-result v11

    if-eqz v11, :cond_b

    .line 50
    invoke-interface {v2, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 51
    :cond_d
    invoke-interface {v7, v2}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 52
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    move-result-object v2

    invoke-virtual {v2, v7}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    .line 53
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    move-result-object v3

    invoke-virtual {v3, v6}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;)Ljava/util/List;

    move-result-object v3

    .line 54
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object v6

    const-string v7, "order_by_last_modified_time"

    invoke-virtual {v6, v7}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    move-result-object v6

    .line 55
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object v7

    const-string v9, "show_subdirectory_audio"

    invoke-virtual {v7, v9}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    move-result-object v7

    check-cast v7, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    if-eqz v7, :cond_e

    .line 56
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Integer;

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    const/4 v9, 0x1

    if-ne v7, v9, :cond_e

    .line 57
    invoke-direct {v1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getSubDirectoryFile(Ljava/util/List;)Ljava/util/List;

    move-result-object v7

    invoke-interface {v2, v7}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_e
    if-eqz v6, :cond_f

    .line 58
    const-string v6, "Start sorting by file last modification time."

    const-string v7, "FileIoManager"

    invoke-static {v7, v6}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 59
    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sortFileByLastModifited(Ljava/util/List;)Ljava/util/List;

    move-result-object v6

    .line 60
    const-string v9, "Sort completed."

    invoke-static {v7, v9}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 61
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 62
    invoke-interface {v2, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 63
    :cond_f
    invoke-interface {v8, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 64
    invoke-interface {v8, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 65
    const-string v6, "file_list"

    invoke-interface {v4, v6, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    const-string v2, "dir_list"

    invoke-interface {v4, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    const-string v2, "everything"

    invoke-interface {v4, v2, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_11

    .line 69
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    invoke-direct {v2, v1, v5, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Ljava/lang/String;Ljava/util/Map;)V

    .line 70
    invoke-direct {v1, v0, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureFolderObserver(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 71
    invoke-direct {v1, v0, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->ensureClientPath(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Ljava/lang/String;)V

    .line 72
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache2:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v0

    const/16 v3, 0x1e

    if-le v0, v3, :cond_10

    .line 73
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache2:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 74
    :cond_10
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache2:Ljava/util/Map;

    invoke-interface {v0, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_11
    return-object v4

    .line 75
    :goto_4
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "###err->"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 76
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache2:Ljava/util/Map;

    invoke-interface {v0, v5}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    return-object v0
.end method

.method public moveFileSync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->copyOrMoveFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)Z

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public readData(Ljava/io/File;)Ljava/lang/StringBuilder;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Ljava/io/InputStreamReader;

    .line 3
    .line 4
    new-instance v2, Ljava/io/FileInputStream;

    .line 5
    .line 6
    invoke-direct {v2, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 10
    .line 11
    .line 12
    const/16 p1, 0x400

    .line 13
    .line 14
    :try_start_1
    new-array p1, p1, [C

    .line 15
    .line 16
    new-instance v2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    :goto_0
    invoke-virtual {v1, p1}, Ljava/io/Reader;->read([C)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    const/4 v4, -0x1

    .line 26
    if-eq v3, v4, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append([C)Ljava/lang/StringBuilder;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    move-object v0, v1

    .line 34
    goto :goto_4

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_2

    .line 37
    :cond_0
    :try_start_2
    invoke-virtual {v1}, Ljava/io/InputStreamReader;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :catch_1
    move-exception p1

    .line 42
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    :goto_1
    return-object v2

    .line 46
    :catchall_1
    move-exception p1

    .line 47
    goto :goto_4

    .line 48
    :catch_2
    move-exception p1

    .line 49
    move-object v1, v0

    .line 50
    :goto_2
    :try_start_3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 51
    .line 52
    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    :try_start_4
    invoke-virtual {v1}, Ljava/io/InputStreamReader;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 56
    .line 57
    .line 58
    goto :goto_3

    .line 59
    :catch_3
    move-exception p1

    .line 60
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    :cond_1
    :goto_3
    return-object v0

    .line 64
    :goto_4
    if-eqz v0, :cond_2

    .line 65
    .line 66
    :try_start_5
    invoke-virtual {v0}, Ljava/io/InputStreamReader;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 67
    .line 68
    .line 69
    goto :goto_5

    .line 70
    :catch_4
    move-exception v0

    .line 71
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    :goto_5
    throw p1
.end method

.method public registerClient(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;)V
    .locals 2

    .line 1
    const-string v0, "tag-n registerClient "

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mClients:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mExtraData:Ljava/util/Map;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public renameFileSync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/lang/String;)Z
    .locals 4

    .line 1
    const-string v0, "meta_path"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/String;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    move-object v1, p1

    .line 19
    check-cast v1, Ljava/lang/String;

    .line 20
    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    return p1

    .line 25
    :cond_1
    new-instance v0, Ljava/io/File;

    .line 26
    .line 27
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v2, Ljava/io/File;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-direct {v2, v3, p2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {v3}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v1, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_2

    .line 52
    .line 53
    invoke-virtual {v0, v2}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    return p1

    .line 58
    :cond_2
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mUseSAF:Z

    .line 59
    .line 60
    const/4 v3, 0x1

    .line 61
    if-nez v1, :cond_3

    .line 62
    .line 63
    invoke-virtual {v0, v2}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_3

    .line 68
    .line 69
    return v3

    .line 70
    :cond_3
    iput-boolean v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mUseSAF:Z

    .line 71
    .line 72
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRxFilePermission:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 73
    .line 74
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-direct {v2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->requestSync(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    iget v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->resultCode:I

    .line 88
    .line 89
    if-nez v1, :cond_4

    .line 90
    .line 91
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    .line 100
    .line 101
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->fileUri:Landroid/net/Uri;

    .line 102
    .line 103
    invoke-static {v1, v2, p2}, Landroid/provider/DocumentsContract;->renameDocument(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 104
    .line 105
    .line 106
    move-result-object p2
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 107
    goto :goto_0

    .line 108
    :catch_0
    move-exception p2

    .line 109
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 110
    .line 111
    .line 112
    const/4 p2, 0x0

    .line 113
    :goto_0
    if-eqz p2, :cond_4

    .line 114
    .line 115
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mH:Landroid/os/Handler;

    .line 116
    .line 117
    iget-object p2, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->file:Ljava/io/File;

    .line 118
    .line 119
    invoke-virtual {p2}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    invoke-virtual {p1, v3, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 128
    .line 129
    .line 130
    return v3

    .line 131
    :cond_4
    return p1
.end method

.method public requestSDCardPermissionForSAF(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestSAFCallback;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRxFilePermission:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->requestSync(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->resultCode:I

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 17
    .line 18
    const-string v1, "tag-n debug 2-27 Request Success !"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 25
    .line 26
    const-string v1, "tag-n debug 2-27 Request Error !"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->resultCode:I

    .line 32
    .line 33
    if-nez p1, :cond_1

    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/4 p1, 0x0

    .line 38
    :goto_1
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestSAFCallback;->callback(Z)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public setActivity(Landroid/app/Activity;)V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sActivity:Landroid/app/Activity;

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw p1
.end method

.method public setCueFileEncoding(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$ICueFileEncoding;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->cueFileEncoding:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$ICueFileEncoding;

    .line 2
    .line 3
    return-void
.end method

.method public setEnsureDialog(Landroid/app/Dialog;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mEnsureDialog:Landroid/app/Dialog;

    const/4 v0, 0x1

    .line 2
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 3
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mTv_Ensure:Landroid/widget/TextView;

    .line 4
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mTv_Cancel:Landroid/widget/TextView;

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sActivity:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget v0, Lcom/auraudio/music/smartplayer/R$string;->tips:I

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p5, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sActivity:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget p5, Lcom/auraudio/music/smartplayer/R$string;->grant_authorization:I

    invoke-virtual {p1, p5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    .line 7
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sActivity:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget p2, Lcom/auraudio/music/smartplayer/R$string;->select:I

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->sActivity:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget p2, Lcom/auraudio/music/smartplayer/R$string;->cancle:I

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p4, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public setEnsureDialog(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;)V
    .locals 0

    .line 10
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mGetEnsureDialogCallback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;

    return-void
.end method

.method public unregisterClient(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;)V
    .locals 3

    .line 1
    const-string v0, "tag-n unregisterClient"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mClients:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mExtraData:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mPath2Observer:Ljava/util/HashMap;

    .line 22
    .line 23
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;->path:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;

    .line 30
    .line 31
    if-nez v1, :cond_0

    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->removeClient(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->mClients:Ljava/util/List;

    .line 38
    .line 39
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-nez p1, :cond_1

    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mCache:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;

    .line 46
    .line 47
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;->path:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {p1, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-nez p1, :cond_1

    .line 54
    .line 55
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mPath2Observer:Ljava/util/HashMap;

    .line 56
    .line 57
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;->path:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1}, Landroid/os/FileObserver;->stopWatching()V

    .line 63
    .line 64
    .line 65
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->printClient()V

    .line 66
    .line 67
    .line 68
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->printObserver()V

    .line 69
    .line 70
    .line 71
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->printCache()V

    .line 72
    .line 73
    .line 74
    :cond_1
    return-void
.end method

.method public updateAll()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mH:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public updatePathList(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/io/File;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mH:Landroid/os/Handler;

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v1, v2, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void
.end method
