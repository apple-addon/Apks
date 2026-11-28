.class public Lcom/hiby/dlna/dlnaserver/service/DMCService;
.super Landroid/app/Service;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCObserver;,
        Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;,
        Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;,
        Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;,
        Lcom/hiby/dlna/dlnaserver/service/DMCService$AVTransportOpr;
    }
.end annotation


# static fields
.field private static final DMCSER_STRING:Ljava/lang/String; = "DMCService"

.field public static final DMC_AUTOSTART_KEY:Ljava/lang/String; = "DMCAutoStart"

.field private static final TAG:Ljava/lang/String; = "DMCService"

.field private static audioPattern:Ljava/lang/String; = "http-get:\\*:audio([\\s\\S]*)"

.field private static imagePattern:Ljava/lang/String; = "http-get:\\*:image([\\s\\S]*)"

.field private static vedioPatternString:Ljava/lang/String; = "http-get:\\*:video([\\s\\S]*)"


# instance fields
.field private bAutoStartup:Z

.field private dmcCallbacksList:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/hiby/dlna/dlnaserver/IDMCCallback;",
            ">;"
        }
    .end annotation
.end field

.field private dmcObserver:Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;

.field private dmcServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;

.field private dmrDeviceList:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;",
            ">;"
        }
    .end annotation
.end field

.field private dmsDevicesList:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->bAutoStartup:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcObserver:Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;

    .line 11
    .line 12
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcCallbacksList:Ljava/util/ArrayList;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmsDevicesList:Ljava/util/ArrayList;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmrDeviceList:Ljava/util/ArrayList;

    .line 22
    .line 23
    return-void
.end method

.method private NotfiyCallbacks(Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;III)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcCallbacksList:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcCallbacksList:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/hiby/dlna/dlnaserver/IDMCCallback;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    :try_start_1
    iget-object v3, p1, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->device:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 25
    .line 26
    iget-object v3, v3, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 27
    .line 28
    invoke-interface {v2, v3, p2, p3, p4}, Lcom/hiby/dlna/dlnaserver/IDMCCallback;->ContentNotify(Ljava/lang/String;III)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :catch_0
    move-exception p1

    .line 35
    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcCallbacksList:Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 41
    .line 42
    .line 43
    monitor-exit v0

    .line 44
    return-void

    .line 45
    :cond_0
    monitor-exit v0

    .line 46
    goto :goto_2

    .line 47
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 48
    throw p1

    .line 49
    :cond_1
    :goto_2
    return-void
.end method

