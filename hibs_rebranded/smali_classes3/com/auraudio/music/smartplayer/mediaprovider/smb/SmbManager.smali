.class public Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;,
        Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;,
        Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;,
        Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SearchIpThread;,
        Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$OnSmbDevicesChangedListener;,
        Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;,
        Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;
    }
.end annotation


# static fields
.field public static SMB_DEVICE:Ljava/lang/String; = "smb_device"

.field public static SMB_START_STRING:Ljava/lang/String; = "smb://"

.field private static final TAG:Ljava/lang/String; = "SmbManager"

.field private static executor:Ljava/util/concurrent/ExecutorService;

.field private static onSmbDevicesChangedListener:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$OnSmbDevicesChangedListener;

.field private static sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;


# instance fields
.field private IpCount:Ljava/util/concurrent/atomic/AtomicInteger;

.field private mAudioCache:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mContext:Landroid/content/Context;

.field private mCurrentLoadFileUrl:Ljava/lang/String;

.field private mDevicePool:Ljava/util/concurrent/ExecutorService;

.field private mFileCache:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;>;>;"
        }
    .end annotation
.end field

.field private mFilePool:Ljava/util/concurrent/ExecutorService;

.field private mIsScaning:Z

.field private mLoadingPath:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mManagerFileListCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

.field private mManagerLoginCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

.field private mNetTool:Lcom/auraudio/music/smartplayer/utils/PingTool;

.field private mRootPath:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;

.field private mSmbController:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;

.field private mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

.field private mSmbDeviceNames:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mSmbDeviceSearchCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;

.field private mSmbJcifsController:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;

.field private mSmbJcifsNgController:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;

.field private mSmbSmbjRpcController:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;

.field private mTrackCache:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;>;"
        }
    .end annotation
.end field

.field private mType_Plugin:Ljava/lang/String;

.field private mUserFileListCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

