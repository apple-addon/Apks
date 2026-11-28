.class public final LNi/C;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ldj/c;

.field public static final b:Ldj/c;

.field public static final c:Ldj/c;

.field public static final d:Ldj/c;

.field public static final e:Ldj/c;

.field public static final f:Ldj/c;

.field public static final g:Ldj/c;

.field public static final h:Ldj/c;

.field public static final i:Ldj/c;

.field public static final j:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ldj/c;",
            ">;"
        }
    .end annotation
.end field

.field public static final k:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ldj/c;",
            ">;"
        }
    .end annotation
.end field

.field public static final l:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ldj/c;",
            ">;"
        }
    .end annotation
.end field

.field public static final m:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ldj/c;",
            ">;"
        }
    .end annotation
.end field

.field public static final n:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ldj/c;",
            ">;"
        }
    .end annotation
.end field

.field public static final o:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ldj/c;",
            ">;"
        }
    .end annotation
.end field

.field public static final p:Ljava/lang/Object;

.field public static final q:Ldj/c;


# direct methods
.method static constructor <clinit>()V
    .locals 31

    .line 1
    new-instance v2, Ldj/c;

    .line 2
    .line 3
    const-string v0, "org.jspecify.nullness.Nullable"

    .line 4
    .line 5
    invoke-direct {v2, v0}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Ldj/c;

    .line 9
    .line 10
    const-string v1, "org.jspecify.nullness.NullMarked"

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, LNi/C;->a:Ldj/c;

    .line 16
    .line 17
    new-instance v1, Ldj/c;

    .line 18
    .line 19
    const-string v3, "org.jspecify.nullness.NullnessUnspecified"

    .line 20
    .line 21
    invoke-direct {v1, v3}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance v5, Ldj/c;

    .line 25
    .line 26
    const-string v3, "org.jspecify.annotations.NonNull"

    .line 27
    .line 28
    invoke-direct {v5, v3}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance v3, Ldj/c;

    .line 32
    .line 33
    const-string v4, "org.jspecify.annotations.Nullable"

    .line 34
    .line 35
    invoke-direct {v3, v4}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Ldj/c;

    .line 39
    .line 40
    const-string v6, "org.jspecify.annotations.NullMarked"

    .line 41
    .line 42
    invoke-direct {v4, v6}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sput-object v4, LNi/C;->b:Ldj/c;

    .line 46
    .line 47
    new-instance v6, Ldj/c;

    .line 48
    .line 49
    const-string v7, "org.jspecify.annotations.NullnessUnspecified"

    .line 50
    .line 51
    invoke-direct {v6, v7}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    new-instance v7, Ldj/c;

    .line 55
    .line 56
    const-string v8, "org.jspecify.annotations.NullUnmarked"

    .line 57
    .line 58
    invoke-direct {v7, v8}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sput-object v7, LNi/C;->c:Ldj/c;

    .line 62
    .line 63
    new-instance v8, Ldj/c;

    .line 64
    .line 65
    const-string v9, "javax.annotation.meta.TypeQualifier"

    .line 66
    .line 67
    invoke-direct {v8, v9}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    sput-object v8, LNi/C;->d:Ldj/c;

    .line 71
    .line 72
    new-instance v8, Ldj/c;

    .line 73
    .line 74
    const-string v9, "javax.annotation.meta.TypeQualifierNickname"

    .line 75
    .line 76
    invoke-direct {v8, v9}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    sput-object v8, LNi/C;->e:Ldj/c;

    .line 80
    .line 81
    new-instance v8, Ldj/c;

    .line 82
    .line 83
    const-string v9, "javax.annotation.meta.TypeQualifierDefault"

    .line 84
    .line 85
    invoke-direct {v8, v9}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    sput-object v8, LNi/C;->f:Ldj/c;

    .line 89
    .line 90
    new-instance v8, Ldj/c;

    .line 91
    .line 92
    const-string v9, "javax.annotation.Nonnull"

    .line 93
    .line 94
    invoke-direct {v8, v9}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    sput-object v8, LNi/C;->g:Ldj/c;

    .line 98
    .line 99
    new-instance v9, Ldj/c;

    .line 100
    .line 101
    const-string v10, "javax.annotation.Nullable"

    .line 102
    .line 103
    invoke-direct {v9, v10}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    new-instance v10, Ldj/c;

    .line 107
    .line 108
    const-string v11, "javax.annotation.CheckForNull"

    .line 109
    .line 110
    invoke-direct {v10, v11}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    new-instance v11, Ldj/c;

    .line 114
    .line 115
    const-string v12, "javax.annotation.ParametersAreNonnullByDefault"

    .line 116
    .line 117
    invoke-direct {v11, v12}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    sput-object v11, LNi/C;->h:Ldj/c;

    .line 121
    .line 122
    new-instance v11, Ldj/c;

    .line 123
    .line 124
    const-string v12, "javax.annotation.ParametersAreNullableByDefault"

    .line 125
    .line 126
    invoke-direct {v11, v12}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    sput-object v11, LNi/C;->i:Ldj/c;

    .line 130
    .line 131
    filled-new-array {v8, v10}, [Ldj/c;

    .line 132
    .line 133
    .line 134
    move-result-object v11

    .line 135
    invoke-static {v11}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 136
    .line 137
    .line 138
    move-result-object v11

    .line 139
    sput-object v11, LNi/C;->j:Ljava/util/Set;

    .line 140
    .line 141
    move-object v11, v4

    .line 142
    sget-object v4, LNi/B;->h:Ldj/c;

    .line 143
    .line 144
    move-object v12, v6

    .line 145
    new-instance v6, Ldj/c;

    .line 146
    .line 147
    const-string v13, "android.annotation.NonNull"

    .line 148
    .line 149
    invoke-direct {v6, v13}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    move-object v13, v7

    .line 153
    new-instance v7, Ldj/c;

    .line 154
    .line 155
    const-string v14, "androidx.annotation.NonNull"

    .line 156
    .line 157
    invoke-direct {v7, v14}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    move-object v14, v8

    .line 161
    new-instance v8, Ldj/c;

    .line 162
    .line 163
    const-string v15, "androidx.annotation.RecentlyNonNull"

    .line 164
    .line 165
    invoke-direct {v8, v15}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    move-object v15, v9

    .line 169
    new-instance v9, Ldj/c;

    .line 170
    .line 171
    move-object/from16 v18, v1

    .line 172
    .line 173
    const-string v1, "android.support.annotation.NonNull"

    .line 174
    .line 175
    invoke-direct {v9, v1}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    move-object v1, v10

    .line 179
    new-instance v10, Ldj/c;

    .line 180
    .line 181
    move-object/from16 v16, v1

    .line 182
    .line 183
    const-string v1, "com.android.annotations.NonNull"

    .line 184
    .line 185
    invoke-direct {v10, v1}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    move-object v1, v11

    .line 189
    new-instance v11, Ldj/c;

    .line 190
    .line 191
    move-object/from16 v17, v1

    .line 192
    .line 193
    const-string v1, "org.checkerframework.checker.nullness.compatqual.NonNullDecl"

    .line 194
    .line 195
    invoke-direct {v11, v1}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    move-object v1, v12

    .line 199
    new-instance v12, Ldj/c;

    .line 200
    .line 201
    move-object/from16 v19, v1

    .line 202
    .line 203
    const-string v1, "org.checkerframework.checker.nullness.qual.NonNull"

    .line 204
    .line 205
    invoke-direct {v12, v1}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    move-object v1, v13

    .line 209
    new-instance v13, Ldj/c;

    .line 210
    .line 211
    move-object/from16 v20, v1

    .line 212
    .line 213
    const-string v1, "edu.umd.cs.findbugs.annotations.NonNull"

    .line 214
    .line 215
    invoke-direct {v13, v1}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    move-object v1, v14

    .line 219
    new-instance v14, Ldj/c;

    .line 220
    .line 221
    move-object/from16 v21, v1

    .line 222
    .line 223
    const-string v1, "io.reactivex.annotations.NonNull"

    .line 224
    .line 225
    invoke-direct {v14, v1}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    move-object v1, v15

    .line 229
    new-instance v15, Ldj/c;

    .line 230
    .line 231
    move-object/from16 v22, v1

    .line 232
    .line 233
    const-string v1, "io.reactivex.rxjava3.annotations.NonNull"

    .line 234
    .line 235
    invoke-direct {v15, v1}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    new-instance v1, Ldj/c;

    .line 239
    .line 240
    move-object/from16 v23, v2

    .line 241
    .line 242
    const-string v2, "org.eclipse.jdt.annotation.NonNull"

    .line 243
    .line 244
    invoke-direct {v1, v2}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    new-instance v2, Ldj/c;

    .line 248
    .line 249
    move-object/from16 v24, v1

    .line 250
    .line 251
    const-string v1, "lombok.NonNull"

    .line 252
    .line 253
    invoke-direct {v2, v1}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    move-object/from16 v1, v17

    .line 257
    .line 258
    move-object/from16 v17, v2

    .line 259
    .line 260
    move-object/from16 v2, v16

    .line 261
    .line 262
    move-object/from16 v16, v24

    .line 263
    .line 264
    filled-new-array/range {v4 .. v17}, [Ldj/c;

    .line 265
    .line 266
    .line 267
    move-result-object v4

    .line 268
    invoke-static {v4}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 269
    .line 270
    .line 271
    move-result-object v24

    .line 272
    sput-object v24, LNi/C;->k:Ljava/util/Set;

    .line 273
    .line 274
    move-object/from16 v17, v1

    .line 275
    .line 276
    sget-object v1, LNi/B;->i:Ldj/c;

    .line 277
    .line 278
    new-instance v6, Ldj/c;

    .line 279
    .line 280
    const-string v4, "android.annotation.Nullable"

    .line 281
    .line 282
    invoke-direct {v6, v4}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    new-instance v7, Ldj/c;

    .line 286
    .line 287
    const-string v4, "androidx.annotation.Nullable"

    .line 288
    .line 289
    invoke-direct {v7, v4}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    new-instance v8, Ldj/c;

    .line 293
    .line 294
    const-string v4, "androidx.annotation.RecentlyNullable"

    .line 295
    .line 296
    invoke-direct {v8, v4}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    new-instance v9, Ldj/c;

    .line 300
    .line 301
    const-string v4, "android.support.annotation.Nullable"

    .line 302
    .line 303
    invoke-direct {v9, v4}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    new-instance v10, Ldj/c;

    .line 307
    .line 308
    const-string v4, "com.android.annotations.Nullable"

    .line 309
    .line 310
    invoke-direct {v10, v4}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    new-instance v11, Ldj/c;

    .line 314
    .line 315
    const-string v4, "org.checkerframework.checker.nullness.compatqual.NullableDecl"

    .line 316
    .line 317
    invoke-direct {v11, v4}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    new-instance v12, Ldj/c;

    .line 321
    .line 322
    const-string v4, "org.checkerframework.checker.nullness.qual.Nullable"

    .line 323
    .line 324
    invoke-direct {v12, v4}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    new-instance v13, Ldj/c;

    .line 328
    .line 329
    const-string v4, "edu.umd.cs.findbugs.annotations.Nullable"

    .line 330
    .line 331
    invoke-direct {v13, v4}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    new-instance v14, Ldj/c;

    .line 335
    .line 336
    const-string v4, "edu.umd.cs.findbugs.annotations.PossiblyNull"

    .line 337
    .line 338
    invoke-direct {v14, v4}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    new-instance v15, Ldj/c;

    .line 342
    .line 343
    const-string v4, "edu.umd.cs.findbugs.annotations.CheckForNull"

    .line 344
    .line 345
    invoke-direct {v15, v4}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    new-instance v4, Ldj/c;

    .line 349
    .line 350
    const-string v5, "io.reactivex.annotations.Nullable"

    .line 351
    .line 352
    invoke-direct {v4, v5}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    new-instance v5, Ldj/c;

    .line 356
    .line 357
    move-object/from16 v16, v1

    .line 358
    .line 359
    const-string v1, "io.reactivex.rxjava3.annotations.Nullable"

    .line 360
    .line 361
    invoke-direct {v5, v1}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    new-instance v1, Ldj/c;

    .line 365
    .line 366
    move-object/from16 v25, v2

    .line 367
    .line 368
    const-string v2, "org.eclipse.jdt.annotation.Nullable"

    .line 369
    .line 370
    invoke-direct {v1, v2}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    move-object/from16 v26, v0

    .line 374
    .line 375
    move-object/from16 v27, v17

    .line 376
    .line 377
    move-object/from16 v0, v18

    .line 378
    .line 379
    move-object/from16 v28, v19

    .line 380
    .line 381
    move-object/from16 v29, v20

    .line 382
    .line 383
    move-object/from16 v30, v21

    .line 384
    .line 385
    move-object/from16 v2, v23

    .line 386
    .line 387
    move-object/from16 v18, v1

    .line 388
    .line 389
    move-object/from16 v17, v5

    .line 390
    .line 391
    move-object/from16 v1, v16

    .line 392
    .line 393
    move-object/from16 v5, v25

    .line 394
    .line 395
    move-object/from16 v16, v4

    .line 396
    .line 397
    move-object/from16 v4, v22

    .line 398
    .line 399
    filled-new-array/range {v1 .. v18}, [Ldj/c;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    invoke-static {v1}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 404
    .line 405
    .line 406
    move-result-object v1

    .line 407
    sput-object v1, LNi/C;->l:Ljava/util/Set;

    .line 408
    .line 409
    move-object/from16 v12, v28

    .line 410
    .line 411
    filled-new-array {v0, v12}, [Ldj/c;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    sput-object v0, LNi/C;->m:Ljava/util/Set;

    .line 420
    .line 421
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 422
    .line 423
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 424
    .line 425
    .line 426
    move-object/from16 v2, v24

    .line 427
    .line 428
    check-cast v2, Ljava/lang/Iterable;

    .line 429
    .line 430
    invoke-static {v0, v2}, Lbi/L;->u(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    check-cast v1, Ljava/lang/Iterable;

    .line 435
    .line 436
    invoke-static {v0, v1}, Lbi/L;->u(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 437
    .line 438
    .line 439
    move-result-object v0

    .line 440
    move-object/from16 v1, v30

    .line 441
    .line 442
    invoke-static {v0, v1}, Lbi/L;->v(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    move-object/from16 v1, v26

    .line 447
    .line 448
    invoke-static {v0, v1}, Lbi/L;->v(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    move-object/from16 v1, v27

    .line 453
    .line 454
    invoke-static {v0, v1}, Lbi/L;->v(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 455
    .line 456
    .line 457
    move-result-object v0

    .line 458
    move-object/from16 v1, v29

    .line 459
    .line 460
    invoke-static {v0, v1}, Lbi/L;->v(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 461
    .line 462
    .line 463
    sget-object v0, LNi/B;->k:Ldj/c;

    .line 464
    .line 465
    sget-object v1, LNi/B;->l:Ldj/c;

    .line 466
    .line 467
    filled-new-array {v0, v1}, [Ldj/c;

    .line 468
    .line 469
    .line 470
    move-result-object v0

    .line 471
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 472
    .line 473
    .line 474
    move-result-object v0

    .line 475
    sput-object v0, LNi/C;->n:Ljava/util/Set;

    .line 476
    .line 477
    sget-object v0, LNi/B;->j:Ldj/c;

    .line 478
    .line 479
    sget-object v1, LNi/B;->m:Ldj/c;

    .line 480
    .line 481
    filled-new-array {v0, v1}, [Ldj/c;

    .line 482
    .line 483
    .line 484
    move-result-object v0

    .line 485
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 486
    .line 487
    .line 488
    move-result-object v0

    .line 489
    sput-object v0, LNi/C;->o:Ljava/util/Set;

    .line 490
    .line 491
    sget-object v0, LNi/B;->c:Ldj/c;

    .line 492
    .line 493
    sget-object v1, LBi/s$a;->t:Ldj/c;

    .line 494
    .line 495
    new-instance v2, Lkotlin/Pair;

    .line 496
    .line 497
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 498
    .line 499
    .line 500
    sget-object v0, LNi/B;->d:Ldj/c;

    .line 501
    .line 502
    sget-object v1, LBi/s$a;->w:Ldj/c;

    .line 503
    .line 504
    new-instance v3, Lkotlin/Pair;

    .line 505
    .line 506
    invoke-direct {v3, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 507
    .line 508
    .line 509
    sget-object v0, LNi/B;->e:Ldj/c;

    .line 510
    .line 511
    sget-object v1, LBi/s$a;->m:Ldj/c;

    .line 512
    .line 513
    new-instance v4, Lkotlin/Pair;

    .line 514
    .line 515
    invoke-direct {v4, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 516
    .line 517
    .line 518
    sget-object v0, LNi/B;->f:Ldj/c;

    .line 519
    .line 520
    sget-object v1, LBi/s$a;->x:Ldj/c;

    .line 521
    .line 522
    new-instance v5, Lkotlin/Pair;

    .line 523
    .line 524
    invoke-direct {v5, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 525
    .line 526
    .line 527
    filled-new-array {v2, v3, v4, v5}, [Lkotlin/Pair;

    .line 528
    .line 529
    .line 530
    move-result-object v0

    .line 531
    invoke-static {v0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    sput-object v0, LNi/C;->p:Ljava/lang/Object;

    .line 536
    .line 537
    new-instance v0, Ldj/c;

    .line 538
    .line 539
    const-string v1, "kotlin.annotations.jvm.UnderMigration"

    .line 540
    .line 541
    invoke-direct {v0, v1}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 542
    .line 543
    .line 544
    sput-object v0, LNi/C;->q:Ldj/c;

    .line 545
    .line 546
    return-void
.end method
