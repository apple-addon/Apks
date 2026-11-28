.class Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/savitech_ic/lhdclib/LHDCLib;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "serviceMessageHandler"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/savitech_ic/lhdclib/LHDCLib;


# direct methods
.method public constructor <init>(Lcom/savitech_ic/lhdclib/LHDCLib;Landroid/os/Looper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 5

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;->convert(I)Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibMassage;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$18;->$SwitchMap$com$savitech_ic$lhdclib$LHDCLib$LHDCLibMassage:[I

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    aget v0, v1, v0

    .line 14
    .line 15
    const-class v1, Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 16
    .line 17
    const/16 v2, 0x1b

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    const/4 v4, 0x0

    .line 21
    packed-switch v0, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 25
    .line 26
    .line 27
    goto/16 :goto_3

    .line 28
    .line 29
    :pswitch_0
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-string v0, "END TRY CONNECT TO DEVICE"

    .line 34
    .line 35
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    goto/16 :goto_3

    .line 39
    .line 40
    :pswitch_1
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const-string v0, "START TRY CONNECT TO DEVICE"

    .line 45
    .line 46
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    new-instance p1, Landroid/os/Bundle;

    .line 50
    .line 51
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Events;->StartTryConnectToLHDCDevice:Lcom/savitech_ic/lhdclib/LHDCLib$Events;

    .line 59
    .line 60
    invoke-static {v0, v1, p1, v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$400(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V

    .line 61
    .line 62
    .line 63
    goto/16 :goto_3

    .line 64
    .line 65
    :pswitch_2
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const/16 v0, 0x15

    .line 70
    .line 71
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    new-instance v0, Landroid/os/Bundle;

    .line 80
    .line 81
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 82
    .line 83
    .line 84
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->FileContent:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 85
    .line 86
    iget-object v1, v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->name:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 89
    .line 90
    .line 91
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Events;->ReadFileFinish:Lcom/savitech_ic/lhdclib/LHDCLib$Events;

    .line 96
    .line 97
    invoke-static {p1, v1, v0, v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$400(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V

    .line 98
    .line 99
    .line 100
    goto/16 :goto_3

    .line 101
    .line 102
    :pswitch_3
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$900(Lcom/savitech_ic/lhdclib/LHDCLib;)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-ne v0, v3, :cond_0

    .line 111
    .line 112
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 113
    .line 114
    .line 115
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1300()Landroid/os/Handler;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1200()Ljava/lang/Runnable;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 124
    .line 125
    .line 126
    :cond_0
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 139
    .line 140
    .line 141
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1300()Landroid/os/Handler;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler$2;

    .line 146
    .line 147
    invoke-direct {v1, p0, p1}, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler$2;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 151
    .line 152
    .line 153
    goto/16 :goto_3

    .line 154
    .line 155
    :pswitch_4
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-lez p1, :cond_8

    .line 168
    .line 169
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$900(Lcom/savitech_ic/lhdclib/LHDCLib;)Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-ne v0, v3, :cond_1

    .line 178
    .line 179
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 180
    .line 181
    .line 182
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1300()Landroid/os/Handler;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1200()Ljava/lang/Runnable;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 191
    .line 192
    .line 193
    :cond_1
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 194
    .line 195
    .line 196
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1300()Landroid/os/Handler;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    new-instance v1, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler$1;

    .line 201
    .line 202
    invoke-direct {v1, p0, p1}, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler$1;-><init>(Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;I)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 206
    .line 207
    .line 208
    goto/16 :goto_3

    .line 209
    .line 210
    :pswitch_5
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    invoke-static {v0, p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1102(Lcom/savitech_ic/lhdclib/LHDCLib;I)I

    .line 227
    .line 228
    .line 229
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$900(Lcom/savitech_ic/lhdclib/LHDCLib;)Z

    .line 234
    .line 235
    .line 236
    move-result p1

    .line 237
    if-ne p1, v3, :cond_8

    .line 238
    .line 239
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 240
    .line 241
    .line 242
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1300()Landroid/os/Handler;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1200()Ljava/lang/Runnable;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 251
    .line 252
    .line 253
    goto/16 :goto_3

    .line 254
    .line 255
    :pswitch_6
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    const/16 v0, 0x12

    .line 260
    .line 261
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 266
    .line 267
    .line 268
    move-result p1

    .line 269
    new-instance v0, Landroid/os/Bundle;

    .line 270
    .line 271
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 272
    .line 273
    .line 274
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->TestResult:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 275
    .line 276
    iget-object v1, v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->name:Ljava/lang/String;

    .line 277
    .line 278
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 279
    .line 280
    .line 281
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Events;->TestResultNotify:Lcom/savitech_ic/lhdclib/LHDCLib$Events;

    .line 286
    .line 287
    invoke-static {p1, v1, v0, v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$400(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V

    .line 288
    .line 289
    .line 290
    goto/16 :goto_3

    .line 291
    .line 292
    :pswitch_7
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 293
    .line 294
    .line 295
    move-result-object p1

    .line 296
    const/16 v0, 0x11

    .line 297
    .line 298
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 303
    .line 304
    .line 305
    move-result p1

    .line 306
    new-instance v0, Landroid/os/Bundle;

    .line 307
    .line 308
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 309
    .line 310
    .line 311
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->ButtonCode:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 312
    .line 313
    iget-object v1, v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->name:Ljava/lang/String;

    .line 314
    .line 315
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 316
    .line 317
    .line 318
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Events;->ButtonNotify:Lcom/savitech_ic/lhdclib/LHDCLib$Events;

    .line 323
    .line 324
    invoke-static {p1, v1, v0, v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$400(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V

    .line 325
    .line 326
    .line 327
    goto/16 :goto_3

    .line 328
    .line 329
    :pswitch_8
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 330
    .line 331
    .line 332
    move-result-object p1

    .line 333
    const/4 v0, 0x7

    .line 334
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 339
    .line 340
    .line 341
    move-result p1

    .line 342
    new-instance v0, Landroid/os/Bundle;

    .line 343
    .line 344
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 345
    .line 346
    .line 347
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->VolumeValue:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 348
    .line 349
    iget-object v1, v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->name:Ljava/lang/String;

    .line 350
    .line 351
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 352
    .line 353
    .line 354
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 355
    .line 356
    .line 357
    move-result-object p1

    .line 358
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Events;->VolumeUpdated:Lcom/savitech_ic/lhdclib/LHDCLib$Events;

    .line 359
    .line 360
    invoke-static {p1, v1, v0, v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$400(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V

    .line 361
    .line 362
    .line 363
    goto/16 :goto_3

    .line 364
    .line 365
    :pswitch_9
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 366
    .line 367
    .line 368
    move-result-object p1

    .line 369
    const/16 v0, 0x8

    .line 370
    .line 371
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 376
    .line 377
    .line 378
    move-result p1

    .line 379
    if-nez p1, :cond_3

    .line 380
    .line 381
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->encStop()V

    .line 382
    .line 383
    .line 384
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 385
    .line 386
    .line 387
    move-result-object p1

    .line 388
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/ByteRingBuffer;

    .line 389
    .line 390
    .line 391
    move-result-object p1

    .line 392
    if-nez p1, :cond_2

    .line 393
    .line 394
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 395
    .line 396
    .line 397
    move-result-object p1

    .line 398
    new-instance v0, Lcom/savitech_ic/lhdclib/ByteRingBuffer;

    .line 399
    .line 400
    const v1, 0x8000

    .line 401
    .line 402
    .line 403
    invoke-direct {v0, v1}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;-><init>(I)V

    .line 404
    .line 405
    .line 406
    invoke-static {p1, v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1002(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/ByteRingBuffer;)Lcom/savitech_ic/lhdclib/ByteRingBuffer;

    .line 407
    .line 408
    .line 409
    :cond_2
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 410
    .line 411
    .line 412
    move-result-object p1

    .line 413
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/ByteRingBuffer;

    .line 414
    .line 415
    .line 416
    move-result-object p1

    .line 417
    invoke-virtual {p1}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->clear()V

    .line 418
    .line 419
    .line 420
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 421
    .line 422
    .line 423
    move-result-object p1

    .line 424
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->SessionOpened:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 425
    .line 426
    iput-object v0, p1, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 427
    .line 428
    goto :goto_0

    .line 429
    :cond_3
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 430
    .line 431
    .line 432
    move-result-object p1

    .line 433
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$700(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCConf;

    .line 434
    .line 435
    .line 436
    move-result-object p1

    .line 437
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->encStart(Lcom/savitech_ic/lhdclib/LHDCConf;)V

    .line 438
    .line 439
    .line 440
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 441
    .line 442
    .line 443
    move-result-object p1

    .line 444
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 445
    .line 446
    .line 447
    move-result-wide v0

    .line 448
    invoke-static {p1, v0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$802(Lcom/savitech_ic/lhdclib/LHDCLib;J)J

    .line 449
    .line 450
    .line 451
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 452
    .line 453
    .line 454
    move-result-object p1

    .line 455
    invoke-static {p1, v3}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$902(Lcom/savitech_ic/lhdclib/LHDCLib;Z)Z

    .line 456
    .line 457
    .line 458
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 459
    .line 460
    .line 461
    move-result-object p1

    .line 462
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->StreamStarted:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 463
    .line 464
    iput-object v0, p1, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 465
    .line 466
    :goto_0
    new-instance p1, Landroid/os/Bundle;

    .line 467
    .line 468
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 469
    .line 470
    .line 471
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->BTDevice:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 472
    .line 473
    iget-object v0, v0, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->name:Ljava/lang/String;

    .line 474
    .line 475
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 476
    .line 477
    .line 478
    move-result-object v1

    .line 479
    invoke-static {v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$100(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 480
    .line 481
    .line 482
    move-result-object v1

    .line 483
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 484
    .line 485
    .line 486
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->StreamState:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 487
    .line 488
    iget-object v0, v0, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->name:Ljava/lang/String;

    .line 489
    .line 490
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 491
    .line 492
    .line 493
    move-result-object v1

    .line 494
    iget-object v1, v1, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 495
    .line 496
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 497
    .line 498
    .line 499
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Events;->StatusChanged:Lcom/savitech_ic/lhdclib/LHDCLib$Events;

    .line 504
    .line 505
    invoke-static {v0, v1, p1, v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$400(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V

    .line 506
    .line 507
    .line 508
    goto/16 :goto_3

    .line 509
    .line 510
    :pswitch_a
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 511
    .line 512
    .line 513
    move-result-object p1

    .line 514
    if-eqz p1, :cond_4

    .line 515
    .line 516
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$100(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 521
    .line 522
    .line 523
    move-result-object v0

    .line 524
    iput-boolean v3, v0, Lcom/savitech_ic/lhdclib/LHDCDevice;->sessionConnected:Z

    .line 525
    .line 526
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 527
    .line 528
    .line 529
    move-result-object v0

    .line 530
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$100(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 531
    .line 532
    .line 533
    move-result-object v0

    .line 534
    const/16 v1, 0x9

    .line 535
    .line 536
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    move-result-object v1

    .line 540
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v1

    .line 544
    iput-object v1, v0, Lcom/savitech_ic/lhdclib/LHDCDevice;->deviceName:Ljava/lang/String;

    .line 545
    .line 546
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 547
    .line 548
    .line 549
    move-result-object v0

    .line 550
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$100(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 551
    .line 552
    .line 553
    move-result-object v0

    .line 554
    const/16 v1, 0xa

    .line 555
    .line 556
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object v1

    .line 560
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    iput-object v1, v0, Lcom/savitech_ic/lhdclib/LHDCDevice;->FWVer:Ljava/lang/String;

    .line 565
    .line 566
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 567
    .line 568
    .line 569
    move-result-object v0

    .line 570
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$100(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 571
    .line 572
    .line 573
    move-result-object v0

    .line 574
    const/16 v1, 0xc

    .line 575
    .line 576
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 577
    .line 578
    .line 579
    move-result-object v1

    .line 580
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    move-result-object v1

    .line 584
    iput-object v1, v0, Lcom/savitech_ic/lhdclib/LHDCDevice;->ModelName:Ljava/lang/String;

    .line 585
    .line 586
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 587
    .line 588
    .line 589
    move-result-object v0

    .line 590
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$100(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 591
    .line 592
    .line 593
    move-result-object v0

    .line 594
    const/16 v1, 0xd

    .line 595
    .line 596
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 597
    .line 598
    .line 599
    move-result-object v1

    .line 600
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 601
    .line 602
    .line 603
    move-result-object v1

    .line 604
    iput-object v1, v0, Lcom/savitech_ic/lhdclib/LHDCDevice;->Manufacturer:Ljava/lang/String;

    .line 605
    .line 606
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 607
    .line 608
    .line 609
    move-result-object v0

    .line 610
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$100(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    const/4 v1, 0x4

    .line 615
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 616
    .line 617
    .line 618
    move-result-object v1

    .line 619
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 620
    .line 621
    .line 622
    move-result-object v1

    .line 623
    iput-object v1, v0, Lcom/savitech_ic/lhdclib/LHDCDevice;->protocolString:Ljava/lang/String;

    .line 624
    .line 625
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 626
    .line 627
    .line 628
    move-result-object v0

    .line 629
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$100(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 630
    .line 631
    .line 632
    move-result-object v0

    .line 633
    const/16 v1, 0x19

    .line 634
    .line 635
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 636
    .line 637
    .line 638
    move-result-object v1

    .line 639
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 640
    .line 641
    .line 642
    move-result p1

    .line 643
    iput p1, v0, Lcom/savitech_ic/lhdclib/LHDCDevice;->maxBitRate:I

    .line 644
    .line 645
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 646
    .line 647
    .line 648
    move-result-object p1

    .line 649
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->SessionOpened:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 650
    .line 651
    iput-object v0, p1, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 652
    .line 653
    goto :goto_1

    .line 654
    :cond_4
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 655
    .line 656
    .line 657
    move-result-object p1

    .line 658
    invoke-static {p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$100(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 659
    .line 660
    .line 661
    move-result-object p1

    .line 662
    iput-boolean v4, p1, Lcom/savitech_ic/lhdclib/LHDCDevice;->sessionConnected:Z

    .line 663
    .line 664
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 665
    .line 666
    .line 667
    move-result-object p1

    .line 668
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->Connected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 669
    .line 670
    iput-object v0, p1, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 671
    .line 672
    :goto_1
    new-instance p1, Landroid/os/Bundle;

    .line 673
    .line 674
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 675
    .line 676
    .line 677
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->BTDevice:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 678
    .line 679
    iget-object v0, v0, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->name:Ljava/lang/String;

    .line 680
    .line 681
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 682
    .line 683
    .line 684
    move-result-object v1

    .line 685
    invoke-static {v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$100(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 686
    .line 687
    .line 688
    move-result-object v1

    .line 689
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 690
    .line 691
    .line 692
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->StreamState:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 693
    .line 694
    iget-object v0, v0, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->name:Ljava/lang/String;

    .line 695
    .line 696
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 697
    .line 698
    .line 699
    move-result-object v1

    .line 700
    iget-object v1, v1, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 701
    .line 702
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 703
    .line 704
    .line 705
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 706
    .line 707
    .line 708
    move-result-object v0

    .line 709
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Events;->StatusChanged:Lcom/savitech_ic/lhdclib/LHDCLib$Events;

    .line 710
    .line 711
    invoke-static {v0, v1, p1, v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$400(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V

    .line 712
    .line 713
    .line 714
    goto/16 :goto_3

    .line 715
    .line 716
    :pswitch_b
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 717
    .line 718
    check-cast p1, Landroid/bluetooth/BluetoothSocket;

    .line 719
    .line 720
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 721
    .line 722
    .line 723
    move-result-object v0

    .line 724
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$100(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 725
    .line 726
    .line 727
    move-result-object v0

    .line 728
    if-eqz v0, :cond_8

    .line 729
    .line 730
    if-eqz p1, :cond_8

    .line 731
    .line 732
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 733
    .line 734
    .line 735
    move-result-object v0

    .line 736
    invoke-virtual {v0}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 737
    .line 738
    .line 739
    move-result-object v0

    .line 740
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 741
    .line 742
    .line 743
    move-result-object v2

    .line 744
    invoke-static {v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$100(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 745
    .line 746
    .line 747
    move-result-object v2

    .line 748
    invoke-virtual {v2}, Lcom/savitech_ic/lhdclib/LHDCDevice;->getBTAddr()Ljava/lang/String;

    .line 749
    .line 750
    .line 751
    move-result-object v2

    .line 752
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 753
    .line 754
    .line 755
    move-result v0

    .line 756
    if-eqz v0, :cond_8

    .line 757
    .line 758
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 759
    .line 760
    .line 761
    move-result-object v0

    .line 762
    invoke-virtual {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->stopRequestData()V

    .line 763
    .line 764
    .line 765
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->encStop()V

    .line 766
    .line 767
    .line 768
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 769
    .line 770
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$500(Lcom/savitech_ic/lhdclib/LHDCLib;)V

    .line 771
    .line 772
    .line 773
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 774
    .line 775
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$600(Lcom/savitech_ic/lhdclib/LHDCLib;)V

    .line 776
    .line 777
    .line 778
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->protocolExit()V

    .line 779
    .line 780
    .line 781
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 782
    .line 783
    .line 784
    move-result-object v0

    .line 785
    sget-object v2, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->Disconnected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 786
    .line 787
    iput-object v2, v0, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 788
    .line 789
    new-instance v0, Landroid/os/Bundle;

    .line 790
    .line 791
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 792
    .line 793
    .line 794
    move-result-object v1

    .line 795
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(Ljava/lang/ClassLoader;)V

    .line 796
    .line 797
    .line 798
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->BTDevice:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 799
    .line 800
    iget-object v1, v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->name:Ljava/lang/String;

    .line 801
    .line 802
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 803
    .line 804
    .line 805
    move-result-object v2

    .line 806
    invoke-static {v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$100(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 807
    .line 808
    .line 809
    move-result-object v2

    .line 810
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 811
    .line 812
    .line 813
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->StreamState:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 814
    .line 815
    iget-object v1, v1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->name:Ljava/lang/String;

    .line 816
    .line 817
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 818
    .line 819
    .line 820
    move-result-object v2

    .line 821
    iget-object v2, v2, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 822
    .line 823
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 824
    .line 825
    .line 826
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 827
    .line 828
    .line 829
    move-result-object v1

    .line 830
    sget-object v2, Lcom/savitech_ic/lhdclib/LHDCLib$Events;->StatusChanged:Lcom/savitech_ic/lhdclib/LHDCLib$Events;

    .line 831
    .line 832
    invoke-static {v1, v2, v0, v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$400(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V

    .line 833
    .line 834
    .line 835
    :try_start_0
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothSocket;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 836
    .line 837
    .line 838
    goto :goto_2

    .line 839
    :catch_0
    move-exception p1

    .line 840
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 841
    .line 842
    .line 843
    :goto_2
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 844
    .line 845
    .line 846
    move-result-object p1

    .line 847
    const/4 v0, 0x0

    .line 848
    invoke-static {p1, v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$102(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCDevice;)Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 849
    .line 850
    .line 851
    goto/16 :goto_3

    .line 852
    .line 853
    :pswitch_c
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 854
    .line 855
    check-cast p1, Landroid/bluetooth/BluetoothSocket;

    .line 856
    .line 857
    if-nez p1, :cond_5

    .line 858
    .line 859
    goto/16 :goto_3

    .line 860
    .line 861
    :cond_5
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 862
    .line 863
    .line 864
    move-result-object v0

    .line 865
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$100(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 866
    .line 867
    .line 868
    move-result-object v0

    .line 869
    if-eqz v0, :cond_6

    .line 870
    .line 871
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 872
    .line 873
    .line 874
    move-result-object v0

    .line 875
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$100(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 876
    .line 877
    .line 878
    move-result-object v0

    .line 879
    invoke-virtual {v0}, Lcom/savitech_ic/lhdclib/LHDCDevice;->getBTAddr()Ljava/lang/String;

    .line 880
    .line 881
    .line 882
    move-result-object v0

    .line 883
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 884
    .line 885
    .line 886
    move-result-object v2

    .line 887
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 888
    .line 889
    .line 890
    move-result-object v2

    .line 891
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 892
    .line 893
    .line 894
    move-result v0

    .line 895
    if-nez v0, :cond_7

    .line 896
    .line 897
    :cond_6
    :try_start_1
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 898
    .line 899
    .line 900
    move-result-object v0

    .line 901
    new-instance v2, Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 902
    .line 903
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothSocket;->getRemoteDevice()Landroid/bluetooth/BluetoothDevice;

    .line 904
    .line 905
    .line 906
    move-result-object v3

    .line 907
    invoke-direct {v2, v3}, Lcom/savitech_ic/lhdclib/LHDCDevice;-><init>(Landroid/bluetooth/BluetoothDevice;)V

    .line 908
    .line 909
    .line 910
    invoke-static {v0, v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$102(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCDevice;)Lcom/savitech_ic/lhdclib/LHDCDevice;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2

    .line 911
    .line 912
    .line 913
    :try_start_2
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 914
    .line 915
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothSocket;->getOutputStream()Ljava/io/OutputStream;

    .line 916
    .line 917
    .line 918
    move-result-object v2

    .line 919
    invoke-static {v0, v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$200(Lcom/savitech_ic/lhdclib/LHDCLib;Ljava/io/OutputStream;)V

    .line 920
    .line 921
    .line 922
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 923
    .line 924
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothSocket;->getInputStream()Ljava/io/InputStream;

    .line 925
    .line 926
    .line 927
    move-result-object p1

    .line 928
    invoke-static {v0, p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$300(Lcom/savitech_ic/lhdclib/LHDCLib;Ljava/io/InputStream;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 929
    .line 930
    .line 931
    :cond_7
    iget-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 932
    .line 933
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->Connected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 934
    .line 935
    iput-object v0, p1, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 936
    .line 937
    new-instance p1, Landroid/os/Bundle;

    .line 938
    .line 939
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 940
    .line 941
    .line 942
    move-result-object v0

    .line 943
    invoke-direct {p1, v0}, Landroid/os/Bundle;-><init>(Ljava/lang/ClassLoader;)V

    .line 944
    .line 945
    .line 946
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->BTDevice:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 947
    .line 948
    iget-object v0, v0, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->name:Ljava/lang/String;

    .line 949
    .line 950
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 951
    .line 952
    .line 953
    move-result-object v1

    .line 954
    invoke-static {v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$100(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 955
    .line 956
    .line 957
    move-result-object v1

    .line 958
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 959
    .line 960
    .line 961
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->StreamState:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 962
    .line 963
    iget-object v0, v0, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->name:Ljava/lang/String;

    .line 964
    .line 965
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 966
    .line 967
    .line 968
    move-result-object v1

    .line 969
    iget-object v1, v1, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 970
    .line 971
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 972
    .line 973
    .line 974
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 975
    .line 976
    .line 977
    move-result-object v0

    .line 978
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$Events;->StatusChanged:Lcom/savitech_ic/lhdclib/LHDCLib$Events;

    .line 979
    .line 980
    invoke-static {v0, v1, p1, v4}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$400(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V

    .line 981
    .line 982
    .line 983
    goto :goto_3

    .line 984
    :catch_1
    move-exception p1

    .line 985
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 986
    .line 987
    .line 988
    goto :goto_3

    .line 989
    :catch_2
    move-exception p1

    .line 990
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 991
    .line 992
    .line 993
    :cond_8
    :goto_3
    return-void

    .line 994
    nop

    .line 995
    :pswitch_data_0
    .packed-switch 0x1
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
