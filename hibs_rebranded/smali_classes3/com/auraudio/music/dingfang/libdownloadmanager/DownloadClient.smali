.class public Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$DownloadReceiver;,
        Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;,
        Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyDataSetObserver;
    }
.end annotation


# static fields
.field public static DIRDOWNLOAD_PATH:Ljava/lang/String; = "/HiByMusic/Download"

.field public static final EXTRA_DOWNLOAD_STATUS:Ljava/lang/String; = "extra_download_status"

.field public static final TAG:Ljava/lang/String; = "DownloadClient"

.field static mContext:Landroid/content/Context;

.field static mDownloadClient:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;


# instance fields
.field public final ACTION_DOWNLOAD_RETRY:Ljava/lang/String;

.field private mContentObserver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;

.field private mDataSetObserver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyDataSetObserver;

.field mDownId:J

.field mDownloadManager:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

.field private mDownloadReceiver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$DownloadReceiver;

.field private mProgressCursor:Landroid/database/Cursor;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "android.intent.action.DOWNLOAD_RETRY"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->ACTION_DOWNLOAD_RETRY:Ljava/lang/String;

    .line 7
    .line 8
    sput-object p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mContext:Landroid/content/Context;

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDownloadManager:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    new-instance p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 15
    .line 16
    sget-object v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mContext:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget-object v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mContext:Landroid/content/Context;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-direct {p1, v0, v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;-><init>(Landroid/content/ContentResolver;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDownloadManager:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->unregistObserver()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)Landroid/database/Cursor;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mProgressCursor:Landroid/database/Cursor;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;Landroid/database/Cursor;)Landroid/database/Cursor;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mProgressCursor:Landroid/database/Cursor;

    .line 2
    .line 3
    return-object p1
.end method

.method private downloadAsyn(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public static getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDownloadClient:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDownloadClient:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 11
    .line 12
    :cond_0
    sget-object p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDownloadClient:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 13
    .line 14
    return-object p0
.end method

.method private registObserver()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mContentObserver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mContentObserver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyDataSetObserver;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyDataSetObserver;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$1;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDataSetObserver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyDataSetObserver;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mProgressCursor:Landroid/database/Cursor;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mContentObserver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;

    .line 23
    .line 24
    invoke-interface {v0, v1}, Landroid/database/Cursor;->registerContentObserver(Landroid/database/ContentObserver;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mProgressCursor:Landroid/database/Cursor;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDataSetObserver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyDataSetObserver;

    .line 30
    .line 31
    invoke-interface {v0, v1}, Landroid/database/Cursor;->registerDataSetObserver(Landroid/database/DataSetObserver;)V

    .line 32
    .line 33
    .line 34
    const-string v0, "DownloadClient"

    .line 35
    .line 36
    const-string v1, "##registObserver##"

    .line 37
    .line 38
    invoke-static {v0, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method private unregistObserver()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mContentObserver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mProgressCursor:Landroid/database/Cursor;

    .line 6
    .line 7
    invoke-interface {v1, v0}, Landroid/database/Cursor;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mProgressCursor:Landroid/database/Cursor;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDataSetObserver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyDataSetObserver;

    .line 13
    .line 14
    invoke-interface {v0, v1}, Landroid/database/Cursor;->unregisterDataSetObserver(Landroid/database/DataSetObserver;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mContentObserver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;

    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDataSetObserver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyDataSetObserver;

    .line 21
    .line 22
    const-string v0, "DownloadClient"

    .line 23
    .line 24
    const-string v1, "###unregistObserver###"

    .line 25
    .line 26
    invoke-static {v0, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method


# virtual methods
.method public addDownloadForUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->startDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public getSDFilePath(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->DIRDOWNLOAD_PATH:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v0, "/"

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public pauseDownloadForUrl(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public regisetReceiver()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDownloadReceiver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$DownloadReceiver;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$DownloadReceiver;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$DownloadReceiver;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDownloadReceiver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$DownloadReceiver;

    .line 11
    .line 12
    new-instance v0, Landroid/content/IntentFilter;

    .line 13
    .line 14
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v1, "com.auraudio.music.action.DOWNLOAD_COMPLETE"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "android.intent.action.DOWNLOAD_RETRY"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sget-object v1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mContext:Landroid/content/Context;

    .line 28
    .line 29
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDownloadReceiver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$DownloadReceiver;

    .line 34
    .line 35
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public startDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {p0, p2, p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->getSDFilePath(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;

    .line 15
    .line 16
    invoke-direct {p2, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;-><init>(Landroid/net/Uri;)V

    .line 17
    .line 18
    .line 19
    new-instance p3, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v1, ""

    .line 25
    .line 26
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const-string p3, "DownloadClient"

    .line 37
    .line 38
    invoke-static {p3, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    const/4 p1, 0x0

    .line 42
    invoke-virtual {p2, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;->setShowRunningNotification(Z)Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;

    .line 43
    .line 44
    .line 45
    invoke-static {v0}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p2, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;->setDestinationUri(Landroid/net/Uri;)Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDownloadManager:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 53
    .line 54
    invoke-virtual {v0, p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;->enqueue(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;)J

    .line 55
    .line 56
    .line 57
    move-result-wide v0

    .line 58
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDownId:J

    .line 59
    .line 60
    new-instance p2, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    const-string v0, "downId      ------     "

    .line 66
    .line 67
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDownId:J

    .line 71
    .line 72
    invoke-virtual {p2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-static {p3, p2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    new-instance p2, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;

    .line 83
    .line 84
    invoke-direct {p2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;-><init>()V

    .line 85
    .line 86
    .line 87
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDownId:J

    .line 88
    .line 89
    const/4 p3, 0x1

    .line 90
    new-array p3, p3, [J

    .line 91
    .line 92
    aput-wide v0, p3, p1

    .line 93
    .line 94
    invoke-virtual {p2, p3}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;->setFilterById([J)Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iget-object p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDownloadManager:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 99
    .line 100
    invoke-virtual {p2, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;->query(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;)Landroid/database/Cursor;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mProgressCursor:Landroid/database/Cursor;

    .line 105
    .line 106
    return-void
.end method

.method public unregistReceiver()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDownloadReceiver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$DownloadReceiver;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDownloadReceiver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$DownloadReceiver;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->mDownloadReceiver:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$DownloadReceiver;

    .line 18
    .line 19
    :cond_0
    return-void
.end method
