.class public Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SearchBtThread"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$BluetoothReceiver;
    }
.end annotation


# instance fields
.field private callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

.field private context:Landroid/content/Context;

.field private isCancel:Z

.field private mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

.field private mBluetoothReceiver:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$BluetoothReceiver;

.field private mIsScanning:Z

.field final synthetic this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;Landroid/content/Context;Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->isCancel:Z

    .line 8
    .line 9
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->mIsScanning:Z

    .line 10
    .line 11
    iput-object p2, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->context:Landroid/content/Context;

    .line 12
    .line 13
    iput-object p3, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 14
    .line 15
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    iput-object p2, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 20
    .line 21
    new-instance p2, Landroid/content/IntentFilter;

    .line 22
    .line 23
    const-string p3, "android.bluetooth.device.action.FOUND"

    .line 24
    .line 25
    invoke-direct {p2, p3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string p3, "android.bluetooth.device.action.BOND_STATE_CHANGED"

    .line 29
    .line 30
    invoke-virtual {p2, p3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string p3, "android.bluetooth.adapter.action.SCAN_MODE_CHANGED"

    .line 34
    .line 35
    invoke-virtual {p2, p3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string p3, "android.bluetooth.adapter.action.STATE_CHANGED"

    .line 39
    .line 40
    invoke-virtual {p2, p3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    new-instance p3, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$BluetoothReceiver;

    .line 44
    .line 45
    const/4 v0, 0x0

    .line 46
    invoke-direct {p3, p0, v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$BluetoothReceiver;-><init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$1;)V

    .line 47
    .line 48
    .line 49
    iput-object p3, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->mBluetoothReceiver:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$BluetoothReceiver;

    .line 50
    .line 51
    invoke-direct {p0, p3, p2}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 52
    .line 53
    .line 54
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->mIsScanning:Z

    .line 55
    .line 56
    return-void
.end method

.method public static synthetic access$500(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->scanBtDevice(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;Landroid/bluetooth/BluetoothDevice;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->checkBtAddress(Landroid/bluetooth/BluetoothDevice;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private checkBtAddress(Landroid/bluetooth/BluetoothDevice;Z)V
    .locals 3

    .line 1
    new-instance v0, Lcom/hiby/music/smartlink/source/Address;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hiby/music/smartlink/source/Address;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getType()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    :goto_0
    invoke-virtual {v0, v2}, Lcom/hiby/music/smartlink/source/Address;->setType(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const-string v2, "Unknown"

    .line 31
    .line 32
    :goto_1
    invoke-virtual {v0, v2}, Lcom/hiby/music/smartlink/source/Address;->setName(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const-string v2, ""

    .line 47
    .line 48
    :goto_2
    invoke-virtual {v0, v2}, Lcom/hiby/music/smartlink/source/Address;->setAddress(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, p2}, Lcom/hiby/music/smartlink/source/Address;->setmIsBoundListDevice(Z)V

    .line 52
    .line 53
    .line 54
    if-eqz v1, :cond_3

    .line 55
    .line 56
    invoke-virtual {v0, p1}, Lcom/hiby/music/smartlink/source/Address;->setBluetoothDevice(Landroid/bluetooth/BluetoothDevice;)V

    .line 57
    .line 58
    .line 59
    :cond_3
    iget-boolean p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->isCancel:Z

    .line 60
    .line 61
    if-nez p1, :cond_4

    .line 62
    .line 63
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 64
    .line 65
    if-eqz p1, :cond_5

    .line 66
    .line 67
    invoke-interface {p1, v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onDiscover(Lcom/hiby/music/smartlink/source/Address;)V

    .line 68
    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_4
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 72
    .line 73
    if-eqz p1, :cond_5

    .line 74
    .line 75
    invoke-interface {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onCancel()V

    .line 76
    .line 77
    .line 78
    :cond_5
    :goto_3
    return-void
.end method

.method private registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->context:Landroid/content/Context;

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    invoke-static {v0, p1, p2, v1}, Lcom/android/billingclient/api/F1;->a(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->context:Landroid/content/Context;

    .line 15
    .line 16
    invoke-virtual {v0, p1, p2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method

.method private scanBtDevice(Z)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->mIsScanning:Z

    .line 5
    .line 6
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->getBondedDevices()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p1}, Ljava/util/Set;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-lez v1, :cond_0

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Landroid/bluetooth/BluetoothDevice;

    .line 33
    .line 34
    invoke-direct {p0, v1, v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->checkBtAddress(Landroid/bluetooth/BluetoothDevice;Z)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->startDiscovery()Z

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->cancelDiscovery()Z

    .line 47
    .line 48
    .line 49
    const/4 p1, 0x0

    .line 50
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->mIsScanning:Z

    .line 51
    .line 52
    iget-boolean p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->isCancel:Z

    .line 53
    .line 54
    if-nez p1, :cond_2

    .line 55
    .line 56
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 57
    .line 58
    if-eqz p1, :cond_2

    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->cancelThread()V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 64
    .line 65
    invoke-interface {p1, v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onFinish(I)V

    .line 66
    .line 67
    .line 68
    :cond_2
    :goto_1
    return-void
.end method


# virtual methods
.method public cancelThread()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->isCancel:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->mBluetoothReceiver:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$BluetoothReceiver;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->context:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->mBluetoothReceiver:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$BluetoothReceiver;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    :catch_0
    :cond_0
    return-void
.end method

.method public isScanning()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->mIsScanning:Z

    .line 2
    .line 3
    return v0
.end method

.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->access$100(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isBluetoothExist(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-interface {v0, v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onFail(I)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void

    .line 22
    :cond_1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->access$400(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->access$400(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-interface {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;->onRequestBtPermissionBefore()V

    .line 37
    .line 38
    .line 39
    :cond_2
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 40
    .line 41
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->access$600(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Lp9/b;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v1, "android.permission.ACCESS_FINE_LOCATION"

    .line 46
    .line 47
    const-string v2, "android.permission.BLUETOOTH_ADMIN"

    .line 48
    .line 49
    const-string v3, "android.permission.BLUETOOTH"

    .line 50
    .line 51
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Lp9/b;->n([Ljava/lang/String;)Lja/B;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    new-instance v1, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$1;

    .line 60
    .line 61
    invoke-direct {v1, p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$1;-><init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public startDiscovery()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->scanBtDevice(Z)V

    .line 3
    .line 4
    .line 5
    new-instance v0, Ljava/util/Timer;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$2;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$2;-><init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;)V

    .line 13
    .line 14
    .line 15
    const-wide/16 v2, 0x2ee0

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2, v3}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
