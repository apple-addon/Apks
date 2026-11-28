.class public Lcom/auraudio/music/tools/HiByLinkDeviceTool;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;,
        Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;
    }
.end annotation


# static fields
.field public static final HIBYLINK_OPEN_STATE:Ljava/lang/String; = "HIBYLINK_OPEN_STATE"

.field private static final HibyLinkDevice:Ljava/lang/String; = "HibyLinkDeviceTool"

.field private static final LastConnectDevice:Ljava/lang/String; = "LastConnectDevice"

.field public static final LastConnectIsClient:Ljava/lang/String; = "LastConnectIsClient"

.field private static instance:Lcom/auraudio/music/tools/HiByLinkDeviceTool;


# instance fields
.field private connectList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/Address;",
            ">;"
        }
    .end annotation
.end field

.field private connnectCallback:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;",
            ">;"
        }
    .end annotation
.end field

.field private hasPairedList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/Address;",
            ">;"
        }
    .end annotation
.end field

.field private hasPairedtCallback:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;",
            ">;"
        }
    .end annotation
.end field

.field private mActivity:Landroid/app/Activity;

.field private mContext:Landroid/content/Context;

.field private mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

.field private mScanCallBack:Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;

.field private mScanUtil:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

.field private onSmartLinkSimpleListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

.field private permissionsIntroView:Landroid/view/View;

.field private unPairedCallback:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;",
            ">;"
        }
    .end annotation
.end field

