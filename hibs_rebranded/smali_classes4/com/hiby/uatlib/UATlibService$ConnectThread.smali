.class Lcom/hiby/uatlib/UATlibService$ConnectThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/uatlib/UATlibService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ConnectThread"
.end annotation


# instance fields
.field private btDataSocket:Landroid/bluetooth/BluetoothSocket;

.field private btSocket:Landroid/bluetooth/BluetoothSocket;

.field final synthetic this$0:Lcom/hiby/uatlib/UATlibService;

.field private uatlibsocket:Lcom/hiby/uatlib/UATlibSocket;


# direct methods
.method public constructor <init>(Lcom/hiby/uatlib/UATlibService;Landroid/bluetooth/BluetoothDevice;)V
    .locals 3

    .line 1
    iput-object p1, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->uatlibsocket:Lcom/hiby/uatlib/UATlibSocket;

    .line 8
    .line 9
    sget-object v1, Lcom/hiby/uatlib/UATlibService$BTMassage;->START_TRY_RFCOMM:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 10
    .line 11
    invoke-virtual {p1, v1, p2}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    :try_start_0
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$900()Ljava/util/UUID;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p2, v1}, Landroid/bluetooth/BluetoothDevice;->createRfcommSocketToServiceRecord(Ljava/util/UUID;)Landroid/bluetooth/BluetoothSocket;

    .line 19
    .line 20
    .line 21
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception v1

    .line 24
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 25
    .line 26
    .line 27
    :goto_0
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->btSocket:Landroid/bluetooth/BluetoothSocket;

    .line 28
    .line 29
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const-string v2, "btSocket success"

    .line 34
    .line 35
    invoke-static {v1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    invoke-static {p1}, Lcom/hiby/uatlib/UATlibService;->access$1000(Lcom/hiby/uatlib/UATlibService;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_0

    .line 43
    .line 44
    :try_start_1
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$1100()Ljava/util/UUID;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p2, p1}, Landroid/bluetooth/BluetoothDevice;->createRfcommSocketToServiceRecord(Ljava/util/UUID;)Landroid/bluetooth/BluetoothSocket;

    .line 49
    .line 50
    .line 51
    move-result-object v0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 52
    goto :goto_1

    .line 53
    :catch_1
    move-exception p1

    .line 54
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 55
    .line 56
    .line 57
    :goto_1
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->btDataSocket:Landroid/bluetooth/BluetoothSocket;

    .line 58
    .line 59
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const-string p2, "btDataSocket success"

    .line 64
    .line 65
    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    :cond_0
    return-void
.end method


# virtual methods
.method public cancel()V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->btSocket:Landroid/bluetooth/BluetoothSocket;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catch_0
    move-exception v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v3, "cancel close exception = "

    .line 21
    .line 22
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    :goto_0
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 40
    .line 41
    sget-object v1, Lcom/hiby/uatlib/UATlibService$BTMassage;->END_TRY_RFCOMM:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 42
    .line 43
    iget-object v2, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->btSocket:Landroid/bluetooth/BluetoothSocket;

    .line 44
    .line 45
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v0, v1, v2}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public run()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "connect on thread run"

    .line 6
    .line 7
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$200()Landroid/bluetooth/BluetoothAdapter;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothAdapter;->cancelDiscovery()Z

    .line 15
    .line 16
    .line 17
    :try_start_0
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->btSocket:Landroid/bluetooth/BluetoothSocket;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->connect()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->btDataSocket:Landroid/bluetooth/BluetoothSocket;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    :try_start_1
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->connect()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :catch_0
    move-exception v0

    .line 31
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    new-instance v2, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v3, "data run connect exception = "

    .line 44
    .line 45
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    :try_start_2
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->btDataSocket:Landroid/bluetooth/BluetoothSocket;

    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :catch_1
    move-exception v0

    .line 69
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 70
    .line 71
    .line 72
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    new-instance v2, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    const-string v3, "data run close exception = "

    .line 82
    .line 83
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    :goto_0
    const/4 v0, 0x0

    .line 101
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->btDataSocket:Landroid/bluetooth/BluetoothSocket;

    .line 102
    .line 103
    :cond_0
    :goto_1
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 104
    .line 105
    iget-object v1, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->btSocket:Landroid/bluetooth/BluetoothSocket;

    .line 106
    .line 107
    invoke-static {v0, v1}, Lcom/hiby/uatlib/UATlibService;->access$1200(Lcom/hiby/uatlib/UATlibService;Landroid/bluetooth/BluetoothSocket;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_1

    .line 112
    .line 113
    new-instance v0, Lcom/hiby/uatlib/UATlibSocket;

    .line 114
    .line 115
    iget-object v1, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->btSocket:Landroid/bluetooth/BluetoothSocket;

    .line 116
    .line 117
    iget-object v2, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->btDataSocket:Landroid/bluetooth/BluetoothSocket;

    .line 118
    .line 119
    invoke-direct {v0, v1, v2}, Lcom/hiby/uatlib/UATlibSocket;-><init>(Landroid/bluetooth/BluetoothSocket;Landroid/bluetooth/BluetoothSocket;)V

    .line 120
    .line 121
    .line 122
    iput-object v0, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->uatlibsocket:Lcom/hiby/uatlib/UATlibSocket;

    .line 123
    .line 124
    iget-object v1, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 125
    .line 126
    sget-object v2, Lcom/hiby/uatlib/UATlibService$BTMassage;->DEVICE_CONNECTED:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 127
    .line 128
    invoke-virtual {v1, v2, v0}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    const-string v1, "Socket conneted!"

    .line 136
    .line 137
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 138
    .line 139
    .line 140
    :cond_1
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 141
    .line 142
    sget-object v1, Lcom/hiby/uatlib/UATlibService$BTMassage;->END_TRY_RFCOMM:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 143
    .line 144
    iget-object v2, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->btSocket:Landroid/bluetooth/BluetoothSocket;

    .line 145
    .line 146
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    invoke-virtual {v0, v1, v2}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :catch_2
    move-exception v0

    .line 155
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 156
    .line 157
    .line 158
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    new-instance v2, Ljava/lang/StringBuilder;

    .line 163
    .line 164
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 165
    .line 166
    .line 167
    const-string v3, "run connect exception = "

    .line 168
    .line 169
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 184
    .line 185
    .line 186
    :try_start_3
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->btSocket:Landroid/bluetooth/BluetoothSocket;

    .line 187
    .line 188
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 189
    .line 190
    .line 191
    goto :goto_2

    .line 192
    :catch_3
    move-exception v0

    .line 193
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 194
    .line 195
    .line 196
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    new-instance v2, Ljava/lang/StringBuilder;

    .line 201
    .line 202
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 203
    .line 204
    .line 205
    const-string v3, "run close exception = "

    .line 206
    .line 207
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 222
    .line 223
    .line 224
    :goto_2
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 225
    .line 226
    sget-object v1, Lcom/hiby/uatlib/UATlibService$BTMassage;->END_TRY_RFCOMM:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 227
    .line 228
    iget-object v2, p0, Lcom/hiby/uatlib/UATlibService$ConnectThread;->btSocket:Landroid/bluetooth/BluetoothSocket;

    .line 229
    .line 230
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    invoke-virtual {v0, v1, v2}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    return-void
.end method
