.class public final Lcom/savitech_ic/lhdclib/LHDCLib;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/savitech_ic/lhdclib/LHDCLib$DebugOuput;,
        Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;,
        Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibEventNotify;,
        Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;,
        Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;,
        Lcom/savitech_ic/lhdclib/LHDCLib$Events;,
        Lcom/savitech_ic/lhdclib/LHDCLib$Keys;
    }
.end annotation


# static fields
.field public static final BTN_NEXT:I = 0x4b

.field public static final BTN_PAUSE:I = 0x46

.field public static final BTN_PLAY:I = 0x44

.field public static final BTN_PLAY_PAUSE:I = 0x71

.field public static final BTN_PREV:I = 0x4c

.field protected static final EX_ID_FILE_DATA:I = 0x1

.field protected static final EX_ID_PREFIX:I = 0x8000

.field protected static final EX_ID_READ_FILE:I = 0x0

.field protected static final EX_ID_SYNC:I = 0x2

.field protected static final ID_ALLOW_TX_FRAME:I = 0xd2

.field protected static final ID_ALLOW_TX_SIZE:I = 0xd3

.field protected static final ID_CLOSE_SESSION:I = 0xc2

.field protected static final ID_DATA:I = 0xc5

.field protected static final ID_EX_CMD:I = 0xc9

.field protected static final ID_GET_VOLUME:I = 0xc6

.field protected static final ID_MAX:I = 0xd1

.field protected static final ID_MIN:I = 0xc0

.field protected static final ID_NOTIFY:I = 0xc9

.field protected static final ID_NOTIFY_AVRCP_KEY:I = 0xce

.field protected static final ID_NOTIFY_DEVICE_INFO:I = 0xca

.field protected static final ID_NOTIFY_ERROR:I = 0xcd

.field protected static final ID_NOTIFY_KEEP_ALIVE:I = 0xd0

.field protected static final ID_NOTIFY_STREAM:I = 0xcc

.field protected static final ID_NOTIFY_TEST_RESULT:I = 0xcf

.field protected static final ID_NOTIFY_VOLUME:I = 0xcb

.field protected static final ID_OPEN_SESSION:I = 0xc1

.field protected static final ID_RESET_STREAM:I = 0xd4

.field protected static final ID_SET_VOLUME:I = 0xc7

.field protected static final ID_START_STREAM:I = 0xc3

.field protected static final ID_STOP_STREAM:I = 0xc4

.field protected static final ID_UPGRADE_FW:I = 0xc8

.field protected static final PARAM_ALLOWSIZE:I = 0x1b

.field protected static final PARAM_AVRCP_ID:I = 0x11

.field protected static final PARAM_BD_ADDR:I = 0xb

.field protected static final PARAM_BITS_PER_SAMPLE:I = 0x6

.field protected static final PARAM_CODEC:I = 0x17

.field protected static final PARAM_DEVICE_NAME:I = 0x9

.field protected static final PARAM_ERROR:I = 0x2

.field protected static final PARAM_EX_ID:I = 0x13

.field protected static final PARAM_FILE_DATA:I = 0x15

.field protected static final PARAM_FILE_NAME:I = 0x14

.field protected static final PARAM_FW_VERSION:I = 0xa

.field protected static final PARAM_LATENCY:I = 0x18

.field protected static final PARAM_MAX:I = 0x1a

.field protected static final PARAM_MAX_KBPS:I = 0x19

.field protected static final PARAM_MFG_FW_VERSION:I = 0xe

.field protected static final PARAM_MFG_NAME:I = 0xd

.field protected static final PARAM_MIN:I = 0x1

.field protected static final PARAM_MODEL_NAME:I = 0xc

.field protected static final PARAM_OPTION:I = 0x16

.field protected static final PARAM_PID:I = 0x10

.field protected static final PARAM_PROTOCOL_STRING:I = 0x4

.field protected static final PARAM_SAMPLE_RATE:I = 0x5

.field protected static final PARAM_SESSION_ID:I = 0x3

.field protected static final PARAM_STREAM:I = 0x8

.field protected static final PARAM_TEST:I = 0x12

.field protected static final PARAM_VID:I = 0xf

.field protected static final PARAM_VOLUME:I = 0x7

