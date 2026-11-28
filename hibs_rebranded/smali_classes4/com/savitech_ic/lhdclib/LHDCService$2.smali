.class Lcom/savitech_ic/lhdclib/LHDCService$2;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/savitech_ic/lhdclib/LHDCService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/savitech_ic/lhdclib/LHDCService;


# direct methods
.method public constructor <init>(Lcom/savitech_ic/lhdclib/LHDCService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$2;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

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
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x2

    .line 13
    const/4 v2, -0x1

    .line 14
    sparse-switch v0, :sswitch_data_0

    .line 15
    .line 16
    .line 17
    :goto_0
    const/4 p1, -0x1

    .line 18
    goto :goto_1

    .line 19
    :sswitch_0
    const-string v0, "android.bluetooth.device.action.ACL_DISCONNECTED"

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x5

    .line 29
    goto :goto_1

    .line 30
    :sswitch_1
    const-string v0, "android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 p1, 0x4

    .line 40
    goto :goto_1

    .line 41
    :sswitch_2
    const-string v0, "android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED"

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const/4 p1, 0x3

    .line 51
    goto :goto_1

    .line 52
    :sswitch_3
    const-string v0, "android.bluetooth.device.action.ACL_CONNECTED"

    .line 53
    .line 54
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-nez p1, :cond_3

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    const/4 p1, 0x2

    .line 62
    goto :goto_1

    .line 63
    :sswitch_4
    const-string v0, "android.bluetooth.device.action.ACL_DISCONNECT_REQUESTED"

    .line 64
    .line 65
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-nez p1, :cond_4

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_4
    const/4 p1, 0x1

    .line 73
    goto :goto_1

    .line 74
    :sswitch_5
    const-string v0, "android.bluetooth.adapter.action.STATE_CHANGED"

    .line 75
    .line 76
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-nez p1, :cond_5

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_5
    const/4 p1, 0x0

    .line 84
    :goto_1
    const/4 v0, 0x0

    .line 85
    const-string v3, "["

    .line 86
    .line 87
    const-string v4, "android.bluetooth.device.extra.DEVICE"

    .line 88
    .line 89
    packed-switch p1, :pswitch_data_0

    .line 90
    .line 91
    .line 92
    goto/16 :goto_2

    .line 93
    .line 94
    :pswitch_0
    invoke-virtual {p2, v4}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    check-cast p1, Landroid/bluetooth/BluetoothDevice;

    .line 99
    .line 100
    iget-object p2, p0, Lcom/savitech_ic/lhdclib/LHDCService$2;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 101
    .line 102
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->DEVICE_DISCONNECTED:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 103
    .line 104
    invoke-virtual {p2, v0, p1}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    if-eqz p1, :cond_c

    .line 108
    .line 109
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$000()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    new-instance v0, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string p1, "] ACL Disconnected"

    .line 129
    .line 130
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-static {p2, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 138
    .line 139
    .line 140
    goto/16 :goto_2

    .line 141
    .line 142
    :pswitch_1
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    check-cast p2, Landroid/bluetooth/BluetoothDevice;

    .line 151
    .line 152
    const-string v2, "android.bluetooth.profile.extra.STATE"

    .line 153
    .line 154
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    check-cast p1, Ljava/lang/Integer;

    .line 159
    .line 160
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    if-eqz p1, :cond_7

    .line 165
    .line 166
    if-eq p1, v1, :cond_6

    .line 167
    .line 168
    goto/16 :goto_2

    .line 169
    .line 170
    :cond_6
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$000()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    new-instance v0, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    const-string v1, "] State Connected"

    .line 190
    .line 191
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 199
    .line 200
    .line 201
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$2;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 202
    .line 203
    invoke-static {p1, p2}, Lcom/savitech_ic/lhdclib/LHDCService;->access$600(Lcom/savitech_ic/lhdclib/LHDCService;Landroid/bluetooth/BluetoothDevice;)V

    .line 204
    .line 205
    .line 206
    goto/16 :goto_2

    .line 207
    .line 208
    :cond_7
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$2;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 209
    .line 210
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCService;->access$500(Lcom/savitech_ic/lhdclib/LHDCService;)Z

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    if-nez p1, :cond_c

    .line 215
    .line 216
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$200()Landroid/bluetooth/BluetoothAdapter;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->isEnabled()Z

    .line 221
    .line 222
    .line 223
    move-result p1

    .line 224
    if-eqz p1, :cond_8

    .line 225
    .line 226
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$2;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 227
    .line 228
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->DEVICE_DISCONNECTED:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 229
    .line 230
    invoke-virtual {p1, v0, p2}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    goto/16 :goto_2

    .line 234
    .line 235
    :cond_8
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$2;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 236
    .line 237
    sget-object p2, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->DEVICE_DISCONNECTED:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 238
    .line 239
    invoke-virtual {p1, p2, v0}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    goto/16 :goto_2

    .line 243
    .line 244
    :pswitch_2
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 245
    .line 246
    .line 247
    move-result-object p1

    .line 248
    const-string p2, "android.bluetooth.adapter.extra.CONNECTION_STATE"

    .line 249
    .line 250
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    check-cast p1, Ljava/lang/Integer;

    .line 255
    .line 256
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 257
    .line 258
    .line 259
    goto/16 :goto_2

    .line 260
    .line 261
    :pswitch_3
    invoke-virtual {p2, v4}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    check-cast p1, Landroid/bluetooth/BluetoothDevice;

    .line 266
    .line 267
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$000()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object p2

    .line 271
    new-instance v0, Ljava/lang/StringBuilder;

    .line 272
    .line 273
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    const-string p1, "] ACL Connected"

    .line 287
    .line 288
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object p1

    .line 295
    invoke-static {p2, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 296
    .line 297
    .line 298
    goto :goto_2

    .line 299
    :pswitch_4
    invoke-virtual {p2, v4}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    check-cast p1, Landroid/bluetooth/BluetoothDevice;

    .line 304
    .line 305
    if-eqz p1, :cond_9

    .line 306
    .line 307
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$000()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object p2

    .line 311
    new-instance v1, Ljava/lang/StringBuilder;

    .line 312
    .line 313
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    const-string v2, "] Request ACL Disconnect"

    .line 327
    .line 328
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v1

    .line 335
    invoke-static {p2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 336
    .line 337
    .line 338
    :cond_9
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$200()Landroid/bluetooth/BluetoothAdapter;

    .line 339
    .line 340
    .line 341
    move-result-object p2

    .line 342
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothAdapter;->isEnabled()Z

    .line 343
    .line 344
    .line 345
    move-result p2

    .line 346
    if-eqz p2, :cond_a

    .line 347
    .line 348
    iget-object p2, p0, Lcom/savitech_ic/lhdclib/LHDCService$2;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 349
    .line 350
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->DEVICE_DISCONNECTED:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 351
    .line 352
    invoke-virtual {p2, v0, p1}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    goto :goto_2

    .line 356
    :cond_a
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$2;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 357
    .line 358
    sget-object p2, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->DEVICE_DISCONNECTED:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 359
    .line 360
    invoke-virtual {p1, p2, v0}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 361
    .line 362
    .line 363
    goto :goto_2

    .line 364
    :pswitch_5
    const-string p1, "android.bluetooth.adapter.extra.STATE"

    .line 365
    .line 366
    invoke-virtual {p2, p1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 367
    .line 368
    .line 369
    move-result p1

    .line 370
    const/16 p2, 0xa

    .line 371
    .line 372
    if-ne p1, p2, :cond_b

    .line 373
    .line 374
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$2;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 375
    .line 376
    sget-object p2, Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;->BT_POWER_OFF:Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;

    .line 377
    .line 378
    invoke-virtual {p1, p2, v0}, Lcom/savitech_ic/lhdclib/LHDCService;->sendMessage(Lcom/savitech_ic/lhdclib/LHDCService$BTMassage;Ljava/lang/Object;)V

    .line 379
    .line 380
    .line 381
    goto :goto_2

    .line 382
    :cond_b
    const/16 p2, 0xc

    .line 383
    .line 384
    if-ne p1, p2, :cond_c

    .line 385
    .line 386
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$200()Landroid/bluetooth/BluetoothAdapter;

    .line 387
    .line 388
    .line 389
    move-result-object p1

    .line 390
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCService;->access$700()Lcom/savitech_ic/lhdclib/LHDCService;

    .line 391
    .line 392
    .line 393
    move-result-object p2

    .line 394
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$2;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 395
    .line 396
    iget-object v0, v0, Lcom/savitech_ic/lhdclib/LHDCService;->mProfileListener:Landroid/bluetooth/BluetoothProfile$ServiceListener;

    .line 397
    .line 398
    invoke-virtual {p1, p2, v0, v1}, Landroid/bluetooth/BluetoothAdapter;->getProfileProxy(Landroid/content/Context;Landroid/bluetooth/BluetoothProfile$ServiceListener;I)Z

    .line 399
    .line 400
    .line 401
    :cond_c
    :goto_2
    return-void

    .line 402
    nop

    .line 403
    :sswitch_data_0
    .sparse-switch
        -0x5b36f014 -> :sswitch_5
        -0x58fc85e1 -> :sswitch_4
        -0x11f77b4b -> :sswitch_3
        0x42f3be3f -> :sswitch_2
        0x4a286686 -> :sswitch_1
        0x6c9330ef -> :sswitch_0
    .end sparse-switch

    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
