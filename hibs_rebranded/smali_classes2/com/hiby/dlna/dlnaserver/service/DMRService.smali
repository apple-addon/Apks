.class public Lcom/hiby/dlna/dlnaserver/service/DMRService;
.super Landroid/app/Service;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRObserver;,
        Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;,
        Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;
    }
.end annotation


# static fields
.field private static final DMRSER_STRING:Ljava/lang/String; = "DMRService"

.field public static final DMR_AUTOSTART_KEY:Ljava/lang/String; = "DMRAutoStart"

.field private static final DMR_NAME_KEY:Ljava/lang/String; = "DMR Friendly Name"

.field private static final DMR_NAME_VALUE:Ljava/lang/String;

.field private static final RENDER_ACTIVITY_NAME_STRING:Ljava/lang/String; = "com.easydlna.video"


# instance fields
.field private bAutoStartup:Z

.field private dmrObserver:Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;

.field private dmrServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;

.field volatile outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

.field private renderNameString:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, " "

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    sget-object v1, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->DMR_NAME_VALUE:Ljava/lang/String;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->bAutoStartup:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->dmrServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->dmrObserver:Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->renderNameString:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method

.method public static synthetic access$000(Lcom/hiby/dlna/dlnaserver/service/DMRService;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->renderNameString:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$002(Lcom/hiby/dlna/dlnaserver/service/DMRService;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->renderNameString:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100(Lcom/hiby/dlna/dlnaserver/service/DMRService;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->native_set_DMRFriendlyName(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/hiby/dlna/dlnaserver/service/DMRService;Z)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->native_start_stop_DMR(Z)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$300(Lcom/hiby/dlna/dlnaserver/service/DMRService;Lcom/hiby/dlna/dlnaserver/RenderStatus;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->native_send_RenderStatus(Lcom/hiby/dlna/dlnaserver/RenderStatus;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/hiby/dlna/dlnaserver/service/DMRService;)Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->dmrObserver:Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$402(Lcom/hiby/dlna/dlnaserver/service/DMRService;Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;)Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->dmrObserver:Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$500(Lcom/hiby/dlna/dlnaserver/service/DMRService;Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRObserver;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->native_add_remove_DMRObserver(Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRObserver;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/hiby/dlna/dlnaserver/service/DMRService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->bAutoStartup:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$702(Lcom/hiby/dlna/dlnaserver/service/DMRService;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->bAutoStartup:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$800(Lcom/hiby/dlna/dlnaserver/service/DMRService;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->native_sendBroadcast(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private cleanUp()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->dmrServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->start_stop_DMR(Z)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->dmrServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->stopDLNA(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private getRenderNameFromPreferences()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v1, "DlnaServer"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "DMR Friendly Name"

    .line 15
    .line 16
    sget-object v2, Lcom/hiby/dlna/dlnaserver/service/DMRService;->DMR_NAME_VALUE:Ljava/lang/String;

    .line 17
    .line 18
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    return-object v0
.end method

.method private native native_add_remove_DMRObserver(Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRObserver;Z)V
.end method

.method private native native_sendBroadcast(I)V
.end method

.method private native native_send_RenderStatus(Lcom/hiby/dlna/dlnaserver/RenderStatus;)V
.end method

.method private native native_set_DMRFriendlyName(Ljava/lang/String;)V
.end method

.method private native native_start_stop_DMR(Z)I
.end method

.method private startUp()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->startDLNA(Landroid/content/Context;)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->getRenderNameFromPreferences()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->renderNameString:Ljava/lang/String;

    .line 13
    .line 14
    invoke-direct {p0, v1}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->native_set_DMRFriendlyName(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v1, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;

    .line 18
    .line 19
    invoke-direct {v1, p0, v0}, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMRService;Lcom/hiby/dlna/dlnaserver/service/DMRService$1;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->dmrServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    invoke-virtual {v1, v0}, Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;->start_stop_DMR(Z)V

    .line 26
    .line 27
    .line 28
    const-string v0, "DMRService"

    .line 29
    .line 30
    const-string v1, "DMR Service onStart"

    .line 31
    .line 32
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method


# virtual methods
.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->dmrServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->startUp()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->dmrServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;

    .line 9
    .line 10
    return-object p1
.end method

.method public onCreate()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->dmrServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->startUp()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->dmrServiceImpl:Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRServiceImpl;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/hiby/dlna/dlnaserver/service/DMRService;->cleanUp()V

    .line 6
    .line 7
    .line 8
    const-string v0, "DMRService"

    .line 9
    .line 10
    const-string v1, "DMR Service onDestroy"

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
