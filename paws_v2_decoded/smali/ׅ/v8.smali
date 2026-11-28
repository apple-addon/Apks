.class public final Lׅ/v8;
.super Landroid/os/Handler;
.source "_"


# static fields
.field public static final synthetic А:I


# instance fields
.field public B:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/16 v0, 0x8

    iput v0, p0, Lׅ/v8;->В:I

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Looper;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p3, p0, Lׅ/v8;->В:I

    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p2, p0, Lׅ/v8;->B:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Landroid/os/Looper;I)V
    .locals 0

    .line 3
    iput p3, p0, Lׅ/v8;->В:I

    iput-object p1, p0, Lׅ/v8;->B:Ljava/lang/Object;

    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-void
.end method

.method public constructor <init>(Lׅ/lr0;)V
    .locals 1

    const/16 v0, 0xb

    iput v0, p0, Lׅ/v8;->В:I

    .line 7
    iput-object p1, p0, Lׅ/v8;->B:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method

.method public constructor <init>(Lׅ/rq0;)V
    .locals 1

    const/16 v0, 0x9

    iput v0, p0, Lׅ/v8;->В:I

    .line 5
    iput-object p1, p0, Lׅ/v8;->B:Ljava/lang/Object;

    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-void
.end method

.method public constructor <init>(Lׅ/t11;Landroid/os/Looper;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lׅ/v8;->В:I

    .line 4
    iput-object p1, p0, Lׅ/v8;->B:Ljava/lang/Object;

    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-void
.end method

.method private final B(Landroid/os/Message;)V
    .locals 43

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Lׅ/ar;

    .line 8
    .line 9
    iget-object v3, v2, Lׅ/ar;->x:Lׅ/bf1;

    .line 10
    .line 11
    iget-object v5, v2, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 12
    .line 13
    iget-object v10, v2, Lׅ/ar;->K:Landroid/content/Context;

    .line 14
    .line 15
    iget v4, v0, Landroid/os/Message;->what:I

    .line 16
    .line 17
    const v6, 0x7f0d012e

    .line 18
    .line 19
    .line 20
    const-string v7, "rating"

    .line 21
    .line 22
    if-ne v4, v6, :cond_1

    .line 23
    .line 24
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 25
    .line 26
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 27
    .line 28
    instance-of v3, v0, Ljava/lang/String;

    .line 29
    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    instance-of v3, v0, Ljava/lang/Long;

    .line 33
    .line 34
    if-nez v3, :cond_0

    .line 35
    .line 36
    goto/16 :goto_2e

    .line 37
    .line 38
    :cond_0
    new-instance v3, Landroid/content/ContentValues;

    .line 39
    .line 40
    invoke-direct {v3}, Landroid/content/ContentValues;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v3, v7, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 48
    .line 49
    .line 50
    sget-object v2, Lׅ/cu0;->x:Lׅ/cu0;

    .line 51
    .line 52
    sget-object v2, Lׅ/bh1;->B:Landroid/net/Uri;

    .line 53
    .line 54
    invoke-virtual {v2}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    filled-new-array {v0}, [Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const-string v4, "_id=?"

    .line 71
    .line 72
    invoke-virtual {v5, v2, v3, v4, v0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_1
    const v6, 0x7f0d005e

    .line 77
    .line 78
    .line 79
    const v8, 0x7f0d030a

    .line 80
    .line 81
    .line 82
    const/4 v11, 0x0

    .line 83
    if-ne v4, v6, :cond_4

    .line 84
    .line 85
    iget v14, v0, Landroid/os/Message;->arg1:I

    .line 86
    .line 87
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 88
    .line 89
    invoke-virtual {v2, v0}, Lׅ/ar;->p(Ljava/lang/Object;)Lcom/maxmpz/widget/player/data/IdAndPath;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    if-eqz v0, :cond_a4

    .line 94
    .line 95
    iget-object v2, v0, Lcom/maxmpz/widget/player/data/IdAndPath;->A:Ljava/lang/String;

    .line 96
    .line 97
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    if-eqz v3, :cond_2

    .line 102
    .line 103
    invoke-static {v2}, Lׅ/fk1;->О(Ljava/lang/String;)Z

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    if-eqz v3, :cond_2

    .line 108
    .line 109
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 110
    .line 111
    .line 112
    move-result-object v11

    .line 113
    :cond_2
    move-object/from16 v17, v11

    .line 114
    .line 115
    move-object v2, v10

    .line 116
    check-cast v2, Lcom/maxmpz/widget/StateBus;

    .line 117
    .line 118
    invoke-interface {v2, v8}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    check-cast v2, Landroid/app/Activity;

    .line 123
    .line 124
    if-eqz v2, :cond_3

    .line 125
    .line 126
    move-object v12, v2

    .line 127
    goto :goto_0

    .line 128
    :cond_3
    move-object v12, v10

    .line 129
    :goto_0
    const/4 v15, 0x1

    .line 130
    const/16 v18, 0x0

    .line 131
    .line 132
    const-string v13, "dialogs.InfoActivity"

    .line 133
    .line 134
    move-object/from16 v16, v0

    .line 135
    .line 136
    invoke-static/range {v12 .. v18}, Lcom/maxmpz/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    :cond_4
    const v6, 0x7f0d005f

    .line 141
    .line 142
    .line 143
    const/4 v14, 0x0

    .line 144
    if-ne v4, v6, :cond_6

    .line 145
    .line 146
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 147
    .line 148
    invoke-virtual {v2, v0}, Lׅ/ar;->p(Ljava/lang/Object;)Lcom/maxmpz/widget/player/data/IdAndPath;

    .line 149
    .line 150
    .line 151
    move-result-object v16

    .line 152
    if-eqz v16, :cond_a4

    .line 153
    .line 154
    move-object v0, v10

    .line 155
    check-cast v0, Lcom/maxmpz/widget/StateBus;

    .line 156
    .line 157
    invoke-interface {v0, v8}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    check-cast v0, Landroid/app/Activity;

    .line 162
    .line 163
    if-eqz v0, :cond_5

    .line 164
    .line 165
    move-object v12, v0

    .line 166
    goto :goto_1

    .line 167
    :cond_5
    move-object v12, v10

    .line 168
    :goto_1
    const/16 v17, 0x0

    .line 169
    .line 170
    const/16 v18, 0x0

    .line 171
    .line 172
    const-string v13, "dialogs.EditTagActivity"

    .line 173
    .line 174
    const/4 v15, 0x0

    .line 175
    invoke-static/range {v12 .. v18}, Lcom/maxmpz/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 176
    .line 177
    .line 178
    return-void

    .line 179
    :cond_6
    const v6, 0x7f0d0060

    .line 180
    .line 181
    .line 182
    if-ne v4, v6, :cond_8

    .line 183
    .line 184
    iget v3, v0, Landroid/os/Message;->arg1:I

    .line 185
    .line 186
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 187
    .line 188
    invoke-virtual {v2, v0}, Lׅ/ar;->p(Ljava/lang/Object;)Lcom/maxmpz/widget/player/data/IdAndPath;

    .line 189
    .line 190
    .line 191
    move-result-object v19

    .line 192
    if-eqz v19, :cond_a4

    .line 193
    .line 194
    move-object v0, v10

    .line 195
    check-cast v0, Lcom/maxmpz/widget/StateBus;

    .line 196
    .line 197
    invoke-interface {v0, v8}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    check-cast v0, Landroid/app/Activity;

    .line 202
    .line 203
    if-eqz v0, :cond_7

    .line 204
    .line 205
    move-object v15, v0

    .line 206
    goto :goto_2

    .line 207
    :cond_7
    move-object v15, v10

    .line 208
    :goto_2
    const/16 v20, 0x0

    .line 209
    .line 210
    const/16 v21, 0x0

    .line 211
    .line 212
    const-string v16, "dialogs.LyricsActivity"

    .line 213
    .line 214
    const/16 v18, 0x0

    .line 215
    .line 216
    move/from16 v17, v3

    .line 217
    .line 218
    invoke-static/range {v15 .. v21}, Lcom/maxmpz/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 219
    .line 220
    .line 221
    return-void

    .line 222
    :cond_8
    const v6, 0x7f0d0062

    .line 223
    .line 224
    .line 225
    if-ne v4, v6, :cond_9

    .line 226
    .line 227
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 228
    .line 229
    instance-of v3, v0, Landroid/net/Uri;

    .line 230
    .line 231
    if-eqz v3, :cond_a4

    .line 232
    .line 233
    iget-object v15, v2, Lׅ/ar;->K:Landroid/content/Context;

    .line 234
    .line 235
    move-object/from16 v20, v0

    .line 236
    .line 237
    check-cast v20, Landroid/net/Uri;

    .line 238
    .line 239
    const/16 v21, 0x0

    .line 240
    .line 241
    const-string v16, "dialogs.SelectAlbumArtActivity"

    .line 242
    .line 243
    const/16 v17, 0x0

    .line 244
    .line 245
    const/16 v18, 0x0

    .line 246
    .line 247
    move-object/from16 v19, v0

    .line 248
    .line 249
    invoke-static/range {v15 .. v21}, Lcom/maxmpz/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 250
    .line 251
    .line 252
    return-void

    .line 253
    :cond_9
    const v6, 0x7f0d0064

    .line 254
    .line 255
    .line 256
    const v8, 0x7f0d015c

    .line 257
    .line 258
    .line 259
    if-ne v4, v6, :cond_a

    .line 260
    .line 261
    new-instance v0, Landroid/content/ContentValues;

    .line 262
    .line 263
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 264
    .line 265
    .line 266
    const-string v2, "aa_status"

    .line 267
    .line 268
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 269
    .line 270
    .line 271
    move-result-object v4

    .line 272
    invoke-virtual {v0, v2, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v3}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    const-string v4, "aa_status=2 OR typeof(aa_status)=\'text\'"

    .line 284
    .line 285
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/maxmpz/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 286
    .line 287
    .line 288
    invoke-virtual {v3}, Lׅ/bf1;->getAlbums()Lׅ/hd1;

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/maxmpz/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 297
    .line 298
    .line 299
    invoke-virtual {v3}, Lׅ/bf1;->getArtists()Lׅ/od1;

    .line 300
    .line 301
    .line 302
    move-result-object v2

    .line 303
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 304
    .line 305
    .line 306
    move-result-object v2

    .line 307
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/maxmpz/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 308
    .line 309
    .line 310
    invoke-virtual {v3}, Lׅ/bf1;->getAlbumArtists()Lׅ/ad1;

    .line 311
    .line 312
    .line 313
    move-result-object v2

    .line 314
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 315
    .line 316
    .line 317
    move-result-object v2

    .line 318
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/maxmpz/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 319
    .line 320
    .line 321
    invoke-virtual {v3}, Lׅ/bf1;->getAlbumsByArtist()Lׅ/jd1;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/maxmpz/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 330
    .line 331
    .line 332
    invoke-virtual {v3}, Lׅ/bf1;->getGenres()Lׅ/ue1;

    .line 333
    .line 334
    .line 335
    move-result-object v2

    .line 336
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 337
    .line 338
    .line 339
    move-result-object v2

    .line 340
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/maxmpz/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 341
    .line 342
    .line 343
    invoke-virtual {v3}, Lׅ/bf1;->getYears()Lׅ/ki1;

    .line 344
    .line 345
    .line 346
    move-result-object v2

    .line 347
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 348
    .line 349
    .line 350
    move-result-object v2

    .line 351
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/maxmpz/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 352
    .line 353
    .line 354
    invoke-virtual {v3}, Lׅ/bf1;->getComposers()Lׅ/wd1;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 359
    .line 360
    .line 361
    move-result-object v2

    .line 362
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/maxmpz/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 363
    .line 364
    .line 365
    invoke-virtual {v3}, Lׅ/bf1;->getFolders()Lׅ/ne1;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 370
    .line 371
    .line 372
    move-result-object v2

    .line 373
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/maxmpz/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 374
    .line 375
    .line 376
    invoke-static {v10, v8}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    const v2, 0x7f0d003c

    .line 381
    .line 382
    .line 383
    invoke-interface {v0, v2, v14, v14, v11}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 384
    .line 385
    .line 386
    return-void

    .line 387
    :cond_a
    const v6, 0x7f0d0022

    .line 388
    .line 389
    .line 390
    const/4 v12, 0x0

    .line 391
    const v15, 0x7f0d0049

    .line 392
    .line 393
    .line 394
    const v13, 0x7f0d015b

    .line 395
    .line 396
    .line 397
    if-ne v4, v6, :cond_15

    .line 398
    .line 399
    iget v4, v0, Landroid/os/Message;->arg1:I

    .line 400
    .line 401
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 402
    .line 403
    instance-of v6, v0, Ljava/lang/Long;

    .line 404
    .line 405
    if-nez v6, :cond_c

    .line 406
    .line 407
    invoke-virtual {v2, v0}, Lׅ/ar;->p(Ljava/lang/Object;)Lcom/maxmpz/widget/player/data/IdAndPath;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    if-nez v0, :cond_b

    .line 412
    .line 413
    goto/16 :goto_2e

    .line 414
    .line 415
    :cond_b
    move-object/from16 v18, v10

    .line 416
    .line 417
    iget-wide v9, v0, Lcom/maxmpz/widget/player/data/IdAndPath;->B:J

    .line 418
    .line 419
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    goto :goto_3

    .line 424
    :cond_c
    move-object/from16 v18, v10

    .line 425
    .line 426
    :goto_3
    move-object v8, v0

    .line 427
    check-cast v8, Ljava/lang/Long;

    .line 428
    .line 429
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 430
    .line 431
    .line 432
    move-result-wide v8

    .line 433
    const-wide/16 v19, -0x2

    .line 434
    .line 435
    cmp-long v10, v8, v19

    .line 436
    .line 437
    if-nez v10, :cond_d

    .line 438
    .line 439
    goto/16 :goto_2e

    .line 440
    .line 441
    :cond_d
    invoke-virtual {v3}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 442
    .line 443
    .line 444
    move-result-object v8

    .line 445
    invoke-virtual {v8}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 446
    .line 447
    .line 448
    move-result-object v8

    .line 449
    invoke-virtual {v8}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 450
    .line 451
    .line 452
    move-result-object v8

    .line 453
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v9

    .line 457
    invoke-virtual {v8, v9}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 458
    .line 459
    .line 460
    move-result-object v8

    .line 461
    invoke-virtual {v8}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 462
    .line 463
    .line 464
    move-result-object v20

    .line 465
    iget-object v2, v2, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 466
    .line 467
    filled-new-array {v7}, [Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v21

    .line 471
    const/16 v24, 0x0

    .line 472
    .line 473
    const/16 v25, 0x0

    .line 474
    .line 475
    const/16 v22, 0x0

    .line 476
    .line 477
    const/16 v23, 0x0

    .line 478
    .line 479
    move-object/from16 v19, v2

    .line 480
    .line 481
    invoke-virtual/range {v19 .. v25}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 482
    .line 483
    .line 484
    move-result-object v2

    .line 485
    move-object/from16 v8, v20

    .line 486
    .line 487
    if-eqz v2, :cond_f

    .line 488
    .line 489
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 490
    .line 491
    .line 492
    move-result v9

    .line 493
    if-eqz v9, :cond_e

    .line 494
    .line 495
    invoke-interface {v2, v14}, Landroid/database/Cursor;->getInt(I)I

    .line 496
    .line 497
    .line 498
    move-result v9

    .line 499
    goto :goto_4

    .line 500
    :cond_e
    const/4 v9, 0x0

    .line 501
    :goto_4
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 502
    .line 503
    .line 504
    goto :goto_5

    .line 505
    :cond_f
    const/4 v9, 0x0

    .line 506
    :goto_5
    if-eq v4, v9, :cond_a4

    .line 507
    .line 508
    new-instance v2, Landroid/content/ContentValues;

    .line 509
    .line 510
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 511
    .line 512
    .line 513
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 514
    .line 515
    .line 516
    move-result-object v10

    .line 517
    invoke-virtual {v2, v7, v10}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 518
    .line 519
    .line 520
    invoke-virtual {v5, v8, v2, v11, v11}, Lcom/maxmpz/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 521
    .line 522
    .line 523
    move-result v2

    .line 524
    if-lez v2, :cond_a4

    .line 525
    .line 526
    move-object/from16 v10, v18

    .line 527
    .line 528
    invoke-static {v10, v13}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 529
    .line 530
    .line 531
    move-result-object v2

    .line 532
    const v5, 0x7f0d022f

    .line 533
    .line 534
    .line 535
    invoke-interface {v2, v5, v4, v9, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 536
    .line 537
    .line 538
    sget v0, Lׅ/lh1;->O:I

    .line 539
    .line 540
    const/4 v6, 0x1

    .line 541
    if-ne v4, v6, :cond_10

    .line 542
    .line 543
    const/4 v0, -0x1

    .line 544
    goto :goto_6

    .line 545
    :cond_10
    if-le v4, v6, :cond_11

    .line 546
    .line 547
    const/4 v0, 0x1

    .line 548
    goto :goto_6

    .line 549
    :cond_11
    const/4 v0, 0x0

    .line 550
    :goto_6
    if-ne v9, v6, :cond_12

    .line 551
    .line 552
    const/4 v9, -0x1

    .line 553
    goto :goto_7

    .line 554
    :cond_12
    if-le v9, v6, :cond_13

    .line 555
    .line 556
    const/4 v9, 0x1

    .line 557
    goto :goto_7

    .line 558
    :cond_13
    const/4 v9, 0x0

    .line 559
    :goto_7
    if-eq v0, v9, :cond_14

    .line 560
    .line 561
    const/16 v0, 0x8

    .line 562
    .line 563
    goto :goto_8

    .line 564
    :cond_14
    const/4 v0, 0x0

    .line 565
    :goto_8
    invoke-static {v10, v13}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 566
    .line 567
    .line 568
    move-result-object v2

    .line 569
    invoke-virtual {v3}, Lׅ/bf1;->getTopRated()Lׅ/hi1;

    .line 570
    .line 571
    .line 572
    move-result-object v3

    .line 573
    invoke-interface {v2, v15, v0, v14, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 574
    .line 575
    .line 576
    return-void

    .line 577
    :cond_15
    const v7, 0x7f0d0065

    .line 578
    .line 579
    .line 580
    const-string v9, "_id"

    .line 581
    .line 582
    const/16 v6, 0x20

    .line 583
    .line 584
    if-ne v4, v7, :cond_17

    .line 585
    .line 586
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 587
    .line 588
    instance-of v2, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 589
    .line 590
    if-eqz v2, :cond_a4

    .line 591
    .line 592
    check-cast v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 593
    .line 594
    iget-object v2, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 595
    .line 596
    iget-object v4, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 597
    .line 598
    invoke-virtual {v3, v4}, Lׅ/bf1;->x(Landroid/net/Uri;)Lׅ/ae1;

    .line 599
    .line 600
    .line 601
    move-result-object v3

    .line 602
    new-instance v7, Ljava/lang/StringBuilder;

    .line 603
    .line 604
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 605
    .line 606
    .line 607
    iget-object v8, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 608
    .line 609
    array-length v12, v8

    .line 610
    invoke-static {v7, v9, v8, v14, v12}, Lׅ/i2;->А(Ljava/lang/StringBuilder;Ljava/lang/String;[JII)Z

    .line 611
    .line 612
    .line 613
    move-result v8

    .line 614
    if-eqz v8, :cond_a4

    .line 615
    .line 616
    if-eqz v3, :cond_a4

    .line 617
    .line 618
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->length()I

    .line 619
    .line 620
    .line 621
    move-result v8

    .line 622
    if-lez v8, :cond_a4

    .line 623
    .line 624
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 625
    .line 626
    .line 627
    move-result-object v7

    .line 628
    invoke-virtual {v5, v4, v7, v11}, Lcom/maxmpz/audioplayer/rest/RestProvider;->delete(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I

    .line 629
    .line 630
    .line 631
    move-result v4

    .line 632
    iget-object v5, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->K:Lׅ/uy1;

    .line 633
    .line 634
    if-eqz v5, :cond_16

    .line 635
    .line 636
    invoke-virtual {v5, v10, v0, v4}, Lׅ/uy1;->X(Landroid/content/Context;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;I)V

    .line 637
    .line 638
    .line 639
    :cond_16
    const-string v0, "arg1"

    .line 640
    .line 641
    invoke-virtual {v2, v0, v14}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 642
    .line 643
    .line 644
    move-result v0

    .line 645
    or-int/2addr v0, v6

    .line 646
    const-string v4, "arg2"

    .line 647
    .line 648
    invoke-virtual {v2, v4, v14}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 649
    .line 650
    .line 651
    move-result v2

    .line 652
    invoke-static {v10, v13}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 653
    .line 654
    .line 655
    move-result-object v4

    .line 656
    invoke-interface {v4, v15, v0, v2, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 657
    .line 658
    .line 659
    return-void

    .line 660
    :cond_17
    const v7, 0x7f0d006d

    .line 661
    .line 662
    .line 663
    if-ne v4, v7, :cond_19

    .line 664
    .line 665
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 666
    .line 667
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 668
    .line 669
    const/4 v7, 0x1

    .line 670
    if-ne v0, v7, :cond_18

    .line 671
    .line 672
    const/4 v14, 0x1

    .line 673
    :cond_18
    invoke-virtual {v2, v3, v14}, Lׅ/ar;->Р(Ljava/lang/Object;Z)Z

    .line 674
    .line 675
    .line 676
    return-void

    .line 677
    :cond_19
    const/4 v7, 0x1

    .line 678
    const v6, 0x7f0d0421

    .line 679
    .line 680
    .line 681
    if-ne v4, v6, :cond_1b

    .line 682
    .line 683
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 684
    .line 685
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 686
    .line 687
    if-ne v0, v7, :cond_1a

    .line 688
    .line 689
    const/4 v0, 0x1

    .line 690
    goto :goto_9

    .line 691
    :cond_1a
    const/4 v0, 0x0

    .line 692
    :goto_9
    instance-of v4, v3, [Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 693
    .line 694
    if-eqz v4, :cond_a4

    .line 695
    .line 696
    check-cast v3, [Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 697
    .line 698
    aget-object v4, v3, v14

    .line 699
    .line 700
    invoke-virtual {v2, v4, v0}, Lׅ/ar;->Р(Ljava/lang/Object;Z)Z

    .line 701
    .line 702
    .line 703
    move-result v4

    .line 704
    if-nez v4, :cond_a4

    .line 705
    .line 706
    aget-object v3, v3, v7

    .line 707
    .line 708
    invoke-virtual {v2, v3, v0}, Lׅ/ar;->B(Ljava/lang/Object;Z)V

    .line 709
    .line 710
    .line 711
    return-void

    .line 712
    :cond_1b
    const v7, 0x7f0d006e

    .line 713
    .line 714
    .line 715
    const v6, 0x7f0d0042

    .line 716
    .line 717
    .line 718
    if-ne v4, v7, :cond_20

    .line 719
    .line 720
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 721
    .line 722
    instance-of v2, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 723
    .line 724
    if-eqz v2, :cond_a4

    .line 725
    .line 726
    move-object v2, v0

    .line 727
    check-cast v2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 728
    .line 729
    iget-object v0, v2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->X:Landroid/content/ContentValues;

    .line 730
    .line 731
    iget-object v4, v2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 732
    .line 733
    iget-object v7, v2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 734
    .line 735
    array-length v15, v7

    .line 736
    const/4 v13, 0x1

    .line 737
    if-eq v15, v13, :cond_1c

    .line 738
    .line 739
    goto/16 :goto_2e

    .line 740
    .line 741
    :cond_1c
    invoke-virtual {v3, v4}, Lׅ/bf1;->x(Landroid/net/Uri;)Lׅ/ae1;

    .line 742
    .line 743
    .line 744
    move-result-object v3

    .line 745
    if-eqz v3, :cond_a4

    .line 746
    .line 747
    instance-of v13, v3, Lׅ/uf1;

    .line 748
    .line 749
    if-eqz v13, :cond_1d

    .line 750
    .line 751
    iget-object v0, v2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 752
    .line 753
    const-string v4, "new_name"

    .line 754
    .line 755
    invoke-virtual {v0, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 756
    .line 757
    .line 758
    move-result-object v0

    .line 759
    if-eqz v0, :cond_1e

    .line 760
    .line 761
    :try_start_0
    move-object v0, v3

    .line 762
    check-cast v0, Lׅ/uf1;

    .line 763
    .line 764
    check-cast v0, Lׅ/gh1;

    .line 765
    .line 766
    invoke-virtual {v0, v5, v2}, Lׅ/gh1;->b1(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;)Z

    .line 767
    .line 768
    .line 769
    move-result v0
    :try_end_0
    .catch Lׅ/v20; {:try_start_0 .. :try_end_0} :catch_0

    .line 770
    goto :goto_b

    .line 771
    :catch_0
    move-exception v0

    .line 772
    invoke-static {v10, v8}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 773
    .line 774
    .line 775
    move-result-object v4

    .line 776
    new-instance v5, Lׅ/h31;

    .line 777
    .line 778
    iget-object v0, v0, Lׅ/v20;->B:Ljava/lang/String;

    .line 779
    .line 780
    invoke-direct {v5, v0, v0}, Lׅ/h31;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 781
    .line 782
    .line 783
    invoke-interface {v4, v6, v14, v14, v5}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 784
    .line 785
    .line 786
    goto :goto_a

    .line 787
    :cond_1d
    new-instance v6, Ljava/lang/StringBuilder;

    .line 788
    .line 789
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 790
    .line 791
    .line 792
    array-length v8, v7

    .line 793
    invoke-static {v6, v9, v7, v12, v8}, Lׅ/i2;->А(Ljava/lang/StringBuilder;Ljava/lang/String;[JII)Z

    .line 794
    .line 795
    .line 796
    if-eqz v0, :cond_1e

    .line 797
    .line 798
    invoke-virtual {v0}, Landroid/content/ContentValues;->size()I

    .line 799
    .line 800
    .line 801
    move-result v7

    .line 802
    if-lez v7, :cond_1e

    .line 803
    .line 804
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 805
    .line 806
    .line 807
    move-result-object v6

    .line 808
    invoke-virtual {v5, v4, v0, v6, v11}, Lcom/maxmpz/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 809
    .line 810
    .line 811
    move-result v0

    .line 812
    goto :goto_b

    .line 813
    :cond_1e
    :goto_a
    const/4 v0, 0x0

    .line 814
    :goto_b
    if-lez v0, :cond_a4

    .line 815
    .line 816
    iget-object v4, v2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->K:Lׅ/uy1;

    .line 817
    .line 818
    if-eqz v4, :cond_1f

    .line 819
    .line 820
    invoke-virtual {v4, v10, v2, v0}, Lׅ/uy1;->x(Landroid/content/Context;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;I)V

    .line 821
    .line 822
    .line 823
    :cond_1f
    const v2, 0x7f0d015b

    .line 824
    .line 825
    .line 826
    invoke-static {v10, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 827
    .line 828
    .line 829
    move-result-object v0

    .line 830
    const v2, 0x7f0d0049

    .line 831
    .line 832
    .line 833
    invoke-interface {v0, v2, v14, v14, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 834
    .line 835
    .line 836
    goto/16 :goto_2e

    .line 837
    .line 838
    :cond_20
    const v7, 0x7f0d0082

    .line 839
    .line 840
    .line 841
    if-ne v4, v7, :cond_21

    .line 842
    .line 843
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 844
    .line 845
    invoke-virtual {v2, v0, v14}, Lׅ/ar;->B(Ljava/lang/Object;Z)V

    .line 846
    .line 847
    .line 848
    return-void

    .line 849
    :cond_21
    const v7, 0x7f0d0083

    .line 850
    .line 851
    .line 852
    const-string v13, "DataCmdExecutor"

    .line 853
    .line 854
    const v15, 0x7f0d0034

    .line 855
    .line 856
    .line 857
    if-ne v4, v7, :cond_4a

    .line 858
    .line 859
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 860
    .line 861
    new-instance v2, Ljava/lang/StringBuilder;

    .line 862
    .line 863
    const-string v4, "obj="

    .line 864
    .line 865
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 866
    .line 867
    .line 868
    if-nez v0, :cond_22

    .line 869
    .line 870
    move-object v4, v11

    .line 871
    goto :goto_c

    .line 872
    :cond_22
    instance-of v4, v0, Ljava/lang/String;

    .line 873
    .line 874
    if-eqz v4, :cond_23

    .line 875
    .line 876
    move-object v4, v0

    .line 877
    check-cast v4, Ljava/lang/String;

    .line 878
    .line 879
    goto :goto_c

    .line 880
    :cond_23
    instance-of v4, v0, Landroid/content/Intent;

    .line 881
    .line 882
    if-eqz v4, :cond_24

    .line 883
    .line 884
    move-object v4, v0

    .line 885
    check-cast v4, Landroid/content/Intent;

    .line 886
    .line 887
    new-instance v6, Ljava/lang/StringBuilder;

    .line 888
    .line 889
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 890
    .line 891
    .line 892
    invoke-virtual {v4}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 893
    .line 894
    .line 895
    move-result-object v7

    .line 896
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 897
    .line 898
    .line 899
    const-string v7, " "

    .line 900
    .line 901
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 902
    .line 903
    .line 904
    invoke-virtual {v4}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 905
    .line 906
    .line 907
    move-result-object v4

    .line 908
    invoke-static {v4}, Lcom/maxmpz/utils/AUtils;->dumpBundle(Landroid/os/BaseBundle;)Ljava/lang/String;

    .line 909
    .line 910
    .line 911
    move-result-object v4

    .line 912
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 913
    .line 914
    .line 915
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 916
    .line 917
    .line 918
    move-result-object v4

    .line 919
    goto :goto_c

    .line 920
    :cond_24
    instance-of v4, v0, Landroid/os/Bundle;

    .line 921
    .line 922
    if-eqz v4, :cond_25

    .line 923
    .line 924
    move-object v4, v0

    .line 925
    check-cast v4, Landroid/os/Bundle;

    .line 926
    .line 927
    invoke-static {v4}, Lcom/maxmpz/utils/AUtils;->dumpBundle(Landroid/os/BaseBundle;)Ljava/lang/String;

    .line 928
    .line 929
    .line 930
    move-result-object v4

    .line 931
    goto :goto_c

    .line 932
    :cond_25
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 933
    .line 934
    .line 935
    move-result-object v4

    .line 936
    :goto_c
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 937
    .line 938
    .line 939
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 940
    .line 941
    .line 942
    move-result-object v2

    .line 943
    const-string v4, "handleSearchAndPlay"

    .line 944
    .line 945
    const/4 v6, 0x1

    .line 946
    invoke-static {v6, v13, v4, v2}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 947
    .line 948
    .line 949
    invoke-static {v10, v3, v0}, Lׅ/pl2;->X(Landroid/content/Context;Lׅ/bf1;Ljava/lang/Object;)Lׅ/ye1;

    .line 950
    .line 951
    .line 952
    move-result-object v2

    .line 953
    const v7, 0x7f0d00cd

    .line 954
    .line 955
    .line 956
    if-nez v2, :cond_26

    .line 957
    .line 958
    invoke-static {v10, v15}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 959
    .line 960
    .line 961
    move-result-object v0

    .line 962
    invoke-interface {v0, v7, v14, v14, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 963
    .line 964
    .line 965
    return-void

    .line 966
    :cond_26
    iget-object v8, v2, Lׅ/ye1;->В:Lׅ/hf1;

    .line 967
    .line 968
    if-eqz v8, :cond_49

    .line 969
    .line 970
    if-eqz v0, :cond_49

    .line 971
    .line 972
    invoke-virtual {v5}, Lcom/maxmpz/audioplayer/rest/RestProvider;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 973
    .line 974
    .line 975
    move-result-object v4

    .line 976
    invoke-virtual {v3}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 977
    .line 978
    .line 979
    move-result-object v5

    .line 980
    iget-object v5, v5, Lׅ/ge;->B:Lׅ/bf1;

    .line 981
    .line 982
    iget-boolean v7, v2, Lׅ/ye1;->B:Z

    .line 983
    .line 984
    if-eqz v7, :cond_2e

    .line 985
    .line 986
    new-instance v7, Lׅ/ye1;

    .line 987
    .line 988
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 989
    .line 990
    .line 991
    const/4 v6, 0x1

    .line 992
    iput-boolean v6, v7, Lׅ/ye1;->B:Z

    .line 993
    .line 994
    invoke-static {v10, v5, v0}, Lׅ/pl2;->f(Landroid/content/Context;Lׅ/bf1;Ljava/lang/Object;)Lׅ/ie1;

    .line 995
    .line 996
    .line 997
    move-result-object v8

    .line 998
    if-eqz v8, :cond_27

    .line 999
    .line 1000
    goto/16 :goto_e

    .line 1001
    .line 1002
    :cond_27
    iget-object v8, v2, Lׅ/ye1;->А:Ljava/lang/String;

    .line 1003
    .line 1004
    if-eqz v8, :cond_29

    .line 1005
    .line 1006
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 1007
    .line 1008
    .line 1009
    move-result v12

    .line 1010
    if-nez v12, :cond_28

    .line 1011
    .line 1012
    goto :goto_d

    .line 1013
    :cond_28
    invoke-virtual {v5}, Lׅ/bf1;->getArtists()Lׅ/od1;

    .line 1014
    .line 1015
    .line 1016
    move-result-object v12

    .line 1017
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1018
    .line 1019
    .line 1020
    iput-object v8, v7, Lׅ/ye1;->х:Ljava/lang/String;

    .line 1021
    .line 1022
    sget v13, Lׅ/yh1;->С:I

    .line 1023
    .line 1024
    invoke-static {v4, v5, v7, v12}, Lׅ/ya0;->Х(Landroid/database/sqlite/SQLiteDatabase;Lׅ/bf1;Lׅ/ye1;Lׅ/hf1;)Z

    .line 1025
    .line 1026
    .line 1027
    move-result v13

    .line 1028
    if-eqz v13, :cond_2a

    .line 1029
    .line 1030
    invoke-virtual {v2, v8, v12}, Lׅ/ye1;->B(Ljava/lang/String;Lׅ/hf1;)V

    .line 1031
    .line 1032
    .line 1033
    :cond_29
    :goto_d
    move-object v8, v11

    .line 1034
    goto :goto_e

    .line 1035
    :cond_2a
    iput-object v11, v7, Lׅ/ye1;->х:Ljava/lang/String;

    .line 1036
    .line 1037
    invoke-virtual {v5}, Lׅ/bf1;->getAlbums()Lׅ/hd1;

    .line 1038
    .line 1039
    .line 1040
    move-result-object v12

    .line 1041
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1042
    .line 1043
    .line 1044
    iput-object v8, v7, Lׅ/ye1;->A:Ljava/lang/String;

    .line 1045
    .line 1046
    invoke-static {v4, v5, v7, v12}, Lׅ/ya0;->Х(Landroid/database/sqlite/SQLiteDatabase;Lׅ/bf1;Lׅ/ye1;Lׅ/hf1;)Z

    .line 1047
    .line 1048
    .line 1049
    move-result v13

    .line 1050
    if-eqz v13, :cond_2b

    .line 1051
    .line 1052
    invoke-virtual {v2, v8, v12}, Lׅ/ye1;->B(Ljava/lang/String;Lׅ/hf1;)V

    .line 1053
    .line 1054
    .line 1055
    goto :goto_d

    .line 1056
    :cond_2b
    iput-object v11, v7, Lׅ/ye1;->A:Ljava/lang/String;

    .line 1057
    .line 1058
    invoke-virtual {v5}, Lׅ/bf1;->getGenres()Lׅ/ue1;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v12

    .line 1062
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1063
    .line 1064
    .line 1065
    iput-object v8, v7, Lׅ/ye1;->Х:Ljava/lang/String;

    .line 1066
    .line 1067
    invoke-static {v4, v5, v7, v12}, Lׅ/ya0;->Х(Landroid/database/sqlite/SQLiteDatabase;Lׅ/bf1;Lׅ/ye1;Lׅ/hf1;)Z

    .line 1068
    .line 1069
    .line 1070
    move-result v13

    .line 1071
    if-eqz v13, :cond_2c

    .line 1072
    .line 1073
    invoke-virtual {v2, v8, v12}, Lׅ/ye1;->B(Ljava/lang/String;Lׅ/hf1;)V

    .line 1074
    .line 1075
    .line 1076
    goto :goto_d

    .line 1077
    :cond_2c
    iput-object v11, v7, Lׅ/ye1;->Х:Ljava/lang/String;

    .line 1078
    .line 1079
    invoke-virtual {v5}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 1080
    .line 1081
    .line 1082
    move-result-object v12

    .line 1083
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1084
    .line 1085
    .line 1086
    iput-object v8, v7, Lׅ/ye1;->X:Ljava/lang/String;

    .line 1087
    .line 1088
    invoke-static {v4, v5, v7, v12}, Lׅ/ya0;->Х(Landroid/database/sqlite/SQLiteDatabase;Lׅ/bf1;Lׅ/ye1;Lׅ/hf1;)Z

    .line 1089
    .line 1090
    .line 1091
    move-result v5

    .line 1092
    if-eqz v5, :cond_2d

    .line 1093
    .line 1094
    invoke-virtual {v2, v8, v12}, Lׅ/ye1;->B(Ljava/lang/String;Lׅ/hf1;)V

    .line 1095
    .line 1096
    .line 1097
    goto :goto_d

    .line 1098
    :cond_2d
    iput-object v11, v7, Lׅ/ye1;->X:Ljava/lang/String;

    .line 1099
    .line 1100
    goto :goto_d

    .line 1101
    :cond_2e
    iget-object v7, v2, Lׅ/ye1;->X:Ljava/lang/String;

    .line 1102
    .line 1103
    if-eqz v7, :cond_2f

    .line 1104
    .line 1105
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 1106
    .line 1107
    .line 1108
    move-result v7

    .line 1109
    if-nez v7, :cond_30

    .line 1110
    .line 1111
    :cond_2f
    iget-object v7, v2, Lׅ/ye1;->А:Ljava/lang/String;

    .line 1112
    .line 1113
    if-eqz v7, :cond_29

    .line 1114
    .line 1115
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 1116
    .line 1117
    .line 1118
    move-result v7

    .line 1119
    if-nez v7, :cond_30

    .line 1120
    .line 1121
    goto :goto_d

    .line 1122
    :cond_30
    invoke-static {v10, v5, v0}, Lׅ/pl2;->f(Landroid/content/Context;Lׅ/bf1;Ljava/lang/Object;)Lׅ/ie1;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v8

    .line 1126
    if-eqz v8, :cond_29

    .line 1127
    .line 1128
    :goto_e
    const v5, 0x7f0d00ca

    .line 1129
    .line 1130
    .line 1131
    if-eqz v8, :cond_31

    .line 1132
    .line 1133
    invoke-virtual {v8}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v0

    .line 1137
    invoke-static {v10, v15}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1138
    .line 1139
    .line 1140
    move-result-object v2

    .line 1141
    invoke-interface {v2, v5, v14, v14, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1142
    .line 1143
    .line 1144
    return-void

    .line 1145
    :cond_31
    invoke-virtual {v3}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 1146
    .line 1147
    .line 1148
    move-result-object v7

    .line 1149
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1150
    .line 1151
    .line 1152
    invoke-static {v4, v2}, Lׅ/yh1;->x1(Landroid/database/sqlite/SQLiteDatabase;Lׅ/ye1;)Landroid/net/Uri$Builder;

    .line 1153
    .line 1154
    .line 1155
    move-result-object v7

    .line 1156
    const/16 v13, 0x8

    .line 1157
    .line 1158
    :goto_f
    if-nez v7, :cond_40

    .line 1159
    .line 1160
    iget-boolean v8, v2, Lׅ/ye1;->B:Z

    .line 1161
    .line 1162
    if-nez v8, :cond_40

    .line 1163
    .line 1164
    add-int/lit8 v12, v13, -0x1

    .line 1165
    .line 1166
    if-lez v13, :cond_40

    .line 1167
    .line 1168
    iget-object v7, v2, Lׅ/ye1;->В:Lׅ/hf1;

    .line 1169
    .line 1170
    if-nez v8, :cond_3f

    .line 1171
    .line 1172
    if-nez v7, :cond_32

    .line 1173
    .line 1174
    goto/16 :goto_14

    .line 1175
    .line 1176
    :cond_32
    new-instance v13, Lׅ/ye1;

    .line 1177
    .line 1178
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    .line 1179
    .line 1180
    .line 1181
    iput-boolean v8, v13, Lׅ/ye1;->B:Z

    .line 1182
    .line 1183
    iget-object v8, v2, Lׅ/ye1;->А:Ljava/lang/String;

    .line 1184
    .line 1185
    iput-object v8, v13, Lׅ/ye1;->А:Ljava/lang/String;

    .line 1186
    .line 1187
    iget-object v8, v2, Lׅ/ye1;->A:Ljava/lang/String;

    .line 1188
    .line 1189
    iput-object v8, v13, Lׅ/ye1;->A:Ljava/lang/String;

    .line 1190
    .line 1191
    iget-object v8, v2, Lׅ/ye1;->х:Ljava/lang/String;

    .line 1192
    .line 1193
    iput-object v8, v13, Lׅ/ye1;->х:Ljava/lang/String;

    .line 1194
    .line 1195
    iget-object v8, v2, Lׅ/ye1;->Х:Ljava/lang/String;

    .line 1196
    .line 1197
    iput-object v8, v13, Lׅ/ye1;->Х:Ljava/lang/String;

    .line 1198
    .line 1199
    iget-object v8, v2, Lׅ/ye1;->X:Ljava/lang/String;

    .line 1200
    .line 1201
    iput-object v8, v13, Lׅ/ye1;->X:Ljava/lang/String;

    .line 1202
    .line 1203
    iput-object v7, v13, Lׅ/ye1;->В:Lׅ/hf1;

    .line 1204
    .line 1205
    check-cast v7, Lׅ/rg1;

    .line 1206
    .line 1207
    invoke-interface {v7}, Lׅ/ae1;->d()Lׅ/bf1;

    .line 1208
    .line 1209
    .line 1210
    move-result-object v7

    .line 1211
    invoke-virtual {v7}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 1212
    .line 1213
    .line 1214
    move-result-object v7

    .line 1215
    iput-object v7, v13, Lׅ/ye1;->В:Lׅ/hf1;

    .line 1216
    .line 1217
    invoke-virtual {v2}, Lׅ/ye1;->В()I

    .line 1218
    .line 1219
    .line 1220
    move-result v7

    .line 1221
    invoke-static {v7}, Ljava/lang/Integer;->bitCount(I)I

    .line 1222
    .line 1223
    .line 1224
    move-result v8

    .line 1225
    const/4 v6, 0x1

    .line 1226
    if-gt v8, v6, :cond_37

    .line 1227
    .line 1228
    iput-boolean v6, v13, Lׅ/ye1;->B:Z

    .line 1229
    .line 1230
    and-int/lit8 v2, v7, 0x2

    .line 1231
    .line 1232
    if-eqz v2, :cond_33

    .line 1233
    .line 1234
    iget-object v2, v13, Lׅ/ye1;->A:Ljava/lang/String;

    .line 1235
    .line 1236
    iput-object v2, v13, Lׅ/ye1;->А:Ljava/lang/String;

    .line 1237
    .line 1238
    iput-object v11, v13, Lׅ/ye1;->A:Ljava/lang/String;

    .line 1239
    .line 1240
    :cond_33
    and-int/lit8 v2, v7, 0x4

    .line 1241
    .line 1242
    if-eqz v2, :cond_34

    .line 1243
    .line 1244
    iget-object v2, v13, Lׅ/ye1;->х:Ljava/lang/String;

    .line 1245
    .line 1246
    iput-object v2, v13, Lׅ/ye1;->А:Ljava/lang/String;

    .line 1247
    .line 1248
    iput-object v11, v13, Lׅ/ye1;->х:Ljava/lang/String;

    .line 1249
    .line 1250
    :cond_34
    and-int/lit8 v2, v7, 0x8

    .line 1251
    .line 1252
    if-eqz v2, :cond_35

    .line 1253
    .line 1254
    iget-object v2, v13, Lׅ/ye1;->Х:Ljava/lang/String;

    .line 1255
    .line 1256
    iput-object v2, v13, Lׅ/ye1;->А:Ljava/lang/String;

    .line 1257
    .line 1258
    iput-object v11, v13, Lׅ/ye1;->Х:Ljava/lang/String;

    .line 1259
    .line 1260
    :cond_35
    and-int/lit8 v2, v7, 0x16

    .line 1261
    .line 1262
    if-eqz v2, :cond_36

    .line 1263
    .line 1264
    iget-object v2, v13, Lׅ/ye1;->X:Ljava/lang/String;

    .line 1265
    .line 1266
    iput-object v2, v13, Lׅ/ye1;->А:Ljava/lang/String;

    .line 1267
    .line 1268
    iput-object v11, v13, Lׅ/ye1;->X:Ljava/lang/String;

    .line 1269
    .line 1270
    :cond_36
    :goto_10
    move-object v2, v13

    .line 1271
    goto :goto_14

    .line 1272
    :cond_37
    iget-object v6, v2, Lׅ/ye1;->X:Ljava/lang/String;

    .line 1273
    .line 1274
    if-eqz v6, :cond_39

    .line 1275
    .line 1276
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1277
    .line 1278
    .line 1279
    move-result v6

    .line 1280
    if-nez v6, :cond_38

    .line 1281
    .line 1282
    goto :goto_11

    .line 1283
    :cond_38
    iput-object v11, v13, Lׅ/ye1;->X:Ljava/lang/String;

    .line 1284
    .line 1285
    goto :goto_10

    .line 1286
    :cond_39
    :goto_11
    iget-object v6, v2, Lׅ/ye1;->Х:Ljava/lang/String;

    .line 1287
    .line 1288
    if-eqz v6, :cond_3b

    .line 1289
    .line 1290
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1291
    .line 1292
    .line 1293
    move-result v6

    .line 1294
    if-nez v6, :cond_3a

    .line 1295
    .line 1296
    goto :goto_12

    .line 1297
    :cond_3a
    iput-object v11, v13, Lׅ/ye1;->Х:Ljava/lang/String;

    .line 1298
    .line 1299
    goto :goto_10

    .line 1300
    :cond_3b
    :goto_12
    iget-object v6, v2, Lׅ/ye1;->A:Ljava/lang/String;

    .line 1301
    .line 1302
    if-eqz v6, :cond_3d

    .line 1303
    .line 1304
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1305
    .line 1306
    .line 1307
    move-result v6

    .line 1308
    if-nez v6, :cond_3c

    .line 1309
    .line 1310
    goto :goto_13

    .line 1311
    :cond_3c
    iput-object v11, v13, Lׅ/ye1;->A:Ljava/lang/String;

    .line 1312
    .line 1313
    goto :goto_10

    .line 1314
    :cond_3d
    :goto_13
    iget-object v2, v2, Lׅ/ye1;->х:Ljava/lang/String;

    .line 1315
    .line 1316
    if-eqz v2, :cond_36

    .line 1317
    .line 1318
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1319
    .line 1320
    .line 1321
    move-result v2

    .line 1322
    if-nez v2, :cond_3e

    .line 1323
    .line 1324
    goto :goto_10

    .line 1325
    :cond_3e
    iput-object v11, v13, Lׅ/ye1;->х:Ljava/lang/String;

    .line 1326
    .line 1327
    goto :goto_10

    .line 1328
    :cond_3f
    :goto_14
    invoke-virtual {v3}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 1329
    .line 1330
    .line 1331
    move-result-object v6

    .line 1332
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1333
    .line 1334
    .line 1335
    invoke-static {v4, v2}, Lׅ/yh1;->x1(Landroid/database/sqlite/SQLiteDatabase;Lׅ/ye1;)Landroid/net/Uri$Builder;

    .line 1336
    .line 1337
    .line 1338
    move-result-object v7

    .line 1339
    move v13, v12

    .line 1340
    goto/16 :goto_f

    .line 1341
    .line 1342
    :cond_40
    if-eqz v7, :cond_48

    .line 1343
    .line 1344
    instance-of v2, v0, Ljava/lang/String;

    .line 1345
    .line 1346
    if-eqz v2, :cond_41

    .line 1347
    .line 1348
    check-cast v0, Ljava/lang/String;

    .line 1349
    .line 1350
    goto :goto_17

    .line 1351
    :cond_41
    instance-of v2, v0, Landroid/content/Intent;

    .line 1352
    .line 1353
    if-eqz v2, :cond_42

    .line 1354
    .line 1355
    check-cast v0, Landroid/content/Intent;

    .line 1356
    .line 1357
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 1358
    .line 1359
    .line 1360
    move-result-object v0

    .line 1361
    goto :goto_15

    .line 1362
    :cond_42
    instance-of v2, v0, Landroid/os/Bundle;

    .line 1363
    .line 1364
    if-eqz v2, :cond_47

    .line 1365
    .line 1366
    check-cast v0, Landroid/os/Bundle;

    .line 1367
    .line 1368
    :goto_15
    if-nez v0, :cond_43

    .line 1369
    .line 1370
    goto :goto_18

    .line 1371
    :cond_43
    const-string v2, "android.intent.extra.user_query"

    .line 1372
    .line 1373
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1374
    .line 1375
    .line 1376
    move-result-object v2

    .line 1377
    if-eqz v2, :cond_45

    .line 1378
    .line 1379
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1380
    .line 1381
    .line 1382
    move-result v3

    .line 1383
    if-nez v3, :cond_44

    .line 1384
    .line 1385
    goto :goto_16

    .line 1386
    :cond_44
    move-object v0, v2

    .line 1387
    goto :goto_17

    .line 1388
    :cond_45
    :goto_16
    const-string v2, "user_query"

    .line 1389
    .line 1390
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1391
    .line 1392
    .line 1393
    move-result-object v2

    .line 1394
    if-eqz v2, :cond_46

    .line 1395
    .line 1396
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1397
    .line 1398
    .line 1399
    move-result v3

    .line 1400
    if-nez v3, :cond_44

    .line 1401
    .line 1402
    :cond_46
    const-string v2, "query"

    .line 1403
    .line 1404
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1405
    .line 1406
    .line 1407
    move-result-object v0

    .line 1408
    :goto_17
    if-eqz v0, :cond_47

    .line 1409
    .line 1410
    const v2, 0x7f08098e

    .line 1411
    .line 1412
    .line 1413
    invoke-virtual {v10, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1414
    .line 1415
    .line 1416
    move-result-object v2

    .line 1417
    invoke-static {v0, v2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 1418
    .line 1419
    .line 1420
    move-result v0

    .line 1421
    if-eqz v0, :cond_47

    .line 1422
    .line 1423
    const/4 v9, 0x2

    .line 1424
    goto :goto_19

    .line 1425
    :cond_47
    :goto_18
    const/4 v9, 0x0

    .line 1426
    :goto_19
    const-string v0, "shf"

    .line 1427
    .line 1428
    invoke-static {v9}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 1429
    .line 1430
    .line 1431
    move-result-object v2

    .line 1432
    invoke-virtual {v7, v0, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 1433
    .line 1434
    .line 1435
    invoke-static {v10, v15}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1436
    .line 1437
    .line 1438
    move-result-object v0

    .line 1439
    invoke-virtual {v7}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 1440
    .line 1441
    .line 1442
    move-result-object v2

    .line 1443
    invoke-interface {v0, v5, v14, v14, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1444
    .line 1445
    .line 1446
    return-void

    .line 1447
    :cond_48
    invoke-static {v10, v15}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1448
    .line 1449
    .line 1450
    move-result-object v2

    .line 1451
    const v3, 0x7f0d0317

    .line 1452
    .line 1453
    .line 1454
    invoke-interface {v2, v3, v14, v14, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1455
    .line 1456
    .line 1457
    return-void

    .line 1458
    :cond_49
    invoke-static {v10, v15}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1459
    .line 1460
    .line 1461
    move-result-object v0

    .line 1462
    invoke-interface {v0, v7, v14, v14, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1463
    .line 1464
    .line 1465
    return-void

    .line 1466
    :cond_4a
    const v7, 0x7f0d0069

    .line 1467
    .line 1468
    .line 1469
    const v15, 0x7f0d00a2

    .line 1470
    .line 1471
    .line 1472
    const v11, 0x7f0d0033

    .line 1473
    .line 1474
    .line 1475
    const-wide/16 v27, 0x0

    .line 1476
    .line 1477
    const v9, 0x7f0d0056

    .line 1478
    .line 1479
    .line 1480
    const v8, 0x7f0d015d

    .line 1481
    .line 1482
    .line 1483
    if-ne v4, v7, :cond_52

    .line 1484
    .line 1485
    iget v4, v0, Landroid/os/Message;->arg1:I

    .line 1486
    .line 1487
    const/4 v7, 0x1

    .line 1488
    if-ne v4, v7, :cond_4b

    .line 1489
    .line 1490
    goto :goto_1a

    .line 1491
    :cond_4b
    const/4 v7, 0x0

    .line 1492
    :goto_1a
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1493
    .line 1494
    instance-of v4, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 1495
    .line 1496
    if-nez v4, :cond_4c

    .line 1497
    .line 1498
    goto/16 :goto_2e

    .line 1499
    .line 1500
    :cond_4c
    check-cast v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 1501
    .line 1502
    iget-object v4, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 1503
    .line 1504
    array-length v4, v4

    .line 1505
    if-nez v4, :cond_4d

    .line 1506
    .line 1507
    goto/16 :goto_2e

    .line 1508
    .line 1509
    :cond_4d
    iget-object v4, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 1510
    .line 1511
    invoke-virtual {v3, v4}, Lׅ/bf1;->у(Landroid/net/Uri;)Lׅ/rg1;

    .line 1512
    .line 1513
    .line 1514
    move-result-object v4

    .line 1515
    instance-of v13, v4, Lׅ/zf1;

    .line 1516
    .line 1517
    if-nez v13, :cond_4e

    .line 1518
    .line 1519
    goto/16 :goto_2e

    .line 1520
    .line 1521
    :cond_4e
    move-object v13, v4

    .line 1522
    check-cast v13, Lׅ/zf1;

    .line 1523
    .line 1524
    if-nez v7, :cond_4f

    .line 1525
    .line 1526
    invoke-static {v10, v11}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 1527
    .line 1528
    .line 1529
    move-result-object v11

    .line 1530
    invoke-interface {v11, v15}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 1531
    .line 1532
    .line 1533
    move-result-object v11

    .line 1534
    check-cast v11, Lׅ/m22;

    .line 1535
    .line 1536
    if-eqz v11, :cond_4f

    .line 1537
    .line 1538
    invoke-virtual {v11, v12}, Lׅ/m22;->В(Z)Landroid/net/Uri$Builder;

    .line 1539
    .line 1540
    .line 1541
    move-result-object v11

    .line 1542
    invoke-virtual {v11}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 1543
    .line 1544
    .line 1545
    move-result-object v11

    .line 1546
    move-object/from16 v30, v11

    .line 1547
    .line 1548
    :goto_1b
    const v11, 0x7f0d015c

    .line 1549
    .line 1550
    .line 1551
    goto :goto_1c

    .line 1552
    :cond_4f
    const/16 v30, 0x0

    .line 1553
    .line 1554
    goto :goto_1b

    .line 1555
    :goto_1c
    invoke-static {v10, v11}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1556
    .line 1557
    .line 1558
    move-result-object v11

    .line 1559
    const v12, 0x7f0d015b

    .line 1560
    .line 1561
    .line 1562
    invoke-static {v10, v12}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1563
    .line 1564
    .line 1565
    move-result-object v12

    .line 1566
    const v15, 0x7f0809d2

    .line 1567
    .line 1568
    .line 1569
    :try_start_1
    invoke-interface {v13, v5, v0}, Lׅ/zf1;->o0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;)Lׅ/dx;

    .line 1570
    .line 1571
    .line 1572
    move-result-object v0
    :try_end_1
    .catch Lׅ/x20; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lׅ/y20; {:try_start_1 .. :try_end_1} :catch_1

    .line 1573
    :goto_1d
    const/16 v6, 0x20

    .line 1574
    .line 1575
    const v8, 0x7f0d0049

    .line 1576
    .line 1577
    .line 1578
    const/4 v9, 0x0

    .line 1579
    goto :goto_1e

    .line 1580
    :catch_1
    move-exception v0

    .line 1581
    invoke-static {v10, v8}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1582
    .line 1583
    .line 1584
    move-result-object v8

    .line 1585
    const v6, 0x7f0803e3

    .line 1586
    .line 1587
    .line 1588
    invoke-virtual {v10, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1589
    .line 1590
    .line 1591
    move-result-object v6

    .line 1592
    invoke-virtual {v10, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1593
    .line 1594
    .line 1595
    move-result-object v15

    .line 1596
    filled-new-array {v6, v15}, [Ljava/lang/String;

    .line 1597
    .line 1598
    .line 1599
    move-result-object v6

    .line 1600
    const/16 v15, 0xbb8

    .line 1601
    .line 1602
    invoke-interface {v8, v9, v14, v15, v6}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1603
    .line 1604
    .line 1605
    iget-object v0, v0, Lׅ/ad;->A:Lׅ/dx;

    .line 1606
    .line 1607
    goto :goto_1d

    .line 1608
    :catch_2
    move-exception v0

    .line 1609
    new-instance v31, Lׅ/h31;

    .line 1610
    .line 1611
    invoke-virtual {v10, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1612
    .line 1613
    .line 1614
    move-result-object v39

    .line 1615
    const/16 v36, 0x0

    .line 1616
    .line 1617
    const/16 v40, 0x1

    .line 1618
    .line 1619
    const/16 v32, 0x0

    .line 1620
    .line 1621
    const/16 v33, 0x1

    .line 1622
    .line 1623
    const/16 v34, 0x0

    .line 1624
    .line 1625
    const/16 v35, 0x0

    .line 1626
    .line 1627
    iget-object v6, v0, Lׅ/v20;->B:Ljava/lang/String;

    .line 1628
    .line 1629
    move-object/from16 v38, v6

    .line 1630
    .line 1631
    move-object/from16 v37, v6

    .line 1632
    .line 1633
    invoke-direct/range {v31 .. v40}, Lׅ/h31;-><init>(ZZLandroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 1634
    .line 1635
    .line 1636
    move-object/from16 v6, v31

    .line 1637
    .line 1638
    const v8, 0x7f0d0042

    .line 1639
    .line 1640
    .line 1641
    invoke-interface {v11, v8, v14, v14, v6}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1642
    .line 1643
    .line 1644
    iget-object v0, v0, Lׅ/ad;->A:Lׅ/dx;

    .line 1645
    .line 1646
    goto :goto_1d

    .line 1647
    :goto_1e
    invoke-interface {v12, v8, v6, v14, v9}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1648
    .line 1649
    .line 1650
    if-eqz v0, :cond_51

    .line 1651
    .line 1652
    iget v6, v0, Lׅ/dx;->A:I

    .line 1653
    .line 1654
    if-lez v6, :cond_51

    .line 1655
    .line 1656
    const v6, 0x7f0d003d

    .line 1657
    .line 1658
    .line 1659
    invoke-interface {v4}, Lׅ/rg1;->Р()I

    .line 1660
    .line 1661
    .line 1662
    move-result v4

    .line 1663
    invoke-interface {v11, v6, v4, v14, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1664
    .line 1665
    .line 1666
    if-nez v7, :cond_51

    .line 1667
    .line 1668
    if-eqz v30, :cond_51

    .line 1669
    .line 1670
    iget-object v0, v2, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 1671
    .line 1672
    const-string v2, "COUNT(*)"

    .line 1673
    .line 1674
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1675
    .line 1676
    .line 1677
    move-result-object v31

    .line 1678
    const/16 v34, 0x0

    .line 1679
    .line 1680
    const/16 v35, 0x0

    .line 1681
    .line 1682
    const/16 v32, 0x0

    .line 1683
    .line 1684
    const/16 v33, 0x0

    .line 1685
    .line 1686
    move-object/from16 v29, v0

    .line 1687
    .line 1688
    invoke-virtual/range {v29 .. v35}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 1689
    .line 1690
    .line 1691
    move-result-object v0

    .line 1692
    if-eqz v0, :cond_51

    .line 1693
    .line 1694
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 1695
    .line 1696
    .line 1697
    move-result v2

    .line 1698
    if-eqz v2, :cond_50

    .line 1699
    .line 1700
    invoke-interface {v0, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 1701
    .line 1702
    .line 1703
    move-result-wide v6

    .line 1704
    cmp-long v2, v6, v27

    .line 1705
    .line 1706
    if-nez v2, :cond_50

    .line 1707
    .line 1708
    const v2, 0x7f0d0034

    .line 1709
    .line 1710
    .line 1711
    invoke-static {v10, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1712
    .line 1713
    .line 1714
    move-result-object v4

    .line 1715
    const v2, 0x7f0d00cf

    .line 1716
    .line 1717
    .line 1718
    const/4 v9, 0x0

    .line 1719
    invoke-interface {v4, v2, v14, v14, v9}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1720
    .line 1721
    .line 1722
    :cond_50
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 1723
    .line 1724
    .line 1725
    :cond_51
    instance-of v0, v13, Lׅ/jh1;

    .line 1726
    .line 1727
    if-eqz v0, :cond_a4

    .line 1728
    .line 1729
    const/4 v2, 0x2

    .line 1730
    new-array v0, v2, [I

    .line 1731
    .line 1732
    invoke-virtual {v3}, Lׅ/bf1;->getQueue()Lׅ/jh1;

    .line 1733
    .line 1734
    .line 1735
    move-result-object v2

    .line 1736
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1737
    .line 1738
    .line 1739
    invoke-static {v5, v0}, Lׅ/jh1;->x1(Lcom/maxmpz/audioplayer/rest/RestProvider;[I)V

    .line 1740
    .line 1741
    .line 1742
    const v2, 0x7f0d0034

    .line 1743
    .line 1744
    .line 1745
    invoke-static {v10, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 1746
    .line 1747
    .line 1748
    move-result-object v0

    .line 1749
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1750
    .line 1751
    const v3, 0x7f0d00d1

    .line 1752
    .line 1753
    .line 1754
    invoke-interface {v0, v3, v14, v14, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1755
    .line 1756
    .line 1757
    goto/16 :goto_2e

    .line 1758
    .line 1759
    :cond_52
    const/4 v7, 0x1

    .line 1760
    const v6, 0x7f0d006b

    .line 1761
    .line 1762
    .line 1763
    if-eq v4, v6, :cond_a6

    .line 1764
    .line 1765
    const v6, 0x7f0d0467

    .line 1766
    .line 1767
    .line 1768
    if-ne v4, v6, :cond_53

    .line 1769
    .line 1770
    goto/16 :goto_2f

    .line 1771
    .line 1772
    :cond_53
    const v6, 0x7f0d0463

    .line 1773
    .line 1774
    .line 1775
    const/16 v24, 0x0

    .line 1776
    .line 1777
    const-string v12, "no_toast"

    .line 1778
    .line 1779
    const-string v7, "uri"

    .line 1780
    .line 1781
    const-string v15, ""

    .line 1782
    .line 1783
    if-ne v4, v6, :cond_5f

    .line 1784
    .line 1785
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1786
    .line 1787
    instance-of v2, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 1788
    .line 1789
    if-nez v2, :cond_54

    .line 1790
    .line 1791
    goto/16 :goto_2e

    .line 1792
    .line 1793
    :cond_54
    check-cast v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 1794
    .line 1795
    iget-object v2, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 1796
    .line 1797
    iget-object v11, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 1798
    .line 1799
    array-length v4, v11

    .line 1800
    if-nez v4, :cond_55

    .line 1801
    .line 1802
    goto/16 :goto_2e

    .line 1803
    .line 1804
    :cond_55
    :try_start_2
    invoke-virtual {v2, v7}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 1805
    .line 1806
    .line 1807
    move-result-object v4

    .line 1808
    check-cast v4, Landroid/net/Uri;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 1809
    .line 1810
    if-nez v4, :cond_56

    .line 1811
    .line 1812
    goto/16 :goto_2e

    .line 1813
    .line 1814
    :cond_56
    iget-object v0, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 1815
    .line 1816
    invoke-virtual {v3, v0}, Lׅ/bf1;->x(Landroid/net/Uri;)Lׅ/ae1;

    .line 1817
    .line 1818
    .line 1819
    move-result-object v0

    .line 1820
    instance-of v3, v0, Lׅ/fe1;

    .line 1821
    .line 1822
    if-nez v3, :cond_57

    .line 1823
    .line 1824
    goto/16 :goto_2e

    .line 1825
    .line 1826
    :cond_57
    check-cast v0, Lׅ/fe1;

    .line 1827
    .line 1828
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1829
    .line 1830
    .line 1831
    array-length v3, v11

    .line 1832
    if-nez v3, :cond_58

    .line 1833
    .line 1834
    :goto_1f
    const/4 v11, 0x1

    .line 1835
    :goto_20
    const/16 v16, 0x0

    .line 1836
    .line 1837
    goto/16 :goto_24

    .line 1838
    .line 1839
    :cond_58
    invoke-virtual {v5}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 1840
    .line 1841
    .line 1842
    move-result-object v6

    .line 1843
    if-nez v6, :cond_59

    .line 1844
    .line 1845
    goto :goto_1f

    .line 1846
    :cond_59
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1847
    .line 1848
    const-string v7, "["

    .line 1849
    .line 1850
    invoke-direct {v3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1851
    .line 1852
    .line 1853
    array-length v13, v11

    .line 1854
    const/4 v7, 0x0

    .line 1855
    const/16 v16, 0x0

    .line 1856
    .line 1857
    :goto_21
    if-ge v7, v13, :cond_5c

    .line 1858
    .line 1859
    aget-wide v17, v11, v7

    .line 1860
    .line 1861
    const v19, 0x7f0d0056

    .line 1862
    .line 1863
    .line 1864
    const/4 v9, 0x1

    .line 1865
    move-object v8, v4

    .line 1866
    move-object v4, v0

    .line 1867
    move-object v0, v8

    .line 1868
    move-wide/from16 v41, v17

    .line 1869
    .line 1870
    move/from16 v17, v7

    .line 1871
    .line 1872
    move-wide/from16 v7, v41

    .line 1873
    .line 1874
    move-object/from16 v20, v11

    .line 1875
    .line 1876
    const/4 v11, 0x1

    .line 1877
    invoke-virtual/range {v4 .. v9}, Lׅ/fe1;->Q0(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;JZ)Ljava/lang/String;

    .line 1878
    .line 1879
    .line 1880
    move-result-object v7

    .line 1881
    if-eqz v7, :cond_5b

    .line 1882
    .line 1883
    if-eqz v16, :cond_5a

    .line 1884
    .line 1885
    const-string v8, ",\n"

    .line 1886
    .line 1887
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1888
    .line 1889
    .line 1890
    :cond_5a
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1891
    .line 1892
    .line 1893
    add-int/lit8 v16, v16, 0x1

    .line 1894
    .line 1895
    :cond_5b
    add-int/lit8 v7, v17, 0x1

    .line 1896
    .line 1897
    move-object v8, v4

    .line 1898
    move-object v4, v0

    .line 1899
    move-object v0, v8

    .line 1900
    move-object/from16 v11, v20

    .line 1901
    .line 1902
    const v8, 0x7f0d015d

    .line 1903
    .line 1904
    .line 1905
    const v9, 0x7f0d0056

    .line 1906
    .line 1907
    .line 1908
    goto :goto_21

    .line 1909
    :cond_5c
    move-object v0, v4

    .line 1910
    const/4 v11, 0x1

    .line 1911
    const-string v4, "\n]"

    .line 1912
    .line 1913
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1914
    .line 1915
    .line 1916
    if-nez v16, :cond_5d

    .line 1917
    .line 1918
    goto :goto_20

    .line 1919
    :cond_5d
    invoke-virtual {v5}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 1920
    .line 1921
    .line 1922
    move-result-object v4

    .line 1923
    :try_start_3
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 1924
    .line 1925
    .line 1926
    invoke-virtual {v4}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 1927
    .line 1928
    .line 1929
    move-result-object v4

    .line 1930
    const-string v5, "wt"

    .line 1931
    .line 1932
    invoke-virtual {v4, v0, v5}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    .line 1933
    .line 1934
    .line 1935
    move-result-object v4

    .line 1936
    if-nez v4, :cond_5e

    .line 1937
    .line 1938
    const/4 v9, 0x0

    .line 1939
    invoke-static {v4, v9}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 1940
    .line 1941
    .line 1942
    goto :goto_20

    .line 1943
    :catchall_0
    move-exception v0

    .line 1944
    goto :goto_23

    .line 1945
    :cond_5e
    :try_start_4
    new-instance v5, Ljava/io/FileWriter;

    .line 1946
    .line 1947
    invoke-virtual {v4}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 1948
    .line 1949
    .line 1950
    move-result-object v0

    .line 1951
    invoke-direct {v5, v0}, Ljava/io/FileWriter;-><init>(Ljava/io/FileDescriptor;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 1952
    .line 1953
    .line 1954
    :try_start_5
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1955
    .line 1956
    .line 1957
    move-result-object v0

    .line 1958
    invoke-virtual {v5, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 1959
    .line 1960
    .line 1961
    :try_start_6
    invoke-interface {v5}, Ljava/io/Closeable;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 1962
    .line 1963
    .line 1964
    :try_start_7
    invoke-interface {v4}, Ljava/io/Closeable;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 1965
    .line 1966
    .line 1967
    goto :goto_24

    .line 1968
    :catchall_1
    move-exception v0

    .line 1969
    move-object v3, v0

    .line 1970
    goto :goto_22

    .line 1971
    :catchall_2
    move-exception v0

    .line 1972
    move-object v3, v0

    .line 1973
    :try_start_8
    throw v3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 1974
    :catchall_3
    move-exception v0

    .line 1975
    :try_start_9
    invoke-static {v5, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1976
    .line 1977
    .line 1978
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 1979
    :goto_22
    :try_start_a
    throw v3
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 1980
    :catchall_4
    move-exception v0

    .line 1981
    :try_start_b
    invoke-static {v4, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1982
    .line 1983
    .line 1984
    throw v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 1985
    :goto_23
    const-string v3, "RestEqPresets"

    .line 1986
    .line 1987
    invoke-static {v3, v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1988
    .line 1989
    .line 1990
    goto/16 :goto_20

    .line 1991
    .line 1992
    :goto_24
    invoke-virtual {v2, v12, v14}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 1993
    .line 1994
    .line 1995
    move-result v0

    .line 1996
    if-nez v0, :cond_a4

    .line 1997
    .line 1998
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1999
    .line 2000
    .line 2001
    move-result-object v0

    .line 2002
    new-array v2, v11, [Ljava/lang/Object;

    .line 2003
    .line 2004
    aput-object v0, v2, v24

    .line 2005
    .line 2006
    const v0, 0x7f08025d

    .line 2007
    .line 2008
    .line 2009
    invoke-virtual {v10, v0, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 2010
    .line 2011
    .line 2012
    move-result-object v0

    .line 2013
    new-array v2, v11, [Ljava/lang/CharSequence;

    .line 2014
    .line 2015
    aput-object v0, v2, v24

    .line 2016
    .line 2017
    const v6, 0x7f0d015d

    .line 2018
    .line 2019
    .line 2020
    invoke-static {v10, v6}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 2021
    .line 2022
    .line 2023
    move-result-object v0

    .line 2024
    const v8, 0x7f0d0056

    .line 2025
    .line 2026
    .line 2027
    invoke-interface {v0, v8, v14, v14, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2028
    .line 2029
    .line 2030
    goto/16 :goto_2e

    .line 2031
    .line 2032
    :catchall_5
    move-exception v0

    .line 2033
    invoke-static {v13, v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 2034
    .line 2035
    .line 2036
    goto/16 :goto_2e

    .line 2037
    .line 2038
    :cond_5f
    const v6, 0x7f0d015d

    .line 2039
    .line 2040
    .line 2041
    const v8, 0x7f0d0056

    .line 2042
    .line 2043
    .line 2044
    const v9, 0x7f0d0033

    .line 2045
    .line 2046
    .line 2047
    const/16 v25, 0x1

    .line 2048
    .line 2049
    const v11, 0x7f0d0465

    .line 2050
    .line 2051
    .line 2052
    if-ne v4, v11, :cond_63

    .line 2053
    .line 2054
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2055
    .line 2056
    instance-of v2, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 2057
    .line 2058
    if-nez v2, :cond_60

    .line 2059
    .line 2060
    goto/16 :goto_2e

    .line 2061
    .line 2062
    :cond_60
    check-cast v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 2063
    .line 2064
    iget-object v2, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 2065
    .line 2066
    :try_start_c
    invoke-virtual {v2, v7}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 2067
    .line 2068
    .line 2069
    move-result-object v4

    .line 2070
    check-cast v4, Landroid/net/Uri;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 2071
    .line 2072
    if-nez v4, :cond_61

    .line 2073
    .line 2074
    goto/16 :goto_2e

    .line 2075
    .line 2076
    :cond_61
    iget-object v0, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 2077
    .line 2078
    invoke-virtual {v3, v0}, Lׅ/bf1;->x(Landroid/net/Uri;)Lׅ/ae1;

    .line 2079
    .line 2080
    .line 2081
    move-result-object v0

    .line 2082
    instance-of v7, v0, Lׅ/fe1;

    .line 2083
    .line 2084
    if-nez v7, :cond_62

    .line 2085
    .line 2086
    goto/16 :goto_2e

    .line 2087
    .line 2088
    :cond_62
    :try_start_d
    check-cast v0, Lׅ/fe1;

    .line 2089
    .line 2090
    const/4 v9, 0x0

    .line 2091
    invoke-virtual {v0, v5, v4, v9, v14}, Lׅ/fe1;->T0(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;Ljava/lang/String;Z)[Ljava/lang/CharSequence;

    .line 2092
    .line 2093
    .line 2094
    move-result-object v0

    .line 2095
    const v4, 0x7f0d015b

    .line 2096
    .line 2097
    .line 2098
    invoke-static {v10, v4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 2099
    .line 2100
    .line 2101
    move-result-object v4

    .line 2102
    invoke-virtual {v3}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 2103
    .line 2104
    .line 2105
    move-result-object v3

    .line 2106
    const v5, 0x7f0d0049

    .line 2107
    .line 2108
    .line 2109
    invoke-interface {v4, v5, v14, v14, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V
    :try_end_d
    .catch Ljava/lang/RuntimeException; {:try_start_d .. :try_end_d} :catch_3

    .line 2110
    .line 2111
    .line 2112
    goto :goto_25

    .line 2113
    :catch_3
    move-exception v0

    .line 2114
    const/4 v3, 0x2

    .line 2115
    new-array v3, v3, [Ljava/lang/CharSequence;

    .line 2116
    .line 2117
    const v4, 0x7f0803e3

    .line 2118
    .line 2119
    .line 2120
    invoke-virtual {v10, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 2121
    .line 2122
    .line 2123
    move-result-object v4

    .line 2124
    aput-object v4, v3, v14

    .line 2125
    .line 2126
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2127
    .line 2128
    .line 2129
    move-result-object v0

    .line 2130
    aput-object v0, v3, v25

    .line 2131
    .line 2132
    move-object v0, v3

    .line 2133
    :goto_25
    invoke-virtual {v2, v12, v14}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 2134
    .line 2135
    .line 2136
    move-result v2

    .line 2137
    if-nez v2, :cond_a4

    .line 2138
    .line 2139
    invoke-static {v10, v6}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 2140
    .line 2141
    .line 2142
    move-result-object v2

    .line 2143
    invoke-interface {v2, v8, v14, v14, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2144
    .line 2145
    .line 2146
    goto/16 :goto_2e

    .line 2147
    .line 2148
    :catchall_6
    move-exception v0

    .line 2149
    invoke-static {v13, v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 2150
    .line 2151
    .line 2152
    goto/16 :goto_2e

    .line 2153
    .line 2154
    :cond_63
    const v7, 0x7f0d0076

    .line 2155
    .line 2156
    .line 2157
    if-ne v4, v7, :cond_64

    .line 2158
    .line 2159
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2160
    .line 2161
    iget v4, v0, Landroid/os/Message;->arg1:I

    .line 2162
    .line 2163
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 2164
    .line 2165
    invoke-virtual {v2, v4, v0, v3}, Lׅ/ar;->x(IILjava/lang/Object;)V

    .line 2166
    .line 2167
    .line 2168
    return-void

    .line 2169
    :cond_64
    const v7, 0x7f0d007e

    .line 2170
    .line 2171
    .line 2172
    if-ne v4, v7, :cond_65

    .line 2173
    .line 2174
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2175
    .line 2176
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 2177
    .line 2178
    invoke-virtual {v2, v0, v3}, Lׅ/ar;->y(ILjava/lang/Object;)V

    .line 2179
    .line 2180
    .line 2181
    return-void

    .line 2182
    :cond_65
    const v7, 0x7f0d03f9

    .line 2183
    .line 2184
    .line 2185
    if-ne v4, v7, :cond_68

    .line 2186
    .line 2187
    invoke-static {v10, v9}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 2188
    .line 2189
    .line 2190
    move-result-object v0

    .line 2191
    const v2, 0x7f0d00a2

    .line 2192
    .line 2193
    .line 2194
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 2195
    .line 2196
    .line 2197
    move-result-object v2

    .line 2198
    check-cast v2, Lׅ/m22;

    .line 2199
    .line 2200
    if-eqz v2, :cond_a4

    .line 2201
    .line 2202
    invoke-virtual {v2}, Lׅ/m22;->P()Z

    .line 2203
    .line 2204
    .line 2205
    move-result v4

    .line 2206
    if-eqz v4, :cond_a4

    .line 2207
    .line 2208
    iget v4, v2, Lׅ/m22;->e:I

    .line 2209
    .line 2210
    invoke-static {v4}, Lׅ/ww0;->k(I)Z

    .line 2211
    .line 2212
    .line 2213
    move-result v4

    .line 2214
    if-eqz v4, :cond_66

    .line 2215
    .line 2216
    goto/16 :goto_2e

    .line 2217
    .line 2218
    :cond_66
    iget-object v4, v2, Lׅ/m22;->Z:Lׅ/ie1;

    .line 2219
    .line 2220
    const v7, 0x7f0d00aa

    .line 2221
    .line 2222
    .line 2223
    invoke-interface {v0, v7}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 2224
    .line 2225
    .line 2226
    move-result v0

    .line 2227
    if-gez v0, :cond_67

    .line 2228
    .line 2229
    const/4 v0, 0x0

    .line 2230
    :cond_67
    new-instance v7, Landroid/os/Bundle;

    .line 2231
    .line 2232
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 2233
    .line 2234
    .line 2235
    const-string v9, "pos_ms"

    .line 2236
    .line 2237
    invoke-virtual {v7, v9, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 2238
    .line 2239
    .line 2240
    new-instance v26, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 2241
    .line 2242
    iget-object v9, v2, Lׅ/m22;->j:Landroid/net/Uri;

    .line 2243
    .line 2244
    invoke-virtual {v2}, Lׅ/m22;->X()J

    .line 2245
    .line 2246
    .line 2247
    move-result-wide v11

    .line 2248
    const/4 v13, 0x1

    .line 2249
    new-array v2, v13, [J

    .line 2250
    .line 2251
    aput-wide v11, v2, v24

    .line 2252
    .line 2253
    const/16 v29, 0x0

    .line 2254
    .line 2255
    move-object/from16 v28, v2

    .line 2256
    .line 2257
    move-object/from16 v31, v4

    .line 2258
    .line 2259
    move-object/from16 v30, v7

    .line 2260
    .line 2261
    move-object/from16 v27, v9

    .line 2262
    .line 2263
    invoke-direct/range {v26 .. v31}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;Lׅ/ie1;)V

    .line 2264
    .line 2265
    .line 2266
    move-object/from16 v4, v26

    .line 2267
    .line 2268
    move-object/from16 v2, v31

    .line 2269
    .line 2270
    invoke-virtual {v3}, Lׅ/bf1;->getBookmarks()Lׅ/td1;

    .line 2271
    .line 2272
    .line 2273
    move-result-object v7

    .line 2274
    invoke-virtual {v7, v5, v2, v4}, Lׅ/td1;->v1(Lcom/maxmpz/audioplayer/rest/RestProvider;Lׅ/bg1;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;)I

    .line 2275
    .line 2276
    .line 2277
    move-result v2

    .line 2278
    if-lez v2, :cond_a4

    .line 2279
    .line 2280
    const v2, 0x7f0d015b

    .line 2281
    .line 2282
    .line 2283
    invoke-static {v10, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 2284
    .line 2285
    .line 2286
    move-result-object v2

    .line 2287
    invoke-virtual {v3}, Lׅ/bf1;->getBookmarks()Lׅ/td1;

    .line 2288
    .line 2289
    .line 2290
    move-result-object v3

    .line 2291
    const v5, 0x7f0d0049

    .line 2292
    .line 2293
    .line 2294
    invoke-interface {v2, v5, v14, v14, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2295
    .line 2296
    .line 2297
    new-instance v2, Ljava/lang/StringBuilder;

    .line 2298
    .line 2299
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 2300
    .line 2301
    .line 2302
    invoke-static {v2, v0, v14}, Lcom/maxmpz/utils/Utils;->A(Ljava/lang/StringBuilder;IZ)V

    .line 2303
    .line 2304
    .line 2305
    const v0, 0x7f080044

    .line 2306
    .line 2307
    .line 2308
    invoke-virtual {v10, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 2309
    .line 2310
    .line 2311
    move-result-object v0

    .line 2312
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2313
    .line 2314
    .line 2315
    move-result-object v2

    .line 2316
    const/4 v3, 0x2

    .line 2317
    new-array v3, v3, [Ljava/lang/Object;

    .line 2318
    .line 2319
    aput-object v0, v3, v24

    .line 2320
    .line 2321
    const/16 v25, 0x1

    .line 2322
    .line 2323
    aput-object v2, v3, v25

    .line 2324
    .line 2325
    const v0, 0x7f0803b6

    .line 2326
    .line 2327
    .line 2328
    invoke-virtual {v10, v0, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 2329
    .line 2330
    .line 2331
    move-result-object v0

    .line 2332
    invoke-static {v10, v6}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 2333
    .line 2334
    .line 2335
    move-result-object v2

    .line 2336
    const/16 v3, 0x7d0

    .line 2337
    .line 2338
    filled-new-array {v0}, [Ljava/lang/String;

    .line 2339
    .line 2340
    .line 2341
    move-result-object v0

    .line 2342
    invoke-interface {v2, v8, v14, v3, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2343
    .line 2344
    .line 2345
    return-void

    .line 2346
    :cond_68
    const v7, 0x7f0d0078

    .line 2347
    .line 2348
    .line 2349
    if-ne v4, v7, :cond_69

    .line 2350
    .line 2351
    invoke-virtual {v3}, Lׅ/bf1;->getQueue()Lׅ/jh1;

    .line 2352
    .line 2353
    .line 2354
    move-result-object v0

    .line 2355
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2356
    .line 2357
    .line 2358
    move-wide/from16 v6, v27

    .line 2359
    .line 2360
    invoke-static {v5, v6, v7}, Lׅ/jh1;->v1(Lcom/maxmpz/audioplayer/rest/RestProvider;J)Z

    .line 2361
    .line 2362
    .line 2363
    move-result v0

    .line 2364
    if-eqz v0, :cond_a4

    .line 2365
    .line 2366
    const v2, 0x7f0d0034

    .line 2367
    .line 2368
    .line 2369
    invoke-static {v10, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 2370
    .line 2371
    .line 2372
    move-result-object v0

    .line 2373
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2374
    .line 2375
    const v4, 0x7f0d00d1

    .line 2376
    .line 2377
    .line 2378
    invoke-interface {v0, v4, v14, v14, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2379
    .line 2380
    .line 2381
    const v2, 0x7f0d015b

    .line 2382
    .line 2383
    .line 2384
    invoke-static {v10, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 2385
    .line 2386
    .line 2387
    move-result-object v0

    .line 2388
    invoke-virtual {v3}, Lׅ/bf1;->getQueue()Lׅ/jh1;

    .line 2389
    .line 2390
    .line 2391
    move-result-object v2

    .line 2392
    const v5, 0x7f0d0049

    .line 2393
    .line 2394
    .line 2395
    invoke-interface {v0, v5, v14, v14, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2396
    .line 2397
    .line 2398
    return-void

    .line 2399
    :cond_69
    const v7, 0x7f0d0229

    .line 2400
    .line 2401
    .line 2402
    if-ne v4, v7, :cond_6a

    .line 2403
    .line 2404
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2405
    .line 2406
    invoke-virtual {v2, v0, v14}, Lׅ/ar;->A(Ljava/lang/Object;Z)V

    .line 2407
    .line 2408
    .line 2409
    return-void

    .line 2410
    :cond_6a
    const v7, 0x7f0d0388

    .line 2411
    .line 2412
    .line 2413
    if-ne v4, v7, :cond_6b

    .line 2414
    .line 2415
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2416
    .line 2417
    const/4 v6, 0x1

    .line 2418
    invoke-virtual {v2, v0, v6}, Lׅ/ar;->A(Ljava/lang/Object;Z)V

    .line 2419
    .line 2420
    .line 2421
    return-void

    .line 2422
    :cond_6b
    const v7, 0x7f0d0072

    .line 2423
    .line 2424
    .line 2425
    if-ne v4, v7, :cond_6f

    .line 2426
    .line 2427
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2428
    .line 2429
    instance-of v2, v0, Ljava/lang/Long;

    .line 2430
    .line 2431
    if-nez v2, :cond_6c

    .line 2432
    .line 2433
    goto/16 :goto_2e

    .line 2434
    .line 2435
    :cond_6c
    check-cast v0, Ljava/lang/Long;

    .line 2436
    .line 2437
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 2438
    .line 2439
    .line 2440
    move-result-wide v6

    .line 2441
    const-wide/16 v27, 0x0

    .line 2442
    .line 2443
    cmp-long v0, v6, v27

    .line 2444
    .line 2445
    if-eqz v0, :cond_a4

    .line 2446
    .line 2447
    invoke-virtual {v3}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 2448
    .line 2449
    .line 2450
    move-result-object v2

    .line 2451
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2452
    .line 2453
    .line 2454
    if-nez v0, :cond_6d

    .line 2455
    .line 2456
    const/4 v0, 0x0

    .line 2457
    goto :goto_27

    .line 2458
    :cond_6d
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 2459
    .line 2460
    .line 2461
    move-result-object v0

    .line 2462
    filled-new-array {v0, v0}, [Ljava/lang/String;

    .line 2463
    .line 2464
    .line 2465
    move-result-object v0

    .line 2466
    invoke-virtual {v5}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2467
    .line 2468
    .line 2469
    move-result-object v2

    .line 2470
    if-nez v2, :cond_6e

    .line 2471
    .line 2472
    const-string v0, "RestProvider"

    .line 2473
    .line 2474
    const-string v2, "no db"

    .line 2475
    .line 2476
    invoke-static {v0, v2}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 2477
    .line 2478
    .line 2479
    const/4 v0, 0x0

    .line 2480
    goto :goto_26

    .line 2481
    :cond_6e
    const-string v3, "playlist_entries"

    .line 2482
    .line 2483
    const-string v4, "playlist_id=? AND EXISTS (SELECT 1 FROM playlist_entries AS t2 WHERE t2.playlist_id=? AND playlist_entries.folder_file_id=t2.folder_file_id AND playlist_entries._id>t2._id)"

    .line 2484
    .line 2485
    invoke-virtual {v2, v3, v4, v0}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 2486
    .line 2487
    .line 2488
    move-result v0

    .line 2489
    :goto_26
    sget-object v2, Lׅ/gh1;->Р:[Ljava/lang/String;

    .line 2490
    .line 2491
    invoke-virtual {v5}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2492
    .line 2493
    .line 2494
    move-result-object v2

    .line 2495
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 2496
    .line 2497
    .line 2498
    invoke-static {v2, v6, v7}, Lׅ/ta0;->Х(Landroid/database/sqlite/SQLiteDatabase;J)V

    .line 2499
    .line 2500
    .line 2501
    :goto_27
    if-lez v0, :cond_a4

    .line 2502
    .line 2503
    const v2, 0x7f0d015b

    .line 2504
    .line 2505
    .line 2506
    invoke-static {v10, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 2507
    .line 2508
    .line 2509
    move-result-object v0

    .line 2510
    const v5, 0x7f0d0049

    .line 2511
    .line 2512
    .line 2513
    const/16 v6, 0x20

    .line 2514
    .line 2515
    const/4 v9, 0x0

    .line 2516
    invoke-interface {v0, v5, v6, v14, v9}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2517
    .line 2518
    .line 2519
    return-void

    .line 2520
    :cond_6f
    const v7, 0x7f0d0074

    .line 2521
    .line 2522
    .line 2523
    if-ne v4, v7, :cond_73

    .line 2524
    .line 2525
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 2526
    .line 2527
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2528
    .line 2529
    instance-of v4, v0, Landroid/net/Uri;

    .line 2530
    .line 2531
    if-nez v4, :cond_70

    .line 2532
    .line 2533
    goto/16 :goto_2e

    .line 2534
    .line 2535
    :cond_70
    check-cast v0, Landroid/net/Uri;

    .line 2536
    .line 2537
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2538
    .line 2539
    .line 2540
    invoke-virtual {v0}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 2541
    .line 2542
    .line 2543
    move-result-object v4

    .line 2544
    invoke-static {v3, v4}, Lׅ/cz0;->А(Lׅ/uh1;Ljava/util/List;)Lׅ/ph1;

    .line 2545
    .line 2546
    .line 2547
    move-result-object v3

    .line 2548
    invoke-static {v3}, Lׅ/pl2;->I(Lׅ/ph1;)Lׅ/ae1;

    .line 2549
    .line 2550
    .line 2551
    move-result-object v3

    .line 2552
    instance-of v4, v3, Lׅ/qg1;

    .line 2553
    .line 2554
    if-nez v4, :cond_71

    .line 2555
    .line 2556
    goto/16 :goto_2e

    .line 2557
    .line 2558
    :cond_71
    move-object v4, v3

    .line 2559
    check-cast v4, Lׅ/qg1;

    .line 2560
    .line 2561
    invoke-interface {v4, v5, v0, v2}, Lׅ/qg1;->S(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;I)Z

    .line 2562
    .line 2563
    .line 2564
    move-result v0

    .line 2565
    if-eqz v0, :cond_a4

    .line 2566
    .line 2567
    instance-of v0, v3, Lׅ/jh1;

    .line 2568
    .line 2569
    if-eqz v0, :cond_72

    .line 2570
    .line 2571
    const v2, 0x7f0d0034

    .line 2572
    .line 2573
    .line 2574
    invoke-static {v10, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 2575
    .line 2576
    .line 2577
    move-result-object v0

    .line 2578
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2579
    .line 2580
    const v4, 0x7f0d00d1

    .line 2581
    .line 2582
    .line 2583
    invoke-interface {v0, v4, v14, v14, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2584
    .line 2585
    .line 2586
    :cond_72
    const v2, 0x7f0d015b

    .line 2587
    .line 2588
    .line 2589
    invoke-static {v10, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 2590
    .line 2591
    .line 2592
    move-result-object v0

    .line 2593
    const v5, 0x7f0d0049

    .line 2594
    .line 2595
    .line 2596
    invoke-interface {v0, v5, v14, v14, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2597
    .line 2598
    .line 2599
    return-void

    .line 2600
    :cond_73
    const v7, 0x7f0d0066

    .line 2601
    .line 2602
    .line 2603
    if-ne v4, v7, :cond_77

    .line 2604
    .line 2605
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2606
    .line 2607
    instance-of v2, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 2608
    .line 2609
    if-nez v2, :cond_74

    .line 2610
    .line 2611
    goto/16 :goto_2e

    .line 2612
    .line 2613
    :cond_74
    check-cast v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 2614
    .line 2615
    iget-object v2, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 2616
    .line 2617
    iget-object v0, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 2618
    .line 2619
    const-string v4, "poses"

    .line 2620
    .line 2621
    invoke-virtual {v0, v4}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 2622
    .line 2623
    .line 2624
    move-result-object v0

    .line 2625
    if-eqz v0, :cond_a4

    .line 2626
    .line 2627
    array-length v4, v0

    .line 2628
    const/4 v6, 0x1

    .line 2629
    if-gt v4, v6, :cond_75

    .line 2630
    .line 2631
    goto/16 :goto_2e

    .line 2632
    .line 2633
    :cond_75
    invoke-virtual {v3, v2}, Lׅ/bf1;->у(Landroid/net/Uri;)Lׅ/rg1;

    .line 2634
    .line 2635
    .line 2636
    move-result-object v3

    .line 2637
    instance-of v4, v3, Lׅ/qg1;

    .line 2638
    .line 2639
    if-nez v4, :cond_76

    .line 2640
    .line 2641
    goto/16 :goto_2e

    .line 2642
    .line 2643
    :cond_76
    move-object v4, v3

    .line 2644
    check-cast v4, Lׅ/qg1;

    .line 2645
    .line 2646
    invoke-interface {v4, v5, v2, v0}, Lׅ/qg1;->p(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[I)Z

    .line 2647
    .line 2648
    .line 2649
    invoke-virtual {v2}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 2650
    .line 2651
    .line 2652
    move-result-object v0

    .line 2653
    const/4 v9, 0x0

    .line 2654
    invoke-virtual {v0, v9}, Landroid/net/Uri$Builder;->encodedQuery(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 2655
    .line 2656
    .line 2657
    move-result-object v0

    .line 2658
    invoke-virtual {v0, v9}, Landroid/net/Uri$Builder;->encodedFragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 2659
    .line 2660
    .line 2661
    move-result-object v0

    .line 2662
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 2663
    .line 2664
    .line 2665
    move-result-object v5

    .line 2666
    new-instance v4, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 2667
    .line 2668
    const/4 v8, 0x0

    .line 2669
    const/16 v9, 0x1e

    .line 2670
    .line 2671
    const/4 v6, 0x0

    .line 2672
    const/4 v7, 0x0

    .line 2673
    invoke-direct/range {v4 .. v9}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 2674
    .line 2675
    .line 2676
    const v2, 0x7f0d015b

    .line 2677
    .line 2678
    .line 2679
    invoke-static {v10, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 2680
    .line 2681
    .line 2682
    move-result-object v0

    .line 2683
    const/4 v2, 0x0

    .line 2684
    const v5, 0x7f0d0049

    .line 2685
    .line 2686
    .line 2687
    invoke-interface {v0, v5, v2, v2, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2688
    .line 2689
    .line 2690
    instance-of v0, v3, Lׅ/jh1;

    .line 2691
    .line 2692
    if-eqz v0, :cond_a4

    .line 2693
    .line 2694
    const v3, 0x7f0d0034

    .line 2695
    .line 2696
    .line 2697
    invoke-static {v10, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 2698
    .line 2699
    .line 2700
    move-result-object v0

    .line 2701
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2702
    .line 2703
    const v4, 0x7f0d00d1

    .line 2704
    .line 2705
    .line 2706
    invoke-interface {v0, v4, v2, v2, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2707
    .line 2708
    .line 2709
    return-void

    .line 2710
    :cond_77
    const v7, 0x7f0d0067

    .line 2711
    .line 2712
    .line 2713
    if-ne v4, v7, :cond_7b

    .line 2714
    .line 2715
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2716
    .line 2717
    instance-of v2, v0, Landroid/net/Uri;

    .line 2718
    .line 2719
    if-nez v2, :cond_78

    .line 2720
    .line 2721
    goto/16 :goto_2e

    .line 2722
    .line 2723
    :cond_78
    check-cast v0, Landroid/net/Uri;

    .line 2724
    .line 2725
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2726
    .line 2727
    .line 2728
    invoke-virtual {v0}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 2729
    .line 2730
    .line 2731
    move-result-object v2

    .line 2732
    invoke-static {v3, v2}, Lׅ/cz0;->А(Lׅ/uh1;Ljava/util/List;)Lׅ/ph1;

    .line 2733
    .line 2734
    .line 2735
    move-result-object v2

    .line 2736
    invoke-static {v2}, Lׅ/pl2;->I(Lׅ/ph1;)Lׅ/ae1;

    .line 2737
    .line 2738
    .line 2739
    move-result-object v2

    .line 2740
    instance-of v3, v2, Lׅ/hh1;

    .line 2741
    .line 2742
    if-eqz v3, :cond_79

    .line 2743
    .line 2744
    check-cast v2, Lׅ/hh1;

    .line 2745
    .line 2746
    iget-object v2, v2, Lׅ/hh1;->O:Lׅ/gh1;

    .line 2747
    .line 2748
    :cond_79
    instance-of v2, v2, Lׅ/gh1;

    .line 2749
    .line 2750
    if-nez v2, :cond_7a

    .line 2751
    .line 2752
    goto/16 :goto_2e

    .line 2753
    .line 2754
    :cond_7a
    invoke-virtual {v5}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2755
    .line 2756
    .line 2757
    move-result-object v2

    .line 2758
    new-instance v3, Lׅ/x41;

    .line 2759
    .line 2760
    sget-object v4, Lׅ/p20;->b1:Lׅ/mt1;

    .line 2761
    .line 2762
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 2763
    .line 2764
    invoke-direct {v3, v4}, Lׅ/x41;-><init>(Z)V

    .line 2765
    .line 2766
    .line 2767
    const/4 v6, 0x1

    .line 2768
    invoke-static {v6, v0}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 2769
    .line 2770
    .line 2771
    move-result-wide v4

    .line 2772
    invoke-virtual {v3, v10, v2, v4, v5}, Lׅ/x41;->В(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;J)V

    .line 2773
    .line 2774
    .line 2775
    return-void

    .line 2776
    :cond_7b
    const v7, 0x7f0d0230

    .line 2777
    .line 2778
    .line 2779
    const v11, 0x7f0d004d

    .line 2780
    .line 2781
    .line 2782
    if-ne v4, v7, :cond_7f

    .line 2783
    .line 2784
    iget-object v2, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2785
    .line 2786
    iget v4, v0, Landroid/os/Message;->arg1:I

    .line 2787
    .line 2788
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 2789
    .line 2790
    invoke-static {v10, v9}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 2791
    .line 2792
    .line 2793
    move-result-object v7

    .line 2794
    const v8, 0x7f0d00a2

    .line 2795
    .line 2796
    .line 2797
    invoke-interface {v7, v8}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 2798
    .line 2799
    .line 2800
    move-result-object v7

    .line 2801
    check-cast v7, Lׅ/m22;

    .line 2802
    .line 2803
    if-eqz v7, :cond_7c

    .line 2804
    .line 2805
    iget v12, v7, Lׅ/m22;->Р:I

    .line 2806
    .line 2807
    goto :goto_28

    .line 2808
    :cond_7c
    const/4 v12, 0x0

    .line 2809
    :goto_28
    instance-of v7, v2, Landroid/net/Uri;

    .line 2810
    .line 2811
    if-nez v7, :cond_7d

    .line 2812
    .line 2813
    goto/16 :goto_2e

    .line 2814
    .line 2815
    :cond_7d
    check-cast v2, Landroid/net/Uri;

    .line 2816
    .line 2817
    invoke-virtual {v3, v2}, Lׅ/bf1;->у(Landroid/net/Uri;)Lׅ/rg1;

    .line 2818
    .line 2819
    .line 2820
    move-result-object v3

    .line 2821
    instance-of v7, v3, Lׅ/ie1;

    .line 2822
    .line 2823
    if-nez v7, :cond_7e

    .line 2824
    .line 2825
    goto/16 :goto_2e

    .line 2826
    .line 2827
    :cond_7e
    check-cast v3, Lׅ/ie1;

    .line 2828
    .line 2829
    invoke-virtual {v3, v5, v2, v4, v12}, Lׅ/je1;->r1(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;II)I

    .line 2830
    .line 2831
    .line 2832
    move-result v3

    .line 2833
    const/4 v4, -0x1

    .line 2834
    if-eq v3, v4, :cond_a4

    .line 2835
    .line 2836
    const/high16 v4, 0x20000000

    .line 2837
    .line 2838
    or-int/2addr v0, v4

    .line 2839
    invoke-static {v10, v6}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 2840
    .line 2841
    .line 2842
    move-result-object v4

    .line 2843
    invoke-interface {v4, v11, v3, v0, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2844
    .line 2845
    .line 2846
    return-void

    .line 2847
    :cond_7f
    const v7, 0x7f0d0312

    .line 2848
    .line 2849
    .line 2850
    if-ne v4, v7, :cond_8d

    .line 2851
    .line 2852
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2853
    .line 2854
    iget-object v3, v2, Lׅ/ar;->x:Lׅ/bf1;

    .line 2855
    .line 2856
    instance-of v4, v0, Landroid/net/Uri;

    .line 2857
    .line 2858
    if-nez v4, :cond_80

    .line 2859
    .line 2860
    goto/16 :goto_2c

    .line 2861
    .line 2862
    :cond_80
    check-cast v0, Landroid/net/Uri;

    .line 2863
    .line 2864
    invoke-virtual {v3, v0}, Lׅ/bf1;->у(Landroid/net/Uri;)Lׅ/rg1;

    .line 2865
    .line 2866
    .line 2867
    move-result-object v4

    .line 2868
    if-nez v4, :cond_81

    .line 2869
    .line 2870
    goto/16 :goto_2c

    .line 2871
    .line 2872
    :cond_81
    const-string v5, "name"

    .line 2873
    .line 2874
    invoke-virtual {v0, v5}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 2875
    .line 2876
    .line 2877
    move-result-object v5

    .line 2878
    invoke-static {v5}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2879
    .line 2880
    .line 2881
    move-result v7

    .line 2882
    if-eqz v7, :cond_82

    .line 2883
    .line 2884
    goto/16 :goto_2c

    .line 2885
    .line 2886
    :cond_82
    invoke-interface {v4}, Lׅ/rg1;->e()Ljava/lang/String;

    .line 2887
    .line 2888
    .line 2889
    move-result-object v7

    .line 2890
    invoke-interface {v4}, Lׅ/rg1;->U()Ljava/lang/String;

    .line 2891
    .line 2892
    .line 2893
    move-result-object v8

    .line 2894
    instance-of v9, v4, Lׅ/se1;

    .line 2895
    .line 2896
    if-eqz v9, :cond_84

    .line 2897
    .line 2898
    invoke-static {v5}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 2899
    .line 2900
    .line 2901
    move-result v7

    .line 2902
    if-eqz v7, :cond_83

    .line 2903
    .line 2904
    invoke-virtual {v3}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 2905
    .line 2906
    .line 2907
    move-result-object v3

    .line 2908
    const-string v7, "folder_files.file_path"

    .line 2909
    .line 2910
    const-string v8, "folder_id"

    .line 2911
    .line 2912
    goto :goto_29

    .line 2913
    :cond_83
    invoke-static {v5}, Lׅ/vp0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 2914
    .line 2915
    .line 2916
    move-result-object v5

    .line 2917
    const-string v7, "path"

    .line 2918
    .line 2919
    :cond_84
    move-object v3, v4

    .line 2920
    :goto_29
    new-instance v9, Ljava/lang/StringBuilder;

    .line 2921
    .line 2922
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 2923
    .line 2924
    .line 2925
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2926
    .line 2927
    .line 2928
    const-string v7, "=? COLLATE NOCASE"

    .line 2929
    .line 2930
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2931
    .line 2932
    .line 2933
    new-instance v7, Ljava/util/ArrayList;

    .line 2934
    .line 2935
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 2936
    .line 2937
    .line 2938
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2939
    .line 2940
    .line 2941
    instance-of v5, v4, Lׅ/hd1;

    .line 2942
    .line 2943
    if-eqz v5, :cond_89

    .line 2944
    .line 2945
    const-string v5, "album_artist"

    .line 2946
    .line 2947
    invoke-virtual {v0, v5}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 2948
    .line 2949
    .line 2950
    move-result-object v5

    .line 2951
    const-string v10, "artist"

    .line 2952
    .line 2953
    invoke-virtual {v0, v10}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 2954
    .line 2955
    .line 2956
    move-result-object v10

    .line 2957
    invoke-static {v5}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2958
    .line 2959
    .line 2960
    move-result v12

    .line 2961
    if-eqz v12, :cond_85

    .line 2962
    .line 2963
    invoke-static {v10}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2964
    .line 2965
    .line 2966
    move-result v12

    .line 2967
    if-nez v12, :cond_89

    .line 2968
    .line 2969
    :cond_85
    const-string v12, " AND ("

    .line 2970
    .line 2971
    invoke-virtual {v9, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2972
    .line 2973
    .line 2974
    invoke-static {v5}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2975
    .line 2976
    .line 2977
    move-result v12

    .line 2978
    const-string v13, "artists.artist=? COLLATE NOCASE"

    .line 2979
    .line 2980
    if-nez v12, :cond_86

    .line 2981
    .line 2982
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2983
    .line 2984
    .line 2985
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2986
    .line 2987
    .line 2988
    const/16 v25, 0x1

    .line 2989
    .line 2990
    goto :goto_2a

    .line 2991
    :cond_86
    const/16 v25, 0x0

    .line 2992
    .line 2993
    :goto_2a
    invoke-static {v10}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2994
    .line 2995
    .line 2996
    move-result v5

    .line 2997
    if-nez v5, :cond_88

    .line 2998
    .line 2999
    if-eqz v25, :cond_87

    .line 3000
    .line 3001
    const-string v5, " OR "

    .line 3002
    .line 3003
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3004
    .line 3005
    .line 3006
    :cond_87
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3007
    .line 3008
    .line 3009
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 3010
    .line 3011
    .line 3012
    :cond_88
    const-string v5, ")"

    .line 3013
    .line 3014
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3015
    .line 3016
    .line 3017
    :cond_89
    iget-object v5, v2, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 3018
    .line 3019
    invoke-interface {v3}, Lׅ/ae1;->z0()Landroid/net/Uri;

    .line 3020
    .line 3021
    .line 3022
    move-result-object v26

    .line 3023
    filled-new-array {v8}, [Ljava/lang/String;

    .line 3024
    .line 3025
    .line 3026
    move-result-object v27

    .line 3027
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 3028
    .line 3029
    .line 3030
    move-result-object v28

    .line 3031
    const/4 v3, 0x0

    .line 3032
    new-array v8, v3, [Ljava/lang/String;

    .line 3033
    .line 3034
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 3035
    .line 3036
    .line 3037
    move-result-object v7

    .line 3038
    move-object/from16 v29, v7

    .line 3039
    .line 3040
    check-cast v29, [Ljava/lang/String;

    .line 3041
    .line 3042
    const-string v30, "1 LIMIT 1"

    .line 3043
    .line 3044
    const/16 v31, 0x0

    .line 3045
    .line 3046
    move-object/from16 v25, v5

    .line 3047
    .line 3048
    invoke-virtual/range {v25 .. v31}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 3049
    .line 3050
    .line 3051
    move-result-object v5

    .line 3052
    if-eqz v5, :cond_8c

    .line 3053
    .line 3054
    invoke-interface {v5}, Landroid/database/Cursor;->moveToFirst()Z

    .line 3055
    .line 3056
    .line 3057
    move-result v7

    .line 3058
    if-eqz v7, :cond_8b

    .line 3059
    .line 3060
    invoke-interface {v5, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 3061
    .line 3062
    .line 3063
    move-result-wide v19

    .line 3064
    instance-of v3, v4, Lׅ/qf1;

    .line 3065
    .line 3066
    if-eqz v3, :cond_8a

    .line 3067
    .line 3068
    move-object/from16 v18, v4

    .line 3069
    .line 3070
    check-cast v18, Lׅ/qf1;

    .line 3071
    .line 3072
    invoke-interface {v4, v0}, Lׅ/rg1;->х(Landroid/net/Uri;)J

    .line 3073
    .line 3074
    .line 3075
    move-result-wide v21

    .line 3076
    const/16 v23, -0x1

    .line 3077
    .line 3078
    invoke-interface/range {v18 .. v23}, Lׅ/qf1;->N(JJI)Landroid/net/Uri$Builder;

    .line 3079
    .line 3080
    .line 3081
    move-result-object v0

    .line 3082
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 3083
    .line 3084
    .line 3085
    move-result-object v0

    .line 3086
    goto :goto_2b

    .line 3087
    :cond_8a
    move-wide/from16 v7, v19

    .line 3088
    .line 3089
    const/4 v0, -0x1

    .line 3090
    invoke-interface {v4, v0, v7, v8}, Lׅ/ae1;->m0(IJ)Landroid/net/Uri$Builder;

    .line 3091
    .line 3092
    .line 3093
    move-result-object v0

    .line 3094
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 3095
    .line 3096
    .line 3097
    move-result-object v0

    .line 3098
    :goto_2b
    iget-object v2, v2, Lׅ/ar;->K:Landroid/content/Context;

    .line 3099
    .line 3100
    invoke-static {v2, v6}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 3101
    .line 3102
    .line 3103
    move-result-object v2

    .line 3104
    const/4 v3, 0x0

    .line 3105
    invoke-interface {v2, v11, v3, v3, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 3106
    .line 3107
    .line 3108
    :cond_8b
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 3109
    .line 3110
    .line 3111
    :cond_8c
    :goto_2c
    return-void

    .line 3112
    :cond_8d
    const v7, 0x7f0d0360

    .line 3113
    .line 3114
    .line 3115
    if-ne v4, v7, :cond_93

    .line 3116
    .line 3117
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3118
    .line 3119
    instance-of v2, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 3120
    .line 3121
    if-nez v2, :cond_8e

    .line 3122
    .line 3123
    goto/16 :goto_2e

    .line 3124
    .line 3125
    :cond_8e
    check-cast v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 3126
    .line 3127
    iget-object v2, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->X:Landroid/content/ContentValues;

    .line 3128
    .line 3129
    if-nez v2, :cond_8f

    .line 3130
    .line 3131
    goto/16 :goto_2e

    .line 3132
    .line 3133
    :cond_8f
    iget-object v2, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 3134
    .line 3135
    array-length v2, v2

    .line 3136
    const/4 v6, 0x1

    .line 3137
    if-eq v2, v6, :cond_90

    .line 3138
    .line 3139
    goto/16 :goto_2e

    .line 3140
    .line 3141
    :cond_90
    iget-object v2, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 3142
    .line 3143
    invoke-virtual {v3, v2}, Lׅ/bf1;->у(Landroid/net/Uri;)Lׅ/rg1;

    .line 3144
    .line 3145
    .line 3146
    move-result-object v2

    .line 3147
    instance-of v3, v2, Lׅ/yf1;

    .line 3148
    .line 3149
    if-nez v3, :cond_91

    .line 3150
    .line 3151
    if-eqz v2, :cond_91

    .line 3152
    .line 3153
    invoke-interface {v2}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 3154
    .line 3155
    .line 3156
    move-result-object v2

    .line 3157
    :cond_91
    instance-of v3, v2, Lׅ/yf1;

    .line 3158
    .line 3159
    if-nez v3, :cond_92

    .line 3160
    .line 3161
    goto/16 :goto_2e

    .line 3162
    .line 3163
    :cond_92
    invoke-virtual {v5}, Lcom/maxmpz/audioplayer/rest/RestProvider;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 3164
    .line 3165
    .line 3166
    move-result-object v3

    .line 3167
    check-cast v2, Lׅ/yf1;

    .line 3168
    .line 3169
    invoke-interface {v2, v3, v0}, Lׅ/yf1;->b0(Landroid/database/sqlite/SQLiteDatabase;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;)Z

    .line 3170
    .line 3171
    .line 3172
    move-result v0

    .line 3173
    if-eqz v0, :cond_a4

    .line 3174
    .line 3175
    const v2, 0x7f0d015b

    .line 3176
    .line 3177
    .line 3178
    invoke-static {v10, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 3179
    .line 3180
    .line 3181
    move-result-object v0

    .line 3182
    const-string v2, "RestLibraryListMemorizable"

    .line 3183
    .line 3184
    const/4 v3, 0x0

    .line 3185
    const v5, 0x7f0d0049

    .line 3186
    .line 3187
    .line 3188
    invoke-interface {v0, v5, v3, v3, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 3189
    .line 3190
    .line 3191
    return-void

    .line 3192
    :cond_93
    const v3, 0x7f0d03ca

    .line 3193
    .line 3194
    .line 3195
    if-ne v4, v3, :cond_94

    .line 3196
    .line 3197
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 3198
    .line 3199
    invoke-virtual {v2, v0}, Lׅ/ar;->Х(I)V

    .line 3200
    .line 3201
    .line 3202
    return-void

    .line 3203
    :cond_94
    const v3, 0x7f0d03cb

    .line 3204
    .line 3205
    .line 3206
    if-ne v4, v3, :cond_95

    .line 3207
    .line 3208
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3209
    .line 3210
    invoke-virtual {v2, v0}, Lׅ/ar;->А(Ljava/lang/Object;)V

    .line 3211
    .line 3212
    .line 3213
    return-void

    .line 3214
    :cond_95
    const v3, 0x7f0d03cc

    .line 3215
    .line 3216
    .line 3217
    if-ne v4, v3, :cond_96

    .line 3218
    .line 3219
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3220
    .line 3221
    invoke-virtual {v2, v0}, Lׅ/ar;->р(Ljava/lang/Object;)V

    .line 3222
    .line 3223
    .line 3224
    return-void

    .line 3225
    :cond_96
    const/4 v7, 0x1

    .line 3226
    if-ne v4, v7, :cond_97

    .line 3227
    .line 3228
    iget-object v2, v2, Lׅ/ar;->P:Lׅ/e;

    .line 3229
    .line 3230
    if-eqz v2, :cond_a4

    .line 3231
    .line 3232
    invoke-virtual {v2, v0}, Lׅ/e;->В(Landroid/os/Message;)V

    .line 3233
    .line 3234
    .line 3235
    return-void

    .line 3236
    :cond_97
    const v3, 0x7f0d03d3

    .line 3237
    .line 3238
    .line 3239
    if-ne v4, v3, :cond_98

    .line 3240
    .line 3241
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3242
    .line 3243
    instance-of v4, v3, Landroid/content/Intent;

    .line 3244
    .line 3245
    if-eqz v4, :cond_a4

    .line 3246
    .line 3247
    check-cast v3, Landroid/content/Intent;

    .line 3248
    .line 3249
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 3250
    .line 3251
    invoke-virtual {v2, v3, v0}, Lׅ/ar;->у(Landroid/content/Intent;I)V

    .line 3252
    .line 3253
    .line 3254
    return-void

    .line 3255
    :cond_98
    const v3, 0x7f0d03f0

    .line 3256
    .line 3257
    .line 3258
    if-ne v4, v3, :cond_99

    .line 3259
    .line 3260
    invoke-virtual {v2}, Lׅ/ar;->K()V

    .line 3261
    .line 3262
    .line 3263
    return-void

    .line 3264
    :cond_99
    const v3, 0x7f0d0447

    .line 3265
    .line 3266
    .line 3267
    if-ne v4, v3, :cond_9a

    .line 3268
    .line 3269
    invoke-virtual {v2}, Lׅ/ar;->К()V

    .line 3270
    .line 3271
    .line 3272
    return-void

    .line 3273
    :cond_9a
    const v3, 0x7f0d03f2

    .line 3274
    .line 3275
    .line 3276
    if-ne v4, v3, :cond_9b

    .line 3277
    .line 3278
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3279
    .line 3280
    instance-of v4, v3, [Ljava/lang/Object;

    .line 3281
    .line 3282
    if-eqz v4, :cond_a4

    .line 3283
    .line 3284
    iget v4, v0, Landroid/os/Message;->arg1:I

    .line 3285
    .line 3286
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 3287
    .line 3288
    check-cast v3, [Ljava/lang/Object;

    .line 3289
    .line 3290
    invoke-virtual {v2, v4, v0, v3}, Lׅ/ar;->Н(II[Ljava/lang/Object;)V

    .line 3291
    .line 3292
    .line 3293
    return-void

    .line 3294
    :cond_9b
    const v3, 0x7f0d0468

    .line 3295
    .line 3296
    .line 3297
    if-ne v4, v3, :cond_9c

    .line 3298
    .line 3299
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3300
    .line 3301
    instance-of v4, v3, Lׅ/r71;

    .line 3302
    .line 3303
    if-eqz v4, :cond_a4

    .line 3304
    .line 3305
    iget v4, v0, Landroid/os/Message;->arg1:I

    .line 3306
    .line 3307
    int-to-long v4, v4

    .line 3308
    const/16 v18, 0x20

    .line 3309
    .line 3310
    shl-long v4, v4, v18

    .line 3311
    .line 3312
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 3313
    .line 3314
    int-to-long v6, v0

    .line 3315
    const-wide v8, 0xffffffffL

    .line 3316
    .line 3317
    .line 3318
    .line 3319
    .line 3320
    and-long/2addr v6, v8

    .line 3321
    or-long/2addr v4, v6

    .line 3322
    check-cast v3, Lׅ/r71;

    .line 3323
    .line 3324
    invoke-virtual {v2, v4, v5, v3}, Lׅ/ar;->P(JLׅ/r71;)V

    .line 3325
    .line 3326
    .line 3327
    return-void

    .line 3328
    :cond_9c
    const v3, 0x7f0d0469

    .line 3329
    .line 3330
    .line 3331
    if-ne v4, v3, :cond_9d

    .line 3332
    .line 3333
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3334
    .line 3335
    instance-of v2, v0, Lׅ/a52;

    .line 3336
    .line 3337
    if-eqz v2, :cond_a4

    .line 3338
    .line 3339
    check-cast v0, Lׅ/a52;

    .line 3340
    .line 3341
    iget-object v2, v0, Lׅ/a52;->В:Lׅ/ae1;

    .line 3342
    .line 3343
    instance-of v3, v2, Lׅ/pg1;

    .line 3344
    .line 3345
    if-eqz v3, :cond_a4

    .line 3346
    .line 3347
    invoke-virtual {v5}, Lcom/maxmpz/audioplayer/rest/RestProvider;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 3348
    .line 3349
    .line 3350
    move-result-object v3

    .line 3351
    check-cast v2, Lׅ/pg1;

    .line 3352
    .line 3353
    iget-object v4, v0, Lׅ/a52;->B:Ljava/lang/String;

    .line 3354
    .line 3355
    iget-object v0, v0, Lׅ/a52;->А:Ljava/lang/String;

    .line 3356
    .line 3357
    invoke-interface {v2, v3, v4, v0}, Lׅ/pg1;->w(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 3358
    .line 3359
    .line 3360
    return-void

    .line 3361
    :cond_9d
    const v3, 0x7f0d046a

    .line 3362
    .line 3363
    .line 3364
    if-ne v4, v3, :cond_a0

    .line 3365
    .line 3366
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3367
    .line 3368
    instance-of v3, v0, Lׅ/gl;

    .line 3369
    .line 3370
    if-eqz v3, :cond_a4

    .line 3371
    .line 3372
    check-cast v0, Lׅ/gl;

    .line 3373
    .line 3374
    iget-object v3, v0, Lׅ/gl;->В:Lׅ/ae1;

    .line 3375
    .line 3376
    iget-boolean v4, v0, Lׅ/gl;->А:Z

    .line 3377
    .line 3378
    iget-object v0, v0, Lׅ/gl;->B:Ljava/lang/String;

    .line 3379
    .line 3380
    instance-of v5, v3, Lׅ/pg1;

    .line 3381
    .line 3382
    if-eqz v5, :cond_9e

    .line 3383
    .line 3384
    iget-object v5, v2, Lׅ/ar;->X:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 3385
    .line 3386
    invoke-virtual {v5}, Lcom/maxmpz/audioplayer/rest/RestProvider;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 3387
    .line 3388
    .line 3389
    move-result-object v5

    .line 3390
    move-object v6, v3

    .line 3391
    check-cast v6, Lׅ/pg1;

    .line 3392
    .line 3393
    invoke-interface {v6, v5, v0, v4}, Lׅ/pg1;->y(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Z)Z

    .line 3394
    .line 3395
    .line 3396
    move-result v0

    .line 3397
    if-eqz v0, :cond_9f

    .line 3398
    .line 3399
    iget-object v0, v2, Lׅ/ar;->K:Landroid/content/Context;

    .line 3400
    .line 3401
    const v2, 0x7f0d015b

    .line 3402
    .line 3403
    .line 3404
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 3405
    .line 3406
    .line 3407
    move-result-object v0

    .line 3408
    const/4 v2, 0x0

    .line 3409
    const v5, 0x7f0d0049

    .line 3410
    .line 3411
    .line 3412
    invoke-interface {v0, v5, v2, v2, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 3413
    .line 3414
    .line 3415
    goto :goto_2d

    .line 3416
    :cond_9e
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3417
    .line 3418
    .line 3419
    :cond_9f
    :goto_2d
    return-void

    .line 3420
    :cond_a0
    const v3, 0x7f0d0439

    .line 3421
    .line 3422
    .line 3423
    if-ne v4, v3, :cond_a1

    .line 3424
    .line 3425
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3426
    .line 3427
    if-eqz v0, :cond_a4

    .line 3428
    .line 3429
    invoke-static {v5, v0}, Lׅ/yn1;->o(Lcom/maxmpz/audioplayer/rest/RestProvider;Ljava/lang/Object;)V

    .line 3430
    .line 3431
    .line 3432
    return-void

    .line 3433
    :cond_a1
    const v3, 0x7f0d0515

    .line 3434
    .line 3435
    .line 3436
    if-ne v4, v3, :cond_a2

    .line 3437
    .line 3438
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 3439
    .line 3440
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3441
    .line 3442
    check-cast v0, Ljava/lang/String;

    .line 3443
    .line 3444
    sget-object v3, Lׅ/tn;->В:Lׅ/tn;

    .line 3445
    .line 3446
    invoke-virtual {v3, v10, v5, v2, v0}, Lׅ/tn;->В(Landroid/content/Context;Lcom/maxmpz/audioplayer/rest/RestProvider;ILjava/lang/String;)V

    .line 3447
    .line 3448
    .line 3449
    return-void

    .line 3450
    :cond_a2
    const v3, 0x7f0d0509

    .line 3451
    .line 3452
    .line 3453
    if-ne v4, v3, :cond_a3

    .line 3454
    .line 3455
    iget v3, v0, Landroid/os/Message;->arg1:I

    .line 3456
    .line 3457
    iget v4, v0, Landroid/os/Message;->arg2:I

    .line 3458
    .line 3459
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3460
    .line 3461
    invoke-virtual {v2, v3, v4, v0}, Lׅ/ar;->H(IILjava/lang/Object;)V

    .line 3462
    .line 3463
    .line 3464
    return-void

    .line 3465
    :cond_a3
    const v3, 0x7f0d054b

    .line 3466
    .line 3467
    .line 3468
    if-ne v4, v3, :cond_a5

    .line 3469
    .line 3470
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3471
    .line 3472
    instance-of v3, v0, Lׅ/de1;

    .line 3473
    .line 3474
    if-eqz v3, :cond_a4

    .line 3475
    .line 3476
    check-cast v0, Lׅ/de1;

    .line 3477
    .line 3478
    invoke-static {v2, v0}, Lׅ/ar;->В(Lׅ/ar;Lׅ/de1;)V

    .line 3479
    .line 3480
    .line 3481
    :cond_a4
    :goto_2e
    return-void

    .line 3482
    :cond_a5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3483
    .line 3484
    const-string v2, "Not implemented yet msg=0x"

    .line 3485
    .line 3486
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 3487
    .line 3488
    .line 3489
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 3490
    .line 3491
    .line 3492
    move-result-object v2

    .line 3493
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3494
    .line 3495
    .line 3496
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 3497
    .line 3498
    .line 3499
    move-result-object v0

    .line 3500
    new-instance v2, Ljava/lang/Exception;

    .line 3501
    .line 3502
    invoke-direct {v2}, Ljava/lang/Exception;-><init>()V

    .line 3503
    .line 3504
    .line 3505
    invoke-static {v13, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 3506
    .line 3507
    .line 3508
    invoke-static {v10, v6}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 3509
    .line 3510
    .line 3511
    move-result-object v0

    .line 3512
    const-string v2, "Not implemented yet"

    .line 3513
    .line 3514
    invoke-interface {v0, v8, v14, v14, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 3515
    .line 3516
    .line 3517
    return-void

    .line 3518
    :cond_a6
    :goto_2f
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3519
    .line 3520
    invoke-virtual {v2, v0}, Lׅ/ar;->х(Ljava/lang/Object;)V

    .line 3521
    .line 3522
    .line 3523
    return-void
.end method

.method private final А(Landroid/os/Message;)V
    .locals 4

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/v8;->B:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/es0;

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/es0;->В:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter v0

    .line 13
    :try_start_0
    iget-object v1, p0, Lׅ/v8;->B:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Lׅ/es0;

    .line 16
    .line 17
    iget-object v1, v1, Lׅ/es0;->A:Ljava/lang/ref/WeakReference;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lׅ/fs0;

    .line 24
    .line 25
    iget-object v2, p0, Lׅ/v8;->B:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v2, Lׅ/es0;

    .line 28
    .line 29
    iget-object v3, v2, Lׅ/es0;->х:Lׅ/v8;

    .line 30
    .line 31
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {v1}, Lׅ/fs0;->B()Lׅ/es0;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-ne v2, v0, :cond_1

    .line 39
    .line 40
    if-nez v3, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p1, Lׅ/ms0;

    .line 46
    .line 47
    invoke-virtual {v1, p1}, Lׅ/fs0;->X(Lׅ/ms0;)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lׅ/v8;->B:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p1, Lׅ/es0;

    .line 53
    .line 54
    invoke-virtual {p1, v1, v3}, Lׅ/es0;->В(Lׅ/fs0;Landroid/os/Handler;)V

    .line 55
    .line 56
    .line 57
    const/4 p1, 0x0

    .line 58
    invoke-virtual {v1, p1}, Lׅ/fs0;->X(Lׅ/ms0;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :catchall_0
    move-exception p1

    .line 63
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    throw p1

    .line 65
    :cond_1
    :goto_0
    return-void
.end method

.method private final В(Landroid/os/Message;)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget v2, v0, Landroid/os/Message;->what:I

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    packed-switch v2, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    goto/16 :goto_9

    .line 13
    .line 14
    :pswitch_0
    iget-object v0, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lׅ/s;

    .line 17
    .line 18
    invoke-virtual {v0}, Lׅ/s;->d()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    iget-object v0, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v5, v0

    .line 25
    check-cast v5, Lׅ/s;

    .line 26
    .line 27
    iget-object v0, v5, Lׅ/s;->B:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Landroid/content/Context;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const-string v2, "__RestProvider"

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-string v2, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.RestProvider"

    .line 42
    .line 43
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    check-cast v0, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :try_start_0
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    .line 58
    :try_start_1
    iget-object v0, v5, Lׅ/s;->B:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Landroid/content/Context;

    .line 61
    .line 62
    invoke-static {v0, v2, v4}, Lׅ/s21;->L(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Z)V

    .line 63
    .line 64
    .line 65
    iget-object v0, v5, Lׅ/s;->B:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, Landroid/content/Context;

    .line 68
    .line 69
    invoke-static {v0, v2, v3}, Lׅ/s21;->y(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Z)V

    .line 70
    .line 71
    .line 72
    invoke-static {v0, v2, v4}, Lׅ/s21;->y(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Z)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 76
    .line 77
    .line 78
    :try_start_2
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    goto :goto_0

    .line 84
    :catchall_1
    move-exception v0

    .line 85
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 86
    .line 87
    .line 88
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 89
    :goto_0
    const-string v3, "DSPIPresetState"

    .line 90
    .line 91
    const-string v6, ""

    .line 92
    .line 93
    invoke-static {v3, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 94
    .line 95
    .line 96
    :goto_1
    new-instance v0, Lׅ/ha;

    .line 97
    .line 98
    iget-object v3, v5, Lׅ/s;->B:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v3, Landroid/content/Context;

    .line 101
    .line 102
    invoke-direct {v0, v3, v2}, Lׅ/ha;-><init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, v4}, Lׅ/ha;->A(Z)V

    .line 106
    .line 107
    .line 108
    iget-object v2, v5, Lׅ/s;->X:Ljava/lang/Object;

    .line 109
    .line 110
    monitor-enter v2

    .line 111
    :try_start_3
    iget-object v0, v5, Lׅ/s;->y:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Lׅ/mq;

    .line 114
    .line 115
    iget-wide v8, v0, Lׅ/mq;->В:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 116
    .line 117
    monitor-exit v2

    .line 118
    const/4 v7, 0x0

    .line 119
    const/4 v15, 0x0

    .line 120
    const/4 v6, 0x1

    .line 121
    const/16 v10, 0xff

    .line 122
    .line 123
    const/4 v11, 0x0

    .line 124
    const-wide/16 v12, 0x0

    .line 125
    .line 126
    const/4 v14, 0x0

    .line 127
    invoke-virtual/range {v5 .. v15}, Lׅ/s;->o(ZZJILjava/lang/String;JZZ)V

    .line 128
    .line 129
    .line 130
    return-void

    .line 131
    :catchall_2
    move-exception v0

    .line 132
    monitor-exit v2

    .line 133
    throw v0

    .line 134
    :pswitch_2
    iget-object v0, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v0, Lׅ/s;

    .line 137
    .line 138
    invoke-static {v0}, Lׅ/s;->А(Lׅ/s;)V

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :pswitch_3
    iget-object v2, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 143
    .line 144
    instance-of v5, v2, Lׅ/yz;

    .line 145
    .line 146
    if-eqz v5, :cond_10

    .line 147
    .line 148
    iget-object v5, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 149
    .line 150
    move-object v6, v5

    .line 151
    check-cast v6, Lׅ/s;

    .line 152
    .line 153
    check-cast v2, Lׅ/yz;

    .line 154
    .line 155
    sget-object v5, Lׅ/xz;->A:Lׅ/za0;

    .line 156
    .line 157
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 158
    .line 159
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    .line 161
    .line 162
    sget-object v5, Lׅ/xz;->x:Lׅ/xz;

    .line 163
    .line 164
    const/4 v7, -0x1

    .line 165
    if-ne v0, v4, :cond_0

    .line 166
    .line 167
    move-object v0, v5

    .line 168
    goto :goto_3

    .line 169
    :cond_0
    sget-object v8, Lׅ/xz;->y:Lׅ/xz;

    .line 170
    .line 171
    if-ne v0, v7, :cond_1

    .line 172
    .line 173
    :goto_2
    move-object v0, v8

    .line 174
    goto :goto_3

    .line 175
    :cond_1
    sget-object v8, Lׅ/xz;->X:Lׅ/xz;

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :goto_3
    iget-object v8, v6, Lׅ/s;->К:Ljava/lang/Object;

    .line 179
    .line 180
    check-cast v8, Lׅ/oq;

    .line 181
    .line 182
    iget v9, v8, Lׅ/oq;->К:I

    .line 183
    .line 184
    iget-object v10, v8, Lׅ/oq;->K:Ljava/lang/String;

    .line 185
    .line 186
    iget v11, v2, Lׅ/yz;->B:I

    .line 187
    .line 188
    invoke-static {v11}, Lׅ/cz0;->y(I)Z

    .line 189
    .line 190
    .line 191
    move-result v11

    .line 192
    if-eqz v11, :cond_2

    .line 193
    .line 194
    iget v9, v2, Lׅ/yz;->B:I

    .line 195
    .line 196
    iget-object v10, v2, Lׅ/yz;->А:Ljava/lang/String;

    .line 197
    .line 198
    :cond_2
    iget v11, v8, Lׅ/oq;->К:I

    .line 199
    .line 200
    if-ne v9, v11, :cond_3

    .line 201
    .line 202
    iget-object v8, v8, Lׅ/oq;->K:Ljava/lang/String;

    .line 203
    .line 204
    invoke-static {v10, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v8

    .line 208
    if-eqz v8, :cond_3

    .line 209
    .line 210
    move v8, v9

    .line 211
    move-object v11, v10

    .line 212
    iget-wide v9, v2, Lׅ/rv0;->В:J

    .line 213
    .line 214
    move v12, v8

    .line 215
    const/4 v8, 0x0

    .line 216
    const/16 v16, 0x0

    .line 217
    .line 218
    const/4 v13, -0x1

    .line 219
    const/4 v7, 0x1

    .line 220
    move-object v14, v11

    .line 221
    const/16 v11, 0xff

    .line 222
    .line 223
    move v15, v12

    .line 224
    const/4 v12, 0x0

    .line 225
    move-object/from16 v17, v14

    .line 226
    .line 227
    const/16 v18, -0x1

    .line 228
    .line 229
    const-wide/16 v13, 0x0

    .line 230
    .line 231
    move/from16 v19, v15

    .line 232
    .line 233
    const/4 v15, 0x1

    .line 234
    move-object/from16 v4, v17

    .line 235
    .line 236
    move/from16 v3, v19

    .line 237
    .line 238
    const/4 v1, -0x1

    .line 239
    const/16 v17, 0x1

    .line 240
    .line 241
    invoke-virtual/range {v6 .. v16}, Lׅ/s;->o(ZZJILjava/lang/String;JZZ)V

    .line 242
    .line 243
    .line 244
    goto :goto_4

    .line 245
    :cond_3
    move v3, v9

    .line 246
    move-object v4, v10

    .line 247
    const/4 v1, -0x1

    .line 248
    const/16 v17, 0x1

    .line 249
    .line 250
    :goto_4
    sget-object v7, Lׅ/xz;->X:Lׅ/xz;

    .line 251
    .line 252
    if-eq v0, v7, :cond_10

    .line 253
    .line 254
    iget-wide v7, v2, Lׅ/rv0;->В:J

    .line 255
    .line 256
    const-wide/16 v9, 0x0

    .line 257
    .line 258
    cmp-long v2, v7, v9

    .line 259
    .line 260
    if-eqz v2, :cond_10

    .line 261
    .line 262
    if-ne v0, v5, :cond_4

    .line 263
    .line 264
    const/4 v0, 0x1

    .line 265
    goto :goto_5

    .line 266
    :cond_4
    const/4 v0, 0x0

    .line 267
    :goto_5
    if-nez v2, :cond_5

    .line 268
    .line 269
    goto/16 :goto_9

    .line 270
    .line 271
    :cond_5
    const/16 v2, 0xff

    .line 272
    .line 273
    if-ne v3, v2, :cond_6

    .line 274
    .line 275
    goto/16 :goto_9

    .line 276
    .line 277
    :cond_6
    new-instance v12, Landroid/content/ContentValues;

    .line 278
    .line 279
    invoke-direct {v12}, Landroid/content/ContentValues;-><init>()V

    .line 280
    .line 281
    .line 282
    if-eqz v4, :cond_8

    .line 283
    .line 284
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 285
    .line 286
    .line 287
    move-result v2

    .line 288
    if-nez v2, :cond_7

    .line 289
    .line 290
    goto :goto_6

    .line 291
    :cond_7
    const-string v2, "__bind_to_device_0"

    .line 292
    .line 293
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    invoke-virtual {v12, v2, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 298
    .line 299
    .line 300
    const-string v0, "__device_0"

    .line 301
    .line 302
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    invoke-virtual {v12, v0, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 307
    .line 308
    .line 309
    const-string v0, "__device_name_0"

    .line 310
    .line 311
    invoke-virtual {v12, v0, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    const-string v0, "__device_address_0"

    .line 315
    .line 316
    invoke-virtual {v12, v0, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    const-string v0, "__num_bind_devices"

    .line 320
    .line 321
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    invoke-virtual {v12, v0, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 326
    .line 327
    .line 328
    goto :goto_8

    .line 329
    :cond_8
    :goto_6
    if-eqz v3, :cond_e

    .line 330
    .line 331
    const/4 v2, 0x1

    .line 332
    if-eq v3, v2, :cond_d

    .line 333
    .line 334
    const/4 v2, 0x2

    .line 335
    if-eq v3, v2, :cond_c

    .line 336
    .line 337
    const/4 v2, 0x3

    .line 338
    if-eq v3, v2, :cond_b

    .line 339
    .line 340
    const/4 v2, 0x4

    .line 341
    if-eq v3, v2, :cond_a

    .line 342
    .line 343
    const/4 v2, 0x5

    .line 344
    if-eq v3, v2, :cond_9

    .line 345
    .line 346
    const/4 v2, 0x0

    .line 347
    goto :goto_7

    .line 348
    :cond_9
    const-string v2, "bind_to_cc"

    .line 349
    .line 350
    goto :goto_7

    .line 351
    :cond_a
    const-string v2, "bind_to_other"

    .line 352
    .line 353
    goto :goto_7

    .line 354
    :cond_b
    const-string v2, "bind_to_usb"

    .line 355
    .line 356
    goto :goto_7

    .line 357
    :cond_c
    const-string v2, "bind_to_bt"

    .line 358
    .line 359
    goto :goto_7

    .line 360
    :cond_d
    const-string v2, "bind_to_speaker"

    .line 361
    .line 362
    goto :goto_7

    .line 363
    :cond_e
    const-string v2, "bind_to_wired"

    .line 364
    .line 365
    :goto_7
    if-eqz v2, :cond_10

    .line 366
    .line 367
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 368
    .line 369
    .line 370
    move-result v3

    .line 371
    if-nez v3, :cond_f

    .line 372
    .line 373
    goto :goto_9

    .line 374
    :cond_f
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    invoke-virtual {v12, v2, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 379
    .line 380
    .line 381
    :goto_8
    new-instance v9, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 382
    .line 383
    iget-object v0, v6, Lׅ/s;->А:Ljava/lang/Object;

    .line 384
    .line 385
    check-cast v0, Lׅ/bf1;

    .line 386
    .line 387
    invoke-virtual {v0}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    invoke-virtual {v0, v1, v7, v8}, Lׅ/ge;->m0(IJ)Landroid/net/Uri$Builder;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 396
    .line 397
    .line 398
    move-result-object v10

    .line 399
    const/4 v13, 0x0

    .line 400
    const/16 v14, 0x10

    .line 401
    .line 402
    const/4 v11, 0x0

    .line 403
    invoke-direct/range {v9 .. v14}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 404
    .line 405
    .line 406
    iget-object v0, v6, Lׅ/s;->Н:Ljava/lang/Object;

    .line 407
    .line 408
    check-cast v0, Lcom/maxmpz/widget/MsgBus;

    .line 409
    .line 410
    const v1, 0x7f0d006d

    .line 411
    .line 412
    .line 413
    const/4 v2, 0x0

    .line 414
    invoke-interface {v0, v1, v2, v2, v9}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 415
    .line 416
    .line 417
    :cond_10
    :goto_9
    return-void

    .line 418
    :pswitch_4
    iget-object v0, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 419
    .line 420
    check-cast v0, Lׅ/s;

    .line 421
    .line 422
    invoke-static {v0}, Lׅ/s;->B(Lׅ/s;)V

    .line 423
    .line 424
    .line 425
    return-void

    .line 426
    :pswitch_5
    iget-object v0, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 427
    .line 428
    check-cast v0, Lׅ/s;

    .line 429
    .line 430
    invoke-virtual {v0}, Lׅ/s;->О()V

    .line 431
    .line 432
    .line 433
    return-void

    .line 434
    nop

    .line 435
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


# virtual methods
.method public A(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public dispatchMessage(Landroid/os/Message;)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/v8;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/os/Handler;->dispatchMessage(Landroid/os/Message;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget-object v0, p0, Lׅ/v8;->B:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lׅ/u90;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/os/Message;->getCallback()Ljava/lang/Runnable;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void

    .line 27
    :pswitch_data_0
    .packed-switch 0x6
        :pswitch_0
    .end packed-switch
.end method

.method public handleMessage(Landroid/os/Message;)V
    .locals 29

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget v2, v1, Lׅ/v8;->В:I

    .line 6
    .line 7
    const/16 v3, 0x3e8

    .line 8
    .line 9
    const/16 v5, 0x8

    .line 10
    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x2

    .line 13
    const/4 v8, 0x0

    .line 14
    const/4 v9, 0x1

    .line 15
    packed-switch v2, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    :pswitch_0
    invoke-super/range {p0 .. p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    sget-object v2, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 23
    .line 24
    iget-object v10, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v10, Lׅ/y82;

    .line 27
    .line 28
    iget-object v11, v10, Lׅ/y82;->x:Lׅ/v8;

    .line 29
    .line 30
    iget v12, v0, Landroid/os/Message;->what:I

    .line 31
    .line 32
    if-eq v12, v9, :cond_f

    .line 33
    .line 34
    if-eq v12, v7, :cond_0

    .line 35
    .line 36
    goto/16 :goto_7

    .line 37
    .line 38
    :cond_0
    iget v12, v0, Landroid/os/Message;->arg2:I

    .line 39
    .line 40
    const-string v13, "VolumePanel"

    .line 41
    .line 42
    iget-object v0, v10, Lׅ/y82;->B:Landroid/content/Context;

    .line 43
    .line 44
    iget-object v14, v10, Lׅ/y82;->A:Lׅ/x82;

    .line 45
    .line 46
    if-eqz v14, :cond_1

    .line 47
    .line 48
    invoke-virtual {v14}, Landroid/app/Dialog;->isShowing()Z

    .line 49
    .line 50
    .line 51
    move-result v15

    .line 52
    if-nez v15, :cond_d

    .line 53
    .line 54
    :cond_1
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedActivity()Landroid/app/Activity;

    .line 55
    .line 56
    .line 57
    move-result-object v15

    .line 58
    if-eqz v15, :cond_2

    .line 59
    .line 60
    invoke-virtual {v15}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 61
    .line 62
    .line 63
    move-result-object v16

    .line 64
    if-eqz v16, :cond_2

    .line 65
    .line 66
    invoke-virtual/range {v16 .. v16}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v16

    .line 70
    invoke-virtual/range {v16 .. v16}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 71
    .line 72
    .line 73
    move-result-object v16

    .line 74
    goto :goto_0

    .line 75
    :cond_2
    move-object/from16 v16, v6

    .line 76
    .line 77
    :goto_0
    if-nez v16, :cond_3

    .line 78
    .line 79
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 80
    .line 81
    .line 82
    move-result-object v15

    .line 83
    if-eqz v15, :cond_4

    .line 84
    .line 85
    invoke-virtual {v15}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 86
    .line 87
    .line 88
    move-result-object v16

    .line 89
    if-eqz v16, :cond_4

    .line 90
    .line 91
    invoke-virtual/range {v16 .. v16}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    invoke-virtual {v6}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    goto :goto_1

    .line 100
    :cond_3
    move-object/from16 v6, v16

    .line 101
    .line 102
    :cond_4
    :goto_1
    if-eqz v6, :cond_12

    .line 103
    .line 104
    if-nez v15, :cond_5

    .line 105
    .line 106
    goto/16 :goto_7

    .line 107
    .line 108
    :cond_5
    const v15, 0x7f0d015d

    .line 109
    .line 110
    .line 111
    invoke-static {v0, v15}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    const v15, 0x7f0d0794

    .line 116
    .line 117
    .line 118
    invoke-interface {v4, v15}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    if-eqz v4, :cond_6

    .line 123
    .line 124
    goto/16 :goto_7

    .line 125
    .line 126
    :cond_6
    if-eqz v14, :cond_7

    .line 127
    .line 128
    iget-object v4, v10, Lׅ/y82;->K:Landroid/content/res/Resources$Theme;

    .line 129
    .line 130
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 131
    .line 132
    .line 133
    move-result-object v15

    .line 134
    if-eq v4, v15, :cond_a

    .line 135
    .line 136
    :cond_7
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    iput-object v4, v10, Lׅ/y82;->K:Landroid/content/res/Resources$Theme;

    .line 141
    .line 142
    const-class v14, Lcom/maxmpz/audioplayer/Application;

    .line 143
    .line 144
    invoke-static {v0, v14}, Lcom/maxmpz/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 145
    .line 146
    .line 147
    move-result-object v14

    .line 148
    check-cast v14, Lcom/maxmpz/audioplayer/Application;

    .line 149
    .line 150
    invoke-virtual {v14}, Lcom/maxmpz/app/base/BaseApplication;->y()Landroid/content/res/Resources;

    .line 151
    .line 152
    .line 153
    move-result-object v14

    .line 154
    invoke-virtual {v14}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    .line 155
    .line 156
    .line 157
    move-result-object v14

    .line 158
    invoke-virtual {v14, v4}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    .line 159
    .line 160
    .line 161
    sget-object v4, Lׅ/kx1;->А:Landroid/util/TypedValue;

    .line 162
    .line 163
    const v15, 0x7f010209

    .line 164
    .line 165
    .line 166
    invoke-virtual {v14, v15, v4, v9}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 167
    .line 168
    .line 169
    iget v4, v4, Landroid/util/TypedValue;->resourceId:I

    .line 170
    .line 171
    if-eqz v4, :cond_e

    .line 172
    .line 173
    invoke-virtual {v14, v4, v8}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 174
    .line 175
    .line 176
    const v4, 0x7f010479

    .line 177
    .line 178
    .line 179
    invoke-static {v14, v4}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 180
    .line 181
    .line 182
    move-result v4

    .line 183
    iget-object v15, v10, Lׅ/y82;->A:Lׅ/x82;

    .line 184
    .line 185
    if-eqz v15, :cond_8

    .line 186
    .line 187
    invoke-virtual {v15}, Landroid/app/Dialog;->isShowing()Z

    .line 188
    .line 189
    .line 190
    move-result v17

    .line 191
    if-eqz v17, :cond_8

    .line 192
    .line 193
    :try_start_0
    invoke-virtual {v15}, Landroid/app/Dialog;->dismiss()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 194
    .line 195
    .line 196
    goto :goto_2

    .line 197
    :catchall_0
    nop

    .line 198
    :cond_8
    :goto_2
    new-instance v15, Lׅ/tv1;

    .line 199
    .line 200
    invoke-direct {v15, v0, v14}, Lׅ/tv1;-><init>(Landroid/content/Context;Landroid/content/res/Resources$Theme;)V

    .line 201
    .line 202
    .line 203
    new-instance v14, Lׅ/x82;

    .line 204
    .line 205
    invoke-direct {v14, v4, v10, v15}, Lׅ/x82;-><init>(ILׅ/y82;Lׅ/tv1;)V

    .line 206
    .line 207
    .line 208
    iput-object v14, v10, Lׅ/y82;->A:Lׅ/x82;

    .line 209
    .line 210
    invoke-virtual {v14}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v4, v9}, Landroid/view/Window;->requestFeature(I)Z

    .line 218
    .line 219
    .line 220
    const v15, 0x7f0400c9

    .line 221
    .line 222
    .line 223
    invoke-virtual {v14, v15}, Landroid/app/Dialog;->setContentView(I)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v14, v10}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v14}, Landroid/app/Dialog;->create()V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v4}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 233
    .line 234
    .line 235
    move-result-object v15

    .line 236
    iput v8, v15, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 237
    .line 238
    iput v8, v15, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 239
    .line 240
    const/16 v8, 0x11

    .line 241
    .line 242
    iput v8, v15, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 243
    .line 244
    const/4 v8, -0x2

    .line 245
    iput v8, v15, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 246
    .line 247
    iput v8, v15, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 248
    .line 249
    const/4 v8, 0x0

    .line 250
    iput v8, v15, Landroid/view/WindowManager$LayoutParams;->horizontalMargin:F

    .line 251
    .line 252
    iput v8, v15, Landroid/view/WindowManager$LayoutParams;->verticalMargin:F

    .line 253
    .line 254
    iput v8, v15, Landroid/view/WindowManager$LayoutParams;->horizontalWeight:F

    .line 255
    .line 256
    iput v8, v15, Landroid/view/WindowManager$LayoutParams;->verticalWeight:F

    .line 257
    .line 258
    const/16 v8, 0xe

    .line 259
    .line 260
    iput v8, v15, Landroid/view/WindowManager$LayoutParams;->screenOrientation:I

    .line 261
    .line 262
    iput v3, v15, Landroid/view/WindowManager$LayoutParams;->type:I

    .line 263
    .line 264
    const/4 v3, -0x3

    .line 265
    iput v3, v15, Landroid/view/WindowManager$LayoutParams;->format:I

    .line 266
    .line 267
    sget-boolean v3, Lׅ/p31;->В:Z

    .line 268
    .line 269
    if-eqz v3, :cond_9

    .line 270
    .line 271
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 272
    .line 273
    const/16 v8, 0x1d

    .line 274
    .line 275
    if-ne v3, v8, :cond_9

    .line 276
    .line 277
    const v3, 0x3f7fbe77    # 0.999f

    .line 278
    .line 279
    .line 280
    iput v3, v15, Landroid/view/WindowManager$LayoutParams;->alpha:F

    .line 281
    .line 282
    :cond_9
    const v3, 0x7f0e034e

    .line 283
    .line 284
    .line 285
    iput v3, v15, Landroid/view/WindowManager$LayoutParams;->windowAnimations:I

    .line 286
    .line 287
    invoke-virtual {v15, v13}, Landroid/view/WindowManager$LayoutParams;->setTitle(Ljava/lang/CharSequence;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v4, v15}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 291
    .line 292
    .line 293
    const v3, 0x1040028

    .line 294
    .line 295
    .line 296
    invoke-virtual {v4, v3}, Landroid/view/Window;->addFlags(I)V

    .line 297
    .line 298
    .line 299
    const v3, 0x7f0d0237

    .line 300
    .line 301
    .line 302
    invoke-virtual {v4, v3}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 303
    .line 304
    .line 305
    move-result-object v3

    .line 306
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 307
    .line 308
    .line 309
    iput-object v3, v10, Lׅ/y82;->X:Landroid/view/View;

    .line 310
    .line 311
    new-instance v4, Lׅ/y60;

    .line 312
    .line 313
    invoke-direct {v4, v9, v10}, Lׅ/y60;-><init>(ILjava/lang/Object;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v3, v4}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 317
    .line 318
    .line 319
    const v4, 0x7f0d000a

    .line 320
    .line 321
    .line 322
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 323
    .line 324
    .line 325
    move-result-object v4

    .line 326
    check-cast v4, Lcom/maxmpz/widget/player/RoundKnob;

    .line 327
    .line 328
    iput-object v4, v10, Lׅ/y82;->y:Lcom/maxmpz/widget/player/RoundKnob;

    .line 329
    .line 330
    new-instance v8, Lׅ/we;

    .line 331
    .line 332
    invoke-direct {v8, v10, v7}, Lׅ/we;-><init>(Lcom/maxmpz/widget/MsgBusSubscriber;I)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v4, v8}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 336
    .line 337
    .line 338
    const v4, 0x7f0d021d

    .line 339
    .line 340
    .line 341
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 342
    .line 343
    .line 344
    move-result-object v3

    .line 345
    if-eqz v3, :cond_a

    .line 346
    .line 347
    new-instance v4, Lׅ/у;

    .line 348
    .line 349
    invoke-direct {v4, v5}, Lׅ/у;-><init>(I)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {v3, v4}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 353
    .line 354
    .line 355
    :cond_a
    invoke-virtual {v14}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 356
    .line 357
    .line 358
    move-result-object v3

    .line 359
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {v3}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 363
    .line 364
    .line 365
    move-result-object v4

    .line 366
    iput-object v6, v4, Landroid/view/WindowManager$LayoutParams;->token:Landroid/os/IBinder;

    .line 367
    .line 368
    :try_start_1
    invoke-virtual {v3, v4}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 369
    .line 370
    .line 371
    iget v3, v10, Lׅ/y82;->Р:I

    .line 372
    .line 373
    const/4 v4, -0x1

    .line 374
    if-ne v3, v4, :cond_b

    .line 375
    .line 376
    iget v3, v10, Lׅ/y82;->H:I

    .line 377
    .line 378
    if-eq v3, v4, :cond_b

    .line 379
    .line 380
    iget-object v4, v10, Lׅ/y82;->y:Lcom/maxmpz/widget/player/RoundKnob;

    .line 381
    .line 382
    if-eqz v4, :cond_b

    .line 383
    .line 384
    invoke-virtual {v4}, Landroid/view/View;->isPressed()Z

    .line 385
    .line 386
    .line 387
    move-result v5

    .line 388
    if-nez v5, :cond_b

    .line 389
    .line 390
    int-to-float v3, v3

    .line 391
    int-to-float v5, v12

    .line 392
    div-float/2addr v3, v5

    .line 393
    float-to-double v5, v3

    .line 394
    const/4 v3, 0x0

    .line 395
    invoke-virtual {v4, v5, v6, v3, v3}, Lcom/maxmpz/widget/player/RoundKnob;->с(DIZ)V

    .line 396
    .line 397
    .line 398
    goto :goto_3

    .line 399
    :catchall_1
    move-exception v0

    .line 400
    goto :goto_4

    .line 401
    :cond_b
    :goto_3
    iget-object v3, v10, Lׅ/y82;->P:Lcom/maxmpz/widget/MsgBus;

    .line 402
    .line 403
    if-ne v3, v2, :cond_c

    .line 404
    .line 405
    const v2, 0x7f0d015d

    .line 406
    .line 407
    .line 408
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    iput-object v0, v10, Lׅ/y82;->P:Lcom/maxmpz/widget/MsgBus;

    .line 413
    .line 414
    :cond_c
    iget-object v0, v10, Lׅ/y82;->P:Lcom/maxmpz/widget/MsgBus;

    .line 415
    .line 416
    invoke-interface {v0, v10}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 417
    .line 418
    .line 419
    invoke-virtual {v14}, Landroid/app/Dialog;->show()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 420
    .line 421
    .line 422
    goto :goto_5

    .line 423
    :goto_4
    const-string v2, ""

    .line 424
    .line 425
    invoke-static {v13, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 426
    .line 427
    .line 428
    :cond_d
    :goto_5
    iput v12, v10, Lׅ/y82;->Р:I

    .line 429
    .line 430
    invoke-virtual {v11, v9}, Landroid/os/Handler;->removeMessages(I)V

    .line 431
    .line 432
    .line 433
    const/16 v0, 0xbb8

    .line 434
    .line 435
    int-to-long v2, v0

    .line 436
    invoke-virtual {v11, v9, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 437
    .line 438
    .line 439
    goto :goto_7

    .line 440
    :cond_e
    new-instance v0, Ljava/lang/AssertionError;

    .line 441
    .line 442
    new-instance v2, Ljava/lang/StringBuilder;

    .line 443
    .line 444
    const-string v3, "bad BasePoweruiStyles attr for me="

    .line 445
    .line 446
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 450
    .line 451
    .line 452
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v2

    .line 456
    invoke-direct {v0, v2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    throw v0

    .line 460
    :cond_f
    :try_start_2
    iget-object v0, v10, Lׅ/y82;->A:Lׅ/x82;

    .line 461
    .line 462
    if-eqz v0, :cond_10

    .line 463
    .line 464
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 465
    .line 466
    .line 467
    goto :goto_6

    .line 468
    :catchall_2
    nop

    .line 469
    :cond_10
    :goto_6
    invoke-virtual {v11, v6}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 470
    .line 471
    .line 472
    iget-object v0, v10, Lׅ/y82;->P:Lcom/maxmpz/widget/MsgBus;

    .line 473
    .line 474
    if-eq v0, v2, :cond_11

    .line 475
    .line 476
    invoke-interface {v0, v10}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 477
    .line 478
    .line 479
    iput-object v2, v10, Lׅ/y82;->P:Lcom/maxmpz/widget/MsgBus;

    .line 480
    .line 481
    :cond_11
    const/4 v4, -0x1

    .line 482
    iput v4, v10, Lׅ/y82;->Р:I

    .line 483
    .line 484
    :cond_12
    :goto_7
    return-void

    .line 485
    :pswitch_2
    iget-object v2, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 486
    .line 487
    check-cast v2, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;

    .line 488
    .line 489
    iget v4, v0, Landroid/os/Message;->what:I

    .line 490
    .line 491
    if-eq v4, v3, :cond_14

    .line 492
    .line 493
    const/16 v3, 0x3e9

    .line 494
    .line 495
    if-eq v4, v3, :cond_13

    .line 496
    .line 497
    goto :goto_8

    .line 498
    :cond_13
    iget-object v3, v2, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->u:Lׅ/rn1;

    .line 499
    .line 500
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 501
    .line 502
    if-ne v3, v0, :cond_16

    .line 503
    .line 504
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 505
    .line 506
    .line 507
    move-result v0

    .line 508
    if-nez v0, :cond_16

    .line 509
    .line 510
    const v0, 0x7f0d026f

    .line 511
    .line 512
    .line 513
    invoke-virtual {v2, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 514
    .line 515
    .line 516
    move-result-object v0

    .line 517
    if-eqz v0, :cond_16

    .line 518
    .line 519
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 520
    .line 521
    .line 522
    goto :goto_8

    .line 523
    :cond_14
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 524
    .line 525
    instance-of v4, v3, Lׅ/c90;

    .line 526
    .line 527
    if-eqz v4, :cond_16

    .line 528
    .line 529
    check-cast v3, Lׅ/c90;

    .line 530
    .line 531
    iput-object v6, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 532
    .line 533
    iget-object v4, v3, Lׅ/c90;->В:Landroid/graphics/Bitmap;

    .line 534
    .line 535
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 536
    .line 537
    .line 538
    move-result v5

    .line 539
    if-nez v5, :cond_15

    .line 540
    .line 541
    iget-object v5, v2, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->r:Lׅ/sn1;

    .line 542
    .line 543
    if-eqz v5, :cond_16

    .line 544
    .line 545
    iget-object v3, v3, Lׅ/c90;->B:Ljava/lang/String;

    .line 546
    .line 547
    const-string v5, "image/png"

    .line 548
    .line 549
    invoke-static {v5, v3}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 550
    .line 551
    .line 552
    move-result v3

    .line 553
    iget-object v2, v2, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->r:Lׅ/sn1;

    .line 554
    .line 555
    new-instance v5, Ljava/lang/StringBuilder;

    .line 556
    .line 557
    const-string v6, ""

    .line 558
    .line 559
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 560
    .line 561
    .line 562
    iget v6, v0, Landroid/os/Message;->arg1:I

    .line 563
    .line 564
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 565
    .line 566
    .line 567
    const-string v6, "x"

    .line 568
    .line 569
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 570
    .line 571
    .line 572
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 573
    .line 574
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 575
    .line 576
    .line 577
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object v0

    .line 581
    invoke-virtual {v2, v4, v0, v3}, Lׅ/sn1;->С(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    .line 582
    .line 583
    .line 584
    goto :goto_8

    .line 585
    :cond_15
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->recycle()V

    .line 586
    .line 587
    .line 588
    :cond_16
    :goto_8
    return-void

    .line 589
    :pswitch_3
    iget-object v2, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 590
    .line 591
    check-cast v2, Lׅ/n21;

    .line 592
    .line 593
    iget v3, v0, Landroid/os/Message;->what:I

    .line 594
    .line 595
    if-eq v3, v9, :cond_19

    .line 596
    .line 597
    if-eq v3, v7, :cond_17

    .line 598
    .line 599
    goto :goto_a

    .line 600
    :cond_17
    iget v3, v0, Landroid/os/Message;->arg1:I

    .line 601
    .line 602
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 603
    .line 604
    if-ne v0, v9, :cond_18

    .line 605
    .line 606
    const/4 v8, 0x1

    .line 607
    goto :goto_9

    .line 608
    :cond_18
    const/4 v8, 0x0

    .line 609
    :goto_9
    invoke-virtual {v2, v3, v8}, Lׅ/n21;->P(IZ)V

    .line 610
    .line 611
    .line 612
    goto :goto_a

    .line 613
    :cond_19
    const/4 v3, 0x0

    .line 614
    invoke-virtual {v2, v9, v9, v3}, Lׅ/n21;->C(ZZZ)Lׅ/sd;

    .line 615
    .line 616
    .line 617
    :goto_a
    return-void

    .line 618
    :pswitch_4
    iget-object v2, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 619
    .line 620
    check-cast v2, Lׅ/w01;

    .line 621
    .line 622
    iget v3, v0, Landroid/os/Message;->what:I

    .line 623
    .line 624
    const/4 v4, -0x1

    .line 625
    if-eq v3, v4, :cond_1e

    .line 626
    .line 627
    if-eq v3, v9, :cond_1a

    .line 628
    .line 629
    goto :goto_e

    .line 630
    :cond_1a
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 631
    .line 632
    instance-of v3, v0, Lׅ/g11;

    .line 633
    .line 634
    if-eqz v3, :cond_1f

    .line 635
    .line 636
    check-cast v0, Lׅ/g11;

    .line 637
    .line 638
    const-string v3, ""

    .line 639
    .line 640
    const-string v5, "ScanDecodeAPI"

    .line 641
    .line 642
    iget-object v6, v0, Lׅ/g11;->В:Lׅ/m22;

    .line 643
    .line 644
    iget-object v7, v0, Lׅ/g11;->B:Landroid/os/ParcelFileDescriptor;

    .line 645
    .line 646
    :try_start_3
    iget-object v0, v2, Lׅ/w01;->х:Ljava/lang/Object;

    .line 647
    .line 648
    move-object v8, v0

    .line 649
    check-cast v8, Lcom/maxmpz/audioplayer/decoder/ScanDecode;

    .line 650
    .line 651
    iget-object v9, v6, Lׅ/m22;->у:Ljava/lang/String;

    .line 652
    .line 653
    if-eqz v7, :cond_1b

    .line 654
    .line 655
    invoke-virtual {v7}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 656
    .line 657
    .line 658
    move-result v4

    .line 659
    move v10, v4

    .line 660
    goto :goto_b

    .line 661
    :catchall_3
    move-exception v0

    .line 662
    move-object v2, v0

    .line 663
    goto :goto_c

    .line 664
    :cond_1b
    const/4 v10, -0x1

    .line 665
    :goto_b
    iget v11, v6, Lׅ/m22;->g:I

    .line 666
    .line 667
    invoke-virtual {v6}, Lׅ/m22;->Н()I

    .line 668
    .line 669
    .line 670
    move-result v12

    .line 671
    iget-object v13, v6, Lׅ/m22;->r:[B

    .line 672
    .line 673
    invoke-virtual/range {v8 .. v13}, Lcom/maxmpz/audioplayer/decoder/ScanDecode;->B(Ljava/lang/String;III[B)[F

    .line 674
    .line 675
    .line 676
    move-result-object v0

    .line 677
    if-eqz v0, :cond_1c

    .line 678
    .line 679
    array-length v4, v0

    .line 680
    if-lez v4, :cond_1c

    .line 681
    .line 682
    iput-object v0, v6, Lׅ/m22;->s:[F

    .line 683
    .line 684
    iget-object v4, v2, Lׅ/w01;->B:Ljava/lang/Object;

    .line 685
    .line 686
    check-cast v4, Lcom/maxmpz/widget/MsgBus;

    .line 687
    .line 688
    const v8, 0x7f0d009e

    .line 689
    .line 690
    .line 691
    const/4 v9, 0x0

    .line 692
    invoke-interface {v4, v8, v9, v9, v6}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 693
    .line 694
    .line 695
    invoke-virtual {v6}, Lׅ/m22;->p()Z

    .line 696
    .line 697
    .line 698
    move-result v4

    .line 699
    if-nez v4, :cond_1c

    .line 700
    .line 701
    invoke-virtual {v2, v6, v0}, Lׅ/w01;->B(Lׅ/m22;[F)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 702
    .line 703
    .line 704
    :cond_1c
    if-eqz v7, :cond_1f

    .line 705
    .line 706
    :try_start_4
    invoke-virtual {v7}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 707
    .line 708
    .line 709
    goto :goto_e

    .line 710
    :catch_0
    move-exception v0

    .line 711
    invoke-static {v5, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 712
    .line 713
    .line 714
    goto :goto_e

    .line 715
    :goto_c
    if-eqz v7, :cond_1d

    .line 716
    .line 717
    :try_start_5
    invoke-virtual {v7}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1

    .line 718
    .line 719
    .line 720
    goto :goto_d

    .line 721
    :catch_1
    move-exception v0

    .line 722
    invoke-static {v5, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 723
    .line 724
    .line 725
    :cond_1d
    :goto_d
    throw v2

    .line 726
    :cond_1e
    iget-object v0, v2, Lׅ/w01;->х:Ljava/lang/Object;

    .line 727
    .line 728
    check-cast v0, Lcom/maxmpz/audioplayer/decoder/ScanDecode;

    .line 729
    .line 730
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/decoder/ScanDecode;->В()V

    .line 731
    .line 732
    .line 733
    :cond_1f
    :goto_e
    return-void

    .line 734
    :pswitch_5
    iget v0, v0, Landroid/os/Message;->what:I

    .line 735
    .line 736
    if-ne v0, v9, :cond_20

    .line 737
    .line 738
    iget-object v0, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 739
    .line 740
    check-cast v0, Lׅ/z01;

    .line 741
    .line 742
    const/4 v3, 0x0

    .line 743
    invoke-virtual {v0, v3}, Lׅ/z01;->B(Z)V

    .line 744
    .line 745
    .line 746
    :cond_20
    return-void

    .line 747
    :pswitch_6
    iget-object v2, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 748
    .line 749
    check-cast v2, Lׅ/q01;

    .line 750
    .line 751
    iget v0, v0, Landroid/os/Message;->what:I

    .line 752
    .line 753
    if-eq v0, v9, :cond_22

    .line 754
    .line 755
    if-eq v0, v7, :cond_21

    .line 756
    .line 757
    goto :goto_f

    .line 758
    :cond_21
    iget-object v0, v2, Lׅ/q01;->B:Lׅ/gu0;

    .line 759
    .line 760
    iget-object v3, v0, Lׅ/gu0;->Х:Lׅ/xt0;

    .line 761
    .line 762
    if-eqz v3, :cond_23

    .line 763
    .line 764
    const/4 v3, 0x0

    .line 765
    invoke-virtual {v0, v3}, Lׅ/gu0;->х(Z)Z

    .line 766
    .line 767
    .line 768
    move-result v4

    .line 769
    if-eqz v4, :cond_23

    .line 770
    .line 771
    iput-boolean v9, v2, Lׅ/q01;->А:Z

    .line 772
    .line 773
    iget-object v0, v0, Lׅ/gu0;->Х:Lׅ/xt0;

    .line 774
    .line 775
    const v4, 0x7f0d0095

    .line 776
    .line 777
    .line 778
    iget-object v2, v2, Lׅ/q01;->В:Lcom/maxmpz/widget/MsgBus;

    .line 779
    .line 780
    invoke-interface {v2, v4, v3, v3, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 781
    .line 782
    .line 783
    goto :goto_f

    .line 784
    :cond_22
    invoke-virtual {v2, v9}, Lׅ/q01;->А(Z)V

    .line 785
    .line 786
    .line 787
    invoke-virtual {v2}, Lׅ/q01;->x()V

    .line 788
    .line 789
    .line 790
    :cond_23
    :goto_f
    return-void

    .line 791
    :pswitch_7
    invoke-direct/range {p0 .. p1}, Lׅ/v8;->А(Landroid/os/Message;)V

    .line 792
    .line 793
    .line 794
    return-void

    .line 795
    :pswitch_8
    iget-object v2, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 796
    .line 797
    check-cast v2, Lׅ/lr0;

    .line 798
    .line 799
    iget v0, v0, Landroid/os/Message;->what:I

    .line 800
    .line 801
    if-eq v0, v9, :cond_25

    .line 802
    .line 803
    if-eq v0, v7, :cond_24

    .line 804
    .line 805
    goto :goto_10

    .line 806
    :cond_24
    const/4 v3, 0x0

    .line 807
    iput-boolean v3, v2, Lׅ/lr0;->Х:Z

    .line 808
    .line 809
    iget-object v0, v2, Lׅ/lr0;->х:Lׅ/fr0;

    .line 810
    .line 811
    invoke-virtual {v2, v0}, Lׅ/lr0;->х(Lׅ/fr0;)V

    .line 812
    .line 813
    .line 814
    goto :goto_10

    .line 815
    :cond_25
    const/4 v3, 0x0

    .line 816
    iput-boolean v3, v2, Lׅ/lr0;->x:Z

    .line 817
    .line 818
    iget-object v0, v2, Lׅ/lr0;->A:Lׅ/m80;

    .line 819
    .line 820
    if-eqz v0, :cond_26

    .line 821
    .line 822
    iget-object v3, v2, Lׅ/lr0;->X:Lׅ/mr0;

    .line 823
    .line 824
    iget-object v0, v0, Lׅ/m80;->В:Lׅ/q80;

    .line 825
    .line 826
    invoke-virtual {v0, v2}, Lׅ/q80;->A(Lׅ/lr0;)Lׅ/sr0;

    .line 827
    .line 828
    .line 829
    move-result-object v2

    .line 830
    if-eqz v2, :cond_26

    .line 831
    .line 832
    invoke-virtual {v0, v2, v3}, Lׅ/q80;->Н(Lׅ/sr0;Lׅ/mr0;)V

    .line 833
    .line 834
    .line 835
    :cond_26
    :goto_10
    return-void

    .line 836
    :pswitch_9
    iget v2, v0, Landroid/os/Message;->what:I

    .line 837
    .line 838
    if-eq v2, v9, :cond_27

    .line 839
    .line 840
    goto :goto_11

    .line 841
    :cond_27
    iget-object v2, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 842
    .line 843
    check-cast v2, Lcom/maxmpz/audioplayer/widget/MediaRouteChooserListLayout;

    .line 844
    .line 845
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 846
    .line 847
    check-cast v0, Ljava/util/List;

    .line 848
    .line 849
    invoke-virtual {v2, v0}, Lcom/maxmpz/audioplayer/widget/MediaRouteChooserListLayout;->Y1(Ljava/util/List;)V

    .line 850
    .line 851
    .line 852
    :goto_11
    return-void

    .line 853
    :pswitch_a
    iget v2, v0, Landroid/os/Message;->what:I

    .line 854
    .line 855
    iget v3, v0, Landroid/os/Message;->arg1:I

    .line 856
    .line 857
    iget-object v4, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 858
    .line 859
    invoke-virtual {v0}, Landroid/os/Message;->peekData()Landroid/os/Bundle;

    .line 860
    .line 861
    .line 862
    move-result-object v0

    .line 863
    iget-object v5, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 864
    .line 865
    check-cast v5, Lׅ/rq0;

    .line 866
    .line 867
    iget-object v5, v5, Lׅ/rq0;->у:Landroid/util/SparseArray;

    .line 868
    .line 869
    invoke-virtual {v5, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 870
    .line 871
    .line 872
    move-result-object v7

    .line 873
    check-cast v7, Lׅ/lb1;

    .line 874
    .line 875
    if-nez v7, :cond_28

    .line 876
    .line 877
    const-string v0, "MR2Provider"

    .line 878
    .line 879
    const-string v2, "Pending callback not found for control request."

    .line 880
    .line 881
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 882
    .line 883
    .line 884
    goto :goto_13

    .line 885
    :cond_28
    invoke-virtual {v5, v3}, Landroid/util/SparseArray;->remove(I)V

    .line 886
    .line 887
    .line 888
    const/4 v3, 0x3

    .line 889
    if-eq v2, v3, :cond_2b

    .line 890
    .line 891
    const/4 v3, 0x4

    .line 892
    if-eq v2, v3, :cond_29

    .line 893
    .line 894
    goto :goto_13

    .line 895
    :cond_29
    if-nez v0, :cond_2a

    .line 896
    .line 897
    goto :goto_12

    .line 898
    :cond_2a
    const-string v2, "error"

    .line 899
    .line 900
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 901
    .line 902
    .line 903
    move-result-object v6

    .line 904
    :goto_12
    check-cast v4, Landroid/os/Bundle;

    .line 905
    .line 906
    invoke-static {v6, v4}, Lׅ/lb1;->В(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 907
    .line 908
    .line 909
    goto :goto_13

    .line 910
    :cond_2b
    check-cast v4, Landroid/os/Bundle;

    .line 911
    .line 912
    invoke-virtual {v7, v4}, Lׅ/lb1;->B(Landroid/os/Bundle;)V

    .line 913
    .line 914
    .line 915
    :goto_13
    return-void

    .line 916
    :pswitch_b
    iget-object v2, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 917
    .line 918
    check-cast v2, Lׅ/kq0;

    .line 919
    .line 920
    if-eqz v2, :cond_31

    .line 921
    .line 922
    const-string v3, "data_callback_token"

    .line 923
    .line 924
    const-string v4, "data_calling_uid"

    .line 925
    .line 926
    const-string v5, "data_calling_pid"

    .line 927
    .line 928
    const-string v6, "data_package_name"

    .line 929
    .line 930
    const-string v7, "data_root_hints"

    .line 931
    .line 932
    const-string v8, "data_media_item_id"

    .line 933
    .line 934
    const-string v10, "data_result_receiver"

    .line 935
    .line 936
    iget-object v12, v2, Lׅ/kq0;->A:Lׅ/ul0;

    .line 937
    .line 938
    invoke-virtual {v0}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 939
    .line 940
    .line 941
    move-result-object v2

    .line 942
    iget v11, v0, Landroid/os/Message;->what:I

    .line 943
    .line 944
    const/4 v13, 0x6

    .line 945
    packed-switch v11, :pswitch_data_1

    .line 946
    .line 947
    .line 948
    const-string v2, "MBServiceCompat"

    .line 949
    .line 950
    new-instance v3, Ljava/lang/StringBuilder;

    .line 951
    .line 952
    const-string v4, "Unhandled message: "

    .line 953
    .line 954
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 955
    .line 956
    .line 957
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 958
    .line 959
    .line 960
    const-string v4, "\n  Service version: 2\n  Client version: "

    .line 961
    .line 962
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 963
    .line 964
    .line 965
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 966
    .line 967
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 968
    .line 969
    .line 970
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 971
    .line 972
    .line 973
    move-result-object v0

    .line 974
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 975
    .line 976
    .line 977
    goto/16 :goto_15

    .line 978
    .line 979
    :pswitch_c
    const-string v3, "data_custom_action_extras"

    .line 980
    .line 981
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 982
    .line 983
    .line 984
    move-result-object v22

    .line 985
    invoke-static/range {v22 .. v22}, Lׅ/ls0;->g(Landroid/os/Bundle;)V

    .line 986
    .line 987
    .line 988
    const-string v3, "data_custom_action"

    .line 989
    .line 990
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 991
    .line 992
    .line 993
    move-result-object v21

    .line 994
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 995
    .line 996
    .line 997
    move-result-object v2

    .line 998
    move-object/from16 v23, v2

    .line 999
    .line 1000
    check-cast v23, Landroid/support/v4/os/ResultReceiver;

    .line 1001
    .line 1002
    new-instance v2, Lׅ/ul0;

    .line 1003
    .line 1004
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1005
    .line 1006
    invoke-direct {v2, v13, v0}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 1007
    .line 1008
    .line 1009
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1010
    .line 1011
    .line 1012
    invoke-static/range {v21 .. v21}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1013
    .line 1014
    .line 1015
    move-result v0

    .line 1016
    if-nez v0, :cond_32

    .line 1017
    .line 1018
    if-nez v23, :cond_2c

    .line 1019
    .line 1020
    goto/16 :goto_15

    .line 1021
    .line 1022
    :cond_2c
    iget-object v0, v12, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 1023
    .line 1024
    check-cast v0, Lׅ/kq0;

    .line 1025
    .line 1026
    iget-object v0, v0, Lׅ/kq0;->H:Lׅ/v8;

    .line 1027
    .line 1028
    new-instance v18, Lׅ/jq0;

    .line 1029
    .line 1030
    const/16 v24, 0x1

    .line 1031
    .line 1032
    move-object/from16 v20, v2

    .line 1033
    .line 1034
    move-object/from16 v19, v12

    .line 1035
    .line 1036
    invoke-direct/range {v18 .. v24}, Lׅ/jq0;-><init>(Lׅ/ul0;Lׅ/ul0;Ljava/lang/String;Landroid/os/Bundle;Landroid/support/v4/os/ResultReceiver;I)V

    .line 1037
    .line 1038
    .line 1039
    move-object/from16 v2, v18

    .line 1040
    .line 1041
    invoke-virtual {v0, v2}, Lׅ/v8;->A(Ljava/lang/Runnable;)V

    .line 1042
    .line 1043
    .line 1044
    goto/16 :goto_15

    .line 1045
    .line 1046
    :pswitch_d
    const-string v3, "data_search_extras"

    .line 1047
    .line 1048
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 1049
    .line 1050
    .line 1051
    move-result-object v22

    .line 1052
    invoke-static/range {v22 .. v22}, Lׅ/ls0;->g(Landroid/os/Bundle;)V

    .line 1053
    .line 1054
    .line 1055
    const-string v3, "data_search_query"

    .line 1056
    .line 1057
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v21

    .line 1061
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v2

    .line 1065
    move-object/from16 v23, v2

    .line 1066
    .line 1067
    check-cast v23, Landroid/support/v4/os/ResultReceiver;

    .line 1068
    .line 1069
    new-instance v2, Lׅ/ul0;

    .line 1070
    .line 1071
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1072
    .line 1073
    invoke-direct {v2, v13, v0}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 1074
    .line 1075
    .line 1076
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1077
    .line 1078
    .line 1079
    invoke-static/range {v21 .. v21}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1080
    .line 1081
    .line 1082
    move-result v0

    .line 1083
    if-nez v0, :cond_32

    .line 1084
    .line 1085
    if-nez v23, :cond_2d

    .line 1086
    .line 1087
    goto/16 :goto_15

    .line 1088
    .line 1089
    :cond_2d
    iget-object v0, v12, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 1090
    .line 1091
    check-cast v0, Lׅ/kq0;

    .line 1092
    .line 1093
    iget-object v0, v0, Lׅ/kq0;->H:Lׅ/v8;

    .line 1094
    .line 1095
    new-instance v18, Lׅ/jq0;

    .line 1096
    .line 1097
    const/16 v24, 0x0

    .line 1098
    .line 1099
    move-object/from16 v20, v2

    .line 1100
    .line 1101
    move-object/from16 v19, v12

    .line 1102
    .line 1103
    invoke-direct/range {v18 .. v24}, Lׅ/jq0;-><init>(Lׅ/ul0;Lׅ/ul0;Ljava/lang/String;Landroid/os/Bundle;Landroid/support/v4/os/ResultReceiver;I)V

    .line 1104
    .line 1105
    .line 1106
    move-object/from16 v2, v18

    .line 1107
    .line 1108
    invoke-virtual {v0, v2}, Lׅ/v8;->A(Ljava/lang/Runnable;)V

    .line 1109
    .line 1110
    .line 1111
    goto/16 :goto_15

    .line 1112
    .line 1113
    :pswitch_e
    new-instance v2, Lׅ/ul0;

    .line 1114
    .line 1115
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1116
    .line 1117
    invoke-direct {v2, v13, v0}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 1118
    .line 1119
    .line 1120
    iget-object v0, v12, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 1121
    .line 1122
    check-cast v0, Lׅ/kq0;

    .line 1123
    .line 1124
    iget-object v0, v0, Lׅ/kq0;->H:Lׅ/v8;

    .line 1125
    .line 1126
    new-instance v3, Lׅ/hq0;

    .line 1127
    .line 1128
    invoke-direct {v3, v12, v2, v9}, Lׅ/hq0;-><init>(Lׅ/ul0;Lׅ/ul0;I)V

    .line 1129
    .line 1130
    .line 1131
    invoke-virtual {v0, v3}, Lׅ/v8;->A(Ljava/lang/Runnable;)V

    .line 1132
    .line 1133
    .line 1134
    goto/16 :goto_15

    .line 1135
    .line 1136
    :pswitch_f
    invoke-virtual {v2, v7}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 1137
    .line 1138
    .line 1139
    move-result-object v24

    .line 1140
    invoke-static/range {v24 .. v24}, Lׅ/ls0;->g(Landroid/os/Bundle;)V

    .line 1141
    .line 1142
    .line 1143
    new-instance v3, Lׅ/ul0;

    .line 1144
    .line 1145
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1146
    .line 1147
    invoke-direct {v3, v13, v0}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 1148
    .line 1149
    .line 1150
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1151
    .line 1152
    .line 1153
    move-result-object v22

    .line 1154
    invoke-virtual {v2, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 1155
    .line 1156
    .line 1157
    move-result v23

    .line 1158
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 1159
    .line 1160
    .line 1161
    move-result v21

    .line 1162
    iget-object v0, v12, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 1163
    .line 1164
    check-cast v0, Lׅ/kq0;

    .line 1165
    .line 1166
    iget-object v0, v0, Lׅ/kq0;->H:Lׅ/v8;

    .line 1167
    .line 1168
    new-instance v18, Lׅ/gq0;

    .line 1169
    .line 1170
    move-object/from16 v20, v3

    .line 1171
    .line 1172
    move-object/from16 v19, v12

    .line 1173
    .line 1174
    invoke-direct/range {v18 .. v24}, Lׅ/gq0;-><init>(Lׅ/ul0;Lׅ/ul0;ILjava/lang/String;ILandroid/os/Bundle;)V

    .line 1175
    .line 1176
    .line 1177
    move-object/from16 v2, v18

    .line 1178
    .line 1179
    invoke-virtual {v0, v2}, Lׅ/v8;->A(Ljava/lang/Runnable;)V

    .line 1180
    .line 1181
    .line 1182
    goto/16 :goto_15

    .line 1183
    .line 1184
    :pswitch_10
    invoke-virtual {v2, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1185
    .line 1186
    .line 1187
    move-result-object v14

    .line 1188
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 1189
    .line 1190
    .line 1191
    move-result-object v2

    .line 1192
    move-object v15, v2

    .line 1193
    check-cast v15, Landroid/support/v4/os/ResultReceiver;

    .line 1194
    .line 1195
    new-instance v2, Lׅ/ul0;

    .line 1196
    .line 1197
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1198
    .line 1199
    invoke-direct {v2, v13, v0}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 1200
    .line 1201
    .line 1202
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1203
    .line 1204
    .line 1205
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1206
    .line 1207
    .line 1208
    move-result v0

    .line 1209
    if-nez v0, :cond_32

    .line 1210
    .line 1211
    if-nez v15, :cond_2e

    .line 1212
    .line 1213
    goto/16 :goto_15

    .line 1214
    .line 1215
    :cond_2e
    iget-object v0, v12, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 1216
    .line 1217
    check-cast v0, Lׅ/kq0;

    .line 1218
    .line 1219
    iget-object v0, v0, Lׅ/kq0;->H:Lׅ/v8;

    .line 1220
    .line 1221
    new-instance v11, Lׅ/iq0;

    .line 1222
    .line 1223
    const/16 v16, 0x1

    .line 1224
    .line 1225
    move-object v13, v2

    .line 1226
    invoke-direct/range {v11 .. v16}, Lׅ/iq0;-><init>(Lׅ/ul0;Lׅ/ul0;Ljava/lang/String;Ljava/lang/Object;I)V

    .line 1227
    .line 1228
    .line 1229
    invoke-virtual {v0, v11}, Lׅ/v8;->A(Ljava/lang/Runnable;)V

    .line 1230
    .line 1231
    .line 1232
    goto/16 :goto_15

    .line 1233
    .line 1234
    :pswitch_11
    invoke-virtual {v2, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1235
    .line 1236
    .line 1237
    move-result-object v14

    .line 1238
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBinder(Ljava/lang/String;)Landroid/os/IBinder;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v15

    .line 1242
    new-instance v2, Lׅ/ul0;

    .line 1243
    .line 1244
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1245
    .line 1246
    invoke-direct {v2, v13, v0}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 1247
    .line 1248
    .line 1249
    iget-object v0, v12, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 1250
    .line 1251
    check-cast v0, Lׅ/kq0;

    .line 1252
    .line 1253
    iget-object v0, v0, Lׅ/kq0;->H:Lׅ/v8;

    .line 1254
    .line 1255
    new-instance v11, Lׅ/iq0;

    .line 1256
    .line 1257
    const/16 v16, 0x0

    .line 1258
    .line 1259
    move-object v13, v2

    .line 1260
    invoke-direct/range {v11 .. v16}, Lׅ/iq0;-><init>(Lׅ/ul0;Lׅ/ul0;Ljava/lang/String;Ljava/lang/Object;I)V

    .line 1261
    .line 1262
    .line 1263
    invoke-virtual {v0, v11}, Lׅ/v8;->A(Ljava/lang/Runnable;)V

    .line 1264
    .line 1265
    .line 1266
    goto/16 :goto_15

    .line 1267
    .line 1268
    :pswitch_12
    const-string v4, "data_options"

    .line 1269
    .line 1270
    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 1271
    .line 1272
    .line 1273
    move-result-object v16

    .line 1274
    invoke-static/range {v16 .. v16}, Lׅ/ls0;->g(Landroid/os/Bundle;)V

    .line 1275
    .line 1276
    .line 1277
    invoke-virtual {v2, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1278
    .line 1279
    .line 1280
    move-result-object v14

    .line 1281
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBinder(Ljava/lang/String;)Landroid/os/IBinder;

    .line 1282
    .line 1283
    .line 1284
    move-result-object v15

    .line 1285
    new-instance v2, Lׅ/ul0;

    .line 1286
    .line 1287
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1288
    .line 1289
    invoke-direct {v2, v13, v0}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 1290
    .line 1291
    .line 1292
    iget-object v0, v12, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 1293
    .line 1294
    check-cast v0, Lׅ/kq0;

    .line 1295
    .line 1296
    iget-object v0, v0, Lׅ/kq0;->H:Lׅ/v8;

    .line 1297
    .line 1298
    new-instance v11, Lׅ/jq0;

    .line 1299
    .line 1300
    move-object v13, v2

    .line 1301
    invoke-direct/range {v11 .. v16}, Lׅ/jq0;-><init>(Lׅ/ul0;Lׅ/ul0;Ljava/lang/String;Landroid/os/IBinder;Landroid/os/Bundle;)V

    .line 1302
    .line 1303
    .line 1304
    invoke-virtual {v0, v11}, Lׅ/v8;->A(Ljava/lang/Runnable;)V

    .line 1305
    .line 1306
    .line 1307
    goto/16 :goto_15

    .line 1308
    .line 1309
    :pswitch_13
    new-instance v2, Lׅ/ul0;

    .line 1310
    .line 1311
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1312
    .line 1313
    invoke-direct {v2, v13, v0}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 1314
    .line 1315
    .line 1316
    iget-object v0, v12, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 1317
    .line 1318
    check-cast v0, Lׅ/kq0;

    .line 1319
    .line 1320
    iget-object v0, v0, Lׅ/kq0;->H:Lׅ/v8;

    .line 1321
    .line 1322
    new-instance v3, Lׅ/hq0;

    .line 1323
    .line 1324
    const/4 v9, 0x0

    .line 1325
    invoke-direct {v3, v12, v2, v9}, Lׅ/hq0;-><init>(Lׅ/ul0;Lׅ/ul0;I)V

    .line 1326
    .line 1327
    .line 1328
    invoke-virtual {v0, v3}, Lׅ/v8;->A(Ljava/lang/Runnable;)V

    .line 1329
    .line 1330
    .line 1331
    goto/16 :goto_15

    .line 1332
    .line 1333
    :pswitch_14
    invoke-virtual {v2, v7}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 1334
    .line 1335
    .line 1336
    move-result-object v24

    .line 1337
    invoke-static/range {v24 .. v24}, Lׅ/ls0;->g(Landroid/os/Bundle;)V

    .line 1338
    .line 1339
    .line 1340
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1341
    .line 1342
    .line 1343
    move-result-object v3

    .line 1344
    invoke-virtual {v2, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 1345
    .line 1346
    .line 1347
    move-result v22

    .line 1348
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 1349
    .line 1350
    .line 1351
    move-result v2

    .line 1352
    new-instance v4, Lׅ/ul0;

    .line 1353
    .line 1354
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1355
    .line 1356
    invoke-direct {v4, v13, v0}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 1357
    .line 1358
    .line 1359
    iget-object v0, v12, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 1360
    .line 1361
    check-cast v0, Lׅ/kq0;

    .line 1362
    .line 1363
    if-eqz v3, :cond_30

    .line 1364
    .line 1365
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 1366
    .line 1367
    .line 1368
    move-result-object v5

    .line 1369
    invoke-virtual {v5, v2}, Landroid/content/pm/PackageManager;->getPackagesForUid(I)[Ljava/lang/String;

    .line 1370
    .line 1371
    .line 1372
    move-result-object v5

    .line 1373
    array-length v6, v5

    .line 1374
    const/4 v8, 0x0

    .line 1375
    :goto_14
    if-ge v8, v6, :cond_30

    .line 1376
    .line 1377
    aget-object v7, v5, v8

    .line 1378
    .line 1379
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1380
    .line 1381
    .line 1382
    move-result v7

    .line 1383
    if-eqz v7, :cond_2f

    .line 1384
    .line 1385
    iget-object v0, v0, Lׅ/kq0;->H:Lׅ/v8;

    .line 1386
    .line 1387
    new-instance v18, Lׅ/gq0;

    .line 1388
    .line 1389
    move/from16 v23, v2

    .line 1390
    .line 1391
    move-object/from16 v21, v3

    .line 1392
    .line 1393
    move-object/from16 v20, v4

    .line 1394
    .line 1395
    move-object/from16 v19, v12

    .line 1396
    .line 1397
    invoke-direct/range {v18 .. v24}, Lׅ/gq0;-><init>(Lׅ/ul0;Lׅ/ul0;Ljava/lang/String;IILandroid/os/Bundle;)V

    .line 1398
    .line 1399
    .line 1400
    move-object/from16 v2, v18

    .line 1401
    .line 1402
    invoke-virtual {v0, v2}, Lׅ/v8;->A(Ljava/lang/Runnable;)V

    .line 1403
    .line 1404
    .line 1405
    goto :goto_15

    .line 1406
    :cond_2f
    move-object/from16 v20, v3

    .line 1407
    .line 1408
    move v3, v2

    .line 1409
    move-object/from16 v2, v20

    .line 1410
    .line 1411
    move-object/from16 v20, v4

    .line 1412
    .line 1413
    add-int/lit8 v8, v8, 0x1

    .line 1414
    .line 1415
    move v4, v3

    .line 1416
    move-object v3, v2

    .line 1417
    move v2, v4

    .line 1418
    move-object/from16 v4, v20

    .line 1419
    .line 1420
    goto :goto_14

    .line 1421
    :cond_30
    move-object/from16 v28, v3

    .line 1422
    .line 1423
    move v3, v2

    .line 1424
    move-object/from16 v2, v28

    .line 1425
    .line 1426
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1427
    .line 1428
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1429
    .line 1430
    const-string v5, "Package/uid mismatch: uid="

    .line 1431
    .line 1432
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1433
    .line 1434
    .line 1435
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1436
    .line 1437
    .line 1438
    const-string v3, " package="

    .line 1439
    .line 1440
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1441
    .line 1442
    .line 1443
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1444
    .line 1445
    .line 1446
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1447
    .line 1448
    .line 1449
    move-result-object v2

    .line 1450
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1451
    .line 1452
    .line 1453
    throw v0

    .line 1454
    :cond_31
    invoke-virtual {v1, v6}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 1455
    .line 1456
    .line 1457
    :cond_32
    :goto_15
    return-void

    .line 1458
    :pswitch_15
    const-string v2, ""

    .line 1459
    .line 1460
    const-string v3, "LockScreenHelper"

    .line 1461
    .line 1462
    const-string v4, "screen_off_timeout"

    .line 1463
    .line 1464
    iget-object v5, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 1465
    .line 1466
    check-cast v5, Lׅ/sm0;

    .line 1467
    .line 1468
    iget-object v8, v5, Lׅ/sm0;->B:Lcom/maxmpz/audioplayer/MainActivity;

    .line 1469
    .line 1470
    iget v10, v0, Landroid/os/Message;->what:I

    .line 1471
    .line 1472
    if-eq v10, v9, :cond_34

    .line 1473
    .line 1474
    if-eq v10, v7, :cond_33

    .line 1475
    .line 1476
    goto :goto_16

    .line 1477
    :cond_33
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 1478
    .line 1479
    if-lez v0, :cond_35

    .line 1480
    .line 1481
    :try_start_6
    invoke-virtual {v8}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 1482
    .line 1483
    .line 1484
    move-result-object v5

    .line 1485
    invoke-static {v5, v4, v0}, Landroid/provider/Settings$System;->putInt(Landroid/content/ContentResolver;Ljava/lang/String;I)Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 1486
    .line 1487
    .line 1488
    goto :goto_16

    .line 1489
    :catchall_4
    move-exception v0

    .line 1490
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1491
    .line 1492
    .line 1493
    goto :goto_16

    .line 1494
    :cond_34
    const/4 v9, 0x0

    .line 1495
    invoke-virtual {v5, v9}, Lׅ/sm0;->А(Z)V

    .line 1496
    .line 1497
    .line 1498
    :try_start_7
    invoke-virtual {v8}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 1499
    .line 1500
    .line 1501
    move-result-object v0

    .line 1502
    invoke-static {v0, v4}, Landroid/provider/Settings$System;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;)I

    .line 1503
    .line 1504
    .line 1505
    move-result v0

    .line 1506
    invoke-virtual {v8}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 1507
    .line 1508
    .line 1509
    move-result-object v5

    .line 1510
    const/16 v8, 0x64

    .line 1511
    .line 1512
    invoke-static {v5, v4, v8}, Landroid/provider/Settings$System;->putInt(Landroid/content/ContentResolver;Ljava/lang/String;I)Z

    .line 1513
    .line 1514
    .line 1515
    invoke-virtual {v1, v7, v0, v9, v6}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 1516
    .line 1517
    .line 1518
    move-result-object v0

    .line 1519
    const-wide/16 v4, 0x3e8

    .line 1520
    .line 1521
    invoke-virtual {v1, v0, v4, v5}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 1522
    .line 1523
    .line 1524
    goto :goto_16

    .line 1525
    :catchall_5
    move-exception v0

    .line 1526
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1527
    .line 1528
    .line 1529
    :cond_35
    :goto_16
    return-void

    .line 1530
    :pswitch_16
    iget-object v2, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 1531
    .line 1532
    move-object v11, v2

    .line 1533
    check-cast v11, Lׅ/m10;

    .line 1534
    .line 1535
    iget v2, v0, Landroid/os/Message;->what:I

    .line 1536
    .line 1537
    const v3, 0x7f0803b6

    .line 1538
    .line 1539
    .line 1540
    packed-switch v2, :pswitch_data_2

    .line 1541
    .line 1542
    .line 1543
    new-instance v2, Ljava/lang/AssertionError;

    .line 1544
    .line 1545
    invoke-direct {v2, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 1546
    .line 1547
    .line 1548
    throw v2

    .line 1549
    :pswitch_17
    iget-object v2, v11, Lׅ/m10;->x:Lׅ/mx1;

    .line 1550
    .line 1551
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1552
    .line 1553
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1554
    .line 1555
    .line 1556
    move-result v2

    .line 1557
    if-eqz v2, :cond_36

    .line 1558
    .line 1559
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 1560
    .line 1561
    iget-object v2, v11, Lׅ/m10;->H:[I

    .line 1562
    .line 1563
    iget-object v3, v11, Lׅ/m10;->y:Lׅ/s;

    .line 1564
    .line 1565
    iget-object v3, v3, Lׅ/s;->Р:Ljava/lang/Object;

    .line 1566
    .line 1567
    check-cast v3, Lׅ/k10;

    .line 1568
    .line 1569
    iget v4, v3, Lׅ/k10;->y:I

    .line 1570
    .line 1571
    iget v3, v3, Lׅ/k10;->А:I

    .line 1572
    .line 1573
    aput v3, v2, v4

    .line 1574
    .line 1575
    iget-object v2, v11, Lׅ/m10;->K:[Ljava/lang/String;

    .line 1576
    .line 1577
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1578
    .line 1579
    .line 1580
    move-result-object v0

    .line 1581
    aput-object v0, v2, v4

    .line 1582
    .line 1583
    iget-object v10, v11, Lׅ/yw1;->B:Lcom/maxmpz/widget/MsgBus;

    .line 1584
    .line 1585
    iget v13, v11, Lׅ/m10;->Р:I

    .line 1586
    .line 1587
    iget v14, v11, Lׅ/m10;->P:I

    .line 1588
    .line 1589
    const/4 v15, 0x0

    .line 1590
    const v12, 0x7f0d04ce

    .line 1591
    .line 1592
    .line 1593
    invoke-interface/range {v10 .. v15}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1594
    .line 1595
    .line 1596
    goto/16 :goto_17

    .line 1597
    .line 1598
    :pswitch_18
    iget-object v2, v11, Lׅ/m10;->x:Lׅ/mx1;

    .line 1599
    .line 1600
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1601
    .line 1602
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1603
    .line 1604
    .line 1605
    move-result v2

    .line 1606
    if-eqz v2, :cond_36

    .line 1607
    .line 1608
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 1609
    .line 1610
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 1611
    .line 1612
    iget-object v3, v11, Lׅ/m10;->H:[I

    .line 1613
    .line 1614
    iget-object v4, v11, Lׅ/m10;->y:Lׅ/s;

    .line 1615
    .line 1616
    iget-object v5, v4, Lׅ/s;->H:Ljava/lang/Object;

    .line 1617
    .line 1618
    check-cast v5, Lׅ/k10;

    .line 1619
    .line 1620
    iget v6, v5, Lׅ/k10;->y:I

    .line 1621
    .line 1622
    iget v5, v5, Lׅ/k10;->А:I

    .line 1623
    .line 1624
    aput v5, v3, v6

    .line 1625
    .line 1626
    iget-object v5, v11, Lׅ/m10;->K:[Ljava/lang/String;

    .line 1627
    .line 1628
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1629
    .line 1630
    .line 1631
    move-result-object v2

    .line 1632
    aput-object v2, v5, v6

    .line 1633
    .line 1634
    iget-object v2, v4, Lׅ/s;->B:Ljava/lang/Object;

    .line 1635
    .line 1636
    check-cast v2, Lׅ/k10;

    .line 1637
    .line 1638
    iget v4, v2, Lׅ/k10;->y:I

    .line 1639
    .line 1640
    iget v2, v2, Lׅ/k10;->А:I

    .line 1641
    .line 1642
    aput v2, v3, v4

    .line 1643
    .line 1644
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1645
    .line 1646
    .line 1647
    move-result-object v0

    .line 1648
    aput-object v0, v5, v4

    .line 1649
    .line 1650
    iget-object v10, v11, Lׅ/yw1;->B:Lcom/maxmpz/widget/MsgBus;

    .line 1651
    .line 1652
    iget v13, v11, Lׅ/m10;->Р:I

    .line 1653
    .line 1654
    iget v14, v11, Lׅ/m10;->P:I

    .line 1655
    .line 1656
    const/4 v15, 0x0

    .line 1657
    const v12, 0x7f0d04ce

    .line 1658
    .line 1659
    .line 1660
    invoke-interface/range {v10 .. v15}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1661
    .line 1662
    .line 1663
    goto/16 :goto_17

    .line 1664
    .line 1665
    :pswitch_19
    iget-object v2, v11, Lׅ/m10;->x:Lׅ/mx1;

    .line 1666
    .line 1667
    iget-object v4, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1668
    .line 1669
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1670
    .line 1671
    .line 1672
    move-result v2

    .line 1673
    if-eqz v2, :cond_36

    .line 1674
    .line 1675
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 1676
    .line 1677
    iget-object v2, v11, Lׅ/m10;->H:[I

    .line 1678
    .line 1679
    iget-object v4, v11, Lׅ/m10;->y:Lׅ/s;

    .line 1680
    .line 1681
    iget-object v5, v4, Lׅ/s;->у:Ljava/lang/Object;

    .line 1682
    .line 1683
    check-cast v5, Lׅ/k10;

    .line 1684
    .line 1685
    iget v5, v5, Lׅ/k10;->y:I

    .line 1686
    .line 1687
    const v6, 0x7f020129

    .line 1688
    .line 1689
    .line 1690
    aput v6, v2, v5

    .line 1691
    .line 1692
    iget-object v2, v11, Lׅ/m10;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 1693
    .line 1694
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1695
    .line 1696
    .line 1697
    move-result-object v3

    .line 1698
    iget-object v5, v11, Lׅ/m10;->K:[Ljava/lang/String;

    .line 1699
    .line 1700
    iget-object v4, v4, Lׅ/s;->у:Ljava/lang/Object;

    .line 1701
    .line 1702
    check-cast v4, Lׅ/k10;

    .line 1703
    .line 1704
    iget v4, v4, Lׅ/k10;->y:I

    .line 1705
    .line 1706
    const v6, 0x7f080534

    .line 1707
    .line 1708
    .line 1709
    invoke-virtual {v2, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1710
    .line 1711
    .line 1712
    move-result-object v2

    .line 1713
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1714
    .line 1715
    .line 1716
    move-result-object v0

    .line 1717
    new-array v6, v7, [Ljava/lang/Object;

    .line 1718
    .line 1719
    const/16 v17, 0x0

    .line 1720
    .line 1721
    aput-object v2, v6, v17

    .line 1722
    .line 1723
    aput-object v0, v6, v9

    .line 1724
    .line 1725
    invoke-static {v3, v6}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1726
    .line 1727
    .line 1728
    move-result-object v0

    .line 1729
    aput-object v0, v5, v4

    .line 1730
    .line 1731
    iget-object v10, v11, Lׅ/yw1;->B:Lcom/maxmpz/widget/MsgBus;

    .line 1732
    .line 1733
    iget v13, v11, Lׅ/m10;->Р:I

    .line 1734
    .line 1735
    iget v14, v11, Lׅ/m10;->P:I

    .line 1736
    .line 1737
    const/4 v15, 0x0

    .line 1738
    const v12, 0x7f0d04ce

    .line 1739
    .line 1740
    .line 1741
    invoke-interface/range {v10 .. v15}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1742
    .line 1743
    .line 1744
    goto/16 :goto_17

    .line 1745
    .line 1746
    :pswitch_1a
    iget-object v2, v11, Lׅ/m10;->x:Lׅ/mx1;

    .line 1747
    .line 1748
    iget-object v4, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1749
    .line 1750
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1751
    .line 1752
    .line 1753
    move-result v2

    .line 1754
    if-eqz v2, :cond_36

    .line 1755
    .line 1756
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 1757
    .line 1758
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 1759
    .line 1760
    iget-object v4, v11, Lׅ/m10;->H:[I

    .line 1761
    .line 1762
    iget-object v5, v11, Lׅ/m10;->y:Lׅ/s;

    .line 1763
    .line 1764
    iget-object v6, v5, Lׅ/s;->А:Ljava/lang/Object;

    .line 1765
    .line 1766
    check-cast v6, Lׅ/k10;

    .line 1767
    .line 1768
    iget v8, v6, Lׅ/k10;->y:I

    .line 1769
    .line 1770
    iget v6, v6, Lׅ/k10;->А:I

    .line 1771
    .line 1772
    aput v6, v4, v8

    .line 1773
    .line 1774
    iget-object v6, v5, Lׅ/s;->X:Ljava/lang/Object;

    .line 1775
    .line 1776
    check-cast v6, Lׅ/k10;

    .line 1777
    .line 1778
    iget v8, v6, Lׅ/k10;->y:I

    .line 1779
    .line 1780
    iget v10, v6, Lׅ/k10;->А:I

    .line 1781
    .line 1782
    aput v10, v4, v8

    .line 1783
    .line 1784
    iget-object v4, v11, Lׅ/m10;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 1785
    .line 1786
    invoke-virtual {v4, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1787
    .line 1788
    .line 1789
    move-result-object v3

    .line 1790
    iget-object v8, v11, Lׅ/m10;->K:[Ljava/lang/String;

    .line 1791
    .line 1792
    iget-object v5, v5, Lׅ/s;->А:Ljava/lang/Object;

    .line 1793
    .line 1794
    check-cast v5, Lׅ/k10;

    .line 1795
    .line 1796
    iget v5, v5, Lׅ/k10;->y:I

    .line 1797
    .line 1798
    const v10, 0x7f08082e

    .line 1799
    .line 1800
    .line 1801
    invoke-virtual {v4, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1802
    .line 1803
    .line 1804
    move-result-object v12

    .line 1805
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1806
    .line 1807
    .line 1808
    move-result-object v2

    .line 1809
    new-array v13, v7, [Ljava/lang/Object;

    .line 1810
    .line 1811
    const/16 v17, 0x0

    .line 1812
    .line 1813
    aput-object v12, v13, v17

    .line 1814
    .line 1815
    aput-object v2, v13, v9

    .line 1816
    .line 1817
    invoke-static {v3, v13}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1818
    .line 1819
    .line 1820
    move-result-object v2

    .line 1821
    aput-object v2, v8, v5

    .line 1822
    .line 1823
    iget v2, v6, Lׅ/k10;->y:I

    .line 1824
    .line 1825
    invoke-virtual {v4, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1826
    .line 1827
    .line 1828
    move-result-object v4

    .line 1829
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1830
    .line 1831
    .line 1832
    move-result-object v0

    .line 1833
    new-array v5, v7, [Ljava/lang/Object;

    .line 1834
    .line 1835
    aput-object v4, v5, v17

    .line 1836
    .line 1837
    aput-object v0, v5, v9

    .line 1838
    .line 1839
    invoke-static {v3, v5}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1840
    .line 1841
    .line 1842
    move-result-object v0

    .line 1843
    aput-object v0, v8, v2

    .line 1844
    .line 1845
    iget-object v10, v11, Lׅ/yw1;->B:Lcom/maxmpz/widget/MsgBus;

    .line 1846
    .line 1847
    iget v13, v11, Lׅ/m10;->Р:I

    .line 1848
    .line 1849
    iget v14, v11, Lׅ/m10;->P:I

    .line 1850
    .line 1851
    const/4 v15, 0x0

    .line 1852
    const v12, 0x7f0d04ce

    .line 1853
    .line 1854
    .line 1855
    invoke-interface/range {v10 .. v15}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1856
    .line 1857
    .line 1858
    goto/16 :goto_17

    .line 1859
    .line 1860
    :pswitch_1b
    iget-object v2, v11, Lׅ/m10;->x:Lׅ/mx1;

    .line 1861
    .line 1862
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1863
    .line 1864
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1865
    .line 1866
    .line 1867
    move-result v2

    .line 1868
    if-eqz v2, :cond_36

    .line 1869
    .line 1870
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 1871
    .line 1872
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 1873
    .line 1874
    iget-object v3, v11, Lׅ/m10;->H:[I

    .line 1875
    .line 1876
    iget-object v4, v11, Lׅ/m10;->y:Lׅ/s;

    .line 1877
    .line 1878
    iget-object v5, v4, Lׅ/s;->K:Ljava/lang/Object;

    .line 1879
    .line 1880
    check-cast v5, Lׅ/k10;

    .line 1881
    .line 1882
    iget v6, v5, Lׅ/k10;->y:I

    .line 1883
    .line 1884
    iget v5, v5, Lׅ/k10;->А:I

    .line 1885
    .line 1886
    aput v5, v3, v6

    .line 1887
    .line 1888
    iget-object v4, v4, Lׅ/s;->Н:Ljava/lang/Object;

    .line 1889
    .line 1890
    check-cast v4, Lׅ/k10;

    .line 1891
    .line 1892
    iget v5, v4, Lׅ/k10;->y:I

    .line 1893
    .line 1894
    iget v7, v4, Lׅ/k10;->А:I

    .line 1895
    .line 1896
    aput v7, v3, v5

    .line 1897
    .line 1898
    iget-object v3, v11, Lׅ/m10;->K:[Ljava/lang/String;

    .line 1899
    .line 1900
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1901
    .line 1902
    .line 1903
    move-result-object v2

    .line 1904
    aput-object v2, v3, v6

    .line 1905
    .line 1906
    iget v2, v4, Lׅ/k10;->y:I

    .line 1907
    .line 1908
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1909
    .line 1910
    .line 1911
    move-result-object v0

    .line 1912
    aput-object v0, v3, v2

    .line 1913
    .line 1914
    iget-object v10, v11, Lׅ/yw1;->B:Lcom/maxmpz/widget/MsgBus;

    .line 1915
    .line 1916
    iget v13, v11, Lׅ/m10;->Р:I

    .line 1917
    .line 1918
    iget v14, v11, Lׅ/m10;->P:I

    .line 1919
    .line 1920
    const/4 v15, 0x0

    .line 1921
    const v12, 0x7f0d04ce

    .line 1922
    .line 1923
    .line 1924
    invoke-interface/range {v10 .. v15}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1925
    .line 1926
    .line 1927
    goto :goto_17

    .line 1928
    :pswitch_1c
    iget-object v2, v11, Lׅ/m10;->x:Lׅ/mx1;

    .line 1929
    .line 1930
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1931
    .line 1932
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1933
    .line 1934
    .line 1935
    move-result v2

    .line 1936
    if-eqz v2, :cond_36

    .line 1937
    .line 1938
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 1939
    .line 1940
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 1941
    .line 1942
    iput v2, v11, Lׅ/m10;->Р:I

    .line 1943
    .line 1944
    iput v0, v11, Lׅ/m10;->P:I

    .line 1945
    .line 1946
    iget-object v0, v11, Lׅ/m10;->H:[I

    .line 1947
    .line 1948
    iget-object v2, v11, Lׅ/m10;->y:Lׅ/s;

    .line 1949
    .line 1950
    iget-object v2, v2, Lׅ/s;->К:Ljava/lang/Object;

    .line 1951
    .line 1952
    check-cast v2, Lׅ/k10;

    .line 1953
    .line 1954
    iget v2, v2, Lׅ/k10;->y:I

    .line 1955
    .line 1956
    const v3, 0x7f0200a3

    .line 1957
    .line 1958
    .line 1959
    aput v3, v0, v2

    .line 1960
    .line 1961
    iget-object v0, v11, Lׅ/m10;->K:[Ljava/lang/String;

    .line 1962
    .line 1963
    invoke-virtual {v11}, Lׅ/m10;->В()Ljava/lang/String;

    .line 1964
    .line 1965
    .line 1966
    move-result-object v3

    .line 1967
    aput-object v3, v0, v2

    .line 1968
    .line 1969
    iget-object v10, v11, Lׅ/yw1;->B:Lcom/maxmpz/widget/MsgBus;

    .line 1970
    .line 1971
    iget v13, v11, Lׅ/m10;->Р:I

    .line 1972
    .line 1973
    iget v14, v11, Lׅ/m10;->P:I

    .line 1974
    .line 1975
    const/4 v15, 0x0

    .line 1976
    const v12, 0x7f0d04ce

    .line 1977
    .line 1978
    .line 1979
    invoke-interface/range {v10 .. v15}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1980
    .line 1981
    .line 1982
    goto :goto_17

    .line 1983
    :pswitch_1d
    iget-object v2, v11, Lׅ/m10;->x:Lׅ/mx1;

    .line 1984
    .line 1985
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1986
    .line 1987
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1988
    .line 1989
    .line 1990
    move-result v2

    .line 1991
    if-eqz v2, :cond_36

    .line 1992
    .line 1993
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 1994
    .line 1995
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 1996
    .line 1997
    iput v2, v11, Lׅ/m10;->Р:I

    .line 1998
    .line 1999
    iput v0, v11, Lׅ/m10;->P:I

    .line 2000
    .line 2001
    iget-object v0, v11, Lׅ/m10;->H:[I

    .line 2002
    .line 2003
    iget-object v2, v11, Lׅ/m10;->y:Lׅ/s;

    .line 2004
    .line 2005
    iget-object v2, v2, Lׅ/s;->К:Ljava/lang/Object;

    .line 2006
    .line 2007
    check-cast v2, Lׅ/k10;

    .line 2008
    .line 2009
    iget v2, v2, Lׅ/k10;->y:I

    .line 2010
    .line 2011
    iget v3, v11, Lׅ/m10;->р:I

    .line 2012
    .line 2013
    aput v3, v0, v2

    .line 2014
    .line 2015
    iget-object v0, v11, Lׅ/m10;->K:[Ljava/lang/String;

    .line 2016
    .line 2017
    invoke-virtual {v11}, Lׅ/m10;->В()Ljava/lang/String;

    .line 2018
    .line 2019
    .line 2020
    move-result-object v3

    .line 2021
    aput-object v3, v0, v2

    .line 2022
    .line 2023
    iget-object v10, v11, Lׅ/yw1;->B:Lcom/maxmpz/widget/MsgBus;

    .line 2024
    .line 2025
    iget v13, v11, Lׅ/m10;->Р:I

    .line 2026
    .line 2027
    iget v14, v11, Lׅ/m10;->P:I

    .line 2028
    .line 2029
    const/4 v15, 0x0

    .line 2030
    const v12, 0x7f0d04ce

    .line 2031
    .line 2032
    .line 2033
    invoke-interface/range {v10 .. v15}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 2034
    .line 2035
    .line 2036
    :cond_36
    :goto_17
    return-void

    .line 2037
    :pswitch_1e
    invoke-direct/range {p0 .. p1}, Lׅ/v8;->B(Landroid/os/Message;)V

    .line 2038
    .line 2039
    .line 2040
    return-void

    .line 2041
    :pswitch_1f
    invoke-direct/range {p0 .. p1}, Lׅ/v8;->В(Landroid/os/Message;)V

    .line 2042
    .line 2043
    .line 2044
    return-void

    .line 2045
    :pswitch_20
    iget v2, v0, Landroid/os/Message;->what:I

    .line 2046
    .line 2047
    packed-switch v2, :pswitch_data_3

    .line 2048
    .line 2049
    .line 2050
    goto/16 :goto_20

    .line 2051
    .line 2052
    :pswitch_21
    iget-object v2, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 2053
    .line 2054
    check-cast v2, Lׅ/t11;

    .line 2055
    .line 2056
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2057
    .line 2058
    const-string v3, "null cannot be cast to non-null type com.maxmpz.audioplayer.equalizer.BaseDSPIController.ResetupParams"

    .line 2059
    .line 2060
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2061
    .line 2062
    .line 2063
    check-cast v0, Lׅ/zc;

    .line 2064
    .line 2065
    iget-object v3, v2, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2066
    .line 2067
    monitor-enter v3

    .line 2068
    :try_start_8
    invoke-virtual {v2}, Lׅ/t11;->E()V

    .line 2069
    .line 2070
    .line 2071
    iget-object v4, v2, Lׅ/t11;->P:Lׅ/hq;

    .line 2072
    .line 2073
    iget v5, v0, Lׅ/zc;->В:I

    .line 2074
    .line 2075
    iget v6, v0, Lׅ/zc;->B:I

    .line 2076
    .line 2077
    iget v0, v0, Lׅ/zc;->А:I

    .line 2078
    .line 2079
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2080
    .line 2081
    .line 2082
    const/16 v7, 0x20

    .line 2083
    .line 2084
    const/4 v8, 0x5

    .line 2085
    invoke-static {v5, v8, v7}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 2086
    .line 2087
    .line 2088
    move-result v7

    .line 2089
    if-lez v6, :cond_37

    .line 2090
    .line 2091
    const/16 v10, 0x190

    .line 2092
    .line 2093
    invoke-static {v6, v8, v10}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 2094
    .line 2095
    .line 2096
    move-result v8

    .line 2097
    goto :goto_18

    .line 2098
    :cond_37
    const/4 v8, 0x0

    .line 2099
    :goto_18
    if-lez v0, :cond_38

    .line 2100
    .line 2101
    const/16 v10, 0x2710

    .line 2102
    .line 2103
    const/16 v11, 0x5dc0

    .line 2104
    .line 2105
    invoke-static {v0, v10, v11}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 2106
    .line 2107
    .line 2108
    move-result v10

    .line 2109
    goto :goto_19

    .line 2110
    :cond_38
    const/4 v10, 0x0

    .line 2111
    :goto_19
    iget v11, v4, Lׅ/iq;->В:I

    .line 2112
    .line 2113
    if-ne v7, v11, :cond_3a

    .line 2114
    .line 2115
    iget v7, v4, Lׅ/iq;->B:I

    .line 2116
    .line 2117
    if-ne v8, v7, :cond_3a

    .line 2118
    .line 2119
    iget v7, v4, Lׅ/iq;->А:I

    .line 2120
    .line 2121
    if-eq v10, v7, :cond_39

    .line 2122
    .line 2123
    goto :goto_1a

    .line 2124
    :cond_39
    const/4 v7, 0x0

    .line 2125
    goto :goto_1b

    .line 2126
    :cond_3a
    :goto_1a
    const/4 v7, 0x1

    .line 2127
    :goto_1b
    if-eqz v7, :cond_3b

    .line 2128
    .line 2129
    iput v5, v4, Lׅ/iq;->В:I

    .line 2130
    .line 2131
    iput v6, v4, Lׅ/iq;->B:I

    .line 2132
    .line 2133
    iput v0, v4, Lׅ/iq;->А:I

    .line 2134
    .line 2135
    invoke-virtual {v4}, Lׅ/iq;->К()Z

    .line 2136
    .line 2137
    .line 2138
    move-result v0

    .line 2139
    if-nez v0, :cond_3b

    .line 2140
    .line 2141
    iget v0, v4, Lׅ/iq;->В:I

    .line 2142
    .line 2143
    iget v5, v4, Lׅ/iq;->B:I

    .line 2144
    .line 2145
    iget v6, v4, Lׅ/iq;->А:I

    .line 2146
    .line 2147
    const/4 v7, 0x0

    .line 2148
    invoke-virtual {v4, v0, v5, v6, v7}, Lׅ/iq;->А(IIIZ)[Lcom/maxmpz/dsp/data/Band;

    .line 2149
    .line 2150
    .line 2151
    move-result-object v0

    .line 2152
    invoke-virtual {v4, v9, v0}, Lׅ/iq;->Н(Z[Lcom/maxmpz/dsp/data/Band;)Z

    .line 2153
    .line 2154
    .line 2155
    move-result v8

    .line 2156
    goto :goto_1c

    .line 2157
    :cond_3b
    const/4 v8, 0x0

    .line 2158
    :goto_1c
    if-eqz v8, :cond_3c

    .line 2159
    .line 2160
    iget-object v9, v2, Lׅ/t11;->Р:Lׅ/s;

    .line 2161
    .line 2162
    iget-object v0, v9, Lׅ/s;->К:Ljava/lang/Object;

    .line 2163
    .line 2164
    check-cast v0, Lׅ/oq;

    .line 2165
    .line 2166
    iget v14, v0, Lׅ/oq;->К:I

    .line 2167
    .line 2168
    iget-object v15, v0, Lׅ/oq;->K:Ljava/lang/String;

    .line 2169
    .line 2170
    const-wide/16 v16, 0x0

    .line 2171
    .line 2172
    const/16 v18, 0x0

    .line 2173
    .line 2174
    const/16 v19, 0x1

    .line 2175
    .line 2176
    const/4 v10, 0x1

    .line 2177
    const/4 v11, 0x1

    .line 2178
    const-wide/16 v12, 0x0

    .line 2179
    .line 2180
    invoke-virtual/range {v9 .. v19}, Lׅ/s;->o(ZZJILjava/lang/String;JZZ)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 2181
    .line 2182
    .line 2183
    goto :goto_1d

    .line 2184
    :catchall_6
    move-exception v0

    .line 2185
    goto :goto_1e

    .line 2186
    :cond_3c
    :goto_1d
    monitor-exit v3

    .line 2187
    goto :goto_20

    .line 2188
    :goto_1e
    monitor-exit v3

    .line 2189
    throw v0

    .line 2190
    :pswitch_22
    iget-object v2, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 2191
    .line 2192
    check-cast v2, Lׅ/t11;

    .line 2193
    .line 2194
    iget v3, v0, Landroid/os/Message;->arg1:I

    .line 2195
    .line 2196
    if-ne v3, v9, :cond_3d

    .line 2197
    .line 2198
    const/4 v8, 0x1

    .line 2199
    goto :goto_1f

    .line 2200
    :cond_3d
    const/4 v8, 0x0

    .line 2201
    :goto_1f
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2202
    .line 2203
    const-string v3, "null cannot be cast to non-null type kotlin.LongArray"

    .line 2204
    .line 2205
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2206
    .line 2207
    .line 2208
    check-cast v0, [J

    .line 2209
    .line 2210
    invoke-virtual {v2, v8, v0}, Lׅ/t11;->o(Z[J)V

    .line 2211
    .line 2212
    .line 2213
    goto :goto_20

    .line 2214
    :pswitch_23
    iget-object v2, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 2215
    .line 2216
    check-cast v2, Lׅ/t11;

    .line 2217
    .line 2218
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2219
    .line 2220
    const-string v3, "null cannot be cast to non-null type kotlin.LongArray"

    .line 2221
    .line 2222
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2223
    .line 2224
    .line 2225
    check-cast v0, [J

    .line 2226
    .line 2227
    invoke-virtual {v2, v0}, Lׅ/t11;->O([J)V

    .line 2228
    .line 2229
    .line 2230
    goto :goto_20

    .line 2231
    :pswitch_24
    iget-object v0, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 2232
    .line 2233
    check-cast v0, Lׅ/t11;

    .line 2234
    .line 2235
    invoke-virtual {v0}, Lׅ/t11;->p()V

    .line 2236
    .line 2237
    .line 2238
    goto :goto_20

    .line 2239
    :pswitch_25
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2240
    .line 2241
    instance-of v2, v0, [I

    .line 2242
    .line 2243
    if-eqz v2, :cond_3e

    .line 2244
    .line 2245
    iget-object v2, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 2246
    .line 2247
    check-cast v2, Lׅ/t11;

    .line 2248
    .line 2249
    check-cast v0, [I

    .line 2250
    .line 2251
    invoke-virtual {v2, v0}, Lׅ/t11;->C([I)V

    .line 2252
    .line 2253
    .line 2254
    goto :goto_20

    .line 2255
    :pswitch_26
    iget-object v0, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 2256
    .line 2257
    check-cast v0, Lׅ/t11;

    .line 2258
    .line 2259
    iget-object v2, v0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 2260
    .line 2261
    iget-boolean v3, v0, Lׅ/t11;->b:Z

    .line 2262
    .line 2263
    iget-boolean v4, v0, Lׅ/t11;->d:Z

    .line 2264
    .line 2265
    const v5, 0x7f0d00f3

    .line 2266
    .line 2267
    .line 2268
    invoke-interface {v2, v5, v3, v4, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2269
    .line 2270
    .line 2271
    const/4 v3, 0x0

    .line 2272
    iput-boolean v3, v0, Lׅ/t11;->b:Z

    .line 2273
    .line 2274
    iput-boolean v3, v0, Lׅ/t11;->d:Z

    .line 2275
    .line 2276
    goto :goto_20

    .line 2277
    :pswitch_27
    iget-object v0, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 2278
    .line 2279
    check-cast v0, Lׅ/t11;

    .line 2280
    .line 2281
    invoke-virtual {v0}, Lׅ/t11;->С()V

    .line 2282
    .line 2283
    .line 2284
    :cond_3e
    :goto_20
    return-void

    .line 2285
    :pswitch_28
    iget-object v2, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 2286
    .line 2287
    check-cast v2, Landroid/os/Handler;

    .line 2288
    .line 2289
    invoke-virtual {v0, v2}, Landroid/os/Message;->setTarget(Landroid/os/Handler;)V

    .line 2290
    .line 2291
    .line 2292
    :try_start_9
    invoke-virtual {v2, v0}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 2293
    .line 2294
    .line 2295
    goto :goto_21

    .line 2296
    :catchall_7
    move-exception v0

    .line 2297
    const-string v2, "AudioPortEventHandlerPatcher"

    .line 2298
    .line 2299
    const-string v3, ""

    .line 2300
    .line 2301
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 2302
    .line 2303
    .line 2304
    :goto_21
    return-void

    .line 2305
    :pswitch_29
    iget v2, v0, Landroid/os/Message;->what:I

    .line 2306
    .line 2307
    if-ne v2, v9, :cond_45

    .line 2308
    .line 2309
    iget-object v2, v1, Lׅ/v8;->B:Ljava/lang/Object;

    .line 2310
    .line 2311
    check-cast v2, Lׅ/w8;

    .line 2312
    .line 2313
    iget v3, v0, Landroid/os/Message;->arg1:I

    .line 2314
    .line 2315
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2316
    .line 2317
    const-string v4, "null cannot be cast to non-null type kotlin.String"

    .line 2318
    .line 2319
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2320
    .line 2321
    .line 2322
    check-cast v0, Ljava/lang/String;

    .line 2323
    .line 2324
    invoke-virtual {v2, v0}, Lׅ/w8;->B(Ljava/lang/String;)Z

    .line 2325
    .line 2326
    .line 2327
    move-result v4

    .line 2328
    if-eqz v4, :cond_3f

    .line 2329
    .line 2330
    goto :goto_26

    .line 2331
    :cond_3f
    and-int/lit8 v4, v3, 0x1

    .line 2332
    .line 2333
    if-eqz v4, :cond_40

    .line 2334
    .line 2335
    const/16 v21, 0x1

    .line 2336
    .line 2337
    goto :goto_22

    .line 2338
    :cond_40
    const/16 v21, 0x0

    .line 2339
    .line 2340
    :goto_22
    and-int/lit8 v4, v3, 0x2

    .line 2341
    .line 2342
    if-eqz v4, :cond_41

    .line 2343
    .line 2344
    const/16 v20, 0x1

    .line 2345
    .line 2346
    goto :goto_23

    .line 2347
    :cond_41
    const/16 v20, 0x0

    .line 2348
    .line 2349
    :goto_23
    and-int/lit8 v4, v3, 0x4

    .line 2350
    .line 2351
    if-eqz v4, :cond_42

    .line 2352
    .line 2353
    const/16 v22, 0x1

    .line 2354
    .line 2355
    goto :goto_24

    .line 2356
    :cond_42
    const/16 v22, 0x0

    .line 2357
    .line 2358
    :goto_24
    and-int/lit8 v4, v3, 0x10

    .line 2359
    .line 2360
    if-nez v4, :cond_43

    .line 2361
    .line 2362
    sget-object v4, Lׅ/p20;->U0:Lׅ/mt1;

    .line 2363
    .line 2364
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 2365
    .line 2366
    if-eqz v4, :cond_43

    .line 2367
    .line 2368
    const/16 v27, 0x1

    .line 2369
    .line 2370
    goto :goto_25

    .line 2371
    :cond_43
    const/16 v27, 0x0

    .line 2372
    .line 2373
    :goto_25
    and-int/2addr v3, v5

    .line 2374
    if-eqz v3, :cond_44

    .line 2375
    .line 2376
    const/4 v3, 0x0

    .line 2377
    iput v3, v2, Lׅ/w8;->А:I

    .line 2378
    .line 2379
    :cond_44
    sget-boolean v3, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 2380
    .line 2381
    iget-object v2, v2, Lׅ/w8;->В:Lcom/maxmpz/audioplayer/Application;

    .line 2382
    .line 2383
    const/16 v25, 0x0

    .line 2384
    .line 2385
    const/16 v26, 0x0

    .line 2386
    .line 2387
    const/16 v23, 0x0

    .line 2388
    .line 2389
    const/16 v24, 0x0

    .line 2390
    .line 2391
    move-object/from16 v19, v0

    .line 2392
    .line 2393
    move-object/from16 v18, v2

    .line 2394
    .line 2395
    invoke-static/range {v18 .. v27}, Lׅ/gb0;->x(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 2396
    .line 2397
    .line 2398
    :cond_45
    :goto_26
    return-void

    .line 2399
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_29
        :pswitch_28
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_16
        :pswitch_0
        :pswitch_15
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
    .end packed-switch

    .line 2400
    .line 2401
    .line 2402
    .line 2403
    .line 2404
    .line 2405
    .line 2406
    .line 2407
    .line 2408
    .line 2409
    .line 2410
    .line 2411
    .line 2412
    .line 2413
    .line 2414
    .line 2415
    .line 2416
    .line 2417
    .line 2418
    .line 2419
    .line 2420
    .line 2421
    .line 2422
    .line 2423
    .line 2424
    .line 2425
    .line 2426
    .line 2427
    .line 2428
    .line 2429
    .line 2430
    .line 2431
    .line 2432
    .line 2433
    .line 2434
    .line 2435
    .line 2436
    .line 2437
    .line 2438
    .line 2439
    .line 2440
    .line 2441
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
    .end packed-switch

    .line 2442
    .line 2443
    .line 2444
    .line 2445
    .line 2446
    .line 2447
    .line 2448
    .line 2449
    .line 2450
    .line 2451
    .line 2452
    .line 2453
    .line 2454
    .line 2455
    .line 2456
    .line 2457
    .line 2458
    .line 2459
    .line 2460
    .line 2461
    .line 2462
    .line 2463
    :pswitch_data_2
    .packed-switch 0x1
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
    .end packed-switch

    .line 2464
    .line 2465
    .line 2466
    .line 2467
    .line 2468
    .line 2469
    .line 2470
    .line 2471
    .line 2472
    .line 2473
    .line 2474
    .line 2475
    .line 2476
    .line 2477
    .line 2478
    .line 2479
    .line 2480
    .line 2481
    :pswitch_data_3
    .packed-switch 0x1
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
    .end packed-switch
.end method

.method public sendMessageAtTime(Landroid/os/Message;J)Z
    .locals 3

    .line 1
    iget v0, p0, Lׅ/v8;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Landroid/os/Handler;->sendMessageAtTime(Landroid/os/Message;J)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :pswitch_0
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-class v1, Lׅ/vp0;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 22
    .line 23
    .line 24
    const-string v1, "data_calling_uid"

    .line 25
    .line 26
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Landroid/os/Binder;->getCallingPid()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const-string v2, "data_calling_pid"

    .line 38
    .line 39
    if-lez v1, :cond_0

    .line 40
    .line 41
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_1

    .line 50
    .line 51
    const/4 v1, -0x1

    .line 52
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 53
    .line 54
    .line 55
    :cond_1
    :goto_0
    invoke-super {p0, p1, p2, p3}, Landroid/os/Handler;->sendMessageAtTime(Landroid/os/Message;J)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    return p1

    .line 60
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_0
    .end packed-switch
.end method
