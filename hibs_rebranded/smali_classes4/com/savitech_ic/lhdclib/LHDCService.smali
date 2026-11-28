.class public final Lcom/savitech_ic/lhdclib/LHDCService;
.super Landroid/app/Service;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;,
        Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;,
        Lcom/savitech_ic/lhdclib/LHDCService$LocalBinder;,
        Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;
    }
.end annotation


# static fields
.field private static final AppleUUID:Ljava/util/UUID;

.field private static final TAG:Ljava/lang/String; = "LHDCService"

.field private static final mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

.field private static self:Lcom/savitech_ic/lhdclib/LHDCService;


# instance fields
.field final bluetoothReceiver:Landroid/content/BroadcastReceiver;

.field private connThread:Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;

.field private currentSocket:Landroid/bluetooth/BluetoothSocket;

.field private firmwareUpgradeing:Z

.field private lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

.field private final mBinder:Landroid/os/IBinder;

.field mProfileListener:Landroid/bluetooth/BluetoothProfile$ServiceListener;

.field private final messageHandler:Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "00000000-deca-fade-deca-deafdecacaff"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCService;->AppleUUID:Ljava/util/UUID;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCService;->self:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 11
    .line 12
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lcom/savitech_ic/lhdclib/LHDCService;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 17
    .line 18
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
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->connThread:Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->currentSocket:Landroid/bluetooth/BluetoothSocket;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->firmwareUpgradeing:Z

    .line 11
    .line 12
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;-><init>(Lcom/savitech_ic/lhdclib/LHDCService;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->messageHandler:Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;

    .line 18
    .line 19
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCService$1;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lcom/savitech_ic/lhdclib/LHDCService$1;-><init>(Lcom/savitech_ic/lhdclib/LHDCService;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->mProfileListener:Landroid/bluetooth/BluetoothProfile$ServiceListener;

    .line 25
    .line 26
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCService$LocalBinder;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lcom/savitech_ic/lhdclib/LHDCService$LocalBinder;-><init>(Lcom/savitech_ic/lhdclib/LHDCService;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->mBinder:Landroid/os/IBinder;

    .line 32
    .line 33
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCService$2;

    .line 34
    .line 35
    invoke-direct {v0, p0}, Lcom/savitech_ic/lhdclib/LHDCService$2;-><init>(Lcom/savitech_ic/lhdclib/LHDCService;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->bluetoothReceiver:Landroid/content/BroadcastReceiver;

    .line 39
    .line 40
    return-void
.end method

.method public static synthetic access$000()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCService;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$100(Lcom/savitech_ic/lhdclib/LHDCService;Landroid/bluetooth/BluetoothDevice;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/savitech_ic/lhdclib/LHDCService;->connectDeviceNoWait(Landroid/bluetooth/BluetoothDevice;)Z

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
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCService;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$300(Lcom/savitech_ic/lhdclib/LHDCService;)Landroid/bluetooth/BluetoothSocket;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->currentSocket:Landroid/bluetooth/BluetoothSocket;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$302(Lcom/savitech_ic/lhdclib/LHDCService;Landroid/bluetooth/BluetoothSocket;)Landroid/bluetooth/BluetoothSocket;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService;->currentSocket:Landroid/bluetooth/BluetoothSocket;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$400(Lcom/savitech_ic/lhdclib/LHDCService;)Lcom/savitech_ic/lhdclib/LHDCLib;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/savitech_ic/lhdclib/LHDCService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->firmwareUpgradeing:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$502(Lcom/savitech_ic/lhdclib/LHDCService;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/savitech_ic/lhdclib/LHDCService;->firmwareUpgradeing:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$600(Lcom/savitech_ic/lhdclib/LHDCService;Landroid/bluetooth/BluetoothDevice;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/savitech_ic/lhdclib/LHDCService;->startConnThread(Landroid/bluetooth/BluetoothDevice;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700()Lcom/savitech_ic/lhdclib/LHDCService;
    .locals 1

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCService;->self:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$800()Ljava/util/UUID;
    .locals 1

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCService;->AppleUUID:Ljava/util/UUID;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$900(Lcom/savitech_ic/lhdclib/LHDCService;Landroid/bluetooth/BluetoothSocket;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/savitech_ic/lhdclib/LHDCService;->checkSignature(Landroid/bluetooth/BluetoothSocket;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private checkSignature(Landroid/bluetooth/BluetoothSocket;)Z
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x6

    .line 3
    new-array v2, v1, [B

    .line 4
    .line 5
    fill-array-data v2, :array_0

    .line 6
    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothSocket;->getInputStream()Ljava/io/InputStream;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothSocket;->getOutputStream()Ljava/io/OutputStream;

    .line 13
    .line 14
    .line 15
    move-result-object v4
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3

    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide v5

    .line 20
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 21
    .line 22
    .line 23
    move-result-wide v7

    .line 24
    sub-long/2addr v7, v5

    .line 25
    const-wide/16 v9, 0x7d0

    .line 26
    .line 27
    const/4 v11, 0x1

    .line 28
    cmp-long v12, v7, v9

    .line 29
    .line 30
    if-lez v12, :cond_1

    .line 31
    .line 32
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCService;->TAG:Ljava/lang/String;

    .line 33
    .line 34
    const-string v2, "Signature check time out!"

    .line 35
    .line 36
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    :try_start_1
    invoke-virtual {v3}, Ljava/io/InputStream;->available()I

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    if-gez v7, :cond_2

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    if-lez v7, :cond_0

    .line 48
    .line 49
    new-array v7, v1, [B

    .line 50
    .line 51
    invoke-virtual {v3, v7}, Ljava/io/InputStream;->read([B)I

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    if-eq v8, v1, :cond_3

    .line 56
    .line 57
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCService;->TAG:Ljava/lang/String;

    .line 58
    .line 59
    const-string v2, "Signature data length error!"

    .line 60
    .line 61
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :catch_0
    move-exception v1

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    invoke-static {v7, v2}, Ljava/util/Arrays;->equals([B[B)Z

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    if-eqz v7, :cond_0

    .line 72
    .line 73
    new-array v1, v1, [B

    .line 74
    .line 75
    fill-array-data v1, :array_1

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4, v1}, Ljava/io/OutputStream;->write([B)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 79
    .line 80
    .line 81
    const/4 v1, 0x1

    .line 82
    goto :goto_2

    .line 83
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 84
    .line 85
    .line 86
    :goto_1
    const/4 v1, 0x0

    .line 87
    :goto_2
    if-ne v1, v11, :cond_7

    .line 88
    .line 89
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 90
    .line 91
    .line 92
    move-result-wide v4

    .line 93
    :cond_4
    :try_start_2
    invoke-virtual {v3}, Ljava/io/InputStream;->available()I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-lez p1, :cond_5

    .line 98
    .line 99
    new-array p1, p1, [B

    .line 100
    .line 101
    invoke-virtual {v3, p1}, Ljava/io/InputStream;->read([B)I

    .line 102
    .line 103
    .line 104
    sget-object p1, Lcom/savitech_ic/lhdclib/LHDCService;->TAG:Ljava/lang/String;

    .line 105
    .line 106
    const-string v2, "Got Garbage!"

    .line 107
    .line 108
    invoke-static {p1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 109
    .line 110
    .line 111
    goto :goto_3

    .line 112
    :catch_1
    move-exception p1

    .line 113
    goto :goto_5

    .line 114
    :cond_5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 115
    .line 116
    .line 117
    move-result-wide v6

    .line 118
    sub-long/2addr v6, v4

    .line 119
    const-wide/16 v8, 0x1f4

    .line 120
    .line 121
    cmp-long p1, v6, v8

    .line 122
    .line 123
    if-lez p1, :cond_4

    .line 124
    .line 125
    sget-object p1, Lcom/savitech_ic/lhdclib/LHDCService;->TAG:Ljava/lang/String;

    .line 126
    .line 127
    const-string v2, "Check Garbage timeout!"

    .line 128
    .line 129
    invoke-static {p1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 130
    .line 131
    .line 132
    :goto_3
    sget-object p1, Lcom/savitech_ic/lhdclib/LHDCService;->TAG:Ljava/lang/String;

    .line 133
    .line 134
    new-instance v0, Ljava/lang/StringBuilder;

    .line 135
    .line 136
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 137
    .line 138
    .line 139
    const-string v2, "Signature check "

    .line 140
    .line 141
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    if-eqz v1, :cond_6

    .line 145
    .line 146
    const-string v2, "success"

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_6
    const-string v2, "fail"

    .line 150
    .line 151
    :goto_4
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 159
    .line 160
    .line 161
    return v1

    .line 162
    :goto_5
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 163
    .line 164
    .line 165
    return v0

    .line 166
    :cond_7
    :try_start_3
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothSocket;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    .line 167
    .line 168
    .line 169
    goto :goto_6

    .line 170
    :catch_2
    move-exception p1

    .line 171
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 172
    .line 173
    .line 174
    :goto_6
    return v0

    .line 175
    :catch_3
    move-exception v1

    .line 176
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 177
    .line 178
    .line 179
    :try_start_4
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothSocket;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_4

    .line 180
    .line 181
    .line 182
    goto :goto_7

    .line 183
    :catch_4
    move-exception p1

    .line 184
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 185
    .line 186
    .line 187
    :goto_7
    return v0

    .line 188
    nop

    .line 189
    :array_0
    .array-data 1
        -0x1t
        0x55t
        0x2t
        0x0t
        -0x12t
        0x10t
    .end array-data

    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    nop

    .line 197
    :array_1
    .array-data 1
        0x64t
        0x72t
        0x6ft
        0x69t
        0x64t
        0x0t
    .end array-data
.end method

.method private connectDeviceNoWait(Landroid/bluetooth/BluetoothDevice;)Z
    .locals 3

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->START_TRY_RFCOMM:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :try_start_0
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCService;->AppleUUID:Ljava/util/UUID;

    .line 8
    .line 9
    invoke-virtual {p1, v1}, Landroid/bluetooth/BluetoothDevice;->createRfcommSocketToServiceRecord(Ljava/util/UUID;)Landroid/bluetooth/BluetoothSocket;

    .line 10
    .line 11
    .line 12
    move-result-object v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    sget-object v2, Lcom/savitech_ic/lhdclib/LHDCService;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothAdapter;->cancelDiscovery()Z

    .line 18
    .line 19
    .line 20
    :try_start_1
    invoke-virtual {v1}, Landroid/bluetooth/BluetoothSocket;->connect()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 21
    .line 22
    .line 23
    invoke-direct {p0, v1}, Lcom/savitech_ic/lhdclib/LHDCService;->checkSignature(Landroid/bluetooth/BluetoothSocket;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->currentSocket:Landroid/bluetooth/BluetoothSocket;

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    sget-object v2, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->DEVICE_DISCONNECTED:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p0, v2, v0}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->DEVICE_CONNECTED:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 43
    .line 44
    invoke-virtual {p0, v0, v1}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->END_TRY_RFCOMM:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 48
    .line 49
    invoke-virtual {p0, v0, p1}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    const/4 p1, 0x1

    .line 53
    return p1

    .line 54
    :cond_1
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->END_TRY_RFCOMM:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 55
    .line 56
    invoke-virtual {p0, v1, p1}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return v0

    .line 60
    :catch_0
    move-exception v2

    .line 61
    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 62
    .line 63
    .line 64
    :try_start_2
    invoke-virtual {v1}, Landroid/bluetooth/BluetoothSocket;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :catch_1
    move-exception v1

    .line 69
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 70
    .line 71
    .line 72
    :goto_0
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->END_TRY_RFCOMM:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 73
    .line 74
    invoke-virtual {p0, v1, p1}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    return v0

    .line 78
    :cond_2
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->END_TRY_RFCOMM:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 79
    .line 80
    invoke-virtual {p0, v1, p1}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    return v0

    .line 84
    :catch_2
    move-exception v1

    .line 85
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 86
    .line 87
    .line 88
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->END_TRY_RFCOMM:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 89
    .line 90
    invoke-virtual {p0, v1, p1}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    return v0
.end method

.method private startConnThread(Landroid/bluetooth/BluetoothDevice;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/savitech_ic/lhdclib/LHDCService;->stopConnThread()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;

    .line 5
    .line 6
    invoke-direct {v0, p0, p1}, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;-><init>(Lcom/savitech_ic/lhdclib/LHDCService;Landroid/bluetooth/BluetoothDevice;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->connThread:Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;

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
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->connThread:Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->cancel()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->connThread:Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;

    .line 10
    .line 11
    :cond_0
    return-void
.end method


# virtual methods
.method public disconnectDevice()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->currentSocket:Landroid/bluetooth/BluetoothSocket;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->DEVICE_DISCONNECTED:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v1, v0}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->currentSocket:Landroid/bluetooth/BluetoothSocket;

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService;->mBinder:Landroid/os/IBinder;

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
    iget-object v1, p0, Lcom/savitech_ic/lhdclib/LHDCService;->bluetoothReceiver:Landroid/content/BroadcastReceiver;

    .line 35
    .line 36
    invoke-virtual {p0, v1, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 37
    .line 38
    .line 39
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCService;->mBluetoothAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    iget-object v1, p0, Lcom/savitech_ic/lhdclib/LHDCService;->mProfileListener:Landroid/bluetooth/BluetoothProfile$ServiceListener;

    .line 44
    .line 45
    const/4 v2, 0x2

    .line 46
    invoke-virtual {v0, p0, v1, v2}, Landroid/bluetooth/BluetoothAdapter;->getProfileProxy(Landroid/content/Context;Landroid/bluetooth/BluetoothProfile$ServiceListener;I)Z

    .line 47
    .line 48
    .line 49
    :cond_0
    sput-object p0, Lcom/savitech_ic/lhdclib/LHDCService;->self:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 50
    .line 51
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->sharedLib()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 56
    .line 57
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCService;->TAG:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService;->bluetoothReceiver:Landroid/content/BroadcastReceiver;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCService;->TAG:Ljava/lang/String;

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

.method public sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V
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
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService;->messageHandler:Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public setMsgFwUpgrading(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/savitech_ic/lhdclib/LHDCService;->firmwareUpgradeing:Z

    .line 2
    .line 3
    return-void
.end method
