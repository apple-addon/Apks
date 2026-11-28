.class public Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;
.super Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$FileListMediaList;
    }
.end annotation


# static fields
.field public static final WHERE_FILTER_MODE:Ljava/lang/String; = "filter_mode"

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private handler:Landroid/os/Handler;

.field private mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mCurrentEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation
.end field

.field private mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation
.end field

.field private mCurrentFolderList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation
.end field

.field private mPendingAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mPendingEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation
.end field

.field private mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

.field private mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation
.end field

.field private updateForDownloadPathRunnable:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->handler:Landroid/os/Handler;

    .line 10
    .line 11
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$1;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->updateForDownloadPathRunnable:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;

    .line 18
    .line 19
    const-string p1, "tag-n LocalMediaExplorer constor"

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public static synthetic access$000()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->reFresh()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->updateForDownloadpath(ZZ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)V
    .locals 4

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result v0

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)V

    return-void
.end method

.method private reFresh()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->getInstances()Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->reFreshFilterRootFolder()V

    .line 6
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
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->feature(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/Feature;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;->func()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->refresh()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private update(ZZ)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyLoadStart()V

    .line 15
    .line 16
    .line 17
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 18
    .line 19
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 28
    .line 29
    const-string v3, "path"

    .line 30
    .line 31
    invoke-virtual {v1, v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const-string v2, "filter_mode"

    .line 40
    .line 41
    invoke-virtual {v1, v2, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-string v4, "ignore_cache"

    .line 50
    .line 51
    invoke-virtual {v1, v4, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 60
    .line 61
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 62
    .line 63
    const-class p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 64
    .line 65
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 74
    .line 75
    invoke-virtual {p1, v3, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1, v2, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    new-instance p2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 94
    .line 95
    invoke-direct {p2, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 96
    .line 97
    .line 98
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 99
    .line 100
    invoke-virtual {p2, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 101
    .line 102
    .line 103
    new-instance p2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 104
    .line 105
    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 106
    .line 107
    .line 108
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 109
    .line 110
    invoke-virtual {p2, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method private updateForDownloadpath(ZZ)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyLoadStart()V

    .line 15
    .line 16
    .line 17
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 18
    .line 19
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 28
    .line 29
    const-string v3, "path"

    .line 30
    .line 31
    invoke-virtual {v1, v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const-string v2, "filter_mode"

    .line 40
    .line 41
    invoke-virtual {v1, v2, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-string v4, "ignore_cache"

    .line 50
    .line 51
    invoke-virtual {v1, v4, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const-string v5, "show_subdirectory_audio"

    .line 60
    .line 61
    const/4 v6, 0x1

    .line 62
    invoke-virtual {v1, v5, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    const-string v7, "order_by_last_modified_time"

    .line 67
    .line 68
    invoke-virtual {v1, v7}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->orderBy(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 77
    .line 78
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 79
    .line 80
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 81
    .line 82
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 91
    .line 92
    invoke-virtual {v0, v3, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0, v2, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-virtual {p2, v4, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1, v5, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p1, v7}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->orderBy(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    new-instance p2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 129
    .line 130
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 131
    .line 132
    invoke-direct {p2, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 133
    .line 134
    .line 135
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 136
    .line 137
    invoke-virtual {p2, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 138
    .line 139
    .line 140
    new-instance p2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 141
    .line 142
    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 143
    .line 144
    .line 145
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 146
    .line 147
    invoke-virtual {p2, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 148
    .line 149
    .line 150
    return-void
.end method


# virtual methods
.method public audioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 10
    .line 11
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 12
    .line 13
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v2, "path"

    .line 22
    .line 23
    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 32
    .line 33
    .line 34
    return-object v1
.end method

.method public audioListInPosition(I)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->ready()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;

    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->filePositionToAudioPosition(I)I

    move-result v1

    .line 4
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->audioListAtPosition(I)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 5
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    .line 6
    :goto_0
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {v0, v2, v1, p1}, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;II)V

    return-object v0

    :cond_2
    :goto_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public audioListInPosition(IZ)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZ)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            ">;"
        }
    .end annotation

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->ready()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;

    const/4 v1, 0x0

    if-eqz p2, :cond_1

    .line 9
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->filePositionToAudioPositionIgnoreFolder(I)I

    move-result p2

    .line 10
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->audioListAtPositionIgnoreFolder(I)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 11
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    goto :goto_0

    .line 12
    :cond_1
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->filePositionToAudioPosition(I)I

    move-result p2

    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->audioListAtPosition(I)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 14
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    .line 15
    :cond_2
    :goto_0
    new-instance p1, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {p1, v0, p2, v1}, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;II)V

    return-object p1

    :cond_3
    :goto_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public back()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result v0

    .line 2
    invoke-virtual {p0, v3, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->back(ZZ)Z

    move-result v0

    return v0
.end method

.method public back(ZZ)Z
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 4
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {p0, v0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)V

    const/4 p1, 0x1

    return p1

    :cond_1
    return v1
.end method

.method public copyTo(Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;",
            ")V"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->logger:Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    const-string p2, "copyTo don\'t accept non-LocalMediaPath obj"

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    move-object v0, p2

    .line 14
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;->isDirectory()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->logger:Lorg/apache/log4j/Logger;

    .line 23
    .line 24
    const-string p2, "dst path is not a directory."

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$6;

    .line 40
    .line 41
    invoke-direct {v2, p0, p3, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$6;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;Ljava/util/List;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Lja/B;->doOnSubscribe(Lra/g;)Lja/B;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {p1, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$5;

    .line 57
    .line 58
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$5;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v1}, Lja/B;->flatMap(Lra/o;)Lja/B;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$4;

    .line 66
    .line 67
    invoke-direct {v1, p0, p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$4;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/util/List;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v1}, Lja/B;->concatMap(Lra/o;)Lja/B;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$3;

    .line 91
    .line 92
    invoke-direct {p2, p0, v0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$3;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, p2}, Lja/B;->doOnComplete(Lra/a;)Lja/B;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$1;

    .line 100
    .line 101
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 102
    .line 103
    .line 104
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$2;

    .line 105
    .line 106
    invoke-direct {v0, p0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1, p2, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 110
    .line 111
    .line 112
    return-void
.end method

.method public currentAudioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object v0
.end method

.method public currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    return-object v0
.end method

.method public currentFileList(I)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x1

    if-eq p1, v0, :cond_2

    const/4 v0, 0x2

    if-eq p1, v0, :cond_1

    const/4 v0, 0x3

    if-eq p1, v0, :cond_0

    .line 2
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->logger:Lorg/apache/log4j/Logger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "unknown filterMode "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return-object p1

    .line 3
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentFolderList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    return-object p1

    .line 4
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    return-object p1

    .line 5
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    return-object p1
.end method

.method public delete(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 2

    .line 17
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    if-nez v0, :cond_0

    .line 18
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->logger:Lorg/apache/log4j/Logger;

    const-string v0, "delete don\'t accept non-LocalMediaPath obj"

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    return-void

    .line 19
    :cond_0
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object p1

    .line 20
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$25;

    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$25;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;)V

    .line 21
    invoke-virtual {p1, v0}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$24;

    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$24;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;)V

    .line 22
    invoke-virtual {p1, v0}, Lja/B;->doOnComplete(Lra/a;)Lja/B;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$22;

    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$22;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;)V

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$23;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$23;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;)V

    .line 23
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    return-void
.end method

.method public delete(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object p1

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$18;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$18;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;)V

    .line 3
    invoke-virtual {p1, v1}, Lja/B;->flatMap(Lra/o;)Lja/B;

    move-result-object p1

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$17;

    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$17;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Ljava/util/List;)V

    .line 4
    invoke-virtual {p1, v1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object p1

    .line 5
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {p1, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    .line 6
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {p1, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$16;

    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$16;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Ljava/util/List;)V

    .line 7
    invoke-virtual {p1, v1}, Lja/B;->doOnComplete(Lra/a;)Lja/B;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$15;

    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$15;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;)V

    .line 8
    invoke-virtual {p1, v0}, Lja/B;->doOnTerminate(Lra/a;)Lja/B;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$13;

    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$13;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;)V

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$14;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$14;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;)V

    .line 9
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    return-void
.end method

.method public delete(Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;",
            ")V"
        }
    .end annotation

    if-eqz p2, :cond_0

    if-eqz p1, :cond_0

    .line 10
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;->onStart(I)V

    .line 11
    :cond_0
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$21;

    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$21;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Ljava/util/List;)V

    .line 12
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object p1

    .line 13
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    .line 14
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$20;

    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$20;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 15
    invoke-virtual {p1, v0}, Lja/B;->doOnComplete(Lra/a;)Lja/B;

    move-result-object p1

    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$19;

    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$19;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;)V

    .line 16
    invoke-virtual {p1, p2}, Lja/B;->subscribe(Lra/g;)Loa/c;

    return-void
.end method

.method public deleteSync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFileSync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public fileList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 10
    .line 11
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 12
    .line 13
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v2, "path"

    .line 22
    .line 23
    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 32
    .line 33
    .line 34
    return-object v1
.end method

.method public go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)V

    return-void
.end method

.method public go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)V
    .locals 2

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 5
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 6
    invoke-direct {p0, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->update(ZZ)V

    return-void
.end method

.method public goDownloadPath(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->updateForDownloadPathRunnable:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;

    .line 21
    .line 22
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;->access$202(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;Z)Z

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->updateForDownloadPathRunnable:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;

    .line 26
    .line 27
    invoke-static {p1, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;->access$302(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;Z)Z

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->handler:Landroid/os/Handler;

    .line 31
    .line 32
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->updateForDownloadPathRunnable:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;

    .line 33
    .line 34
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->handler:Landroid/os/Handler;

    .line 38
    .line 39
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->updateForDownloadPathRunnable:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;

    .line 40
    .line 41
    const-wide/16 v0, 0x3e8

    .line 42
    .line 43
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public mkdirs(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->logger:Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    const-string v0, "mkdirs don\'t accept non-LocalMediaPath obj"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;->mkdirs()Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public moveTo(Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;",
            ")V"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->logger:Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    const-string p2, "moveTo don\'t accept non-LocalMediaPath obj"

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    move-object v0, p2

    .line 14
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;->isFile()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->logger:Lorg/apache/log4j/Logger;

    .line 23
    .line 24
    const-string p2, "dst path is not a directory."

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$12;

    .line 40
    .line 41
    invoke-direct {v2, p0, p3, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$12;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;Ljava/util/List;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Lja/B;->doOnSubscribe(Lra/g;)Lja/B;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {p1, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$11;

    .line 57
    .line 58
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$11;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v1}, Lja/B;->flatMap(Lra/o;)Lja/B;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$10;

    .line 66
    .line 67
    invoke-direct {v1, p0, p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$10;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/util/List;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v1}, Lja/B;->concatMap(Lra/o;)Lja/B;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$9;

    .line 91
    .line 92
    invoke-direct {p2, p0, v0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$9;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, p2}, Lja/B;->doOnComplete(Lra/a;)Lja/B;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$7;

    .line 100
    .line 101
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$7;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 102
    .line 103
    .line 104
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$8;

    .line 105
    .line 106
    invoke-direct {v0, p0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$8;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1, p2, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 110
    .line 111
    .line 112
    return-void
.end method

.method public onChangeStart(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyLoadStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_4

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->ready()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 13
    .line 14
    if-eqz v0, :cond_4

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->ready()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_4

    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 23
    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->release()V

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 30
    .line 31
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 32
    .line 33
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->release()V

    .line 40
    .line 41
    .line 42
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 43
    .line 44
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 45
    .line 46
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 49
    .line 50
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 51
    .line 52
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 55
    .line 56
    if-nez p1, :cond_2

    .line 57
    .line 58
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$FileListMediaList;

    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->fileList()Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$FileListMediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Ljava/util/List;)V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$FileListMediaList;

    .line 73
    .line 74
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->fileList()Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$FileListMediaList;->updateData(Ljava/util/List;)V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 84
    .line 85
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->onChanged(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 86
    .line 87
    .line 88
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentFolderList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 89
    .line 90
    if-nez p1, :cond_3

    .line 91
    .line 92
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$FileListMediaList;

    .line 93
    .line 94
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 95
    .line 96
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->dirList()Ljava/util/List;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$FileListMediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Ljava/util/List;)V

    .line 101
    .line 102
    .line 103
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentFolderList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_3
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$FileListMediaList;

    .line 107
    .line 108
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 109
    .line 110
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->dirList()Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$FileListMediaList;->updateData(Ljava/util/List;)V

    .line 115
    .line 116
    .line 117
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentFolderList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 118
    .line 119
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->onChanged(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 120
    .line 121
    .line 122
    :goto_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyListener()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyLoadCompleted()V

    .line 126
    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 130
    .line 131
    if-eq p1, v0, :cond_5

    .line 132
    .line 133
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 134
    .line 135
    if-ne p1, v0, :cond_8

    .line 136
    .line 137
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 138
    .line 139
    if-nez p1, :cond_6

    .line 140
    .line 141
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$FileListMediaList;

    .line 142
    .line 143
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 144
    .line 145
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->fileList()Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$FileListMediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Ljava/util/List;)V

    .line 150
    .line 151
    .line 152
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_6
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$FileListMediaList;

    .line 156
    .line 157
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 158
    .line 159
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->fileList()Ljava/util/List;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$FileListMediaList;->updateData(Ljava/util/List;)V

    .line 164
    .line 165
    .line 166
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 167
    .line 168
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->onChanged(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 169
    .line 170
    .line 171
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentFolderList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 172
    .line 173
    if-nez p1, :cond_7

    .line 174
    .line 175
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$FileListMediaList;

    .line 176
    .line 177
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 178
    .line 179
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->dirList()Ljava/util/List;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$FileListMediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Ljava/util/List;)V

    .line 184
    .line 185
    .line 186
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentFolderList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_7
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$FileListMediaList;

    .line 190
    .line 191
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 192
    .line 193
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->dirList()Ljava/util/List;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$FileListMediaList;->updateData(Ljava/util/List;)V

    .line 198
    .line 199
    .line 200
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentFolderList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 201
    .line 202
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->onChanged(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 203
    .line 204
    .line 205
    :goto_3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyListener()V

    .line 206
    .line 207
    .line 208
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 209
    .line 210
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->ready()Z

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    if-eqz p1, :cond_8

    .line 215
    .line 216
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 217
    .line 218
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->ready()Z

    .line 219
    .line 220
    .line 221
    move-result p1

    .line 222
    if-eqz p1, :cond_8

    .line 223
    .line 224
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyLoadCompleted()V

    .line 225
    .line 226
    .line 227
    :cond_8
    :goto_4
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyLoadCompleted()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public play(I)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->play(IZ)V

    return-void
.end method

.method public play(IZ)V
    .locals 2

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "play ,position:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;

    if-eqz p2, :cond_0

    .line 4
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->filePositionToAudioPositionIgnoreFolder(I)I

    move-result p2

    if-ltz p2, :cond_1

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->filePositionToAudioPositionIgnoreFolder(I)I

    move-result p1

    .line 6
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play()V

    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->filePositionToAudioPosition(I)I

    move-result p2

    if-ltz p2, :cond_1

    .line 8
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->filePositionToAudioPosition(I)I

    move-result p1

    .line 9
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play()V

    :cond_1
    :goto_0
    return-void
.end method

.method public playTrack(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->play()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public refresh()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->query()Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v2, "show_subdirectory_audio"

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Ljava/lang/Integer;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-ne v0, v1, :cond_1

    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    const/4 v4, 0x0

    .line 64
    invoke-virtual {v0, v2, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 69
    .line 70
    invoke-virtual {p0, v2, v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->goDownloadPath(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 75
    .line 76
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public rename(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->logger:Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    const-string p2, "rename don\'t accept non-LocalMediaPath obj"

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$29;

    .line 26
    .line 27
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$29;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$28;

    .line 35
    .line 36
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$28;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, p2}, Lja/B;->doOnComplete(Lra/a;)Lja/B;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$26;

    .line 44
    .line 45
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$26;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 46
    .line 47
    .line 48
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$27;

    .line 49
    .line 50
    invoke-direct {v0, p0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$27;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p2, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public resolvePathInfo(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 10
    .line 11
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "path"

    .line 20
    .line 21
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const/4 v0, 0x0

    .line 30
    :try_start_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->waitForLoaded()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v0, 0x0

    .line 41
    invoke-virtual {p1, v0}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    move-object v0, p1

    .line 46
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 47
    .line 48
    :goto_0
    return-object v0

    .line 49
    :catch_0
    move-exception p1

    .line 50
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method
