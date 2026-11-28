.class public final Lcom/apple/android/music/navigation/deeplink/x;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lcom/apple/android/music/navigation/deeplink/s;

.field public static final b:Lcom/apple/android/music/navigation/deeplink/t;

.field public static final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/navigation/deeplink/j;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 128

    .line 1
    new-instance v11, Lcom/apple/android/music/navigation/deeplink/k;

    .line 2
    .line 3
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v23, Lcom/apple/android/music/navigation/deeplink/r;

    .line 7
    .line 8
    invoke-direct/range {v23 .. v23}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v26, Lcom/apple/android/music/navigation/deeplink/s;

    .line 12
    .line 13
    invoke-direct/range {v26 .. v26}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    sput-object v26, Lcom/apple/android/music/navigation/deeplink/x;->a:Lcom/apple/android/music/navigation/deeplink/s;

    .line 17
    .line 18
    new-instance v38, Lcom/apple/android/music/navigation/deeplink/t;

    .line 19
    .line 20
    invoke-direct/range {v38 .. v38}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    sput-object v38, Lcom/apple/android/music/navigation/deeplink/x;->b:Lcom/apple/android/music/navigation/deeplink/t;

    .line 24
    .line 25
    new-instance v50, Lcom/apple/android/music/navigation/deeplink/u;

    .line 26
    .line 27
    invoke-direct/range {v50 .. v50}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    new-instance v0, LD7/l;

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-direct {v0, v1}, LD7/l;-><init>(I)V

    .line 34
    .line 35
    .line 36
    new-instance v51, Lcom/apple/android/music/navigation/deeplink/j;

    .line 37
    .line 38
    const-string v3, "/for-you"

    .line 39
    .line 40
    const-string v4, "/forYou"

    .line 41
    .line 42
    const-string v1, ""

    .line 43
    .line 44
    const-string v2, "/foryou"

    .line 45
    .line 46
    const-string v5, "/listen-now"

    .line 47
    .line 48
    const-string v6, "/home"

    .line 49
    .line 50
    filled-new-array/range {v1 .. v6}, [Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v52

    .line 54
    sget-object v57, Lcom/apple/android/music/common/z;->HOME:Lcom/apple/android/music/common/z;

    .line 55
    .line 56
    const/16 v62, 0x0

    .line 57
    .line 58
    const/16 v63, 0x0

    .line 59
    .line 60
    const/16 v64, 0xfe2

    .line 61
    .line 62
    const/16 v53, 0x0

    .line 63
    .line 64
    const v54, 0x7f0a0088

    .line 65
    .line 66
    .line 67
    const/16 v56, 0x0

    .line 68
    .line 69
    move-object/from16 v16, v57

    .line 70
    .line 71
    const/16 v57, 0x0

    .line 72
    .line 73
    const/16 v58, 0x0

    .line 74
    .line 75
    const/16 v59, 0x0

    .line 76
    .line 77
    const/16 v60, 0x0

    .line 78
    .line 79
    const/16 v61, 0x0

    .line 80
    .line 81
    move-object/from16 v55, v16

    .line 82
    .line 83
    invoke-direct/range {v51 .. v64}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 84
    .line 85
    .line 86
    move-object/from16 v67, v51

    .line 87
    .line 88
    new-instance v51, Lcom/apple/android/music/navigation/deeplink/j;

    .line 89
    .line 90
    const-string v1, "/search"

    .line 91
    .line 92
    filled-new-array {v1}, [Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v52

    .line 96
    sget-object v55, Lcom/apple/android/music/common/z;->SEARCH:Lcom/apple/android/music/common/z;

    .line 97
    .line 98
    invoke-direct/range {v51 .. v64}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 99
    .line 100
    .line 101
    move-object/from16 v68, v51

    .line 102
    .line 103
    new-instance v51, Lcom/apple/android/music/navigation/deeplink/j;

    .line 104
    .line 105
    const-string v1, "/browse/new-music"

    .line 106
    .line 107
    const-string v2, "/browse-newMusic"

    .line 108
    .line 109
    const-string v3, "/browse"

    .line 110
    .line 111
    const-string v4, "/new"

    .line 112
    .line 113
    const-string v5, "/newmusic"

    .line 114
    .line 115
    filled-new-array {v3, v1, v2, v4, v5}, [Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v52

    .line 119
    sget-object v57, Lcom/apple/android/music/common/z;->NEW:Lcom/apple/android/music/common/z;

    .line 120
    .line 121
    move-object/from16 v3, v57

    .line 122
    .line 123
    const/16 v57, 0x0

    .line 124
    .line 125
    move-object/from16 v55, v3

    .line 126
    .line 127
    invoke-direct/range {v51 .. v64}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 128
    .line 129
    .line 130
    move-object/from16 v69, v51

    .line 131
    .line 132
    move-object/from16 v57, v55

    .line 133
    .line 134
    new-instance v53, Lcom/apple/android/music/navigation/deeplink/j;

    .line 135
    .line 136
    const-string v1, "/browse-genres"

    .line 137
    .line 138
    const-string v2, "/browse/genres"

    .line 139
    .line 140
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v54

    .line 144
    const/16 v64, 0x0

    .line 145
    .line 146
    const/16 v65, 0x0

    .line 147
    .line 148
    const/16 v66, 0xfe2

    .line 149
    .line 150
    const/16 v55, 0x0

    .line 151
    .line 152
    const v56, 0x7f0a0088

    .line 153
    .line 154
    .line 155
    invoke-direct/range {v53 .. v66}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 156
    .line 157
    .line 158
    move-object/from16 v70, v53

    .line 159
    .line 160
    new-instance v53, Lcom/apple/android/music/navigation/deeplink/j;

    .line 161
    .line 162
    const-string v1, "/playlists"

    .line 163
    .line 164
    const-string v2, "/browse/curated-playlists"

    .line 165
    .line 166
    const-string v3, "/browse-curatedPlaylists"

    .line 167
    .line 168
    const-string v4, "/playlists/friends-mix"

    .line 169
    .line 170
    filled-new-array {v1, v2, v3, v4}, [Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v54

    .line 174
    invoke-direct/range {v53 .. v66}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 175
    .line 176
    .line 177
    move-object/from16 v71, v53

    .line 178
    .line 179
    new-instance v72, Lcom/apple/android/music/navigation/deeplink/j;

    .line 180
    .line 181
    const-string v4, "/browse/top-charts/{type}"

    .line 182
    .line 183
    const-string v5, "/WebObjects/MZStore.woa/wa/viewTop"

    .line 184
    .line 185
    const-string v1, "/charts"

    .line 186
    .line 187
    const-string v2, "/browse/top-charts"

    .line 188
    .line 189
    const-string v3, "/browse-topCharts"

    .line 190
    .line 191
    const-string v6, "/WebObjects/MZStore.woa/wa/viewTopTensList"

    .line 192
    .line 193
    const-string v7, "/WebObjects/MZStore.woa/wa/viewTopFifty"

    .line 194
    .line 195
    filled-new-array/range {v1 .. v7}, [Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v73

    .line 199
    const/16 v83, 0x0

    .line 200
    .line 201
    const/16 v84, 0x0

    .line 202
    .line 203
    const/16 v85, 0xfea

    .line 204
    .line 205
    const/16 v74, 0x0

    .line 206
    .line 207
    const v75, 0x7f0a009b

    .line 208
    .line 209
    .line 210
    const/16 v76, 0x0

    .line 211
    .line 212
    const/16 v77, 0x0

    .line 213
    .line 214
    const/16 v78, 0x0

    .line 215
    .line 216
    const/16 v79, 0x0

    .line 217
    .line 218
    const/16 v80, 0x0

    .line 219
    .line 220
    const/16 v81, 0x0

    .line 221
    .line 222
    const/16 v82, 0x0

    .line 223
    .line 224
    invoke-direct/range {v72 .. v85}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 225
    .line 226
    .line 227
    new-instance v53, Lcom/apple/android/music/navigation/deeplink/j;

    .line 228
    .line 229
    const-string v1, "/browse-videos"

    .line 230
    .line 231
    const-string v2, "/video"

    .line 232
    .line 233
    const-string v3, "/browse/videos"

    .line 234
    .line 235
    filled-new-array {v2, v3, v1}, [Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v54

    .line 239
    invoke-direct/range {v53 .. v66}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 240
    .line 241
    .line 242
    move-object/from16 v74, v53

    .line 243
    .line 244
    move-object/from16 v73, v57

    .line 245
    .line 246
    new-instance v51, Lcom/apple/android/music/navigation/deeplink/j;

    .line 247
    .line 248
    const-string v1, "/library"

    .line 249
    .line 250
    const-string v2, "/mymusic"

    .line 251
    .line 252
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v52

    .line 256
    sget-object v55, Lcom/apple/android/music/common/z;->LIBRARY:Lcom/apple/android/music/common/z;

    .line 257
    .line 258
    const/16 v64, 0xfe2

    .line 259
    .line 260
    const/16 v53, 0x0

    .line 261
    .line 262
    const v54, 0x7f0a0088

    .line 263
    .line 264
    .line 265
    const/16 v56, 0x0

    .line 266
    .line 267
    const/16 v57, 0x0

    .line 268
    .line 269
    invoke-direct/range {v51 .. v64}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 270
    .line 271
    .line 272
    move-object/from16 v75, v51

    .line 273
    .line 274
    new-instance v51, Lcom/apple/android/music/navigation/deeplink/j;

    .line 275
    .line 276
    const-string v1, "/radio"

    .line 277
    .line 278
    const-string v2, "/applemusicradio"

    .line 279
    .line 280
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v52

    .line 284
    sget-object v55, Lcom/apple/android/music/common/z;->RADIO:Lcom/apple/android/music/common/z;

    .line 285
    .line 286
    invoke-direct/range {v51 .. v64}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 287
    .line 288
    .line 289
    move-object/from16 v76, v51

    .line 290
    .line 291
    move-object/from16 v1, v55

    .line 292
    .line 293
    new-instance v51, Lcom/apple/android/music/navigation/deeplink/j;

    .line 294
    .line 295
    const-string v2, "/beats1"

    .line 296
    .line 297
    const-string v3, "/radio-beats1"

    .line 298
    .line 299
    const-string v4, "/radio/beats1"

    .line 300
    .line 301
    filled-new-array {v3, v4, v2}, [Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v52

    .line 305
    const/16 v64, 0x7ea

    .line 306
    .line 307
    const v54, 0x7f0a02cc

    .line 308
    .line 309
    .line 310
    const/16 v55, 0x0

    .line 311
    .line 312
    move-object/from16 v63, v0

    .line 313
    .line 314
    invoke-direct/range {v51 .. v64}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 315
    .line 316
    .line 317
    move-object/from16 v77, v51

    .line 318
    .line 319
    new-instance v53, Lcom/apple/android/music/navigation/deeplink/j;

    .line 320
    .line 321
    const-string v0, "/radio-allStations"

    .line 322
    .line 323
    const-string v2, "/radio/all-stations"

    .line 324
    .line 325
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v54

    .line 329
    const/16 v64, 0x0

    .line 330
    .line 331
    const v56, 0x7f0a0088

    .line 332
    .line 333
    .line 334
    const/16 v63, 0x0

    .line 335
    .line 336
    move-object/from16 v57, v1

    .line 337
    .line 338
    invoke-direct/range {v53 .. v66}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 339
    .line 340
    .line 341
    move-object/from16 v78, v53

    .line 342
    .line 343
    new-instance v51, Lcom/apple/android/music/navigation/deeplink/j;

    .line 344
    .line 345
    const-string v0, "/replay"

    .line 346
    .line 347
    filled-new-array {v0}, [Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v52

    .line 351
    const-string v0, "replay.music.apple.com"

    .line 352
    .line 353
    const-string v1, "beta-replay.music.apple.com"

    .line 354
    .line 355
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 360
    .line 361
    .line 362
    move-result-object v59

    .line 363
    const/16 v62, 0x0

    .line 364
    .line 365
    const/16 v63, 0x0

    .line 366
    .line 367
    const/16 v53, 0x0

    .line 368
    .line 369
    const v54, 0x7f0a0940

    .line 370
    .line 371
    .line 372
    const/16 v55, 0x0

    .line 373
    .line 374
    const/16 v56, 0x0

    .line 375
    .line 376
    const/16 v57, 0x0

    .line 377
    .line 378
    const/16 v58, 0x0

    .line 379
    .line 380
    const/16 v60, 0x0

    .line 381
    .line 382
    const/16 v61, 0x0

    .line 383
    .line 384
    const/16 v64, 0xf7a

    .line 385
    .line 386
    invoke-direct/range {v51 .. v64}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 387
    .line 388
    .line 389
    move-object/from16 v79, v51

    .line 390
    .line 391
    new-instance v51, Lcom/apple/android/music/navigation/deeplink/j;

    .line 392
    .line 393
    const-string v0, "/replay/{id}"

    .line 394
    .line 395
    filled-new-array {v0}, [Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v52

    .line 399
    new-instance v62, Lcom/apple/android/music/navigation/deeplink/v;

    .line 400
    .line 401
    invoke-direct/range {v62 .. v62}, Ljava/lang/Object;-><init>()V

    .line 402
    .line 403
    .line 404
    const/16 v61, 0x0

    .line 405
    .line 406
    const/16 v63, 0x0

    .line 407
    .line 408
    const/16 v53, 0x0

    .line 409
    .line 410
    const v54, 0x7f0a0940

    .line 411
    .line 412
    .line 413
    const/16 v55, 0x0

    .line 414
    .line 415
    const/16 v56, 0x0

    .line 416
    .line 417
    const/16 v57, 0x0

    .line 418
    .line 419
    const/16 v58, 0x0

    .line 420
    .line 421
    const/16 v59, 0x0

    .line 422
    .line 423
    const/16 v60, 0x0

    .line 424
    .line 425
    const/16 v64, 0xbfa

    .line 426
    .line 427
    invoke-direct/range {v51 .. v64}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 428
    .line 429
    .line 430
    move-object/from16 v80, v51

    .line 431
    .line 432
    new-instance v64, Lcom/apple/android/music/navigation/deeplink/j;

    .line 433
    .line 434
    const-string v0, "/library/album/{id}"

    .line 435
    .line 436
    const-string v1, "/library/albums/{id}"

    .line 437
    .line 438
    const-string v2, "/v1/me/library/album/{id}"

    .line 439
    .line 440
    const-string v3, "/v1/me/library/albums/{id}"

    .line 441
    .line 442
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v40

    .line 446
    const/16 v49, 0x0

    .line 447
    .line 448
    const/16 v51, 0x0

    .line 449
    .line 450
    const/16 v41, 0x0

    .line 451
    .line 452
    const v42, 0x7f0a0058

    .line 453
    .line 454
    .line 455
    const/16 v43, 0x0

    .line 456
    .line 457
    const/16 v44, 0x0

    .line 458
    .line 459
    const/16 v45, 0x0

    .line 460
    .line 461
    const/16 v46, 0x0

    .line 462
    .line 463
    const/16 v47, 0x0

    .line 464
    .line 465
    const/16 v48, 0x0

    .line 466
    .line 467
    const/16 v52, 0xbfa

    .line 468
    .line 469
    move-object/from16 v39, v64

    .line 470
    .line 471
    invoke-direct/range {v39 .. v52}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 472
    .line 473
    .line 474
    move-object/from16 v81, v39

    .line 475
    .line 476
    new-instance v65, Lcom/apple/android/music/navigation/deeplink/j;

    .line 477
    .line 478
    const-string v0, "/v1/me/library/playlists/{id}"

    .line 479
    .line 480
    const-string v1, "/library/playlist/{id}"

    .line 481
    .line 482
    const-string v2, "/v1/me/library/playlist/{id}"

    .line 483
    .line 484
    filled-new-array {v1, v2, v0}, [Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v40

    .line 488
    const v42, 0x7f0a0085

    .line 489
    .line 490
    .line 491
    move-object/from16 v39, v65

    .line 492
    .line 493
    invoke-direct/range {v39 .. v52}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 494
    .line 495
    .line 496
    move-object/from16 v41, v39

    .line 497
    .line 498
    new-instance v66, Lcom/apple/android/music/navigation/deeplink/j;

    .line 499
    .line 500
    const-string v0, "/library/artist/{id}"

    .line 501
    .line 502
    filled-new-array {v0}, [Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object v43

    .line 506
    new-instance v53, Lcom/apple/android/music/navigation/deeplink/w;

    .line 507
    .line 508
    invoke-direct/range {v53 .. v53}, Ljava/lang/Object;-><init>()V

    .line 509
    .line 510
    .line 511
    const/16 v52, 0x0

    .line 512
    .line 513
    const/16 v54, 0x0

    .line 514
    .line 515
    const/16 v44, 0x0

    .line 516
    .line 517
    const v45, 0x7f0a06c8

    .line 518
    .line 519
    .line 520
    const/16 v46, 0x0

    .line 521
    .line 522
    const/16 v47, 0x0

    .line 523
    .line 524
    const/16 v48, 0x0

    .line 525
    .line 526
    const/16 v49, 0x0

    .line 527
    .line 528
    const/16 v50, 0x0

    .line 529
    .line 530
    const/16 v51, 0x0

    .line 531
    .line 532
    const/16 v55, 0xbfa

    .line 533
    .line 534
    move-object/from16 v42, v66

    .line 535
    .line 536
    invoke-direct/range {v42 .. v55}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 537
    .line 538
    .line 539
    new-instance v43, Lcom/apple/android/music/navigation/deeplink/j;

    .line 540
    .line 541
    const-string v0, "/profile/{username}"

    .line 542
    .line 543
    filled-new-array {v0}, [Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v44

    .line 547
    new-instance v54, Lcom/apple/android/music/navigation/deeplink/l;

    .line 548
    .line 549
    invoke-direct/range {v54 .. v54}, Ljava/lang/Object;-><init>()V

    .line 550
    .line 551
    .line 552
    const/16 v53, 0x0

    .line 553
    .line 554
    const/16 v55, 0x0

    .line 555
    .line 556
    const/16 v56, 0xbfa

    .line 557
    .line 558
    const/16 v45, 0x0

    .line 559
    .line 560
    const v46, 0x7f0a0096

    .line 561
    .line 562
    .line 563
    const/16 v47, 0x0

    .line 564
    .line 565
    const/16 v48, 0x0

    .line 566
    .line 567
    const/16 v49, 0x0

    .line 568
    .line 569
    const/16 v50, 0x0

    .line 570
    .line 571
    const/16 v51, 0x0

    .line 572
    .line 573
    const/16 v52, 0x0

    .line 574
    .line 575
    invoke-direct/range {v43 .. v56}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 576
    .line 577
    .line 578
    new-instance v27, Lcom/apple/android/music/navigation/deeplink/j;

    .line 579
    .line 580
    const-string v0, "/WebObjects/MZStoreElements2.woa/wa/socialProfile"

    .line 581
    .line 582
    filled-new-array {v0}, [Ljava/lang/String;

    .line 583
    .line 584
    .line 585
    move-result-object v28

    .line 586
    const/16 v37, 0x0

    .line 587
    .line 588
    const/16 v39, 0x0

    .line 589
    .line 590
    const/16 v40, 0xbfa

    .line 591
    .line 592
    const/16 v29, 0x0

    .line 593
    .line 594
    const v30, 0x7f0a0096

    .line 595
    .line 596
    .line 597
    const/16 v31, 0x0

    .line 598
    .line 599
    const/16 v32, 0x0

    .line 600
    .line 601
    const/16 v33, 0x0

    .line 602
    .line 603
    const/16 v34, 0x0

    .line 604
    .line 605
    const/16 v35, 0x0

    .line 606
    .line 607
    const/16 v36, 0x0

    .line 608
    .line 609
    invoke-direct/range {v27 .. v40}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 610
    .line 611
    .line 612
    move-object/from16 v51, v68

    .line 613
    .line 614
    move-object/from16 v68, v27

    .line 615
    .line 616
    new-instance v52, Lcom/apple/android/music/navigation/deeplink/j;

    .line 617
    .line 618
    const-string v0, "/WebObjects/MZStoreElements2.woa/wa/followRequests"

    .line 619
    .line 620
    filled-new-array {v0}, [Ljava/lang/String;

    .line 621
    .line 622
    .line 623
    move-result-object v53

    .line 624
    const/16 v63, 0x0

    .line 625
    .line 626
    const/16 v64, 0x0

    .line 627
    .line 628
    const/16 v65, 0xfea

    .line 629
    .line 630
    const/16 v54, 0x0

    .line 631
    .line 632
    const v55, 0x7f0a0a11

    .line 633
    .line 634
    .line 635
    const/16 v56, 0x0

    .line 636
    .line 637
    const/16 v57, 0x0

    .line 638
    .line 639
    const/16 v58, 0x0

    .line 640
    .line 641
    const/16 v59, 0x0

    .line 642
    .line 643
    const/16 v60, 0x0

    .line 644
    .line 645
    const/16 v61, 0x0

    .line 646
    .line 647
    const/16 v62, 0x0

    .line 648
    .line 649
    invoke-direct/range {v52 .. v65}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 650
    .line 651
    .line 652
    new-instance v53, Lcom/apple/android/music/navigation/deeplink/j;

    .line 653
    .line 654
    const-string v0, "/accountSummary"

    .line 655
    .line 656
    filled-new-array {v0}, [Ljava/lang/String;

    .line 657
    .line 658
    .line 659
    move-result-object v54

    .line 660
    const/16 v65, 0x0

    .line 661
    .line 662
    const/16 v66, 0xfea

    .line 663
    .line 664
    const/16 v55, 0x0

    .line 665
    .line 666
    const v56, 0x7f0a0056

    .line 667
    .line 668
    .line 669
    invoke-direct/range {v53 .. v66}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 670
    .line 671
    .line 672
    move-object/from16 v44, v53

    .line 673
    .line 674
    new-instance v53, Lcom/apple/android/music/navigation/deeplink/j;

    .line 675
    .line 676
    const-string v0, "/manageNotifications"

    .line 677
    .line 678
    filled-new-array {v0}, [Ljava/lang/String;

    .line 679
    .line 680
    .line 681
    move-result-object v54

    .line 682
    const v56, 0x7f0a09c2

    .line 683
    .line 684
    .line 685
    invoke-direct/range {v53 .. v66}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 686
    .line 687
    .line 688
    move-object/from16 v45, v53

    .line 689
    .line 690
    new-instance v53, Lcom/apple/android/music/navigation/deeplink/j;

    .line 691
    .line 692
    const-string v0, "/connect"

    .line 693
    .line 694
    filled-new-array {v0}, [Ljava/lang/String;

    .line 695
    .line 696
    .line 697
    move-result-object v54

    .line 698
    const/16 v66, 0xffe

    .line 699
    .line 700
    const/16 v56, 0x0

    .line 701
    .line 702
    invoke-direct/range {v53 .. v66}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 703
    .line 704
    .line 705
    move-object/from16 v46, v53

    .line 706
    .line 707
    new-instance v53, Lcom/apple/android/music/navigation/deeplink/j;

    .line 708
    .line 709
    const-string v0, "/upsell/return"

    .line 710
    .line 711
    filled-new-array {v0}, [Ljava/lang/String;

    .line 712
    .line 713
    .line 714
    move-result-object v54

    .line 715
    invoke-direct/range {v53 .. v66}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 716
    .line 717
    .line 718
    move-object/from16 v47, v53

    .line 719
    .line 720
    const-string v61, "/subscribe/student"

    .line 721
    .line 722
    const-string v62, "/subscribe-student"

    .line 723
    .line 724
    const-string v53, "/subscribe"

    .line 725
    .line 726
    const-string v54, "/individual"

    .line 727
    .line 728
    const-string v55, "/subscribe/individual"

    .line 729
    .line 730
    const-string v56, "/subscribe-individual"

    .line 731
    .line 732
    const-string v57, "/subscribe/family"

    .line 733
    .line 734
    const-string v58, "/subscribe-family"

    .line 735
    .line 736
    const-string v59, "/family"

    .line 737
    .line 738
    const-string v60, "/upsell"

    .line 739
    .line 740
    const-string v63, "/subscribe-student/{reason}"

    .line 741
    .line 742
    const-string v64, "/commerce/subscription/{id}"

    .line 743
    .line 744
    filled-new-array/range {v53 .. v64}, [Ljava/lang/String;

    .line 745
    .line 746
    .line 747
    move-result-object v0

    .line 748
    sget-object v1, Lcom/apple/android/music/navigation/deeplink/a;->Subscribe:Lcom/apple/android/music/navigation/deeplink/a;

    .line 749
    .line 750
    invoke-static {v0, v1}, Lcom/apple/android/music/navigation/deeplink/x;->a([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/a;)Lcom/apple/android/music/navigation/deeplink/j;

    .line 751
    .line 752
    .line 753
    move-result-object v48

    .line 754
    const-string v0, "/studentSubscriptionOffers"

    .line 755
    .line 756
    const-string v2, "/student"

    .line 757
    .line 758
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 759
    .line 760
    .line 761
    move-result-object v0

    .line 762
    sget-object v2, Lcom/apple/android/music/navigation/deeplink/a;->StudentSubscriptionOffers:Lcom/apple/android/music/navigation/deeplink/a;

    .line 763
    .line 764
    invoke-static {v0, v2}, Lcom/apple/android/music/navigation/deeplink/x;->a([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/a;)Lcom/apple/android/music/navigation/deeplink/j;

    .line 765
    .line 766
    .line 767
    move-result-object v49

    .line 768
    const-string v0, "/includes/commerce/authenticate"

    .line 769
    .line 770
    const-string v2, "/WebObjects/MZFinance.woa/wa/com.apple.jingle.app.finance.DirectAction/freeProductCodeWizard"

    .line 771
    .line 772
    const-string v3, "/redeem"

    .line 773
    .line 774
    const-string v4, "/WebObjects/MZFinance.woa/wa/freeProductCodeWizard"

    .line 775
    .line 776
    const-string v5, "/WebObjects/MZFinance.woa/wa/redeemLandingPage"

    .line 777
    .line 778
    filled-new-array {v3, v0, v2, v4, v5}, [Ljava/lang/String;

    .line 779
    .line 780
    .line 781
    move-result-object v0

    .line 782
    sget-object v2, Lcom/apple/android/music/navigation/deeplink/a;->Redeem:Lcom/apple/android/music/navigation/deeplink/a;

    .line 783
    .line 784
    invoke-static {v0, v2}, Lcom/apple/android/music/navigation/deeplink/x;->a([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/a;)Lcom/apple/android/music/navigation/deeplink/j;

    .line 785
    .line 786
    .line 787
    move-result-object v50

    .line 788
    const-string v0, "/musicrenew"

    .line 789
    .line 790
    const-string v2, "/WebObjects/MZFinance.woa/wa/DirectAction/manageSubscriptions"

    .line 791
    .line 792
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 793
    .line 794
    .line 795
    move-result-object v54

    .line 796
    sget-object v84, Lcom/apple/android/music/navigation/deeplink/y;->APP_ACTIVITY_LEVEL:Lcom/apple/android/music/navigation/deeplink/y;

    .line 797
    .line 798
    new-instance v53, Lcom/apple/android/music/navigation/deeplink/j;

    .line 799
    .line 800
    const/16 v64, 0x0

    .line 801
    .line 802
    const/16 v66, 0xff8

    .line 803
    .line 804
    const v56, 0x7f0a09c0

    .line 805
    .line 806
    .line 807
    const/16 v57, 0x0

    .line 808
    .line 809
    const/16 v58, 0x0

    .line 810
    .line 811
    const/16 v59, 0x0

    .line 812
    .line 813
    const/16 v60, 0x0

    .line 814
    .line 815
    const/16 v61, 0x0

    .line 816
    .line 817
    const/16 v62, 0x0

    .line 818
    .line 819
    const/16 v63, 0x0

    .line 820
    .line 821
    move-object/from16 v55, v84

    .line 822
    .line 823
    invoke-direct/range {v53 .. v66}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 824
    .line 825
    .line 826
    move-object/from16 v96, v77

    .line 827
    .line 828
    move-object/from16 v77, v53

    .line 829
    .line 830
    const-string v0, "/WebObjects/MZFinance.woa/wa/editAddress"

    .line 831
    .line 832
    const-string v2, "/content/{type}/subscribe/carrier/double-billing"

    .line 833
    .line 834
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 835
    .line 836
    .line 837
    move-result-object v0

    .line 838
    sget-object v2, Lcom/apple/android/music/navigation/deeplink/a;->EditAddress:Lcom/apple/android/music/navigation/deeplink/a;

    .line 839
    .line 840
    invoke-static {v0, v2}, Lcom/apple/android/music/navigation/deeplink/x;->a([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/a;)Lcom/apple/android/music/navigation/deeplink/j;

    .line 841
    .line 842
    .line 843
    move-result-object v97

    .line 844
    new-instance v53, Lcom/apple/android/music/navigation/deeplink/j;

    .line 845
    .line 846
    const-string v0, "/WebObjects/MZFinance.woa/wa/returnFromEmailVerify"

    .line 847
    .line 848
    filled-new-array {v0}, [Ljava/lang/String;

    .line 849
    .line 850
    .line 851
    move-result-object v54

    .line 852
    const/16 v66, 0xff2

    .line 853
    .line 854
    const/16 v55, 0x0

    .line 855
    .line 856
    const v56, 0x7f0a0088

    .line 857
    .line 858
    .line 859
    move-object/from16 v57, v16

    .line 860
    .line 861
    invoke-direct/range {v53 .. v66}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 862
    .line 863
    .line 864
    move-object/from16 v98, v79

    .line 865
    .line 866
    move-object/from16 v79, v53

    .line 867
    .line 868
    const-string v0, "/email/prefs/family"

    .line 869
    .line 870
    const-string v2, "/family/messages"

    .line 871
    .line 872
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 873
    .line 874
    .line 875
    move-result-object v0

    .line 876
    sget-object v2, Lcom/apple/android/music/navigation/deeplink/a;->FamilyInvite:Lcom/apple/android/music/navigation/deeplink/a;

    .line 877
    .line 878
    invoke-static {v0, v2}, Lcom/apple/android/music/navigation/deeplink/x;->a([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/a;)Lcom/apple/android/music/navigation/deeplink/j;

    .line 879
    .line 880
    .line 881
    move-result-object v99

    .line 882
    const-string v0, "/sonosAuth"

    .line 883
    .line 884
    filled-new-array {v0}, [Ljava/lang/String;

    .line 885
    .line 886
    .line 887
    move-result-object v0

    .line 888
    sget-object v2, Lcom/apple/android/music/navigation/deeplink/a;->SonosAuth:Lcom/apple/android/music/navigation/deeplink/a;

    .line 889
    .line 890
    invoke-static {v0, v2}, Lcom/apple/android/music/navigation/deeplink/x;->a([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/a;)Lcom/apple/android/music/navigation/deeplink/j;

    .line 891
    .line 892
    .line 893
    move-result-object v100

    .line 894
    new-instance v82, Lcom/apple/android/music/navigation/deeplink/j;

    .line 895
    .line 896
    const-string v0, "/join"

    .line 897
    .line 898
    filled-new-array {v0}, [Ljava/lang/String;

    .line 899
    .line 900
    .line 901
    move-result-object v54

    .line 902
    new-instance v2, Lcom/apple/android/music/navigation/deeplink/x$a;

    .line 903
    .line 904
    sget-object v4, LN9/i;->a:LN9/i;

    .line 905
    .line 906
    const-string v7, "isShareplayJoinUri(Landroid/net/Uri;)Z"

    .line 907
    .line 908
    const/4 v8, 0x0

    .line 909
    const/4 v3, 0x1

    .line 910
    const-class v5, LN9/i;

    .line 911
    .line 912
    const-string v6, "isShareplayJoinUri"

    .line 913
    .line 914
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 915
    .line 916
    .line 917
    new-instance v3, Lcom/apple/android/music/navigation/deeplink/x$b;

    .line 918
    .line 919
    const-string v8, "handleShareplayJoinUri(Landroid/net/Uri;Landroidx/fragment/app/FragmentActivity;)V"

    .line 920
    .line 921
    const/4 v9, 0x0

    .line 922
    move-object v5, v4

    .line 923
    const/4 v4, 0x2

    .line 924
    const-class v6, LN9/i;

    .line 925
    .line 926
    const-string v7, "handleShareplayJoinUri"

    .line 927
    .line 928
    invoke-direct/range {v3 .. v9}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 929
    .line 930
    .line 931
    new-instance v0, LN9/a;

    .line 932
    .line 933
    invoke-direct {v0, v2, v3}, LN9/a;-><init>(Loi/l;Loi/p;)V

    .line 934
    .line 935
    .line 936
    const/16 v64, 0x0

    .line 937
    .line 938
    const/16 v65, 0x0

    .line 939
    .line 940
    const/16 v55, 0x0

    .line 941
    .line 942
    const v56, 0x7f0a0088

    .line 943
    .line 944
    .line 945
    const/16 v58, 0x0

    .line 946
    .line 947
    const/16 v59, 0x0

    .line 948
    .line 949
    const/16 v61, 0x0

    .line 950
    .line 951
    const/16 v62, 0x0

    .line 952
    .line 953
    const/16 v63, 0x0

    .line 954
    .line 955
    const/16 v66, 0xfa2

    .line 956
    .line 957
    move-object/from16 v60, v0

    .line 958
    .line 959
    move-object/from16 v57, v16

    .line 960
    .line 961
    move-object/from16 v53, v82

    .line 962
    .line 963
    invoke-direct/range {v53 .. v66}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 964
    .line 965
    .line 966
    move-object/from16 v101, v53

    .line 967
    .line 968
    new-instance v83, Lcom/apple/android/music/navigation/deeplink/j;

    .line 969
    .line 970
    const-string v0, "/transfer-music"

    .line 971
    .line 972
    filled-new-array {v0}, [Ljava/lang/String;

    .line 973
    .line 974
    .line 975
    move-result-object v54

    .line 976
    const v56, 0x7f0a079c

    .line 977
    .line 978
    .line 979
    const/16 v57, 0x0

    .line 980
    .line 981
    const/16 v60, 0x0

    .line 982
    .line 983
    const/16 v66, 0xfea

    .line 984
    .line 985
    move-object/from16 v53, v83

    .line 986
    .line 987
    invoke-direct/range {v53 .. v66}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 988
    .line 989
    .line 990
    move-object/from16 v102, v53

    .line 991
    .line 992
    const-string v0, "/carrier"

    .line 993
    .line 994
    filled-new-array {v0}, [Ljava/lang/String;

    .line 995
    .line 996
    .line 997
    move-result-object v0

    .line 998
    invoke-static {v0, v1}, Lcom/apple/android/music/navigation/deeplink/x;->a([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/a;)Lcom/apple/android/music/navigation/deeplink/j;

    .line 999
    .line 1000
    .line 1001
    move-result-object v103

    .line 1002
    sget-object v0, LN9/h;->a:LN9/h;

    .line 1003
    .line 1004
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1005
    .line 1006
    .line 1007
    sget-object v104, LN9/h;->b:Lcom/apple/android/music/navigation/deeplink/j;

    .line 1008
    .line 1009
    new-instance v53, Lcom/apple/android/music/navigation/deeplink/j;

    .line 1010
    .line 1011
    const-string v0, "/personal-mix/{type}/{id}"

    .line 1012
    .line 1013
    const-string v1, "/personal-mix/favourites/{id}"

    .line 1014
    .line 1015
    const-string v2, "/personal-mix/favorite/{id}"

    .line 1016
    .line 1017
    filled-new-array {v1, v2, v0}, [Ljava/lang/String;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v54

    .line 1021
    sget-object v0, Lcom/apple/android/music/navigation/deeplink/c;->SUBSCRIPTION:Lcom/apple/android/music/navigation/deeplink/c;

    .line 1022
    .line 1023
    invoke-static {v0}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 1024
    .line 1025
    .line 1026
    move-result-object v59

    .line 1027
    const/16 v64, 0x0

    .line 1028
    .line 1029
    const/16 v65, 0x0

    .line 1030
    .line 1031
    const/16 v55, 0x0

    .line 1032
    .line 1033
    const v56, 0x7f0a0085

    .line 1034
    .line 1035
    .line 1036
    const/16 v58, 0x0

    .line 1037
    .line 1038
    const/16 v60, 0x0

    .line 1039
    .line 1040
    const/16 v61, 0x0

    .line 1041
    .line 1042
    const/16 v62, 0x0

    .line 1043
    .line 1044
    const/16 v63, 0x0

    .line 1045
    .line 1046
    const/16 v66, 0xfd2

    .line 1047
    .line 1048
    move-object/from16 v57, v16

    .line 1049
    .line 1050
    invoke-direct/range {v53 .. v66}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 1051
    .line 1052
    .line 1053
    move-object/from16 v105, v53

    .line 1054
    .line 1055
    new-instance v53, Lcom/apple/android/music/navigation/deeplink/j;

    .line 1056
    .line 1057
    const-string v1, "/library-mix/{type}/{id}"

    .line 1058
    .line 1059
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v54

    .line 1063
    invoke-static {v0}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v59

    .line 1067
    new-instance v64, Lcom/apple/android/music/navigation/deeplink/m;

    .line 1068
    .line 1069
    invoke-direct/range {v64 .. v64}, Ljava/lang/Object;-><init>()V

    .line 1070
    .line 1071
    .line 1072
    const/16 v63, 0x0

    .line 1073
    .line 1074
    const/16 v65, 0x0

    .line 1075
    .line 1076
    const/16 v66, 0xbd2

    .line 1077
    .line 1078
    const/16 v55, 0x0

    .line 1079
    .line 1080
    const v56, 0x7f0a0085

    .line 1081
    .line 1082
    .line 1083
    const/16 v58, 0x0

    .line 1084
    .line 1085
    const/16 v60, 0x0

    .line 1086
    .line 1087
    const/16 v61, 0x0

    .line 1088
    .line 1089
    const/16 v62, 0x0

    .line 1090
    .line 1091
    move-object/from16 v57, v16

    .line 1092
    .line 1093
    invoke-direct/range {v53 .. v66}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 1094
    .line 1095
    .line 1096
    move-object/from16 v106, v53

    .line 1097
    .line 1098
    new-instance v0, Lcom/apple/android/music/navigation/deeplink/j;

    .line 1099
    .line 1100
    const-string v1, "/personal-station/{name}/{id}"

    .line 1101
    .line 1102
    const-string v2, "/station/me"

    .line 1103
    .line 1104
    const-string v3, "/personal-station/{id}"

    .line 1105
    .line 1106
    filled-new-array {v2, v3, v1}, [Ljava/lang/String;

    .line 1107
    .line 1108
    .line 1109
    move-result-object v1

    .line 1110
    const/4 v12, 0x0

    .line 1111
    const-string v5, "intent_key_play_content_url"

    .line 1112
    .line 1113
    const/16 v13, 0xbee

    .line 1114
    .line 1115
    const/4 v2, 0x0

    .line 1116
    const/4 v3, 0x0

    .line 1117
    const/4 v4, 0x0

    .line 1118
    const/4 v6, 0x0

    .line 1119
    const/4 v7, 0x0

    .line 1120
    const/4 v8, 0x0

    .line 1121
    const/4 v9, 0x0

    .line 1122
    const/4 v10, 0x0

    .line 1123
    invoke-direct/range {v0 .. v13}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 1124
    .line 1125
    .line 1126
    move-object/from16 v107, v0

    .line 1127
    .line 1128
    new-instance v0, Lcom/apple/android/music/navigation/deeplink/j;

    .line 1129
    .line 1130
    const-string v1, "/genre-stations/{id}"

    .line 1131
    .line 1132
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1133
    .line 1134
    .line 1135
    move-result-object v1

    .line 1136
    const-string v5, "intent_key_play_content_url"

    .line 1137
    .line 1138
    invoke-direct/range {v0 .. v13}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 1139
    .line 1140
    .line 1141
    move-object/from16 v108, v0

    .line 1142
    .line 1143
    const/4 v0, 0x0

    .line 1144
    new-array v2, v0, [Ljava/lang/String;

    .line 1145
    .line 1146
    const v1, 0x7f0a0107

    .line 1147
    .line 1148
    .line 1149
    const-string v0, "concerts/artist"

    .line 1150
    .line 1151
    const/16 v5, 0x10

    .line 1152
    .line 1153
    move-object/from16 v3, v16

    .line 1154
    .line 1155
    move-object/from16 v4, v23

    .line 1156
    .line 1157
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/navigation/deeplink/x;->b(Ljava/lang/String;I[Ljava/lang/String;Lcom/apple/android/music/common/z;Loi/r;I)Lcom/apple/android/music/navigation/deeplink/j;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v109

    .line 1161
    new-instance v91, Lcom/apple/android/music/navigation/deeplink/j;

    .line 1162
    .line 1163
    const-string v0, "/concerts/{id}"

    .line 1164
    .line 1165
    filled-new-array {v0}, [Ljava/lang/String;

    .line 1166
    .line 1167
    .line 1168
    move-result-object v13

    .line 1169
    const/16 v22, 0x0

    .line 1170
    .line 1171
    const/16 v24, 0x0

    .line 1172
    .line 1173
    const/16 v25, 0xbf2

    .line 1174
    .line 1175
    const/4 v14, 0x0

    .line 1176
    const v15, 0x7f0a0299

    .line 1177
    .line 1178
    .line 1179
    const/16 v17, 0x0

    .line 1180
    .line 1181
    const/16 v18, 0x0

    .line 1182
    .line 1183
    const/16 v19, 0x0

    .line 1184
    .line 1185
    const/16 v20, 0x0

    .line 1186
    .line 1187
    const/16 v21, 0x0

    .line 1188
    .line 1189
    move-object/from16 v12, v91

    .line 1190
    .line 1191
    invoke-direct/range {v12 .. v25}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 1192
    .line 1193
    .line 1194
    move-object/from16 v110, v12

    .line 1195
    .line 1196
    new-instance v12, Lcom/apple/android/music/navigation/deeplink/j;

    .line 1197
    .line 1198
    const-string v0, "/concerts"

    .line 1199
    .line 1200
    filled-new-array {v0}, [Ljava/lang/String;

    .line 1201
    .line 1202
    .line 1203
    move-result-object v13

    .line 1204
    const/16 v25, 0xbe2

    .line 1205
    .line 1206
    const v15, 0x7f0a029a

    .line 1207
    .line 1208
    .line 1209
    invoke-direct/range {v12 .. v25}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 1210
    .line 1211
    .line 1212
    move-object v14, v12

    .line 1213
    new-instance v53, Lcom/apple/android/music/navigation/deeplink/j;

    .line 1214
    .line 1215
    const-string v0, "/multi-room/{id}"

    .line 1216
    .line 1217
    const-string v1, "/WebObjects/MZStore.woa/wa/viewMultiRoom"

    .line 1218
    .line 1219
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 1220
    .line 1221
    .line 1222
    move-result-object v54

    .line 1223
    const/16 v64, 0x0

    .line 1224
    .line 1225
    const/16 v66, 0xff2

    .line 1226
    .line 1227
    const v56, 0x7f0a007e

    .line 1228
    .line 1229
    .line 1230
    const/16 v59, 0x0

    .line 1231
    .line 1232
    move-object/from16 v57, v73

    .line 1233
    .line 1234
    invoke-direct/range {v53 .. v66}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 1235
    .line 1236
    .line 1237
    new-instance v94, Lcom/apple/android/music/navigation/deeplink/j;

    .line 1238
    .line 1239
    const-string v0, "/room/{id}"

    .line 1240
    .line 1241
    filled-new-array {v0}, [Ljava/lang/String;

    .line 1242
    .line 1243
    .line 1244
    move-result-object v112

    .line 1245
    new-instance v122, Lcom/apple/android/music/navigation/deeplink/p;

    .line 1246
    .line 1247
    invoke-direct/range {v122 .. v122}, Ljava/lang/Object;-><init>()V

    .line 1248
    .line 1249
    .line 1250
    const/16 v121, 0x0

    .line 1251
    .line 1252
    const/16 v123, 0x0

    .line 1253
    .line 1254
    const/16 v113, 0x0

    .line 1255
    .line 1256
    const v114, 0x7f0a0064

    .line 1257
    .line 1258
    .line 1259
    const/16 v115, 0x0

    .line 1260
    .line 1261
    const/16 v116, 0x0

    .line 1262
    .line 1263
    const/16 v117, 0x0

    .line 1264
    .line 1265
    const/16 v118, 0x0

    .line 1266
    .line 1267
    const/16 v119, 0x0

    .line 1268
    .line 1269
    const/16 v120, 0x0

    .line 1270
    .line 1271
    const/16 v124, 0xbea

    .line 1272
    .line 1273
    move-object/from16 v111, v94

    .line 1274
    .line 1275
    invoke-direct/range {v111 .. v124}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 1276
    .line 1277
    .line 1278
    const-string v0, "/WebObjects/MZStore.woa/wa/viewAlbum"

    .line 1279
    .line 1280
    const-string v1, "/viewAlbum"

    .line 1281
    .line 1282
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 1283
    .line 1284
    .line 1285
    move-result-object v2

    .line 1286
    const-string v0, "album"

    .line 1287
    .line 1288
    const v1, 0x7f0a0058

    .line 1289
    .line 1290
    .line 1291
    const/16 v5, 0x10

    .line 1292
    .line 1293
    move-object/from16 v4, v26

    .line 1294
    .line 1295
    move-object/from16 v3, v57

    .line 1296
    .line 1297
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/navigation/deeplink/x;->b(Ljava/lang/String;I[Ljava/lang/String;Lcom/apple/android/music/common/z;Loi/r;I)Lcom/apple/android/music/navigation/deeplink/j;

    .line 1298
    .line 1299
    .line 1300
    move-result-object v15

    .line 1301
    const-string v0, "/WebObjects/MZStore.woa/wa/viewArtist"

    .line 1302
    .line 1303
    filled-new-array {v0}, [Ljava/lang/String;

    .line 1304
    .line 1305
    .line 1306
    move-result-object v3

    .line 1307
    new-instance v5, Lcom/apple/android/music/navigation/deeplink/n;

    .line 1308
    .line 1309
    const/4 v0, 0x6

    .line 1310
    invoke-direct {v5, v0}, Lcom/apple/android/music/navigation/deeplink/n;-><init>(I)V

    .line 1311
    .line 1312
    .line 1313
    const v2, 0x7f0a0108

    .line 1314
    .line 1315
    .line 1316
    const/4 v4, 0x0

    .line 1317
    const-string v1, "artist"

    .line 1318
    .line 1319
    const/16 v6, 0x18

    .line 1320
    .line 1321
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/navigation/deeplink/x;->b(Ljava/lang/String;I[Ljava/lang/String;Lcom/apple/android/music/common/z;Loi/r;I)Lcom/apple/android/music/navigation/deeplink/j;

    .line 1322
    .line 1323
    .line 1324
    move-result-object v16

    .line 1325
    sget-object v0, LN9/l;->a:LN9/l;

    .line 1326
    .line 1327
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1328
    .line 1329
    .line 1330
    move-object/from16 v61, v78

    .line 1331
    .line 1332
    move-object/from16 v78, v97

    .line 1333
    .line 1334
    sget-object v97, LN9/l;->c:Lcom/apple/android/music/navigation/deeplink/j;

    .line 1335
    .line 1336
    const/4 v0, 0x0

    .line 1337
    new-array v3, v0, [Ljava/lang/String;

    .line 1338
    .line 1339
    const v2, 0x7f0a0085

    .line 1340
    .line 1341
    .line 1342
    const/4 v5, 0x0

    .line 1343
    const-string v1, "playlist"

    .line 1344
    .line 1345
    const/16 v6, 0x30

    .line 1346
    .line 1347
    move-object/from16 v4, v57

    .line 1348
    .line 1349
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/navigation/deeplink/x;->b(Ljava/lang/String;I[Ljava/lang/String;Lcom/apple/android/music/common/z;Loi/r;I)Lcom/apple/android/music/navigation/deeplink/j;

    .line 1350
    .line 1351
    .line 1352
    move-result-object v17

    .line 1353
    const-string v0, "/WebObjects/MZStore.woa/wa/viewBrand"

    .line 1354
    .line 1355
    filled-new-array {v0}, [Ljava/lang/String;

    .line 1356
    .line 1357
    .line 1358
    move-result-object v3

    .line 1359
    new-instance v5, Lcom/apple/android/music/navigation/deeplink/n;

    .line 1360
    .line 1361
    const/16 v0, 0xb

    .line 1362
    .line 1363
    invoke-direct {v5, v0}, Lcom/apple/android/music/navigation/deeplink/n;-><init>(I)V

    .line 1364
    .line 1365
    .line 1366
    const v2, 0x7f0a02cc

    .line 1367
    .line 1368
    .line 1369
    const/4 v4, 0x0

    .line 1370
    const-string v1, "curator"

    .line 1371
    .line 1372
    const/16 v6, 0x18

    .line 1373
    .line 1374
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/navigation/deeplink/x;->b(Ljava/lang/String;I[Ljava/lang/String;Lcom/apple/android/music/common/z;Loi/r;I)Lcom/apple/android/music/navigation/deeplink/j;

    .line 1375
    .line 1376
    .line 1377
    move-result-object v18

    .line 1378
    const/4 v0, 0x0

    .line 1379
    new-array v3, v0, [Ljava/lang/String;

    .line 1380
    .line 1381
    new-instance v5, Lcom/apple/android/music/navigation/deeplink/n;

    .line 1382
    .line 1383
    const/16 v0, 0xc

    .line 1384
    .line 1385
    invoke-direct {v5, v0}, Lcom/apple/android/music/navigation/deeplink/n;-><init>(I)V

    .line 1386
    .line 1387
    .line 1388
    const v2, 0x7f0a02cc

    .line 1389
    .line 1390
    .line 1391
    const/4 v4, 0x0

    .line 1392
    const-string v1, "apple-curator"

    .line 1393
    .line 1394
    const/16 v6, 0x18

    .line 1395
    .line 1396
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/navigation/deeplink/x;->b(Ljava/lang/String;I[Ljava/lang/String;Lcom/apple/android/music/common/z;Loi/r;I)Lcom/apple/android/music/navigation/deeplink/j;

    .line 1397
    .line 1398
    .line 1399
    move-result-object v19

    .line 1400
    const/4 v0, 0x0

    .line 1401
    new-array v3, v0, [Ljava/lang/String;

    .line 1402
    .line 1403
    new-instance v5, Lcom/apple/android/music/navigation/deeplink/n;

    .line 1404
    .line 1405
    const/16 v0, 0x2d

    .line 1406
    .line 1407
    invoke-direct {v5, v0}, Lcom/apple/android/music/navigation/deeplink/n;-><init>(I)V

    .line 1408
    .line 1409
    .line 1410
    const v2, 0x7f0a02cc

    .line 1411
    .line 1412
    .line 1413
    const/4 v4, 0x0

    .line 1414
    const-string v1, "label"

    .line 1415
    .line 1416
    const/16 v6, 0x18

    .line 1417
    .line 1418
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/navigation/deeplink/x;->b(Ljava/lang/String;I[Ljava/lang/String;Lcom/apple/android/music/common/z;Loi/r;I)Lcom/apple/android/music/navigation/deeplink/j;

    .line 1419
    .line 1420
    .line 1421
    move-result-object v20

    .line 1422
    const/4 v0, 0x0

    .line 1423
    new-array v3, v0, [Ljava/lang/String;

    .line 1424
    .line 1425
    new-instance v5, Lcom/apple/android/music/navigation/deeplink/n;

    .line 1426
    .line 1427
    const/16 v0, 0xa

    .line 1428
    .line 1429
    invoke-direct {v5, v0}, Lcom/apple/android/music/navigation/deeplink/n;-><init>(I)V

    .line 1430
    .line 1431
    .line 1432
    const/4 v4, 0x0

    .line 1433
    const-string v1, "activity"

    .line 1434
    .line 1435
    const/16 v6, 0x18

    .line 1436
    .line 1437
    const v2, 0x7f0a02cc

    .line 1438
    .line 1439
    .line 1440
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/navigation/deeplink/x;->b(Ljava/lang/String;I[Ljava/lang/String;Lcom/apple/android/music/common/z;Loi/r;I)Lcom/apple/android/music/navigation/deeplink/j;

    .line 1441
    .line 1442
    .line 1443
    move-result-object v21

    .line 1444
    const-string v0, "/WebObjects/MZStore.woa/wa/viewRoom"

    .line 1445
    .line 1446
    filled-new-array {v0}, [Ljava/lang/String;

    .line 1447
    .line 1448
    .line 1449
    move-result-object v3

    .line 1450
    const/4 v5, 0x0

    .line 1451
    const-string v1, "collection"

    .line 1452
    .line 1453
    const/16 v6, 0x38

    .line 1454
    .line 1455
    const v2, 0x7f0a0089

    .line 1456
    .line 1457
    .line 1458
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/navigation/deeplink/x;->b(Ljava/lang/String;I[Ljava/lang/String;Lcom/apple/android/music/common/z;Loi/r;I)Lcom/apple/android/music/navigation/deeplink/j;

    .line 1459
    .line 1460
    .line 1461
    move-result-object v22

    .line 1462
    const/4 v0, 0x0

    .line 1463
    new-array v3, v0, [Ljava/lang/String;

    .line 1464
    .line 1465
    const-string v1, "music-video"

    .line 1466
    .line 1467
    const v2, 0x7f0a0b47

    .line 1468
    .line 1469
    .line 1470
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/navigation/deeplink/x;->b(Ljava/lang/String;I[Ljava/lang/String;Lcom/apple/android/music/common/z;Loi/r;I)Lcom/apple/android/music/navigation/deeplink/j;

    .line 1471
    .line 1472
    .line 1473
    move-result-object v23

    .line 1474
    new-array v3, v0, [Ljava/lang/String;

    .line 1475
    .line 1476
    const-string v1, "music-movie"

    .line 1477
    .line 1478
    const v2, 0x7f0a09e4

    .line 1479
    .line 1480
    .line 1481
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/navigation/deeplink/x;->b(Ljava/lang/String;I[Ljava/lang/String;Lcom/apple/android/music/common/z;Loi/r;I)Lcom/apple/android/music/navigation/deeplink/j;

    .line 1482
    .line 1483
    .line 1484
    move-result-object v24

    .line 1485
    new-array v3, v0, [Ljava/lang/String;

    .line 1486
    .line 1487
    const-string v1, "show"

    .line 1488
    .line 1489
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/navigation/deeplink/x;->b(Ljava/lang/String;I[Ljava/lang/String;Lcom/apple/android/music/common/z;Loi/r;I)Lcom/apple/android/music/navigation/deeplink/j;

    .line 1490
    .line 1491
    .line 1492
    move-result-object v25

    .line 1493
    new-array v3, v0, [Ljava/lang/String;

    .line 1494
    .line 1495
    const-string v1, "episode"

    .line 1496
    .line 1497
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/navigation/deeplink/x;->b(Ljava/lang/String;I[Ljava/lang/String;Lcom/apple/android/music/common/z;Loi/r;I)Lcom/apple/android/music/navigation/deeplink/j;

    .line 1498
    .line 1499
    .line 1500
    move-result-object v26

    .line 1501
    new-instance v0, Lcom/apple/android/music/navigation/deeplink/j;

    .line 1502
    .line 1503
    const-string v1, "/station/{id}"

    .line 1504
    .line 1505
    const-string v2, "/station/{name}/{id}"

    .line 1506
    .line 1507
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 1508
    .line 1509
    .line 1510
    move-result-object v1

    .line 1511
    const/4 v12, 0x0

    .line 1512
    const-string v5, "intent_key_play_content_url"

    .line 1513
    .line 1514
    const/16 v13, 0xbee

    .line 1515
    .line 1516
    const/4 v2, 0x0

    .line 1517
    const/4 v3, 0x0

    .line 1518
    const/4 v6, 0x0

    .line 1519
    const/4 v7, 0x0

    .line 1520
    const/4 v8, 0x0

    .line 1521
    const/4 v9, 0x0

    .line 1522
    const/4 v10, 0x0

    .line 1523
    invoke-direct/range {v0 .. v13}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 1524
    .line 1525
    .line 1526
    const-string v1, "/WebObjects/MZStore.woa/wa/viewGrouping"

    .line 1527
    .line 1528
    const-string v2, "/WebObjects/MZStore.woa/wa/viewGenre"

    .line 1529
    .line 1530
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 1531
    .line 1532
    .line 1533
    move-result-object v5

    .line 1534
    const-string v3, "grouping"

    .line 1535
    .line 1536
    const/16 v8, 0x38

    .line 1537
    .line 1538
    const v4, 0x7f0a006c

    .line 1539
    .line 1540
    .line 1541
    invoke-static/range {v3 .. v8}, Lcom/apple/android/music/navigation/deeplink/x;->b(Ljava/lang/String;I[Ljava/lang/String;Lcom/apple/android/music/common/z;Loi/r;I)Lcom/apple/android/music/navigation/deeplink/j;

    .line 1542
    .line 1543
    .line 1544
    move-result-object v1

    .line 1545
    new-instance v112, Lcom/apple/android/music/navigation/deeplink/j;

    .line 1546
    .line 1547
    const-string v2, "/WebObjects/MZStore.woa/wa/viewFeature"

    .line 1548
    .line 1549
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1550
    .line 1551
    .line 1552
    move-result-object v113

    .line 1553
    const/16 v123, 0x0

    .line 1554
    .line 1555
    const/16 v124, 0x0

    .line 1556
    .line 1557
    const/16 v125, 0xffa

    .line 1558
    .line 1559
    const/16 v114, 0x0

    .line 1560
    .line 1561
    const v115, 0x7f0a007e

    .line 1562
    .line 1563
    .line 1564
    const/16 v116, 0x0

    .line 1565
    .line 1566
    const/16 v117, 0x0

    .line 1567
    .line 1568
    const/16 v118, 0x0

    .line 1569
    .line 1570
    const/16 v119, 0x0

    .line 1571
    .line 1572
    const/16 v120, 0x0

    .line 1573
    .line 1574
    const/16 v121, 0x0

    .line 1575
    .line 1576
    const/16 v122, 0x0

    .line 1577
    .line 1578
    invoke-direct/range {v112 .. v125}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 1579
    .line 1580
    .line 1581
    const-string v2, "/post/{id}"

    .line 1582
    .line 1583
    const-string v3, "/post/{name}/{id}"

    .line 1584
    .line 1585
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 1586
    .line 1587
    .line 1588
    move-result-object v114

    .line 1589
    new-instance v113, Lcom/apple/android/music/navigation/deeplink/j;

    .line 1590
    .line 1591
    const/16 v125, 0x0

    .line 1592
    .line 1593
    const-class v123, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;

    .line 1594
    .line 1595
    const/16 v126, 0xdee

    .line 1596
    .line 1597
    const/16 v115, 0x0

    .line 1598
    .line 1599
    const/16 v116, 0x0

    .line 1600
    .line 1601
    invoke-direct/range {v113 .. v126}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 1602
    .line 1603
    .line 1604
    new-instance v27, Lcom/apple/android/music/navigation/deeplink/j;

    .line 1605
    .line 1606
    const-string v2, "/socialProfile/{id}"

    .line 1607
    .line 1608
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1609
    .line 1610
    .line 1611
    move-result-object v28

    .line 1612
    const/16 v37, 0x0

    .line 1613
    .line 1614
    const/16 v39, 0x0

    .line 1615
    .line 1616
    const/16 v40, 0xbfa

    .line 1617
    .line 1618
    const/16 v29, 0x0

    .line 1619
    .line 1620
    const v30, 0x7f0a0096

    .line 1621
    .line 1622
    .line 1623
    const/16 v31, 0x0

    .line 1624
    .line 1625
    const/16 v32, 0x0

    .line 1626
    .line 1627
    const/16 v33, 0x0

    .line 1628
    .line 1629
    const/16 v34, 0x0

    .line 1630
    .line 1631
    const/16 v35, 0x0

    .line 1632
    .line 1633
    const/16 v36, 0x0

    .line 1634
    .line 1635
    invoke-direct/range {v27 .. v40}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 1636
    .line 1637
    .line 1638
    const-string v2, "/sharing"

    .line 1639
    .line 1640
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1641
    .line 1642
    .line 1643
    move-result-object v83

    .line 1644
    sget-object v2, Lcom/apple/android/music/navigation/deeplink/c;->SOCIAL_ENABLED:Lcom/apple/android/music/navigation/deeplink/c;

    .line 1645
    .line 1646
    invoke-static {v2}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 1647
    .line 1648
    .line 1649
    move-result-object v88

    .line 1650
    new-instance v82, Lcom/apple/android/music/navigation/deeplink/j;

    .line 1651
    .line 1652
    const/16 v93, 0x0

    .line 1653
    .line 1654
    const/16 v94, 0x0

    .line 1655
    .line 1656
    const/16 v95, 0xfc8

    .line 1657
    .line 1658
    const v85, 0x7f0a0a0e

    .line 1659
    .line 1660
    .line 1661
    const/16 v86, 0x0

    .line 1662
    .line 1663
    const/16 v87, 0x0

    .line 1664
    .line 1665
    const/16 v89, 0x0

    .line 1666
    .line 1667
    const/16 v90, 0x0

    .line 1668
    .line 1669
    const/16 v91, 0x0

    .line 1670
    .line 1671
    const/16 v92, 0x0

    .line 1672
    .line 1673
    invoke-direct/range {v82 .. v95}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 1674
    .line 1675
    .line 1676
    move-object/from16 v2, v111

    .line 1677
    .line 1678
    move-object/from16 v111, v113

    .line 1679
    .line 1680
    move-object/from16 v113, v82

    .line 1681
    .line 1682
    new-instance v114, Lcom/apple/android/music/navigation/deeplink/j;

    .line 1683
    .line 1684
    const-string v3, "/account/settings"

    .line 1685
    .line 1686
    filled-new-array {v3}, [Ljava/lang/String;

    .line 1687
    .line 1688
    .line 1689
    move-result-object v115

    .line 1690
    const/16 v126, 0x0

    .line 1691
    .line 1692
    const/16 v127, 0xfea

    .line 1693
    .line 1694
    const/16 v116, 0x0

    .line 1695
    .line 1696
    const v117, 0x7f0a0056

    .line 1697
    .line 1698
    .line 1699
    const/16 v123, 0x0

    .line 1700
    .line 1701
    invoke-direct/range {v114 .. v127}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 1702
    .line 1703
    .line 1704
    const-string v3, "/subscription/link"

    .line 1705
    .line 1706
    filled-new-array {v3}, [Ljava/lang/String;

    .line 1707
    .line 1708
    .line 1709
    move-result-object v3

    .line 1710
    sget-object v4, Lcom/apple/android/music/navigation/deeplink/a;->CIP:Lcom/apple/android/music/navigation/deeplink/a;

    .line 1711
    .line 1712
    invoke-static {v3, v4}, Lcom/apple/android/music/navigation/deeplink/x;->a([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/a;)Lcom/apple/android/music/navigation/deeplink/j;

    .line 1713
    .line 1714
    .line 1715
    move-result-object v115

    .line 1716
    const-string v3, "/create-playlist"

    .line 1717
    .line 1718
    filled-new-array {v3}, [Ljava/lang/String;

    .line 1719
    .line 1720
    .line 1721
    move-result-object v83

    .line 1722
    new-instance v82, Lcom/apple/android/music/navigation/deeplink/j;

    .line 1723
    .line 1724
    new-instance v93, Lcom/apple/android/music/navigation/deeplink/q;

    .line 1725
    .line 1726
    invoke-direct/range {v93 .. v93}, Ljava/lang/Object;-><init>()V

    .line 1727
    .line 1728
    .line 1729
    const/16 v92, 0x0

    .line 1730
    .line 1731
    const/16 v94, 0x0

    .line 1732
    .line 1733
    const v85, 0x7f0a0080

    .line 1734
    .line 1735
    .line 1736
    const/16 v86, 0x0

    .line 1737
    .line 1738
    const/16 v87, 0x0

    .line 1739
    .line 1740
    const/16 v88, 0x0

    .line 1741
    .line 1742
    const/16 v89, 0x0

    .line 1743
    .line 1744
    const/16 v90, 0x0

    .line 1745
    .line 1746
    const/16 v91, 0x0

    .line 1747
    .line 1748
    const/16 v95, 0xbe8

    .line 1749
    .line 1750
    invoke-direct/range {v82 .. v95}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 1751
    .line 1752
    .line 1753
    move-object/from16 v94, v2

    .line 1754
    .line 1755
    move-object/from16 v92, v14

    .line 1756
    .line 1757
    move-object/from16 v95, v15

    .line 1758
    .line 1759
    move-object/from16 v65, v41

    .line 1760
    .line 1761
    move-object/from16 v66, v42

    .line 1762
    .line 1763
    move-object/from16 v73, v47

    .line 1764
    .line 1765
    move-object/from16 v93, v53

    .line 1766
    .line 1767
    move-object/from16 v53, v69

    .line 1768
    .line 1769
    move-object/from16 v54, v70

    .line 1770
    .line 1771
    move-object/from16 v55, v71

    .line 1772
    .line 1773
    move-object/from16 v56, v72

    .line 1774
    .line 1775
    move-object/from16 v57, v74

    .line 1776
    .line 1777
    move-object/from16 v58, v75

    .line 1778
    .line 1779
    move-object/from16 v59, v76

    .line 1780
    .line 1781
    move-object/from16 v63, v80

    .line 1782
    .line 1783
    move-object/from16 v64, v81

    .line 1784
    .line 1785
    move-object/from16 v116, v82

    .line 1786
    .line 1787
    move-object/from16 v60, v96

    .line 1788
    .line 1789
    move-object/from16 v62, v98

    .line 1790
    .line 1791
    move-object/from16 v80, v99

    .line 1792
    .line 1793
    move-object/from16 v81, v100

    .line 1794
    .line 1795
    move-object/from16 v82, v101

    .line 1796
    .line 1797
    move-object/from16 v83, v102

    .line 1798
    .line 1799
    move-object/from16 v84, v103

    .line 1800
    .line 1801
    move-object/from16 v85, v104

    .line 1802
    .line 1803
    move-object/from16 v86, v105

    .line 1804
    .line 1805
    move-object/from16 v87, v106

    .line 1806
    .line 1807
    move-object/from16 v88, v107

    .line 1808
    .line 1809
    move-object/from16 v89, v108

    .line 1810
    .line 1811
    move-object/from16 v90, v109

    .line 1812
    .line 1813
    move-object/from16 v91, v110

    .line 1814
    .line 1815
    move-object/from16 v110, v112

    .line 1816
    .line 1817
    move-object/from16 v108, v0

    .line 1818
    .line 1819
    move-object/from16 v109, v1

    .line 1820
    .line 1821
    move-object/from16 v96, v16

    .line 1822
    .line 1823
    move-object/from16 v98, v17

    .line 1824
    .line 1825
    move-object/from16 v99, v18

    .line 1826
    .line 1827
    move-object/from16 v100, v19

    .line 1828
    .line 1829
    move-object/from16 v101, v20

    .line 1830
    .line 1831
    move-object/from16 v102, v21

    .line 1832
    .line 1833
    move-object/from16 v103, v22

    .line 1834
    .line 1835
    move-object/from16 v104, v23

    .line 1836
    .line 1837
    move-object/from16 v105, v24

    .line 1838
    .line 1839
    move-object/from16 v106, v25

    .line 1840
    .line 1841
    move-object/from16 v107, v26

    .line 1842
    .line 1843
    move-object/from16 v112, v27

    .line 1844
    .line 1845
    move-object/from16 v70, v44

    .line 1846
    .line 1847
    move-object/from16 v71, v45

    .line 1848
    .line 1849
    move-object/from16 v72, v46

    .line 1850
    .line 1851
    move-object/from16 v74, v48

    .line 1852
    .line 1853
    move-object/from16 v75, v49

    .line 1854
    .line 1855
    move-object/from16 v76, v50

    .line 1856
    .line 1857
    move-object/from16 v69, v52

    .line 1858
    .line 1859
    move-object/from16 v52, v51

    .line 1860
    .line 1861
    move-object/from16 v51, v67

    .line 1862
    .line 1863
    move-object/from16 v67, v43

    .line 1864
    .line 1865
    filled-new-array/range {v51 .. v116}, [Lcom/apple/android/music/navigation/deeplink/j;

    .line 1866
    .line 1867
    .line 1868
    move-result-object v0

    .line 1869
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 1870
    .line 1871
    .line 1872
    move-result-object v0

    .line 1873
    sput-object v0, Lcom/apple/android/music/navigation/deeplink/x;->c:Ljava/util/List;

    .line 1874
    .line 1875
    return-void
.end method

.method public static a([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/a;)Lcom/apple/android/music/navigation/deeplink/j;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "action"

    .line 4
    .line 5
    move-object/from16 v11, p1

    .line 6
    .line 7
    invoke-static {v11, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/apple/android/music/navigation/deeplink/j;

    .line 11
    .line 12
    array-length v1, v0

    .line 13
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    move-object v3, v0

    .line 18
    check-cast v3, [Ljava/lang/String;

    .line 19
    .line 20
    sget-object v4, Lcom/apple/android/music/navigation/deeplink/y;->COMMERCE:Lcom/apple/android/music/navigation/deeplink/y;

    .line 21
    .line 22
    const/4 v10, 0x0

    .line 23
    const/16 v15, 0xce8

    .line 24
    .line 25
    const v5, 0x7f0a02f3

    .line 26
    .line 27
    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v7, 0x0

    .line 30
    const/4 v8, 0x0

    .line 31
    const/4 v9, 0x0

    .line 32
    const/4 v12, 0x0

    .line 33
    const/4 v13, 0x0

    .line 34
    const/4 v14, 0x0

    .line 35
    invoke-direct/range {v2 .. v15}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 36
    .line 37
    .line 38
    return-object v2
.end method

.method public static b(Ljava/lang/String;I[Ljava/lang/String;Lcom/apple/android/music/common/z;Loi/r;I)Lcom/apple/android/music/navigation/deeplink/j;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    and-int/lit8 v1, p5, 0x8

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    move-object v6, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object/from16 v6, p3

    .line 11
    .line 12
    :goto_0
    and-int/lit8 v1, p5, 0x20

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    new-instance v1, Lcom/apple/android/music/navigation/deeplink/o;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    move-object v13, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move-object/from16 v13, p4

    .line 24
    .line 25
    :goto_1
    new-instance v2, Lcom/apple/android/music/navigation/deeplink/j;

    .line 26
    .line 27
    new-instance v1, Li6/q;

    .line 28
    .line 29
    const/4 v3, 0x3

    .line 30
    invoke-direct {v1, v3}, Li6/q;-><init>(I)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    const-string v4, "/"

    .line 36
    .line 37
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v5, "/{id}"

    .line 44
    .line 45
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v1, v3}, Li6/q;->a(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    new-instance v3, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v0, "/{name}/{id}"

    .line 64
    .line 65
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v1, v0}, Li6/q;->a(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    move-object/from16 v0, p2

    .line 76
    .line 77
    invoke-virtual {v1, v0}, Li6/q;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    iget-object v0, v1, Li6/q;->a:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v0, Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    new-array v1, v1, [Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    move-object v3, v0

    .line 95
    check-cast v3, [Ljava/lang/String;

    .line 96
    .line 97
    const/4 v11, 0x0

    .line 98
    const/16 v15, 0xbe2

    .line 99
    .line 100
    const/4 v4, 0x0

    .line 101
    const-string v7, "url"

    .line 102
    .line 103
    const/4 v8, 0x0

    .line 104
    const/4 v9, 0x0

    .line 105
    const/4 v10, 0x0

    .line 106
    const/4 v12, 0x0

    .line 107
    const/4 v14, 0x0

    .line 108
    move/from16 v5, p1

    .line 109
    .line 110
    invoke-direct/range {v2 .. v15}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 111
    .line 112
    .line 113
    return-object v2
.end method
