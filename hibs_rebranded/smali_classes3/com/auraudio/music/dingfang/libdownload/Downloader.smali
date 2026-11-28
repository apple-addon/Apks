.class public Lcom/auraudio/music/dingfang/libdownload/Downloader;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/libdownload/Downloader$IUrlPathCompare;,
        Lcom/auraudio/music/dingfang/libdownload/Downloader$IOutputFile;,
        Lcom/auraudio/music/dingfang/libdownload/Downloader$InstanceHolder;,
        Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;,
        Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;,
        Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;,
        Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;,
        Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;,
        Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;,
        Lcom/auraudio/music/dingfang/libdownload/Downloader$Constants;,
        Lcom/auraudio/music/dingfang/libdownload/Downloader$RequestBuilder;,
        Lcom/auraudio/music/dingfang/libdownload/Downloader$Priority;,
        Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;,
        Lcom/auraudio/music/dingfang/libdownload/Downloader$SimpleOnDownloadListener;
    }
.end annotation


# instance fields
.field public final defaultUrlPathCompare:Lcom/auraudio/music/dingfang/libdownload/Downloader$IUrlPathCompare;

.field private onDownloadListeners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;",
            ">;"
        }
    .end annotation
.end field

.field private onRequestStatusChangedListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;

.field private final outputFileImpl:Lcom/auraudio/music/dingfang/libdownload/Downloader$IOutputFile;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/a;

    invoke-direct {v0}, Lcom/auraudio/music/dingfang/libdownload/a;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->defaultUrlPathCompare:Lcom/auraudio/music/dingfang/libdownload/Downloader$IUrlPathCompare;

    .line 4
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->onDownloadListeners:Ljava/util/List;

    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/Downloader$4;

    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$4;-><init>(Lcom/auraudio/music/dingfang/libdownload/Downloader;)V

    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->outputFileImpl:Lcom/auraudio/music/dingfang/libdownload/Downloader$IOutputFile;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/dingfang/libdownload/Downloader$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownload/Downloader;-><init>()V

    return-void
.end method

