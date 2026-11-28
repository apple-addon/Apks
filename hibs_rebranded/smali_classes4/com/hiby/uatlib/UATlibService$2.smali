.class Lcom/hiby/uatlib/UATlibService$2;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/uatlib/UATlibService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/uatlib/UATlibService;


# direct methods
.method public constructor <init>(Lcom/hiby/uatlib/UATlibService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/uatlib/UATlibService$2;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 5

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "android.bluetooth.adapter.action.STATE_CHANGED"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x2

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    const-string p1, "android.bluetooth.adapter.extra.STATE"

    .line 16
    .line 17
    const/16 v0, 0xa

    .line 18
    .line 19
    invoke-virtual {p2, p1, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-ne p1, v0, :cond_0

    .line 24
    .line 25
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService$2;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 26
    .line 27
    sget-object p2, Lcom/hiby/uatlib/UATlibService$BTMassage;->BT_POWER_OFF:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 28
    .line 29
    invoke-virtual {p1, p2, v2}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto/16 :goto_0

    .line 33
    .line 34
    :cond_0
    const/16 p2, 0xc

    .line 35
    .line 36
    if-ne p1, p2, :cond_b

    .line 37
    .line 38
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$200()Landroid/bluetooth/BluetoothAdapter;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$300()Lcom/hiby/uatlib/UATlibService;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$2;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 47
    .line 48
    iget-object v0, v0, Lcom/hiby/uatlib/UATlibService;->mProfileListener:Landroid/bluetooth/BluetoothProfile$ServiceListener;

    .line 49
    .line 50
    invoke-virtual {p1, p2, v0, v1}, Landroid/bluetooth/BluetoothAdapter;->getProfileProxy(Landroid/content/Context;Landroid/bluetooth/BluetoothProfile$ServiceListener;I)Z

    .line 51
    .line 52
    .line 53
    goto/16 :goto_0

    .line 54
    .line 55
    :cond_1
    const-string v0, "android.bluetooth.device.action.CONNECTION_STATE_CHANGED"

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_b

    .line 62
    .line 63
    const-string v0, "android.bluetooth.device.action.ACL_DISCONNECT_REQUESTED"

    .line 64
    .line 65
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    const-string v3, "android.bluetooth.device.extra.DEVICE"

    .line 70
    .line 71
    const-string v4, "["

    .line 72
    .line 73
    if-eqz v0, :cond_4

    .line 74
    .line 75
    invoke-virtual {p2, v3}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    check-cast p1, Landroid/bluetooth/BluetoothDevice;

    .line 80
    .line 81
    if-eqz p1, :cond_2

    .line 82
    .line 83
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    new-instance v0, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    const-string v1, "] Request ACL Disconnect"

    .line 103
    .line 104
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-static {p2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    :cond_2
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$200()Landroid/bluetooth/BluetoothAdapter;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothAdapter;->isEnabled()Z

    .line 119
    .line 120
    .line 121
    move-result p2

    .line 122
    if-eqz p2, :cond_3

    .line 123
    .line 124
    iget-object p2, p0, Lcom/hiby/uatlib/UATlibService$2;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 125
    .line 126
    sget-object v0, Lcom/hiby/uatlib/UATlibService$BTMassage;->DEVICE_DISCONNECTED:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 127
    .line 128
    invoke-virtual {p2, v0, p1}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    goto/16 :goto_0

    .line 132
    .line 133
    :cond_3
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService$2;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 134
    .line 135
    sget-object p2, Lcom/hiby/uatlib/UATlibService$BTMassage;->DEVICE_DISCONNECTED:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 136
    .line 137
    invoke-virtual {p1, p2, v2}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    goto/16 :goto_0

    .line 141
    .line 142
    :cond_4
    const-string v0, "android.bluetooth.device.action.ACL_CONNECTED"

    .line 143
    .line 144
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-eqz v0, :cond_5

    .line 149
    .line 150
    invoke-virtual {p2, v3}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    check-cast p1, Landroid/bluetooth/BluetoothDevice;

    .line 155
    .line 156
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p2

    .line 160
    new-instance v0, Ljava/lang/StringBuilder;

    .line 161
    .line 162
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    const-string p1, "] ACL Connected"

    .line 176
    .line 177
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    invoke-static {p2, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 185
    .line 186
    .line 187
    goto/16 :goto_0

    .line 188
    .line 189
    :cond_5
    const-string v0, "android.bluetooth.device.action.ACL_DISCONNECTED"

    .line 190
    .line 191
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    if-eqz v0, :cond_6

    .line 196
    .line 197
    invoke-virtual {p2, v3}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    check-cast p1, Landroid/bluetooth/BluetoothDevice;

    .line 202
    .line 203
    iget-object p2, p0, Lcom/hiby/uatlib/UATlibService$2;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 204
    .line 205
    sget-object v0, Lcom/hiby/uatlib/UATlibService$BTMassage;->DEVICE_DISCONNECTED:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 206
    .line 207
    invoke-virtual {p2, v0, p1}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    if-eqz p1, :cond_b

    .line 211
    .line 212
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object p2

    .line 216
    new-instance v0, Ljava/lang/StringBuilder;

    .line 217
    .line 218
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    const-string p1, "] ACL Disconnected"

    .line 232
    .line 233
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    invoke-static {p2, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 241
    .line 242
    .line 243
    goto/16 :goto_0

    .line 244
    .line 245
    :cond_6
    const-string v0, "android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED"

    .line 246
    .line 247
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result p1

    .line 251
    if-eqz p1, :cond_b

    .line 252
    .line 253
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object p2

    .line 261
    check-cast p2, Landroid/bluetooth/BluetoothDevice;

    .line 262
    .line 263
    const-string v0, "android.bluetooth.profile.extra.STATE"

    .line 264
    .line 265
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    check-cast p1, Ljava/lang/Integer;

    .line 270
    .line 271
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 272
    .line 273
    .line 274
    move-result p1

    .line 275
    if-eqz p1, :cond_9

    .line 276
    .line 277
    if-eq p1, v1, :cond_7

    .line 278
    .line 279
    return-void

    .line 280
    :cond_7
    if-eqz p2, :cond_8

    .line 281
    .line 282
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object p1

    .line 286
    new-instance v0, Ljava/lang/StringBuilder;

    .line 287
    .line 288
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    const-string v1, "] A2DP Connected"

    .line 302
    .line 303
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 311
    .line 312
    .line 313
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService$2;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 314
    .line 315
    invoke-static {p1, p2}, Lcom/hiby/uatlib/UATlibService;->access$400(Lcom/hiby/uatlib/UATlibService;Landroid/bluetooth/BluetoothDevice;)V

    .line 316
    .line 317
    .line 318
    :cond_8
    return-void

    .line 319
    :cond_9
    if-eqz p2, :cond_a

    .line 320
    .line 321
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$200()Landroid/bluetooth/BluetoothAdapter;

    .line 322
    .line 323
    .line 324
    move-result-object p1

    .line 325
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->isEnabled()Z

    .line 326
    .line 327
    .line 328
    move-result p1

    .line 329
    if-eqz p1, :cond_a

    .line 330
    .line 331
    invoke-static {}, Lcom/hiby/uatlib/UATlibService;->access$000()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    new-instance v0, Ljava/lang/StringBuilder;

    .line 336
    .line 337
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v1

    .line 347
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 348
    .line 349
    .line 350
    const-string v1, "] A2DP Disconnected"

    .line 351
    .line 352
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 353
    .line 354
    .line 355
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 360
    .line 361
    .line 362
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService$2;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 363
    .line 364
    sget-object v0, Lcom/hiby/uatlib/UATlibService$BTMassage;->DEVICE_DISCONNECTED:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 365
    .line 366
    invoke-virtual {p1, v0, p2}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 367
    .line 368
    .line 369
    goto :goto_0

    .line 370
    :cond_a
    iget-object p1, p0, Lcom/hiby/uatlib/UATlibService$2;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 371
    .line 372
    sget-object p2, Lcom/hiby/uatlib/UATlibService$BTMassage;->DEVICE_DISCONNECTED:Lcom/hiby/uatlib/UATlibService$BTMassage;

    .line 373
    .line 374
    invoke-virtual {p1, p2, v2}, Lcom/hiby/uatlib/UATlibService;->sendMessage(Lcom/hiby/uatlib/UATlibService$BTMassage;Ljava/lang/Object;)V

    .line 375
    .line 376
    .line 377
    :cond_b
    :goto_0
    return-void
.end method
