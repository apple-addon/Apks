.class public Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;,
        Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;,
        Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;,
        Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;,
        Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;,
        Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$DeviceOnCallback;
    }
.end annotation


# static fields
.field public static final ACTION_TYPE:Ljava/lang/String; = "ACTION_TYPE"

.field public static final ACTION_TYPE_CONNECT:I = 0x2

.field public static final ACTION_TYPE_SCAN:I = 0x1

.field public static final ApPort:I = 0xfa3

.field private static final BLUETOOTH_DISCOVERABLE_DURATION:I = 0xfa

.field public static final Port:I = 0xfa1

.field public static final REQUEST_CODE_BLE_ON:I = 0x522

.field public static final REQUEST_CODE_BLUETOOTH_ON:I = 0x521

.field public static final REQUEST_CODE_GPS_ON:I = 0x523

.field public static SCAN_BLE:I = 0x3

.field public static SCAN_BT:I = 0x2

.field public static final SCAN_PERIOD:J = 0x1388L

.field public static final SCAN_PERIOD_BT:J = 0x2ee0L

.field public static SCAN_WIFI:I = 0x1

.field public static final TAG:Ljava/lang/String; = "ServerDiscoverUtil"

.field private static volatile mInstance:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

.field private static mLastRequestTime:J


# instance fields
.field private mActivity:Landroid/app/Activity;

.field private mDeviceOnCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$DeviceOnCallback;

.field private mRxPermissions:Lp9/b;

.field private mScanCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

.field private mSearchBleThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;

.field private mSearchBtThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

.field private mSearchWifiThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;

.field private onBtPermissionListener:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;

