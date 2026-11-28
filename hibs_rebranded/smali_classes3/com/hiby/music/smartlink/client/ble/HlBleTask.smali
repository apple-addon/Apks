.class public Lcom/hiby/music/smartlink/client/ble/HlBleTask;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/smartlink/client/ble/HlBleTask$TimeoutTask;,
        Lcom/hiby/music/smartlink/client/ble/HlBleTask$BleTask;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "HlBleTask"


# instance fields
.field private volatile isWrited:Z

.field private mBluetoothDevice:Landroid/bluetooth/BluetoothDevice;

.field private mBluetoothGatt:Landroid/bluetooth/BluetoothGatt;

.field private mConnectHandle:I

.field private volatile mConnected:Z

.field private mContext:Landroid/content/Context;

.field private final mGattCallback:Landroid/bluetooth/BluetoothGattCallback;

.field private mRingBuffer:Lcom/hiby/music/smartlink/tools/RingBuffer;

.field private mSemCanRead:Ljava/util/concurrent/Semaphore;

.field private mSemConnect:Ljava/util/concurrent/Semaphore;

.field private mSemWrited:Ljava/util/concurrent/Semaphore;

.field private mWriteCharacteristic:Landroid/bluetooth/BluetoothGattCharacteristic;

.field private mWriteHandle:I

.field private volatile mWriteLen:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Landroid/bluetooth/BluetoothDevice;)V
    .locals 1
    .annotation build Landroid/annotation/TargetApi;
        value = 0x12
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x0

    .line 5
    iput-object p2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mBluetoothDevice:Landroid/bluetooth/BluetoothDevice;

    .line 6
    .line 7
    iput-object p2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mBluetoothGatt:Landroid/bluetooth/BluetoothGatt;

    .line 8
    .line 9
    iput-object p2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mWriteCharacteristic:Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 10
    .line 11
    iput-object p2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mRingBuffer:Lcom/hiby/music/smartlink/tools/RingBuffer;

    .line 12
    .line 13
    const/4 p2, 0x0

    .line 14
    iput-boolean p2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mConnected:Z

    .line 15
    .line 16
    iput p2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mConnectHandle:I

    .line 17
    .line 18
    new-instance v0, Ljava/util/concurrent/Semaphore;

    .line 19
    .line 20
    invoke-direct {v0, p2}, Ljava/util/concurrent/Semaphore;-><init>(I)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mSemConnect:Ljava/util/concurrent/Semaphore;

    .line 24
    .line 25
    iput-boolean p2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->isWrited:Z

    .line 26
    .line 27
    iput p2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mWriteLen:I

    .line 28
    .line 29
    iput p2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mWriteHandle:I

    .line 30
    .line 31
    new-instance v0, Ljava/util/concurrent/Semaphore;

    .line 32
    .line 33
    invoke-direct {v0, p2}, Ljava/util/concurrent/Semaphore;-><init>(I)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mSemWrited:Ljava/util/concurrent/Semaphore;

    .line 37
    .line 38
    new-instance v0, Ljava/util/concurrent/Semaphore;

    .line 39
    .line 40
    invoke-direct {v0, p2}, Ljava/util/concurrent/Semaphore;-><init>(I)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mSemCanRead:Ljava/util/concurrent/Semaphore;

    .line 44
    .line 45
    new-instance p2, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;

    .line 46
    .line 47
    invoke-direct {p2, p0}, Lcom/hiby/music/smartlink/client/ble/HlBleTask$1;-><init>(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)V

    .line 48
    .line 49
    .line 50
    iput-object p2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mGattCallback:Landroid/bluetooth/BluetoothGattCallback;

    .line 51
    .line 52
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mContext:Landroid/content/Context;

    .line 53
    .line 54
    const-string p2, "bluetooth"

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Landroid/bluetooth/BluetoothManager;

    .line 61
    .line 62
    if-eqz p1, :cond_0

    .line 63
    .line 64
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothManager;->getAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-eqz p1, :cond_0

    .line 69
    .line 70
    invoke-virtual {p3}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-virtual {p1, p2}, Landroid/bluetooth/BluetoothAdapter;->getRemoteDevice(Ljava/lang/String;)Landroid/bluetooth/BluetoothDevice;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mBluetoothDevice:Landroid/bluetooth/BluetoothDevice;

    .line 79
    .line 80
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 81
    .line 82
    const-string p2, "HlBleTask -> create new device"

    .line 83
    .line 84
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_0
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 89
    .line 90
    const-string p2, "HlBleTask -> use exist device"

    .line 91
    .line 92
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iput-object p3, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mBluetoothDevice:Landroid/bluetooth/BluetoothDevice;

    .line 96
    .line 97
    :goto_0
    return-void