.field private static final TAG:Ljava/lang/String; = "LHDCLib"

.field private static final TEST_DISABLED:I = 0x0

.field private static final TEST_RFCOMM_RX:I = 0x1

.field private static final TEST_RFCOMM_RX_TX:I = 0x3

.field private static final TEST_RFCOMM_TX:I = 0x2

.field private static appContext:Landroid/content/Context; = null

.field private static backgroundTaskHandler:Landroid/os/Handler; = null

.field static final bindServiceRunnable:Ljava/lang/Runnable;

.field private static binded:Z = false

.field private static final readInput:Ljava/lang/Runnable;

.field private static final requestDataRunable:Ljava/lang/Runnable;

.field private static self:Lcom/savitech_ic/lhdclib/LHDCLib;

.field private static final startStreamRunnable:Ljava/lang/Runnable;

.field private static final startTestStreamRunnable:Ljava/lang/Runnable;

.field private static taskHandler:Landroid/os/Handler;

.field static final unbindService:Ljava/lang/Runnable;

.field protected static final upgradeFirmwareTimerRunnable:Ljava/lang/Runnable;


# instance fields
.field private _upgradeFirmwarePercentage:I

.field private _upgradeFirmwareTotalJobs:I

.field private allowFrameSize:I

.field private allowWriteSize:I

.field private btInputStream:Ljava/io/InputStream;

.field private btOutputStream:Ljava/io/OutputStream;

.field private connection:Landroid/content/ServiceConnection;

.field private currentConf:Lcom/savitech_ic/lhdclib/LHDCConf;

.field private currentDev:Lcom/savitech_ic/lhdclib/LHDCDevice;

.field public eventNotifies:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibEventNotify;",
            ">;"
        }
    .end annotation
.end field

.field private frame_no:I

.field public isTestMode:Z

.field private lhdcService:Lcom/savitech_ic/lhdclib/LHDCService;

.field private final libMessageHandler:Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;

.field private noDataTimeout:J

