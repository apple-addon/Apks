.class public final Lcom/apple/android/music/utils/e1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/c<",
        "Lcom/apple/android/mediaservices/utils/b<",
        "Ljava/io/File;",
        ">;",
        "Lcom/apple/android/mediaservices/utils/b<",
        "Ljava/io/File;",
        ">;",
        "Lcom/apple/android/mediaservices/utils/b<",
        "Landroid/content/Intent;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic e:Lcom/apple/android/music/common/views/p0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/common/views/p0;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/e1;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/utils/e1;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    iput-object p5, p0, Lcom/apple/android/music/utils/e1;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/utils/e1;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    iput-object p2, p0, Lcom/apple/android/music/utils/e1;->e:Lcom/apple/android/music/common/views/p0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lcom/apple/android/mediaservices/utils/b;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Lcom/apple/android/mediaservices/utils/b;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/utils/b;->b()Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-nez v3, :cond_f

    .line 16
    .line 17
    iget-object v3, v0, Lcom/apple/android/music/utils/e1;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    const-string v5, "instagram"

    .line 24
    .line 25
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    iget-object v7, v0, Lcom/apple/android/music/utils/e1;->a:Landroid/content/Context;

    .line 30
    .line 31
    const-string v8, "com.snapchat.android"

    .line 32
    .line 33
    const-string v9, "com.whatsapp"

    .line 34
    .line 35
    const-string v10, "whatsapp_status"

    .line 36
    .line 37
    const/4 v11, 0x1

    .line 38
    const-string v12, "facebook"

    .line 39
    .line 40
    if-eqz v6, :cond_0

    .line 41
    .line 42
    new-instance v4, Landroid/content/Intent;

    .line 43
    .line 44
    const-string v6, "com.instagram.share.ADD_TO_STORY"

    .line 45
    .line 46
    invoke-direct {v4, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-virtual {v12, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-eqz v6, :cond_1

    .line 55
    .line 56
    new-instance v4, Landroid/content/Intent;

    .line 57
    .line 58
    const-string v6, "com.facebook.stories.ADD_TO_STORY"

    .line 59
    .line 60
    invoke-direct {v4, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const v6, 0x7f14055b

    .line 64
    .line 65
    .line 66
    invoke-virtual {v7, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    const-string v13, "com.facebook.platform.extra.APPLICATION_ID"

    .line 71
    .line 72
    invoke-virtual {v4, v13, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4, v11}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    invoke-virtual {v10, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-eqz v4, :cond_2

    .line 84
    .line 85
    new-instance v4, Landroid/content/Intent;

    .line 86
    .line 87
    invoke-direct {v4}, Landroid/content/Intent;-><init>()V

    .line 88
    .line 89
    .line 90
    const-string v6, "android.intent.action.VIEW"

    .line 91
    .line 92
    invoke-virtual {v4, v6}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 93
    .line 94
    .line 95
    const-string v6, "https://wa.me/status"

    .line 96
    .line 97
    invoke-static {v6}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    invoke-virtual {v4, v6}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 102
    .line 103
    .line 104
    const-string v6, "source_app_package_name"

    .line 105
    .line 106
    invoke-virtual {v7}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v13

    .line 110
    invoke-virtual {v4, v6, v13}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v4, v9}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 114
    .line 115
    .line 116
    const-string v6, "share_type"

    .line 117
    .line 118
    const-string v13, "SHARE_TO_STATUS"

    .line 119
    .line 120
    invoke-virtual {v4, v6, v13}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v4, v11}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_2
    new-instance v4, Landroid/content/Intent;

    .line 128
    .line 129
    invoke-direct {v4}, Landroid/content/Intent;-><init>()V

    .line 130
    .line 131
    .line 132
    const-string v6, "android.intent.action.SEND"

    .line 133
    .line 134
    invoke-virtual {v4, v6}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 135
    .line 136
    .line 137
    const v6, 0x7f140a6d

    .line 138
    .line 139
    .line 140
    invoke-virtual {v7, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    const-string v13, "CLIENT_ID"

    .line 145
    .line 146
    invoke-virtual {v4, v13, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v4, v8}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 150
    .line 151
    .line 152
    const-string v6, "snapchat://creativekit/preview/1"

    .line 153
    .line 154
    invoke-static {v6}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    const-string v13, "image/*"

    .line 159
    .line 160
    invoke-virtual {v4, v6, v13}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v4, v11}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 164
    .line 165
    .line 166
    :goto_0
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/utils/b;->b()Z

    .line 167
    .line 168
    .line 169
    move-result v6

    .line 170
    const-string v13, "&ls"

    .line 171
    .line 172
    const-string v14, "com.instagram.android"

    .line 173
    .line 174
    iget-object v15, v0, Lcom/apple/android/music/utils/e1;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 175
    .line 176
    iget-object v11, v0, Lcom/apple/android/music/utils/e1;->c:Ljava/lang/String;

    .line 177
    .line 178
    move-object/from16 v16, v1

    .line 179
    .line 180
    const-string v1, "snapchat"

    .line 181
    .line 182
    move-object/from16 p2, v2

    .line 183
    .line 184
    const-string v2, ".provider"

    .line 185
    .line 186
    if-nez v6, :cond_8

    .line 187
    .line 188
    new-instance v6, Ljava/lang/StringBuilder;

    .line 189
    .line 190
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v7}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 194
    .line 195
    .line 196
    move-result-object v17

    .line 197
    move-object/from16 v18, v11

    .line 198
    .line 199
    invoke-virtual/range {v17 .. v17}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v11

    .line 203
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v6

    .line 213
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/mediaservices/utils/b;->a()Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v11

    .line 217
    check-cast v11, Ljava/io/File;

    .line 218
    .line 219
    invoke-static {v7, v11, v6}, Landroidx/core/content/FileProvider;->d(Landroid/content/Context;Ljava/io/File;Ljava/lang/String;)Landroid/net/Uri;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v11

    .line 227
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v17

    .line 231
    if-nez v17, :cond_3

    .line 232
    .line 233
    invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v17

    .line 237
    if-eqz v17, :cond_4

    .line 238
    .line 239
    :cond_3
    move-object/from16 p2, v15

    .line 240
    .line 241
    const/4 v11, 0x1

    .line 242
    goto :goto_2

    .line 243
    :cond_4
    invoke-virtual {v1, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result v17

    .line 247
    move-object/from16 p2, v15

    .line 248
    .line 249
    const-string v15, "android.intent.extra.STREAM"

    .line 250
    .line 251
    if-eqz v17, :cond_6

    .line 252
    .line 253
    invoke-virtual {v4, v15, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 254
    .line 255
    .line 256
    const/4 v11, 0x1

    .line 257
    invoke-virtual {v7, v8, v6, v11}, Landroid/content/Context;->grantUriPermission(Ljava/lang/String;Landroid/net/Uri;I)V

    .line 258
    .line 259
    .line 260
    if-eqz v18, :cond_5

    .line 261
    .line 262
    move-object/from16 v11, v18

    .line 263
    .line 264
    goto :goto_1

    .line 265
    :cond_5
    invoke-interface/range {p2 .. p2}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v11

    .line 269
    invoke-static {v11, v3}, Lcom/apple/android/music/utils/f1;->a(Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v11

    .line 273
    invoke-virtual {v11, v13}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v11

    .line 277
    :goto_1
    const-string v15, "attachmentUrl"

    .line 278
    .line 279
    invoke-virtual {v4, v15, v11}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 280
    .line 281
    .line 282
    goto :goto_3

    .line 283
    :cond_6
    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v11

    .line 287
    if-eqz v11, :cond_7

    .line 288
    .line 289
    invoke-virtual {v4, v15, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 290
    .line 291
    .line 292
    const/4 v11, 0x1

    .line 293
    invoke-virtual {v7, v9, v6, v11}, Landroid/content/Context;->grantUriPermission(Ljava/lang/String;Landroid/net/Uri;I)V

    .line 294
    .line 295
    .line 296
    goto :goto_3

    .line 297
    :goto_2
    invoke-virtual {v4, v11}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 298
    .line 299
    .line 300
    const-string v15, "image/png"

    .line 301
    .line 302
    invoke-virtual {v4, v6, v15}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;

    .line 303
    .line 304
    .line 305
    invoke-virtual {v7, v14, v6, v11}, Landroid/content/Context;->grantUriPermission(Ljava/lang/String;Landroid/net/Uri;I)V

    .line 306
    .line 307
    .line 308
    :cond_7
    :goto_3
    sget v11, Lcom/apple/android/music/utils/f1;->a:I

    .line 309
    .line 310
    if-eqz v6, :cond_9

    .line 311
    .line 312
    invoke-virtual {v6}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    goto :goto_4

    .line 316
    :cond_8
    move-object/from16 v18, v11

    .line 317
    .line 318
    move-object/from16 p2, v15

    .line 319
    .line 320
    sget v6, Lcom/apple/android/music/utils/f1;->a:I

    .line 321
    .line 322
    :cond_9
    :goto_4
    new-instance v6, Ljava/lang/StringBuilder;

    .line 323
    .line 324
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v7}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 328
    .line 329
    .line 330
    move-result-object v11

    .line 331
    invoke-virtual {v11}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v11

    .line 335
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 339
    .line 340
    .line 341
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v2

    .line 345
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/mediaservices/utils/b;->a()Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v6

    .line 349
    check-cast v6, Ljava/io/File;

    .line 350
    .line 351
    invoke-static {v7, v6, v2}, Landroidx/core/content/FileProvider;->d(Landroid/content/Context;Ljava/io/File;Ljava/lang/String;)Landroid/net/Uri;

    .line 352
    .line 353
    .line 354
    move-result-object v2

    .line 355
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v6

    .line 359
    iget-object v0, v0, Lcom/apple/android/music/utils/e1;->e:Lcom/apple/android/music/common/views/p0;

    .line 360
    .line 361
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    move-result v5

    .line 368
    const-string v11, "content_url"

    .line 369
    .line 370
    const-string v15, "interactive_asset_uri"

    .line 371
    .line 372
    if-eqz v5, :cond_b

    .line 373
    .line 374
    invoke-virtual {v4, v15, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 375
    .line 376
    .line 377
    const/4 v0, 0x1

    .line 378
    invoke-virtual {v7, v14, v2, v0}, Landroid/content/Context;->grantUriPermission(Ljava/lang/String;Landroid/net/Uri;I)V

    .line 379
    .line 380
    .line 381
    if-eqz v18, :cond_a

    .line 382
    .line 383
    move-object/from16 v0, v18

    .line 384
    .line 385
    goto :goto_5

    .line 386
    :cond_a
    invoke-interface/range {p2 .. p2}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v0

    .line 390
    invoke-static {v0, v3}, Lcom/apple/android/music/utils/f1;->a(Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v0

    .line 394
    invoke-virtual {v0, v13}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v0

    .line 398
    :goto_5
    invoke-virtual {v4, v11, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 399
    .line 400
    .line 401
    const-string v0, "source_application"

    .line 402
    .line 403
    const-string v1, "com.apple.android.music"

    .line 404
    .line 405
    invoke-virtual {v4, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 406
    .line 407
    .line 408
    goto :goto_7

    .line 409
    :cond_b
    invoke-virtual {v12, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    move-result v5

    .line 413
    if-eqz v5, :cond_d

    .line 414
    .line 415
    invoke-virtual {v4, v15, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 416
    .line 417
    .line 418
    const-string v0, "com.facebook.katana"

    .line 419
    .line 420
    const/4 v1, 0x1

    .line 421
    invoke-virtual {v7, v0, v2, v1}, Landroid/content/Context;->grantUriPermission(Ljava/lang/String;Landroid/net/Uri;I)V

    .line 422
    .line 423
    .line 424
    if-eqz v18, :cond_c

    .line 425
    .line 426
    move-object/from16 v0, v18

    .line 427
    .line 428
    goto :goto_6

    .line 429
    :cond_c
    invoke-interface/range {p2 .. p2}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v0

    .line 433
    invoke-static {v0, v3}, Lcom/apple/android/music/utils/f1;->a(Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v0

    .line 437
    invoke-virtual {v0, v13}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    :goto_6
    invoke-virtual {v4, v11, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 442
    .line 443
    .line 444
    goto :goto_7

    .line 445
    :cond_d
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    move-result v1

    .line 449
    if-eqz v1, :cond_e

    .line 450
    .line 451
    const/4 v11, 0x1

    .line 452
    invoke-virtual {v7, v8, v2, v11}, Landroid/content/Context;->grantUriPermission(Ljava/lang/String;Landroid/net/Uri;I)V

    .line 453
    .line 454
    .line 455
    new-instance v1, Lorg/json/JSONObject;

    .line 456
    .line 457
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 458
    .line 459
    .line 460
    :try_start_0
    const-string v3, "uri"

    .line 461
    .line 462
    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 463
    .line 464
    .line 465
    const-string v2, "width"

    .line 466
    .line 467
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 468
    .line 469
    .line 470
    move-result v3

    .line 471
    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 472
    .line 473
    .line 474
    const-string v2, "height"

    .line 475
    .line 476
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 477
    .line 478
    .line 479
    move-result v0

    .line 480
    invoke-virtual {v1, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 481
    .line 482
    .line 483
    const-string v0, "sticker"

    .line 484
    .line 485
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v1

    .line 489
    invoke-virtual {v4, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 490
    .line 491
    .line 492
    goto :goto_7

    .line 493
    :catch_0
    move-exception v0

    .line 494
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 495
    .line 496
    .line 497
    goto :goto_7

    .line 498
    :cond_e
    invoke-virtual {v10, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v0

    .line 502
    if-eqz v0, :cond_10

    .line 503
    .line 504
    const-string v0, "foreground_media"

    .line 505
    .line 506
    invoke-virtual {v4, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 507
    .line 508
    .line 509
    const/4 v11, 0x1

    .line 510
    invoke-virtual {v7, v9, v2, v11}, Landroid/content/Context;->grantUriPermission(Ljava/lang/String;Landroid/net/Uri;I)V

    .line 511
    .line 512
    .line 513
    goto :goto_7

    .line 514
    :cond_f
    sget v0, Lcom/apple/android/music/utils/f1;->a:I

    .line 515
    .line 516
    const/4 v4, 0x0

    .line 517
    :cond_10
    :goto_7
    new-instance v0, Lcom/apple/android/mediaservices/utils/b;

    .line 518
    .line 519
    invoke-direct {v0, v4}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V

    .line 520
    .line 521
    .line 522
    return-object v0
.end method
