.class public Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SearchBleThread"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread$BleScanCallBack;
    }
.end annotation


# instance fields
.field private callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

.field private context:Landroid/content/Context;

.field private isCancel:Z

.field private mBleScanCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread$BleScanCallBack;

.field private mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

.field mIsScanning:Z

.field mList_BleDevices:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;Landroid/content/Context;Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->isCancel:Z

    .line 8
    .line 9
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->mIsScanning:Z

    .line 10
    .line 11
    new-instance p1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->mList_BleDevices:Ljava/util/List;

    .line 17
    .line 18
    iput-object p2, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->context:Landroid/content/Context;

    .line 19
    .line 20
    iput-object p3, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 21
    .line 22
    new-instance p1, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread$BleScanCallBack;

    .line 23
    .line 24
    const/4 p2, 0x0

    .line 25
    invoke-direct {p1, p0, p2}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread$BleScanCallBack;-><init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$1;)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->mBleScanCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread$BleScanCallBack;

    .line 29
    .line 30
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 35
    .line 36
    return-void
.end method

.method public static synthetic access$1000(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1100(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1200(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->scanBleDevice(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1300(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;Landroid/bluetooth/BluetoothDevice;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->checkBleAddress(Landroid/bluetooth/BluetoothDevice;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private checkBleAddress(Landroid/bluetooth/BluetoothDevice;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/hiby/music/smartlink/source/Address;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hiby/music/smartlink/source/Address;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x8

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/source/Address;->setType(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const-string v1, "Unknown"

    .line 23
    .line 24
    :goto_0
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/source/Address;->setName(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const-string v1, ""

    .line 39
    .line 40
    :goto_1
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/source/Address;->setAddress(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, p1}, Lcom/hiby/music/smartlink/source/Address;->setBluetoothDevice(Landroid/bluetooth/BluetoothDevice;)V

    .line 44
    .line 45
    .line 46
    new-instance p1, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v1, "type: "

    .line 52
    .line 53
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/Address;->getType()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", address: "

    .line 64
    .line 65
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/Address;->getAddress()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v1, ", Name : "

    .line 76
    .line 77
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/Address;->getName()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    const-string v0, "ServerDiscoverUtil"

    .line 92
    .line 93
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 94
    .line 95
    .line 96
    iget-boolean p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->isCancel:Z

    .line 97
    .line 98
    if-nez p1, :cond_2

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_2
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 102
    .line 103
    if-eqz p1, :cond_3

    .line 104
    .line 105
    invoke-interface {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onCancel()V

    .line 106
    .line 107
    .line 108
    :cond_3
    :goto_2
    return-void
.end method

.method private scanBleDevice(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->mIsScanning:Z

    .line 5
    .line 6
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->mList_BleDevices:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->mBleScanCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread$BleScanCallBack;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/bluetooth/BluetoothAdapter;->startLeScan(Landroid/bluetooth/BluetoothAdapter$LeScanCallback;)Z

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->mIsScanning:Z

    .line 21
    .line 22
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->mBleScanCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread$BleScanCallBack;

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/bluetooth/BluetoothAdapter;->stopLeScan(Landroid/bluetooth/BluetoothAdapter$LeScanCallback;)V

    .line 27
    .line 28
    .line 29
    iget-boolean p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->isCancel:Z

    .line 30
    .line 31
    if-nez p1, :cond_1

    .line 32
    .line 33
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 34
    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->cancelThread()V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 41
    .line 42
    const/16 v0, 0x8

    .line 43
    .line 44
    invoke-interface {p1, v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onFinish(I)V

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public cancelThread()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->isCancel:Z

    .line 3
    .line 4
    return-void
.end method

.method public isScanning()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->mIsScanning:Z

    .line 2
    .line 3
    return v0
.end method

.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->context:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isBleEnable(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x8

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onFail(I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void

    .line 19
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 20
    .line 21
    const/16 v2, 0x17

    .line 22
    .line 23
    if-lt v0, v2, :cond_3

    .line 24
    .line 25
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->access$400(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 34
    .line 35
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->access$400(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;->onRequestBtPermissionBefore()V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 43
    .line 44
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->access$600(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Lp9/b;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v1, "android.permission.BLUETOOTH"

    .line 49
    .line 50
    const-string v2, "android.permission.BLUETOOTH_ADMIN"

    .line 51
    .line 52
    const-string v3, "android.permission.ACCESS_FINE_LOCATION"

    .line 53
    .line 54
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v0, v1}, Lp9/b;->n([Ljava/lang/String;)Lja/B;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    new-instance v1, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread$1;

    .line 63
    .line 64
    invoke-direct {v1, p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread$1;-><init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_3
    invoke-static {}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isBluetoothEnable()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-nez v0, :cond_5

    .line 76
    .line 77
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->callback:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 78
    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    invoke-interface {v0, v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onFail(I)V

    .line 82
    .line 83
    .line 84
    :cond_4
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->context:Landroid/content/Context;

    .line 85
    .line 86
    const/4 v1, 0x1

    .line 87
    invoke-static {v0, v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->turnOnBle(Landroid/content/Context;I)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_5
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->startDiscovery()V

    .line 92
    .line 93
    .line 94
    :goto_0
    return-void
.end method

.method public startDiscovery()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->scanBleDevice(Z)V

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
    new-instance v1, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread$2;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread$2;-><init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;)V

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
