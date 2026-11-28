.class public final Landroidx/media3/ui/c;
.super Landroid/widget/FrameLayout;
.source "MusicApp"

# interfaces
.implements Landroidx/media3/ui/SubtitleView$a;


# instance fields
.field public final a:Landroidx/media3/ui/a;

.field public final b:LL4/r;

.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LB3/a;",
            ">;"
        }
    .end annotation
.end field

.field public d:LL4/b;

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public f:F

.field public g:F

.field public h:F

.field public j:F

.field public k:F

.field public l:F

.field public x:F

.field public y:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 3
    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    iput-boolean v1, p0, Landroidx/media3/ui/c;->y:Z

    .line 7
    .line 8
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 9
    .line 10
    iput-object v2, p0, Landroidx/media3/ui/c;->c:Ljava/util/List;

    .line 11
    .line 12
    sget-object v2, LL4/b;->g:LL4/b;

    .line 13
    .line 14
    iput-object v2, p0, Landroidx/media3/ui/c;->d:LL4/b;

    .line 15
    .line 16
    const v2, 0x3d5a511a    # 0.0533f

    .line 17
    .line 18
    .line 19
    iput v2, p0, Landroidx/media3/ui/c;->f:F

    .line 20
    .line 21
    const v2, 0x3e4ccccd    # 0.2f

    .line 22
    .line 23
    .line 24
    iput v2, p0, Landroidx/media3/ui/c;->g:F

    .line 25
    .line 26
    new-instance v2, Landroidx/media3/ui/a;

    .line 27
    .line 28
    invoke-direct {v2, p1}, Landroidx/media3/ui/a;-><init>(Landroid/content/Context;)V

    .line 29
    .line 30
    .line 31
    iput-object v2, p0, Landroidx/media3/ui/c;->a:Landroidx/media3/ui/a;

    .line 32
    .line 33
    new-instance v3, LL4/r;

    .line 34
    .line 35
    invoke-direct {v3, p1, v0}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 36
    .line 37
    .line 38
    iput-object v3, p0, Landroidx/media3/ui/c;->b:LL4/r;

    .line 39
    .line 40
    const/4 p1, 0x0

    .line 41
    invoke-virtual {v3, p1}, Landroid/webkit/WebView;->setBackgroundColor(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1, v1}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;LL4/b;Ljava/util/List;FFFFFFF)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move/from16 v5, p4

    .line 8
    .line 9
    move/from16 v6, p5

    .line 10
    .line 11
    move/from16 v7, p6

    .line 12
    .line 13
    move/from16 v8, p7

    .line 14
    .line 15
    move/from16 v9, p8

    .line 16
    .line 17
    move/from16 v10, p9

    .line 18
    .line 19
    move/from16 v11, p10

    .line 20
    .line 21
    iget-boolean v1, v0, Landroidx/media3/ui/c;->y:Z

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    iget-object v1, v0, Landroidx/media3/ui/c;->d:LL4/b;

    .line 27
    .line 28
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    iget-object v1, v0, Landroidx/media3/ui/c;->e:Ljava/util/List;

    .line 35
    .line 36
    invoke-static {v1, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    iget v1, v0, Landroidx/media3/ui/c;->f:F

    .line 43
    .line 44
    sub-float/2addr v1, v5

    .line 45
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    const v13, 0x38d1b717    # 1.0E-4f

    .line 50
    .line 51
    .line 52
    cmpl-float v1, v1, v13

    .line 53
    .line 54
    if-gtz v1, :cond_1

    .line 55
    .line 56
    iget v1, v0, Landroidx/media3/ui/c;->g:F

    .line 57
    .line 58
    sub-float/2addr v1, v6

    .line 59
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    cmpl-float v1, v1, v13

    .line 64
    .line 65
    if-gtz v1, :cond_1

    .line 66
    .line 67
    iget v1, v0, Landroidx/media3/ui/c;->h:F

    .line 68
    .line 69
    sub-float/2addr v1, v7

    .line 70
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    cmpl-float v1, v1, v13

    .line 75
    .line 76
    if-gtz v1, :cond_1

    .line 77
    .line 78
    iget v1, v0, Landroidx/media3/ui/c;->j:F

    .line 79
    .line 80
    sub-float/2addr v1, v8

    .line 81
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    cmpl-float v1, v1, v13

    .line 86
    .line 87
    if-gtz v1, :cond_1

    .line 88
    .line 89
    iget v1, v0, Landroidx/media3/ui/c;->k:F

    .line 90
    .line 91
    sub-float/2addr v1, v9

    .line 92
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    cmpl-float v1, v1, v13

    .line 97
    .line 98
    if-gtz v1, :cond_1

    .line 99
    .line 100
    iget v1, v0, Landroidx/media3/ui/c;->l:F

    .line 101
    .line 102
    sub-float/2addr v1, v10

    .line 103
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    cmpl-float v1, v1, v13

    .line 108
    .line 109
    if-gtz v1, :cond_1

    .line 110
    .line 111
    iget v1, v0, Landroidx/media3/ui/c;->x:F

    .line 112
    .line 113
    sub-float/2addr v1, v11

    .line 114
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    cmpl-float v1, v1, v13

    .line 119
    .line 120
    if-lez v1, :cond_0

    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_0
    const/4 v1, 0x0

    .line 124
    goto :goto_1

    .line 125
    :cond_1
    :goto_0
    move v1, v2

    .line 126
    :goto_1
    iput-object v3, v0, Landroidx/media3/ui/c;->d:LL4/b;

    .line 127
    .line 128
    iput-object v4, v0, Landroidx/media3/ui/c;->e:Ljava/util/List;

    .line 129
    .line 130
    iput v5, v0, Landroidx/media3/ui/c;->f:F

    .line 131
    .line 132
    iput v6, v0, Landroidx/media3/ui/c;->g:F

    .line 133
    .line 134
    iput v7, v0, Landroidx/media3/ui/c;->h:F

    .line 135
    .line 136
    iput v8, v0, Landroidx/media3/ui/c;->j:F

    .line 137
    .line 138
    iput v9, v0, Landroidx/media3/ui/c;->k:F

    .line 139
    .line 140
    iput v10, v0, Landroidx/media3/ui/c;->l:F

    .line 141
    .line 142
    iput v11, v0, Landroidx/media3/ui/c;->x:F

    .line 143
    .line 144
    move v13, v2

    .line 145
    new-instance v2, Ljava/util/ArrayList;

    .line 146
    .line 147
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 148
    .line 149
    .line 150
    new-instance v14, Ljava/util/ArrayList;

    .line 151
    .line 152
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 153
    .line 154
    .line 155
    move/from16 v16, v13

    .line 156
    .line 157
    const/4 v15, 0x0

    .line 158
    :goto_2
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 159
    .line 160
    .line 161
    move-result v13

    .line 162
    if-ge v15, v13, :cond_3

    .line 163
    .line 164
    move-object/from16 v13, p1

    .line 165
    .line 166
    invoke-interface {v13, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v17

    .line 170
    move-object/from16 v12, v17

    .line 171
    .line 172
    check-cast v12, LB3/a;

    .line 173
    .line 174
    move/from16 v17, v1

    .line 175
    .line 176
    iget-object v1, v12, LB3/a;->d:Landroid/graphics/Bitmap;

    .line 177
    .line 178
    if-eqz v1, :cond_2

    .line 179
    .line 180
    invoke-virtual {v2, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_2
    invoke-virtual {v14, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    :goto_3
    add-int/lit8 v15, v15, 0x1

    .line 188
    .line 189
    move/from16 v1, v17

    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_3
    move/from16 v17, v1

    .line 193
    .line 194
    iget-object v1, v0, Landroidx/media3/ui/c;->c:Ljava/util/List;

    .line 195
    .line 196
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-eqz v1, :cond_5

    .line 201
    .line 202
    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    if-nez v1, :cond_4

    .line 207
    .line 208
    goto :goto_4

    .line 209
    :cond_4
    move-object/from16 v17, v2

    .line 210
    .line 211
    goto/16 :goto_6

    .line 212
    .line 213
    :cond_5
    :goto_4
    iput-object v14, v0, Landroidx/media3/ui/c;->c:Ljava/util/List;

    .line 214
    .line 215
    if-eqz v17, :cond_7

    .line 216
    .line 217
    const/4 v1, 0x0

    .line 218
    iput-boolean v1, v0, Landroidx/media3/ui/c;->y:Z

    .line 219
    .line 220
    new-instance v1, Ljava/lang/StringBuilder;

    .line 221
    .line 222
    const-string v12, "<html><head><style>.default_bg{"

    .line 223
    .line 224
    invoke-direct {v1, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    iget v12, v0, Landroidx/media3/ui/c;->x:F

    .line 228
    .line 229
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 230
    .line 231
    .line 232
    move-result-object v17

    .line 233
    iget v12, v0, Landroidx/media3/ui/c;->k:F

    .line 234
    .line 235
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 236
    .line 237
    .line 238
    move-result-object v18

    .line 239
    iget v12, v0, Landroidx/media3/ui/c;->j:F

    .line 240
    .line 241
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 242
    .line 243
    .line 244
    move-result-object v19

    .line 245
    iget v12, v0, Landroidx/media3/ui/c;->l:F

    .line 246
    .line 247
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 248
    .line 249
    .line 250
    move-result-object v20

    .line 251
    iget v12, v0, Landroidx/media3/ui/c;->h:F

    .line 252
    .line 253
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 254
    .line 255
    .line 256
    move-result-object v21

    .line 257
    iget-object v12, v0, Landroidx/media3/ui/c;->d:LL4/b;

    .line 258
    .line 259
    iget v12, v12, LL4/b;->b:I

    .line 260
    .line 261
    invoke-static {v12}, LE/a;->p(I)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v22

    .line 265
    filled-new-array/range {v17 .. v22}, [Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v12

    .line 269
    sget v13, LC3/d0;->a:I

    .line 270
    .line 271
    sget-object v13, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 272
    .line 273
    const-string v14, "border-radius:%.2fpx;padding: %.2fpx %.2fpx %.2fpx %.2fpx;background-color:%s;"

    .line 274
    .line 275
    invoke-static {v13, v14, v12}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v12

    .line 279
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    const-string v12, "}"

    .line 283
    .line 284
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    iget-object v12, v0, Landroidx/media3/ui/c;->e:Ljava/util/List;

    .line 288
    .line 289
    new-instance v13, Ljava/lang/StringBuilder;

    .line 290
    .line 291
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 292
    .line 293
    .line 294
    if-eqz v12, :cond_6

    .line 295
    .line 296
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 297
    .line 298
    .line 299
    move-result-object v12

    .line 300
    :goto_5
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 301
    .line 302
    .line 303
    move-result v14

    .line 304
    if-eqz v14, :cond_6

    .line 305
    .line 306
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v14

    .line 310
    check-cast v14, Ljava/lang/String;

    .line 311
    .line 312
    const/16 v15, 0x2f

    .line 313
    .line 314
    invoke-virtual {v14, v15}, Ljava/lang/String;->lastIndexOf(I)I

    .line 315
    .line 316
    .line 317
    move-result v15

    .line 318
    add-int/lit8 v15, v15, 0x1

    .line 319
    .line 320
    move-object/from16 v17, v2

    .line 321
    .line 322
    const/16 v2, 0x2e

    .line 323
    .line 324
    invoke-virtual {v14, v2}, Ljava/lang/String;->lastIndexOf(I)I

    .line 325
    .line 326
    .line 327
    move-result v2

    .line 328
    invoke-virtual {v14, v15, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v2

    .line 332
    const-string v15, "@font-face { font-family: "

    .line 333
    .line 334
    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    const-string v2, "; src: url(\""

    .line 341
    .line 342
    const-string v15, "\");}"

    .line 343
    .line 344
    invoke-static {v13, v2, v14, v15}, LT1/a;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    move-object/from16 v2, v17

    .line 348
    .line 349
    goto :goto_5

    .line 350
    :cond_6
    move-object/from16 v17, v2

    .line 351
    .line 352
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    const-string v2, "</style></head><body>"

    .line 360
    .line 361
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v0}, Landroidx/media3/ui/c;->c()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 369
    .line 370
    .line 371
    const-string v2, "</body></html>"

    .line 372
    .line 373
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v20

    .line 380
    const-string v22, "UTF-8"

    .line 381
    .line 382
    const/16 v23, 0x0

    .line 383
    .line 384
    iget-object v1, v0, Landroidx/media3/ui/c;->b:LL4/r;

    .line 385
    .line 386
    const/16 v19, 0x0

    .line 387
    .line 388
    const-string v21, "text/html"

    .line 389
    .line 390
    move-object/from16 v18, v1

    .line 391
    .line 392
    invoke-virtual/range {v18 .. v23}, Landroid/webkit/WebView;->loadDataWithBaseURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    goto :goto_6

    .line 396
    :cond_7
    move-object/from16 v17, v2

    .line 397
    .line 398
    invoke-virtual {v0}, Landroidx/media3/ui/c;->d()V

    .line 399
    .line 400
    .line 401
    :goto_6
    iget-object v1, v0, Landroidx/media3/ui/c;->a:Landroidx/media3/ui/a;

    .line 402
    .line 403
    move-object/from16 v2, v17

    .line 404
    .line 405
    invoke-virtual/range {v1 .. v11}, Landroidx/media3/ui/a;->a(Ljava/util/List;LL4/b;Ljava/util/List;FFFFFFF)V

    .line 406
    .line 407
    .line 408
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 409
    .line 410
    .line 411
    return-void
.end method

.method public final b(FI)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    sub-int/2addr v1, v2

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    sub-int/2addr v1, v2

    .line 19
    invoke-static {p2, v0, v1, p1}, LL4/l;->b(IIIF)F

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    const p2, -0x800001

    .line 24
    .line 25
    .line 26
    cmpl-float p2, p1, p2

    .line 27
    .line 28
    if-nez p2, :cond_0

    .line 29
    .line 30
    const-string p0, "unset"

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    .line 46
    .line 47
    div-float/2addr p1, p0

    .line 48
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    sget p1, LC3/d0;->a:I

    .line 57
    .line 58
    sget-object p1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 59
    .line 60
    const-string p2, "%.2fpx"

    .line 61
    .line 62
    invoke-static {p1, p2, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method

.method public final c()Ljava/lang/String;
    .locals 44

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v2, 0x1

    .line 4
    iget-object v0, v1, Landroidx/media3/ui/c;->c:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/Collection;->stream()Ljava/util/stream/Stream;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v3, LL4/p;

    .line 11
    .line 12
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-interface {v0, v3}, Ljava/util/stream/Stream;->anyMatch(Ljava/util/function/Predicate;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const-string v3, "0"

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const-string v3, "5"

    .line 25
    .line 26
    :goto_0
    if-eqz v0, :cond_1

    .line 27
    .line 28
    const v0, 0x3d5a511a    # 0.0533f

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    iget v0, v1, Landroidx/media3/ui/c;->f:F

    .line 33
    .line 34
    :goto_1
    new-instance v4, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v5, "<div style=\'-webkit-user-select:none;position:fixed;top:"

    .line 40
    .line 41
    const-string v6, "%%;bottom:"

    .line 42
    .line 43
    const-string v7, "%%;left:"

    .line 44
    .line 45
    invoke-static {v5, v3, v6, v3, v7}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    const-string v6, "%%;right:"

    .line 50
    .line 51
    const-string v7, "%%;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;%s\'>"

    .line 52
    .line 53
    invoke-static {v5, v3, v6, v3, v7}, LI3/d;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    iget-object v5, v1, Landroidx/media3/ui/c;->d:LL4/b;

    .line 58
    .line 59
    iget v5, v5, LL4/b;->a:I

    .line 60
    .line 61
    invoke-static {v5}, LE/a;->p(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    const/4 v6, 0x0

    .line 66
    invoke-virtual {v1, v0, v6}, Landroidx/media3/ui/c;->b(FI)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    const v8, 0x3f99999a    # 1.2f

    .line 71
    .line 72
    .line 73
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 74
    .line 75
    .line 76
    move-result-object v9

    .line 77
    iget-object v0, v1, Landroidx/media3/ui/c;->d:LL4/b;

    .line 78
    .line 79
    iget v10, v0, LL4/b;->d:I

    .line 80
    .line 81
    const/4 v11, 0x2

    .line 82
    const-string v12, "unset"

    .line 83
    .line 84
    const/4 v13, 0x3

    .line 85
    iget v0, v0, LL4/b;->e:I

    .line 86
    .line 87
    if-eq v10, v2, :cond_5

    .line 88
    .line 89
    if-eq v10, v11, :cond_4

    .line 90
    .line 91
    if-eq v10, v13, :cond_3

    .line 92
    .line 93
    const/4 v14, 0x4

    .line 94
    if-eq v10, v14, :cond_2

    .line 95
    .line 96
    move-object v10, v12

    .line 97
    goto :goto_3

    .line 98
    :cond_2
    invoke-static {v0}, LE/a;->p(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    sget v10, LC3/d0;->a:I

    .line 103
    .line 104
    sget-object v10, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 105
    .line 106
    const-string v10, "-0.05em -0.05em 0.15em "

    .line 107
    .line 108
    invoke-virtual {v10, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    :goto_2
    move-object v10, v0

    .line 113
    goto :goto_3

    .line 114
    :cond_3
    invoke-static {v0}, LE/a;->p(I)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    sget v10, LC3/d0;->a:I

    .line 119
    .line 120
    sget-object v10, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 121
    .line 122
    const-string v10, "0.06em 0.08em 0.15em "

    .line 123
    .line 124
    invoke-virtual {v10, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    goto :goto_2

    .line 129
    :cond_4
    invoke-static {v0}, LE/a;->p(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    sget v10, LC3/d0;->a:I

    .line 134
    .line 135
    sget-object v10, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 136
    .line 137
    const-string v10, "0.1em 0.12em 0.15em "

    .line 138
    .line 139
    invoke-virtual {v10, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    goto :goto_2

    .line 144
    :cond_5
    invoke-static {v0}, LE/a;->p(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    sget v10, LC3/d0;->a:I

    .line 153
    .line 154
    sget-object v10, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 155
    .line 156
    const-string v14, "1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s"

    .line 157
    .line 158
    invoke-static {v10, v14, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    goto :goto_2

    .line 163
    :goto_3
    iget-object v0, v1, Landroidx/media3/ui/c;->d:LL4/b;

    .line 164
    .line 165
    iget-object v14, v0, LL4/b;->f:Landroid/graphics/Typeface;

    .line 166
    .line 167
    iget-object v15, v1, Landroidx/media3/ui/c;->e:Ljava/util/List;

    .line 168
    .line 169
    const/16 v16, 0x0

    .line 170
    .line 171
    if-nez v14, :cond_7

    .line 172
    .line 173
    move/from16 v17, v8

    .line 174
    .line 175
    :cond_6
    move-object/from16 v0, v16

    .line 176
    .line 177
    goto/16 :goto_5

    .line 178
    .line 179
    :cond_7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 180
    .line 181
    move/from16 v17, v8

    .line 182
    .line 183
    const/16 v8, 0x22

    .line 184
    .line 185
    if-lt v0, v8, :cond_8

    .line 186
    .line 187
    invoke-static {v14}, LL4/n;->a(Landroid/graphics/Typeface;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    goto/16 :goto_5

    .line 192
    .line 193
    :cond_8
    :try_start_0
    sget-object v0, LL4/o;->a:Ljava/util/Map;

    .line 194
    .line 195
    if-nez v0, :cond_9

    .line 196
    .line 197
    sget-object v0, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 198
    .line 199
    const-class v8, Landroid/graphics/Typeface;

    .line 200
    .line 201
    const-string v13, "sSystemFontMap"

    .line 202
    .line 203
    invoke-virtual {v8, v13}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 204
    .line 205
    .line 206
    move-result-object v8

    .line 207
    invoke-virtual {v8, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v8, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    check-cast v0, Ljava/util/Map;

    .line 215
    .line 216
    sput-object v0, LL4/o;->a:Ljava/util/Map;

    .line 217
    .line 218
    if-eqz v0, :cond_9

    .line 219
    .line 220
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 229
    .line 230
    .line 231
    move-result v8

    .line 232
    if-eqz v8, :cond_9

    .line 233
    .line 234
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v8

    .line 238
    check-cast v8, Ljava/util/Map$Entry;

    .line 239
    .line 240
    new-instance v13, Ljava/lang/StringBuilder;

    .line 241
    .line 242
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 243
    .line 244
    .line 245
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v18

    .line 249
    move-object/from16 v6, v18

    .line 250
    .line 251
    check-cast v6, Ljava/lang/String;

    .line 252
    .line 253
    invoke-virtual {v13, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    const-string v6, " -> "

    .line 257
    .line 258
    invoke-virtual {v13, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v6

    .line 265
    invoke-virtual {v13, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v6

    .line 272
    invoke-static {v6}, LC3/x;->b(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 273
    .line 274
    .line 275
    const/4 v6, 0x0

    .line 276
    goto :goto_4

    .line 277
    :catch_0
    move-exception v0

    .line 278
    new-instance v6, Ljava/lang/StringBuilder;

    .line 279
    .line 280
    const-string v8, "Error getting system font map via reflection "

    .line 281
    .line 282
    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    :cond_9
    sget-object v0, LL4/o;->a:Ljava/util/Map;

    .line 296
    .line 297
    if-eqz v0, :cond_6

    .line 298
    .line 299
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    :cond_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 308
    .line 309
    .line 310
    move-result v6

    .line 311
    if-eqz v6, :cond_6

    .line 312
    .line 313
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v6

    .line 317
    check-cast v6, Ljava/util/Map$Entry;

    .line 318
    .line 319
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v8

    .line 323
    check-cast v8, Landroid/graphics/Typeface;

    .line 324
    .line 325
    invoke-virtual {v8, v14}, Landroid/graphics/Typeface;->equals(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v8

    .line 329
    if-eqz v8, :cond_a

    .line 330
    .line 331
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    check-cast v0, Ljava/lang/String;

    .line 336
    .line 337
    :goto_5
    const-string v6, ";"

    .line 338
    .line 339
    const-string v8, ""

    .line 340
    .line 341
    const-string v13, "font-family: "

    .line 342
    .line 343
    if-eqz v0, :cond_b

    .line 344
    .line 345
    invoke-static {v13, v0, v6}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    goto :goto_6

    .line 350
    :cond_b
    if-eqz v15, :cond_c

    .line 351
    .line 352
    invoke-interface {v15}, Ljava/util/Collection;->stream()Ljava/util/stream/Stream;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    new-instance v14, LL4/q;

    .line 357
    .line 358
    invoke-direct {v14, v1}, LL4/q;-><init>(Landroidx/media3/ui/c;)V

    .line 359
    .line 360
    .line 361
    invoke-interface {v0, v14}, Ljava/util/stream/Stream;->map(Ljava/util/function/Function;)Ljava/util/stream/Stream;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    const-string v14, ","

    .line 366
    .line 367
    invoke-static {v14}, Ljava/util/stream/Collectors;->joining(Ljava/lang/CharSequence;)Ljava/util/stream/Collector;

    .line 368
    .line 369
    .line 370
    move-result-object v14

    .line 371
    invoke-interface {v0, v14}, Ljava/util/stream/Stream;->collect(Ljava/util/stream/Collector;)Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    check-cast v0, Ljava/lang/String;

    .line 376
    .line 377
    invoke-static {v13, v0, v6}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v0

    .line 381
    goto :goto_6

    .line 382
    :cond_c
    move-object v0, v8

    .line 383
    :goto_6
    filled-new-array {v5, v7, v9, v10, v0}, [Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    sget v5, LC3/d0;->a:I

    .line 388
    .line 389
    sget-object v5, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 390
    .line 391
    invoke-static {v5, v3, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 396
    .line 397
    .line 398
    iget-object v0, v1, Landroidx/media3/ui/c;->c:Ljava/util/List;

    .line 399
    .line 400
    invoke-static {v0}, LL4/g;->a(Ljava/util/List;)Ljava/util/List;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    invoke-interface {v0}, Ljava/util/Collection;->stream()Ljava/util/stream/Stream;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    new-instance v3, LL4/c;

    .line 409
    .line 410
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 411
    .line 412
    .line 413
    invoke-interface {v0, v3}, Ljava/util/stream/Stream;->map(Ljava/util/function/Function;)Ljava/util/stream/Stream;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    invoke-static {}, Ljava/util/stream/Collectors;->toList()Ljava/util/stream/Collector;

    .line 418
    .line 419
    .line 420
    move-result-object v3

    .line 421
    invoke-interface {v0, v3}, Ljava/util/stream/Stream;->collect(Ljava/util/stream/Collector;)Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    check-cast v0, Ljava/util/List;

    .line 426
    .line 427
    const/4 v3, 0x0

    .line 428
    :goto_7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 429
    .line 430
    .line 431
    move-result v5

    .line 432
    if-ge v3, v5, :cond_5d

    .line 433
    .line 434
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v5

    .line 438
    check-cast v5, LB3/a;

    .line 439
    .line 440
    iget v7, v5, LB3/a;->i:I

    .line 441
    .line 442
    if-ne v7, v11, :cond_d

    .line 443
    .line 444
    move v9, v2

    .line 445
    goto :goto_8

    .line 446
    :cond_d
    const/4 v9, 0x0

    .line 447
    :goto_8
    iget v10, v5, LB3/a;->h:F

    .line 448
    .line 449
    const v13, -0x800001

    .line 450
    .line 451
    .line 452
    cmpl-float v14, v10, v13

    .line 453
    .line 454
    const/high16 v15, 0x42c80000    # 100.0f

    .line 455
    .line 456
    if-eqz v14, :cond_e

    .line 457
    .line 458
    mul-float/2addr v10, v15

    .line 459
    goto :goto_9

    .line 460
    :cond_e
    const/high16 v10, 0x42480000    # 50.0f

    .line 461
    .line 462
    :goto_9
    if-eqz v9, :cond_f

    .line 463
    .line 464
    sub-float v10, v15, v10

    .line 465
    .line 466
    :cond_f
    if-eq v7, v2, :cond_10

    .line 467
    .line 468
    const/4 v7, 0x0

    .line 469
    :goto_a
    move/from16 v18, v13

    .line 470
    .line 471
    goto :goto_b

    .line 472
    :cond_10
    const/16 v7, -0x32

    .line 473
    .line 474
    goto :goto_a

    .line 475
    :goto_b
    iget v13, v5, LB3/a;->e:F

    .line 476
    .line 477
    cmpl-float v19, v13, v18

    .line 478
    .line 479
    const/16 v20, -0x64

    .line 480
    .line 481
    const/high16 v21, 0x3f800000    # 1.0f

    .line 482
    .line 483
    const/16 v22, 0x0

    .line 484
    .line 485
    const-string v14, "%.2f%%"

    .line 486
    .line 487
    move/from16 v24, v15

    .line 488
    .line 489
    iget v15, v5, LB3/a;->p:I

    .line 490
    .line 491
    if-eqz v19, :cond_18

    .line 492
    .line 493
    iget v11, v5, LB3/a;->f:I

    .line 494
    .line 495
    if-eq v11, v2, :cond_16

    .line 496
    .line 497
    mul-float v13, v13, v24

    .line 498
    .line 499
    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 500
    .line 501
    .line 502
    move-result-object v11

    .line 503
    filled-new-array {v11}, [Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v11

    .line 507
    sget-object v13, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 508
    .line 509
    invoke-static {v13, v14, v11}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v11

    .line 513
    iget v13, v5, LB3/a;->g:I

    .line 514
    .line 515
    if-ne v15, v2, :cond_13

    .line 516
    .line 517
    if-eq v13, v2, :cond_12

    .line 518
    .line 519
    const/4 v2, 0x2

    .line 520
    if-eq v13, v2, :cond_11

    .line 521
    .line 522
    const/4 v13, 0x0

    .line 523
    goto :goto_c

    .line 524
    :cond_11
    move/from16 v13, v20

    .line 525
    .line 526
    goto :goto_c

    .line 527
    :cond_12
    const/4 v2, 0x2

    .line 528
    const/16 v13, -0x32

    .line 529
    .line 530
    :goto_c
    neg-int v13, v13

    .line 531
    move/from16 v26, v3

    .line 532
    .line 533
    move/from16 v20, v13

    .line 534
    .line 535
    goto :goto_d

    .line 536
    :cond_13
    move/from16 v26, v3

    .line 537
    .line 538
    move v3, v2

    .line 539
    const/4 v2, 0x2

    .line 540
    if-eq v13, v3, :cond_14

    .line 541
    .line 542
    if-eq v13, v2, :cond_15

    .line 543
    .line 544
    const/16 v20, 0x0

    .line 545
    .line 546
    goto :goto_d

    .line 547
    :cond_14
    const/16 v20, -0x32

    .line 548
    .line 549
    :cond_15
    :goto_d
    move-object/from16 v31, v11

    .line 550
    .line 551
    const/4 v2, 0x0

    .line 552
    goto :goto_f

    .line 553
    :cond_16
    move/from16 v26, v3

    .line 554
    .line 555
    cmpl-float v2, v13, v22

    .line 556
    .line 557
    const-string v3, "%.2fem"

    .line 558
    .line 559
    if-ltz v2, :cond_17

    .line 560
    .line 561
    mul-float v13, v13, v17

    .line 562
    .line 563
    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 564
    .line 565
    .line 566
    move-result-object v2

    .line 567
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 568
    .line 569
    .line 570
    move-result-object v2

    .line 571
    sget-object v11, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 572
    .line 573
    invoke-static {v11, v3, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 574
    .line 575
    .line 576
    move-result-object v11

    .line 577
    move-object/from16 v31, v11

    .line 578
    .line 579
    const/4 v2, 0x0

    .line 580
    :goto_e
    const/16 v20, 0x0

    .line 581
    .line 582
    goto :goto_f

    .line 583
    :cond_17
    neg-float v2, v13

    .line 584
    sub-float v2, v2, v21

    .line 585
    .line 586
    mul-float v2, v2, v17

    .line 587
    .line 588
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 589
    .line 590
    .line 591
    move-result-object v2

    .line 592
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 593
    .line 594
    .line 595
    move-result-object v2

    .line 596
    sget-object v11, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 597
    .line 598
    invoke-static {v11, v3, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    move-result-object v11

    .line 602
    move-object/from16 v31, v11

    .line 603
    .line 604
    const/4 v2, 0x1

    .line 605
    goto :goto_e

    .line 606
    :cond_18
    move/from16 v26, v3

    .line 607
    .line 608
    iget v2, v1, Landroidx/media3/ui/c;->g:F

    .line 609
    .line 610
    sub-float v21, v21, v2

    .line 611
    .line 612
    mul-float v21, v21, v24

    .line 613
    .line 614
    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 615
    .line 616
    .line 617
    move-result-object v2

    .line 618
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 619
    .line 620
    .line 621
    move-result-object v2

    .line 622
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 623
    .line 624
    invoke-static {v3, v14, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 625
    .line 626
    .line 627
    move-result-object v11

    .line 628
    goto :goto_d

    .line 629
    :goto_f
    iget v3, v5, LB3/a;->j:F

    .line 630
    .line 631
    cmpl-float v11, v3, v18

    .line 632
    .line 633
    if-eqz v11, :cond_19

    .line 634
    .line 635
    mul-float v3, v3, v24

    .line 636
    .line 637
    goto :goto_10

    .line 638
    :cond_19
    move/from16 v3, v24

    .line 639
    .line 640
    :goto_10
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 641
    .line 642
    .line 643
    move-result-object v3

    .line 644
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 645
    .line 646
    .line 647
    move-result-object v3

    .line 648
    sget-object v11, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 649
    .line 650
    invoke-static {v11, v14, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 651
    .line 652
    .line 653
    move-result-object v33

    .line 654
    const-string v3, "start"

    .line 655
    .line 656
    const-string v11, "end"

    .line 657
    .line 658
    const-string v13, "center"

    .line 659
    .line 660
    iget v14, v5, LB3/a;->i:I

    .line 661
    .line 662
    if-eqz v14, :cond_1b

    .line 663
    .line 664
    move/from16 v18, v2

    .line 665
    .line 666
    const/4 v2, 0x2

    .line 667
    if-eq v14, v2, :cond_1a

    .line 668
    .line 669
    move-object/from16 v34, v13

    .line 670
    .line 671
    :goto_11
    const/4 v14, 0x1

    .line 672
    goto :goto_12

    .line 673
    :cond_1a
    move-object/from16 v34, v11

    .line 674
    .line 675
    goto :goto_11

    .line 676
    :cond_1b
    move/from16 v18, v2

    .line 677
    .line 678
    const/4 v2, 0x2

    .line 679
    move-object/from16 v34, v3

    .line 680
    .line 681
    goto :goto_11

    .line 682
    :goto_12
    if-eq v15, v14, :cond_1d

    .line 683
    .line 684
    if-eq v15, v2, :cond_1c

    .line 685
    .line 686
    const-string v2, "horizontal-tb"

    .line 687
    .line 688
    :goto_13
    move-object/from16 v35, v2

    .line 689
    .line 690
    goto :goto_14

    .line 691
    :cond_1c
    const-string v2, "vertical-lr"

    .line 692
    .line 693
    goto :goto_13

    .line 694
    :cond_1d
    const-string v2, "vertical-rl"

    .line 695
    .line 696
    goto :goto_13

    .line 697
    :goto_14
    iget v2, v5, LB3/a;->n:I

    .line 698
    .line 699
    iget v14, v5, LB3/a;->o:F

    .line 700
    .line 701
    invoke-virtual {v1, v14, v2}, Landroidx/media3/ui/c;->b(FI)Ljava/lang/String;

    .line 702
    .line 703
    .line 704
    move-result-object v36

    .line 705
    iget-boolean v2, v5, LB3/a;->l:Z

    .line 706
    .line 707
    if-eqz v2, :cond_1e

    .line 708
    .line 709
    iget v2, v5, LB3/a;->m:I

    .line 710
    .line 711
    goto :goto_15

    .line 712
    :cond_1e
    iget-object v2, v1, Landroidx/media3/ui/c;->d:LL4/b;

    .line 713
    .line 714
    iget v2, v2, LL4/b;->c:I

    .line 715
    .line 716
    :goto_15
    invoke-static {v2}, LE/a;->p(I)Ljava/lang/String;

    .line 717
    .line 718
    .line 719
    move-result-object v37

    .line 720
    const-string v2, "top"

    .line 721
    .line 722
    const-string v14, "left"

    .line 723
    .line 724
    const-string v21, "right"

    .line 725
    .line 726
    const-string v23, "bottom"

    .line 727
    .line 728
    const/4 v1, 0x1

    .line 729
    if-eq v15, v1, :cond_24

    .line 730
    .line 731
    const/4 v1, 0x2

    .line 732
    if-eq v15, v1, :cond_21

    .line 733
    .line 734
    if-eqz v18, :cond_1f

    .line 735
    .line 736
    move-object/from16 v2, v23

    .line 737
    .line 738
    :cond_1f
    if-eqz v9, :cond_20

    .line 739
    .line 740
    move-object/from16 v14, v21

    .line 741
    .line 742
    :cond_20
    move-object/from16 v30, v2

    .line 743
    .line 744
    move-object/from16 v28, v14

    .line 745
    .line 746
    :goto_16
    const/4 v2, 0x2

    .line 747
    goto :goto_19

    .line 748
    :cond_21
    if-eqz v18, :cond_22

    .line 749
    .line 750
    move-object/from16 v14, v21

    .line 751
    .line 752
    :cond_22
    if-eqz v9, :cond_23

    .line 753
    .line 754
    :goto_17
    move-object/from16 v2, v23

    .line 755
    .line 756
    :cond_23
    move-object/from16 v28, v2

    .line 757
    .line 758
    move-object/from16 v30, v14

    .line 759
    .line 760
    goto :goto_16

    .line 761
    :cond_24
    if-eqz v18, :cond_25

    .line 762
    .line 763
    goto :goto_18

    .line 764
    :cond_25
    move-object/from16 v14, v21

    .line 765
    .line 766
    :goto_18
    if-eqz v9, :cond_23

    .line 767
    .line 768
    goto :goto_17

    .line 769
    :goto_19
    if-eq v15, v2, :cond_27

    .line 770
    .line 771
    const/4 v1, 0x1

    .line 772
    if-ne v15, v1, :cond_26

    .line 773
    .line 774
    goto :goto_1b

    .line 775
    :cond_26
    const-string v1, "width"

    .line 776
    .line 777
    :goto_1a
    move-object/from16 v32, v1

    .line 778
    .line 779
    goto :goto_1c

    .line 780
    :cond_27
    :goto_1b
    const-string v1, "height"

    .line 781
    .line 782
    move/from16 v32, v20

    .line 783
    .line 784
    move/from16 v20, v7

    .line 785
    .line 786
    move/from16 v7, v32

    .line 787
    .line 788
    goto :goto_1a

    .line 789
    :goto_1c
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 790
    .line 791
    .line 792
    move-result-object v1

    .line 793
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 794
    .line 795
    .line 796
    move-result-object v1

    .line 797
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 798
    .line 799
    .line 800
    move-result-object v1

    .line 801
    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    .line 802
    .line 803
    sget-object v2, Landroidx/media3/ui/b;->a:Ljava/util/regex/Pattern;

    .line 804
    .line 805
    const-string v2, ";\'>"

    .line 806
    .line 807
    iget-object v9, v5, LB3/a;->a:Ljava/lang/CharSequence;

    .line 808
    .line 809
    if-nez v9, :cond_28

    .line 810
    .line 811
    new-instance v1, Landroidx/media3/ui/b$a;

    .line 812
    .line 813
    sget-object v9, LUf/m0;->g:LUf/m0;

    .line 814
    .line 815
    invoke-direct {v1, v8, v9}, Landroidx/media3/ui/b$a;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 816
    .line 817
    .line 818
    :goto_1d
    move-object/from16 v18, v0

    .line 819
    .line 820
    move-object/from16 v23, v3

    .line 821
    .line 822
    move-object/from16 v41, v6

    .line 823
    .line 824
    move/from16 v38, v7

    .line 825
    .line 826
    move-object/from16 v42, v8

    .line 827
    .line 828
    move/from16 v40, v10

    .line 829
    .line 830
    move-object/from16 v43, v11

    .line 831
    .line 832
    const/4 v10, 0x3

    .line 833
    goto/16 :goto_2f

    .line 834
    .line 835
    :cond_28
    instance-of v14, v9, Landroid/text/Spanned;

    .line 836
    .line 837
    if-nez v14, :cond_29

    .line 838
    .line 839
    new-instance v1, Landroidx/media3/ui/b$a;

    .line 840
    .line 841
    invoke-static {v9}, Landroidx/media3/ui/b;->a(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 842
    .line 843
    .line 844
    move-result-object v9

    .line 845
    sget-object v14, LUf/m0;->g:LUf/m0;

    .line 846
    .line 847
    invoke-direct {v1, v9, v14}, Landroidx/media3/ui/b$a;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 848
    .line 849
    .line 850
    goto :goto_1d

    .line 851
    :cond_29
    check-cast v9, Landroid/text/Spanned;

    .line 852
    .line 853
    new-instance v14, Ljava/util/HashSet;

    .line 854
    .line 855
    invoke-direct {v14}, Ljava/util/HashSet;-><init>()V

    .line 856
    .line 857
    .line 858
    move-object/from16 v18, v0

    .line 859
    .line 860
    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    .line 861
    .line 862
    .line 863
    move-result v0

    .line 864
    move/from16 v21, v1

    .line 865
    .line 866
    const-class v1, Landroid/text/style/BackgroundColorSpan;

    .line 867
    .line 868
    move-object/from16 v23, v3

    .line 869
    .line 870
    const/4 v3, 0x0

    .line 871
    invoke-interface {v9, v3, v0, v1}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 872
    .line 873
    .line 874
    move-result-object v0

    .line 875
    check-cast v0, [Landroid/text/style/BackgroundColorSpan;

    .line 876
    .line 877
    array-length v1, v0

    .line 878
    const/4 v3, 0x0

    .line 879
    :goto_1e
    if-ge v3, v1, :cond_2a

    .line 880
    .line 881
    aget-object v27, v0, v3

    .line 882
    .line 883
    invoke-virtual/range {v27 .. v27}, Landroid/text/style/BackgroundColorSpan;->getBackgroundColor()I

    .line 884
    .line 885
    .line 886
    move-result v27

    .line 887
    move-object/from16 v29, v0

    .line 888
    .line 889
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 890
    .line 891
    .line 892
    move-result-object v0

    .line 893
    invoke-virtual {v14, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 894
    .line 895
    .line 896
    const/16 v25, 0x1

    .line 897
    .line 898
    add-int/lit8 v3, v3, 0x1

    .line 899
    .line 900
    move-object/from16 v0, v29

    .line 901
    .line 902
    goto :goto_1e

    .line 903
    :cond_2a
    new-instance v0, Ljava/util/HashMap;

    .line 904
    .line 905
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 906
    .line 907
    .line 908
    invoke-virtual {v14}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 909
    .line 910
    .line 911
    move-result-object v1

    .line 912
    :goto_1f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 913
    .line 914
    .line 915
    move-result v3

    .line 916
    if-eqz v3, :cond_2b

    .line 917
    .line 918
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 919
    .line 920
    .line 921
    move-result-object v3

    .line 922
    check-cast v3, Ljava/lang/Integer;

    .line 923
    .line 924
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 925
    .line 926
    .line 927
    move-result v3

    .line 928
    const-string v14, "bg_"

    .line 929
    .line 930
    invoke-static {v3, v14}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 931
    .line 932
    .line 933
    move-result-object v14

    .line 934
    move-object/from16 v27, v1

    .line 935
    .line 936
    const-string v1, "."

    .line 937
    .line 938
    move/from16 v29, v3

    .line 939
    .line 940
    const-string v3, ",."

    .line 941
    .line 942
    move/from16 v38, v7

    .line 943
    .line 944
    const-string v7, " *"

    .line 945
    .line 946
    invoke-static {v1, v14, v3, v14, v7}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 947
    .line 948
    .line 949
    move-result-object v1

    .line 950
    invoke-static/range {v29 .. v29}, LE/a;->p(I)Ljava/lang/String;

    .line 951
    .line 952
    .line 953
    move-result-object v3

    .line 954
    sget v7, LC3/d0;->a:I

    .line 955
    .line 956
    sget-object v7, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 957
    .line 958
    new-instance v7, Ljava/lang/StringBuilder;

    .line 959
    .line 960
    const-string v14, "background-color:"

    .line 961
    .line 962
    invoke-direct {v7, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 963
    .line 964
    .line 965
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 966
    .line 967
    .line 968
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 969
    .line 970
    .line 971
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 972
    .line 973
    .line 974
    move-result-object v3

    .line 975
    invoke-virtual {v0, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 976
    .line 977
    .line 978
    move-object/from16 v1, v27

    .line 979
    .line 980
    move/from16 v7, v38

    .line 981
    .line 982
    goto :goto_1f

    .line 983
    :cond_2b
    move/from16 v38, v7

    .line 984
    .line 985
    new-instance v1, Landroid/util/SparseArray;

    .line 986
    .line 987
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 988
    .line 989
    .line 990
    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    .line 991
    .line 992
    .line 993
    move-result v3

    .line 994
    const-class v7, Ljava/lang/Object;

    .line 995
    .line 996
    const/4 v14, 0x0

    .line 997
    invoke-interface {v9, v14, v3, v7}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 998
    .line 999
    .line 1000
    move-result-object v3

    .line 1001
    array-length v7, v3

    .line 1002
    :goto_20
    if-ge v14, v7, :cond_52

    .line 1003
    .line 1004
    move-object/from16 v27, v3

    .line 1005
    .line 1006
    aget-object v3, v27, v14

    .line 1007
    .line 1008
    move-object/from16 v41, v6

    .line 1009
    .line 1010
    instance-of v6, v3, Landroid/text/style/StrikethroughSpan;

    .line 1011
    .line 1012
    if-eqz v6, :cond_2c

    .line 1013
    .line 1014
    const-string v29, "<span style=\'text-decoration:line-through;\'>"

    .line 1015
    .line 1016
    move-object/from16 v39, v29

    .line 1017
    .line 1018
    move/from16 v29, v6

    .line 1019
    .line 1020
    move-object/from16 v6, v39

    .line 1021
    .line 1022
    move/from16 v39, v7

    .line 1023
    .line 1024
    :goto_21
    move-object/from16 v42, v8

    .line 1025
    .line 1026
    :goto_22
    move/from16 v40, v10

    .line 1027
    .line 1028
    move-object/from16 v43, v11

    .line 1029
    .line 1030
    goto/16 :goto_28

    .line 1031
    .line 1032
    :cond_2c
    move/from16 v29, v6

    .line 1033
    .line 1034
    instance-of v6, v3, Landroid/text/style/ForegroundColorSpan;

    .line 1035
    .line 1036
    if-eqz v6, :cond_2d

    .line 1037
    .line 1038
    move-object v6, v3

    .line 1039
    check-cast v6, Landroid/text/style/ForegroundColorSpan;

    .line 1040
    .line 1041
    invoke-virtual {v6}, Landroid/text/style/ForegroundColorSpan;->getForegroundColor()I

    .line 1042
    .line 1043
    .line 1044
    move-result v6

    .line 1045
    invoke-static {v6}, LE/a;->p(I)Ljava/lang/String;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v6

    .line 1049
    sget v39, LC3/d0;->a:I

    .line 1050
    .line 1051
    sget-object v39, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 1052
    .line 1053
    move/from16 v39, v7

    .line 1054
    .line 1055
    const-string v7, "<span style=\'color:"

    .line 1056
    .line 1057
    invoke-static {v7, v6, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v6

    .line 1061
    goto :goto_21

    .line 1062
    :cond_2d
    move/from16 v39, v7

    .line 1063
    .line 1064
    instance-of v6, v3, Landroid/text/style/BackgroundColorSpan;

    .line 1065
    .line 1066
    if-eqz v6, :cond_2e

    .line 1067
    .line 1068
    move-object v6, v3

    .line 1069
    check-cast v6, Landroid/text/style/BackgroundColorSpan;

    .line 1070
    .line 1071
    invoke-virtual {v6}, Landroid/text/style/BackgroundColorSpan;->getBackgroundColor()I

    .line 1072
    .line 1073
    .line 1074
    move-result v6

    .line 1075
    sget v7, LC3/d0;->a:I

    .line 1076
    .line 1077
    sget-object v7, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 1078
    .line 1079
    const-string v7, "<span class=\'bg_"

    .line 1080
    .line 1081
    move-object/from16 v42, v8

    .line 1082
    .line 1083
    const-string v8, "\'>"

    .line 1084
    .line 1085
    invoke-static {v6, v7, v8}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1086
    .line 1087
    .line 1088
    move-result-object v6

    .line 1089
    goto :goto_22

    .line 1090
    :cond_2e
    move-object/from16 v42, v8

    .line 1091
    .line 1092
    instance-of v6, v3, LB3/e;

    .line 1093
    .line 1094
    if-eqz v6, :cond_2f

    .line 1095
    .line 1096
    const-string v6, "<span style=\'text-combine-upright:all;\'>"

    .line 1097
    .line 1098
    goto :goto_22

    .line 1099
    :cond_2f
    instance-of v6, v3, Landroid/text/style/AbsoluteSizeSpan;

    .line 1100
    .line 1101
    if-eqz v6, :cond_31

    .line 1102
    .line 1103
    move-object v6, v3

    .line 1104
    check-cast v6, Landroid/text/style/AbsoluteSizeSpan;

    .line 1105
    .line 1106
    invoke-virtual {v6}, Landroid/text/style/AbsoluteSizeSpan;->getDip()Z

    .line 1107
    .line 1108
    .line 1109
    move-result v7

    .line 1110
    if-eqz v7, :cond_30

    .line 1111
    .line 1112
    invoke-virtual {v6}, Landroid/text/style/AbsoluteSizeSpan;->getSize()I

    .line 1113
    .line 1114
    .line 1115
    move-result v6

    .line 1116
    int-to-float v6, v6

    .line 1117
    goto :goto_23

    .line 1118
    :cond_30
    invoke-virtual {v6}, Landroid/text/style/AbsoluteSizeSpan;->getSize()I

    .line 1119
    .line 1120
    .line 1121
    move-result v6

    .line 1122
    int-to-float v6, v6

    .line 1123
    div-float v6, v6, v21

    .line 1124
    .line 1125
    :goto_23
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1126
    .line 1127
    .line 1128
    move-result-object v6

    .line 1129
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 1130
    .line 1131
    .line 1132
    move-result-object v6

    .line 1133
    sget v7, LC3/d0;->a:I

    .line 1134
    .line 1135
    sget-object v7, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 1136
    .line 1137
    const-string v8, "<span style=\'font-size:%.2fpx;\'>"

    .line 1138
    .line 1139
    invoke-static {v7, v8, v6}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1140
    .line 1141
    .line 1142
    move-result-object v6

    .line 1143
    goto :goto_22

    .line 1144
    :cond_31
    instance-of v6, v3, Landroid/text/style/RelativeSizeSpan;

    .line 1145
    .line 1146
    if-eqz v6, :cond_32

    .line 1147
    .line 1148
    move-object v6, v3

    .line 1149
    check-cast v6, Landroid/text/style/RelativeSizeSpan;

    .line 1150
    .line 1151
    invoke-virtual {v6}, Landroid/text/style/RelativeSizeSpan;->getSizeChange()F

    .line 1152
    .line 1153
    .line 1154
    move-result v6

    .line 1155
    mul-float v6, v6, v24

    .line 1156
    .line 1157
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v6

    .line 1161
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 1162
    .line 1163
    .line 1164
    move-result-object v6

    .line 1165
    sget v7, LC3/d0;->a:I

    .line 1166
    .line 1167
    sget-object v7, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 1168
    .line 1169
    const-string v8, "<span style=\'font-size:%.2f%%;\'>"

    .line 1170
    .line 1171
    invoke-static {v7, v8, v6}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1172
    .line 1173
    .line 1174
    move-result-object v6

    .line 1175
    goto/16 :goto_22

    .line 1176
    .line 1177
    :cond_32
    instance-of v6, v3, Landroid/text/style/TypefaceSpan;

    .line 1178
    .line 1179
    if-eqz v6, :cond_34

    .line 1180
    .line 1181
    move-object v6, v3

    .line 1182
    check-cast v6, Landroid/text/style/TypefaceSpan;

    .line 1183
    .line 1184
    invoke-virtual {v6}, Landroid/text/style/TypefaceSpan;->getFamily()Ljava/lang/String;

    .line 1185
    .line 1186
    .line 1187
    move-result-object v6

    .line 1188
    if-eqz v6, :cond_33

    .line 1189
    .line 1190
    sget v7, LC3/d0;->a:I

    .line 1191
    .line 1192
    sget-object v7, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 1193
    .line 1194
    const-string v7, "<span style=\'font-family:\""

    .line 1195
    .line 1196
    const-string v8, "\";\'>"

    .line 1197
    .line 1198
    invoke-static {v7, v6, v8}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v6

    .line 1202
    goto/16 :goto_22

    .line 1203
    .line 1204
    :cond_33
    :goto_24
    move/from16 v40, v10

    .line 1205
    .line 1206
    move-object/from16 v43, v11

    .line 1207
    .line 1208
    move-object/from16 v6, v16

    .line 1209
    .line 1210
    goto/16 :goto_28

    .line 1211
    .line 1212
    :cond_34
    instance-of v6, v3, Landroid/text/style/StyleSpan;

    .line 1213
    .line 1214
    if-eqz v6, :cond_38

    .line 1215
    .line 1216
    move-object v6, v3

    .line 1217
    check-cast v6, Landroid/text/style/StyleSpan;

    .line 1218
    .line 1219
    invoke-virtual {v6}, Landroid/text/style/StyleSpan;->getStyle()I

    .line 1220
    .line 1221
    .line 1222
    move-result v6

    .line 1223
    const/4 v7, 0x1

    .line 1224
    if-eq v6, v7, :cond_37

    .line 1225
    .line 1226
    const/4 v7, 0x2

    .line 1227
    if-eq v6, v7, :cond_36

    .line 1228
    .line 1229
    const/4 v7, 0x3

    .line 1230
    if-eq v6, v7, :cond_35

    .line 1231
    .line 1232
    goto :goto_24

    .line 1233
    :cond_35
    const-string v6, "<b><i>"

    .line 1234
    .line 1235
    goto/16 :goto_22

    .line 1236
    .line 1237
    :cond_36
    const-string v6, "<i>"

    .line 1238
    .line 1239
    goto/16 :goto_22

    .line 1240
    .line 1241
    :cond_37
    const-string v6, "<b>"

    .line 1242
    .line 1243
    goto/16 :goto_22

    .line 1244
    .line 1245
    :cond_38
    instance-of v6, v3, LB3/g;

    .line 1246
    .line 1247
    if-eqz v6, :cond_3c

    .line 1248
    .line 1249
    move-object v6, v3

    .line 1250
    check-cast v6, LB3/g;

    .line 1251
    .line 1252
    iget v6, v6, LB3/g;->b:I

    .line 1253
    .line 1254
    const/4 v7, -0x1

    .line 1255
    if-eq v6, v7, :cond_3b

    .line 1256
    .line 1257
    const/4 v7, 0x1

    .line 1258
    if-eq v6, v7, :cond_3a

    .line 1259
    .line 1260
    const/4 v7, 0x2

    .line 1261
    if-eq v6, v7, :cond_39

    .line 1262
    .line 1263
    goto :goto_24

    .line 1264
    :cond_39
    const-string v6, "<ruby style=\'ruby-position:under;\'>"

    .line 1265
    .line 1266
    goto/16 :goto_22

    .line 1267
    .line 1268
    :cond_3a
    const-string v6, "<ruby style=\'ruby-position:over;\'>"

    .line 1269
    .line 1270
    goto/16 :goto_22

    .line 1271
    .line 1272
    :cond_3b
    const-string v6, "<ruby style=\'ruby-position:unset;\'>"

    .line 1273
    .line 1274
    goto/16 :goto_22

    .line 1275
    .line 1276
    :cond_3c
    instance-of v6, v3, Landroid/text/style/UnderlineSpan;

    .line 1277
    .line 1278
    if-eqz v6, :cond_3d

    .line 1279
    .line 1280
    const-string v6, "<u>"

    .line 1281
    .line 1282
    goto/16 :goto_22

    .line 1283
    .line 1284
    :cond_3d
    instance-of v6, v3, LB3/i;

    .line 1285
    .line 1286
    if-eqz v6, :cond_33

    .line 1287
    .line 1288
    move-object v6, v3

    .line 1289
    check-cast v6, LB3/i;

    .line 1290
    .line 1291
    iget v7, v6, LB3/i;->a:I

    .line 1292
    .line 1293
    new-instance v8, Ljava/lang/StringBuilder;

    .line 1294
    .line 1295
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 1296
    .line 1297
    .line 1298
    move/from16 v40, v10

    .line 1299
    .line 1300
    iget v10, v6, LB3/i;->b:I

    .line 1301
    .line 1302
    move-object/from16 v43, v11

    .line 1303
    .line 1304
    const/4 v11, 0x1

    .line 1305
    if-eq v10, v11, :cond_3f

    .line 1306
    .line 1307
    const/4 v11, 0x2

    .line 1308
    if-eq v10, v11, :cond_3e

    .line 1309
    .line 1310
    goto :goto_25

    .line 1311
    :cond_3e
    const-string v10, "open "

    .line 1312
    .line 1313
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1314
    .line 1315
    .line 1316
    goto :goto_25

    .line 1317
    :cond_3f
    const/4 v11, 0x2

    .line 1318
    const-string v10, "filled "

    .line 1319
    .line 1320
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1321
    .line 1322
    .line 1323
    :goto_25
    if-eqz v7, :cond_43

    .line 1324
    .line 1325
    const/4 v10, 0x1

    .line 1326
    if-eq v7, v10, :cond_42

    .line 1327
    .line 1328
    if-eq v7, v11, :cond_41

    .line 1329
    .line 1330
    const/4 v10, 0x3

    .line 1331
    if-eq v7, v10, :cond_40

    .line 1332
    .line 1333
    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1334
    .line 1335
    .line 1336
    goto :goto_26

    .line 1337
    :cond_40
    const-string v7, "sesame"

    .line 1338
    .line 1339
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1340
    .line 1341
    .line 1342
    goto :goto_26

    .line 1343
    :cond_41
    const-string v7, "dot"

    .line 1344
    .line 1345
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1346
    .line 1347
    .line 1348
    goto :goto_26

    .line 1349
    :cond_42
    const-string v7, "circle"

    .line 1350
    .line 1351
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1352
    .line 1353
    .line 1354
    goto :goto_26

    .line 1355
    :cond_43
    const-string v7, "none"

    .line 1356
    .line 1357
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1358
    .line 1359
    .line 1360
    :goto_26
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1361
    .line 1362
    .line 1363
    move-result-object v7

    .line 1364
    iget v6, v6, LB3/i;->c:I

    .line 1365
    .line 1366
    const/4 v11, 0x2

    .line 1367
    if-eq v6, v11, :cond_44

    .line 1368
    .line 1369
    const-string v6, "over right"

    .line 1370
    .line 1371
    goto :goto_27

    .line 1372
    :cond_44
    const-string v6, "under left"

    .line 1373
    .line 1374
    :goto_27
    filled-new-array {v7, v6}, [Ljava/lang/Object;

    .line 1375
    .line 1376
    .line 1377
    move-result-object v6

    .line 1378
    sget v7, LC3/d0;->a:I

    .line 1379
    .line 1380
    sget-object v7, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 1381
    .line 1382
    const-string v8, "<span style=\'-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;\'>"

    .line 1383
    .line 1384
    invoke-static {v7, v8, v6}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1385
    .line 1386
    .line 1387
    move-result-object v6

    .line 1388
    :goto_28
    const-string v7, "</span>"

    .line 1389
    .line 1390
    if-nez v29, :cond_46

    .line 1391
    .line 1392
    instance-of v8, v3, Landroid/text/style/ForegroundColorSpan;

    .line 1393
    .line 1394
    if-nez v8, :cond_46

    .line 1395
    .line 1396
    instance-of v8, v3, Landroid/text/style/BackgroundColorSpan;

    .line 1397
    .line 1398
    if-nez v8, :cond_46

    .line 1399
    .line 1400
    instance-of v8, v3, LB3/e;

    .line 1401
    .line 1402
    if-nez v8, :cond_46

    .line 1403
    .line 1404
    instance-of v8, v3, Landroid/text/style/AbsoluteSizeSpan;

    .line 1405
    .line 1406
    if-nez v8, :cond_46

    .line 1407
    .line 1408
    instance-of v8, v3, Landroid/text/style/RelativeSizeSpan;

    .line 1409
    .line 1410
    if-nez v8, :cond_46

    .line 1411
    .line 1412
    instance-of v8, v3, LB3/i;

    .line 1413
    .line 1414
    if-eqz v8, :cond_45

    .line 1415
    .line 1416
    goto :goto_29

    .line 1417
    :cond_45
    instance-of v8, v3, Landroid/text/style/TypefaceSpan;

    .line 1418
    .line 1419
    if-eqz v8, :cond_48

    .line 1420
    .line 1421
    move-object v8, v3

    .line 1422
    check-cast v8, Landroid/text/style/TypefaceSpan;

    .line 1423
    .line 1424
    invoke-virtual {v8}, Landroid/text/style/TypefaceSpan;->getFamily()Ljava/lang/String;

    .line 1425
    .line 1426
    .line 1427
    move-result-object v8

    .line 1428
    if-eqz v8, :cond_47

    .line 1429
    .line 1430
    :cond_46
    :goto_29
    const/4 v10, 0x3

    .line 1431
    goto :goto_2b

    .line 1432
    :cond_47
    move-object/from16 v7, v16

    .line 1433
    .line 1434
    goto :goto_29

    .line 1435
    :cond_48
    instance-of v7, v3, Landroid/text/style/StyleSpan;

    .line 1436
    .line 1437
    if-eqz v7, :cond_4c

    .line 1438
    .line 1439
    move-object v7, v3

    .line 1440
    check-cast v7, Landroid/text/style/StyleSpan;

    .line 1441
    .line 1442
    invoke-virtual {v7}, Landroid/text/style/StyleSpan;->getStyle()I

    .line 1443
    .line 1444
    .line 1445
    move-result v7

    .line 1446
    const/4 v10, 0x1

    .line 1447
    if-eq v7, v10, :cond_4b

    .line 1448
    .line 1449
    const/4 v11, 0x2

    .line 1450
    if-eq v7, v11, :cond_4a

    .line 1451
    .line 1452
    const/4 v10, 0x3

    .line 1453
    if-eq v7, v10, :cond_49

    .line 1454
    .line 1455
    goto :goto_2a

    .line 1456
    :cond_49
    const-string v7, "</i></b>"

    .line 1457
    .line 1458
    goto :goto_2b

    .line 1459
    :cond_4a
    const/4 v10, 0x3

    .line 1460
    const-string v7, "</i>"

    .line 1461
    .line 1462
    goto :goto_2b

    .line 1463
    :cond_4b
    const/4 v10, 0x3

    .line 1464
    const-string v7, "</b>"

    .line 1465
    .line 1466
    goto :goto_2b

    .line 1467
    :cond_4c
    const/4 v10, 0x3

    .line 1468
    instance-of v7, v3, LB3/g;

    .line 1469
    .line 1470
    if-eqz v7, :cond_4d

    .line 1471
    .line 1472
    move-object v7, v3

    .line 1473
    check-cast v7, LB3/g;

    .line 1474
    .line 1475
    new-instance v8, Ljava/lang/StringBuilder;

    .line 1476
    .line 1477
    const-string v11, "<rt>"

    .line 1478
    .line 1479
    invoke-direct {v8, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1480
    .line 1481
    .line 1482
    iget-object v7, v7, LB3/g;->a:Ljava/lang/String;

    .line 1483
    .line 1484
    invoke-static {v7}, Landroidx/media3/ui/b;->a(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 1485
    .line 1486
    .line 1487
    move-result-object v7

    .line 1488
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1489
    .line 1490
    .line 1491
    const-string v7, "</rt></ruby>"

    .line 1492
    .line 1493
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1494
    .line 1495
    .line 1496
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1497
    .line 1498
    .line 1499
    move-result-object v7

    .line 1500
    goto :goto_2b

    .line 1501
    :cond_4d
    instance-of v7, v3, Landroid/text/style/UnderlineSpan;

    .line 1502
    .line 1503
    if-eqz v7, :cond_4e

    .line 1504
    .line 1505
    const-string v7, "</u>"

    .line 1506
    .line 1507
    goto :goto_2b

    .line 1508
    :cond_4e
    :goto_2a
    move-object/from16 v7, v16

    .line 1509
    .line 1510
    :goto_2b
    invoke-interface {v9, v3}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 1511
    .line 1512
    .line 1513
    move-result v8

    .line 1514
    invoke-interface {v9, v3}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 1515
    .line 1516
    .line 1517
    move-result v3

    .line 1518
    if-eqz v6, :cond_51

    .line 1519
    .line 1520
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1521
    .line 1522
    .line 1523
    new-instance v11, Landroidx/media3/ui/b$b;

    .line 1524
    .line 1525
    invoke-direct {v11, v8, v3, v6, v7}, Landroidx/media3/ui/b$b;-><init>(IILjava/lang/String;Ljava/lang/String;)V

    .line 1526
    .line 1527
    .line 1528
    invoke-virtual {v1, v8}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 1529
    .line 1530
    .line 1531
    move-result-object v6

    .line 1532
    check-cast v6, Landroidx/media3/ui/b$c;

    .line 1533
    .line 1534
    if-nez v6, :cond_4f

    .line 1535
    .line 1536
    new-instance v6, Landroidx/media3/ui/b$c;

    .line 1537
    .line 1538
    invoke-direct {v6}, Landroidx/media3/ui/b$c;-><init>()V

    .line 1539
    .line 1540
    .line 1541
    invoke-virtual {v1, v8, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 1542
    .line 1543
    .line 1544
    :cond_4f
    iget-object v6, v6, Landroidx/media3/ui/b$c;->a:Ljava/util/ArrayList;

    .line 1545
    .line 1546
    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1547
    .line 1548
    .line 1549
    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 1550
    .line 1551
    .line 1552
    move-result-object v6

    .line 1553
    check-cast v6, Landroidx/media3/ui/b$c;

    .line 1554
    .line 1555
    if-nez v6, :cond_50

    .line 1556
    .line 1557
    new-instance v6, Landroidx/media3/ui/b$c;

    .line 1558
    .line 1559
    invoke-direct {v6}, Landroidx/media3/ui/b$c;-><init>()V

    .line 1560
    .line 1561
    .line 1562
    invoke-virtual {v1, v3, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 1563
    .line 1564
    .line 1565
    :cond_50
    iget-object v3, v6, Landroidx/media3/ui/b$c;->b:Ljava/util/ArrayList;

    .line 1566
    .line 1567
    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1568
    .line 1569
    .line 1570
    :cond_51
    const/16 v25, 0x1

    .line 1571
    .line 1572
    add-int/lit8 v14, v14, 0x1

    .line 1573
    .line 1574
    move-object/from16 v3, v27

    .line 1575
    .line 1576
    move/from16 v7, v39

    .line 1577
    .line 1578
    move/from16 v10, v40

    .line 1579
    .line 1580
    move-object/from16 v6, v41

    .line 1581
    .line 1582
    move-object/from16 v8, v42

    .line 1583
    .line 1584
    move-object/from16 v11, v43

    .line 1585
    .line 1586
    goto/16 :goto_20

    .line 1587
    .line 1588
    :cond_52
    move-object/from16 v41, v6

    .line 1589
    .line 1590
    move-object/from16 v42, v8

    .line 1591
    .line 1592
    move/from16 v40, v10

    .line 1593
    .line 1594
    move-object/from16 v43, v11

    .line 1595
    .line 1596
    const/4 v10, 0x3

    .line 1597
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1598
    .line 1599
    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    .line 1600
    .line 1601
    .line 1602
    move-result v6

    .line 1603
    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 1604
    .line 1605
    .line 1606
    const/4 v6, 0x0

    .line 1607
    const/4 v7, 0x0

    .line 1608
    :goto_2c
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 1609
    .line 1610
    .line 1611
    move-result v8

    .line 1612
    if-ge v6, v8, :cond_55

    .line 1613
    .line 1614
    invoke-virtual {v1, v6}, Landroid/util/SparseArray;->keyAt(I)I

    .line 1615
    .line 1616
    .line 1617
    move-result v8

    .line 1618
    invoke-interface {v9, v7, v8}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 1619
    .line 1620
    .line 1621
    move-result-object v7

    .line 1622
    invoke-static {v7}, Landroidx/media3/ui/b;->a(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 1623
    .line 1624
    .line 1625
    move-result-object v7

    .line 1626
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1627
    .line 1628
    .line 1629
    invoke-virtual {v1, v8}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 1630
    .line 1631
    .line 1632
    move-result-object v7

    .line 1633
    check-cast v7, Landroidx/media3/ui/b$c;

    .line 1634
    .line 1635
    iget-object v11, v7, Landroidx/media3/ui/b$c;->b:Ljava/util/ArrayList;

    .line 1636
    .line 1637
    sget-object v14, Landroidx/media3/ui/b$b;->f:LL4/j;

    .line 1638
    .line 1639
    invoke-static {v11, v14}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 1640
    .line 1641
    .line 1642
    iget-object v11, v7, Landroidx/media3/ui/b$c;->b:Ljava/util/ArrayList;

    .line 1643
    .line 1644
    invoke-virtual {v11}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1645
    .line 1646
    .line 1647
    move-result-object v11

    .line 1648
    :goto_2d
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 1649
    .line 1650
    .line 1651
    move-result v14

    .line 1652
    if-eqz v14, :cond_53

    .line 1653
    .line 1654
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1655
    .line 1656
    .line 1657
    move-result-object v14

    .line 1658
    check-cast v14, Landroidx/media3/ui/b$b;

    .line 1659
    .line 1660
    iget-object v14, v14, Landroidx/media3/ui/b$b;->d:Ljava/lang/String;

    .line 1661
    .line 1662
    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1663
    .line 1664
    .line 1665
    goto :goto_2d

    .line 1666
    :cond_53
    iget-object v7, v7, Landroidx/media3/ui/b$c;->a:Ljava/util/ArrayList;

    .line 1667
    .line 1668
    sget-object v11, Landroidx/media3/ui/b$b;->e:LBg/d;

    .line 1669
    .line 1670
    invoke-static {v7, v11}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 1671
    .line 1672
    .line 1673
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1674
    .line 1675
    .line 1676
    move-result-object v7

    .line 1677
    :goto_2e
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 1678
    .line 1679
    .line 1680
    move-result v11

    .line 1681
    if-eqz v11, :cond_54

    .line 1682
    .line 1683
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1684
    .line 1685
    .line 1686
    move-result-object v11

    .line 1687
    check-cast v11, Landroidx/media3/ui/b$b;

    .line 1688
    .line 1689
    iget-object v11, v11, Landroidx/media3/ui/b$b;->c:Ljava/lang/String;

    .line 1690
    .line 1691
    invoke-virtual {v3, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1692
    .line 1693
    .line 1694
    goto :goto_2e

    .line 1695
    :cond_54
    const/16 v25, 0x1

    .line 1696
    .line 1697
    add-int/lit8 v6, v6, 0x1

    .line 1698
    .line 1699
    move v7, v8

    .line 1700
    goto :goto_2c

    .line 1701
    :cond_55
    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    .line 1702
    .line 1703
    .line 1704
    move-result v1

    .line 1705
    invoke-interface {v9, v7, v1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 1706
    .line 1707
    .line 1708
    move-result-object v1

    .line 1709
    invoke-static {v1}, Landroidx/media3/ui/b;->a(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 1710
    .line 1711
    .line 1712
    move-result-object v1

    .line 1713
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1714
    .line 1715
    .line 1716
    new-instance v1, Landroidx/media3/ui/b$a;

    .line 1717
    .line 1718
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1719
    .line 1720
    .line 1721
    move-result-object v3

    .line 1722
    invoke-direct {v1, v3, v0}, Landroidx/media3/ui/b$a;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 1723
    .line 1724
    .line 1725
    :goto_2f
    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1726
    .line 1727
    .line 1728
    move-result-object v27

    .line 1729
    invoke-static/range {v40 .. v40}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1730
    .line 1731
    .line 1732
    move-result-object v29

    .line 1733
    invoke-static/range {v38 .. v38}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1734
    .line 1735
    .line 1736
    move-result-object v38

    .line 1737
    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1738
    .line 1739
    .line 1740
    move-result-object v39

    .line 1741
    iget v0, v5, LB3/a;->q:F

    .line 1742
    .line 1743
    cmpl-float v3, v0, v22

    .line 1744
    .line 1745
    if-eqz v3, :cond_58

    .line 1746
    .line 1747
    const/4 v11, 0x2

    .line 1748
    if-eq v15, v11, :cond_57

    .line 1749
    .line 1750
    const/4 v7, 0x1

    .line 1751
    if-ne v15, v7, :cond_56

    .line 1752
    .line 1753
    goto :goto_30

    .line 1754
    :cond_56
    const-string v3, "skewX"

    .line 1755
    .line 1756
    goto :goto_31

    .line 1757
    :cond_57
    :goto_30
    const-string v3, "skewY"

    .line 1758
    .line 1759
    :goto_31
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1760
    .line 1761
    .line 1762
    move-result-object v0

    .line 1763
    filled-new-array {v3, v0}, [Ljava/lang/Object;

    .line 1764
    .line 1765
    .line 1766
    move-result-object v0

    .line 1767
    sget v3, LC3/d0;->a:I

    .line 1768
    .line 1769
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 1770
    .line 1771
    const-string v6, "%s(%.2fdeg)"

    .line 1772
    .line 1773
    invoke-static {v3, v6, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1774
    .line 1775
    .line 1776
    move-result-object v0

    .line 1777
    move-object/from16 v40, v0

    .line 1778
    .line 1779
    goto :goto_32

    .line 1780
    :cond_58
    move-object/from16 v40, v42

    .line 1781
    .line 1782
    :goto_32
    filled-new-array/range {v27 .. v40}, [Ljava/lang/Object;

    .line 1783
    .line 1784
    .line 1785
    move-result-object v0

    .line 1786
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 1787
    .line 1788
    const-string v6, "<div style=\'position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;\'>"

    .line 1789
    .line 1790
    invoke-static {v3, v6, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1791
    .line 1792
    .line 1793
    move-result-object v0

    .line 1794
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1795
    .line 1796
    .line 1797
    iget-object v0, v5, LB3/a;->c:Landroid/text/Layout$Alignment;

    .line 1798
    .line 1799
    if-eqz v0, :cond_59

    .line 1800
    .line 1801
    goto :goto_33

    .line 1802
    :cond_59
    iget-object v0, v5, LB3/a;->b:Landroid/text/Layout$Alignment;

    .line 1803
    .line 1804
    :goto_33
    if-nez v0, :cond_5a

    .line 1805
    .line 1806
    move-object v3, v13

    .line 1807
    const/4 v11, 0x2

    .line 1808
    goto :goto_34

    .line 1809
    :cond_5a
    sget-object v3, Landroidx/media3/ui/c$a;->a:[I

    .line 1810
    .line 1811
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 1812
    .line 1813
    .line 1814
    move-result v0

    .line 1815
    aget v0, v3, v0

    .line 1816
    .line 1817
    const/4 v7, 0x1

    .line 1818
    if-eq v0, v7, :cond_5c

    .line 1819
    .line 1820
    const/4 v11, 0x2

    .line 1821
    if-eq v0, v11, :cond_5b

    .line 1822
    .line 1823
    move-object v3, v13

    .line 1824
    goto :goto_34

    .line 1825
    :cond_5b
    move-object/from16 v3, v43

    .line 1826
    .line 1827
    goto :goto_34

    .line 1828
    :cond_5c
    const/4 v11, 0x2

    .line 1829
    move-object/from16 v3, v23

    .line 1830
    .line 1831
    :goto_34
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1832
    .line 1833
    const-string v5, "<span class=\'default_bg\' style=\'display:inline-block;text-align:"

    .line 1834
    .line 1835
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1836
    .line 1837
    .line 1838
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1839
    .line 1840
    .line 1841
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1842
    .line 1843
    .line 1844
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1845
    .line 1846
    .line 1847
    move-result-object v0

    .line 1848
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1849
    .line 1850
    .line 1851
    iget-object v0, v1, Landroidx/media3/ui/b$a;->a:Ljava/lang/String;

    .line 1852
    .line 1853
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1854
    .line 1855
    .line 1856
    const-string v0, "</span></div>"

    .line 1857
    .line 1858
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1859
    .line 1860
    .line 1861
    const/16 v25, 0x1

    .line 1862
    .line 1863
    add-int/lit8 v3, v26, 0x1

    .line 1864
    .line 1865
    move-object/from16 v1, p0

    .line 1866
    .line 1867
    move-object/from16 v0, v18

    .line 1868
    .line 1869
    move/from16 v2, v25

    .line 1870
    .line 1871
    move-object/from16 v6, v41

    .line 1872
    .line 1873
    move-object/from16 v8, v42

    .line 1874
    .line 1875
    goto/16 :goto_7

    .line 1876
    .line 1877
    :cond_5d
    const-string v0, "</div>"

    .line 1878
    .line 1879
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1880
    .line 1881
    .line 1882
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1883
    .line 1884
    .line 1885
    move-result-object v0

    .line 1886
    return-object v0
.end method

.method public final d()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/media3/ui/c;->c()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "(function() { document.body.innerHTML = \'"

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v2, "\\"

    .line 13
    .line 14
    const-string v3, "\\\\"

    .line 15
    .line 16
    invoke-virtual {v0, v2, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v2, "\'"

    .line 21
    .line 22
    const-string v3, "\\\'"

    .line 23
    .line 24
    invoke-virtual {v0, v2, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v2, "\""

    .line 29
    .line 30
    const-string v3, "\\\""

    .line 31
    .line 32
    invoke-virtual {v0, v2, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const-string v2, "\n"

    .line 37
    .line 38
    const-string v3, "\\n"

    .line 39
    .line 40
    invoke-virtual {v0, v2, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v2, "\r"

    .line 45
    .line 46
    const-string v3, "\\r"

    .line 47
    .line 48
    invoke-virtual {v0, v2, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v0, "\';})()"

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iget-object p0, p0, Landroidx/media3/ui/c;->b:LL4/r;

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    invoke-virtual {p0, v0, v1}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/FrameLayout;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Landroidx/media3/ui/c;->c:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/media3/ui/c;->d()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
