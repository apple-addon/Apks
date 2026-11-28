.class public final synthetic Lׅ/tq1;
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
    iput p2, p0, Lׅ/tq1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/tq1;->X:Ljava/lang/Object;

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
    iget-object v0, p0, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/f22;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/tq1;->X:Ljava/lang/Object;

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
    iget-object v2, v0, Lׅ/f22;->В:Lׅ/j22;

    .line 20
    .line 21
    iget-boolean v3, v2, Lׅ/j22;->А:Z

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
    invoke-virtual {v2}, Lׅ/j22;->В()Lׅ/k22;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_2

    .line 32
    .line 33
    iget-object v2, v0, Lׅ/f22;->A:Lׅ/ev0;

    .line 34
    .line 35
    invoke-virtual {v2}, Lׅ/ev0;->А()Z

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
    iget-object v2, v0, Lׅ/f22;->х:Lׅ/ls0;

    .line 50
    .line 51
    iget-object v3, v0, Lׅ/f22;->А:Lׅ/ul0;

    .line 52
    .line 53
    iget-object v4, v3, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v4, Lkotlin/collections/ArrayDeque;

    .line 56
    .line 57
    monitor-enter v4

    .line 58
    :try_start_0
    iget-object v3, v3, Lׅ/ul0;->A:Ljava/lang/Object;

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
    iget-object v0, v0, Lׅ/f22;->В:Lׅ/j22;

    .line 68
    .line 69
    const-string v4, "tracer"

    .line 70
    .line 71
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iget-object v0, v0, Lׅ/j22;->X:Lׅ/xz1;

    .line 75
    .line 76
    invoke-virtual {v0}, Lׅ/xz1;->d()Lkotlin/collections/builders/ListBuilder;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const/4 v4, 0x0

    .line 81
    invoke-virtual {v2, v1, v4, v3, v0}, Lׅ/ls0;->a0(Ljava/lang/Throwable;Ljava/lang/String;Ljava/util/List;Lkotlin/collections/builders/ListBuilder;)V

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
    iput-boolean v4, v2, Lׅ/j22;->А:Z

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
    iput-boolean v4, v0, Lׅ/f22;->Х:Z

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
    iget v0, v1, Lׅ/tq1;->B:I

    .line 4
    .line 5
    const-wide/16 v2, 0x1f4

    .line 6
    .line 7
    const/4 v4, 0x3

    .line 8
    const/16 v5, 0x10

    .line 9
    .line 10
    const v6, 0x7f0d0034

    .line 11
    .line 12
    .line 13
    const/4 v7, 0x2

    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v9, 0x1

    .line 16
    const/4 v10, 0x0

    .line 17
    packed-switch v0, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Lׅ/k52;

    .line 23
    .line 24
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v2, Landroid/hardware/usb/UsbDevice;

    .line 27
    .line 28
    iget-object v3, v0, Lׅ/k52;->X:Landroid/hardware/usb/UsbDeviceConnection;

    .line 29
    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    const-string v2, "UsbxService"

    .line 33
    .line 34
    iget-object v0, v0, Lׅ/k52;->x:Landroid/hardware/usb/UsbDevice;

    .line 35
    .line 36
    new-instance v3, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    const-string v4, "onDeviceGranted already connected, ignore _lastDevice="

    .line 39
    .line 40
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {v2, v0, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 51
    .line 52
    .line 53
    goto/16 :goto_3

    .line 54
    .line 55
    :cond_0
    iget-object v3, v0, Lׅ/k52;->Х:Ljava/lang/Object;

    .line 56
    .line 57
    monitor-enter v3

    .line 58
    :try_start_0
    iput-object v2, v0, Lׅ/k52;->x:Landroid/hardware/usb/UsbDevice;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 59
    .line 60
    monitor-exit v3

    .line 61
    :try_start_1
    iget-object v3, v0, Lׅ/k52;->y:Lׅ/sx1;

    .line 62
    .line 63
    iget-object v3, v3, Lׅ/sx1;->y:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v3, Landroid/hardware/usb/UsbManager;

    .line 66
    .line 67
    invoke-virtual {v3, v2}, Landroid/hardware/usb/UsbManager;->openDevice(Landroid/hardware/usb/UsbDevice;)Landroid/hardware/usb/UsbDeviceConnection;

    .line 68
    .line 69
    .line 70
    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 71
    :try_start_2
    new-instance v4, Lׅ/iv0;

    .line 72
    .line 73
    invoke-direct {v4}, Lׅ/iv0;-><init>()V

    .line 74
    .line 75
    .line 76
    iget v9, v4, Lׅ/iv0;->B:I

    .line 77
    .line 78
    const/16 v11, 0x20

    .line 79
    .line 80
    add-int/2addr v9, v11

    .line 81
    iget-object v12, v4, Lׅ/iv0;->В:[B

    .line 82
    .line 83
    array-length v12, v12

    .line 84
    if-le v9, v12, :cond_1

    .line 85
    .line 86
    mul-int/lit8 v9, v9, 0x2

    .line 87
    .line 88
    invoke-static {v5, v9}, Ljava/lang/Math;->max(II)I

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    invoke-virtual {v4, v7}, Lׅ/iv0;->X(I)[B

    .line 93
    .line 94
    .line 95
    :cond_1
    iget-object v7, v4, Lׅ/iv0;->В:[B

    .line 96
    .line 97
    iget v9, v0, Lׅ/k52;->А:I

    .line 98
    .line 99
    invoke-static {v10, v9, v7}, Lׅ/ww0;->V(II[B)V

    .line 100
    .line 101
    .line 102
    const v9, -0xe0d0c0c

    .line 103
    .line 104
    .line 105
    invoke-static {v5, v9, v7}, Lׅ/ww0;->V(II[B)V

    .line 106
    .line 107
    .line 108
    const/16 v9, 0x14

    .line 109
    .line 110
    invoke-static {v9, v5, v7}, Lׅ/ww0;->V(II[B)V

    .line 111
    .line 112
    .line 113
    const/16 v5, 0x18

    .line 114
    .line 115
    invoke-static {v5, v10, v7}, Lׅ/ww0;->V(II[B)V

    .line 116
    .line 117
    .line 118
    const/16 v5, 0x1c

    .line 119
    .line 120
    invoke-static {v5, v10, v7}, Lׅ/ww0;->V(II[B)V

    .line 121
    .line 122
    .line 123
    iput v11, v4, Lׅ/iv0;->B:I

    .line 124
    .line 125
    invoke-virtual {v3}, Landroid/hardware/usb/UsbDeviceConnection;->getFileDescriptor()I

    .line 126
    .line 127
    .line 128
    move-result v7

    .line 129
    if-lez v7, :cond_4

    .line 130
    .line 131
    iget-object v9, v0, Lׅ/k52;->х:Lׅ/mm;

    .line 132
    .line 133
    invoke-virtual {v2}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v12

    .line 137
    iget-object v13, v9, Lׅ/mm;->x:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v13, Ljava/lang/String;

    .line 140
    .line 141
    if-eqz v13, :cond_2

    .line 142
    .line 143
    iget-object v13, v9, Lׅ/mm;->B:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v13, Landroid/content/Context;

    .line 146
    .line 147
    iget-object v14, v9, Lׅ/mm;->y:Ljava/lang/Object;

    .line 148
    .line 149
    check-cast v14, Lׅ/j52;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 150
    .line 151
    :try_start_3
    invoke-virtual {v13, v14}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 152
    .line 153
    .line 154
    :catchall_0
    :try_start_4
    iput-object v8, v9, Lׅ/mm;->x:Ljava/lang/Object;

    .line 155
    .line 156
    :cond_2
    iput-object v12, v9, Lׅ/mm;->x:Ljava/lang/Object;

    .line 157
    .line 158
    new-instance v12, Landroid/content/IntentFilter;

    .line 159
    .line 160
    const-string v13, "android.hardware.usb.action.USB_DEVICE_DETACHED"

    .line 161
    .line 162
    invoke-direct {v12, v13}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    iget-object v13, v9, Lׅ/mm;->B:Ljava/lang/Object;

    .line 166
    .line 167
    check-cast v13, Landroid/content/Context;

    .line 168
    .line 169
    iget-object v14, v9, Lׅ/mm;->y:Ljava/lang/Object;

    .line 170
    .line 171
    check-cast v14, Lׅ/j52;

    .line 172
    .line 173
    iget-object v9, v9, Lׅ/mm;->A:Ljava/lang/Object;

    .line 174
    .line 175
    check-cast v9, Landroid/os/Handler;

    .line 176
    .line 177
    const/4 v15, 0x4

    .line 178
    invoke-static {v13, v14, v12, v9, v15}, Lׅ/t8;->К(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v4, v7}, Lׅ/iv0;->A(I)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v2}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v7

    .line 188
    const/16 v9, 0x100

    .line 189
    .line 190
    invoke-static {v7, v9}, Lkotlin/text/StringsKt;->take(Ljava/lang/String;I)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v7

    .line 194
    invoke-static {v7}, Lkotlin/text/StringsKt;->encodeToByteArray(Ljava/lang/String;)[B

    .line 195
    .line 196
    .line 197
    move-result-object v7

    .line 198
    array-length v12, v7

    .line 199
    invoke-virtual {v4, v12}, Lׅ/iv0;->A(I)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v4, v7}, Lׅ/iv0;->B([B)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v2}, Landroid/hardware/usb/UsbDevice;->getProductName()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v7

    .line 209
    if-nez v7, :cond_3

    .line 210
    .line 211
    const-string v7, ""

    .line 212
    .line 213
    goto :goto_0

    .line 214
    :catchall_1
    move-exception v0

    .line 215
    move-object v8, v3

    .line 216
    goto :goto_1

    .line 217
    :cond_3
    :goto_0
    invoke-static {v7, v9}, Lkotlin/text/StringsKt;->take(Ljava/lang/String;I)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v7

    .line 221
    invoke-static {v7}, Lkotlin/text/StringsKt;->encodeToByteArray(Ljava/lang/String;)[B

    .line 222
    .line 223
    .line 224
    move-result-object v7

    .line 225
    array-length v9, v7

    .line 226
    invoke-virtual {v4, v9}, Lׅ/iv0;->A(I)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v4, v7}, Lׅ/iv0;->B([B)V

    .line 230
    .line 231
    .line 232
    iget v7, v4, Lׅ/iv0;->B:I

    .line 233
    .line 234
    sub-int/2addr v7, v11

    .line 235
    invoke-virtual {v4, v5, v7}, Lׅ/iv0;->x(II)V

    .line 236
    .line 237
    .line 238
    iget-object v5, v4, Lׅ/iv0;->В:[B

    .line 239
    .line 240
    iget v4, v4, Lׅ/iv0;->B:I

    .line 241
    .line 242
    invoke-static {v5, v10, v4}, Ljava/nio/ByteBuffer;->wrap([BII)Ljava/nio/ByteBuffer;

    .line 243
    .line 244
    .line 245
    move-result-object v4

    .line 246
    sget-object v5, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 247
    .line 248
    invoke-virtual {v4, v5}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 249
    .line 250
    .line 251
    move-result-object v4

    .line 252
    iget-object v5, v0, Lׅ/k52;->B:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 253
    .line 254
    invoke-virtual {v5, v4}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->B(Ljava/nio/ByteBuffer;)Z

    .line 255
    .line 256
    .line 257
    move-result v4

    .line 258
    if-eqz v4, :cond_4

    .line 259
    .line 260
    iput-object v3, v0, Lׅ/k52;->X:Landroid/hardware/usb/UsbDeviceConnection;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 261
    .line 262
    :try_start_5
    iget-object v0, v0, Lׅ/k52;->В:Landroid/content/Context;

    .line 263
    .line 264
    invoke-static {v0, v6}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    invoke-virtual {v2}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    const v4, 0x7f0d00d2

    .line 273
    .line 274
    .line 275
    const/16 v5, 0x3001

    .line 276
    .line 277
    invoke-interface {v0, v4, v5, v10, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 278
    .line 279
    .line 280
    goto :goto_2

    .line 281
    :catchall_2
    move-exception v0

    .line 282
    goto :goto_1

    .line 283
    :cond_4
    move-object v8, v3

    .line 284
    goto :goto_2

    .line 285
    :goto_1
    const-string v3, "UsbxService"

    .line 286
    .line 287
    invoke-virtual {v2}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v4

    .line 291
    invoke-virtual {v2}, Landroid/hardware/usb/UsbDevice;->getProductName()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v2

    .line 295
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v5

    .line 299
    const-string v6, "FAILED device="

    .line 300
    .line 301
    const-string v7, " "

    .line 302
    .line 303
    const-string v9, ": "

    .line 304
    .line 305
    invoke-static {v6, v4, v7, v2, v9}, Lׅ/cz0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    move-result-object v2

    .line 309
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v2

    .line 316
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 317
    .line 318
    .line 319
    :goto_2
    if-eqz v8, :cond_5

    .line 320
    .line 321
    invoke-virtual {v8}, Landroid/hardware/usb/UsbDeviceConnection;->close()V

    .line 322
    .line 323
    .line 324
    :cond_5
    :goto_3
    return-void

    .line 325
    :catchall_3
    move-exception v0

    .line 326
    monitor-exit v3

    .line 327
    throw v0

    .line 328
    :pswitch_0
    invoke-direct {v1}, Lׅ/tq1;->В()V

    .line 329
    .line 330
    .line 331
    return-void

    .line 332
    :pswitch_1
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 333
    .line 334
    check-cast v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 335
    .line 336
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 337
    .line 338
    check-cast v2, Lcom/maxmpz/audioplayer/MainActivity;

    .line 339
    .line 340
    sget v3, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->R:I

    .line 341
    .line 342
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 343
    .line 344
    .line 345
    move-result v3

    .line 346
    if-eqz v3, :cond_7

    .line 347
    .line 348
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 349
    .line 350
    .line 351
    move-result v3

    .line 352
    if-nez v3, :cond_7

    .line 353
    .line 354
    invoke-virtual {v2}, Landroid/app/Activity;->isDestroyed()Z

    .line 355
    .line 356
    .line 357
    move-result v3

    .line 358
    if-nez v3, :cond_7

    .line 359
    .line 360
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/MainActivity;->isBlendedPortraitWindow()Z

    .line 361
    .line 362
    .line 363
    move-result v3

    .line 364
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->w:Lׅ/ep0;

    .line 365
    .line 366
    if-eqz v4, :cond_6

    .line 367
    .line 368
    goto :goto_4

    .line 369
    :cond_6
    const/4 v9, 0x0

    .line 370
    :goto_4
    if-eq v9, v3, :cond_7

    .line 371
    .line 372
    invoke-virtual {v2, v3}, Lcom/maxmpz/audioplayer/MainActivity;->recreateForBlendedWindow(Z)V

    .line 373
    .line 374
    .line 375
    goto :goto_5

    .line 376
    :cond_7
    iput-boolean v10, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->N:Z

    .line 377
    .line 378
    :goto_5
    return-void

    .line 379
    :pswitch_2
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 380
    .line 381
    check-cast v0, Lׅ/v12;

    .line 382
    .line 383
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 384
    .line 385
    check-cast v2, Landroid/content/Intent;

    .line 386
    .line 387
    invoke-virtual {v0, v2}, Lׅ/v12;->P(Landroid/content/Intent;)V

    .line 388
    .line 389
    .line 390
    return-void

    .line 391
    :pswitch_3
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 392
    .line 393
    check-cast v0, Lcom/viewpagerindicator/TabPageIndicator;

    .line 394
    .line 395
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 396
    .line 397
    check-cast v2, Landroid/view/View;

    .line 398
    .line 399
    sget v3, Lcom/viewpagerindicator/TabPageIndicator;->P:I

    .line 400
    .line 401
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 402
    .line 403
    .line 404
    move-result v3

    .line 405
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 406
    .line 407
    .line 408
    move-result v4

    .line 409
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 410
    .line 411
    .line 412
    move-result v2

    .line 413
    sub-int/2addr v4, v2

    .line 414
    div-int/2addr v4, v7

    .line 415
    sub-int/2addr v3, v4

    .line 416
    invoke-virtual {v0, v3, v10}, Landroid/widget/HorizontalScrollView;->smoothScrollTo(II)V

    .line 417
    .line 418
    .line 419
    iput-object v8, v0, Lcom/viewpagerindicator/TabPageIndicator;->B:Lׅ/tq1;

    .line 420
    .line 421
    return-void

    .line 422
    :pswitch_4
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 423
    .line 424
    check-cast v0, Lׅ/iv1;

    .line 425
    .line 426
    iget-object v12, v0, Lׅ/iv1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 427
    .line 428
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 429
    .line 430
    check-cast v2, Lׅ/hv1;

    .line 431
    .line 432
    iget-object v3, v0, Lׅ/pv1;->B:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 433
    .line 434
    if-eqz v2, :cond_8

    .line 435
    .line 436
    iget-object v4, v2, Lׅ/hv1;->А:Ljava/lang/Object;

    .line 437
    .line 438
    move-object v8, v4

    .line 439
    check-cast v8, Lׅ/vp0;

    .line 440
    .line 441
    :cond_8
    if-eqz v2, :cond_9

    .line 442
    .line 443
    instance-of v4, v8, Lׅ/nv1;

    .line 444
    .line 445
    if-eqz v4, :cond_9

    .line 446
    .line 447
    new-instance v11, Lׅ/fv1;

    .line 448
    .line 449
    iget-object v13, v0, Lׅ/iv1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 450
    .line 451
    move-object v14, v8

    .line 452
    check-cast v14, Lׅ/nv1;

    .line 453
    .line 454
    iget-wide v3, v2, Lׅ/hv1;->В:J

    .line 455
    .line 456
    iget-object v2, v2, Lׅ/hv1;->B:Ljava/lang/String;

    .line 457
    .line 458
    new-instance v5, Lׅ/qe1;

    .line 459
    .line 460
    const/16 v6, 0xc

    .line 461
    .line 462
    invoke-direct {v5, v6, v0}, Lׅ/qe1;-><init>(ILjava/lang/Object;)V

    .line 463
    .line 464
    .line 465
    const/16 v18, 0x0

    .line 466
    .line 467
    move-object/from16 v17, v2

    .line 468
    .line 469
    move-wide v15, v3

    .line 470
    move-object/from16 v19, v5

    .line 471
    .line 472
    invoke-direct/range {v11 .. v19}, Lׅ/fv1;-><init>(Lׅ/m81;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lׅ/nv1;JLjava/lang/String;Ljava/lang/String;Lׅ/qe1;)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {v11}, Lׅ/fv1;->B()V

    .line 476
    .line 477
    .line 478
    goto :goto_8

    .line 479
    :cond_9
    invoke-virtual {v3}, Landroid/app/Activity;->isFinishing()Z

    .line 480
    .line 481
    .line 482
    move-result v0

    .line 483
    if-nez v0, :cond_d

    .line 484
    .line 485
    invoke-virtual {v3}, Landroid/app/Activity;->isDestroyed()Z

    .line 486
    .line 487
    .line 488
    move-result v0

    .line 489
    if-eqz v0, :cond_a

    .line 490
    .line 491
    goto :goto_7

    .line 492
    :cond_a
    instance-of v0, v8, Lׅ/ov1;

    .line 493
    .line 494
    if-eqz v0, :cond_b

    .line 495
    .line 496
    check-cast v8, Lׅ/ov1;

    .line 497
    .line 498
    iget-object v0, v8, Lׅ/ov1;->о:Ljava/lang/String;

    .line 499
    .line 500
    new-array v2, v9, [Ljava/lang/Object;

    .line 501
    .line 502
    aput-object v0, v2, v10

    .line 503
    .line 504
    const v0, 0x7f0809b9

    .line 505
    .line 506
    .line 507
    invoke-virtual {v3, v0, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    goto :goto_6

    .line 512
    :cond_b
    instance-of v0, v8, Lׅ/mv1;

    .line 513
    .line 514
    if-eqz v0, :cond_c

    .line 515
    .line 516
    const v0, 0x7f0809b5

    .line 517
    .line 518
    .line 519
    invoke-virtual {v3, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    goto :goto_6

    .line 524
    :cond_c
    const v0, 0x7f0803e3

    .line 525
    .line 526
    .line 527
    invoke-virtual {v3, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 528
    .line 529
    .line 530
    move-result-object v0

    .line 531
    :goto_6
    const v2, 0x7f080707

    .line 532
    .line 533
    .line 534
    invoke-static {v12, v2, v0, v9}, Lׅ/gv1;->В(Lׅ/m81;ILjava/lang/String;Z)V

    .line 535
    .line 536
    .line 537
    goto :goto_8

    .line 538
    :cond_d
    :goto_7
    const-string v0, "SkinSettingsImporterHelper"

    .line 539
    .line 540
    new-instance v2, Ljava/lang/StringBuilder;

    .line 541
    .line 542
    const-string v3, "handleParsed activity is gone result="

    .line 543
    .line 544
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 548
    .line 549
    .line 550
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object v2

    .line 554
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 555
    .line 556
    .line 557
    :goto_8
    return-void

    .line 558
    :pswitch_5
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 559
    .line 560
    check-cast v0, Lׅ/fv1;

    .line 561
    .line 562
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 563
    .line 564
    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 565
    .line 566
    iget-object v0, v0, Lׅ/fv1;->X:Lkotlin/jvm/functions/Function0;

    .line 567
    .line 568
    if-eqz v0, :cond_e

    .line 569
    .line 570
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 571
    .line 572
    .line 573
    :cond_e
    sget-object v0, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 574
    .line 575
    new-instance v3, Lׅ/yu;

    .line 576
    .line 577
    const/4 v4, 0x6

    .line 578
    invoke-direct {v3, v2, v4}, Lׅ/yu;-><init>(Lkotlin/jvm/functions/Function0;I)V

    .line 579
    .line 580
    .line 581
    const-wide/16 v4, 0x33

    .line 582
    .line 583
    invoke-virtual {v0, v3, v4, v5}, Lׅ/u90;->B(Ljava/lang/Runnable;J)V

    .line 584
    .line 585
    .line 586
    return-void

    .line 587
    :pswitch_6
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 588
    .line 589
    check-cast v0, Lׅ/iu1;

    .line 590
    .line 591
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 592
    .line 593
    check-cast v2, Landroid/os/IBinder;

    .line 594
    .line 595
    iget-object v3, v0, Lׅ/iu1;->х:Ljava/util/HashSet;

    .line 596
    .line 597
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 598
    .line 599
    .line 600
    move-result-object v3

    .line 601
    :goto_9
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 602
    .line 603
    .line 604
    move-result v4

    .line 605
    if-eqz v4, :cond_f

    .line 606
    .line 607
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 608
    .line 609
    .line 610
    move-result-object v4

    .line 611
    check-cast v4, Landroid/content/ServiceConnection;

    .line 612
    .line 613
    iget-object v5, v0, Lׅ/iu1;->Х:Landroid/content/ComponentName;

    .line 614
    .line 615
    invoke-interface {v4, v5, v2}, Landroid/content/ServiceConnection;->onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V

    .line 616
    .line 617
    .line 618
    goto :goto_9

    .line 619
    :cond_f
    return-void

    .line 620
    :pswitch_7
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 621
    .line 622
    check-cast v0, Lcom/maxmpz/audioplayer/preference/SettingsLicenseActivity;

    .line 623
    .line 624
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 625
    .line 626
    iget-object v3, v0, Lcom/maxmpz/audioplayer/preference/SettingsLicenseActivity;->A:Landroid/webkit/WebView;

    .line 627
    .line 628
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 629
    .line 630
    .line 631
    move-result-object v5

    .line 632
    const-string v6, "text/html"

    .line 633
    .line 634
    const-string v7, "utf-8"

    .line 635
    .line 636
    const/4 v8, 0x0

    .line 637
    const/4 v4, 0x0

    .line 638
    invoke-virtual/range {v3 .. v8}, Landroid/webkit/WebView;->loadDataWithBaseURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 639
    .line 640
    .line 641
    return-void

    .line 642
    :pswitch_8
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 643
    .line 644
    check-cast v0, Lׅ/lo1;

    .line 645
    .line 646
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 647
    .line 648
    check-cast v2, Landroid/preference/Preference;

    .line 649
    .line 650
    invoke-virtual {v0}, Lׅ/yq1;->h()V

    .line 651
    .line 652
    .line 653
    sget-object v3, Lׅ/q20;->с:Lׅ/pt1;

    .line 654
    .line 655
    iget v3, v3, Lׅ/zf0;->А:I

    .line 656
    .line 657
    if-eq v3, v7, :cond_10

    .line 658
    .line 659
    if-eq v3, v4, :cond_10

    .line 660
    .line 661
    iget-object v0, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 662
    .line 663
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 664
    .line 665
    .line 666
    goto :goto_a

    .line 667
    :cond_10
    iget-object v0, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 668
    .line 669
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 670
    .line 671
    .line 672
    :goto_a
    return-void

    .line 673
    :pswitch_9
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 674
    .line 675
    check-cast v0, Lׅ/lo1;

    .line 676
    .line 677
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 678
    .line 679
    check-cast v2, Ljava/lang/Boolean;

    .line 680
    .line 681
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 682
    .line 683
    .line 684
    move-result v2

    .line 685
    if-eqz v2, :cond_11

    .line 686
    .line 687
    iget-object v2, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 688
    .line 689
    invoke-static {v2}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    .line 690
    .line 691
    .line 692
    move-result-object v2

    .line 693
    check-cast v2, Lׅ/sv1;

    .line 694
    .line 695
    invoke-virtual {v2}, Lׅ/sv1;->O()V

    .line 696
    .line 697
    .line 698
    sget-object v2, Lׅ/p20;->L0:Lׅ/pt1;

    .line 699
    .line 700
    iget v3, v2, Lׅ/zf0;->А:I

    .line 701
    .line 702
    if-eq v3, v4, :cond_12

    .line 703
    .line 704
    invoke-virtual {v2, v4}, Lׅ/zf0;->у(I)V

    .line 705
    .line 706
    .line 707
    sget-object v2, Lׅ/p20;->Н:Lׅ/p20;

    .line 708
    .line 709
    invoke-virtual {v2, v10}, Lׅ/m30;->c(Z)V

    .line 710
    .line 711
    .line 712
    invoke-virtual {v0, v9}, Lׅ/yq1;->l(Z)V

    .line 713
    .line 714
    .line 715
    goto :goto_b

    .line 716
    :cond_11
    sget-object v2, Lׅ/p20;->L0:Lׅ/pt1;

    .line 717
    .line 718
    iget v3, v2, Lׅ/zf0;->А:I

    .line 719
    .line 720
    if-ne v3, v4, :cond_12

    .line 721
    .line 722
    invoke-virtual {v2, v10}, Lׅ/zf0;->у(I)V

    .line 723
    .line 724
    .line 725
    sget-object v2, Lׅ/p20;->Н:Lׅ/p20;

    .line 726
    .line 727
    invoke-virtual {v2, v10}, Lׅ/m30;->c(Z)V

    .line 728
    .line 729
    .line 730
    invoke-virtual {v0, v9}, Lׅ/yq1;->l(Z)V

    .line 731
    .line 732
    .line 733
    :cond_12
    :goto_b
    return-void

    .line 734
    :pswitch_a
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 735
    .line 736
    check-cast v0, Lׅ/lo1;

    .line 737
    .line 738
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 739
    .line 740
    check-cast v2, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;

    .line 741
    .line 742
    invoke-virtual {v0}, Lׅ/lo1;->N()V

    .line 743
    .line 744
    .line 745
    invoke-virtual {v2}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 746
    .line 747
    .line 748
    move-result-object v3

    .line 749
    invoke-virtual {v0}, Lׅ/yq1;->P()Landroid/widget/ListView;

    .line 750
    .line 751
    .line 752
    move-result-object v4

    .line 753
    if-eqz v4, :cond_13

    .line 754
    .line 755
    invoke-virtual {v4}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    .line 756
    .line 757
    .line 758
    move-result-object v5

    .line 759
    goto :goto_c

    .line 760
    :cond_13
    move-object v5, v8

    .line 761
    :goto_c
    if-eqz v3, :cond_15

    .line 762
    .line 763
    if-eqz v5, :cond_15

    .line 764
    .line 765
    invoke-static {v5, v2}, Lׅ/yq1;->K(Landroid/widget/ListAdapter;Landroid/preference/Preference;)I

    .line 766
    .line 767
    .line 768
    move-result v2

    .line 769
    if-ltz v2, :cond_14

    .line 770
    .line 771
    invoke-virtual {v4}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 772
    .line 773
    .line 774
    move-result v5

    .line 775
    sub-int/2addr v2, v5

    .line 776
    invoke-virtual {v4, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 777
    .line 778
    .line 779
    move-result-object v8

    .line 780
    :cond_14
    if-eqz v8, :cond_15

    .line 781
    .line 782
    iget-object v2, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 783
    .line 784
    invoke-virtual {v2}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 785
    .line 786
    .line 787
    move-result-object v2

    .line 788
    const-string v5, "keep_in_view_key"

    .line 789
    .line 790
    invoke-virtual {v2, v5, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 791
    .line 792
    .line 793
    const-string v3, "keep_in_view_top"

    .line 794
    .line 795
    invoke-virtual {v8}, Landroid/view/View;->getTop()I

    .line 796
    .line 797
    .line 798
    move-result v5

    .line 799
    invoke-virtual {v4}, Landroid/view/View;->getPaddingTop()I

    .line 800
    .line 801
    .line 802
    move-result v4

    .line 803
    sub-int/2addr v5, v4

    .line 804
    invoke-static {v10, v5}, Ljava/lang/Math;->max(II)I

    .line 805
    .line 806
    .line 807
    move-result v4

    .line 808
    invoke-virtual {v2, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 809
    .line 810
    .line 811
    :cond_15
    invoke-virtual {v0, v9}, Lׅ/yq1;->l(Z)V

    .line 812
    .line 813
    .line 814
    return-void

    .line 815
    :pswitch_b
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 816
    .line 817
    move-object v4, v0

    .line 818
    check-cast v4, Lׅ/cs1;

    .line 819
    .line 820
    iget-object v0, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 821
    .line 822
    move-object v5, v0

    .line 823
    check-cast v5, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 824
    .line 825
    invoke-static {v2, v3}, Landroid/os/SystemClock;->sleep(J)V

    .line 826
    .line 827
    .line 828
    iget-object v0, v4, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 829
    .line 830
    const-string v2, "subDir="

    .line 831
    .line 832
    const-string v3, "AppCacheDirs"

    .line 833
    .line 834
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 835
    .line 836
    const/16 v7, 0x1d

    .line 837
    .line 838
    if-ne v6, v7, :cond_1f

    .line 839
    .line 840
    :try_start_6
    const-string v6, "milk_presets"

    .line 841
    .line 842
    const-string v7, "music"

    .line 843
    .line 844
    const-string v11, "skins"

    .line 845
    .line 846
    filled-new-array {v6, v7, v11}, [Ljava/lang/String;

    .line 847
    .line 848
    .line 849
    move-result-object v6

    .line 850
    invoke-static {v0}, Lׅ/tt0;->o(Landroid/content/Context;)Ljava/io/File;

    .line 851
    .line 852
    .line 853
    move-result-object v7

    .line 854
    invoke-virtual {v7}, Ljava/io/File;->canWrite()Z

    .line 855
    .line 856
    .line 857
    move-result v11

    .line 858
    if-eqz v11, :cond_1e

    .line 859
    .line 860
    invoke-static {v0, v9}, Lׅ/tt0;->о(Landroid/content/Context;Z)Ljava/io/File;

    .line 861
    .line 862
    .line 863
    move-result-object v11

    .line 864
    invoke-virtual {v7}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 865
    .line 866
    .line 867
    move-result-object v7

    .line 868
    if-eqz v7, :cond_1d

    .line 869
    .line 870
    array-length v12, v7
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_a

    .line 871
    const/4 v13, 0x0

    .line 872
    const/4 v14, 0x0

    .line 873
    const/4 v15, 0x0

    .line 874
    :goto_d
    if-ge v13, v12, :cond_1c

    .line 875
    .line 876
    :try_start_7
    aget-object v10, v7, v13
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_9

    .line 877
    .line 878
    if-eqz v10, :cond_1a

    .line 879
    .line 880
    :try_start_8
    invoke-virtual {v10}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 881
    .line 882
    .line 883
    move-result-object v0

    .line 884
    sget-object v9, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 885
    .line 886
    invoke-virtual {v0, v9}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 887
    .line 888
    .line 889
    move-result-object v0

    .line 890
    invoke-static {v6, v0}, Ljava/util/Arrays;->binarySearch([Ljava/lang/Object;Ljava/lang/Object;)I

    .line 891
    .line 892
    .line 893
    move-result v0

    .line 894
    if-gez v0, :cond_1a

    .line 895
    .line 896
    invoke-virtual {v10}, Ljava/io/File;->isDirectory()Z

    .line 897
    .line 898
    .line 899
    move-result v0

    .line 900
    if-eqz v0, :cond_1a

    .line 901
    .line 902
    invoke-virtual {v10}, Ljava/io/File;->canWrite()Z

    .line 903
    .line 904
    .line 905
    move-result v0

    .line 906
    if-eqz v0, :cond_1a

    .line 907
    .line 908
    new-instance v9, Ljava/io/File;

    .line 909
    .line 910
    invoke-virtual {v10}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 911
    .line 912
    .line 913
    move-result-object v0

    .line 914
    invoke-direct {v9, v11, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 915
    .line 916
    .line 917
    invoke-virtual {v9}, Ljava/io/File;->exists()Z

    .line 918
    .line 919
    .line 920
    move-result v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_8

    .line 921
    if-eqz v0, :cond_19

    .line 922
    .line 923
    move-object/from16 v18, v6

    .line 924
    .line 925
    :try_start_9
    invoke-virtual {v10, v8}, Ljava/io/File;->list(Ljava/io/FilenameFilter;)[Ljava/lang/String;

    .line 926
    .line 927
    .line 928
    move-result-object v6

    .line 929
    if-eqz v6, :cond_18

    .line 930
    .line 931
    array-length v8, v6

    .line 932
    move-object/from16 v20, v6

    .line 933
    .line 934
    const/4 v6, 0x0

    .line 935
    :goto_e
    if-ge v6, v8, :cond_18

    .line 936
    .line 937
    move/from16 v21, v6

    .line 938
    .line 939
    aget-object v6, v20, v21
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 940
    .line 941
    :try_start_a
    const-string v0, "."

    .line 942
    .line 943
    invoke-static {v6, v0}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 944
    .line 945
    .line 946
    move-result v0

    .line 947
    if-nez v0, :cond_17

    .line 948
    .line 949
    new-instance v0, Ljava/io/File;

    .line 950
    .line 951
    invoke-direct {v0, v10, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 952
    .line 953
    .line 954
    invoke-virtual {v0}, Ljava/io/File;->canWrite()Z

    .line 955
    .line 956
    .line 957
    move-result v22
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 958
    if-eqz v22, :cond_17

    .line 959
    .line 960
    move-object/from16 v22, v7

    .line 961
    .line 962
    :try_start_b
    new-instance v7, Ljava/io/File;

    .line 963
    .line 964
    invoke-direct {v7, v9, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 965
    .line 966
    .line 967
    invoke-virtual {v0, v7}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 968
    .line 969
    .line 970
    move-result v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 971
    if-eqz v0, :cond_16

    .line 972
    .line 973
    add-int/lit8 v14, v14, 0x1

    .line 974
    .line 975
    :cond_16
    :goto_f
    move/from16 v23, v8

    .line 976
    .line 977
    goto :goto_11

    .line 978
    :catchall_4
    move-exception v0

    .line 979
    goto :goto_10

    .line 980
    :cond_17
    move-object/from16 v22, v7

    .line 981
    .line 982
    goto :goto_f

    .line 983
    :catchall_5
    move-exception v0

    .line 984
    move-object/from16 v22, v7

    .line 985
    .line 986
    :goto_10
    :try_start_c
    new-instance v7, Ljava/lang/StringBuilder;

    .line 987
    .line 988
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 989
    .line 990
    .line 991
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 992
    .line 993
    .line 994
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 995
    .line 996
    .line 997
    move/from16 v23, v8

    .line 998
    .line 999
    const-string v8, " subFile="

    .line 1000
    .line 1001
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1002
    .line 1003
    .line 1004
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1005
    .line 1006
    .line 1007
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v6

    .line 1011
    invoke-static {v3, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1012
    .line 1013
    .line 1014
    :goto_11
    add-int/lit8 v6, v21, 0x1

    .line 1015
    .line 1016
    move-object/from16 v7, v22

    .line 1017
    .line 1018
    move/from16 v8, v23

    .line 1019
    .line 1020
    goto :goto_e

    .line 1021
    :catchall_6
    move-exception v0

    .line 1022
    goto :goto_14

    .line 1023
    :catchall_7
    move-exception v0

    .line 1024
    :goto_12
    move-object/from16 v22, v7

    .line 1025
    .line 1026
    goto :goto_14

    .line 1027
    :cond_18
    :goto_13
    move-object/from16 v22, v7

    .line 1028
    .line 1029
    goto :goto_15

    .line 1030
    :cond_19
    move-object/from16 v18, v6

    .line 1031
    .line 1032
    move-object/from16 v22, v7

    .line 1033
    .line 1034
    invoke-virtual {v10, v9}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 1035
    .line 1036
    .line 1037
    move-result v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 1038
    if-eqz v0, :cond_1b

    .line 1039
    .line 1040
    add-int/lit8 v15, v15, 0x1

    .line 1041
    .line 1042
    goto :goto_15

    .line 1043
    :catchall_8
    move-exception v0

    .line 1044
    move-object/from16 v18, v6

    .line 1045
    .line 1046
    goto :goto_12

    .line 1047
    :cond_1a
    move-object/from16 v18, v6

    .line 1048
    .line 1049
    goto :goto_13

    .line 1050
    :goto_14
    :try_start_d
    new-instance v6, Ljava/lang/StringBuilder;

    .line 1051
    .line 1052
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 1053
    .line 1054
    .line 1055
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1056
    .line 1057
    .line 1058
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1059
    .line 1060
    .line 1061
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v6

    .line 1065
    invoke-static {v3, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_9

    .line 1066
    .line 1067
    .line 1068
    goto :goto_15

    .line 1069
    :catchall_9
    move-exception v0

    .line 1070
    move v10, v14

    .line 1071
    move/from16 v16, v15

    .line 1072
    .line 1073
    goto :goto_18

    .line 1074
    :cond_1b
    :goto_15
    add-int/lit8 v13, v13, 0x1

    .line 1075
    .line 1076
    move-object/from16 v6, v18

    .line 1077
    .line 1078
    move-object/from16 v7, v22

    .line 1079
    .line 1080
    const/4 v8, 0x0

    .line 1081
    const/4 v9, 0x1

    .line 1082
    const/4 v10, 0x0

    .line 1083
    goto/16 :goto_d

    .line 1084
    .line 1085
    :cond_1c
    move v10, v14

    .line 1086
    const/4 v2, 0x1

    .line 1087
    goto :goto_17

    .line 1088
    :catchall_a
    move-exception v0

    .line 1089
    const/4 v10, 0x0

    .line 1090
    const/16 v16, 0x0

    .line 1091
    .line 1092
    goto :goto_18

    .line 1093
    :cond_1d
    const/4 v2, 0x1

    .line 1094
    goto :goto_16

    .line 1095
    :cond_1e
    :try_start_e
    sget-object v0, Lׅ/p20;->z1:Lׅ/gh;

    .line 1096
    .line 1097
    const/4 v2, 0x1

    .line 1098
    invoke-virtual {v0, v2}, Lׅ/hh;->у(Z)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_a

    .line 1099
    .line 1100
    .line 1101
    :goto_16
    const/4 v10, 0x0

    .line 1102
    const/4 v15, 0x0

    .line 1103
    :goto_17
    sget-object v0, Lׅ/p20;->z1:Lׅ/gh;

    .line 1104
    .line 1105
    invoke-virtual {v0, v2}, Lׅ/hh;->у(Z)V

    .line 1106
    .line 1107
    .line 1108
    goto :goto_19

    .line 1109
    :goto_18
    :try_start_f
    const-string v2, ""

    .line 1110
    .line 1111
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_b

    .line 1112
    .line 1113
    .line 1114
    sget-object v0, Lׅ/p20;->z1:Lׅ/gh;

    .line 1115
    .line 1116
    const/4 v2, 0x1

    .line 1117
    invoke-virtual {v0, v2}, Lׅ/hh;->у(Z)V

    .line 1118
    .line 1119
    .line 1120
    move/from16 v15, v16

    .line 1121
    .line 1122
    :goto_19
    filled-new-array {v15, v10}, [I

    .line 1123
    .line 1124
    .line 1125
    move-result-object v8

    .line 1126
    goto :goto_1a

    .line 1127
    :catchall_b
    move-exception v0

    .line 1128
    const/4 v2, 0x1

    .line 1129
    sget-object v3, Lׅ/p20;->z1:Lׅ/gh;

    .line 1130
    .line 1131
    invoke-virtual {v3, v2}, Lׅ/hh;->у(Z)V

    .line 1132
    .line 1133
    .line 1134
    throw v0

    .line 1135
    :cond_1f
    const/4 v8, 0x0

    .line 1136
    :goto_1a
    iget-object v0, v4, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 1137
    .line 1138
    new-instance v2, Lׅ/m;

    .line 1139
    .line 1140
    const/16 v3, 0x13

    .line 1141
    .line 1142
    invoke-direct {v2, v4, v8, v5, v3}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1143
    .line 1144
    .line 1145
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1146
    .line 1147
    .line 1148
    return-void

    .line 1149
    :pswitch_c
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 1150
    .line 1151
    check-cast v0, Lׅ/cs1;

    .line 1152
    .line 1153
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 1154
    .line 1155
    iget-object v0, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 1156
    .line 1157
    invoke-static {v0, v6}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v0

    .line 1161
    check-cast v2, Ljava/lang/Boolean;

    .line 1162
    .line 1163
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1164
    .line 1165
    .line 1166
    move-result v2

    .line 1167
    const v3, 0x7f0d048f

    .line 1168
    .line 1169
    .line 1170
    const/4 v4, 0x0

    .line 1171
    const/4 v5, 0x0

    .line 1172
    invoke-interface {v0, v3, v2, v5, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1173
    .line 1174
    .line 1175
    return-void

    .line 1176
    :pswitch_d
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 1177
    .line 1178
    check-cast v0, Lׅ/lo1;

    .line 1179
    .line 1180
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 1181
    .line 1182
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1183
    .line 1184
    const-string v4, "process_cues"

    .line 1185
    .line 1186
    invoke-virtual {v3, v4}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1187
    .line 1188
    .line 1189
    move-result-object v3

    .line 1190
    check-cast v3, Landroid/preference/SwitchPreference;

    .line 1191
    .line 1192
    if-eqz v3, :cond_20

    .line 1193
    .line 1194
    check-cast v2, Ljava/lang/Boolean;

    .line 1195
    .line 1196
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1197
    .line 1198
    .line 1199
    move-result v2

    .line 1200
    invoke-virtual {v3, v2}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 1201
    .line 1202
    .line 1203
    :cond_20
    iget-object v4, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 1204
    .line 1205
    const-string v5, "pref process_cues"

    .line 1206
    .line 1207
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 1208
    .line 1209
    const/4 v6, 0x0

    .line 1210
    const/4 v7, 0x0

    .line 1211
    const/4 v8, 0x0

    .line 1212
    const/4 v9, 0x0

    .line 1213
    const/4 v10, 0x0

    .line 1214
    const/4 v11, 0x0

    .line 1215
    const/4 v12, 0x0

    .line 1216
    const/4 v13, 0x0

    .line 1217
    invoke-static/range {v4 .. v13}, Lׅ/gb0;->x(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 1218
    .line 1219
    .line 1220
    return-void

    .line 1221
    :pswitch_e
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 1222
    .line 1223
    check-cast v0, Lׅ/qr1;

    .line 1224
    .line 1225
    iget-object v4, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 1226
    .line 1227
    check-cast v4, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 1228
    .line 1229
    invoke-static {v2, v3}, Landroid/os/SystemClock;->sleep(J)V

    .line 1230
    .line 1231
    .line 1232
    iget-object v2, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 1233
    .line 1234
    iget-object v3, v0, Lׅ/yq1;->Р:Lׅ/bf1;

    .line 1235
    .line 1236
    const/4 v6, 0x0

    .line 1237
    invoke-static {v2, v3, v6}, Lׅ/vp0;->O(Landroid/content/Context;Lׅ/bf1;Z)[I

    .line 1238
    .line 1239
    .line 1240
    move-result-object v2

    .line 1241
    iget-object v3, v0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 1242
    .line 1243
    new-instance v6, Lׅ/m;

    .line 1244
    .line 1245
    invoke-direct {v6, v0, v2, v4, v5}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1246
    .line 1247
    .line 1248
    invoke-virtual {v3, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1249
    .line 1250
    .line 1251
    return-void

    .line 1252
    :pswitch_f
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 1253
    .line 1254
    check-cast v0, Lׅ/lr1;

    .line 1255
    .line 1256
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 1257
    .line 1258
    check-cast v2, Ljava/lang/Boolean;

    .line 1259
    .line 1260
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1261
    .line 1262
    .line 1263
    move-result v2

    .line 1264
    if-eqz v2, :cond_21

    .line 1265
    .line 1266
    new-instance v2, Lׅ/kr1;

    .line 1267
    .line 1268
    const/4 v5, 0x0

    .line 1269
    invoke-direct {v2, v0, v5}, Lׅ/kr1;-><init>(Lׅ/yq1;I)V

    .line 1270
    .line 1271
    .line 1272
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 1273
    .line 1274
    .line 1275
    goto :goto_1b

    .line 1276
    :cond_21
    iget-object v6, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 1277
    .line 1278
    const-string v7, "pref skip_video disabled"

    .line 1279
    .line 1280
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 1281
    .line 1282
    const/4 v8, 0x0

    .line 1283
    const/4 v9, 0x0

    .line 1284
    const/4 v10, 0x0

    .line 1285
    const/4 v11, 0x0

    .line 1286
    const/4 v12, 0x0

    .line 1287
    const/4 v13, 0x0

    .line 1288
    const/4 v14, 0x0

    .line 1289
    const/4 v15, 0x0

    .line 1290
    invoke-static/range {v6 .. v15}, Lׅ/gb0;->x(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 1291
    .line 1292
    .line 1293
    :goto_1b
    return-void

    .line 1294
    :pswitch_10
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 1295
    .line 1296
    check-cast v0, Lׅ/fr1;

    .line 1297
    .line 1298
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 1299
    .line 1300
    iget-object v0, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 1301
    .line 1302
    invoke-static {v0, v6}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1303
    .line 1304
    .line 1305
    move-result-object v0

    .line 1306
    check-cast v2, Ljava/lang/Boolean;

    .line 1307
    .line 1308
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1309
    .line 1310
    .line 1311
    move-result v2

    .line 1312
    const v3, 0x7f0d048b

    .line 1313
    .line 1314
    .line 1315
    const/4 v4, 0x0

    .line 1316
    const/4 v5, 0x0

    .line 1317
    invoke-interface {v0, v3, v2, v5, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1318
    .line 1319
    .line 1320
    return-void

    .line 1321
    :pswitch_11
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 1322
    .line 1323
    check-cast v0, Lׅ/zq1;

    .line 1324
    .line 1325
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 1326
    .line 1327
    check-cast v2, Lcom/maxmpz/audioplayer/preference/LargeRawTextPreference;

    .line 1328
    .line 1329
    invoke-virtual {v0, v2}, Lׅ/yq1;->r(Landroid/preference/Preference;)V

    .line 1330
    .line 1331
    .line 1332
    return-void

    .line 1333
    :pswitch_12
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 1334
    .line 1335
    check-cast v0, Lׅ/yq1;

    .line 1336
    .line 1337
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 1338
    .line 1339
    check-cast v2, Landroid/preference/Preference;

    .line 1340
    .line 1341
    iget-boolean v3, v0, Lׅ/yq1;->с:Z

    .line 1342
    .line 1343
    if-eqz v3, :cond_22

    .line 1344
    .line 1345
    goto :goto_1c

    .line 1346
    :cond_22
    :try_start_10
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1347
    .line 1348
    .line 1349
    move-result-object v3

    .line 1350
    const-string v4, "performClick"

    .line 1351
    .line 1352
    iget-object v5, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1353
    .line 1354
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1355
    .line 1356
    .line 1357
    move-result-object v5

    .line 1358
    const/4 v6, 0x1

    .line 1359
    new-array v7, v6, [Ljava/lang/Class;

    .line 1360
    .line 1361
    const/16 v16, 0x0

    .line 1362
    .line 1363
    aput-object v5, v7, v16

    .line 1364
    .line 1365
    invoke-virtual {v3, v4, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 1366
    .line 1367
    .line 1368
    move-result-object v3

    .line 1369
    iget-object v0, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1370
    .line 1371
    new-array v4, v6, [Ljava/lang/Object;

    .line 1372
    .line 1373
    aput-object v0, v4, v16

    .line 1374
    .line 1375
    invoke-virtual {v3, v2, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_c

    .line 1376
    .line 1377
    .line 1378
    goto :goto_1c

    .line 1379
    :catchall_c
    move-exception v0

    .line 1380
    const-string v2, "SettingsHelperBase"

    .line 1381
    .line 1382
    const-string v3, ""

    .line 1383
    .line 1384
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1385
    .line 1386
    .line 1387
    :goto_1c
    return-void

    .line 1388
    :pswitch_13
    iget-object v0, v1, Lׅ/tq1;->A:Ljava/lang/Object;

    .line 1389
    .line 1390
    check-cast v0, Landroid/content/DialogInterface;

    .line 1391
    .line 1392
    iget-object v2, v1, Lׅ/tq1;->X:Ljava/lang/Object;

    .line 1393
    .line 1394
    check-cast v2, Ljava/lang/String;

    .line 1395
    .line 1396
    check-cast v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 1397
    .line 1398
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 1399
    .line 1400
    .line 1401
    return-void

    .line 1402
    nop

    .line 1403
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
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
