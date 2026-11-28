.class public final LJ4/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/c2$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/p$a;,
        LJ4/p$b;
    }
.end annotation


# static fields
.field public static final h:LTf/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTf/r<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:I

.field public final c:Landroid/app/NotificationManager;

.field public d:LJ4/p$b;

.field public final e:I

.field public f:LC3/g;

.field public g:LJ4/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LJ4/o;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LTf/s;->a(LTf/r;)LTf/r;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, LJ4/p;->h:LTf/r;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(LJ4/p$a;)V
    .locals 1

    .line 1
    iget-object v0, p1, LJ4/p$a;->b:LF9/g;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LJ4/p$a;->a:Landroid/content/Context;

    .line 7
    .line 8
    iput-object v0, p0, LJ4/p;->a:Landroid/content/Context;

    .line 9
    .line 10
    iget p1, p1, LJ4/p$a;->c:I

    .line 11
    .line 12
    iput p1, p0, LJ4/p;->b:I

    .line 13
    .line 14
    const-string p1, "notification"

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Landroid/app/NotificationManager;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, LJ4/p;->c:Landroid/app/NotificationManager;

    .line 26
    .line 27
    const p1, 0x7f0806e5

    .line 28
    .line 29
    .line 30
    iput p1, p0, LJ4/p;->e:I

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final a(LJ4/q2;LUf/E;LJ4/n;LJ4/j2;)LJ4/c2;
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iget-object v4, v1, LJ4/p;->a:Landroid/content/Context;

    .line 9
    .line 10
    iget v5, v1, LJ4/p;->b:I

    .line 11
    .line 12
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    sget v6, LC3/d0;->a:I

    .line 17
    .line 18
    iget-object v6, v1, LJ4/p;->c:Landroid/app/NotificationManager;

    .line 19
    .line 20
    const-string v7, "default_channel_id"

    .line 21
    .line 22
    invoke-virtual {v6, v7}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    const/4 v9, 0x2

    .line 27
    if-eqz v8, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance v8, Landroid/app/NotificationChannel;

    .line 31
    .line 32
    invoke-direct {v8, v7, v5, v9}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v6, v8}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    invoke-virtual {v0}, LJ4/q2;->c()Lz3/F;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    new-instance v6, Lk2/m;

    .line 43
    .line 44
    invoke-direct {v6, v4, v7}, Lk2/m;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object v7, v6, Lk2/m;->b:Ljava/util/ArrayList;

    .line 48
    .line 49
    iget-object v8, v6, Lk2/m;->w:Landroid/app/Notification;

    .line 50
    .line 51
    new-instance v10, LJ4/j4;

    .line 52
    .line 53
    invoke-direct {v10, v0}, LJ4/j4;-><init>(LJ4/q2;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {v5}, Lz3/F;->L()Lz3/F$a;

    .line 57
    .line 58
    .line 59
    move-result-object v11

    .line 60
    iget-object v12, v0, LJ4/q2;->a:LJ4/G2;

    .line 61
    .line 62
    iget-boolean v13, v12, LJ4/G2;->p:Z

    .line 63
    .line 64
    invoke-static {v5, v13}, LC3/d0;->X(Lz3/F;Z)Z

    .line 65
    .line 66
    .line 67
    move-result v13

    .line 68
    const/16 v14, 0x9

    .line 69
    .line 70
    move-object/from16 v15, p2

    .line 71
    .line 72
    invoke-static {v15, v3, v3, v14}, LJ4/f;->j(Ljava/util/List;ZZI)LUf/l0;

    .line 73
    .line 74
    .line 75
    move-result-object v15

    .line 76
    invoke-static {v9, v15}, LJ4/f;->c(ILjava/util/List;)Z

    .line 77
    .line 78
    .line 79
    move-result v16

    .line 80
    const/4 v9, 0x3

    .line 81
    invoke-static {v9, v15}, LJ4/f;->c(ILjava/util/List;)Z

    .line 82
    .line 83
    .line 84
    move-result v17

    .line 85
    new-instance v9, LUf/E$a;

    .line 86
    .line 87
    invoke-direct {v9}, LUf/E$a;-><init>()V

    .line 88
    .line 89
    .line 90
    const/4 v14, 0x0

    .line 91
    if-eqz v16, :cond_1

    .line 92
    .line 93
    invoke-virtual {v15, v14}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v16

    .line 97
    move-object/from16 v14, v16

    .line 98
    .line 99
    check-cast v14, LJ4/f;

    .line 100
    .line 101
    invoke-virtual {v9, v14}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    move v14, v3

    .line 105
    goto :goto_1

    .line 106
    :cond_1
    const/4 v14, 0x7

    .line 107
    const/4 v3, 0x6

    .line 108
    filled-new-array {v14, v3}, [I

    .line 109
    .line 110
    .line 111
    move-result-object v14

    .line 112
    iget-object v3, v11, Lz3/F$a;->a:Lz3/q;

    .line 113
    .line 114
    invoke-virtual {v3, v14}, Lz3/q;->a([I)Z

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    if-eqz v3, :cond_2

    .line 119
    .line 120
    new-instance v3, LJ4/f$a;

    .line 121
    .line 122
    const v14, 0xe045

    .line 123
    .line 124
    .line 125
    invoke-direct {v3, v14}, LJ4/f$a;-><init>(I)V

    .line 126
    .line 127
    .line 128
    const/4 v14, 0x6

    .line 129
    invoke-virtual {v3, v14}, LJ4/f$a;->c(I)V

    .line 130
    .line 131
    .line 132
    const v14, 0x7f1406d4

    .line 133
    .line 134
    .line 135
    invoke-virtual {v4, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v14

    .line 139
    iput-object v14, v3, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 140
    .line 141
    invoke-virtual {v3}, LJ4/f$a;->a()LJ4/f;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    invoke-virtual {v9, v3}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    :cond_2
    const/4 v3, 0x0

    .line 149
    const/4 v14, 0x1

    .line 150
    :goto_1
    invoke-virtual {v11, v14}, Lz3/F$a;->a(I)Z

    .line 151
    .line 152
    .line 153
    move-result v16

    .line 154
    if-eqz v16, :cond_4

    .line 155
    .line 156
    if-nez v13, :cond_3

    .line 157
    .line 158
    new-instance v13, LJ4/f$a;

    .line 159
    .line 160
    const v0, 0xe034

    .line 161
    .line 162
    .line 163
    invoke-direct {v13, v0}, LJ4/f$a;-><init>(I)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v13, v14}, LJ4/f$a;->c(I)V

    .line 167
    .line 168
    .line 169
    const v0, 0x7f1406cf

    .line 170
    .line 171
    .line 172
    invoke-virtual {v4, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    iput-object v0, v13, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 177
    .line 178
    invoke-virtual {v13}, LJ4/f$a;->a()LJ4/f;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-virtual {v9, v0}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_3
    new-instance v0, LJ4/f$a;

    .line 187
    .line 188
    const v13, 0xe037

    .line 189
    .line 190
    .line 191
    invoke-direct {v0, v13}, LJ4/f$a;-><init>(I)V

    .line 192
    .line 193
    .line 194
    const/4 v14, 0x1

    .line 195
    invoke-virtual {v0, v14}, LJ4/f$a;->c(I)V

    .line 196
    .line 197
    .line 198
    const v13, 0x7f1406d0

    .line 199
    .line 200
    .line 201
    invoke-virtual {v4, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v13

    .line 205
    iput-object v13, v0, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 206
    .line 207
    invoke-virtual {v0}, LJ4/f$a;->a()LJ4/f;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-virtual {v9, v0}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    :cond_4
    :goto_2
    const/16 v13, 0x8

    .line 215
    .line 216
    if-eqz v17, :cond_5

    .line 217
    .line 218
    const/16 v16, 0x1

    .line 219
    .line 220
    add-int/lit8 v0, v3, 0x1

    .line 221
    .line 222
    invoke-virtual {v15, v3}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    check-cast v3, LJ4/f;

    .line 227
    .line 228
    invoke-virtual {v9, v3}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    move v3, v0

    .line 232
    goto :goto_3

    .line 233
    :cond_5
    const/16 v0, 0x9

    .line 234
    .line 235
    filled-new-array {v0, v13}, [I

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    iget-object v11, v11, Lz3/F$a;->a:Lz3/q;

    .line 240
    .line 241
    invoke-virtual {v11, v0}, Lz3/q;->a([I)Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    if-eqz v0, :cond_6

    .line 246
    .line 247
    new-instance v0, LJ4/f$a;

    .line 248
    .line 249
    const v11, 0xe044

    .line 250
    .line 251
    .line 252
    invoke-direct {v0, v11}, LJ4/f$a;-><init>(I)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v0, v13}, LJ4/f$a;->c(I)V

    .line 256
    .line 257
    .line 258
    const v11, 0x7f1406d3

    .line 259
    .line 260
    .line 261
    invoke-virtual {v4, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v11

    .line 265
    iput-object v11, v0, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 266
    .line 267
    invoke-virtual {v0}, LJ4/f$a;->a()LJ4/f;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-virtual {v9, v0}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    :cond_6
    :goto_3
    iget v0, v15, LUf/l0;->d:I

    .line 275
    .line 276
    if-ge v3, v0, :cond_7

    .line 277
    .line 278
    invoke-virtual {v15, v3}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    check-cast v0, LJ4/f;

    .line 283
    .line 284
    invoke-virtual {v9, v0}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    const/16 v16, 0x1

    .line 288
    .line 289
    add-int/lit8 v3, v3, 0x1

    .line 290
    .line 291
    goto :goto_3

    .line 292
    :cond_7
    invoke-virtual {v9}, LUf/E$a;->g()LUf/l0;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    const/4 v3, 0x3

    .line 297
    new-array v9, v3, [I

    .line 298
    .line 299
    new-array v11, v3, [I

    .line 300
    .line 301
    const/4 v3, -0x1

    .line 302
    invoke-static {v9, v3}, Ljava/util/Arrays;->fill([II)V

    .line 303
    .line 304
    .line 305
    invoke-static {v11, v3}, Ljava/util/Arrays;->fill([II)V

    .line 306
    .line 307
    .line 308
    const/4 v14, 0x0

    .line 309
    const/4 v15, 0x0

    .line 310
    :goto_4
    iget v13, v0, LUf/l0;->d:I

    .line 311
    .line 312
    iget-object v3, v12, LJ4/G2;->i:Ljava/lang/String;

    .line 313
    .line 314
    if-ge v15, v13, :cond_12

    .line 315
    .line 316
    invoke-virtual {v0, v15}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v13

    .line 320
    check-cast v13, LJ4/f;

    .line 321
    .line 322
    move-object/from16 v18, v0

    .line 323
    .line 324
    iget-object v0, v13, LJ4/f;->a:LJ4/r4;

    .line 325
    .line 326
    move-object/from16 v19, v11

    .line 327
    .line 328
    iget-object v11, v13, LJ4/f;->f:Ljava/lang/CharSequence;

    .line 329
    .line 330
    move/from16 v20, v14

    .line 331
    .line 332
    iget v14, v13, LJ4/f;->d:I

    .line 333
    .line 334
    if-eqz v0, :cond_b

    .line 335
    .line 336
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 337
    .line 338
    .line 339
    move/from16 v21, v15

    .line 340
    .line 341
    iget v15, v0, LJ4/r4;->a:I

    .line 342
    .line 343
    if-nez v15, :cond_8

    .line 344
    .line 345
    const/16 v22, 0x1

    .line 346
    .line 347
    goto :goto_5

    .line 348
    :cond_8
    const/16 v22, 0x0

    .line 349
    .line 350
    :goto_5
    invoke-static/range {v22 .. v22}, LF3/m;->n(Z)V

    .line 351
    .line 352
    .line 353
    move/from16 v22, v15

    .line 354
    .line 355
    new-instance v15, Lk2/j;

    .line 356
    .line 357
    move-object/from16 v23, v3

    .line 358
    .line 359
    iget-object v3, v2, LJ4/n;->a:Ljava/lang/Object;

    .line 360
    .line 361
    check-cast v3, LJ4/k3;

    .line 362
    .line 363
    invoke-static {v3, v14}, Landroidx/core/graphics/drawable/IconCompat;->b(Landroid/content/Context;I)Landroidx/core/graphics/drawable/IconCompat;

    .line 364
    .line 365
    .line 366
    move-result-object v14

    .line 367
    move-object/from16 v24, v8

    .line 368
    .line 369
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 370
    .line 371
    .line 372
    move-result-object v8

    .line 373
    if-nez v22, :cond_9

    .line 374
    .line 375
    const/16 v25, 0x1

    .line 376
    .line 377
    goto :goto_6

    .line 378
    :cond_9
    const/16 v25, 0x0

    .line 379
    .line 380
    :goto_6
    invoke-static/range {v25 .. v25}, LF3/m;->n(Z)V

    .line 381
    .line 382
    .line 383
    invoke-static {}, Ljava/util/concurrent/ThreadLocalRandom;->current()Ljava/util/concurrent/ThreadLocalRandom;

    .line 384
    .line 385
    .line 386
    move-result-object v25

    .line 387
    invoke-virtual/range {v25 .. v25}, Ljava/util/concurrent/ThreadLocalRandom;->nextInt()I

    .line 388
    .line 389
    .line 390
    move-result v1

    .line 391
    if-nez v22, :cond_a

    .line 392
    .line 393
    const/16 v22, 0x1

    .line 394
    .line 395
    goto :goto_7

    .line 396
    :cond_a
    const/16 v22, 0x0

    .line 397
    .line 398
    :goto_7
    invoke-static/range {v22 .. v22}, LF3/m;->n(Z)V

    .line 399
    .line 400
    .line 401
    move-object/from16 v22, v6

    .line 402
    .line 403
    new-instance v6, Landroid/content/Intent;

    .line 404
    .line 405
    move-object/from16 v25, v5

    .line 406
    .line 407
    const-string v5, "androidx.media3.session.CUSTOM_NOTIFICATION_ACTION"

    .line 408
    .line 409
    invoke-direct {v6, v5}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    invoke-static/range {v23 .. v23}, LJ4/G2;->d(Ljava/lang/String;)Landroid/net/Uri;

    .line 413
    .line 414
    .line 415
    move-result-object v5

    .line 416
    invoke-virtual {v6, v5}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 417
    .line 418
    .line 419
    new-instance v5, Landroid/content/ComponentName;

    .line 420
    .line 421
    invoke-direct {v5, v3, v8}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v6, v5}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 425
    .line 426
    .line 427
    const-string v5, "androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION"

    .line 428
    .line 429
    iget-object v8, v0, LJ4/r4;->b:Ljava/lang/String;

    .line 430
    .line 431
    invoke-virtual {v6, v5, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 432
    .line 433
    .line 434
    const-string v5, "androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS"

    .line 435
    .line 436
    iget-object v0, v0, LJ4/r4;->c:Landroid/os/Bundle;

    .line 437
    .line 438
    invoke-virtual {v6, v5, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 439
    .line 440
    .line 441
    const/high16 v5, 0xc000000

    .line 442
    .line 443
    invoke-static {v3, v1, v6, v5}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    invoke-direct {v15, v14, v11, v0}, Lk2/j;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v7, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 451
    .line 452
    .line 453
    move-object/from16 v26, v4

    .line 454
    .line 455
    goto :goto_a

    .line 456
    :cond_b
    move-object/from16 v25, v5

    .line 457
    .line 458
    move-object/from16 v22, v6

    .line 459
    .line 460
    move-object/from16 v24, v8

    .line 461
    .line 462
    move/from16 v21, v15

    .line 463
    .line 464
    iget v0, v13, LJ4/f;->b:I

    .line 465
    .line 466
    const/4 v1, -0x1

    .line 467
    if-eq v0, v1, :cond_c

    .line 468
    .line 469
    const/4 v1, 0x1

    .line 470
    goto :goto_8

    .line 471
    :cond_c
    const/4 v1, 0x0

    .line 472
    :goto_8
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 473
    .line 474
    .line 475
    invoke-static {v4, v14}, Landroidx/core/graphics/drawable/IconCompat;->b(Landroid/content/Context;I)Landroidx/core/graphics/drawable/IconCompat;

    .line 476
    .line 477
    .line 478
    move-result-object v1

    .line 479
    new-instance v3, Lk2/j;

    .line 480
    .line 481
    iget-object v5, v2, LJ4/n;->a:Ljava/lang/Object;

    .line 482
    .line 483
    check-cast v5, LJ4/k3;

    .line 484
    .line 485
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 486
    .line 487
    .line 488
    move-result-object v6

    .line 489
    invoke-static {v0}, LJ4/l4;->c(I)I

    .line 490
    .line 491
    .line 492
    move-result v8

    .line 493
    invoke-static {v8}, LJ4/l4;->b(I)Z

    .line 494
    .line 495
    .line 496
    move-result v14

    .line 497
    invoke-static {v14}, LF3/m;->n(Z)V

    .line 498
    .line 499
    .line 500
    sget-object v14, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 501
    .line 502
    invoke-virtual/range {p1 .. p1}, LJ4/q2;->c()Lz3/F;

    .line 503
    .line 504
    .line 505
    move-result-object v15

    .line 506
    invoke-interface {v15}, Lz3/F;->getPlayWhenReady()Z

    .line 507
    .line 508
    .line 509
    move-result v15

    .line 510
    move-object/from16 v26, v4

    .line 511
    .line 512
    iget-object v4, v12, LJ4/G2;->i:Ljava/lang/String;

    .line 513
    .line 514
    if-nez v15, :cond_d

    .line 515
    .line 516
    const/4 v15, 0x1

    .line 517
    if-ne v0, v15, :cond_d

    .line 518
    .line 519
    invoke-static {v5, v8, v14, v4, v6}, LJ4/l4;->a(Landroid/content/Context;ILandroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/content/Intent;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    const/high16 v15, 0xc000000

    .line 524
    .line 525
    invoke-static {v5, v8, v0, v15}, Landroid/app/PendingIntent;->getForegroundService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 526
    .line 527
    .line 528
    move-result-object v0

    .line 529
    goto :goto_9

    .line 530
    :cond_d
    const/high16 v15, 0xc000000

    .line 531
    .line 532
    invoke-static {v5, v8, v14, v4, v6}, LJ4/l4;->a(Landroid/content/Context;ILandroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/content/Intent;

    .line 533
    .line 534
    .line 535
    move-result-object v0

    .line 536
    invoke-static {v5, v8, v0, v15}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 537
    .line 538
    .line 539
    move-result-object v0

    .line 540
    :goto_9
    invoke-direct {v3, v1, v11, v0}, Lk2/j;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 541
    .line 542
    .line 543
    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 544
    .line 545
    .line 546
    :goto_a
    iget-object v0, v13, LJ4/f;->g:Landroid/os/Bundle;

    .line 547
    .line 548
    const-string v1, "androidx.media3.session.command.COMPACT_VIEW_INDEX"

    .line 549
    .line 550
    const/4 v3, -0x1

    .line 551
    invoke-virtual {v0, v1, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 552
    .line 553
    .line 554
    move-result v0

    .line 555
    if-ltz v0, :cond_e

    .line 556
    .line 557
    const/4 v3, 0x3

    .line 558
    if-ge v0, v3, :cond_e

    .line 559
    .line 560
    aput v21, v9, v0

    .line 561
    .line 562
    const/4 v3, 0x3

    .line 563
    const/4 v14, 0x1

    .line 564
    const/16 v16, 0x1

    .line 565
    .line 566
    goto :goto_c

    .line 567
    :cond_e
    iget-object v0, v13, LJ4/f;->h:LYf/a;

    .line 568
    .line 569
    const/4 v1, 0x0

    .line 570
    invoke-virtual {v0, v1}, LYf/a;->a(I)I

    .line 571
    .line 572
    .line 573
    move-result v3

    .line 574
    const/4 v4, 0x2

    .line 575
    if-ne v3, v4, :cond_f

    .line 576
    .line 577
    aput v21, v19, v1

    .line 578
    .line 579
    const/4 v3, 0x3

    .line 580
    const/4 v14, 0x1

    .line 581
    goto :goto_b

    .line 582
    :cond_f
    invoke-virtual {v0, v1}, LYf/a;->a(I)I

    .line 583
    .line 584
    .line 585
    move-result v3

    .line 586
    const/4 v14, 0x1

    .line 587
    if-ne v3, v14, :cond_10

    .line 588
    .line 589
    aput v21, v19, v14

    .line 590
    .line 591
    const/4 v3, 0x3

    .line 592
    goto :goto_b

    .line 593
    :cond_10
    invoke-virtual {v0, v1}, LYf/a;->a(I)I

    .line 594
    .line 595
    .line 596
    move-result v0

    .line 597
    const/4 v3, 0x3

    .line 598
    if-ne v0, v3, :cond_11

    .line 599
    .line 600
    aput v21, v19, v4

    .line 601
    .line 602
    :cond_11
    :goto_b
    move/from16 v16, v20

    .line 603
    .line 604
    :goto_c
    add-int/lit8 v15, v21, 0x1

    .line 605
    .line 606
    move-object/from16 v1, p0

    .line 607
    .line 608
    move/from16 v14, v16

    .line 609
    .line 610
    move-object/from16 v0, v18

    .line 611
    .line 612
    move-object/from16 v11, v19

    .line 613
    .line 614
    move-object/from16 v6, v22

    .line 615
    .line 616
    move-object/from16 v8, v24

    .line 617
    .line 618
    move-object/from16 v5, v25

    .line 619
    .line 620
    move-object/from16 v4, v26

    .line 621
    .line 622
    const/4 v3, -0x1

    .line 623
    goto/16 :goto_4

    .line 624
    .line 625
    :cond_12
    move-object/from16 v23, v3

    .line 626
    .line 627
    move-object/from16 v25, v5

    .line 628
    .line 629
    move-object/from16 v22, v6

    .line 630
    .line 631
    move-object/from16 v24, v8

    .line 632
    .line 633
    move-object/from16 v19, v11

    .line 634
    .line 635
    move/from16 v20, v14

    .line 636
    .line 637
    const/4 v3, 0x3

    .line 638
    const/4 v14, 0x1

    .line 639
    if-nez v20, :cond_14

    .line 640
    .line 641
    const/4 v0, 0x0

    .line 642
    const/4 v1, 0x0

    .line 643
    :goto_d
    if-ge v1, v3, :cond_14

    .line 644
    .line 645
    aget v3, v19, v1

    .line 646
    .line 647
    const/4 v4, -0x1

    .line 648
    if-ne v3, v4, :cond_13

    .line 649
    .line 650
    goto :goto_e

    .line 651
    :cond_13
    aput v3, v9, v0

    .line 652
    .line 653
    add-int/2addr v0, v14

    .line 654
    :goto_e
    add-int/2addr v1, v14

    .line 655
    const/4 v3, 0x3

    .line 656
    goto :goto_d

    .line 657
    :cond_14
    const/4 v1, 0x0

    .line 658
    const/4 v3, 0x3

    .line 659
    :goto_f
    if-ge v1, v3, :cond_16

    .line 660
    .line 661
    aget v0, v9, v1

    .line 662
    .line 663
    const/4 v4, -0x1

    .line 664
    if-ne v0, v4, :cond_15

    .line 665
    .line 666
    invoke-static {v9, v1}, Ljava/util/Arrays;->copyOf([II)[I

    .line 667
    .line 668
    .line 669
    move-result-object v9

    .line 670
    goto :goto_10

    .line 671
    :cond_15
    add-int/2addr v1, v14

    .line 672
    goto :goto_f

    .line 673
    :cond_16
    :goto_10
    iput-object v9, v10, LJ4/j4;->c:[I

    .line 674
    .line 675
    const/16 v0, 0x12

    .line 676
    .line 677
    move-object/from16 v1, v25

    .line 678
    .line 679
    invoke-interface {v1, v0}, Lz3/F;->h(I)Z

    .line 680
    .line 681
    .line 682
    move-result v0

    .line 683
    if-eqz v0, :cond_1b

    .line 684
    .line 685
    invoke-interface {v1}, Lz3/F;->i0()Lz3/y;

    .line 686
    .line 687
    .line 688
    move-result-object v0

    .line 689
    iget-object v3, v0, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 690
    .line 691
    invoke-static {v3}, Lk2/m;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 692
    .line 693
    .line 694
    move-result-object v3

    .line 695
    move-object/from16 v4, v22

    .line 696
    .line 697
    iput-object v3, v4, Lk2/m;->e:Ljava/lang/CharSequence;

    .line 698
    .line 699
    iget-object v3, v0, Lz3/y;->b:Ljava/lang/CharSequence;

    .line 700
    .line 701
    invoke-virtual {v4, v3}, Lk2/m;->c(Ljava/lang/CharSequence;)V

    .line 702
    .line 703
    .line 704
    move-object/from16 v3, p0

    .line 705
    .line 706
    iget-object v5, v3, LJ4/p;->g:LJ4/e;

    .line 707
    .line 708
    iget-object v6, v12, LJ4/G2;->m:LC3/g;

    .line 709
    .line 710
    if-eqz v5, :cond_17

    .line 711
    .line 712
    iget-object v5, v3, LJ4/p;->f:LC3/g;

    .line 713
    .line 714
    invoke-virtual {v6, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 715
    .line 716
    .line 717
    move-result v5

    .line 718
    if-nez v5, :cond_18

    .line 719
    .line 720
    :cond_17
    iput-object v6, v3, LJ4/p;->f:LC3/g;

    .line 721
    .line 722
    new-instance v5, LJ4/e;

    .line 723
    .line 724
    new-instance v7, LJ4/z4;

    .line 725
    .line 726
    sget-object v8, LJ4/p;->h:LTf/r;

    .line 727
    .line 728
    invoke-interface {v8}, LTf/r;->get()Ljava/lang/Object;

    .line 729
    .line 730
    .line 731
    move-result-object v8

    .line 732
    check-cast v8, Ljava/lang/Integer;

    .line 733
    .line 734
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 735
    .line 736
    .line 737
    move-result v8

    .line 738
    invoke-direct {v7, v6, v8}, LJ4/z4;-><init>(LC3/g;I)V

    .line 739
    .line 740
    .line 741
    invoke-direct {v5, v7}, LJ4/e;-><init>(LC3/g;)V

    .line 742
    .line 743
    .line 744
    iput-object v5, v3, LJ4/p;->g:LJ4/e;

    .line 745
    .line 746
    :cond_18
    iget-object v5, v3, LJ4/p;->g:LJ4/e;

    .line 747
    .line 748
    invoke-virtual {v5, v0}, LJ4/e;->a(Lz3/y;)LZf/q;

    .line 749
    .line 750
    .line 751
    move-result-object v0

    .line 752
    if-eqz v0, :cond_1c

    .line 753
    .line 754
    iget-object v5, v3, LJ4/p;->d:LJ4/p$b;

    .line 755
    .line 756
    if-eqz v5, :cond_19

    .line 757
    .line 758
    const/4 v14, 0x1

    .line 759
    iput-boolean v14, v5, LJ4/p$b;->c:Z

    .line 760
    .line 761
    :cond_19
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 762
    .line 763
    .line 764
    move-result v5

    .line 765
    if-eqz v5, :cond_1a

    .line 766
    .line 767
    :try_start_0
    invoke-static {v0}, LZf/m;->i1(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 768
    .line 769
    .line 770
    move-result-object v0

    .line 771
    check-cast v0, Landroid/graphics/Bitmap;

    .line 772
    .line 773
    invoke-virtual {v4, v0}, Lk2/m;->e(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 774
    .line 775
    .line 776
    goto :goto_11

    .line 777
    :catch_0
    move-exception v0

    .line 778
    new-instance v5, Ljava/lang/StringBuilder;

    .line 779
    .line 780
    const-string v6, "Failed to load bitmap: "

    .line 781
    .line 782
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 783
    .line 784
    .line 785
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 786
    .line 787
    .line 788
    move-result-object v0

    .line 789
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 790
    .line 791
    .line 792
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 793
    .line 794
    .line 795
    move-result-object v0

    .line 796
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 797
    .line 798
    .line 799
    goto :goto_11

    .line 800
    :cond_1a
    new-instance v5, LJ4/p$b;

    .line 801
    .line 802
    move-object/from16 v6, p4

    .line 803
    .line 804
    invoke-direct {v5, v4, v6}, LJ4/p$b;-><init>(Lk2/m;LJ4/j2;)V

    .line 805
    .line 806
    .line 807
    iput-object v5, v3, LJ4/p;->d:LJ4/p$b;

    .line 808
    .line 809
    invoke-virtual/range {p1 .. p1}, LJ4/q2;->b()LJ4/G2;

    .line 810
    .line 811
    .line 812
    move-result-object v6

    .line 813
    iget-object v6, v6, LJ4/G2;->l:Landroid/os/Handler;

    .line 814
    .line 815
    invoke-static {v6}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 816
    .line 817
    .line 818
    new-instance v7, LK3/A;

    .line 819
    .line 820
    invoke-direct {v7, v6}, LK3/A;-><init>(Landroid/os/Handler;)V

    .line 821
    .line 822
    .line 823
    new-instance v6, LZf/m$a;

    .line 824
    .line 825
    invoke-direct {v6, v0, v5}, LZf/m$a;-><init>(LZf/q;LZf/l;)V

    .line 826
    .line 827
    .line 828
    invoke-interface {v0, v6, v7}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 829
    .line 830
    .line 831
    goto :goto_11

    .line 832
    :cond_1b
    move-object/from16 v3, p0

    .line 833
    .line 834
    move-object/from16 v4, v22

    .line 835
    .line 836
    :cond_1c
    :goto_11
    invoke-interface {v1}, Lz3/F;->isPlaying()Z

    .line 837
    .line 838
    .line 839
    move-result v0

    .line 840
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    if-eqz v0, :cond_1d

    .line 846
    .line 847
    invoke-interface {v1}, Lz3/F;->isPlayingAd()Z

    .line 848
    .line 849
    .line 850
    move-result v0

    .line 851
    if-nez v0, :cond_1d

    .line 852
    .line 853
    invoke-interface {v1}, Lz3/F;->i()Z

    .line 854
    .line 855
    .line 856
    move-result v0

    .line 857
    if-nez v0, :cond_1d

    .line 858
    .line 859
    invoke-interface {v1}, Lz3/F;->getPlaybackParameters()Lz3/E;

    .line 860
    .line 861
    .line 862
    move-result-object v0

    .line 863
    iget v0, v0, Lz3/E;->a:F

    .line 864
    .line 865
    const/high16 v7, 0x3f800000    # 1.0f

    .line 866
    .line 867
    cmpl-float v0, v0, v7

    .line 868
    .line 869
    if-nez v0, :cond_1d

    .line 870
    .line 871
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 872
    .line 873
    .line 874
    move-result-wide v7

    .line 875
    invoke-interface {v1}, Lz3/F;->getContentPosition()J

    .line 876
    .line 877
    .line 878
    move-result-wide v0

    .line 879
    sub-long/2addr v7, v0

    .line 880
    goto :goto_12

    .line 881
    :cond_1d
    move-wide v7, v5

    .line 882
    :goto_12
    cmp-long v0, v7, v5

    .line 883
    .line 884
    if-eqz v0, :cond_1e

    .line 885
    .line 886
    const/4 v0, 0x1

    .line 887
    goto :goto_13

    .line 888
    :cond_1e
    const/4 v0, 0x0

    .line 889
    :goto_13
    if-eqz v0, :cond_1f

    .line 890
    .line 891
    :goto_14
    move-object/from16 v1, v24

    .line 892
    .line 893
    goto :goto_15

    .line 894
    :cond_1f
    const-wide/16 v7, 0x0

    .line 895
    .line 896
    goto :goto_14

    .line 897
    :goto_15
    iput-wide v7, v1, Landroid/app/Notification;->when:J

    .line 898
    .line 899
    iput-boolean v0, v4, Lk2/m;->k:Z

    .line 900
    .line 901
    iput-boolean v0, v4, Lk2/m;->l:Z

    .line 902
    .line 903
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 904
    .line 905
    const/16 v5, 0x1f

    .line 906
    .line 907
    if-lt v0, v5, :cond_20

    .line 908
    .line 909
    const/4 v14, 0x1

    .line 910
    iput v14, v4, Lk2/m;->u:I

    .line 911
    .line 912
    :cond_20
    iget-object v0, v12, LJ4/G2;->u:Landroid/app/PendingIntent;

    .line 913
    .line 914
    iput-object v0, v4, Lk2/m;->g:Landroid/app/PendingIntent;

    .line 915
    .line 916
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 917
    .line 918
    .line 919
    new-instance v0, Landroid/os/Bundle;

    .line 920
    .line 921
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 922
    .line 923
    .line 924
    const-string v5, "androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY"

    .line 925
    .line 926
    const/4 v14, 0x1

    .line 927
    invoke-virtual {v0, v5, v14}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 928
    .line 929
    .line 930
    iget-object v2, v2, LJ4/n;->a:Ljava/lang/Object;

    .line 931
    .line 932
    check-cast v2, LJ4/k3;

    .line 933
    .line 934
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 935
    .line 936
    .line 937
    move-result-object v5

    .line 938
    const/16 v6, 0x56

    .line 939
    .line 940
    invoke-static {v6}, LJ4/l4;->b(I)Z

    .line 941
    .line 942
    .line 943
    move-result v7

    .line 944
    invoke-static {v7}, LF3/m;->n(Z)V

    .line 945
    .line 946
    .line 947
    sget-object v7, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 948
    .line 949
    move-object/from16 v7, v23

    .line 950
    .line 951
    invoke-static {v2, v6, v0, v7, v5}, LJ4/l4;->a(Landroid/content/Context;ILandroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/content/Intent;

    .line 952
    .line 953
    .line 954
    move-result-object v0

    .line 955
    const/high16 v15, 0xc000000

    .line 956
    .line 957
    invoke-static {v2, v6, v0, v15}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 958
    .line 959
    .line 960
    move-result-object v0

    .line 961
    iput-object v0, v1, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    .line 962
    .line 963
    const/16 v2, 0x8

    .line 964
    .line 965
    const/4 v14, 0x1

    .line 966
    invoke-virtual {v4, v2, v14}, Lk2/m;->d(IZ)V

    .line 967
    .line 968
    .line 969
    iget v0, v3, LJ4/p;->e:I

    .line 970
    .line 971
    iput v0, v1, Landroid/app/Notification;->icon:I

    .line 972
    .line 973
    invoke-virtual {v4, v10}, Lk2/m;->f(Lk2/o;)V

    .line 974
    .line 975
    .line 976
    iput v14, v4, Lk2/m;->s:I

    .line 977
    .line 978
    const/4 v1, 0x2

    .line 979
    const/4 v2, 0x0

    .line 980
    invoke-virtual {v4, v1, v2}, Lk2/m;->d(IZ)V

    .line 981
    .line 982
    .line 983
    const-string v0, "media3_group_key"

    .line 984
    .line 985
    iput-object v0, v4, Lk2/m;->n:Ljava/lang/String;

    .line 986
    .line 987
    invoke-virtual {v4}, Lk2/m;->a()Landroid/app/Notification;

    .line 988
    .line 989
    .line 990
    move-result-object v0

    .line 991
    new-instance v1, LJ4/c2;

    .line 992
    .line 993
    invoke-direct {v1, v0}, LJ4/c2;-><init>(Landroid/app/Notification;)V

    .line 994
    .line 995
    .line 996
    return-object v1
.end method
