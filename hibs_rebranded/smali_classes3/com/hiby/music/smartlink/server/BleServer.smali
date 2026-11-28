.class public Lcom/hiby/music/smartlink/server/BleServer;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final ATT_READ_CHARACTERISTIC:Ljava/util/UUID;

.field private static final ATT_WRITE_CHARACTERISTIC:Ljava/util/UUID;

.field private static BLE_SERVER_HANDLE_LISTEN:I = 0x0

.field private static final BLE_SERVER_HANDLE_OPEN:I = 0x2

.field private static final BLE_SERVICE:Ljava/util/UUID;

.field public static final BROADCAST_KEY_NONSUPPORT_BLE:Ljava/lang/String; = "broadcast_key_nonsupport_ble"

.field private static final CLIENT_CONFIG:Ljava/util/UUID;

.field public static final TAG:Ljava/lang/String; = "BleServer"

.field private static device:Landroid/bluetooth/BluetoothDevice; = null

.field public static mConnected:Z = false

.field private static mIsHBDisconnected:Z

.field private static mIsServerStateOpen:Z


# instance fields
.field private advBuilder:Landroid/bluetooth/le/AdvertiseData$Builder;

.field isWriteSuccess:Z

.field private mAdapter:Landroid/bluetooth/BluetoothAdapter;

.field private mAdvCallback:Landroid/bluetooth/le/AdvertiseCallback;

.field mConfigDescriptor:Landroid/bluetooth/BluetoothGattDescriptor;

.field private mContext:Landroid/content/Context;

