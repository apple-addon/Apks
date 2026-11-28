.class final Lcom/savitech_ic/lhdclib/LHDCLib$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/savitech_ic/lhdclib/LHDCLib;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$900(Lcom/savitech_ic/lhdclib/LHDCLib;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-boolean v0, v0, Lcom/savitech_ic/lhdclib/LHDCLib;->isTestMode:Z

    .line 17
    .line 18
    const/16 v1, 0x800

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->isSupportedFrame()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    new-array v0, v1, [B

    .line 29
    .line 30
    invoke-static {v0, v1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->packageDataStream([BI)[B

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1, v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->_writeStream([B)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    new-array v0, v1, [B

    .line 43
    .line 44
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-static {v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1500(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-static {v2, v0, v1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->packageDataStreamWithFrame(I[BI)[B

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v1, v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->_writeStream([B)V

    .line 61
    .line 62
    .line 63
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1410(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 68
    .line 69
    .line 70
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1508(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 75
    .line 76
    .line 77
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1500(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->setFrameNo(I)V

    .line 86
    .line 87
    .line 88
    :goto_0
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$900(Lcom/savitech_ic/lhdclib/LHDCLib;)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_7

    .line 97
    .line 98
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 99
    .line 100
    .line 101
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1300()Landroid/os/Handler;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1200()Ljava/lang/Runnable;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 110
    .line 111
    .line 112
    goto/16 :goto_4

    .line 113
    .line 114
    :cond_2
    :goto_1
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$900(Lcom/savitech_ic/lhdclib/LHDCLib;)Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_4

    .line 123
    .line 124
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/ByteRingBuffer;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {v0}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->getUsed()I

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-ge v0, v1, :cond_4

    .line 137
    .line 138
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1400(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-lez v0, :cond_4

    .line 147
    .line 148
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->getBytesNumberPerFrame()I

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    new-instance v2, Landroid/os/Bundle;

    .line 153
    .line 154
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 155
    .line 156
    .line 157
    sget-object v3, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->DataSize:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 158
    .line 159
    iget-object v3, v3, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->name:Ljava/lang/String;

    .line 160
    .line 161
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 162
    .line 163
    .line 164
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/ByteRingBuffer;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-virtual {v0}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->getUsed()I

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    sget-object v4, Lcom/savitech_ic/lhdclib/LHDCLib$Events;->RequestData:Lcom/savitech_ic/lhdclib/LHDCLib$Events;

    .line 181
    .line 182
    const/4 v5, 0x1

    .line 183
    invoke-static {v3, v4, v2, v5}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$400(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V

    .line 184
    .line 185
    .line 186
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    invoke-static {v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/ByteRingBuffer;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    invoke-virtual {v2}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->getUsed()I

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    sub-int/2addr v2, v0

    .line 199
    if-gtz v2, :cond_3

    .line 200
    .line 201
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 202
    .line 203
    .line 204
    move-result-wide v0

    .line 205
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    invoke-static {v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$800(Lcom/savitech_ic/lhdclib/LHDCLib;)J

    .line 210
    .line 211
    .line 212
    move-result-wide v2

    .line 213
    sub-long/2addr v0, v2

    .line 214
    const-wide/16 v2, 0x2710

    .line 215
    .line 216
    cmp-long v4, v0, v2

    .line 217
    .line 218
    if-ltz v4, :cond_4

    .line 219
    .line 220
    new-instance v0, Landroid/os/Handler;

    .line 221
    .line 222
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2200()Landroid/content/Context;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-virtual {v1}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 231
    .line 232
    .line 233
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$8$1;

    .line 234
    .line 235
    invoke-direct {v1, p0}, Lcom/savitech_ic/lhdclib/LHDCLib$8$1;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib$8;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 239
    .line 240
    .line 241
    goto :goto_2

    .line 242
    :cond_3
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1508(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 247
    .line 248
    .line 249
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1410(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 254
    .line 255
    .line 256
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 261
    .line 262
    .line 263
    move-result-wide v2

    .line 264
    invoke-static {v0, v2, v3}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$802(Lcom/savitech_ic/lhdclib/LHDCLib;J)J

    .line 265
    .line 266
    .line 267
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1500(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->setFrameNo(I)V

    .line 276
    .line 277
    .line 278
    goto/16 :goto_1

    .line 279
    .line 280
    :cond_4
    :goto_2
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/ByteRingBuffer;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    invoke-static {v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2600(Lcom/savitech_ic/lhdclib/LHDCLib;)[B

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    invoke-virtual {v0, v1}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->read([B)I

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    if-lez v0, :cond_6

    .line 301
    .line 302
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->isSupportedFrame()Z

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    if-nez v1, :cond_5

    .line 307
    .line 308
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 313
    .line 314
    .line 315
    move-result-object v2

    .line 316
    invoke-static {v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1100(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 317
    .line 318
    .line 319
    move-result v2

    .line 320
    sub-int/2addr v2, v0

    .line 321
    invoke-static {v1, v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1102(Lcom/savitech_ic/lhdclib/LHDCLib;I)I

    .line 322
    .line 323
    .line 324
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-static {v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2600(Lcom/savitech_ic/lhdclib/LHDCLib;)[B

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    invoke-static {v1, v0}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->packageDataStream([BI)[B

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    invoke-virtual {v1, v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->_writeStream([B)V

    .line 341
    .line 342
    .line 343
    goto :goto_3

    .line 344
    :cond_5
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 345
    .line 346
    .line 347
    move-result-object v1

    .line 348
    invoke-static {v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1500(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 349
    .line 350
    .line 351
    move-result v1

    .line 352
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    invoke-static {v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2600(Lcom/savitech_ic/lhdclib/LHDCLib;)[B

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    invoke-static {v1, v2, v0}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->packageDataStreamWithFrame(I[BI)[B

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    invoke-virtual {v1, v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->_writeStream([B)V

    .line 369
    .line 370
    .line 371
    :cond_6
    :goto_3
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1400(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 376
    .line 377
    .line 378
    move-result v0

    .line 379
    if-lez v0, :cond_7

    .line 380
    .line 381
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 382
    .line 383
    .line 384
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1300()Landroid/os/Handler;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1200()Ljava/lang/Runnable;

    .line 389
    .line 390
    .line 391
    move-result-object v1

    .line 392
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 393
    .line 394
    .line 395
    :cond_7
    :goto_4
    return-void
.end method
