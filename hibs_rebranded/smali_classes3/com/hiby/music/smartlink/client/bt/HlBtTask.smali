.class public Lcom/hiby/music/smartlink/client/bt/HlBtTask;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final SAVE_THE_SEND_DATA:Z = false

.field public static final TAG:Ljava/lang/String; = "HlBtTask"


# instance fields
.field private mBluetoothUuid:Ljava/util/UUID;

.field private mDevice:Landroid/bluetooth/BluetoothDevice;

.field private mInStream:Ljava/io/InputStream;

.field private mOutStream:Ljava/io/OutputStream;

.field private mSocket:Landroid/bluetooth/BluetoothSocket;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/bluetooth/BluetoothDevice;Ljava/util/UUID;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mDevice:Landroid/bluetooth/BluetoothDevice;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mBluetoothUuid:Ljava/util/UUID;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public close()Z
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "tag-n debug 1-4 HlBtTask close() "

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mInStream:Ljava/io/InputStream;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mInStream:Ljava/io/InputStream;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mOutStream:Ljava/io/OutputStream;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mOutStream:Ljava/io/OutputStream;

    .line 29
    .line 30
    :cond_1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mSocket:Landroid/bluetooth/BluetoothSocket;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->close()V

    .line 35
    .line 36
    .line 37
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mSocket:Landroid/bluetooth/BluetoothSocket;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 41
    .line 42
    .line 43
    :cond_2
    :goto_2
    const/4 v0, 0x1

    .line 44
    return v0
.end method

.method public connect()Z
    .locals 6

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "tag-n debug 1-4 HlBtTask connect()"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mSocket:Landroid/bluetooth/BluetoothSocket;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->isConnected()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    return v1

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :try_start_0
    iget-object v2, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mDevice:Landroid/bluetooth/BluetoothDevice;

    .line 22
    .line 23
    iget-object v3, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mBluetoothUuid:Ljava/util/UUID;

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Landroid/bluetooth/BluetoothDevice;->createInsecureRfcommSocketToServiceRecord(Ljava/util/UUID;)Landroid/bluetooth/BluetoothSocket;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    iput-object v2, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mSocket:Landroid/bluetooth/BluetoothSocket;

    .line 30
    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothSocket;->connect()V

    .line 34
    .line 35
    .line 36
    const-wide/16 v2, 0xc8

    .line 37
    .line 38
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V

    .line 39
    .line 40
    .line 41
    iget-object v2, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mSocket:Landroid/bluetooth/BluetoothSocket;

    .line 42
    .line 43
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothSocket;->getOutputStream()Ljava/io/OutputStream;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    iput-object v2, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mOutStream:Ljava/io/OutputStream;

    .line 48
    .line 49
    iget-object v2, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mSocket:Landroid/bluetooth/BluetoothSocket;

    .line 50
    .line 51
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothSocket;->getInputStream()Ljava/io/InputStream;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    iput-object v2, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mInStream:Ljava/io/InputStream;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catch_0
    move-exception v1

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    const/4 v1, 0x0

    .line 61
    :goto_0
    move v0, v1

    .line 62
    goto :goto_2

    .line 63
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 64
    .line 65
    .line 66
    goto :goto_2

    .line 67
    :catch_1
    :try_start_1
    iget-object v2, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mDevice:Landroid/bluetooth/BluetoothDevice;

    .line 68
    .line 69
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    const-string v3, "createRfcommSocket"

    .line 74
    .line 75
    new-array v4, v1, [Ljava/lang/Class;

    .line 76
    .line 77
    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 78
    .line 79
    aput-object v5, v4, v0

    .line 80
    .line 81
    invoke-virtual {v2, v3, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    iget-object v3, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mDevice:Landroid/bluetooth/BluetoothDevice;

    .line 86
    .line 87
    new-array v4, v1, [Ljava/lang/Object;

    .line 88
    .line 89
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    aput-object v1, v4, v0

    .line 94
    .line 95
    invoke-virtual {v2, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    check-cast v1, Landroid/bluetooth/BluetoothSocket;

    .line 100
    .line 101
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mSocket:Landroid/bluetooth/BluetoothSocket;

    .line 102
    .line 103
    invoke-virtual {v1}, Landroid/bluetooth/BluetoothSocket;->connect()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 104
    .line 105
    .line 106
    goto :goto_2

    .line 107
    :catch_2
    :try_start_2
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mSocket:Landroid/bluetooth/BluetoothSocket;

    .line 108
    .line 109
    invoke-virtual {v1}, Landroid/bluetooth/BluetoothSocket;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    .line 110
    .line 111
    .line 112
    :catch_3
    :goto_2
    return v0
.end method

.method public read([BI)I
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mInStream:Ljava/io/InputStream;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p1, v1, p2}, Ljava/io/InputStream;->read([BII)I

    .line 5
    .line 6
    .line 7
    move-result p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    goto :goto_2

    .line 9
    :catch_0
    move-exception p1

    .line 10
    goto :goto_0

    .line 11
    :catch_1
    move-exception p1

    .line 12
    goto :goto_1

    .line 13
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 14
    .line 15
    .line 16
    const/4 p1, -0x1

    .line 17
    goto :goto_2

    .line 18
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 19
    .line 20
    .line 21
    const/4 p1, -0x4

    .line 22
    :goto_2
    return p1
.end method

.method public write([BI)I
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mOutStream:Ljava/io/OutputStream;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p1, v1, p2}, Ljava/io/OutputStream;->write([BII)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/bt/HlBtTask;->mOutStream:Ljava/io/OutputStream;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    goto :goto_2

    .line 13
    :catch_0
    move-exception p1

    .line 14
    goto :goto_0

    .line 15
    :catch_1
    move-exception p1

    .line 16
    goto :goto_1

    .line 17
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 18
    .line 19
    .line 20
    const/4 p2, -0x1

    .line 21
    goto :goto_2

    .line 22
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 23
    .line 24
    .line 25
    const/4 p2, -0x4

    .line 26
    :goto_2
    return p2
.end method
