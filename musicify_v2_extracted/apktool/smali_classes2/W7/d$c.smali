.class public final enum LW7/d$c;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LW7/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LW7/d$c;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[LW7/d$c;

.field public static final enum ADDED_TO_QUEUE:LW7/d$c;

.field public static final enum ADD_TO_LIBRARY:LW7/d$c;

.field public static final enum ADD_TO_PLAYLIST:LW7/d$c;

.field public static final enum ADD_TO_PLAYLIST_SONGS:LW7/d$c;

.field public static final enum CHROMECAST_CANT_PLAY_GENERAL:LW7/d$c;

.field public static final enum CHROMECAST_CANT_PLAY_LIVE_RADIO:LW7/d$c;

.field public static final enum CHROMECAST_CANT_PLAY_MUSIC_VIDEOS:LW7/d$c;

.field public static final enum CHROMECAST_ON_CANT_PLAY_GENERAL:LW7/d$c;

.field public static final enum CHROMECAST_ON_CANT_PLAY_LIVE_RADIO:LW7/d$c;

.field public static final enum CHROMECAST_ON_CANT_PLAY_MUSIC_VIDEOS:LW7/d$c;

.field public static final enum FAVORITE:LW7/d$c;

.field public static final enum PLAY_NEXT:LW7/d$c;

.field public static final enum PROFILE_BLOCK:LW7/d$c;

.field public static final enum PROFILE_FOLLOW:LW7/d$c;

.field public static final enum PROFILE_FOLLOW_REQUESTCANCEL:LW7/d$c;

.field public static final enum PROFILE_FOLLOW_REQUESTED:LW7/d$c;

.field public static final enum PROFILE_REMOVE:LW7/d$c;

.field public static final enum PROFILE_UNBLOCK:LW7/d$c;

.field public static final enum PROFILE_UNFOLLOW:LW7/d$c;

.field public static final enum REPEAT_UNAVAILABLE:LW7/d$c;

.field public static final enum SHUFFLE_UNAVAILABLE:LW7/d$c;

.field public static final enum SLEEPTIMER_CONTAINER_SET:LW7/d$c;

.field public static final enum SLEEPTIMER_ENDED:LW7/d$c;

.field public static final enum SLEEPTIMER_END_OF_ALBUM:LW7/d$c;

.field public static final enum SLEEPTIMER_END_OF_EPISODE:LW7/d$c;

.field public static final enum SLEEPTIMER_END_OF_PLAYLIST:LW7/d$c;

.field public static final enum SLEEPTIMER_END_OF_SHOW:LW7/d$c;

.field public static final enum SLEEPTIMER_END_OF_SONG:LW7/d$c;

.field public static final enum SLEEPTIMER_SET:LW7/d$c;

.field public static final enum SUGGEST_LESS:LW7/d$c;

.field public static final enum UNDO_FAVORITE:LW7/d$c;


# instance fields
.field private icon:I

.field private string:I


# direct methods
.method static constructor <clinit>()V
    .locals 35

    .line 1
    new-instance v1, LW7/d$c;

    .line 2
    .line 3
    const v0, 0x7f140b84

    .line 4
    .line 5
    .line 6
    const v2, 0x7f0804d2

    .line 7
    .line 8
    .line 9
    const-string v3, "PLAY_NEXT"

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-direct {v1, v4, v0, v3, v2}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 13
    .line 14
    .line 15
    sput-object v1, LW7/d$c;->PLAY_NEXT:LW7/d$c;

    .line 16
    .line 17
    new-instance v2, LW7/d$c;

    .line 18
    .line 19
    const-string v0, "ADDED_TO_QUEUE"

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    const v4, 0x7f140a38

    .line 23
    .line 24
    .line 25
    const v5, 0x7f0804c8

    .line 26
    .line 27
    .line 28
    invoke-direct {v2, v3, v4, v0, v5}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 29
    .line 30
    .line 31
    sput-object v2, LW7/d$c;->ADDED_TO_QUEUE:LW7/d$c;

    .line 32
    .line 33
    new-instance v3, LW7/d$c;

    .line 34
    .line 35
    const v0, 0x7f140a4c

    .line 36
    .line 37
    .line 38
    const v4, 0x7f08082d

    .line 39
    .line 40
    .line 41
    const-string v6, "FAVORITE"

    .line 42
    .line 43
    const/4 v7, 0x2

    .line 44
    invoke-direct {v3, v7, v0, v6, v4}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    sput-object v3, LW7/d$c;->FAVORITE:LW7/d$c;

    .line 48
    .line 49
    new-instance v4, LW7/d$c;

    .line 50
    .line 51
    const v0, 0x7f140a6b

    .line 52
    .line 53
    .line 54
    const v6, 0x7f08082f

    .line 55
    .line 56
    .line 57
    const-string v7, "UNDO_FAVORITE"

    .line 58
    .line 59
    const/4 v8, 0x3

    .line 60
    invoke-direct {v4, v8, v0, v7, v6}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 61
    .line 62
    .line 63
    sput-object v4, LW7/d$c;->UNDO_FAVORITE:LW7/d$c;

    .line 64
    .line 65
    new-instance v0, LW7/d$c;

    .line 66
    .line 67
    const v6, 0x7f140a6a

    .line 68
    .line 69
    .line 70
    const v7, 0x7f080313

    .line 71
    .line 72
    .line 73
    const-string v8, "SUGGEST_LESS"

    .line 74
    .line 75
    const/4 v9, 0x4

    .line 76
    invoke-direct {v0, v9, v6, v8, v7}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    sput-object v0, LW7/d$c;->SUGGEST_LESS:LW7/d$c;

    .line 80
    .line 81
    new-instance v6, LW7/d$c;

    .line 82
    .line 83
    const-string v7, "ADD_TO_LIBRARY"

    .line 84
    .line 85
    const/4 v8, 0x5

    .line 86
    const v9, 0x7f140a40

    .line 87
    .line 88
    .line 89
    const v10, 0x7f080308

    .line 90
    .line 91
    .line 92
    invoke-direct {v6, v8, v9, v7, v10}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 93
    .line 94
    .line 95
    sput-object v6, LW7/d$c;->ADD_TO_LIBRARY:LW7/d$c;

    .line 96
    .line 97
    new-instance v7, LW7/d$c;

    .line 98
    .line 99
    const/4 v8, 0x6

    .line 100
    const v9, 0x7f140a47

    .line 101
    .line 102
    .line 103
    const-string v11, "ADD_TO_PLAYLIST"

    .line 104
    .line 105
    invoke-direct {v7, v8, v9, v11, v5}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 106
    .line 107
    .line 108
    sput-object v7, LW7/d$c;->ADD_TO_PLAYLIST:LW7/d$c;

    .line 109
    .line 110
    new-instance v8, LW7/d$c;

    .line 111
    .line 112
    const/4 v9, 0x7

    .line 113
    const v11, 0x7f12002e

    .line 114
    .line 115
    .line 116
    const-string v12, "ADD_TO_PLAYLIST_SONGS"

    .line 117
    .line 118
    invoke-direct {v8, v9, v11, v12, v5}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 119
    .line 120
    .line 121
    sput-object v8, LW7/d$c;->ADD_TO_PLAYLIST_SONGS:LW7/d$c;

    .line 122
    .line 123
    new-instance v9, LW7/d$c;

    .line 124
    .line 125
    const/16 v5, 0x8

    .line 126
    .line 127
    const v11, 0x7f140a64

    .line 128
    .line 129
    .line 130
    const-string v12, "PROFILE_FOLLOW"

    .line 131
    .line 132
    invoke-direct {v9, v5, v11, v12, v10}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 133
    .line 134
    .line 135
    sput-object v9, LW7/d$c;->PROFILE_FOLLOW:LW7/d$c;

    .line 136
    .line 137
    new-instance v5, LW7/d$c;

    .line 138
    .line 139
    const/16 v11, 0x9

    .line 140
    .line 141
    const v12, 0x7f140a69

    .line 142
    .line 143
    .line 144
    const-string v13, "PROFILE_UNFOLLOW"

    .line 145
    .line 146
    invoke-direct {v5, v11, v12, v13, v10}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 147
    .line 148
    .line 149
    sput-object v5, LW7/d$c;->PROFILE_UNFOLLOW:LW7/d$c;

    .line 150
    .line 151
    new-instance v11, LW7/d$c;

    .line 152
    .line 153
    const/16 v12, 0xa

    .line 154
    .line 155
    const v13, 0x7f140a65

    .line 156
    .line 157
    .line 158
    const-string v14, "PROFILE_FOLLOW_REQUESTED"

    .line 159
    .line 160
    invoke-direct {v11, v12, v13, v14, v10}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 161
    .line 162
    .line 163
    sput-object v11, LW7/d$c;->PROFILE_FOLLOW_REQUESTED:LW7/d$c;

    .line 164
    .line 165
    new-instance v12, LW7/d$c;

    .line 166
    .line 167
    const/16 v13, 0xb

    .line 168
    .line 169
    const v14, 0x7f140a66

    .line 170
    .line 171
    .line 172
    const-string v15, "PROFILE_FOLLOW_REQUESTCANCEL"

    .line 173
    .line 174
    invoke-direct {v12, v13, v14, v15, v10}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 175
    .line 176
    .line 177
    sput-object v12, LW7/d$c;->PROFILE_FOLLOW_REQUESTCANCEL:LW7/d$c;

    .line 178
    .line 179
    new-instance v13, LW7/d$c;

    .line 180
    .line 181
    const/16 v14, 0xc

    .line 182
    .line 183
    const v15, 0x7f140a63

    .line 184
    .line 185
    .line 186
    move-object/from16 v16, v0

    .line 187
    .line 188
    const-string v0, "PROFILE_BLOCK"

    .line 189
    .line 190
    invoke-direct {v13, v14, v15, v0, v10}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 191
    .line 192
    .line 193
    sput-object v13, LW7/d$c;->PROFILE_BLOCK:LW7/d$c;

    .line 194
    .line 195
    new-instance v14, LW7/d$c;

    .line 196
    .line 197
    const/16 v0, 0xd

    .line 198
    .line 199
    const v15, 0x7f140a67

    .line 200
    .line 201
    .line 202
    move-object/from16 v17, v1

    .line 203
    .line 204
    const-string v1, "PROFILE_REMOVE"

    .line 205
    .line 206
    invoke-direct {v14, v0, v15, v1, v10}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 207
    .line 208
    .line 209
    sput-object v14, LW7/d$c;->PROFILE_REMOVE:LW7/d$c;

    .line 210
    .line 211
    new-instance v15, LW7/d$c;

    .line 212
    .line 213
    const/16 v0, 0xe

    .line 214
    .line 215
    const v1, 0x7f140a68

    .line 216
    .line 217
    .line 218
    move-object/from16 v18, v2

    .line 219
    .line 220
    const-string v2, "PROFILE_UNBLOCK"

    .line 221
    .line 222
    invoke-direct {v15, v0, v1, v2, v10}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 223
    .line 224
    .line 225
    sput-object v15, LW7/d$c;->PROFILE_UNBLOCK:LW7/d$c;

    .line 226
    .line 227
    new-instance v0, LW7/d$c;

    .line 228
    .line 229
    const-string v1, "CHROMECAST_CANT_PLAY_GENERAL"

    .line 230
    .line 231
    const/16 v2, 0xf

    .line 232
    .line 233
    const v10, 0x7f1402f3

    .line 234
    .line 235
    .line 236
    move-object/from16 v20, v3

    .line 237
    .line 238
    const v3, 0x7f0805fb

    .line 239
    .line 240
    .line 241
    invoke-direct {v0, v2, v10, v1, v3}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 242
    .line 243
    .line 244
    sput-object v0, LW7/d$c;->CHROMECAST_CANT_PLAY_GENERAL:LW7/d$c;

    .line 245
    .line 246
    new-instance v1, LW7/d$c;

    .line 247
    .line 248
    const-string v2, "CHROMECAST_ON_CANT_PLAY_GENERAL"

    .line 249
    .line 250
    const/16 v3, 0x10

    .line 251
    .line 252
    move-object/from16 v22, v0

    .line 253
    .line 254
    const v0, 0x7f0805fc

    .line 255
    .line 256
    .line 257
    invoke-direct {v1, v3, v10, v2, v0}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 258
    .line 259
    .line 260
    sput-object v1, LW7/d$c;->CHROMECAST_ON_CANT_PLAY_GENERAL:LW7/d$c;

    .line 261
    .line 262
    new-instance v2, LW7/d$c;

    .line 263
    .line 264
    const-string v3, "CHROMECAST_CANT_PLAY_MUSIC_VIDEOS"

    .line 265
    .line 266
    const/16 v10, 0x11

    .line 267
    .line 268
    const v0, 0x7f1402f5

    .line 269
    .line 270
    .line 271
    move-object/from16 v24, v1

    .line 272
    .line 273
    const v1, 0x7f0805fb

    .line 274
    .line 275
    .line 276
    invoke-direct {v2, v10, v0, v3, v1}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 277
    .line 278
    .line 279
    sput-object v2, LW7/d$c;->CHROMECAST_CANT_PLAY_MUSIC_VIDEOS:LW7/d$c;

    .line 280
    .line 281
    new-instance v3, LW7/d$c;

    .line 282
    .line 283
    const-string v10, "CHROMECAST_ON_CANT_PLAY_MUSIC_VIDEOS"

    .line 284
    .line 285
    const/16 v1, 0x12

    .line 286
    .line 287
    move-object/from16 v25, v2

    .line 288
    .line 289
    const v2, 0x7f0805fc

    .line 290
    .line 291
    .line 292
    invoke-direct {v3, v1, v0, v10, v2}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 293
    .line 294
    .line 295
    sput-object v3, LW7/d$c;->CHROMECAST_ON_CANT_PLAY_MUSIC_VIDEOS:LW7/d$c;

    .line 296
    .line 297
    new-instance v0, LW7/d$c;

    .line 298
    .line 299
    const-string v1, "CHROMECAST_CANT_PLAY_LIVE_RADIO"

    .line 300
    .line 301
    const/16 v10, 0x13

    .line 302
    .line 303
    const v2, 0x7f1402f4

    .line 304
    .line 305
    .line 306
    move-object/from16 v26, v3

    .line 307
    .line 308
    const v3, 0x7f0805fb

    .line 309
    .line 310
    .line 311
    invoke-direct {v0, v10, v2, v1, v3}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 312
    .line 313
    .line 314
    sput-object v0, LW7/d$c;->CHROMECAST_CANT_PLAY_LIVE_RADIO:LW7/d$c;

    .line 315
    .line 316
    new-instance v1, LW7/d$c;

    .line 317
    .line 318
    const-string v3, "CHROMECAST_ON_CANT_PLAY_LIVE_RADIO"

    .line 319
    .line 320
    const/16 v10, 0x14

    .line 321
    .line 322
    move-object/from16 v21, v0

    .line 323
    .line 324
    const v0, 0x7f0805fc

    .line 325
    .line 326
    .line 327
    invoke-direct {v1, v10, v2, v3, v0}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 328
    .line 329
    .line 330
    sput-object v1, LW7/d$c;->CHROMECAST_ON_CANT_PLAY_LIVE_RADIO:LW7/d$c;

    .line 331
    .line 332
    new-instance v0, LW7/d$c;

    .line 333
    .line 334
    const/16 v2, 0x15

    .line 335
    .line 336
    const v3, 0x7f140a31

    .line 337
    .line 338
    .line 339
    const-string v10, "SLEEPTIMER_SET"

    .line 340
    .line 341
    move-object/from16 v23, v1

    .line 342
    .line 343
    const v1, 0x7f080308

    .line 344
    .line 345
    .line 346
    invoke-direct {v0, v2, v3, v10, v1}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 347
    .line 348
    .line 349
    sput-object v0, LW7/d$c;->SLEEPTIMER_SET:LW7/d$c;

    .line 350
    .line 351
    new-instance v2, LW7/d$c;

    .line 352
    .line 353
    const/16 v3, 0x16

    .line 354
    .line 355
    const v10, 0x7f140a2b

    .line 356
    .line 357
    .line 358
    move-object/from16 v19, v0

    .line 359
    .line 360
    const-string v0, "SLEEPTIMER_END_OF_SHOW"

    .line 361
    .line 362
    invoke-direct {v2, v3, v10, v0, v1}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 363
    .line 364
    .line 365
    sput-object v2, LW7/d$c;->SLEEPTIMER_END_OF_SHOW:LW7/d$c;

    .line 366
    .line 367
    new-instance v0, LW7/d$c;

    .line 368
    .line 369
    const/16 v3, 0x17

    .line 370
    .line 371
    const v10, 0x7f140a2c

    .line 372
    .line 373
    .line 374
    move-object/from16 v27, v2

    .line 375
    .line 376
    const-string v2, "SLEEPTIMER_END_OF_SONG"

    .line 377
    .line 378
    invoke-direct {v0, v3, v10, v2, v1}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 379
    .line 380
    .line 381
    sput-object v0, LW7/d$c;->SLEEPTIMER_END_OF_SONG:LW7/d$c;

    .line 382
    .line 383
    new-instance v2, LW7/d$c;

    .line 384
    .line 385
    const/16 v3, 0x18

    .line 386
    .line 387
    const v10, 0x7f140a27

    .line 388
    .line 389
    .line 390
    move-object/from16 v28, v0

    .line 391
    .line 392
    const-string v0, "SLEEPTIMER_END_OF_ALBUM"

    .line 393
    .line 394
    invoke-direct {v2, v3, v10, v0, v1}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 395
    .line 396
    .line 397
    sput-object v2, LW7/d$c;->SLEEPTIMER_END_OF_ALBUM:LW7/d$c;

    .line 398
    .line 399
    new-instance v0, LW7/d$c;

    .line 400
    .line 401
    const/16 v3, 0x19

    .line 402
    .line 403
    const v10, 0x7f140a2a

    .line 404
    .line 405
    .line 406
    move-object/from16 v29, v2

    .line 407
    .line 408
    const-string v2, "SLEEPTIMER_END_OF_PLAYLIST"

    .line 409
    .line 410
    invoke-direct {v0, v3, v10, v2, v1}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 411
    .line 412
    .line 413
    sput-object v0, LW7/d$c;->SLEEPTIMER_END_OF_PLAYLIST:LW7/d$c;

    .line 414
    .line 415
    new-instance v2, LW7/d$c;

    .line 416
    .line 417
    const/16 v3, 0x1a

    .line 418
    .line 419
    const v10, 0x7f140a29

    .line 420
    .line 421
    .line 422
    move-object/from16 v30, v0

    .line 423
    .line 424
    const-string v0, "SLEEPTIMER_END_OF_EPISODE"

    .line 425
    .line 426
    invoke-direct {v2, v3, v10, v0, v1}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 427
    .line 428
    .line 429
    sput-object v2, LW7/d$c;->SLEEPTIMER_END_OF_EPISODE:LW7/d$c;

    .line 430
    .line 431
    new-instance v0, LW7/d$c;

    .line 432
    .line 433
    const/16 v3, 0x1b

    .line 434
    .line 435
    const v10, 0x7f140a28

    .line 436
    .line 437
    .line 438
    move-object/from16 v31, v2

    .line 439
    .line 440
    const-string v2, "SLEEPTIMER_CONTAINER_SET"

    .line 441
    .line 442
    invoke-direct {v0, v3, v10, v2, v1}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 443
    .line 444
    .line 445
    sput-object v0, LW7/d$c;->SLEEPTIMER_CONTAINER_SET:LW7/d$c;

    .line 446
    .line 447
    new-instance v2, LW7/d$c;

    .line 448
    .line 449
    const/16 v3, 0x1c

    .line 450
    .line 451
    const v10, 0x7f140a2d

    .line 452
    .line 453
    .line 454
    move-object/from16 v32, v0

    .line 455
    .line 456
    const-string v0, "SLEEPTIMER_ENDED"

    .line 457
    .line 458
    invoke-direct {v2, v3, v10, v0, v1}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 459
    .line 460
    .line 461
    sput-object v2, LW7/d$c;->SLEEPTIMER_ENDED:LW7/d$c;

    .line 462
    .line 463
    new-instance v0, LW7/d$c;

    .line 464
    .line 465
    const v1, 0x7f140a12

    .line 466
    .line 467
    .line 468
    const v3, 0x7f080773

    .line 469
    .line 470
    .line 471
    const-string v10, "SHUFFLE_UNAVAILABLE"

    .line 472
    .line 473
    move-object/from16 v33, v2

    .line 474
    .line 475
    const/16 v2, 0x1d

    .line 476
    .line 477
    invoke-direct {v0, v2, v1, v10, v3}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 478
    .line 479
    .line 480
    sput-object v0, LW7/d$c;->SHUFFLE_UNAVAILABLE:LW7/d$c;

    .line 481
    .line 482
    new-instance v1, LW7/d$c;

    .line 483
    .line 484
    const v2, 0x7f140889

    .line 485
    .line 486
    .line 487
    const v3, 0x7f080771

    .line 488
    .line 489
    .line 490
    const-string v10, "REPEAT_UNAVAILABLE"

    .line 491
    .line 492
    move-object/from16 v34, v0

    .line 493
    .line 494
    const/16 v0, 0x1e

    .line 495
    .line 496
    invoke-direct {v1, v0, v2, v10, v3}, LW7/d$c;-><init>(IILjava/lang/String;I)V

    .line 497
    .line 498
    .line 499
    sput-object v1, LW7/d$c;->REPEAT_UNAVAILABLE:LW7/d$c;

    .line 500
    .line 501
    move-object v10, v5

    .line 502
    move-object/from16 v5, v16

    .line 503
    .line 504
    move-object/from16 v2, v18

    .line 505
    .line 506
    move-object/from16 v3, v20

    .line 507
    .line 508
    move-object/from16 v20, v21

    .line 509
    .line 510
    move-object/from16 v16, v22

    .line 511
    .line 512
    move-object/from16 v21, v23

    .line 513
    .line 514
    move-object/from16 v18, v25

    .line 515
    .line 516
    move-object/from16 v23, v27

    .line 517
    .line 518
    move-object/from16 v25, v29

    .line 519
    .line 520
    move-object/from16 v27, v31

    .line 521
    .line 522
    move-object/from16 v29, v33

    .line 523
    .line 524
    move-object/from16 v31, v1

    .line 525
    .line 526
    move-object/from16 v1, v17

    .line 527
    .line 528
    move-object/from16 v22, v19

    .line 529
    .line 530
    move-object/from16 v17, v24

    .line 531
    .line 532
    move-object/from16 v19, v26

    .line 533
    .line 534
    move-object/from16 v24, v28

    .line 535
    .line 536
    move-object/from16 v26, v30

    .line 537
    .line 538
    move-object/from16 v28, v32

    .line 539
    .line 540
    move-object/from16 v30, v34

    .line 541
    .line 542
    filled-new-array/range {v1 .. v31}, [LW7/d$c;

    .line 543
    .line 544
    .line 545
    move-result-object v0

    .line 546
    sput-object v0, LW7/d$c;->$VALUES:[LW7/d$c;

    .line 547
    .line 548
    return-void
.end method

.method public constructor <init>(IILjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p3, p1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p2, p0, LW7/d$c;->string:I

    .line 5
    .line 6
    iput p4, p0, LW7/d$c;->icon:I

    .line 7
    .line 8
    return-void
.end method

.method public static bridge synthetic a(LW7/d$c;)I
    .locals 0

    .line 1
    iget p0, p0, LW7/d$c;->icon:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic e(LW7/d$c;)I
    .locals 0

    .line 1
    iget p0, p0, LW7/d$c;->string:I

    .line 2
    .line 3
    return p0
.end method

.method public static valueOf(Ljava/lang/String;)LW7/d$c;
    .locals 1

    .line 1
    const-class v0, LW7/d$c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LW7/d$c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LW7/d$c;
    .locals 1

    .line 1
    sget-object v0, LW7/d$c;->$VALUES:[LW7/d$c;

    .line 2
    .line 3
    invoke-virtual {v0}, [LW7/d$c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LW7/d$c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final g(ILjava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p2, :cond_2

    .line 2
    .line 3
    :try_start_0
    sget-object v0, LW7/d$c;->ADD_TO_PLAYLIST_SONGS:LW7/d$c;

    .line 4
    .line 5
    if-ne p0, v0, :cond_2

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    if-ne p1, p0, :cond_0

    .line 9
    .line 10
    sget-object p0, LW7/d;->a:Landroid/content/Context;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const p2, 0x7f140a48

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p2, p1}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    const/4 p0, 0x2

    .line 29
    if-ne p1, p0, :cond_1

    .line 30
    .line 31
    sget-object p0, LW7/d;->a:Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const p2, 0x7f140a49

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p2, p1}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_1
    sget-object p0, LW7/d;->a:Landroid/content/Context;

    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    filled-new-array {v0, p2}, [Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    const v0, 0x7f12002e

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v0, p1, p2}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0

    .line 71
    :cond_2
    if-eqz p2, :cond_3

    .line 72
    .line 73
    sget-object p1, LW7/d;->a:Landroid/content/Context;

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    iget p0, p0, LW7/d$c;->string:I

    .line 80
    .line 81
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    invoke-virtual {p1, p0, p2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0

    .line 90
    :cond_3
    sget-object p1, LW7/d;->a:Landroid/content/Context;

    .line 91
    .line 92
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    iget p0, p0, LW7/d$c;->string:I

    .line 97
    .line 98
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 102
    return-object p0

    .line 103
    :catch_0
    const/4 p0, 0x0

    .line 104
    return-object p0
.end method