.field private mDescriptorWriteValue:[B

.field private mGattServer:Landroid/bluetooth/BluetoothGattServer;

.field private final mGattServerCallback:Landroid/bluetooth/BluetoothGattServerCallback;

.field mLastIsResponse:Z

.field private mLeAdvertiser:Landroid/bluetooth/le/BluetoothLeAdvertiser;

.field private mManager:Landroid/bluetooth/BluetoothManager;

.field mMaxRetryCount:I

.field mRetryCount:I

.field private mRingBuffer:Lcom/hiby/music/smartlink/tools/RingBuffer;

.field private mSemCanRead:Ljava/util/concurrent/Semaphore;

.field private mSemListen:Ljava/util/concurrent/Semaphore;

.field private mSemWrite:Ljava/util/concurrent/Semaphore;

.field mWriteCharacteristic:Landroid/bluetooth/BluetoothGattCharacteristic;

.field private settingBuilder:Landroid/bluetooth/le/AdvertiseSettings$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "0000c501-0000-1000-8000-00805f9b34fb"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hiby/music/smartlink/server/BleServer;->BLE_SERVICE:Ljava/util/UUID;

    .line 8
    .line 9
    const-string v0, "00001001-0000-1000-8000-00805f9b34fb"

    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/hiby/music/smartlink/server/BleServer;->ATT_WRITE_CHARACTERISTIC:Ljava/util/UUID;

    .line 16
    .line 17
    const-string v0, "00001002-0000-1000-8000-00805f9b34fb"

    .line 18
    .line 19
    invoke-static {v0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lcom/hiby/music/smartlink/server/BleServer;->ATT_READ_CHARACTERISTIC:Ljava/util/UUID;

    .line 24
    .line 25
    const-string v0, "00002902-0000-1000-8000-00805f9b34fb"

    .line 26
    .line 27
    invoke-static {v0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lcom/hiby/music/smartlink/server/BleServer;->CLIENT_CONFIG:Ljava/util/UUID;

    .line 32
    .line 33
    const/16 v0, 0xa

    .line 34
    .line 35
    sput v0, Lcom/hiby/music/smartlink/server/BleServer;->BLE_SERVER_HANDLE_LISTEN:I

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    sput-boolean v0, Lcom/hiby/music/smartlink/server/BleServer;->mIsServerStateOpen:Z

    .line 39
    .line 40
    sput-boolean v0, Lcom/hiby/music/smartlink/server/BleServer;->mIsHBDisconnected:Z

    .line 41
    .line 42
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mRingBuffer:Lcom/hiby/music/smartlink/tools/RingBuffer;

    .line 6
    .line 7
    new-instance v0, Ljava/util/concurrent/Semaphore;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, v1}, Ljava/util/concurrent/Semaphore;-><init>(I)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mSemCanRead:Ljava/util/concurrent/Semaphore;

    .line 14
    .line 15
    new-instance v0, Ljava/util/concurrent/Semaphore;

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/util/concurrent/Semaphore;-><init>(I)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mSemListen:Ljava/util/concurrent/Semaphore;

    .line 21
    .line 22
    new-instance v0, Ljava/util/concurrent/Semaphore;

    .line 23
    .line 24
    invoke-direct {v0, v1}, Ljava/util/concurrent/Semaphore;-><init>(I)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mSemWrite:Ljava/util/concurrent/Semaphore;

    .line 28
    .line 29
    new-instance v0, Lcom/hiby/music/smartlink/server/BleServer$2;

    .line 30
    .line 31
    invoke-direct {v0, p0}, Lcom/hiby/music/smartlink/server/BleServer$2;-><init>(Lcom/hiby/music/smartlink/server/BleServer;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mGattServerCallback:Landroid/bluetooth/BluetoothGattServerCallback;

    .line 35
    .line 36
    iput-boolean v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mLastIsResponse:Z

    .line 37
    .line 38
    iput-boolean v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->isWriteSuccess:Z

    .line 39
    .line 40
    iput v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mRetryCount:I

    .line 41
    .line 42
    const/16 v0, 0xd

    .line 43
    .line 44
    iput v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mMaxRetryCount:I

    .line 45
    .line 46
    return-void
.end method

.method public static synthetic access$002(Landroid/bluetooth/BluetoothDevice;)Landroid/bluetooth/BluetoothDevice;
    .locals 0

    .line 1
    sput-object p0, Lcom/hiby/music/smartlink/server/BleServer;->device:Landroid/bluetooth/BluetoothDevice;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/hiby/music/smartlink/server/BleServer;)Landroid/bluetooth/BluetoothGattServer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mGattServer:Landroid/bluetooth/BluetoothGattServer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$202(Lcom/hiby/music/smartlink/server/BleServer;Lcom/hiby/music/smartlink/tools/RingBuffer;)Lcom/hiby/music/smartlink/tools/RingBuffer;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mRingBuffer:Lcom/hiby/music/smartlink/tools/RingBuffer;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$300(Lcom/hiby/music/smartlink/server/BleServer;)Ljava/util/concurrent/Semaphore;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mSemListen:Ljava/util/concurrent/Semaphore;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/hiby/music/smartlink/server/BleServer;)Ljava/util/concurrent/Semaphore;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mSemCanRead:Ljava/util/concurrent/Semaphore;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/hiby/music/smartlink/server/BleServer;)Ljava/util/concurrent/Semaphore;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mSemWrite:Ljava/util/concurrent/Semaphore;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/hiby/music/smartlink/server/BleServer;ZI[BI)I
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hiby/music/smartlink/server/BleServer;->doAction(ZI[BI)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$700()Ljava/util/UUID;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/server/BleServer;->CLIENT_CONFIG:Ljava/util/UUID;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$800(Lcom/hiby/music/smartlink/server/BleServer;)[B
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mDescriptorWriteValue:[B

    .line 2
    .line 3
    return-object p0
.end method

.method private createBleService()Landroid/bluetooth/BluetoothGattService;
    .locals 5

    .line 1
    new-instance v0, Landroid/bluetooth/BluetoothGattService;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/smartlink/server/BleServer;->BLE_SERVICE:Ljava/util/UUID;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Landroid/bluetooth/BluetoothGattService;-><init>(Ljava/util/UUID;I)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 10
    .line 11
    sget-object v2, Lcom/hiby/music/smartlink/server/BleServer;->ATT_WRITE_CHARACTERISTIC:Ljava/util/UUID;

    .line 12
    .line 13
    const/16 v3, 0x28

    .line 14
    .line 15
    const/16 v4, 0x10

    .line 16
    .line 17
    invoke-direct {v1, v2, v3, v4}, Landroid/bluetooth/BluetoothGattCharacteristic;-><init>(Ljava/util/UUID;II)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mWriteCharacteristic:Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 21
    .line 22
    new-instance v1, Landroid/bluetooth/BluetoothGattDescriptor;

    .line 23
    .line 24
    sget-object v2, Lcom/hiby/music/smartlink/server/BleServer;->CLIENT_CONFIG:Ljava/util/UUID;

    .line 25
    .line 26
    const/16 v3, 0x11

    .line 27
    .line 28
    invoke-direct {v1, v2, v3}, Landroid/bluetooth/BluetoothGattDescriptor;-><init>(Ljava/util/UUID;I)V

    .line 29
    .line 30
    .line 31
    iput-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mConfigDescriptor:Landroid/bluetooth/BluetoothGattDescriptor;

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    new-array v2, v2, [B

    .line 35
    .line 36
    iput-object v2, p0, Lcom/hiby/music/smartlink/server/BleServer;->mDescriptorWriteValue:[B

    .line 37
    .line 38
    sget-object v2, Landroid/bluetooth/BluetoothGattDescriptor;->DISABLE_NOTIFICATION_VALUE:[B

    .line 39
    .line 40
    iput-object v2, p0, Lcom/hiby/music/smartlink/server/BleServer;->mDescriptorWriteValue:[B

    .line 41
    .line 42
    sget-object v2, Landroid/bluetooth/BluetoothGattDescriptor;->ENABLE_INDICATION_VALUE:[B

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Landroid/bluetooth/BluetoothGattDescriptor;->setValue([B)Z

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mWriteCharacteristic:Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 48
    .line 49
    iget-object v2, p0, Lcom/hiby/music/smartlink/server/BleServer;->mConfigDescriptor:Landroid/bluetooth/BluetoothGattDescriptor;

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Landroid/bluetooth/BluetoothGattCharacteristic;->addDescriptor(Landroid/bluetooth/BluetoothGattDescriptor;)Z

    .line 52
    .line 53
    .line 54
    iget-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mWriteCharacteristic:Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Landroid/bluetooth/BluetoothGattService;->addCharacteristic(Landroid/bluetooth/BluetoothGattCharacteristic;)Z

    .line 57
    .line 58
    .line 59
    return-object v0
.end method

.method private doAction(ZI[BI)I
    .locals 6

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mGattServer:Landroid/bluetooth/BluetoothGattServer;

    .line 4
    .line 5
    sget-object v1, Lcom/hiby/music/smartlink/server/BleServer;->device:Landroid/bluetooth/BluetoothDevice;

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    move v2, p2

    .line 11
    invoke-virtual/range {v0 .. v5}, Landroid/bluetooth/BluetoothGattServer;->sendResponse(Landroid/bluetooth/BluetoothDevice;III[B)Z

    .line 12
    .line 13
    .line 14
    iget-object p2, p0, Lcom/hiby/music/smartlink/server/BleServer;->mRingBuffer:Lcom/hiby/music/smartlink/tools/RingBuffer;

    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    if-eqz p3, :cond_0

    .line 19
    .line 20
    array-length v0, p3

    .line 21
    invoke-virtual {p2, p3, v0}, Lcom/hiby/music/smartlink/tools/RingBuffer;->write([BI)I

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object p2, p0, Lcom/hiby/music/smartlink/server/BleServer;->mSemCanRead:Ljava/util/concurrent/Semaphore;

    .line 25
    .line 26
    invoke-virtual {p2}, Ljava/util/concurrent/Semaphore;->release()V

    .line 27
    .line 28
    .line 29
    goto/16 :goto_2

    .line 30
    .line 31
    :cond_1
    sget-boolean p2, Lcom/hiby/music/smartlink/server/BleServer;->mConnected:Z

    .line 32
    .line 33
    const/4 v0, -0x4

    .line 34
    if-nez p2, :cond_2

    .line 35
    .line 36
    return v0

    .line 37
    :cond_2
    const/4 p2, 0x0

    .line 38
    iput-boolean p2, p0, Lcom/hiby/music/smartlink/server/BleServer;->isWriteSuccess:Z

    .line 39
    .line 40
    iput p2, p0, Lcom/hiby/music/smartlink/server/BleServer;->mRetryCount:I

    .line 41
    .line 42
    :goto_0
    iget-boolean p2, p0, Lcom/hiby/music/smartlink/server/BleServer;->isWriteSuccess:Z

    .line 43
    .line 44
    const-string v1, "BleServer"

    .line 45
    .line 46
    if-nez p2, :cond_7

    .line 47
    .line 48
    iget v2, p0, Lcom/hiby/music/smartlink/server/BleServer;->mRetryCount:I

    .line 49
    .line 50
    iget v3, p0, Lcom/hiby/music/smartlink/server/BleServer;->mMaxRetryCount:I

    .line 51
    .line 52
    if-gt v2, v3, :cond_7

    .line 53
    .line 54
    sget-boolean p2, Lcom/hiby/music/smartlink/server/BleServer;->mConnected:Z

    .line 55
    .line 56
    if-nez p2, :cond_3

    .line 57
    .line 58
    return v0

    .line 59
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 60
    .line 61
    iput v2, p0, Lcom/hiby/music/smartlink/server/BleServer;->mRetryCount:I

    .line 62
    .line 63
    if-eqz p3, :cond_4

    .line 64
    .line 65
    new-instance p2, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v2, "BleServer write mRetryCount\uff1a"

    .line 71
    .line 72
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    iget v2, p0, Lcom/hiby/music/smartlink/server/BleServer;->mRetryCount:I

    .line 76
    .line 77
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v2, " - len: "

    .line 81
    .line 82
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v2, " - buffer:"

    .line 89
    .line 90
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-static {p3}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    invoke-static {v1, p2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 105
    .line 106
    .line 107
    iget-object p2, p0, Lcom/hiby/music/smartlink/server/BleServer;->mWriteCharacteristic:Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 108
    .line 109
    invoke-virtual {p2, p3}, Landroid/bluetooth/BluetoothGattCharacteristic;->setValue([B)Z

    .line 110
    .line 111
    .line 112
    iget-object p2, p0, Lcom/hiby/music/smartlink/server/BleServer;->mGattServer:Landroid/bluetooth/BluetoothGattServer;

    .line 113
    .line 114
    sget-object v2, Lcom/hiby/music/smartlink/server/BleServer;->device:Landroid/bluetooth/BluetoothDevice;

    .line 115
    .line 116
    iget-object v3, p0, Lcom/hiby/music/smartlink/server/BleServer;->mWriteCharacteristic:Landroid/bluetooth/BluetoothGattCharacteristic;

    .line 117
    .line 118
    const/4 v4, 0x1

    .line 119
    invoke-virtual {p2, v2, v3, v4}, Landroid/bluetooth/BluetoothGattServer;->notifyCharacteristicChanged(Landroid/bluetooth/BluetoothDevice;Landroid/bluetooth/BluetoothGattCharacteristic;Z)Z

    .line 120
    .line 121
    .line 122
    move-result p2

    .line 123
    if-nez p2, :cond_5

    .line 124
    .line 125
    const-string p2, "BluetoothGattServer notifyCharacteristicChanged failed!"

    .line 126
    .line 127
    invoke-static {v1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 128
    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_4
    const-string p2, "write buffer is null!"

    .line 132
    .line 133
    invoke-static {v1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 134
    .line 135
    .line 136
    :cond_5
    :goto_1
    :try_start_0
    iget-object p2, p0, Lcom/hiby/music/smartlink/server/BleServer;->mSemWrite:Ljava/util/concurrent/Semaphore;

    .line 137
    .line 138
    invoke-virtual {p2}, Ljava/util/concurrent/Semaphore;->acquire()V

    .line 139
    .line 140
    .line 141
    sget-boolean p2, Lcom/hiby/music/smartlink/server/BleServer;->mIsHBDisconnected:Z

    .line 142
    .line 143
    if-eqz p2, :cond_6

    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_6
    const-wide/16 v1, 0x190

    .line 147
    .line 148
    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 149
    .line 150
    .line 151
    goto :goto_0

    .line 152
    :catch_0
    move-exception p2

    .line 153
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 154
    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_7
    if-nez p2, :cond_8

    .line 158
    .line 159
    const-string p1, "BleServer write error, disconnect."

    .line 160
    .line 161
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 162
    .line 163
    .line 164
    return v0

    .line 165
    :cond_8
    :goto_2
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mLastIsResponse:Z

    .line 166
    .line 167
    return p4
.end method

.method private getBluetoothAddressByte()[B
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->getBtAddressByReflection()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const-string v1, ":"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    array-length v1, v0

    .line 20
    new-array v2, v1, [B

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    :goto_0
    if-ge v3, v1, :cond_1

    .line 24
    .line 25
    aget-object v4, v0, v3

    .line 26
    .line 27
    invoke-static {v4}, Lcom/hiby/music/smartlink/server/BleServer;->hexToByte(Ljava/lang/String;)B

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    aput-byte v4, v2, v3

    .line 32
    .line 33
    add-int/lit8 v3, v3, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v2, 0x0

    .line 37
    :cond_1
    return-object v2
.end method

.method public static hexToByte(Ljava/lang/String;)B
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-static {p0, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    int-to-byte p0, p0

    .line 8
    return p0
.end method

.method public static hexToByteArray(Ljava/lang/String;)[B
    .locals 6

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    rem-int/lit8 v1, v0, 0x2

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    add-int/lit8 v0, v0, 0x1

    .line 11
    .line 12
    div-int/lit8 v1, v0, 0x2

    .line 13
    .line 14
    new-array v1, v1, [B

    .line 15
    .line 16
    new-instance v3, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v4, "0"

    .line 22
    .line 23
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    div-int/lit8 v1, v0, 0x2

    .line 35
    .line 36
    new-array v1, v1, [B

    .line 37
    .line 38
    :goto_0
    const/4 v3, 0x0

    .line 39
    const/4 v4, 0x0

    .line 40
    :goto_1
    if-ge v3, v0, :cond_1

    .line 41
    .line 42
    add-int/lit8 v5, v3, 0x2

    .line 43
    .line 44
    invoke-virtual {p0, v3, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-static {v3}, Lcom/hiby/music/smartlink/server/BleServer;->hexToByte(Ljava/lang/String;)B

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    aput-byte v3, v1, v4

    .line 53
    .line 54
    add-int/2addr v4, v2

    .line 55
    move v3, v5

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    return-object v1
.end method

.method public static isEnableBluetooth()Z
    .locals 1

    .line 1
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->isEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method private removeAllServices()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mGattServer:Landroid/bluetooth/BluetoothGattServer;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/smartlink/client/ble/UuidList;->BLE_SERVICE:Ljava/util/UUID;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/bluetooth/BluetoothGattServer;->getService(Ljava/util/UUID;)Landroid/bluetooth/BluetoothGattService;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mGattServer:Landroid/bluetooth/BluetoothGattServer;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Landroid/bluetooth/BluetoothGattServer;->removeService(Landroid/bluetooth/BluetoothGattService;)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public static setServerConnected(Z)V
    .locals 0

    .line 1
    sput-boolean p0, Lcom/hiby/music/smartlink/server/BleServer;->mIsHBDisconnected:Z

    .line 2
    .line 3
    return-void
.end method

.method public static setServerState(Z)V
    .locals 0

    .line 1
    sput-boolean p0, Lcom/hiby/music/smartlink/server/BleServer;->mIsServerStateOpen:Z

    .line 2
    .line 3
    return-void
.end method

.method private stopAdvertise()V
    .locals 2
    .annotation build Lf/X;
        api = 0x15
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mLeAdvertiser:Landroid/bluetooth/le/BluetoothLeAdvertiser;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mAdvCallback:Landroid/bluetooth/le/AdvertiseCallback;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/bluetooth/le/BluetoothLeAdvertiser;->stopAdvertising(Landroid/bluetooth/le/AdvertiseCallback;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mLeAdvertiser:Landroid/bluetooth/le/BluetoothLeAdvertiser;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public close()V
    .locals 2
    .annotation build Lf/X;
        api = 0x15
    .end annotation

    .line 1
    const-wide/16 v0, 0x1f4

    .line 2
    .line 3
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catch_0
    move-exception v0

    .line 8
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    :goto_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mLeAdvertiser:Landroid/bluetooth/le/BluetoothLeAdvertiser;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget-boolean v0, Lcom/hiby/music/smartlink/server/BleServer;->mIsServerStateOpen:Z

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/hiby/music/smartlink/server/BleServer;->stopAdvertise()V

    .line 20
    .line 21
    .line 22
    :cond_0
    monitor-enter p0

    .line 23
    :try_start_1
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mGattServer:Landroid/bluetooth/BluetoothGattServer;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    sget-object v1, Lcom/hiby/music/smartlink/server/BleServer;->device:Landroid/bluetooth/BluetoothDevice;

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/bluetooth/BluetoothGattServer;->cancelConnection(Landroid/bluetooth/BluetoothDevice;)V

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    goto :goto_2

    .line 37
    :cond_1
    :goto_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->advBuilder:Landroid/bluetooth/le/AdvertiseData$Builder;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    iput-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->advBuilder:Landroid/bluetooth/le/AdvertiseData$Builder;

    .line 44
    .line 45
    :cond_2
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->settingBuilder:Landroid/bluetooth/le/AdvertiseSettings$Builder;

    .line 46
    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    iput-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->settingBuilder:Landroid/bluetooth/le/AdvertiseSettings$Builder;

    .line 50
    .line 51
    :cond_3
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 52
    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    iput-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 56
    .line 57
    :cond_4
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mManager:Landroid/bluetooth/BluetoothManager;

    .line 58
    .line 59
    if-eqz v0, :cond_5

    .line 60
    .line 61
    iput-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mManager:Landroid/bluetooth/BluetoothManager;

    .line 62
    .line 63
    :cond_5
    return-void

    .line 64
    :goto_2
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 65
    throw v0
.end method

.method public init(Landroid/content/Context;)I
    .locals 4

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/16 v1, 0x15

    .line 6
    .line 7
    if-gt v0, v1, :cond_0

    .line 8
    .line 9
    const/4 p1, -0x5

    .line 10
    return p1

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mManager:Landroid/bluetooth/BluetoothManager;

    .line 12
    .line 13
    if-nez v0, :cond_2

    .line 14
    .line 15
    const-string v0, "bluetooth"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroid/bluetooth/BluetoothManager;

    .line 22
    .line 23
    iput-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mManager:Landroid/bluetooth/BluetoothManager;

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    const/4 p1, -0x1

    .line 28
    return p1

    .line 29
    :cond_1
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, "android.hardware.bluetooth_le"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    const/4 p1, -0x2

    .line 42
    return p1

    .line 43
    :cond_2
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 44
    .line 45
    if-nez v0, :cond_3

    .line 46
    .line 47
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mManager:Landroid/bluetooth/BluetoothManager;

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothManager;->getAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 54
    .line 55
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->isMultipleAdvertisementSupported()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-nez v0, :cond_3

    .line 60
    .line 61
    const-string v0, "BleServer"

    .line 62
    .line 63
    const-string v1, "The device does not supoort Ble."

    .line 64
    .line 65
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    new-instance v0, Landroid/content/Intent;

    .line 69
    .line 70
    const-string v1, "broadcast_key_nonsupport_ble"

    .line 71
    .line 72
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 76
    .line 77
    .line 78
    const/4 p1, -0x3

    .line 79
    return p1

    .line 80
    :cond_3
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->settingBuilder:Landroid/bluetooth/le/AdvertiseSettings$Builder;

    .line 81
    .line 82
    const/4 v1, 0x1

    .line 83
    const/4 v2, 0x2

    .line 84
    if-nez v0, :cond_4

    .line 85
    .line 86
    new-instance v0, Landroid/bluetooth/le/AdvertiseSettings$Builder;

    .line 87
    .line 88
    invoke-direct {v0}, Landroid/bluetooth/le/AdvertiseSettings$Builder;-><init>()V

    .line 89
    .line 90
    .line 91
    iput-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->settingBuilder:Landroid/bluetooth/le/AdvertiseSettings$Builder;

    .line 92
    .line 93
    invoke-virtual {v0, v2}, Landroid/bluetooth/le/AdvertiseSettings$Builder;->setAdvertiseMode(I)Landroid/bluetooth/le/AdvertiseSettings$Builder;

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->settingBuilder:Landroid/bluetooth/le/AdvertiseSettings$Builder;

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Landroid/bluetooth/le/AdvertiseSettings$Builder;->setConnectable(Z)Landroid/bluetooth/le/AdvertiseSettings$Builder;

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->settingBuilder:Landroid/bluetooth/le/AdvertiseSettings$Builder;

    .line 102
    .line 103
    const/4 v3, 0x3

    .line 104
    invoke-virtual {v0, v3}, Landroid/bluetooth/le/AdvertiseSettings$Builder;->setTxPowerLevel(I)Landroid/bluetooth/le/AdvertiseSettings$Builder;

    .line 105
    .line 106
    .line 107
    :cond_4
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->advBuilder:Landroid/bluetooth/le/AdvertiseData$Builder;

    .line 108
    .line 109
    if-nez v0, :cond_6

    .line 110
    .line 111
    new-instance v0, Landroid/bluetooth/le/AdvertiseData$Builder;

    .line 112
    .line 113
    invoke-direct {v0}, Landroid/bluetooth/le/AdvertiseData$Builder;-><init>()V

    .line 114
    .line 115
    .line 116
    iput-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->advBuilder:Landroid/bluetooth/le/AdvertiseData$Builder;

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Landroid/bluetooth/le/AdvertiseData$Builder;->setIncludeDeviceName(Z)Landroid/bluetooth/le/AdvertiseData$Builder;

    .line 119
    .line 120
    .line 121
    invoke-direct {p0}, Lcom/hiby/music/smartlink/server/BleServer;->getBluetoothAddressByte()[B

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    if-eqz v0, :cond_5

    .line 126
    .line 127
    iget-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->advBuilder:Landroid/bluetooth/le/AdvertiseData$Builder;

    .line 128
    .line 129
    const/16 v3, 0x6cc

    .line 130
    .line 131
    invoke-virtual {v1, v3, v0}, Landroid/bluetooth/le/AdvertiseData$Builder;->addManufacturerData(I[B)Landroid/bluetooth/le/AdvertiseData$Builder;

    .line 132
    .line 133
    .line 134
    :cond_5
    new-instance v0, Landroid/os/ParcelUuid;

    .line 135
    .line 136
    sget-object v1, Lcom/hiby/music/smartlink/server/BleServer;->BLE_SERVICE:Ljava/util/UUID;

    .line 137
    .line 138
    invoke-direct {v0, v1}, Landroid/os/ParcelUuid;-><init>(Ljava/util/UUID;)V

    .line 139
    .line 140
    .line 141
    iget-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->advBuilder:Landroid/bluetooth/le/AdvertiseData$Builder;

    .line 142
    .line 143
    invoke-virtual {v1, v0}, Landroid/bluetooth/le/AdvertiseData$Builder;->addServiceUuid(Landroid/os/ParcelUuid;)Landroid/bluetooth/le/AdvertiseData$Builder;

    .line 144
    .line 145
    .line 146
    :cond_6
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mGattServer:Landroid/bluetooth/BluetoothGattServer;

    .line 147
    .line 148
    if-nez v0, :cond_9

    .line 149
    .line 150
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mManager:Landroid/bluetooth/BluetoothManager;

    .line 151
    .line 152
    iget-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mGattServerCallback:Landroid/bluetooth/BluetoothGattServerCallback;

    .line 153
    .line 154
    invoke-virtual {v0, p1, v1}, Landroid/bluetooth/BluetoothManager;->openGattServer(Landroid/content/Context;Landroid/bluetooth/BluetoothGattServerCallback;)Landroid/bluetooth/BluetoothGattServer;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    iput-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mGattServer:Landroid/bluetooth/BluetoothGattServer;

    .line 159
    .line 160
    if-nez p1, :cond_7

    .line 161
    .line 162
    const/4 p1, -0x4

    .line 163
    return p1

    .line 164
    :cond_7
    new-instance p1, Lcom/hiby/music/smartlink/server/BleServer$1;

    .line 165
    .line 166
    invoke-direct {p1, p0}, Lcom/hiby/music/smartlink/server/BleServer$1;-><init>(Lcom/hiby/music/smartlink/server/BleServer;)V

    .line 167
    .line 168
    .line 169
    iput-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mAdvCallback:Landroid/bluetooth/le/AdvertiseCallback;

    .line 170
    .line 171
    iget-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mGattServer:Landroid/bluetooth/BluetoothGattServer;

    .line 172
    .line 173
    sget-object v0, Lcom/hiby/music/smartlink/client/ble/UuidList;->BLE_SERVICE:Ljava/util/UUID;

    .line 174
    .line 175
    invoke-virtual {p1, v0}, Landroid/bluetooth/BluetoothGattServer;->getService(Ljava/util/UUID;)Landroid/bluetooth/BluetoothGattService;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    if-eqz p1, :cond_8

    .line 180
    .line 181
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mGattServer:Landroid/bluetooth/BluetoothGattServer;

    .line 182
    .line 183
    invoke-virtual {v0, p1}, Landroid/bluetooth/BluetoothGattServer;->removeService(Landroid/bluetooth/BluetoothGattService;)Z

    .line 184
    .line 185
    .line 186
    :cond_8
    iget-object p1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mGattServer:Landroid/bluetooth/BluetoothGattServer;

    .line 187
    .line 188
    invoke-direct {p0}, Lcom/hiby/music/smartlink/server/BleServer;->createBleService()Landroid/bluetooth/BluetoothGattService;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    invoke-virtual {p1, v0}, Landroid/bluetooth/BluetoothGattServer;->addService(Landroid/bluetooth/BluetoothGattService;)Z

    .line 193
    .line 194
    .line 195
    :cond_9
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/server/BleServer;->startAdvertise()V

    .line 196
    .line 197
    .line 198
    return v2
.end method

.method public listen()I
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mSemListen:Ljava/util/concurrent/Semaphore;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/Semaphore;->acquire()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catch_0
    move-exception v0

    .line 8
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    :goto_0
    sget v0, Lcom/hiby/music/smartlink/server/BleServer;->BLE_SERVER_HANDLE_LISTEN:I

    .line 12
    .line 13
    add-int/lit8 v0, v0, 0x1

    .line 14
    .line 15
    sput v0, Lcom/hiby/music/smartlink/server/BleServer;->BLE_SERVER_HANDLE_LISTEN:I

    .line 16
    .line 17
    return v0
.end method

.method public read([BI)I
    .locals 4

    .line 1
    const-string v0, "BleServer"

    .line 2
    .line 3
    sget-boolean v1, Lcom/hiby/music/smartlink/server/BleServer;->mConnected:Z

    .line 4
    .line 5
    const/4 v2, -0x4

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    return v2

    .line 9
    :cond_0
    :goto_0
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mRingBuffer:Lcom/hiby/music/smartlink/tools/RingBuffer;

    .line 10
    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/tools/RingBuffer;->Length()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_2

    .line 18
    .line 19
    sget-boolean v1, Lcom/hiby/music/smartlink/server/BleServer;->mConnected:Z

    .line 20
    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    const-string v1, "Ble is disconnected, read() result HL_EC_NO_LINK "

    .line 24
    .line 25
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    return v2

    .line 29
    :catch_0
    move-exception v1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    iget-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mSemCanRead:Ljava/util/concurrent/Semaphore;

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/util/concurrent/Semaphore;->acquire()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :goto_1
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    :cond_2
    iget-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mRingBuffer:Lcom/hiby/music/smartlink/tools/RingBuffer;

    .line 41
    .line 42
    if-eqz v1, :cond_3

    .line 43
    .line 44
    invoke-virtual {v1, p1, p2}, Lcom/hiby/music/smartlink/tools/RingBuffer;->read([BI)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    new-instance v2, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v3, "BleServer read len:"

    .line 54
    .line 55
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string p2, " - buffer:"

    .line 62
    .line 63
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-static {p1}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 78
    .line 79
    .line 80
    return v1

    .line 81
    :cond_3
    const/4 p1, 0x0

    .line 82
    return p1
.end method

.method public startAdvertise()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsEnableBleService()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 8
    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->isEnabled()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mLeAdvertiser:Landroid/bluetooth/le/BluetoothLeAdvertiser;

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->getBluetoothLeAdvertiser()Landroid/bluetooth/le/BluetoothLeAdvertiser;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mLeAdvertiser:Landroid/bluetooth/le/BluetoothLeAdvertiser;

    .line 29
    .line 30
    :cond_1
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mLeAdvertiser:Landroid/bluetooth/le/BluetoothLeAdvertiser;

    .line 31
    .line 32
    const-string v1, "BleServer"

    .line 33
    .line 34
    if-nez v0, :cond_2

    .line 35
    .line 36
    const-string v0, "The device does not supoort Ble."

    .line 37
    .line 38
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    new-instance v0, Landroid/content/Intent;

    .line 42
    .line 43
    const-string v1, "broadcast_key_nonsupport_ble"

    .line 44
    .line 45
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->mContext:Landroid/content/Context;

    .line 49
    .line 50
    invoke-virtual {v1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_2
    const-string v0, "Start Ble advertising !"

    .line 55
    .line 56
    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BleServer;->mLeAdvertiser:Landroid/bluetooth/le/BluetoothLeAdvertiser;

    .line 60
    .line 61
    iget-object v1, p0, Lcom/hiby/music/smartlink/server/BleServer;->settingBuilder:Landroid/bluetooth/le/AdvertiseSettings$Builder;

    .line 62
    .line 63
    invoke-virtual {v1}, Landroid/bluetooth/le/AdvertiseSettings$Builder;->build()Landroid/bluetooth/le/AdvertiseSettings;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    iget-object v2, p0, Lcom/hiby/music/smartlink/server/BleServer;->advBuilder:Landroid/bluetooth/le/AdvertiseData$Builder;

    .line 68
    .line 69
    invoke-virtual {v2}, Landroid/bluetooth/le/AdvertiseData$Builder;->build()Landroid/bluetooth/le/AdvertiseData;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    iget-object v3, p0, Lcom/hiby/music/smartlink/server/BleServer;->mAdvCallback:Landroid/bluetooth/le/AdvertiseCallback;

    .line 74
    .line 75
    invoke-virtual {v0, v1, v2, v3}, Landroid/bluetooth/le/BluetoothLeAdvertiser;->startAdvertising(Landroid/bluetooth/le/AdvertiseSettings;Landroid/bluetooth/le/AdvertiseData;Landroid/bluetooth/le/AdvertiseCallback;)V

    .line 76
    .line 77
    .line 78
    :cond_3
    :goto_0
    return-void
.end method

.method public write([BI)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, -0x1

    .line 3
    invoke-direct {p0, v0, v1, p1, p2}, Lcom/hiby/music/smartlink/server/BleServer;->doAction(ZI[BI)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