.field private final onePackageData:[B

.field private startRequestData:Z

.field public status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

.field private writeBuffer:Lcom/savitech_ic/lhdclib/ByteRingBuffer;

.field private final writeSyncObj:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCLib$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/savitech_ic/lhdclib/LHDCLib$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->readInput:Ljava/lang/Runnable;

    .line 7
    .line 8
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCLib$3;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/savitech_ic/lhdclib/LHDCLib$3;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->bindServiceRunnable:Ljava/lang/Runnable;

    .line 14
    .line 15
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCLib$4;

    .line 16
    .line 17
    invoke-direct {v0}, Lcom/savitech_ic/lhdclib/LHDCLib$4;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->unbindService:Ljava/lang/Runnable;

    .line 21
    .line 22
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCLib$5;

    .line 23
    .line 24
    invoke-direct {v0}, Lcom/savitech_ic/lhdclib/LHDCLib$5;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->upgradeFirmwareTimerRunnable:Ljava/lang/Runnable;

    .line 28
    .line 29
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCLib$6;

    .line 30
    .line 31
    invoke-direct {v0}, Lcom/savitech_ic/lhdclib/LHDCLib$6;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->startStreamRunnable:Ljava/lang/Runnable;

    .line 35
    .line 36
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCLib$7;

    .line 37
    .line 38
    invoke-direct {v0}, Lcom/savitech_ic/lhdclib/LHDCLib$7;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->startTestStreamRunnable:Ljava/lang/Runnable;

    .line 42
    .line 43
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCLib$8;

    .line 44
    .line 45
    invoke-direct {v0}, Lcom/savitech_ic/lhdclib/LHDCLib$8;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->requestDataRunable:Ljava/lang/Runnable;

    .line 49
    .line 50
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
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->eventNotifies:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->currentDev:Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->currentConf:Lcom/savitech_ic/lhdclib/LHDCConf;

    .line 10
    .line 11
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->Disconnected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->startRequestData:Z

    .line 17
    .line 18
    new-instance v1, Ljava/lang/Object;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->writeSyncObj:Ljava/lang/Object;

    .line 24
    .line 25
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$2;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Lcom/savitech_ic/lhdclib/LHDCLib$2;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib;)V

    .line 28
    .line 29
    .line 30
    iput-object v1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->connection:Landroid/content/ServiceConnection;

    .line 31
    .line 32
    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->allowWriteSize:I

    .line 33
    .line 34
    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->allowFrameSize:I

    .line 35
    .line 36
    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->frame_no:I

    .line 37
    .line 38
    iput-boolean v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->isTestMode:Z

    .line 39
    .line 40
    const-wide/16 v0, 0x0

    .line 41
    .line 42
    iput-wide v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->noDataTimeout:J

    .line 43
    .line 44
    const/16 v0, 0x800

    .line 45
    .line 46
    new-array v0, v0, [B

    .line 47
    .line 48
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->onePackageData:[B

    .line 49
    .line 50
    const/4 v0, -0x1

    .line 51
    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->_upgradeFirmwarePercentage:I

    .line 52
    .line 53
    iput v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->_upgradeFirmwareTotalJobs:I

    .line 54
    .line 55
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 56
    .line 57
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 58
    .line 59
    .line 60
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->eventNotifies:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/savitech_ic/lhdclib/LHDCLib;->startTaskHandler()V

    .line 63
    .line 64
    .line 65
    invoke-direct {p0}, Lcom/savitech_ic/lhdclib/LHDCLib;->startBackgroundTask()V

    .line 66
    .line 67
    .line 68
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;

    .line 69
    .line 70
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib;->backgroundTaskHandler:Landroid/os/Handler;

    .line 71
    .line 72
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-direct {v0, p0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib;Landroid/os/Looper;)V

    .line 77
    .line 78
    .line 79
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->libMessageHandler:Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;

    .line 80
    .line 81
    return-void
.end method

.method public static EnableDebug()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Not yet implemented"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public static synthetic access$000()Lcom/savitech_ic/lhdclib/LHDCLib;
    .locals 1

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$100(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCDevice;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->currentDev:Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/ByteRingBuffer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->writeBuffer:Lcom/savitech_ic/lhdclib/ByteRingBuffer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1002(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/ByteRingBuffer;)Lcom/savitech_ic/lhdclib/ByteRingBuffer;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->writeBuffer:Lcom/savitech_ic/lhdclib/ByteRingBuffer;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$102(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCDevice;)Lcom/savitech_ic/lhdclib/LHDCDevice;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->currentDev:Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1100(Lcom/savitech_ic/lhdclib/LHDCLib;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->allowWriteSize:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1102(Lcom/savitech_ic/lhdclib/LHDCLib;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->allowWriteSize:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1200()Ljava/lang/Runnable;
    .locals 1

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->requestDataRunable:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1300()Landroid/os/Handler;
    .locals 1

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1400(Lcom/savitech_ic/lhdclib/LHDCLib;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->allowFrameSize:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1402(Lcom/savitech_ic/lhdclib/LHDCLib;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->allowFrameSize:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1410(Lcom/savitech_ic/lhdclib/LHDCLib;)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->allowFrameSize:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, -0x1

    .line 4
    .line 5
    iput v1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->allowFrameSize:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic access$1500(Lcom/savitech_ic/lhdclib/LHDCLib;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->frame_no:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1502(Lcom/savitech_ic/lhdclib/LHDCLib;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->frame_no:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1508(Lcom/savitech_ic/lhdclib/LHDCLib;)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->frame_no:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    iput v1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->frame_no:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic access$1600()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1700(Lcom/savitech_ic/lhdclib/LHDCLib;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/savitech_ic/lhdclib/LHDCLib;->pollIn()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1800()Ljava/lang/Runnable;
    .locals 1

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->readInput:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1900()Landroid/os/Handler;
    .locals 1

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->backgroundTaskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$200(Lcom/savitech_ic/lhdclib/LHDCLib;Ljava/io/OutputStream;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->startWriteThread(Ljava/io/OutputStream;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCService;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->lhdcService:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2002(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCService;)Lcom/savitech_ic/lhdclib/LHDCService;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->lhdcService:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$2100()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/savitech_ic/lhdclib/LHDCLib;->binded:Z

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$2102(Z)Z
    .locals 0

    .line 1
    sput-boolean p0, Lcom/savitech_ic/lhdclib/LHDCLib;->binded:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$2200()Landroid/content/Context;
    .locals 1

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->appContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$2300(Lcom/savitech_ic/lhdclib/LHDCLib;)Landroid/content/ServiceConnection;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->connection:Landroid/content/ServiceConnection;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2400(Lcom/savitech_ic/lhdclib/LHDCLib;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->_upgradeFirmwareTotalJobs:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$2402(Lcom/savitech_ic/lhdclib/LHDCLib;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->_upgradeFirmwareTotalJobs:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$2500(Lcom/savitech_ic/lhdclib/LHDCLib;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->_upgradeFirmwarePercentage:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$2502(Lcom/savitech_ic/lhdclib/LHDCLib;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->_upgradeFirmwarePercentage:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$2600(Lcom/savitech_ic/lhdclib/LHDCLib;)[B
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->onePackageData:[B

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/savitech_ic/lhdclib/LHDCLib;Ljava/io/InputStream;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->startReadThread(Ljava/io/InputStream;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/savitech_ic/lhdclib/LHDCLib;->postEventOnBackgroundThread(Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/savitech_ic/lhdclib/LHDCLib;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/savitech_ic/lhdclib/LHDCLib;->stopReadThread()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/savitech_ic/lhdclib/LHDCLib;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/savitech_ic/lhdclib/LHDCLib;->stopWriteThread()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCConf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->currentConf:Lcom/savitech_ic/lhdclib/LHDCConf;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/savitech_ic/lhdclib/LHDCLib;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->noDataTimeout:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$802(Lcom/savitech_ic/lhdclib/LHDCLib;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->noDataTimeout:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic access$900(Lcom/savitech_ic/lhdclib/LHDCLib;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->startRequestData:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$902(Lcom/savitech_ic/lhdclib/LHDCLib;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->startRequestData:Z

    .line 2
    .line 3
    return p1
.end method

.method public static getVersion()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "1.2.10-2018-03-16-build-1817"

    .line 2
    .line 3
    return-object v0
.end method

.method public static init(Landroid/content/Context;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/savitech_ic/lhdclib/LHDCLib;->appContext:Landroid/content/Context;

    .line 2
    .line 3
    return-void
.end method

.method private pollIn()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/savitech_ic/lhdclib/LHDCLib;->btInputStream:Ljava/io/InputStream;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :cond_0
    :goto_0
    :try_start_0
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 7
    .line 8
    iget-object v1, v1, Lcom/savitech_ic/lhdclib/LHDCLib;->btInputStream:Ljava/io/InputStream;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/io/InputStream;->available()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-lez v1, :cond_1

    .line 15
    .line 16
    const/16 v1, 0x80

    .line 17
    .line 18
    new-array v1, v1, [B

    .line 19
    .line 20
    sget-object v2, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 21
    .line 22
    iget-object v2, v2, Lcom/savitech_ic/lhdclib/LHDCLib;->btInputStream:Ljava/io/InputStream;

    .line 23
    .line 24
    invoke-virtual {v2, v1}, Ljava/io/InputStream;->read([B)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-lez v2, :cond_0

    .line 29
    .line 30
    invoke-static {v1, v2}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->parseRecvCommand([BI)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    monitor-exit v0

    .line 37
    return-void

    .line 38
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    throw v1
.end method

.method private postEventOnBackgroundThread(Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V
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
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$9;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1, p2, v0}, Lcom/savitech_ic/lhdclib/LHDCLib$9;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Ljava/util/concurrent/CountDownLatch;)V

    .line 10
    .line 11
    .line 12
    sget-object p1, Lcom/savitech_ic/lhdclib/LHDCLib;->backgroundTaskHandler:Landroid/os/Handler;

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

.method public static sharedLib()Lcom/savitech_ic/lhdclib/LHDCLib;
    .locals 1

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->appContext:Landroid/content/Context;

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
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;-><init>()V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->bindSaviMgrService()V

    .line 19
    .line 20
    .line 21
    :cond_1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 22
    .line 23
    return-object v0
.end method

.method private startBackgroundTask()V
    .locals 3

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->backgroundTaskHandler:Landroid/os/Handler;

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
    sput-object v1, Lcom/savitech_ic/lhdclib/LHDCLib;->backgroundTaskHandler:Landroid/os/Handler;

    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method private startReadThread(Ljava/io/InputStream;)V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->btInputStream:Ljava/io/InputStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 11
    .line 12
    .line 13
    :cond_0
    :goto_0
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->btInputStream:Ljava/io/InputStream;

    .line 14
    .line 15
    sget-object p1, Lcom/savitech_ic/lhdclib/LHDCLib;->backgroundTaskHandler:Landroid/os/Handler;

    .line 16
    .line 17
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->readInput:Ljava/lang/Runnable;

    .line 18
    .line 19
    const-wide/16 v1, 0x14

    .line 20
    .line 21
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private startWriteThread(Ljava/io/OutputStream;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->writeSyncObj:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->btOutputStream:Ljava/io/OutputStream;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    goto :goto_1

    .line 14
    :catch_0
    move-exception v1

    .line 15
    :try_start_1
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 16
    .line 17
    .line 18
    :cond_0
    :goto_0
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->btOutputStream:Ljava/io/OutputStream;

    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :goto_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method private stopBackgroundTask()V
    .locals 1

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->backgroundTaskHandler:Landroid/os/Handler;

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
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->backgroundTaskHandler:Landroid/os/Handler;

    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method private stopReadThread()V
    .locals 2

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->backgroundTaskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib;->readInput:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->btInputStream:Ljava/io/InputStream;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception v0

    .line 17
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 18
    .line 19
    .line 20
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->btInputStream:Ljava/io/InputStream;

    .line 22
    .line 23
    return-void
.end method

.method private stopWriteThread()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->writeSyncObj:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->btOutputStream:Ljava/io/OutputStream;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    goto :goto_1

    .line 14
    :catch_0
    move-exception v1

    .line 15
    :try_start_1
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 16
    .line 17
    .line 18
    :cond_0
    :goto_0
    const/4 v1, 0x0

    .line 19
    iput-object v1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->btOutputStream:Ljava/io/OutputStream;

    .line 20
    .line 21
    monitor-exit v0

    .line 22
    return-void

    .line 23
    :goto_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    throw v1
.end method


# virtual methods
.method public _writeStream([B)V
    .locals 2

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/savitech_ic/lhdclib/LHDCLib;->btOutputStream:Ljava/io/OutputStream;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->writeSyncObj:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 11
    .line 12
    iget-object v1, v1, Lcom/savitech_ic/lhdclib/LHDCLib;->btOutputStream:Ljava/io/OutputStream;

    .line 13
    .line 14
    invoke-virtual {v1, p1}, Ljava/io/OutputStream;->write([B)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    :try_start_1
    monitor-exit v0

    .line 18
    goto :goto_1

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_0

    .line 21
    :catch_0
    move-exception p1

    .line 22
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 23
    .line 24
    .line 25
    monitor-exit v0

    .line 26
    return-void

    .line 27
    :goto_0
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw p1

    .line 29
    :cond_0
    :goto_1
    return-void
.end method

.method public bindSaviMgrService()V
    .locals 2

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib;->bindServiceRunnable:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public closeSession()V
    .locals 2

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$13;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/savitech_ic/lhdclib/LHDCLib$13;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib;)V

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
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->stopBackgroundTask()V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->stopTaskHandler()V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->unbindSaviMgrService()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/savitech_ic/lhdclib/LHDCLib;->stopReadThread()V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/savitech_ic/lhdclib/LHDCLib;->stopWriteThread()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->eventNotifies:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->clear()V

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->eventNotifies:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 29
    .line 30
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 31
    .line 32
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->appContext:Landroid/content/Context;

    .line 33
    .line 34
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public getFirmwareInformation([B)Lcom/savitech_ic/lhdclib/LHDCFwInfo;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->getFirmwareInformation([B)Lcom/savitech_ic/lhdclib/LHDCFwInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getVolume()V
    .locals 2

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$11;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/savitech_ic/lhdclib/LHDCLib$11;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public isSupport24Bits()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->isSupport24Bits()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public isSupport96KSR()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->isSupport96KSR()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public isSupportedVolumeChangedNotify()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->isSupportedVolumeChanged()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public openSession(Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$12;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/savitech_ic/lhdclib/LHDCLib$12;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public queryDeviceInfo()V
    .locals 4

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    const-class v1, Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(Ljava/lang/ClassLoader;)V

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->BTDevice:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 13
    .line 14
    iget-object v1, v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->name:Ljava/lang/String;

    .line 15
    .line 16
    sget-object v2, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 17
    .line 18
    iget-object v2, v2, Lcom/savitech_ic/lhdclib/LHDCLib;->currentDev:Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 21
    .line 22
    .line 23
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 24
    .line 25
    sget-object v2, Lcom/savitech_ic/lhdclib/LHDCLib$Events;->DeviceInfoUpdated:Lcom/savitech_ic/lhdclib/LHDCLib$Events;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-direct {v1, v2, v0, v3}, Lcom/savitech_ic/lhdclib/LHDCLib;->postEventOnBackgroundThread(Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public removeEventCallback(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibEventNotify;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->eventNotifies:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V
    .locals 1

    .line 1
    new-instance v0, Landroid/os/Message;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    .line 4
    .line 5
    .line 6
    iget p1, p1, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->id:I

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
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->libMessageHandler:Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public setEventCallback(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibEventNotify;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->eventNotifies:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setTargetBitRate(I)V
    .locals 2

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$14;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/savitech_ic/lhdclib/LHDCLib$14;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib;I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setVolume(I)V
    .locals 2

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$10;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/savitech_ic/lhdclib/LHDCLib$10;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib;I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public startRequestData()V
    .locals 2

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "Start request"

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    iput-boolean v1, v0, Lcom/savitech_ic/lhdclib/LHDCLib;->startRequestData:Z

    .line 12
    .line 13
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib;->requestDataRunable:Ljava/lang/Runnable;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public startStream(Lcom/savitech_ic/lhdclib/LHDCConf;)V
    .locals 4

    .line 1
    iget v0, p1, Lcom/savitech_ic/lhdclib/LHDCConf;->SampleRate:I

    .line 2
    .line 3
    const v1, 0xbb80

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    const v1, 0xac44

    .line 10
    .line 11
    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    const v1, 0x17700

    .line 15
    .line 16
    .line 17
    if-eq v0, v1, :cond_0

    .line 18
    .line 19
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->TAG:Ljava/lang/String;

    .line 20
    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v3, "Unsupported sample rate("

    .line 27
    .line 28
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget p1, p1, Lcom/savitech_ic/lhdclib/LHDCConf;->SampleRate:I

    .line 32
    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string p1, ")"

    .line 37
    .line 38
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    iput-object v2, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->currentConf:Lcom/savitech_ic/lhdclib/LHDCConf;

    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    iget v0, p1, Lcom/savitech_ic/lhdclib/LHDCConf;->BitsPerSample:I

    .line 52
    .line 53
    const/16 v1, 0x18

    .line 54
    .line 55
    if-eq v0, v1, :cond_1

    .line 56
    .line 57
    const/16 v1, 0x10

    .line 58
    .line 59
    if-eq v0, v1, :cond_1

    .line 60
    .line 61
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->TAG:Ljava/lang/String;

    .line 62
    .line 63
    new-instance v1, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    const-string v3, "Unsupported sample format("

    .line 69
    .line 70
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    iget p1, p1, Lcom/savitech_ic/lhdclib/LHDCConf;->BitsPerSample:I

    .line 74
    .line 75
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string p1, " bits)"

    .line 79
    .line 80
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    iput-object v2, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->currentConf:Lcom/savitech_ic/lhdclib/LHDCConf;

    .line 91
    .line 92
    return-void

    .line 93
    :cond_1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->currentConf:Lcom/savitech_ic/lhdclib/LHDCConf;

    .line 94
    .line 95
    sget-object p1, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 96
    .line 97
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->startStreamRunnable:Ljava/lang/Runnable;

    .line 98
    .line 99
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method public startTaskHandler()V
    .locals 3

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/os/HandlerThread;

    .line 6
    .line 7
    const-string v1, "LHDCLibForegroundTask"

    .line 8
    .line 9
    const/16 v2, -0x13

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
    sput-object v1, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public startTestStream()V
    .locals 2

    .line 1
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCConf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/savitech_ic/lhdclib/LHDCConf;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->currentConf:Lcom/savitech_ic/lhdclib/LHDCConf;

    .line 7
    .line 8
    const v1, 0xbb80

    .line 9
    .line 10
    .line 11
    iput v1, v0, Lcom/savitech_ic/lhdclib/LHDCConf;->SampleRate:I

    .line 12
    .line 13
    const/16 v1, 0x10

    .line 14
    .line 15
    iput v1, v0, Lcom/savitech_ic/lhdclib/LHDCConf;->BitsPerSample:I

    .line 16
    .line 17
    const/16 v1, 0x294

    .line 18
    .line 19
    iput v1, v0, Lcom/savitech_ic/lhdclib/LHDCConf;->DataRate:I

    .line 20
    .line 21
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 22
    .line 23
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib;->startTestStreamRunnable:Ljava/lang/Runnable;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public stopRequestData()V
    .locals 3

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, v0, Lcom/savitech_ic/lhdclib/LHDCLib;->startRequestData:Z

    .line 5
    .line 6
    sget-object v2, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    iput v1, v0, Lcom/savitech_ic/lhdclib/LHDCLib;->allowWriteSize:I

    .line 11
    .line 12
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->requestDataRunable:Ljava/lang/Runnable;

    .line 13
    .line 14
    invoke-virtual {v2, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public stopStream()V
    .locals 2

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->stopRequestData()V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 7
    .line 8
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$15;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lcom/savitech_ic/lhdclib/LHDCLib$15;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public stopTaskHandler()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->startRequestData:Z

    .line 3
    .line 4
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib;->requestDataRunable:Ljava/lang/Runnable;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/os/HandlerThread;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public unbindSaviMgrService()V
    .locals 2

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    .line 2
    .line 3
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib;->unbindService:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public upgradeFirmware(Ljava/lang/String;[B)V
    .locals 3

    const/4 v0, 0x1

    .line 1
    new-array v0, v0, [Z

    const/4 v1, 0x0

    aput-boolean v1, v0, v1

    .line 2
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib;->taskHandler:Landroid/os/Handler;

    new-instance v2, Lcom/savitech_ic/lhdclib/LHDCLib$16;

    invoke-direct {v2, p0, v0, p1, p2}, Lcom/savitech_ic/lhdclib/LHDCLib$16;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib;[ZLjava/lang/String;[B)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public upgradeFirmware([B)V
    .locals 3

    .line 3
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->lhdcService:Lcom/savitech_ic/lhdclib/LHDCService;

    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->FW_UPGRADING:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 4
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->backgroundTaskHandler:Landroid/os/Handler;

    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$17;

    invoke-direct {v1, p0, p1}, Lcom/savitech_ic/lhdclib/LHDCLib$17;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib;[B)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public verifyFirmware([B)Z
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->_verifyFirmware([B)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public writeCmd([B)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->writeSyncObj:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 5
    .line 6
    iget-object v1, v1, Lcom/savitech_ic/lhdclib/LHDCLib;->btOutputStream:Ljava/io/OutputStream;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    :try_start_1
    invoke-virtual {v1, p1}, Ljava/io/OutputStream;->write([B)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_1

    .line 16
    :catch_0
    move-exception p1

    .line 17
    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 18
    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    return-void

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 25
    throw p1
.end method

.method public writeStream([BI)V
    .locals 1

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/savitech_ic/lhdclib/LHDCLib;->writeSyncObj:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    if-eqz p2, :cond_2

    .line 9
    .line 10
    :try_start_0
    iget-boolean p2, p0, Lcom/savitech_ic/lhdclib/LHDCLib;->startRequestData:Z

    .line 11
    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->encFrames([B)[B

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    sget-object p2, Lcom/savitech_ic/lhdclib/LHDCLib;->self:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 22
    .line 23
    iget-object p2, p2, Lcom/savitech_ic/lhdclib/LHDCLib;->writeBuffer:Lcom/savitech_ic/lhdclib/ByteRingBuffer;

    .line 24
    .line 25
    invoke-virtual {p2, p1}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->write([B)I

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto :goto_2

    .line 31
    :cond_1
    :goto_0
    monitor-exit v0

    .line 32
    return-void

    .line 33
    :cond_2
    :goto_1
    monitor-exit v0

    .line 34
    return-void

    .line 35
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    throw p1
.end method