.field private scanIndex:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->scanIndex:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic access$000(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mScanCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1400(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mSearchBleThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->startNextScan()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->onBtPermissionListener:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Lp9/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mRxPermissions:Lp9/b;

    .line 2
    .line 3
    return-object p0
.end method

.method private static checkWifiAddress([B)Lcom/hiby/music/smartlink/source/Address;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/hl/SmartHL;->checkAddress([B)Lcom/hiby/music/smartlink/source/Address;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static getAddressThowMulticast(J)Lcom/hiby/music/smartlink/source/Address;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "239.0.0.5"

    .line 3
    .line 4
    invoke-static {v1}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    new-instance v2, Ljava/net/DatagramPacket;

    .line 9
    .line 10
    const/16 v3, 0x400

    .line 11
    .line 12
    new-array v4, v3, [B

    .line 13
    .line 14
    invoke-direct {v2, v4, v3}, Ljava/net/DatagramPacket;-><init>([BI)V

    .line 15
    .line 16
    .line 17
    new-instance v3, Ljava/net/MulticastSocket;

    .line 18
    .line 19
    const/16 v4, 0xfa1

    .line 20
    .line 21
    invoke-direct {v3, v4}, Ljava/net/MulticastSocket;-><init>(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 22
    .line 23
    .line 24
    :try_start_1
    invoke-virtual {v3, v1}, Ljava/net/MulticastSocket;->joinGroup(Ljava/net/InetAddress;)V

    .line 25
    .line 26
    .line 27
    long-to-int p1, p0

    .line 28
    invoke-virtual {v3, p1}, Ljava/net/DatagramSocket;->setSoTimeout(I)V

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-virtual {v3, v2}, Ljava/net/DatagramSocket;->receive(Ljava/net/DatagramPacket;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/net/DatagramPacket;->getData()[B

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {v2}, Ljava/net/DatagramPacket;->getLength()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-static {p0, v1, p1}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {v2}, Ljava/net/DatagramPacket;->getLength()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-lez p1, :cond_0

    .line 52
    .line 53
    invoke-static {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->checkWifiAddress([B)Lcom/hiby/music/smartlink/source/Address;

    .line 54
    .line 55
    .line 56
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    :goto_0
    invoke-virtual {v3}, Ljava/net/DatagramSocket;->close()V

    .line 58
    .line 59
    .line 60
    goto :goto_2

    .line 61
    :catchall_0
    move-exception p0

    .line 62
    move-object v0, v3

    .line 63
    goto :goto_3

    .line 64
    :catch_0
    move-exception p0

    .line 65
    goto :goto_1

    .line 66
    :catchall_1
    move-exception p0

    .line 67
    goto :goto_3

    .line 68
    :catch_1
    move-exception p0

    .line 69
    move-object v3, v0

    .line 70
    :goto_1
    :try_start_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 71
    .line 72
    .line 73
    if-eqz v3, :cond_1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    :goto_2
    return-object v0

    .line 77
    :goto_3
    if-eqz v0, :cond_2

    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/net/DatagramSocket;->close()V

    .line 80
    .line 81
    .line 82
    :cond_2
    throw p0
.end method

.method public static getAddressThrowBroadcast(J)Lcom/hiby/music/smartlink/source/Address;
    .locals 5

    .line 1
    const/16 v0, 0x400

    .line 2
    .line 3
    new-array v1, v0, [B

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    new-instance v3, Ljava/net/DatagramPacket;

    .line 7
    .line 8
    invoke-direct {v3, v1, v0}, Ljava/net/DatagramPacket;-><init>([BI)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ljava/net/DatagramSocket;

    .line 12
    .line 13
    invoke-direct {v0, v2}, Ljava/net/DatagramSocket;-><init>(Ljava/net/SocketAddress;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    :try_start_1
    invoke-virtual {v0, v1}, Ljava/net/DatagramSocket;->setReuseAddress(Z)V

    .line 18
    .line 19
    .line 20
    long-to-int p1, p0

    .line 21
    invoke-virtual {v0, p1}, Ljava/net/DatagramSocket;->setSoTimeout(I)V

    .line 22
    .line 23
    .line 24
    new-instance p0, Ljava/net/InetSocketAddress;

    .line 25
    .line 26
    const/16 p1, 0xfa3

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/net/InetSocketAddress;-><init>(I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p0}, Ljava/net/DatagramSocket;->bind(Ljava/net/SocketAddress;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-virtual {v0, v3}, Ljava/net/DatagramSocket;->receive(Ljava/net/DatagramPacket;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/net/DatagramPacket;->getData()[B

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {v3}, Ljava/net/DatagramPacket;->getLength()I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-static {p0, v1, p1}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {v3}, Ljava/net/DatagramPacket;->getLength()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-lez p1, :cond_0

    .line 55
    .line 56
    invoke-static {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->checkWifiAddress([B)Lcom/hiby/music/smartlink/source/Address;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    if-nez v2, :cond_1

    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/net/DatagramPacket;->getLength()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    new-instance v3, Ljava/lang/String;

    .line 67
    .line 68
    const-string v4, "UTF-8"

    .line 69
    .line 70
    invoke-static {v4}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-direct {v3, p0, v1, p1, v4}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 75
    .line 76
    .line 77
    const-string p0, "ServerDiscoverUtil"

    .line 78
    .line 79
    new-instance p1, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    const-string v1, "scanWifiServer: datas: "

    .line 85
    .line 86
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-static {p0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    invoke-static {v3}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->jsonToAdress(Ljava/lang/String;)Lcom/hiby/music/smartlink/source/Address;

    .line 100
    .line 101
    .line 102
    move-result-object v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 103
    goto :goto_0

    .line 104
    :catchall_0
    move-exception p0

    .line 105
    move-object v2, v0

    .line 106
    goto :goto_3

    .line 107
    :catch_0
    move-exception p0

    .line 108
    move-object p1, v2

    .line 109
    move-object v2, v0

    .line 110
    goto :goto_1

    .line 111
    :cond_1
    :goto_0
    invoke-virtual {v0}, Ljava/net/DatagramSocket;->close()V

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :catchall_1
    move-exception p0

    .line 116
    goto :goto_3

    .line 117
    :catch_1
    move-exception p0

    .line 118
    move-object p1, v2

    .line 119
    :goto_1
    :try_start_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 120
    .line 121
    .line 122
    if-eqz v2, :cond_2

    .line 123
    .line 124
    invoke-virtual {v2}, Ljava/net/DatagramSocket;->close()V

    .line 125
    .line 126
    .line 127
    :cond_2
    move-object v2, p1

    .line 128
    :goto_2
    return-object v2

    .line 129
    :goto_3
    if-eqz v2, :cond_3

    .line 130
    .line 131
    invoke-virtual {v2}, Ljava/net/DatagramSocket;->close()V

    .line 132
    .line 133
    .line 134
    :cond_3
    throw p0
.end method

.method public static getInstance()Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mInstance:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mInstance:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isValid()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    :cond_0
    const-class v0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 14
    .line 15
    monitor-enter v0

    .line 16
    :try_start_0
    sget-object v1, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mInstance:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 17
    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    new-instance v1, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 21
    .line 22
    invoke-direct {v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;-><init>()V

    .line 23
    .line 24
    .line 25
    sput-object v1, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mInstance:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception v1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    :cond_2
    sget-object v0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mInstance:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 32
    .line 33
    return-object v0

    .line 34
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    throw v1
.end method

.method private init()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mActivity:Landroid/app/Activity;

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
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mActivity:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mActivity:Landroid/app/Activity;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/app/Activity;->getFragmentManager()Landroid/app/FragmentManager;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Landroid/app/FragmentManager;->isDestroyed()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    :try_start_0
    new-instance v0, Lp9/b;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mActivity:Landroid/app/Activity;

    .line 35
    .line 36
    invoke-direct {v0, v1}, Lp9/b;-><init>(Landroid/app/Activity;)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mRxPermissions:Lp9/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->reset()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :catchall_0
    move-exception v0

    .line 46
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 47
    .line 48
    .line 49
    new-instance v1, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    const-string v2, "ERROR->"

    .line 55
    .line 56
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const-string v1, "ServerDiscoverUtil"

    .line 71
    .line 72
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    :cond_1
    :goto_0
    return-void
.end method

.method public static isBleEnable(Landroid/content/Context;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const-string v1, "bluetooth"

    .line 6
    .line 7
    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Landroid/bluetooth/BluetoothManager;

    .line 12
    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    return v0

    .line 16
    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const-string v1, "android.hardware.bluetooth_le"

    .line 21
    .line 22
    invoke-virtual {p0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-nez p0, :cond_2

    .line 27
    .line 28
    return v0

    .line 29
    :cond_2
    const/4 p0, 0x1

    .line 30
    return p0
.end method

.method public static isBluetoothEnable()Z
    .locals 1

    .line 1
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->isEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    return v0
.end method

.method public static isBluetoothExist(Landroid/content/Context;)Z
    .locals 0

    .line 1
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x1

    .line 10
    return p0
.end method

.method public static isGpsEnable(Landroid/content/Context;)Z
    .locals 2

    .line 1
    const-string v0, "location"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/location/LocationManager;

    .line 8
    .line 9
    const-string v0, "gps"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const-string v1, "network"

    .line 16
    .line 17
    invoke-virtual {p0, v1}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0

    .line 28
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 29
    return p0
.end method

.method public static isWifiApEnabled(Landroid/content/Context;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "wifi"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Landroid/net/wifi/WifiManager;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "isWifiApEnabled"

    .line 19
    .line 20
    new-array v3, v0, [Ljava/lang/Class;

    .line 21
    .line 22
    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const/4 v2, 0x1

    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 28
    .line 29
    .line 30
    new-array v2, v0, [Ljava/lang/Object;

    .line 31
    .line 32
    invoke-virtual {v1, p0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 39
    .line 40
    .line 41
    move-result p0
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    return p0

    .line 43
    :catch_0
    move-exception p0

    .line 44
    goto :goto_0

    .line 45
    :catch_1
    move-exception p0

    .line 46
    goto :goto_0

    .line 47
    :catch_2
    move-exception p0

    .line 48
    :goto_0
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 49
    .line 50
    .line 51
    return v0
.end method

.method public static isWifiConnected(Landroid/content/Context;)Z
    .locals 2

    .line 1
    const-string v0, "connectivity"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {v0, v1}, Landroid/net/ConnectivityManager;->getNetworkInfo(I)Landroid/net/NetworkInfo;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    :cond_0
    invoke-static {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isWifiApEnabled(Landroid/content/Context;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v1, 0x0

    .line 30
    :cond_2
    :goto_0
    return v1
.end method

.method private static jsonToAdress(Ljava/lang/String;)Lcom/hiby/music/smartlink/source/Address;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "type"

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    const-string v1, "address"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "name"

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v2, Lcom/hiby/music/smartlink/source/Address;

    .line 25
    .line 26
    invoke-direct {v2, p0, v1, v0}, Lcom/hiby/music/smartlink/source/Address;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-object v2
.end method

.method private static readDataLen([BII)[B
    .locals 0

    .line 1
    add-int/2addr p2, p1

    .line 2
    invoke-static {p0, p1, p2}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static scanWifiServer(JLandroid/content/Context;)Lcom/hiby/music/smartlink/source/Address;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->getAddressThowMulticast(J)Lcom/hiby/music/smartlink/source/Address;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->getAddressThrowBroadcast(J)Lcom/hiby/music/smartlink/source/Address;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    :cond_0
    return-object p2
.end method

.method private startNextScan()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->scanIndex:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->scanIndex:I

    .line 6
    .line 7
    sget v1, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->SCAN_WIFI:I

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->startWifiThread()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget v1, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->SCAN_BT:I

    .line 16
    .line 17
    if-ne v0, v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->startBtThread()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    sget v1, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->SCAN_BLE:I

    .line 24
    .line 25
    if-ne v0, v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->startBleThread()V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mScanCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 32
    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-interface {v0, v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onFinish(I)V

    .line 37
    .line 38
    .line 39
    :cond_3
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->reset()V

    .line 40
    .line 41
    .line 42
    :goto_0
    return-void
.end method

.method public static turnOnBle(Landroid/content/Context;I)V
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "turnOnBle: ***********: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isBluetoothExist(Landroid/content/Context;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    xor-int/lit8 v1, v1, 0x1

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "ServerDiscoverUtil"

    .line 25
    .line 26
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isBluetoothExist(Landroid/content/Context;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    sget-wide v2, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mLastRequestTime:J

    .line 41
    .line 42
    sub-long v2, v0, v2

    .line 43
    .line 44
    const-wide/16 v4, 0x1388

    .line 45
    .line 46
    cmp-long v6, v2, v4

    .line 47
    .line 48
    if-gez v6, :cond_1

    .line 49
    .line 50
    return-void

    .line 51
    :cond_1
    sput-wide v0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mLastRequestTime:J

    .line 52
    .line 53
    new-instance v0, Landroid/content/Intent;

    .line 54
    .line 55
    const-string v1, "android.bluetooth.adapter.action.REQUEST_ENABLE"

    .line 56
    .line 57
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const-string v1, "android.bluetooth.adapter.action.REQUEST_DISCOVERABLE"

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 63
    .line 64
    .line 65
    const-string v1, "android.bluetooth.adapter.extra.DISCOVERABLE_DURATION"

    .line 66
    .line 67
    const/16 v2, 0xfa

    .line 68
    .line 69
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 70
    .line 71
    .line 72
    const-string v1, "ACTION_TYPE"

    .line 73
    .line 74
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 75
    .line 76
    .line 77
    check-cast p0, Landroid/app/Activity;

    .line 78
    .line 79
    const/16 p1, 0x522

    .line 80
    .line 81
    invoke-virtual {p0, v0, p1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public static turnOnBluetooth(Landroid/content/Context;I)V
    .locals 7

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isBluetoothExist(Landroid/content/Context;)Z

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
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    sget-wide v2, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mLastRequestTime:J

    .line 13
    .line 14
    sub-long v2, v0, v2

    .line 15
    .line 16
    const-wide/16 v4, 0x1388

    .line 17
    .line 18
    cmp-long v6, v2, v4

    .line 19
    .line 20
    if-gez v6, :cond_1

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    sput-wide v0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mLastRequestTime:J

    .line 24
    .line 25
    new-instance v0, Landroid/content/Intent;

    .line 26
    .line 27
    const-string v1, "android.bluetooth.adapter.action.REQUEST_ENABLE"

    .line 28
    .line 29
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v1, "android.bluetooth.adapter.action.REQUEST_DISCOVERABLE"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 35
    .line 36
    .line 37
    const-string v1, "android.bluetooth.adapter.extra.DISCOVERABLE_DURATION"

    .line 38
    .line 39
    const/16 v2, 0xfa

    .line 40
    .line 41
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 42
    .line 43
    .line 44
    const-string v1, "ACTION_TYPE"

    .line 45
    .line 46
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 47
    .line 48
    .line 49
    check-cast p0, Landroid/app/Activity;

    .line 50
    .line 51
    const/16 p1, 0x521

    .line 52
    .line 53
    invoke-virtual {p0, v0, p1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public static turnOnGps(Landroid/content/Context;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "android.settings.LOCATION_SOURCE_SETTINGS"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p0, Landroid/app/Activity;

    .line 9
    .line 10
    const/16 v1, 0x523

    .line 11
    .line 12
    invoke-virtual {p0, v0, v1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public checkIsScanning()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mSearchWifiThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->isScanning()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mSearchBtThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->isScanning()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    :cond_1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mSearchBleThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;

    .line 22
    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->isScanning()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    :cond_2
    const/4 v0, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_3
    const/4 v0, 0x0

    .line 34
    :goto_0
    return v0
.end method

.method public getRxPermissions()Lp9/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mRxPermissions:Lp9/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public invalidDatas()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mActivity:Landroid/app/Activity;

    .line 3
    .line 4
    return-void
.end method

.method public isValid()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mActivity:Landroid/app/Activity;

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

.method public onBleActivityResult(IILandroid/content/Intent;)Z
    .locals 3

    .line 1
    const/16 v0, 0x522

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne p1, v0, :cond_7

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    const-string v0, "ACTION_TYPE"

    .line 10
    .line 11
    invoke-virtual {p3, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p3, 0x1

    .line 17
    :goto_0
    const/16 v0, 0xfa

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    if-eq p2, v0, :cond_2

    .line 21
    .line 22
    if-ne p3, p1, :cond_1

    .line 23
    .line 24
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mScanCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 25
    .line 26
    if-eqz p1, :cond_7

    .line 27
    .line 28
    invoke-interface {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onCancel()V

    .line 29
    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_1
    if-ne p3, v2, :cond_7

    .line 33
    .line 34
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mDeviceOnCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$DeviceOnCallback;

    .line 35
    .line 36
    if-eqz p1, :cond_7

    .line 37
    .line 38
    invoke-interface {p1, v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$DeviceOnCallback;->callback(Z)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    if-ne p3, p1, :cond_5

    .line 43
    .line 44
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 45
    .line 46
    const/16 p3, 0x17

    .line 47
    .line 48
    if-lt p2, p3, :cond_4

    .line 49
    .line 50
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->onBtPermissionListener:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;

    .line 51
    .line 52
    if-eqz p2, :cond_3

    .line 53
    .line 54
    invoke-interface {p2}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;->onRequestBtPermissionBefore()V

    .line 55
    .line 56
    .line 57
    :cond_3
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mRxPermissions:Lp9/b;

    .line 58
    .line 59
    const-string p3, "android.permission.BLUETOOTH"

    .line 60
    .line 61
    const-string v0, "android.permission.BLUETOOTH_ADMIN"

    .line 62
    .line 63
    const-string v1, "android.permission.ACCESS_FINE_LOCATION"

    .line 64
    .line 65
    filled-new-array {v1, p3, v0}, [Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    invoke-virtual {p2, p3}, Lp9/b;->n([Ljava/lang/String;)Lja/B;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    new-instance p3, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$4;

    .line 74
    .line 75
    invoke-direct {p3, p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$4;-><init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p2, p3}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mSearchBleThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;

    .line 83
    .line 84
    if-eqz p2, :cond_6

    .line 85
    .line 86
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->startDiscovery()V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_5
    if-ne p3, v2, :cond_6

    .line 91
    .line 92
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mDeviceOnCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$DeviceOnCallback;

    .line 93
    .line 94
    if-eqz p2, :cond_6

    .line 95
    .line 96
    invoke-interface {p2, p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$DeviceOnCallback;->callback(Z)V

    .line 97
    .line 98
    .line 99
    :cond_6
    :goto_1
    return p1

    .line 100
    :cond_7
    :goto_2
    return v1
.end method

.method public onBluetoothActivityResult(IILandroid/content/Intent;)Z
    .locals 3

    .line 1
    const/16 v0, 0x521

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne p1, v0, :cond_5

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    const-string v0, "ACTION_TYPE"

    .line 10
    .line 11
    invoke-virtual {p3, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p3, 0x1

    .line 17
    :goto_0
    const/16 v0, 0xfa

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    if-eq p2, v0, :cond_2

    .line 21
    .line 22
    if-ne p3, p1, :cond_1

    .line 23
    .line 24
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mScanCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 25
    .line 26
    if-eqz p1, :cond_5

    .line 27
    .line 28
    invoke-interface {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onCancel()V

    .line 29
    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_1
    if-ne p3, v2, :cond_5

    .line 33
    .line 34
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mDeviceOnCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$DeviceOnCallback;

    .line 35
    .line 36
    if-eqz p1, :cond_5

    .line 37
    .line 38
    invoke-interface {p1, v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$DeviceOnCallback;->callback(Z)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    if-ne p3, p1, :cond_3

    .line 43
    .line 44
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mSearchBtThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    .line 45
    .line 46
    if-eqz p2, :cond_4

    .line 47
    .line 48
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->startDiscovery()V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    if-ne p3, v2, :cond_4

    .line 53
    .line 54
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mDeviceOnCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$DeviceOnCallback;

    .line 55
    .line 56
    if-eqz p2, :cond_4

    .line 57
    .line 58
    invoke-interface {p2, p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$DeviceOnCallback;->callback(Z)V

    .line 59
    .line 60
    .line 61
    :cond_4
    :goto_1
    return p1

    .line 62
    :cond_5
    :goto_2
    return v1
.end method

.method public onGpsActivityResult(IILandroid/content/Intent;)Z
    .locals 0

    .line 1
    const/16 p3, 0x523

    .line 2
    .line 3
    if-ne p1, p3, :cond_2

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mScanCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 8
    .line 9
    if-eqz p1, :cond_2

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onCancel()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mSearchBleThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->startDiscovery()V

    .line 20
    .line 21
    .line 22
    :cond_1
    const/4 p1, 0x1

    .line 23
    return p1

    .line 24
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 25
    return p1
.end method

.method public registerDeviceOnCallBack(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$DeviceOnCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mDeviceOnCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$DeviceOnCallback;

    .line 2
    .line 3
    return-void
.end method

.method public reset()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mSearchWifiThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;->cancelThread()V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mSearchWifiThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mSearchBtThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->cancelThread()V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mSearchBtThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    .line 19
    .line 20
    :cond_1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mSearchBleThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;->cancelThread()V

    .line 25
    .line 26
    .line 27
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mSearchBleThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;

    .line 28
    .line 29
    :cond_2
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mScanCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->scanIndex:I

    .line 33
    .line 34
    return-void
.end method

.method public setActivity(Landroid/app/Activity;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mActivity:Landroid/app/Activity;

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->init()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-object p0
.end method

.method public setOnBtPermissionListener(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->onBtPermissionListener:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;

    .line 2
    .line 3
    return-void
.end method

.method public startBleThread()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mScanCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mActivity:Landroid/app/Activity;

    .line 9
    .line 10
    new-instance v2, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$3;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$3;-><init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, p0, v1, v2}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;-><init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;Landroid/content/Context;Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mSearchBleThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBleThread;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public startBtThread()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mScanCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mActivity:Landroid/app/Activity;

    .line 9
    .line 10
    new-instance v2, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$2;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$2;-><init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, p0, v1, v2}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;-><init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;Landroid/content/Context;Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mSearchBtThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public startScanAll(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->checkIsScanning()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->stopScan()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mScanCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onStart()V

    .line 15
    .line 16
    .line 17
    :cond_1
    const/4 p1, 0x0

    .line 18
    iput p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->scanIndex:I

    .line 19
    .line 20
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->startNextScan()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public startWifiThread()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mScanCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mActivity:Landroid/app/Activity;

    .line 9
    .line 10
    new-instance v2, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$1;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$1;-><init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, p0, v1, v2}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;-><init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;Landroid/content/Context;Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mSearchWifiThread:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchWifiThread;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public stopScan()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mScanCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onCancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->mScanCallBack:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->reset()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
