.class public final Lcom/hiby/uatlib/UATlib;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/uatlib/UATlib$Events;,
        Lcom/hiby/uatlib/UATlib$UATlibStatus;,
        Lcom/hiby/uatlib/UATlib$serviceMessageHandler;,
        Lcom/hiby/uatlib/UATlib$UATlibMassage;,
        Lcom/hiby/uatlib/UATlib$UATlibEventNotify;,
        Lcom/hiby/uatlib/UATlib$Keys;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "UATlib"

.field private static allowFrameSize:J = 0x0L

.field private static backgroundTaskHandler:Landroid/os/Handler; = null

.field static final bindServiceRunnable:Ljava/lang/Runnable;

.field private static currentConf:Lcom/hiby/uatlib/UATlibConf; = null

.field private static currentDev:Lcom/hiby/uatlib/UATlibDevice; = null

.field private static currentSocket:Landroid/bluetooth/BluetoothSocket; = null

.field private static currentStatus:Lcom/hiby/uatlib/UATlib$UATlibStatus; = null

.field private static final data_size:I = 0x1000

.field private static instance:Lcom/hiby/uatlib/UATlib; = null

.field private static mBinded:Z = false

.field private static mConnection:Landroid/content/ServiceConnection;

.field private static mContext:Landroid/content/Context;

.field private static mLocalVolume:I

.field private static mService:Lcom/hiby/uatlib/UATlibService;

.field private static mSessionId:I

.field private static noDataTimeout:J

.field private static final requestDataRunable:Ljava/lang/Runnable;

.field private static final setVolumeRunnable:Ljava/lang/Runnable;

.field private static startRequestData:Z

.field private static final startStreamRunnable:Ljava/lang/Runnable;

.field private static taskHandler:Landroid/os/Handler;

.field static final unbindServiceRunnable:Ljava/lang/Runnable;

.field private static writeBuffer:Lcom/hiby/uatlib/CircularByteBuffer;


# instance fields
.field public eventNotifies:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lcom/hiby/uatlib/UATlib$UATlibEventNotify;",
            ">;"
        }
    .end annotation
.end field

