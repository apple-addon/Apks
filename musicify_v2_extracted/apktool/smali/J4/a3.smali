.class public final LJ4/a3;
.super LK4/A$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/a3$e;,
        LJ4/a3$d;,
        LJ4/a3$b;,
        LJ4/a3$f;,
        LJ4/a3$g;,
        LJ4/a3$c;
    }
.end annotation


# static fields
.field public static final z:I


# instance fields
.field public final e:LJ4/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ4/k<",
            "LK4/B$b;",
            ">;"
        }
    .end annotation
.end field

.field public final f:LJ4/G2;

.field public final g:LK4/B;

.field public final h:LJ4/a3$d;

.field public final i:LJ4/a3$b;

.field public final j:Z

.field public final k:LJ4/d;

.field public final l:LK4/A;

.field public final m:LJ4/a3$f;

.field public final n:Landroid/content/ComponentName;

.field public o:LJ4/f3;

.field public final p:Z

.field public volatile q:J

.field public r:LJ4/a3$d$a;

.field public s:I

.field public t:LJ4/a3$e;

.field public u:Landroid/os/Bundle;

.field public v:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "LJ4/f;",
            ">;"
        }
    .end annotation
.end field

.field public w:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "LJ4/f;",
            ">;"
        }
    .end annotation
.end field

.field public x:LJ4/s4;

