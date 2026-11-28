.class public Lcom/hiby/dlna/dlnaserver/service/DMSService;
.super Landroid/app/Service;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;,
        Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;,
        Lcom/hiby/dlna/dlnaserver/service/DMSService$ContentBroadcastReceiver;,
        Lcom/hiby/dlna/dlnaserver/service/DMSService$DmsBroadcastReceiver;,
        Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;
    }
.end annotation


# static fields
.field private static final DMSSER_STRING:Ljava/lang/String; = "DMSService"

.field private static final DMS_AUDIOSHARED_KEY:Ljava/lang/String; = "ShareAudio"

.field private static final DMS_AUDIO_E_DIR:Ljava/lang/String; = "audio-external"

.field private static final DMS_AUDIO_E_ID:Ljava/lang/String; = "ea"

.field private static final DMS_AUDIO_I_DIR:Ljava/lang/String; = "audio-internal"

.field private static final DMS_AUDIO_I_ID:Ljava/lang/String; = "ia"

.field public static DMS_AUTOSTART_KEY:Ljava/lang/String; = "DMSAutoStart"

.field private static final DMS_IMAGESHARED_KEY:Ljava/lang/String; = "ShareImage"

.field private static final DMS_IMAGE_E_DIR:Ljava/lang/String; = "image-external"

.field private static final DMS_IMAGE_E_ID:Ljava/lang/String; = "ei"

.field private static final DMS_IMAGE_I_DIR:Ljava/lang/String; = "image-internal"

.field private static final DMS_IMAGE_I_ID:Ljava/lang/String; = "ii"

.field private static final DMS_IMAGE_THUNM_E_DIR:Ljava/lang/String; = "image-thumb-external"

.field private static final DMS_IMAGE_THUNM_I_DIR:Ljava/lang/String; = "image-thumb-internal"

.field private static final DMS_NAME_KEY:Ljava/lang/String; = "DMS Friendly Name"

.field private static final DMS_NAME_VALUE:Ljava/lang/String; = "EasyDlna Media Server"

.field private static final DMS_VIDEOSHARED_KEY:Ljava/lang/String; = "ShareVideo"

.field private static final DMS_VIDEO_E_DIR:Ljava/lang/String; = "video-external"

.field private static final DMS_VIDEO_E_ID:Ljava/lang/String; = "ev"

.field private static final DMS_VIDEO_I_DIR:Ljava/lang/String; = "video-internal"

.field private static final DMS_VIDEO_I_ID:Ljava/lang/String; = "iv"

.field private static final DMS_VIDEO_THUNM_E_DIR:Ljava/lang/String; = "video-thumb-external"

.field private static final DMS_VIDEO_THUNM_I_DIR:Ljava/lang/String; = "video-thumb-internal"

.field public static SHARED_TYPE_AUDIO:I = 0x10

.field public static SHARED_TYPE_IMAGE:I = 0x100

.field public static SHARED_TYPE_VIDEO:I = 0x1

.field private static containerUpdateId:I = 0x0

.field private static final dbTypeEA:I = 0x1

.field private static final dbTypeEI:I = 0x2

.field private static final dbTypeEV:I = 0x0

.field private static final dbTypeIA:I = 0x4

.field private static final dbTypeII:I = 0x5

.field private static final dbTypeIV:I = 0x3


# instance fields
.field private DIR_PREFIX:Ljava/lang/String;

.field private volatile bAudioShared:Z

.field private volatile bAutoStartup:Z

.field private volatile bImageShared:Z

.field private volatile bStarted:Z

.field private volatile bVideoShared:Z

.field private final columnData:I

.field private final columnDisplayName:I

.field private final columnId:I

.field private final columnMimeType:I

.field private final columnSize:I

.field private final columnTitle:I

.field private contentBroadcastReceiver:Lcom/hiby/dlna/dlnaserver/service/DMSService$ContentBroadcastReceiver;

.field private dMSUrlString:Ljava/lang/String;

.field private dMS_PROTOCAL_PREFIXString:Ljava/lang/String;

.field private dbEAObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

.field private dbEIObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

.field private dbEVObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

.field private dbIAObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

.field private dbIIObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

.field private dbIVObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

.field private dmsBroadcastReceiver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DmsBroadcastReceiver;

.field private dmsObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;

.field private dmsServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;

