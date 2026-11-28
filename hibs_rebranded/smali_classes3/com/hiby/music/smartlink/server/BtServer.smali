.class public Lcom/hiby/music/smartlink/server/BtServer;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static ACCEPT_HANDLE:I = 0x0

.field private static final BLUETOOTH_DISCOVERABLE_DURATION:I = 0xfa

.field private static BT_SERVER_HANDLE:I = 0x0

.field private static final CLIENT_UUID:Ljava/util/UUID;

.field public static final TAG:Ljava/lang/String; = "BtServer"


# instance fields
.field private btAdapter:Landroid/bluetooth/BluetoothAdapter;

.field private btServerSocket:Landroid/bluetooth/BluetoothServerSocket;

.field private in:Ljava/io/InputStream;

.field private out:Ljava/io/OutputStream;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "00002902-0000-1000-8000-00805f9b34fb"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hiby/music/smartlink/server/BtServer;->CLIENT_UUID:Ljava/util/UUID;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/hiby/music/smartlink/server/BtServer;->in:Ljava/io/InputStream;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/hiby/music/smartlink/server/BtServer;->out:Ljava/io/OutputStream;

    .line 8
    .line 9
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/hiby/music/smartlink/server/BtServer;->btAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 14
    .line 15
    return-void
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
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->isEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method


# virtual methods
.method public acceptClient()I
    .locals 4

    .line 1
    const-string v0, "BtServer"

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/server/BtServer;->btAdapter:Landroid/bluetooth/BluetoothAdapter;

    .line 4
    .line 5
    const-string v2, "BT_SERVER"

    .line 6
    .line 7
    sget-object v3, Lcom/hiby/music/smartlink/server/BtServer;->CLIENT_UUID:Ljava/util/UUID;

    .line 8
    .line 9
    invoke-virtual {v1, v2, v3}, Landroid/bluetooth/BluetoothAdapter;->listenUsingRfcommWithServiceRecord(Ljava/lang/String;Ljava/util/UUID;)Landroid/bluetooth/BluetoothServerSocket;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, p0, Lcom/hiby/music/smartlink/server/BtServer;->btServerSocket:Landroid/bluetooth/BluetoothServerSocket;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/bluetooth/BluetoothServerSocket;->accept()Landroid/bluetooth/BluetoothSocket;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Landroid/bluetooth/BluetoothSocket;->getInputStream()Ljava/io/InputStream;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iput-object v2, p0, Lcom/hiby/music/smartlink/server/BtServer;->in:Ljava/io/InputStream;

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/bluetooth/BluetoothSocket;->getOutputStream()Ljava/io/OutputStream;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iput-object v1, p0, Lcom/hiby/music/smartlink/server/BtServer;->out:Ljava/io/OutputStream;

    .line 30
    .line 31
    const-string v1, "Socket accept Success!"

    .line 32
    .line 33
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    sget v1, Lcom/hiby/music/smartlink/server/BtServer;->ACCEPT_HANDLE:I

    .line 37
    .line 38
    add-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    sput v1, Lcom/hiby/music/smartlink/server/BtServer;->ACCEPT_HANDLE:I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    return v1

    .line 43
    :catch_0
    move-exception v1

    .line 44
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    const-string v1, "Socket accept Fail!"

    .line 48
    .line 49
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    const/4 v0, -0x1

    .line 53
    return v0
.end method

.method public initClassicBluetooth()I
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/BtServer;->isEnableBluetooth()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "BtServer"

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget v0, Lcom/hiby/music/smartlink/server/BtServer;->BT_SERVER_HANDLE:I

    .line 10
    .line 11
    add-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    sput v0, Lcom/hiby/music/smartlink/server/BtServer;->BT_SERVER_HANDLE:I

    .line 14
    .line 15
    const-string v0, "ClassicBt: enable"

    .line 16
    .line 17
    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v2, -0x1

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    return v2

    .line 29
    :cond_1
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->enable()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    sget v0, Lcom/hiby/music/smartlink/server/BtServer;->BT_SERVER_HANDLE:I

    .line 40
    .line 41
    add-int/lit8 v0, v0, 0x1

    .line 42
    .line 43
    sput v0, Lcom/hiby/music/smartlink/server/BtServer;->BT_SERVER_HANDLE:I

    .line 44
    .line 45
    :goto_0
    sget v0, Lcom/hiby/music/smartlink/server/BtServer;->BT_SERVER_HANDLE:I

    .line 46
    .line 47
    return v0

    .line 48
    :cond_2
    const-string v0, "ClassicBt: disable"

    .line 49
    .line 50
    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    return v2