.field public y:Lz3/F$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/high16 v0, 0x2000000

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    sput v0, LJ4/a3;->z:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(LJ4/G2;Landroid/net/Uri;Landroid/os/Handler;Landroid/os/Bundle;ZLUf/l0;LUf/l0;LJ4/s4;Lz3/F$a;Landroid/os/Bundle;)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const/4 v3, 0x1

    .line 6
    invoke-direct {v1}, LK4/A$b;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v2, v1, LJ4/a3;->f:LJ4/G2;

    .line 10
    .line 11
    move/from16 v0, p5

    .line 12
    .line 13
    iput-boolean v0, v1, LJ4/a3;->p:Z

    .line 14
    .line 15
    move-object/from16 v0, p6

    .line 16
    .line 17
    iput-object v0, v1, LJ4/a3;->v:LUf/E;

    .line 18
    .line 19
    move-object/from16 v0, p7

    .line 20
    .line 21
    iput-object v0, v1, LJ4/a3;->w:LUf/E;

    .line 22
    .line 23
    move-object/from16 v4, p8

    .line 24
    .line 25
    iput-object v4, v1, LJ4/a3;->x:LJ4/s4;

    .line 26
    .line 27
    move-object/from16 v4, p9

    .line 28
    .line 29
    iput-object v4, v1, LJ4/a3;->y:Lz3/F$a;

    .line 30
    .line 31
    new-instance v4, Landroid/os/Bundle;

    .line 32
    .line 33
    move-object/from16 v5, p10

    .line 34
    .line 35
    invoke-direct {v4, v5}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 36
    .line 37
    .line 38
    iput-object v4, v1, LJ4/a3;->u:Landroid/os/Bundle;

    .line 39
    .line 40
    iget-object v4, v2, LJ4/G2;->f:Landroid/content/Context;

    .line 41
    .line 42
    invoke-static {v4}, LK4/B;->a(Landroid/content/Context;)LK4/B;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    iput-object v5, v1, LJ4/a3;->g:LK4/B;

    .line 47
    .line 48
    new-instance v5, LJ4/a3$d;

    .line 49
    .line 50
    invoke-direct {v5, v1}, LJ4/a3$d;-><init>(LJ4/a3;)V

    .line 51
    .line 52
    .line 53
    iput-object v5, v1, LJ4/a3;->h:LJ4/a3$d;

    .line 54
    .line 55
    new-instance v5, LJ4/k;

    .line 56
    .line 57
    invoke-direct {v5, v2}, LJ4/k;-><init>(LJ4/G2;)V

    .line 58
    .line 59
    .line 60
    iput-object v5, v1, LJ4/a3;->e:LJ4/k;

    .line 61
    .line 62
    const-wide/32 v6, 0x493e0

    .line 63
    .line 64
    .line 65
    iput-wide v6, v1, LJ4/a3;->q:J

    .line 66
    .line 67
    new-instance v6, LJ4/a3$b;

    .line 68
    .line 69
    iget-object v7, v2, LJ4/G2;->l:Landroid/os/Handler;

    .line 70
    .line 71
    invoke-virtual {v7}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    invoke-direct {v6, v7, v5}, LJ4/a3$b;-><init>(Landroid/os/Looper;LJ4/k;)V

    .line 76
    .line 77
    .line 78
    iput-object v6, v1, LJ4/a3;->i:LJ4/a3$b;

    .line 79
    .line 80
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 81
    .line 82
    const-string v6, "motorola"

    .line 83
    .line 84
    const/16 v7, 0x21

    .line 85
    .line 86
    const/4 v8, 0x0

    .line 87
    if-ge v5, v7, :cond_1

    .line 88
    .line 89
    :cond_0
    :goto_0
    move v9, v8

    .line 90
    goto :goto_1

    .line 91
    :cond_1
    sget v9, LC3/d0;->a:I

    .line 92
    .line 93
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 94
    .line 95
    .line 96
    move-result-object v9

    .line 97
    const-string v10, "android.hardware.type.automotive"

    .line 98
    .line 99
    invoke-virtual {v9, v10}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 100
    .line 101
    .line 102
    move-result v9

    .line 103
    if-eqz v9, :cond_2

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_2
    sget-object v9, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 107
    .line 108
    const-string v10, "Google"

    .line 109
    .line 110
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v10

    .line 114
    if-nez v10, :cond_3

    .line 115
    .line 116
    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v10

    .line 120
    if-nez v10, :cond_3

    .line 121
    .line 122
    const-string v10, "vivo"

    .line 123
    .line 124
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v10

    .line 128
    if-nez v10, :cond_3

    .line 129
    .line 130
    const-string v10, "Sony"

    .line 131
    .line 132
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v10

    .line 136
    if-nez v10, :cond_3

    .line 137
    .line 138
    const-string v10, "Nothing"

    .line 139
    .line 140
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v10

    .line 144
    if-nez v10, :cond_3

    .line 145
    .line 146
    const-string v10, "unknown"

    .line 147
    .line 148
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v9

    .line 152
    if-eqz v9, :cond_0

    .line 153
    .line 154
    :cond_3
    move v9, v3

    .line 155
    :goto_1
    iput-boolean v9, v1, LJ4/a3;->j:Z

    .line 156
    .line 157
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-nez v0, :cond_4

    .line 162
    .line 163
    invoke-virtual {v1}, LJ4/a3;->L()V

    .line 164
    .line 165
    .line 166
    :cond_4
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    new-instance v9, Landroid/content/Intent;

    .line 171
    .line 172
    const-string v10, "android.intent.action.MEDIA_BUTTON"

    .line 173
    .line 174
    invoke-direct {v9, v10}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v11

    .line 181
    invoke-virtual {v9, v11}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v0, v9, v8}, Landroid/content/pm/PackageManager;->queryBroadcastReceivers(Landroid/content/Intent;I)Ljava/util/List;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 189
    .line 190
    .line 191
    move-result v9

    .line 192
    const/4 v11, 0x0

    .line 193
    if-ne v9, v3, :cond_5

    .line 194
    .line 195
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    check-cast v0, Landroid/content/pm/ResolveInfo;

    .line 200
    .line 201
    new-instance v9, Landroid/content/ComponentName;

    .line 202
    .line 203
    iget-object v0, v0, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 204
    .line 205
    iget-object v12, v0, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 206
    .line 207
    iget-object v0, v0, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    .line 208
    .line 209
    invoke-direct {v9, v12, v0}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    goto :goto_2

    .line 213
    :cond_5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 214
    .line 215
    .line 216
    move-result v9

    .line 217
    if-eqz v9, :cond_14

    .line 218
    .line 219
    move-object v9, v11

    .line 220
    :goto_2
    iput-object v9, v1, LJ4/a3;->n:Landroid/content/ComponentName;

    .line 221
    .line 222
    const/16 v0, 0x1f

    .line 223
    .line 224
    if-eqz v9, :cond_7

    .line 225
    .line 226
    if-ge v5, v0, :cond_6

    .line 227
    .line 228
    goto :goto_3

    .line 229
    :cond_6
    move v13, v8

    .line 230
    move-object v12, v9

    .line 231
    goto :goto_4

    .line 232
    :cond_7
    :goto_3
    const-string v12, "androidx.media3.session.MediaLibraryService"

    .line 233
    .line 234
    invoke-static {v4, v12}, LJ4/a3;->H(Landroid/content/Context;Ljava/lang/String;)Landroid/content/ComponentName;

    .line 235
    .line 236
    .line 237
    move-result-object v12

    .line 238
    if-nez v12, :cond_8

    .line 239
    .line 240
    const-string v12, "androidx.media3.session.MediaSessionService"

    .line 241
    .line 242
    invoke-static {v4, v12}, LJ4/a3;->H(Landroid/content/Context;Ljava/lang/String;)Landroid/content/ComponentName;

    .line 243
    .line 244
    .line 245
    move-result-object v12

    .line 246
    :cond_8
    if-eqz v12, :cond_9

    .line 247
    .line 248
    invoke-virtual {v12, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v13

    .line 252
    if-nez v13, :cond_9

    .line 253
    .line 254
    move v13, v3

    .line 255
    goto :goto_4

    .line 256
    :cond_9
    move v13, v8

    .line 257
    :goto_4
    new-instance v14, Landroid/content/Intent;

    .line 258
    .line 259
    move-object/from16 v15, p2

    .line 260
    .line 261
    invoke-direct {v14, v10, v15}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 262
    .line 263
    .line 264
    if-nez v12, :cond_b

    .line 265
    .line 266
    new-instance v12, LJ4/a3$f;

    .line 267
    .line 268
    invoke-direct {v12, v1}, LJ4/a3$f;-><init>(LJ4/a3;)V

    .line 269
    .line 270
    .line 271
    iput-object v12, v1, LJ4/a3;->m:LJ4/a3$f;

    .line 272
    .line 273
    new-instance v13, Landroid/content/IntentFilter;

    .line 274
    .line 275
    invoke-direct {v13, v10}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v15}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v10

    .line 282
    sget v15, LC3/d0;->a:I

    .line 283
    .line 284
    invoke-virtual {v13, v10}, Landroid/content/IntentFilter;->addDataScheme(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    if-ge v5, v7, :cond_a

    .line 288
    .line 289
    invoke-virtual {v4, v12, v13}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 290
    .line 291
    .line 292
    goto :goto_5

    .line 293
    :cond_a
    const/4 v7, 0x4

    .line 294
    invoke-virtual {v4, v12, v13, v7}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    .line 295
    .line 296
    .line 297
    :goto_5
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v7

    .line 301
    invoke-virtual {v14, v7}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 302
    .line 303
    .line 304
    sget v7, LJ4/a3;->z:I

    .line 305
    .line 306
    invoke-static {v4, v8, v14, v7}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 307
    .line 308
    .line 309
    move-result-object v7

    .line 310
    new-instance v12, Landroid/content/ComponentName;

    .line 311
    .line 312
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 313
    .line 314
    .line 315
    move-result-object v8

    .line 316
    invoke-direct {v12, v4, v8}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 317
    .line 318
    .line 319
    goto :goto_7

    .line 320
    :cond_b
    invoke-virtual {v14, v12}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 321
    .line 322
    .line 323
    if-eqz v13, :cond_c

    .line 324
    .line 325
    sget v7, LJ4/a3;->z:I

    .line 326
    .line 327
    invoke-static {v4, v8, v14, v7}, Landroid/app/PendingIntent;->getForegroundService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 328
    .line 329
    .line 330
    move-result-object v7

    .line 331
    goto :goto_6

    .line 332
    :cond_c
    sget v7, LJ4/a3;->z:I

    .line 333
    .line 334
    invoke-static {v4, v8, v14, v7}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 335
    .line 336
    .line 337
    move-result-object v7

    .line 338
    :goto_6
    iput-object v11, v1, LJ4/a3;->m:LJ4/a3$f;

    .line 339
    .line 340
    :goto_7
    iget-object v8, v2, LJ4/G2;->i:Ljava/lang/String;

    .line 341
    .line 342
    const-string v10, "androidx.media3.session.id"

    .line 343
    .line 344
    filled-new-array {v10, v8}, [Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v8

    .line 348
    const-string v10, "."

    .line 349
    .line 350
    invoke-static {v10, v8}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;[Ljava/lang/Object;)Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v8

    .line 354
    new-instance v10, LK4/A;

    .line 355
    .line 356
    if-ge v5, v0, :cond_d

    .line 357
    .line 358
    goto :goto_8

    .line 359
    :cond_d
    move-object v12, v11

    .line 360
    :goto_8
    if-ge v5, v0, :cond_e

    .line 361
    .line 362
    move-object/from16 p9, v7

    .line 363
    .line 364
    :goto_9
    move-object/from16 p10, p4

    .line 365
    .line 366
    move-object/from16 p6, v4

    .line 367
    .line 368
    move-object/from16 p7, v8

    .line 369
    .line 370
    move-object/from16 p5, v10

    .line 371
    .line 372
    move-object/from16 p8, v12

    .line 373
    .line 374
    goto :goto_a

    .line 375
    :cond_e
    move-object/from16 p9, v11

    .line 376
    .line 377
    goto :goto_9

    .line 378
    :goto_a
    invoke-direct/range {p5 .. p10}, LK4/A;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/content/ComponentName;Landroid/app/PendingIntent;Landroid/os/Bundle;)V

    .line 379
    .line 380
    .line 381
    move-object/from16 v7, p5

    .line 382
    .line 383
    move-object/from16 v4, p6

    .line 384
    .line 385
    iput-object v7, v1, LJ4/a3;->l:LK4/A;

    .line 386
    .line 387
    if-lt v5, v0, :cond_10

    .line 388
    .line 389
    if-eqz v9, :cond_10

    .line 390
    .line 391
    :try_start_0
    iget-object v0, v7, LK4/A;->a:LK4/A$f;

    .line 392
    .line 393
    iget-object v0, v0, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 394
    .line 395
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 396
    .line 397
    .line 398
    invoke-static {v0, v9}, LJ4/g3;->b(Landroid/media/session/MediaSession;Landroid/content/ComponentName;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 399
    .line 400
    .line 401
    goto :goto_b

    .line 402
    :catch_0
    move-exception v0

    .line 403
    sget-object v5, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 404
    .line 405
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 406
    .line 407
    .line 408
    move-result v5

    .line 409
    if-eqz v5, :cond_f

    .line 410
    .line 411
    const-string v5, "caught IllegalArgumentException on a motorola device when attempting to set the media button broadcast receiver. See https://github.com/androidx/media/issues/1730 for details."

    .line 412
    .line 413
    invoke-static {v5, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 414
    .line 415
    .line 416
    goto :goto_b

    .line 417
    :cond_f
    throw v0

    .line 418
    :cond_10
    :goto_b
    iget-object v0, v2, LJ4/G2;->u:Landroid/app/PendingIntent;

    .line 419
    .line 420
    if-eqz v0, :cond_11

    .line 421
    .line 422
    iget-object v2, v1, LJ4/a3;->l:LK4/A;

    .line 423
    .line 424
    iget-object v2, v2, LK4/A;->a:LK4/A$f;

    .line 425
    .line 426
    iget-object v2, v2, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 427
    .line 428
    invoke-virtual {v2, v0}, Landroid/media/session/MediaSession;->setSessionActivity(Landroid/app/PendingIntent;)V

    .line 429
    .line 430
    .line 431
    :cond_11
    iget-object v0, v1, LJ4/a3;->l:LK4/A;

    .line 432
    .line 433
    iget-object v0, v0, LK4/A;->a:LK4/A$f;

    .line 434
    .line 435
    iget-object v2, v0, LK4/A$d;->d:Ljava/lang/Object;

    .line 436
    .line 437
    monitor-enter v2

    .line 438
    :try_start_1
    iput-object v1, v0, LK4/A$d;->l:LK4/A$b;

    .line 439
    .line 440
    iget-object v5, v0, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 441
    .line 442
    iget-object v6, v1, LK4/A$b;->b:LK4/A$b$b;

    .line 443
    .line 444
    move-object/from16 v7, p3

    .line 445
    .line 446
    invoke-virtual {v5, v6, v7}, Landroid/media/session/MediaSession;->setCallback(Landroid/media/session/MediaSession$Callback;Landroid/os/Handler;)V

    .line 447
    .line 448
    .line 449
    iget-object v5, v1, LK4/A$b;->a:Ljava/lang/Object;

    .line 450
    .line 451
    monitor-enter v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 452
    :try_start_2
    new-instance v6, Ljava/lang/ref/WeakReference;

    .line 453
    .line 454
    invoke-direct {v6, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 455
    .line 456
    .line 457
    iput-object v6, v1, LK4/A$b;->c:Ljava/lang/ref/WeakReference;

    .line 458
    .line 459
    iget-object v0, v1, LK4/A$b;->d:LK4/A$b$a;

    .line 460
    .line 461
    if-eqz v0, :cond_12

    .line 462
    .line 463
    invoke-virtual {v0, v11}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 464
    .line 465
    .line 466
    goto :goto_c

    .line 467
    :catchall_0
    move-exception v0

    .line 468
    goto :goto_d

    .line 469
    :cond_12
    :goto_c
    new-instance v0, LK4/A$b$a;

    .line 470
    .line 471
    invoke-virtual {v7}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 472
    .line 473
    .line 474
    move-result-object v6

    .line 475
    invoke-direct {v0, v1, v6}, LK4/A$b$a;-><init>(LK4/A$b;Landroid/os/Looper;)V

    .line 476
    .line 477
    .line 478
    iput-object v0, v1, LK4/A$b;->d:LK4/A$b$a;

    .line 479
    .line 480
    monitor-exit v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 481
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 482
    iget-boolean v0, v1, LJ4/a3;->j:Z

    .line 483
    .line 484
    if-eqz v0, :cond_13

    .line 485
    .line 486
    new-instance v11, LJ4/d;

    .line 487
    .line 488
    new-instance v0, LA3/a;

    .line 489
    .line 490
    invoke-direct {v0, v1, v3}, LA3/a;-><init>(Ljava/lang/Object;I)V

    .line 491
    .line 492
    .line 493
    invoke-direct {v11, v4, v0}, LJ4/d;-><init>(Landroid/content/Context;LA3/a;)V

    .line 494
    .line 495
    .line 496
    :cond_13
    iput-object v11, v1, LJ4/a3;->k:LJ4/d;

    .line 497
    .line 498
    return-void

    .line 499
    :catchall_1
    move-exception v0

    .line 500
    goto :goto_e

    .line 501
    :goto_d
    :try_start_4
    monitor-exit v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 502
    :try_start_5
    throw v0

    .line 503
    :goto_e
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 504
    throw v0

    .line 505
    :cond_14
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 506
    .line 507
    new-instance v2, Ljava/lang/StringBuilder;

    .line 508
    .line 509
    const-string v3, "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found "

    .line 510
    .line 511
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 512
    .line 513
    .line 514
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 515
    .line 516
    .line 517
    move-result v0

    .line 518
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 519
    .line 520
    .line 521
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v0

    .line 525
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 526
    .line 527
    .line 528
    throw v1
.end method

.method public static B(LK4/A;Ljava/util/ArrayList;)V
    .locals 7

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/HashSet;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, LK4/A$g;

    .line 26
    .line 27
    iget-wide v3, v2, LK4/A$g;->b:J

    .line 28
    .line 29
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    iget-wide v4, v2, LK4/A$g;->b:J

    .line 38
    .line 39
    if-eqz v3, :cond_0

    .line 40
    .line 41
    const-string v2, "Found duplicate queue id: "

    .line 42
    .line 43
    invoke-static {v4, v5, v2}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    new-instance v3, Ljava/lang/IllegalArgumentException;

    .line 48
    .line 49
    const-string v6, "id of each queue item should be unique"

    .line 50
    .line 51
    invoke-direct {v3, v6}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-static {v2, v3}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    :cond_0
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v0, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    iget-object p0, p0, LK4/A;->a:LK4/A$f;

    .line 66
    .line 67
    iput-object p1, p0, LK4/A$d;->h:Ljava/util/ArrayList;

    .line 68
    .line 69
    iget-object p0, p0, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 70
    .line 71
    if-nez p1, :cond_2

    .line 72
    .line 73
    const/4 p1, 0x0

    .line 74
    invoke-virtual {p0, p1}, Landroid/media/session/MediaSession;->setQueue(Ljava/util/List;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_2
    new-instance v0, Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-eqz v1, :cond_4

    .line 96
    .line 97
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    check-cast v1, LK4/A$g;

    .line 102
    .line 103
    iget-object v2, v1, LK4/A$g;->c:Landroid/media/session/MediaSession$QueueItem;

    .line 104
    .line 105
    if-eqz v2, :cond_3

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_3
    iget-object v2, v1, LK4/A$g;->a:LK4/y;

    .line 109
    .line 110
    invoke-virtual {v2}, LK4/y;->b()Landroid/media/MediaDescription;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    new-instance v3, Landroid/media/session/MediaSession$QueueItem;

    .line 115
    .line 116
    iget-wide v4, v1, LK4/A$g;->b:J

    .line 117
    .line 118
    invoke-direct {v3, v2, v4, v5}, Landroid/media/session/MediaSession$QueueItem;-><init>(Landroid/media/MediaDescription;J)V

    .line 119
    .line 120
    .line 121
    iput-object v3, v1, LK4/A$g;->c:Landroid/media/session/MediaSession$QueueItem;

    .line 122
    .line 123
    move-object v2, v3

    .line 124
    :goto_2
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_4
    invoke-virtual {p0, v0}, Landroid/media/session/MediaSession;->setQueue(Ljava/util/List;)V

    .line 129
    .line 130
    .line 131
    return-void
.end method

.method public static C(LK4/A;LK4/z;)V
    .locals 6

    .line 1
    iget-object p0, p0, LK4/A;->a:LK4/A$f;

    .line 2
    .line 3
    iput-object p1, p0, LK4/A$d;->i:LK4/z;

    .line 4
    .line 5
    iget-object v0, p1, LK4/z;->b:Landroid/media/MediaMetadata;

    .line 6
    .line 7
    if-nez v0, :cond_9

    .line 8
    .line 9
    new-instance v0, Landroid/media/MediaMetadata$Builder;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/media/MediaMetadata$Builder;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-object v1, p1, LK4/z;->a:Landroid/os/Bundle;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_8

    .line 29
    .line 30
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Ljava/lang/String;

    .line 35
    .line 36
    sget-object v4, LK4/z;->d:LF/a;

    .line 37
    .line 38
    invoke-virtual {v4, v3}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    check-cast v4, Ljava/lang/Integer;

    .line 43
    .line 44
    if-nez v4, :cond_1

    .line 45
    .line 46
    const/4 v4, -0x1

    .line 47
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    :cond_1
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-eqz v4, :cond_7

    .line 56
    .line 57
    const/4 v5, 0x1

    .line 58
    if-eq v4, v5, :cond_6

    .line 59
    .line 60
    const/4 v5, 0x2

    .line 61
    if-eq v4, v5, :cond_5

    .line 62
    .line 63
    const/4 v5, 0x3

    .line 64
    if-eq v4, v5, :cond_4

    .line 65
    .line 66
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    if-eqz v4, :cond_3

    .line 71
    .line 72
    instance-of v5, v4, Ljava/lang/CharSequence;

    .line 73
    .line 74
    if-eqz v5, :cond_2

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    instance-of v5, v4, Ljava/lang/Long;

    .line 78
    .line 79
    if-eqz v5, :cond_0

    .line 80
    .line 81
    check-cast v4, Ljava/lang/Long;

    .line 82
    .line 83
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 84
    .line 85
    .line 86
    move-result-wide v4

    .line 87
    invoke-virtual {v0, v3, v4, v5}, Landroid/media/MediaMetadata$Builder;->putLong(Ljava/lang/String;J)Landroid/media/MediaMetadata$Builder;

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_3
    :goto_1
    check-cast v4, Ljava/lang/CharSequence;

    .line 92
    .line 93
    invoke-virtual {v0, v3, v4}, Landroid/media/MediaMetadata$Builder;->putText(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/media/MediaMetadata$Builder;

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_4
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    check-cast v4, Landroid/media/Rating;

    .line 102
    .line 103
    invoke-virtual {v0, v3, v4}, Landroid/media/MediaMetadata$Builder;->putRating(Ljava/lang/String;Landroid/media/Rating;)Landroid/media/MediaMetadata$Builder;

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_5
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    check-cast v4, Landroid/graphics/Bitmap;

    .line 112
    .line 113
    invoke-virtual {v0, v3, v4}, Landroid/media/MediaMetadata$Builder;->putBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;)Landroid/media/MediaMetadata$Builder;

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_6
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    invoke-virtual {v0, v3, v4}, Landroid/media/MediaMetadata$Builder;->putText(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/media/MediaMetadata$Builder;

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_7
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 126
    .line 127
    .line 128
    move-result-wide v4

    .line 129
    invoke-virtual {v0, v3, v4, v5}, Landroid/media/MediaMetadata$Builder;->putLong(Ljava/lang/String;J)Landroid/media/MediaMetadata$Builder;

    .line 130
    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_8
    invoke-virtual {v0}, Landroid/media/MediaMetadata$Builder;->build()Landroid/media/MediaMetadata;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    iput-object v0, p1, LK4/z;->b:Landroid/media/MediaMetadata;

    .line 138
    .line 139
    :cond_9
    iget-object p1, p1, LK4/z;->b:Landroid/media/MediaMetadata;

    .line 140
    .line 141
    iget-object p0, p0, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 142
    .line 143
    invoke-virtual {p0, p1}, Landroid/media/session/MediaSession;->setMetadata(Landroid/media/MediaMetadata;)V

    .line 144
    .line 145
    .line 146
    return-void
.end method

.method public static D(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Landroid/os/Bundle;)Lz3/w;
    .locals 9

    .line 1
    new-instance v0, Lz3/w$c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lz3/w$c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LUf/m0;->g:LUf/m0;

    .line 7
    .line 8
    sget-object v1, LUf/E;->b:LUf/E$b;

    .line 9
    .line 10
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 11
    .line 12
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 13
    .line 14
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 15
    .line 16
    new-instance v1, Lz3/w$f$a;

    .line 17
    .line 18
    invoke-direct {v1}, Lz3/w$f$a;-><init>()V

    .line 19
    .line 20
    .line 21
    sget-object v2, Lz3/w$h;->d:Lz3/w$h;

    .line 22
    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    const-string p0, ""

    .line 26
    .line 27
    :cond_0
    move-object v3, p0

    .line 28
    new-instance p0, Lz3/w$h$a;

    .line 29
    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lz3/w$h$a;->a:Landroid/net/Uri;

    .line 34
    .line 35
    iput-object p2, p0, Lz3/w$h$a;->b:Ljava/lang/String;

    .line 36
    .line 37
    iput-object p3, p0, Lz3/w$h$a;->c:Landroid/os/Bundle;

    .line 38
    .line 39
    new-instance v8, Lz3/w$h;

    .line 40
    .line 41
    invoke-direct {v8, p0}, Lz3/w$h;-><init>(Lz3/w$h$a;)V

    .line 42
    .line 43
    .line 44
    new-instance v2, Lz3/w;

    .line 45
    .line 46
    new-instance v4, Lz3/w$d;

    .line 47
    .line 48
    invoke-direct {v4, v0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 49
    .line 50
    .line 51
    new-instance v6, Lz3/w$f;

    .line 52
    .line 53
    invoke-direct {v6, v1}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 54
    .line 55
    .line 56
    sget-object v7, Lz3/y;->L:Lz3/y;

    .line 57
    .line 58
    const/4 v5, 0x0

    .line 59
    invoke-direct/range {v2 .. v8}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 60
    .line 61
    .line 62
    return-object v2
.end method

.method public static H(Landroid/content/Context;Ljava/lang/String;)Landroid/content/ComponentName;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroid/content/Intent;

    .line 6
    .line 7
    invoke-direct {v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {v1, p0}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    invoke-virtual {v0, v1, p0}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-interface {p1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast p0, Landroid/content/pm/ResolveInfo;

    .line 36
    .line 37
    new-instance p1, Landroid/content/ComponentName;

    .line 38
    .line 39
    iget-object p0, p0, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    .line 40
    .line 41
    iget-object v0, p0, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 42
    .line 43
    iget-object p0, p0, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 44
    .line 45
    invoke-direct {p1, v0, p0}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-object p1

    .line 49
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 50
    return-object p0
.end method


# virtual methods
.method public final A()V
    .locals 4

    .line 1
    new-instance v0, LI3/B;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LI3/B;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LJ4/a3;->l:LK4/A;

    .line 7
    .line 8
    invoke-virtual {v1}, LK4/A;->a()LK4/B$b;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x1

    .line 13
    const/4 v3, 0x3

    .line 14
    invoke-virtual {p0, v3, v0, v1, v2}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final E(LJ4/n4;)LK4/C;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, v0, LJ4/a3;->t:LJ4/a3$e;

    .line 7
    .line 8
    if-eqz v3, :cond_0

    .line 9
    .line 10
    iget-boolean v4, v3, LJ4/a3$e;->a:Z

    .line 11
    .line 12
    if-eqz v4, :cond_0

    .line 13
    .line 14
    new-instance v1, Landroid/os/Bundle;

    .line 15
    .line 16
    iget-object v2, v3, LJ4/a3$e;->d:Landroid/os/Bundle;

    .line 17
    .line 18
    invoke-direct {v1, v2}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, v0, LJ4/a3;->u:Landroid/os/Bundle;

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 24
    .line 25
    .line 26
    new-instance v17, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct/range {v17 .. v17}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 32
    .line 33
    .line 34
    move-result-wide v15

    .line 35
    iget-object v14, v3, LJ4/a3$e;->c:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    new-instance v4, LK4/C;

    .line 41
    .line 42
    const-wide/16 v18, -0x1

    .line 43
    .line 44
    iget-object v0, v3, LJ4/a3$e;->d:Landroid/os/Bundle;

    .line 45
    .line 46
    const/4 v5, 0x7

    .line 47
    const-wide/16 v6, -0x1

    .line 48
    .line 49
    const-wide/16 v8, 0x0

    .line 50
    .line 51
    const/4 v10, 0x0

    .line 52
    const-wide/16 v11, 0x0

    .line 53
    .line 54
    iget v13, v3, LJ4/a3$e;->b:I

    .line 55
    .line 56
    move-object/from16 v20, v0

    .line 57
    .line 58
    invoke-direct/range {v4 .. v20}, LK4/C;-><init>(IJJFJILjava/lang/CharSequence;JLjava/util/ArrayList;JLandroid/os/Bundle;)V

    .line 59
    .line 60
    .line 61
    return-object v4

    .line 62
    :cond_0
    invoke-virtual {v1}, LJ4/n4;->a()Lz3/D;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    const/16 v5, 0x10

    .line 67
    .line 68
    invoke-virtual {v1, v5}, LJ4/n4;->h(I)Z

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-eqz v5, :cond_1

    .line 73
    .line 74
    invoke-virtual {v1}, LJ4/n4;->l0()Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-nez v5, :cond_1

    .line 79
    .line 80
    move v5, v2

    .line 81
    goto :goto_0

    .line 82
    :cond_1
    const/4 v5, 0x0

    .line 83
    :goto_0
    if-nez v4, :cond_3

    .line 84
    .line 85
    iget-boolean v7, v0, LJ4/a3;->p:Z

    .line 86
    .line 87
    invoke-static {v1, v7}, LC3/d0;->X(Lz3/F;Z)Z

    .line 88
    .line 89
    .line 90
    move-result v7

    .line 91
    if-eqz v7, :cond_2

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_2
    const/4 v7, 0x0

    .line 95
    goto :goto_2

    .line 96
    :cond_3
    :goto_1
    move v7, v2

    .line 97
    :goto_2
    const/4 v8, 0x7

    .line 98
    const/4 v9, 0x3

    .line 99
    const/4 v10, 0x2

    .line 100
    if-eqz v4, :cond_4

    .line 101
    .line 102
    :goto_3
    move v12, v8

    .line 103
    goto :goto_5

    .line 104
    :cond_4
    sget-object v11, LJ4/t;->a:LUf/L;

    .line 105
    .line 106
    invoke-virtual {v1}, LJ4/n4;->a()Lz3/D;

    .line 107
    .line 108
    .line 109
    move-result-object v11

    .line 110
    if-eqz v11, :cond_5

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_5
    invoke-virtual {v1}, LJ4/n4;->getPlaybackState()I

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    if-eq v8, v2, :cond_b

    .line 118
    .line 119
    if-eq v8, v10, :cond_9

    .line 120
    .line 121
    if-eq v8, v9, :cond_7

    .line 122
    .line 123
    const/4 v11, 0x4

    .line 124
    if-ne v8, v11, :cond_6

    .line 125
    .line 126
    move v8, v2

    .line 127
    goto :goto_3

    .line 128
    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 129
    .line 130
    const-string v1, "Unrecognized State: "

    .line 131
    .line 132
    invoke-static {v8, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw v0

    .line 140
    :cond_7
    if-eqz v7, :cond_8

    .line 141
    .line 142
    :goto_4
    move v8, v10

    .line 143
    goto :goto_3

    .line 144
    :cond_8
    move v8, v9

    .line 145
    goto :goto_3

    .line 146
    :cond_9
    if-eqz v7, :cond_a

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_a
    const/4 v8, 0x6

    .line 150
    goto :goto_3

    .line 151
    :cond_b
    const/4 v8, 0x0

    .line 152
    goto :goto_3

    .line 153
    :goto_5
    invoke-virtual {v1}, LJ4/n4;->L()Lz3/F$a;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    iget-object v11, v0, LJ4/a3;->y:Lz3/F$a;

    .line 158
    .line 159
    invoke-static {v11, v8}, LJ4/k4;->d(Lz3/F$a;Lz3/F$a;)Lz3/F$a;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    const-wide/16 v13, 0x80

    .line 164
    .line 165
    const/4 v11, 0x0

    .line 166
    :goto_6
    iget-object v15, v8, Lz3/F$a;->a:Lz3/q;

    .line 167
    .line 168
    iget-object v15, v15, Lz3/q;->a:Landroid/util/SparseBooleanArray;

    .line 169
    .line 170
    invoke-virtual {v15}, Landroid/util/SparseBooleanArray;->size()I

    .line 171
    .line 172
    .line 173
    move-result v15

    .line 174
    if-ge v11, v15, :cond_11

    .line 175
    .line 176
    iget-object v15, v8, Lz3/F$a;->a:Lz3/q;

    .line 177
    .line 178
    invoke-virtual {v15, v11}, Lz3/q;->b(I)I

    .line 179
    .line 180
    .line 181
    move-result v15

    .line 182
    if-eq v15, v2, :cond_f

    .line 183
    .line 184
    if-eq v15, v10, :cond_e

    .line 185
    .line 186
    if-eq v15, v9, :cond_d

    .line 187
    .line 188
    move/from16 v16, v2

    .line 189
    .line 190
    const/16 v2, 0x1f

    .line 191
    .line 192
    if-eq v15, v2, :cond_c

    .line 193
    .line 194
    packed-switch v15, :pswitch_data_0

    .line 195
    .line 196
    .line 197
    const-wide/16 v17, 0x0

    .line 198
    .line 199
    goto :goto_7

    .line 200
    :pswitch_0
    const-wide/32 v17, 0x40000

    .line 201
    .line 202
    .line 203
    goto :goto_7

    .line 204
    :pswitch_1
    const-wide/32 v17, 0x280000

    .line 205
    .line 206
    .line 207
    goto :goto_7

    .line 208
    :pswitch_2
    const-wide/32 v17, 0x400000

    .line 209
    .line 210
    .line 211
    goto :goto_7

    .line 212
    :pswitch_3
    const-wide/16 v17, 0x40

    .line 213
    .line 214
    goto :goto_7

    .line 215
    :pswitch_4
    const-wide/16 v17, 0x8

    .line 216
    .line 217
    goto :goto_7

    .line 218
    :pswitch_5
    const-wide/16 v17, 0x1000

    .line 219
    .line 220
    goto :goto_7

    .line 221
    :pswitch_6
    const-wide/16 v17, 0x20

    .line 222
    .line 223
    goto :goto_7

    .line 224
    :pswitch_7
    const-wide/16 v17, 0x10

    .line 225
    .line 226
    goto :goto_7

    .line 227
    :pswitch_8
    const-wide/16 v17, 0x100

    .line 228
    .line 229
    goto :goto_7

    .line 230
    :cond_c
    const-wide/32 v17, 0x3ac00

    .line 231
    .line 232
    .line 233
    goto :goto_7

    .line 234
    :cond_d
    move/from16 v16, v2

    .line 235
    .line 236
    const-wide/16 v17, 0x1

    .line 237
    .line 238
    goto :goto_7

    .line 239
    :cond_e
    move/from16 v16, v2

    .line 240
    .line 241
    const-wide/16 v17, 0x4000

    .line 242
    .line 243
    goto :goto_7

    .line 244
    :cond_f
    move/from16 v16, v2

    .line 245
    .line 246
    if-eqz v7, :cond_10

    .line 247
    .line 248
    const-wide/16 v17, 0x204

    .line 249
    .line 250
    goto :goto_7

    .line 251
    :cond_10
    const-wide/16 v17, 0x202

    .line 252
    .line 253
    :goto_7
    or-long v13, v13, v17

    .line 254
    .line 255
    add-int/lit8 v11, v11, 0x1

    .line 256
    .line 257
    move/from16 v2, v16

    .line 258
    .line 259
    goto :goto_6

    .line 260
    :cond_11
    move/from16 v16, v2

    .line 261
    .line 262
    iget-object v2, v0, LJ4/a3;->w:LUf/E;

    .line 263
    .line 264
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 265
    .line 266
    .line 267
    move-result v2

    .line 268
    if-nez v2, :cond_12

    .line 269
    .line 270
    iget-object v2, v0, LJ4/a3;->v:LUf/E;

    .line 271
    .line 272
    invoke-static {v10, v2}, LJ4/f;->c(ILjava/util/List;)Z

    .line 273
    .line 274
    .line 275
    move-result v2

    .line 276
    if-eqz v2, :cond_12

    .line 277
    .line 278
    const-wide/16 v10, -0x11

    .line 279
    .line 280
    and-long/2addr v13, v10

    .line 281
    :cond_12
    iget-object v2, v0, LJ4/a3;->w:LUf/E;

    .line 282
    .line 283
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 284
    .line 285
    .line 286
    move-result v2

    .line 287
    if-nez v2, :cond_13

    .line 288
    .line 289
    iget-object v2, v0, LJ4/a3;->v:LUf/E;

    .line 290
    .line 291
    invoke-static {v9, v2}, LJ4/f;->c(ILjava/util/List;)Z

    .line 292
    .line 293
    .line 294
    move-result v2

    .line 295
    if-eqz v2, :cond_13

    .line 296
    .line 297
    const-wide/16 v9, -0x21

    .line 298
    .line 299
    and-long/2addr v13, v9

    .line 300
    :cond_13
    if-nez v5, :cond_14

    .line 301
    .line 302
    const-wide/16 v9, -0x101

    .line 303
    .line 304
    and-long/2addr v13, v9

    .line 305
    :cond_14
    move-wide/from16 v18, v13

    .line 306
    .line 307
    const/16 v2, 0x11

    .line 308
    .line 309
    invoke-virtual {v1, v2}, LJ4/n4;->h(I)Z

    .line 310
    .line 311
    .line 312
    move-result v2

    .line 313
    const/4 v7, -0x1

    .line 314
    const-wide/16 v9, -0x1

    .line 315
    .line 316
    if-eqz v2, :cond_16

    .line 317
    .line 318
    invoke-virtual {v1}, LJ4/n4;->Z()I

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    sget-object v11, LJ4/t;->a:LUf/L;

    .line 323
    .line 324
    if-ne v2, v7, :cond_15

    .line 325
    .line 326
    move-wide v13, v9

    .line 327
    goto :goto_8

    .line 328
    :cond_15
    int-to-long v13, v2

    .line 329
    :goto_8
    move-wide/from16 v25, v13

    .line 330
    .line 331
    goto :goto_9

    .line 332
    :cond_16
    move-wide/from16 v25, v9

    .line 333
    .line 334
    :goto_9
    invoke-virtual {v1}, LJ4/n4;->getPlaybackParameters()Lz3/E;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    iget v2, v2, Lz3/E;->a:F

    .line 339
    .line 340
    invoke-virtual {v1}, LJ4/n4;->isPlaying()Z

    .line 341
    .line 342
    .line 343
    move-result v11

    .line 344
    if-eqz v11, :cond_17

    .line 345
    .line 346
    if-eqz v5, :cond_17

    .line 347
    .line 348
    move/from16 v17, v2

    .line 349
    .line 350
    goto :goto_a

    .line 351
    :cond_17
    const/4 v11, 0x0

    .line 352
    move/from16 v17, v11

    .line 353
    .line 354
    :goto_a
    new-instance v11, Landroid/os/Bundle;

    .line 355
    .line 356
    if-eqz v4, :cond_18

    .line 357
    .line 358
    iget-object v13, v4, Lz3/D;->c:Landroid/os/Bundle;

    .line 359
    .line 360
    invoke-direct {v11, v13}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 361
    .line 362
    .line 363
    goto :goto_b

    .line 364
    :cond_18
    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    .line 365
    .line 366
    .line 367
    :goto_b
    if-nez v4, :cond_19

    .line 368
    .line 369
    if-eqz v3, :cond_19

    .line 370
    .line 371
    iget-object v13, v3, LJ4/a3$e;->d:Landroid/os/Bundle;

    .line 372
    .line 373
    invoke-virtual {v11, v13}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 374
    .line 375
    .line 376
    :cond_19
    iget-object v13, v0, LJ4/a3;->u:Landroid/os/Bundle;

    .line 377
    .line 378
    invoke-virtual {v11, v13}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 379
    .line 380
    .line 381
    const-string v13, "EXO_SPEED"

    .line 382
    .line 383
    invoke-virtual {v11, v13, v2}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v1}, LJ4/n4;->m0()Lz3/w;

    .line 387
    .line 388
    .line 389
    move-result-object v2

    .line 390
    if-eqz v2, :cond_1a

    .line 391
    .line 392
    const-string v13, ""

    .line 393
    .line 394
    iget-object v2, v2, Lz3/w;->a:Ljava/lang/String;

    .line 395
    .line 396
    invoke-virtual {v13, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 397
    .line 398
    .line 399
    move-result v13

    .line 400
    if-nez v13, :cond_1a

    .line 401
    .line 402
    const-string v13, "androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID"

    .line 403
    .line 404
    invoke-virtual {v11, v13, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 405
    .line 406
    .line 407
    :cond_1a
    if-eqz v5, :cond_1b

    .line 408
    .line 409
    invoke-virtual {v1}, LJ4/n4;->getCurrentPosition()J

    .line 410
    .line 411
    .line 412
    move-result-wide v13

    .line 413
    goto :goto_c

    .line 414
    :cond_1b
    move-wide v13, v9

    .line 415
    :goto_c
    if-eqz v5, :cond_1c

    .line 416
    .line 417
    invoke-virtual {v1}, LJ4/n4;->getBufferedPosition()J

    .line 418
    .line 419
    .line 420
    move-result-wide v9

    .line 421
    :cond_1c
    new-instance v1, Ljava/util/ArrayList;

    .line 422
    .line 423
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 424
    .line 425
    .line 426
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 427
    .line 428
    .line 429
    move-result-wide v22

    .line 430
    const/4 v2, 0x0

    .line 431
    :goto_d
    iget-object v5, v0, LJ4/a3;->v:LUf/E;

    .line 432
    .line 433
    invoke-virtual {v5}, Ljava/util/AbstractCollection;->size()I

    .line 434
    .line 435
    .line 436
    move-result v5

    .line 437
    if-ge v2, v5, :cond_2c

    .line 438
    .line 439
    iget-object v5, v0, LJ4/a3;->v:LUf/E;

    .line 440
    .line 441
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v5

    .line 445
    check-cast v5, LJ4/f;

    .line 446
    .line 447
    iget-object v15, v5, LJ4/f;->a:LJ4/r4;

    .line 448
    .line 449
    if-eqz v15, :cond_20

    .line 450
    .line 451
    iget-boolean v6, v5, LJ4/f;->i:Z

    .line 452
    .line 453
    if-eqz v6, :cond_20

    .line 454
    .line 455
    iget v6, v15, LJ4/r4;->a:I

    .line 456
    .line 457
    if-nez v6, :cond_20

    .line 458
    .line 459
    iget-object v6, v0, LJ4/a3;->x:LJ4/s4;

    .line 460
    .line 461
    if-eqz v15, :cond_1d

    .line 462
    .line 463
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 464
    .line 465
    .line 466
    iget-object v6, v6, LJ4/s4;->a:LUf/L;

    .line 467
    .line 468
    invoke-virtual {v6, v15}, LUf/C;->contains(Ljava/lang/Object;)Z

    .line 469
    .line 470
    .line 471
    move-result v6

    .line 472
    if-nez v6, :cond_1e

    .line 473
    .line 474
    :cond_1d
    iget v6, v5, LJ4/f;->b:I

    .line 475
    .line 476
    if-eq v6, v7, :cond_1f

    .line 477
    .line 478
    invoke-virtual {v8, v6}, Lz3/F$a;->a(I)Z

    .line 479
    .line 480
    .line 481
    move-result v6

    .line 482
    if-eqz v6, :cond_1f

    .line 483
    .line 484
    :cond_1e
    move/from16 v6, v16

    .line 485
    .line 486
    goto :goto_e

    .line 487
    :cond_1f
    const/4 v6, 0x0

    .line 488
    :goto_e
    iget-object v7, v15, LJ4/r4;->b:Ljava/lang/String;

    .line 489
    .line 490
    if-nez v6, :cond_21

    .line 491
    .line 492
    invoke-static {v7}, LJ4/f;->n(Ljava/lang/String;)Z

    .line 493
    .line 494
    .line 495
    move-result v6

    .line 496
    if-eqz v6, :cond_20

    .line 497
    .line 498
    goto :goto_f

    .line 499
    :cond_20
    move/from16 v28, v2

    .line 500
    .line 501
    goto/16 :goto_15

    .line 502
    .line 503
    :cond_21
    :goto_f
    iget v6, v5, LJ4/f;->c:I

    .line 504
    .line 505
    if-eqz v6, :cond_22

    .line 506
    .line 507
    move/from16 v24, v16

    .line 508
    .line 509
    goto :goto_10

    .line 510
    :cond_22
    const/16 v24, 0x0

    .line 511
    .line 512
    :goto_10
    iget-object v0, v5, LJ4/f;->e:Landroid/net/Uri;

    .line 513
    .line 514
    if-eqz v0, :cond_23

    .line 515
    .line 516
    move/from16 v27, v16

    .line 517
    .line 518
    :goto_11
    move-object/from16 p1, v0

    .line 519
    .line 520
    goto :goto_12

    .line 521
    :cond_23
    const/16 v27, 0x0

    .line 522
    .line 523
    goto :goto_11

    .line 524
    :goto_12
    iget-object v0, v5, LJ4/f;->g:Landroid/os/Bundle;

    .line 525
    .line 526
    iget-object v15, v15, LJ4/r4;->c:Landroid/os/Bundle;

    .line 527
    .line 528
    if-nez v24, :cond_24

    .line 529
    .line 530
    if-nez v27, :cond_24

    .line 531
    .line 532
    invoke-virtual {v0}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 533
    .line 534
    .line 535
    move-result v28

    .line 536
    if-nez v28, :cond_25

    .line 537
    .line 538
    :cond_24
    move/from16 v28, v2

    .line 539
    .line 540
    goto :goto_13

    .line 541
    :cond_25
    move/from16 v28, v2

    .line 542
    .line 543
    goto :goto_14

    .line 544
    :goto_13
    new-instance v2, Landroid/os/Bundle;

    .line 545
    .line 546
    invoke-direct {v2, v15}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 547
    .line 548
    .line 549
    move-object v15, v2

    .line 550
    :goto_14
    invoke-virtual {v0}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 551
    .line 552
    .line 553
    move-result v2

    .line 554
    if-nez v2, :cond_26

    .line 555
    .line 556
    invoke-virtual {v15, v0}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 557
    .line 558
    .line 559
    :cond_26
    if-eqz v24, :cond_27

    .line 560
    .line 561
    const-string v0, "androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT"

    .line 562
    .line 563
    invoke-virtual {v15, v0, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 564
    .line 565
    .line 566
    :cond_27
    if-eqz v27, :cond_28

    .line 567
    .line 568
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 569
    .line 570
    .line 571
    invoke-virtual/range {p1 .. p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object v0

    .line 575
    const-string v2, "androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT"

    .line 576
    .line 577
    invoke-virtual {v15, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 578
    .line 579
    .line 580
    :cond_28
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 581
    .line 582
    .line 583
    move-result v0

    .line 584
    if-nez v0, :cond_2b

    .line 585
    .line 586
    iget-object v0, v5, LJ4/f;->f:Ljava/lang/CharSequence;

    .line 587
    .line 588
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 589
    .line 590
    .line 591
    move-result v2

    .line 592
    if-nez v2, :cond_2a

    .line 593
    .line 594
    iget v2, v5, LJ4/f;->d:I

    .line 595
    .line 596
    if-eqz v2, :cond_29

    .line 597
    .line 598
    new-instance v5, LK4/C$b;

    .line 599
    .line 600
    invoke-direct {v5, v7, v0, v2, v15}, LK4/C$b;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;ILandroid/os/Bundle;)V

    .line 601
    .line 602
    .line 603
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 604
    .line 605
    .line 606
    goto :goto_15

    .line 607
    :cond_29
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 608
    .line 609
    const-string v1, "You must specify an icon resource id to build a CustomAction"

    .line 610
    .line 611
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 612
    .line 613
    .line 614
    throw v0

    .line 615
    :cond_2a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 616
    .line 617
    const-string v1, "You must specify a name to build a CustomAction"

    .line 618
    .line 619
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 620
    .line 621
    .line 622
    throw v0

    .line 623
    :cond_2b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 624
    .line 625
    const-string v1, "You must specify an action to build a CustomAction"

    .line 626
    .line 627
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 628
    .line 629
    .line 630
    throw v0

    .line 631
    :goto_15
    add-int/lit8 v2, v28, 0x1

    .line 632
    .line 633
    move-object/from16 v0, p0

    .line 634
    .line 635
    const/4 v7, -0x1

    .line 636
    goto/16 :goto_d

    .line 637
    .line 638
    :cond_2c
    if-eqz v4, :cond_2d

    .line 639
    .line 640
    sget-object v0, LJ4/t;->a:LUf/L;

    .line 641
    .line 642
    iget v0, v4, Lz3/D;->a:I

    .line 643
    .line 644
    invoke-static {v0}, LJ4/t;->g(I)I

    .line 645
    .line 646
    .line 647
    move-result v6

    .line 648
    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 649
    .line 650
    .line 651
    move-result-object v0

    .line 652
    :goto_16
    move-object/from16 v21, v0

    .line 653
    .line 654
    move/from16 v20, v6

    .line 655
    .line 656
    move-object/from16 v27, v11

    .line 657
    .line 658
    goto :goto_17

    .line 659
    :cond_2d
    if-eqz v3, :cond_2e

    .line 660
    .line 661
    iget v6, v3, LJ4/a3$e;->b:I

    .line 662
    .line 663
    iget-object v0, v3, LJ4/a3$e;->c:Ljava/lang/String;

    .line 664
    .line 665
    goto :goto_16

    .line 666
    :cond_2e
    const/4 v0, 0x0

    .line 667
    move-object/from16 v21, v0

    .line 668
    .line 669
    move-object/from16 v27, v11

    .line 670
    .line 671
    const/16 v20, 0x0

    .line 672
    .line 673
    :goto_17
    new-instance v11, LK4/C;

    .line 674
    .line 675
    move-object/from16 v24, v1

    .line 676
    .line 677
    move-wide v15, v9

    .line 678
    invoke-direct/range {v11 .. v27}, LK4/C;-><init>(IJJFJILjava/lang/CharSequence;JLjava/util/ArrayList;JLandroid/os/Bundle;)V

    .line 679
    .line 680
    .line 681
    return-object v11

    .line 682
    nop

    .line 683
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_8
        :pswitch_7
        :pswitch_7
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final F(ILJ4/a3$g;LK4/B$b;Z)V
    .locals 7

    .line 1
    iget-object v0, p0, LJ4/a3;->f:LJ4/G2;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ4/G2;->p()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    if-nez p3, :cond_1

    .line 11
    .line 12
    new-instance p0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string p2, "RemoteUserInfo is null, ignoring command="

    .line 15
    .line 16
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-static {p0}, LC3/x;->b(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    iget-object v0, v0, LJ4/G2;->l:Landroid/os/Handler;

    .line 31
    .line 32
    new-instance v1, LJ4/Y2;

    .line 33
    .line 34
    move-object v2, p0

    .line 35
    move v3, p1

    .line 36
    move-object v5, p2

    .line 37
    move-object v4, p3

    .line 38
    move v6, p4

    .line 39
    invoke-direct/range {v1 .. v6}, LJ4/Y2;-><init>(LJ4/a3;ILK4/B$b;LJ4/a3$g;Z)V

    .line 40
    .line 41
    .line 42
    invoke-static {v0, v1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final G(LJ4/r4;ILJ4/a3$g;LK4/B$b;)V
    .locals 7

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string p3, "RemoteUserInfo is null, ignoring command="

    .line 6
    .line 7
    invoke-direct {p0, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :cond_0
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0}, LC3/x;->b(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    iget-object v0, p0, LJ4/a3;->f:LJ4/G2;

    .line 28
    .line 29
    iget-object v0, v0, LJ4/G2;->l:Landroid/os/Handler;

    .line 30
    .line 31
    new-instance v1, LJ4/S2;

    .line 32
    .line 33
    move-object v2, p0

    .line 34
    move-object v3, p1

    .line 35
    move v4, p2

    .line 36
    move-object v6, p3

    .line 37
    move-object v5, p4

    .line 38
    invoke-direct/range {v1 .. v6}, LJ4/S2;-><init>(LJ4/a3;LJ4/r4;ILK4/B$b;LJ4/a3$g;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v0, v1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final I(Lz3/w;ZZ)V
    .locals 1

    .line 1
    new-instance v0, LJ4/L2;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, LJ4/L2;-><init>(LJ4/a3;Lz3/w;ZZ)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LJ4/a3;->l:LK4/A;

    .line 7
    .line 8
    invoke-virtual {p1}, LK4/A;->a()LK4/B$b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 p2, 0x0

    .line 13
    const/16 p3, 0x1f

    .line 14
    .line 15
    invoke-virtual {p0, p3, v0, p1, p2}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final J(LJ4/s4;Lz3/F$a;)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/a3;->y:Lz3/F$a;

    .line 2
    .line 3
    const/16 v1, 0x11

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lz3/F$a;->a(I)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p2, v1}, Lz3/F$a;->a(I)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    iput-object p1, p0, LJ4/a3;->x:LJ4/s4;

    .line 19
    .line 20
    iput-object p2, p0, LJ4/a3;->y:Lz3/F$a;

    .line 21
    .line 22
    iget-object p1, p0, LJ4/a3;->w:LUf/E;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, LJ4/a3;->M()V

    .line 31
    .line 32
    .line 33
    :cond_1
    iget-object p1, p0, LJ4/a3;->f:LJ4/G2;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget-object p2, p1, LJ4/G2;->t:LJ4/n4;

    .line 38
    .line 39
    iget-object p1, p1, LJ4/G2;->l:Landroid/os/Handler;

    .line 40
    .line 41
    new-instance v0, LJ4/V2;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-direct {v0, p0, v1, p2}, LJ4/V2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p1, v0}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    iget-object p1, p1, LJ4/G2;->t:LJ4/n4;

    .line 52
    .line 53
    invoke-virtual {p0, p1}, LJ4/a3;->N(LJ4/n4;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final K(LK4/B$b;)LJ4/q2$e;
    .locals 8

    .line 1
    iget-object v0, p0, LJ4/a3;->e:LJ4/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    new-instance v6, LJ4/a3$c;

    .line 10
    .line 11
    invoke-direct {v6, p1}, LJ4/a3$c;-><init>(LK4/B$b;)V

    .line 12
    .line 13
    .line 14
    new-instance v1, LJ4/q2$e;

    .line 15
    .line 16
    iget-object v0, p0, LJ4/a3;->g:LK4/B;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LK4/B;->b(LK4/B$b;)Z

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    sget-object v7, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    move-object v2, p1

    .line 27
    invoke-direct/range {v1 .. v7}, LJ4/q2$e;-><init>(LK4/B$b;IIZLJ4/q2$d;Landroid/os/Bundle;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, LJ4/a3;->f:LJ4/G2;

    .line 31
    .line 32
    invoke-virtual {p1, v1}, LJ4/G2;->s(LJ4/q2$e;)LJ4/q2$c;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iget-object v0, p0, LJ4/a3;->e:LJ4/k;

    .line 37
    .line 38
    iget-object v3, p1, LJ4/q2$c;->a:LJ4/s4;

    .line 39
    .line 40
    iget-object p1, p1, LJ4/q2$c;->b:Lz3/F$a;

    .line 41
    .line 42
    invoke-virtual {v0, v2, v1, v3, p1}, LJ4/k;->a(Ljava/lang/Object;LJ4/q2$e;LJ4/s4;Lz3/F$a;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, LJ4/a3;->f:LJ4/G2;

    .line 46
    .line 47
    iget-boolean v0, p1, LJ4/G2;->A:Z

    .line 48
    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    invoke-static {v1}, LJ4/G2;->q(LJ4/q2$e;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_0

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    iget-object v0, p1, LJ4/G2;->e:LJ4/q2$b;

    .line 59
    .line 60
    iget-object p1, p1, LJ4/G2;->k:LJ4/q2;

    .line 61
    .line 62
    invoke-interface {v0, p1, v1}, LJ4/q2$b;->p(LJ4/q2;LJ4/q2$e;)V

    .line 63
    .line 64
    .line 65
    :goto_0
    move-object v0, v1

    .line 66
    :cond_1
    iget-object p1, p0, LJ4/a3;->i:LJ4/a3$b;

    .line 67
    .line 68
    iget-wide v1, p0, LJ4/a3;->q:J

    .line 69
    .line 70
    const/16 p0, 0x3e9

    .line 71
    .line 72
    invoke-virtual {p1, p0, v0}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, p0, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p1, p0, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 80
    .line 81
    .line 82
    return-object v0
.end method

.method public final L()V
    .locals 6

    .line 1
    iget-object v0, p0, LJ4/a3;->w:LUf/E;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/a3;->x:LJ4/s4;

    .line 4
    .line 5
    iget-object v2, p0, LJ4/a3;->y:Lz3/F$a;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, LJ4/f;->g(Ljava/util/List;LJ4/s4;Lz3/F$a;)LUf/l0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x1

    .line 12
    const/16 v2, 0x9

    .line 13
    .line 14
    invoke-static {v0, v1, v1, v2}, LJ4/f;->j(Ljava/util/List;ZZI)LUf/l0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, LJ4/a3;->v:LUf/E;

    .line 19
    .line 20
    iget-boolean v0, p0, LJ4/a3;->j:Z

    .line 21
    .line 22
    const-string v2, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT"

    .line 23
    .line 24
    const-string v3, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS"

    .line 25
    .line 26
    const/4 v4, 0x2

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, LJ4/a3;->k:LJ4/d;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    iget-object v0, v0, LJ4/d;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    :goto_0
    iget-object v0, p0, LJ4/a3;->u:Landroid/os/Bundle;

    .line 44
    .line 45
    iget-object v5, p0, LJ4/a3;->v:LUf/E;

    .line 46
    .line 47
    invoke-static {v4, v5}, LJ4/f;->c(ILjava/util/List;)Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    xor-int/2addr v4, v1

    .line 52
    invoke-virtual {v0, v3, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, LJ4/a3;->u:Landroid/os/Bundle;

    .line 56
    .line 57
    iget-object p0, p0, LJ4/a3;->v:LUf/E;

    .line 58
    .line 59
    const/4 v3, 0x3

    .line 60
    invoke-static {v3, p0}, LJ4/f;->c(ILjava/util/List;)Z

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    xor-int/2addr p0, v1

    .line 65
    invoke-virtual {v0, v2, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    :goto_1
    iget-object v0, p0, LJ4/a3;->v:LUf/E;

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    const/4 v5, 0x0

    .line 76
    if-nez v0, :cond_3

    .line 77
    .line 78
    iget-object v0, p0, LJ4/a3;->v:LUf/E;

    .line 79
    .line 80
    invoke-static {v4, v0}, LJ4/f;->c(ILjava/util/List;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_3

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_3
    move v1, v5

    .line 88
    :goto_2
    iget-object v0, p0, LJ4/a3;->u:Landroid/os/Bundle;

    .line 89
    .line 90
    invoke-virtual {v0, v3, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 91
    .line 92
    .line 93
    iget-object p0, p0, LJ4/a3;->u:Landroid/os/Bundle;

    .line 94
    .line 95
    invoke-virtual {p0, v2, v5}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method public final M()V
    .locals 6

    .line 1
    iget-object v0, p0, LJ4/a3;->u:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v1, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iget-object v3, p0, LJ4/a3;->u:Landroid/os/Bundle;

    .line 11
    .line 12
    const-string v4, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT"

    .line 13
    .line 14
    invoke-virtual {v3, v4, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    invoke-virtual {p0}, LJ4/a3;->L()V

    .line 19
    .line 20
    .line 21
    iget-object v5, p0, LJ4/a3;->u:Landroid/os/Bundle;

    .line 22
    .line 23
    invoke-virtual {v5, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-ne v1, v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, LJ4/a3;->u:Landroid/os/Bundle;

    .line 30
    .line 31
    invoke-virtual {v0, v4, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eq v0, v3, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    return-void

    .line 39
    :cond_1
    :goto_0
    iget-object v0, p0, LJ4/a3;->u:Landroid/os/Bundle;

    .line 40
    .line 41
    iget-object p0, p0, LJ4/a3;->l:LK4/A;

    .line 42
    .line 43
    iget-object p0, p0, LK4/A;->a:LK4/A$f;

    .line 44
    .line 45
    iget-object p0, p0, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Landroid/media/session/MediaSession;->setExtras(Landroid/os/Bundle;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final N(LJ4/n4;)V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/a3;->f:LJ4/G2;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/G2;->l:Landroid/os/Handler;

    .line 4
    .line 5
    new-instance v1, LJ4/D1;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v1, p0, v2, p1}, LJ4/D1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final a(LK4/y;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, LJ4/O2;

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    invoke-direct {v0, p0, p1, v1}, LJ4/O2;-><init>(LJ4/a3;LK4/y;I)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, LJ4/a3;->l:LK4/A;

    .line 10
    .line 11
    invoke-virtual {p1}, LK4/A;->a()LK4/B$b;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 v1, 0x0

    .line 16
    const/16 v2, 0x14

    .line 17
    .line 18
    invoke-virtual {p0, v2, v0, p1, v1}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final b(LK4/y;I)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-eq p2, v0, :cond_0

    .line 5
    .line 6
    if-gez p2, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance v0, LJ4/O2;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1, p2}, LJ4/O2;-><init>(LJ4/a3;LK4/y;I)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, LJ4/a3;->l:LK4/A;

    .line 15
    .line 16
    invoke-virtual {p1}, LK4/A;->a()LK4/B$b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 p2, 0x0

    .line 21
    const/16 v1, 0x14

    .line 22
    .line 23
    invoke-virtual {p0, v1, v0, p1, p2}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void
.end method

.method public final c(Ljava/lang/String;Landroid/os/Bundle;Landroid/os/ResultReceiver;)V
    .locals 3

    .line 1
    const-string v0, "androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const-string v0, "androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    if-eqz p3, :cond_1

    .line 20
    .line 21
    iget-object p0, p0, LJ4/a3;->f:LJ4/G2;

    .line 22
    .line 23
    iget-object p0, p0, LJ4/G2;->j:LJ4/w4;

    .line 24
    .line 25
    invoke-virtual {p0}, LJ4/w4;->b()Landroid/os/Bundle;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p3, v1, p0}, Landroid/os/ResultReceiver;->send(ILandroid/os/Bundle;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    new-instance v0, LJ4/r4;

    .line 34
    .line 35
    sget-object v2, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 36
    .line 37
    invoke-direct {v0, p1, v2}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 38
    .line 39
    .line 40
    new-instance p1, LJ4/Q2;

    .line 41
    .line 42
    invoke-direct {p1, p0, v0, p2, p3}, LJ4/Q2;-><init>(LJ4/a3;LJ4/r4;Landroid/os/Bundle;Landroid/os/ResultReceiver;)V

    .line 43
    .line 44
    .line 45
    iget-object p2, p0, LJ4/a3;->l:LK4/A;

    .line 46
    .line 47
    invoke-virtual {p2}, LK4/A;->a()LK4/B$b;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p0, v0, v1, p1, p2}, LJ4/a3;->G(LJ4/r4;ILJ4/a3$g;LK4/B$b;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final d(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 5

    .line 1
    const-string v0, "androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_2

    .line 10
    .line 11
    :cond_0
    if-eqz p2, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    sget-object p2, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 15
    .line 16
    :goto_0
    new-instance v0, LJ4/r4;

    .line 17
    .line 18
    invoke-direct {v0, p1, p2}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1}, LJ4/f;->n(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    iget-object v2, p0, LJ4/a3;->l:LK4/A;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    if-eqz v1, :cond_a

    .line 29
    .line 30
    :try_start_0
    invoke-static {v0}, LJ4/f;->d(LJ4/r4;)LJ4/f;

    .line 31
    .line 32
    .line 33
    move-result-object p2
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    invoke-virtual {p2}, LJ4/f;->b()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_2

    .line 39
    .line 40
    const-string p0, "Can\'t execute predefined custom command: "

    .line 41
    .line 42
    invoke-virtual {p0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    const/4 p1, 0x1

    .line 51
    iget-object v0, p2, LJ4/f;->j:Ljava/lang/Object;

    .line 52
    .line 53
    iget-object v1, p2, LJ4/f;->a:LJ4/r4;

    .line 54
    .line 55
    if-eqz v1, :cond_4

    .line 56
    .line 57
    iget p2, v1, LJ4/r4;->a:I

    .line 58
    .line 59
    const v1, 0x9c4a

    .line 60
    .line 61
    .line 62
    if-ne p2, v1, :cond_3

    .line 63
    .line 64
    move v3, p1

    .line 65
    :cond_3
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    check-cast v0, Lz3/G;

    .line 72
    .line 73
    new-instance p1, LJ4/Q0;

    .line 74
    .line 75
    invoke-direct {p1, p0, v0}, LJ4/Q0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2}, LK4/A;->a()LK4/B$b;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    const/4 v0, 0x0

    .line 83
    invoke-virtual {p0, v0, v1, p1, p2}, LJ4/a3;->G(LJ4/r4;ILJ4/a3$g;LK4/B$b;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_4
    iget-object v1, p0, LJ4/a3;->f:LJ4/G2;

    .line 88
    .line 89
    iget-object v1, v1, LJ4/G2;->t:LJ4/n4;

    .line 90
    .line 91
    iget v4, p2, LJ4/f;->b:I

    .line 92
    .line 93
    if-eq v4, p1, :cond_6

    .line 94
    .line 95
    :cond_5
    move v1, v3

    .line 96
    goto :goto_1

    .line 97
    :cond_6
    if-nez v0, :cond_7

    .line 98
    .line 99
    invoke-virtual {v1}, LJ4/n4;->getPlayWhenReady()Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-nez v1, :cond_5

    .line 104
    .line 105
    move v1, p1

    .line 106
    goto :goto_1

    .line 107
    :cond_7
    move-object v1, v0

    .line 108
    check-cast v1, Ljava/lang/Boolean;

    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    :goto_1
    if-eqz v1, :cond_8

    .line 115
    .line 116
    new-instance p2, LJ4/P2;

    .line 117
    .line 118
    invoke-direct {p2, p0}, LJ4/P2;-><init>(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2}, LK4/A;->a()LK4/B$b;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {p0, p1, p2, v0, v3}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :cond_8
    const/16 v1, 0x1f

    .line 130
    .line 131
    if-ne v4, v1, :cond_9

    .line 132
    .line 133
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    check-cast v0, Lz3/w;

    .line 137
    .line 138
    invoke-virtual {p0, v0, v3, v3}, LJ4/a3;->I(Lz3/w;ZZ)V

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :cond_9
    new-instance v0, LJ4/T2;

    .line 143
    .line 144
    invoke-direct {v0, p0, p2}, LJ4/T2;-><init>(LJ4/a3;LJ4/f;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v2}, LK4/A;->a()LK4/B$b;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    invoke-virtual {p0, v4, v0, p2, p1}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :catch_0
    move-exception p0

    .line 156
    new-instance p1, Ljava/lang/StringBuilder;

    .line 157
    .line 158
    const-string p2, "Failed to convert predefined custom command: "

    .line 159
    .line 160
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    iget-object p2, v0, LJ4/r4;->b:Ljava/lang/String;

    .line 164
    .line 165
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 173
    .line 174
    .line 175
    :goto_2
    return-void

    .line 176
    :cond_a
    new-instance p1, LJ4/N2;

    .line 177
    .line 178
    invoke-direct {p1, p0, v0, p2}, LJ4/N2;-><init>(LJ4/a3;LJ4/r4;Landroid/os/Bundle;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v2}, LK4/A;->a()LK4/B$b;

    .line 182
    .line 183
    .line 184
    move-result-object p2

    .line 185
    invoke-virtual {p0, v0, v3, p1, p2}, LJ4/a3;->G(LJ4/r4;ILJ4/a3$g;LK4/B$b;)V

    .line 186
    .line 187
    .line 188
    return-void
.end method

.method public final e()V
    .locals 4

    .line 1
    new-instance v0, LI3/G;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, p0, v1}, LI3/G;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LJ4/a3;->l:LK4/A;

    .line 8
    .line 9
    invoke-virtual {v1}, LK4/A;->a()LK4/B$b;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x1

    .line 14
    const/16 v3, 0xc

    .line 15
    .line 16
    invoke-virtual {p0, v3, v0, v1, v2}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final f(Landroid/content/Intent;)Z
    .locals 7

    .line 1
    new-instance v0, LJ4/q2$e;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/a3;->l:LK4/A;

    .line 4
    .line 5
    invoke-virtual {v1}, LK4/A;->a()LK4/B$b;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v6, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-direct/range {v0 .. v6}, LJ4/q2$e;-><init>(LK4/B$b;IIZLJ4/q2$d;Landroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, LJ4/a3;->f:LJ4/G2;

    .line 19
    .line 20
    invoke-virtual {p0, v0, p1}, LJ4/G2;->v(LJ4/q2$e;Landroid/content/Intent;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0
.end method

.method public final g()V
    .locals 3

    .line 1
    new-instance v0, LJ4/Z;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p0, v1}, LJ4/Z;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LJ4/a3;->l:LK4/A;

    .line 8
    .line 9
    invoke-virtual {v1}, LK4/A;->a()LK4/B$b;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-virtual {p0, v2, v0, v1, v2}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final h()V
    .locals 4

    .line 1
    new-instance v0, LJ4/P2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LJ4/P2;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LJ4/a3;->l:LK4/A;

    .line 7
    .line 8
    invoke-virtual {v1}, LK4/A;->a()LK4/B$b;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x1

    .line 14
    invoke-virtual {p0, v3, v0, v1, v2}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final i(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0, v0, p2}, LJ4/a3;->D(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Landroid/os/Bundle;)Lz3/w;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    const/4 p2, 0x1

    .line 7
    invoke-virtual {p0, p1, p2, p2}, LJ4/a3;->I(Lz3/w;ZZ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final j(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, v0, p1, p2}, LJ4/a3;->D(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Landroid/os/Bundle;)Lz3/w;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    const/4 p2, 0x1

    .line 7
    invoke-virtual {p0, p1, p2, p2}, LJ4/a3;->I(Lz3/w;ZZ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final k(Landroid/net/Uri;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1, v0, p2}, LJ4/a3;->D(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Landroid/os/Bundle;)Lz3/w;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    const/4 p2, 0x1

    .line 7
    invoke-virtual {p0, p1, p2, p2}, LJ4/a3;->I(Lz3/w;ZZ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final l()V
    .locals 4

    .line 1
    new-instance v0, LJ4/R2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LJ4/R2;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LJ4/a3;->l:LK4/A;

    .line 7
    .line 8
    invoke-virtual {v1}, LK4/A;->a()LK4/B$b;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x1

    .line 13
    const/4 v3, 0x2

    .line 14
    invoke-virtual {p0, v3, v0, v1, v2}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final m(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0, v0, p2}, LJ4/a3;->D(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Landroid/os/Bundle;)Lz3/w;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    const/4 p2, 0x1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, p1, p2, v0}, LJ4/a3;->I(Lz3/w;ZZ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final n(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, v0, p1, p2}, LJ4/a3;->D(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Landroid/os/Bundle;)Lz3/w;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    const/4 p2, 0x1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, p1, p2, v0}, LJ4/a3;->I(Lz3/w;ZZ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final o(Landroid/net/Uri;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1, v0, p2}, LJ4/a3;->D(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Landroid/os/Bundle;)Lz3/w;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    const/4 p2, 0x1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, p1, p2, v0}, LJ4/a3;->I(Lz3/w;ZZ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final p(LK4/y;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LJ4/W2;

    .line 5
    .line 6
    invoke-direct {v0, p0, p1}, LJ4/W2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, LJ4/a3;->l:LK4/A;

    .line 10
    .line 11
    invoke-virtual {p1}, LK4/A;->a()LK4/B$b;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 v1, 0x1

    .line 16
    const/16 v2, 0x14

    .line 17
    .line 18
    invoke-virtual {p0, v2, v0, p1, v1}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final q()V
    .locals 4

    .line 1
    new-instance v0, LI3/x;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, p0, v1}, LI3/x;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LJ4/a3;->l:LK4/A;

    .line 8
    .line 9
    invoke-virtual {v1}, LK4/A;->a()LK4/B$b;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x1

    .line 14
    const/16 v3, 0xb

    .line 15
    .line 16
    invoke-virtual {p0, v3, v0, v1, v2}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final r(J)V
    .locals 2

    .line 1
    new-instance v0, LJ4/X2;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LJ4/X2;-><init>(Ljava/lang/Object;J)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LJ4/a3;->l:LK4/A;

    .line 7
    .line 8
    invoke-virtual {p1}, LK4/A;->a()LK4/B$b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 p2, 0x1

    .line 13
    const/4 v1, 0x5

    .line 14
    invoke-virtual {p0, v1, v0, p1, p2}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final s(F)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 3
    .line 4
    if-gtz v0, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    new-instance v0, LJ4/K2;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, LJ4/K2;-><init>(LJ4/a3;F)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LJ4/a3;->l:LK4/A;

    .line 13
    .line 14
    invoke-virtual {p1}, LK4/A;->a()LK4/B$b;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 v1, 0x1

    .line 19
    const/16 v2, 0xd

    .line 20
    .line 21
    invoke-virtual {p0, v2, v0, p1, v1}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final t(LK4/D;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ4/a3;->u(LK4/D;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final u(LK4/D;)V
    .locals 3

    .line 1
    invoke-static {p1}, LJ4/t;->q(LK4/D;)Lz3/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance p0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v0, "Ignoring invalid RatingCompat "

    .line 10
    .line 11
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    new-instance p1, LJ4/Q0;

    .line 26
    .line 27
    invoke-direct {p1, p0, v0}, LJ4/Q0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, LJ4/a3;->l:LK4/A;

    .line 31
    .line 32
    invoke-virtual {v0}, LK4/A;->a()LK4/B$b;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const/4 v1, 0x0

    .line 37
    const v2, 0x9c4a

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v1, v2, p1, v0}, LJ4/a3;->G(LJ4/r4;ILJ4/a3$g;LK4/B$b;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final v(I)V
    .locals 3

    .line 1
    new-instance v0, LJ4/f0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LJ4/f0;-><init>(Ljava/lang/Object;I)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LJ4/a3;->l:LK4/A;

    .line 7
    .line 8
    invoke-virtual {p1}, LK4/A;->a()LK4/B$b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v1, 0x1

    .line 13
    const/16 v2, 0xf

    .line 14
    .line 15
    invoke-virtual {p0, v2, v0, p1, v1}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final w(I)V
    .locals 3

    .line 1
    new-instance v0, LI3/I;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LI3/I;-><init>(Ljava/lang/Object;I)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LJ4/a3;->l:LK4/A;

    .line 7
    .line 8
    invoke-virtual {p1}, LK4/A;->a()LK4/B$b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v1, 0x1

    .line 13
    const/16 v2, 0xe

    .line 14
    .line 15
    invoke-virtual {p0, v2, v0, p1, v1}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final x()V
    .locals 5

    .line 1
    iget-object v0, p0, LJ4/a3;->f:LJ4/G2;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/G2;->t:LJ4/n4;

    .line 4
    .line 5
    const/16 v1, 0x9

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LJ4/n4;->h(I)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x1

    .line 12
    iget-object v3, p0, LJ4/a3;->l:LK4/A;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    new-instance v0, LA6/e;

    .line 17
    .line 18
    const/4 v4, 0x1

    .line 19
    invoke-direct {v0, p0, v4}, LA6/e;-><init>(Ljava/lang/Object;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v3}, LK4/A;->a()LK4/B$b;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {p0, v1, v0, v3, v2}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    new-instance v0, LI3/F;

    .line 31
    .line 32
    const/4 v1, 0x2

    .line 33
    invoke-direct {v0, p0, v1}, LI3/F;-><init>(Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, LK4/A;->a()LK4/B$b;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const/16 v3, 0x8

    .line 41
    .line 42
    invoke-virtual {p0, v3, v0, v1, v2}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final y()V
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/a3;->f:LJ4/G2;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/G2;->t:LJ4/n4;

    .line 4
    .line 5
    const/4 v1, 0x7

    .line 6
    invoke-virtual {v0, v1}, LJ4/n4;->h(I)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v2, 0x1

    .line 11
    iget-object v3, p0, LJ4/a3;->l:LK4/A;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    new-instance v0, LG8/v;

    .line 16
    .line 17
    invoke-direct {v0, p0}, LG8/v;-><init>(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3}, LK4/A;->a()LK4/B$b;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {p0, v1, v0, v3, v2}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    new-instance v0, LG8/w;

    .line 29
    .line 30
    const/4 v1, 0x2

    .line 31
    invoke-direct {v0, p0, v1}, LG8/w;-><init>(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3}, LK4/A;->a()LK4/B$b;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const/4 v3, 0x6

    .line 39
    invoke-virtual {p0, v3, v0, v1, v2}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final z(J)V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v0, p1, v0

    .line 4
    .line 5
    if-gez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, LJ4/M2;

    .line 9
    .line 10
    invoke-direct {v0, p0, p1, p2}, LJ4/M2;-><init>(LJ4/a3;J)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, LJ4/a3;->l:LK4/A;

    .line 14
    .line 15
    invoke-virtual {p1}, LK4/A;->a()LK4/B$b;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 p2, 0x1

    .line 20
    const/16 v1, 0xa

    .line 21
    .line 22
    invoke-virtual {p0, v1, v0, p1, p2}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
