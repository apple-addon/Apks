.class public final LZ2/D0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/lang/Object;

.field public static final b:I

.field public static final c:I


# direct methods
.method static constructor <clinit>()V
    .locals 27

    .line 1
    sget-object v0, LZ2/G0;->Text:LZ2/G0;

    .line 2
    .line 3
    const v1, 0x7f0d0341

    .line 4
    .line 5
    .line 6
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    new-instance v2, Lkotlin/Pair;

    .line 11
    .line 12
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    sget-object v0, LZ2/G0;->List:LZ2/G0;

    .line 16
    .line 17
    const v1, 0x7f0d0300

    .line 18
    .line 19
    .line 20
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v3, Lkotlin/Pair;

    .line 25
    .line 26
    invoke-direct {v3, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, LZ2/G0;->CheckBox:LZ2/G0;

    .line 30
    .line 31
    const v1, 0x7f0d0275

    .line 32
    .line 33
    .line 34
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    new-instance v4, Lkotlin/Pair;

    .line 39
    .line 40
    invoke-direct {v4, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    sget-object v0, LZ2/G0;->CheckBoxBackport:LZ2/G0;

    .line 44
    .line 45
    const v1, 0x7f0d0276

    .line 46
    .line 47
    .line 48
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    new-instance v5, Lkotlin/Pair;

    .line 53
    .line 54
    invoke-direct {v5, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    sget-object v0, LZ2/G0;->Button:LZ2/G0;

    .line 58
    .line 59
    const v1, 0x7f0d0269

    .line 60
    .line 61
    .line 62
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    new-instance v6, Lkotlin/Pair;

    .line 67
    .line 68
    invoke-direct {v6, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    sget-object v0, LZ2/G0;->Swtch:LZ2/G0;

    .line 72
    .line 73
    const v1, 0x7f0d0329

    .line 74
    .line 75
    .line 76
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    new-instance v7, Lkotlin/Pair;

    .line 81
    .line 82
    invoke-direct {v7, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    sget-object v0, LZ2/G0;->SwtchBackport:LZ2/G0;

    .line 86
    .line 87
    const v1, 0x7f0d032a

    .line 88
    .line 89
    .line 90
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    new-instance v8, Lkotlin/Pair;

    .line 95
    .line 96
    invoke-direct {v8, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    sget-object v0, LZ2/G0;->Frame:LZ2/G0;

    .line 100
    .line 101
    const v1, 0x7f0d029f

    .line 102
    .line 103
    .line 104
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    new-instance v9, Lkotlin/Pair;

    .line 109
    .line 110
    invoke-direct {v9, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    sget-object v0, LZ2/G0;->ImageCrop:LZ2/G0;

    .line 114
    .line 115
    const v1, 0x7f0d02ab

    .line 116
    .line 117
    .line 118
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    new-instance v10, Lkotlin/Pair;

    .line 123
    .line 124
    invoke-direct {v10, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    sget-object v0, LZ2/G0;->ImageCropDecorative:LZ2/G0;

    .line 128
    .line 129
    const v1, 0x7f0d02af

    .line 130
    .line 131
    .line 132
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    new-instance v11, Lkotlin/Pair;

    .line 137
    .line 138
    invoke-direct {v11, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    sget-object v0, LZ2/G0;->ImageFit:LZ2/G0;

    .line 142
    .line 143
    const v1, 0x7f0d02db

    .line 144
    .line 145
    .line 146
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    new-instance v12, Lkotlin/Pair;

    .line 151
    .line 152
    invoke-direct {v12, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    sget-object v0, LZ2/G0;->ImageFitDecorative:LZ2/G0;

    .line 156
    .line 157
    const v1, 0x7f0d02df

    .line 158
    .line 159
    .line 160
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    new-instance v13, Lkotlin/Pair;

    .line 165
    .line 166
    invoke-direct {v13, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    sget-object v0, LZ2/G0;->ImageFillBounds:LZ2/G0;

    .line 170
    .line 171
    const v1, 0x7f0d02c3

    .line 172
    .line 173
    .line 174
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    new-instance v14, Lkotlin/Pair;

    .line 179
    .line 180
    invoke-direct {v14, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    sget-object v0, LZ2/G0;->ImageFillBoundsDecorative:LZ2/G0;

    .line 184
    .line 185
    const v1, 0x7f0d02c7

    .line 186
    .line 187
    .line 188
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    new-instance v15, Lkotlin/Pair;

    .line 193
    .line 194
    invoke-direct {v15, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    sget-object v0, LZ2/G0;->LinearProgressIndicator:LZ2/G0;

    .line 198
    .line 199
    const v1, 0x7f0d02f4

    .line 200
    .line 201
    .line 202
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    move-object/from16 v16, v2

    .line 207
    .line 208
    new-instance v2, Lkotlin/Pair;

    .line 209
    .line 210
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    sget-object v0, LZ2/G0;->CircularProgressIndicator:LZ2/G0;

    .line 214
    .line 215
    const v1, 0x7f0d0290

    .line 216
    .line 217
    .line 218
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    move-object/from16 v17, v2

    .line 223
    .line 224
    new-instance v2, Lkotlin/Pair;

    .line 225
    .line 226
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    sget-object v0, LZ2/G0;->VerticalGridOneColumn:LZ2/G0;

    .line 230
    .line 231
    const v1, 0x7f0d0371

    .line 232
    .line 233
    .line 234
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    move-object/from16 v18, v2

    .line 239
    .line 240
    new-instance v2, Lkotlin/Pair;

    .line 241
    .line 242
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    sget-object v0, LZ2/G0;->VerticalGridTwoColumns:LZ2/G0;

    .line 246
    .line 247
    const v1, 0x7f0d0389

    .line 248
    .line 249
    .line 250
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    move-object/from16 v19, v2

    .line 255
    .line 256
    new-instance v2, Lkotlin/Pair;

    .line 257
    .line 258
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    sget-object v0, LZ2/G0;->VerticalGridThreeColumns:LZ2/G0;

    .line 262
    .line 263
    const v1, 0x7f0d037d

    .line 264
    .line 265
    .line 266
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    move-object/from16 v20, v2

    .line 271
    .line 272
    new-instance v2, Lkotlin/Pair;

    .line 273
    .line 274
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    sget-object v0, LZ2/G0;->VerticalGridFourColumns:LZ2/G0;

    .line 278
    .line 279
    const v1, 0x7f0d0365

    .line 280
    .line 281
    .line 282
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    move-object/from16 v21, v2

    .line 287
    .line 288
    new-instance v2, Lkotlin/Pair;

    .line 289
    .line 290
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    sget-object v0, LZ2/G0;->VerticalGridFiveColumns:LZ2/G0;

    .line 294
    .line 295
    const v1, 0x7f0d0359

    .line 296
    .line 297
    .line 298
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    move-object/from16 v22, v2

    .line 303
    .line 304
    new-instance v2, Lkotlin/Pair;

    .line 305
    .line 306
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 307
    .line 308
    .line 309
    sget-object v0, LZ2/G0;->VerticalGridAutoFit:LZ2/G0;

    .line 310
    .line 311
    const v1, 0x7f0d034d

    .line 312
    .line 313
    .line 314
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    move-object/from16 v23, v2

    .line 319
    .line 320
    new-instance v2, Lkotlin/Pair;

    .line 321
    .line 322
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    sget-object v0, LZ2/G0;->RadioButton:LZ2/G0;

    .line 326
    .line 327
    const v1, 0x7f0d030c

    .line 328
    .line 329
    .line 330
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    move-object/from16 v24, v2

    .line 335
    .line 336
    new-instance v2, Lkotlin/Pair;

    .line 337
    .line 338
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 339
    .line 340
    .line 341
    sget-object v0, LZ2/G0;->RadioButtonBackport:LZ2/G0;

    .line 342
    .line 343
    const v1, 0x7f0d030d

    .line 344
    .line 345
    .line 346
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    move-object/from16 v25, v2

    .line 351
    .line 352
    new-instance v2, Lkotlin/Pair;

    .line 353
    .line 354
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 355
    .line 356
    .line 357
    move-object/from16 v26, v25

    .line 358
    .line 359
    move-object/from16 v25, v2

    .line 360
    .line 361
    move-object/from16 v2, v16

    .line 362
    .line 363
    move-object/from16 v16, v17

    .line 364
    .line 365
    move-object/from16 v17, v18

    .line 366
    .line 367
    move-object/from16 v18, v19

    .line 368
    .line 369
    move-object/from16 v19, v20

    .line 370
    .line 371
    move-object/from16 v20, v21

    .line 372
    .line 373
    move-object/from16 v21, v22

    .line 374
    .line 375
    move-object/from16 v22, v23

    .line 376
    .line 377
    move-object/from16 v23, v24

    .line 378
    .line 379
    move-object/from16 v24, v26

    .line 380
    .line 381
    filled-new-array/range {v2 .. v25}, [Lkotlin/Pair;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    invoke-static {v0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    sput-object v0, LZ2/D0;->a:Ljava/lang/Object;

    .line 390
    .line 391
    sget-object v0, LZ2/Y;->f:Ljava/lang/Object;

    .line 392
    .line 393
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 394
    .line 395
    .line 396
    move-result v0

    .line 397
    sput v0, LZ2/D0;->b:I

    .line 398
    .line 399
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 400
    .line 401
    const/16 v2, 0x1f

    .line 402
    .line 403
    if-lt v1, v2, :cond_0

    .line 404
    .line 405
    sget v0, LZ2/Y;->h:I

    .line 406
    .line 407
    goto :goto_0

    .line 408
    :cond_0
    sget v1, LZ2/Y;->h:I

    .line 409
    .line 410
    div-int v0, v1, v0

    .line 411
    .line 412
    :goto_0
    sput v0, LZ2/D0;->c:I

    .line 413
    .line 414
    return-void
.end method

.method public static final a(LZ2/o1;LX2/s;I)LZ2/Z0;
    .locals 7

    .line 1
    iget-object p0, p0, LZ2/o1;->a:Landroid/content/Context;

    .line 2
    .line 3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/16 v2, 0x1f

    .line 7
    .line 8
    const v3, 0x7f0a0956

    .line 9
    .line 10
    .line 11
    const-string v4, ", currently "

    .line 12
    .line 13
    const-string v5, "Index of the root view cannot be more than "

    .line 14
    .line 15
    const/4 v6, 0x0

    .line 16
    if-lt v0, v2, :cond_5

    .line 17
    .line 18
    sget v2, LZ2/Y;->h:I

    .line 19
    .line 20
    if-ge p2, v2, :cond_4

    .line 21
    .line 22
    new-instance v2, LZ2/l1;

    .line 23
    .line 24
    sget-object v4, LZ2/E0;->Wrap:LZ2/E0;

    .line 25
    .line 26
    invoke-direct {v2, v4, v4}, LZ2/l1;-><init>(LZ2/E0;LZ2/E0;)V

    .line 27
    .line 28
    .line 29
    sget v4, LZ2/Y;->g:I

    .line 30
    .line 31
    add-int/2addr v4, p2

    .line 32
    new-instance p2, Landroid/widget/RemoteViews;

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    invoke-direct {p2, v5, v4}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 39
    .line 40
    .line 41
    sget-object v4, LZ2/D0$c;->a:LZ2/D0$c;

    .line 42
    .line 43
    invoke-interface {p1, v6, v4}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Lg3/E;

    .line 48
    .line 49
    const v5, 0x7f0a0957

    .line 50
    .line 51
    .line 52
    if-eqz v4, :cond_0

    .line 53
    .line 54
    invoke-static {p0, p2, v4, v5}, LZ2/x;->c(Landroid/content/Context;Landroid/widget/RemoteViews;Lg3/E;I)V

    .line 55
    .line 56
    .line 57
    :cond_0
    sget-object v4, LZ2/D0$d;->a:LZ2/D0$d;

    .line 58
    .line 59
    invoke-interface {p1, v6, v4}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Lg3/r;

    .line 64
    .line 65
    if-eqz p1, :cond_1

    .line 66
    .line 67
    invoke-static {p0, p2, p1, v5}, LZ2/x;->b(Landroid/content/Context;Landroid/widget/RemoteViews;Lg3/r;I)V

    .line 68
    .line 69
    .line 70
    :cond_1
    const/16 p0, 0x21

    .line 71
    .line 72
    if-lt v0, p0, :cond_2

    .line 73
    .line 74
    invoke-virtual {p2, v5}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 75
    .line 76
    .line 77
    :cond_2
    new-instance p1, LZ2/x0;

    .line 78
    .line 79
    if-lt v0, p0, :cond_3

    .line 80
    .line 81
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    new-instance v3, Lkotlin/Pair;

    .line 93
    .line 94
    invoke-direct {v3, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v3}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    new-instance v2, Lkotlin/Pair;

    .line 102
    .line 103
    invoke-direct {v2, p0, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    invoke-static {v2}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    :goto_0
    const/4 v0, 0x2

    .line 111
    invoke-direct {p1, v5, v1, p0, v0}, LZ2/x0;-><init>(IILjava/util/Map;I)V

    .line 112
    .line 113
    .line 114
    new-instance p0, LZ2/Z0;

    .line 115
    .line 116
    invoke-direct {p0, p2, p1}, LZ2/Z0;-><init>(Landroid/widget/RemoteViews;LZ2/x0;)V

    .line 117
    .line 118
    .line 119
    return-object p0

    .line 120
    :cond_4
    invoke-static {v2, p2, v5, v4}, LJ3/r;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 125
    .line 126
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw p1

    .line 134
    :cond_5
    sget v0, LZ2/D0;->b:I

    .line 135
    .line 136
    mul-int/2addr v0, p2

    .line 137
    sget v2, LZ2/Y;->h:I

    .line 138
    .line 139
    if-ge v0, v2, :cond_f

    .line 140
    .line 141
    sget-object p2, LZ2/D0$a;->a:LZ2/D0$a;

    .line 142
    .line 143
    invoke-interface {p1, v6, p2}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    check-cast p2, Lg3/E;

    .line 148
    .line 149
    if-eqz p2, :cond_6

    .line 150
    .line 151
    iget-object p2, p2, Lg3/E;->a:Lm3/b;

    .line 152
    .line 153
    if-eqz p2, :cond_6

    .line 154
    .line 155
    invoke-static {p2, p0}, LZ2/D0;->e(Lm3/b;Landroid/content/Context;)Lm3/b;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    if-nez p2, :cond_7

    .line 160
    .line 161
    :cond_6
    sget-object p2, Lm3/b$e;->a:Lm3/b$e;

    .line 162
    .line 163
    :cond_7
    sget-object v2, LZ2/D0$b;->a:LZ2/D0$b;

    .line 164
    .line 165
    invoke-interface {p1, v6, v2}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    check-cast p1, Lg3/r;

    .line 170
    .line 171
    if-eqz p1, :cond_8

    .line 172
    .line 173
    iget-object p1, p1, Lg3/r;->a:Lm3/b;

    .line 174
    .line 175
    if-eqz p1, :cond_8

    .line 176
    .line 177
    invoke-static {p1, p0}, LZ2/D0;->e(Lm3/b;Landroid/content/Context;)Lm3/b;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    if-nez p1, :cond_9

    .line 182
    .line 183
    :cond_8
    sget-object p1, Lm3/b$e;->a:Lm3/b$e;

    .line 184
    .line 185
    :cond_9
    sget-object v2, Lm3/b$c;->a:Lm3/b$c;

    .line 186
    .line 187
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result p2

    .line 191
    if-eqz p2, :cond_a

    .line 192
    .line 193
    sget-object p2, LZ2/E0;->MatchParent:LZ2/E0;

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_a
    sget-object p2, LZ2/E0;->Wrap:LZ2/E0;

    .line 197
    .line 198
    :goto_1
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result p1

    .line 202
    if-eqz p1, :cond_b

    .line 203
    .line 204
    sget-object p1, LZ2/E0;->MatchParent:LZ2/E0;

    .line 205
    .line 206
    goto :goto_2

    .line 207
    :cond_b
    sget-object p1, LZ2/E0;->Wrap:LZ2/E0;

    .line 208
    .line 209
    :goto_2
    new-instance v2, LZ2/l1;

    .line 210
    .line 211
    sget-object v4, LZ2/E0;->Fixed:LZ2/E0;

    .line 212
    .line 213
    if-ne p2, v4, :cond_c

    .line 214
    .line 215
    sget-object v5, LZ2/E0;->Wrap:LZ2/E0;

    .line 216
    .line 217
    goto :goto_3

    .line 218
    :cond_c
    move-object v5, p2

    .line 219
    :goto_3
    if-ne p1, v4, :cond_d

    .line 220
    .line 221
    sget-object v4, LZ2/E0;->Wrap:LZ2/E0;

    .line 222
    .line 223
    goto :goto_4

    .line 224
    :cond_d
    move-object v4, p1

    .line 225
    :goto_4
    invoke-direct {v2, v5, v4}, LZ2/l1;-><init>(LZ2/E0;LZ2/E0;)V

    .line 226
    .line 227
    .line 228
    sget-object v4, LZ2/Y;->f:Ljava/lang/Object;

    .line 229
    .line 230
    invoke-interface {v4, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v4

    .line 234
    check-cast v4, Ljava/lang/Integer;

    .line 235
    .line 236
    if-eqz v4, :cond_e

    .line 237
    .line 238
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 239
    .line 240
    .line 241
    move-result p1

    .line 242
    sget p2, LZ2/Y;->g:I

    .line 243
    .line 244
    add-int/2addr v0, p2

    .line 245
    add-int/2addr v0, p1

    .line 246
    new-instance p1, LZ2/Z0;

    .line 247
    .line 248
    new-instance p2, Landroid/widget/RemoteViews;

    .line 249
    .line 250
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object p0

    .line 254
    invoke-direct {p2, p0, v0}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 255
    .line 256
    .line 257
    new-instance p0, LZ2/x0;

    .line 258
    .line 259
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 264
    .line 265
    .line 266
    move-result-object v3

    .line 267
    new-instance v4, Lkotlin/Pair;

    .line 268
    .line 269
    invoke-direct {v4, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    invoke-static {v4}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    new-instance v3, Lkotlin/Pair;

    .line 277
    .line 278
    invoke-direct {v3, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    invoke-static {v3}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    const/4 v2, 0x3

    .line 286
    invoke-direct {p0, v1, v1, v0, v2}, LZ2/x0;-><init>(IILjava/util/Map;I)V

    .line 287
    .line 288
    .line 289
    invoke-direct {p1, p2, p0}, LZ2/Z0;-><init>(Landroid/widget/RemoteViews;LZ2/x0;)V

    .line 290
    .line 291
    .line 292
    return-object p1

    .line 293
    :cond_e
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 294
    .line 295
    new-instance v0, Ljava/lang/StringBuilder;

    .line 296
    .line 297
    const-string v1, "Cannot find root element for size ["

    .line 298
    .line 299
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    const-string p2, ", "

    .line 306
    .line 307
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    const/16 p1, 0x5d

    .line 314
    .line 315
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    throw p0

    .line 326
    :cond_f
    new-instance p0, Ljava/lang/StringBuilder;

    .line 327
    .line 328
    invoke-direct {p0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    div-int/lit8 v2, v2, 0x4

    .line 332
    .line 333
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object p0

    .line 346
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 347
    .line 348
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object p0

    .line 352
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    throw p1
.end method

.method public static final b(Landroid/widget/RemoteViews;LZ2/o1;LZ2/G0;ILX2/s;Lg3/a$a;Lg3/a$b;)LZ2/x0;
    .locals 4

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    if-le p3, v0, :cond_0

    .line 4
    .line 5
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    new-instance v2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v3, " container cannot have more than 10 elements"

    .line 19
    .line 20
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    if-le p3, v0, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    move v0, p3

    .line 34
    :goto_0
    invoke-static {p2, p4}, LZ2/D0;->g(LZ2/G0;LX2/s;)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result p3

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    sget-object v1, LZ2/Y;->a:Ljava/util/Map;

    .line 46
    .line 47
    new-instance v2, LZ2/F;

    .line 48
    .line 49
    invoke-direct {v2, p2, v0, p5, p6}, LZ2/F;-><init>(LZ2/G0;ILg3/a$a;Lg3/a$b;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p5

    .line 56
    check-cast p5, LZ2/E;

    .line 57
    .line 58
    if-eqz p5, :cond_3

    .line 59
    .line 60
    iget p5, p5, LZ2/E;->a:I

    .line 61
    .line 62
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object p5

    .line 66
    goto :goto_1

    .line 67
    :cond_3
    const/4 p5, 0x0

    .line 68
    :goto_1
    if-eqz p5, :cond_6

    .line 69
    .line 70
    invoke-virtual {p5}, Ljava/lang/Integer;->intValue()I

    .line 71
    .line 72
    .line 73
    move-result p3

    .line 74
    :goto_2
    sget-object p5, LZ2/Y;->b:Ljava/util/Map;

    .line 75
    .line 76
    invoke-interface {p5, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p5

    .line 80
    check-cast p5, Ljava/util/Map;

    .line 81
    .line 82
    if-eqz p5, :cond_5

    .line 83
    .line 84
    invoke-static {p0, p1, p3, p4}, LZ2/D0;->d(Landroid/widget/RemoteViews;LZ2/o1;ILX2/s;)LZ2/x0;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    new-instance p2, LZ2/x0;

    .line 89
    .line 90
    iget p3, p1, LZ2/x0;->b:I

    .line 91
    .line 92
    iget p1, p1, LZ2/x0;->a:I

    .line 93
    .line 94
    invoke-direct {p2, p1, p3, p5}, LZ2/x0;-><init>(IILjava/util/Map;)V

    .line 95
    .line 96
    .line 97
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 98
    .line 99
    const/16 p4, 0x21

    .line 100
    .line 101
    if-lt p3, p4, :cond_4

    .line 102
    .line 103
    invoke-virtual {p0, p1}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 104
    .line 105
    .line 106
    :cond_4
    return-object p2

    .line 107
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 108
    .line 109
    new-instance p1, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    const-string p3, "Cannot find generated children for "

    .line 112
    .line 113
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    throw p0

    .line 127
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 128
    .line 129
    new-instance p1, Ljava/lang/StringBuilder;

    .line 130
    .line 131
    const-string p4, "Cannot find container "

    .line 132
    .line 133
    invoke-direct {p1, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string p2, " with "

    .line 140
    .line 141
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-string p2, " children"

    .line 148
    .line 149
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p0
.end method

.method public static final c(Landroid/widget/RemoteViews;LZ2/o1;LZ2/G0;LX2/s;)LZ2/x0;
    .locals 1

    .line 1
    invoke-static {p2, p3}, LZ2/D0;->g(LZ2/G0;LX2/s;)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    sget-object v0, LZ2/D0;->a:Ljava/lang/Object;

    .line 13
    .line 14
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Integer;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :goto_1
    invoke-static {p0, p1, p2, p3}, LZ2/D0;->d(Landroid/widget/RemoteViews;LZ2/o1;ILX2/s;)LZ2/x0;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 29
    .line 30
    new-instance p1, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    const-string p3, "Cannot use `insertView` with a container like "

    .line 33
    .line 34
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0
.end method

.method public static final d(Landroid/widget/RemoteViews;LZ2/o1;ILX2/s;)LZ2/x0;
    .locals 10

    .line 1
    iget v0, p1, LZ2/o1;->e:I

    .line 2
    .line 3
    sget-object v1, LZ2/D0$e;->a:LZ2/D0$e;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-interface {p3, v2, v1}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Lg3/E;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, v1, Lg3/E;->a:Lm3/b;

    .line 15
    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    :cond_0
    sget-object v1, Lm3/b$e;->a:Lm3/b$e;

    .line 19
    .line 20
    :cond_1
    sget-object v3, LZ2/D0$f;->a:LZ2/D0$f;

    .line 21
    .line 22
    invoke-interface {p3, v2, v3}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lg3/r;

    .line 27
    .line 28
    if-eqz v3, :cond_2

    .line 29
    .line 30
    iget-object v3, v3, Lg3/r;->a:Lm3/b;

    .line 31
    .line 32
    if-nez v3, :cond_3

    .line 33
    .line 34
    :cond_2
    sget-object v3, Lm3/b$e;->a:Lm3/b$e;

    .line 35
    .line 36
    :cond_3
    new-instance v4, LS/z1;

    .line 37
    .line 38
    const/4 v5, 0x1

    .line 39
    invoke-direct {v4, v5}, LS/z1;-><init>(I)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p3, v4}, LX2/s;->c(LS/z1;)Z

    .line 43
    .line 44
    .line 45
    move-result p3

    .line 46
    if-eqz p3, :cond_4

    .line 47
    .line 48
    move-object p3, v2

    .line 49
    goto :goto_0

    .line 50
    :cond_4
    const/4 p3, 0x1

    .line 51
    iget-object v4, p1, LZ2/o1;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 52
    .line 53
    invoke-virtual {v4, p3}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 54
    .line 55
    .line 56
    move-result p3

    .line 57
    if-nez p3, :cond_f

    .line 58
    .line 59
    const/high16 p3, 0x1020000

    .line 60
    .line 61
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object p3

    .line 65
    :goto_0
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 66
    .line 67
    iget-object v5, p1, LZ2/o1;->a:Landroid/content/Context;

    .line 68
    .line 69
    const/16 v6, 0x1f

    .line 70
    .line 71
    const/4 v7, 0x0

    .line 72
    const/4 v8, 0x6

    .line 73
    const/16 v9, 0x21

    .line 74
    .line 75
    if-lt v4, v9, :cond_8

    .line 76
    .line 77
    if-eqz p3, :cond_5

    .line 78
    .line 79
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 80
    .line 81
    .line 82
    move-result p3

    .line 83
    goto :goto_1

    .line 84
    :cond_5
    iget-object p3, p1, LZ2/o1;->g:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 85
    .line 86
    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 87
    .line 88
    .line 89
    move-result p3

    .line 90
    sget v1, LZ2/Y;->j:I

    .line 91
    .line 92
    if-ge p3, v1, :cond_7

    .line 93
    .line 94
    sget v1, LZ2/Y;->i:I

    .line 95
    .line 96
    add-int/2addr p3, v1

    .line 97
    :goto_1
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-static {p2, p3, v1}, LZ2/C0;->a(IILjava/lang/String;)Landroid/widget/RemoteViews;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    iget-object p1, p1, LZ2/o1;->h:LZ2/x0;

    .line 106
    .line 107
    iget p1, p1, LZ2/x0;->a:I

    .line 108
    .line 109
    if-lt v4, v6, :cond_6

    .line 110
    .line 111
    invoke-static {p0, p1, p2, v0}, LZ2/b1;->a(Landroid/widget/RemoteViews;ILandroid/widget/RemoteViews;I)V

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_6
    invoke-virtual {p0, p1, p2}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 116
    .line 117
    .line 118
    :goto_2
    new-instance p0, LZ2/x0;

    .line 119
    .line 120
    invoke-direct {p0, p3, v7, v2, v8}, LZ2/x0;-><init>(IILjava/util/Map;I)V

    .line 121
    .line 122
    .line 123
    return-object p0

    .line 124
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 125
    .line 126
    const-string p1, "There are too many views"

    .line 127
    .line 128
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    throw p0

    .line 132
    :cond_8
    if-lt v4, v6, :cond_b

    .line 133
    .line 134
    sget-object v4, Lm3/b$b;->a:Lm3/b$b;

    .line 135
    .line 136
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-eqz v1, :cond_9

    .line 141
    .line 142
    sget-object v1, LZ2/E0;->Expand:LZ2/E0;

    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_9
    sget-object v1, LZ2/E0;->Wrap:LZ2/E0;

    .line 146
    .line 147
    :goto_3
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    if-eqz v3, :cond_a

    .line 152
    .line 153
    sget-object v3, LZ2/E0;->Expand:LZ2/E0;

    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_a
    sget-object v3, LZ2/E0;->Wrap:LZ2/E0;

    .line 157
    .line 158
    :goto_4
    invoke-static {p0, p1, v0, v1, v3}, LZ2/D0;->f(Landroid/widget/RemoteViews;LZ2/o1;ILZ2/E0;LZ2/E0;)I

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    invoke-static {p0, p1, v0, p2, p3}, LRe/M;->e(Landroid/widget/RemoteViews;LZ2/o1;IILjava/lang/Integer;)I

    .line 163
    .line 164
    .line 165
    move-result p0

    .line 166
    new-instance p1, LZ2/x0;

    .line 167
    .line 168
    invoke-direct {p1, p0, v7, v2, v8}, LZ2/x0;-><init>(IILjava/util/Map;I)V

    .line 169
    .line 170
    .line 171
    return-object p1

    .line 172
    :cond_b
    invoke-static {v1, v5}, LZ2/D0;->e(Lm3/b;Landroid/content/Context;)Lm3/b;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-static {v1}, LZ2/D0;->h(Lm3/b;)LZ2/E0;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-static {v3, v5}, LZ2/D0;->e(Lm3/b;Landroid/content/Context;)Lm3/b;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-static {v3}, LZ2/D0;->h(Lm3/b;)LZ2/E0;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    invoke-static {p0, p1, v0, v1, v3}, LZ2/D0;->f(Landroid/widget/RemoteViews;LZ2/o1;ILZ2/E0;LZ2/E0;)I

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    sget-object v4, LZ2/E0;->Fixed:LZ2/E0;

    .line 193
    .line 194
    if-eq v1, v4, :cond_d

    .line 195
    .line 196
    if-ne v3, v4, :cond_c

    .line 197
    .line 198
    goto :goto_5

    .line 199
    :cond_c
    invoke-static {p0, p1, v0, p2, p3}, LRe/M;->e(Landroid/widget/RemoteViews;LZ2/o1;IILjava/lang/Integer;)I

    .line 200
    .line 201
    .line 202
    move-result p0

    .line 203
    new-instance p1, LZ2/x0;

    .line 204
    .line 205
    invoke-direct {p1, p0, v7, v2, v8}, LZ2/x0;-><init>(IILjava/util/Map;I)V

    .line 206
    .line 207
    .line 208
    return-object p1

    .line 209
    :cond_d
    :goto_5
    sget-object v4, LZ2/Y;->e:Ljava/lang/Object;

    .line 210
    .line 211
    new-instance v5, LZ2/l1;

    .line 212
    .line 213
    invoke-direct {v5, v1, v3}, LZ2/l1;-><init>(LZ2/E0;LZ2/E0;)V

    .line 214
    .line 215
    .line 216
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v4

    .line 220
    check-cast v4, LZ2/B0;

    .line 221
    .line 222
    if-eqz v4, :cond_e

    .line 223
    .line 224
    const/16 v1, 0x8

    .line 225
    .line 226
    iget v3, v4, LZ2/B0;->a:I

    .line 227
    .line 228
    invoke-static {p0, p1, v0, v3, v1}, LRe/M;->f(Landroid/widget/RemoteViews;LZ2/o1;III)I

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    const v1, 0x7f0a0414

    .line 233
    .line 234
    .line 235
    invoke-static {p0, p1, v1, p2, p3}, LRe/M;->e(Landroid/widget/RemoteViews;LZ2/o1;IILjava/lang/Integer;)I

    .line 236
    .line 237
    .line 238
    move-result p0

    .line 239
    new-instance p1, LZ2/x0;

    .line 240
    .line 241
    const/4 p2, 0x4

    .line 242
    invoke-direct {p1, p0, v0, v2, p2}, LZ2/x0;-><init>(IILjava/util/Map;I)V

    .line 243
    .line 244
    .line 245
    return-object p1

    .line 246
    :cond_e
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 247
    .line 248
    new-instance p1, Ljava/lang/StringBuilder;

    .line 249
    .line 250
    const-string p2, "Could not find complex layout for width="

    .line 251
    .line 252
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    const-string p2, ", height="

    .line 259
    .line 260
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    throw p0

    .line 274
    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 275
    .line 276
    const-string p1, "At most one view can be set as AppWidgetBackground."

    .line 277
    .line 278
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    throw p0
.end method

.method public static final e(Lm3/b;Landroid/content/Context;)Lm3/b;
    .locals 2

    .line 1
    instance-of v0, p0, Lm3/b$d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast p0, Lm3/b$d;

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    invoke-virtual {v0, p0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    float-to-int v0, p0

    .line 21
    const/4 v1, -0x2

    .line 22
    if-eq v0, v1, :cond_2

    .line 23
    .line 24
    const/4 v1, -0x1

    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    new-instance v0, Lm3/b$a;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 38
    .line 39
    div-float/2addr p0, p1

    .line 40
    invoke-direct {v0, p0}, Lm3/b$a;-><init>(F)V

    .line 41
    .line 42
    .line 43
    return-object v0

    .line 44
    :cond_1
    sget-object p0, Lm3/b$c;->a:Lm3/b$c;

    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_2
    sget-object p0, Lm3/b$e;->a:Lm3/b$e;

    .line 48
    .line 49
    return-object p0
.end method

.method public static final f(Landroid/widget/RemoteViews;LZ2/o1;ILZ2/E0;LZ2/E0;)I
    .locals 3

    .line 1
    new-instance v0, LZ2/l1;

    .line 2
    .line 3
    sget-object v1, LZ2/E0;->Fixed:LZ2/E0;

    .line 4
    .line 5
    if-ne p3, v1, :cond_0

    .line 6
    .line 7
    sget-object v2, LZ2/E0;->Wrap:LZ2/E0;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v2, p3

    .line 11
    :goto_0
    if-ne p4, v1, :cond_1

    .line 12
    .line 13
    sget-object v1, LZ2/E0;->Wrap:LZ2/E0;

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move-object v1, p4

    .line 17
    :goto_1
    invoke-direct {v0, v2, v1}, LZ2/l1;-><init>(LZ2/E0;LZ2/E0;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p1, LZ2/o1;->h:LZ2/x0;

    .line 21
    .line 22
    iget-object v1, v1, LZ2/x0;->c:Ljava/util/Map;

    .line 23
    .line 24
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Ljava/util/Map;

    .line 33
    .line 34
    if-eqz v1, :cond_6

    .line 35
    .line 36
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Ljava/lang/Integer;

    .line 41
    .line 42
    if-eqz v0, :cond_5

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 49
    .line 50
    .line 51
    move-result-object p3

    .line 52
    check-cast p3, Ljava/lang/Iterable;

    .line 53
    .line 54
    new-instance p4, Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    :cond_2
    :goto_2
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_3

    .line 68
    .line 69
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    move-object v1, v0

    .line 74
    check-cast v1, Ljava/lang/Number;

    .line 75
    .line 76
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-eq v1, p2, :cond_2

    .line 81
    .line 82
    invoke-virtual {p4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_3
    invoke-virtual {p4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 87
    .line 88
    .line 89
    move-result-object p3

    .line 90
    :goto_3
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 91
    .line 92
    .line 93
    move-result p4

    .line 94
    if-eqz p4, :cond_4

    .line 95
    .line 96
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p4

    .line 100
    check-cast p4, Ljava/lang/Number;

    .line 101
    .line 102
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 103
    .line 104
    .line 105
    move-result p4

    .line 106
    const v0, 0x7f0a02e5

    .line 107
    .line 108
    .line 109
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    const v1, 0x7f0d029d

    .line 114
    .line 115
    .line 116
    invoke-static {p0, p1, p4, v1, v0}, LRe/M;->e(Landroid/widget/RemoteViews;LZ2/o1;IILjava/lang/Integer;)I

    .line 117
    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_4
    return p2

    .line 121
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 122
    .line 123
    new-instance p1, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    const-string v0, "No child for position "

    .line 126
    .line 127
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string p2, " and size "

    .line 134
    .line 135
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const-string p2, " x "

    .line 142
    .line 143
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    throw p0

    .line 157
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 158
    .line 159
    const-string p1, "Parent doesn\'t have child position "

    .line 160
    .line 161
    invoke-static {p2, p1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    throw p0
.end method

.method public static final g(LZ2/G0;LX2/s;)Ljava/lang/Integer;
    .locals 5

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    sget-object v0, LZ2/D0$g;->a:LZ2/D0$g;

    .line 10
    .line 11
    invoke-interface {p1, v2, v0}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LZ2/a;

    .line 16
    .line 17
    sget-object v1, LZ2/D0$h;->a:LZ2/D0$h;

    .line 18
    .line 19
    invoke-interface {p1, v2, v1}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lg3/E;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    sget-object v4, Lm3/b$b;->a:Lm3/b$b;

    .line 29
    .line 30
    iget-object v1, v1, Lg3/E;->a:Lm3/b;

    .line 31
    .line 32
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move v1, v3

    .line 38
    :goto_0
    sget-object v4, LZ2/D0$i;->a:LZ2/D0$i;

    .line 39
    .line 40
    invoke-interface {p1, v2, v4}, LX2/s;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Lg3/r;

    .line 45
    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    sget-object v3, Lm3/b$b;->a:Lm3/b$b;

    .line 49
    .line 50
    iget-object p1, p1, Lg3/r;->a:Lm3/b;

    .line 51
    .line 52
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    :cond_2
    const-string p1, "Cannot find "

    .line 57
    .line 58
    if-eqz v0, :cond_4

    .line 59
    .line 60
    sget-object v1, LZ2/Y;->c:Ljava/lang/Object;

    .line 61
    .line 62
    new-instance v2, LZ2/y;

    .line 63
    .line 64
    iget-object v0, v0, LZ2/a;->a:Lg3/a;

    .line 65
    .line 66
    iget v3, v0, Lg3/a;->a:I

    .line 67
    .line 68
    iget v4, v0, Lg3/a;->b:I

    .line 69
    .line 70
    invoke-direct {v2, p0, v3, v4}, LZ2/y;-><init>(LZ2/G0;II)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, LZ2/B0;

    .line 78
    .line 79
    if-eqz v1, :cond_3

    .line 80
    .line 81
    iget p0, v1, LZ2/B0;->a:I

    .line 82
    .line 83
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    return-object p0

    .line 88
    :cond_3
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 89
    .line 90
    new-instance v2, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {v2, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string p0, " with alignment "

    .line 99
    .line 100
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-direct {v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw v1

    .line 114
    :cond_4
    if-nez v1, :cond_6

    .line 115
    .line 116
    if-eqz v3, :cond_5

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_5
    :goto_1
    return-object v2

    .line 120
    :cond_6
    :goto_2
    sget-object v0, LZ2/Y;->d:Ljava/lang/Object;

    .line 121
    .line 122
    new-instance v2, LZ2/e1;

    .line 123
    .line 124
    invoke-direct {v2, p0, v1, v3}, LZ2/e1;-><init>(LZ2/G0;ZZ)V

    .line 125
    .line 126
    .line 127
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    check-cast v0, LZ2/B0;

    .line 132
    .line 133
    if-eqz v0, :cond_7

    .line 134
    .line 135
    iget p0, v0, LZ2/B0;->a:I

    .line 136
    .line 137
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    return-object p0

    .line 142
    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 143
    .line 144
    new-instance v1, Ljava/lang/StringBuilder;

    .line 145
    .line 146
    invoke-direct {v1, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    const-string p0, " with defaultWeight set"

    .line 153
    .line 154
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    throw v0
.end method

.method public static final h(Lm3/b;)LZ2/E0;
    .locals 1

    .line 1
    instance-of v0, p0, Lm3/b$e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p0, LZ2/E0;->Wrap:LZ2/E0;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    instance-of v0, p0, Lm3/b$b;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    sget-object p0, LZ2/E0;->Expand:LZ2/E0;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    instance-of v0, p0, Lm3/b$c;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    sget-object p0, LZ2/E0;->MatchParent:LZ2/E0;

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_2
    instance-of v0, p0, Lm3/b$a;

    .line 23
    .line 24
    if-nez v0, :cond_4

    .line 25
    .line 26
    instance-of p0, p0, Lm3/b$d;

    .line 27
    .line 28
    if-eqz p0, :cond_3

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_3
    new-instance p0, Lai/n;

    .line 32
    .line 33
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 34
    .line 35
    .line 36
    throw p0

    .line 37
    :cond_4
    :goto_0
    sget-object p0, LZ2/E0;->Fixed:LZ2/E0;

    .line 38
    .line 39
    return-object p0
.end method
