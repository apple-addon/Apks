.class Lcom/hiby/uatlib/UATlibService$IncomingHandler;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/uatlib/UATlibService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "IncomingHandler"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/uatlib/UATlibService;


# direct methods
.method public constructor <init>(Lcom/hiby/uatlib/UATlibService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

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
    invoke-static {}, Lcom/hiby/uatlib/UATlibService$BTMassage;->values()[Lcom/hiby/uatlib/UATlibService$BTMassage;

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
    sget-object v1, Lcom/hiby/uatlib/UATlibService$3;->$SwitchMap$com$hiby$uatlib$UATlibService$BTMassage:[I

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
    goto/16 :goto_2

    .line 25
    .line 26
    :pswitch_0
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/hiby/uatlib/UATlibService;->access$800(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlib;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    sget-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->EndOfTryConnectToUATlibDevice:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 35
    .line 36
    invoke-static {v1}, Lcom/hiby/uatlib/UATlibService;->access$700(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlibSocket;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {p1, v0, v1}, Lcom/hiby/uatlib/UATlib;->sendMessage(Lcom/hiby/uatlib/UATlib$UATlibMassage;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_2

    .line 44
    .line 45
    :pswitch_1
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 46
    .line 47
    invoke-static {p1}, Lcom/hiby/uatlib/UATlibService;->access$800(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlib;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    sget-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->StartTryConnectToUATlibDevice:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 52
    .line 53
    iget-object v1, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 54
    .line 55
    invoke-static {v1}, Lcom/hiby/uatlib/UATlibService;->access$700(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlibSocket;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {p1, v0, v1}, Lcom/hiby/uatlib/UATlib;->sendMessage(Lcom/hiby/uatlib/UATlib$UATlibMassage;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_2

    .line 63
    .line 64
    :pswitch_2
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const-string v0, "GET_CONNECTED_DEVICE"

    .line 69
    .line 70
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 74
    .line 75
    invoke-static {p1}, Lcom/hiby/uatlib/UATlibService;->access$700(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlibSocket;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-nez p1, :cond_0

    .line 80
    .line 81
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$200()Landroid/bluetooth/BluetoothAdapter;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$300()Lcom/hiby/uatlib/UATlibService;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    iget-object v1, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 90
    .line 91
    iget-object v1, v1, Lcom/hiby/uatlib/UATlibService;->mProfileListener:Landroid/bluetooth/BluetoothProfile$ServiceListener;

    .line 92
    .line 93
    const/4 v2, 0x2

    .line 94
    invoke-virtual {p1, v0, v1, v2}, Landroid/bluetooth/BluetoothAdapter;->getProfileProxy(Landroid/content/Context;Landroid/bluetooth/BluetoothProfile$ServiceListener;I)Z

    .line 95
    .line 96
    .line 97
    goto/16 :goto_2

    .line 98
    .line 99
    :cond_0
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 100
    .line 101
    invoke-static {p1}, Lcom/hiby/uatlib/UATlibService;->access$800(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlib;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    sget-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->DeviceConnected:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 106
    .line 107
    iget-object v1, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 108
    .line 109
    invoke-static {v1}, Lcom/hiby/uatlib/UATlibService;->access$700(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlibSocket;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {p1, v0, v1}, Lcom/hiby/uatlib/UATlib;->sendMessage(Lcom/hiby/uatlib/UATlib$UATlibMassage;Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    goto/16 :goto_2

    .line 117
    .line 118
    :pswitch_3
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    const-string v2, "BT_POWER_OFF"

    .line 123
    .line 124
    invoke-static {v0, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 125
    .line 126
    .line 127
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 128
    .line 129
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibService;->access$700(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlibSocket;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    if-eqz v0, :cond_b

    .line 134
    .line 135
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast p1, Landroid/bluetooth/BluetoothDevice;

    .line 138
    .line 139
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 140
    .line 141
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibService;->access$500(Lcom/hiby/uatlib/UATlibService;)Landroid/bluetooth/BluetoothSocket;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    if-eqz v0, :cond_2

    .line 146
    .line 147
    if-eqz p1, :cond_1

    .line 148
    .line 149
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 150
    .line 151
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibService;->access$500(Lcom/hiby/uatlib/UATlibService;)Landroid/bluetooth/BluetoothSocket;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-eqz v0, :cond_2

    .line 172
    .line 173
    :cond_1
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 174
    .line 175
    invoke-static {v0, v1}, Lcom/hiby/uatlib/UATlibService;->access$502(Lcom/hiby/uatlib/UATlibService;Landroid/bluetooth/BluetoothSocket;)Landroid/bluetooth/BluetoothSocket;

    .line 176
    .line 177
    .line 178
    :cond_2
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 179
    .line 180
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibService;->access$600(Lcom/hiby/uatlib/UATlibService;)Landroid/bluetooth/BluetoothSocket;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    if-eqz v0, :cond_4

    .line 185
    .line 186
    if-eqz p1, :cond_3

    .line 187
    .line 188
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 189
    .line 190
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibService;->access$600(Lcom/hiby/uatlib/UATlibService;)Landroid/bluetooth/BluetoothSocket;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result p1

    .line 210
    if-eqz p1, :cond_4

    .line 211
    .line 212
    :cond_3
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 213
    .line 214
    invoke-static {p1, v1}, Lcom/hiby/uatlib/UATlibService;->access$602(Lcom/hiby/uatlib/UATlibService;Landroid/bluetooth/BluetoothSocket;)Landroid/bluetooth/BluetoothSocket;

    .line 215
    .line 216
    .line 217
    :cond_4
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 218
    .line 219
    invoke-static {p1}, Lcom/hiby/uatlib/UATlibService;->access$800(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlib;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    sget-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->DeviceDisconnected:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 224
    .line 225
    iget-object v2, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 226
    .line 227
    invoke-static {v2}, Lcom/hiby/uatlib/UATlibService;->access$700(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlibSocket;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    invoke-virtual {p1, v0, v2}, Lcom/hiby/uatlib/UATlib;->sendMessage(Lcom/hiby/uatlib/UATlib$UATlibMassage;Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 235
    .line 236
    invoke-static {p1, v1}, Lcom/hiby/uatlib/UATlibService;->access$702(Lcom/hiby/uatlib/UATlibService;Lcom/hiby/uatlib/UATlibSocket;)Lcom/hiby/uatlib/UATlibSocket;

    .line 237
    .line 238
    .line 239
    goto/16 :goto_2

    .line 240
    .line 241
    :pswitch_4
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    const-string v2, "BT DEVICE_DISCONNECTED"

    .line 246
    .line 247
    invoke-static {v0, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 248
    .line 249
    .line 250
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 251
    .line 252
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibService;->access$700(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlibSocket;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    if-eqz v0, :cond_b

    .line 257
    .line 258
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 259
    .line 260
    check-cast p1, Landroid/bluetooth/BluetoothDevice;

    .line 261
    .line 262
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 263
    .line 264
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibService;->access$500(Lcom/hiby/uatlib/UATlibService;)Landroid/bluetooth/BluetoothSocket;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    if-eqz v0, :cond_6

    .line 269
    .line 270
    if-eqz p1, :cond_5

    .line 271
    .line 272
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 273
    .line 274
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibService;->access$500(Lcom/hiby/uatlib/UATlibService;)Landroid/bluetooth/BluetoothSocket;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v0

    .line 294
    if-eqz v0, :cond_6

    .line 295
    .line 296
    :cond_5
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 297
    .line 298
    invoke-static {v0, v1}, Lcom/hiby/uatlib/UATlibService;->access$502(Lcom/hiby/uatlib/UATlibService;Landroid/bluetooth/BluetoothSocket;)Landroid/bluetooth/BluetoothSocket;

    .line 299
    .line 300
    .line 301
    :cond_6
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 302
    .line 303
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibService;->access$600(Lcom/hiby/uatlib/UATlibService;)Landroid/bluetooth/BluetoothSocket;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    if-eqz v0, :cond_8

    .line 308
    .line 309
    if-eqz p1, :cond_7

    .line 310
    .line 311
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 312
    .line 313
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibService;->access$600(Lcom/hiby/uatlib/UATlibService;)Landroid/bluetooth/BluetoothSocket;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object p1

    .line 329
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result p1

    .line 333
    if-eqz p1, :cond_8

    .line 334
    .line 335
    :cond_7
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 336
    .line 337
    invoke-static {p1, v1}, Lcom/hiby/uatlib/UATlibService;->access$602(Lcom/hiby/uatlib/UATlibService;Landroid/bluetooth/BluetoothSocket;)Landroid/bluetooth/BluetoothSocket;

    .line 338
    .line 339
    .line 340
    :cond_8
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 341
    .line 342
    invoke-static {p1}, Lcom/hiby/uatlib/UATlibService;->access$800(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlib;

    .line 343
    .line 344
    .line 345
    move-result-object p1

    .line 346
    sget-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->DeviceDisconnected:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 347
    .line 348
    iget-object v2, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 349
    .line 350
    invoke-static {v2}, Lcom/hiby/uatlib/UATlibService;->access$700(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlibSocket;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    invoke-virtual {p1, v0, v2}, Lcom/hiby/uatlib/UATlib;->sendMessage(Lcom/hiby/uatlib/UATlib$UATlibMassage;Ljava/lang/Object;)V

    .line 355
    .line 356
    .line 357
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 358
    .line 359
    invoke-static {p1, v1}, Lcom/hiby/uatlib/UATlibService;->access$702(Lcom/hiby/uatlib/UATlibService;Lcom/hiby/uatlib/UATlibSocket;)Lcom/hiby/uatlib/UATlibSocket;

    .line 360
    .line 361
    .line 362
    goto/16 :goto_2

    .line 363
    .line 364
    :pswitch_5
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    const-string v1, "BT DEVICE_CONNECTED"

    .line 369
    .line 370
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 371
    .line 372
    .line 373
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 374
    .line 375
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibService;->access$500(Lcom/hiby/uatlib/UATlibService;)Landroid/bluetooth/BluetoothSocket;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    if-eqz v0, :cond_9

    .line 380
    .line 381
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 382
    .line 383
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibService;->access$500(Lcom/hiby/uatlib/UATlibService;)Landroid/bluetooth/BluetoothSocket;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->isConnected()Z

    .line 388
    .line 389
    .line 390
    move-result v0

    .line 391
    if-eqz v0, :cond_9

    .line 392
    .line 393
    :try_start_0
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 394
    .line 395
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibService;->access$500(Lcom/hiby/uatlib/UATlibService;)Landroid/bluetooth/BluetoothSocket;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 400
    .line 401
    .line 402
    goto :goto_0

    .line 403
    :catch_0
    move-exception v0

    .line 404
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 405
    .line 406
    .line 407
    :cond_9
    :goto_0
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 408
    .line 409
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibService;->access$600(Lcom/hiby/uatlib/UATlibService;)Landroid/bluetooth/BluetoothSocket;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    if-eqz v0, :cond_a

    .line 414
    .line 415
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 416
    .line 417
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibService;->access$600(Lcom/hiby/uatlib/UATlibService;)Landroid/bluetooth/BluetoothSocket;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->isConnected()Z

    .line 422
    .line 423
    .line 424
    move-result v0

    .line 425
    if-eqz v0, :cond_a

    .line 426
    .line 427
    :try_start_1
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 428
    .line 429
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibService;->access$600(Lcom/hiby/uatlib/UATlibService;)Landroid/bluetooth/BluetoothSocket;

    .line 430
    .line 431
    .line 432
    move-result-object v0

    .line 433
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothSocket;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 434
    .line 435
    .line 436
    goto :goto_1

    .line 437
    :catch_1
    move-exception v0

    .line 438
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 439
    .line 440
    .line 441
    :cond_a
    :goto_1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 442
    .line 443
    check-cast p1, Lcom/hiby/uatlib/UATlibSocket;

    .line 444
    .line 445
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 446
    .line 447
    invoke-static {v0, p1}, Lcom/hiby/uatlib/UATlibService;->access$702(Lcom/hiby/uatlib/UATlibService;Lcom/hiby/uatlib/UATlibSocket;)Lcom/hiby/uatlib/UATlibSocket;

    .line 448
    .line 449
    .line 450
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 451
    .line 452
    invoke-virtual {p1}, Lcom/hiby/uatlib/UATlibSocket;->getCmdSocket()Landroid/bluetooth/BluetoothSocket;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    invoke-static {v0, v1}, Lcom/hiby/uatlib/UATlibService;->access$502(Lcom/hiby/uatlib/UATlibService;Landroid/bluetooth/BluetoothSocket;)Landroid/bluetooth/BluetoothSocket;

    .line 457
    .line 458
    .line 459
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 460
    .line 461
    invoke-virtual {p1}, Lcom/hiby/uatlib/UATlibSocket;->getDataSocket()Landroid/bluetooth/BluetoothSocket;

    .line 462
    .line 463
    .line 464
    move-result-object p1

    .line 465
    invoke-static {v0, p1}, Lcom/hiby/uatlib/UATlibService;->access$602(Lcom/hiby/uatlib/UATlibService;Landroid/bluetooth/BluetoothSocket;)Landroid/bluetooth/BluetoothSocket;

    .line 466
    .line 467
    .line 468
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 469
    .line 470
    invoke-static {p1}, Lcom/hiby/uatlib/UATlibService;->access$800(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlib;

    .line 471
    .line 472
    .line 473
    move-result-object p1

    .line 474
    sget-object v0, Lcom/hiby/uatlib/UATlib$UATlibMassage;->DeviceConnected:Lcom/hiby/uatlib/UATlib$UATlibMassage;

    .line 475
    .line 476
    iget-object v1, p0, Lcom/hiby/uatlib/UATlibService$IncomingHandler;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 477
    .line 478
    invoke-static {v1}, Lcom/hiby/uatlib/UATlibService;->access$700(Lcom/hiby/uatlib/UATlibService;)Lcom/hiby/uatlib/UATlibSocket;

    .line 479
    .line 480
    .line 481
    move-result-object v1

    .line 482
    invoke-virtual {p1, v0, v1}, Lcom/hiby/uatlib/UATlib;->sendMessage(Lcom/hiby/uatlib/UATlib$UATlibMassage;Ljava/lang/Object;)V

    .line 483
    .line 484
    .line 485
    :cond_b
    :goto_2
    return-void

    .line 486
    nop

    .line 487
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
