.class public final Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography$Companion;",
        "",
        "<init>",
        "()V",
        "LD1/f;",
        "fontFamily",
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;",
        "default",
        "(LD1/f;)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;",
        "AMSUIKit_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography$Companion;-><init>()V

    return-void
.end method

.method public static synthetic default$default(Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography$Companion;LD1/f;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography$Companion;->default(LD1/f;)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final default(LD1/f;)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;
    .locals 43

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    invoke-static {v1}, LO1/q;->k(I)J

    .line 6
    .line 7
    .line 8
    move-result-wide v5

    .line 9
    const/16 v18, 0x29

    .line 10
    .line 11
    invoke-static/range {v18 .. v18}, LO1/q;->k(I)J

    .line 12
    .line 13
    .line 14
    move-result-wide v15

    .line 15
    new-instance v2, Lz1/X;

    .line 16
    .line 17
    const/4 v13, 0x0

    .line 18
    const/4 v14, 0x0

    .line 19
    const-wide/16 v3, 0x0

    .line 20
    .line 21
    const/4 v7, 0x0

    .line 22
    const/4 v8, 0x0

    .line 23
    const/4 v10, 0x0

    .line 24
    const-wide/16 v11, 0x0

    .line 25
    .line 26
    const v17, 0xfdffdd

    .line 27
    .line 28
    .line 29
    move-object/from16 v9, p1

    .line 30
    .line 31
    invoke-direct/range {v2 .. v17}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 32
    .line 33
    .line 34
    const/16 v3, 0x1c

    .line 35
    .line 36
    invoke-static {v3}, LO1/q;->k(I)J

    .line 37
    .line 38
    .line 39
    move-result-wide v22

    .line 40
    invoke-static/range {v18 .. v18}, LO1/q;->k(I)J

    .line 41
    .line 42
    .line 43
    move-result-wide v32

    .line 44
    new-instance v19, Lz1/X;

    .line 45
    .line 46
    const/16 v30, 0x0

    .line 47
    .line 48
    const/16 v31, 0x0

    .line 49
    .line 50
    const-wide/16 v20, 0x0

    .line 51
    .line 52
    const/16 v24, 0x0

    .line 53
    .line 54
    const/16 v25, 0x0

    .line 55
    .line 56
    const/16 v27, 0x0

    .line 57
    .line 58
    const-wide/16 v28, 0x0

    .line 59
    .line 60
    const v34, 0xfdffdd

    .line 61
    .line 62
    .line 63
    move-object/from16 v26, p1

    .line 64
    .line 65
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 66
    .line 67
    .line 68
    move v4, v1

    .line 69
    move-object v1, v2

    .line 70
    move-object/from16 v2, v19

    .line 71
    .line 72
    const/16 v5, 0x16

    .line 73
    .line 74
    invoke-static {v5}, LO1/q;->k(I)J

    .line 75
    .line 76
    .line 77
    move-result-wide v22

    .line 78
    invoke-static {v3}, LO1/q;->k(I)J

    .line 79
    .line 80
    .line 81
    move-result-wide v32

    .line 82
    new-instance v19, Lz1/X;

    .line 83
    .line 84
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 85
    .line 86
    .line 87
    move v6, v3

    .line 88
    move-object/from16 v3, v19

    .line 89
    .line 90
    const/16 v7, 0x14

    .line 91
    .line 92
    invoke-static {v7}, LO1/q;->k(I)J

    .line 93
    .line 94
    .line 95
    move-result-wide v22

    .line 96
    const/16 v8, 0x18

    .line 97
    .line 98
    invoke-static {v8}, LO1/q;->k(I)J

    .line 99
    .line 100
    .line 101
    move-result-wide v32

    .line 102
    new-instance v19, Lz1/X;

    .line 103
    .line 104
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 105
    .line 106
    .line 107
    move v9, v4

    .line 108
    move-object/from16 v4, v19

    .line 109
    .line 110
    const/16 v10, 0x11

    .line 111
    .line 112
    invoke-static {v10}, LO1/q;->k(I)J

    .line 113
    .line 114
    .line 115
    move-result-wide v22

    .line 116
    invoke-static {v5}, LO1/q;->k(I)J

    .line 117
    .line 118
    .line 119
    move-result-wide v32

    .line 120
    new-instance v19, Lz1/X;

    .line 121
    .line 122
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 123
    .line 124
    .line 125
    move v11, v5

    .line 126
    move-object/from16 v5, v19

    .line 127
    .line 128
    invoke-static {v10}, LO1/q;->k(I)J

    .line 129
    .line 130
    .line 131
    move-result-wide v22

    .line 132
    invoke-static {v11}, LO1/q;->k(I)J

    .line 133
    .line 134
    .line 135
    move-result-wide v32

    .line 136
    new-instance v19, Lz1/X;

    .line 137
    .line 138
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 139
    .line 140
    .line 141
    move v12, v6

    .line 142
    move-object/from16 v6, v19

    .line 143
    .line 144
    const/16 v13, 0x10

    .line 145
    .line 146
    invoke-static {v13}, LO1/q;->k(I)J

    .line 147
    .line 148
    .line 149
    move-result-wide v22

    .line 150
    const/16 v14, 0x15

    .line 151
    .line 152
    invoke-static {v14}, LO1/q;->k(I)J

    .line 153
    .line 154
    .line 155
    move-result-wide v32

    .line 156
    new-instance v19, Lz1/X;

    .line 157
    .line 158
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 159
    .line 160
    .line 161
    move v15, v7

    .line 162
    move-object/from16 v7, v19

    .line 163
    .line 164
    const/16 v16, 0xf

    .line 165
    .line 166
    invoke-static/range {v16 .. v16}, LO1/q;->k(I)J

    .line 167
    .line 168
    .line 169
    move-result-wide v22

    .line 170
    invoke-static {v15}, LO1/q;->k(I)J

    .line 171
    .line 172
    .line 173
    move-result-wide v32

    .line 174
    new-instance v19, Lz1/X;

    .line 175
    .line 176
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 177
    .line 178
    .line 179
    move/from16 v17, v8

    .line 180
    .line 181
    move-object/from16 v8, v19

    .line 182
    .line 183
    const/16 v35, 0xd

    .line 184
    .line 185
    invoke-static/range {v35 .. v35}, LO1/q;->k(I)J

    .line 186
    .line 187
    .line 188
    move-result-wide v22

    .line 189
    const/16 v36, 0x12

    .line 190
    .line 191
    invoke-static/range {v36 .. v36}, LO1/q;->k(I)J

    .line 192
    .line 193
    .line 194
    move-result-wide v32

    .line 195
    new-instance v19, Lz1/X;

    .line 196
    .line 197
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 198
    .line 199
    .line 200
    move/from16 v37, v9

    .line 201
    .line 202
    move-object/from16 v9, v19

    .line 203
    .line 204
    const/16 v38, 0xc

    .line 205
    .line 206
    invoke-static/range {v38 .. v38}, LO1/q;->k(I)J

    .line 207
    .line 208
    .line 209
    move-result-wide v22

    .line 210
    invoke-static {v13}, LO1/q;->k(I)J

    .line 211
    .line 212
    .line 213
    move-result-wide v32

    .line 214
    new-instance v19, Lz1/X;

    .line 215
    .line 216
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 217
    .line 218
    .line 219
    move/from16 v39, v10

    .line 220
    .line 221
    move-object/from16 v10, v19

    .line 222
    .line 223
    const/16 v40, 0xb

    .line 224
    .line 225
    invoke-static/range {v40 .. v40}, LO1/q;->k(I)J

    .line 226
    .line 227
    .line 228
    move-result-wide v22

    .line 229
    invoke-static/range {v35 .. v35}, LO1/q;->k(I)J

    .line 230
    .line 231
    .line 232
    move-result-wide v32

    .line 233
    new-instance v19, Lz1/X;

    .line 234
    .line 235
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 236
    .line 237
    .line 238
    move/from16 v41, v11

    .line 239
    .line 240
    move-object/from16 v11, v19

    .line 241
    .line 242
    invoke-static/range {v37 .. v37}, LO1/q;->k(I)J

    .line 243
    .line 244
    .line 245
    move-result-wide v22

    .line 246
    invoke-static/range {v18 .. v18}, LO1/q;->k(I)J

    .line 247
    .line 248
    .line 249
    move-result-wide v32

    .line 250
    new-instance v19, Lz1/X;

    .line 251
    .line 252
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 253
    .line 254
    .line 255
    move/from16 v18, v12

    .line 256
    .line 257
    move-object/from16 v12, v19

    .line 258
    .line 259
    invoke-static/range {v18 .. v18}, LO1/q;->k(I)J

    .line 260
    .line 261
    .line 262
    move-result-wide v22

    .line 263
    invoke-static/range {v37 .. v37}, LO1/q;->k(I)J

    .line 264
    .line 265
    .line 266
    move-result-wide v32

    .line 267
    new-instance v19, Lz1/X;

    .line 268
    .line 269
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 270
    .line 271
    .line 272
    move/from16 v37, v13

    .line 273
    .line 274
    move-object/from16 v13, v19

    .line 275
    .line 276
    invoke-static/range {v41 .. v41}, LO1/q;->k(I)J

    .line 277
    .line 278
    .line 279
    move-result-wide v22

    .line 280
    invoke-static/range {v18 .. v18}, LO1/q;->k(I)J

    .line 281
    .line 282
    .line 283
    move-result-wide v32

    .line 284
    new-instance v19, Lz1/X;

    .line 285
    .line 286
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 287
    .line 288
    .line 289
    move/from16 v18, v14

    .line 290
    .line 291
    move-object/from16 v14, v19

    .line 292
    .line 293
    invoke-static {v15}, LO1/q;->k(I)J

    .line 294
    .line 295
    .line 296
    move-result-wide v22

    .line 297
    invoke-static/range {v17 .. v17}, LO1/q;->k(I)J

    .line 298
    .line 299
    .line 300
    move-result-wide v32

    .line 301
    new-instance v19, Lz1/X;

    .line 302
    .line 303
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 304
    .line 305
    .line 306
    move/from16 v17, v15

    .line 307
    .line 308
    move-object/from16 v15, v19

    .line 309
    .line 310
    invoke-static/range {v39 .. v39}, LO1/q;->k(I)J

    .line 311
    .line 312
    .line 313
    move-result-wide v22

    .line 314
    invoke-static/range {v41 .. v41}, LO1/q;->k(I)J

    .line 315
    .line 316
    .line 317
    move-result-wide v32

    .line 318
    new-instance v19, Lz1/X;

    .line 319
    .line 320
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 321
    .line 322
    .line 323
    move/from16 v42, v16

    .line 324
    .line 325
    move-object/from16 v16, v19

    .line 326
    .line 327
    invoke-static/range {v39 .. v39}, LO1/q;->k(I)J

    .line 328
    .line 329
    .line 330
    move-result-wide v22

    .line 331
    invoke-static/range {v41 .. v41}, LO1/q;->k(I)J

    .line 332
    .line 333
    .line 334
    move-result-wide v32

    .line 335
    new-instance v19, Lz1/X;

    .line 336
    .line 337
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 338
    .line 339
    .line 340
    move/from16 v39, v17

    .line 341
    .line 342
    move-object/from16 v17, v19

    .line 343
    .line 344
    invoke-static/range {v37 .. v37}, LO1/q;->k(I)J

    .line 345
    .line 346
    .line 347
    move-result-wide v22

    .line 348
    invoke-static/range {v18 .. v18}, LO1/q;->k(I)J

    .line 349
    .line 350
    .line 351
    move-result-wide v32

    .line 352
    new-instance v18, Lz1/X;

    .line 353
    .line 354
    move-object/from16 v19, v18

    .line 355
    .line 356
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 357
    .line 358
    .line 359
    invoke-static/range {v42 .. v42}, LO1/q;->k(I)J

    .line 360
    .line 361
    .line 362
    move-result-wide v22

    .line 363
    invoke-static/range {v39 .. v39}, LO1/q;->k(I)J

    .line 364
    .line 365
    .line 366
    move-result-wide v32

    .line 367
    new-instance v19, Lz1/X;

    .line 368
    .line 369
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 370
    .line 371
    .line 372
    move-object/from16 v39, v19

    .line 373
    .line 374
    invoke-static/range {v35 .. v35}, LO1/q;->k(I)J

    .line 375
    .line 376
    .line 377
    move-result-wide v22

    .line 378
    invoke-static/range {v36 .. v36}, LO1/q;->k(I)J

    .line 379
    .line 380
    .line 381
    move-result-wide v32

    .line 382
    new-instance v19, Lz1/X;

    .line 383
    .line 384
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 385
    .line 386
    .line 387
    move-object/from16 v36, v19

    .line 388
    .line 389
    invoke-static/range {v38 .. v38}, LO1/q;->k(I)J

    .line 390
    .line 391
    .line 392
    move-result-wide v22

    .line 393
    invoke-static/range {v37 .. v37}, LO1/q;->k(I)J

    .line 394
    .line 395
    .line 396
    move-result-wide v32

    .line 397
    new-instance v19, Lz1/X;

    .line 398
    .line 399
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 400
    .line 401
    .line 402
    move-object/from16 v37, v19

    .line 403
    .line 404
    invoke-static/range {v40 .. v40}, LO1/q;->k(I)J

    .line 405
    .line 406
    .line 407
    move-result-wide v22

    .line 408
    invoke-static/range {v35 .. v35}, LO1/q;->k(I)J

    .line 409
    .line 410
    .line 411
    move-result-wide v32

    .line 412
    new-instance v19, Lz1/X;

    .line 413
    .line 414
    invoke-direct/range {v19 .. v34}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 415
    .line 416
    .line 417
    move-object/from16 v22, v19

    .line 418
    .line 419
    move-object/from16 v20, v36

    .line 420
    .line 421
    move-object/from16 v21, v37

    .line 422
    .line 423
    move-object/from16 v19, v39

    .line 424
    .line 425
    invoke-direct/range {v0 .. v22}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;-><init>(Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;)V

    .line 426
    .line 427
    .line 428
    return-object v0
.end method