.method public static synthetic a(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->lambda$new$1(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static synthetic b(Landroid/content/Context;Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->lambda$initialize$0(Landroid/content/Context;Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;)V

    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader$InstanceHolder;->access$100()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static isSamePath(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 4

    .line 1
    const-string v0, "?"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, -0x1

    .line 9
    if-eq v1, v3, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eq v0, v3, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p1, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0

    .line 30
    :cond_0
    return v2
.end method

.method private static synthetic lambda$initialize$0(Landroid/content/Context;Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0, p1}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->init(Landroid/content/Context;Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->initialize()V

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->access$300(Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-direct {p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->loadDownloadRequestsFromDatabase()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catch_0
    move-exception p1

    .line 26
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    :goto_0
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentsUtils;->initContext(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method private static synthetic lambda$new$1(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->isSamePath(Ljava/lang/String;Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private loadDownloadRequestsFromDatabase()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->selectDownloadModels()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->isDebug()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v2, "###loadDownloadModelsFromDatabase, downloadModes.size: "

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_3

    .line 52
    .line 53
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;

    .line 58
    .line 59
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->getUrl()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->getDirPath()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->getFileName()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    invoke-virtual {v2, v3, v4, v5}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->download(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    sget-object v3, Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;->PAUSED:Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 80
    .line 81
    invoke-virtual {v2, v3}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setStatus(Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->getUrl()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-static {v3}, Lcom/auraudio/music/tools/UrlUtil;->getAuthorizationFromUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    if-nez v4, :cond_2

    .line 98
    .line 99
    const-string v4, "Authorization"

    .line 100
    .line 101
    invoke-virtual {v2, v4, v3}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 102
    .line 103
    .line 104
    :cond_2
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->build()Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->getDownloadedBytes()J

    .line 109
    .line 110
    .line 111
    move-result-wide v3

    .line 112
    invoke-virtual {v2, v3, v4}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setDownloadedBytes(J)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;->getTotalBytes()J

    .line 116
    .line 117
    .line 118
    move-result-wide v3

    .line 119
    invoke-virtual {v2, v3, v4}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->setTotalBytes(J)V

    .line 120
    .line 121
    .line 122
    new-instance v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$1;

    .line 123
    .line 124
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$1;-><init>(Lcom/auraudio/music/dingfang/libdownload/Downloader;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v2, v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->start(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;)I

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->isDebug()Z

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    if-eqz v2, :cond_1

    .line 140
    .line 141
    new-instance v2, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 144
    .line 145
    .line 146
    const-string v3, "downloadId: "

    .line 147
    .line 148
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_3
    return-void
.end method

.method private selectDownloadModels()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getDbHelper()Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/16 v2, 0x7d0

    .line 11
    .line 12
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;->select(II)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method


# virtual methods
.method public addOnDownloadListener(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->onDownloadListeners:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 18
    .line 19
    if-ne p1, v1, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->onDownloadListeners:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public cancel(Ljava/lang/Object;)V
    .locals 1

    .line 2
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->cancel(Ljava/lang/Object;)V

    return-void
.end method

.method public cancel(I)Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->cancel(I)Z

    move-result p1

    return p1
.end method

.method public cancelAll()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->cancelAll()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public checkExists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->defaultUrlPathCompare:Lcom/auraudio/music/dingfang/libdownload/Downloader$IUrlPathCompare;

    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->checkExists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/dingfang/libdownload/Downloader$IUrlPathCompare;)Z

    move-result p1

    return p1
.end method

.method public checkExists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/dingfang/libdownload/Downloader$IUrlPathCompare;)Z
    .locals 3

    .line 2
    new-instance v0, Ljava/io/File;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object p2, Ljava/io/File;->separator:Ljava/lang/String;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    const/4 p2, 0x1

    .line 3
    :try_start_0
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result p3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz p3, :cond_0

    return p2

    :catch_0
    move-exception p3

    .line 4
    invoke-static {p3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getDownloadRequests()Ljava/util/Map;

    move-result-object p3

    invoke-interface {p3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p3

    invoke-interface {p3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    .line 6
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getUrl()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    return p2

    .line 7
    :cond_2
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getUrl()Ljava/lang/String;

    move-result-object v2

    invoke-interface {p4, p1, v2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$IUrlPathCompare;->isSamePth(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_3

    return p2

    .line 8
    :cond_3
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->getFileName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    return p2

    .line 9
    :cond_4
    new-instance p1, Ljava/io/File;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, "temp"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    const/4 p2, 0x0

    .line 10
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentsUtils;->getDocumentFile(Ljava/io/File;Z)Lr0/a;

    move-result-object p3

    if-eqz p3, :cond_5

    .line 11
    invoke-virtual {p3}, Lr0/a;->f()Z

    move-result p3

    if-nez p3, :cond_6

    :cond_5
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result p3

    if-eqz p3, :cond_7

    .line 12
    :cond_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    move-result-object p3

    new-instance p4, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p4, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p4, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFileSync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)Z

    :cond_7
    return p2
.end method

.method public cleanUp(I)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/dingfang/libdownload/util/Utils;->deleteUnwantedModelsAndTempFiles(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public delete(Ljava/io/File;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->outputFileImpl:Lcom/auraudio/music/dingfang/libdownload/Downloader$IOutputFile;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$IOutputFile;->delete(Ljava/io/File;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public download(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public downloadTest(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->getDownloadPath(Landroid/content/Context;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "CC72765_01_10.flac"

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "https://musicaudiocdn.sonyselect.com.cn/20220412182010/63f2b20ea6d985b721d9404ef18fadd0/Hi-Res-3/flacs_20181222/Audio/CC72765_01_10.flac"

    .line 12
    .line 13
    invoke-virtual {v1, v2, p1, v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->download(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->build()Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    new-instance v0, Lcom/auraudio/music/dingfang/libdownload/Downloader$3;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$3;-><init>(Lcom/auraudio/music/dingfang/libdownload/Downloader;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->start(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;)I

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public getDocumentFile(Ljava/io/File;)Lr0/a;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->outputFileImpl:Lcom/auraudio/music/dingfang/libdownload/Downloader$IOutputFile;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$IOutputFile;->getDocumentFile(Ljava/io/File;)Lr0/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getDownloadRequests()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->getCurrentRequestMap()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public getOnRequestChangedListener()Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->onRequestStatusChangedListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStatus(I)Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->getStatus(I)Lcom/auraudio/music/dingfang/libdownload/Downloader$Status;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public initialize(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->newBuilder()Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->build()Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->initialize(Landroid/content/Context;Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;)V

    return-void
.end method

.method public initialize(Landroid/content/Context;Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;)V
    .locals 2

    .line 2
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcom/auraudio/music/dingfang/libdownload/b;

    invoke-direct {v1, p1, p2}, Lcom/auraudio/music/dingfang/libdownload/b;-><init>(Landroid/content/Context;Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 3
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public notifyOnCancel(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->onDownloadListeners:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;->onCancel(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public notifyOnDownloadComplete(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->onDownloadListeners:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 18
    .line 19
    invoke-interface {v1, p1, p2, p3, p4}, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;->onDownloadComplete(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public notifyOnError(ILcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->onDownloadListeners:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 18
    .line 19
    invoke-interface {v1, p1, p2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;->onError(ILcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public notifyOnPause(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->onDownloadListeners:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;->onPause(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public notifyOnProgress(Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->onDownloadListeners:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;->onProgress(Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public notifyOnStartOrResume(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->onDownloadListeners:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;->onStartOrResume(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public open(Ljava/io/File;)Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->outputFileImpl:Lcom/auraudio/music/dingfang/libdownload/Downloader$IOutputFile;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/dingfang/libdownload/Downloader$IOutputFile;->open(Ljava/io/File;)Lcom/auraudio/music/dingfang/libdownload/internal/stream/FileDownloadOutputStream;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public pause(I)Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->pause(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public removeOnDownloadListener(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->onDownloadListeners:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public renameTo(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->outputFileImpl:Lcom/auraudio/music/dingfang/libdownload/Downloader$IOutputFile;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$IOutputFile;->renameTo(Ljava/lang/String;Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public restart(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2, p3, p4}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->download(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p2, p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setTag(Ljava/lang/Object;)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1, p5}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->setDownloadId(I)Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequestBuilder;->build()Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    new-instance p2, Lcom/auraudio/music/dingfang/libdownload/Downloader$2;

    .line 22
    .line 23
    invoke-direct {p2, p0}, Lcom/auraudio/music/dingfang/libdownload/Downloader$2;-><init>(Lcom/auraudio/music/dingfang/libdownload/Downloader;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->start(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;)I

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x1

    .line 30
    return p1
.end method

.method public resume(I)Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/libdownload/internal/DownloadRequestQueue;->resume(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public selectDownloadModel(I)Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getDbHelper()Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;->find(I)Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public setOnRequestStatusChangedListener(Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader;->onRequestStatusChangedListener:Lcom/auraudio/music/dingfang/libdownload/Downloader$OnRequestStatusChangedListener;

    .line 2
    .line 3
    return-void
.end method

.method public shutDown()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->shutDown()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public updateDownloadModel(Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getInstance()Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/internal/ComponentHolder;->getDbHelper()Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Lcom/auraudio/music/dingfang/libdownload/db/DbHelper;->update(Lcom/auraudio/music/dingfang/libdownload/db/DownloadModel;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