.field private selectColumnNamesStrings:[Ljava/lang/String;

.field private selectThumbnailsColumnNamesStrings:[Ljava/lang/String;

.field private serverNameString:Ljava/lang/String;

.field private uiHandler:Landroid/os/Handler;

.field private wakeLock:Landroid/os/PowerManager$WakeLock;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 12

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->columnId:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->columnTitle:I

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    iput v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->columnSize:I

    .line 12
    .line 13
    const/4 v3, 0x3

    .line 14
    iput v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->columnMimeType:I

    .line 15
    .line 16
    const/4 v4, 0x4

    .line 17
    iput v4, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->columnDisplayName:I

    .line 18
    .line 19
    const/4 v5, 0x5

    .line 20
    iput v5, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->columnData:I

    .line 21
    .line 22
    const-string v10, "_display_name"

    .line 23
    .line 24
    const-string v11, "_data"

    .line 25
    .line 26
    const-string v6, "_id"

    .line 27
    .line 28
    const-string v7, "title"

    .line 29
    .line 30
    const-string v8, "_size"

    .line 31
    .line 32
    const-string v9, "mime_type"

    .line 33
    .line 34
    filled-new-array/range {v6 .. v11}, [Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    iput-object v6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->selectColumnNamesStrings:[Ljava/lang/String;

    .line 39
    .line 40
    const-string v6, "_data"

    .line 41
    .line 42
    filled-new-array {v6}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    iput-object v6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->selectThumbnailsColumnNamesStrings:[Ljava/lang/String;

    .line 47
    .line 48
    const-string v6, "/dlna/Server"

    .line 49
    .line 50
    iput-object v6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->DIR_PREFIX:Ljava/lang/String;

    .line 51
    .line 52
    const/4 v6, 0x0

    .line 53
    iput-object v6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dmsServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;

    .line 54
    .line 55
    iput-object v6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->serverNameString:Ljava/lang/String;

    .line 56
    .line 57
    iput-object v6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dmsObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;

    .line 58
    .line 59
    iput-boolean v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bVideoShared:Z

    .line 60
    .line 61
    iput-boolean v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bAudioShared:Z

    .line 62
    .line 63
    iput-boolean v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bImageShared:Z

    .line 64
    .line 65
    iput-boolean v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bAutoStartup:Z

    .line 66
    .line 67
    iput-boolean v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bStarted:Z

    .line 68
    .line 69
    iput-object v6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->uiHandler:Landroid/os/Handler;

    .line 70
    .line 71
    const-string v7, "http-get:*:"

    .line 72
    .line 73
    iput-object v7, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dMS_PROTOCAL_PREFIXString:Ljava/lang/String;

    .line 74
    .line 75
    iput-object v6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dMSUrlString:Ljava/lang/String;

    .line 76
    .line 77
    iput-object v6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->contentBroadcastReceiver:Lcom/hiby/dlna/dlnaserver/service/DMSService$ContentBroadcastReceiver;

    .line 78
    .line 79
    iput-object v6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dmsBroadcastReceiver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DmsBroadcastReceiver;

    .line 80
    .line 81
    new-instance v7, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 82
    .line 83
    invoke-direct {v7, p0, v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMSService;I)V

    .line 84
    .line 85
    .line 86
    iput-object v7, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbEVObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 87
    .line 88
    new-instance v0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 89
    .line 90
    invoke-direct {v0, p0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMSService;I)V

    .line 91
    .line 92
    .line 93
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbEAObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 94
    .line 95
    new-instance v0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 96
    .line 97
    invoke-direct {v0, p0, v2}, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMSService;I)V

    .line 98
    .line 99
    .line 100
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbEIObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 101
    .line 102
    new-instance v0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 103
    .line 104
    invoke-direct {v0, p0, v3}, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMSService;I)V

    .line 105
    .line 106
    .line 107
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbIVObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 108
    .line 109
    new-instance v0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 110
    .line 111
    invoke-direct {v0, p0, v4}, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMSService;I)V

    .line 112
    .line 113
    .line 114
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbIAObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 115
    .line 116
    new-instance v0, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 117
    .line 118
    invoke-direct {v0, p0, v5}, Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMSService;I)V

    .line 119
    .line 120
    .line 121
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbIIObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 122
    .line 123
    iput-object v6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->wakeLock:Landroid/os/PowerManager$WakeLock;

    .line 124
    .line 125
    return-void
.end method

.method public static synthetic access$000(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bVideoShared:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$002(Lcom/hiby/dlna/dlnaserver/service/DMSService;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bVideoShared:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1000(Lcom/hiby/dlna/dlnaserver/service/DMSService;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->notifyChange(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$104()I
    .locals 1

    .line 1
    sget v0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->containerUpdateId:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    sput v0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->containerUpdateId:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic access$1100(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->serverNameString:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1102(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->serverNameString:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1200(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->native_set_DMSFriendlyName(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1300(Lcom/hiby/dlna/dlnaserver/service/DMSService;Z)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->native_start_stop_DMS(Z)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$1400(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dmsObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1402(Lcom/hiby/dlna/dlnaserver/service/DMSService;Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;)Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dmsObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1500(Lcom/hiby/dlna/dlnaserver/service/DMSService;Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->native_add_remove_DMSObserver(Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1602(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dMSUrlString:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1700(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bStarted:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1702(Lcom/hiby/dlna/dlnaserver/service/DMSService;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bStarted:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1800(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bAutoStartup:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1802(Lcom/hiby/dlna/dlnaserver/service/DMSService;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bAutoStartup:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1900(Lcom/hiby/dlna/dlnaserver/service/DMSService;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->native_sendBroadcast(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bAudioShared:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$202(Lcom/hiby/dlna/dlnaserver/service/DMSService;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bAudioShared:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$300(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bImageShared:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$302(Lcom/hiby/dlna/dlnaserver/service/DMSService;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bImageShared:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$400(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->native_notifyChange(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;IZ)Lcom/hiby/dlna/dlnaserver/ContentInfo;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->getContentInfo(Ljava/lang/String;IZ)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$600(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;III)[Lcom/hiby/dlna/dlnaserver/ContentInfo;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->getContentInfoArray(Ljava/lang/String;III)[Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$700(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;I)Lcom/hiby/dlna/dlnaserver/ContentInfo;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->getContentInfo(Ljava/lang/String;I)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$800(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->DIR_PREFIX:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$900(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;Landroid/net/Uri;Z)Lcom/hiby/dlna/dlnaserver/ContentInfo;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->getFileInfo(Ljava/lang/String;Landroid/net/Uri;Z)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private buildContentInfo(ILandroid/database/Cursor;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/hiby/dlna/dlnaserver/ContentInfo;
    .locals 3

    .line 22
    new-instance p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;

    invoke-direct {p3}, Lcom/hiby/dlna/dlnaserver/ContentInfo;-><init>()V

    const/4 v0, 0x0

    .line 23
    invoke-interface {p2, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 24
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "-"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->id:Ljava/lang/String;

    .line 25
    iput-object p4, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->parentId:Ljava/lang/String;

    .line 26
    iput-object p5, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->mediaClasString:Ljava/lang/String;

    const/4 p4, 0x1

    .line 27
    invoke-interface {p2, p4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object p4

    iput-object p4, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->title:Ljava/lang/String;

    const/4 p4, 0x2

    .line 28
    invoke-interface {p2, p4}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide p4

    iput-wide p4, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->size:J

    const/4 p4, 0x3

    .line 29
    invoke-interface {p2, p4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object p4

    .line 30
    new-instance p5, Ljava/lang/StringBuilder;

    invoke-direct {p5}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dMS_PROTOCAL_PREFIXString:Ljava/lang/String;

    invoke-virtual {p5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p5, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    iput-object p4, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->protocalInfo:Ljava/lang/String;

    const/4 p4, 0x4

    .line 31
    invoke-interface {p2, p4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object p2

    .line 32
    const-string p4, "."

    invoke-virtual {p2, p4}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result p4

    const/4 p5, -0x1

    if-eq p4, p5, :cond_0

    .line 33
    invoke-virtual {p2, p4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    .line 34
    :cond_0
    const-string p2, ""

    .line 35
    :goto_0
    const-string p4, ".jpg"

    const-string p5, "/"

    if-eqz p6, :cond_2

    .line 36
    sget p6, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_VIDEO:I

    if-ne p1, p6, :cond_1

    .line 37
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dMSUrlString:Ljava/lang/String;

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p6, "video-thumb-external"

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->thumbnailUrl:Ljava/lang/String;

    goto :goto_1

    .line 38
    :cond_1
    sget p6, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_IMAGE:I

    if-ne p1, p6, :cond_4

    .line 39
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dMSUrlString:Ljava/lang/String;

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p6, "image-thumb-external"

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->thumbnailUrl:Ljava/lang/String;

    goto :goto_1

    .line 40
    :cond_2
    sget p6, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_VIDEO:I

    if-ne p1, p6, :cond_3

    .line 41
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dMSUrlString:Ljava/lang/String;

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p6, "video-thumb-internal"

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->thumbnailUrl:Ljava/lang/String;

    goto :goto_1

    .line 42
    :cond_3
    sget p6, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_IMAGE:I

    if-ne p1, p6, :cond_4

    .line 43
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dMSUrlString:Ljava/lang/String;

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p6, "image-thumb-internal"

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->thumbnailUrl:Ljava/lang/String;

    .line 44
    :cond_4
    :goto_1
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p1

    if-eqz p1, :cond_5

    .line 45
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p4, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dMSUrlString:Ljava/lang/String;

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p4, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->id:Ljava/lang/String;

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->resourceUrl:Ljava/lang/String;

    goto :goto_2

    .line 46
    :cond_5
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dMSUrlString:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->id:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->resourceUrl:Ljava/lang/String;

    :goto_2
    return-object p3
.end method

.method private buildContentInfo(ILjava/lang/String;Lcom/hiby/dlna/dlnaserver/ContentInfo;Landroid/net/Uri;Landroid/database/Cursor;Z)V
    .locals 3

    const/4 p4, 0x4

    .line 1
    invoke-virtual {p2, p4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x1

    .line 2
    invoke-interface {p5, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->title:Ljava/lang/String;

    const/4 v0, 0x2

    .line 3
    invoke-interface {p5, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v0

    iput-wide v0, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->size:J

    const/4 v0, 0x3

    .line 4
    invoke-interface {p5, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dMS_PROTOCAL_PREFIXString:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->protocalInfo:Ljava/lang/String;

    .line 6
    invoke-interface {p5, p4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object p4

    .line 7
    const-string p5, "."

    invoke-virtual {p4, p5}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result p5

    const/4 v0, -0x1

    if-eq p5, v0, :cond_0

    .line 8
    invoke-virtual {p4, p5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p4

    goto :goto_0

    .line 9
    :cond_0
    const-string p4, ""

    .line 10
    :goto_0
    const-string p5, ".jpg"

    const-string v0, "-"

    const-string v1, "/"

    if-eqz p6, :cond_2

    .line 11
    sget p6, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_VIDEO:I

    if-ne p1, p6, :cond_1

    .line 12
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dMSUrlString:Ljava/lang/String;

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p6, "video-thumb-external"

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->thumbnailUrl:Ljava/lang/String;

    goto :goto_1

    .line 13
    :cond_1
    sget p6, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_IMAGE:I

    if-ne p1, p6, :cond_4

    .line 14
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dMSUrlString:Ljava/lang/String;

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p6, "image-thumb-external"

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->thumbnailUrl:Ljava/lang/String;

    goto :goto_1

    .line 15
    :cond_2
    sget p6, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_VIDEO:I

    if-ne p1, p6, :cond_3

    .line 16
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dMSUrlString:Ljava/lang/String;

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p6, "video-thumb-internal"

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->thumbnailUrl:Ljava/lang/String;

    goto :goto_1

    .line 17
    :cond_3
    sget p6, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_IMAGE:I

    if-ne p1, p6, :cond_4

    .line 18
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p6, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dMSUrlString:Ljava/lang/String;

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p6, "image-thumb-internal"

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->thumbnailUrl:Ljava/lang/String;

    .line 19
    :cond_4
    :goto_1
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result p1

    if-eqz p1, :cond_5

    .line 20
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dMSUrlString:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->id:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->resourceUrl:Ljava/lang/String;

    goto :goto_2

    .line 21
    :cond_5
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p2, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dMSUrlString:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->id:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->resourceUrl:Ljava/lang/String;

    :goto_2
    return-void
.end method

.method private buildQueryUri(IZ)Landroid/net/Uri;
    .locals 1

    .line 1
    sget v0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_VIDEO:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_1

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    sget-object p1, Landroid/provider/MediaStore$Video$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object p1, Landroid/provider/MediaStore$Video$Media;->INTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    sget v0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_AUDIO:I

    .line 14
    .line 15
    if-ne p1, v0, :cond_3

    .line 16
    .line 17
    if-eqz p2, :cond_2

    .line 18
    .line 19
    sget-object p1, Landroid/provider/MediaStore$Audio$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    sget-object p1, Landroid/provider/MediaStore$Audio$Media;->INTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_3
    if-eqz p2, :cond_4

    .line 26
    .line 27
    sget-object p1, Landroid/provider/MediaStore$Images$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_4
    sget-object p1, Landroid/provider/MediaStore$Images$Media;->INTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 31
    .line 32
    :goto_0
    return-object p1
.end method

.method private cleanUp()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    iget-object v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbEVObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 15
    .line 16
    .line 17
    iget-object v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbEAObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 18
    .line 19
    invoke-virtual {v2, v3}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 20
    .line 21
    .line 22
    iget-object v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbEIObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 25
    .line 26
    .line 27
    iget-object v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbIVObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 28
    .line 29
    invoke-virtual {v2, v3}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 30
    .line 31
    .line 32
    iget-object v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbIAObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 35
    .line 36
    .line 37
    iget-object v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbIIObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->contentBroadcastReceiver:Lcom/hiby/dlna/dlnaserver/service/DMSService$ContentBroadcastReceiver;

    .line 43
    .line 44
    if-eqz v2, :cond_0

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 47
    .line 48
    .line 49
    iput-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->contentBroadcastReceiver:Lcom/hiby/dlna/dlnaserver/service/DMSService$ContentBroadcastReceiver;

    .line 50
    .line 51
    :cond_0
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dmsServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-virtual {v0, v2}, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;->start_stop_DMS(Z)I

    .line 55
    .line 56
    .line 57
    iput-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dmsServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;

    .line 58
    .line 59
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->stopDLNA(Landroid/content/Context;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->wakeLock:Landroid/os/PowerManager$WakeLock;

    .line 63
    .line 64
    if-eqz v0, :cond_1

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 67
    .line 68
    .line 69
    :cond_1
    return-void
.end method

.method private getContentInfo(Ljava/lang/String;I)Lcom/hiby/dlna/dlnaserver/ContentInfo;
    .locals 1

    .line 23
    const-string v0, "i"

    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    .line 24
    invoke-direct {p0, p1, p2, v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->getContentInfo(Ljava/lang/String;IZ)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    move-result-object p1

    return-object p1
.end method

.method private getContentInfo(Ljava/lang/String;IZ)Lcom/hiby/dlna/dlnaserver/ContentInfo;
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    .line 2
    :cond_0
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v2

    .line 3
    invoke-direct {p0, p2, p3}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->buildQueryUri(IZ)Landroid/net/Uri;

    move-result-object v0

    .line 4
    new-instance v10, Lcom/hiby/dlna/dlnaserver/ContentInfo;

    invoke-direct {v10}, Lcom/hiby/dlna/dlnaserver/ContentInfo;-><init>()V

    .line 5
    iput-object p1, v10, Lcom/hiby/dlna/dlnaserver/ContentInfo;->id:Ljava/lang/String;

    .line 6
    invoke-direct {p0, p1, p2, v10, p3}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->prepareContentInfo(Ljava/lang/String;ILcom/hiby/dlna/dlnaserver/ContentInfo;Z)Z

    move-result v3

    if-eqz v3, :cond_3

    const/4 p1, 0x1

    .line 7
    :try_start_0
    new-array v4, p1, [Ljava/lang/String;

    const-string p1, "*"

    const/4 p2, 0x0

    aput-object p1, v4, p2

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v3, v0

    invoke-virtual/range {v2 .. v7}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-nez p1, :cond_2

    if-eqz p1, :cond_1

    .line 8
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    :cond_1
    return-object v1

    .line 9
    :cond_2
    :try_start_1
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    move-result p2

    iput p2, v10, Lcom/hiby/dlna/dlnaserver/ContentInfo;->childCount:I

    .line 10
    const-string p2, "DMSService"

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "children counts = "

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, v10, Lcom/hiby/dlna/dlnaserver/ContentInfo;->childCount:I

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-static {p2, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p2

    move-object v1, p1

    goto :goto_2

    :catch_0
    move-exception p2

    goto :goto_1

    :catchall_1
    move-exception p2

    goto :goto_2

    :catch_1
    move-exception p2

    move-object p1, v1

    goto :goto_1

    :cond_3
    const/4 v3, 0x3

    .line 11
    :try_start_2
    invoke-virtual {p1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v3

    .line 12
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, " _id = "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 13
    iget-object v4, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->selectColumnNamesStrings:[Ljava/lang/String;

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v3, v0

    invoke-virtual/range {v2 .. v7}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-nez v2, :cond_5

    if-eqz v2, :cond_4

    .line 14
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    :cond_4
    return-object v1

    .line 15
    :cond_5
    :try_start_3
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    move-result v3
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-nez v3, :cond_6

    .line 16
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    return-object v1

    .line 17
    :cond_6
    :try_start_4
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-object v3, p0

    move v4, p2

    move-object v5, p1

    move-object v6, v10

    move-object v7, v0

    move-object v8, v2

    move v9, p3

    .line 18
    invoke-direct/range {v3 .. v9}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->buildContentInfo(ILjava/lang/String;Lcom/hiby/dlna/dlnaserver/ContentInfo;Landroid/net/Uri;Landroid/database/Cursor;Z)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    move-object p1, v2

    .line 19
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    return-object v10

    :catchall_2
    move-exception p2

    move-object v1, v2

    goto :goto_2

    :catch_2
    move-exception p2

    move-object p1, v2

    .line 20
    :goto_1
    :try_start_5
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    if-eqz p1, :cond_7

    .line 21
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    :cond_7
    return-object v1

    :goto_2
    if-eqz v1, :cond_8

    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 22
    :cond_8
    throw p2
.end method

.method private getContentInfoArray(Ljava/lang/String;III)[Lcom/hiby/dlna/dlnaserver/ContentInfo;
    .locals 7

    .line 1
    const-string v0, "i"

    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    xor-int/lit8 v2, v0, 0x1

    move-object v1, p0

    move-object v3, p1

    move v4, p2

    move v5, p3

    move v6, p4

    .line 2
    invoke-direct/range {v1 .. v6}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->getContentInfoArray(ZLjava/lang/String;III)[Lcom/hiby/dlna/dlnaserver/ContentInfo;

    move-result-object p1

    return-object p1
.end method

.method private getContentInfoArray(ZLjava/lang/String;III)[Lcom/hiby/dlna/dlnaserver/ContentInfo;
    .locals 20

    move-object/from16 v8, p0

    move/from16 v0, p1

    move/from16 v9, p3

    move/from16 v1, p4

    move/from16 v2, p5

    .line 3
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    const/4 v10, 0x0

    if-nez v3, :cond_0

    return-object v10

    .line 4
    :cond_0
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "get contentinfoArray  "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v11, p2

    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " index= "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, " maxCount= "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v5, "DMSService"

    invoke-static {v5, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 5
    invoke-virtual {v3}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v12

    .line 6
    invoke-direct {v8, v9, v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->buildQueryUri(IZ)Landroid/net/Uri;

    move-result-object v13

    .line 7
    sget v3, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_VIDEO:I

    if-ne v9, v3, :cond_2

    if-eqz v0, :cond_1

    .line 8
    const-string v3, "ev"

    goto :goto_0

    :cond_1
    const-string v3, "iv"

    .line 9
    :goto_0
    const-string v4, "object.item.videoItem"

    :goto_1
    move-object/from16 v18, v3

    move-object/from16 v19, v4

    goto :goto_4

    .line 10
    :cond_2
    sget v3, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_AUDIO:I

    if-ne v9, v3, :cond_4

    if-eqz v0, :cond_3

    .line 11
    const-string v3, "ea"

    goto :goto_2

    :cond_3
    const-string v3, "ia"

    .line 12
    :goto_2
    const-string v4, "object.item.audioItem"

    goto :goto_1

    :cond_4
    if-eqz v0, :cond_5

    .line 13
    const-string v3, "ei"

    goto :goto_3

    :cond_5
    const-string v3, "ii"

    .line 14
    :goto_3
    const-string v4, "object.item.imageItem"

    goto :goto_1

    .line 15
    :goto_4
    invoke-virtual {v13}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v5, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 16
    :try_start_0
    iget-object v14, v8, Lcom/hiby/dlna/dlnaserver/service/DMSService;->selectColumnNamesStrings:[Ljava/lang/String;

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/4 v15, 0x0

    invoke-virtual/range {v12 .. v17}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v12
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 17
    :try_start_1
    invoke-interface {v12}, Landroid/database/Cursor;->getCount()I

    move-result v13
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-le v1, v13, :cond_6

    .line 18
    invoke-interface {v12}, Landroid/database/Cursor;->close()V

    return-object v10

    .line 19
    :cond_6
    :try_start_2
    invoke-static {v2, v13}, Ljava/lang/Math;->min(II)I

    move-result v2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez v2, :cond_7

    .line 20
    invoke-interface {v12}, Landroid/database/Cursor;->close()V

    return-object v10

    .line 21
    :cond_7
    :try_start_3
    new-array v14, v2, [Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 22
    invoke-interface {v12, v1}, Landroid/database/Cursor;->moveToPosition(I)Z

    const/4 v1, 0x0

    move/from16 v16, v2

    const/4 v15, 0x0

    .line 23
    :goto_5
    invoke-interface {v12}, Landroid/database/Cursor;->isAfterLast()Z

    move-result v1

    if-nez v1, :cond_8

    if-lez v16, :cond_8

    move-object/from16 v1, p0

    move/from16 v2, p3

    move-object v3, v12

    move-object/from16 v4, p2

    move-object/from16 v5, v18

    move-object/from16 v6, v19

    move/from16 v7, p1

    .line 24
    invoke-direct/range {v1 .. v7}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->buildContentInfo(ILandroid/database/Cursor;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    move-result-object v1

    .line 25
    iput v13, v1, Lcom/hiby/dlna/dlnaserver/ContentInfo;->totalMatches:I

    add-int/lit8 v2, v15, 0x1

    .line 26
    aput-object v1, v14, v15

    add-int/lit8 v16, v16, -0x1

    .line 27
    invoke-interface {v12}, Landroid/database/Cursor;->moveToNext()Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    move v15, v2

    goto :goto_5

    :catchall_0
    move-exception v0

    move-object v10, v12

    goto :goto_7

    :catch_0
    move-exception v0

    goto :goto_6

    .line 28
    :cond_8
    invoke-interface {v12}, Landroid/database/Cursor;->close()V

    return-object v14

    :catchall_1
    move-exception v0

    goto :goto_7

    :catch_1
    move-exception v0

    move-object v12, v10

    .line 29
    :goto_6
    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-eqz v12, :cond_9

    .line 30
    invoke-interface {v12}, Landroid/database/Cursor;->close()V

    :cond_9
    return-object v10

    :goto_7
    if-eqz v10, :cond_a

    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 31
    :cond_a
    throw v0
.end method

.method private getFileInfo(Ljava/lang/String;Landroid/net/Uri;Z)Lcom/hiby/dlna/dlnaserver/ContentInfo;
    .locals 10

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    new-instance v0, Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 14
    .line 15
    invoke-direct {v0}, Lcom/hiby/dlna/dlnaserver/ContentInfo;-><init>()V

    .line 16
    .line 17
    .line 18
    const/4 v8, 0x2

    .line 19
    if-eqz p3, :cond_1

    .line 20
    .line 21
    const/16 v3, 0x14

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v3, 0x2

    .line 25
    :goto_0
    const/4 v4, 0x1

    .line 26
    add-int/2addr v3, v4

    .line 27
    :try_start_0
    invoke-virtual {p1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    const-string v5, ""

    .line 32
    .line 33
    if-eqz p3, :cond_4

    .line 34
    .line 35
    const-string v6, "image-thumb-external"

    .line 36
    .line 37
    invoke-virtual {p1, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    const-string v7, " AND kind = "

    .line 42
    .line 43
    if-nez v6, :cond_3

    .line 44
    .line 45
    :try_start_1
    const-string v6, "image-thumb-internal"

    .line 46
    .line 47
    invoke-virtual {p1, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_2

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v5, "video_id = "

    .line 63
    .line 64
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    :goto_1
    move-object v5, p1

    .line 81
    goto :goto_3

    .line 82
    :catchall_0
    move-exception p1

    .line 83
    goto/16 :goto_6

    .line 84
    .line 85
    :catch_0
    move-exception p1

    .line 86
    move-object p2, v1

    .line 87
    goto/16 :goto_5

    .line 88
    .line 89
    :cond_3
    :goto_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string v5, "image_id = "

    .line 98
    .line 99
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    goto :goto_1

    .line 116
    :cond_4
    new-instance p1, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const-string v4, "_id = "

    .line 125
    .line 126
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    goto :goto_1

    .line 137
    :goto_3
    if-nez p3, :cond_6

    .line 138
    .line 139
    const-string p1, "test query string"

    .line 140
    .line 141
    invoke-static {p1, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 142
    .line 143
    .line 144
    iget-object v4, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->selectColumnNamesStrings:[Ljava/lang/String;

    .line 145
    .line 146
    const/4 v6, 0x0

    .line 147
    const/4 v7, 0x0

    .line 148
    move-object v3, p2

    .line 149
    invoke-virtual/range {v2 .. v7}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 150
    .line 151
    .line 152
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 153
    :try_start_2
    const-string p3, "DMSService"

    .line 154
    .line 155
    invoke-virtual {p2}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    invoke-static {p3, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 160
    .line 161
    .line 162
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    .line 163
    .line 164
    .line 165
    move-result p2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 166
    if-nez p2, :cond_5

    .line 167
    .line 168
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 169
    .line 170
    .line 171
    return-object v1

    .line 172
    :cond_5
    :try_start_3
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 173
    .line 174
    .line 175
    const/4 p2, 0x5

    .line 176
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    iput-object p2, v0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->realPath:Ljava/lang/String;

    .line 181
    .line 182
    invoke-interface {p1, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 183
    .line 184
    .line 185
    move-result-wide p2

    .line 186
    iput-wide p2, v0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->size:J

    .line 187
    .line 188
    const/4 p2, 0x3

    .line 189
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p2

    .line 193
    iput-object p2, v0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->protocalInfo:Ljava/lang/String;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 194
    .line 195
    goto :goto_4

    .line 196
    :catchall_1
    move-exception p2

    .line 197
    move-object v1, p1

    .line 198
    move-object p1, p2

    .line 199
    goto :goto_6

    .line 200
    :catch_1
    move-exception p2

    .line 201
    move-object v9, p2

    .line 202
    move-object p2, p1

    .line 203
    move-object p1, v9

    .line 204
    goto :goto_5

    .line 205
    :cond_6
    :try_start_4
    const-string p1, "test query string be thumbnail"

    .line 206
    .line 207
    invoke-static {p1, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 208
    .line 209
    .line 210
    iget-object v4, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->selectThumbnailsColumnNamesStrings:[Ljava/lang/String;

    .line 211
    .line 212
    const/4 v6, 0x0

    .line 213
    const/4 v7, 0x0

    .line 214
    move-object v3, p2

    .line 215
    invoke-virtual/range {v2 .. v7}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 216
    .line 217
    .line 218
    move-result-object p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 219
    :try_start_5
    const-string p3, "test be thumbnail"

    .line 220
    .line 221
    invoke-virtual {p2}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    invoke-static {p3, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 226
    .line 227
    .line 228
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    .line 229
    .line 230
    .line 231
    move-result p2
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 232
    if-nez p2, :cond_7

    .line 233
    .line 234
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 235
    .line 236
    .line 237
    return-object v1

    .line 238
    :cond_7
    :try_start_6
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 239
    .line 240
    .line 241
    const/4 p2, 0x0

    .line 242
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object p2

    .line 246
    iput-object p2, v0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->realPath:Ljava/lang/String;

    .line 247
    .line 248
    new-instance p2, Ljava/io/File;

    .line 249
    .line 250
    iget-object p3, v0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->realPath:Ljava/lang/String;

    .line 251
    .line 252
    invoke-direct {p2, p3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p2}, Ljava/io/File;->length()J

    .line 256
    .line 257
    .line 258
    move-result-wide p2

    .line 259
    iput-wide p2, v0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->size:J

    .line 260
    .line 261
    const-string p2, "image/jpeg"

    .line 262
    .line 263
    iput-object p2, v0, Lcom/hiby/dlna/dlnaserver/ContentInfo;->protocalInfo:Ljava/lang/String;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 264
    .line 265
    :goto_4
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 266
    .line 267
    .line 268
    return-object v0

    .line 269
    :goto_5
    :try_start_7
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 270
    .line 271
    .line 272
    if-eqz p2, :cond_8

    .line 273
    .line 274
    invoke-interface {p2}, Landroid/database/Cursor;->close()V

    .line 275
    .line 276
    .line 277
    :cond_8
    return-object v1

    .line 278
    :catchall_2
    move-exception p1

    .line 279
    move-object v1, p2

    .line 280
    :goto_6
    if-eqz v1, :cond_9

    .line 281
    .line 282
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 283
    .line 284
    .line 285
    :cond_9
    throw p1
.end method

.method private native native_add_remove_DMSObserver(Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;Z)V
.end method

.method private native native_notifyChange(Ljava/lang/String;)V
.end method

.method private native native_sendBroadcast(I)V
.end method

.method private native native_set_DMSFriendlyName(Ljava/lang/String;)V
.end method

.method private native native_start_stop_DMS(Z)I
.end method

.method private notifyChange(I)V
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "ev,"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    sget v0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->containerUpdateId:I

    .line 12
    .line 13
    add-int/lit8 v0, v0, 0x1

    .line 14
    .line 15
    sput v0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->containerUpdateId:I

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance v0, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p1, ",iv,"

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    sget p1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->containerUpdateId:I

    .line 38
    .line 39
    add-int/lit8 p1, p1, 0x1

    .line 40
    .line 41
    sput p1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->containerUpdateId:I

    .line 42
    .line 43
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    new-instance v0, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string p1, ",ea,"

    .line 59
    .line 60
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    sget p1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->containerUpdateId:I

    .line 64
    .line 65
    add-int/lit8 p1, p1, 0x1

    .line 66
    .line 67
    sput p1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->containerUpdateId:I

    .line 68
    .line 69
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    new-instance v0, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string p1, ",ia,"

    .line 85
    .line 86
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    sget p1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->containerUpdateId:I

    .line 90
    .line 91
    add-int/lit8 p1, p1, 0x1

    .line 92
    .line 93
    sput p1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->containerUpdateId:I

    .line 94
    .line 95
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance v0, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string p1, ",ei,"

    .line 111
    .line 112
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    sget p1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->containerUpdateId:I

    .line 116
    .line 117
    add-int/lit8 p1, p1, 0x1

    .line 118
    .line 119
    sput p1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->containerUpdateId:I

    .line 120
    .line 121
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    new-instance v0, Ljava/lang/StringBuilder;

    .line 129
    .line 130
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string p1, ",ii,"

    .line 137
    .line 138
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    sget p1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->containerUpdateId:I

    .line 142
    .line 143
    add-int/lit8 p1, p1, 0x1

    .line 144
    .line 145
    sput p1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->containerUpdateId:I

    .line 146
    .line 147
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->native_notifyChange(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    return-void
.end method

.method private prepareContentInfo(Ljava/lang/String;ILcom/hiby/dlna/dlnaserver/ContentInfo;Z)Z
    .locals 5

    .line 1
    sget v0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_VIDEO:I

    .line 2
    .line 3
    const-string v1, "0"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-ne p2, v0, :cond_4

    .line 8
    .line 9
    const-string p2, "ev"

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    const-string v0, "iv"

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    if-eqz p4, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move-object p2, v0

    .line 30
    :goto_0
    iput-object p2, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->parentId:Ljava/lang/String;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    goto :goto_3

    .line 34
    :cond_2
    :goto_1
    if-eqz p4, :cond_3

    .line 35
    .line 36
    const-string p1, "video-external"

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_3
    const-string p1, "video-internal"

    .line 40
    .line 41
    :goto_2
    iput-object p1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->title:Ljava/lang/String;

    .line 42
    .line 43
    iput-object v1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->parentId:Ljava/lang/String;

    .line 44
    .line 45
    :goto_3
    const-string p1, "object.item.videoItem"

    .line 46
    .line 47
    iput-object p1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->mediaClasString:Ljava/lang/String;

    .line 48
    .line 49
    :goto_4
    move v3, v2

    .line 50
    goto :goto_b

    .line 51
    :cond_4
    sget v0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_AUDIO:I

    .line 52
    .line 53
    if-ne p2, v0, :cond_9

    .line 54
    .line 55
    const-string p2, "ea"

    .line 56
    .line 57
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    const-string v4, "audio-internal"

    .line 62
    .line 63
    if-nez v0, :cond_7

    .line 64
    .line 65
    const-string v0, "ia"

    .line 66
    .line 67
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_5

    .line 72
    .line 73
    goto :goto_6

    .line 74
    :cond_5
    if-eqz p4, :cond_6

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_6
    move-object p2, v4

    .line 78
    :goto_5
    iput-object p2, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->parentId:Ljava/lang/String;

    .line 79
    .line 80
    const/4 v2, 0x0

    .line 81
    goto :goto_7

    .line 82
    :cond_7
    :goto_6
    if-eqz p4, :cond_8

    .line 83
    .line 84
    const-string v4, "audio-external"

    .line 85
    .line 86
    :cond_8
    iput-object v4, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->title:Ljava/lang/String;

    .line 87
    .line 88
    iput-object v1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->parentId:Ljava/lang/String;

    .line 89
    .line 90
    :goto_7
    const-string p1, "object.item.audioItem"

    .line 91
    .line 92
    iput-object p1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->mediaClasString:Ljava/lang/String;

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_9
    sget v0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_IMAGE:I

    .line 96
    .line 97
    if-ne p2, v0, :cond_e

    .line 98
    .line 99
    const-string p2, "ei"

    .line 100
    .line 101
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    const-string v4, "image-internal"

    .line 106
    .line 107
    if-nez v0, :cond_c

    .line 108
    .line 109
    const-string v0, "ii"

    .line 110
    .line 111
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_a

    .line 116
    .line 117
    goto :goto_9

    .line 118
    :cond_a
    if-eqz p4, :cond_b

    .line 119
    .line 120
    goto :goto_8

    .line 121
    :cond_b
    move-object p2, v4

    .line 122
    :goto_8
    iput-object p2, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->parentId:Ljava/lang/String;

    .line 123
    .line 124
    const/4 v2, 0x0

    .line 125
    goto :goto_a

    .line 126
    :cond_c
    :goto_9
    if-eqz p4, :cond_d

    .line 127
    .line 128
    const-string v4, "image-external"

    .line 129
    .line 130
    :cond_d
    iput-object v4, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->title:Ljava/lang/String;

    .line 131
    .line 132
    iput-object v1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->parentId:Ljava/lang/String;

    .line 133
    .line 134
    :goto_a
    const-string p1, "object.item.imageItem"

    .line 135
    .line 136
    iput-object p1, p3, Lcom/hiby/dlna/dlnaserver/ContentInfo;->mediaClasString:Ljava/lang/String;

    .line 137
    .line 138
    goto :goto_4

    .line 139
    :cond_e
    :goto_b
    return v3
.end method

.method private startUp()V
    .locals 6
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InvalidWakeLockTag"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->startDLNA(Landroid/content/Context;)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const-string v1, "power"

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Landroid/os/PowerManager;

    .line 16
    .line 17
    const-string v2, "DMSService"

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-virtual {v1, v3, v2}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iput-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->wakeLock:Landroid/os/PowerManager$WakeLock;

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/os/PowerManager$WakeLock;->acquire()V

    .line 27
    .line 28
    .line 29
    new-instance v1, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;

    .line 30
    .line 31
    invoke-direct {v1, p0, v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMSService;Lcom/hiby/dlna/dlnaserver/service/DMSService$1;)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dmsServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    const-string v2, "DlnaServer"

    .line 43
    .line 44
    const/4 v4, 0x0

    .line 45
    invoke-virtual {v1, v2, v4}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    const-string v4, "DMS Friendly Name"

    .line 50
    .line 51
    const-string v5, "EasyDlna Media Server"

    .line 52
    .line 53
    invoke-interface {v2, v4, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    iput-object v4, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->serverNameString:Ljava/lang/String;

    .line 58
    .line 59
    const-string v4, "ShareVideo"

    .line 60
    .line 61
    iget-boolean v5, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bVideoShared:Z

    .line 62
    .line 63
    invoke-interface {v2, v4, v5}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    iput-boolean v4, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bVideoShared:Z

    .line 68
    .line 69
    const-string v4, "ShareAudio"

    .line 70
    .line 71
    iget-boolean v5, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bAudioShared:Z

    .line 72
    .line 73
    invoke-interface {v2, v4, v5}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    iput-boolean v4, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bAudioShared:Z

    .line 78
    .line 79
    const-string v4, "ShareImage"

    .line 80
    .line 81
    iget-boolean v5, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bImageShared:Z

    .line 82
    .line 83
    invoke-interface {v2, v4, v5}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    iput-boolean v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->bImageShared:Z

    .line 88
    .line 89
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    sget-object v4, Landroid/provider/MediaStore$Video$Media;->INTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 94
    .line 95
    iget-object v5, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbIVObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 96
    .line 97
    invoke-virtual {v2, v4, v3, v5}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 98
    .line 99
    .line 100
    sget-object v4, Landroid/provider/MediaStore$Audio$Media;->INTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 101
    .line 102
    iget-object v5, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbIAObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 103
    .line 104
    invoke-virtual {v2, v4, v3, v5}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 105
    .line 106
    .line 107
    sget-object v4, Landroid/provider/MediaStore$Images$Media;->INTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 108
    .line 109
    iget-object v5, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbIIObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 110
    .line 111
    invoke-virtual {v2, v4, v3, v5}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 112
    .line 113
    .line 114
    sget-object v4, Landroid/provider/MediaStore$Video$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 115
    .line 116
    iget-object v5, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbEVObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 117
    .line 118
    invoke-virtual {v2, v4, v3, v5}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 119
    .line 120
    .line 121
    sget-object v4, Landroid/provider/MediaStore$Audio$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 122
    .line 123
    iget-object v5, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbEAObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 124
    .line 125
    invoke-virtual {v2, v4, v3, v5}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 126
    .line 127
    .line 128
    sget-object v4, Landroid/provider/MediaStore$Images$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 129
    .line 130
    iget-object v5, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dbEIObserver:Lcom/hiby/dlna/dlnaserver/service/DMSService$DBObserver;

    .line 131
    .line 132
    invoke-virtual {v2, v4, v3, v5}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 133
    .line 134
    .line 135
    new-instance v2, Lcom/hiby/dlna/dlnaserver/service/DMSService$ContentBroadcastReceiver;

    .line 136
    .line 137
    invoke-direct {v2, p0, v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService$ContentBroadcastReceiver;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMSService;Lcom/hiby/dlna/dlnaserver/service/DMSService$1;)V

    .line 138
    .line 139
    .line 140
    iput-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->contentBroadcastReceiver:Lcom/hiby/dlna/dlnaserver/service/DMSService$ContentBroadcastReceiver;

    .line 141
    .line 142
    new-instance v0, Landroid/content/IntentFilter;

    .line 143
    .line 144
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 145
    .line 146
    .line 147
    const-string v2, "android.intent.action.MEDIA_EJECT"

    .line 148
    .line 149
    invoke-virtual {v0, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    const-string v2, "android.intent.action.MEDIA_BAD_REMOVAL"

    .line 153
    .line 154
    invoke-virtual {v0, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    const-string v2, "android.intent.action.MEDIA_UNMOUNTED"

    .line 158
    .line 159
    invoke-virtual {v0, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    const-string v2, "android.intent.action.MEDIA_SHARED"

    .line 163
    .line 164
    invoke-virtual {v0, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    iget-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->contentBroadcastReceiver:Lcom/hiby/dlna/dlnaserver/service/DMSService$ContentBroadcastReceiver;

    .line 168
    .line 169
    invoke-virtual {v1, v2, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 170
    .line 171
    .line 172
    :cond_1
    return-void
.end method


# virtual methods
.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dmsServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->startUp()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const-string p1, "DMSService"

    .line 9
    .line 10
    const-string v0, "onBind"

    .line 11
    .line 12
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dmsServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;

    .line 16
    .line 17
    return-object p1
.end method

.method public onCreate()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dmsServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->startUp()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const-string v0, "DMSService"

    .line 9
    .line 10
    const-string v1, "DMS Service onCreate"

    .line 11
    .line 12
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService;->dmsServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSServiceImpl;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->cleanUp()V

    .line 6
    .line 7
    .line 8
    const-string v0, "DMSService"

    .line 9
    .line 10
    const-string v1, "DMS Service onDestroy"

    .line 11
    .line 12
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onStart(Landroid/content/Intent;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/app/Service;->onStart(Landroid/content/Intent;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onUnbind(Landroid/content/Intent;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Service;->onUnbind(Landroid/content/Intent;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method
