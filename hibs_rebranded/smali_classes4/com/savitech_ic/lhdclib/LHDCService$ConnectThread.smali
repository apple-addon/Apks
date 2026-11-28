.class Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/savitech_ic/lhdclib/LHDCService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ConnectThread"
.end annotation


# instance fields
.field private final socket:Landroid/bluetooth/BluetoothSocket;

.field final synthetic this$0:Lcom/savitech_ic/lhdclib/LHDCService;


# direct methods
.method public constructor <init>(Lcom/savitech_ic/lhdclib/LHDCService;Landroid/bluetooth/BluetoothDevice;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->START_TRY_RFCOMM:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 7
    .line 8
    invoke-virtual {p1, v0, p2}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$800()Ljava/util/UUID;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p2, p1}, Landroid/bluetooth/BluetoothDevice;->createRfcommSocketToServiceRecord(Ljava/util/UUID;)Landroid/bluetooth/BluetoothSocket;

    .line 16
    .line 17
    .line 18
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception p1

    .line 21
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 22
    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    :goto_0
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->socket:Landroid/bluetooth/BluetoothSocket;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public cancel()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->socket:Landroid/bluetooth/BluetoothSocket;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    :catch_0
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 7
    .line 8
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->END_TRY_RFCOMM:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->socket:Landroid/bluetooth/BluetoothSocket;

    .line 11
    .line 12
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v0, v1, v2}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public run()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$000()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "connect on thread run"

    .line 6
    .line 7
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$700()Lcom/savitech_ic/lhdclib/LHDCService;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$200()Landroid/bluetooth/BluetoothAdapter;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->cancelDiscovery()Z

    .line 18
    .line 19
    .line 20
    :try_start_0
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->socket:Landroid/bluetooth/BluetoothSocket;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->connect()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->socket:Landroid/bluetooth/BluetoothSocket;

    .line 28
    .line 29
    invoke-static {v0, v1}, Lcom/savitech_ic/lhdclib/LHDCService;->access$900(Lcom/savitech_ic/lhdclib/LHDCService;Landroid/bluetooth/BluetoothSocket;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCService;->access$300(Lcom/savitech_ic/lhdclib/LHDCService;)Landroid/bluetooth/BluetoothSocket;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 44
    .line 45
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->DEVICE_DISCONNECTED:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 46
    .line 47
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCService;->access$300(Lcom/savitech_ic/lhdclib/LHDCService;)Landroid/bluetooth/BluetoothSocket;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v0, v1, v2}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :cond_0
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 59
    .line 60
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->DEVICE_CONNECTED:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 61
    .line 62
    iget-object v2, p0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->socket:Landroid/bluetooth/BluetoothSocket;

    .line 63
    .line 64
    invoke-virtual {v0, v1, v2}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$000()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const-string v1, "Socket conneted!"

    .line 72
    .line 73
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    :cond_1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 77
    .line 78
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->END_TRY_RFCOMM:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 79
    .line 80
    iget-object v2, p0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->socket:Landroid/bluetooth/BluetoothSocket;

    .line 81
    .line 82
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v0, v1, v2}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :catch_0
    move-exception v0

    .line 91
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 92
    .line 93
    .line 94
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$000()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    new-instance v2, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    const-string v3, "connect exception = "

    .line 104
    .line 105
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    :try_start_1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->socket:Landroid/bluetooth/BluetoothSocket;

    .line 123
    .line 124
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :catch_1
    move-exception v0

    .line 129
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 130
    .line 131
    .line 132
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$000()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    new-instance v2, Ljava/lang/StringBuilder;

    .line 137
    .line 138
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 139
    .line 140
    .line 141
    const-string v3, "close exception = "

    .line 142
    .line 143
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 158
    .line 159
    .line 160
    :goto_0
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 161
    .line 162
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->END_TRY_RFCOMM:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 163
    .line 164
    iget-object v2, p0, Lcom/savitech_ic/lhdclib/LHDCService$ConnectThread;->socket:Landroid/bluetooth/BluetoothSocket;

    .line 165
    .line 166
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    invoke-virtual {v0, v1, v2}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    return-void
.end method
