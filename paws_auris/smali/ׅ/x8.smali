.class public final Lׅ/x8;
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

    iput v0, p0, Lׅ/x8;->В:I

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Looper;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p3, p0, Lׅ/x8;->В:I

    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p2, p0, Lׅ/x8;->B:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Landroid/os/Looper;I)V
    .locals 0

    .line 3
    iput p3, p0, Lׅ/x8;->В:I

    iput-object p1, p0, Lׅ/x8;->B:Ljava/lang/Object;

    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-void
.end method

.method public constructor <init>(Lׅ/fs0;)V
    .locals 1

    const/16 v0, 0xb

    iput v0, p0, Lׅ/x8;->В:I

    .line 7
    iput-object p1, p0, Lׅ/x8;->B:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method

.method public constructor <init>(Lׅ/lr0;)V
    .locals 1

    const/16 v0, 0x9

    iput v0, p0, Lׅ/x8;->В:I

    .line 5
    iput-object p1, p0, Lׅ/x8;->B:Ljava/lang/Object;

    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-void
.end method

.method public constructor <init>(Lׅ/u21;Landroid/os/Looper;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lׅ/x8;->В:I

    .line 4
    iput-object p1, p0, Lׅ/x8;->B:Ljava/lang/Object;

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
    iget-object v2, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Lׅ/hs;

    .line 8
    .line 9
    iget-object v3, v2, Lׅ/hs;->x:Lׅ/mg1;

    .line 10
    .line 11
    iget-object v5, v2, Lׅ/hs;->X:Lcom/auris/audioplayer/rest/RestProvider;

    .line 12
    .line 13
    iget-object v10, v2, Lׅ/hs;->K:Landroid/content/Context;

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
    sget-object v2, Lׅ/hv0;->A:Lׅ/hv0;

    .line 51
    .line 52
    sget-object v2, Lׅ/mi1;->В:Landroid/net/Uri;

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
    invoke-virtual {v5, v2, v3, v4, v0}, Lcom/auris/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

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
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 86
    .line 87
    invoke-virtual {v2, v0}, Lׅ/hs;->p(Ljava/lang/Object;)Lcom/auris/widget/player/data/IdAndPath;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    if-eqz v0, :cond_a4

    .line 92
    .line 93
    iget-object v2, v0, Lcom/auris/widget/player/data/IdAndPath;->A:Ljava/lang/String;

    .line 94
    .line 95
    invoke-static {v2}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-eqz v3, :cond_2

    .line 100
    .line 101
    invoke-static {v2}, Lׅ/rl1;->c(Ljava/lang/String;)Z

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    if-eqz v3, :cond_2

    .line 106
    .line 107
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 108
    .line 109
    .line 110
    move-result-object v11

    .line 111
    :cond_2
    move-object/from16 v17, v11

    .line 112
    .line 113
    move-object v2, v10

    .line 114
    check-cast v2, Lcom/auris/widget/StateBus;

    .line 115
    .line 116
    invoke-interface {v2, v8}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    check-cast v2, Landroid/app/Activity;

    .line 121
    .line 122
    if-eqz v2, :cond_3

    .line 123
    .line 124
    move-object v12, v2

    .line 125
    goto :goto_0

    .line 126
    :cond_3
    move-object v12, v10

    .line 127
    :goto_0
    const/4 v15, 0x1

    .line 128
    const/16 v18, 0x0

    .line 129
    .line 130
    const-string v13, "dialogs.InfoActivity"

    .line 131
    .line 132
    const/4 v14, 0x0

    .line 133
    move-object/from16 v16, v0

    .line 134
    .line 135
    invoke-static/range {v12 .. v18}, Lcom/auris/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :cond_4
    const v6, 0x7f0d005f

    .line 140
    .line 141
    .line 142
    const/4 v14, 0x0

    .line 143
    if-ne v4, v6, :cond_6

    .line 144
    .line 145
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 146
    .line 147
    invoke-virtual {v2, v0}, Lׅ/hs;->p(Ljava/lang/Object;)Lcom/auris/widget/player/data/IdAndPath;

    .line 148
    .line 149
    .line 150
    move-result-object v16

    .line 151
    if-eqz v16, :cond_a4

    .line 152
    .line 153
    move-object v0, v10

    .line 154
    check-cast v0, Lcom/auris/widget/StateBus;

    .line 155
    .line 156
    invoke-interface {v0, v8}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    check-cast v0, Landroid/app/Activity;

    .line 161
    .line 162
    if-eqz v0, :cond_5

    .line 163
    .line 164
    move-object v12, v0

    .line 165
    goto :goto_1

    .line 166
    :cond_5
    move-object v12, v10

    .line 167
    :goto_1
    const/16 v17, 0x0

    .line 168
    .line 169
    const/16 v18, 0x0

    .line 170
    .line 171
    const-string v13, "dialogs.EditTagActivity"

    .line 172
    .line 173
    const/4 v15, 0x0

    .line 174
    invoke-static/range {v12 .. v18}, Lcom/auris/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 175
    .line 176
    .line 177
    return-void

    .line 178
    :cond_6
    const v6, 0x7f0d0060

    .line 179
    .line 180
    .line 181
    if-ne v4, v6, :cond_8

    .line 182
    .line 183
    iget v3, v0, Landroid/os/Message;->arg1:I

    .line 184
    .line 185
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 186
    .line 187
    invoke-virtual {v2, v0}, Lׅ/hs;->p(Ljava/lang/Object;)Lcom/auris/widget/player/data/IdAndPath;

    .line 188
    .line 189
    .line 190
    move-result-object v19

    .line 191
    if-eqz v19, :cond_a4

    .line 192
    .line 193
    move-object v0, v10

    .line 194
    check-cast v0, Lcom/auris/widget/StateBus;

    .line 195
    .line 196
    invoke-interface {v0, v8}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    check-cast v0, Landroid/app/Activity;

    .line 201
    .line 202
    if-eqz v0, :cond_7

    .line 203
    .line 204
    move-object v15, v0

    .line 205
    goto :goto_2

    .line 206
    :cond_7
    move-object v15, v10

    .line 207
    :goto_2
    const/16 v20, 0x0

    .line 208
    .line 209
    const/16 v21, 0x0

    .line 210
    .line 211
    const-string v16, "dialogs.LyricsActivity"

    .line 212
    .line 213
    const/16 v18, 0x0

    .line 214
    .line 215
    move/from16 v17, v3

    .line 216
    .line 217
    invoke-static/range {v15 .. v21}, Lcom/auris/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 218
    .line 219
    .line 220
    return-void

    .line 221
    :cond_8
    const v6, 0x7f0d0062

    .line 222
    .line 223
    .line 224
    if-ne v4, v6, :cond_9

    .line 225
    .line 226
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 227
    .line 228
    instance-of v3, v0, Landroid/net/Uri;

    .line 229
    .line 230
    if-eqz v3, :cond_a4

    .line 231
    .line 232
    iget-object v15, v2, Lׅ/hs;->K:Landroid/content/Context;

    .line 233
    .line 234
    move-object/from16 v20, v0

    .line 235
    .line 236
    check-cast v20, Landroid/net/Uri;

    .line 237
    .line 238
    const/16 v21, 0x0

    .line 239
    .line 240
    const-string v16, "dialogs.SelectAlbumArtActivity"

    .line 241
    .line 242
    const/16 v17, 0x0

    .line 243
    .line 244
    const/16 v18, 0x0

    .line 245
    .line 246
    move-object/from16 v19, v0

    .line 247
    .line 248
    invoke-static/range {v15 .. v21}, Lcom/auris/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 249
    .line 250
    .line 251
    return-void

    .line 252
    :cond_9
    const v6, 0x7f0d0064

    .line 253
    .line 254
    .line 255
    const v8, 0x7f0d015c

    .line 256
    .line 257
    .line 258
    if-ne v4, v6, :cond_a

    .line 259
    .line 260
    new-instance v0, Landroid/content/ContentValues;

    .line 261
    .line 262
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 263
    .line 264
    .line 265
    const-string v2, "aa_status"

    .line 266
    .line 267
    const-string v4, "aa_status=0"

    .line 268
    .line 269
    invoke-virtual {v0, v2, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v3}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    invoke-virtual {v2}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    const-string v4, "aa_status=2"

    .line 281
    .line 282
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/auris/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 283
    .line 284
    .line 285
    invoke-virtual {v3}, Lׅ/mg1;->getAlbums()Lׅ/se1;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    invoke-virtual {v2}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 290
    .line 291
    .line 292
    move-result-object v2

    .line 293
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/auris/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 294
    .line 295
    .line 296
    invoke-virtual {v3}, Lׅ/mg1;->getArtists()Lׅ/ze1;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    invoke-virtual {v2}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 301
    .line 302
    .line 303
    move-result-object v2

    .line 304
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/auris/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 305
    .line 306
    .line 307
    invoke-virtual {v3}, Lׅ/mg1;->getAlbumArtists()Lׅ/le1;

    .line 308
    .line 309
    .line 310
    move-result-object v2

    .line 311
    invoke-virtual {v2}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 312
    .line 313
    .line 314
    move-result-object v2

    .line 315
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/auris/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 316
    .line 317
    .line 318
    invoke-virtual {v3}, Lׅ/mg1;->getAlbumsByArtist()Lׅ/ue1;

    .line 319
    .line 320
    .line 321
    move-result-object v2

    .line 322
    invoke-virtual {v2}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/auris/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 327
    .line 328
    .line 329
    invoke-virtual {v3}, Lׅ/mg1;->getGenres()Lׅ/eg1;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    invoke-virtual {v2}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/auris/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 338
    .line 339
    .line 340
    invoke-virtual {v3}, Lׅ/mg1;->getYears()Lׅ/vj1;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    invoke-virtual {v2}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/auris/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 349
    .line 350
    .line 351
    invoke-virtual {v3}, Lׅ/mg1;->getComposers()Lׅ/hf1;

    .line 352
    .line 353
    .line 354
    move-result-object v2

    .line 355
    invoke-virtual {v2}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 356
    .line 357
    .line 358
    move-result-object v2

    .line 359
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/auris/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 360
    .line 361
    .line 362
    invoke-virtual {v3}, Lׅ/mg1;->getFolders()Lׅ/yf1;

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    invoke-virtual {v2}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 367
    .line 368
    .line 369
    move-result-object v2

    .line 370
    invoke-virtual {v5, v2, v0, v4, v11}, Lcom/auris/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 371
    .line 372
    .line 373
    invoke-static {v10, v8}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    const v2, 0x7f0d003c

    .line 378
    .line 379
    .line 380
    invoke-interface {v0, v2, v14, v14, v11}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 381
    .line 382
    .line 383
    return-void

    .line 384
    :cond_a
    const v6, 0x7f0d0022

    .line 385
    .line 386
    .line 387
    const/4 v12, 0x0

    .line 388
    const v15, 0x7f0d0049

    .line 389
    .line 390
    .line 391
    const v13, 0x7f0d015b

    .line 392
    .line 393
    .line 394
    if-ne v4, v6, :cond_15

    .line 395
    .line 396
    iget v4, v0, Landroid/os/Message;->arg1:I

    .line 397
    .line 398
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 399
    .line 400
    instance-of v6, v0, Ljava/lang/Long;

    .line 401
    .line 402
    if-nez v6, :cond_c

    .line 403
    .line 404
    invoke-virtual {v2, v0}, Lׅ/hs;->p(Ljava/lang/Object;)Lcom/auris/widget/player/data/IdAndPath;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    if-nez v0, :cond_b

    .line 409
    .line 410
    goto/16 :goto_2e

    .line 411
    .line 412
    :cond_b
    move-object/from16 v18, v10

    .line 413
    .line 414
    iget-wide v9, v0, Lcom/auris/widget/player/data/IdAndPath;->B:J

    .line 415
    .line 416
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 417
    .line 418
    .line 419
    move-result-object v0

    .line 420
    goto :goto_3

    .line 421
    :cond_c
    move-object/from16 v18, v10

    .line 422
    .line 423
    :goto_3
    move-object v8, v0

    .line 424
    check-cast v8, Ljava/lang/Long;

    .line 425
    .line 426
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 427
    .line 428
    .line 429
    move-result-wide v8

    .line 430
    const-wide/16 v19, -0x2

    .line 431
    .line 432
    cmp-long v10, v8, v19

    .line 433
    .line 434
    if-nez v10, :cond_d

    .line 435
    .line 436
    goto/16 :goto_2e

    .line 437
    .line 438
    :cond_d
    invoke-virtual {v3}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 439
    .line 440
    .line 441
    move-result-object v8

    .line 442
    invoke-virtual {v8}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 443
    .line 444
    .line 445
    move-result-object v8

    .line 446
    invoke-virtual {v8}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 447
    .line 448
    .line 449
    move-result-object v8

    .line 450
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v9

    .line 454
    invoke-virtual {v8, v9}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 455
    .line 456
    .line 457
    move-result-object v8

    .line 458
    invoke-virtual {v8}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 459
    .line 460
    .line 461
    move-result-object v20

    .line 462
    iget-object v2, v2, Lׅ/hs;->X:Lcom/auris/audioplayer/rest/RestProvider;

    .line 463
    .line 464
    filled-new-array {v7}, [Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v21

    .line 468
    const/16 v24, 0x0

    .line 469
    .line 470
    const/16 v25, 0x0

    .line 471
    .line 472
    const/16 v22, 0x0

    .line 473
    .line 474
    const/16 v23, 0x0

    .line 475
    .line 476
    move-object/from16 v19, v2

    .line 477
    .line 478
    invoke-virtual/range {v19 .. v25}, Lcom/auris/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 479
    .line 480
    .line 481
    move-result-object v2

    .line 482
    move-object/from16 v8, v20

    .line 483
    .line 484
    if-eqz v2, :cond_f

    .line 485
    .line 486
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 487
    .line 488
    .line 489
    move-result v9

    .line 490
    if-eqz v9, :cond_e

    .line 491
    .line 492
    invoke-interface {v2, v14}, Landroid/database/Cursor;->getInt(I)I

    .line 493
    .line 494
    .line 495
    move-result v9

    .line 496
    goto :goto_4

    .line 497
    :cond_e
    const/4 v9, 0x0

    .line 498
    :goto_4
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 499
    .line 500
    .line 501
    goto :goto_5

    .line 502
    :cond_f
    const/4 v9, 0x0

    .line 503
    :goto_5
    if-eq v4, v9, :cond_a4

    .line 504
    .line 505
    new-instance v2, Landroid/content/ContentValues;

    .line 506
    .line 507
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 508
    .line 509
    .line 510
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 511
    .line 512
    .line 513
    move-result-object v10

    .line 514
    invoke-virtual {v2, v7, v10}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 515
    .line 516
    .line 517
    invoke-virtual {v5, v8, v2, v11, v11}, Lcom/auris/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 518
    .line 519
    .line 520
    move-result v2

    .line 521
    if-lez v2, :cond_a4

    .line 522
    .line 523
    move-object/from16 v10, v18

    .line 524
    .line 525
    invoke-static {v10, v13}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 526
    .line 527
    .line 528
    move-result-object v2

    .line 529
    const v5, 0x7f0d022f

    .line 530
    .line 531
    .line 532
    invoke-interface {v2, v5, v4, v9, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 533
    .line 534
    .line 535
    sget v0, Lׅ/wi1;->Н:I

    .line 536
    .line 537
    const/4 v6, 0x1

    .line 538
    if-ne v4, v6, :cond_10

    .line 539
    .line 540
    const/4 v0, -0x1

    .line 541
    goto :goto_6

    .line 542
    :cond_10
    if-le v4, v6, :cond_11

    .line 543
    .line 544
    const/4 v0, 0x1

    .line 545
    goto :goto_6

    .line 546
    :cond_11
    const/4 v0, 0x0

    .line 547
    :goto_6
    if-ne v9, v6, :cond_12

    .line 548
    .line 549
    const/4 v9, -0x1

    .line 550
    goto :goto_7

    .line 551
    :cond_12
    if-le v9, v6, :cond_13

    .line 552
    .line 553
    const/4 v9, 0x1

    .line 554
    goto :goto_7

    .line 555
    :cond_13
    const/4 v9, 0x0

    .line 556
    :goto_7
    if-eq v0, v9, :cond_14

    .line 557
    .line 558
    const/16 v0, 0x8

    .line 559
    .line 560
    goto :goto_8

    .line 561
    :cond_14
    const/4 v0, 0x0

    .line 562
    :goto_8
    invoke-static {v10, v13}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 563
    .line 564
    .line 565
    move-result-object v2

    .line 566
    invoke-virtual {v3}, Lׅ/mg1;->getTopRated()Lׅ/sj1;

    .line 567
    .line 568
    .line 569
    move-result-object v3

    .line 570
    invoke-interface {v2, v15, v0, v14, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 571
    .line 572
    .line 573
    return-void

    .line 574
    :cond_15
    const v7, 0x7f0d0065

    .line 575
    .line 576
    .line 577
    const-string v9, "_id"

    .line 578
    .line 579
    const/16 v6, 0x20

    .line 580
    .line 581
    if-ne v4, v7, :cond_17

    .line 582
    .line 583
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 584
    .line 585
    instance-of v2, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 586
    .line 587
    if-eqz v2, :cond_a4

    .line 588
    .line 589
    check-cast v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 590
    .line 591
    iget-object v2, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 592
    .line 593
    iget-object v4, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 594
    .line 595
    invoke-virtual {v3, v4}, Lׅ/mg1;->X(Landroid/net/Uri;)Lׅ/lf1;

    .line 596
    .line 597
    .line 598
    move-result-object v3

    .line 599
    new-instance v7, Ljava/lang/StringBuilder;

    .line 600
    .line 601
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 602
    .line 603
    .line 604
    iget-object v8, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->A:[J

    .line 605
    .line 606
    array-length v12, v8

    .line 607
    invoke-static {v7, v9, v8, v14, v12}, Lׅ/l2;->А(Ljava/lang/StringBuilder;Ljava/lang/String;[JII)Z

    .line 608
    .line 609
    .line 610
    move-result v8

    .line 611
    if-eqz v8, :cond_a4

    .line 612
    .line 613
    if-eqz v3, :cond_a4

    .line 614
    .line 615
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->length()I

    .line 616
    .line 617
    .line 618
    move-result v8

    .line 619
    if-lez v8, :cond_a4

    .line 620
    .line 621
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object v7

    .line 625
    invoke-virtual {v5, v4, v7, v11}, Lcom/auris/audioplayer/rest/RestProvider;->delete(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I

    .line 626
    .line 627
    .line 628
    move-result v4

    .line 629
    iget-object v5, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->K:Lׅ/g12;

    .line 630
    .line 631
    if-eqz v5, :cond_16

    .line 632
    .line 633
    invoke-virtual {v5, v10, v0, v4}, Lׅ/g12;->X(Landroid/content/Context;Lcom/auris/audioplayer/rest/library/UriAndIds;I)V

    .line 634
    .line 635
    .line 636
    :cond_16
    const-string v0, "arg1"

    .line 637
    .line 638
    invoke-virtual {v2, v0, v14}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 639
    .line 640
    .line 641
    move-result v0

    .line 642
    or-int/2addr v0, v6

    .line 643
    const-string v4, "arg2"

    .line 644
    .line 645
    invoke-virtual {v2, v4, v14}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 646
    .line 647
    .line 648
    move-result v2

    .line 649
    invoke-static {v10, v13}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 650
    .line 651
    .line 652
    move-result-object v4

    .line 653
    invoke-interface {v4, v15, v0, v2, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 654
    .line 655
    .line 656
    return-void

    .line 657
    :cond_17
    const v7, 0x7f0d006d

    .line 658
    .line 659
    .line 660
    if-ne v4, v7, :cond_19

    .line 661
    .line 662
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 663
    .line 664
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 665
    .line 666
    const/4 v7, 0x1

    .line 667
    if-ne v0, v7, :cond_18

    .line 668
    .line 669
    const/4 v14, 0x1

    .line 670
    :cond_18
    invoke-virtual {v2, v3, v14}, Lׅ/hs;->Р(Ljava/lang/Object;Z)Z

    .line 671
    .line 672
    .line 673
    return-void

    .line 674
    :cond_19
    const/4 v7, 0x1

    .line 675
    const v6, 0x7f0d0421

    .line 676
    .line 677
    .line 678
    if-ne v4, v6, :cond_1b

    .line 679
    .line 680
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 681
    .line 682
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 683
    .line 684
    if-ne v0, v7, :cond_1a

    .line 685
    .line 686
    const/4 v0, 0x1

    .line 687
    goto :goto_9

    .line 688
    :cond_1a
    const/4 v0, 0x0

    .line 689
    :goto_9
    instance-of v4, v3, [Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 690
    .line 691
    if-eqz v4, :cond_a4

    .line 692
    .line 693
    check-cast v3, [Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 694
    .line 695
    aget-object v4, v3, v14

    .line 696
    .line 697
    invoke-virtual {v2, v4, v0}, Lׅ/hs;->Р(Ljava/lang/Object;Z)Z

    .line 698
    .line 699
    .line 700
    move-result v4

    .line 701
    if-nez v4, :cond_a4

    .line 702
    .line 703
    aget-object v3, v3, v7

    .line 704
    .line 705
    invoke-virtual {v2, v3, v0}, Lׅ/hs;->А(Ljava/lang/Object;Z)V

    .line 706
    .line 707
    .line 708
    return-void

    .line 709
    :cond_1b
    const v7, 0x7f0d006e

    .line 710
    .line 711
    .line 712
    const v6, 0x7f0d0042

    .line 713
    .line 714
    .line 715
    if-ne v4, v7, :cond_20

    .line 716
    .line 717
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 718
    .line 719
    instance-of v2, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 720
    .line 721
    if-eqz v2, :cond_a4

    .line 722
    .line 723
    move-object v2, v0

    .line 724
    check-cast v2, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 725
    .line 726
    iget-object v0, v2, Lcom/auris/audioplayer/rest/library/UriAndIds;->X:Landroid/content/ContentValues;

    .line 727
    .line 728
    iget-object v4, v2, Lcom/auris/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 729
    .line 730
    iget-object v7, v2, Lcom/auris/audioplayer/rest/library/UriAndIds;->A:[J

    .line 731
    .line 732
    array-length v15, v7

    .line 733
    const/4 v13, 0x1

    .line 734
    if-eq v15, v13, :cond_1c

    .line 735
    .line 736
    goto/16 :goto_2e

    .line 737
    .line 738
    :cond_1c
    invoke-virtual {v3, v4}, Lׅ/mg1;->X(Landroid/net/Uri;)Lׅ/lf1;

    .line 739
    .line 740
    .line 741
    move-result-object v3

    .line 742
    if-eqz v3, :cond_a4

    .line 743
    .line 744
    instance-of v13, v3, Lׅ/fh1;

    .line 745
    .line 746
    if-eqz v13, :cond_1d

    .line 747
    .line 748
    iget-object v0, v2, Lcom/auris/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 749
    .line 750
    const-string v4, "new_name"

    .line 751
    .line 752
    invoke-virtual {v0, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 753
    .line 754
    .line 755
    move-result-object v0

    .line 756
    if-eqz v0, :cond_1e

    .line 757
    .line 758
    :try_start_0
    move-object v0, v3

    .line 759
    check-cast v0, Lׅ/fh1;

    .line 760
    .line 761
    check-cast v0, Lׅ/ri1;

    .line 762
    .line 763
    invoke-virtual {v0, v5, v2}, Lׅ/ri1;->b1(Lcom/auris/audioplayer/rest/RestProvider;Lcom/auris/audioplayer/rest/library/UriAndIds;)Z

    .line 764
    .line 765
    .line 766
    move-result v0
    :try_end_0
    .catch Lׅ/h40; {:try_start_0 .. :try_end_0} :catch_0

    .line 767
    goto :goto_b

    .line 768
    :catch_0
    move-exception v0

    .line 769
    invoke-static {v10, v8}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 770
    .line 771
    .line 772
    move-result-object v4

    .line 773
    new-instance v5, Lׅ/j41;

    .line 774
    .line 775
    iget-object v0, v0, Lׅ/h40;->B:Ljava/lang/String;

    .line 776
    .line 777
    invoke-direct {v5, v0, v0}, Lׅ/j41;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 778
    .line 779
    .line 780
    invoke-interface {v4, v6, v14, v14, v5}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 781
    .line 782
    .line 783
    goto :goto_a

    .line 784
    :cond_1d
    new-instance v6, Ljava/lang/StringBuilder;

    .line 785
    .line 786
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 787
    .line 788
    .line 789
    array-length v8, v7

    .line 790
    invoke-static {v6, v9, v7, v12, v8}, Lׅ/l2;->А(Ljava/lang/StringBuilder;Ljava/lang/String;[JII)Z

    .line 791
    .line 792
    .line 793
    if-eqz v0, :cond_1e

    .line 794
    .line 795
    invoke-virtual {v0}, Landroid/content/ContentValues;->size()I

    .line 796
    .line 797
    .line 798
    move-result v7

    .line 799
    if-lez v7, :cond_1e

    .line 800
    .line 801
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 802
    .line 803
    .line 804
    move-result-object v6

    .line 805
    invoke-virtual {v5, v4, v0, v6, v11}, Lcom/auris/audioplayer/rest/RestProvider;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 806
    .line 807
    .line 808
    move-result v0

    .line 809
    goto :goto_b

    .line 810
    :cond_1e
    :goto_a
    const/4 v0, 0x0

    .line 811
    :goto_b
    if-lez v0, :cond_a4

    .line 812
    .line 813
    iget-object v4, v2, Lcom/auris/audioplayer/rest/library/UriAndIds;->K:Lׅ/g12;

    .line 814
    .line 815
    if-eqz v4, :cond_1f

    .line 816
    .line 817
    invoke-virtual {v4, v10, v2, v0}, Lׅ/g12;->x(Landroid/content/Context;Lcom/auris/audioplayer/rest/library/UriAndIds;I)V

    .line 818
    .line 819
    .line 820
    :cond_1f
    const v2, 0x7f0d015b

    .line 821
    .line 822
    .line 823
    invoke-static {v10, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 824
    .line 825
    .line 826
    move-result-object v0

    .line 827
    const v2, 0x7f0d0049

    .line 828
    .line 829
    .line 830
    invoke-interface {v0, v2, v14, v14, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 831
    .line 832
    .line 833
    goto/16 :goto_2e

    .line 834
    .line 835
    :cond_20
    const v7, 0x7f0d0082

    .line 836
    .line 837
    .line 838
    if-ne v4, v7, :cond_21

    .line 839
    .line 840
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 841
    .line 842
    invoke-virtual {v2, v0, v14}, Lׅ/hs;->А(Ljava/lang/Object;Z)V

    .line 843
    .line 844
    .line 845
    return-void

    .line 846
    :cond_21
    const v7, 0x7f0d0083

    .line 847
    .line 848
    .line 849
    const-string v13, "DataCmdExecutor"

    .line 850
    .line 851
    const v15, 0x7f0d0034

    .line 852
    .line 853
    .line 854
    if-ne v4, v7, :cond_4a

    .line 855
    .line 856
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 857
    .line 858
    new-instance v2, Ljava/lang/StringBuilder;

    .line 859
    .line 860
    const-string v4, "obj="

    .line 861
    .line 862
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 863
    .line 864
    .line 865
    if-nez v0, :cond_22

    .line 866
    .line 867
    move-object v4, v11

    .line 868
    goto :goto_c

    .line 869
    :cond_22
    instance-of v4, v0, Ljava/lang/String;

    .line 870
    .line 871
    if-eqz v4, :cond_23

    .line 872
    .line 873
    move-object v4, v0

    .line 874
    check-cast v4, Ljava/lang/String;

    .line 875
    .line 876
    goto :goto_c

    .line 877
    :cond_23
    instance-of v4, v0, Landroid/content/Intent;

    .line 878
    .line 879
    if-eqz v4, :cond_24

    .line 880
    .line 881
    move-object v4, v0

    .line 882
    check-cast v4, Landroid/content/Intent;

    .line 883
    .line 884
    new-instance v6, Ljava/lang/StringBuilder;

    .line 885
    .line 886
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 887
    .line 888
    .line 889
    invoke-virtual {v4}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 890
    .line 891
    .line 892
    move-result-object v7

    .line 893
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 894
    .line 895
    .line 896
    const-string v7, " "

    .line 897
    .line 898
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 899
    .line 900
    .line 901
    invoke-virtual {v4}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 902
    .line 903
    .line 904
    move-result-object v4

    .line 905
    invoke-static {v4}, Lcom/auris/utils/AUtils;->dumpBundle(Landroid/os/BaseBundle;)Ljava/lang/String;

    .line 906
    .line 907
    .line 908
    move-result-object v4

    .line 909
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 910
    .line 911
    .line 912
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 913
    .line 914
    .line 915
    move-result-object v4

    .line 916
    goto :goto_c

    .line 917
    :cond_24
    instance-of v4, v0, Landroid/os/Bundle;

    .line 918
    .line 919
    if-eqz v4, :cond_25

    .line 920
    .line 921
    move-object v4, v0

    .line 922
    check-cast v4, Landroid/os/Bundle;

    .line 923
    .line 924
    invoke-static {v4}, Lcom/auris/utils/AUtils;->dumpBundle(Landroid/os/BaseBundle;)Ljava/lang/String;

    .line 925
    .line 926
    .line 927
    move-result-object v4

    .line 928
    goto :goto_c

    .line 929
    :cond_25
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 930
    .line 931
    .line 932
    move-result-object v4

    .line 933
    :goto_c
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 934
    .line 935
    .line 936
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 937
    .line 938
    .line 939
    move-result-object v2

    .line 940
    const-string v4, "handleSearchAndPlay"

    .line 941
    .line 942
    const/4 v6, 0x1

    .line 943
    invoke-static {v6, v13, v4, v2}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 944
    .line 945
    .line 946
    invoke-static {v10, v3, v0}, Lׅ/lp1;->А(Landroid/content/Context;Lׅ/mg1;Ljava/lang/Object;)Lׅ/jg1;

    .line 947
    .line 948
    .line 949
    move-result-object v2

    .line 950
    const v7, 0x7f0d00cd

    .line 951
    .line 952
    .line 953
    if-nez v2, :cond_26

    .line 954
    .line 955
    invoke-static {v10, v15}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 956
    .line 957
    .line 958
    move-result-object v0

    .line 959
    invoke-interface {v0, v7, v14, v14, v4}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 960
    .line 961
    .line 962
    return-void

    .line 963
    :cond_26
    iget-object v8, v2, Lׅ/jg1;->В:Lׅ/sg1;

    .line 964
    .line 965
    if-eqz v8, :cond_49

    .line 966
    .line 967
    if-eqz v0, :cond_49

    .line 968
    .line 969
    invoke-virtual {v5}, Lcom/auris/audioplayer/rest/RestProvider;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 970
    .line 971
    .line 972
    move-result-object v4

    .line 973
    invoke-virtual {v3}, Lׅ/mg1;->getSearch()Lׅ/jj1;

    .line 974
    .line 975
    .line 976
    move-result-object v5

    .line 977
    iget-object v5, v5, Lׅ/ge;->В:Lׅ/mg1;

    .line 978
    .line 979
    iget-boolean v7, v2, Lׅ/jg1;->B:Z

    .line 980
    .line 981
    if-eqz v7, :cond_2e

    .line 982
    .line 983
    new-instance v7, Lׅ/jg1;

    .line 984
    .line 985
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 986
    .line 987
    .line 988
    const/4 v6, 0x1

    .line 989
    iput-boolean v6, v7, Lׅ/jg1;->B:Z

    .line 990
    .line 991
    invoke-static {v10, v5, v0}, Lׅ/lp1;->o(Landroid/content/Context;Lׅ/mg1;Ljava/lang/Object;)Lׅ/tf1;

    .line 992
    .line 993
    .line 994
    move-result-object v8

    .line 995
    if-eqz v8, :cond_27

    .line 996
    .line 997
    goto/16 :goto_e

    .line 998
    .line 999
    :cond_27
    iget-object v8, v2, Lׅ/jg1;->А:Ljava/lang/String;

    .line 1000
    .line 1001
    if-eqz v8, :cond_29

    .line 1002
    .line 1003
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 1004
    .line 1005
    .line 1006
    move-result v12

    .line 1007
    if-nez v12, :cond_28

    .line 1008
    .line 1009
    goto :goto_d

    .line 1010
    :cond_28
    invoke-virtual {v5}, Lׅ/mg1;->getArtists()Lׅ/ze1;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v12

    .line 1014
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1015
    .line 1016
    .line 1017
    iput-object v8, v7, Lׅ/jg1;->х:Ljava/lang/String;

    .line 1018
    .line 1019
    sget v13, Lׅ/jj1;->р:I

    .line 1020
    .line 1021
    invoke-static {v4, v5, v7, v12}, Lׅ/lc0;->x(Landroid/database/sqlite/SQLiteDatabase;Lׅ/mg1;Lׅ/jg1;Lׅ/sg1;)Z

    .line 1022
    .line 1023
    .line 1024
    move-result v13

    .line 1025
    if-eqz v13, :cond_2a

    .line 1026
    .line 1027
    invoke-virtual {v2, v8, v12}, Lׅ/jg1;->B(Ljava/lang/String;Lׅ/sg1;)V

    .line 1028
    .line 1029
    .line 1030
    :cond_29
    :goto_d
    move-object v8, v11

    .line 1031
    goto :goto_e

    .line 1032
    :cond_2a
    iput-object v11, v7, Lׅ/jg1;->х:Ljava/lang/String;

    .line 1033
    .line 1034
    invoke-virtual {v5}, Lׅ/mg1;->getAlbums()Lׅ/se1;

    .line 1035
    .line 1036
    .line 1037
    move-result-object v12

    .line 1038
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1039
    .line 1040
    .line 1041
    iput-object v8, v7, Lׅ/jg1;->A:Ljava/lang/String;

    .line 1042
    .line 1043
    invoke-static {v4, v5, v7, v12}, Lׅ/lc0;->x(Landroid/database/sqlite/SQLiteDatabase;Lׅ/mg1;Lׅ/jg1;Lׅ/sg1;)Z

    .line 1044
    .line 1045
    .line 1046
    move-result v13

    .line 1047
    if-eqz v13, :cond_2b

    .line 1048
    .line 1049
    invoke-virtual {v2, v8, v12}, Lׅ/jg1;->B(Ljava/lang/String;Lׅ/sg1;)V

    .line 1050
    .line 1051
    .line 1052
    goto :goto_d

    .line 1053
    :cond_2b
    iput-object v11, v7, Lׅ/jg1;->A:Ljava/lang/String;

    .line 1054
    .line 1055
    invoke-virtual {v5}, Lׅ/mg1;->getGenres()Lׅ/eg1;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v12

    .line 1059
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1060
    .line 1061
    .line 1062
    iput-object v8, v7, Lׅ/jg1;->Х:Ljava/lang/String;

    .line 1063
    .line 1064
    invoke-static {v4, v5, v7, v12}, Lׅ/lc0;->x(Landroid/database/sqlite/SQLiteDatabase;Lׅ/mg1;Lׅ/jg1;Lׅ/sg1;)Z

    .line 1065
    .line 1066
    .line 1067
    move-result v13

    .line 1068
    if-eqz v13, :cond_2c

    .line 1069
    .line 1070
    invoke-virtual {v2, v8, v12}, Lׅ/jg1;->B(Ljava/lang/String;Lׅ/sg1;)V

    .line 1071
    .line 1072
    .line 1073
    goto :goto_d

    .line 1074
    :cond_2c
    iput-object v11, v7, Lׅ/jg1;->Х:Ljava/lang/String;

    .line 1075
    .line 1076
    invoke-virtual {v5}, Lׅ/mg1;->getPlaylists()Lׅ/ri1;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v12

    .line 1080
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1081
    .line 1082
    .line 1083
    iput-object v8, v7, Lׅ/jg1;->X:Ljava/lang/String;

    .line 1084
    .line 1085
    invoke-static {v4, v5, v7, v12}, Lׅ/lc0;->x(Landroid/database/sqlite/SQLiteDatabase;Lׅ/mg1;Lׅ/jg1;Lׅ/sg1;)Z

    .line 1086
    .line 1087
    .line 1088
    move-result v5

    .line 1089
    if-eqz v5, :cond_2d

    .line 1090
    .line 1091
    invoke-virtual {v2, v8, v12}, Lׅ/jg1;->B(Ljava/lang/String;Lׅ/sg1;)V

    .line 1092
    .line 1093
    .line 1094
    goto :goto_d

    .line 1095
    :cond_2d
    iput-object v11, v7, Lׅ/jg1;->X:Ljava/lang/String;

    .line 1096
    .line 1097
    goto :goto_d

    .line 1098
    :cond_2e
    iget-object v7, v2, Lׅ/jg1;->X:Ljava/lang/String;

    .line 1099
    .line 1100
    if-eqz v7, :cond_2f

    .line 1101
    .line 1102
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 1103
    .line 1104
    .line 1105
    move-result v7

    .line 1106
    if-nez v7, :cond_30

    .line 1107
    .line 1108
    :cond_2f
    iget-object v7, v2, Lׅ/jg1;->А:Ljava/lang/String;

    .line 1109
    .line 1110
    if-eqz v7, :cond_29

    .line 1111
    .line 1112
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 1113
    .line 1114
    .line 1115
    move-result v7

    .line 1116
    if-nez v7, :cond_30

    .line 1117
    .line 1118
    goto :goto_d

    .line 1119
    :cond_30
    invoke-static {v10, v5, v0}, Lׅ/lp1;->o(Landroid/content/Context;Lׅ/mg1;Ljava/lang/Object;)Lׅ/tf1;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v8

    .line 1123
    if-eqz v8, :cond_29

    .line 1124
    .line 1125
    :goto_e
    const v5, 0x7f0d00ca

    .line 1126
    .line 1127
    .line 1128
    if-eqz v8, :cond_31

    .line 1129
    .line 1130
    invoke-virtual {v8}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 1131
    .line 1132
    .line 1133
    move-result-object v0

    .line 1134
    invoke-static {v10, v15}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 1135
    .line 1136
    .line 1137
    move-result-object v2

    .line 1138
    invoke-interface {v2, v5, v14, v14, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1139
    .line 1140
    .line 1141
    return-void

    .line 1142
    :cond_31
    invoke-virtual {v3}, Lׅ/mg1;->getSearch()Lׅ/jj1;

    .line 1143
    .line 1144
    .line 1145
    move-result-object v7

    .line 1146
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1147
    .line 1148
    .line 1149
    invoke-static {v4, v2}, Lׅ/jj1;->w1(Landroid/database/sqlite/SQLiteDatabase;Lׅ/jg1;)Landroid/net/Uri$Builder;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v7

    .line 1153
    const/16 v13, 0x8

    .line 1154
    .line 1155
    :goto_f
    if-nez v7, :cond_40

    .line 1156
    .line 1157
    iget-boolean v8, v2, Lׅ/jg1;->B:Z

    .line 1158
    .line 1159
    if-nez v8, :cond_40

    .line 1160
    .line 1161
    add-int/lit8 v12, v13, -0x1

    .line 1162
    .line 1163
    if-lez v13, :cond_40

    .line 1164
    .line 1165
    iget-object v7, v2, Lׅ/jg1;->В:Lׅ/sg1;

    .line 1166
    .line 1167
    if-nez v8, :cond_3f

    .line 1168
    .line 1169
    if-nez v7, :cond_32

    .line 1170
    .line 1171
    goto/16 :goto_14

    .line 1172
    .line 1173
    :cond_32
    new-instance v13, Lׅ/jg1;

    .line 1174
    .line 1175
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    .line 1176
    .line 1177
    .line 1178
    iput-boolean v8, v13, Lׅ/jg1;->B:Z

    .line 1179
    .line 1180
    iget-object v8, v2, Lׅ/jg1;->А:Ljava/lang/String;

    .line 1181
    .line 1182
    iput-object v8, v13, Lׅ/jg1;->А:Ljava/lang/String;

    .line 1183
    .line 1184
    iget-object v8, v2, Lׅ/jg1;->A:Ljava/lang/String;

    .line 1185
    .line 1186
    iput-object v8, v13, Lׅ/jg1;->A:Ljava/lang/String;

    .line 1187
    .line 1188
    iget-object v8, v2, Lׅ/jg1;->х:Ljava/lang/String;

    .line 1189
    .line 1190
    iput-object v8, v13, Lׅ/jg1;->х:Ljava/lang/String;

    .line 1191
    .line 1192
    iget-object v8, v2, Lׅ/jg1;->Х:Ljava/lang/String;

    .line 1193
    .line 1194
    iput-object v8, v13, Lׅ/jg1;->Х:Ljava/lang/String;

    .line 1195
    .line 1196
    iget-object v8, v2, Lׅ/jg1;->X:Ljava/lang/String;

    .line 1197
    .line 1198
    iput-object v8, v13, Lׅ/jg1;->X:Ljava/lang/String;

    .line 1199
    .line 1200
    iput-object v7, v13, Lׅ/jg1;->В:Lׅ/sg1;

    .line 1201
    .line 1202
    check-cast v7, Lׅ/ci1;

    .line 1203
    .line 1204
    invoke-interface {v7}, Lׅ/lf1;->d()Lׅ/mg1;

    .line 1205
    .line 1206
    .line 1207
    move-result-object v7

    .line 1208
    invoke-virtual {v7}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 1209
    .line 1210
    .line 1211
    move-result-object v7

    .line 1212
    iput-object v7, v13, Lׅ/jg1;->В:Lׅ/sg1;

    .line 1213
    .line 1214
    invoke-virtual {v2}, Lׅ/jg1;->В()I

    .line 1215
    .line 1216
    .line 1217
    move-result v7

    .line 1218
    invoke-static {v7}, Ljava/lang/Integer;->bitCount(I)I

    .line 1219
    .line 1220
    .line 1221
    move-result v8

    .line 1222
    const/4 v6, 0x1

    .line 1223
    if-gt v8, v6, :cond_37

    .line 1224
    .line 1225
    iput-boolean v6, v13, Lׅ/jg1;->B:Z

    .line 1226
    .line 1227
    and-int/lit8 v2, v7, 0x2

    .line 1228
    .line 1229
    if-eqz v2, :cond_33

    .line 1230
    .line 1231
    iget-object v2, v13, Lׅ/jg1;->A:Ljava/lang/String;

    .line 1232
    .line 1233
    iput-object v2, v13, Lׅ/jg1;->А:Ljava/lang/String;

    .line 1234
    .line 1235
    iput-object v11, v13, Lׅ/jg1;->A:Ljava/lang/String;

    .line 1236
    .line 1237
    :cond_33
    and-int/lit8 v2, v7, 0x4

    .line 1238
    .line 1239
    if-eqz v2, :cond_34

    .line 1240
    .line 1241
    iget-object v2, v13, Lׅ/jg1;->х:Ljava/lang/String;

    .line 1242
    .line 1243
    iput-object v2, v13, Lׅ/jg1;->А:Ljava/lang/String;

    .line 1244
    .line 1245
    iput-object v11, v13, Lׅ/jg1;->х:Ljava/lang/String;

    .line 1246
    .line 1247
    :cond_34
    and-int/lit8 v2, v7, 0x8

    .line 1248
    .line 1249
    if-eqz v2, :cond_35

    .line 1250
    .line 1251
    iget-object v2, v13, Lׅ/jg1;->Х:Ljava/lang/String;

    .line 1252
    .line 1253
    iput-object v2, v13, Lׅ/jg1;->А:Ljava/lang/String;

    .line 1254
    .line 1255
    iput-object v11, v13, Lׅ/jg1;->Х:Ljava/lang/String;

    .line 1256
    .line 1257
    :cond_35
    and-int/lit8 v2, v7, 0x16

    .line 1258
    .line 1259
    if-eqz v2, :cond_36

    .line 1260
    .line 1261
    iget-object v2, v13, Lׅ/jg1;->X:Ljava/lang/String;

    .line 1262
    .line 1263
    iput-object v2, v13, Lׅ/jg1;->А:Ljava/lang/String;

    .line 1264
    .line 1265
    iput-object v11, v13, Lׅ/jg1;->X:Ljava/lang/String;

    .line 1266
    .line 1267
    :cond_36
    :goto_10
    move-object v2, v13

    .line 1268
    goto :goto_14

    .line 1269
    :cond_37
    iget-object v6, v2, Lׅ/jg1;->X:Ljava/lang/String;

    .line 1270
    .line 1271
    if-eqz v6, :cond_39

    .line 1272
    .line 1273
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1274
    .line 1275
    .line 1276
    move-result v6

    .line 1277
    if-nez v6, :cond_38

    .line 1278
    .line 1279
    goto :goto_11

    .line 1280
    :cond_38
    iput-object v11, v13, Lׅ/jg1;->X:Ljava/lang/String;

    .line 1281
    .line 1282
    goto :goto_10

    .line 1283
    :cond_39
    :goto_11
    iget-object v6, v2, Lׅ/jg1;->Х:Ljava/lang/String;

    .line 1284
    .line 1285
    if-eqz v6, :cond_3b

    .line 1286
    .line 1287
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1288
    .line 1289
    .line 1290
    move-result v6

    .line 1291
    if-nez v6, :cond_3a

    .line 1292
    .line 1293
    goto :goto_12

    .line 1294
    :cond_3a
    iput-object v11, v13, Lׅ/jg1;->Х:Ljava/lang/String;

    .line 1295
    .line 1296
    goto :goto_10

    .line 1297
    :cond_3b
    :goto_12
    iget-object v6, v2, Lׅ/jg1;->A:Ljava/lang/String;

    .line 1298
    .line 1299
    if-eqz v6, :cond_3d

    .line 1300
    .line 1301
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1302
    .line 1303
    .line 1304
    move-result v6

    .line 1305
    if-nez v6, :cond_3c

    .line 1306
    .line 1307
    goto :goto_13

    .line 1308
    :cond_3c
    iput-object v11, v13, Lׅ/jg1;->A:Ljava/lang/String;

    .line 1309
    .line 1310
    goto :goto_10

    .line 1311
    :cond_3d
    :goto_13
    iget-object v2, v2, Lׅ/jg1;->х:Ljava/lang/String;

    .line 1312
    .line 1313
    if-eqz v2, :cond_36

    .line 1314
    .line 1315
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1316
    .line 1317
    .line 1318
    move-result v2

    .line 1319
    if-nez v2, :cond_3e

    .line 1320
    .line 1321
    goto :goto_10

    .line 1322
    :cond_3e
    iput-object v11, v13, Lׅ/jg1;->х:Ljava/lang/String;

    .line 1323
    .line 1324
    goto :goto_10

    .line 1325
    :cond_3f
    :goto_14
    invoke-virtual {v3}, Lׅ/mg1;->getSearch()Lׅ/jj1;

    .line 1326
    .line 1327
    .line 1328
    move-result-object v6

    .line 1329
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1330
    .line 1331
    .line 1332
    invoke-static {v4, v2}, Lׅ/jj1;->w1(Landroid/database/sqlite/SQLiteDatabase;Lׅ/jg1;)Landroid/net/Uri$Builder;

    .line 1333
    .line 1334
    .line 1335
    move-result-object v7

    .line 1336
    move v13, v12

    .line 1337
    goto/16 :goto_f

    .line 1338
    .line 1339
    :cond_40
    if-eqz v7, :cond_48

    .line 1340
    .line 1341
    instance-of v2, v0, Ljava/lang/String;

    .line 1342
    .line 1343
    if-eqz v2, :cond_41

    .line 1344
    .line 1345
    check-cast v0, Ljava/lang/String;

    .line 1346
    .line 1347
    goto :goto_17

    .line 1348
    :cond_41
    instance-of v2, v0, Landroid/content/Intent;

    .line 1349
    .line 1350
    if-eqz v2, :cond_42

    .line 1351
    .line 1352
    check-cast v0, Landroid/content/Intent;

    .line 1353
    .line 1354
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 1355
    .line 1356
    .line 1357
    move-result-object v0

    .line 1358
    goto :goto_15

    .line 1359
    :cond_42
    instance-of v2, v0, Landroid/os/Bundle;

    .line 1360
    .line 1361
    if-eqz v2, :cond_47

    .line 1362
    .line 1363
    check-cast v0, Landroid/os/Bundle;

    .line 1364
    .line 1365
    :goto_15
    if-nez v0, :cond_43

    .line 1366
    .line 1367
    goto :goto_18

    .line 1368
    :cond_43
    const-string v2, "android.intent.extra.user_query"

    .line 1369
    .line 1370
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1371
    .line 1372
    .line 1373
    move-result-object v2

    .line 1374
    if-eqz v2, :cond_45

    .line 1375
    .line 1376
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1377
    .line 1378
    .line 1379
    move-result v3

    .line 1380
    if-nez v3, :cond_44

    .line 1381
    .line 1382
    goto :goto_16

    .line 1383
    :cond_44
    move-object v0, v2

    .line 1384
    goto :goto_17

    .line 1385
    :cond_45
    :goto_16
    const-string v2, "user_query"

    .line 1386
    .line 1387
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1388
    .line 1389
    .line 1390
    move-result-object v2

    .line 1391
    if-eqz v2, :cond_46

    .line 1392
    .line 1393
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1394
    .line 1395
    .line 1396
    move-result v3

    .line 1397
    if-nez v3, :cond_44

    .line 1398
    .line 1399
    :cond_46
    const-string v2, "query"

    .line 1400
    .line 1401
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1402
    .line 1403
    .line 1404
    move-result-object v0

    .line 1405
    :goto_17
    if-eqz v0, :cond_47

    .line 1406
    .line 1407
    const v2, 0x7f0808da

    .line 1408
    .line 1409
    .line 1410
    invoke-virtual {v10, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1411
    .line 1412
    .line 1413
    move-result-object v2

    .line 1414
    invoke-static {v0, v2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 1415
    .line 1416
    .line 1417
    move-result v0

    .line 1418
    if-eqz v0, :cond_47

    .line 1419
    .line 1420
    const/4 v9, 0x2

    .line 1421
    goto :goto_19

    .line 1422
    :cond_47
    :goto_18
    const/4 v9, 0x0

    .line 1423
    :goto_19
    const-string v0, "shf"

    .line 1424
    .line 1425
    invoke-static {v9}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 1426
    .line 1427
    .line 1428
    move-result-object v2

    .line 1429
    invoke-virtual {v7, v0, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 1430
    .line 1431
    .line 1432
    invoke-static {v10, v15}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 1433
    .line 1434
    .line 1435
    move-result-object v0

    .line 1436
    invoke-virtual {v7}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 1437
    .line 1438
    .line 1439
    move-result-object v2

    .line 1440
    invoke-interface {v0, v5, v14, v14, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1441
    .line 1442
    .line 1443
    return-void

    .line 1444
    :cond_48
    invoke-static {v10, v15}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 1445
    .line 1446
    .line 1447
    move-result-object v2

    .line 1448
    const v3, 0x7f0d0317

    .line 1449
    .line 1450
    .line 1451
    invoke-interface {v2, v3, v14, v14, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1452
    .line 1453
    .line 1454
    return-void

    .line 1455
    :cond_49
    invoke-static {v10, v15}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 1456
    .line 1457
    .line 1458
    move-result-object v0

    .line 1459
    invoke-interface {v0, v7, v14, v14, v4}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1460
    .line 1461
    .line 1462
    return-void

    .line 1463
    :cond_4a
    const v7, 0x7f0d0069

    .line 1464
    .line 1465
    .line 1466
    const v15, 0x7f0d00a2

    .line 1467
    .line 1468
    .line 1469
    const v11, 0x7f0d0033

    .line 1470
    .line 1471
    .line 1472
    const-wide/16 v27, 0x0

    .line 1473
    .line 1474
    const v9, 0x7f0d0056

    .line 1475
    .line 1476
    .line 1477
    const v8, 0x7f0d015d

    .line 1478
    .line 1479
    .line 1480
    if-ne v4, v7, :cond_52

    .line 1481
    .line 1482
    iget v4, v0, Landroid/os/Message;->arg1:I

    .line 1483
    .line 1484
    const/4 v7, 0x1

    .line 1485
    if-ne v4, v7, :cond_4b

    .line 1486
    .line 1487
    goto :goto_1a

    .line 1488
    :cond_4b
    const/4 v7, 0x0

    .line 1489
    :goto_1a
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1490
    .line 1491
    instance-of v4, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 1492
    .line 1493
    if-nez v4, :cond_4c

    .line 1494
    .line 1495
    goto/16 :goto_2e

    .line 1496
    .line 1497
    :cond_4c
    check-cast v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 1498
    .line 1499
    iget-object v4, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->A:[J

    .line 1500
    .line 1501
    array-length v4, v4

    .line 1502
    if-nez v4, :cond_4d

    .line 1503
    .line 1504
    goto/16 :goto_2e

    .line 1505
    .line 1506
    :cond_4d
    iget-object v4, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 1507
    .line 1508
    invoke-virtual {v3, v4}, Lׅ/mg1;->y(Landroid/net/Uri;)Lׅ/ci1;

    .line 1509
    .line 1510
    .line 1511
    move-result-object v4

    .line 1512
    instance-of v13, v4, Lׅ/kh1;

    .line 1513
    .line 1514
    if-nez v13, :cond_4e

    .line 1515
    .line 1516
    goto/16 :goto_2e

    .line 1517
    .line 1518
    :cond_4e
    move-object v13, v4

    .line 1519
    check-cast v13, Lׅ/kh1;

    .line 1520
    .line 1521
    if-nez v7, :cond_4f

    .line 1522
    .line 1523
    invoke-static {v10, v11}, Lcom/auris/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 1524
    .line 1525
    .line 1526
    move-result-object v11

    .line 1527
    invoke-interface {v11, v15}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 1528
    .line 1529
    .line 1530
    move-result-object v11

    .line 1531
    check-cast v11, Lׅ/z22;

    .line 1532
    .line 1533
    if-eqz v11, :cond_4f

    .line 1534
    .line 1535
    invoke-virtual {v11, v12}, Lׅ/z22;->В(Z)Landroid/net/Uri$Builder;

    .line 1536
    .line 1537
    .line 1538
    move-result-object v11

    .line 1539
    invoke-virtual {v11}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 1540
    .line 1541
    .line 1542
    move-result-object v11

    .line 1543
    move-object/from16 v30, v11

    .line 1544
    .line 1545
    :goto_1b
    const v11, 0x7f0d015c

    .line 1546
    .line 1547
    .line 1548
    goto :goto_1c

    .line 1549
    :cond_4f
    const/16 v30, 0x0

    .line 1550
    .line 1551
    goto :goto_1b

    .line 1552
    :goto_1c
    invoke-static {v10, v11}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 1553
    .line 1554
    .line 1555
    move-result-object v11

    .line 1556
    const v12, 0x7f0d015b

    .line 1557
    .line 1558
    .line 1559
    invoke-static {v10, v12}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 1560
    .line 1561
    .line 1562
    move-result-object v12

    .line 1563
    const v15, 0x7f080911

    .line 1564
    .line 1565
    .line 1566
    :try_start_1
    invoke-interface {v13, v5, v0}, Lׅ/kh1;->p0(Lcom/auris/audioplayer/rest/RestProvider;Lcom/auris/audioplayer/rest/library/UriAndIds;)Lׅ/qy;

    .line 1567
    .line 1568
    .line 1569
    move-result-object v0
    :try_end_1
    .catch Lׅ/j40; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lׅ/k40; {:try_start_1 .. :try_end_1} :catch_1

    .line 1570
    :goto_1d
    const/16 v6, 0x20

    .line 1571
    .line 1572
    const v8, 0x7f0d0049

    .line 1573
    .line 1574
    .line 1575
    const/4 v9, 0x0

    .line 1576
    goto :goto_1e

    .line 1577
    :catch_1
    move-exception v0

    .line 1578
    invoke-static {v10, v8}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 1579
    .line 1580
    .line 1581
    move-result-object v8

    .line 1582
    const v6, 0x7f0803e3

    .line 1583
    .line 1584
    .line 1585
    invoke-virtual {v10, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1586
    .line 1587
    .line 1588
    move-result-object v6

    .line 1589
    invoke-virtual {v10, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1590
    .line 1591
    .line 1592
    move-result-object v15

    .line 1593
    filled-new-array {v6, v15}, [Ljava/lang/String;

    .line 1594
    .line 1595
    .line 1596
    move-result-object v6

    .line 1597
    const/16 v15, 0xbb8

    .line 1598
    .line 1599
    invoke-interface {v8, v9, v14, v15, v6}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1600
    .line 1601
    .line 1602
    iget-object v0, v0, Lׅ/ad;->A:Lׅ/qy;

    .line 1603
    .line 1604
    goto :goto_1d

    .line 1605
    :catch_2
    move-exception v0

    .line 1606
    new-instance v31, Lׅ/j41;

    .line 1607
    .line 1608
    invoke-virtual {v10, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1609
    .line 1610
    .line 1611
    move-result-object v39

    .line 1612
    const/16 v36, 0x0

    .line 1613
    .line 1614
    const/16 v40, 0x1

    .line 1615
    .line 1616
    const/16 v32, 0x0

    .line 1617
    .line 1618
    const/16 v33, 0x1

    .line 1619
    .line 1620
    const/16 v34, 0x0

    .line 1621
    .line 1622
    const/16 v35, 0x0

    .line 1623
    .line 1624
    iget-object v6, v0, Lׅ/h40;->B:Ljava/lang/String;

    .line 1625
    .line 1626
    move-object/from16 v38, v6

    .line 1627
    .line 1628
    move-object/from16 v37, v6

    .line 1629
    .line 1630
    invoke-direct/range {v31 .. v40}, Lׅ/j41;-><init>(ZZLandroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 1631
    .line 1632
    .line 1633
    move-object/from16 v6, v31

    .line 1634
    .line 1635
    const v8, 0x7f0d0042

    .line 1636
    .line 1637
    .line 1638
    invoke-interface {v11, v8, v14, v14, v6}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1639
    .line 1640
    .line 1641
    iget-object v0, v0, Lׅ/ad;->A:Lׅ/qy;

    .line 1642
    .line 1643
    goto :goto_1d

    .line 1644
    :goto_1e
    invoke-interface {v12, v8, v6, v14, v9}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1645
    .line 1646
    .line 1647
    if-eqz v0, :cond_51

    .line 1648
    .line 1649
    iget v6, v0, Lׅ/qy;->A:I

    .line 1650
    .line 1651
    if-lez v6, :cond_51

    .line 1652
    .line 1653
    const v6, 0x7f0d003d

    .line 1654
    .line 1655
    .line 1656
    invoke-interface {v4}, Lׅ/ci1;->H()I

    .line 1657
    .line 1658
    .line 1659
    move-result v4

    .line 1660
    invoke-interface {v11, v6, v4, v14, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1661
    .line 1662
    .line 1663
    if-nez v7, :cond_51

    .line 1664
    .line 1665
    if-eqz v30, :cond_51

    .line 1666
    .line 1667
    iget-object v0, v2, Lׅ/hs;->X:Lcom/auris/audioplayer/rest/RestProvider;

    .line 1668
    .line 1669
    const-string v2, "COUNT(*)"

    .line 1670
    .line 1671
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1672
    .line 1673
    .line 1674
    move-result-object v31

    .line 1675
    const/16 v34, 0x0

    .line 1676
    .line 1677
    const/16 v35, 0x0

    .line 1678
    .line 1679
    const/16 v32, 0x0

    .line 1680
    .line 1681
    const/16 v33, 0x0

    .line 1682
    .line 1683
    move-object/from16 v29, v0

    .line 1684
    .line 1685
    invoke-virtual/range {v29 .. v35}, Lcom/auris/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 1686
    .line 1687
    .line 1688
    move-result-object v0

    .line 1689
    if-eqz v0, :cond_51

    .line 1690
    .line 1691
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 1692
    .line 1693
    .line 1694
    move-result v2

    .line 1695
    if-eqz v2, :cond_50

    .line 1696
    .line 1697
    invoke-interface {v0, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 1698
    .line 1699
    .line 1700
    move-result-wide v6

    .line 1701
    cmp-long v2, v6, v27

    .line 1702
    .line 1703
    if-nez v2, :cond_50

    .line 1704
    .line 1705
    const v2, 0x7f0d0034

    .line 1706
    .line 1707
    .line 1708
    invoke-static {v10, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 1709
    .line 1710
    .line 1711
    move-result-object v4

    .line 1712
    const v2, 0x7f0d00cf

    .line 1713
    .line 1714
    .line 1715
    const/4 v9, 0x0

    .line 1716
    invoke-interface {v4, v2, v14, v14, v9}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1717
    .line 1718
    .line 1719
    :cond_50
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 1720
    .line 1721
    .line 1722
    :cond_51
    instance-of v0, v13, Lׅ/ui1;

    .line 1723
    .line 1724
    if-eqz v0, :cond_a4

    .line 1725
    .line 1726
    const/4 v2, 0x2

    .line 1727
    new-array v0, v2, [I

    .line 1728
    .line 1729
    invoke-virtual {v3}, Lׅ/mg1;->getQueue()Lׅ/ui1;

    .line 1730
    .line 1731
    .line 1732
    move-result-object v2

    .line 1733
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1734
    .line 1735
    .line 1736
    invoke-static {v5, v0}, Lׅ/ui1;->w1(Lcom/auris/audioplayer/rest/RestProvider;[I)V

    .line 1737
    .line 1738
    .line 1739
    const v2, 0x7f0d0034

    .line 1740
    .line 1741
    .line 1742
    invoke-static {v10, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 1743
    .line 1744
    .line 1745
    move-result-object v0

    .line 1746
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1747
    .line 1748
    const v3, 0x7f0d00d1

    .line 1749
    .line 1750
    .line 1751
    invoke-interface {v0, v3, v14, v14, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 1752
    .line 1753
    .line 1754
    goto/16 :goto_2e

    .line 1755
    .line 1756
    :cond_52
    const/4 v7, 0x1

    .line 1757
    const v6, 0x7f0d006b

    .line 1758
    .line 1759
    .line 1760
    if-eq v4, v6, :cond_a6

    .line 1761
    .line 1762
    const v6, 0x7f0d0467

    .line 1763
    .line 1764
    .line 1765
    if-ne v4, v6, :cond_53

    .line 1766
    .line 1767
    goto/16 :goto_2f

    .line 1768
    .line 1769
    :cond_53
    const v6, 0x7f0d0463

    .line 1770
    .line 1771
    .line 1772
    const/16 v24, 0x0

    .line 1773
    .line 1774
    const-string v12, "no_toast"

    .line 1775
    .line 1776
    const-string v7, "uri"

    .line 1777
    .line 1778
    const-string v15, ""

    .line 1779
    .line 1780
    if-ne v4, v6, :cond_5f

    .line 1781
    .line 1782
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1783
    .line 1784
    instance-of v2, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 1785
    .line 1786
    if-nez v2, :cond_54

    .line 1787
    .line 1788
    goto/16 :goto_2e

    .line 1789
    .line 1790
    :cond_54
    check-cast v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 1791
    .line 1792
    iget-object v2, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 1793
    .line 1794
    iget-object v11, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->A:[J

    .line 1795
    .line 1796
    array-length v4, v11

    .line 1797
    if-nez v4, :cond_55

    .line 1798
    .line 1799
    goto/16 :goto_2e

    .line 1800
    .line 1801
    :cond_55
    :try_start_2
    invoke-virtual {v2, v7}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 1802
    .line 1803
    .line 1804
    move-result-object v4

    .line 1805
    check-cast v4, Landroid/net/Uri;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 1806
    .line 1807
    if-nez v4, :cond_56

    .line 1808
    .line 1809
    goto/16 :goto_2e

    .line 1810
    .line 1811
    :cond_56
    iget-object v0, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 1812
    .line 1813
    invoke-virtual {v3, v0}, Lׅ/mg1;->X(Landroid/net/Uri;)Lׅ/lf1;

    .line 1814
    .line 1815
    .line 1816
    move-result-object v0

    .line 1817
    instance-of v3, v0, Lׅ/qf1;

    .line 1818
    .line 1819
    if-nez v3, :cond_57

    .line 1820
    .line 1821
    goto/16 :goto_2e

    .line 1822
    .line 1823
    :cond_57
    check-cast v0, Lׅ/qf1;

    .line 1824
    .line 1825
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1826
    .line 1827
    .line 1828
    array-length v3, v11

    .line 1829
    if-nez v3, :cond_58

    .line 1830
    .line 1831
    :goto_1f
    const/4 v11, 0x1

    .line 1832
    :goto_20
    const/16 v16, 0x0

    .line 1833
    .line 1834
    goto/16 :goto_24

    .line 1835
    .line 1836
    :cond_58
    invoke-virtual {v5}, Lcom/auris/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 1837
    .line 1838
    .line 1839
    move-result-object v6

    .line 1840
    if-nez v6, :cond_59

    .line 1841
    .line 1842
    goto :goto_1f

    .line 1843
    :cond_59
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1844
    .line 1845
    const-string v7, "["

    .line 1846
    .line 1847
    invoke-direct {v3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1848
    .line 1849
    .line 1850
    array-length v13, v11

    .line 1851
    const/4 v7, 0x0

    .line 1852
    const/16 v16, 0x0

    .line 1853
    .line 1854
    :goto_21
    if-ge v7, v13, :cond_5c

    .line 1855
    .line 1856
    aget-wide v17, v11, v7

    .line 1857
    .line 1858
    const v19, 0x7f0d0056

    .line 1859
    .line 1860
    .line 1861
    const/4 v9, 0x1

    .line 1862
    move-object v8, v4

    .line 1863
    move-object v4, v0

    .line 1864
    move-object v0, v8

    .line 1865
    move-wide/from16 v41, v17

    .line 1866
    .line 1867
    move/from16 v17, v7

    .line 1868
    .line 1869
    move-wide/from16 v7, v41

    .line 1870
    .line 1871
    move-object/from16 v20, v11

    .line 1872
    .line 1873
    const/4 v11, 0x1

    .line 1874
    invoke-virtual/range {v4 .. v9}, Lׅ/qf1;->Q0(Lcom/auris/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;JZ)Ljava/lang/String;

    .line 1875
    .line 1876
    .line 1877
    move-result-object v7

    .line 1878
    if-eqz v7, :cond_5b

    .line 1879
    .line 1880
    if-eqz v16, :cond_5a

    .line 1881
    .line 1882
    const-string v8, ",\n"

    .line 1883
    .line 1884
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1885
    .line 1886
    .line 1887
    :cond_5a
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1888
    .line 1889
    .line 1890
    add-int/lit8 v16, v16, 0x1

    .line 1891
    .line 1892
    :cond_5b
    add-int/lit8 v7, v17, 0x1

    .line 1893
    .line 1894
    move-object v8, v4

    .line 1895
    move-object v4, v0

    .line 1896
    move-object v0, v8

    .line 1897
    move-object/from16 v11, v20

    .line 1898
    .line 1899
    const v8, 0x7f0d015d

    .line 1900
    .line 1901
    .line 1902
    const v9, 0x7f0d0056

    .line 1903
    .line 1904
    .line 1905
    goto :goto_21

    .line 1906
    :cond_5c
    move-object v0, v4

    .line 1907
    const/4 v11, 0x1

    .line 1908
    const-string v4, "\n]"

    .line 1909
    .line 1910
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1911
    .line 1912
    .line 1913
    if-nez v16, :cond_5d

    .line 1914
    .line 1915
    goto :goto_20

    .line 1916
    :cond_5d
    invoke-virtual {v5}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 1917
    .line 1918
    .line 1919
    move-result-object v4

    .line 1920
    :try_start_3
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 1921
    .line 1922
    .line 1923
    invoke-virtual {v4}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 1924
    .line 1925
    .line 1926
    move-result-object v4

    .line 1927
    const-string v5, "wt"

    .line 1928
    .line 1929
    invoke-virtual {v4, v0, v5}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    .line 1930
    .line 1931
    .line 1932
    move-result-object v4

    .line 1933
    if-nez v4, :cond_5e

    .line 1934
    .line 1935
    const/4 v9, 0x0

    .line 1936
    invoke-static {v4, v9}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 1937
    .line 1938
    .line 1939
    goto :goto_20

    .line 1940
    :catchall_0
    move-exception v0

    .line 1941
    goto :goto_23

    .line 1942
    :cond_5e
    :try_start_4
    new-instance v5, Ljava/io/FileWriter;

    .line 1943
    .line 1944
    invoke-virtual {v4}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 1945
    .line 1946
    .line 1947
    move-result-object v0

    .line 1948
    invoke-direct {v5, v0}, Ljava/io/FileWriter;-><init>(Ljava/io/FileDescriptor;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 1949
    .line 1950
    .line 1951
    :try_start_5
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1952
    .line 1953
    .line 1954
    move-result-object v0

    .line 1955
    invoke-virtual {v5, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 1956
    .line 1957
    .line 1958
    :try_start_6
    invoke-interface {v5}, Ljava/io/Closeable;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 1959
    .line 1960
    .line 1961
    :try_start_7
    invoke-interface {v4}, Ljava/io/Closeable;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 1962
    .line 1963
    .line 1964
    goto :goto_24

    .line 1965
    :catchall_1
    move-exception v0

    .line 1966
    move-object v3, v0

    .line 1967
    goto :goto_22

    .line 1968
    :catchall_2
    move-exception v0

    .line 1969
    move-object v3, v0

    .line 1970
    :try_start_8
    throw v3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 1971
    :catchall_3
    move-exception v0

    .line 1972
    :try_start_9
    invoke-static {v5, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1973
    .line 1974
    .line 1975
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 1976
    :goto_22
    :try_start_a
    throw v3
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 1977
    :catchall_4
    move-exception v0

    .line 1978
    :try_start_b
    invoke-static {v4, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1979
    .line 1980
    .line 1981
    throw v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 1982
    :goto_23
    const-string v3, "RestEqPresets"

    .line 1983
    .line 1984
    invoke-static {v3, v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1985
    .line 1986
    .line 1987
    goto/16 :goto_20

    .line 1988
    .line 1989
    :goto_24
    invoke-virtual {v2, v12, v14}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 1990
    .line 1991
    .line 1992
    move-result v0

    .line 1993
    if-nez v0, :cond_a4

    .line 1994
    .line 1995
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1996
    .line 1997
    .line 1998
    move-result-object v0

    .line 1999
    new-array v2, v11, [Ljava/lang/Object;

    .line 2000
    .line 2001
    aput-object v0, v2, v24

    .line 2002
    .line 2003
    const v0, 0x7f0801ef

    .line 2004
    .line 2005
    .line 2006
    invoke-virtual {v10, v0, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 2007
    .line 2008
    .line 2009
    move-result-object v0

    .line 2010
    new-array v2, v11, [Ljava/lang/CharSequence;

    .line 2011
    .line 2012
    aput-object v0, v2, v24

    .line 2013
    .line 2014
    const v6, 0x7f0d015d

    .line 2015
    .line 2016
    .line 2017
    invoke-static {v10, v6}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 2018
    .line 2019
    .line 2020
    move-result-object v0

    .line 2021
    const v8, 0x7f0d0056

    .line 2022
    .line 2023
    .line 2024
    invoke-interface {v0, v8, v14, v14, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2025
    .line 2026
    .line 2027
    goto/16 :goto_2e

    .line 2028
    .line 2029
    :catchall_5
    move-exception v0

    .line 2030
    invoke-static {v13, v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 2031
    .line 2032
    .line 2033
    goto/16 :goto_2e

    .line 2034
    .line 2035
    :cond_5f
    const v6, 0x7f0d015d

    .line 2036
    .line 2037
    .line 2038
    const v8, 0x7f0d0056

    .line 2039
    .line 2040
    .line 2041
    const v9, 0x7f0d0033

    .line 2042
    .line 2043
    .line 2044
    const/16 v25, 0x1

    .line 2045
    .line 2046
    const v11, 0x7f0d0465

    .line 2047
    .line 2048
    .line 2049
    if-ne v4, v11, :cond_63

    .line 2050
    .line 2051
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2052
    .line 2053
    instance-of v2, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 2054
    .line 2055
    if-nez v2, :cond_60

    .line 2056
    .line 2057
    goto/16 :goto_2e

    .line 2058
    .line 2059
    :cond_60
    check-cast v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 2060
    .line 2061
    iget-object v2, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 2062
    .line 2063
    :try_start_c
    invoke-virtual {v2, v7}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 2064
    .line 2065
    .line 2066
    move-result-object v4

    .line 2067
    check-cast v4, Landroid/net/Uri;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 2068
    .line 2069
    if-nez v4, :cond_61

    .line 2070
    .line 2071
    goto/16 :goto_2e

    .line 2072
    .line 2073
    :cond_61
    iget-object v0, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 2074
    .line 2075
    invoke-virtual {v3, v0}, Lׅ/mg1;->X(Landroid/net/Uri;)Lׅ/lf1;

    .line 2076
    .line 2077
    .line 2078
    move-result-object v0

    .line 2079
    instance-of v7, v0, Lׅ/qf1;

    .line 2080
    .line 2081
    if-nez v7, :cond_62

    .line 2082
    .line 2083
    goto/16 :goto_2e

    .line 2084
    .line 2085
    :cond_62
    :try_start_d
    check-cast v0, Lׅ/qf1;

    .line 2086
    .line 2087
    const/4 v9, 0x0

    .line 2088
    invoke-virtual {v0, v5, v4, v9, v14}, Lׅ/qf1;->T0(Lcom/auris/audioplayer/rest/RestProvider;Landroid/net/Uri;Ljava/lang/String;Z)[Ljava/lang/CharSequence;

    .line 2089
    .line 2090
    .line 2091
    move-result-object v0

    .line 2092
    const v4, 0x7f0d015b

    .line 2093
    .line 2094
    .line 2095
    invoke-static {v10, v4}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 2096
    .line 2097
    .line 2098
    move-result-object v4

    .line 2099
    invoke-virtual {v3}, Lׅ/mg1;->getEqPresets()Lׅ/mf1;

    .line 2100
    .line 2101
    .line 2102
    move-result-object v3

    .line 2103
    const v5, 0x7f0d0049

    .line 2104
    .line 2105
    .line 2106
    invoke-interface {v4, v5, v14, v14, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V
    :try_end_d
    .catch Ljava/lang/RuntimeException; {:try_start_d .. :try_end_d} :catch_3

    .line 2107
    .line 2108
    .line 2109
    goto :goto_25

    .line 2110
    :catch_3
    move-exception v0

    .line 2111
    const/4 v3, 0x2

    .line 2112
    new-array v3, v3, [Ljava/lang/CharSequence;

    .line 2113
    .line 2114
    const v4, 0x7f0803e3

    .line 2115
    .line 2116
    .line 2117
    invoke-virtual {v10, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 2118
    .line 2119
    .line 2120
    move-result-object v4

    .line 2121
    aput-object v4, v3, v14

    .line 2122
    .line 2123
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2124
    .line 2125
    .line 2126
    move-result-object v0

    .line 2127
    aput-object v0, v3, v25

    .line 2128
    .line 2129
    move-object v0, v3

    .line 2130
    :goto_25
    invoke-virtual {v2, v12, v14}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 2131
    .line 2132
    .line 2133
    move-result v2

    .line 2134
    if-nez v2, :cond_a4

    .line 2135
    .line 2136
    invoke-static {v10, v6}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 2137
    .line 2138
    .line 2139
    move-result-object v2

    .line 2140
    invoke-interface {v2, v8, v14, v14, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2141
    .line 2142
    .line 2143
    goto/16 :goto_2e

    .line 2144
    .line 2145
    :catchall_6
    move-exception v0

    .line 2146
    invoke-static {v13, v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 2147
    .line 2148
    .line 2149
    goto/16 :goto_2e

    .line 2150
    .line 2151
    :cond_63
    const v7, 0x7f0d0076

    .line 2152
    .line 2153
    .line 2154
    if-ne v4, v7, :cond_64

    .line 2155
    .line 2156
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2157
    .line 2158
    iget v4, v0, Landroid/os/Message;->arg1:I

    .line 2159
    .line 2160
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 2161
    .line 2162
    invoke-virtual {v2, v4, v0, v3}, Lׅ/hs;->x(IILjava/lang/Object;)V

    .line 2163
    .line 2164
    .line 2165
    return-void

    .line 2166
    :cond_64
    const v7, 0x7f0d007e

    .line 2167
    .line 2168
    .line 2169
    if-ne v4, v7, :cond_65

    .line 2170
    .line 2171
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2172
    .line 2173
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 2174
    .line 2175
    invoke-virtual {v2, v0, v3}, Lׅ/hs;->y(ILjava/lang/Object;)V

    .line 2176
    .line 2177
    .line 2178
    return-void

    .line 2179
    :cond_65
    const v7, 0x7f0d03f9

    .line 2180
    .line 2181
    .line 2182
    if-ne v4, v7, :cond_68

    .line 2183
    .line 2184
    invoke-static {v10, v9}, Lcom/auris/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 2185
    .line 2186
    .line 2187
    move-result-object v0

    .line 2188
    const v2, 0x7f0d00a2

    .line 2189
    .line 2190
    .line 2191
    invoke-interface {v0, v2}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 2192
    .line 2193
    .line 2194
    move-result-object v2

    .line 2195
    check-cast v2, Lׅ/z22;

    .line 2196
    .line 2197
    if-eqz v2, :cond_a4

    .line 2198
    .line 2199
    invoke-virtual {v2}, Lׅ/z22;->P()Z

    .line 2200
    .line 2201
    .line 2202
    move-result v4

    .line 2203
    if-eqz v4, :cond_a4

    .line 2204
    .line 2205
    iget v4, v2, Lׅ/z22;->d:I

    .line 2206
    .line 2207
    invoke-static {v4}, Lׅ/u31;->g(I)Z

    .line 2208
    .line 2209
    .line 2210
    move-result v4

    .line 2211
    if-eqz v4, :cond_66

    .line 2212
    .line 2213
    goto/16 :goto_2e

    .line 2214
    .line 2215
    :cond_66
    iget-object v4, v2, Lׅ/z22;->Y:Lׅ/tf1;

    .line 2216
    .line 2217
    const v7, 0x7f0d00aa

    .line 2218
    .line 2219
    .line 2220
    invoke-interface {v0, v7}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 2221
    .line 2222
    .line 2223
    move-result v0

    .line 2224
    if-gez v0, :cond_67

    .line 2225
    .line 2226
    const/4 v0, 0x0

    .line 2227
    :cond_67
    new-instance v7, Landroid/os/Bundle;

    .line 2228
    .line 2229
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 2230
    .line 2231
    .line 2232
    const-string v9, "pos_ms"

    .line 2233
    .line 2234
    invoke-virtual {v7, v9, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 2235
    .line 2236
    .line 2237
    new-instance v26, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 2238
    .line 2239
    iget-object v9, v2, Lׅ/z22;->i:Landroid/net/Uri;

    .line 2240
    .line 2241
    invoke-virtual {v2}, Lׅ/z22;->X()J

    .line 2242
    .line 2243
    .line 2244
    move-result-wide v11

    .line 2245
    const/4 v13, 0x1

    .line 2246
    new-array v2, v13, [J

    .line 2247
    .line 2248
    aput-wide v11, v2, v24

    .line 2249
    .line 2250
    const/16 v29, 0x0

    .line 2251
    .line 2252
    move-object/from16 v28, v2

    .line 2253
    .line 2254
    move-object/from16 v31, v4

    .line 2255
    .line 2256
    move-object/from16 v30, v7

    .line 2257
    .line 2258
    move-object/from16 v27, v9

    .line 2259
    .line 2260
    invoke-direct/range {v26 .. v31}, Lcom/auris/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;Lׅ/tf1;)V

    .line 2261
    .line 2262
    .line 2263
    move-object/from16 v4, v26

    .line 2264
    .line 2265
    move-object/from16 v2, v31

    .line 2266
    .line 2267
    invoke-virtual {v3}, Lׅ/mg1;->getBookmarks()Lׅ/ef1;

    .line 2268
    .line 2269
    .line 2270
    move-result-object v7

    .line 2271
    invoke-virtual {v7, v5, v2, v4}, Lׅ/ef1;->u1(Lcom/auris/audioplayer/rest/RestProvider;Lׅ/mh1;Lcom/auris/audioplayer/rest/library/UriAndIds;)I

    .line 2272
    .line 2273
    .line 2274
    move-result v2

    .line 2275
    if-lez v2, :cond_a4

    .line 2276
    .line 2277
    const v2, 0x7f0d015b

    .line 2278
    .line 2279
    .line 2280
    invoke-static {v10, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 2281
    .line 2282
    .line 2283
    move-result-object v2

    .line 2284
    invoke-virtual {v3}, Lׅ/mg1;->getBookmarks()Lׅ/ef1;

    .line 2285
    .line 2286
    .line 2287
    move-result-object v3

    .line 2288
    const v5, 0x7f0d0049

    .line 2289
    .line 2290
    .line 2291
    invoke-interface {v2, v5, v14, v14, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2292
    .line 2293
    .line 2294
    new-instance v2, Ljava/lang/StringBuilder;

    .line 2295
    .line 2296
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 2297
    .line 2298
    .line 2299
    invoke-static {v2, v0, v14}, Lcom/auris/utils/Utils;->A(Ljava/lang/StringBuilder;IZ)V

    .line 2300
    .line 2301
    .line 2302
    const v0, 0x7f080043

    .line 2303
    .line 2304
    .line 2305
    invoke-virtual {v10, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 2306
    .line 2307
    .line 2308
    move-result-object v0

    .line 2309
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2310
    .line 2311
    .line 2312
    move-result-object v2

    .line 2313
    const/4 v3, 0x2

    .line 2314
    new-array v3, v3, [Ljava/lang/Object;

    .line 2315
    .line 2316
    aput-object v0, v3, v24

    .line 2317
    .line 2318
    const/16 v25, 0x1

    .line 2319
    .line 2320
    aput-object v2, v3, v25

    .line 2321
    .line 2322
    const v0, 0x7f0803b6

    .line 2323
    .line 2324
    .line 2325
    invoke-virtual {v10, v0, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 2326
    .line 2327
    .line 2328
    move-result-object v0

    .line 2329
    invoke-static {v10, v6}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 2330
    .line 2331
    .line 2332
    move-result-object v2

    .line 2333
    const/16 v3, 0x7d0

    .line 2334
    .line 2335
    filled-new-array {v0}, [Ljava/lang/String;

    .line 2336
    .line 2337
    .line 2338
    move-result-object v0

    .line 2339
    invoke-interface {v2, v8, v14, v3, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2340
    .line 2341
    .line 2342
    return-void

    .line 2343
    :cond_68
    const v7, 0x7f0d0078

    .line 2344
    .line 2345
    .line 2346
    if-ne v4, v7, :cond_69

    .line 2347
    .line 2348
    invoke-virtual {v3}, Lׅ/mg1;->getQueue()Lׅ/ui1;

    .line 2349
    .line 2350
    .line 2351
    move-result-object v0

    .line 2352
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2353
    .line 2354
    .line 2355
    move-wide/from16 v6, v27

    .line 2356
    .line 2357
    invoke-static {v5, v6, v7}, Lׅ/ui1;->u1(Lcom/auris/audioplayer/rest/RestProvider;J)Z

    .line 2358
    .line 2359
    .line 2360
    move-result v0

    .line 2361
    if-eqz v0, :cond_a4

    .line 2362
    .line 2363
    const v2, 0x7f0d0034

    .line 2364
    .line 2365
    .line 2366
    invoke-static {v10, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 2367
    .line 2368
    .line 2369
    move-result-object v0

    .line 2370
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2371
    .line 2372
    const v4, 0x7f0d00d1

    .line 2373
    .line 2374
    .line 2375
    invoke-interface {v0, v4, v14, v14, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2376
    .line 2377
    .line 2378
    const v2, 0x7f0d015b

    .line 2379
    .line 2380
    .line 2381
    invoke-static {v10, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 2382
    .line 2383
    .line 2384
    move-result-object v0

    .line 2385
    invoke-virtual {v3}, Lׅ/mg1;->getQueue()Lׅ/ui1;

    .line 2386
    .line 2387
    .line 2388
    move-result-object v2

    .line 2389
    const v5, 0x7f0d0049

    .line 2390
    .line 2391
    .line 2392
    invoke-interface {v0, v5, v14, v14, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2393
    .line 2394
    .line 2395
    return-void

    .line 2396
    :cond_69
    const v7, 0x7f0d0229

    .line 2397
    .line 2398
    .line 2399
    if-ne v4, v7, :cond_6a

    .line 2400
    .line 2401
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2402
    .line 2403
    invoke-virtual {v2, v0, v14}, Lׅ/hs;->х(Ljava/lang/Object;Z)V

    .line 2404
    .line 2405
    .line 2406
    return-void

    .line 2407
    :cond_6a
    const v7, 0x7f0d0388

    .line 2408
    .line 2409
    .line 2410
    if-ne v4, v7, :cond_6b

    .line 2411
    .line 2412
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2413
    .line 2414
    const/4 v6, 0x1

    .line 2415
    invoke-virtual {v2, v0, v6}, Lׅ/hs;->х(Ljava/lang/Object;Z)V

    .line 2416
    .line 2417
    .line 2418
    return-void

    .line 2419
    :cond_6b
    const v7, 0x7f0d0072

    .line 2420
    .line 2421
    .line 2422
    if-ne v4, v7, :cond_6f

    .line 2423
    .line 2424
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2425
    .line 2426
    instance-of v2, v0, Ljava/lang/Long;

    .line 2427
    .line 2428
    if-nez v2, :cond_6c

    .line 2429
    .line 2430
    goto/16 :goto_2e

    .line 2431
    .line 2432
    :cond_6c
    check-cast v0, Ljava/lang/Long;

    .line 2433
    .line 2434
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 2435
    .line 2436
    .line 2437
    move-result-wide v6

    .line 2438
    const-wide/16 v27, 0x0

    .line 2439
    .line 2440
    cmp-long v0, v6, v27

    .line 2441
    .line 2442
    if-eqz v0, :cond_a4

    .line 2443
    .line 2444
    invoke-virtual {v3}, Lׅ/mg1;->getPlaylists()Lׅ/ri1;

    .line 2445
    .line 2446
    .line 2447
    move-result-object v2

    .line 2448
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2449
    .line 2450
    .line 2451
    if-nez v0, :cond_6d

    .line 2452
    .line 2453
    const/4 v0, 0x0

    .line 2454
    goto :goto_27

    .line 2455
    :cond_6d
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 2456
    .line 2457
    .line 2458
    move-result-object v0

    .line 2459
    filled-new-array {v0, v0}, [Ljava/lang/String;

    .line 2460
    .line 2461
    .line 2462
    move-result-object v0

    .line 2463
    invoke-virtual {v5}, Lcom/auris/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2464
    .line 2465
    .line 2466
    move-result-object v2

    .line 2467
    if-nez v2, :cond_6e

    .line 2468
    .line 2469
    const-string v0, "RestProvider"

    .line 2470
    .line 2471
    const-string v2, "no db"

    .line 2472
    .line 2473
    invoke-static {v0, v2}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2474
    .line 2475
    .line 2476
    const/4 v0, 0x0

    .line 2477
    goto :goto_26

    .line 2478
    :cond_6e
    const-string v3, "playlist_entries"

    .line 2479
    .line 2480
    const-string v4, "playlist_id=? AND EXISTS (SELECT 1 FROM playlist_entries AS t2 WHERE t2.playlist_id=? AND playlist_entries.folder_file_id=t2.folder_file_id AND playlist_entries._id>t2._id)"

    .line 2481
    .line 2482
    invoke-virtual {v2, v3, v4, v0}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 2483
    .line 2484
    .line 2485
    move-result v0

    .line 2486
    :goto_26
    sget-object v2, Lׅ/ri1;->x:[Ljava/lang/String;

    .line 2487
    .line 2488
    invoke-virtual {v5}, Lcom/auris/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2489
    .line 2490
    .line 2491
    move-result-object v2

    .line 2492
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 2493
    .line 2494
    .line 2495
    invoke-static {v2, v6, v7}, Lׅ/kc0;->Х(Landroid/database/sqlite/SQLiteDatabase;J)V

    .line 2496
    .line 2497
    .line 2498
    :goto_27
    if-lez v0, :cond_a4

    .line 2499
    .line 2500
    const v2, 0x7f0d015b

    .line 2501
    .line 2502
    .line 2503
    invoke-static {v10, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 2504
    .line 2505
    .line 2506
    move-result-object v0

    .line 2507
    const v5, 0x7f0d0049

    .line 2508
    .line 2509
    .line 2510
    const/16 v6, 0x20

    .line 2511
    .line 2512
    const/4 v9, 0x0

    .line 2513
    invoke-interface {v0, v5, v6, v14, v9}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2514
    .line 2515
    .line 2516
    return-void

    .line 2517
    :cond_6f
    const v7, 0x7f0d0074

    .line 2518
    .line 2519
    .line 2520
    if-ne v4, v7, :cond_73

    .line 2521
    .line 2522
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 2523
    .line 2524
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2525
    .line 2526
    instance-of v4, v0, Landroid/net/Uri;

    .line 2527
    .line 2528
    if-nez v4, :cond_70

    .line 2529
    .line 2530
    goto/16 :goto_2e

    .line 2531
    .line 2532
    :cond_70
    check-cast v0, Landroid/net/Uri;

    .line 2533
    .line 2534
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2535
    .line 2536
    .line 2537
    invoke-virtual {v0}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 2538
    .line 2539
    .line 2540
    move-result-object v4

    .line 2541
    invoke-static {v3, v4}, Lׅ/su0;->А(Lׅ/fj1;Ljava/util/List;)Lׅ/aj1;

    .line 2542
    .line 2543
    .line 2544
    move-result-object v3

    .line 2545
    invoke-static {v3}, Lׅ/cy0;->L(Lׅ/aj1;)Lׅ/lf1;

    .line 2546
    .line 2547
    .line 2548
    move-result-object v3

    .line 2549
    instance-of v4, v3, Lׅ/bi1;

    .line 2550
    .line 2551
    if-nez v4, :cond_71

    .line 2552
    .line 2553
    goto/16 :goto_2e

    .line 2554
    .line 2555
    :cond_71
    move-object v4, v3

    .line 2556
    check-cast v4, Lׅ/bi1;

    .line 2557
    .line 2558
    invoke-interface {v4, v5, v0, v2}, Lׅ/bi1;->S(Lcom/auris/audioplayer/rest/RestProvider;Landroid/net/Uri;I)Z

    .line 2559
    .line 2560
    .line 2561
    move-result v0

    .line 2562
    if-eqz v0, :cond_a4

    .line 2563
    .line 2564
    instance-of v0, v3, Lׅ/ui1;

    .line 2565
    .line 2566
    if-eqz v0, :cond_72

    .line 2567
    .line 2568
    const v2, 0x7f0d0034

    .line 2569
    .line 2570
    .line 2571
    invoke-static {v10, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 2572
    .line 2573
    .line 2574
    move-result-object v0

    .line 2575
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2576
    .line 2577
    const v4, 0x7f0d00d1

    .line 2578
    .line 2579
    .line 2580
    invoke-interface {v0, v4, v14, v14, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2581
    .line 2582
    .line 2583
    :cond_72
    const v2, 0x7f0d015b

    .line 2584
    .line 2585
    .line 2586
    invoke-static {v10, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 2587
    .line 2588
    .line 2589
    move-result-object v0

    .line 2590
    const v5, 0x7f0d0049

    .line 2591
    .line 2592
    .line 2593
    invoke-interface {v0, v5, v14, v14, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2594
    .line 2595
    .line 2596
    return-void

    .line 2597
    :cond_73
    const v7, 0x7f0d0066

    .line 2598
    .line 2599
    .line 2600
    if-ne v4, v7, :cond_77

    .line 2601
    .line 2602
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2603
    .line 2604
    instance-of v2, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 2605
    .line 2606
    if-nez v2, :cond_74

    .line 2607
    .line 2608
    goto/16 :goto_2e

    .line 2609
    .line 2610
    :cond_74
    check-cast v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 2611
    .line 2612
    iget-object v2, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 2613
    .line 2614
    iget-object v0, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 2615
    .line 2616
    const-string v4, "poses"

    .line 2617
    .line 2618
    invoke-virtual {v0, v4}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 2619
    .line 2620
    .line 2621
    move-result-object v0

    .line 2622
    if-eqz v0, :cond_a4

    .line 2623
    .line 2624
    array-length v4, v0

    .line 2625
    const/4 v6, 0x1

    .line 2626
    if-gt v4, v6, :cond_75

    .line 2627
    .line 2628
    goto/16 :goto_2e

    .line 2629
    .line 2630
    :cond_75
    invoke-virtual {v3, v2}, Lׅ/mg1;->y(Landroid/net/Uri;)Lׅ/ci1;

    .line 2631
    .line 2632
    .line 2633
    move-result-object v3

    .line 2634
    instance-of v4, v3, Lׅ/bi1;

    .line 2635
    .line 2636
    if-nez v4, :cond_76

    .line 2637
    .line 2638
    goto/16 :goto_2e

    .line 2639
    .line 2640
    :cond_76
    move-object v4, v3

    .line 2641
    check-cast v4, Lׅ/bi1;

    .line 2642
    .line 2643
    invoke-interface {v4, v5, v2, v0}, Lׅ/bi1;->р(Lcom/auris/audioplayer/rest/RestProvider;Landroid/net/Uri;[I)Z

    .line 2644
    .line 2645
    .line 2646
    invoke-virtual {v2}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 2647
    .line 2648
    .line 2649
    move-result-object v0

    .line 2650
    const/4 v9, 0x0

    .line 2651
    invoke-virtual {v0, v9}, Landroid/net/Uri$Builder;->encodedQuery(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 2652
    .line 2653
    .line 2654
    move-result-object v0

    .line 2655
    invoke-virtual {v0, v9}, Landroid/net/Uri$Builder;->encodedFragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 2656
    .line 2657
    .line 2658
    move-result-object v0

    .line 2659
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 2660
    .line 2661
    .line 2662
    move-result-object v5

    .line 2663
    new-instance v4, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 2664
    .line 2665
    const/4 v8, 0x0

    .line 2666
    const/16 v9, 0x1e

    .line 2667
    .line 2668
    const/4 v6, 0x0

    .line 2669
    const/4 v7, 0x0

    .line 2670
    invoke-direct/range {v4 .. v9}, Lcom/auris/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 2671
    .line 2672
    .line 2673
    const v2, 0x7f0d015b

    .line 2674
    .line 2675
    .line 2676
    invoke-static {v10, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 2677
    .line 2678
    .line 2679
    move-result-object v0

    .line 2680
    const/4 v2, 0x0

    .line 2681
    const v5, 0x7f0d0049

    .line 2682
    .line 2683
    .line 2684
    invoke-interface {v0, v5, v2, v2, v4}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2685
    .line 2686
    .line 2687
    instance-of v0, v3, Lׅ/ui1;

    .line 2688
    .line 2689
    if-eqz v0, :cond_a4

    .line 2690
    .line 2691
    const v3, 0x7f0d0034

    .line 2692
    .line 2693
    .line 2694
    invoke-static {v10, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 2695
    .line 2696
    .line 2697
    move-result-object v0

    .line 2698
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2699
    .line 2700
    const v4, 0x7f0d00d1

    .line 2701
    .line 2702
    .line 2703
    invoke-interface {v0, v4, v2, v2, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2704
    .line 2705
    .line 2706
    return-void

    .line 2707
    :cond_77
    const v7, 0x7f0d0067

    .line 2708
    .line 2709
    .line 2710
    if-ne v4, v7, :cond_7b

    .line 2711
    .line 2712
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2713
    .line 2714
    instance-of v2, v0, Landroid/net/Uri;

    .line 2715
    .line 2716
    if-nez v2, :cond_78

    .line 2717
    .line 2718
    goto/16 :goto_2e

    .line 2719
    .line 2720
    :cond_78
    check-cast v0, Landroid/net/Uri;

    .line 2721
    .line 2722
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2723
    .line 2724
    .line 2725
    invoke-virtual {v0}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 2726
    .line 2727
    .line 2728
    move-result-object v2

    .line 2729
    invoke-static {v3, v2}, Lׅ/su0;->А(Lׅ/fj1;Ljava/util/List;)Lׅ/aj1;

    .line 2730
    .line 2731
    .line 2732
    move-result-object v2

    .line 2733
    invoke-static {v2}, Lׅ/cy0;->L(Lׅ/aj1;)Lׅ/lf1;

    .line 2734
    .line 2735
    .line 2736
    move-result-object v2

    .line 2737
    instance-of v3, v2, Lׅ/si1;

    .line 2738
    .line 2739
    if-eqz v3, :cond_79

    .line 2740
    .line 2741
    check-cast v2, Lׅ/si1;

    .line 2742
    .line 2743
    iget-object v2, v2, Lׅ/si1;->Н:Lׅ/ri1;

    .line 2744
    .line 2745
    :cond_79
    instance-of v2, v2, Lׅ/ri1;

    .line 2746
    .line 2747
    if-nez v2, :cond_7a

    .line 2748
    .line 2749
    goto/16 :goto_2e

    .line 2750
    .line 2751
    :cond_7a
    invoke-virtual {v5}, Lcom/auris/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2752
    .line 2753
    .line 2754
    move-result-object v2

    .line 2755
    new-instance v3, Lׅ/a61;

    .line 2756
    .line 2757
    sget-object v4, Lׅ/b40;->a1:Lׅ/xu1;

    .line 2758
    .line 2759
    iget-boolean v4, v4, Lׅ/ih;->А:Z

    .line 2760
    .line 2761
    invoke-direct {v3, v4}, Lׅ/a61;-><init>(Z)V

    .line 2762
    .line 2763
    .line 2764
    const/4 v6, 0x1

    .line 2765
    invoke-static {v6, v0}, Lׅ/n12;->К(ILandroid/net/Uri;)J

    .line 2766
    .line 2767
    .line 2768
    move-result-wide v4

    .line 2769
    invoke-virtual {v3, v10, v2, v4, v5}, Lׅ/a61;->В(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;J)V

    .line 2770
    .line 2771
    .line 2772
    return-void

    .line 2773
    :cond_7b
    const v7, 0x7f0d0230

    .line 2774
    .line 2775
    .line 2776
    const v11, 0x7f0d004d

    .line 2777
    .line 2778
    .line 2779
    if-ne v4, v7, :cond_7f

    .line 2780
    .line 2781
    iget-object v2, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2782
    .line 2783
    iget v4, v0, Landroid/os/Message;->arg1:I

    .line 2784
    .line 2785
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 2786
    .line 2787
    invoke-static {v10, v9}, Lcom/auris/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 2788
    .line 2789
    .line 2790
    move-result-object v7

    .line 2791
    const v8, 0x7f0d00a2

    .line 2792
    .line 2793
    .line 2794
    invoke-interface {v7, v8}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 2795
    .line 2796
    .line 2797
    move-result-object v7

    .line 2798
    check-cast v7, Lׅ/z22;

    .line 2799
    .line 2800
    if-eqz v7, :cond_7c

    .line 2801
    .line 2802
    iget v12, v7, Lׅ/z22;->Р:I

    .line 2803
    .line 2804
    goto :goto_28

    .line 2805
    :cond_7c
    const/4 v12, 0x0

    .line 2806
    :goto_28
    instance-of v7, v2, Landroid/net/Uri;

    .line 2807
    .line 2808
    if-nez v7, :cond_7d

    .line 2809
    .line 2810
    goto/16 :goto_2e

    .line 2811
    .line 2812
    :cond_7d
    check-cast v2, Landroid/net/Uri;

    .line 2813
    .line 2814
    invoke-virtual {v3, v2}, Lׅ/mg1;->y(Landroid/net/Uri;)Lׅ/ci1;

    .line 2815
    .line 2816
    .line 2817
    move-result-object v3

    .line 2818
    instance-of v7, v3, Lׅ/tf1;

    .line 2819
    .line 2820
    if-nez v7, :cond_7e

    .line 2821
    .line 2822
    goto/16 :goto_2e

    .line 2823
    .line 2824
    :cond_7e
    check-cast v3, Lׅ/tf1;

    .line 2825
    .line 2826
    invoke-virtual {v3, v5, v2, v4, v12}, Lׅ/uf1;->q1(Lcom/auris/audioplayer/rest/RestProvider;Landroid/net/Uri;II)I

    .line 2827
    .line 2828
    .line 2829
    move-result v3

    .line 2830
    const/4 v4, -0x1

    .line 2831
    if-eq v3, v4, :cond_a4

    .line 2832
    .line 2833
    const/high16 v4, 0x20000000

    .line 2834
    .line 2835
    or-int/2addr v0, v4

    .line 2836
    invoke-static {v10, v6}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 2837
    .line 2838
    .line 2839
    move-result-object v4

    .line 2840
    invoke-interface {v4, v11, v3, v0, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2841
    .line 2842
    .line 2843
    return-void

    .line 2844
    :cond_7f
    const v7, 0x7f0d0312

    .line 2845
    .line 2846
    .line 2847
    if-ne v4, v7, :cond_8d

    .line 2848
    .line 2849
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2850
    .line 2851
    iget-object v3, v2, Lׅ/hs;->x:Lׅ/mg1;

    .line 2852
    .line 2853
    instance-of v4, v0, Landroid/net/Uri;

    .line 2854
    .line 2855
    if-nez v4, :cond_80

    .line 2856
    .line 2857
    goto/16 :goto_2c

    .line 2858
    .line 2859
    :cond_80
    check-cast v0, Landroid/net/Uri;

    .line 2860
    .line 2861
    invoke-virtual {v3, v0}, Lׅ/mg1;->y(Landroid/net/Uri;)Lׅ/ci1;

    .line 2862
    .line 2863
    .line 2864
    move-result-object v4

    .line 2865
    if-nez v4, :cond_81

    .line 2866
    .line 2867
    goto/16 :goto_2c

    .line 2868
    .line 2869
    :cond_81
    const-string v5, "name"

    .line 2870
    .line 2871
    invoke-virtual {v0, v5}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 2872
    .line 2873
    .line 2874
    move-result-object v5

    .line 2875
    invoke-static {v5}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2876
    .line 2877
    .line 2878
    move-result v7

    .line 2879
    if-eqz v7, :cond_82

    .line 2880
    .line 2881
    goto/16 :goto_2c

    .line 2882
    .line 2883
    :cond_82
    invoke-interface {v4}, Lׅ/ci1;->e()Ljava/lang/String;

    .line 2884
    .line 2885
    .line 2886
    move-result-object v7

    .line 2887
    invoke-interface {v4}, Lׅ/ci1;->U()Ljava/lang/String;

    .line 2888
    .line 2889
    .line 2890
    move-result-object v8

    .line 2891
    instance-of v9, v4, Lׅ/cg1;

    .line 2892
    .line 2893
    if-eqz v9, :cond_84

    .line 2894
    .line 2895
    invoke-static {v5}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 2896
    .line 2897
    .line 2898
    move-result v7

    .line 2899
    if-eqz v7, :cond_83

    .line 2900
    .line 2901
    invoke-virtual {v3}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 2902
    .line 2903
    .line 2904
    move-result-object v3

    .line 2905
    const-string v7, "folder_files.file_path"

    .line 2906
    .line 2907
    const-string v8, "folder_id"

    .line 2908
    .line 2909
    goto :goto_29

    .line 2910
    :cond_83
    invoke-static {v5}, Lׅ/uh;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 2911
    .line 2912
    .line 2913
    move-result-object v5

    .line 2914
    const-string v7, "path"

    .line 2915
    .line 2916
    :cond_84
    move-object v3, v4

    .line 2917
    :goto_29
    new-instance v9, Ljava/lang/StringBuilder;

    .line 2918
    .line 2919
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 2920
    .line 2921
    .line 2922
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2923
    .line 2924
    .line 2925
    const-string v7, "=? COLLATE NOCASE"

    .line 2926
    .line 2927
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2928
    .line 2929
    .line 2930
    new-instance v7, Ljava/util/ArrayList;

    .line 2931
    .line 2932
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 2933
    .line 2934
    .line 2935
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2936
    .line 2937
    .line 2938
    instance-of v5, v4, Lׅ/se1;

    .line 2939
    .line 2940
    if-eqz v5, :cond_89

    .line 2941
    .line 2942
    const-string v5, "album_artist"

    .line 2943
    .line 2944
    invoke-virtual {v0, v5}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 2945
    .line 2946
    .line 2947
    move-result-object v5

    .line 2948
    const-string v10, "artist"

    .line 2949
    .line 2950
    invoke-virtual {v0, v10}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 2951
    .line 2952
    .line 2953
    move-result-object v10

    .line 2954
    invoke-static {v5}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2955
    .line 2956
    .line 2957
    move-result v12

    .line 2958
    if-eqz v12, :cond_85

    .line 2959
    .line 2960
    invoke-static {v10}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2961
    .line 2962
    .line 2963
    move-result v12

    .line 2964
    if-nez v12, :cond_89

    .line 2965
    .line 2966
    :cond_85
    const-string v12, " AND ("

    .line 2967
    .line 2968
    invoke-virtual {v9, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2969
    .line 2970
    .line 2971
    invoke-static {v5}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2972
    .line 2973
    .line 2974
    move-result v12

    .line 2975
    const-string v13, "artists.artist=? COLLATE NOCASE"

    .line 2976
    .line 2977
    if-nez v12, :cond_86

    .line 2978
    .line 2979
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2980
    .line 2981
    .line 2982
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2983
    .line 2984
    .line 2985
    const/16 v25, 0x1

    .line 2986
    .line 2987
    goto :goto_2a

    .line 2988
    :cond_86
    const/16 v25, 0x0

    .line 2989
    .line 2990
    :goto_2a
    invoke-static {v10}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2991
    .line 2992
    .line 2993
    move-result v5

    .line 2994
    if-nez v5, :cond_88

    .line 2995
    .line 2996
    if-eqz v25, :cond_87

    .line 2997
    .line 2998
    const-string v5, " OR "

    .line 2999
    .line 3000
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3001
    .line 3002
    .line 3003
    :cond_87
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3004
    .line 3005
    .line 3006
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 3007
    .line 3008
    .line 3009
    :cond_88
    const-string v5, ")"

    .line 3010
    .line 3011
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3012
    .line 3013
    .line 3014
    :cond_89
    iget-object v5, v2, Lׅ/hs;->X:Lcom/auris/audioplayer/rest/RestProvider;

    .line 3015
    .line 3016
    invoke-interface {v3}, Lׅ/lf1;->A0()Landroid/net/Uri;

    .line 3017
    .line 3018
    .line 3019
    move-result-object v26

    .line 3020
    filled-new-array {v8}, [Ljava/lang/String;

    .line 3021
    .line 3022
    .line 3023
    move-result-object v27

    .line 3024
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 3025
    .line 3026
    .line 3027
    move-result-object v28

    .line 3028
    const/4 v3, 0x0

    .line 3029
    new-array v8, v3, [Ljava/lang/String;

    .line 3030
    .line 3031
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 3032
    .line 3033
    .line 3034
    move-result-object v7

    .line 3035
    move-object/from16 v29, v7

    .line 3036
    .line 3037
    check-cast v29, [Ljava/lang/String;

    .line 3038
    .line 3039
    const-string v30, "1 LIMIT 1"

    .line 3040
    .line 3041
    const/16 v31, 0x0

    .line 3042
    .line 3043
    move-object/from16 v25, v5

    .line 3044
    .line 3045
    invoke-virtual/range {v25 .. v31}, Lcom/auris/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 3046
    .line 3047
    .line 3048
    move-result-object v5

    .line 3049
    if-eqz v5, :cond_8c

    .line 3050
    .line 3051
    invoke-interface {v5}, Landroid/database/Cursor;->moveToFirst()Z

    .line 3052
    .line 3053
    .line 3054
    move-result v7

    .line 3055
    if-eqz v7, :cond_8b

    .line 3056
    .line 3057
    invoke-interface {v5, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 3058
    .line 3059
    .line 3060
    move-result-wide v19

    .line 3061
    instance-of v3, v4, Lׅ/bh1;

    .line 3062
    .line 3063
    if-eqz v3, :cond_8a

    .line 3064
    .line 3065
    move-object/from16 v18, v4

    .line 3066
    .line 3067
    check-cast v18, Lׅ/bh1;

    .line 3068
    .line 3069
    invoke-interface {v4, v0}, Lׅ/ci1;->х(Landroid/net/Uri;)J

    .line 3070
    .line 3071
    .line 3072
    move-result-wide v21

    .line 3073
    const/16 v23, -0x1

    .line 3074
    .line 3075
    invoke-interface/range {v18 .. v23}, Lׅ/bh1;->N(JJI)Landroid/net/Uri$Builder;

    .line 3076
    .line 3077
    .line 3078
    move-result-object v0

    .line 3079
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 3080
    .line 3081
    .line 3082
    move-result-object v0

    .line 3083
    goto :goto_2b

    .line 3084
    :cond_8a
    move-wide/from16 v7, v19

    .line 3085
    .line 3086
    const/4 v0, -0x1

    .line 3087
    invoke-interface {v4, v0, v7, v8}, Lׅ/lf1;->n0(IJ)Landroid/net/Uri$Builder;

    .line 3088
    .line 3089
    .line 3090
    move-result-object v0

    .line 3091
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 3092
    .line 3093
    .line 3094
    move-result-object v0

    .line 3095
    :goto_2b
    iget-object v2, v2, Lׅ/hs;->K:Landroid/content/Context;

    .line 3096
    .line 3097
    invoke-static {v2, v6}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 3098
    .line 3099
    .line 3100
    move-result-object v2

    .line 3101
    const/4 v3, 0x0

    .line 3102
    invoke-interface {v2, v11, v3, v3, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 3103
    .line 3104
    .line 3105
    :cond_8b
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 3106
    .line 3107
    .line 3108
    :cond_8c
    :goto_2c
    return-void

    .line 3109
    :cond_8d
    const v7, 0x7f0d0360

    .line 3110
    .line 3111
    .line 3112
    if-ne v4, v7, :cond_93

    .line 3113
    .line 3114
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3115
    .line 3116
    instance-of v2, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 3117
    .line 3118
    if-nez v2, :cond_8e

    .line 3119
    .line 3120
    goto/16 :goto_2e

    .line 3121
    .line 3122
    :cond_8e
    check-cast v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 3123
    .line 3124
    iget-object v2, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->X:Landroid/content/ContentValues;

    .line 3125
    .line 3126
    if-nez v2, :cond_8f

    .line 3127
    .line 3128
    goto/16 :goto_2e

    .line 3129
    .line 3130
    :cond_8f
    iget-object v2, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->A:[J

    .line 3131
    .line 3132
    array-length v2, v2

    .line 3133
    const/4 v6, 0x1

    .line 3134
    if-eq v2, v6, :cond_90

    .line 3135
    .line 3136
    goto/16 :goto_2e

    .line 3137
    .line 3138
    :cond_90
    iget-object v2, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 3139
    .line 3140
    invoke-virtual {v3, v2}, Lׅ/mg1;->y(Landroid/net/Uri;)Lׅ/ci1;

    .line 3141
    .line 3142
    .line 3143
    move-result-object v2

    .line 3144
    instance-of v3, v2, Lׅ/jh1;

    .line 3145
    .line 3146
    if-nez v3, :cond_91

    .line 3147
    .line 3148
    if-eqz v2, :cond_91

    .line 3149
    .line 3150
    invoke-interface {v2}, Lׅ/lf1;->j0()Lׅ/ci1;

    .line 3151
    .line 3152
    .line 3153
    move-result-object v2

    .line 3154
    :cond_91
    instance-of v3, v2, Lׅ/jh1;

    .line 3155
    .line 3156
    if-nez v3, :cond_92

    .line 3157
    .line 3158
    goto/16 :goto_2e

    .line 3159
    .line 3160
    :cond_92
    invoke-virtual {v5}, Lcom/auris/audioplayer/rest/RestProvider;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 3161
    .line 3162
    .line 3163
    move-result-object v3

    .line 3164
    check-cast v2, Lׅ/jh1;

    .line 3165
    .line 3166
    invoke-interface {v2, v3, v0}, Lׅ/jh1;->b0(Landroid/database/sqlite/SQLiteDatabase;Lcom/auris/audioplayer/rest/library/UriAndIds;)Z

    .line 3167
    .line 3168
    .line 3169
    move-result v0

    .line 3170
    if-eqz v0, :cond_a4

    .line 3171
    .line 3172
    const v2, 0x7f0d015b

    .line 3173
    .line 3174
    .line 3175
    invoke-static {v10, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 3176
    .line 3177
    .line 3178
    move-result-object v0

    .line 3179
    const-string v2, "RestLibraryListMemorizable"

    .line 3180
    .line 3181
    const/4 v3, 0x0

    .line 3182
    const v5, 0x7f0d0049

    .line 3183
    .line 3184
    .line 3185
    invoke-interface {v0, v5, v3, v3, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 3186
    .line 3187
    .line 3188
    return-void

    .line 3189
    :cond_93
    const v3, 0x7f0d03ca

    .line 3190
    .line 3191
    .line 3192
    if-ne v4, v3, :cond_94

    .line 3193
    .line 3194
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 3195
    .line 3196
    invoke-virtual {v2, v0}, Lׅ/hs;->X(I)V

    .line 3197
    .line 3198
    .line 3199
    return-void

    .line 3200
    :cond_94
    const v3, 0x7f0d03cb

    .line 3201
    .line 3202
    .line 3203
    if-ne v4, v3, :cond_95

    .line 3204
    .line 3205
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3206
    .line 3207
    invoke-virtual {v2, v0}, Lׅ/hs;->A(Ljava/lang/Object;)V

    .line 3208
    .line 3209
    .line 3210
    return-void

    .line 3211
    :cond_95
    const v3, 0x7f0d03cc

    .line 3212
    .line 3213
    .line 3214
    if-ne v4, v3, :cond_96

    .line 3215
    .line 3216
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3217
    .line 3218
    invoke-virtual {v2, v0}, Lׅ/hs;->р(Ljava/lang/Object;)V

    .line 3219
    .line 3220
    .line 3221
    return-void

    .line 3222
    :cond_96
    const/4 v7, 0x1

    .line 3223
    if-ne v4, v7, :cond_97

    .line 3224
    .line 3225
    iget-object v2, v2, Lׅ/hs;->P:Lׅ/e;

    .line 3226
    .line 3227
    if-eqz v2, :cond_a4

    .line 3228
    .line 3229
    invoke-virtual {v2, v0}, Lׅ/e;->B(Landroid/os/Message;)V

    .line 3230
    .line 3231
    .line 3232
    return-void

    .line 3233
    :cond_97
    const v3, 0x7f0d03d3

    .line 3234
    .line 3235
    .line 3236
    if-ne v4, v3, :cond_98

    .line 3237
    .line 3238
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3239
    .line 3240
    instance-of v4, v3, Landroid/content/Intent;

    .line 3241
    .line 3242
    if-eqz v4, :cond_a4

    .line 3243
    .line 3244
    check-cast v3, Landroid/content/Intent;

    .line 3245
    .line 3246
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 3247
    .line 3248
    invoke-virtual {v2, v3, v0}, Lׅ/hs;->у(Landroid/content/Intent;I)V

    .line 3249
    .line 3250
    .line 3251
    return-void

    .line 3252
    :cond_98
    const v3, 0x7f0d03f0

    .line 3253
    .line 3254
    .line 3255
    if-ne v4, v3, :cond_99

    .line 3256
    .line 3257
    invoke-virtual {v2}, Lׅ/hs;->K()V

    .line 3258
    .line 3259
    .line 3260
    return-void

    .line 3261
    :cond_99
    const v3, 0x7f0d0447

    .line 3262
    .line 3263
    .line 3264
    if-ne v4, v3, :cond_9a

    .line 3265
    .line 3266
    invoke-virtual {v2}, Lׅ/hs;->К()V

    .line 3267
    .line 3268
    .line 3269
    return-void

    .line 3270
    :cond_9a
    const v3, 0x7f0d03f2

    .line 3271
    .line 3272
    .line 3273
    if-ne v4, v3, :cond_9b

    .line 3274
    .line 3275
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3276
    .line 3277
    instance-of v4, v3, [Ljava/lang/Object;

    .line 3278
    .line 3279
    if-eqz v4, :cond_a4

    .line 3280
    .line 3281
    iget v4, v0, Landroid/os/Message;->arg1:I

    .line 3282
    .line 3283
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 3284
    .line 3285
    check-cast v3, [Ljava/lang/Object;

    .line 3286
    .line 3287
    invoke-virtual {v2, v4, v0, v3}, Lׅ/hs;->Н(II[Ljava/lang/Object;)V

    .line 3288
    .line 3289
    .line 3290
    return-void

    .line 3291
    :cond_9b
    const v3, 0x7f0d0468

    .line 3292
    .line 3293
    .line 3294
    if-ne v4, v3, :cond_9c

    .line 3295
    .line 3296
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3297
    .line 3298
    instance-of v4, v3, Lׅ/v81;

    .line 3299
    .line 3300
    if-eqz v4, :cond_a4

    .line 3301
    .line 3302
    iget v4, v0, Landroid/os/Message;->arg1:I

    .line 3303
    .line 3304
    int-to-long v4, v4

    .line 3305
    const/16 v18, 0x20

    .line 3306
    .line 3307
    shl-long v4, v4, v18

    .line 3308
    .line 3309
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 3310
    .line 3311
    int-to-long v6, v0

    .line 3312
    const-wide v8, 0xffffffffL

    .line 3313
    .line 3314
    .line 3315
    .line 3316
    .line 3317
    and-long/2addr v6, v8

    .line 3318
    or-long/2addr v4, v6

    .line 3319
    check-cast v3, Lׅ/v81;

    .line 3320
    .line 3321
    invoke-virtual {v2, v4, v5, v3}, Lׅ/hs;->P(JLׅ/v81;)V

    .line 3322
    .line 3323
    .line 3324
    return-void

    .line 3325
    :cond_9c
    const v3, 0x7f0d0469

    .line 3326
    .line 3327
    .line 3328
    if-ne v4, v3, :cond_9d

    .line 3329
    .line 3330
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3331
    .line 3332
    instance-of v2, v0, Lׅ/i52;

    .line 3333
    .line 3334
    if-eqz v2, :cond_a4

    .line 3335
    .line 3336
    check-cast v0, Lׅ/i52;

    .line 3337
    .line 3338
    iget-object v2, v0, Lׅ/i52;->В:Lׅ/lf1;

    .line 3339
    .line 3340
    instance-of v3, v2, Lׅ/ai1;

    .line 3341
    .line 3342
    if-eqz v3, :cond_a4

    .line 3343
    .line 3344
    invoke-virtual {v5}, Lcom/auris/audioplayer/rest/RestProvider;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 3345
    .line 3346
    .line 3347
    move-result-object v3

    .line 3348
    check-cast v2, Lׅ/ai1;

    .line 3349
    .line 3350
    iget-object v4, v0, Lׅ/i52;->B:Ljava/lang/String;

    .line 3351
    .line 3352
    iget-object v0, v0, Lׅ/i52;->А:Ljava/lang/String;

    .line 3353
    .line 3354
    invoke-interface {v2, v3, v4, v0}, Lׅ/ai1;->w(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 3355
    .line 3356
    .line 3357
    return-void

    .line 3358
    :cond_9d
    const v3, 0x7f0d046a

    .line 3359
    .line 3360
    .line 3361
    if-ne v4, v3, :cond_a0

    .line 3362
    .line 3363
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3364
    .line 3365
    instance-of v3, v0, Lׅ/vl;

    .line 3366
    .line 3367
    if-eqz v3, :cond_a4

    .line 3368
    .line 3369
    check-cast v0, Lׅ/vl;

    .line 3370
    .line 3371
    iget-object v3, v0, Lׅ/vl;->В:Lׅ/lf1;

    .line 3372
    .line 3373
    iget-boolean v4, v0, Lׅ/vl;->А:Z

    .line 3374
    .line 3375
    iget-object v0, v0, Lׅ/vl;->B:Ljava/lang/String;

    .line 3376
    .line 3377
    instance-of v5, v3, Lׅ/ai1;

    .line 3378
    .line 3379
    if-eqz v5, :cond_9e

    .line 3380
    .line 3381
    iget-object v5, v2, Lׅ/hs;->X:Lcom/auris/audioplayer/rest/RestProvider;

    .line 3382
    .line 3383
    invoke-virtual {v5}, Lcom/auris/audioplayer/rest/RestProvider;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 3384
    .line 3385
    .line 3386
    move-result-object v5

    .line 3387
    move-object v6, v3

    .line 3388
    check-cast v6, Lׅ/ai1;

    .line 3389
    .line 3390
    invoke-interface {v6, v5, v0, v4}, Lׅ/ai1;->x(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Z)Z

    .line 3391
    .line 3392
    .line 3393
    move-result v0

    .line 3394
    if-eqz v0, :cond_9f

    .line 3395
    .line 3396
    iget-object v0, v2, Lׅ/hs;->K:Landroid/content/Context;

    .line 3397
    .line 3398
    const v2, 0x7f0d015b

    .line 3399
    .line 3400
    .line 3401
    invoke-static {v0, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 3402
    .line 3403
    .line 3404
    move-result-object v0

    .line 3405
    const/4 v2, 0x0

    .line 3406
    const v5, 0x7f0d0049

    .line 3407
    .line 3408
    .line 3409
    invoke-interface {v0, v5, v2, v2, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 3410
    .line 3411
    .line 3412
    goto :goto_2d

    .line 3413
    :cond_9e
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3414
    .line 3415
    .line 3416
    :cond_9f
    :goto_2d
    return-void

    .line 3417
    :cond_a0
    const v3, 0x7f0d0439

    .line 3418
    .line 3419
    .line 3420
    if-ne v4, v3, :cond_a1

    .line 3421
    .line 3422
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3423
    .line 3424
    if-eqz v0, :cond_a4

    .line 3425
    .line 3426
    invoke-static {v5, v0}, Lׅ/yu0;->e(Lcom/auris/audioplayer/rest/RestProvider;Ljava/lang/Object;)V

    .line 3427
    .line 3428
    .line 3429
    return-void

    .line 3430
    :cond_a1
    const v3, 0x7f0d0515

    .line 3431
    .line 3432
    .line 3433
    if-ne v4, v3, :cond_a2

    .line 3434
    .line 3435
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 3436
    .line 3437
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3438
    .line 3439
    check-cast v0, Ljava/lang/String;

    .line 3440
    .line 3441
    sget-object v3, Lׅ/mo;->В:Lׅ/mo;

    .line 3442
    .line 3443
    invoke-virtual {v3, v10, v5, v2, v0}, Lׅ/mo;->В(Landroid/content/Context;Lcom/auris/audioplayer/rest/RestProvider;ILjava/lang/String;)V

    .line 3444
    .line 3445
    .line 3446
    return-void

    .line 3447
    :cond_a2
    const v3, 0x7f0d0509

    .line 3448
    .line 3449
    .line 3450
    if-ne v4, v3, :cond_a3

    .line 3451
    .line 3452
    iget v3, v0, Landroid/os/Message;->arg1:I

    .line 3453
    .line 3454
    iget v4, v0, Landroid/os/Message;->arg2:I

    .line 3455
    .line 3456
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3457
    .line 3458
    invoke-virtual {v2, v3, v4, v0}, Lׅ/hs;->H(IILjava/lang/Object;)V

    .line 3459
    .line 3460
    .line 3461
    return-void

    .line 3462
    :cond_a3
    const v3, 0x7f0d054b

    .line 3463
    .line 3464
    .line 3465
    if-ne v4, v3, :cond_a5

    .line 3466
    .line 3467
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3468
    .line 3469
    instance-of v3, v0, Lׅ/of1;

    .line 3470
    .line 3471
    if-eqz v3, :cond_a4

    .line 3472
    .line 3473
    check-cast v0, Lׅ/of1;

    .line 3474
    .line 3475
    invoke-static {v2, v0}, Lׅ/hs;->B(Lׅ/hs;Lׅ/of1;)V

    .line 3476
    .line 3477
    .line 3478
    :cond_a4
    :goto_2e
    return-void

    .line 3479
    :cond_a5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3480
    .line 3481
    const-string v2, "Not implemented yet msg=0x"

    .line 3482
    .line 3483
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 3484
    .line 3485
    .line 3486
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 3487
    .line 3488
    .line 3489
    move-result-object v2

    .line 3490
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3491
    .line 3492
    .line 3493
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 3494
    .line 3495
    .line 3496
    move-result-object v0

    .line 3497
    new-instance v2, Ljava/lang/Exception;

    .line 3498
    .line 3499
    invoke-direct {v2}, Ljava/lang/Exception;-><init>()V

    .line 3500
    .line 3501
    .line 3502
    invoke-static {v13, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 3503
    .line 3504
    .line 3505
    invoke-static {v10, v6}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 3506
    .line 3507
    .line 3508
    move-result-object v0

    .line 3509
    const-string v2, "Not implemented yet"

    .line 3510
    .line 3511
    invoke-interface {v0, v8, v14, v14, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 3512
    .line 3513
    .line 3514
    return-void

    .line 3515
    :cond_a6
    :goto_2f
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 3516
    .line 3517
    invoke-virtual {v2, v0}, Lׅ/hs;->Х(Ljava/lang/Object;)V

    .line 3518
    .line 3519
    .line 3520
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
    iget-object v0, p0, Lׅ/x8;->B:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/ys0;

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/ys0;->В:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter v0

    .line 13
    :try_start_0
    iget-object v1, p0, Lׅ/x8;->B:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Lׅ/ys0;

    .line 16
    .line 17
    iget-object v1, v1, Lׅ/ys0;->A:Ljava/lang/ref/WeakReference;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lׅ/zs0;

    .line 24
    .line 25
    iget-object v2, p0, Lׅ/x8;->B:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v2, Lׅ/ys0;

    .line 28
    .line 29
    iget-object v3, v2, Lׅ/ys0;->х:Lׅ/x8;

    .line 30
    .line 31
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {v1}, Lׅ/zs0;->B()Lׅ/ys0;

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
    check-cast p1, Lׅ/gt0;

    .line 46
    .line 47
    invoke-virtual {v1, p1}, Lׅ/zs0;->X(Lׅ/gt0;)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lׅ/x8;->B:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p1, Lׅ/ys0;

    .line 53
    .line 54
    invoke-virtual {p1, v1, v3}, Lׅ/ys0;->В(Lׅ/zs0;Landroid/os/Handler;)V

    .line 55
    .line 56
    .line 57
    const/4 p1, 0x0

    .line 58
    invoke-virtual {v1, p1}, Lׅ/zs0;->X(Lׅ/gt0;)V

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
    .locals 21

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
    const/4 v5, 0x0

    .line 10
    packed-switch v2, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    goto/16 :goto_9

    .line 14
    .line 15
    :pswitch_0
    iget-object v0, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lׅ/s;

    .line 18
    .line 19
    iget-object v2, v0, Lׅ/s;->К:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, Lׅ/vr;

    .line 22
    .line 23
    iget-object v3, v2, Lׅ/vr;->Н:Landroid/database/sqlite/SQLiteCursor;

    .line 24
    .line 25
    invoke-static {v3}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 26
    .line 27
    .line 28
    iget-object v2, v2, Lׅ/vr;->K:Landroid/database/sqlite/SQLiteCursor;

    .line 29
    .line 30
    invoke-static {v2}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, v0, Lׅ/s;->H:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Lׅ/l10;

    .line 36
    .line 37
    iget-object v2, v0, Lׅ/l10;->А:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v2, Landroid/database/sqlite/SQLiteCursor;

    .line 40
    .line 41
    invoke-static {v2}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 42
    .line 43
    .line 44
    iget-object v2, v0, Lׅ/l10;->A:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v2, Landroid/database/sqlite/SQLiteCursor;

    .line 47
    .line 48
    invoke-static {v2}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 49
    .line 50
    .line 51
    iput-object v5, v0, Lׅ/l10;->А:Ljava/lang/Object;

    .line 52
    .line 53
    iput-object v5, v0, Lׅ/l10;->A:Ljava/lang/Object;

    .line 54
    .line 55
    return-void

    .line 56
    :pswitch_1
    iget-object v0, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 57
    .line 58
    move-object v5, v0

    .line 59
    check-cast v5, Lׅ/s;

    .line 60
    .line 61
    iget-object v0, v5, Lׅ/s;->B:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Landroid/content/Context;

    .line 64
    .line 65
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const-string v2, "__RestProvider"

    .line 70
    .line 71
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const-string v2, "null cannot be cast to non-null type com.auris.audioplayer.rest.RestProvider"

    .line 76
    .line 77
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    check-cast v0, Lcom/auris/audioplayer/rest/RestProvider;

    .line 81
    .line 82
    invoke-virtual {v0}, Lcom/auris/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    :try_start_0
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    .line 91
    .line 92
    :try_start_1
    iget-object v0, v5, Lׅ/s;->B:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v0, Landroid/content/Context;

    .line 95
    .line 96
    invoke-static {v0, v2, v4}, Lׅ/qq0;->T(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Z)V

    .line 97
    .line 98
    .line 99
    iget-object v0, v5, Lׅ/s;->B:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v0, Landroid/content/Context;

    .line 102
    .line 103
    invoke-static {v0, v2, v3}, Lׅ/qq0;->К(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Z)V

    .line 104
    .line 105
    .line 106
    invoke-static {v0, v2, v4}, Lׅ/qq0;->К(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Z)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 110
    .line 111
    .line 112
    :try_start_2
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :catchall_0
    move-exception v0

    .line 117
    goto :goto_0

    .line 118
    :catchall_1
    move-exception v0

    .line 119
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 120
    .line 121
    .line 122
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 123
    :goto_0
    const-string v3, "DSPIPresetState"

    .line 124
    .line 125
    const-string v6, ""

    .line 126
    .line 127
    invoke-static {v3, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 128
    .line 129
    .line 130
    :goto_1
    new-instance v0, Lׅ/ha;

    .line 131
    .line 132
    iget-object v3, v5, Lׅ/s;->B:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast v3, Landroid/content/Context;

    .line 135
    .line 136
    invoke-direct {v0, v3, v2}, Lׅ/ha;-><init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, v4}, Lׅ/ha;->A(Z)V

    .line 140
    .line 141
    .line 142
    iget-object v2, v5, Lׅ/s;->X:Ljava/lang/Object;

    .line 143
    .line 144
    monitor-enter v2

    .line 145
    :try_start_3
    iget-object v0, v5, Lׅ/s;->y:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v0, Lׅ/tr;

    .line 148
    .line 149
    iget-wide v8, v0, Lׅ/tr;->В:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 150
    .line 151
    monitor-exit v2

    .line 152
    const/4 v7, 0x0

    .line 153
    const/4 v15, 0x0

    .line 154
    const/4 v6, 0x1

    .line 155
    const/16 v10, 0xff

    .line 156
    .line 157
    const/4 v11, 0x0

    .line 158
    const-wide/16 v12, 0x0

    .line 159
    .line 160
    const/4 v14, 0x0

    .line 161
    invoke-virtual/range {v5 .. v15}, Lׅ/s;->o(ZZJILjava/lang/String;JZZ)V

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :catchall_2
    move-exception v0

    .line 166
    monitor-exit v2

    .line 167
    throw v0

    .line 168
    :pswitch_2
    iget-object v0, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 169
    .line 170
    check-cast v0, Lׅ/s;

    .line 171
    .line 172
    invoke-static {v0}, Lׅ/s;->А(Lׅ/s;)V

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    :pswitch_3
    iget-object v2, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 177
    .line 178
    instance-of v6, v2, Lׅ/k10;

    .line 179
    .line 180
    if-eqz v6, :cond_10

    .line 181
    .line 182
    iget-object v6, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 183
    .line 184
    move-object v7, v6

    .line 185
    check-cast v7, Lׅ/s;

    .line 186
    .line 187
    check-cast v2, Lׅ/k10;

    .line 188
    .line 189
    sget-object v6, Lׅ/j10;->A:Lׅ/lc0;

    .line 190
    .line 191
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 192
    .line 193
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 194
    .line 195
    .line 196
    sget-object v6, Lׅ/j10;->x:Lׅ/j10;

    .line 197
    .line 198
    const/4 v8, -0x1

    .line 199
    if-ne v0, v4, :cond_0

    .line 200
    .line 201
    move-object v0, v6

    .line 202
    goto :goto_3

    .line 203
    :cond_0
    sget-object v9, Lׅ/j10;->y:Lׅ/j10;

    .line 204
    .line 205
    if-ne v0, v8, :cond_1

    .line 206
    .line 207
    :goto_2
    move-object v0, v9

    .line 208
    goto :goto_3

    .line 209
    :cond_1
    sget-object v9, Lׅ/j10;->X:Lׅ/j10;

    .line 210
    .line 211
    goto :goto_2

    .line 212
    :goto_3
    iget-object v9, v7, Lׅ/s;->К:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast v9, Lׅ/vr;

    .line 215
    .line 216
    iget v10, v9, Lׅ/vr;->у:I

    .line 217
    .line 218
    iget-object v11, v9, Lׅ/vr;->К:Ljava/lang/String;

    .line 219
    .line 220
    iget v12, v2, Lׅ/k10;->B:I

    .line 221
    .line 222
    invoke-static {v12}, Lׅ/su0;->Н(I)Z

    .line 223
    .line 224
    .line 225
    move-result v12

    .line 226
    if-eqz v12, :cond_2

    .line 227
    .line 228
    iget v10, v2, Lׅ/k10;->B:I

    .line 229
    .line 230
    iget-object v11, v2, Lׅ/k10;->А:Ljava/lang/String;

    .line 231
    .line 232
    :cond_2
    iget v12, v9, Lׅ/vr;->у:I

    .line 233
    .line 234
    if-ne v10, v12, :cond_3

    .line 235
    .line 236
    iget-object v9, v9, Lׅ/vr;->К:Ljava/lang/String;

    .line 237
    .line 238
    invoke-static {v11, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v9

    .line 242
    if-eqz v9, :cond_3

    .line 243
    .line 244
    move v9, v10

    .line 245
    move-object v12, v11

    .line 246
    iget-wide v10, v2, Lׅ/yw0;->В:J

    .line 247
    .line 248
    move v13, v9

    .line 249
    const/4 v9, 0x0

    .line 250
    const/16 v17, 0x0

    .line 251
    .line 252
    const/4 v14, -0x1

    .line 253
    const/4 v8, 0x1

    .line 254
    move-object v15, v12

    .line 255
    const/16 v12, 0xff

    .line 256
    .line 257
    move/from16 v16, v13

    .line 258
    .line 259
    const/4 v13, 0x0

    .line 260
    move-object/from16 v18, v15

    .line 261
    .line 262
    const/16 v19, -0x1

    .line 263
    .line 264
    const-wide/16 v14, 0x0

    .line 265
    .line 266
    move/from16 v20, v16

    .line 267
    .line 268
    const/16 v16, 0x1

    .line 269
    .line 270
    move-object/from16 v3, v18

    .line 271
    .line 272
    move/from16 v5, v20

    .line 273
    .line 274
    invoke-virtual/range {v7 .. v17}, Lׅ/s;->o(ZZJILjava/lang/String;JZZ)V

    .line 275
    .line 276
    .line 277
    goto :goto_4

    .line 278
    :cond_3
    move v5, v10

    .line 279
    move-object v3, v11

    .line 280
    :goto_4
    sget-object v8, Lׅ/j10;->X:Lׅ/j10;

    .line 281
    .line 282
    if-eq v0, v8, :cond_10

    .line 283
    .line 284
    iget-wide v8, v2, Lׅ/yw0;->В:J

    .line 285
    .line 286
    const-wide/16 v10, 0x0

    .line 287
    .line 288
    cmp-long v2, v8, v10

    .line 289
    .line 290
    if-eqz v2, :cond_10

    .line 291
    .line 292
    if-ne v0, v6, :cond_4

    .line 293
    .line 294
    const/4 v0, 0x1

    .line 295
    goto :goto_5

    .line 296
    :cond_4
    const/4 v0, 0x0

    .line 297
    :goto_5
    if-nez v2, :cond_5

    .line 298
    .line 299
    goto/16 :goto_9

    .line 300
    .line 301
    :cond_5
    const/16 v2, 0xff

    .line 302
    .line 303
    if-ne v5, v2, :cond_6

    .line 304
    .line 305
    goto/16 :goto_9

    .line 306
    .line 307
    :cond_6
    new-instance v13, Landroid/content/ContentValues;

    .line 308
    .line 309
    invoke-direct {v13}, Landroid/content/ContentValues;-><init>()V

    .line 310
    .line 311
    .line 312
    if-eqz v3, :cond_8

    .line 313
    .line 314
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 315
    .line 316
    .line 317
    move-result v2

    .line 318
    if-nez v2, :cond_7

    .line 319
    .line 320
    goto :goto_6

    .line 321
    :cond_7
    const-string v2, "__bind_to_device_0"

    .line 322
    .line 323
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    invoke-virtual {v13, v2, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 328
    .line 329
    .line 330
    const-string v0, "__device_0"

    .line 331
    .line 332
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 333
    .line 334
    .line 335
    move-result-object v2

    .line 336
    invoke-virtual {v13, v0, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 337
    .line 338
    .line 339
    const-string v0, "__device_name_0"

    .line 340
    .line 341
    invoke-virtual {v13, v0, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    const-string v0, "__device_address_0"

    .line 345
    .line 346
    invoke-virtual {v13, v0, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    const-string v0, "__num_bind_devices"

    .line 350
    .line 351
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 352
    .line 353
    .line 354
    move-result-object v2

    .line 355
    invoke-virtual {v13, v0, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 356
    .line 357
    .line 358
    goto :goto_8

    .line 359
    :cond_8
    :goto_6
    if-eqz v5, :cond_e

    .line 360
    .line 361
    if-eq v5, v4, :cond_d

    .line 362
    .line 363
    const/4 v2, 0x2

    .line 364
    if-eq v5, v2, :cond_c

    .line 365
    .line 366
    const/4 v2, 0x3

    .line 367
    if-eq v5, v2, :cond_b

    .line 368
    .line 369
    const/4 v2, 0x4

    .line 370
    if-eq v5, v2, :cond_a

    .line 371
    .line 372
    const/4 v2, 0x5

    .line 373
    if-eq v5, v2, :cond_9

    .line 374
    .line 375
    const/4 v5, 0x0

    .line 376
    goto :goto_7

    .line 377
    :cond_9
    const-string v5, "bind_to_cc"

    .line 378
    .line 379
    goto :goto_7

    .line 380
    :cond_a
    const-string v5, "bind_to_other"

    .line 381
    .line 382
    goto :goto_7

    .line 383
    :cond_b
    const-string v5, "bind_to_usb"

    .line 384
    .line 385
    goto :goto_7

    .line 386
    :cond_c
    const-string v5, "bind_to_bt"

    .line 387
    .line 388
    goto :goto_7

    .line 389
    :cond_d
    const-string v5, "bind_to_speaker"

    .line 390
    .line 391
    goto :goto_7

    .line 392
    :cond_e
    const-string v5, "bind_to_wired"

    .line 393
    .line 394
    :goto_7
    if-eqz v5, :cond_10

    .line 395
    .line 396
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 397
    .line 398
    .line 399
    move-result v2

    .line 400
    if-nez v2, :cond_f

    .line 401
    .line 402
    goto :goto_9

    .line 403
    :cond_f
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    invoke-virtual {v13, v5, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 408
    .line 409
    .line 410
    :goto_8
    new-instance v10, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 411
    .line 412
    iget-object v0, v7, Lׅ/s;->А:Ljava/lang/Object;

    .line 413
    .line 414
    check-cast v0, Lׅ/mg1;

    .line 415
    .line 416
    invoke-virtual {v0}, Lׅ/mg1;->getEqPresets()Lׅ/mf1;

    .line 417
    .line 418
    .line 419
    move-result-object v0

    .line 420
    const/4 v14, -0x1

    .line 421
    invoke-virtual {v0, v14, v8, v9}, Lׅ/ge;->n0(IJ)Landroid/net/Uri$Builder;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 426
    .line 427
    .line 428
    move-result-object v11

    .line 429
    const/4 v14, 0x0

    .line 430
    const/16 v15, 0x10

    .line 431
    .line 432
    const/4 v12, 0x0

    .line 433
    invoke-direct/range {v10 .. v15}, Lcom/auris/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 434
    .line 435
    .line 436
    iget-object v0, v7, Lׅ/s;->Н:Ljava/lang/Object;

    .line 437
    .line 438
    check-cast v0, Lcom/auris/widget/MsgBus;

    .line 439
    .line 440
    const v2, 0x7f0d006d

    .line 441
    .line 442
    .line 443
    const/4 v3, 0x0

    .line 444
    invoke-interface {v0, v2, v3, v3, v10}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 445
    .line 446
    .line 447
    :cond_10
    :goto_9
    return-void

    .line 448
    :pswitch_4
    iget-object v0, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 449
    .line 450
    check-cast v0, Lׅ/s;

    .line 451
    .line 452
    invoke-static {v0}, Lׅ/s;->B(Lׅ/s;)V

    .line 453
    .line 454
    .line 455
    return-void

    .line 456
    :pswitch_5
    iget-object v0, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 457
    .line 458
    check-cast v0, Lׅ/s;

    .line 459
    .line 460
    invoke-virtual {v0}, Lׅ/s;->О()V

    .line 461
    .line 462
    .line 463
    return-void

    .line 464
    nop

    .line 465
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
    iget v0, p0, Lׅ/x8;->В:I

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
    iget-object v0, p0, Lׅ/x8;->B:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lׅ/eb0;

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
    iget v2, v1, Lׅ/x8;->В:I

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/16 v4, 0x3e8

    .line 9
    .line 10
    const/16 v6, 0x8

    .line 11
    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v8, 0x2

    .line 14
    const/4 v9, 0x0

    .line 15
    const/4 v10, 0x1

    .line 16
    packed-switch v2, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    :pswitch_0
    invoke-super/range {p0 .. p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_1
    sget-object v2, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 24
    .line 25
    iget-object v11, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v11, Lׅ/j92;

    .line 28
    .line 29
    iget-object v12, v11, Lׅ/j92;->x:Lׅ/x8;

    .line 30
    .line 31
    iget v13, v0, Landroid/os/Message;->what:I

    .line 32
    .line 33
    if-eq v13, v10, :cond_f

    .line 34
    .line 35
    if-eq v13, v8, :cond_0

    .line 36
    .line 37
    goto/16 :goto_7

    .line 38
    .line 39
    :cond_0
    iget v8, v0, Landroid/os/Message;->arg2:I

    .line 40
    .line 41
    const-string v13, "VolumePanel"

    .line 42
    .line 43
    iget-object v0, v11, Lׅ/j92;->B:Landroid/content/Context;

    .line 44
    .line 45
    iget-object v14, v11, Lׅ/j92;->A:Lׅ/i92;

    .line 46
    .line 47
    if-eqz v14, :cond_1

    .line 48
    .line 49
    invoke-virtual {v14}, Landroid/app/Dialog;->isShowing()Z

    .line 50
    .line 51
    .line 52
    move-result v15

    .line 53
    if-nez v15, :cond_d

    .line 54
    .line 55
    :cond_1
    invoke-static {}, Lcom/auris/audioplayer/common/BaseActivity;->getLastStartedActivity()Landroid/app/Activity;

    .line 56
    .line 57
    .line 58
    move-result-object v15

    .line 59
    if-eqz v15, :cond_2

    .line 60
    .line 61
    invoke-virtual {v15}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 62
    .line 63
    .line 64
    move-result-object v16

    .line 65
    if-eqz v16, :cond_2

    .line 66
    .line 67
    invoke-virtual/range {v16 .. v16}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v16

    .line 71
    invoke-virtual/range {v16 .. v16}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 72
    .line 73
    .line 74
    move-result-object v16

    .line 75
    goto :goto_0

    .line 76
    :cond_2
    move-object/from16 v16, v7

    .line 77
    .line 78
    :goto_0
    if-nez v16, :cond_3

    .line 79
    .line 80
    invoke-static {}, Lcom/auris/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 81
    .line 82
    .line 83
    move-result-object v15

    .line 84
    if-eqz v15, :cond_4

    .line 85
    .line 86
    invoke-virtual {v15}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 87
    .line 88
    .line 89
    move-result-object v16

    .line 90
    if-eqz v16, :cond_4

    .line 91
    .line 92
    invoke-virtual/range {v16 .. v16}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v7

    .line 96
    invoke-virtual {v7}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    goto :goto_1

    .line 101
    :cond_3
    move-object/from16 v7, v16

    .line 102
    .line 103
    :cond_4
    :goto_1
    if-eqz v7, :cond_12

    .line 104
    .line 105
    if-nez v15, :cond_5

    .line 106
    .line 107
    goto/16 :goto_7

    .line 108
    .line 109
    :cond_5
    const v15, 0x7f0d015d

    .line 110
    .line 111
    .line 112
    invoke-static {v0, v15}, Lcom/auris/widget/StateBusHelper;->fromContextMainThOrNoop(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    const v15, 0x7f0d0794

    .line 117
    .line 118
    .line 119
    invoke-interface {v5, v15}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    if-eqz v5, :cond_6

    .line 124
    .line 125
    goto/16 :goto_7

    .line 126
    .line 127
    :cond_6
    if-eqz v14, :cond_7

    .line 128
    .line 129
    iget-object v5, v11, Lׅ/j92;->K:Landroid/content/res/Resources$Theme;

    .line 130
    .line 131
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 132
    .line 133
    .line 134
    move-result-object v15

    .line 135
    if-eq v5, v15, :cond_a

    .line 136
    .line 137
    :cond_7
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    iput-object v5, v11, Lׅ/j92;->K:Landroid/content/res/Resources$Theme;

    .line 142
    .line 143
    const-class v14, Lcom/auris/audioplayer/Application;

    .line 144
    .line 145
    invoke-static {v0, v14}, Lcom/auris/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 146
    .line 147
    .line 148
    move-result-object v14

    .line 149
    check-cast v14, Lcom/auris/audioplayer/Application;

    .line 150
    .line 151
    invoke-virtual {v14}, Lcom/auris/app/base/BaseApplication;->y()Landroid/content/res/Resources;

    .line 152
    .line 153
    .line 154
    move-result-object v14

    .line 155
    invoke-virtual {v14}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    .line 156
    .line 157
    .line 158
    move-result-object v14

    .line 159
    invoke-virtual {v14, v5}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    .line 160
    .line 161
    .line 162
    sget-object v5, Lׅ/rx1;->А:Landroid/util/TypedValue;

    .line 163
    .line 164
    const v15, 0x7f010209

    .line 165
    .line 166
    .line 167
    invoke-virtual {v14, v15, v5, v10}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 168
    .line 169
    .line 170
    iget v5, v5, Landroid/util/TypedValue;->resourceId:I

    .line 171
    .line 172
    if-eqz v5, :cond_e

    .line 173
    .line 174
    invoke-virtual {v14, v5, v9}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 175
    .line 176
    .line 177
    const v5, 0x7f010479

    .line 178
    .line 179
    .line 180
    invoke-static {v14, v5}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 181
    .line 182
    .line 183
    move-result v5

    .line 184
    iget-object v15, v11, Lׅ/j92;->A:Lׅ/i92;

    .line 185
    .line 186
    if-eqz v15, :cond_8

    .line 187
    .line 188
    invoke-virtual {v15}, Landroid/app/Dialog;->isShowing()Z

    .line 189
    .line 190
    .line 191
    move-result v17

    .line 192
    if-eqz v17, :cond_8

    .line 193
    .line 194
    :try_start_0
    invoke-virtual {v15}, Landroid/app/Dialog;->dismiss()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 195
    .line 196
    .line 197
    goto :goto_2

    .line 198
    :catchall_0
    nop

    .line 199
    :cond_8
    :goto_2
    new-instance v15, Lׅ/h92;

    .line 200
    .line 201
    invoke-direct {v15, v0, v14}, Lׅ/h92;-><init>(Landroid/content/Context;Landroid/content/res/Resources$Theme;)V

    .line 202
    .line 203
    .line 204
    new-instance v14, Lׅ/i92;

    .line 205
    .line 206
    invoke-direct {v14, v5, v11, v15}, Lׅ/i92;-><init>(ILׅ/j92;Lׅ/h92;)V

    .line 207
    .line 208
    .line 209
    iput-object v14, v11, Lׅ/j92;->A:Lׅ/i92;

    .line 210
    .line 211
    invoke-virtual {v14}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v5, v10}, Landroid/view/Window;->requestFeature(I)Z

    .line 219
    .line 220
    .line 221
    const v15, 0x7f0400c9

    .line 222
    .line 223
    .line 224
    invoke-virtual {v14, v15}, Landroid/app/Dialog;->setContentView(I)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v14, v11}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v14}, Landroid/app/Dialog;->create()V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v5}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 234
    .line 235
    .line 236
    move-result-object v15

    .line 237
    iput v9, v15, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 238
    .line 239
    iput v9, v15, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 240
    .line 241
    const/16 v9, 0x11

    .line 242
    .line 243
    iput v9, v15, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 244
    .line 245
    const/4 v9, -0x2

    .line 246
    iput v9, v15, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 247
    .line 248
    iput v9, v15, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 249
    .line 250
    const/4 v9, 0x0

    .line 251
    iput v9, v15, Landroid/view/WindowManager$LayoutParams;->horizontalMargin:F

    .line 252
    .line 253
    iput v9, v15, Landroid/view/WindowManager$LayoutParams;->verticalMargin:F

    .line 254
    .line 255
    iput v9, v15, Landroid/view/WindowManager$LayoutParams;->horizontalWeight:F

    .line 256
    .line 257
    iput v9, v15, Landroid/view/WindowManager$LayoutParams;->verticalWeight:F

    .line 258
    .line 259
    const/16 v9, 0xe

    .line 260
    .line 261
    iput v9, v15, Landroid/view/WindowManager$LayoutParams;->screenOrientation:I

    .line 262
    .line 263
    iput v4, v15, Landroid/view/WindowManager$LayoutParams;->type:I

    .line 264
    .line 265
    const/4 v4, -0x3

    .line 266
    iput v4, v15, Landroid/view/WindowManager$LayoutParams;->format:I

    .line 267
    .line 268
    sget-boolean v4, Lׅ/s41;->В:Z

    .line 269
    .line 270
    if-eqz v4, :cond_9

    .line 271
    .line 272
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 273
    .line 274
    const/16 v9, 0x1d

    .line 275
    .line 276
    if-ne v4, v9, :cond_9

    .line 277
    .line 278
    const v4, 0x3f7fbe77    # 0.999f

    .line 279
    .line 280
    .line 281
    iput v4, v15, Landroid/view/WindowManager$LayoutParams;->alpha:F

    .line 282
    .line 283
    :cond_9
    const v4, 0x7f0e034e

    .line 284
    .line 285
    .line 286
    iput v4, v15, Landroid/view/WindowManager$LayoutParams;->windowAnimations:I

    .line 287
    .line 288
    invoke-virtual {v15, v13}, Landroid/view/WindowManager$LayoutParams;->setTitle(Ljava/lang/CharSequence;)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v5, v15}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 292
    .line 293
    .line 294
    const v4, 0x1040028

    .line 295
    .line 296
    .line 297
    invoke-virtual {v5, v4}, Landroid/view/Window;->addFlags(I)V

    .line 298
    .line 299
    .line 300
    const v4, 0x7f0d0237

    .line 301
    .line 302
    .line 303
    invoke-virtual {v5, v4}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 304
    .line 305
    .line 306
    move-result-object v4

    .line 307
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    iput-object v4, v11, Lׅ/j92;->X:Landroid/view/View;

    .line 311
    .line 312
    new-instance v5, Lׅ/nj;

    .line 313
    .line 314
    invoke-direct {v5, v3, v11}, Lׅ/nj;-><init>(ILjava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v4, v5}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 318
    .line 319
    .line 320
    const v3, 0x7f0d000a

    .line 321
    .line 322
    .line 323
    invoke-virtual {v4, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    check-cast v3, Lcom/auris/widget/player/RoundKnob;

    .line 328
    .line 329
    iput-object v3, v11, Lׅ/j92;->y:Lcom/auris/widget/player/RoundKnob;

    .line 330
    .line 331
    new-instance v5, Lׅ/r61;

    .line 332
    .line 333
    invoke-direct {v5, v11, v10}, Lׅ/r61;-><init>(Lcom/auris/widget/MsgBusSubscriber;I)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 337
    .line 338
    .line 339
    const v3, 0x7f0d021d

    .line 340
    .line 341
    .line 342
    invoke-virtual {v4, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 343
    .line 344
    .line 345
    move-result-object v3

    .line 346
    if-eqz v3, :cond_a

    .line 347
    .line 348
    new-instance v4, Lׅ/у;

    .line 349
    .line 350
    invoke-direct {v4, v6}, Lׅ/у;-><init>(I)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v3, v4}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 354
    .line 355
    .line 356
    :cond_a
    invoke-virtual {v14}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 357
    .line 358
    .line 359
    move-result-object v3

    .line 360
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v3}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 364
    .line 365
    .line 366
    move-result-object v4

    .line 367
    iput-object v7, v4, Landroid/view/WindowManager$LayoutParams;->token:Landroid/os/IBinder;

    .line 368
    .line 369
    :try_start_1
    invoke-virtual {v3, v4}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 370
    .line 371
    .line 372
    iget v3, v11, Lׅ/j92;->Р:I

    .line 373
    .line 374
    const/4 v4, -0x1

    .line 375
    if-ne v3, v4, :cond_b

    .line 376
    .line 377
    iget v3, v11, Lׅ/j92;->H:I

    .line 378
    .line 379
    if-eq v3, v4, :cond_b

    .line 380
    .line 381
    iget-object v4, v11, Lׅ/j92;->y:Lcom/auris/widget/player/RoundKnob;

    .line 382
    .line 383
    if-eqz v4, :cond_b

    .line 384
    .line 385
    invoke-virtual {v4}, Landroid/view/View;->isPressed()Z

    .line 386
    .line 387
    .line 388
    move-result v5

    .line 389
    if-nez v5, :cond_b

    .line 390
    .line 391
    int-to-float v3, v3

    .line 392
    int-to-float v5, v8

    .line 393
    div-float/2addr v3, v5

    .line 394
    float-to-double v5, v3

    .line 395
    const/4 v3, 0x0

    .line 396
    invoke-virtual {v4, v5, v6, v3, v3}, Lcom/auris/widget/player/RoundKnob;->с(DIZ)V

    .line 397
    .line 398
    .line 399
    goto :goto_3

    .line 400
    :catchall_1
    move-exception v0

    .line 401
    goto :goto_4

    .line 402
    :cond_b
    :goto_3
    iget-object v3, v11, Lׅ/j92;->P:Lcom/auris/widget/MsgBus;

    .line 403
    .line 404
    if-ne v3, v2, :cond_c

    .line 405
    .line 406
    const v2, 0x7f0d015d

    .line 407
    .line 408
    .line 409
    invoke-static {v0, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    iput-object v0, v11, Lׅ/j92;->P:Lcom/auris/widget/MsgBus;

    .line 414
    .line 415
    :cond_c
    iget-object v0, v11, Lׅ/j92;->P:Lcom/auris/widget/MsgBus;

    .line 416
    .line 417
    invoke-interface {v0, v11}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 418
    .line 419
    .line 420
    invoke-virtual {v14}, Landroid/app/Dialog;->show()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 421
    .line 422
    .line 423
    goto :goto_5

    .line 424
    :goto_4
    const-string v2, ""

    .line 425
    .line 426
    invoke-static {v13, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 427
    .line 428
    .line 429
    :cond_d
    :goto_5
    iput v8, v11, Lׅ/j92;->Р:I

    .line 430
    .line 431
    invoke-virtual {v12, v10}, Landroid/os/Handler;->removeMessages(I)V

    .line 432
    .line 433
    .line 434
    const/16 v0, 0xbb8

    .line 435
    .line 436
    int-to-long v2, v0

    .line 437
    invoke-virtual {v12, v10, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 438
    .line 439
    .line 440
    goto :goto_7

    .line 441
    :cond_e
    new-instance v0, Ljava/lang/AssertionError;

    .line 442
    .line 443
    new-instance v2, Ljava/lang/StringBuilder;

    .line 444
    .line 445
    const-string v3, "bad BasePoweruiStyles attr for me="

    .line 446
    .line 447
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 451
    .line 452
    .line 453
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v2

    .line 457
    invoke-direct {v0, v2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 458
    .line 459
    .line 460
    throw v0

    .line 461
    :cond_f
    :try_start_2
    iget-object v0, v11, Lׅ/j92;->A:Lׅ/i92;

    .line 462
    .line 463
    if-eqz v0, :cond_10

    .line 464
    .line 465
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 466
    .line 467
    .line 468
    goto :goto_6

    .line 469
    :catchall_2
    nop

    .line 470
    :cond_10
    :goto_6
    invoke-virtual {v12, v7}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 471
    .line 472
    .line 473
    iget-object v0, v11, Lׅ/j92;->P:Lcom/auris/widget/MsgBus;

    .line 474
    .line 475
    if-eq v0, v2, :cond_11

    .line 476
    .line 477
    invoke-interface {v0, v11}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 478
    .line 479
    .line 480
    iput-object v2, v11, Lׅ/j92;->P:Lcom/auris/widget/MsgBus;

    .line 481
    .line 482
    :cond_11
    const/4 v4, -0x1

    .line 483
    iput v4, v11, Lׅ/j92;->Р:I

    .line 484
    .line 485
    :cond_12
    :goto_7
    return-void

    .line 486
    :pswitch_2
    iget-object v2, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 487
    .line 488
    check-cast v2, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;

    .line 489
    .line 490
    iget v3, v0, Landroid/os/Message;->what:I

    .line 491
    .line 492
    if-eq v3, v4, :cond_14

    .line 493
    .line 494
    const/16 v4, 0x3e9

    .line 495
    .line 496
    if-eq v3, v4, :cond_13

    .line 497
    .line 498
    goto :goto_8

    .line 499
    :cond_13
    iget-object v3, v2, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->u:Lׅ/dp1;

    .line 500
    .line 501
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 502
    .line 503
    if-ne v3, v0, :cond_16

    .line 504
    .line 505
    invoke-virtual {v2}, Lcom/auris/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 506
    .line 507
    .line 508
    move-result v0

    .line 509
    if-nez v0, :cond_16

    .line 510
    .line 511
    const v0, 0x7f0d026f

    .line 512
    .line 513
    .line 514
    invoke-virtual {v2, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 515
    .line 516
    .line 517
    move-result-object v0

    .line 518
    if-eqz v0, :cond_16

    .line 519
    .line 520
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 521
    .line 522
    .line 523
    goto :goto_8

    .line 524
    :cond_14
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 525
    .line 526
    instance-of v4, v3, Lׅ/ma0;

    .line 527
    .line 528
    if-eqz v4, :cond_16

    .line 529
    .line 530
    check-cast v3, Lׅ/ma0;

    .line 531
    .line 532
    iput-object v7, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 533
    .line 534
    iget-object v4, v3, Lׅ/ma0;->В:Landroid/graphics/Bitmap;

    .line 535
    .line 536
    invoke-virtual {v2}, Lcom/auris/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 537
    .line 538
    .line 539
    move-result v5

    .line 540
    if-nez v5, :cond_15

    .line 541
    .line 542
    iget-object v5, v2, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->r:Lׅ/ep1;

    .line 543
    .line 544
    if-eqz v5, :cond_16

    .line 545
    .line 546
    iget-object v3, v3, Lׅ/ma0;->B:Ljava/lang/String;

    .line 547
    .line 548
    const-string v5, "image/png"

    .line 549
    .line 550
    invoke-static {v5, v3}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 551
    .line 552
    .line 553
    move-result v3

    .line 554
    iget-object v2, v2, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->r:Lׅ/ep1;

    .line 555
    .line 556
    new-instance v5, Ljava/lang/StringBuilder;

    .line 557
    .line 558
    const-string v6, ""

    .line 559
    .line 560
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 561
    .line 562
    .line 563
    iget v6, v0, Landroid/os/Message;->arg1:I

    .line 564
    .line 565
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 566
    .line 567
    .line 568
    const-string v6, "x"

    .line 569
    .line 570
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 571
    .line 572
    .line 573
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 574
    .line 575
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 576
    .line 577
    .line 578
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    move-result-object v0

    .line 582
    invoke-virtual {v2, v4, v0, v3}, Lׅ/ep1;->С(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    .line 583
    .line 584
    .line 585
    goto :goto_8

    .line 586
    :cond_15
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->recycle()V

    .line 587
    .line 588
    .line 589
    :cond_16
    :goto_8
    return-void

    .line 590
    :pswitch_3
    iget-object v2, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 591
    .line 592
    check-cast v2, Lׅ/p31;

    .line 593
    .line 594
    iget v3, v0, Landroid/os/Message;->what:I

    .line 595
    .line 596
    if-eq v3, v10, :cond_19

    .line 597
    .line 598
    if-eq v3, v8, :cond_17

    .line 599
    .line 600
    goto :goto_a

    .line 601
    :cond_17
    iget v3, v0, Landroid/os/Message;->arg1:I

    .line 602
    .line 603
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 604
    .line 605
    if-ne v0, v10, :cond_18

    .line 606
    .line 607
    const/4 v9, 0x1

    .line 608
    goto :goto_9

    .line 609
    :cond_18
    const/4 v9, 0x0

    .line 610
    :goto_9
    invoke-virtual {v2, v3, v9}, Lׅ/p31;->P(IZ)V

    .line 611
    .line 612
    .line 613
    goto :goto_a

    .line 614
    :cond_19
    const/4 v3, 0x0

    .line 615
    invoke-virtual {v2, v10, v10, v3}, Lׅ/p31;->C(ZZZ)Lׅ/sd;

    .line 616
    .line 617
    .line 618
    :goto_a
    return-void

    .line 619
    :pswitch_4
    iget-object v2, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 620
    .line 621
    check-cast v2, Lׅ/z11;

    .line 622
    .line 623
    iget v3, v0, Landroid/os/Message;->what:I

    .line 624
    .line 625
    const/4 v4, -0x1

    .line 626
    if-eq v3, v4, :cond_1e

    .line 627
    .line 628
    if-eq v3, v10, :cond_1a

    .line 629
    .line 630
    goto :goto_e

    .line 631
    :cond_1a
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 632
    .line 633
    instance-of v3, v0, Lׅ/j21;

    .line 634
    .line 635
    if-eqz v3, :cond_1f

    .line 636
    .line 637
    check-cast v0, Lׅ/j21;

    .line 638
    .line 639
    const-string v3, ""

    .line 640
    .line 641
    const-string v5, "ScanDecodeAPI"

    .line 642
    .line 643
    iget-object v6, v0, Lׅ/j21;->В:Lׅ/z22;

    .line 644
    .line 645
    iget-object v7, v0, Lׅ/j21;->B:Landroid/os/ParcelFileDescriptor;

    .line 646
    .line 647
    :try_start_3
    iget-object v0, v2, Lׅ/z11;->х:Ljava/lang/Object;

    .line 648
    .line 649
    move-object v8, v0

    .line 650
    check-cast v8, Lcom/auris/audioplayer/decoder/ScanDecode;

    .line 651
    .line 652
    iget-object v9, v6, Lׅ/z22;->у:Ljava/lang/String;

    .line 653
    .line 654
    if-eqz v7, :cond_1b

    .line 655
    .line 656
    invoke-virtual {v7}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 657
    .line 658
    .line 659
    move-result v0

    .line 660
    move v10, v0

    .line 661
    goto :goto_b

    .line 662
    :catchall_3
    move-exception v0

    .line 663
    move-object v2, v0

    .line 664
    goto :goto_c

    .line 665
    :cond_1b
    const/4 v10, -0x1

    .line 666
    :goto_b
    iget v11, v6, Lׅ/z22;->f:I

    .line 667
    .line 668
    invoke-virtual {v6}, Lׅ/z22;->Н()I

    .line 669
    .line 670
    .line 671
    move-result v12

    .line 672
    iget-object v13, v6, Lׅ/z22;->q:[B

    .line 673
    .line 674
    invoke-virtual/range {v8 .. v13}, Lcom/auris/audioplayer/decoder/ScanDecode;->B(Ljava/lang/String;III[B)[F

    .line 675
    .line 676
    .line 677
    move-result-object v0

    .line 678
    if-eqz v0, :cond_1c

    .line 679
    .line 680
    array-length v4, v0

    .line 681
    if-lez v4, :cond_1c

    .line 682
    .line 683
    iput-object v0, v6, Lׅ/z22;->r:[F

    .line 684
    .line 685
    iget-object v4, v2, Lׅ/z11;->B:Ljava/lang/Object;

    .line 686
    .line 687
    check-cast v4, Lcom/auris/widget/MsgBus;

    .line 688
    .line 689
    const v8, 0x7f0d009e

    .line 690
    .line 691
    .line 692
    const/4 v9, 0x0

    .line 693
    invoke-interface {v4, v8, v9, v9, v6}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 694
    .line 695
    .line 696
    invoke-virtual {v6}, Lׅ/z22;->p()Z

    .line 697
    .line 698
    .line 699
    move-result v4

    .line 700
    if-nez v4, :cond_1c

    .line 701
    .line 702
    invoke-virtual {v2, v6, v0}, Lׅ/z11;->B(Lׅ/z22;[F)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 703
    .line 704
    .line 705
    :cond_1c
    if-eqz v7, :cond_1f

    .line 706
    .line 707
    :try_start_4
    invoke-virtual {v7}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 708
    .line 709
    .line 710
    goto :goto_e

    .line 711
    :catch_0
    move-exception v0

    .line 712
    invoke-static {v5, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 713
    .line 714
    .line 715
    goto :goto_e

    .line 716
    :goto_c
    if-eqz v7, :cond_1d

    .line 717
    .line 718
    :try_start_5
    invoke-virtual {v7}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1

    .line 719
    .line 720
    .line 721
    goto :goto_d

    .line 722
    :catch_1
    move-exception v0

    .line 723
    invoke-static {v5, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 724
    .line 725
    .line 726
    :cond_1d
    :goto_d
    throw v2

    .line 727
    :cond_1e
    iget-object v0, v2, Lׅ/z11;->х:Ljava/lang/Object;

    .line 728
    .line 729
    check-cast v0, Lcom/auris/audioplayer/decoder/ScanDecode;

    .line 730
    .line 731
    invoke-virtual {v0}, Lcom/auris/audioplayer/decoder/ScanDecode;->В()V

    .line 732
    .line 733
    .line 734
    :cond_1f
    :goto_e
    return-void

    .line 735
    :pswitch_5
    iget v0, v0, Landroid/os/Message;->what:I

    .line 736
    .line 737
    if-ne v0, v10, :cond_20

    .line 738
    .line 739
    iget-object v0, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 740
    .line 741
    check-cast v0, Lׅ/c21;

    .line 742
    .line 743
    const/4 v3, 0x0

    .line 744
    invoke-virtual {v0, v3}, Lׅ/c21;->B(Z)V

    .line 745
    .line 746
    .line 747
    :cond_20
    return-void

    .line 748
    :pswitch_6
    iget-object v2, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 749
    .line 750
    check-cast v2, Lׅ/t11;

    .line 751
    .line 752
    iget v0, v0, Landroid/os/Message;->what:I

    .line 753
    .line 754
    if-eq v0, v10, :cond_22

    .line 755
    .line 756
    if-eq v0, v8, :cond_21

    .line 757
    .line 758
    goto :goto_f

    .line 759
    :cond_21
    iget-object v0, v2, Lׅ/t11;->B:Lׅ/lv0;

    .line 760
    .line 761
    iget-object v3, v0, Lׅ/lv0;->Х:Lׅ/cv0;

    .line 762
    .line 763
    if-eqz v3, :cond_23

    .line 764
    .line 765
    const/4 v3, 0x0

    .line 766
    invoke-virtual {v0, v3}, Lׅ/lv0;->х(Z)Z

    .line 767
    .line 768
    .line 769
    move-result v4

    .line 770
    if-eqz v4, :cond_23

    .line 771
    .line 772
    iput-boolean v10, v2, Lׅ/t11;->А:Z

    .line 773
    .line 774
    iget-object v0, v0, Lׅ/lv0;->Х:Lׅ/cv0;

    .line 775
    .line 776
    const v4, 0x7f0d0095

    .line 777
    .line 778
    .line 779
    iget-object v2, v2, Lׅ/t11;->В:Lcom/auris/widget/MsgBus;

    .line 780
    .line 781
    invoke-interface {v2, v4, v3, v3, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 782
    .line 783
    .line 784
    goto :goto_f

    .line 785
    :cond_22
    invoke-virtual {v2, v10}, Lׅ/t11;->А(Z)V

    .line 786
    .line 787
    .line 788
    invoke-virtual {v2}, Lׅ/t11;->x()V

    .line 789
    .line 790
    .line 791
    :cond_23
    :goto_f
    return-void

    .line 792
    :pswitch_7
    invoke-direct/range {p0 .. p1}, Lׅ/x8;->А(Landroid/os/Message;)V

    .line 793
    .line 794
    .line 795
    return-void

    .line 796
    :pswitch_8
    iget-object v2, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 797
    .line 798
    check-cast v2, Lׅ/fs0;

    .line 799
    .line 800
    iget v0, v0, Landroid/os/Message;->what:I

    .line 801
    .line 802
    if-eq v0, v10, :cond_25

    .line 803
    .line 804
    if-eq v0, v8, :cond_24

    .line 805
    .line 806
    goto :goto_10

    .line 807
    :cond_24
    const/4 v3, 0x0

    .line 808
    iput-boolean v3, v2, Lׅ/fs0;->Х:Z

    .line 809
    .line 810
    iget-object v0, v2, Lׅ/fs0;->х:Lׅ/zr0;

    .line 811
    .line 812
    invoke-virtual {v2, v0}, Lׅ/fs0;->х(Lׅ/zr0;)V

    .line 813
    .line 814
    .line 815
    goto :goto_10

    .line 816
    :cond_25
    const/4 v3, 0x0

    .line 817
    iput-boolean v3, v2, Lׅ/fs0;->x:Z

    .line 818
    .line 819
    iget-object v0, v2, Lׅ/fs0;->A:Lׅ/w90;

    .line 820
    .line 821
    if-eqz v0, :cond_26

    .line 822
    .line 823
    iget-object v3, v2, Lׅ/fs0;->X:Lׅ/gs0;

    .line 824
    .line 825
    iget-object v0, v0, Lׅ/w90;->В:Lׅ/aa0;

    .line 826
    .line 827
    invoke-virtual {v0, v2}, Lׅ/aa0;->A(Lׅ/fs0;)Lׅ/ms0;

    .line 828
    .line 829
    .line 830
    move-result-object v2

    .line 831
    if-eqz v2, :cond_26

    .line 832
    .line 833
    invoke-virtual {v0, v2, v3}, Lׅ/aa0;->Н(Lׅ/ms0;Lׅ/gs0;)V

    .line 834
    .line 835
    .line 836
    :cond_26
    :goto_10
    return-void

    .line 837
    :pswitch_9
    iget v2, v0, Landroid/os/Message;->what:I

    .line 838
    .line 839
    if-eq v2, v10, :cond_27

    .line 840
    .line 841
    goto :goto_11

    .line 842
    :cond_27
    iget-object v2, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 843
    .line 844
    check-cast v2, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;

    .line 845
    .line 846
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 847
    .line 848
    check-cast v0, Ljava/util/List;

    .line 849
    .line 850
    invoke-virtual {v2, v0}, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->X1(Ljava/util/List;)V

    .line 851
    .line 852
    .line 853
    :goto_11
    return-void

    .line 854
    :pswitch_a
    iget v2, v0, Landroid/os/Message;->what:I

    .line 855
    .line 856
    iget v4, v0, Landroid/os/Message;->arg1:I

    .line 857
    .line 858
    iget-object v5, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 859
    .line 860
    invoke-virtual {v0}, Landroid/os/Message;->peekData()Landroid/os/Bundle;

    .line 861
    .line 862
    .line 863
    move-result-object v0

    .line 864
    iget-object v6, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 865
    .line 866
    check-cast v6, Lׅ/lr0;

    .line 867
    .line 868
    iget-object v6, v6, Lׅ/lr0;->у:Landroid/util/SparseArray;

    .line 869
    .line 870
    invoke-virtual {v6, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 871
    .line 872
    .line 873
    move-result-object v8

    .line 874
    check-cast v8, Lׅ/xc1;

    .line 875
    .line 876
    if-nez v8, :cond_28

    .line 877
    .line 878
    const-string v0, "MR2Provider"

    .line 879
    .line 880
    const-string v2, "Pending callback not found for control request."

    .line 881
    .line 882
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 883
    .line 884
    .line 885
    goto :goto_13

    .line 886
    :cond_28
    invoke-virtual {v6, v4}, Landroid/util/SparseArray;->remove(I)V

    .line 887
    .line 888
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
    move-result-object v7

    .line 904
    :goto_12
    check-cast v5, Landroid/os/Bundle;

    .line 905
    .line 906
    invoke-static {v7, v5}, Lׅ/xc1;->В(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 907
    .line 908
    .line 909
    goto :goto_13

    .line 910
    :cond_2b
    check-cast v5, Landroid/os/Bundle;

    .line 911
    .line 912
    invoke-virtual {v8, v5}, Lׅ/xc1;->B(Landroid/os/Bundle;)V

    .line 913
    .line 914
    .line 915
    :goto_13
    return-void

    .line 916
    :pswitch_b
    iget-object v2, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 917
    .line 918
    check-cast v2, Lׅ/er0;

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
    const-string v9, "data_result_receiver"

    .line 935
    .line 936
    iget-object v12, v2, Lׅ/er0;->A:Lׅ/yf0;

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
    const/16 v13, 0xa

    .line 945
    .line 946
    packed-switch v11, :pswitch_data_1

    .line 947
    .line 948
    .line 949
    const-string v2, "MBServiceCompat"

    .line 950
    .line 951
    new-instance v3, Ljava/lang/StringBuilder;

    .line 952
    .line 953
    const-string v4, "Unhandled message: "

    .line 954
    .line 955
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 956
    .line 957
    .line 958
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 959
    .line 960
    .line 961
    const-string v4, "\n  Service version: 2\n  Client version: "

    .line 962
    .line 963
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 964
    .line 965
    .line 966
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 967
    .line 968
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 969
    .line 970
    .line 971
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 972
    .line 973
    .line 974
    move-result-object v0

    .line 975
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 976
    .line 977
    .line 978
    goto/16 :goto_15

    .line 979
    .line 980
    :pswitch_c
    const-string v3, "data_custom_action_extras"

    .line 981
    .line 982
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 983
    .line 984
    .line 985
    move-result-object v22

    .line 986
    invoke-static/range {v22 .. v22}, Lׅ/ft0;->о(Landroid/os/Bundle;)V

    .line 987
    .line 988
    .line 989
    const-string v3, "data_custom_action"

    .line 990
    .line 991
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 992
    .line 993
    .line 994
    move-result-object v21

    .line 995
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 996
    .line 997
    .line 998
    move-result-object v2

    .line 999
    move-object/from16 v23, v2

    .line 1000
    .line 1001
    check-cast v23, Landroid/support/v4/os/ResultReceiver;

    .line 1002
    .line 1003
    new-instance v2, Lׅ/yf0;

    .line 1004
    .line 1005
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1006
    .line 1007
    invoke-direct {v2, v13, v0}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 1008
    .line 1009
    .line 1010
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1011
    .line 1012
    .line 1013
    invoke-static/range {v21 .. v21}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1014
    .line 1015
    .line 1016
    move-result v0

    .line 1017
    if-nez v0, :cond_32

    .line 1018
    .line 1019
    if-nez v23, :cond_2c

    .line 1020
    .line 1021
    goto/16 :goto_15

    .line 1022
    .line 1023
    :cond_2c
    iget-object v0, v12, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 1024
    .line 1025
    check-cast v0, Lׅ/er0;

    .line 1026
    .line 1027
    iget-object v0, v0, Lׅ/er0;->H:Lׅ/x8;

    .line 1028
    .line 1029
    new-instance v18, Lׅ/dr0;

    .line 1030
    .line 1031
    const/16 v24, 0x1

    .line 1032
    .line 1033
    move-object/from16 v20, v2

    .line 1034
    .line 1035
    move-object/from16 v19, v12

    .line 1036
    .line 1037
    invoke-direct/range {v18 .. v24}, Lׅ/dr0;-><init>(Lׅ/yf0;Lׅ/yf0;Ljava/lang/String;Landroid/os/Bundle;Landroid/support/v4/os/ResultReceiver;I)V

    .line 1038
    .line 1039
    .line 1040
    move-object/from16 v2, v18

    .line 1041
    .line 1042
    invoke-virtual {v0, v2}, Lׅ/x8;->A(Ljava/lang/Runnable;)V

    .line 1043
    .line 1044
    .line 1045
    goto/16 :goto_15

    .line 1046
    .line 1047
    :pswitch_d
    const-string v3, "data_search_extras"

    .line 1048
    .line 1049
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v22

    .line 1053
    invoke-static/range {v22 .. v22}, Lׅ/ft0;->о(Landroid/os/Bundle;)V

    .line 1054
    .line 1055
    .line 1056
    const-string v3, "data_search_query"

    .line 1057
    .line 1058
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v21

    .line 1062
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 1063
    .line 1064
    .line 1065
    move-result-object v2

    .line 1066
    move-object/from16 v23, v2

    .line 1067
    .line 1068
    check-cast v23, Landroid/support/v4/os/ResultReceiver;

    .line 1069
    .line 1070
    new-instance v2, Lׅ/yf0;

    .line 1071
    .line 1072
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1073
    .line 1074
    invoke-direct {v2, v13, v0}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 1075
    .line 1076
    .line 1077
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1078
    .line 1079
    .line 1080
    invoke-static/range {v21 .. v21}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1081
    .line 1082
    .line 1083
    move-result v0

    .line 1084
    if-nez v0, :cond_32

    .line 1085
    .line 1086
    if-nez v23, :cond_2d

    .line 1087
    .line 1088
    goto/16 :goto_15

    .line 1089
    .line 1090
    :cond_2d
    iget-object v0, v12, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 1091
    .line 1092
    check-cast v0, Lׅ/er0;

    .line 1093
    .line 1094
    iget-object v0, v0, Lׅ/er0;->H:Lׅ/x8;

    .line 1095
    .line 1096
    new-instance v18, Lׅ/dr0;

    .line 1097
    .line 1098
    const/16 v24, 0x0

    .line 1099
    .line 1100
    move-object/from16 v20, v2

    .line 1101
    .line 1102
    move-object/from16 v19, v12

    .line 1103
    .line 1104
    invoke-direct/range {v18 .. v24}, Lׅ/dr0;-><init>(Lׅ/yf0;Lׅ/yf0;Ljava/lang/String;Landroid/os/Bundle;Landroid/support/v4/os/ResultReceiver;I)V

    .line 1105
    .line 1106
    .line 1107
    move-object/from16 v2, v18

    .line 1108
    .line 1109
    invoke-virtual {v0, v2}, Lׅ/x8;->A(Ljava/lang/Runnable;)V

    .line 1110
    .line 1111
    .line 1112
    goto/16 :goto_15

    .line 1113
    .line 1114
    :pswitch_e
    new-instance v2, Lׅ/yf0;

    .line 1115
    .line 1116
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1117
    .line 1118
    invoke-direct {v2, v13, v0}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 1119
    .line 1120
    .line 1121
    iget-object v0, v12, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 1122
    .line 1123
    check-cast v0, Lׅ/er0;

    .line 1124
    .line 1125
    iget-object v0, v0, Lׅ/er0;->H:Lׅ/x8;

    .line 1126
    .line 1127
    new-instance v3, Lׅ/cr0;

    .line 1128
    .line 1129
    invoke-direct {v3, v12, v2, v10}, Lׅ/cr0;-><init>(Lׅ/yf0;Lׅ/yf0;I)V

    .line 1130
    .line 1131
    .line 1132
    invoke-virtual {v0, v3}, Lׅ/x8;->A(Ljava/lang/Runnable;)V

    .line 1133
    .line 1134
    .line 1135
    goto/16 :goto_15

    .line 1136
    .line 1137
    :pswitch_f
    invoke-virtual {v2, v7}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 1138
    .line 1139
    .line 1140
    move-result-object v24

    .line 1141
    invoke-static/range {v24 .. v24}, Lׅ/ft0;->о(Landroid/os/Bundle;)V

    .line 1142
    .line 1143
    .line 1144
    new-instance v3, Lׅ/yf0;

    .line 1145
    .line 1146
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1147
    .line 1148
    invoke-direct {v3, v13, v0}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 1149
    .line 1150
    .line 1151
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1152
    .line 1153
    .line 1154
    move-result-object v22

    .line 1155
    invoke-virtual {v2, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 1156
    .line 1157
    .line 1158
    move-result v23

    .line 1159
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 1160
    .line 1161
    .line 1162
    move-result v21

    .line 1163
    iget-object v0, v12, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 1164
    .line 1165
    check-cast v0, Lׅ/er0;

    .line 1166
    .line 1167
    iget-object v0, v0, Lׅ/er0;->H:Lׅ/x8;

    .line 1168
    .line 1169
    new-instance v18, Lׅ/br0;

    .line 1170
    .line 1171
    move-object/from16 v20, v3

    .line 1172
    .line 1173
    move-object/from16 v19, v12

    .line 1174
    .line 1175
    invoke-direct/range {v18 .. v24}, Lׅ/br0;-><init>(Lׅ/yf0;Lׅ/yf0;ILjava/lang/String;ILandroid/os/Bundle;)V

    .line 1176
    .line 1177
    .line 1178
    move-object/from16 v2, v18

    .line 1179
    .line 1180
    invoke-virtual {v0, v2}, Lׅ/x8;->A(Ljava/lang/Runnable;)V

    .line 1181
    .line 1182
    .line 1183
    goto/16 :goto_15

    .line 1184
    .line 1185
    :pswitch_10
    invoke-virtual {v2, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1186
    .line 1187
    .line 1188
    move-result-object v14

    .line 1189
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 1190
    .line 1191
    .line 1192
    move-result-object v2

    .line 1193
    move-object v15, v2

    .line 1194
    check-cast v15, Landroid/support/v4/os/ResultReceiver;

    .line 1195
    .line 1196
    new-instance v2, Lׅ/yf0;

    .line 1197
    .line 1198
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1199
    .line 1200
    invoke-direct {v2, v13, v0}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 1201
    .line 1202
    .line 1203
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1204
    .line 1205
    .line 1206
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1207
    .line 1208
    .line 1209
    move-result v0

    .line 1210
    if-nez v0, :cond_32

    .line 1211
    .line 1212
    if-nez v15, :cond_2e

    .line 1213
    .line 1214
    goto/16 :goto_15

    .line 1215
    .line 1216
    :cond_2e
    iget-object v0, v12, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 1217
    .line 1218
    check-cast v0, Lׅ/er0;

    .line 1219
    .line 1220
    iget-object v0, v0, Lׅ/er0;->H:Lׅ/x8;

    .line 1221
    .line 1222
    new-instance v11, Lׅ/oj;

    .line 1223
    .line 1224
    const/16 v16, 0x2

    .line 1225
    .line 1226
    move-object v13, v2

    .line 1227
    invoke-direct/range {v11 .. v16}, Lׅ/oj;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1228
    .line 1229
    .line 1230
    invoke-virtual {v0, v11}, Lׅ/x8;->A(Ljava/lang/Runnable;)V

    .line 1231
    .line 1232
    .line 1233
    goto/16 :goto_15

    .line 1234
    .line 1235
    :pswitch_11
    invoke-virtual {v2, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1236
    .line 1237
    .line 1238
    move-result-object v14

    .line 1239
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBinder(Ljava/lang/String;)Landroid/os/IBinder;

    .line 1240
    .line 1241
    .line 1242
    move-result-object v15

    .line 1243
    new-instance v2, Lׅ/yf0;

    .line 1244
    .line 1245
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1246
    .line 1247
    invoke-direct {v2, v13, v0}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 1248
    .line 1249
    .line 1250
    iget-object v0, v12, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 1251
    .line 1252
    check-cast v0, Lׅ/er0;

    .line 1253
    .line 1254
    iget-object v0, v0, Lׅ/er0;->H:Lׅ/x8;

    .line 1255
    .line 1256
    new-instance v11, Lׅ/oj;

    .line 1257
    .line 1258
    const/16 v16, 0x1

    .line 1259
    .line 1260
    move-object v13, v2

    .line 1261
    invoke-direct/range {v11 .. v16}, Lׅ/oj;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1262
    .line 1263
    .line 1264
    invoke-virtual {v0, v11}, Lׅ/x8;->A(Ljava/lang/Runnable;)V

    .line 1265
    .line 1266
    .line 1267
    goto/16 :goto_15

    .line 1268
    .line 1269
    :pswitch_12
    const-string v4, "data_options"

    .line 1270
    .line 1271
    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 1272
    .line 1273
    .line 1274
    move-result-object v16

    .line 1275
    invoke-static/range {v16 .. v16}, Lׅ/ft0;->о(Landroid/os/Bundle;)V

    .line 1276
    .line 1277
    .line 1278
    invoke-virtual {v2, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1279
    .line 1280
    .line 1281
    move-result-object v14

    .line 1282
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBinder(Ljava/lang/String;)Landroid/os/IBinder;

    .line 1283
    .line 1284
    .line 1285
    move-result-object v15

    .line 1286
    new-instance v2, Lׅ/yf0;

    .line 1287
    .line 1288
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1289
    .line 1290
    invoke-direct {v2, v13, v0}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 1291
    .line 1292
    .line 1293
    iget-object v0, v12, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 1294
    .line 1295
    check-cast v0, Lׅ/er0;

    .line 1296
    .line 1297
    iget-object v0, v0, Lׅ/er0;->H:Lׅ/x8;

    .line 1298
    .line 1299
    new-instance v11, Lׅ/dr0;

    .line 1300
    .line 1301
    move-object v13, v2

    .line 1302
    invoke-direct/range {v11 .. v16}, Lׅ/dr0;-><init>(Lׅ/yf0;Lׅ/yf0;Ljava/lang/String;Landroid/os/IBinder;Landroid/os/Bundle;)V

    .line 1303
    .line 1304
    .line 1305
    invoke-virtual {v0, v11}, Lׅ/x8;->A(Ljava/lang/Runnable;)V

    .line 1306
    .line 1307
    .line 1308
    goto/16 :goto_15

    .line 1309
    .line 1310
    :pswitch_13
    new-instance v2, Lׅ/yf0;

    .line 1311
    .line 1312
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1313
    .line 1314
    invoke-direct {v2, v13, v0}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 1315
    .line 1316
    .line 1317
    iget-object v0, v12, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 1318
    .line 1319
    check-cast v0, Lׅ/er0;

    .line 1320
    .line 1321
    iget-object v0, v0, Lׅ/er0;->H:Lׅ/x8;

    .line 1322
    .line 1323
    new-instance v3, Lׅ/cr0;

    .line 1324
    .line 1325
    const/4 v9, 0x0

    .line 1326
    invoke-direct {v3, v12, v2, v9}, Lׅ/cr0;-><init>(Lׅ/yf0;Lׅ/yf0;I)V

    .line 1327
    .line 1328
    .line 1329
    invoke-virtual {v0, v3}, Lׅ/x8;->A(Ljava/lang/Runnable;)V

    .line 1330
    .line 1331
    .line 1332
    goto/16 :goto_15

    .line 1333
    .line 1334
    :pswitch_14
    invoke-virtual {v2, v7}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v24

    .line 1338
    invoke-static/range {v24 .. v24}, Lׅ/ft0;->о(Landroid/os/Bundle;)V

    .line 1339
    .line 1340
    .line 1341
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1342
    .line 1343
    .line 1344
    move-result-object v3

    .line 1345
    invoke-virtual {v2, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 1346
    .line 1347
    .line 1348
    move-result v22

    .line 1349
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 1350
    .line 1351
    .line 1352
    move-result v2

    .line 1353
    new-instance v4, Lׅ/yf0;

    .line 1354
    .line 1355
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 1356
    .line 1357
    invoke-direct {v4, v13, v0}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 1358
    .line 1359
    .line 1360
    iget-object v0, v12, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 1361
    .line 1362
    check-cast v0, Lׅ/er0;

    .line 1363
    .line 1364
    if-eqz v3, :cond_30

    .line 1365
    .line 1366
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 1367
    .line 1368
    .line 1369
    move-result-object v5

    .line 1370
    invoke-virtual {v5, v2}, Landroid/content/pm/PackageManager;->getPackagesForUid(I)[Ljava/lang/String;

    .line 1371
    .line 1372
    .line 1373
    move-result-object v5

    .line 1374
    array-length v6, v5

    .line 1375
    const/4 v9, 0x0

    .line 1376
    :goto_14
    if-ge v9, v6, :cond_30

    .line 1377
    .line 1378
    aget-object v7, v5, v9

    .line 1379
    .line 1380
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1381
    .line 1382
    .line 1383
    move-result v7

    .line 1384
    if-eqz v7, :cond_2f

    .line 1385
    .line 1386
    iget-object v0, v0, Lׅ/er0;->H:Lׅ/x8;

    .line 1387
    .line 1388
    new-instance v18, Lׅ/br0;

    .line 1389
    .line 1390
    move/from16 v23, v2

    .line 1391
    .line 1392
    move-object/from16 v21, v3

    .line 1393
    .line 1394
    move-object/from16 v20, v4

    .line 1395
    .line 1396
    move-object/from16 v19, v12

    .line 1397
    .line 1398
    invoke-direct/range {v18 .. v24}, Lׅ/br0;-><init>(Lׅ/yf0;Lׅ/yf0;Ljava/lang/String;IILandroid/os/Bundle;)V

    .line 1399
    .line 1400
    .line 1401
    move-object/from16 v2, v18

    .line 1402
    .line 1403
    invoke-virtual {v0, v2}, Lׅ/x8;->A(Ljava/lang/Runnable;)V

    .line 1404
    .line 1405
    .line 1406
    goto :goto_15

    .line 1407
    :cond_2f
    move-object/from16 v20, v3

    .line 1408
    .line 1409
    move v3, v2

    .line 1410
    move-object/from16 v2, v20

    .line 1411
    .line 1412
    move-object/from16 v20, v4

    .line 1413
    .line 1414
    add-int/lit8 v9, v9, 0x1

    .line 1415
    .line 1416
    move v4, v3

    .line 1417
    move-object v3, v2

    .line 1418
    move v2, v4

    .line 1419
    move-object/from16 v4, v20

    .line 1420
    .line 1421
    goto :goto_14

    .line 1422
    :cond_30
    move-object/from16 v28, v3

    .line 1423
    .line 1424
    move v3, v2

    .line 1425
    move-object/from16 v2, v28

    .line 1426
    .line 1427
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1428
    .line 1429
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1430
    .line 1431
    const-string v5, "Package/uid mismatch: uid="

    .line 1432
    .line 1433
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1434
    .line 1435
    .line 1436
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1437
    .line 1438
    .line 1439
    const-string v3, " package="

    .line 1440
    .line 1441
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1442
    .line 1443
    .line 1444
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1445
    .line 1446
    .line 1447
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1448
    .line 1449
    .line 1450
    move-result-object v2

    .line 1451
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1452
    .line 1453
    .line 1454
    throw v0

    .line 1455
    :cond_31
    invoke-virtual {v1, v7}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 1456
    .line 1457
    .line 1458
    :cond_32
    :goto_15
    return-void

    .line 1459
    :pswitch_15
    const-string v2, ""

    .line 1460
    .line 1461
    const-string v3, "LockScreenHelper"

    .line 1462
    .line 1463
    const-string v4, "screen_off_timeout"

    .line 1464
    .line 1465
    iget-object v5, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 1466
    .line 1467
    check-cast v5, Lׅ/ln0;

    .line 1468
    .line 1469
    iget-object v6, v5, Lׅ/ln0;->B:Lcom/auris/audioplayer/MainActivity;

    .line 1470
    .line 1471
    iget v9, v0, Landroid/os/Message;->what:I

    .line 1472
    .line 1473
    if-eq v9, v10, :cond_34

    .line 1474
    .line 1475
    if-eq v9, v8, :cond_33

    .line 1476
    .line 1477
    goto :goto_16

    .line 1478
    :cond_33
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 1479
    .line 1480
    if-lez v0, :cond_35

    .line 1481
    .line 1482
    :try_start_6
    invoke-virtual {v6}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 1483
    .line 1484
    .line 1485
    move-result-object v5

    .line 1486
    invoke-static {v5, v4, v0}, Landroid/provider/Settings$System;->putInt(Landroid/content/ContentResolver;Ljava/lang/String;I)Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 1487
    .line 1488
    .line 1489
    goto :goto_16

    .line 1490
    :catchall_4
    move-exception v0

    .line 1491
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1492
    .line 1493
    .line 1494
    goto :goto_16

    .line 1495
    :cond_34
    const/4 v9, 0x0

    .line 1496
    invoke-virtual {v5, v9}, Lׅ/ln0;->А(Z)V

    .line 1497
    .line 1498
    .line 1499
    :try_start_7
    invoke-virtual {v6}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 1500
    .line 1501
    .line 1502
    move-result-object v0

    .line 1503
    invoke-static {v0, v4}, Landroid/provider/Settings$System;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;)I

    .line 1504
    .line 1505
    .line 1506
    move-result v0

    .line 1507
    invoke-virtual {v6}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 1508
    .line 1509
    .line 1510
    move-result-object v5

    .line 1511
    const/16 v6, 0x64

    .line 1512
    .line 1513
    invoke-static {v5, v4, v6}, Landroid/provider/Settings$System;->putInt(Landroid/content/ContentResolver;Ljava/lang/String;I)Z

    .line 1514
    .line 1515
    .line 1516
    invoke-virtual {v1, v8, v0, v9, v7}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 1517
    .line 1518
    .line 1519
    move-result-object v0

    .line 1520
    const-wide/16 v4, 0x3e8

    .line 1521
    .line 1522
    invoke-virtual {v1, v0, v4, v5}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 1523
    .line 1524
    .line 1525
    goto :goto_16

    .line 1526
    :catchall_5
    move-exception v0

    .line 1527
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1528
    .line 1529
    .line 1530
    :cond_35
    :goto_16
    return-void

    .line 1531
    :pswitch_16
    iget-object v2, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 1532
    .line 1533
    move-object v12, v2

    .line 1534
    check-cast v12, Lׅ/y20;

    .line 1535
    .line 1536
    iget-object v2, v12, Lׅ/y20;->A:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 1537
    .line 1538
    iget-object v3, v12, Lׅ/y20;->K:[Ljava/lang/String;

    .line 1539
    .line 1540
    iget-object v4, v12, Lׅ/y20;->y:Lׅ/s;

    .line 1541
    .line 1542
    iget-object v5, v12, Lׅ/y20;->H:[I

    .line 1543
    .line 1544
    iget v6, v0, Landroid/os/Message;->what:I

    .line 1545
    .line 1546
    const v7, 0x7f0803b6

    .line 1547
    .line 1548
    .line 1549
    packed-switch v6, :pswitch_data_2

    .line 1550
    .line 1551
    .line 1552
    new-instance v2, Ljava/lang/AssertionError;

    .line 1553
    .line 1554
    invoke-direct {v2, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 1555
    .line 1556
    .line 1557
    throw v2

    .line 1558
    :pswitch_17
    iget-object v2, v12, Lׅ/y20;->x:Lׅ/tx1;

    .line 1559
    .line 1560
    iget-object v6, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1561
    .line 1562
    invoke-static {v2, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1563
    .line 1564
    .line 1565
    move-result v2

    .line 1566
    if-eqz v2, :cond_36

    .line 1567
    .line 1568
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 1569
    .line 1570
    iget-object v2, v4, Lׅ/s;->Р:Ljava/lang/Object;

    .line 1571
    .line 1572
    check-cast v2, Lׅ/w20;

    .line 1573
    .line 1574
    iget v4, v2, Lׅ/w20;->y:I

    .line 1575
    .line 1576
    iget v2, v2, Lׅ/w20;->А:I

    .line 1577
    .line 1578
    aput v2, v5, v4

    .line 1579
    .line 1580
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1581
    .line 1582
    .line 1583
    move-result-object v0

    .line 1584
    aput-object v0, v3, v4

    .line 1585
    .line 1586
    iget-object v11, v12, Lׅ/fx1;->B:Lcom/auris/widget/MsgBus;

    .line 1587
    .line 1588
    iget v14, v12, Lׅ/y20;->Р:I

    .line 1589
    .line 1590
    iget v15, v12, Lׅ/y20;->P:I

    .line 1591
    .line 1592
    const/16 v16, 0x0

    .line 1593
    .line 1594
    const v13, 0x7f0d04ce

    .line 1595
    .line 1596
    .line 1597
    invoke-interface/range {v11 .. v16}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1598
    .line 1599
    .line 1600
    goto/16 :goto_17

    .line 1601
    .line 1602
    :pswitch_18
    iget-object v2, v12, Lׅ/y20;->x:Lׅ/tx1;

    .line 1603
    .line 1604
    iget-object v6, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1605
    .line 1606
    invoke-static {v2, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1607
    .line 1608
    .line 1609
    move-result v2

    .line 1610
    if-eqz v2, :cond_36

    .line 1611
    .line 1612
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 1613
    .line 1614
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 1615
    .line 1616
    iget-object v6, v4, Lׅ/s;->H:Ljava/lang/Object;

    .line 1617
    .line 1618
    check-cast v6, Lׅ/w20;

    .line 1619
    .line 1620
    iget v7, v6, Lׅ/w20;->y:I

    .line 1621
    .line 1622
    iget v6, v6, Lׅ/w20;->А:I

    .line 1623
    .line 1624
    aput v6, v5, v7

    .line 1625
    .line 1626
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1627
    .line 1628
    .line 1629
    move-result-object v2

    .line 1630
    aput-object v2, v3, v7

    .line 1631
    .line 1632
    iget-object v2, v4, Lׅ/s;->B:Ljava/lang/Object;

    .line 1633
    .line 1634
    check-cast v2, Lׅ/w20;

    .line 1635
    .line 1636
    iget v4, v2, Lׅ/w20;->y:I

    .line 1637
    .line 1638
    iget v2, v2, Lׅ/w20;->А:I

    .line 1639
    .line 1640
    aput v2, v5, v4

    .line 1641
    .line 1642
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1643
    .line 1644
    .line 1645
    move-result-object v0

    .line 1646
    aput-object v0, v3, v4

    .line 1647
    .line 1648
    iget-object v11, v12, Lׅ/fx1;->B:Lcom/auris/widget/MsgBus;

    .line 1649
    .line 1650
    iget v14, v12, Lׅ/y20;->Р:I

    .line 1651
    .line 1652
    iget v15, v12, Lׅ/y20;->P:I

    .line 1653
    .line 1654
    const/16 v16, 0x0

    .line 1655
    .line 1656
    const v13, 0x7f0d04ce

    .line 1657
    .line 1658
    .line 1659
    invoke-interface/range {v11 .. v16}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1660
    .line 1661
    .line 1662
    goto/16 :goto_17

    .line 1663
    .line 1664
    :pswitch_19
    iget-object v6, v12, Lׅ/y20;->x:Lׅ/tx1;

    .line 1665
    .line 1666
    iget-object v9, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1667
    .line 1668
    invoke-static {v6, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1669
    .line 1670
    .line 1671
    move-result v6

    .line 1672
    if-eqz v6, :cond_36

    .line 1673
    .line 1674
    iget v0, v0, Landroid/os/Message;->arg1:I

    .line 1675
    .line 1676
    iget-object v6, v4, Lׅ/s;->у:Ljava/lang/Object;

    .line 1677
    .line 1678
    check-cast v6, Lׅ/w20;

    .line 1679
    .line 1680
    iget v6, v6, Lׅ/w20;->y:I

    .line 1681
    .line 1682
    const v9, 0x7f020129

    .line 1683
    .line 1684
    .line 1685
    aput v9, v5, v6

    .line 1686
    .line 1687
    invoke-virtual {v2, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1688
    .line 1689
    .line 1690
    move-result-object v5

    .line 1691
    iget-object v4, v4, Lׅ/s;->у:Ljava/lang/Object;

    .line 1692
    .line 1693
    check-cast v4, Lׅ/w20;

    .line 1694
    .line 1695
    iget v4, v4, Lׅ/w20;->y:I

    .line 1696
    .line 1697
    const v6, 0x7f0804aa

    .line 1698
    .line 1699
    .line 1700
    invoke-virtual {v2, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1701
    .line 1702
    .line 1703
    move-result-object v2

    .line 1704
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1705
    .line 1706
    .line 1707
    move-result-object v0

    .line 1708
    new-array v6, v8, [Ljava/lang/Object;

    .line 1709
    .line 1710
    const/16 v17, 0x0

    .line 1711
    .line 1712
    aput-object v2, v6, v17

    .line 1713
    .line 1714
    aput-object v0, v6, v10

    .line 1715
    .line 1716
    invoke-static {v5, v6}, Lcom/auris/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1717
    .line 1718
    .line 1719
    move-result-object v0

    .line 1720
    aput-object v0, v3, v4

    .line 1721
    .line 1722
    iget-object v11, v12, Lׅ/fx1;->B:Lcom/auris/widget/MsgBus;

    .line 1723
    .line 1724
    iget v14, v12, Lׅ/y20;->Р:I

    .line 1725
    .line 1726
    iget v15, v12, Lׅ/y20;->P:I

    .line 1727
    .line 1728
    const/16 v16, 0x0

    .line 1729
    .line 1730
    const v13, 0x7f0d04ce

    .line 1731
    .line 1732
    .line 1733
    invoke-interface/range {v11 .. v16}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1734
    .line 1735
    .line 1736
    goto/16 :goto_17

    .line 1737
    .line 1738
    :pswitch_1a
    iget-object v6, v12, Lׅ/y20;->x:Lׅ/tx1;

    .line 1739
    .line 1740
    iget-object v9, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1741
    .line 1742
    invoke-static {v6, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1743
    .line 1744
    .line 1745
    move-result v6

    .line 1746
    if-eqz v6, :cond_36

    .line 1747
    .line 1748
    iget v6, v0, Landroid/os/Message;->arg1:I

    .line 1749
    .line 1750
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 1751
    .line 1752
    iget-object v9, v4, Lׅ/s;->А:Ljava/lang/Object;

    .line 1753
    .line 1754
    check-cast v9, Lׅ/w20;

    .line 1755
    .line 1756
    iget v11, v9, Lׅ/w20;->y:I

    .line 1757
    .line 1758
    iget v9, v9, Lׅ/w20;->А:I

    .line 1759
    .line 1760
    aput v9, v5, v11

    .line 1761
    .line 1762
    iget-object v9, v4, Lׅ/s;->X:Ljava/lang/Object;

    .line 1763
    .line 1764
    check-cast v9, Lׅ/w20;

    .line 1765
    .line 1766
    iget v11, v9, Lׅ/w20;->y:I

    .line 1767
    .line 1768
    iget v13, v9, Lׅ/w20;->А:I

    .line 1769
    .line 1770
    aput v13, v5, v11

    .line 1771
    .line 1772
    invoke-virtual {v2, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1773
    .line 1774
    .line 1775
    move-result-object v5

    .line 1776
    iget-object v4, v4, Lׅ/s;->А:Ljava/lang/Object;

    .line 1777
    .line 1778
    check-cast v4, Lׅ/w20;

    .line 1779
    .line 1780
    iget v4, v4, Lׅ/w20;->y:I

    .line 1781
    .line 1782
    const v7, 0x7f080799

    .line 1783
    .line 1784
    .line 1785
    invoke-virtual {v2, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1786
    .line 1787
    .line 1788
    move-result-object v11

    .line 1789
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1790
    .line 1791
    .line 1792
    move-result-object v6

    .line 1793
    new-array v13, v8, [Ljava/lang/Object;

    .line 1794
    .line 1795
    const/16 v17, 0x0

    .line 1796
    .line 1797
    aput-object v11, v13, v17

    .line 1798
    .line 1799
    aput-object v6, v13, v10

    .line 1800
    .line 1801
    invoke-static {v5, v13}, Lcom/auris/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1802
    .line 1803
    .line 1804
    move-result-object v6

    .line 1805
    aput-object v6, v3, v4

    .line 1806
    .line 1807
    iget v4, v9, Lׅ/w20;->y:I

    .line 1808
    .line 1809
    invoke-virtual {v2, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1810
    .line 1811
    .line 1812
    move-result-object v2

    .line 1813
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1814
    .line 1815
    .line 1816
    move-result-object v0

    .line 1817
    new-array v6, v8, [Ljava/lang/Object;

    .line 1818
    .line 1819
    aput-object v2, v6, v17

    .line 1820
    .line 1821
    aput-object v0, v6, v10

    .line 1822
    .line 1823
    invoke-static {v5, v6}, Lcom/auris/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1824
    .line 1825
    .line 1826
    move-result-object v0

    .line 1827
    aput-object v0, v3, v4

    .line 1828
    .line 1829
    iget-object v11, v12, Lׅ/fx1;->B:Lcom/auris/widget/MsgBus;

    .line 1830
    .line 1831
    iget v14, v12, Lׅ/y20;->Р:I

    .line 1832
    .line 1833
    iget v15, v12, Lׅ/y20;->P:I

    .line 1834
    .line 1835
    const/16 v16, 0x0

    .line 1836
    .line 1837
    const v13, 0x7f0d04ce

    .line 1838
    .line 1839
    .line 1840
    invoke-interface/range {v11 .. v16}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1841
    .line 1842
    .line 1843
    goto/16 :goto_17

    .line 1844
    .line 1845
    :pswitch_1b
    iget-object v2, v12, Lׅ/y20;->x:Lׅ/tx1;

    .line 1846
    .line 1847
    iget-object v6, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1848
    .line 1849
    invoke-static {v2, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1850
    .line 1851
    .line 1852
    move-result v2

    .line 1853
    if-eqz v2, :cond_36

    .line 1854
    .line 1855
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 1856
    .line 1857
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 1858
    .line 1859
    iget-object v6, v4, Lׅ/s;->K:Ljava/lang/Object;

    .line 1860
    .line 1861
    check-cast v6, Lׅ/w20;

    .line 1862
    .line 1863
    iget v7, v6, Lׅ/w20;->y:I

    .line 1864
    .line 1865
    iget v6, v6, Lׅ/w20;->А:I

    .line 1866
    .line 1867
    aput v6, v5, v7

    .line 1868
    .line 1869
    iget-object v4, v4, Lׅ/s;->Н:Ljava/lang/Object;

    .line 1870
    .line 1871
    check-cast v4, Lׅ/w20;

    .line 1872
    .line 1873
    iget v6, v4, Lׅ/w20;->y:I

    .line 1874
    .line 1875
    iget v8, v4, Lׅ/w20;->А:I

    .line 1876
    .line 1877
    aput v8, v5, v6

    .line 1878
    .line 1879
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1880
    .line 1881
    .line 1882
    move-result-object v2

    .line 1883
    aput-object v2, v3, v7

    .line 1884
    .line 1885
    iget v2, v4, Lׅ/w20;->y:I

    .line 1886
    .line 1887
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1888
    .line 1889
    .line 1890
    move-result-object v0

    .line 1891
    aput-object v0, v3, v2

    .line 1892
    .line 1893
    iget-object v11, v12, Lׅ/fx1;->B:Lcom/auris/widget/MsgBus;

    .line 1894
    .line 1895
    iget v14, v12, Lׅ/y20;->Р:I

    .line 1896
    .line 1897
    iget v15, v12, Lׅ/y20;->P:I

    .line 1898
    .line 1899
    const/16 v16, 0x0

    .line 1900
    .line 1901
    const v13, 0x7f0d04ce

    .line 1902
    .line 1903
    .line 1904
    invoke-interface/range {v11 .. v16}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1905
    .line 1906
    .line 1907
    goto :goto_17

    .line 1908
    :pswitch_1c
    iget-object v2, v12, Lׅ/y20;->x:Lׅ/tx1;

    .line 1909
    .line 1910
    iget-object v6, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1911
    .line 1912
    invoke-static {v2, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1913
    .line 1914
    .line 1915
    move-result v2

    .line 1916
    if-eqz v2, :cond_36

    .line 1917
    .line 1918
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 1919
    .line 1920
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 1921
    .line 1922
    iput v2, v12, Lׅ/y20;->Р:I

    .line 1923
    .line 1924
    iput v0, v12, Lׅ/y20;->P:I

    .line 1925
    .line 1926
    iget-object v0, v4, Lׅ/s;->К:Ljava/lang/Object;

    .line 1927
    .line 1928
    check-cast v0, Lׅ/w20;

    .line 1929
    .line 1930
    iget v0, v0, Lׅ/w20;->y:I

    .line 1931
    .line 1932
    const v2, 0x7f0200a3

    .line 1933
    .line 1934
    .line 1935
    aput v2, v5, v0

    .line 1936
    .line 1937
    invoke-virtual {v12}, Lׅ/y20;->В()Ljava/lang/String;

    .line 1938
    .line 1939
    .line 1940
    move-result-object v2

    .line 1941
    aput-object v2, v3, v0

    .line 1942
    .line 1943
    iget-object v11, v12, Lׅ/fx1;->B:Lcom/auris/widget/MsgBus;

    .line 1944
    .line 1945
    iget v14, v12, Lׅ/y20;->Р:I

    .line 1946
    .line 1947
    iget v15, v12, Lׅ/y20;->P:I

    .line 1948
    .line 1949
    const/16 v16, 0x0

    .line 1950
    .line 1951
    const v13, 0x7f0d04ce

    .line 1952
    .line 1953
    .line 1954
    invoke-interface/range {v11 .. v16}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1955
    .line 1956
    .line 1957
    goto :goto_17

    .line 1958
    :pswitch_1d
    iget-object v2, v12, Lׅ/y20;->x:Lׅ/tx1;

    .line 1959
    .line 1960
    iget-object v6, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1961
    .line 1962
    invoke-static {v2, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1963
    .line 1964
    .line 1965
    move-result v2

    .line 1966
    if-eqz v2, :cond_36

    .line 1967
    .line 1968
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 1969
    .line 1970
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 1971
    .line 1972
    iput v2, v12, Lׅ/y20;->Р:I

    .line 1973
    .line 1974
    iput v0, v12, Lׅ/y20;->P:I

    .line 1975
    .line 1976
    iget-object v0, v4, Lׅ/s;->К:Ljava/lang/Object;

    .line 1977
    .line 1978
    check-cast v0, Lׅ/w20;

    .line 1979
    .line 1980
    iget v0, v0, Lׅ/w20;->y:I

    .line 1981
    .line 1982
    iget v2, v12, Lׅ/y20;->р:I

    .line 1983
    .line 1984
    aput v2, v5, v0

    .line 1985
    .line 1986
    invoke-virtual {v12}, Lׅ/y20;->В()Ljava/lang/String;

    .line 1987
    .line 1988
    .line 1989
    move-result-object v2

    .line 1990
    aput-object v2, v3, v0

    .line 1991
    .line 1992
    iget-object v11, v12, Lׅ/fx1;->B:Lcom/auris/widget/MsgBus;

    .line 1993
    .line 1994
    iget v14, v12, Lׅ/y20;->Р:I

    .line 1995
    .line 1996
    iget v15, v12, Lׅ/y20;->P:I

    .line 1997
    .line 1998
    const/16 v16, 0x0

    .line 1999
    .line 2000
    const v13, 0x7f0d04ce

    .line 2001
    .line 2002
    .line 2003
    invoke-interface/range {v11 .. v16}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 2004
    .line 2005
    .line 2006
    :cond_36
    :goto_17
    return-void

    .line 2007
    :pswitch_1e
    invoke-direct/range {p0 .. p1}, Lׅ/x8;->B(Landroid/os/Message;)V

    .line 2008
    .line 2009
    .line 2010
    return-void

    .line 2011
    :pswitch_1f
    invoke-direct/range {p0 .. p1}, Lׅ/x8;->В(Landroid/os/Message;)V

    .line 2012
    .line 2013
    .line 2014
    return-void

    .line 2015
    :pswitch_20
    iget v2, v0, Landroid/os/Message;->what:I

    .line 2016
    .line 2017
    packed-switch v2, :pswitch_data_3

    .line 2018
    .line 2019
    .line 2020
    goto/16 :goto_20

    .line 2021
    .line 2022
    :pswitch_21
    iget-object v2, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 2023
    .line 2024
    check-cast v2, Lׅ/u21;

    .line 2025
    .line 2026
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2027
    .line 2028
    const-string v3, "null cannot be cast to non-null type com.auris.audioplayer.equalizer.BaseDSPIController.ResetupParams"

    .line 2029
    .line 2030
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2031
    .line 2032
    .line 2033
    check-cast v0, Lׅ/zc;

    .line 2034
    .line 2035
    iget-object v3, v2, Lׅ/u21;->x:Ljava/lang/Object;

    .line 2036
    .line 2037
    monitor-enter v3

    .line 2038
    :try_start_8
    invoke-virtual {v2}, Lׅ/u21;->E()V

    .line 2039
    .line 2040
    .line 2041
    iget-object v4, v2, Lׅ/u21;->P:Lׅ/or;

    .line 2042
    .line 2043
    iget v5, v0, Lׅ/zc;->В:I

    .line 2044
    .line 2045
    iget v6, v0, Lׅ/zc;->B:I

    .line 2046
    .line 2047
    iget v0, v0, Lׅ/zc;->А:I

    .line 2048
    .line 2049
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2050
    .line 2051
    .line 2052
    const/16 v7, 0x20

    .line 2053
    .line 2054
    const/4 v8, 0x5

    .line 2055
    invoke-static {v5, v8, v7}, Lcom/auris/utils/Utils;->у(III)I

    .line 2056
    .line 2057
    .line 2058
    move-result v7

    .line 2059
    if-lez v6, :cond_37

    .line 2060
    .line 2061
    const/16 v9, 0x190

    .line 2062
    .line 2063
    invoke-static {v6, v8, v9}, Lcom/auris/utils/Utils;->у(III)I

    .line 2064
    .line 2065
    .line 2066
    move-result v8

    .line 2067
    goto :goto_18

    .line 2068
    :cond_37
    const/4 v8, 0x0

    .line 2069
    :goto_18
    if-lez v0, :cond_38

    .line 2070
    .line 2071
    const/16 v9, 0x2710

    .line 2072
    .line 2073
    const/16 v11, 0x5dc0

    .line 2074
    .line 2075
    invoke-static {v0, v9, v11}, Lcom/auris/utils/Utils;->у(III)I

    .line 2076
    .line 2077
    .line 2078
    move-result v9

    .line 2079
    goto :goto_19

    .line 2080
    :cond_38
    const/4 v9, 0x0

    .line 2081
    :goto_19
    iget v11, v4, Lׅ/pr;->В:I

    .line 2082
    .line 2083
    if-ne v7, v11, :cond_3a

    .line 2084
    .line 2085
    iget v7, v4, Lׅ/pr;->B:I

    .line 2086
    .line 2087
    if-ne v8, v7, :cond_3a

    .line 2088
    .line 2089
    iget v7, v4, Lׅ/pr;->А:I

    .line 2090
    .line 2091
    if-eq v9, v7, :cond_39

    .line 2092
    .line 2093
    goto :goto_1a

    .line 2094
    :cond_39
    const/4 v7, 0x0

    .line 2095
    goto :goto_1b

    .line 2096
    :cond_3a
    :goto_1a
    const/4 v7, 0x1

    .line 2097
    :goto_1b
    if-eqz v7, :cond_3b

    .line 2098
    .line 2099
    iput v5, v4, Lׅ/pr;->В:I

    .line 2100
    .line 2101
    iput v6, v4, Lׅ/pr;->B:I

    .line 2102
    .line 2103
    iput v0, v4, Lׅ/pr;->А:I

    .line 2104
    .line 2105
    invoke-virtual {v4}, Lׅ/pr;->К()Z

    .line 2106
    .line 2107
    .line 2108
    move-result v0

    .line 2109
    if-nez v0, :cond_3b

    .line 2110
    .line 2111
    iget v0, v4, Lׅ/pr;->В:I

    .line 2112
    .line 2113
    iget v5, v4, Lׅ/pr;->B:I

    .line 2114
    .line 2115
    iget v6, v4, Lׅ/pr;->А:I

    .line 2116
    .line 2117
    const/4 v9, 0x0

    .line 2118
    invoke-virtual {v4, v0, v5, v6, v9}, Lׅ/pr;->А(IIIZ)[Lcom/auris/dsp/data/Band;

    .line 2119
    .line 2120
    .line 2121
    move-result-object v0

    .line 2122
    invoke-virtual {v4, v10, v0}, Lׅ/pr;->Н(Z[Lcom/auris/dsp/data/Band;)Z

    .line 2123
    .line 2124
    .line 2125
    move-result v9

    .line 2126
    goto :goto_1c

    .line 2127
    :cond_3b
    const/4 v9, 0x0

    .line 2128
    :goto_1c
    if-eqz v9, :cond_3c

    .line 2129
    .line 2130
    iget-object v10, v2, Lׅ/u21;->Р:Lׅ/s;

    .line 2131
    .line 2132
    iget-object v0, v10, Lׅ/s;->К:Ljava/lang/Object;

    .line 2133
    .line 2134
    check-cast v0, Lׅ/vr;

    .line 2135
    .line 2136
    iget v15, v0, Lׅ/vr;->у:I

    .line 2137
    .line 2138
    iget-object v0, v0, Lׅ/vr;->К:Ljava/lang/String;

    .line 2139
    .line 2140
    const-wide/16 v17, 0x0

    .line 2141
    .line 2142
    const/16 v19, 0x0

    .line 2143
    .line 2144
    const/16 v20, 0x1

    .line 2145
    .line 2146
    const/4 v11, 0x1

    .line 2147
    const/4 v12, 0x1

    .line 2148
    const-wide/16 v13, 0x0

    .line 2149
    .line 2150
    move-object/from16 v16, v0

    .line 2151
    .line 2152
    invoke-virtual/range {v10 .. v20}, Lׅ/s;->o(ZZJILjava/lang/String;JZZ)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 2153
    .line 2154
    .line 2155
    goto :goto_1d

    .line 2156
    :catchall_6
    move-exception v0

    .line 2157
    goto :goto_1e

    .line 2158
    :cond_3c
    :goto_1d
    monitor-exit v3

    .line 2159
    goto :goto_20

    .line 2160
    :goto_1e
    monitor-exit v3

    .line 2161
    throw v0

    .line 2162
    :pswitch_22
    iget-object v2, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 2163
    .line 2164
    check-cast v2, Lׅ/u21;

    .line 2165
    .line 2166
    iget v3, v0, Landroid/os/Message;->arg1:I

    .line 2167
    .line 2168
    if-ne v3, v10, :cond_3d

    .line 2169
    .line 2170
    const/4 v9, 0x1

    .line 2171
    goto :goto_1f

    .line 2172
    :cond_3d
    const/4 v9, 0x0

    .line 2173
    :goto_1f
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2174
    .line 2175
    const-string v3, "null cannot be cast to non-null type kotlin.LongArray"

    .line 2176
    .line 2177
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2178
    .line 2179
    .line 2180
    check-cast v0, [J

    .line 2181
    .line 2182
    invoke-virtual {v2, v9, v0}, Lׅ/u21;->o(Z[J)V

    .line 2183
    .line 2184
    .line 2185
    goto :goto_20

    .line 2186
    :pswitch_23
    iget-object v2, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 2187
    .line 2188
    check-cast v2, Lׅ/u21;

    .line 2189
    .line 2190
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2191
    .line 2192
    const-string v3, "null cannot be cast to non-null type kotlin.LongArray"

    .line 2193
    .line 2194
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2195
    .line 2196
    .line 2197
    check-cast v0, [J

    .line 2198
    .line 2199
    invoke-virtual {v2, v0}, Lׅ/u21;->O([J)V

    .line 2200
    .line 2201
    .line 2202
    goto :goto_20

    .line 2203
    :pswitch_24
    iget-object v0, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 2204
    .line 2205
    check-cast v0, Lׅ/u21;

    .line 2206
    .line 2207
    invoke-virtual {v0}, Lׅ/u21;->p()V

    .line 2208
    .line 2209
    .line 2210
    goto :goto_20

    .line 2211
    :pswitch_25
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2212
    .line 2213
    instance-of v2, v0, [I

    .line 2214
    .line 2215
    if-eqz v2, :cond_3e

    .line 2216
    .line 2217
    iget-object v2, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 2218
    .line 2219
    check-cast v2, Lׅ/u21;

    .line 2220
    .line 2221
    check-cast v0, [I

    .line 2222
    .line 2223
    invoke-virtual {v2, v0}, Lׅ/u21;->C([I)V

    .line 2224
    .line 2225
    .line 2226
    goto :goto_20

    .line 2227
    :pswitch_26
    iget-object v0, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 2228
    .line 2229
    check-cast v0, Lׅ/u21;

    .line 2230
    .line 2231
    iget-object v2, v0, Lׅ/u21;->A:Lcom/auris/widget/MsgBus;

    .line 2232
    .line 2233
    iget-boolean v3, v0, Lׅ/u21;->b:Z

    .line 2234
    .line 2235
    iget-boolean v4, v0, Lׅ/u21;->d:Z

    .line 2236
    .line 2237
    const v5, 0x7f0d00f3

    .line 2238
    .line 2239
    .line 2240
    invoke-interface {v2, v5, v3, v4, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 2241
    .line 2242
    .line 2243
    const/4 v3, 0x0

    .line 2244
    iput-boolean v3, v0, Lׅ/u21;->b:Z

    .line 2245
    .line 2246
    iput-boolean v3, v0, Lׅ/u21;->d:Z

    .line 2247
    .line 2248
    goto :goto_20

    .line 2249
    :pswitch_27
    iget-object v0, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 2250
    .line 2251
    check-cast v0, Lׅ/u21;

    .line 2252
    .line 2253
    invoke-virtual {v0}, Lׅ/u21;->С()V

    .line 2254
    .line 2255
    .line 2256
    :cond_3e
    :goto_20
    return-void

    .line 2257
    :pswitch_28
    iget-object v2, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 2258
    .line 2259
    check-cast v2, Landroid/os/Handler;

    .line 2260
    .line 2261
    invoke-virtual {v0, v2}, Landroid/os/Message;->setTarget(Landroid/os/Handler;)V

    .line 2262
    .line 2263
    .line 2264
    :try_start_9
    invoke-virtual {v2, v0}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 2265
    .line 2266
    .line 2267
    goto :goto_21

    .line 2268
    :catchall_7
    move-exception v0

    .line 2269
    const-string v2, "AudioPortEventHandlerPatcher"

    .line 2270
    .line 2271
    const-string v3, ""

    .line 2272
    .line 2273
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 2274
    .line 2275
    .line 2276
    :goto_21
    return-void

    .line 2277
    :pswitch_29
    iget v2, v0, Landroid/os/Message;->what:I

    .line 2278
    .line 2279
    if-ne v2, v10, :cond_45

    .line 2280
    .line 2281
    iget-object v2, v1, Lׅ/x8;->B:Ljava/lang/Object;

    .line 2282
    .line 2283
    check-cast v2, Lׅ/y8;

    .line 2284
    .line 2285
    iget v3, v0, Landroid/os/Message;->arg1:I

    .line 2286
    .line 2287
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2288
    .line 2289
    const-string v4, "null cannot be cast to non-null type kotlin.String"

    .line 2290
    .line 2291
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2292
    .line 2293
    .line 2294
    check-cast v0, Ljava/lang/String;

    .line 2295
    .line 2296
    invoke-virtual {v2, v0}, Lׅ/y8;->B(Ljava/lang/String;)Z

    .line 2297
    .line 2298
    .line 2299
    move-result v4

    .line 2300
    if-eqz v4, :cond_3f

    .line 2301
    .line 2302
    goto :goto_26

    .line 2303
    :cond_3f
    and-int/lit8 v4, v3, 0x1

    .line 2304
    .line 2305
    if-eqz v4, :cond_40

    .line 2306
    .line 2307
    const/16 v21, 0x1

    .line 2308
    .line 2309
    goto :goto_22

    .line 2310
    :cond_40
    const/16 v21, 0x0

    .line 2311
    .line 2312
    :goto_22
    and-int/lit8 v4, v3, 0x2

    .line 2313
    .line 2314
    if-eqz v4, :cond_41

    .line 2315
    .line 2316
    const/16 v20, 0x1

    .line 2317
    .line 2318
    goto :goto_23

    .line 2319
    :cond_41
    const/16 v20, 0x0

    .line 2320
    .line 2321
    :goto_23
    and-int/lit8 v4, v3, 0x4

    .line 2322
    .line 2323
    if-eqz v4, :cond_42

    .line 2324
    .line 2325
    const/16 v22, 0x1

    .line 2326
    .line 2327
    goto :goto_24

    .line 2328
    :cond_42
    const/16 v22, 0x0

    .line 2329
    .line 2330
    :goto_24
    and-int/lit8 v4, v3, 0x10

    .line 2331
    .line 2332
    if-nez v4, :cond_43

    .line 2333
    .line 2334
    sget-object v4, Lׅ/b40;->T0:Lׅ/xu1;

    .line 2335
    .line 2336
    iget-boolean v4, v4, Lׅ/ih;->А:Z

    .line 2337
    .line 2338
    if-eqz v4, :cond_43

    .line 2339
    .line 2340
    const/16 v27, 0x1

    .line 2341
    .line 2342
    goto :goto_25

    .line 2343
    :cond_43
    const/16 v27, 0x0

    .line 2344
    .line 2345
    :goto_25
    and-int/2addr v3, v6

    .line 2346
    if-eqz v3, :cond_44

    .line 2347
    .line 2348
    const/4 v3, 0x0

    .line 2349
    iput v3, v2, Lׅ/y8;->А:I

    .line 2350
    .line 2351
    :cond_44
    sget-boolean v3, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 2352
    .line 2353
    iget-object v2, v2, Lׅ/y8;->В:Lcom/auris/audioplayer/Application;

    .line 2354
    .line 2355
    const/16 v25, 0x0

    .line 2356
    .line 2357
    const/16 v26, 0x0

    .line 2358
    .line 2359
    const/16 v23, 0x0

    .line 2360
    .line 2361
    const/16 v24, 0x0

    .line 2362
    .line 2363
    move-object/from16 v19, v0

    .line 2364
    .line 2365
    move-object/from16 v18, v2

    .line 2366
    .line 2367
    invoke-static/range {v18 .. v27}, Lׅ/rs2;->о(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 2368
    .line 2369
    .line 2370
    :cond_45
    :goto_26
    return-void

    .line 2371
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

    .line 2372
    .line 2373
    .line 2374
    .line 2375
    .line 2376
    .line 2377
    .line 2378
    .line 2379
    .line 2380
    .line 2381
    .line 2382
    .line 2383
    .line 2384
    .line 2385
    .line 2386
    .line 2387
    .line 2388
    .line 2389
    .line 2390
    .line 2391
    .line 2392
    .line 2393
    .line 2394
    .line 2395
    .line 2396
    .line 2397
    .line 2398
    .line 2399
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

    .line 2436
    .line 2437
    .line 2438
    .line 2439
    .line 2440
    .line 2441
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
    iget v0, p0, Lׅ/x8;->В:I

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
    const-class v1, Lׅ/qq0;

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
