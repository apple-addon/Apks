.class public Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;,
        Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;,
        Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;,
        Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;
    }
.end annotation


# static fields
.field private static final MEDIA_SERVER:Ljava/lang/String; = "MediaServer"

.field private static final TAG:Ljava/lang/String; = "DlnaManager"

.field private static isFirstTime:Z = true

.field private static sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;


# instance fields
.field private browseService:Lorg/teleal/cling/model/meta/Service;

.field private lastDlnaDevice:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;

.field private lastDlnaFileBrowse:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;

.field private lastUpdateAt:J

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

.field private mDlnaDeviceNames:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mDlnaDevices:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;",
            ">;"
        }
    .end annotation
.end field

.field private mDlnaServiceSearchCallback:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;

.field private mFileCache:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;",
            ">;>;>;"
        }
    .end annotation
.end field

.field private mLoadingPath:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mRootPath:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;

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

.field private registryListener:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;

.field private serviceConnection:Landroid/content/ServiceConnection;

.field private upnpService:Lorg/teleal/cling/android/AndroidUpnpService;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>()V
    .locals 2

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
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mLoadingPath:Ljava/util/List;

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
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mFileCache:Landroid/util/LruCache;

    .line 18
    .line 19
    new-instance v0, Landroid/util/LruCache;

    .line 20
    .line 21
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mAudioCache:Landroid/util/LruCache;

    .line 25
    .line 26
    new-instance v0, Landroid/util/LruCache;

    .line 27
    .line 28
    const/4 v1, 0x5

    .line 29
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mTrackCache:Landroid/util/LruCache;

    .line 33
    .line 34
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;

    .line 35
    .line 36
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->registryListener:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;

    .line 40
    .line 41
    new-instance v0, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mDlnaDevices:Ljava/util/List;

    .line 47
    .line 48
    new-instance v0, Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mDlnaDeviceNames:Ljava/util/List;

    .line 54
    .line 55
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$1;

    .line 56
    .line 57
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)V

    .line 58
    .line 59
    .line 60
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->serviceConnection:Landroid/content/ServiceConnection;

    .line 61
    .line 62
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mContext:Landroid/content/Context;

    .line 67
    .line 68
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Lorg/teleal/cling/android/AndroidUpnpService;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->upnpService:Lorg/teleal/cling/android/AndroidUpnpService;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;Lorg/teleal/cling/android/AndroidUpnpService;)Lorg/teleal/cling/android/AndroidUpnpService;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->upnpService:Lorg/teleal/cling/android/AndroidUpnpService;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mDlnaDevices:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mDlnaDeviceNames:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->registryListener:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DeviceListRegistryListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mDlnaServiceSearchCallback:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->updateFileList(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->checkPathSupport(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Landroid/util/LruCache;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mFileCache:Landroid/util/LruCache;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mLoadingPath:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method private checkPathSupport(Ljava/lang/String;)Z
    .locals 5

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
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    .line 20
    .line 21
    array-length v2, v0

    .line 22
    const/4 v3, 0x0

    .line 23
    :goto_0
    if-ge v3, v2, :cond_2

    .line 24
    .line 25
    aget-object v4, v0, v3

    .line 26
    .line 27
    invoke-virtual {p1, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    return v1
.end method

.method private clearAllMemory()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mLoadingPath:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mFileCache:Landroid/util/LruCache;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mAudioCache:Landroid/util/LruCache;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mTrackCache:Landroid/util/LruCache;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private createRootItem(Lorg/teleal/cling/model/meta/Service;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;
    .locals 2

    .line 1
    new-instance v0, Lorg/teleal/cling/support/model/container/Container;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/teleal/cling/support/model/container/Container;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "0"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lorg/teleal/cling/support/model/DIDLObject;->setId(Ljava/lang/String;)Lorg/teleal/cling/support/model/DIDLObject;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p2}, Lorg/teleal/cling/support/model/DIDLObject;->setTitle(Ljava/lang/String;)Lorg/teleal/cling/support/model/DIDLObject;

    .line 12
    .line 13
    .line 14
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-direct {p2, v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;-><init>(Lorg/teleal/cling/support/model/container/Container;Lorg/teleal/cling/model/meta/Service;Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;)V

    .line 18
    .line 19
    .line 20
    return-object p2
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
            "Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;",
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
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 28
    .line 29
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->fileUrl()Ljava/lang/String;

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

.method private getHttpEncoding(Ljava/lang/String;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {}, Lvd/b;->c()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/net/URL;

    .line 6
    .line 7
    invoke-direct {v1, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/net/HttpURLConnection;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v1, Ljava/io/BufferedInputStream;

    .line 21
    .line 22
    invoke-direct {v1, p1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 23
    .line 24
    .line 25
    const/16 p1, 0xc8

    .line 26
    .line 27
    invoke-static {v1, p1}, Lvd/b;->f(Ljava/io/InputStream;I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move-object v0, p1

    .line 35
    :goto_0
    return-object v0
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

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
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;

    .line 27
    .line 28
    return-object v0
.end method

.method private updateFileList(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;",
            ">;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;",
            ">;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;",
            ">;>;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-interface {p3}, Ljava/util/List;->clear()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 5
    .line 6
    .line 7
    invoke-interface {p3, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 8
    .line 9
    .line 10
    const-string v0, "dir_list"

    .line 11
    .line 12
    invoke-interface {p4, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const-string p2, "file_list"

    .line 16
    .line 17
    invoke-interface {p4, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    const-string p1, "everything"

    .line 21
    .line 22
    invoke-interface {p4, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    if-eqz p5, :cond_0

    .line 26
    .line 27
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 28
    .line 29
    .line 30
    move-result-wide p1

    .line 31
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->lastUpdateAt:J

    .line 32
    .line 33
    sub-long/2addr p1, v0

    .line 34
    const-wide/16 v0, 0x3e8

    .line 35
    .line 36
    cmp-long p3, p1, v0

    .line 37
    .line 38
    if-ltz p3, :cond_0

    .line 39
    .line 40
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 41
    .line 42
    .line 43
    move-result-wide p1

    .line 44
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->lastUpdateAt:J

    .line 45
    .line 46
    invoke-interface {p5, p4}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;->onProgress(Ljava/util/Map;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method


# virtual methods
.method public checkIsFirstTime()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->isFirstTime:Z

    .line 2
    .line 3
    return v0
.end method

.method public createRootPath(I)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mDlnaDevices:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-ge p1, v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mDlnaDevices:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->lastDlnaDevice:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->getDevice()Lorg/teleal/cling/model/meta/Device;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lorg/teleal/cling/model/types/UDAServiceType;

    .line 26
    .line 27
    const-string v2, "ContentDirectory"

    .line 28
    .line 29
    invoke-direct {v1, v2}, Lorg/teleal/cling/model/types/UDAServiceType;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lorg/teleal/cling/model/meta/Device;->findService(Lorg/teleal/cling/model/types/ServiceType;)Lorg/teleal/cling/model/meta/Service;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->browseService:Lorg/teleal/cling/model/meta/Service;

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->createRootItem(Lorg/teleal/cling/model/meta/Service;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;

    .line 49
    .line 50
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mRootPath:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const/4 p1, 0x0

    .line 57
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mRootPath:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;

    .line 58
    .line 59
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mRootPath:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;

    .line 60
    .line 61
    return-object p1
.end method

.method public getDlnaDevices()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mDlnaDevices:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLastDevices()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mDlnaDeviceNames:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLastDlnaDevice()Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->lastDlnaDevice:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRootPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mRootPath:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;

    .line 2
    .line 3
    return-object v0
.end method

.method public loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 26

    move-object/from16 v1, p0

    .line 1
    const-string v0, "/"

    .line 2
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v2

    .line 3
    const-string v3, "meta_path"

    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    const/4 v4, 0x0

    if-nez v3, :cond_0

    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v4, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 5
    :cond_0
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->isDirectory()Z

    move-result v5

    if-eqz v5, :cond_1

    .line 6
    iget-object v6, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mAudioCache:Landroid/util/LruCache;

    invoke-virtual {v6, v3}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    if-eqz v6, :cond_1

    return-object v6

    .line 7
    :cond_1
    const-string v6, "file_list"

    const-string v7, "no file list found for path : "

    if-eqz v5, :cond_3

    .line 8
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v2, v3}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map;

    if-nez v2, :cond_2

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 10
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v4, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 11
    :cond_2
    invoke-interface {v2, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    .line 12
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v7

    .line 13
    const-string v9, "dir_list"

    invoke-interface {v2, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    .line 14
    invoke-direct {v1, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->generateUriList(Ljava/util/List;)Ljava/util/List;

    move-result-object v9

    move-object v10, v9

    goto :goto_0

    .line 15
    :cond_3
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v2

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v2

    .line 16
    iget-object v9, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v9, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/Map;

    if-nez v9, :cond_4

    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 18
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v4, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 19
    :cond_4
    invoke-interface {v9, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    .line 20
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 21
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 22
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_6

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 23
    invoke-virtual {v9}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->path()Ljava/lang/String;

    move-result-object v10

    .line 24
    invoke-virtual {v10, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_5

    .line 25
    invoke-interface {v7, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    invoke-interface {v6, v9}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 27
    :cond_6
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v2

    .line 28
    invoke-direct {v1, v7}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->generateUriList(Ljava/util/List;)Ljava/util/List;

    move-result-object v9

    .line 29
    invoke-direct {v1, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->generateUriList(Ljava/util/List;)Ljava/util/List;

    move-result-object v6

    move-object v10, v6

    move-object v6, v7

    move v7, v2

    const/4 v2, 0x0

    .line 30
    :goto_0
    new-instance v11, Landroid/util/SparseArray;

    invoke-direct {v11}, Landroid/util/SparseArray;-><init>()V

    .line 31
    new-instance v12, Landroid/util/SparseArray;

    invoke-direct {v12}, Landroid/util/SparseArray;-><init>()V

    const/4 v13, 0x0

    const/4 v14, 0x0

    :goto_1
    if-ge v13, v7, :cond_22

    .line 32
    invoke-interface {v6, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 33
    invoke-interface {v9, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v4, v16

    check-cast v4, Ljava/lang/String;

    .line 34
    invoke-virtual {v15}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->name()Ljava/lang/String;

    move-result-object v16

    invoke-static/range {v16 .. v16}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileNameNoExt(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    move-object/from16 v16, v6

    .line 35
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 36
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v17

    move/from16 v18, v7

    if-nez v17, :cond_7

    const-string v7, "m3u"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v7

    if-nez v7, :cond_8

    const-string v7, "m3u8"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_7

    goto :goto_2

    :cond_7
    move-object/from16 v22, v0

    move-object/from16 v21, v3

    move-object/from16 v19, v9

    goto/16 :goto_d

    .line 37
    :cond_8
    :goto_2
    iget-object v4, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual {v15}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->path()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    if-eqz v4, :cond_a

    .line 38
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    move v7, v14

    :goto_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_9

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v15, v7, 0x1

    .line 39
    invoke-virtual {v12, v7, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v7, v15

    goto :goto_3

    :cond_9
    add-int v6, v2, v13

    .line 40
    new-instance v8, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v8, v14, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v11, v6, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move-object/from16 v22, v0

    move-object/from16 v21, v3

    move/from16 v23, v5

    move v14, v7

    move-object/from16 v19, v9

    :goto_4
    move-object/from16 v20, v10

    goto/16 :goto_1b

    .line 41
    :cond_a
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 42
    invoke-virtual {v15}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->fileUrl()Ljava/lang/String;

    move-result-object v6

    .line 43
    :try_start_0
    invoke-direct {v1, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->getHttpEncoding(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 44
    new-instance v8, Ljava/net/URL;

    invoke-direct {v8, v6}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 45
    invoke-virtual {v8}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v8

    check-cast v8, Ljava/net/HttpURLConnection;

    .line 46
    invoke-virtual {v8}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v8
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object/from16 v19, v9

    .line 47
    :try_start_1
    new-instance v9, Ljava/io/InputStreamReader;

    invoke-direct {v9, v8, v7}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 48
    new-instance v7, Ljava/io/BufferedReader;

    invoke-direct {v7, v9}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move v8, v14

    .line 49
    :goto_5
    :try_start_2
    invoke-virtual {v7}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_f

    move-object/from16 v20, v7

    .line 50
    invoke-virtual {v9}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v7
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object/from16 v21, v3

    :try_start_3
    const-string v3, "#"

    invoke-virtual {v7, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_e

    .line 51
    const-string v3, "\\\\"

    invoke-virtual {v9, v3, v0}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 52
    invoke-virtual {v3, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_b

    goto :goto_6

    .line 53
    :cond_b
    const-string v7, "."

    invoke-virtual {v3, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_c

    .line 54
    const-string v7, "./"

    .line 55
    invoke-virtual {v3, v7}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v7

    add-int/lit8 v7, v7, 0x2

    .line 56
    invoke-virtual {v3, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v3

    .line 57
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {v6}, Lcom/auraudio/music/smartplayer/utils/Util;->getParentPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    goto :goto_6

    :catchall_0
    move-exception v0

    goto/16 :goto_a

    :catch_0
    move-object/from16 v22, v0

    goto/16 :goto_b

    .line 58
    :cond_c
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {v6}, Lcom/auraudio/music/smartplayer/utils/Util;->getParentPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 59
    :goto_6
    invoke-virtual {v3, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v7

    .line 60
    array-length v9, v7

    const/16 v17, 0x1

    add-int/lit8 v9, v9, -0x1

    if-ltz v9, :cond_d

    array-length v9, v7

    add-int/lit8 v9, v9, -0x1

    goto :goto_7

    :cond_d
    const/4 v9, 0x0

    :goto_7
    aget-object v7, v7, v9

    .line 61
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v9
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    move-object/from16 v22, v0

    :try_start_4
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-direct {v1, v9, v3, v7, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object v0

    .line 62
    invoke-interface {v4, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 63
    invoke-virtual {v12, v8, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    add-int/lit8 v8, v8, 0x1

    move-object/from16 v7, v20

    move-object/from16 v3, v21

    move-object/from16 v0, v22

    goto/16 :goto_5

    :cond_e
    move-object/from16 v7, v20

    move-object/from16 v3, v21

    goto/16 :goto_5

    :catch_1
    move-object/from16 v22, v0

    move-object/from16 v21, v3

    goto :goto_b

    :cond_f
    move-object/from16 v22, v0

    move-object/from16 v21, v3

    add-int v0, v2, v13

    .line 64
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v3, v14, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v11, v0, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 65
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual {v15}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->path()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3, v4}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_8
    move v14, v8

    goto :goto_c

    :catch_2
    move-object/from16 v22, v0

    move-object/from16 v21, v3

    :goto_9
    move v8, v14

    goto :goto_b

    :catch_3
    move-object/from16 v22, v0

    move-object/from16 v21, v3

    move-object/from16 v19, v9

    goto :goto_9

    :goto_a
    add-int/2addr v2, v13

    .line 66
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v3, v14, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v11, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 67
    throw v0

    :catch_4
    :goto_b
    add-int v0, v2, v13

    .line 68
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v3, v14, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v11, v0, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_8

    :goto_c
    move/from16 v23, v5

    goto/16 :goto_4

    .line 69
    :goto_d
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_15

    const-string v0, "iso"

    invoke-virtual {v6, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_15

    .line 70
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual {v15}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->path()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_11

    .line 71
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    move v4, v14

    :goto_e
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_10

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v7, v4, 0x1

    .line 72
    invoke-virtual {v12, v4, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v4, v7

    goto :goto_e

    :cond_10
    add-int v3, v2, v13

    .line 73
    new-instance v6, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v6, v14, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v11, v3, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :goto_f
    move v14, v4

    goto :goto_c

    .line 74
    :cond_11
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v0

    invoke-interface {v0, v4}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    .line 75
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    if-nez v0, :cond_12

    add-int v0, v2, v13

    .line 76
    new-instance v4, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v4, v14, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v11, v0, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_c

    .line 77
    :cond_12
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v4, v14

    :goto_10
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_14

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/hiby/music/sdk/MediaInfo;

    .line 78
    iget-object v7, v6, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    const-string v8, "[common]"

    invoke-virtual {v7, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    if-nez v7, :cond_13

    .line 79
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v8, v6, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    iput-object v7, v6, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 80
    :cond_13
    new-instance v7, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v8

    invoke-direct {v7, v6, v8}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 81
    invoke-interface {v3, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 82
    invoke-virtual {v12, v4, v7}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_10

    :cond_14
    add-int v0, v2, v13

    .line 83
    new-instance v6, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v6, v14, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v11, v0, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 84
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual {v15}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->path()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6, v3}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_f

    .line 85
    :cond_15
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const-string v3, "cue"

    if-nez v0, :cond_16

    invoke-virtual {v6, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_17

    :cond_16
    invoke-virtual {v15}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->getEmbeddedCueString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_21

    .line 86
    :cond_17
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual {v15}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->path()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v7}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_19

    .line 87
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    move v4, v14

    :goto_11
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_18

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v7, v4, 0x1

    .line 88
    invoke-virtual {v12, v4, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v4, v7

    goto :goto_11

    :cond_18
    add-int v3, v2, v13

    .line 89
    new-instance v6, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v6, v14, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v11, v3, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto/16 :goto_f

    .line 90
    :cond_19
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/16 v7, 0x8

    .line 91
    :try_start_5
    invoke-virtual {v4, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v7

    .line 92
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v8

    if-nez v8, :cond_1a

    invoke-virtual {v6, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_1a

    .line 93
    invoke-static {v7}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getCueSheetFromHttp(Ljava/lang/String;)Lvd/c;

    move-result-object v3

    goto :goto_12

    :catchall_1
    move-exception v0

    goto/16 :goto_16

    :catch_5
    move/from16 v23, v5

    move-object/from16 v20, v10

    :catch_6
    move v5, v14

    goto/16 :goto_17

    :catch_7
    move/from16 v23, v5

    move-object/from16 v20, v10

    :catch_8
    move v5, v14

    goto/16 :goto_19

    :catch_9
    move/from16 v23, v5

    move-object/from16 v20, v10

    :catch_a
    move v5, v14

    goto/16 :goto_1a

    .line 94
    :cond_1a
    invoke-virtual {v15}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->getEmbeddedCueString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lvd/b;->p(Ljava/lang/String;)Lvd/c;

    move-result-object v3

    :goto_12
    if-eqz v3, :cond_20

    .line 95
    invoke-virtual {v3}, Lvd/c;->c()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_20

    .line 96
    invoke-static {v3, v4, v10}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getCueAudioFileFromHttp(Lvd/c;Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_1f

    .line 97
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v7

    invoke-interface {v7, v6}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    move-result-object v7

    if-eqz v7, :cond_1e

    .line 98
    invoke-virtual {v3}, Lvd/c;->c()Ljava/util/List;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8
    :try_end_5
    .catch Ljava/net/MalformedURLException; {:try_start_5 .. :try_end_5} :catch_9
    .catch Ljava/net/UnknownHostException; {:try_start_5 .. :try_end_5} :catch_7
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    move/from16 v23, v5

    move-object/from16 v20, v10

    move v5, v14

    move-object/from16 v24, v15

    const/4 v9, 0x1

    const/4 v10, 0x0

    const/4 v15, 0x0

    :goto_13
    :try_start_6
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v25
    :try_end_6
    .catch Ljava/net/MalformedURLException; {:try_start_6 .. :try_end_6} :catch_10
    .catch Ljava/net/UnknownHostException; {:try_start_6 .. :try_end_6} :catch_f
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_e
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    if-eqz v25, :cond_1c

    :try_start_7
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lvd/p;

    move-object/from16 v25, v8

    .line 99
    new-instance v8, Lcom/hiby/music/sdk/MediaInfo;

    invoke-direct {v8}, Lcom/hiby/music/sdk/MediaInfo;-><init>()V

    .line 100
    invoke-virtual {v10}, Lvd/p;->m()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v8, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 101
    invoke-virtual {v3}, Lvd/c;->n()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v8, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 102
    invoke-virtual {v3}, Lvd/c;->l()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v8, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 103
    iput-object v6, v8, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 104
    invoke-static {v10}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getStartLocationOfCueTrack(Lvd/p;)I

    move-result v1

    iput v1, v8, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    const/4 v10, 0x1

    .line 105
    iput v10, v8, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 106
    iput-object v4, v8, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    add-int/lit8 v17, v9, 0x1

    .line 107
    iput v9, v8, Lcom/hiby/music/sdk/MediaInfo;->index:I

    if-eqz v15, :cond_1b

    .line 108
    invoke-virtual {v15}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    move-result v9

    sub-int/2addr v1, v9

    invoke-virtual {v15, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->setDuration(I)V

    goto :goto_14

    :catchall_2
    move-exception v0

    move-object/from16 v1, p0

    goto/16 :goto_16

    :catch_b
    move-object/from16 v1, p0

    goto/16 :goto_17

    :catch_c
    move-object/from16 v1, p0

    goto/16 :goto_19

    :catch_d
    move-object/from16 v1, p0

    goto/16 :goto_1a

    .line 109
    :cond_1b
    :goto_14
    new-instance v15, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v1

    invoke-direct {v15, v8, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 110
    invoke-interface {v0, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 111
    invoke-virtual {v12, v5, v15}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v5, v5, 0x1

    move-object/from16 v1, p0

    move-object v10, v15

    move/from16 v9, v17

    move-object/from16 v8, v25

    goto :goto_13

    :cond_1c
    if-eqz v10, :cond_1d

    .line 112
    iget v1, v7, Lcom/hiby/music/sdk/MediaInfo;->length:I

    invoke-virtual {v10}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    move-result v3

    sub-int/2addr v1, v3

    invoke-virtual {v10, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->setDuration(I)V

    :cond_1d
    add-int v1, v2, v13

    .line 113
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v3, v14, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v11, v1, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_7
    .catch Ljava/net/MalformedURLException; {:try_start_7 .. :try_end_7} :catch_d
    .catch Ljava/net/UnknownHostException; {:try_start_7 .. :try_end_7} :catch_c
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_b
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    move-object/from16 v1, p0

    .line 114
    :try_start_8
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v24 .. v24}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->path()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_8
    .catch Ljava/net/MalformedURLException; {:try_start_8 .. :try_end_8} :catch_10
    .catch Ljava/net/UnknownHostException; {:try_start_8 .. :try_end_8} :catch_f
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_e
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    :goto_15
    move v14, v5

    goto/16 :goto_1b

    :cond_1e
    move/from16 v23, v5

    move-object/from16 v20, v10

    .line 115
    :try_start_9
    new-instance v3, Ljava/io/IOException;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "AudioFile can\'t get meta for cue  "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v3

    :cond_1f
    move/from16 v23, v5

    move-object/from16 v20, v10

    .line 116
    new-instance v3, Ljava/io/IOException;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "AudioFile no found for cue  "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v3

    :cond_20
    move/from16 v23, v5

    move-object/from16 v20, v10

    .line 117
    new-instance v3, Ljava/io/IOException;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Parse cue "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " failed."

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v3
    :try_end_9
    .catch Ljava/net/MalformedURLException; {:try_start_9 .. :try_end_9} :catch_a
    .catch Ljava/net/UnknownHostException; {:try_start_9 .. :try_end_9} :catch_8
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_6
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 118
    :goto_16
    throw v0

    :catch_e
    :goto_17
    add-int v3, v2, v13

    .line 119
    new-instance v4, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v4, v14, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    :goto_18
    invoke-virtual {v11, v3, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_15

    :catch_f
    :goto_19
    add-int v3, v2, v13

    new-instance v4, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v4, v14, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    goto :goto_18

    :catch_10
    :goto_1a
    add-int v3, v2, v13

    new-instance v4, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v4, v14, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    goto :goto_18

    :cond_21
    move/from16 v23, v5

    move-object/from16 v20, v10

    .line 120
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 121
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v3

    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-direct {v1, v3, v4, v8, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object v3

    .line 122
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int v4, v2, v13

    .line 123
    new-instance v5, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v5, v14, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v11, v4, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 124
    invoke-virtual {v12, v14, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v14, v14, 0x1

    :goto_1b
    add-int/lit8 v13, v13, 0x1

    move-object/from16 v6, v16

    move/from16 v7, v18

    move-object/from16 v9, v19

    move-object/from16 v10, v20

    move-object/from16 v3, v21

    move-object/from16 v0, v22

    move/from16 v5, v23

    const/4 v4, 0x0

    goto/16 :goto_1

    :cond_22
    move-object/from16 v21, v3

    move/from16 v23, v5

    .line 125
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v11, v12}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    if-eqz v23, :cond_23

    .line 126
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mAudioCache:Landroid/util/LruCache;

    move-object/from16 v3, v21

    invoke-virtual {v2, v3, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_23
    return-object v0
.end method

.method public loadFileList(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQuery;Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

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
    const-string p1, "tag-n loadFileList failed because path is null;"

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    const-string v0, "path is null"

    .line 22
    .line 23
    invoke-interface {p2, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;->onFail(Lorg/teleal/cling/model/message/UpnpResponse;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaQuery;->ignoreCache()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mLoadingPath:Ljava/util/List;

    .line 32
    .line 33
    monitor-enter v2

    .line 34
    if-nez p1, :cond_2

    .line 35
    .line 36
    :try_start_0
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mFileCache:Landroid/util/LruCache;

    .line 37
    .line 38
    invoke-virtual {v3, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Ljava/util/Map;

    .line 43
    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    const-string p1, "tag-n cache hit before wait."

    .line 47
    .line 48
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;->onSuccess(Ljava/util/Map;)V

    .line 52
    .line 53
    .line 54
    monitor-exit v2

    .line 55
    return-void

    .line 56
    :catchall_0
    move-exception p1

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mLoadingPath:Ljava/util/List;

    .line 59
    .line 60
    invoke-interface {v3, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    if-eqz v3, :cond_2

    .line 65
    .line 66
    :try_start_1
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mLoadingPath:Ljava/util/List;

    .line 67
    .line 68
    const-wide/16 v4, 0x1388

    .line 69
    .line 70
    invoke-virtual {v3, v4, v5}, Ljava/lang/Object;->wait(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :catch_0
    move-exception v3

    .line 75
    :try_start_2
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mFileCache:Landroid/util/LruCache;

    .line 79
    .line 80
    invoke-virtual {v3, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    check-cast v3, Ljava/util/Map;

    .line 85
    .line 86
    if-eqz v3, :cond_2

    .line 87
    .line 88
    invoke-interface {p2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;->onSuccess(Ljava/util/Map;)V

    .line 89
    .line 90
    .line 91
    monitor-exit v2

    .line 92
    return-void

    .line 93
    :cond_2
    new-instance v3, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 96
    .line 97
    .line 98
    const-string v4, "tag-n cache miss or ignoreCache("

    .line 99
    .line 100
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string p1, ")"

    .line 107
    .line 108
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mLoadingPath:Ljava/util/List;

    .line 119
    .line 120
    invoke-interface {p1, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    if-nez p1, :cond_3

    .line 125
    .line 126
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mLoadingPath:Ljava/util/List;

    .line 127
    .line 128
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    :cond_3
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 132
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;

    .line 133
    .line 134
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaMediaPath;->dlnaItem()Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->upnpService:Lorg/teleal/cling/android/AndroidUpnpService;

    .line 139
    .line 140
    invoke-interface {v0}, Lorg/teleal/cling/android/AndroidUpnpService;->getControlPoint()Lorg/teleal/cling/controlpoint/ControlPoint;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;

    .line 145
    .line 146
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->browseService:Lorg/teleal/cling/model/meta/Service;

    .line 147
    .line 148
    invoke-direct {v1, p0, v2, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;Lorg/teleal/cling/model/meta/Service;Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$FileListCallBack;)V

    .line 149
    .line 150
    .line 151
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->lastDlnaFileBrowse:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaFileBrowse;

    .line 152
    .line 153
    invoke-interface {v0, v1}, Lorg/teleal/cling/controlpoint/ControlPoint;->execute(Lorg/teleal/cling/controlpoint/ActionCallback;)V

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :goto_1
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 158
    throw p1
.end method

.method public search(Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;)V
    .locals 3

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mDlnaServiceSearchCallback:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager$DlnaDeviceSearchCallback;

    .line 2
    .line 3
    sget-boolean p1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->isFirstTime:Z

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mContext:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, Landroid/content/Intent;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->mContext:Landroid/content/Context;

    .line 16
    .line 17
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/UpnpService;

    .line 18
    .line 19
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->serviceConnection:Landroid/content/ServiceConnection;

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    invoke-virtual {p1, v0, v1, v2}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    sput-boolean p1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->isFirstTime:Z

    .line 30
    .line 31
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->upnpService:Lorg/teleal/cling/android/AndroidUpnpService;

    .line 32
    .line 33
    if-nez p1, :cond_1

    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    invoke-interface {p1}, Lorg/teleal/cling/android/AndroidUpnpService;->getRegistry()Lorg/teleal/cling/registry/Registry;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {p1}, Lorg/teleal/cling/registry/Registry;->removeAllRemoteDevices()V

    .line 41
    .line 42
    .line 43
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaManager;->upnpService:Lorg/teleal/cling/android/AndroidUpnpService;

    .line 44
    .line 45
    invoke-interface {p1}, Lorg/teleal/cling/android/AndroidUpnpService;->getControlPoint()Lorg/teleal/cling/controlpoint/ControlPoint;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-interface {p1}, Lorg/teleal/cling/controlpoint/ControlPoint;->search()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void
.end method

.method public stopReceivedCallback()V
    .locals 0

    return-void
.end method