.end method

.method public static synthetic access$000(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mConnectHandle:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$100(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mConnected:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1000(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Lcom/hiby/music/smartlink/tools/RingBuffer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mRingBuffer:Lcom/hiby/music/smartlink/tools/RingBuffer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$102(Lcom/hiby/music/smartlink/client/ble/HlBleTask;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mConnected:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$200(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mWriteHandle:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$300(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->isWrited:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$302(Lcom/hiby/music/smartlink/client/ble/HlBleTask;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->isWrited:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$400(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Landroid/bluetooth/BluetoothGatt;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mBluetoothGatt:Landroid/bluetooth/BluetoothGatt;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Ljava/util/concurrent/Semaphore;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mSemConnect:Ljava/util/concurrent/Semaphore;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Ljava/util/concurrent/Semaphore;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mSemCanRead:Ljava/util/concurrent/Semaphore;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Ljava/util/concurrent/Semaphore;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mSemWrited:Ljava/util/concurrent/Semaphore;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->onServiceDiscovered()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$900(Lcom/hiby/music/smartlink/client/ble/HlBleTask;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->initConnected()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private acquireSemaphore(JLjava/util/concurrent/Semaphore;Lcom/hiby/music/smartlink/client/ble/HlBleTask$BleTask;I)V
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Ljava/util/Timer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/hiby/music/smartlink/client/ble/HlBleTask$TimeoutTask;

    .line 7
    .line 8
    invoke-direct {v1, p0, p3, p4, p5}, Lcom/hiby/music/smartlink/client/ble/HlBleTask$TimeoutTask;-><init>(Lcom/hiby/music/smartlink/client/ble/HlBleTask;Ljava/util/concurrent/Semaphore;Lcom/hiby/music/smartlink/client/ble/HlBleTask$BleTask;I)V

    .line 9
    .line 10
    .line 11
    const-wide/16 p4, 0x3e8

    .line 12
    .line 13
    mul-long p1, p1, p4

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1, p2}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/util/concurrent/Semaphore;->acquire()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception p1

    .line 23
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method private getSupportedGattServices()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/bluetooth/BluetoothGattService;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mBluetoothGatt:Landroid/bluetooth/BluetoothGatt;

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
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothGatt;->getServices()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method private initConnected()V
    .locals 1

    .line 1
    new-instance v0, Lcom/hiby/music/smartlink/tools/RingBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hiby/music/smartlink/tools/RingBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mRingBuffer:Lcom/hiby/music/smartlink/tools/RingBuffer;

    .line 7
    .line 8
    return-void
.end method

.method private onServiceDiscovered()Z
    .locals 8

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->getSupportedGattServices()Ljava/util/List;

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
    return v1

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x1

    .line 18
    if-eqz v2, :cond_3

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Landroid/bluetooth/BluetoothGattService;

    .line 25
    .line 26
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothGattService;->getUuid()Ljava/util/UUID;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    sget-object v5, Lcom/hiby/music/smartlink/client/ble/UuidList;->BLE_SERVICE:Ljava/util/UUID;

    .line 31
    .line 32
    invoke-virtual {v4, v5}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothGattService;->getCharacteristics()Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_1

    .line 51
    .line 52
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    check-cast v4, Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 57
    .line 58
    sget-object v5, Lcom/hiby/music/smartlink/client/ble/UuidList;->ATT_WRITE_CHARACTERISTIC:Ljava/util/UUID;

    .line 59
    .line 60
    invoke-virtual {v4}, Landroid/bluetooth/BluetoothGattCharacteristic;->getUuid()Ljava/util/UUID;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    invoke-virtual {v5, v6}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    const-string v6, "HlBleTask"

    .line 69
    .line 70
    if-eqz v5, :cond_2

    .line 71
    .line 72
    const-string v5, "get ATT_WRITE_CHARACTERISTIC"

    .line 73
    .line 74
    invoke-static {v6, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    iput-object v4, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mWriteCharacteristic:Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 78
    .line 79
    invoke-direct {p0, v4, v3}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->setCharacteristicNotification(Landroid/bluetooth/BluetoothGattCharacteristic;Z)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    new-instance v5, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    const-string v7, "unrecognize characteristic : "

    .line 89
    .line 90
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-static {v6, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_3
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mWriteCharacteristic:Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 109
    .line 110
    if-eqz v0, :cond_4

    .line 111
    .line 112
    return v3

    .line 113
    :cond_4
    return v1
.end method

.method private setCharacteristicNotification(Landroid/bluetooth/BluetoothGattCharacteristic;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mBluetoothGatt:Landroid/bluetooth/BluetoothGatt;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0, p1, p2}, Landroid/bluetooth/BluetoothGatt;->setCharacteristicNotification(Landroid/bluetooth/BluetoothGattCharacteristic;Z)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public close()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mBluetoothGatt:Landroid/bluetooth/BluetoothGatt;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const-string v0, "HlBleTask"

    .line 7
    .line 8
    const-string v2, "BluetoothAdapter not initialized"

    .line 9
    .line 10
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothGatt;->disconnect()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mBluetoothDevice:Landroid/bluetooth/BluetoothDevice;

    .line 18
    .line 19
    :goto_0
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mWriteCharacteristic:Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 20
    .line 21
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mRingBuffer:Lcom/hiby/music/smartlink/tools/RingBuffer;

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    return v0
.end method

.method public connect()Z
    .locals 9

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mBluetoothDevice:Landroid/bluetooth/BluetoothDevice;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "HlBleTask"

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    :try_start_1
    const-string v0, "Device not found.  Unable to connect."

    .line 9
    .line 10
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    return v1

    .line 14
    :catch_0
    move-exception v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mBluetoothGatt:Landroid/bluetooth/BluetoothGatt;

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    const-string v0, "Trying to use an existing mBluetoothGatt for connection."

    .line 21
    .line 22
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mBluetoothGatt:Landroid/bluetooth/BluetoothGatt;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothGatt;->connect()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    const-string v0, "reconnecting..."

    .line 34
    .line 35
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    iget-object v6, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mSemConnect:Ljava/util/concurrent/Semaphore;

    .line 39
    .line 40
    sget-object v7, Lcom/hiby/music/smartlink/client/ble/HlBleTask$BleTask;->Connect:Lcom/hiby/music/smartlink/client/ble/HlBleTask$BleTask;

    .line 41
    .line 42
    iget v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mConnectHandle:I

    .line 43
    .line 44
    add-int/lit8 v8, v0, 0x1

    .line 45
    .line 46
    iput v8, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mConnectHandle:I

    .line 47
    .line 48
    const-wide/16 v4, 0xc

    .line 49
    .line 50
    move-object v3, p0

    .line 51
    invoke-direct/range {v3 .. v8}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->acquireSemaphore(JLjava/util/concurrent/Semaphore;Lcom/hiby/music/smartlink/client/ble/HlBleTask$BleTask;I)V

    .line 52
    .line 53
    .line 54
    const-string v0, "Reconnection wait end"

    .line 55
    .line 56
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    return v1

    .line 61
    :cond_2
    const-string v0, "Trying to create a new connection."

    .line 62
    .line 63
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mBluetoothDevice:Landroid/bluetooth/BluetoothDevice;

    .line 67
    .line 68
    iget-object v3, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mContext:Landroid/content/Context;

    .line 69
    .line 70
    iget-object v4, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mGattCallback:Landroid/bluetooth/BluetoothGattCallback;

    .line 71
    .line 72
    invoke-virtual {v0, v3, v1, v4}, Landroid/bluetooth/BluetoothDevice;->connectGatt(Landroid/content/Context;ZLandroid/bluetooth/BluetoothGattCallback;)Landroid/bluetooth/BluetoothGatt;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mBluetoothGatt:Landroid/bluetooth/BluetoothGatt;

    .line 77
    .line 78
    iget-object v6, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mSemConnect:Ljava/util/concurrent/Semaphore;

    .line 79
    .line 80
    sget-object v7, Lcom/hiby/music/smartlink/client/ble/HlBleTask$BleTask;->Connect:Lcom/hiby/music/smartlink/client/ble/HlBleTask$BleTask;

    .line 81
    .line 82
    iget v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mConnectHandle:I

    .line 83
    .line 84
    add-int/lit8 v8, v0, 0x1

    .line 85
    .line 86
    iput v8, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mConnectHandle:I

    .line 87
    .line 88
    const-wide/16 v4, 0xc

    .line 89
    .line 90
    move-object v3, p0

    .line 91
    invoke-direct/range {v3 .. v8}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->acquireSemaphore(JLjava/util/concurrent/Semaphore;Lcom/hiby/music/smartlink/client/ble/HlBleTask$BleTask;I)V

    .line 92
    .line 93
    .line 94
    const-string v0, "Connection wait end"

    .line 95
    .line 96
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 101
    .line 102
    .line 103
    :goto_1
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mConnected:Z

    .line 104
    .line 105
    return v0
.end method

.method public read([BI)I
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mConnected:Z

    .line 2
    .line 3
    const/4 v1, -0x4

    .line 4
    const-string v2, "Ble is disconnected, read() result HL_EC_NO_LINK "

    .line 5
    .line 6
    const-string v3, "HlBleTask"

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    :goto_0
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mRingBuffer:Lcom/hiby/music/smartlink/tools/RingBuffer;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/tools/RingBuffer;->Length()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mConnected:Z

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :catch_0
    move-exception v0

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mSemCanRead:Ljava/util/concurrent/Semaphore;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/util/concurrent/Semaphore;->acquire()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 41
    .line 42
    .line 43
    :cond_2
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mRingBuffer:Lcom/hiby/music/smartlink/tools/RingBuffer;

    .line 44
    .line 45
    if-eqz v0, :cond_4

    .line 46
    .line 47
    invoke-virtual {v0, p1, p2}, Lcom/hiby/music/smartlink/tools/RingBuffer;->read([BI)I

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 52
    .line 53
    new-instance v1, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v2, "tag-n debug 11-13 HLBleTask.java read() "

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-static {p1}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    if-nez p2, :cond_3

    .line 78
    .line 79
    const/4 p1, -0x1

    .line 80
    return p1

    .line 81
    :cond_3
    return p2

    .line 82
    :cond_4
    const/4 p1, 0x0

    .line 83
    return p1
.end method

.method public write([BI)I
    .locals 8

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "tag-n debug 11-13 HLBleTask.java write() Client send datas\uff1a "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, " connect:"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-boolean v2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mConnected:Z

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mConnected:Z

    .line 38
    .line 39
    const/4 v1, -0x4

    .line 40
    if-nez v0, :cond_0

    .line 41
    .line 42
    return v1

    .line 43
    :cond_0
    const/4 v0, 0x0

    .line 44
    :try_start_0
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->isWrited:Z

    .line 45
    .line 46
    iput v1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mWriteLen:I

    .line 47
    .line 48
    iget-object v2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mWriteCharacteristic:Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 49
    .line 50
    if-eqz v2, :cond_2

    .line 51
    .line 52
    const/4 v2, -0x1

    .line 53
    iput v2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mWriteLen:I

    .line 54
    .line 55
    new-array v2, p2, [B

    .line 56
    .line 57
    invoke-static {p1, v0, v2, v0, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mWriteCharacteristic:Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 61
    .line 62
    invoke-virtual {p1, v2}, Landroid/bluetooth/BluetoothGattCharacteristic;->setValue([B)Z

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mBluetoothGatt:Landroid/bluetooth/BluetoothGatt;

    .line 66
    .line 67
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mWriteCharacteristic:Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 68
    .line 69
    invoke-virtual {p1, v0}, Landroid/bluetooth/BluetoothGatt;->writeCharacteristic(Landroid/bluetooth/BluetoothGattCharacteristic;)Z

    .line 70
    .line 71
    .line 72
    iget-object v5, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mSemWrited:Ljava/util/concurrent/Semaphore;

    .line 73
    .line 74
    sget-object v6, Lcom/hiby/music/smartlink/client/ble/HlBleTask$BleTask;->Write:Lcom/hiby/music/smartlink/client/ble/HlBleTask$BleTask;

    .line 75
    .line 76
    iget p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mWriteHandle:I

    .line 77
    .line 78
    add-int/lit8 v7, p1, 0x1

    .line 79
    .line 80
    iput v7, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mWriteHandle:I

    .line 81
    .line 82
    const-wide/16 v3, 0x5

    .line 83
    .line 84
    move-object v2, p0

    .line 85
    invoke-direct/range {v2 .. v7}, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->acquireSemaphore(JLjava/util/concurrent/Semaphore;Lcom/hiby/music/smartlink/client/ble/HlBleTask$BleTask;I)V

    .line 86
    .line 87
    .line 88
    iget-boolean p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mConnected:Z

    .line 89
    .line 90
    if-nez p1, :cond_1

    .line 91
    .line 92
    return v1

    .line 93
    :cond_1
    iget-boolean p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->isWrited:Z

    .line 94
    .line 95
    if-eqz p1, :cond_2

    .line 96
    .line 97
    iput p2, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mWriteLen:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :catch_0
    move-exception p1

    .line 101
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 102
    .line 103
    .line 104
    :cond_2
    :goto_0
    iget p1, p0, Lcom/hiby/music/smartlink/client/ble/HlBleTask;->mWriteLen:I

    .line 105
    .line 106
    return p1
.end method