.field private final libMessageHandler:Lcom/hiby/uatlib/UATlib$serviceMessageHandler;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib$UATlibStatus;->Disconnected:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 2
    .line 3
    sput-object v0, Lcom/hiby/uatlib/UATlib;->currentStatus:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    sput v0, Lcom/hiby/uatlib/UATlib;->mSessionId:I

    .line 7
    .line 8
    sput v0, Lcom/hiby/uatlib/UATlib;->mLocalVolume:I

    .line 9
    .line 10
    new-instance v0, Lcom/hiby/uatlib/UATlib$6;

    .line 11
    .line 12
    invoke-direct {v0}, Lcom/hiby/uatlib/UATlib$6;-><init>()V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lcom/hiby/uatlib/UATlib;->bindServiceRunnable:Ljava/lang/Runnable;

    .line 16
    .line 17
    new-instance v0, Lcom/hiby/uatlib/UATlib$7;

    .line 18
    .line 19
    invoke-direct {v0}, Lcom/hiby/uatlib/UATlib$7;-><init>()V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lcom/hiby/uatlib/UATlib;->unbindServiceRunnable:Ljava/lang/Runnable;

    .line 23
    .line 24
    new-instance v0, Lcom/hiby/uatlib/UATlib$8;

    .line 25
    .line 26
    invoke-direct {v0}, Lcom/hiby/uatlib/UATlib$8;-><init>()V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/hiby/uatlib/UATlib;->requestDataRunable:Ljava/lang/Runnable;

    .line 30
    .line 31
    new-instance v0, Lcom/hiby/uatlib/UATlib$9;

    .line 32
    .line 33
    invoke-direct {v0}, Lcom/hiby/uatlib/UATlib$9;-><init>()V

    .line 34
    .line 35
    .line 36
    sput-object v0, Lcom/hiby/uatlib/UATlib;->startStreamRunnable:Ljava/lang/Runnable;

    .line 37
    .line 38
    new-instance v0, Lcom/hiby/uatlib/UATlib$10;

    .line 39
    .line 40
    invoke-direct {v0}, Lcom/hiby/uatlib/UATlib$10;-><init>()V

    .line 41
    .line 42
    .line 43
    sput-object v0, Lcom/hiby/uatlib/UATlib;->setVolumeRunnable:Ljava/lang/Runnable;

    .line 44
    .line 45
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/hiby/uatlib/UATlib;->eventNotifies:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 6
    .line 7
    new-instance v0, Lcom/hiby/uatlib/UATlib$1;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/hiby/uatlib/UATlib$1;-><init>(Lcom/hiby/uatlib/UATlib;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lcom/hiby/uatlib/UATlib;->mConnection:Landroid/content/ServiceConnection;

    .line 13
    .line 14
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/hiby/uatlib/UATlib;->eventNotifies:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/hiby/uatlib/UATlib;->startTaskHandler()V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0}, Lcom/hiby/uatlib/UATlib;->startBackgroundTask()V

    .line 25
    .line 26
    .line 27
    new-instance v0, Lcom/hiby/uatlib/UATlib$serviceMessageHandler;

    .line 28
    .line 29
    sget-object v1, Lcom/hiby/uatlib/UATlib;->backgroundTaskHandler:Landroid/os/Handler;

    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-direct {v0, p0, v1}, Lcom/hiby/uatlib/UATlib$serviceMessageHandler;-><init>(Lcom/hiby/uatlib/UATlib;Landroid/os/Looper;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/hiby/uatlib/UATlib;->libMessageHandler:Lcom/hiby/uatlib/UATlib$serviceMessageHandler;

    .line 39
    .line 40
    return-void
.end method

.method public static synthetic access$002(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlibService;
    .locals 0

    .line 1
    sput-object p0, Lcom/hiby/uatlib/UATlib;->mService:Lcom/hiby/uatlib/UATlibService;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/hiby/uatlib/UATlib;->mBinded:Z

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$1000()Landroid/content/ServiceConnection;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->mConnection:Landroid/content/ServiceConnection;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$102(Z)Z
    .locals 0

    .line 1
    sput-boolean p0, Lcom/hiby/uatlib/UATlib;->mBinded:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1100()Lcom/hiby/uatlib/CircularByteBuffer;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->writeBuffer:Lcom/hiby/uatlib/CircularByteBuffer;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1102(Lcom/hiby/uatlib/CircularByteBuffer;)Lcom/hiby/uatlib/CircularByteBuffer;
    .locals 0

    .line 1
    sput-object p0, Lcom/hiby/uatlib/UATlib;->writeBuffer:Lcom/hiby/uatlib/CircularByteBuffer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1200()Lcom/hiby/uatlib/UATlib;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->instance:Lcom/hiby/uatlib/UATlib;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1300()J
    .locals 2

    .line 1
    sget-wide v0, Lcom/hiby/uatlib/UATlib;->noDataTimeout:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$1302(J)J
    .locals 0

    .line 1
    sput-wide p0, Lcom/hiby/uatlib/UATlib;->noDataTimeout:J

    .line 2
    .line 3
    return-wide p0
.end method

.method public static synthetic access$1400()Ljava/lang/Runnable;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->requestDataRunable:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1500()Landroid/os/Handler;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->taskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1600()Lcom/hiby/uatlib/UATlibConf;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->currentConf:Lcom/hiby/uatlib/UATlibConf;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1700()I
    .locals 1

    .line 1
    sget v0, Lcom/hiby/uatlib/UATlib;->mLocalVolume:I

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$200()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$300()Lcom/hiby/uatlib/UATlib$UATlibStatus;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->currentStatus:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$302(Lcom/hiby/uatlib/UATlib$UATlibStatus;)Lcom/hiby/uatlib/UATlib$UATlibStatus;
    .locals 0

    .line 1
    sput-object p0, Lcom/hiby/uatlib/UATlib;->currentStatus:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400()I
    .locals 1

    .line 1
    sget v0, Lcom/hiby/uatlib/UATlib;->mSessionId:I

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$402(I)I
    .locals 0

    .line 1
    sput p0, Lcom/hiby/uatlib/UATlib;->mSessionId:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$500()Lcom/hiby/uatlib/UATlibDevice;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->currentDev:Lcom/hiby/uatlib/UATlibDevice;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$502(Lcom/hiby/uatlib/UATlibDevice;)Lcom/hiby/uatlib/UATlibDevice;
    .locals 0

    .line 1
    sput-object p0, Lcom/hiby/uatlib/UATlib;->currentDev:Lcom/hiby/uatlib/UATlibDevice;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/hiby/uatlib/UATlib;Lcom/hiby/uatlib/UATlib$Events;Landroid/os/Bundle;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hiby/uatlib/UATlib;->postEventOnBackgroundThread(Lcom/hiby/uatlib/UATlib$Events;Landroid/os/Bundle;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700()J
    .locals 2

    .line 1
    sget-wide v0, Lcom/hiby/uatlib/UATlib;->allowFrameSize:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$702(J)J
    .locals 0

    .line 1
    sput-wide p0, Lcom/hiby/uatlib/UATlib;->allowFrameSize:J

    .line 2
    .line 3
    return-wide p0
.end method

.method public static synthetic access$800()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/hiby/uatlib/UATlib;->startRequestData:Z

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$802(Z)Z
    .locals 0

    .line 1
    sput-boolean p0, Lcom/hiby/uatlib/UATlib;->startRequestData:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$900()Landroid/content/Context;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getInstance()Lcom/hiby/uatlib/UATlib;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    sget-object v0, Lcom/hiby/uatlib/UATlib;->instance:Lcom/hiby/uatlib/UATlib;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    new-instance v0, Lcom/hiby/uatlib/UATlib;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/hiby/uatlib/UATlib;-><init>()V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lcom/hiby/uatlib/UATlib;->instance:Lcom/hiby/uatlib/UATlib;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/hiby/uatlib/UATlib;->bindUATlibService()V

    .line 19
    .line 20
    .line 21
    :cond_1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->instance:Lcom/hiby/uatlib/UATlib;

    .line 22
    .line 23
    return-object v0
.end method

.method public static init(Landroid/content/Context;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/hiby/uatlib/UATlib;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-void
.end method

.method private postEventOnBackgroundThread(Lcom/hiby/uatlib/UATlib$Events;Landroid/os/Bundle;Z)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lcom/hiby/uatlib/UATlib$5;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1, p2, v0}, Lcom/hiby/uatlib/UATlib$5;-><init>(Lcom/hiby/uatlib/UATlib;Lcom/hiby/uatlib/UATlib$Events;Landroid/os/Bundle;Ljava/util/concurrent/CountDownLatch;)V

    .line 10
    .line 11
    .line 12
    sget-object p1, Lcom/hiby/uatlib/UATlib;->backgroundTaskHandler:Landroid/os/Handler;

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    if-eqz p3, :cond_0

    .line 18
    .line 19
    :try_start_0
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->await()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception p1

    .line 24
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 25
    .line 26
    .line 27
    :cond_0
    :goto_0
    return-void
.end method

.method private startBackgroundTask()V
    .locals 3

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->backgroundTaskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/os/HandlerThread;

    .line 6
    .line 7
    const-string v1, "LHDCLibBackgroundTask"

    .line 8
    .line 9
    const/16 v2, 0xa

    .line 10
    .line 11
    invoke-direct {v0, v1, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 15
    .line 16
    .line 17
    new-instance v1, Landroid/os/Handler;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-direct {v1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 24
    .line 25
    .line 26
    sput-object v1, Lcom/hiby/uatlib/UATlib;->backgroundTaskHandler:Landroid/os/Handler;

    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method private stopBackgroundTask()V
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->backgroundTaskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/os/HandlerThread;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    sput-object v0, Lcom/hiby/uatlib/UATlib;->backgroundTaskHandler:Landroid/os/Handler;

    .line 23
    .line 24
    :cond_0
    return-void
.end method


# virtual methods
.method public bindUATlibService()V
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "bindUATlibService"

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/hiby/uatlib/UATlib;->taskHandler:Landroid/os/Handler;

    .line 9
    .line 10
    sget-object v1, Lcom/hiby/uatlib/UATlib;->bindServiceRunnable:Ljava/lang/Runnable;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public closeSession()V
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->taskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/hiby/uatlib/UATlib$3;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/hiby/uatlib/UATlib$3;-><init>(Lcom/hiby/uatlib/UATlib;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public finalize()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/hiby/uatlib/UATlib;->stopBackgroundTask()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/hiby/uatlib/UATlib;->stopTaskHandler()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/hiby/uatlib/UATlib;->unbindUATlibService()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/hiby/uatlib/UATlib;->eventNotifies:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->clear()V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, Lcom/hiby/uatlib/UATlib;->eventNotifies:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 17
    .line 18
    sput-object v0, Lcom/hiby/uatlib/UATlib;->instance:Lcom/hiby/uatlib/UATlib;

    .line 19
    .line 20
    sput-object v0, Lcom/hiby/uatlib/UATlib;->mContext:Landroid/content/Context;

    .line 21
    .line 22
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public getMaxVolume()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, Lcom/hiby/uatlib/UATlib;->mSessionId:I

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/hiby/uatlib/UATlibJNI;->native_uatlib_get_max_volume(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public getVolume()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, Lcom/hiby/uatlib/UATlib;->mSessionId:I

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/hiby/uatlib/UATlibJNI;->native_uatlib_get_volume(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public openSession(Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->taskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/hiby/uatlib/UATlib$2;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/hiby/uatlib/UATlib$2;-><init>(Lcom/hiby/uatlib/UATlib;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public queryDeviceSampleRate()I
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->currentStatus:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibStatus;->SessionOpened:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/hiby/uatlib/UATlib;->TAG:Ljava/lang/String;

    .line 8
    .line 9
    const-string v1, "openSession request, request the device info"

    .line 10
    .line 11
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget v1, Lcom/hiby/uatlib/UATlib;->mSessionId:I

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/hiby/uatlib/UATlibJNI;->native_uatlib_get_support_sample_rate(I)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    return v0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    return v0
.end method

.method public removeEventCallback(Lcom/hiby/uatlib/UATlib$UATlibEventNotify;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/uatlib/UATlib;->eventNotifies:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public sendMessage(Lcom/hiby/uatlib/UATlib$UATlibMassage;Ljava/lang/Object;)V
    .locals 1

    .line 1
    new-instance v0, Landroid/os/Message;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    .line 4
    .line 5
    .line 6
    iget p1, p1, Lcom/hiby/uatlib/UATlib$UATlibMassage;->id:I

    .line 7
    .line 8
    iput p1, v0, Landroid/os/Message;->what:I

    .line 9
    .line 10
    instance-of p1, p2, Landroid/os/Bundle;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    check-cast p2, Landroid/os/Bundle;

    .line 15
    .line 16
    invoke-virtual {v0, p2}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iput-object p2, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 21
    .line 22
    :goto_0
    iget-object p1, p0, Lcom/hiby/uatlib/UATlib;->libMessageHandler:Lcom/hiby/uatlib/UATlib$serviceMessageHandler;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public setEventCallback(Lcom/hiby/uatlib/UATlib$UATlibEventNotify;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/uatlib/UATlib;->eventNotifies:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setVolume(I)V
    .locals 1

    .line 1
    sput p1, Lcom/hiby/uatlib/UATlib;->mLocalVolume:I

    .line 2
    .line 3
    sget-object p1, Lcom/hiby/uatlib/UATlib;->taskHandler:Landroid/os/Handler;

    .line 4
    .line 5
    sget-object v0, Lcom/hiby/uatlib/UATlib;->setVolumeRunnable:Ljava/lang/Runnable;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public startStream(Lcom/hiby/uatlib/UATlibConf;)V
    .locals 4

    .line 1
    iget v0, p1, Lcom/hiby/uatlib/UATlibConf;->SampleRate:I

    .line 2
    .line 3
    const v1, 0xac44

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    const v1, 0xbb80

    .line 10
    .line 11
    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    const v1, 0x15888

    .line 15
    .line 16
    .line 17
    if-eq v0, v1, :cond_0

    .line 18
    .line 19
    const v1, 0x17700

    .line 20
    .line 21
    .line 22
    if-eq v0, v1, :cond_0

    .line 23
    .line 24
    const v1, 0x2b110

    .line 25
    .line 26
    .line 27
    if-eq v0, v1, :cond_0

    .line 28
    .line 29
    const v1, 0x2ee00

    .line 30
    .line 31
    .line 32
    if-eq v0, v1, :cond_0

    .line 33
    .line 34
    sget-object v0, Lcom/hiby/uatlib/UATlib;->TAG:Ljava/lang/String;

    .line 35
    .line 36
    new-instance v1, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v3, "Unsupported sample rate("

    .line 42
    .line 43
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget p1, p1, Lcom/hiby/uatlib/UATlibConf;->SampleRate:I

    .line 47
    .line 48
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string p1, ")"

    .line 52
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
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    sput-object v2, Lcom/hiby/uatlib/UATlib;->currentConf:Lcom/hiby/uatlib/UATlibConf;

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    iget v0, p1, Lcom/hiby/uatlib/UATlibConf;->BitsPerSample:I

    .line 67
    .line 68
    const/16 v1, 0x20

    .line 69
    .line 70
    if-eq v0, v1, :cond_1

    .line 71
    .line 72
    const/16 v1, 0x10

    .line 73
    .line 74
    if-eq v0, v1, :cond_1

    .line 75
    .line 76
    sget-object v0, Lcom/hiby/uatlib/UATlib;->TAG:Ljava/lang/String;

    .line 77
    .line 78
    new-instance v1, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 81
    .line 82
    .line 83
    const-string v3, "Unsupported sample format("

    .line 84
    .line 85
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget p1, p1, Lcom/hiby/uatlib/UATlibConf;->BitsPerSample:I

    .line 89
    .line 90
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string p1, " bits)"

    .line 94
    .line 95
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    sput-object v2, Lcom/hiby/uatlib/UATlib;->currentConf:Lcom/hiby/uatlib/UATlibConf;

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_1
    sput-object p1, Lcom/hiby/uatlib/UATlib;->currentConf:Lcom/hiby/uatlib/UATlibConf;

    .line 109
    .line 110
    sget-object p1, Lcom/hiby/uatlib/UATlib;->taskHandler:Landroid/os/Handler;

    .line 111
    .line 112
    sget-object v0, Lcom/hiby/uatlib/UATlib;->startStreamRunnable:Ljava/lang/Runnable;

    .line 113
    .line 114
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 115
    .line 116
    .line 117
    :goto_0
    return-void
.end method

.method public startTaskHandler()V
    .locals 3

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->taskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/os/HandlerThread;

    .line 6
    .line 7
    const-string v1, "UATlibForegroundTask"

    .line 8
    .line 9
    const/16 v2, 0x13

    .line 10
    .line 11
    invoke-direct {v0, v1, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 15
    .line 16
    .line 17
    new-instance v1, Landroid/os/Handler;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-direct {v1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 24
    .line 25
    .line 26
    sput-object v1, Lcom/hiby/uatlib/UATlib;->taskHandler:Landroid/os/Handler;

    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public stopStream()V
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->taskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/uatlib/UATlib;->requestDataRunable:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/hiby/uatlib/UATlib;->taskHandler:Landroid/os/Handler;

    .line 9
    .line 10
    new-instance v1, Lcom/hiby/uatlib/UATlib$4;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/hiby/uatlib/UATlib$4;-><init>(Lcom/hiby/uatlib/UATlib;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public stopTaskHandler()V
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->taskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/os/HandlerThread;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    sput-object v0, Lcom/hiby/uatlib/UATlib;->taskHandler:Landroid/os/Handler;

    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public unbindUATlibService()V
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "unbindUATlibService"

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/hiby/uatlib/UATlib;->taskHandler:Landroid/os/Handler;

    .line 9
    .line 10
    sget-object v1, Lcom/hiby/uatlib/UATlib;->unbindServiceRunnable:Ljava/lang/Runnable;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public writeStream([BI)V
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib;->currentStatus:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibStatus;->StreamStarted:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/hiby/uatlib/UATlib;->writeBuffer:Lcom/hiby/uatlib/CircularByteBuffer;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, p1, v1, p2}, Lcom/hiby/uatlib/CircularByteBuffer;->put([BII)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eq p1, p2, :cond_0

    .line 17
    .line 18
    sget-object p1, Lcom/hiby/uatlib/UATlib;->TAG:Ljava/lang/String;

    .line 19
    .line 20
    const-string p2, "write stream fail, drop some data"

    .line 21
    .line 22
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