.end method

.method public receive([BI)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/server/BtServer;->in:Ljava/io/InputStream;

    .line 3
    .line 4
    invoke-virtual {v1, p1, v0, p2}, Ljava/io/InputStream;->read([BII)I

    .line 5
    .line 6
    .line 7
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception p1

    .line 10
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    const-string p1, "BtServer"

    .line 14
    .line 15
    const-string p2, "Receive Fail!"

    .line 16
    .line 17
    invoke-static {p1, p2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    :goto_0
    return v0
.end method

.method public send([BI)I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BtServer;->out:Ljava/io/OutputStream;

    .line 2
    .line 3
    const-string v1, "BtServer"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    :try_start_0
    invoke-virtual {v0, p1, v2, p2}, Ljava/io/OutputStream;->write([BII)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/hiby/music/smartlink/server/BtServer;->out:Ljava/io/OutputStream;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    goto :goto_1

    .line 19
    :catch_0
    move-exception p1

    .line 20
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    const-string p1, "Send Fail!"

    .line 24
    .line 25
    invoke-static {v1, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    :goto_0
    const/4 p2, 0x0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    new-instance p1, Ljava/lang/Exception;

    .line 31
    .line 32
    const-string p2, "Send Fail! OutputStream is null, need fix !!!"

    .line 33
    .line 34
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 38
    .line 39
    .line 40
    invoke-static {v1, p2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    :goto_1
    return p2
.end method

.method public setDiscoverableTimeout(I)V
    .locals 9

    .line 1
    const-class v0, Landroid/bluetooth/BluetoothAdapter;

    .line 2
    .line 3
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    :try_start_0
    const-string v2, "setDiscoverableTimeout"

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    new-array v4, v3, [Ljava/lang/Class;

    .line 11
    .line 12
    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    aput-object v5, v4, v6

    .line 16
    .line 17
    invoke-virtual {v0, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 22
    .line 23
    .line 24
    const-string v4, "setScanMode"

    .line 25
    .line 26
    const/4 v7, 0x2

    .line 27
    new-array v8, v7, [Ljava/lang/Class;

    .line 28
    .line 29
    aput-object v5, v8, v6

    .line 30
    .line 31
    aput-object v5, v8, v3

    .line 32
    .line 33
    invoke-virtual {v0, v4, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 38
    .line 39
    .line 40
    new-array v4, v3, [Ljava/lang/Object;

    .line 41
    .line 42
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    aput-object v5, v4, v6

    .line 47
    .line 48
    invoke-virtual {v2, v1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    new-array v2, v7, [Ljava/lang/Object;

    .line 52
    .line 53
    const/16 v4, 0x17

    .line 54
    .line 55
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    aput-object v4, v2, v6

    .line 60
    .line 61
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    aput-object p1, v2, v3

    .line 66
    .line 67
    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :catch_0
    move-exception p1

    .line 72
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 73
    .line 74
    .line 75
    :goto_0
    return-void
.end method

.method public stopAdvertise()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BtServer;->in:Ljava/io/InputStream;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, Lcom/hiby/music/smartlink/server/BtServer;->in:Ljava/io/InputStream;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    goto :goto_2

    .line 14
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BtServer;->out:Ljava/io/OutputStream;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lcom/hiby/music/smartlink/server/BtServer;->out:Ljava/io/OutputStream;

    .line 22
    .line 23
    :cond_1
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/BtServer;->btServerSocket:Landroid/bluetooth/BluetoothServerSocket;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    :try_start_1
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothServerSocket;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :catch_1
    move-exception v0

    .line 32
    :try_start_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :goto_1
    iput-object v1, p0, Lcom/hiby/music/smartlink/server/BtServer;->btServerSocket:Landroid/bluetooth/BluetoothServerSocket;
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 36
    .line 37
    goto :goto_3

    .line 38
    :goto_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    :goto_3
    return-void
.end method
