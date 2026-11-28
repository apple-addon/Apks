.class public final Lcom/hiby/uatlib/UATlibService;
.super Landroid/app/Service;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/uatlib/UATlibService$ConnectThread;,
        Lcom/hiby/uatlib/UATlibService$IncomingHandler;,
        Lcom/hiby/uatlib/UATlibService$LocalBinder;,
        Lcom/hiby/uatlib/UATlibService$BTMassage;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "UATlibService"

.field private static final UATlibDataUUID:Ljava/util/UUID;

.field private static final UATlibUUID:Ljava/util/UUID;

.field private static instance:Lcom/hiby/uatlib/UATlibService;

.field private static final mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;


# instance fields
.field final bluetoothReceiver:Landroid/content/BroadcastReceiver;

.field private connThread:Lcom/hiby/uatlib/UATlibService$ConnectThread;

.field private currentCmdSocket:Landroid/bluetooth/BluetoothSocket;

.field private currentDataSocket:Landroid/bluetooth/BluetoothSocket;

.field private final mBinder:Landroid/os/IBinder;

.field mProfileListener:Landroid/bluetooth/BluetoothProfile$ServiceListener;

.field private final messageHandler:Lcom/hiby/uatlib/UATlibService$IncomingHandler;

.field private uatlib:Lcom/hiby/uatlib/UATlib;

.field private uatlibSocket:Lcom/hiby/uatlib/UATlibSocket;

