.class public Lcom/auraudio/music/ui/fragment/P0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/P0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:Lcom/auraudio/music/tools/DspPluginItemInfo;

.field public final synthetic b:Lcom/auraudio/music/ui/fragment/P0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/P0;Lcom/auraudio/music/tools/DspPluginItemInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/P0$a;->b:Lcom/auraudio/music/ui/fragment/P0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/P0$a;->a:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P0$a;->a:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, " "

    .line 12
    .line 13
    const-string v2, "_"

    .line 14
    .line 15
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v2, "lib"

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v0, ".so"

    .line 33
    .line 34
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    new-instance v2, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/P0$a;->a:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 47
    .line 48
    invoke-virtual {v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    new-instance v2, Ljava/io/File;

    .line 63
    .line 64
    new-instance v3, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    sget-object v4, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    const-string v4, "ound"

    .line 89
    .line 90
    const-string v5, "Sound Field.so"

    .line 91
    .line 92
    const-string v6, "libsound_filed.so"

    .line 93
    .line 94
    if-nez v3, :cond_0

    .line 95
    .line 96
    new-instance v2, Ljava/io/File;

    .line 97
    .line 98
    new-instance v3, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    sget-object v7, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 104
    .line 105
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    if-nez v3, :cond_0

    .line 123
    .line 124
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/P0$a;->a:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 125
    .line 126
    invoke-virtual {v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    if-eqz v3, :cond_0

    .line 135
    .line 136
    new-instance v2, Ljava/io/File;

    .line 137
    .line 138
    new-instance v3, Ljava/lang/StringBuilder;

    .line 139
    .line 140
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 141
    .line 142
    .line 143
    sget-object v7, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 159
    .line 160
    .line 161
    move-result v3

    .line 162
    if-nez v3, :cond_0

    .line 163
    .line 164
    new-instance v2, Ljava/io/File;

    .line 165
    .line 166
    new-instance v3, Ljava/lang/StringBuilder;

    .line 167
    .line 168
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 169
    .line 170
    .line 171
    sget-object v7, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 172
    .line 173
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    const-string v7, "libsound_field.so"

    .line 177
    .line 178
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    if-nez v3, :cond_0

    .line 193
    .line 194
    new-instance v2, Ljava/io/File;

    .line 195
    .line 196
    new-instance v3, Ljava/lang/StringBuilder;

    .line 197
    .line 198
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 199
    .line 200
    .line 201
    sget-object v7, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 202
    .line 203
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    :cond_0
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 217
    .line 218
    .line 219
    move-result v3

    .line 220
    if-eqz v3, :cond_e

    .line 221
    .line 222
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/P0$a;->b:Lcom/auraudio/music/ui/fragment/P0;

    .line 223
    .line 224
    invoke-static {v3, v2}, Lcom/auraudio/music/ui/fragment/P0;->B1(Lcom/auraudio/music/ui/fragment/P0;Ljava/io/File;)Z

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    if-eqz v2, :cond_e

    .line 229
    .line 230
    new-instance v2, Ljava/io/File;

    .line 231
    .line 232
    new-instance v3, Ljava/lang/StringBuilder;

    .line 233
    .line 234
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 235
    .line 236
    .line 237
    sget-object v7, Lcom/auraudio/music/Activity/DspPluginListActivity;->l:Ljava/lang/String;

    .line 238
    .line 239
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 253
    .line 254
    .line 255
    move-result v3

    .line 256
    const/4 v7, 0x1

    .line 257
    if-eqz v3, :cond_1

    .line 258
    .line 259
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 260
    .line 261
    .line 262
    move-result v2

    .line 263
    goto :goto_0

    .line 264
    :cond_1
    const/4 v2, 0x1

    .line 265
    :goto_0
    new-instance v3, Ljava/io/File;

    .line 266
    .line 267
    new-instance v8, Ljava/lang/StringBuilder;

    .line 268
    .line 269
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 270
    .line 271
    .line 272
    sget-object v9, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 273
    .line 274
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-direct {v3, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 288
    .line 289
    .line 290
    move-result v1

    .line 291
    const/4 v8, 0x0

    .line 292
    if-eqz v1, :cond_3

    .line 293
    .line 294
    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    .line 295
    .line 296
    .line 297
    move-result v1

    .line 298
    if-eqz v1, :cond_2

    .line 299
    .line 300
    if-eqz v2, :cond_2

    .line 301
    .line 302
    const/4 v2, 0x1

    .line 303
    goto :goto_1

    .line 304
    :cond_2
    const/4 v2, 0x0

    .line 305
    :cond_3
    :goto_1
    new-instance v1, Ljava/io/File;

    .line 306
    .line 307
    new-instance v3, Ljava/lang/StringBuilder;

    .line 308
    .line 309
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 310
    .line 311
    .line 312
    sget-object v9, Lcom/auraudio/music/Activity/DspPluginListActivity;->l:Ljava/lang/String;

    .line 313
    .line 314
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v3

    .line 324
    invoke-direct {v1, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 328
    .line 329
    .line 330
    move-result v3

    .line 331
    if-eqz v3, :cond_4

    .line 332
    .line 333
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    :cond_4
    new-instance v1, Ljava/io/File;

    .line 338
    .line 339
    new-instance v3, Ljava/lang/StringBuilder;

    .line 340
    .line 341
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 342
    .line 343
    .line 344
    sget-object v9, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 345
    .line 346
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 347
    .line 348
    .line 349
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 360
    .line 361
    .line 362
    move-result v0

    .line 363
    if-eqz v0, :cond_6

    .line 364
    .line 365
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 366
    .line 367
    .line 368
    move-result v0

    .line 369
    if-eqz v0, :cond_5

    .line 370
    .line 371
    if-eqz v2, :cond_5

    .line 372
    .line 373
    const/4 v2, 0x1

    .line 374
    goto :goto_2

    .line 375
    :cond_5
    const/4 v2, 0x0

    .line 376
    :cond_6
    :goto_2
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P0$a;->a:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 377
    .line 378
    invoke-virtual {v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    invoke-virtual {v0, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 383
    .line 384
    .line 385
    move-result v0

    .line 386
    if-eqz v0, :cond_d

    .line 387
    .line 388
    new-instance v0, Ljava/io/File;

    .line 389
    .line 390
    new-instance v1, Ljava/lang/StringBuilder;

    .line 391
    .line 392
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 393
    .line 394
    .line 395
    sget-object v3, Lcom/auraudio/music/Activity/DspPluginListActivity;->l:Ljava/lang/String;

    .line 396
    .line 397
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 398
    .line 399
    .line 400
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 401
    .line 402
    .line 403
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v1

    .line 407
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 411
    .line 412
    .line 413
    move-result v1

    .line 414
    if-eqz v1, :cond_8

    .line 415
    .line 416
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 417
    .line 418
    .line 419
    move-result v0

    .line 420
    if-eqz v0, :cond_7

    .line 421
    .line 422
    if-eqz v2, :cond_7

    .line 423
    .line 424
    const/4 v2, 0x1

    .line 425
    goto :goto_3

    .line 426
    :cond_7
    const/4 v2, 0x0

    .line 427
    :cond_8
    :goto_3
    new-instance v0, Ljava/io/File;

    .line 428
    .line 429
    new-instance v1, Ljava/lang/StringBuilder;

    .line 430
    .line 431
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 432
    .line 433
    .line 434
    sget-object v3, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 435
    .line 436
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 437
    .line 438
    .line 439
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 440
    .line 441
    .line 442
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v1

    .line 446
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 450
    .line 451
    .line 452
    move-result v1

    .line 453
    if-eqz v1, :cond_a

    .line 454
    .line 455
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 456
    .line 457
    .line 458
    move-result v0

    .line 459
    if-eqz v0, :cond_9

    .line 460
    .line 461
    if-eqz v2, :cond_9

    .line 462
    .line 463
    const/4 v2, 0x1

    .line 464
    goto :goto_4

    .line 465
    :cond_9
    const/4 v2, 0x0

    .line 466
    :cond_a
    :goto_4
    new-instance v0, Ljava/io/File;

    .line 467
    .line 468
    new-instance v1, Ljava/lang/StringBuilder;

    .line 469
    .line 470
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 471
    .line 472
    .line 473
    sget-object v3, Lcom/auraudio/music/Activity/DspPluginListActivity;->l:Ljava/lang/String;

    .line 474
    .line 475
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 476
    .line 477
    .line 478
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 479
    .line 480
    .line 481
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v1

    .line 485
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 486
    .line 487
    .line 488
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 489
    .line 490
    .line 491
    move-result v1

    .line 492
    if-eqz v1, :cond_c

    .line 493
    .line 494
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 495
    .line 496
    .line 497
    move-result v0

    .line 498
    if-eqz v0, :cond_b

    .line 499
    .line 500
    if-eqz v2, :cond_b

    .line 501
    .line 502
    goto :goto_5

    .line 503
    :cond_b
    const/4 v7, 0x0

    .line 504
    :goto_5
    move v2, v7

    .line 505
    :cond_c
    new-instance v0, Ljava/io/File;

    .line 506
    .line 507
    new-instance v1, Ljava/lang/StringBuilder;

    .line 508
    .line 509
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 510
    .line 511
    .line 512
    sget-object v3, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 513
    .line 514
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 515
    .line 516
    .line 517
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 518
    .line 519
    .line 520
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object v1

    .line 524
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 525
    .line 526
    .line 527
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 528
    .line 529
    .line 530
    move-result v1

    .line 531
    if-eqz v1, :cond_d

    .line 532
    .line 533
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 534
    .line 535
    .line 536
    move-result v0

    .line 537
    if-eqz v0, :cond_e

    .line 538
    .line 539
    if-eqz v2, :cond_e

    .line 540
    .line 541
    goto :goto_6

    .line 542
    :cond_d
    if-eqz v2, :cond_e

    .line 543
    .line 544
    :goto_6
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P0$a;->b:Lcom/auraudio/music/ui/fragment/P0;

    .line 545
    .line 546
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/P0;->C1(Lcom/auraudio/music/ui/fragment/P0;)Landroid/os/Handler;

    .line 547
    .line 548
    .line 549
    move-result-object v0

    .line 550
    new-instance v1, Lcom/auraudio/music/ui/fragment/P0$e;

    .line 551
    .line 552
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/P0$a;->b:Lcom/auraudio/music/ui/fragment/P0;

    .line 553
    .line 554
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/P0$a;->a:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 555
    .line 556
    invoke-virtual {v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object v3

    .line 560
    const/4 v4, 0x7

    .line 561
    invoke-direct {v1, v2, v4, v3}, Lcom/auraudio/music/ui/fragment/P0$e;-><init>(Lcom/auraudio/music/ui/fragment/P0;ILjava/lang/String;)V

    .line 562
    .line 563
    .line 564
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 565
    .line 566
    .line 567
    goto :goto_7

    .line 568
    :cond_e
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P0$a;->b:Lcom/auraudio/music/ui/fragment/P0;

    .line 569
    .line 570
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/P0;->C1(Lcom/auraudio/music/ui/fragment/P0;)Landroid/os/Handler;

    .line 571
    .line 572
    .line 573
    move-result-object v0

    .line 574
    new-instance v1, Lcom/auraudio/music/ui/fragment/P0$e;

    .line 575
    .line 576
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/P0$a;->b:Lcom/auraudio/music/ui/fragment/P0;

    .line 577
    .line 578
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/P0$a;->a:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 579
    .line 580
    invoke-virtual {v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    move-result-object v3

    .line 584
    const/16 v4, 0x8

    .line 585
    .line 586
    invoke-direct {v1, v2, v4, v3}, Lcom/auraudio/music/ui/fragment/P0$e;-><init>(Lcom/auraudio/music/ui/fragment/P0;ILjava/lang/String;)V

    .line 587
    .line 588
    .line 589
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 590
    .line 591
    .line 592
    :goto_7
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P0$a;->b:Lcom/auraudio/music/ui/fragment/P0;

    .line 593
    .line 594
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/P0;->C1(Lcom/auraudio/music/ui/fragment/P0;)Landroid/os/Handler;

    .line 595
    .line 596
    .line 597
    move-result-object v0

    .line 598
    new-instance v1, Lcom/auraudio/music/ui/fragment/P0$f;

    .line 599
    .line 600
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/P0$a;->b:Lcom/auraudio/music/ui/fragment/P0;

    .line 601
    .line 602
    invoke-direct {v1, v2}, Lcom/auraudio/music/ui/fragment/P0$f;-><init>(Lcom/auraudio/music/ui/fragment/P0;)V

    .line 603
    .line 604
    .line 605
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 606
    .line 607
    .line 608
    return-void
.end method
