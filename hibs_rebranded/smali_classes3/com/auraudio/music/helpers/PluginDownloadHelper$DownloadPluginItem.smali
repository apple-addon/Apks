.class Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/PluginDownloadHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DownloadPluginItem"
.end annotation


# instance fields
.field private info:Lcom/auraudio/music/tools/DspPluginItemInfo;

.field private mMd5_code:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/helpers/PluginDownloadHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/PluginDownloadHelper;Lcom/auraudio/music/tools/DspPluginItemInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 11

    .line 1
    const-string v0, ".so"

    .line 2
    .line 3
    const-string v1, ".so.hiby"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    :try_start_0
    sget-object v4, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    if-eqz v4, :cond_0

    .line 14
    .line 15
    new-instance v4, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    invoke-virtual {v5}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v5, "/Plugins/"

    .line 36
    .line 37
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    sput-object v4, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v2

    .line 48
    goto/16 :goto_9

    .line 49
    .line 50
    :catch_0
    move-exception v3

    .line 51
    goto/16 :goto_6

    .line 52
    .line 53
    :catch_1
    move-exception v3

    .line 54
    goto/16 :goto_7

    .line 55
    .line 56
    :cond_0
    :goto_0
    new-instance v4, Ljava/io/File;

    .line 57
    .line 58
    sget-object v5, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->j:Ljava/lang/String;

    .line 59
    .line 60
    invoke-direct {v4, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    if-nez v5, :cond_2

    .line 68
    .line 69
    invoke-virtual {v4}, Ljava/io/File;->mkdir()Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    if-eqz v4, :cond_1

    .line 74
    .line 75
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$300()Lorg/apache/log4j/Logger;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    const-string v5, "DownloadPluginItem -> lodcalFile mkdir success\uff01"

    .line 80
    .line 81
    invoke-virtual {v4, v5}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_1
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$300()Lorg/apache/log4j/Logger;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    const-string v5, "DownloadPluginItem -> lodcalFile mkdir fail\uff01"

    .line 90
    .line 91
    invoke-virtual {v4, v5}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :cond_2
    :goto_1
    new-instance v4, Ljava/io/File;

    .line 95
    .line 96
    sget-object v5, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 97
    .line 98
    invoke-direct {v4, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    if-nez v5, :cond_4

    .line 106
    .line 107
    invoke-virtual {v4}, Ljava/io/File;->mkdir()Z

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    if-eqz v4, :cond_3

    .line 112
    .line 113
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$300()Lorg/apache/log4j/Logger;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    const-string v5, "DownloadPluginItem -> savePathFile mkdir success\uff01"

    .line 118
    .line 119
    invoke-virtual {v4, v5}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_3
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$300()Lorg/apache/log4j/Logger;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    const-string v5, "DownloadPluginItem -> savePathFile mkdir fail\uff01"

    .line 128
    .line 129
    invoke-virtual {v4, v5}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    :cond_4
    :goto_2
    new-instance v4, Ljava/io/File;

    .line 133
    .line 134
    new-instance v5, Ljava/lang/StringBuilder;

    .line 135
    .line 136
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 137
    .line 138
    .line 139
    sget-object v6, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->j:Ljava/lang/String;

    .line 140
    .line 141
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    iget-object v6, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 145
    .line 146
    invoke-virtual {v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    invoke-direct {v4, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    new-instance v5, Ljava/io/File;

    .line 164
    .line 165
    new-instance v6, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 168
    .line 169
    .line 170
    sget-object v7, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->j:Ljava/lang/String;

    .line 171
    .line 172
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    iget-object v7, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 176
    .line 177
    invoke-virtual {v7}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    invoke-direct {v5, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    iget-object v6, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 195
    .line 196
    invoke-static {v6}, Lcom/auraudio/music/tools/DspManagerUtils;->checkIsDownloaded_new(Lcom/auraudio/music/tools/DspPluginItemInfo;)Z

    .line 197
    .line 198
    .line 199
    move-result v6

    .line 200
    if-eqz v6, :cond_5

    .line 201
    .line 202
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$300()Lorg/apache/log4j/Logger;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    new-instance v5, Ljava/lang/StringBuilder;

    .line 207
    .line 208
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 209
    .line 210
    .line 211
    const-string v6, "DownloadPluginItem -> "

    .line 212
    .line 213
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    iget-object v6, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 217
    .line 218
    invoke-virtual {v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v6

    .line 222
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    const-string v6, ".so is exist!"

    .line 226
    .line 227
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    invoke-virtual {v4, v5}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    return-void

    .line 238
    :cond_5
    new-instance v6, Ljava/lang/StringBuilder;

    .line 239
    .line 240
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 241
    .line 242
    .line 243
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$400()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v7

    .line 247
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    iget-object v7, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 251
    .line 252
    invoke-virtual {v7}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getUrl()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v7

    .line 256
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v6

    .line 263
    new-instance v7, Ljava/net/URL;

    .line 264
    .line 265
    invoke-direct {v7, v6}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v7}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 269
    .line 270
    .line 271
    move-result-object v6

    .line 272
    const/16 v7, 0x7d0

    .line 273
    .line 274
    invoke-virtual {v6, v7}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v6, v7}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v6}, Ljava/net/URLConnection;->getContentLength()I

    .line 281
    .line 282
    .line 283
    move-result v7

    .line 284
    if-lez v7, :cond_b

    .line 285
    .line 286
    invoke-virtual {v6}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 287
    .line 288
    .line 289
    move-result-object v6

    .line 290
    iget-object v7, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 291
    .line 292
    invoke-virtual {v7}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getMd5_code()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v7

    .line 296
    if-eqz v7, :cond_a

    .line 297
    .line 298
    invoke-static {}, Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;->getInstance()Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;

    .line 299
    .line 300
    .line 301
    move-result-object v8

    .line 302
    invoke-virtual {v8, v6}, Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;->copyInputStream(Ljava/io/InputStream;)Ljava/io/ByteArrayOutputStream;

    .line 303
    .line 304
    .line 305
    move-result-object v6

    .line 306
    if-eqz v6, :cond_9

    .line 307
    .line 308
    new-instance v8, Ljava/io/ByteArrayInputStream;

    .line 309
    .line 310
    invoke-virtual {v6}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 311
    .line 312
    .line 313
    move-result-object v9

    .line 314
    invoke-direct {v8, v9}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 315
    .line 316
    .line 317
    invoke-static {}, Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;->getInstance()Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;

    .line 318
    .line 319
    .line 320
    move-result-object v9

    .line 321
    invoke-virtual {v9, v7, v8}, Lcom/auraudio/music/helpers/lastfm/FileIntegrityCheckHelper;->isTheFileIntegrited(Ljava/lang/String;Ljava/io/InputStream;)Z

    .line 322
    .line 323
    .line 324
    move-result v7

    .line 325
    new-instance v8, Ljava/io/ByteArrayInputStream;

    .line 326
    .line 327
    invoke-virtual {v6}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 328
    .line 329
    .line 330
    move-result-object v6

    .line 331
    invoke-direct {v8, v6}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 332
    .line 333
    .line 334
    if-eqz v7, :cond_8

    .line 335
    .line 336
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 337
    .line 338
    .line 339
    move-result-object v6

    .line 340
    new-instance v7, Ljava/lang/StringBuilder;

    .line 341
    .line 342
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 343
    .line 344
    .line 345
    const-string v9, "CPU_ABI_"

    .line 346
    .line 347
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 348
    .line 349
    .line 350
    iget-object v9, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 351
    .line 352
    invoke-virtual {v9}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v9

    .line 356
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v7

    .line 363
    iget-object v9, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 364
    .line 365
    invoke-virtual {v9}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getCpuBit()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v9

    .line 369
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 370
    .line 371
    .line 372
    move-result-object v10

    .line 373
    invoke-virtual {v6, v7, v9, v10}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 374
    .line 375
    .line 376
    new-instance v6, Ljava/io/FileOutputStream;

    .line 377
    .line 378
    invoke-direct {v6, v4}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 379
    .line 380
    .line 381
    const/16 v7, 0x400

    .line 382
    .line 383
    new-array v7, v7, [B

    .line 384
    .line 385
    :goto_3
    invoke-virtual {v8, v7}, Ljava/io/InputStream;->read([B)I

    .line 386
    .line 387
    .line 388
    move-result v9

    .line 389
    const/4 v10, -0x1

    .line 390
    if-eq v9, v10, :cond_6

    .line 391
    .line 392
    invoke-virtual {v6, v7, v2, v9}, Ljava/io/OutputStream;->write([BII)V

    .line 393
    .line 394
    .line 395
    goto :goto_3

    .line 396
    :cond_6
    invoke-virtual {v6}, Ljava/io/OutputStream;->close()V

    .line 397
    .line 398
    .line 399
    invoke-virtual {v8}, Ljava/io/InputStream;->close()V

    .line 400
    .line 401
    .line 402
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    .line 403
    .line 404
    .line 405
    move-result v6

    .line 406
    if-eqz v6, :cond_7

    .line 407
    .line 408
    invoke-virtual {v4, v5}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 409
    .line 410
    .line 411
    :cond_7
    invoke-static {v5}, LG4/a;->X(Ljava/io/File;)V

    .line 412
    .line 413
    .line 414
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 415
    .line 416
    .line 417
    move-result-object v4

    .line 418
    new-instance v5, Ljava/lang/StringBuilder;

    .line 419
    .line 420
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 421
    .line 422
    .line 423
    iget-object v6, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 424
    .line 425
    invoke-virtual {v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v6

    .line 429
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 430
    .line 431
    .line 432
    const-string v6, "Version"

    .line 433
    .line 434
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 435
    .line 436
    .line 437
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v5

    .line 441
    iget-object v6, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 442
    .line 443
    invoke-virtual {v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getVersionNumber()Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v6

    .line 447
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 448
    .line 449
    .line 450
    move-result-object v7

    .line 451
    invoke-virtual {v4, v5, v6, v7}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 452
    .line 453
    .line 454
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$300()Lorg/apache/log4j/Logger;

    .line 455
    .line 456
    .line 457
    move-result-object v4

    .line 458
    const-string v5, "DownloadPluginItem -> Plugin Download Success\uff01"

    .line 459
    .line 460
    invoke-virtual {v4, v5}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 461
    .line 462
    .line 463
    iget-object v4, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 464
    .line 465
    invoke-static {v4}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$500(Lcom/auraudio/music/helpers/PluginDownloadHelper;)V
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 466
    .line 467
    .line 468
    goto/16 :goto_8

    .line 469
    .line 470
    :cond_8
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$300()Lorg/apache/log4j/Logger;

    .line 471
    .line 472
    .line 473
    move-result-object v3

    .line 474
    const-string v4, "DownloadPluginItem -> The md5_code not equal with local "

    .line 475
    .line 476
    invoke-virtual {v3, v4}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 477
    .line 478
    .line 479
    goto :goto_4

    .line 480
    :catchall_1
    move-exception v3

    .line 481
    move-object v2, v3

    .line 482
    const/4 v3, 0x0

    .line 483
    goto/16 :goto_9

    .line 484
    .line 485
    :cond_9
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$300()Lorg/apache/log4j/Logger;

    .line 486
    .line 487
    .line 488
    move-result-object v3

    .line 489
    const-string v4, "DownloadPluginItem -> Plugin Download result \uff08byteArrayOutputStream is null\uff09"

    .line 490
    .line 491
    invoke-virtual {v3, v4}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 492
    .line 493
    .line 494
    goto :goto_4

    .line 495
    :cond_a
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$300()Lorg/apache/log4j/Logger;

    .line 496
    .line 497
    .line 498
    move-result-object v3

    .line 499
    const-string v4, "DownloadPluginItem -> Plugin Download File is Damage"

    .line 500
    .line 501
    invoke-virtual {v3, v4}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 502
    .line 503
    .line 504
    goto :goto_4

    .line 505
    :cond_b
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$300()Lorg/apache/log4j/Logger;

    .line 506
    .line 507
    .line 508
    move-result-object v3

    .line 509
    const-string v4, "DownloadPluginItem -> URLConnection getContentLength is null"

    .line 510
    .line 511
    invoke-virtual {v3, v4}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/net/MalformedURLException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 512
    .line 513
    .line 514
    :goto_4
    iget-object v2, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 515
    .line 516
    invoke-static {v2}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$600(Lcom/auraudio/music/helpers/PluginDownloadHelper;)V

    .line 517
    .line 518
    .line 519
    new-instance v2, Ljava/io/File;

    .line 520
    .line 521
    new-instance v3, Ljava/lang/StringBuilder;

    .line 522
    .line 523
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 524
    .line 525
    .line 526
    sget-object v4, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 527
    .line 528
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 529
    .line 530
    .line 531
    iget-object v4, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 532
    .line 533
    invoke-virtual {v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 534
    .line 535
    .line 536
    move-result-object v4

    .line 537
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 538
    .line 539
    .line 540
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 541
    .line 542
    .line 543
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v0

    .line 547
    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 548
    .line 549
    .line 550
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 551
    .line 552
    .line 553
    move-result v0

    .line 554
    if-eqz v0, :cond_c

    .line 555
    .line 556
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 557
    .line 558
    .line 559
    :cond_c
    new-instance v0, Ljava/io/File;

    .line 560
    .line 561
    new-instance v2, Ljava/lang/StringBuilder;

    .line 562
    .line 563
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 564
    .line 565
    .line 566
    sget-object v3, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 567
    .line 568
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 569
    .line 570
    .line 571
    iget-object v3, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 572
    .line 573
    invoke-virtual {v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 574
    .line 575
    .line 576
    move-result-object v3

    .line 577
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 578
    .line 579
    .line 580
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 581
    .line 582
    .line 583
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    move-result-object v1

    .line 587
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 588
    .line 589
    .line 590
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 591
    .line 592
    .line 593
    move-result v1

    .line 594
    if-eqz v1, :cond_f

    .line 595
    .line 596
    :goto_5
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 597
    .line 598
    .line 599
    goto/16 :goto_8

    .line 600
    .line 601
    :goto_6
    :try_start_2
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$300()Lorg/apache/log4j/Logger;

    .line 602
    .line 603
    .line 604
    move-result-object v4

    .line 605
    new-instance v5, Ljava/lang/StringBuilder;

    .line 606
    .line 607
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 608
    .line 609
    .line 610
    const-string v6, "DownloadPluginItem -> IOException : "

    .line 611
    .line 612
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 613
    .line 614
    .line 615
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 616
    .line 617
    .line 618
    move-result-object v3

    .line 619
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 620
    .line 621
    .line 622
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 623
    .line 624
    .line 625
    move-result-object v3

    .line 626
    invoke-virtual {v4, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 627
    .line 628
    .line 629
    iget-object v2, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 630
    .line 631
    invoke-static {v2}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$600(Lcom/auraudio/music/helpers/PluginDownloadHelper;)V

    .line 632
    .line 633
    .line 634
    new-instance v2, Ljava/io/File;

    .line 635
    .line 636
    new-instance v3, Ljava/lang/StringBuilder;

    .line 637
    .line 638
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 639
    .line 640
    .line 641
    sget-object v4, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 642
    .line 643
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 644
    .line 645
    .line 646
    iget-object v4, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 647
    .line 648
    invoke-virtual {v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 649
    .line 650
    .line 651
    move-result-object v4

    .line 652
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 653
    .line 654
    .line 655
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 656
    .line 657
    .line 658
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 659
    .line 660
    .line 661
    move-result-object v0

    .line 662
    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 663
    .line 664
    .line 665
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 666
    .line 667
    .line 668
    move-result v0

    .line 669
    if-eqz v0, :cond_d

    .line 670
    .line 671
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 672
    .line 673
    .line 674
    :cond_d
    new-instance v0, Ljava/io/File;

    .line 675
    .line 676
    new-instance v2, Ljava/lang/StringBuilder;

    .line 677
    .line 678
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 679
    .line 680
    .line 681
    sget-object v3, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 682
    .line 683
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 684
    .line 685
    .line 686
    iget-object v3, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 687
    .line 688
    invoke-virtual {v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 689
    .line 690
    .line 691
    move-result-object v3

    .line 692
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 693
    .line 694
    .line 695
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 696
    .line 697
    .line 698
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 699
    .line 700
    .line 701
    move-result-object v1

    .line 702
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 703
    .line 704
    .line 705
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 706
    .line 707
    .line 708
    move-result v1

    .line 709
    if-eqz v1, :cond_f

    .line 710
    .line 711
    goto :goto_5

    .line 712
    :goto_7
    :try_start_3
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$300()Lorg/apache/log4j/Logger;

    .line 713
    .line 714
    .line 715
    move-result-object v4

    .line 716
    new-instance v5, Ljava/lang/StringBuilder;

    .line 717
    .line 718
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 719
    .line 720
    .line 721
    const-string v6, "DownloadPluginItem -> MalformedURLException : "

    .line 722
    .line 723
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 724
    .line 725
    .line 726
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 727
    .line 728
    .line 729
    move-result-object v3

    .line 730
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 731
    .line 732
    .line 733
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 734
    .line 735
    .line 736
    move-result-object v3

    .line 737
    invoke-virtual {v4, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 738
    .line 739
    .line 740
    iget-object v2, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 741
    .line 742
    invoke-static {v2}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$600(Lcom/auraudio/music/helpers/PluginDownloadHelper;)V

    .line 743
    .line 744
    .line 745
    new-instance v2, Ljava/io/File;

    .line 746
    .line 747
    new-instance v3, Ljava/lang/StringBuilder;

    .line 748
    .line 749
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 750
    .line 751
    .line 752
    sget-object v4, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 753
    .line 754
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 755
    .line 756
    .line 757
    iget-object v4, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 758
    .line 759
    invoke-virtual {v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 760
    .line 761
    .line 762
    move-result-object v4

    .line 763
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 764
    .line 765
    .line 766
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 767
    .line 768
    .line 769
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 770
    .line 771
    .line 772
    move-result-object v0

    .line 773
    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 774
    .line 775
    .line 776
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 777
    .line 778
    .line 779
    move-result v0

    .line 780
    if-eqz v0, :cond_e

    .line 781
    .line 782
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 783
    .line 784
    .line 785
    :cond_e
    new-instance v0, Ljava/io/File;

    .line 786
    .line 787
    new-instance v2, Ljava/lang/StringBuilder;

    .line 788
    .line 789
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 790
    .line 791
    .line 792
    sget-object v3, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 793
    .line 794
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 795
    .line 796
    .line 797
    iget-object v3, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 798
    .line 799
    invoke-virtual {v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 800
    .line 801
    .line 802
    move-result-object v3

    .line 803
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 804
    .line 805
    .line 806
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 807
    .line 808
    .line 809
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 810
    .line 811
    .line 812
    move-result-object v1

    .line 813
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 814
    .line 815
    .line 816
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 817
    .line 818
    .line 819
    move-result v1

    .line 820
    if-eqz v1, :cond_f

    .line 821
    .line 822
    goto/16 :goto_5

    .line 823
    .line 824
    :cond_f
    :goto_8
    return-void

    .line 825
    :goto_9
    if-nez v3, :cond_11

    .line 826
    .line 827
    iget-object v3, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 828
    .line 829
    invoke-static {v3}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->access$600(Lcom/auraudio/music/helpers/PluginDownloadHelper;)V

    .line 830
    .line 831
    .line 832
    new-instance v3, Ljava/io/File;

    .line 833
    .line 834
    new-instance v4, Ljava/lang/StringBuilder;

    .line 835
    .line 836
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 837
    .line 838
    .line 839
    sget-object v5, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 840
    .line 841
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 842
    .line 843
    .line 844
    iget-object v5, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 845
    .line 846
    invoke-virtual {v5}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 847
    .line 848
    .line 849
    move-result-object v5

    .line 850
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 851
    .line 852
    .line 853
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 854
    .line 855
    .line 856
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 857
    .line 858
    .line 859
    move-result-object v0

    .line 860
    invoke-direct {v3, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 861
    .line 862
    .line 863
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 864
    .line 865
    .line 866
    move-result v0

    .line 867
    if-eqz v0, :cond_10

    .line 868
    .line 869
    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    .line 870
    .line 871
    .line 872
    :cond_10
    new-instance v0, Ljava/io/File;

    .line 873
    .line 874
    new-instance v3, Ljava/lang/StringBuilder;

    .line 875
    .line 876
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 877
    .line 878
    .line 879
    sget-object v4, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 880
    .line 881
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 882
    .line 883
    .line 884
    iget-object v4, p0, Lcom/auraudio/music/helpers/PluginDownloadHelper$DownloadPluginItem;->info:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 885
    .line 886
    invoke-virtual {v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 887
    .line 888
    .line 889
    move-result-object v4

    .line 890
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 891
    .line 892
    .line 893
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 894
    .line 895
    .line 896
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 897
    .line 898
    .line 899
    move-result-object v1

    .line 900
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 901
    .line 902
    .line 903
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 904
    .line 905
    .line 906
    move-result v1

    .line 907
    if-eqz v1, :cond_11

    .line 908
    .line 909
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 910
    .line 911
    .line 912
    :cond_11
    throw v2
.end method