.field private mUserLoginCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->executor:Ljava/util/concurrent/ExecutorService;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>()V
    .locals 3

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
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mLoadingPath:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Landroid/util/LruCache;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mFileCache:Landroid/util/LruCache;

    .line 18
    .line 19
    new-instance v0, Landroid/util/LruCache;

    .line 20
    .line 21
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mAudioCache:Landroid/util/LruCache;

    .line 25
    .line 26
    new-instance v0, Landroid/util/LruCache;

    .line 27
    .line 28
    const/4 v2, 0x5

    .line 29
    invoke-direct {v0, v2}, Landroid/util/LruCache;-><init>(I)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mTrackCache:Landroid/util/LruCache;

    .line 33
    .line 34
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-direct {v0, v2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->IpCount:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 41
    .line 42
    iput-boolean v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mIsScaning:Z

    .line 43
    .line 44
    invoke-static {v1}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mFilePool:Ljava/util/concurrent/ExecutorService;

    .line 49
    .line 50
    const-string v0, "type_smb_plugin_jcifs_ng"

    .line 51
    .line 52
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mType_Plugin:Ljava/lang/String;

    .line 53
    .line 54
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 55
    .line 56
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbDeviceNames:Ljava/util/Map;

    .line 60
    .line 61
    const-string v0, ""

    .line 62
    .line 63
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mCurrentLoadFileUrl:Ljava/lang/String;

    .line 64
    .line 65
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mContext:Landroid/content/Context;

    .line 70
    .line 71
    new-instance v1, Lcom/auraudio/music/smartplayer/utils/PingTool;

    .line 72
    .line 73
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/utils/PingTool;-><init>(Landroid/content/Context;)V

    .line 74
    .line 75
    .line 76
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mNetTool:Lcom/auraudio/music/smartplayer/utils/PingTool;

    .line 77
    .line 78
    return-void
.end method

.method public static SmbDevice2SmbString(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/net/smb/SmbDevice;",
            ">;)",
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
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/hiby/music/sdk/net/smb/SmbDevice;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-object v0
.end method

.method public static synthetic a(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->lambda$loadAudioInfo2$0(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->updatesSmbDevices(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/util/concurrent/atomic/AtomicInteger;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->IpCount:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mUserFileListCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbDeviceSearchCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbDeviceNames:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Lcom/hiby/music/sdk/net/smb/SmbDevice;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mUserLoginCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mCurrentLoadFileUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Landroid/util/LruCache;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mFileCache:Landroid/util/LruCache;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mLoadingPath:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method private checkCacheValid(Ljava/util/Map;Ljava/lang/String;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;>;",
            "Ljava/lang/String;",
            ")Z"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    return v0

    .line 12
    :cond_1
    const-string v1, "everything"

    .line 13
    .line 14
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Ljava/util/List;

    .line 19
    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-lez v1, :cond_2

    .line 27
    .line 28
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getRootName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    const/4 p1, 0x0

    .line 40
    :goto_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_3

    .line 45
    .line 46
    return v0

    .line 47
    :cond_3
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-nez p1, :cond_4

    .line 52
    .line 53
    return v0

    .line 54
    :cond_4
    const/4 p1, 0x1

    .line 55
    return p1
.end method

.method private clearAllMemory()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mLoadingPath:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mFileCache:Landroid/util/LruCache;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mAudioCache:Landroid/util/LruCache;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mTrackCache:Landroid/util/LruCache;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static createSmbUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->SMB_START_STRING:Ljava/lang/String;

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
    const-string p1, ":"

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p1, "@"

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p0, "/"

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method public static deleteSmbDevice(JLjava/lang/String;)Z
    .locals 2

    .line 10
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    move-result-object v0

    invoke-virtual {v0, p0, p1, p2}, Lcom/hiby/music/sdk/DatabaseImpl;->deleteSmbDevice(JLjava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_0

    .line 11
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->onSmbDevicesChangedListener:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$OnSmbDevicesChangedListener;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$OnSmbDevicesChangedListener;->onChanged()V

    :cond_0
    if-eqz p0, :cond_3

    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;

    move-result-object p1

    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;->getServerItems(Landroid/content/Context;)Ljava/util/List;

    move-result-object p1

    .line 13
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;

    move-result-object p1

    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p2

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager;->deleteServerItem(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V

    :cond_3
    return p0
.end method

.method public static deleteSmbDevice(Landroid/content/Context;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Z
    .locals 6

    .line 1
    iget-wide v0, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->id:J

    iget-object v2, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->deleteSmbDevice(JLjava/lang/String;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    .line 2
    :cond_0
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->loadSmbDevices(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 4
    invoke-virtual {v3, p1, v1}, Lcom/hiby/music/sdk/net/smb/SmbDevice;->equals(Lcom/hiby/music/sdk/net/smb/SmbDevice;Z)Z

    move-result v5

    if-eqz v5, :cond_1

    .line 5
    invoke-interface {v0, v3}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 6
    iput-boolean v4, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->isSave:Z

    .line 7
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->SmbDevice2SmbString(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v0

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->SMB_DEVICE:Ljava/lang/String;

    invoke-virtual {v0, v2, p1, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setSringArray2(Ljava/lang/String;Ljava/util/List;Landroid/content/Context;)V

    .line 9
    sget-object p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->onSmbDevicesChangedListener:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$OnSmbDevicesChangedListener;

    if-eqz p0, :cond_2

    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$OnSmbDevicesChangedListener;->onChanged()V

    :cond_2
    return v1

    :cond_3
    return v4
.end method

.method private fix(Lcom/hiby/music/sdk/MediaInfo;LLb/P;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->length:I

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 3
    :cond_0
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    if-nez v0, :cond_2

    if-nez p2, :cond_1

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mContext:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget v1, Lcom/auraudio/music/smartplayer/R$string;->unknow_media_name:I

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    goto :goto_0

    .line 5
    :cond_1
    invoke-virtual {p2}, LLb/P;->getName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 6
    :cond_2
    :goto_0
    invoke-virtual {p2}, LLb/P;->length()J

    move-result-wide v0

    iput-wide v0, p1, Lcom/hiby/music/sdk/MediaInfo;->size:J

    :cond_3
    return-object p1
.end method

.method private fix(Lcom/hiby/music/sdk/MediaInfo;Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    if-eqz p1, :cond_3

    .line 7
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->length:I

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 8
    :cond_0
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    if-nez v0, :cond_2

    if-nez p2, :cond_1

    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mContext:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget v1, Lcom/auraudio/music/smartplayer/R$string;->unknow_media_name:I

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    goto :goto_0

    .line 10
    :cond_1
    invoke-virtual {p2}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->getName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 11
    :cond_2
    :goto_0
    invoke-virtual {p2}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->getLength()J

    move-result-wide v0

    iput-wide v0, p1, Lcom/hiby/music/sdk/MediaInfo;->size:J

    :cond_3
    return-object p1
.end method

.method private generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;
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
    const/4 v10, 0x0

    .line 11
    const/4 v11, 0x0

    .line 12
    move-object v0, v14

    .line 13
    move-object/from16 v1, p1

    .line 14
    .line 15
    move-object/from16 v2, p2

    .line 16
    .line 17
    move-object/from16 v6, p3

    .line 18
    .line 19
    move-object/from16 v9, p4

    .line 20
    .line 21
    invoke-direct/range {v0 .. v13}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;IILjava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-object v14
.end method

.method private generateUriList(Ljava/util/List;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;)",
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
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v3, "[common]"

    .line 19
    .line 20
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 28
    .line 29
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getPath()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    add-int/lit8 v1, v1, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-object v0
.end method

.method private getFileListCallback()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mManagerFileListCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mManagerFileListCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mManagerFileListCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 13
    .line 14
    return-object v0
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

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
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 27
    .line 28
    return-object v0
.end method

.method private getJcifsController()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbJcifsController:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbJcifsController:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbJcifsController:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsController;

    .line 13
    .line 14
    return-object v0
.end method

.method private getJcifsNgController()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbJcifsNgController:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbJcifsNgController:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbJcifsNgController:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbJcifsNgController;

    .line 13
    .line 14
    return-object v0
.end method

.method private getLoginCallback()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mManagerLoginCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$1;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mManagerLoginCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mManagerLoginCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

    .line 13
    .line 14
    return-object v0
.end method

.method private getSmbSmbjRpcController()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbSmbjRpcController:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbSmbjRpcController:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbSmbjRpcController:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbSmbjRpcController;

    .line 13
    .line 14
    return-object v0
.end method

.method private synthetic lambda$loadAudioInfo2$0(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public static loadSmbDevices()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/net/smb/SmbDevice;",
            ">;"
        }
    .end annotation

    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hiby/music/sdk/DatabaseImpl;->loadSmbDevices()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public static loadSmbDevices(Landroid/content/Context;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/net/smb/SmbDevice;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->SMB_DEVICE:Ljava/lang/String;

    invoke-virtual {v1, v2, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getSringArray2(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    move-result-object v1

    .line 3
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 4
    const-string v3, ""

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {v2}, Lcom/hiby/music/sdk/net/smb/SmbDevice;->toSmbDevice(Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/SmbDevice;

    move-result-object v2

    .line 6
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 7
    :cond_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    if-eqz v1, :cond_3

    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 9
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    move-result-object v2

    invoke-virtual {v2, v1}, Lcom/hiby/music/sdk/DatabaseImpl;->saveSmbFav(Lcom/hiby/music/sdk/net/smb/SmbDevice;)V

    goto :goto_1

    .line 10
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->SMB_DEVICE:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setSringArray2(Ljava/lang/String;Ljava/util/List;Landroid/content/Context;)V

    .line 11
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->loadSmbDevices()Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static processSmbFileUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string p0, "["

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v1, "Domain"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v1, "="

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string p1, "]"

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v2, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v0, "UserName"

    .line 48
    .line 49
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    new-instance v0, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string p2, "Password"

    .line 77
    .line 78
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    new-instance p3, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    const-string p2, "PluginType"

    .line 106
    .line 107
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    new-instance p3, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const-string p0, "Port"

    .line 135
    .line 136
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {p3, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    return-object p0
.end method

.method public static removeCredentialsString(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->getRealSmbPath(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private resetAll()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->stopSearch()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->IpCount:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbDeviceNames:Ljava/util/Map;

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mIsScaning:Z

    .line 17
    .line 18
    return-void
.end method

.method public static saveSmbDevice(JLcom/hiby/music/sdk/net/smb/SmbDevice;)V
    .locals 1

    if-nez p2, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    move-result-object v0

    invoke-virtual {v0, p0, p1, p2}, Lcom/hiby/music/sdk/DatabaseImpl;->saveSmbDevice(JLcom/hiby/music/sdk/net/smb/SmbDevice;)Z

    move-result p0

    if-eqz p0, :cond_1

    .line 3
    sget-object p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->onSmbDevicesChangedListener:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$OnSmbDevicesChangedListener;

    if-eqz p0, :cond_1

    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$OnSmbDevicesChangedListener;->onChanged()V

    :cond_1
    return-void
.end method

.method public static saveSmbDevice(Landroid/content/Context;Lcom/hiby/music/sdk/net/smb/SmbDevice;)V
    .locals 2

    .line 1
    iget-wide v0, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->id:J

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->saveSmbDevice(JLcom/hiby/music/sdk/net/smb/SmbDevice;)V

    return-void
.end method

.method public static setOnSmbDevicesChangedListener(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$OnSmbDevicesChangedListener;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->onSmbDevicesChangedListener:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$OnSmbDevicesChangedListener;

    .line 2
    .line 3
    return-void
.end method

.method private updatesSmbDevices(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbDeviceNames:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbDeviceSearchCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbDeviceNames:Ljava/util/Map;

    .line 11
    .line 12
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;->onResponse(Ljava/util/Map;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method


# virtual methods
.method public checkSambaLogin(Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mIsScaning:Z

    .line 3
    .line 4
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mUserLoginCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getController()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getLoginCallback()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    invoke-interface {p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;->login(Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public createRootPath(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string p1, "|"

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbDevice:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/hiby/music/sdk/net/smb/SmbjFileUrlProcessor;->getRootPath(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 34
    .line 35
    invoke-direct {v0, p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;

    .line 39
    .line 40
    invoke-direct {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mRootPath:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 p1, 0x0

    .line 47
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mRootPath:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;

    .line 48
    .line 49
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mRootPath:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;

    .line 50
    .line 51
    return-object p1
.end method

.method public dismissProgress()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbDeviceSearchCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbDeviceNames:Ljava/util/Map;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;->onDismissProgress(Ljava/util/Map;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public fileterCredentialsString(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->removeCredentialsString(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getController()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getPluginTypeInSP(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    const-string v1, "type_smb_plugin_jcifs_ng"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getSmbSmbjRpcController()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbController:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getJcifsNgController()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbController:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;

    .line 30
    .line 31
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbController:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;

    .line 32
    .line 33
    return-object v0
.end method

.method public getCurrentSmbDevice()Lcom/hiby/music/sdk/net/smb/SmbDevice;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getController()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;->getCurrentDevice()Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public getFileUrl(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getController()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;->getRootFileUrl(Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public getLastDevices()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbDeviceNames:Ljava/util/Map;

    .line 4
    .line 5
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public getPluginTypeInSP(Landroid/content/Context;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "sp_key_smb_plugin_type"

    .line 6
    .line 7
    const-string v2, "type_smb_plugin_smbj_rpc"

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public getRootPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mRootPath:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSmbFile(Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/HiBySmbFile;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getController()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;->getSmbFile(Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/HiBySmbFile;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public isScanning()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mIsScaning:Z

    .line 2
    .line 3
    return v0
.end method

.method public loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    move-result-object p1

    return-object p1
.end method

.method public loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 31

    move-object/from16 v1, p0

    .line 2
    const-string v2, " audio file failed."

    const-string v3, "Get cue "

    .line 3
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;

    .line 4
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;->realPath()Ljava/lang/String;

    move-result-object v4

    .line 5
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "###mediaPath->"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    const/4 v5, 0x0

    if-nez v4, :cond_0

    .line 6
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v5, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->isDirectory()Z

    move-result v6

    if-eqz v6, :cond_1

    .line 8
    iget-object v7, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mAudioCache:Landroid/util/LruCache;

    invoke-virtual {v7, v4}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    if-eqz v7, :cond_1

    return-object v7

    .line 9
    :cond_1
    const-string v7, "file_list"

    const-string v8, "no file list found for path : "

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-eqz v6, :cond_3

    .line 10
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v0, v4}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    if-nez v0, :cond_2

    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 12
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v5, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 13
    :cond_2
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/List;

    .line 14
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v8

    .line 15
    const-string v11, "dir_list"

    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    move v11, v8

    move-object v8, v7

    move v7, v0

    goto/16 :goto_0

    .line 16
    :cond_3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;->realPath()Ljava/lang/String;

    move-result-object v0

    .line 18
    iget-object v11, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v11, v0}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/Map;

    if-nez v11, :cond_4

    .line 19
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v11

    sub-int/2addr v11, v10

    invoke-virtual {v0, v9, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    .line 20
    iget-object v11, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v11, v0}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/Map;

    if-nez v11, :cond_4

    .line 21
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 22
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v5, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 23
    :cond_4
    invoke-interface {v11, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    .line 24
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "###cache file_list->"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 25
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 26
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 27
    invoke-virtual {v8}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getPath()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->getRealSmbPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    .line 28
    invoke-virtual {v11, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_5

    .line 29
    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    :cond_6
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v8

    move v11, v8

    move-object v8, v7

    const/4 v7, 0x0

    .line 31
    :goto_0
    invoke-direct {v1, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->generateUriList(Ljava/util/List;)Ljava/util/List;

    move-result-object v12

    .line 32
    new-instance v13, Landroid/util/SparseArray;

    invoke-direct {v13}, Landroid/util/SparseArray;-><init>()V

    .line 33
    new-instance v14, Landroid/util/SparseArray;

    invoke-direct {v14}, Landroid/util/SparseArray;-><init>()V

    move-object v0, v5

    const/4 v15, 0x0

    :goto_1
    if-ge v15, v11, :cond_30

    if-eqz p2, :cond_7

    .line 34
    invoke-interface/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;->isCanceled()Z

    move-result v16

    if-eqz v16, :cond_7

    .line 35
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v5, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 36
    :cond_7
    invoke-interface {v8, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 37
    invoke-interface {v12, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v5, v17

    check-cast v5, Ljava/lang/String;

    .line 38
    invoke-virtual/range {v16 .. v16}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getName()Ljava/lang/String;

    move-result-object v17

    invoke-static/range {v17 .. v17}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileNameNoExt(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    move-object/from16 v17, v8

    .line 39
    invoke-static {v5}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 40
    invoke-virtual/range {v16 .. v16}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getEmbeddedCueString()Ljava/lang/String;

    move-result-object v19

    .line 41
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v20

    move/from16 v21, v11

    const-string v11, "[Domain"

    move-object/from16 v22, v12

    const-string v12, "/"

    if-nez v20, :cond_16

    move-object/from16 v20, v4

    const-string v4, "m3u"

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_9

    const-string v4, "m3u8"

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_8

    goto :goto_3

    :cond_8
    move-object/from16 v24, v0

    move-object/from16 v25, v2

    :goto_2
    move/from16 v23, v6

    move-object/from16 v26, v11

    goto/16 :goto_13

    .line 42
    :cond_9
    :goto_3
    iget-object v4, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v16 .. v16}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getPath()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v8}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    if-eqz v4, :cond_b

    .line 43
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    move v8, v9

    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_a

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v11, v8, 0x1

    .line 44
    invoke-virtual {v14, v8, v10}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v8, v11

    goto :goto_4

    :cond_a
    add-int v5, v7, v15

    .line 45
    new-instance v10, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v10, v9, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v5, v10}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move-object/from16 v27, v3

    move/from16 v23, v6

    move v9, v8

    move-object v3, v13

    :goto_5
    const/4 v8, 0x1

    goto/16 :goto_3b

    .line 46
    :cond_b
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 47
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    move-result-object v8

    invoke-virtual/range {v16 .. v16}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getPath()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v8, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getSmbFile(Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/HiBySmbFile;

    move-result-object v8
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_9
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 48
    const-string v10, "404"

    if-eqz v8, :cond_13

    move/from16 v23, v6

    .line 49
    :try_start_1
    invoke-virtual {v8}, Lcom/hiby/music/sdk/net/smb/HiBySmbFile;->getInputStream()Ljava/io/InputStream;

    move-result-object v6
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_8
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    if-eqz v6, :cond_12

    move-object/from16 v24, v0

    .line 50
    :try_start_2
    new-instance v0, Ljava/io/BufferedInputStream;

    invoke-direct {v0, v6}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    const/16 v6, 0xc8

    invoke-static {v0, v6}, Lvd/b;->f(Ljava/io/InputStream;I)Ljava/lang/String;

    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_7
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 51
    :try_start_3
    invoke-virtual {v8}, Lcom/hiby/music/sdk/net/smb/HiBySmbFile;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_6

    :catchall_0
    move-exception v0

    move-object v5, v8

    goto/16 :goto_f

    .line 52
    :catch_0
    :goto_6
    :try_start_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    move-result-object v6
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_7
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    move-object/from16 v19, v8

    :try_start_5
    invoke-virtual/range {v16 .. v16}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getPath()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getSmbFile(Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/HiBySmbFile;

    move-result-object v8
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    if-eqz v8, :cond_11

    .line 53
    :try_start_6
    invoke-virtual {v8}, Lcom/hiby/music/sdk/net/smb/HiBySmbFile;->getInputStream()Ljava/io/InputStream;

    move-result-object v6

    .line 54
    new-instance v10, Ljava/io/InputStreamReader;

    invoke-direct {v10, v6, v0}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 55
    new-instance v0, Ljava/io/BufferedReader;

    invoke-direct {v0, v10}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    move v6, v9

    .line 56
    :goto_7
    :try_start_7
    invoke-virtual {v0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v10

    if-eqz v10, :cond_10

    move-object/from16 v19, v0

    .line 57
    invoke-virtual {v10}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    move-object/from16 v25, v2

    :try_start_8
    const-string v2, "#"

    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_c

    move-object/from16 v0, v19

    move-object/from16 v2, v25

    goto :goto_7

    .line 58
    :cond_c
    const-string v0, "\\\\"

    invoke-virtual {v10, v0, v12}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 59
    invoke-virtual {v0, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_d

    goto :goto_9

    .line 60
    :cond_d
    const-string v2, "."

    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_e

    .line 61
    const-string v2, "./"

    .line 62
    invoke-virtual {v0, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v2

    add-int/lit8 v2, v2, 0x2

    .line 63
    invoke-virtual {v0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    .line 64
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual/range {v16 .. v16}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getPath()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lcom/auraudio/music/smartplayer/utils/Util;->getParentPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_9

    :catch_1
    :goto_8
    nop

    goto/16 :goto_10

    .line 65
    :cond_e
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual/range {v16 .. v16}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getPath()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lcom/auraudio/music/smartplayer/utils/Util;->getParentPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 66
    :goto_9
    invoke-virtual {v0, v12}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    .line 67
    array-length v10, v2

    const/16 v18, 0x1

    add-int/lit8 v10, v10, -0x1

    if-ltz v10, :cond_f

    array-length v10, v2

    add-int/lit8 v10, v10, -0x1

    goto :goto_a

    :cond_f
    const/4 v10, 0x0

    :goto_a
    aget-object v2, v2, v10

    .line 68
    invoke-virtual {v5, v11}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v10

    invoke-virtual {v5, v10}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v10

    move-object/from16 v26, v11

    .line 69
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 70
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v10

    sget-object v11, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-direct {v1, v10, v0, v2, v11}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object v0

    .line 71
    invoke-interface {v4, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    invoke-virtual {v14, v6, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    add-int/lit8 v6, v6, 0x1

    move-object/from16 v0, v19

    move-object/from16 v2, v25

    move-object/from16 v11, v26

    goto/16 :goto_7

    :catch_2
    move-object/from16 v25, v2

    goto :goto_8

    :cond_10
    move-object/from16 v25, v2

    .line 73
    invoke-virtual {v8}, Lcom/hiby/music/sdk/net/smb/HiBySmbFile;->close()V

    add-int v0, v7, v15

    .line 74
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v2, v9, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v0, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 75
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v16 .. v16}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getPath()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v4}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_b
    move v9, v6

    goto/16 :goto_11

    :catch_3
    move-object/from16 v25, v2

    :catch_4
    :goto_c
    nop

    move v6, v9

    goto :goto_10

    :cond_11
    move-object/from16 v25, v2

    .line 76
    :try_start_9
    new-instance v0, Ljava/lang/Exception;

    invoke-direct {v0, v10}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_4
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    :catchall_1
    move-exception v0

    :goto_d
    move-object/from16 v5, v19

    goto :goto_f

    :catch_5
    move-object/from16 v25, v2

    :catch_6
    nop

    move v6, v9

    move-object/from16 v8, v19

    goto :goto_10

    :catchall_2
    move-exception v0

    move-object/from16 v19, v8

    goto :goto_d

    :catch_7
    :goto_e
    move-object/from16 v25, v2

    move-object/from16 v19, v8

    goto :goto_c

    :cond_12
    move-object/from16 v24, v0

    move-object/from16 v25, v2

    move-object/from16 v19, v8

    .line 77
    :try_start_a
    new-instance v0, Ljava/lang/Exception;

    const-string v2, "500"

    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    :catch_8
    move-object/from16 v24, v0

    goto :goto_e

    :cond_13
    move-object/from16 v24, v0

    move-object/from16 v25, v2

    move/from16 v23, v6

    move-object/from16 v19, v8

    .line 78
    new-instance v0, Ljava/lang/Exception;

    invoke-direct {v0, v10}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_6
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    :catchall_3
    move-exception v0

    const/4 v5, 0x0

    goto :goto_f

    :catch_9
    move-object/from16 v24, v0

    move-object/from16 v25, v2

    move/from16 v23, v6

    nop

    move v6, v9

    const/4 v8, 0x0

    goto :goto_10

    :goto_f
    if-eqz v5, :cond_14

    .line 79
    invoke-virtual {v5}, Lcom/hiby/music/sdk/net/smb/HiBySmbFile;->close()V

    :cond_14
    add-int/2addr v7, v15

    .line 80
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v2, v9, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v7, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 81
    throw v0

    :goto_10
    if-eqz v8, :cond_15

    .line 82
    invoke-virtual {v8}, Lcom/hiby/music/sdk/net/smb/HiBySmbFile;->close()V

    :cond_15
    add-int v0, v7, v15

    .line 83
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v2, v9, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v0, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_b

    :goto_11
    move-object/from16 v27, v3

    :goto_12
    move-object v3, v13

    move-object/from16 v0, v24

    move-object/from16 v2, v25

    goto/16 :goto_5

    :cond_16
    move-object/from16 v24, v0

    move-object/from16 v25, v2

    move-object/from16 v20, v4

    goto/16 :goto_2

    .line 84
    :goto_13
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const-string v2, "[common]"

    if-nez v0, :cond_1c

    const-string v0, "iso"

    invoke-virtual {v8, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1c

    .line 85
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v16 .. v16}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getPath()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_18

    .line 86
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    move v4, v9

    :goto_14
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_17

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v6, v4, 0x1

    .line 87
    invoke-virtual {v14, v4, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v4, v6

    goto :goto_14

    :cond_17
    add-int v2, v7, v15

    .line 88
    new-instance v5, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v5, v9, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v2, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :goto_15
    move-object/from16 v27, v3

    move v9, v4

    goto :goto_12

    .line 89
    :cond_18
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v0

    invoke-interface {v0, v5}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    .line 90
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    if-nez v0, :cond_19

    add-int v0, v7, v15

    .line 91
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v2, v9, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v0, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_11

    .line 92
    :cond_19
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v5, v9

    :goto_16
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/hiby/music/sdk/MediaInfo;

    .line 93
    iget-object v8, v6, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    invoke-virtual {v8, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v8

    if-nez v8, :cond_1a

    .line 94
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v10, v6, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    iput-object v8, v6, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 95
    :cond_1a
    new-instance v8, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v10

    invoke-direct {v8, v6, v10}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 96
    invoke-interface {v4, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 97
    invoke-virtual {v14, v5, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_16

    :cond_1b
    add-int v0, v7, v15

    .line 98
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v2, v9, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v0, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 99
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v16 .. v16}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getPath()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v4}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v27, v3

    move v9, v5

    goto/16 :goto_12

    .line 100
    :cond_1c
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const-string v4, "cue"

    if-nez v0, :cond_1d

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1e

    :cond_1d
    invoke-static/range {v19 .. v19}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2f

    .line 101
    :cond_1e
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v16 .. v16}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getPath()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_20

    .line 102
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    move v4, v9

    :goto_17
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v6, v4, 0x1

    .line 103
    invoke-virtual {v14, v4, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v4, v6

    goto :goto_17

    :cond_1f
    add-int v2, v7, v15

    .line 104
    new-instance v5, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v5, v9, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v2, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto/16 :goto_15

    .line 105
    :cond_20
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 106
    const-string v10, ""

    const/16 v0, 0x8

    .line 107
    :try_start_b
    invoke-virtual {v5, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    .line 108
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v27
    :try_end_b
    .catch Ljava/io/FileNotFoundException; {:try_start_b .. :try_end_b} :catch_2d
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_2c
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    if-nez v27, :cond_21

    :try_start_c
    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_21

    .line 109
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "###cue path->"

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 110
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getCueSheetFromSmb(Ljava/lang/String;)Lvd/c;

    move-result-object v4
    :try_end_c
    .catch Ljava/io/FileNotFoundException; {:try_start_c .. :try_end_c} :catch_b
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_a
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    goto :goto_1e

    :catchall_4
    move-exception v0

    move-object v3, v13

    :goto_18
    const/4 v4, 0x0

    :goto_19
    const/4 v5, 0x0

    goto/16 :goto_3a

    :catch_a
    move-exception v0

    move-object/from16 v27, v3

    move v12, v9

    move-object v3, v13

    move-object/from16 v2, v25

    :goto_1a
    const/4 v4, 0x0

    const/4 v5, 0x0

    :goto_1b
    const/4 v8, 0x1

    goto/16 :goto_37

    :catch_b
    move-exception v0

    move-object/from16 v27, v3

    move v12, v9

    move-object v3, v13

    move-object/from16 v2, v25

    :goto_1c
    const/4 v4, 0x0

    const/4 v5, 0x0

    :goto_1d
    const/4 v8, 0x1

    goto/16 :goto_39

    .line 111
    :cond_21
    :try_start_d
    invoke-static/range {v19 .. v19}, Lvd/b;->p(Ljava/lang/String;)Lvd/c;

    move-result-object v4
    :try_end_d
    .catch Ljava/io/FileNotFoundException; {:try_start_d .. :try_end_d} :catch_2d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_2c
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    :goto_1e
    if-eqz v4, :cond_22

    .line 112
    :try_start_e
    invoke-virtual {v4}, Lvd/c;->c()Ljava/util/List;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_23

    :cond_22
    move-object/from16 v27, v3

    move-object/from16 v28, v10

    move-object v3, v13

    move-object/from16 v2, v25

    goto/16 :goto_2f

    .line 113
    :cond_23
    invoke-static {v4, v0}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getCueAudioFileFromSmb2(Lvd/c;Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;

    move-result-object v8
    :try_end_e
    .catch Ljava/io/FileNotFoundException; {:try_start_e .. :try_end_e} :catch_23
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_22
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    if-nez v8, :cond_25

    .line 114
    :try_start_f
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_f
    .catch Ljava/io/FileNotFoundException; {:try_start_f .. :try_end_f} :catch_f
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_e
    .catchall {:try_start_f .. :try_end_f} :catchall_5

    move-object/from16 v12, v25

    :try_start_10
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 115
    invoke-virtual {v4}, Lvd/c;->h()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_24

    .line 116
    invoke-virtual {v4}, Lvd/c;->h()Ljava/util/List;

    move-result-object v0

    const/4 v2, 0x0

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lvd/j;

    if-eqz v0, :cond_24

    .line 117
    invoke-virtual {v0}, Lvd/j;->b()Ljava/lang/String;

    move-result-object v0

    .line 118
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v10

    goto :goto_22

    :catchall_5
    move-exception v0

    move-object v5, v8

    move-object v3, v13

    :goto_1f
    const/4 v4, 0x0

    goto/16 :goto_3a

    :catch_c
    move-exception v0

    :goto_20
    move-object/from16 v27, v3

    move-object v5, v8

    move-object v2, v12

    move-object v3, v13

    const/4 v4, 0x0

    const/4 v8, 0x1

    move v12, v9

    goto/16 :goto_37

    :catch_d
    move-exception v0

    :goto_21
    move-object/from16 v27, v3

    move-object v5, v8

    move-object v2, v12

    move-object v3, v13

    const/4 v4, 0x0

    const/4 v8, 0x1

    move v12, v9

    goto/16 :goto_39

    .line 119
    :cond_24
    :goto_22
    new-instance v0, Ljava/io/FileNotFoundException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_10
    .catch Ljava/io/FileNotFoundException; {:try_start_10 .. :try_end_10} :catch_d
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_c
    .catchall {:try_start_10 .. :try_end_10} :catchall_5

    :catch_e
    move-exception v0

    move-object/from16 v12, v25

    goto :goto_20

    :catch_f
    move-exception v0

    move-object/from16 v12, v25

    goto :goto_21

    :cond_25
    move-object/from16 v12, v25

    .line 120
    :try_start_11
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->getSourceUri()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 121
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v2

    invoke-interface {v2, v0}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    move-result-object v2

    if-eqz v2, :cond_29

    .line 122
    invoke-virtual {v4}, Lvd/c;->c()Ljava/util/List;

    move-result-object v19

    invoke-interface/range {v19 .. v19}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v19
    :try_end_11
    .catch Ljava/io/FileNotFoundException; {:try_start_11 .. :try_end_11} :catch_1f
    .catch Ljava/io/IOException; {:try_start_11 .. :try_end_11} :catch_1e
    .catchall {:try_start_11 .. :try_end_11} :catchall_c

    move-object/from16 v27, v3

    move-object/from16 v28, v10

    move-object/from16 v26, v12

    const/4 v3, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x1

    move v12, v9

    :goto_23
    :try_start_12
    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->hasNext()Z

    move-result v29
    :try_end_12
    .catch Ljava/io/FileNotFoundException; {:try_start_12 .. :try_end_12} :catch_1d
    .catch Ljava/io/IOException; {:try_start_12 .. :try_end_12} :catch_1c
    .catchall {:try_start_12 .. :try_end_12} :catchall_c

    if-eqz v29, :cond_27

    :try_start_13
    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lvd/p;
    :try_end_13
    .catch Ljava/io/FileNotFoundException; {:try_start_13 .. :try_end_13} :catch_15
    .catch Ljava/io/IOException; {:try_start_13 .. :try_end_13} :catch_14
    .catchall {:try_start_13 .. :try_end_13} :catchall_8

    move-object/from16 v29, v13

    .line 123
    :try_start_14
    new-instance v13, Lcom/hiby/music/sdk/MediaInfo;

    invoke-direct {v13}, Lcom/hiby/music/sdk/MediaInfo;-><init>()V
    :try_end_14
    .catch Ljava/io/FileNotFoundException; {:try_start_14 .. :try_end_14} :catch_13
    .catch Ljava/io/IOException; {:try_start_14 .. :try_end_14} :catch_12
    .catchall {:try_start_14 .. :try_end_14} :catchall_7

    move/from16 v30, v9

    .line 124
    :try_start_15
    invoke-virtual {v3}, Lvd/p;->m()Ljava/lang/String;

    move-result-object v9

    iput-object v9, v13, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 125
    invoke-virtual {v4}, Lvd/c;->n()Ljava/lang/String;

    move-result-object v9

    iput-object v9, v13, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 126
    invoke-virtual {v4}, Lvd/c;->l()Ljava/lang/String;

    move-result-object v9

    iput-object v9, v13, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 127
    iput-object v0, v13, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 128
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getStartLocationOfCueTrack(Lvd/p;)I

    move-result v3

    iput v3, v13, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    const/4 v9, 0x1

    .line 129
    iput v9, v13, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 130
    iput-object v5, v13, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    add-int/lit8 v9, v11, 0x1

    .line 131
    iput v11, v13, Lcom/hiby/music/sdk/MediaInfo;->index:I

    if-eqz v10, :cond_26

    .line 132
    invoke-virtual {v10}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    move-result v11

    sub-int/2addr v3, v11

    invoke-virtual {v10, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->setDuration(I)V

    goto :goto_26

    :catchall_6
    move-exception v0

    move-object v5, v8

    move-object/from16 v3, v29

    move/from16 v9, v30

    goto/16 :goto_1f

    :catch_10
    move-exception v0

    move-object v5, v8

    move-object/from16 v2, v26

    move-object/from16 v10, v28

    move-object/from16 v3, v29

    move/from16 v9, v30

    :goto_24
    const/4 v4, 0x0

    goto/16 :goto_1b

    :catch_11
    move-exception v0

    move-object v5, v8

    move-object/from16 v2, v26

    move-object/from16 v10, v28

    move-object/from16 v3, v29

    move/from16 v9, v30

    :goto_25
    const/4 v4, 0x0

    goto/16 :goto_1d

    .line 133
    :cond_26
    :goto_26
    invoke-direct {v1, v13, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->fix(Lcom/hiby/music/sdk/MediaInfo;Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;)Lcom/hiby/music/sdk/MediaInfo;

    move-result-object v3

    .line 134
    new-instance v10, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v11

    invoke-direct {v10, v3, v11}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 135
    invoke-interface {v6, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 136
    invoke-virtual {v14, v12, v10}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_15
    .catch Ljava/io/FileNotFoundException; {:try_start_15 .. :try_end_15} :catch_11
    .catch Ljava/io/IOException; {:try_start_15 .. :try_end_15} :catch_10
    .catchall {:try_start_15 .. :try_end_15} :catchall_6

    add-int/lit8 v12, v12, 0x1

    move v11, v9

    move-object v3, v10

    move-object/from16 v13, v29

    move/from16 v9, v30

    goto/16 :goto_23

    :catchall_7
    move-exception v0

    move/from16 v30, v9

    :goto_27
    move-object v5, v8

    move-object/from16 v3, v29

    goto/16 :goto_1f

    :catch_12
    move-exception v0

    move/from16 v30, v9

    :goto_28
    move-object v5, v8

    move-object/from16 v2, v26

    move-object/from16 v10, v28

    move-object/from16 v3, v29

    goto :goto_24

    :catch_13
    move-exception v0

    move/from16 v30, v9

    :goto_29
    move-object v5, v8

    move-object/from16 v2, v26

    move-object/from16 v10, v28

    move-object/from16 v3, v29

    goto :goto_25

    :catchall_8
    move-exception v0

    move/from16 v30, v9

    move-object/from16 v29, v13

    goto :goto_27

    :catch_14
    move-exception v0

    move/from16 v30, v9

    move-object/from16 v29, v13

    goto :goto_28

    :catch_15
    move-exception v0

    move/from16 v30, v9

    move-object/from16 v29, v13

    goto :goto_29

    :cond_27
    move/from16 v30, v9

    move-object/from16 v29, v13

    .line 137
    :try_start_16
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "tag-n cue infoList size "

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v4

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V
    :try_end_16
    .catch Ljava/io/FileNotFoundException; {:try_start_16 .. :try_end_16} :catch_1b
    .catch Ljava/io/IOException; {:try_start_16 .. :try_end_16} :catch_1a
    .catchall {:try_start_16 .. :try_end_16} :catchall_b

    if-eqz v3, :cond_28

    .line 138
    :try_start_17
    iget v0, v2, Lcom/hiby/music/sdk/MediaInfo;->length:I

    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    move-result v2

    sub-int/2addr v0, v2

    invoke-virtual {v3, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->setDuration(I)V
    :try_end_17
    .catch Ljava/io/FileNotFoundException; {:try_start_17 .. :try_end_17} :catch_11
    .catch Ljava/io/IOException; {:try_start_17 .. :try_end_17} :catch_10
    .catchall {:try_start_17 .. :try_end_17} :catchall_6

    :cond_28
    add-int v0, v7, v15

    .line 139
    :try_start_18
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;
    :try_end_18
    .catch Ljava/io/FileNotFoundException; {:try_start_18 .. :try_end_18} :catch_1b
    .catch Ljava/io/IOException; {:try_start_18 .. :try_end_18} :catch_1a
    .catchall {:try_start_18 .. :try_end_18} :catchall_b

    move/from16 v9, v30

    :try_start_19
    invoke-direct {v2, v9, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V
    :try_end_19
    .catch Ljava/io/FileNotFoundException; {:try_start_19 .. :try_end_19} :catch_19
    .catch Ljava/io/IOException; {:try_start_19 .. :try_end_19} :catch_18
    .catchall {:try_start_19 .. :try_end_19} :catchall_a

    move-object/from16 v3, v29

    :try_start_1a
    invoke-virtual {v3, v0, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 140
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v16 .. v16}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getPath()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v6}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1a
    .catch Ljava/io/FileNotFoundException; {:try_start_1a .. :try_end_1a} :catch_17
    .catch Ljava/io/IOException; {:try_start_1a .. :try_end_1a} :catch_16
    .catchall {:try_start_1a .. :try_end_1a} :catchall_9

    .line 141
    invoke-virtual {v8}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->close()V

    move v9, v12

    move-object/from16 v0, v24

    move-object/from16 v2, v26

    goto/16 :goto_5

    :catchall_9
    move-exception v0

    :goto_2a
    move-object v5, v8

    goto/16 :goto_1f

    :catch_16
    move-exception v0

    :goto_2b
    move-object v5, v8

    :goto_2c
    move-object/from16 v2, v26

    move-object/from16 v10, v28

    goto/16 :goto_24

    :catch_17
    move-exception v0

    :goto_2d
    move-object v5, v8

    :goto_2e
    move-object/from16 v2, v26

    move-object/from16 v10, v28

    goto/16 :goto_25

    :catchall_a
    move-exception v0

    move-object/from16 v3, v29

    goto :goto_2a

    :catch_18
    move-exception v0

    move-object/from16 v3, v29

    goto :goto_2b

    :catch_19
    move-exception v0

    move-object/from16 v3, v29

    goto :goto_2d

    :catchall_b
    move-exception v0

    move-object/from16 v3, v29

    move/from16 v9, v30

    goto :goto_2a

    :catch_1a
    move-exception v0

    move-object/from16 v3, v29

    move/from16 v9, v30

    goto :goto_2b

    :catch_1b
    move-exception v0

    move-object/from16 v3, v29

    move/from16 v9, v30

    goto :goto_2d

    :catchall_c
    move-exception v0

    move-object v3, v13

    goto :goto_2a

    :catch_1c
    move-exception v0

    move-object v3, v13

    goto :goto_2b

    :catch_1d
    move-exception v0

    move-object v3, v13

    goto :goto_2d

    :catch_1e
    move-exception v0

    move-object/from16 v27, v3

    move-object/from16 v28, v10

    move-object/from16 v26, v12

    move-object v3, v13

    move-object v5, v8

    move v12, v9

    move-object/from16 v2, v26

    goto/16 :goto_24

    :catch_1f
    move-exception v0

    move-object/from16 v27, v3

    move-object/from16 v28, v10

    move-object/from16 v26, v12

    move-object v3, v13

    move-object v5, v8

    move v12, v9

    move-object/from16 v2, v26

    goto/16 :goto_25

    :cond_29
    move-object/from16 v27, v3

    move-object/from16 v28, v10

    move-object/from16 v26, v12

    move-object v3, v13

    .line 142
    :try_start_1b
    new-instance v2, Ljava/io/IOException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "AudioFile can\'t get meta for cue  "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_1b
    .catch Ljava/io/FileNotFoundException; {:try_start_1b .. :try_end_1b} :catch_21
    .catch Ljava/io/IOException; {:try_start_1b .. :try_end_1b} :catch_20
    .catchall {:try_start_1b .. :try_end_1b} :catchall_9

    :catch_20
    move-exception v0

    move-object v5, v8

    move v12, v9

    goto :goto_2c

    :catch_21
    move-exception v0

    move-object v5, v8

    move v12, v9

    goto :goto_2e

    :catch_22
    move-exception v0

    move-object/from16 v27, v3

    move-object/from16 v28, v10

    move-object v3, v13

    move-object/from16 v26, v25

    move v12, v9

    move-object/from16 v2, v26

    goto/16 :goto_1a

    :catch_23
    move-exception v0

    move-object/from16 v27, v3

    move-object/from16 v28, v10

    move-object v3, v13

    move-object/from16 v26, v25

    move v12, v9

    move-object/from16 v2, v26

    goto/16 :goto_1c

    .line 143
    :goto_2f
    :try_start_1c
    invoke-virtual {v0, v12}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v4
    :try_end_1c
    .catch Ljava/io/FileNotFoundException; {:try_start_1c .. :try_end_1c} :catch_2b
    .catch Ljava/io/IOException; {:try_start_1c .. :try_end_1c} :catch_2a
    .catchall {:try_start_1c .. :try_end_1c} :catchall_e

    const/4 v8, 0x1

    add-int/2addr v4, v8

    :try_start_1d
    invoke-virtual {v0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v10
    :try_end_1d
    .catch Ljava/io/FileNotFoundException; {:try_start_1d .. :try_end_1d} :catch_29
    .catch Ljava/io/IOException; {:try_start_1d .. :try_end_1d} :catch_28
    .catchall {:try_start_1d .. :try_end_1d} :catchall_e

    move-object/from16 v0, v26

    .line 144
    :try_start_1e
    invoke-virtual {v10, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_2a

    .line 145
    invoke-virtual {v10, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v0
    :try_end_1e
    .catch Ljava/io/FileNotFoundException; {:try_start_1e .. :try_end_1e} :catch_27
    .catch Ljava/io/IOException; {:try_start_1e .. :try_end_1e} :catch_26
    .catchall {:try_start_1e .. :try_end_1e} :catchall_e

    const/4 v4, 0x0

    :try_start_1f
    invoke-virtual {v10, v4, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    move-object v10, v0

    goto :goto_34

    :catchall_d
    move-exception v0

    goto/16 :goto_19

    :catch_24
    move-exception v0

    :goto_30
    move v12, v9

    :goto_31
    const/4 v5, 0x0

    goto :goto_37

    :catch_25
    move-exception v0

    :goto_32
    move v12, v9

    :goto_33
    const/4 v5, 0x0

    goto/16 :goto_39

    :catchall_e
    move-exception v0

    goto/16 :goto_18

    :catch_26
    move-exception v0

    const/4 v4, 0x0

    goto :goto_30

    :catch_27
    move-exception v0

    const/4 v4, 0x0

    goto :goto_32

    :cond_2a
    const/4 v4, 0x0

    .line 146
    :goto_34
    new-instance v0, Ljava/io/IOException;

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "Parse cue "

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " failed."

    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v0, v5}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_1f
    .catch Ljava/io/FileNotFoundException; {:try_start_1f .. :try_end_1f} :catch_25
    .catch Ljava/io/IOException; {:try_start_1f .. :try_end_1f} :catch_24
    .catchall {:try_start_1f .. :try_end_1f} :catchall_d

    :catch_28
    move-exception v0

    const/4 v4, 0x0

    :goto_35
    move v12, v9

    move-object/from16 v10, v28

    goto :goto_31

    :catch_29
    move-exception v0

    const/4 v4, 0x0

    :goto_36
    move v12, v9

    move-object/from16 v10, v28

    goto :goto_33

    :catch_2a
    move-exception v0

    const/4 v4, 0x0

    const/4 v8, 0x1

    goto :goto_35

    :catch_2b
    move-exception v0

    const/4 v4, 0x0

    const/4 v8, 0x1

    goto :goto_36

    :catch_2c
    move-exception v0

    move-object/from16 v27, v3

    move-object/from16 v28, v10

    move-object v3, v13

    move-object/from16 v2, v25

    const/4 v4, 0x0

    const/4 v8, 0x1

    goto :goto_30

    :catch_2d
    move-exception v0

    move-object/from16 v27, v3

    move-object/from16 v28, v10

    move-object v3, v13

    move-object/from16 v2, v25

    const/4 v4, 0x0

    const/4 v8, 0x1

    goto :goto_32

    .line 147
    :goto_37
    :try_start_20
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "###cue parse failed###"

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 148
    new-instance v11, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;

    new-instance v13, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$ParseException;

    invoke-direct {v13, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$ParseException;-><init>(Ljava/lang/Throwable;)V

    invoke-direct {v11, v13, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;-><init>(Ljava/lang/Throwable;Ljava/lang/Object;)V
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_f

    if-eqz v5, :cond_2b

    .line 149
    invoke-virtual {v5}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->close()V

    :cond_2b
    add-int v0, v7, v15

    .line 150
    new-instance v5, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v5, v9, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v3, v0, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move-object v0, v11

    :goto_38
    move v9, v12

    goto :goto_3b

    :catchall_f
    move-exception v0

    const/4 v4, -0x1

    goto :goto_3a

    :goto_39
    const/4 v11, -0x2

    .line 151
    :try_start_21
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "###cue audio file not found###"

    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 152
    new-instance v4, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;

    invoke-direct {v4, v0, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;-><init>(Ljava/lang/Throwable;Ljava/lang/Object;)V
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_10

    if-eqz v5, :cond_2c

    .line 153
    invoke-virtual {v5}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->close()V

    :cond_2c
    move-object v0, v4

    goto :goto_38

    :catchall_10
    move-exception v0

    const/4 v4, -0x2

    :goto_3a
    if-eqz v5, :cond_2d

    invoke-virtual {v5}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->close()V

    :cond_2d
    const/4 v2, -0x1

    if-ne v4, v2, :cond_2e

    add-int/2addr v7, v15

    .line 154
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v2, v9, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v3, v7, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 155
    :cond_2e
    throw v0

    :cond_2f
    move-object/from16 v27, v3

    move-object v3, v13

    move-object/from16 v2, v25

    const/4 v8, 0x1

    .line 156
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 157
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v4

    sget-object v6, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-direct {v1, v4, v5, v10, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object v4

    .line 158
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int v5, v7, v15

    .line 159
    new-instance v6, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v6, v9, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v3, v5, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 160
    invoke-virtual {v14, v9, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v9, v9, 0x1

    move-object/from16 v0, v24

    :goto_3b
    add-int/lit8 v15, v15, 0x1

    move-object v13, v3

    move-object/from16 v8, v17

    move-object/from16 v4, v20

    move/from16 v11, v21

    move-object/from16 v12, v22

    move/from16 v6, v23

    move-object/from16 v3, v27

    const/4 v5, 0x0

    const/4 v10, 0x1

    goto/16 :goto_1

    :cond_30
    move-object/from16 v24, v0

    move-object/from16 v20, v4

    move/from16 v23, v6

    move-object v3, v13

    .line 161
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    move-object/from16 v5, v24

    invoke-direct {v0, v3, v14, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;)V

    if-eqz v23, :cond_31

    .line 162
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mAudioCache:Landroid/util/LruCache;

    move-object/from16 v3, v20

    invoke-virtual {v2, v3, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_31
    return-object v0
.end method

.method public loadAudioInfo2(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;)Ljava/util/concurrent/Future;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;",
            ")",
            "Ljava/util/concurrent/Future<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->executor:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/d;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/d;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public loadFileList(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;->realPath()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const-string p1, "tag-n loadFileList failed because path is null;"

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->PATH_NULL:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;

    .line 19
    .line 20
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$4;

    .line 25
    .line 26
    invoke-direct {v2, p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$4;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQuery;->ignoreCache()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mLoadingPath:Ljava/util/List;

    .line 34
    .line 35
    monitor-enter p2

    .line 36
    if-nez p1, :cond_2

    .line 37
    .line 38
    :try_start_0
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mFileCache:Landroid/util/LruCache;

    .line 39
    .line 40
    invoke-virtual {v3, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Ljava/util/Map;

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;->rootName()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-direct {p0, v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->checkCacheValid(Ljava/util/Map;Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-eqz v3, :cond_1

    .line 55
    .line 56
    if-eqz v4, :cond_1

    .line 57
    .line 58
    const-string p1, "tag-n cache hit before wait."

    .line 59
    .line 60
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onSuccess(Ljava/util/Map;)V

    .line 64
    .line 65
    .line 66
    monitor-exit p2

    .line 67
    return-void

    .line 68
    :catchall_0
    move-exception p1

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mLoadingPath:Ljava/util/List;

    .line 71
    .line 72
    invoke-interface {v3, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    if-eqz v3, :cond_2

    .line 77
    .line 78
    :try_start_1
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mLoadingPath:Ljava/util/List;

    .line 79
    .line 80
    invoke-virtual {v3}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :catch_0
    move-exception v3

    .line 85
    :try_start_2
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 86
    .line 87
    .line 88
    :goto_0
    const-string v3, "tag-n wake up..."

    .line 89
    .line 90
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mFileCache:Landroid/util/LruCache;

    .line 94
    .line 95
    invoke-virtual {v3, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    check-cast v3, Ljava/util/Map;

    .line 100
    .line 101
    if-eqz v3, :cond_2

    .line 102
    .line 103
    const-string p1, "tag-n cache hit after wait."

    .line 104
    .line 105
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;->onSuccess(Ljava/util/Map;)V

    .line 109
    .line 110
    .line 111
    monitor-exit p2

    .line 112
    return-void

    .line 113
    :cond_2
    new-instance v3, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 116
    .line 117
    .line 118
    const-string v4, "tag-n cache miss or ignoreCache("

    .line 119
    .line 120
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    const-string p1, "),path:"

    .line 127
    .line 128
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mLoadingPath:Ljava/util/List;

    .line 142
    .line 143
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    monitor-exit p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 147
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;->rootName()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->loadSmbFileList(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :goto_1
    :try_start_3
    monitor-exit p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 156
    throw p1
.end method

.method public declared-synchronized loadSmbFileList(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mIsScaning:Z

    .line 4
    .line 5
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mCurrentLoadFileUrl:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mUserFileListCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getController()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getFileListCallback()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {p3, p1, p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$IController;->loadSmbFileList(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$FileListCallBack;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    monitor-exit p0

    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    monitor-exit p0

    .line 24
    throw p1
.end method

.method public readMemoryAccount(Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object v1, p2, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrAccount:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p2, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mUsrPassword:Ljava/lang/String;

    .line 8
    .line 9
    iget-boolean p2, p2, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mAutoLogin:Z

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p2, 0x0

    .line 13
    move-object v1, v0

    .line 14
    move-object v2, v1

    .line 15
    :goto_0
    const-string v3, "/"

    .line 16
    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-nez p2, :cond_1

    .line 24
    .line 25
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    if-nez p2, :cond_1

    .line 30
    .line 31
    new-instance p2, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->SMB_START_STRING:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v0, ":"

    .line 45
    .line 46
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v0, "@"

    .line 53
    .line 54
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->SMB_START_STRING:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    :goto_1
    return-object p1
.end method

.method public readMemoryDevice(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/hiby/music/sdk/net/smb/SmbDevice;
    .locals 14

    .line 1
    move-object v6, p1

    .line 2
    move-object v10, p0

    .line 3
    iget-object v0, v10, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->loadSmbDevices(Landroid/content/Context;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->loadSmbDevices()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_3

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 27
    .line 28
    iget-object v2, v1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 29
    .line 30
    move-object/from16 v3, p2

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    iget-object v2, v1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 39
    .line 40
    move-object/from16 v4, p3

    .line 41
    .line 42
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_0

    .line 47
    .line 48
    iget-object v2, v1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    .line 49
    .line 50
    const-string v5, ""

    .line 51
    .line 52
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_1

    .line 57
    .line 58
    iput-object v6, v1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    .line 59
    .line 60
    return-object v1

    .line 61
    :cond_1
    iget-object v2, v1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mDomain:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_0

    .line 68
    .line 69
    return-object v1

    .line 70
    :cond_2
    move-object/from16 v4, p3

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    move-object/from16 v3, p2

    .line 74
    .line 75
    move-object/from16 v4, p3

    .line 76
    .line 77
    new-instance v11, Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 78
    .line 79
    const-string v7, "445"

    .line 80
    .line 81
    const-wide/16 v8, 0x0

    .line 82
    .line 83
    const-string v5, ""

    .line 84
    .line 85
    const-string v12, ""

    .line 86
    .line 87
    const/4 v13, 0x0

    .line 88
    move-object v0, v11

    .line 89
    move-object/from16 v1, p2

    .line 90
    .line 91
    move-object/from16 v2, p3

    .line 92
    .line 93
    move-object v3, v5

    .line 94
    move-object v4, v12

    .line 95
    move v5, v13

    .line 96
    move-object v6, p1

    .line 97
    invoke-direct/range {v0 .. v9}, Lcom/hiby/music/sdk/net/smb/SmbDevice;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;J)V

    .line 98
    .line 99
    .line 100
    return-object v11
.end method

.method public savePluginTypeInSP(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "sp_key_smb_plugin_type"

    .line 6
    .line 7
    invoke-virtual {v0, v1, p2, p1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public search(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mSmbDeviceSearchCallback:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbDeviceSearchCallback;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->resetAll()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mDevicePool:Ljava/util/concurrent/ExecutorService;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    :cond_0
    const/16 p1, 0x54

    .line 14
    .line 15
    invoke-static {p1}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mDevicePool:Ljava/util/concurrent/ExecutorService;

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    :goto_0
    const/16 v0, 0xff

    .line 23
    .line 24
    if-gt p1, v0, :cond_1

    .line 25
    .line 26
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SearchIpThread;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mNetTool:Lcom/auraudio/music/smartplayer/utils/PingTool;

    .line 29
    .line 30
    invoke-direct {v0, p0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SearchIpThread;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;Lcom/auraudio/music/smartplayer/utils/PingTool;I)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mDevicePool:Ljava/util/concurrent/ExecutorService;

    .line 34
    .line 35
    invoke-interface {v1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 p1, p1, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    return-void
.end method

.method public stopSearch()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mDevicePool:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->mIsScaning:Z

    .line 10
    .line 11
    return-void
.end method