.field private unPairedList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/Address;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroid/app/Activity;)V
    .locals 1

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
    iput-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->connnectCallback:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedtCallback:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedCallback:Ljava/util/List;

    .line 24
    .line 25
    new-instance v0, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->connectList:Ljava/util/List;

    .line 31
    .line 32
    new-instance v0, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedList:Ljava/util/List;

    .line 38
    .line 39
    new-instance v0, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedList:Ljava/util/List;

    .line 45
    .line 46
    new-instance v0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;

    .line 47
    .line 48
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool$4;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V

    .line 49
    .line 50
    .line 51
    iput-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->onSmartLinkSimpleListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

    .line 52
    .line 53
    iput-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 54
    .line 55
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->onSmartLinkSimpleListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->addOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Landroid/view/View;Lcom/hiby/music/smartlink/source/Address;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$checkConnect$8(Landroid/view/View;Lcom/hiby/music/smartlink/source/Address;Ljava/lang/Boolean;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->permissionsIntroView:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->notifyUnPairedDevice(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$102(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Landroid/view/View;)Landroid/view/View;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->permissionsIntroView:Landroid/view/View;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Lcom/hiby/music/smartlink/source/Address;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->checkConnect(Lcom/hiby/music/smartlink/source/Address;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mScanCallBack:Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Lcom/hiby/music/smartlink/source/Address;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->checkAddress(Lcom/hiby/music/smartlink/source/Address;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getScanUtil()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->connectList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->notifyConnectDevice(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$702(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedList:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$800(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->notifyPairedDevice(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$902(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedList:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic b(Lcom/auraudio/music/tools/HiByLinkDeviceTool;LP6/A;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$deleteHibyLinkDevice$18(LP6/A;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$deleteHibyLinkDevice$16()V

    return-void
.end method

.method private checkAddress(Lcom/hiby/music/smartlink/source/Address;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->getServerIP()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getModelNumber()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/Address;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/Address;->getAddress()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getConnectDevice()Lcom/hiby/music/smartlink/source/Address;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-virtual {v0, p1}, Lcom/hiby/music/smartlink/source/Address;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedList:Ljava/util/List;

    .line 54
    .line 55
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Lcom/hiby/music/smartlink/source/Address;

    .line 70
    .line 71
    invoke-virtual {v1, p1}, Lcom/hiby/music/smartlink/source/Address;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_2

    .line 76
    .line 77
    return-void

    .line 78
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedList:Ljava/util/List;

    .line 79
    .line 80
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_5

    .line 89
    .line 90
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    check-cast v1, Lcom/hiby/music/smartlink/source/Address;

    .line 95
    .line 96
    invoke-virtual {v1, p1}, Lcom/hiby/music/smartlink/source/Address;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-eqz v1, :cond_4

    .line 101
    .line 102
    return-void

    .line 103
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedList:Ljava/util/List;

    .line 104
    .line 105
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedList:Ljava/util/List;

    .line 109
    .line 110
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->notifyUnPairedDevice(Ljava/util/List;)V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method private checkConnect(Lcom/hiby/music/smartlink/source/Address;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getScanUtil()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getScanUtil()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/auraudio/music/tools/y0;

    .line 13
    .line 14
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/tools/y0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Lcom/hiby/music/smartlink/source/Address;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->registerDeviceOnCallBack(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$DeviceOnCallback;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/Address;->getType()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x1

    .line 25
    if-eq v0, v1, :cond_9

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    if-eq v0, v1, :cond_7

    .line 29
    .line 30
    const/16 v2, 0x8

    .line 31
    .line 32
    if-eq v0, v2, :cond_1

    .line 33
    .line 34
    goto/16 :goto_0

    .line 35
    .line 36
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isBleEnable(Landroid/content/Context;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHandler;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    new-instance v0, Lcom/auraudio/music/tools/C0;

    .line 49
    .line 50
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/C0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 58
    .line 59
    const/16 v2, 0x17

    .line 60
    .line 61
    if-lt v0, v2, :cond_5

    .line 62
    .line 63
    sget-boolean v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->IS_ENABLED_PERMISSIONS_INTRO:Z

    .line 64
    .line 65
    if-eqz v0, :cond_4

    .line 66
    .line 67
    sget-object v0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->instance:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 68
    .line 69
    iget-object v0, v0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mActivity:Landroid/app/Activity;

    .line 70
    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    new-instance v1, Lcom/auraudio/music/tools/D0;

    .line 74
    .line 75
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/tools/D0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Lcom/hiby/music/smartlink/source/Address;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 79
    .line 80
    .line 81
    :cond_3
    return-void

    .line 82
    :cond_4
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getScanUtil()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->getRxPermissions()Lp9/b;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    const-string v1, "android.permission.BLUETOOTH"

    .line 91
    .line 92
    const-string v2, "android.permission.BLUETOOTH_ADMIN"

    .line 93
    .line 94
    const-string v3, "android.permission.ACCESS_COARSE_LOCATION"

    .line 95
    .line 96
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v0, v1}, Lp9/b;->n([Ljava/lang/String;)Lja/B;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    new-instance v1, Lcom/auraudio/music/tools/E0;

    .line 105
    .line 106
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/tools/E0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Lcom/hiby/music/smartlink/source/Address;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_5
    invoke-static {}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isBluetoothEnable()Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-nez v0, :cond_6

    .line 118
    .line 119
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 120
    .line 121
    invoke-static {p1, v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->turnOnBle(Landroid/content/Context;I)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_6
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->doConnect(Lcom/hiby/music/smartlink/source/Address;)V

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 130
    .line 131
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isWifiConnected(Landroid/content/Context;)Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-eqz v0, :cond_8

    .line 136
    .line 137
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->doConnect(Lcom/hiby/music/smartlink/source/Address;)V

    .line 138
    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_8
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHandler;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    new-instance v0, Lcom/auraudio/music/tools/z0;

    .line 146
    .line 147
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/z0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 151
    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_9
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 155
    .line 156
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isBluetoothExist(Landroid/content/Context;)Z

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-eqz v0, :cond_a

    .line 161
    .line 162
    new-instance v0, Lcom/auraudio/music/tools/A0;

    .line 163
    .line 164
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/tools/A0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Lcom/hiby/music/smartlink/source/Address;)V

    .line 165
    .line 166
    .line 167
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 168
    .line 169
    .line 170
    goto :goto_0

    .line 171
    :cond_a
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHandler;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    new-instance v0, Lcom/auraudio/music/tools/B0;

    .line 176
    .line 177
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/B0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 181
    .line 182
    .line 183
    :goto_0
    return-void
.end method

.method public static convertToHiByLinkDevice(ILjava/util/List;)Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/Address;",
            ">;)",
            "Ljava/util/List<",
            "LH4/n;",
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
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const/4 v3, 0x0

    .line 15
    const-string v4, "HiBy_Music_Test_Mode"

    .line 16
    .line 17
    invoke-virtual {v1, v4, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_8

    .line 30
    .line 31
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Lcom/hiby/music/smartlink/source/Address;

    .line 36
    .line 37
    if-nez v2, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    new-instance v3, LH4/n;

    .line 41
    .line 42
    invoke-direct {v3}, LH4/n;-><init>()V

    .line 43
    .line 44
    .line 45
    iput p0, v3, LH4/n;->b:I

    .line 46
    .line 47
    invoke-virtual {v2}, Lcom/hiby/music/smartlink/source/Address;->getName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v2}, Lcom/hiby/music/smartlink/source/Address;->getAddress()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-virtual {v2}, Lcom/hiby/music/smartlink/source/Address;->getType()I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    const/4 v7, 0x6

    .line 60
    const-string v8, ")"

    .line 61
    .line 62
    const-string v9, "("

    .line 63
    .line 64
    const/4 v10, 0x1

    .line 65
    if-eq v6, v10, :cond_7

    .line 66
    .line 67
    const/4 v10, 0x2

    .line 68
    if-eq v6, v10, :cond_3

    .line 69
    .line 70
    const/16 v10, 0x8

    .line 71
    .line 72
    if-eq v6, v10, :cond_1

    .line 73
    .line 74
    const-string v5, "Unknown"

    .line 75
    .line 76
    goto/16 :goto_3

    .line 77
    .line 78
    :cond_1
    const-string v6, "Ble"

    .line 79
    .line 80
    if-eqz v1, :cond_2

    .line 81
    .line 82
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 83
    .line 84
    .line 85
    move-result v10

    .line 86
    if-le v10, v7, :cond_2

    .line 87
    .line 88
    new-instance v7, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    :cond_2
    :goto_1
    move-object v5, v6

    .line 110
    goto :goto_3

    .line 111
    :cond_3
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 112
    .line 113
    .line 114
    move-result v6

    .line 115
    const/16 v7, 0xa

    .line 116
    .line 117
    const-string v10, "Wifi"

    .line 118
    .line 119
    if-le v6, v7, :cond_6

    .line 120
    .line 121
    const/16 v6, 0x2e

    .line 122
    .line 123
    invoke-virtual {v5, v6}, Ljava/lang/String;->lastIndexOf(I)I

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    const/16 v7, 0x3a

    .line 128
    .line 129
    invoke-virtual {v5, v7}, Ljava/lang/String;->indexOf(I)I

    .line 130
    .line 131
    .line 132
    move-result v7

    .line 133
    const/4 v11, -0x1

    .line 134
    if-eq v6, v11, :cond_5

    .line 135
    .line 136
    if-eq v7, v11, :cond_4

    .line 137
    .line 138
    if-ge v6, v7, :cond_5

    .line 139
    .line 140
    add-int/lit8 v6, v6, 0x1

    .line 141
    .line 142
    invoke-virtual {v5, v6, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    goto :goto_2

    .line 147
    :cond_4
    add-int/lit8 v6, v6, 0x1

    .line 148
    .line 149
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 150
    .line 151
    .line 152
    move-result v7

    .line 153
    invoke-virtual {v5, v6, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    goto :goto_2

    .line 158
    :cond_5
    const-string v5, ""

    .line 159
    .line 160
    :goto_2
    new-instance v6, Ljava/lang/StringBuilder;

    .line 161
    .line 162
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    :cond_6
    move-object v5, v10

    .line 182
    goto :goto_3

    .line 183
    :cond_7
    const-string v6, "Bt"

    .line 184
    .line 185
    if-eqz v1, :cond_2

    .line 186
    .line 187
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 188
    .line 189
    .line 190
    move-result v10

    .line 191
    if-le v10, v7, :cond_2

    .line 192
    .line 193
    new-instance v7, Ljava/lang/StringBuilder;

    .line 194
    .line 195
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    goto :goto_1

    .line 215
    :goto_3
    iput-object v5, v3, LH4/n;->a:Ljava/lang/String;

    .line 216
    .line 217
    iput-object v4, v3, LH4/n;->c:Ljava/lang/String;

    .line 218
    .line 219
    invoke-virtual {v2}, Lcom/hiby/music/smartlink/source/Address;->getAddress()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v4

    .line 223
    iput-object v4, v3, LH4/n;->d:Ljava/lang/String;

    .line 224
    .line 225
    invoke-virtual {v2}, Lcom/hiby/music/smartlink/source/Address;->ismIsBoundListDevice()Z

    .line 226
    .line 227
    .line 228
    move-result v2

    .line 229
    iput-boolean v2, v3, LH4/n;->e:Z

    .line 230
    .line 231
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    goto/16 :goto_0

    .line 235
    .line 236
    :cond_8
    return-object v0
.end method

.method public static synthetic d(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$onChangeDevice$15(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private doConnect(Lcom/hiby/music/smartlink/source/Address;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "doConnect, address:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 24
    .line 25
    invoke-virtual {v0, v1, p1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->initDevice(Landroid/content/Context;Lcom/hiby/music/smartlink/source/Address;)V

    .line 26
    .line 27
    .line 28
    new-instance p1, Landroid/content/Intent;

    .line 29
    .line 30
    sget-object v0, LP6/F1;->J:Ljava/lang/String;

    .line 31
    .line 32
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 36
    .line 37
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0, p1}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/tools/HiByLinkDeviceTool;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$onDisConnectDevice$12(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Lcom/hiby/music/smartlink/source/Address;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$checkConnect$4(Lcom/hiby/music/smartlink/source/Address;)V

    return-void
.end method

.method public static synthetic g(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$deleteHibyLinkDevice$19(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance(Landroid/app/Activity;)Lcom/auraudio/music/tools/HiByLinkDeviceTool;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->instance:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->isValid()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    :cond_0
    new-instance v0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;-><init>(Landroid/app/Activity;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->instance:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 17
    .line 18
    :cond_1
    sget-object v0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->instance:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 19
    .line 20
    iput-object p0, v0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mActivity:Landroid/app/Activity;

    .line 21
    .line 22
    return-object v0
.end method

.method private getScanUtil()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mScanUtil:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->isValid()Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    invoke-static {}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->getInstance()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mActivity:Landroid/app/Activity;

    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->setActivity(Landroid/app/Activity;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mScanUtil:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->initScanUtil()V

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mScanUtil:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    return-object v0
.end method

.method public static synthetic h(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Lcom/hiby/music/smartlink/source/Address;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$checkConnect$9(Lcom/hiby/music/smartlink/source/Address;)V

    return-void
.end method

.method public static synthetic i(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$onDisConnectDevice$13(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private initScanUtil()V
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->IS_ENABLED_PERMISSIONS_INTRO:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mScanUtil:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    new-instance v1, Lcom/auraudio/music/tools/HiByLinkDeviceTool$1;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool$1;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->setOnBtPermissionListener(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public static synthetic j(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$checkConnect$6()V

    return-void
.end method

.method public static synthetic k(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$checkConnect$7()V

    return-void
.end method

.method public static synthetic l(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$checkConnect$5()V

    return-void
.end method

.method private synthetic lambda$checkConnect$0(Lcom/hiby/music/smartlink/source/Address;Z)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->doConnect(Lcom/hiby/music/smartlink/source/Address;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method private synthetic lambda$checkConnect$1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const v1, 0x7f1307b5

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private synthetic lambda$checkConnect$10()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const v1, 0x7f130503

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private synthetic lambda$checkConnect$11(Lcom/hiby/music/smartlink/source/Address;Ljava/lang/Boolean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isBluetoothEnable()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 14
    .line 15
    const/4 p2, 0x2

    .line 16
    invoke-static {p1, p2}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->turnOnBle(Landroid/content/Context;I)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->doConnect(Lcom/hiby/music/smartlink/source/Address;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHandler;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance p2, Lcom/auraudio/music/tools/n0;

    .line 29
    .line 30
    invoke-direct {p2, p0}, Lcom/auraudio/music/tools/n0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 34
    .line 35
    .line 36
    :goto_0
    return-void
.end method

.method private synthetic lambda$checkConnect$2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const v1, 0x7f130503

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private synthetic lambda$checkConnect$3(Landroid/view/View;Lcom/hiby/music/smartlink/source/Address;Ljava/lang/Boolean;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->instance:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->removePermissionsViewFromActivity(Landroid/app/Activity;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-static {}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isBluetoothEnable()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 21
    .line 22
    const/4 p2, 0x2

    .line 23
    invoke-static {p1, p2}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->turnOnBluetooth(Landroid/content/Context;I)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-direct {p0, p2}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->doConnect(Lcom/hiby/music/smartlink/source/Address;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHandler;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance p2, Lcom/auraudio/music/tools/F0;

    .line 36
    .line 37
    invoke-direct {p2, p0}, Lcom/auraudio/music/tools/F0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 41
    .line 42
    .line 43
    :goto_0
    return-void
.end method

.method private synthetic lambda$checkConnect$4(Lcom/hiby/music/smartlink/source/Address;)V
    .locals 4

    .line 1
    sget-boolean v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->IS_ENABLED_PERMISSIONS_INTRO:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object v0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->instance:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mActivity:Landroid/app/Activity;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const v1, 0x7f1304fe

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->instance:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 20
    .line 21
    iget-object v1, v1, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mActivity:Landroid/app/Activity;

    .line 22
    .line 23
    const v2, 0x7f130508

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sget-object v2, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->instance:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 31
    .line 32
    iget-object v2, v2, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mActivity:Landroid/app/Activity;

    .line 33
    .line 34
    invoke-static {v2, v0, v1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->addPermissionsViewToActivity(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getScanUtil()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->getRxPermissions()Lp9/b;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v2, "android.permission.BLUETOOTH"

    .line 47
    .line 48
    const-string v3, "android.permission.BLUETOOTH_ADMIN"

    .line 49
    .line 50
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v0, v2}, Lp9/b;->n([Ljava/lang/String;)Lja/B;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    new-instance v2, Lcom/auraudio/music/tools/G0;

    .line 59
    .line 60
    invoke-direct {v2, p0, v1, p1}, Lcom/auraudio/music/tools/G0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Landroid/view/View;Lcom/hiby/music/smartlink/source/Address;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v2}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method private synthetic lambda$checkConnect$5()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const v1, 0x7f1300d5

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private synthetic lambda$checkConnect$6()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const v1, 0x7f1300d0

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private synthetic lambda$checkConnect$7()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const v1, 0x7f130503

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private synthetic lambda$checkConnect$8(Landroid/view/View;Lcom/hiby/music/smartlink/source/Address;Ljava/lang/Boolean;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->instance:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->removePermissionsViewFromActivity(Landroid/app/Activity;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-static {}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isBluetoothEnable()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 21
    .line 22
    const/4 p2, 0x2

    .line 23
    invoke-static {p1, p2}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->turnOnBle(Landroid/content/Context;I)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-direct {p0, p2}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->doConnect(Lcom/hiby/music/smartlink/source/Address;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHandler;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance p2, Lcom/auraudio/music/tools/t0;

    .line 36
    .line 37
    invoke-direct {p2, p0}, Lcom/auraudio/music/tools/t0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 41
    .line 42
    .line 43
    :goto_0
    return-void
.end method

.method private synthetic lambda$checkConnect$9(Lcom/hiby/music/smartlink/source/Address;)V
    .locals 5

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->instance:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const v1, 0x7f1304fe

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->instance:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 13
    .line 14
    iget-object v1, v1, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mActivity:Landroid/app/Activity;

    .line 15
    .line 16
    const v2, 0x7f130508

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    sget-object v2, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->instance:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 24
    .line 25
    iget-object v2, v2, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mActivity:Landroid/app/Activity;

    .line 26
    .line 27
    invoke-static {v2, v0, v1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->addPermissionsViewToActivity(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getScanUtil()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->getRxPermissions()Lp9/b;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const-string v2, "android.permission.BLUETOOTH"

    .line 40
    .line 41
    const-string v3, "android.permission.BLUETOOTH_ADMIN"

    .line 42
    .line 43
    const-string v4, "android.permission.ACCESS_COARSE_LOCATION"

    .line 44
    .line 45
    filled-new-array {v4, v2, v3}, [Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v1, v2}, Lp9/b;->n([Ljava/lang/String;)Lja/B;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    new-instance v2, Lcom/auraudio/music/tools/q0;

    .line 54
    .line 55
    invoke-direct {v2, p0, v0, p1}, Lcom/auraudio/music/tools/q0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Landroid/view/View;Lcom/hiby/music/smartlink/source/Address;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v2}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method private synthetic lambda$deleteHibyLinkDevice$16()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const v1, 0x7f1301ec

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private synthetic lambda$deleteHibyLinkDevice$17()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const v1, 0x7f1301e8

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private synthetic lambda$deleteHibyLinkDevice$18(LP6/A;ILandroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedList:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-ge p2, p1, :cond_4

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedList:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/hiby/music/smartlink/source/Address;

    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    iget-object p3, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 25
    .line 26
    const-string v0, "HibyLinkDeviceTool"

    .line 27
    .line 28
    invoke-virtual {p2, v0, p3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getSringArray2(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/Address;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 37
    .line 38
    invoke-static {v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->loadLastHibyLinkDevice(Landroid/content/Context;)Lcom/hiby/music/smartlink/source/Address;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-eqz v1, :cond_0

    .line 43
    .line 44
    invoke-virtual {v1, p1}, Lcom/hiby/music/smartlink/source/Address;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->saveLastHibyLinkDevice(Landroid/content/Context;Lcom/hiby/music/smartlink/source/Address;)V

    .line 54
    .line 55
    .line 56
    :cond_0
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_2

    .line 65
    .line 66
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    check-cast v2, Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {v2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eqz v3, :cond_1

    .line 77
    .line 78
    invoke-interface {p2, v2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    iget-object p3, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedList:Ljava/util/List;

    .line 82
    .line 83
    invoke-interface {p3, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    const/4 p3, 0x1

    .line 87
    goto :goto_0

    .line 88
    :cond_2
    const/4 p3, 0x0

    .line 89
    :goto_0
    if-eqz p3, :cond_3

    .line 90
    .line 91
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    iget-object v2, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 96
    .line 97
    invoke-virtual {v1, v0, p2, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setSringArray2(Ljava/lang/String;Ljava/util/List;Landroid/content/Context;)V

    .line 98
    .line 99
    .line 100
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->removeDevice(Lcom/hiby/music/smartlink/source/Address;)V

    .line 101
    .line 102
    .line 103
    :cond_3
    if-eqz p3, :cond_4

    .line 104
    .line 105
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHandler;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    new-instance p2, Lcom/auraudio/music/tools/w0;

    .line 110
    .line 111
    invoke-direct {p2, p0}, Lcom/auraudio/music/tools/w0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 115
    .line 116
    .line 117
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedList:Ljava/util/List;

    .line 118
    .line 119
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->notifyPairedDevice(Ljava/util/List;)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_4
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHandler;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    new-instance p2, Lcom/auraudio/music/tools/x0;

    .line 128
    .line 129
    invoke-direct {p2, p0}, Lcom/auraudio/music/tools/x0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 133
    .line 134
    .line 135
    :goto_1
    return-void
.end method

.method private static synthetic lambda$deleteHibyLinkDevice$19(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onChangeDevice$14(LP6/A;Lcom/hiby/music/smartlink/source/Address;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 5
    .line 6
    new-instance p3, Lcom/auraudio/music/tools/HiByLinkDeviceTool$2;

    .line 7
    .line 8
    invoke-direct {p3, p0, p2}, Lcom/auraudio/music/tools/HiByLinkDeviceTool$2;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Lcom/hiby/music/smartlink/source/Address;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p3}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->closeForAnotherConnect(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;)Z

    .line 12
    .line 13
    .line 14
    new-instance p1, Landroid/content/Intent;

    .line 15
    .line 16
    sget-object p2, LP6/F1;->L:Ljava/lang/String;

    .line 17
    .line 18
    invoke-direct {p1, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 22
    .line 23
    invoke-static {p2}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {p2, p1}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 28
    .line 29
    .line 30
    iget-object p2, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 31
    .line 32
    invoke-virtual {p2, p1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method private static synthetic lambda$onChangeDevice$15(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onDisConnectDevice$12(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->disconnect()Z

    .line 7
    .line 8
    .line 9
    new-instance p1, Landroid/content/Intent;

    .line 10
    .line 11
    sget-object p2, LP6/F1;->L:Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {p1, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 17
    .line 18
    invoke-static {p2}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p2, p1}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private static synthetic lambda$onDisConnectDevice$13(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static loadHibyLinkDevice(Landroid/content/Context;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/Address;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "HibyLinkDeviceTool"

    .line 6
    .line 7
    invoke-virtual {v0, v1, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getSringArray2(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Ljava/lang/String;

    .line 31
    .line 32
    const-string v2, ""

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-static {v1}, Lcom/hiby/music/smartlink/source/Address;->toAddress(Ljava/lang/String;)Lcom/hiby/music/smartlink/source/Address;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    return-object v0
.end method

.method public static loadHibyLinkOpenState(Landroid/content/Context;)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "HIBYLINK_OPEN_STATE"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiBylinkClient()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    :cond_0
    return v2
.end method

.method public static loadLastHibyLinkDevice(Landroid/content/Context;)Lcom/hiby/music/smartlink/source/Address;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "LastConnectDevice"

    .line 6
    .line 7
    const-string v2, ""

    .line 8
    .line 9
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {p0}, Lcom/hiby/music/smartlink/source/Address;->toAddress(Ljava/lang/String;)Lcom/hiby/music/smartlink/source/Address;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 28
    return-object p0
.end method

.method public static loadLastIsClient(Landroid/content/Context;)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "LastConnectIsClient"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public static synthetic m(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$checkConnect$10()V

    return-void
.end method

.method public static synthetic n(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Lcom/hiby/music/smartlink/source/Address;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$checkConnect$11(Lcom/hiby/music/smartlink/source/Address;Ljava/lang/Boolean;)V

    return-void
.end method

.method private notifyConnectDevice(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/Address;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->connnectCallback:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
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
    check-cast v1, Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v1, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;->callback(Ljava/util/List;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method private notifyPairedDevice(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/Address;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedtCallback:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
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
    check-cast v1, Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v1, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;->callback(Ljava/util/List;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method private notifyUnPairedDevice(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/Address;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedCallback:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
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
    check-cast v1, Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v1, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;->callback(Ljava/util/List;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method public static synthetic o(Lcom/auraudio/music/tools/HiByLinkDeviceTool;LP6/A;Lcom/hiby/music/smartlink/source/Address;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$onChangeDevice$14(LP6/A;Lcom/hiby/music/smartlink/source/Address;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private onChangeDevice(Lcom/hiby/music/smartlink/source/Address;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->checkIsDisconnecting()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, LP6/A;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    const v2, 0x7f140154

    .line 15
    .line 16
    .line 17
    const/16 v3, 0x60

    .line 18
    .line 19
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 24
    .line 25
    .line 26
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 29
    .line 30
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    const v3, 0x7f1302fc

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 45
    .line 46
    new-instance v2, Lcom/auraudio/music/tools/o0;

    .line 47
    .line 48
    invoke-direct {v2, p0, v0, p1}, Lcom/auraudio/music/tools/o0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;LP6/A;Lcom/hiby/music/smartlink/source/Address;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 55
    .line 56
    new-instance v1, Lcom/auraudio/music/tools/p0;

    .line 57
    .line 58
    invoke-direct {v1, v0}, Lcom/auraudio/music/tools/p0;-><init>(LP6/A;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, LP6/A;->show()V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public static synthetic p(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$checkConnect$2()V

    return-void
.end method

.method public static synthetic q(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$checkConnect$1()V

    return-void
.end method

.method public static synthetic r(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Landroid/view/View;Lcom/hiby/music/smartlink/source/Address;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$checkConnect$3(Landroid/view/View;Lcom/hiby/music/smartlink/source/Address;Ljava/lang/Boolean;)V

    return-void
.end method

.method private removeDevice(Lcom/hiby/music/smartlink/source/Address;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->isHasBlueToothPermission(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 11
    .line 12
    const-string v1, "android.permission.BLUETOOTH_CONNECT"

    .line 13
    .line 14
    invoke-static {v0, v1}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    new-instance p1, Ljava/lang/Exception;

    .line 21
    .line 22
    const-string v0, "Manifest.permission.BLUETOOTH_CONNECT != PackageManager.PERMISSION_GRANTED"

    .line 23
    .line 24
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->getBondedDevices()Ljava/util/Set;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Landroid/bluetooth/BluetoothDevice;

    .line 54
    .line 55
    invoke-virtual {v1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    if-eqz v1, :cond_2

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/Address;->getAddress()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    return-void
.end method

.method public static synthetic s(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Lcom/hiby/music/smartlink/source/Address;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$checkConnect$0(Lcom/hiby/music/smartlink/source/Address;Z)V

    return-void
.end method

.method public static saveHibyLinkDevice(Landroid/content/Context;Lcom/hiby/music/smartlink/source/Address;)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "HibyLinkDeviceTool"

    .line 6
    .line 7
    invoke-virtual {v0, v1, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getSringArray2(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/Address;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_0

    .line 36
    .line 37
    const/4 p0, 0x0

    .line 38
    return p0

    .line 39
    :cond_1
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1, v1, v0, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setSringArray2(Ljava/lang/String;Ljava/util/List;Landroid/content/Context;)V

    .line 47
    .line 48
    .line 49
    const/4 p0, 0x1

    .line 50
    return p0
.end method

.method public static saveHibyLinkOpenState(Landroid/content/Context;Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "HIBYLINK_OPEN_STATE"

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static saveLastHibyLinkDevice(Landroid/content/Context;Lcom/hiby/music/smartlink/source/Address;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/Address;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string p1, ""

    .line 9
    .line 10
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "LastConnectDevice"

    .line 15
    .line 16
    invoke-virtual {v0, v1, p1, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic t(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->lambda$deleteHibyLinkDevice$17()V

    return-void
.end method

.method private unpairDevice(Landroid/bluetooth/BluetoothDevice;)V
    .locals 4

    .line 1
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "removeBond"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    new-array v3, v2, [Ljava/lang/Class;

    .line 9
    .line 10
    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-array v1, v2, [Ljava/lang/Object;

    .line 15
    .line 16
    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception p1

    .line 21
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v2, "unpairDevice: "

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    :goto_0
    return-void
.end method


# virtual methods
.method public addConnectDeviceCallBack(Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->connnectCallback:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addPairedDeviceCallBack(Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedtCallback:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addUnPairedDeviceCallBack(Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedCallback:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public checkIsConnected()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->checkIsConnect()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public checkIsDisconnect()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->checkIsDisconnect()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public checkIsScanning()Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getScanUtil()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->checkIsScanning()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public checkLastDevice()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->checkIsDisconnect()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->loadHibyLinkOpenState(Landroid/content/Context;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->loadLastHibyLinkDevice(Landroid/content/Context;)Lcom/hiby/music/smartlink/source/Address;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-direct {p0, v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->checkConnect(Lcom/hiby/music/smartlink/source/Address;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public clearAllCallBack()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->connnectCallback:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedtCallback:Ljava/util/List;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedCallback:Ljava/util/List;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 20
    .line 21
    .line 22
    :cond_2
    return-void
.end method

.method public deleteHibyLinkDevice(I)V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x60

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 20
    .line 21
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const v3, 0x7f130260

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 36
    .line 37
    new-instance v2, Lcom/auraudio/music/tools/r0;

    .line 38
    .line 39
    invoke-direct {v2, p0, v0, p1}, Lcom/auraudio/music/tools/r0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;LP6/A;I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 46
    .line 47
    new-instance v1, Lcom/auraudio/music/tools/s0;

    .line 48
    .line 49
    invoke-direct {v1, v0}, Lcom/auraudio/music/tools/s0;-><init>(LP6/A;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, LP6/A;->show()V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public disconnect()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->checkIsConnect()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->disconnect()Z

    .line 12
    .line 13
    .line 14
    new-instance v0, Landroid/content/Intent;

    .line 15
    .line 16
    sget-object v1, LP6/F1;->L:Ljava/lang/String;

    .line 17
    .line 18
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 22
    .line 23
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public getConnectDevice()Lcom/hiby/music/smartlink/source/Address;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getAddress()Lcom/hiby/music/smartlink/source/Address;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getHasPairedList()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/Address;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->loadHibyLinkDevice(Landroid/content/Context;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getConnectDevice()Lcom/hiby/music/smartlink/source/Address;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Lcom/hiby/music/smartlink/source/Address;

    .line 30
    .line 31
    invoke-virtual {v3, v1}, Lcom/hiby/music/smartlink/source/Address;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    invoke-interface {v0, v3}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    :cond_1
    return-object v0
.end method

.method public getScanUtil(Landroid/app/Activity;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;
    .locals 1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mScanUtil:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->isValid()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_1

    .line 6
    invoke-static {}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->getInstance()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->setActivity(Landroid/app/Activity;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mScanUtil:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->initScanUtil()V

    .line 8
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mScanUtil:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    return-object p1
.end method

.method public getUnPairedList()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/Address;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->loadHibyLinkDevice(Landroid/content/Context;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedList:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_2

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Lcom/hiby/music/smartlink/source/Address;

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Lcom/hiby/music/smartlink/source/Address;

    .line 42
    .line 43
    invoke-virtual {v4, v2}, Lcom/hiby/music/smartlink/source/Address;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_1

    .line 48
    .line 49
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedList:Ljava/util/List;

    .line 54
    .line 55
    return-object v0
.end method

.method public invalidDatas()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mActivity:Landroid/app/Activity;

    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getScanUtil()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getScanUtil()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->invalidDatas()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->onSmartLinkSimpleListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->removeOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public isClientConnect()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->checkIsConnect()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isValid()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 15
    :goto_1
    return v0
.end method

.method public onConnectDevice(II)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getScanUtil()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->checkIsScanning()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getScanUtil()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->stopScan()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->checkIsDisconnecting()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    const/4 v0, 0x1

    .line 28
    if-nez p1, :cond_2

    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedList:Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_4

    .line 37
    .line 38
    if-ltz p2, :cond_4

    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedList:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    sub-int/2addr p1, v0

    .line 47
    if-gt p2, p1, :cond_4

    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedList:Ljava/util/List;

    .line 50
    .line 51
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Lcom/hiby/music/smartlink/source/Address;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    if-ne p1, v0, :cond_3

    .line 59
    .line 60
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedList:Ljava/util/List;

    .line 61
    .line 62
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_4

    .line 67
    .line 68
    if-ltz p2, :cond_4

    .line 69
    .line 70
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedList:Ljava/util/List;

    .line 71
    .line 72
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    sub-int/2addr p1, v0

    .line 77
    if-gt p2, p1, :cond_4

    .line 78
    .line 79
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedList:Ljava/util/List;

    .line 80
    .line 81
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Lcom/hiby/music/smartlink/source/Address;

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->connectList:Ljava/util/List;

    .line 89
    .line 90
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_4

    .line 95
    .line 96
    if-ltz p2, :cond_4

    .line 97
    .line 98
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->connectList:Ljava/util/List;

    .line 99
    .line 100
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    sub-int/2addr p1, v0

    .line 105
    if-gt p2, p1, :cond_4

    .line 106
    .line 107
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->connectList:Ljava/util/List;

    .line 108
    .line 109
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    check-cast p1, Lcom/hiby/music/smartlink/source/Address;

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_4
    const/4 p1, 0x0

    .line 117
    :goto_0
    if-nez p1, :cond_5

    .line 118
    .line 119
    return-void

    .line 120
    :cond_5
    iget-object p2, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 121
    .line 122
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->checkIsConnect()Z

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    if-eqz p2, :cond_6

    .line 127
    .line 128
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->onChangeDevice(Lcom/hiby/music/smartlink/source/Address;)V

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_6
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->checkConnect(Lcom/hiby/music/smartlink/source/Address;)V

    .line 133
    .line 134
    .line 135
    :goto_1
    return-void
.end method

.method public onDisConnectDevice()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->checkIsDisconnecting()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    new-instance v0, LP6/A;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 23
    .line 24
    const v2, 0x7f140154

    .line 25
    .line 26
    .line 27
    const/16 v3, 0x60

    .line 28
    .line 29
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 30
    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 34
    .line 35
    .line 36
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 37
    .line 38
    iget-object v2, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mContext:Landroid/content/Context;

    .line 39
    .line 40
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const v3, 0x7f130303

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 52
    .line 53
    .line 54
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 55
    .line 56
    new-instance v2, Lcom/auraudio/music/tools/u0;

    .line 57
    .line 58
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/tools/u0;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;LP6/A;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 62
    .line 63
    .line 64
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 65
    .line 66
    new-instance v2, Lcom/auraudio/music/tools/v0;

    .line 67
    .line 68
    invoke-direct {v2, v0}, Lcom/auraudio/music/tools/v0;-><init>(LP6/A;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, LP6/A;->show()V

    .line 75
    .line 76
    .line 77
    :cond_1
    return-void
.end method

.method public removeConnectDeviceCallBack(Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->connnectCallback:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removePairedDeviceCallBack(Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedtCallback:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeUnPairedDeviceCallBack(Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedCallback:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public resumeConnectState()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->resumeConnectState()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setOnScanCallBack(Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->mScanCallBack:Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;

    .line 2
    .line 3
    return-void
.end method

.method public startScanDevice()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getConnectDevice()Lcom/hiby/music/smartlink/source/Address;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->connectList:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 8
    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->connectList:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->connectList:Ljava/util/List;

    .line 18
    .line 19
    invoke-direct {p0, v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->notifyConnectDevice(Ljava/util/List;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedList:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getHasPairedList()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->hasPairedList:Ljava/util/List;

    .line 32
    .line 33
    invoke-direct {p0, v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->notifyPairedDevice(Ljava/util/List;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedList:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->unPairedList:Ljava/util/List;

    .line 42
    .line 43
    invoke-direct {p0, v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->notifyUnPairedDevice(Ljava/util/List;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getScanUtil()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-nez v0, :cond_1

    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    new-instance v1, Lcom/auraudio/music/tools/HiByLinkDeviceTool$3;

    .line 54
    .line 55
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool$3;-><init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->startScanAll(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public stopScanDevice()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getScanUtil()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getScanUtil()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->stopScan()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
