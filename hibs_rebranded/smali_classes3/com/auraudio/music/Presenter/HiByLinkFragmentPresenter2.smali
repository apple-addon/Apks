.class public Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/z;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$WifiChangeBroadcastReceiver;,
        Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$BluetoothBroadcastReceiver;
    }
.end annotation


# instance fields
.field mActivity:Landroid/app/Activity;

.field private mBluetoothReceiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$BluetoothBroadcastReceiver;

.field mView:Lt5/z$a;

.field private receiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$WifiChangeBroadcastReceiver;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->lambda$initDeviceTool$1(Ljava/util/List;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->clickHiByLink(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->updateWifiChange(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->lambda$initDeviceTool$3(Ljava/util/List;)V

    return-void
.end method

.method public static synthetic c()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->lambda$clickHiByLink$0()V

    return-void
.end method

.method private clickHiByLink(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mView:Lt5/z$a;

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
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mActivity:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->loadLastIsClient(Landroid/content/Context;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHandler;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    new-instance v0, Lcom/auraudio/music/Presenter/K1;

    .line 24
    .line 25
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/K1;-><init>()V

    .line 26
    .line 27
    .line 28
    const-wide/16 v1, 0x1f4

    .line 29
    .line 30
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 31
    .line 32
    .line 33
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->updateDatas()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->lambda$initDeviceTool$2(Ljava/util/List;)V

    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->lambda$initDeviceTool$4(Z)V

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mBluetoothReceiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$BluetoothBroadcastReceiver;

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$BluetoothBroadcastReceiver;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$BluetoothBroadcastReceiver;-><init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mBluetoothReceiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$BluetoothBroadcastReceiver;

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mActivity:Landroid/app/Activity;

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    iget-object v2, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mBluetoothReceiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$BluetoothBroadcastReceiver;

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
    .locals 6

    .line 1
    invoke-static {}, Lp5/a;->e()Lp5/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    new-instance v2, Lcom/auraudio/music/Presenter/G1;

    .line 8
    .line 9
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/G1;-><init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;)V

    .line 10
    .line 11
    .line 12
    new-instance v3, Lcom/auraudio/music/Presenter/H1;

    .line 13
    .line 14
    invoke-direct {v3, p0}, Lcom/auraudio/music/Presenter/H1;-><init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;)V

    .line 15
    .line 16
    .line 17
    new-instance v4, Lcom/auraudio/music/Presenter/I1;

    .line 18
    .line 19
    invoke-direct {v4, p0}, Lcom/auraudio/music/Presenter/I1;-><init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;)V

    .line 20
    .line 21
    .line 22
    new-instance v5, Lcom/auraudio/music/Presenter/J1;

    .line 23
    .line 24
    invoke-direct {v5, p0}, Lcom/auraudio/music/Presenter/J1;-><init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual/range {v0 .. v5}, Lp5/a;->i(Landroid/app/Activity;Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private initWifiChange()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->receiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$WifiChangeBroadcastReceiver;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$WifiChangeBroadcastReceiver;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$WifiChangeBroadcastReceiver;-><init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->receiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$WifiChangeBroadcastReceiver;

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->receiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$WifiChangeBroadcastReceiver;

    .line 27
    .line 28
    invoke-static {v1, v2, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method private static synthetic lambda$clickHiByLink$0()V
    .locals 1

    .line 1
    invoke-static {}, Lp5/a;->e()Lp5/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lp5/a;->a()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private synthetic lambda$initDeviceTool$1(Ljava/util/List;)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->convertToHiByLinkDevice(ILjava/util/List;)Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mView:Lt5/z$a;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lt5/z$a;->g0(Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private synthetic lambda$initDeviceTool$2(Ljava/util/List;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->convertToHiByLinkDevice(ILjava/util/List;)Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mView:Lt5/z$a;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lt5/z$a;->Z0(Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private synthetic lambda$initDeviceTool$3(Ljava/util/List;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->convertToHiByLinkDevice(ILjava/util/List;)Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mView:Lt5/z$a;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lt5/z$a;->K0(Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private synthetic lambda$initDeviceTool$4(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mView:Lt5/z$a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/z$a;->i1(Z)V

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
    move-result v1

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-static {}, Lp5/a;->e()Lp5/a;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {v0, p1, v1}, Lp5/a;->p(Landroid/content/Context;Z)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mView:Lt5/z$a;

    .line 29
    .line 30
    invoke-interface {p1}, Lt5/z$a;->y0()V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-static {}, Lp5/a;->e()Lp5/a;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0, p1, v3}, Lp5/a;->p(Landroid/content/Context;Z)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mView:Lt5/z$a;

    .line 42
    .line 43
    invoke-interface {p1}, Lt5/z$a;->y0()V

    .line 44
    .line 45
    .line 46
    :goto_0
    return-void
.end method


# virtual methods
.method public onClickAlreadyFindItemView(I)V
    .locals 2

    .line 1
    invoke-static {}, Lp5/a;->e()Lp5/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1, p1}, Lp5/a;->n(II)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onClickConnectedItemView(I)V
    .locals 0

    .line 1
    invoke-static {}, Lp5/a;->e()Lp5/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lp5/a;->o()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onClickHiByLinkSwitch(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->saveHibyLinkOpenState(Landroid/content/Context;Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mActivity:Landroid/app/Activity;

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
    iget-object v2, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mActivity:Landroid/app/Activity;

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
    new-instance v3, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$1;

    .line 25
    .line 26
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$1;-><init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;Z)V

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
    invoke-static {}, Lp5/a;->e()Lp5/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1, p1}, Lp5/a;->n(II)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onClickSearchDeviceButton()V
    .locals 1

    .line 1
    invoke-static {}, Lp5/a;->e()Lp5/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lp5/a;->q()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onDeleteOnecPairedItemView(I)V
    .locals 1

    .line 1
    invoke-static {}, Lp5/a;->e()Lp5/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lp5/a;->c(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onDestory()V
    .locals 2

    .line 1
    invoke-static {}, Lp5/a;->e()Lp5/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lp5/a;->b()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->receiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$WifiChangeBroadcastReceiver;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mActivity:Landroid/app/Activity;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mBluetoothReceiver:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2$BluetoothBroadcastReceiver;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mActivity:Landroid/app/Activity;

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->unregisterEventbus()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public onEvent(Lw6/a;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mView:Lt5/z$a;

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
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->updateDatas()V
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mView:Lt5/z$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->initDeviceTool()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->initWifiChange()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->initBluetoothReceiver()V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->registerEventbus()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public startHibyLinkServer(Z)V
    .locals 2

    .line 1
    invoke-static {}, Lp5/a;->e()Lp5/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1}, Lp5/a;->p(Landroid/content/Context;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public updateDatas()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mView:Lt5/z$a;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mActivity:Landroid/app/Activity;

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
    invoke-static {}, Lp5/a;->e()Lp5/a;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Lp5/a;->q()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-static {}, Lp5/a;->e()Lp5/a;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Lp5/a;->r()V

    .line 31
    .line 32
    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->getNullList()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget-object v2, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mView:Lt5/z$a;

    .line 38
    .line 39
    invoke-interface {v2, v1}, Lt5/z$a;->g0(Ljava/util/List;)V

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mView:Lt5/z$a;

    .line 43
    .line 44
    invoke-interface {v2, v1}, Lt5/z$a;->Z0(Ljava/util/List;)V

    .line 45
    .line 46
    .line 47
    iget-object v2, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mView:Lt5/z$a;

    .line 48
    .line 49
    invoke-interface {v2, v1}, Lt5/z$a;->K0(Ljava/util/List;)V

    .line 50
    .line 51
    .line 52
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->mView:Lt5/z$a;

    .line 53
    .line 54
    if-nez v0, :cond_3

    .line 55
    .line 56
    invoke-interface {v1}, Lt5/z$a;->r0()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    const/4 v0, 0x0

    .line 64
    goto :goto_2

    .line 65
    :cond_3
    :goto_1
    const/4 v0, 0x1

    .line 66
    :goto_2
    invoke-interface {v1, v0}, Lt5/z$a;->C0(Z)V

    .line 67
    .line 68
    .line 69
    return-void
.end method
