.class Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/savitech_ic/lhdclib/LHDCService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "IncomingHandler"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/savitech_ic/lhdclib/LHDCService;


# direct methods
.method public constructor <init>(Lcom/savitech_ic/lhdclib/LHDCService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->values()[Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p1, Landroid/os/Message;->what:I

    .line 6
    .line 7
    aget-object v0, v0, v1

    .line 8
    .line 9
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCService$3;->$SwitchMap$com$savitech_ic$lhdclib$LHDCService$BTMassage:[I

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    aget v0, v1, v0

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    packed-switch v0, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 22
    .line 23
    .line 24
    goto/16 :goto_1

    .line 25
    .line 26
    :pswitch_0
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCService;->access$400(Lcom/savitech_ic/lhdclib/LHDCService;)Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->EndOfTryConnectToLHDCDevice:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 33
    .line 34
    invoke-virtual {p1, v0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto/16 :goto_1

    .line 38
    .line 39
    :pswitch_1
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCService;->access$400(Lcom/savitech_ic/lhdclib/LHDCService;)Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->StartTryConnectToLHDCDevice:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 46
    .line 47
    invoke-virtual {p1, v0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_1

    .line 51
    .line 52
    :pswitch_2
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 53
    .line 54
    const/4 v0, 0x0

    .line 55
    invoke-static {p1, v0}, Lcom/savitech_ic/lhdclib/LHDCService;->access$502(Lcom/savitech_ic/lhdclib/LHDCService;Z)Z

    .line 56
    .line 57
    .line 58
    goto/16 :goto_1

    .line 59
    .line 60
    :pswitch_3
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 61
    .line 62
    const/4 v0, 0x1

    .line 63
    invoke-static {p1, v0}, Lcom/savitech_ic/lhdclib/LHDCService;->access$502(Lcom/savitech_ic/lhdclib/LHDCService;Z)Z

    .line 64
    .line 65
    .line 66
    goto/16 :goto_1

    .line 67
    .line 68
    :pswitch_4
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 69
    .line 70
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCService;->access$300(Lcom/savitech_ic/lhdclib/LHDCService;)Landroid/bluetooth/BluetoothSocket;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-nez p1, :cond_0

    .line 75
    .line 76
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$200()Landroid/bluetooth/BluetoothAdapter;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 81
    .line 82
    iget-object v1, v0, Lcom/savitech_ic/lhdclib/LHDCService;->mProfileListener:Landroid/bluetooth/BluetoothProfile$ServiceListener;

    .line 83
    .line 84
    const/4 v2, 0x2

    .line 85
    invoke-virtual {p1, v0, v1, v2}, Landroid/bluetooth/BluetoothAdapter;->getProfileProxy(Landroid/content/Context;Landroid/bluetooth/BluetoothProfile$ServiceListener;I)Z

    .line 86
    .line 87
    .line 88
    goto/16 :goto_1

    .line 89
    .line 90
    :cond_0
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 91
    .line 92
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCService;->access$400(Lcom/savitech_ic/lhdclib/LHDCService;)Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->DeviceConnected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 97
    .line 98
    iget-object v1, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 99
    .line 100
    invoke-static {v1}, Lcom/savitech_ic/lhdclib/LHDCService;->access$300(Lcom/savitech_ic/lhdclib/LHDCService;)Landroid/bluetooth/BluetoothSocket;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-virtual {p1, v0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_1

    .line 108
    .line 109
    :pswitch_5
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 110
    .line 111
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCService;->access$300(Lcom/savitech_ic/lhdclib/LHDCService;)Landroid/bluetooth/BluetoothSocket;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    if-eqz p1, :cond_3

    .line 116
    .line 117
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 118
    .line 119
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCService;->access$400(Lcom/savitech_ic/lhdclib/LHDCService;)Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->DeviceDisconnected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 124
    .line 125
    iget-object v2, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 126
    .line 127
    invoke-static {v2}, Lcom/savitech_ic/lhdclib/LHDCService;->access$300(Lcom/savitech_ic/lhdclib/LHDCService;)Landroid/bluetooth/BluetoothSocket;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-virtual {p1, v0, v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 135
    .line 136
    invoke-static {p1, v1}, Lcom/savitech_ic/lhdclib/LHDCService;->access$302(Lcom/savitech_ic/lhdclib/LHDCService;Landroid/bluetooth/BluetoothSocket;)Landroid/bluetooth/BluetoothSocket;

    .line 137
    .line 138
    .line 139
    goto/16 :goto_1

    .line 140
    .line 141
    :pswitch_6
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$000()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    const-string v2, "BT DEVICE DISCONNECTED"

    .line 146
    .line 147
    invoke-static {v0, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 148
    .line 149
    .line 150
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 151
    .line 152
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCService;->access$300(Lcom/savitech_ic/lhdclib/LHDCService;)Landroid/bluetooth/BluetoothSocket;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    if-eqz v0, :cond_3

    .line 157
    .line 158
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast p1, Landroid/bluetooth/BluetoothDevice;

    .line 161
    .line 162
    if-eqz p1, :cond_1

    .line 163
    .line 164
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 165
    .line 166
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCService;->access$300(Lcom/savitech_ic/lhdclib/LHDCService;)Landroid/bluetooth/BluetoothSocket;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result p1

    .line 186
    if-eqz p1, :cond_3

    .line 187
    .line 188
    :cond_1
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 189
    .line 190
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCService;->access$400(Lcom/savitech_ic/lhdclib/LHDCService;)Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->DeviceDisconnected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 195
    .line 196
    iget-object v2, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 197
    .line 198
    invoke-static {v2}, Lcom/savitech_ic/lhdclib/LHDCService;->access$300(Lcom/savitech_ic/lhdclib/LHDCService;)Landroid/bluetooth/BluetoothSocket;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    invoke-virtual {p1, v0, v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 206
    .line 207
    invoke-static {p1, v1}, Lcom/savitech_ic/lhdclib/LHDCService;->access$302(Lcom/savitech_ic/lhdclib/LHDCService;Landroid/bluetooth/BluetoothSocket;)Landroid/bluetooth/BluetoothSocket;

    .line 208
    .line 209
    .line 210
    goto :goto_1

    .line 211
    :pswitch_7
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$000()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    const-string v1, "BT DEVICE CONNECTED"

    .line 216
    .line 217
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 218
    .line 219
    .line 220
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 221
    .line 222
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCService;->access$300(Lcom/savitech_ic/lhdclib/LHDCService;)Landroid/bluetooth/BluetoothSocket;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    if-eqz v0, :cond_2

    .line 227
    .line 228
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 229
    .line 230
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCService;->access$300(Lcom/savitech_ic/lhdclib/LHDCService;)Landroid/bluetooth/BluetoothSocket;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->isConnected()Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-eqz v0, :cond_2

    .line 239
    .line 240
    :try_start_0
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 241
    .line 242
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCService;->access$300(Lcom/savitech_ic/lhdclib/LHDCService;)Landroid/bluetooth/BluetoothSocket;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 247
    .line 248
    .line 249
    goto :goto_0

    .line 250
    :catch_0
    move-exception v0

    .line 251
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 252
    .line 253
    .line 254
    :cond_2
    :goto_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 255
    .line 256
    check-cast p1, Landroid/bluetooth/BluetoothSocket;

    .line 257
    .line 258
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 259
    .line 260
    invoke-static {v0, p1}, Lcom/savitech_ic/lhdclib/LHDCService;->access$302(Lcom/savitech_ic/lhdclib/LHDCService;Landroid/bluetooth/BluetoothSocket;)Landroid/bluetooth/BluetoothSocket;

    .line 261
    .line 262
    .line 263
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 264
    .line 265
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCService;->access$400(Lcom/savitech_ic/lhdclib/LHDCService;)Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->DeviceConnected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 270
    .line 271
    iget-object v1, p0, Lcom/savitech_ic/lhdclib/LHDCService$IncomingHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 272
    .line 273
    invoke-static {v1}, Lcom/savitech_ic/lhdclib/LHDCService;->access$300(Lcom/savitech_ic/lhdclib/LHDCService;)Landroid/bluetooth/BluetoothSocket;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    invoke-virtual {p1, v0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    :cond_3
    :goto_1
    return-void

    .line 281
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