.method private NotifyCallbacks(Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcCallbacksList:Ljava/util/ArrayList;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcCallbacksList:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lcom/hiby/dlna/dlnaserver/IDMCCallback;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    :try_start_1
    iget-object v3, p1, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->device:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 23
    .line 24
    invoke-interface {v2, v3}, Lcom/hiby/dlna/dlnaserver/IDMCCallback;->DeviceNotify(Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto :goto_1

    .line 30
    :catch_0
    move-exception p1

    .line 31
    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcCallbacksList:Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 37
    .line 38
    .line 39
    monitor-exit v0

    .line 40
    return-void

    .line 41
    :cond_0
    monitor-exit v0

    .line 42
    return-void

    .line 43
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 44
    throw p1
.end method

.method public static synthetic access$000(Lcom/hiby/dlna/dlnaserver/service/DMCService;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->native_getDeviceActionUrl(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$100(Lcom/hiby/dlna/dlnaserver/service/DMCService;Ljava/lang/String;Ljava/lang/String;II)[Lcom/hiby/dlna/dlnaserver/ContentInfo;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->native_browseChildren(Ljava/lang/String;Ljava/lang/String;II)[Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$1100(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmsDevicesList:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1200(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->NotifyCallbacks(Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1300(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmrDeviceList:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1400(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcCallbacksList:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1500(Lcom/hiby/dlna/dlnaserver/service/DMCService;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->native_searchNetwork(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1600(Lcom/hiby/dlna/dlnaserver/service/DMCService;Z)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->native_start_stop_DMC(Z)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$1700(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcObserver:Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1702(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;)Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcObserver:Lcom/hiby/dlna/dlnaserver/service/DMCService$DMCObserver;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1900(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCObserver;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->native_add_remove_DMCObserver(Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCObserver;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->audioPattern:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$2000(Lcom/hiby/dlna/dlnaserver/service/DMCService;Ljava/lang/String;ILjava/lang/String;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->native_playControl(Ljava/lang/String;ILjava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$2100(Lcom/hiby/dlna/dlnaserver/service/DMCService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->bAutoStartup:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$2102(Lcom/hiby/dlna/dlnaserver/service/DMCService;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->bAutoStartup:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$300()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->vedioPatternString:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$400()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->imagePattern:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$500(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;III)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->NotfiyCallbacks(Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;III)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/hiby/dlna/dlnaserver/service/DMCService;Ljava/lang/String;Ljava/lang/String;Lcom/hiby/dlna/dlnaserver/ContentInfo;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->native_browseMetaData(Ljava/lang/String;Ljava/lang/String;Lcom/hiby/dlna/dlnaserver/ContentInfo;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private cleanUp()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcCallbacksList:Ljava/util/ArrayList;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcCallbacksList:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lcom/hiby/dlna/dlnaserver/IDMCCallback;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    goto :goto_5

    .line 25
    :cond_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcCallbacksList:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 28
    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    iput-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcCallbacksList:Ljava/util/ArrayList;

    .line 32
    .line 33
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    iget-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmsDevicesList:Ljava/util/ArrayList;

    .line 35
    .line 36
    monitor-enter v2

    .line 37
    :try_start_1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmsDevicesList:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_1

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    check-cast v3, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 54
    .line 55
    invoke-virtual {v3}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->stopFetchInfo()V

    .line 56
    .line 57
    .line 58
    const/4 v4, 0x1

    .line 59
    invoke-virtual {v3, v4}, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;->destroyResources(Z)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :catchall_1
    move-exception v0

    .line 64
    goto :goto_4

    .line 65
    :cond_1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmsDevicesList:Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 68
    .line 69
    .line 70
    iput-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmsDevicesList:Ljava/util/ArrayList;

    .line 71
    .line 72
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 73
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmrDeviceList:Ljava/util/ArrayList;

    .line 74
    .line 75
    monitor-enter v0

    .line 76
    :try_start_2
    iget-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmrDeviceList:Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-eqz v3, :cond_2

    .line 87
    .line 88
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    check-cast v3, Lcom/hiby/dlna/dlnaserver/service/DMCService$DlnaDeviceEx;

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :catchall_2
    move-exception v1

    .line 96
    goto :goto_3

    .line 97
    :cond_2
    iget-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmrDeviceList:Ljava/util/ArrayList;

    .line 98
    .line 99
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 100
    .line 101
    .line 102
    iput-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmrDeviceList:Ljava/util/ArrayList;

    .line 103
    .line 104
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 105
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;

    .line 106
    .line 107
    const/4 v2, 0x0

    .line 108
    invoke-virtual {v0, v2}, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->start_stop_DMC(Z)V

    .line 109
    .line 110
    .line 111
    iput-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;

    .line 112
    .line 113
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->stopDLNA(Landroid/content/Context;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :goto_3
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 118
    throw v1

    .line 119
    :goto_4
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 120
    throw v0

    .line 121
    :goto_5
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 122
    throw v1
.end method

.method private native native_add_remove_DMCObserver(Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCObserver;Z)V
.end method

.method private native native_browseChildren(Ljava/lang/String;Ljava/lang/String;II)[Lcom/hiby/dlna/dlnaserver/ContentInfo;
.end method

.method private native native_browseMetaData(Ljava/lang/String;Ljava/lang/String;Lcom/hiby/dlna/dlnaserver/ContentInfo;)I
.end method

.method private native native_getDeviceActionUrl(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
.end method

.method private native native_playControl(Ljava/lang/String;ILjava/lang/String;)I
.end method

.method private native native_searchNetwork(I)V
.end method

.method private native native_start_stop_DMC(Z)I
.end method

.method private startUp()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->startDLNA(Landroid/content/Context;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const-string v1, "DMCService"

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const-string v0, "start dlna fails"

    .line 14
    .line 15
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance v0, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-direct {v0, p0, v2}, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMCService;Lcom/hiby/dlna/dlnaserver/service/DMCService$1;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;

    .line 26
    .line 27
    new-instance v0, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmsDevicesList:Ljava/util/ArrayList;

    .line 33
    .line 34
    new-instance v0, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmrDeviceList:Ljava/util/ArrayList;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;

    .line 42
    .line 43
    const/4 v2, 0x1

    .line 44
    invoke-virtual {v0, v2}, Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;->start_stop_DMC(Z)V

    .line 45
    .line 46
    .line 47
    const-string v0, "DMCService started"

    .line 48
    .line 49
    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    return-void
.end method


# virtual methods
.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->startUp()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;

    .line 9
    .line 10
    return-object p1
.end method

.method public onCreate()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->startUp()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMCService;->dmcServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMCService$IDMCServiceImpl;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/hiby/dlna/dlnaserver/service/DMCService;->cleanUp()V

    .line 6
    .line 7
    .line 8
    const-string v0, "DMCService"

    .line 9
    .line 10
    const-string v1, "DMCService onDestroy"

    .line 11
    .line 12
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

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