.field private useDataSocket:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "00000000-deca-fade-deca-deafdecacaee"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hiby/uatlib/UATlibService;->UATlibUUID:Ljava/util/UUID;

    .line 8
    .line 9
    const-string v0, "00000000-deca-fade-deca-deafdecacade"

    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/hiby/uatlib/UATlibService;->UATlibDataUUID:Ljava/util/UUID;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    sput-object v0, Lcom/hiby/uatlib/UATlibService;->instance:Lcom/hiby/uatlib/UATlibService;

    .line 19
    .line 20
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Lcom/hiby/uatlib/UATlibService;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 25
    .line 26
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
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibService;->connThread:Lcom/hiby/uatlib/UATlibService$ConnectThread;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibService;->uatlibSocket:Lcom/hiby/uatlib/UATlibSocket;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibService;->currentCmdSocket:Landroid/bluetooth/BluetoothSocket;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibService;->currentDataSocket:Landroid/bluetooth/BluetoothSocket;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    iput-boolean v1, p0, Lcom/hiby/uatlib/UATlibService;->useDataSocket:Z

    .line 15
    .line 16
    new-instance v1, Lcom/hiby/uatlib/UATlibService$IncomingHandler;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/hiby/uatlib/UATlibService$IncomingHandler;-><init>(Lcom/hiby/uatlib/UATlibService;)V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lcom/hiby/uatlib/UATlibService;->messageHandler:Lcom/hiby/uatlib/UATlibService$IncomingHandler;

    .line 22
    .line 23
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibService;->uatlib:Lcom/hiby/uatlib/UATlib;

    .line 24
    .line 25
    new-instance v0, Lcom/hiby/uatlib/UATlibService$1;

    .line 26
    .line 27
    invoke-direct {v0, p0}, Lcom/hiby/uatlib/UATlibService$1;-><init>(Lcom/hiby/uatlib/UATlibService;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibService;->mProfileListener:Landroid/bluetooth/BluetoothProfile$ServiceListener;

    .line 31
    .line 32
    new-instance v0, Lcom/hiby/uatlib/UATlibService$LocalBinder;

    .line 33
    .line 34
    invoke-direct {v0, p0}, Lcom/hiby/uatlib/UATlibService$LocalBinder;-><init>(Lcom/hiby/uatlib/UATlibService;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibService;->mBinder:Landroid/os/IBinder;

    .line 38
    .line 39
    new-instance v0, Lcom/hiby/uatlib/UATlibService$2;

    .line 40
    .line 41
    invoke-direct {v0, p0}, Lcom/hiby/uatlib/UATlibService$2;-><init>(Lcom/hiby/uatlib/UATlibService;)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibService;->bluetoothReceiver:Landroid/content/BroadcastReceiver;

    .line 45
    .line 46
    return-void
.end method

.method public static synthetic access$000()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlibService;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$100(Lcom/hiby/uatlib/UATlibService;Landroid/bluetooth/BluetoothDevice;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/uatlib/UATlibService;->connectDeviceNoWait(Landroid/bluetooth/BluetoothDevice;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$1000(Lcom/hiby/uatlib/UATlibService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/hiby/uatlib/UATlibService;->useDataSocket:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1100()Ljava/util/UUID;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlibService;->UATlibDataUUID:Ljava/util/UUID;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1200(Lcom/hiby/uatlib/UATlibService;Landroid/bluetooth/BluetoothSocket;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/uatlib/UATlibService;->checkSignature(Landroid/bluetooth/BluetoothSocket;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$200()Landroid/bluetooth/BluetoothAdapter;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlibService;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$300()Lcom/hiby/uatlib/UATlibService;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlibService;->instance:Lcom/hiby/uatlib/UATlibService;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$400(Lcom/hiby/uatlib/UATlibService;Landroid/bluetooth/BluetoothDevice;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/uatlib/UATlibService;->startConnThread(Landroid/bluetooth/BluetoothDevice;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/hiby/uatlib/UATlibService;)Landroid/bluetooth/BluetoothSocket;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/uatlib/UATlibService;->currentCmdSocket:Landroid/bluetooth/BluetoothSocket;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$502(Lcom/hiby/uatlib/UATlibService;Landroid/bluetooth/BluetoothSocket;)Landroid/bluetooth/BluetoothSocket;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/uatlib/UATlibService;->currentCmdSocket:Landroid/bluetooth/BluetoothSocket;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$600(Lcom/hiby/uatlib/UATlibService;)Landroid/bluetooth/BluetoothSocket;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/uatlib/UATlibService;->currentDataSocket:Landroid/bluetooth/BluetoothSocket;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$602(Lcom/hiby/uatlib/UATlibService;Landroid/bluetooth/BluetoothSocket;)Landroid/bluetooth/BluetoothSocket;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/uatlib/UATlibService;->currentDataSocket:Landroid/bluetooth/BluetoothSocket;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$700(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlibSocket;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/uatlib/UATlibService;->uatlibSocket:Lcom/hiby/uatlib/UATlibSocket;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$702(Lcom/hiby/uatlib/UATlibService;Lcom/hiby/uatlib/UATlibSocket;)Lcom/hiby/uatlib/UATlibSocket;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/uatlib/UATlibService;->uatlibSocket:Lcom/hiby/uatlib/UATlibSocket;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$800(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlib;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/uatlib/UATlibService;->uatlib:Lcom/hiby/uatlib/UATlib;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$900()Ljava/util/UUID;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlibService;->UATlibUUID:Ljava/util/UUID;

    .line 2
    .line 3
    return-object v0
.end method

.method private checkSignature(Landroid/bluetooth/BluetoothSocket;)Z
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothSocket;->getInputStream()Ljava/io/InputStream;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothSocket;->getOutputStream()Ljava/io/OutputStream;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 7
    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    :cond_0
    :try_start_1
    invoke-virtual {v1}, Ljava/io/InputStream;->available()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-lez p1, :cond_1

    .line 18
    .line 19
    new-array p1, p1, [B

    .line 20
    .line 21
    invoke-virtual {v1, p1}, Ljava/io/InputStream;->read([B)I

    .line 22
    .line 23
    .line 24
    sget-object p1, Lcom/hiby/uatlib/UATlibService;->TAG:Ljava/lang/String;

    .line 25
    .line 26
    const-string v1, "Got Garbage!"

    .line 27
    .line 28
    invoke-static {p1, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catch_0
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 35
    .line 36
    .line 37
    move-result-wide v4

    .line 38
    sub-long/2addr v4, v2

    .line 39
    const-wide/16 v6, 0x1f4

    .line 40
    .line 41
    cmp-long p1, v4, v6

    .line 42
    .line 43
    if-lez p1, :cond_0

    .line 44
    .line 45
    sget-object p1, Lcom/hiby/uatlib/UATlibService;->TAG:Ljava/lang/String;

    .line 46
    .line 47
    const-string v1, "Check Garbage timeout!"

    .line 48
    .line 49
    invoke-static {p1, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 50
    .line 51
    .line 52
    :goto_0
    sget-object p1, Lcom/hiby/uatlib/UATlibService;->TAG:Ljava/lang/String;

    .line 53
    .line 54
    new-instance v0, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v1, "Check Garbage "

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v1, "success"

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    const/4 p1, 0x1

    .line 77
    return p1

    .line 78
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 79
    .line 80
    .line 81
    return v0

    .line 82
    :catch_1
    move-exception v1

    .line 83
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 84
    .line 85
    .line 86
    :try_start_2
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothSocket;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :catch_2
    move-exception p1

    .line 91
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 92
    .line 93
    .line 94
    :goto_2
    return v0
.end method

.method private connectDeviceNoWait(Landroid/bluetooth/BluetoothDevice;)Z
    .locals 8

    .line 1
    const-string v0, "connect:"

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/uatlib/UATlibService$BTMassage;->START_TRY_RFCOMM:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 4
    .line 5
    invoke-virtual {p0, v1, p1}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :try_start_0
    sget-object v2, Lcom/hiby/uatlib/UATlibService;->UATlibUUID:Ljava/util/UUID;

    .line 10
    .line 11
    invoke-virtual {p1, v2}, Landroid/bluetooth/BluetoothDevice;->createRfcommSocketToServiceRecord(Ljava/util/UUID;)Landroid/bluetooth/BluetoothSocket;

    .line 12
    .line 13
    .line 14
    move-result-object v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_4

    .line 15
    iget-boolean v3, p0, Lcom/hiby/uatlib/UATlibService;->useDataSocket:Z

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    :try_start_1
    sget-object v3, Lcom/hiby/uatlib/UATlibService;->UATlibDataUUID:Ljava/util/UUID;

    .line 21
    .line 22
    invoke-virtual {p1, v3}, Landroid/bluetooth/BluetoothDevice;->createRfcommSocketToServiceRecord(Ljava/util/UUID;)Landroid/bluetooth/BluetoothSocket;

    .line 23
    .line 24
    .line 25
    move-result-object v3
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 26
    goto :goto_0

    .line 27
    :catch_0
    move-exception v3

    .line 28
    invoke-virtual {v3}, Ljava/lang/Throwable;->printStackTrace()V

    .line 29
    .line 30
    .line 31
    sget-object v5, Lcom/hiby/uatlib/UATlibService;->TAG:Ljava/lang/String;

    .line 32
    .line 33
    new-instance v6, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v7, "createRfcommSocketToServiceRecord data:"

    .line 39
    .line 40
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-static {v5, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    :cond_0
    move-object v3, v4

    .line 58
    :goto_0
    if-eqz v2, :cond_6

    .line 59
    .line 60
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 61
    .line 62
    const/16 v6, 0x1f

    .line 63
    .line 64
    if-lt v5, v6, :cond_1

    .line 65
    .line 66
    const-string v5, "android.permission.BLUETOOTH_SCAN"

    .line 67
    .line 68
    invoke-static {p0, v5}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-nez v5, :cond_2

    .line 73
    .line 74
    :cond_1
    sget-object v5, Lcom/hiby/uatlib/UATlibService;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 75
    .line 76
    invoke-virtual {v5}, Landroid/bluetooth/BluetoothAdapter;->cancelDiscovery()Z

    .line 77
    .line 78
    .line 79
    :cond_2
    :try_start_2
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothSocket;->connect()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    .line 80
    .line 81
    .line 82
    if-eqz v3, :cond_3

    .line 83
    .line 84
    :try_start_3
    invoke-virtual {v3}, Landroid/bluetooth/BluetoothSocket;->connect()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :catch_1
    move-exception v3

    .line 89
    invoke-virtual {v3}, Ljava/lang/Throwable;->printStackTrace()V

    .line 90
    .line 91
    .line 92
    sget-object v5, Lcom/hiby/uatlib/UATlibService;->TAG:Ljava/lang/String;

    .line 93
    .line 94
    new-instance v6, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-static {v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 114
    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_3
    :goto_1
    move-object v4, v3

    .line 118
    :goto_2
    invoke-direct {p0, v2}, Lcom/hiby/uatlib/UATlibService;->checkSignature(Landroid/bluetooth/BluetoothSocket;)Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_5

    .line 123
    .line 124
    new-instance v0, Lcom/hiby/uatlib/UATlibSocket;

    .line 125
    .line 126
    invoke-direct {v0, v2, v4}, Lcom/hiby/uatlib/UATlibSocket;-><init>(Landroid/bluetooth/BluetoothSocket;Landroid/bluetooth/BluetoothSocket;)V

    .line 127
    .line 128
    .line 129
    iget-object v1, p0, Lcom/hiby/uatlib/UATlibService;->currentCmdSocket:Landroid/bluetooth/BluetoothSocket;

    .line 130
    .line 131
    if-eqz v1, :cond_4

    .line 132
    .line 133
    sget-object v2, Lcom/hiby/uatlib/UATlibService$BTMassage;->DEVICE_DISCONNECTED:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 134
    .line 135
    invoke-virtual {v1}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-virtual {p0, v2, v1}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_4
    sget-object v1, Lcom/hiby/uatlib/UATlibService$BTMassage;->DEVICE_CONNECTED:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 143
    .line 144
    invoke-virtual {p0, v1, v0}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    sget-object v0, Lcom/hiby/uatlib/UATlibService$BTMassage;->END_TRY_RFCOMM:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 148
    .line 149
    invoke-virtual {p0, v0, p1}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    const/4 p1, 0x1

    .line 153
    return p1

    .line 154
    :cond_5
    sget-object v0, Lcom/hiby/uatlib/UATlibService$BTMassage;->END_TRY_RFCOMM:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 155
    .line 156
    invoke-virtual {p0, v0, p1}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    return v1

    .line 160
    :catch_2
    move-exception v3

    .line 161
    invoke-virtual {v3}, Ljava/lang/Throwable;->printStackTrace()V

    .line 162
    .line 163
    .line 164
    sget-object v4, Lcom/hiby/uatlib/UATlibService;->TAG:Ljava/lang/String;

    .line 165
    .line 166
    new-instance v5, Ljava/lang/StringBuilder;

    .line 167
    .line 168
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 186
    .line 187
    .line 188
    :try_start_4
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothSocket;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 189
    .line 190
    .line 191
    goto :goto_3

    .line 192
    :catch_3
    move-exception v0

    .line 193
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 194
    .line 195
    .line 196
    sget-object v2, Lcom/hiby/uatlib/UATlibService;->TAG:Ljava/lang/String;

    .line 197
    .line 198
    new-instance v3, Ljava/lang/StringBuilder;

    .line 199
    .line 200
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 201
    .line 202
    .line 203
    const-string v4, "close:"

    .line 204
    .line 205
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 220
    .line 221
    .line 222
    :goto_3
    sget-object v0, Lcom/hiby/uatlib/UATlibService$BTMassage;->END_TRY_RFCOMM:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 223
    .line 224
    invoke-virtual {p0, v0, p1}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    return v1

    .line 228
    :cond_6
    sget-object v0, Lcom/hiby/uatlib/UATlibService$BTMassage;->END_TRY_RFCOMM:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 229
    .line 230
    invoke-virtual {p0, v0, p1}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    return v1

    .line 234
    :catch_4
    move-exception v0

    .line 235
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 236
    .line 237
    .line 238
    sget-object v2, Lcom/hiby/uatlib/UATlibService$BTMassage;->END_TRY_RFCOMM:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 239
    .line 240
    invoke-virtual {p0, v2, p1}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    sget-object p1, Lcom/hiby/uatlib/UATlibService;->TAG:Ljava/lang/String;

    .line 244
    .line 245
    new-instance v2, Ljava/lang/StringBuilder;

    .line 246
    .line 247
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 248
    .line 249
    .line 250
    const-string v3, "createRfcommSocketToServiceRecord:"

    .line 251
    .line 252
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 267
    .line 268
    .line 269
    return v1
.end method

.method private registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V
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
    const/4 v0, 0x2

    .line 8
    invoke-static {p1, p2, p3, v0}, Lcom/android/billingclient/api/F1;->a(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1, p2, p3}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    :goto_0
    return-void
.end method

.method private startConnThread(Landroid/bluetooth/BluetoothDevice;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/hiby/uatlib/UATlibService;->stopConnThread()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/hiby/uatlib/UATlibService$ConnectThread;

    .line 5
    .line 6
    invoke-direct {v0, p0, p1}, Lcom/hiby/uatlib/UATlibService$ConnectThread;-><init>(Lcom/hiby/uatlib/UATlibService;Landroid/bluetooth/BluetoothDevice;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibService;->connThread:Lcom/hiby/uatlib/UATlibService$ConnectThread;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private stopConnThread()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService;->connThread:Lcom/hiby/uatlib/UATlibService$ConnectThread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/hiby/uatlib/UATlibService$ConnectThread;->cancel()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibService;->connThread:Lcom/hiby/uatlib/UATlibService$ConnectThread;

    .line 10
    .line 11
    :cond_0
    return-void
.end method


# virtual methods
.method public disconnectDevice()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService;->uatlibSocket:Lcom/hiby/uatlib/UATlibSocket;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService;->currentDataSocket:Landroid/bluetooth/BluetoothSocket;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iput-object v1, p0, Lcom/hiby/uatlib/UATlibService;->currentDataSocket:Landroid/bluetooth/BluetoothSocket;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService;->currentCmdSocket:Landroid/bluetooth/BluetoothSocket;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    sget-object v2, Lcom/hiby/uatlib/UATlibService$BTMassage;->DEVICE_DISCONNECTED:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p0, v2, v0}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lcom/hiby/uatlib/UATlibService;->currentCmdSocket:Landroid/bluetooth/BluetoothSocket;

    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService;->mBinder:Landroid/os/IBinder;

    .line 2
    .line 3
    return-object p1
.end method

.method public onCreate()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/content/IntentFilter;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v1, "android.bluetooth.device.action.ACL_DISCONNECT_REQUESTED"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "android.bluetooth.device.action.ACL_CONNECTED"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v1, "android.bluetooth.device.action.ACL_DISCONNECTED"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v1, "android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED"

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v1, "android.bluetooth.adapter.action.STATE_CHANGED"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lcom/hiby/uatlib/UATlibService;->bluetoothReceiver:Landroid/content/BroadcastReceiver;

    .line 35
    .line 36
    invoke-direct {p0, p0, v1, v0}, Lcom/hiby/uatlib/UATlibService;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 37
    .line 38
    .line 39
    sget-object v0, Lcom/hiby/uatlib/UATlibService;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    iget-object v1, p0, Lcom/hiby/uatlib/UATlibService;->mProfileListener:Landroid/bluetooth/BluetoothProfile$ServiceListener;

    .line 44
    .line 45
    const/4 v2, 0x2

    .line 46
    invoke-virtual {v0, p0, v1, v2}, Landroid/bluetooth/BluetoothAdapter;->getProfileProxy(Landroid/content/Context;Landroid/bluetooth/BluetoothProfile$ServiceListener;I)Z

    .line 47
    .line 48
    .line 49
    :cond_0
    sput-object p0, Lcom/hiby/uatlib/UATlibService;->instance:Lcom/hiby/uatlib/UATlibService;

    .line 50
    .line 51
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->getInstance()Lcom/hiby/uatlib/UATlib;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibService;->uatlib:Lcom/hiby/uatlib/UATlib;

    .line 56
    .line 57
    sget-object v0, Lcom/hiby/uatlib/UATlibService;->TAG:Ljava/lang/String;

    .line 58
    .line 59
    const-string v1, "Service start"

    .line 60
    .line 61
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService;->bluetoothReceiver:Landroid/content/BroadcastReceiver;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/hiby/uatlib/UATlibService;->TAG:Ljava/lang/String;

    .line 10
    .line 11
    const-string v1, "Service stop"

    .line 12
    .line 13
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 0

    const/4 p1, 0x1

    return p1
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

.method public sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V
    .locals 1

    .line 1
    new-instance v0, Landroid/os/Message;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, v0, Landroid/os/Message;->what:I

    .line 11
    .line 12
    instance-of p1, p2, Landroid/os/Bundle;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    check-cast p2, Landroid/os/Bundle;

    .line 17
    .line 18
    invoke-virtual {v0, p2}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iput-object p2, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 23
    .line 24
    :goto_0
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService;->messageHandler:Lcom/hiby/uatlib/UATlibService$IncomingHandler;

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method
