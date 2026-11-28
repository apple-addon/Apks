.class public Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/z;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$WifiChangeBroadcastReceiver;,
        Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$BluetoothBroadcastReceiver;
    }
.end annotation


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private hotspotsServer:Lcom/hiby/music/smartlink/server/HotspotsServer;

.field mActivity:Landroid/app/Activity;

.field private mBluetoothReceiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$BluetoothBroadcastReceiver;

.field mView:Lt5/z$a;

.field private receiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$WifiChangeBroadcastReceiver;

.field tool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->lambda$clickHiByLink$0()V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->clickHiByLink(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->updateWifiChange(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private clickHiByLink(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mView:Lt5/z$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/z$a;->B0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->tool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->loadLastIsClient(Landroid/content/Context;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHandler;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance v0, Lcom/auraudio/music/Presenter/F1;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/F1;-><init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;)V

    .line 30
    .line 31
    .line 32
    const-wide/16 v1, 0x1f4

    .line 33
    .line 34
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 35
    .line 36
    .line 37
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->updateDatas()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method private getNullList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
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
    return-object v0
.end method

.method private initBluetoothReceiver()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiBylinkServer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mBluetoothReceiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$BluetoothBroadcastReceiver;

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$BluetoothBroadcastReceiver;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$BluetoothBroadcastReceiver;-><init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mBluetoothReceiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$BluetoothBroadcastReceiver;

    .line 18
    .line 19
    :cond_1
    new-instance v0, Landroid/content/IntentFilter;

    .line 20
    .line 21
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v1, "android.bluetooth.adapter.action.STATE_CHANGED"

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    iget-object v2, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mBluetoothReceiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$BluetoothBroadcastReceiver;

    .line 34
    .line 35
    invoke-static {v1, v2, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method private initDeviceTool()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getInstance(Landroid/app/Activity;)Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->tool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 8
    .line 9
    new-instance v1, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$2;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$2;-><init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->addConnectDeviceCallBack(Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->tool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 18
    .line 19
    new-instance v1, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$3;

    .line 20
    .line 21
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$3;-><init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->addPairedDeviceCallBack(Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->tool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 28
    .line 29
    new-instance v1, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$4;

    .line 30
    .line 31
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$4;-><init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->addUnPairedDeviceCallBack(Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->tool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 38
    .line 39
    new-instance v1, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$5;

    .line 40
    .line 41
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$5;-><init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->setOnScanCallBack(Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method private initWifiChange()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->receiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$WifiChangeBroadcastReceiver;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$WifiChangeBroadcastReceiver;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$WifiChangeBroadcastReceiver;-><init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->receiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$WifiChangeBroadcastReceiver;

    .line 11
    .line 12
    :cond_0
    new-instance v0, Landroid/content/IntentFilter;

    .line 13
    .line 14
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v1, "android.net.wifi.WIFI_AP_STATE_CHANGED"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->receiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$WifiChangeBroadcastReceiver;

    .line 27
    .line 28
    invoke-static {v1, v2, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method private isAndroidAp(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lr5/A;->d(Landroid/content/Context;)Lr5/A;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lr5/A;->f()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    const-string v0, "192.168.43"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const-string v0, "192.168.43.1"

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    :cond_0
    const-string v0, "172.20.10"

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 p1, 0x0

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 41
    :goto_1
    return p1
.end method

.method private synthetic lambda$clickHiByLink$0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->tool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->checkLastDevice()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private registerEventbus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private unregisterEventbus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private updateDatas()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mView:Lt5/z$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/z$a;->B0()Z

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->loadHibyLinkOpenState(Landroid/content/Context;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->tool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->startScanDevice()V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->tool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->stopScanDevice()V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->getNullList()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget-object v2, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mView:Lt5/z$a;

    .line 34
    .line 35
    invoke-interface {v2, v1}, Lt5/z$a;->g0(Ljava/util/List;)V

    .line 36
    .line 37
    .line 38
    iget-object v2, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mView:Lt5/z$a;

    .line 39
    .line 40
    invoke-interface {v2, v1}, Lt5/z$a;->Z0(Ljava/util/List;)V

    .line 41
    .line 42
    .line 43
    iget-object v2, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mView:Lt5/z$a;

    .line 44
    .line 45
    invoke-interface {v2, v1}, Lt5/z$a;->K0(Ljava/util/List;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mView:Lt5/z$a;

    .line 49
    .line 50
    if-nez v0, :cond_3

    .line 51
    .line 52
    invoke-interface {v1}, Lt5/z$a;->r0()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    const/4 v0, 0x0

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    :goto_1
    const/4 v0, 0x1

    .line 62
    :goto_2
    invoke-interface {v1, v0}, Lt5/z$a;->C0(Z)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method private updateWifiChange(Landroid/content/Context;)V
    .locals 4

    .line 1
    invoke-static {p1}, Lr5/e;->i(Landroid/content/Context;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "HL_SERVER_START"

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {v1, v2, p1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->isAndroidAp(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->hotspotsServer:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 27
    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    new-instance p1, Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 31
    .line 32
    invoke-direct {p1}, Lcom/hiby/music/smartlink/server/HotspotsServer;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->hotspotsServer:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 36
    .line 37
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->hotspotsServer:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Thread;->isAlive()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-nez p1, :cond_1

    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->hotspotsServer:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 48
    .line 49
    .line 50
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mView:Lt5/z$a;

    .line 51
    .line 52
    invoke-interface {p1}, Lt5/z$a;->y0()V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->hotspotsServer:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 57
    .line 58
    if-eqz p1, :cond_3

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/HotspotsServer;->stopServer()V

    .line 61
    .line 62
    .line 63
    const/4 p1, 0x0

    .line 64
    iput-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->hotspotsServer:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 65
    .line 66
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mView:Lt5/z$a;

    .line 67
    .line 68
    invoke-interface {p1}, Lt5/z$a;->y0()V

    .line 69
    .line 70
    .line 71
    :goto_0
    return-void
.end method


# virtual methods
.method public onClickAlreadyFindItemView(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->tool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->onConnectDevice(II)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onClickConnectedItemView(I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->tool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->onDisConnectDevice()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickHiByLinkSwitch(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->saveHibyLinkOpenState(Landroid/content/Context;Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 7
    .line 8
    const v1, 0x7f1304fe

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 16
    .line 17
    const v3, 0x7f130508

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    new-instance v3, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$1;

    .line 25
    .line 26
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$1;-><init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;Z)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->acquireAndroidSBlueToothPermissions(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onClickOnecPairedItemView(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->tool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->onConnectDevice(II)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onClickSearchDeviceButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->tool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->startScanDevice()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onDeleteOnecPairedItemView(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->tool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->deleteHibyLinkDevice(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onDestory()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->tool:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->clearAllCallBack()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->receiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$WifiChangeBroadcastReceiver;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mBluetoothReceiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$BluetoothBroadcastReceiver;

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 24
    .line 25
    .line 26
    :cond_2
    invoke-static {}, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->getInstance()Lcom/auraudio/music/helpers/HLSTransferFileHelper;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->setmActivity(Landroid/app/Activity;)Lcom/auraudio/music/helpers/HLSTransferFileHelper;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->unregisterSmartLinkEventListener()V

    .line 37
    .line 38
    .line 39
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->unregisterEventbus()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public onEvent(Lw6/a;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mView:Lt5/z$a;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/z$a;->S0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onHiddenChange(Z)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "HiByLink_Settings"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->checkIsCurrentPosition(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setHibyLinkFragmentPosition()V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->updateDatas()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception p1

    .line 27
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    :goto_0
    return-void
.end method

.method public setView(Lt5/z$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mView:Lt5/z$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->initDeviceTool()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->updateDatas()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->initWifiChange()V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->initBluetoothReceiver()V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->getInstance()Lcom/auraudio/music/helpers/HLSTransferFileHelper;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object p2, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->setmActivity(Landroid/app/Activity;)Lcom/auraudio/music/helpers/HLSTransferFileHelper;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Lcom/auraudio/music/helpers/HLSTransferFileHelper;->registerSmartLinkEventListener()V

    .line 28
    .line 29
    .line 30
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->registerEventbus()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public startHibyLinkServer(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lr5/e;->i(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->isAndroidAp(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->hotspotsServer:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 18
    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    new-instance p1, Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 22
    .line 23
    invoke-direct {p1}, Lcom/hiby/music/smartlink/server/HotspotsServer;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->hotspotsServer:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 27
    .line 28
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->hotspotsServer:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Thread;->isAlive()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_2

    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->hotspotsServer:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->hotspotsServer:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/HotspotsServer;->stopServer()V

    .line 47
    .line 48
    .line 49
    const/4 p1, 0x0

    .line 50
    iput-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->hotspotsServer:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 51
    .line 52
    :cond_2
    :goto_0
    return-void
.end method
