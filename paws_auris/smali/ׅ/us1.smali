.class public final synthetic Lׅ/us1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/us1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/us1;->A:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/us1;->X:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final В()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/us1;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/s22;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/us1;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Ljava/lang/Throwable;

    .line 8
    .line 9
    const-string v2, "this$0"

    .line 10
    .line 11
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v2, "$e"

    .line 15
    .line 16
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v2, v0, Lׅ/s22;->В:Lׅ/w22;

    .line 20
    .line 21
    iget-boolean v3, v2, Lׅ/w22;->А:Z

    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v2}, Lׅ/w22;->В()Lׅ/x22;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_2

    .line 32
    .line 33
    iget-object v2, v0, Lׅ/s22;->A:Lׅ/lw0;

    .line 34
    .line 35
    invoke-virtual {v2}, Lׅ/lw0;->A()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    const-string v0, "Tracer"

    .line 42
    .line 43
    const-string v1, "Feature CRASH_REPORT limited"

    .line 44
    .line 45
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    iget-object v2, v0, Lׅ/s22;->х:Lׅ/ft0;

    .line 50
    .line 51
    iget-object v3, v0, Lׅ/s22;->А:Lׅ/yf0;

    .line 52
    .line 53
    iget-object v4, v3, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v4, Lkotlin/collections/ArrayDeque;

    .line 56
    .line 57
    monitor-enter v4

    .line 58
    :try_start_0
    iget-object v3, v3, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v3, Lkotlin/collections/ArrayDeque;

    .line 61
    .line 62
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Iterable;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    monitor-exit v4

    .line 67
    iget-object v0, v0, Lׅ/s22;->В:Lׅ/w22;

    .line 68
    .line 69
    const-string v4, "tracer"

    .line 70
    .line 71
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iget-object v0, v0, Lׅ/w22;->X:Lׅ/ip1;

    .line 75
    .line 76
    invoke-virtual {v0}, Lׅ/ip1;->j()Lkotlin/collections/builders/ListBuilder;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const/4 v4, 0x0

    .line 81
    invoke-virtual {v2, v1, v4, v3, v0}, Lׅ/ft0;->R(Ljava/lang/Throwable;Ljava/lang/String;Ljava/util/List;Lkotlin/collections/builders/ListBuilder;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :catchall_0
    move-exception v0

    .line 86
    monitor-exit v4

    .line 87
    throw v0

    .line 88
    :cond_2
    iput-boolean v4, v2, Lׅ/w22;->А:Z

    .line 89
    .line 90
    :goto_0
    const-string v1, "Tracer"

    .line 91
    .line 92
    const-string v2, "Tracer is disabled"

    .line 93
    .line 94
    invoke-static {v1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    iput-boolean v4, v0, Lׅ/s22;->Х:Z

    .line 98
    .line 99
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/us1;->B:I

    .line 4
    .line 5
    const-wide/16 v2, 0x1f4

    .line 6
    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x3

    .line 9
    const v6, 0x7f0d0034

    .line 10
    .line 11
    .line 12
    const/16 v7, 0x1d

    .line 13
    .line 14
    const/16 v8, 0x10

    .line 15
    .line 16
    const/4 v9, 0x2

    .line 17
    const/4 v10, 0x0

    .line 18
    const/4 v11, 0x0

    .line 19
    packed-switch v0, :pswitch_data_0

    .line 20
    .line 21
    .line 22
    iget-object v0, v1, Lׅ/us1;->A:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lׅ/t52;

    .line 25
    .line 26
    iget-object v2, v1, Lׅ/us1;->X:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v2, Landroid/hardware/usb/UsbDevice;

    .line 29
    .line 30
    iget-object v3, v0, Lׅ/t52;->X:Landroid/hardware/usb/UsbDeviceConnection;

    .line 31
    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    const-string v2, "UsbxService"

    .line 35
    .line 36
    iget-object v0, v0, Lׅ/t52;->x:Landroid/hardware/usb/UsbDevice;

    .line 37
    .line 38
    new-instance v3, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v4, "onDeviceGranted already connected, ignore _lastDevice="

    .line 41
    .line 42
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {v2, v0, v10}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 53
    .line 54
    .line 55
    goto/16 :goto_3

    .line 56
    .line 57
    :cond_0
    iget-object v3, v0, Lׅ/t52;->Х:Ljava/lang/Object;

    .line 58
    .line 59
    monitor-enter v3

    .line 60
    :try_start_0
    iput-object v2, v0, Lׅ/t52;->x:Landroid/hardware/usb/UsbDevice;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 61
    .line 62
    monitor-exit v3

    .line 63
    :try_start_1
    iget-object v3, v0, Lׅ/t52;->y:Lׅ/s52;

    .line 64
    .line 65
    iget-object v3, v3, Lׅ/s52;->y:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v3, Landroid/hardware/usb/UsbManager;

    .line 68
    .line 69
    invoke-virtual {v3, v2}, Landroid/hardware/usb/UsbManager;->openDevice(Landroid/hardware/usb/UsbDevice;)Landroid/hardware/usb/UsbDeviceConnection;

    .line 70
    .line 71
    .line 72
    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 73
    :try_start_2
    new-instance v4, Lׅ/pw0;

    .line 74
    .line 75
    invoke-direct {v4}, Lׅ/pw0;-><init>()V

    .line 76
    .line 77
    .line 78
    iget v5, v4, Lׅ/pw0;->B:I

    .line 79
    .line 80
    const/16 v12, 0x20

    .line 81
    .line 82
    add-int/2addr v5, v12

    .line 83
    iget-object v13, v4, Lׅ/pw0;->В:[B

    .line 84
    .line 85
    array-length v13, v13

    .line 86
    if-le v5, v13, :cond_1

    .line 87
    .line 88
    mul-int/lit8 v5, v5, 0x2

    .line 89
    .line 90
    invoke-static {v8, v5}, Ljava/lang/Math;->max(II)I

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    invoke-virtual {v4, v5}, Lׅ/pw0;->X(I)[B

    .line 95
    .line 96
    .line 97
    :cond_1
    iget-object v5, v4, Lׅ/pw0;->В:[B

    .line 98
    .line 99
    iget v9, v0, Lׅ/t52;->А:I

    .line 100
    .line 101
    invoke-static {v11, v9, v5}, Lׅ/qq0;->Y(II[B)V

    .line 102
    .line 103
    .line 104
    const v9, -0xe0d0c0c

    .line 105
    .line 106
    .line 107
    invoke-static {v8, v9, v5}, Lׅ/qq0;->Y(II[B)V

    .line 108
    .line 109
    .line 110
    const/16 v9, 0x14

    .line 111
    .line 112
    invoke-static {v9, v8, v5}, Lׅ/qq0;->Y(II[B)V

    .line 113
    .line 114
    .line 115
    const/16 v8, 0x18

    .line 116
    .line 117
    invoke-static {v8, v11, v5}, Lׅ/qq0;->Y(II[B)V

    .line 118
    .line 119
    .line 120
    const/16 v9, 0x1c

    .line 121
    .line 122
    invoke-static {v9, v11, v5}, Lׅ/qq0;->Y(II[B)V

    .line 123
    .line 124
    .line 125
    iput v12, v4, Lׅ/pw0;->B:I

    .line 126
    .line 127
    invoke-virtual {v3}, Landroid/hardware/usb/UsbDeviceConnection;->getFileDescriptor()I

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    if-lez v5, :cond_4

    .line 132
    .line 133
    iget-object v12, v0, Lׅ/t52;->х:Lׅ/dn;

    .line 134
    .line 135
    invoke-virtual {v2}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v13

    .line 139
    iget-object v14, v12, Lׅ/dn;->x:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v14, Ljava/lang/String;

    .line 142
    .line 143
    if-eqz v14, :cond_2

    .line 144
    .line 145
    iget-object v14, v12, Lׅ/dn;->B:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v14, Landroid/content/Context;

    .line 148
    .line 149
    iget-object v15, v12, Lׅ/dn;->y:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast v15, Lׅ/r52;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 152
    .line 153
    :try_start_3
    invoke-virtual {v14, v15}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 154
    .line 155
    .line 156
    :catchall_0
    :try_start_4
    iput-object v10, v12, Lׅ/dn;->x:Ljava/lang/Object;

    .line 157
    .line 158
    :cond_2
    iput-object v13, v12, Lׅ/dn;->x:Ljava/lang/Object;

    .line 159
    .line 160
    new-instance v13, Landroid/content/IntentFilter;

    .line 161
    .line 162
    const-string v14, "android.hardware.usb.action.USB_DEVICE_DETACHED"

    .line 163
    .line 164
    invoke-direct {v13, v14}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    iget-object v14, v12, Lׅ/dn;->B:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast v14, Landroid/content/Context;

    .line 170
    .line 171
    iget-object v15, v12, Lׅ/dn;->y:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast v15, Lׅ/r52;

    .line 174
    .line 175
    iget-object v12, v12, Lׅ/dn;->A:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v12, Landroid/os/Handler;

    .line 178
    .line 179
    const/16 v16, 0x18

    .line 180
    .line 181
    const/4 v8, 0x4

    .line 182
    invoke-static {v14, v15, v13, v12, v8}, Lׅ/v8;->К(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v4, v5}, Lׅ/pw0;->A(I)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v2}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    const/16 v8, 0x100

    .line 193
    .line 194
    invoke-static {v5, v8}, Lkotlin/text/StringsKt;->take(Ljava/lang/String;I)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    invoke-static {v5}, Lkotlin/text/StringsKt;->encodeToByteArray(Ljava/lang/String;)[B

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    array-length v12, v5

    .line 203
    invoke-virtual {v4, v12}, Lׅ/pw0;->A(I)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v4, v5}, Lׅ/pw0;->B([B)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v2}, Landroid/hardware/usb/UsbDevice;->getProductName()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v5

    .line 213
    if-nez v5, :cond_3

    .line 214
    .line 215
    const-string v5, ""

    .line 216
    .line 217
    goto :goto_0

    .line 218
    :catchall_1
    move-exception v0

    .line 219
    move-object v10, v3

    .line 220
    goto :goto_1

    .line 221
    :cond_3
    :goto_0
    invoke-static {v5, v8}, Lkotlin/text/StringsKt;->take(Ljava/lang/String;I)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    invoke-static {v5}, Lkotlin/text/StringsKt;->encodeToByteArray(Ljava/lang/String;)[B

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    array-length v8, v5

    .line 230
    invoke-virtual {v4, v8}, Lׅ/pw0;->A(I)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v4, v5}, Lׅ/pw0;->B([B)V

    .line 234
    .line 235
    .line 236
    iget v5, v4, Lׅ/pw0;->B:I

    .line 237
    .line 238
    add-int/lit8 v8, v5, -0x20

    .line 239
    .line 240
    iget-object v4, v4, Lׅ/pw0;->В:[B

    .line 241
    .line 242
    int-to-byte v12, v8

    .line 243
    aput-byte v12, v4, v9

    .line 244
    .line 245
    shr-int/lit8 v9, v8, 0x8

    .line 246
    .line 247
    int-to-byte v9, v9

    .line 248
    aput-byte v9, v4, v7

    .line 249
    .line 250
    shr-int/lit8 v7, v8, 0x10

    .line 251
    .line 252
    int-to-byte v7, v7

    .line 253
    const/16 v9, 0x1e

    .line 254
    .line 255
    aput-byte v7, v4, v9

    .line 256
    .line 257
    shr-int/lit8 v7, v8, 0x18

    .line 258
    .line 259
    int-to-byte v7, v7

    .line 260
    const/16 v8, 0x1f

    .line 261
    .line 262
    aput-byte v7, v4, v8

    .line 263
    .line 264
    invoke-static {v4, v11, v5}, Ljava/nio/ByteBuffer;->wrap([BII)Ljava/nio/ByteBuffer;

    .line 265
    .line 266
    .line 267
    move-result-object v4

    .line 268
    sget-object v5, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 269
    .line 270
    invoke-virtual {v4, v5}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 271
    .line 272
    .line 273
    move-result-object v4

    .line 274
    iget-object v5, v0, Lׅ/t52;->B:Lcom/auris/audioplayer/processing/Pipeline2;

    .line 275
    .line 276
    invoke-virtual {v5, v4}, Lcom/auris/audioplayer/processing/Pipeline2;->B(Ljava/nio/ByteBuffer;)Z

    .line 277
    .line 278
    .line 279
    move-result v4

    .line 280
    if-eqz v4, :cond_4

    .line 281
    .line 282
    iput-object v3, v0, Lׅ/t52;->X:Landroid/hardware/usb/UsbDeviceConnection;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 283
    .line 284
    :try_start_5
    iget-object v0, v0, Lׅ/t52;->В:Landroid/content/Context;

    .line 285
    .line 286
    invoke-static {v0, v6}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    invoke-virtual {v2}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    const v4, 0x7f0d00d2

    .line 295
    .line 296
    .line 297
    const/16 v5, 0x3001

    .line 298
    .line 299
    invoke-interface {v0, v4, v5, v11, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 300
    .line 301
    .line 302
    goto :goto_2

    .line 303
    :catchall_2
    move-exception v0

    .line 304
    goto :goto_1

    .line 305
    :cond_4
    move-object v10, v3

    .line 306
    goto :goto_2

    .line 307
    :goto_1
    const-string v3, "UsbxService"

    .line 308
    .line 309
    invoke-virtual {v2}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v4

    .line 313
    invoke-virtual {v2}, Landroid/hardware/usb/UsbDevice;->getProductName()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v2

    .line 317
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v5

    .line 321
    const-string v6, "FAILED device="

    .line 322
    .line 323
    const-string v7, " "

    .line 324
    .line 325
    const-string v8, ": "

    .line 326
    .line 327
    invoke-static {v6, v4, v7, v2, v8}, Lׅ/su0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 328
    .line 329
    .line 330
    move-result-object v2

    .line 331
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 339
    .line 340
    .line 341
    :goto_2
    if-eqz v10, :cond_5

    .line 342
    .line 343
    invoke-virtual {v10}, Landroid/hardware/usb/UsbDeviceConnection;->close()V

    .line 344
    .line 345
    .line 346
    :cond_5
    :goto_3
    return-void

    .line 347
    :catchall_3
    move-exception v0

    .line 348
    monitor-exit v3

    .line 349
    throw v0

    .line 350
    :pswitch_0
    invoke-direct {v1}, Lׅ/us1;->В()V

    .line 351
    .line 352
    .line 353
    return-void

    .line 354
    :pswitch_1
    iget-object v0, v1, Lׅ/us1;->A:Ljava/lang/Object;

    .line 355
    .line 356
    check-cast v0, Lׅ/i22;

    .line 357
    .line 358
    iget-object v2, v1, Lׅ/us1;->X:Ljava/lang/Object;

    .line 359
    .line 360
    check-cast v2, Landroid/content/Intent;

    .line 361
    .line 362
    invoke-virtual {v0, v2}, Lׅ/i22;->P(Landroid/content/Intent;)V

    .line 363
    .line 364
    .line 365
    return-void

    .line 366
    :pswitch_2
    iget-object v0, v1, Lׅ/us1;->A:Ljava/lang/Object;

    .line 367
    .line 368
    check-cast v0, Lcom/viewpagerindicator/TabPageIndicator;

    .line 369
    .line 370
    iget-object v2, v1, Lׅ/us1;->X:Ljava/lang/Object;

    .line 371
    .line 372
    check-cast v2, Landroid/view/View;

    .line 373
    .line 374
    sget v3, Lcom/viewpagerindicator/TabPageIndicator;->P:I

    .line 375
    .line 376
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 377
    .line 378
    .line 379
    move-result v3

    .line 380
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 381
    .line 382
    .line 383
    move-result v4

    .line 384
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 385
    .line 386
    .line 387
    move-result v2

    .line 388
    sub-int/2addr v4, v2

    .line 389
    div-int/2addr v4, v9

    .line 390
    sub-int/2addr v3, v4

    .line 391
    invoke-virtual {v0, v3, v11}, Landroid/widget/HorizontalScrollView;->smoothScrollTo(II)V

    .line 392
    .line 393
    .line 394
    iput-object v10, v0, Lcom/viewpagerindicator/TabPageIndicator;->B:Lׅ/us1;

    .line 395
    .line 396
    return-void

    .line 397
    :pswitch_3
    iget-object v0, v1, Lׅ/us1;->A:Ljava/lang/Object;

    .line 398
    .line 399
    check-cast v0, Lcom/auris/audioplayer/preference/SettingsLicenseActivity;

    .line 400
    .line 401
    iget-object v2, v1, Lׅ/us1;->X:Ljava/lang/Object;

    .line 402
    .line 403
    iget-object v3, v0, Lcom/auris/audioplayer/preference/SettingsLicenseActivity;->A:Landroid/webkit/WebView;

    .line 404
    .line 405
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v5

    .line 409
    const-string v6, "text/html"

    .line 410
    .line 411
    const-string v7, "utf-8"

    .line 412
    .line 413
    const/4 v8, 0x0

    .line 414
    const/4 v4, 0x0

    .line 415
    invoke-virtual/range {v3 .. v8}, Landroid/webkit/WebView;->loadDataWithBaseURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    return-void

    .line 419
    :pswitch_4
    iget-object v0, v1, Lׅ/us1;->A:Ljava/lang/Object;

    .line 420
    .line 421
    check-cast v0, Lׅ/yp1;

    .line 422
    .line 423
    iget-object v2, v1, Lׅ/us1;->X:Ljava/lang/Object;

    .line 424
    .line 425
    check-cast v2, Landroid/preference/Preference;

    .line 426
    .line 427
    invoke-virtual {v0}, Lׅ/js1;->e()V

    .line 428
    .line 429
    .line 430
    sget-object v3, Lׅ/c40;->c:Lׅ/av1;

    .line 431
    .line 432
    iget v3, v3, Lׅ/qg0;->А:I

    .line 433
    .line 434
    if-eq v3, v9, :cond_6

    .line 435
    .line 436
    if-eq v3, v5, :cond_6

    .line 437
    .line 438
    iget-object v0, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 439
    .line 440
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 441
    .line 442
    .line 443
    goto :goto_4

    .line 444
    :cond_6
    iget-object v0, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 445
    .line 446
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 447
    .line 448
    .line 449
    :goto_4
    return-void

    .line 450
    :pswitch_5
    iget-object v0, v1, Lׅ/us1;->A:Ljava/lang/Object;

    .line 451
    .line 452
    check-cast v0, Lׅ/yp1;

    .line 453
    .line 454
    iget-object v2, v1, Lׅ/us1;->X:Ljava/lang/Object;

    .line 455
    .line 456
    check-cast v2, Ljava/lang/Boolean;

    .line 457
    .line 458
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 459
    .line 460
    .line 461
    move-result v2

    .line 462
    if-eqz v2, :cond_8

    .line 463
    .line 464
    iget-object v2, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 465
    .line 466
    invoke-static {v2}, Lׅ/y02;->В(Landroid/content/Context;)Lׅ/y02;

    .line 467
    .line 468
    .line 469
    move-result-object v2

    .line 470
    move-object v12, v2

    .line 471
    check-cast v12, Lׅ/wv1;

    .line 472
    .line 473
    iget-object v2, v12, Lׅ/wv1;->y:Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 474
    .line 475
    if-eqz v2, :cond_7

    .line 476
    .line 477
    iget-object v3, v12, Lׅ/y02;->В:Lcom/auris/audioplayer/Application;

    .line 478
    .line 479
    const v6, 0x7f0d015d

    .line 480
    .line 481
    .line 482
    invoke-static {v3, v6}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 483
    .line 484
    .line 485
    move-result-object v3

    .line 486
    const/16 v16, 0x0

    .line 487
    .line 488
    const/16 v17, 0x0

    .line 489
    .line 490
    const v14, 0x7f0d0059

    .line 491
    .line 492
    .line 493
    const/4 v15, 0x0

    .line 494
    move-object v13, v12

    .line 495
    move-object v12, v3

    .line 496
    invoke-interface/range {v12 .. v17}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 497
    .line 498
    .line 499
    move-object v12, v13

    .line 500
    iget-object v13, v2, Lcom/auris/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 501
    .line 502
    iget v14, v2, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 503
    .line 504
    iget-object v15, v12, Lׅ/wv1;->у:Ljava/lang/String;

    .line 505
    .line 506
    const/16 v18, 0x0

    .line 507
    .line 508
    const/16 v19, 0x1

    .line 509
    .line 510
    const/16 v16, 0x1

    .line 511
    .line 512
    const/16 v17, 0x1

    .line 513
    .line 514
    invoke-virtual/range {v12 .. v19}, Lׅ/wv1;->Н(Ljava/lang/String;ILjava/lang/String;ZZZZ)V

    .line 515
    .line 516
    .line 517
    :cond_7
    sget-object v2, Lׅ/b40;->K0:Lׅ/av1;

    .line 518
    .line 519
    iget v3, v2, Lׅ/qg0;->А:I

    .line 520
    .line 521
    if-eq v3, v5, :cond_9

    .line 522
    .line 523
    invoke-virtual {v2, v5}, Lׅ/qg0;->у(I)V

    .line 524
    .line 525
    .line 526
    sget-object v2, Lׅ/b40;->K:Lׅ/b40;

    .line 527
    .line 528
    invoke-virtual {v2, v11}, Lׅ/y40;->С(Z)V

    .line 529
    .line 530
    .line 531
    invoke-virtual {v0, v4}, Lׅ/js1;->i(Z)V

    .line 532
    .line 533
    .line 534
    goto :goto_5

    .line 535
    :cond_8
    sget-object v2, Lׅ/b40;->K0:Lׅ/av1;

    .line 536
    .line 537
    iget v3, v2, Lׅ/qg0;->А:I

    .line 538
    .line 539
    if-ne v3, v5, :cond_9

    .line 540
    .line 541
    invoke-virtual {v2, v11}, Lׅ/qg0;->у(I)V

    .line 542
    .line 543
    .line 544
    sget-object v2, Lׅ/b40;->K:Lׅ/b40;

    .line 545
    .line 546
    invoke-virtual {v2, v11}, Lׅ/y40;->С(Z)V

    .line 547
    .line 548
    .line 549
    invoke-virtual {v0, v4}, Lׅ/js1;->i(Z)V

    .line 550
    .line 551
    .line 552
    :cond_9
    :goto_5
    return-void

    .line 553
    :pswitch_6
    iget-object v0, v1, Lׅ/us1;->A:Ljava/lang/Object;

    .line 554
    .line 555
    move-object v5, v0

    .line 556
    check-cast v5, Lׅ/nt1;

    .line 557
    .line 558
    iget-object v0, v1, Lׅ/us1;->X:Ljava/lang/Object;

    .line 559
    .line 560
    move-object v6, v0

    .line 561
    check-cast v6, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 562
    .line 563
    invoke-static {v2, v3}, Landroid/os/SystemClock;->sleep(J)V

    .line 564
    .line 565
    .line 566
    iget-object v0, v5, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 567
    .line 568
    const-string v2, "subDir="

    .line 569
    .line 570
    const-string v3, "AppCacheDirs"

    .line 571
    .line 572
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 573
    .line 574
    if-ne v9, v7, :cond_12

    .line 575
    .line 576
    :try_start_6
    const-string v7, "milk_presets"

    .line 577
    .line 578
    const-string v9, "music"

    .line 579
    .line 580
    const-string v12, "skins"

    .line 581
    .line 582
    filled-new-array {v7, v9, v12}, [Ljava/lang/String;

    .line 583
    .line 584
    .line 585
    move-result-object v7

    .line 586
    invoke-static {v0}, Lׅ/qq0;->l(Landroid/content/Context;)Ljava/io/File;

    .line 587
    .line 588
    .line 589
    move-result-object v9

    .line 590
    invoke-virtual {v9}, Ljava/io/File;->canWrite()Z

    .line 591
    .line 592
    .line 593
    move-result v12

    .line 594
    if-eqz v12, :cond_11

    .line 595
    .line 596
    invoke-static {v0, v4}, Lׅ/qq0;->f(Landroid/content/Context;Z)Ljava/io/File;

    .line 597
    .line 598
    .line 599
    move-result-object v12

    .line 600
    invoke-virtual {v9}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 601
    .line 602
    .line 603
    move-result-object v9

    .line 604
    if-eqz v9, :cond_10

    .line 605
    .line 606
    array-length v13, v9
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_a

    .line 607
    const/4 v14, 0x0

    .line 608
    const/4 v15, 0x0

    .line 609
    const/16 v16, 0x0

    .line 610
    .line 611
    :goto_6
    if-ge v14, v13, :cond_f

    .line 612
    .line 613
    :try_start_7
    aget-object v11, v9, v14
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_9

    .line 614
    .line 615
    if-eqz v11, :cond_c

    .line 616
    .line 617
    :try_start_8
    invoke-virtual {v11}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 618
    .line 619
    .line 620
    move-result-object v0

    .line 621
    sget-object v8, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 622
    .line 623
    invoke-virtual {v0, v8}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    move-result-object v0

    .line 627
    invoke-static {v7, v0}, Ljava/util/Arrays;->binarySearch([Ljava/lang/Object;Ljava/lang/Object;)I

    .line 628
    .line 629
    .line 630
    move-result v0

    .line 631
    if-gez v0, :cond_c

    .line 632
    .line 633
    invoke-virtual {v11}, Ljava/io/File;->isDirectory()Z

    .line 634
    .line 635
    .line 636
    move-result v0

    .line 637
    if-eqz v0, :cond_c

    .line 638
    .line 639
    invoke-virtual {v11}, Ljava/io/File;->canWrite()Z

    .line 640
    .line 641
    .line 642
    move-result v0

    .line 643
    if-eqz v0, :cond_c

    .line 644
    .line 645
    new-instance v8, Ljava/io/File;

    .line 646
    .line 647
    invoke-virtual {v11}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 648
    .line 649
    .line 650
    move-result-object v0

    .line 651
    invoke-direct {v8, v12, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 652
    .line 653
    .line 654
    invoke-virtual {v8}, Ljava/io/File;->exists()Z

    .line 655
    .line 656
    .line 657
    move-result v0

    .line 658
    if-eqz v0, :cond_d

    .line 659
    .line 660
    invoke-virtual {v11, v10}, Ljava/io/File;->list(Ljava/io/FilenameFilter;)[Ljava/lang/String;

    .line 661
    .line 662
    .line 663
    move-result-object v4

    .line 664
    if-eqz v4, :cond_c

    .line 665
    .line 666
    array-length v10, v4

    .line 667
    move-object/from16 v20, v4

    .line 668
    .line 669
    const/4 v4, 0x0

    .line 670
    :goto_7
    if-ge v4, v10, :cond_c

    .line 671
    .line 672
    move/from16 v21, v4

    .line 673
    .line 674
    aget-object v4, v20, v21
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_8

    .line 675
    .line 676
    :try_start_9
    const-string v0, "."

    .line 677
    .line 678
    invoke-static {v4, v0}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 679
    .line 680
    .line 681
    move-result v0

    .line 682
    if-nez v0, :cond_b

    .line 683
    .line 684
    new-instance v0, Ljava/io/File;

    .line 685
    .line 686
    invoke-direct {v0, v11, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 687
    .line 688
    .line 689
    invoke-virtual {v0}, Ljava/io/File;->canWrite()Z

    .line 690
    .line 691
    .line 692
    move-result v22
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 693
    if-eqz v22, :cond_b

    .line 694
    .line 695
    move-object/from16 v22, v7

    .line 696
    .line 697
    :try_start_a
    new-instance v7, Ljava/io/File;

    .line 698
    .line 699
    invoke-direct {v7, v8, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 700
    .line 701
    .line 702
    invoke-virtual {v0, v7}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 703
    .line 704
    .line 705
    move-result v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 706
    if-eqz v0, :cond_a

    .line 707
    .line 708
    add-int/lit8 v15, v15, 0x1

    .line 709
    .line 710
    :cond_a
    :goto_8
    move-object/from16 v23, v9

    .line 711
    .line 712
    goto :goto_a

    .line 713
    :catchall_4
    move-exception v0

    .line 714
    goto :goto_9

    .line 715
    :cond_b
    move-object/from16 v22, v7

    .line 716
    .line 717
    goto :goto_8

    .line 718
    :catchall_5
    move-exception v0

    .line 719
    move-object/from16 v22, v7

    .line 720
    .line 721
    :goto_9
    :try_start_b
    new-instance v7, Ljava/lang/StringBuilder;

    .line 722
    .line 723
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 724
    .line 725
    .line 726
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 727
    .line 728
    .line 729
    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_7

    .line 730
    .line 731
    .line 732
    move-object/from16 v23, v9

    .line 733
    .line 734
    :try_start_c
    const-string v9, " subFile="

    .line 735
    .line 736
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 737
    .line 738
    .line 739
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 740
    .line 741
    .line 742
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 743
    .line 744
    .line 745
    move-result-object v4

    .line 746
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 747
    .line 748
    .line 749
    :goto_a
    add-int/lit8 v4, v21, 0x1

    .line 750
    .line 751
    move-object/from16 v7, v22

    .line 752
    .line 753
    move-object/from16 v9, v23

    .line 754
    .line 755
    goto :goto_7

    .line 756
    :catchall_6
    move-exception v0

    .line 757
    goto :goto_c

    .line 758
    :catchall_7
    move-exception v0

    .line 759
    :goto_b
    move-object/from16 v23, v9

    .line 760
    .line 761
    goto :goto_c

    .line 762
    :catchall_8
    move-exception v0

    .line 763
    move-object/from16 v22, v7

    .line 764
    .line 765
    goto :goto_b

    .line 766
    :cond_c
    move-object/from16 v22, v7

    .line 767
    .line 768
    move-object/from16 v23, v9

    .line 769
    .line 770
    goto :goto_d

    .line 771
    :cond_d
    move-object/from16 v22, v7

    .line 772
    .line 773
    move-object/from16 v23, v9

    .line 774
    .line 775
    invoke-virtual {v11, v8}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 776
    .line 777
    .line 778
    move-result v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 779
    if-eqz v0, :cond_e

    .line 780
    .line 781
    add-int/lit8 v16, v16, 0x1

    .line 782
    .line 783
    goto :goto_d

    .line 784
    :goto_c
    :try_start_d
    new-instance v4, Ljava/lang/StringBuilder;

    .line 785
    .line 786
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 787
    .line 788
    .line 789
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 790
    .line 791
    .line 792
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 793
    .line 794
    .line 795
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 796
    .line 797
    .line 798
    move-result-object v4

    .line 799
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_9

    .line 800
    .line 801
    .line 802
    goto :goto_d

    .line 803
    :catchall_9
    move-exception v0

    .line 804
    move v11, v15

    .line 805
    move/from16 v17, v16

    .line 806
    .line 807
    goto :goto_10

    .line 808
    :cond_e
    :goto_d
    add-int/lit8 v14, v14, 0x1

    .line 809
    .line 810
    move-object/from16 v7, v22

    .line 811
    .line 812
    move-object/from16 v9, v23

    .line 813
    .line 814
    const/4 v4, 0x1

    .line 815
    const/16 v8, 0x10

    .line 816
    .line 817
    const/4 v10, 0x0

    .line 818
    const/4 v11, 0x0

    .line 819
    goto/16 :goto_6

    .line 820
    .line 821
    :cond_f
    move v11, v15

    .line 822
    const/4 v2, 0x1

    .line 823
    goto :goto_f

    .line 824
    :catchall_a
    move-exception v0

    .line 825
    const/4 v11, 0x0

    .line 826
    const/16 v17, 0x0

    .line 827
    .line 828
    goto :goto_10

    .line 829
    :cond_10
    const/4 v2, 0x1

    .line 830
    goto :goto_e

    .line 831
    :cond_11
    :try_start_e
    sget-object v0, Lׅ/b40;->y1:Lׅ/hh;

    .line 832
    .line 833
    const/4 v2, 0x1

    .line 834
    invoke-virtual {v0, v2}, Lׅ/ih;->у(Z)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_a

    .line 835
    .line 836
    .line 837
    :goto_e
    const/4 v11, 0x0

    .line 838
    const/16 v16, 0x0

    .line 839
    .line 840
    :goto_f
    sget-object v0, Lׅ/b40;->y1:Lׅ/hh;

    .line 841
    .line 842
    invoke-virtual {v0, v2}, Lׅ/ih;->у(Z)V

    .line 843
    .line 844
    .line 845
    move/from16 v0, v16

    .line 846
    .line 847
    goto :goto_11

    .line 848
    :goto_10
    :try_start_f
    const-string v2, ""

    .line 849
    .line 850
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_b

    .line 851
    .line 852
    .line 853
    sget-object v0, Lׅ/b40;->y1:Lׅ/hh;

    .line 854
    .line 855
    const/4 v2, 0x1

    .line 856
    invoke-virtual {v0, v2}, Lׅ/ih;->у(Z)V

    .line 857
    .line 858
    .line 859
    move/from16 v0, v17

    .line 860
    .line 861
    :goto_11
    filled-new-array {v0, v11}, [I

    .line 862
    .line 863
    .line 864
    move-result-object v10

    .line 865
    goto :goto_12

    .line 866
    :catchall_b
    move-exception v0

    .line 867
    const/4 v2, 0x1

    .line 868
    sget-object v3, Lׅ/b40;->y1:Lׅ/hh;

    .line 869
    .line 870
    invoke-virtual {v3, v2}, Lׅ/ih;->у(Z)V

    .line 871
    .line 872
    .line 873
    throw v0

    .line 874
    :cond_12
    const/4 v10, 0x0

    .line 875
    :goto_12
    iget-object v0, v5, Lׅ/js1;->B:Landroid/os/Handler;

    .line 876
    .line 877
    new-instance v2, Lׅ/m;

    .line 878
    .line 879
    const/16 v3, 0x10

    .line 880
    .line 881
    invoke-direct {v2, v5, v10, v6, v3}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 882
    .line 883
    .line 884
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 885
    .line 886
    .line 887
    return-void

    .line 888
    :pswitch_7
    iget-object v0, v1, Lׅ/us1;->A:Ljava/lang/Object;

    .line 889
    .line 890
    check-cast v0, Lׅ/nt1;

    .line 891
    .line 892
    iget-object v2, v1, Lׅ/us1;->X:Ljava/lang/Object;

    .line 893
    .line 894
    iget-object v0, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 895
    .line 896
    invoke-static {v0, v6}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 897
    .line 898
    .line 899
    move-result-object v0

    .line 900
    check-cast v2, Ljava/lang/Boolean;

    .line 901
    .line 902
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 903
    .line 904
    .line 905
    move-result v2

    .line 906
    const v3, 0x7f0d048f

    .line 907
    .line 908
    .line 909
    const/4 v4, 0x0

    .line 910
    const/4 v5, 0x0

    .line 911
    invoke-interface {v0, v3, v2, v5, v4}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 912
    .line 913
    .line 914
    return-void

    .line 915
    :pswitch_8
    iget-object v0, v1, Lׅ/us1;->A:Ljava/lang/Object;

    .line 916
    .line 917
    check-cast v0, Lׅ/yp1;

    .line 918
    .line 919
    iget-object v2, v1, Lׅ/us1;->X:Ljava/lang/Object;

    .line 920
    .line 921
    iget-object v3, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 922
    .line 923
    const-string v4, "process_cues"

    .line 924
    .line 925
    invoke-virtual {v3, v4}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 926
    .line 927
    .line 928
    move-result-object v3

    .line 929
    check-cast v3, Landroid/preference/SwitchPreference;

    .line 930
    .line 931
    if-eqz v3, :cond_13

    .line 932
    .line 933
    check-cast v2, Ljava/lang/Boolean;

    .line 934
    .line 935
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 936
    .line 937
    .line 938
    move-result v2

    .line 939
    invoke-virtual {v3, v2}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 940
    .line 941
    .line 942
    :cond_13
    iget-object v4, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 943
    .line 944
    const-string v5, "pref process_cues"

    .line 945
    .line 946
    sget-boolean v0, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 947
    .line 948
    const/4 v6, 0x0

    .line 949
    const/4 v7, 0x0

    .line 950
    const/4 v8, 0x0

    .line 951
    const/4 v9, 0x0

    .line 952
    const/4 v10, 0x0

    .line 953
    const/4 v11, 0x0

    .line 954
    const/4 v12, 0x0

    .line 955
    const/4 v13, 0x0

    .line 956
    invoke-static/range {v4 .. v13}, Lׅ/rs2;->о(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 957
    .line 958
    .line 959
    return-void

    .line 960
    :pswitch_9
    iget-object v0, v1, Lׅ/us1;->A:Ljava/lang/Object;

    .line 961
    .line 962
    check-cast v0, Lׅ/ct1;

    .line 963
    .line 964
    iget-object v4, v1, Lׅ/us1;->X:Ljava/lang/Object;

    .line 965
    .line 966
    check-cast v4, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 967
    .line 968
    invoke-static {v2, v3}, Landroid/os/SystemClock;->sleep(J)V

    .line 969
    .line 970
    .line 971
    iget-object v2, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 972
    .line 973
    iget-object v3, v0, Lׅ/js1;->Р:Lׅ/mg1;

    .line 974
    .line 975
    const/4 v5, 0x0

    .line 976
    invoke-static {v2, v3, v5}, Lׅ/uh;->С(Landroid/content/Context;Lׅ/mg1;Z)[I

    .line 977
    .line 978
    .line 979
    move-result-object v2

    .line 980
    iget-object v3, v0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 981
    .line 982
    new-instance v5, Lׅ/m;

    .line 983
    .line 984
    const/16 v6, 0xd

    .line 985
    .line 986
    invoke-direct {v5, v0, v2, v4, v6}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 987
    .line 988
    .line 989
    invoke-virtual {v3, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 990
    .line 991
    .line 992
    return-void

    .line 993
    :pswitch_a
    iget-object v0, v1, Lׅ/us1;->A:Ljava/lang/Object;

    .line 994
    .line 995
    check-cast v0, Lׅ/xs1;

    .line 996
    .line 997
    iget-object v2, v1, Lׅ/us1;->X:Ljava/lang/Object;

    .line 998
    .line 999
    check-cast v2, Ljava/lang/Boolean;

    .line 1000
    .line 1001
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1002
    .line 1003
    .line 1004
    move-result v2

    .line 1005
    if-eqz v2, :cond_14

    .line 1006
    .line 1007
    new-instance v2, Lׅ/ws1;

    .line 1008
    .line 1009
    const/4 v5, 0x0

    .line 1010
    invoke-direct {v2, v0, v5}, Lׅ/ws1;-><init>(Lׅ/js1;I)V

    .line 1011
    .line 1012
    .line 1013
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 1014
    .line 1015
    .line 1016
    goto :goto_13

    .line 1017
    :cond_14
    iget-object v6, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 1018
    .line 1019
    const-string v7, "pref skip_video disabled"

    .line 1020
    .line 1021
    sget-boolean v0, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 1022
    .line 1023
    const/4 v8, 0x0

    .line 1024
    const/4 v9, 0x0

    .line 1025
    const/4 v10, 0x0

    .line 1026
    const/4 v11, 0x0

    .line 1027
    const/4 v12, 0x0

    .line 1028
    const/4 v13, 0x0

    .line 1029
    const/4 v14, 0x0

    .line 1030
    const/4 v15, 0x0

    .line 1031
    invoke-static/range {v6 .. v15}, Lׅ/rs2;->о(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 1032
    .line 1033
    .line 1034
    :goto_13
    return-void

    .line 1035
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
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
