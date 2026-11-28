.class public final Lcom/apple/android/music/common/closecaptions/SubtitleView;
.super Landroid/view/View;
.source "MusicApp"


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerTimedTextItem;",
            ">;"
        }
    .end annotation
.end field

.field public c:F

.field public d:Z

.field public e:Z

.field public f:Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;

.field public g:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/common/closecaptions/SubtitleView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 3
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->a:Ljava/util/ArrayList;

    const p1, 0x3d5a511a    # 0.0533f

    .line 4
    iput p1, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->c:F

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->d:Z

    .line 6
    iput-boolean p1, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->e:Z

    .line 7
    sget-object p1, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->DEFAULT:Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;

    iput-object p1, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->f:Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;

    const p1, 0x3da3d70a    # 0.08f

    .line 8
    iput p1, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->g:F

    return-void
.end method

.method private getUserCaptionFontScaleV19()F
    .locals 1
    .annotation build Landroid/annotation/TargetApi;
        value = 0x13
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "captioning"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Landroid/view/accessibility/CaptioningManager;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/accessibility/CaptioningManager;->getFontScale()F

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method private getUserCaptionStyleV19()Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;
    .locals 1
    .annotation build Landroid/annotation/TargetApi;
        value = 0x13
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "captioning"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Landroid/view/accessibility/CaptioningManager;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/accessibility/CaptioningManager;->getUserStyle()Landroid/view/accessibility/CaptioningManager$CaptionStyle;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->createFromCaptionStyle(Landroid/view/accessibility/CaptioningManager$CaptionStyle;)Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method


# virtual methods
.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->b:Ljava/util/List;

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    add-int/2addr v7, v6

    .line 32
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    add-int/2addr v6, v4

    .line 37
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    add-int/2addr v8, v4

    .line 46
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    sub-int/2addr v5, v4

    .line 51
    if-le v5, v6, :cond_27

    .line 52
    .line 53
    if-gt v8, v7, :cond_1

    .line 54
    .line 55
    goto/16 :goto_1d

    .line 56
    .line 57
    :cond_1
    iget v4, v0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->c:F

    .line 58
    .line 59
    sub-int v9, v5, v6

    .line 60
    .line 61
    int-to-float v9, v9

    .line 62
    mul-float/2addr v4, v9

    .line 63
    const/4 v9, 0x0

    .line 64
    cmpg-float v10, v4, v9

    .line 65
    .line 66
    if-gtz v10, :cond_2

    .line 67
    .line 68
    goto/16 :goto_1d

    .line 69
    .line 70
    :cond_2
    const/4 v10, 0x0

    .line 71
    :goto_1
    if-ge v10, v2, :cond_27

    .line 72
    .line 73
    iget-object v11, v0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->a:Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v11

    .line 79
    check-cast v11, LS7/a;

    .line 80
    .line 81
    iget-object v12, v0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->b:Ljava/util/List;

    .line 82
    .line 83
    invoke-interface {v12, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v12

    .line 87
    check-cast v12, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;

    .line 88
    .line 89
    iget-boolean v13, v0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->d:Z

    .line 90
    .line 91
    iget-boolean v14, v0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->e:Z

    .line 92
    .line 93
    iget-object v15, v0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->f:Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;

    .line 94
    .line 95
    move/from16 v16, v9

    .line 96
    .line 97
    iget v9, v0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->g:F

    .line 98
    .line 99
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    invoke-interface {v12}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getImage()Landroid/graphics/Bitmap;

    .line 103
    .line 104
    .line 105
    move-result-object v17

    .line 106
    if-nez v17, :cond_3

    .line 107
    .line 108
    const/4 v3, 0x1

    .line 109
    goto :goto_2

    .line 110
    :cond_3
    const/4 v3, 0x0

    .line 111
    :goto_2
    if-eqz v3, :cond_6

    .line 112
    .line 113
    invoke-interface {v12}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getText()Ljava/lang/CharSequence;

    .line 114
    .line 115
    .line 116
    move-result-object v18

    .line 117
    invoke-static/range {v18 .. v18}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 118
    .line 119
    .line 120
    move-result v18

    .line 121
    if-eqz v18, :cond_4

    .line 122
    .line 123
    move/from16 v18, v2

    .line 124
    .line 125
    move/from16 v29, v4

    .line 126
    .line 127
    move/from16 v30, v5

    .line 128
    .line 129
    move/from16 v19, v10

    .line 130
    .line 131
    :goto_3
    const/4 v4, 0x0

    .line 132
    goto/16 :goto_1c

    .line 133
    .line 134
    :cond_4
    invoke-interface {v12}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->hasBackgroundColor()Z

    .line 135
    .line 136
    .line 137
    move-result v18

    .line 138
    if-eqz v18, :cond_5

    .line 139
    .line 140
    if-eqz v13, :cond_5

    .line 141
    .line 142
    invoke-interface {v12}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getBackgroundColor()I

    .line 143
    .line 144
    .line 145
    move-result v18

    .line 146
    goto :goto_4

    .line 147
    :cond_5
    invoke-virtual {v15}, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->getWindowColor()I

    .line 148
    .line 149
    .line 150
    move-result v18

    .line 151
    :goto_4
    move/from16 v0, v18

    .line 152
    .line 153
    move/from16 v18, v2

    .line 154
    .line 155
    goto :goto_5

    .line 156
    :cond_6
    const/high16 v18, -0x1000000

    .line 157
    .line 158
    goto :goto_4

    .line 159
    :goto_5
    iget-object v2, v11, LS7/a;->j:Ljava/lang/CharSequence;

    .line 160
    .line 161
    move/from16 v19, v10

    .line 162
    .line 163
    invoke-interface {v12}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getText()Ljava/lang/CharSequence;

    .line 164
    .line 165
    .line 166
    move-result-object v10

    .line 167
    move-object/from16 v20, v12

    .line 168
    .line 169
    iget-object v12, v11, LS7/a;->h:Landroid/text/TextPaint;

    .line 170
    .line 171
    if-eq v2, v10, :cond_7

    .line 172
    .line 173
    if-eqz v2, :cond_c

    .line 174
    .line 175
    invoke-virtual {v2, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v2

    .line 179
    if-eqz v2, :cond_c

    .line 180
    .line 181
    :cond_7
    iget-object v2, v11, LS7/a;->k:Landroid/text/Layout$Alignment;

    .line 182
    .line 183
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getTextAlignment()Landroid/text/Layout$Alignment;

    .line 184
    .line 185
    .line 186
    move-result-object v10

    .line 187
    if-nez v2, :cond_9

    .line 188
    .line 189
    if-nez v10, :cond_8

    .line 190
    .line 191
    const/4 v2, 0x1

    .line 192
    goto :goto_6

    .line 193
    :cond_8
    const/4 v2, 0x0

    .line 194
    goto :goto_6

    .line 195
    :cond_9
    invoke-virtual {v2, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v2

    .line 199
    :goto_6
    if-eqz v2, :cond_c

    .line 200
    .line 201
    iget-object v2, v11, LS7/a;->l:Landroid/graphics/Bitmap;

    .line 202
    .line 203
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getImage()Landroid/graphics/Bitmap;

    .line 204
    .line 205
    .line 206
    move-result-object v10

    .line 207
    if-ne v2, v10, :cond_c

    .line 208
    .line 209
    iget v2, v11, LS7/a;->m:F

    .line 210
    .line 211
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getLinePosition()F

    .line 212
    .line 213
    .line 214
    move-result v10

    .line 215
    cmpl-float v2, v2, v10

    .line 216
    .line 217
    if-nez v2, :cond_c

    .line 218
    .line 219
    iget v2, v11, LS7/a;->n:I

    .line 220
    .line 221
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getLineType()I

    .line 222
    .line 223
    .line 224
    move-result v10

    .line 225
    if-ne v2, v10, :cond_c

    .line 226
    .line 227
    iget v2, v11, LS7/a;->o:I

    .line 228
    .line 229
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getAnchorType()I

    .line 234
    .line 235
    .line 236
    move-result v10

    .line 237
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 238
    .line 239
    .line 240
    move-result-object v10

    .line 241
    invoke-virtual {v2, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v2

    .line 245
    if-eqz v2, :cond_c

    .line 246
    .line 247
    iget v2, v11, LS7/a;->p:F

    .line 248
    .line 249
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getPosition()F

    .line 250
    .line 251
    .line 252
    move-result v10

    .line 253
    cmpl-float v2, v2, v10

    .line 254
    .line 255
    if-nez v2, :cond_c

    .line 256
    .line 257
    iget v2, v11, LS7/a;->q:I

    .line 258
    .line 259
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getLineAnchorType()I

    .line 264
    .line 265
    .line 266
    move-result v10

    .line 267
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 268
    .line 269
    .line 270
    move-result-object v10

    .line 271
    invoke-virtual {v2, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    if-eqz v2, :cond_c

    .line 276
    .line 277
    iget v2, v11, LS7/a;->r:F

    .line 278
    .line 279
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getSize()F

    .line 280
    .line 281
    .line 282
    move-result v10

    .line 283
    cmpl-float v2, v2, v10

    .line 284
    .line 285
    if-nez v2, :cond_c

    .line 286
    .line 287
    iget v2, v11, LS7/a;->s:F

    .line 288
    .line 289
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getImageHeight()F

    .line 290
    .line 291
    .line 292
    move-result v10

    .line 293
    cmpl-float v2, v2, v10

    .line 294
    .line 295
    if-nez v2, :cond_c

    .line 296
    .line 297
    iget-boolean v2, v11, LS7/a;->t:Z

    .line 298
    .line 299
    if-ne v2, v13, :cond_c

    .line 300
    .line 301
    iget-boolean v2, v11, LS7/a;->u:Z

    .line 302
    .line 303
    if-ne v2, v14, :cond_c

    .line 304
    .line 305
    iget v2, v11, LS7/a;->v:I

    .line 306
    .line 307
    invoke-virtual {v15}, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->getForegroundColor()I

    .line 308
    .line 309
    .line 310
    move-result v10

    .line 311
    if-ne v2, v10, :cond_c

    .line 312
    .line 313
    iget v2, v11, LS7/a;->w:I

    .line 314
    .line 315
    invoke-virtual {v15}, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->getBackGroundColor()I

    .line 316
    .line 317
    .line 318
    move-result v10

    .line 319
    if-ne v2, v10, :cond_c

    .line 320
    .line 321
    iget v2, v11, LS7/a;->x:I

    .line 322
    .line 323
    if-ne v2, v0, :cond_c

    .line 324
    .line 325
    iget v2, v11, LS7/a;->z:I

    .line 326
    .line 327
    invoke-virtual {v15}, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->getEdgeType()I

    .line 328
    .line 329
    .line 330
    move-result v10

    .line 331
    if-ne v2, v10, :cond_c

    .line 332
    .line 333
    iget v2, v11, LS7/a;->y:I

    .line 334
    .line 335
    invoke-virtual {v15}, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->getEdgeColor()I

    .line 336
    .line 337
    .line 338
    move-result v10

    .line 339
    if-ne v2, v10, :cond_c

    .line 340
    .line 341
    invoke-virtual {v12}, Landroid/graphics/Paint;->getTypeface()Landroid/graphics/Typeface;

    .line 342
    .line 343
    .line 344
    move-result-object v2

    .line 345
    invoke-virtual {v15}, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->getTypeface()Landroid/graphics/Typeface;

    .line 346
    .line 347
    .line 348
    move-result-object v10

    .line 349
    if-nez v2, :cond_b

    .line 350
    .line 351
    if-nez v10, :cond_a

    .line 352
    .line 353
    const/4 v2, 0x1

    .line 354
    goto :goto_7

    .line 355
    :cond_a
    const/4 v2, 0x0

    .line 356
    goto :goto_7

    .line 357
    :cond_b
    invoke-virtual {v2, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    :goto_7
    if-eqz v2, :cond_c

    .line 362
    .line 363
    iget v2, v11, LS7/a;->A:F

    .line 364
    .line 365
    cmpl-float v2, v2, v4

    .line 366
    .line 367
    if-nez v2, :cond_c

    .line 368
    .line 369
    iget v2, v11, LS7/a;->B:F

    .line 370
    .line 371
    cmpl-float v2, v2, v9

    .line 372
    .line 373
    if-nez v2, :cond_c

    .line 374
    .line 375
    iget v2, v11, LS7/a;->C:I

    .line 376
    .line 377
    if-ne v2, v7, :cond_c

    .line 378
    .line 379
    iget v2, v11, LS7/a;->D:I

    .line 380
    .line 381
    if-ne v2, v6, :cond_c

    .line 382
    .line 383
    iget v2, v11, LS7/a;->E:I

    .line 384
    .line 385
    if-ne v2, v8, :cond_c

    .line 386
    .line 387
    iget v2, v11, LS7/a;->F:I

    .line 388
    .line 389
    if-ne v2, v5, :cond_c

    .line 390
    .line 391
    invoke-virtual {v11, v1, v3}, LS7/a;->a(Landroid/graphics/Canvas;Z)V

    .line 392
    .line 393
    .line 394
    move/from16 v29, v4

    .line 395
    .line 396
    move/from16 v30, v5

    .line 397
    .line 398
    goto/16 :goto_3

    .line 399
    .line 400
    :cond_c
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getText()Ljava/lang/CharSequence;

    .line 401
    .line 402
    .line 403
    move-result-object v2

    .line 404
    iput-object v2, v11, LS7/a;->j:Ljava/lang/CharSequence;

    .line 405
    .line 406
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getTextAlignment()Landroid/text/Layout$Alignment;

    .line 407
    .line 408
    .line 409
    move-result-object v2

    .line 410
    iput-object v2, v11, LS7/a;->k:Landroid/text/Layout$Alignment;

    .line 411
    .line 412
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getImage()Landroid/graphics/Bitmap;

    .line 413
    .line 414
    .line 415
    move-result-object v2

    .line 416
    iput-object v2, v11, LS7/a;->l:Landroid/graphics/Bitmap;

    .line 417
    .line 418
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getLinePosition()F

    .line 419
    .line 420
    .line 421
    move-result v2

    .line 422
    iput v2, v11, LS7/a;->m:F

    .line 423
    .line 424
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getLineType()I

    .line 425
    .line 426
    .line 427
    move-result v2

    .line 428
    iput v2, v11, LS7/a;->n:I

    .line 429
    .line 430
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getAnchorType()I

    .line 431
    .line 432
    .line 433
    move-result v2

    .line 434
    iput v2, v11, LS7/a;->o:I

    .line 435
    .line 436
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getPosition()F

    .line 437
    .line 438
    .line 439
    move-result v2

    .line 440
    iput v2, v11, LS7/a;->p:F

    .line 441
    .line 442
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getLineAnchorType()I

    .line 443
    .line 444
    .line 445
    move-result v2

    .line 446
    iput v2, v11, LS7/a;->q:I

    .line 447
    .line 448
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getSize()F

    .line 449
    .line 450
    .line 451
    move-result v2

    .line 452
    iput v2, v11, LS7/a;->r:F

    .line 453
    .line 454
    invoke-interface/range {v20 .. v20}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getImageHeight()F

    .line 455
    .line 456
    .line 457
    move-result v2

    .line 458
    iput v2, v11, LS7/a;->s:F

    .line 459
    .line 460
    iput-boolean v13, v11, LS7/a;->t:Z

    .line 461
    .line 462
    iput-boolean v14, v11, LS7/a;->u:Z

    .line 463
    .line 464
    invoke-virtual {v15}, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->getForegroundColor()I

    .line 465
    .line 466
    .line 467
    move-result v2

    .line 468
    iput v2, v11, LS7/a;->v:I

    .line 469
    .line 470
    invoke-virtual {v15}, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->getBackGroundColor()I

    .line 471
    .line 472
    .line 473
    move-result v2

    .line 474
    iput v2, v11, LS7/a;->w:I

    .line 475
    .line 476
    iput v0, v11, LS7/a;->x:I

    .line 477
    .line 478
    invoke-virtual {v15}, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->getEdgeType()I

    .line 479
    .line 480
    .line 481
    move-result v0

    .line 482
    iput v0, v11, LS7/a;->z:I

    .line 483
    .line 484
    invoke-virtual {v15}, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->getEdgeColor()I

    .line 485
    .line 486
    .line 487
    move-result v0

    .line 488
    iput v0, v11, LS7/a;->y:I

    .line 489
    .line 490
    invoke-virtual {v15}, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->getTypeface()Landroid/graphics/Typeface;

    .line 491
    .line 492
    .line 493
    move-result-object v0

    .line 494
    invoke-virtual {v12, v0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 495
    .line 496
    .line 497
    iput v4, v11, LS7/a;->A:F

    .line 498
    .line 499
    iput v9, v11, LS7/a;->B:F

    .line 500
    .line 501
    iput v7, v11, LS7/a;->C:I

    .line 502
    .line 503
    iput v6, v11, LS7/a;->D:I

    .line 504
    .line 505
    iput v8, v11, LS7/a;->E:I

    .line 506
    .line 507
    iput v5, v11, LS7/a;->F:I

    .line 508
    .line 509
    if-eqz v3, :cond_21

    .line 510
    .line 511
    sub-int v9, v8, v7

    .line 512
    .line 513
    sub-int v10, v5, v6

    .line 514
    .line 515
    invoke-virtual {v12, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 516
    .line 517
    .line 518
    iget v13, v11, LS7/a;->A:F

    .line 519
    .line 520
    const/high16 v14, 0x3e000000    # 0.125f

    .line 521
    .line 522
    mul-float/2addr v13, v14

    .line 523
    const/high16 v14, 0x3f000000    # 0.5f

    .line 524
    .line 525
    add-float/2addr v13, v14

    .line 526
    float-to-int v13, v13

    .line 527
    mul-int/lit8 v14, v13, 0x2

    .line 528
    .line 529
    sub-int v15, v9, v14

    .line 530
    .line 531
    const v28, -0x800001

    .line 532
    .line 533
    .line 534
    iget v2, v11, LS7/a;->r:F

    .line 535
    .line 536
    cmpl-float v20, v2, v28

    .line 537
    .line 538
    if-eqz v20, :cond_d

    .line 539
    .line 540
    int-to-float v15, v15

    .line 541
    mul-float/2addr v15, v2

    .line 542
    float-to-int v15, v15

    .line 543
    :cond_d
    move/from16 v23, v15

    .line 544
    .line 545
    if-gtz v23, :cond_e

    .line 546
    .line 547
    move/from16 v29, v4

    .line 548
    .line 549
    move/from16 v30, v5

    .line 550
    .line 551
    :goto_8
    const/4 v4, 0x0

    .line 552
    goto/16 :goto_15

    .line 553
    .line 554
    :cond_e
    iget-boolean v2, v11, LS7/a;->u:Z

    .line 555
    .line 556
    if-eqz v2, :cond_f

    .line 557
    .line 558
    iget-boolean v2, v11, LS7/a;->t:Z

    .line 559
    .line 560
    if-eqz v2, :cond_f

    .line 561
    .line 562
    iget-object v2, v11, LS7/a;->j:Ljava/lang/CharSequence;

    .line 563
    .line 564
    :goto_9
    move-object/from16 v21, v2

    .line 565
    .line 566
    move/from16 v29, v4

    .line 567
    .line 568
    move/from16 v30, v5

    .line 569
    .line 570
    goto :goto_c

    .line 571
    :cond_f
    iget-boolean v2, v11, LS7/a;->t:Z

    .line 572
    .line 573
    if-nez v2, :cond_10

    .line 574
    .line 575
    iget-object v2, v11, LS7/a;->j:Ljava/lang/CharSequence;

    .line 576
    .line 577
    invoke-interface {v2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object v2

    .line 581
    goto :goto_9

    .line 582
    :cond_10
    new-instance v2, Landroid/text/SpannableStringBuilder;

    .line 583
    .line 584
    iget-object v15, v11, LS7/a;->j:Ljava/lang/CharSequence;

    .line 585
    .line 586
    invoke-direct {v2, v15}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 587
    .line 588
    .line 589
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    .line 590
    .line 591
    .line 592
    move-result v15

    .line 593
    const-class v0, Landroid/text/style/AbsoluteSizeSpan;

    .line 594
    .line 595
    move/from16 v29, v4

    .line 596
    .line 597
    const/4 v4, 0x0

    .line 598
    invoke-virtual {v2, v4, v15, v0}, Landroid/text/SpannableStringBuilder;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 599
    .line 600
    .line 601
    move-result-object v0

    .line 602
    check-cast v0, [Landroid/text/style/AbsoluteSizeSpan;

    .line 603
    .line 604
    move/from16 v30, v5

    .line 605
    .line 606
    const-class v5, Landroid/text/style/RelativeSizeSpan;

    .line 607
    .line 608
    invoke-virtual {v2, v4, v15, v5}, Landroid/text/SpannableStringBuilder;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 609
    .line 610
    .line 611
    move-result-object v5

    .line 612
    check-cast v5, [Landroid/text/style/RelativeSizeSpan;

    .line 613
    .line 614
    array-length v4, v0

    .line 615
    const/4 v15, 0x0

    .line 616
    :goto_a
    if-ge v15, v4, :cond_11

    .line 617
    .line 618
    move-object/from16 v20, v0

    .line 619
    .line 620
    aget-object v0, v20, v15

    .line 621
    .line 622
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->removeSpan(Ljava/lang/Object;)V

    .line 623
    .line 624
    .line 625
    add-int/lit8 v15, v15, 0x1

    .line 626
    .line 627
    move-object/from16 v0, v20

    .line 628
    .line 629
    goto :goto_a

    .line 630
    :cond_11
    array-length v0, v5

    .line 631
    const/4 v4, 0x0

    .line 632
    :goto_b
    if-ge v4, v0, :cond_12

    .line 633
    .line 634
    aget-object v15, v5, v4

    .line 635
    .line 636
    invoke-virtual {v2, v15}, Landroid/text/SpannableStringBuilder;->removeSpan(Ljava/lang/Object;)V

    .line 637
    .line 638
    .line 639
    add-int/lit8 v4, v4, 0x1

    .line 640
    .line 641
    goto :goto_b

    .line 642
    :cond_12
    move-object/from16 v21, v2

    .line 643
    .line 644
    :goto_c
    iget-object v0, v11, LS7/a;->k:Landroid/text/Layout$Alignment;

    .line 645
    .line 646
    if-nez v0, :cond_13

    .line 647
    .line 648
    sget-object v0, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 649
    .line 650
    :cond_13
    move-object/from16 v24, v0

    .line 651
    .line 652
    new-instance v20, Landroid/text/StaticLayout;

    .line 653
    .line 654
    iget v0, v11, LS7/a;->g:F

    .line 655
    .line 656
    const/16 v27, 0x1

    .line 657
    .line 658
    iget v2, v11, LS7/a;->f:F

    .line 659
    .line 660
    move/from16 v26, v0

    .line 661
    .line 662
    move/from16 v25, v2

    .line 663
    .line 664
    move-object/from16 v22, v12

    .line 665
    .line 666
    invoke-direct/range {v20 .. v27}, Landroid/text/StaticLayout;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;FFZ)V

    .line 667
    .line 668
    .line 669
    move-object/from16 v0, v20

    .line 670
    .line 671
    move/from16 v15, v23

    .line 672
    .line 673
    iput-object v0, v11, LS7/a;->G:Landroid/text/StaticLayout;

    .line 674
    .line 675
    invoke-virtual {v0}, Landroid/text/Layout;->getHeight()I

    .line 676
    .line 677
    .line 678
    move-result v0

    .line 679
    iget-object v2, v11, LS7/a;->G:Landroid/text/StaticLayout;

    .line 680
    .line 681
    invoke-virtual {v2}, Landroid/text/StaticLayout;->getLineCount()I

    .line 682
    .line 683
    .line 684
    move-result v2

    .line 685
    const/4 v4, 0x0

    .line 686
    const/4 v5, 0x0

    .line 687
    :goto_d
    if-ge v4, v2, :cond_14

    .line 688
    .line 689
    iget-object v12, v11, LS7/a;->G:Landroid/text/StaticLayout;

    .line 690
    .line 691
    invoke-virtual {v12, v4}, Landroid/text/Layout;->getLineWidth(I)F

    .line 692
    .line 693
    .line 694
    move-result v12

    .line 695
    move/from16 v20, v0

    .line 696
    .line 697
    float-to-double v0, v12

    .line 698
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 699
    .line 700
    .line 701
    move-result-wide v0

    .line 702
    double-to-int v0, v0

    .line 703
    invoke-static {v0, v5}, Ljava/lang/Math;->max(II)I

    .line 704
    .line 705
    .line 706
    move-result v5

    .line 707
    add-int/lit8 v4, v4, 0x1

    .line 708
    .line 709
    move-object/from16 v1, p1

    .line 710
    .line 711
    move/from16 v0, v20

    .line 712
    .line 713
    goto :goto_d

    .line 714
    :cond_14
    move/from16 v20, v0

    .line 715
    .line 716
    iget v0, v11, LS7/a;->r:F

    .line 717
    .line 718
    cmpl-float v0, v0, v28

    .line 719
    .line 720
    if-eqz v0, :cond_15

    .line 721
    .line 722
    if-ge v5, v15, :cond_15

    .line 723
    .line 724
    move/from16 v23, v15

    .line 725
    .line 726
    goto :goto_e

    .line 727
    :cond_15
    move/from16 v23, v5

    .line 728
    .line 729
    :goto_e
    add-int v23, v23, v14

    .line 730
    .line 731
    iget v0, v11, LS7/a;->p:F

    .line 732
    .line 733
    cmpl-float v1, v0, v28

    .line 734
    .line 735
    if-eqz v1, :cond_18

    .line 736
    .line 737
    int-to-float v1, v9

    .line 738
    mul-float/2addr v1, v0

    .line 739
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 740
    .line 741
    .line 742
    move-result v0

    .line 743
    iget v1, v11, LS7/a;->C:I

    .line 744
    .line 745
    add-int/2addr v0, v1

    .line 746
    iget v2, v11, LS7/a;->q:I

    .line 747
    .line 748
    const/4 v4, 0x2

    .line 749
    if-ne v2, v4, :cond_16

    .line 750
    .line 751
    sub-int v0, v0, v23

    .line 752
    .line 753
    goto :goto_f

    .line 754
    :cond_16
    const/4 v5, 0x1

    .line 755
    if-ne v2, v5, :cond_17

    .line 756
    .line 757
    mul-int/lit8 v0, v0, 0x2

    .line 758
    .line 759
    sub-int v0, v0, v23

    .line 760
    .line 761
    div-int/2addr v0, v4

    .line 762
    :cond_17
    :goto_f
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 763
    .line 764
    .line 765
    move-result v0

    .line 766
    add-int v1, v0, v23

    .line 767
    .line 768
    iget v2, v11, LS7/a;->E:I

    .line 769
    .line 770
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 771
    .line 772
    .line 773
    move-result v1

    .line 774
    goto :goto_10

    .line 775
    :cond_18
    const/4 v4, 0x2

    .line 776
    sub-int v9, v9, v23

    .line 777
    .line 778
    div-int/lit8 v0, v9, 0x2

    .line 779
    .line 780
    add-int v1, v0, v23

    .line 781
    .line 782
    :goto_10
    sub-int v23, v1, v0

    .line 783
    .line 784
    if-gtz v23, :cond_19

    .line 785
    .line 786
    goto/16 :goto_8

    .line 787
    .line 788
    :cond_19
    iget v1, v11, LS7/a;->m:F

    .line 789
    .line 790
    cmpl-float v2, v1, v28

    .line 791
    .line 792
    if-eqz v2, :cond_1f

    .line 793
    .line 794
    iget v2, v11, LS7/a;->n:I

    .line 795
    .line 796
    if-nez v2, :cond_1a

    .line 797
    .line 798
    int-to-float v2, v10

    .line 799
    mul-float/2addr v2, v1

    .line 800
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 801
    .line 802
    .line 803
    move-result v1

    .line 804
    iget v2, v11, LS7/a;->D:I

    .line 805
    .line 806
    add-int/2addr v1, v2

    .line 807
    const/4 v4, 0x0

    .line 808
    goto :goto_12

    .line 809
    :cond_1a
    iget-object v1, v11, LS7/a;->G:Landroid/text/StaticLayout;

    .line 810
    .line 811
    const/4 v4, 0x0

    .line 812
    invoke-virtual {v1, v4}, Landroid/text/Layout;->getLineBottom(I)I

    .line 813
    .line 814
    .line 815
    move-result v1

    .line 816
    iget-object v2, v11, LS7/a;->G:Landroid/text/StaticLayout;

    .line 817
    .line 818
    invoke-virtual {v2, v4}, Landroid/text/StaticLayout;->getLineTop(I)I

    .line 819
    .line 820
    .line 821
    move-result v2

    .line 822
    sub-int/2addr v1, v2

    .line 823
    iget v2, v11, LS7/a;->m:F

    .line 824
    .line 825
    cmpl-float v5, v2, v16

    .line 826
    .line 827
    if-ltz v5, :cond_1b

    .line 828
    .line 829
    int-to-float v1, v1

    .line 830
    mul-float/2addr v2, v1

    .line 831
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 832
    .line 833
    .line 834
    move-result v1

    .line 835
    iget v2, v11, LS7/a;->D:I

    .line 836
    .line 837
    :goto_11
    add-int/2addr v1, v2

    .line 838
    goto :goto_12

    .line 839
    :cond_1b
    const/high16 v5, 0x3f800000    # 1.0f

    .line 840
    .line 841
    add-float/2addr v2, v5

    .line 842
    int-to-float v1, v1

    .line 843
    mul-float/2addr v2, v1

    .line 844
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 845
    .line 846
    .line 847
    move-result v1

    .line 848
    iget v2, v11, LS7/a;->F:I

    .line 849
    .line 850
    goto :goto_11

    .line 851
    :goto_12
    iget v2, v11, LS7/a;->o:I

    .line 852
    .line 853
    const/4 v5, 0x2

    .line 854
    if-ne v2, v5, :cond_1c

    .line 855
    .line 856
    sub-int v1, v1, v20

    .line 857
    .line 858
    goto :goto_13

    .line 859
    :cond_1c
    const/4 v9, 0x1

    .line 860
    if-ne v2, v9, :cond_1d

    .line 861
    .line 862
    mul-int/lit8 v1, v1, 0x2

    .line 863
    .line 864
    sub-int v1, v1, v20

    .line 865
    .line 866
    div-int/2addr v1, v5

    .line 867
    :cond_1d
    :goto_13
    add-int v2, v1, v20

    .line 868
    .line 869
    iget v5, v11, LS7/a;->F:I

    .line 870
    .line 871
    if-le v2, v5, :cond_1e

    .line 872
    .line 873
    sub-int v1, v5, v20

    .line 874
    .line 875
    goto :goto_14

    .line 876
    :cond_1e
    iget v2, v11, LS7/a;->D:I

    .line 877
    .line 878
    if-ge v1, v2, :cond_20

    .line 879
    .line 880
    move v1, v2

    .line 881
    goto :goto_14

    .line 882
    :cond_1f
    const/4 v4, 0x0

    .line 883
    iget v1, v11, LS7/a;->F:I

    .line 884
    .line 885
    sub-int v1, v1, v20

    .line 886
    .line 887
    int-to-float v2, v10

    .line 888
    iget v5, v11, LS7/a;->B:F

    .line 889
    .line 890
    mul-float/2addr v2, v5

    .line 891
    float-to-int v2, v2

    .line 892
    sub-int/2addr v1, v2

    .line 893
    :cond_20
    :goto_14
    new-instance v20, Landroid/text/StaticLayout;

    .line 894
    .line 895
    iget v2, v11, LS7/a;->g:F

    .line 896
    .line 897
    const/16 v27, 0x1

    .line 898
    .line 899
    iget v5, v11, LS7/a;->f:F

    .line 900
    .line 901
    move/from16 v26, v2

    .line 902
    .line 903
    move/from16 v25, v5

    .line 904
    .line 905
    invoke-direct/range {v20 .. v27}, Landroid/text/StaticLayout;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;FFZ)V

    .line 906
    .line 907
    .line 908
    move-object/from16 v2, v20

    .line 909
    .line 910
    iput-object v2, v11, LS7/a;->G:Landroid/text/StaticLayout;

    .line 911
    .line 912
    iput v0, v11, LS7/a;->H:I

    .line 913
    .line 914
    iput v1, v11, LS7/a;->I:I

    .line 915
    .line 916
    iput v13, v11, LS7/a;->J:I

    .line 917
    .line 918
    :goto_15
    move-object/from16 v1, p1

    .line 919
    .line 920
    goto/16 :goto_1b

    .line 921
    .line 922
    :cond_21
    move/from16 v29, v4

    .line 923
    .line 924
    move/from16 v30, v5

    .line 925
    .line 926
    const/4 v4, 0x0

    .line 927
    const v28, -0x800001

    .line 928
    .line 929
    .line 930
    sub-int v0, v8, v7

    .line 931
    .line 932
    sub-int v5, v30, v6

    .line 933
    .line 934
    int-to-float v1, v7

    .line 935
    int-to-float v0, v0

    .line 936
    iget v2, v11, LS7/a;->p:F

    .line 937
    .line 938
    mul-float/2addr v2, v0

    .line 939
    add-float/2addr v2, v1

    .line 940
    int-to-float v1, v6

    .line 941
    int-to-float v5, v5

    .line 942
    iget v9, v11, LS7/a;->m:F

    .line 943
    .line 944
    mul-float/2addr v9, v5

    .line 945
    add-float/2addr v9, v1

    .line 946
    iget v1, v11, LS7/a;->r:F

    .line 947
    .line 948
    mul-float/2addr v0, v1

    .line 949
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 950
    .line 951
    .line 952
    move-result v0

    .line 953
    iget v1, v11, LS7/a;->s:F

    .line 954
    .line 955
    cmpl-float v10, v1, v28

    .line 956
    .line 957
    if-eqz v10, :cond_22

    .line 958
    .line 959
    mul-float/2addr v5, v1

    .line 960
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 961
    .line 962
    .line 963
    move-result v1

    .line 964
    goto :goto_16

    .line 965
    :cond_22
    int-to-float v1, v0

    .line 966
    iget-object v5, v11, LS7/a;->l:Landroid/graphics/Bitmap;

    .line 967
    .line 968
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getHeight()I

    .line 969
    .line 970
    .line 971
    move-result v5

    .line 972
    int-to-float v5, v5

    .line 973
    iget-object v10, v11, LS7/a;->l:Landroid/graphics/Bitmap;

    .line 974
    .line 975
    invoke-virtual {v10}, Landroid/graphics/Bitmap;->getWidth()I

    .line 976
    .line 977
    .line 978
    move-result v10

    .line 979
    int-to-float v10, v10

    .line 980
    div-float/2addr v5, v10

    .line 981
    mul-float/2addr v5, v1

    .line 982
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 983
    .line 984
    .line 985
    move-result v1

    .line 986
    :goto_16
    iget v5, v11, LS7/a;->o:I

    .line 987
    .line 988
    const/4 v10, 0x2

    .line 989
    if-ne v5, v10, :cond_23

    .line 990
    .line 991
    int-to-float v5, v0

    .line 992
    :goto_17
    sub-float/2addr v2, v5

    .line 993
    goto :goto_18

    .line 994
    :cond_23
    const/4 v10, 0x1

    .line 995
    if-ne v5, v10, :cond_24

    .line 996
    .line 997
    div-int/lit8 v5, v0, 0x2

    .line 998
    .line 999
    int-to-float v5, v5

    .line 1000
    goto :goto_17

    .line 1001
    :cond_24
    :goto_18
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 1002
    .line 1003
    .line 1004
    move-result v2

    .line 1005
    iget v5, v11, LS7/a;->q:I

    .line 1006
    .line 1007
    const/4 v10, 0x2

    .line 1008
    if-ne v5, v10, :cond_25

    .line 1009
    .line 1010
    int-to-float v5, v1

    .line 1011
    :goto_19
    sub-float/2addr v9, v5

    .line 1012
    goto :goto_1a

    .line 1013
    :cond_25
    const/4 v10, 0x1

    .line 1014
    if-ne v5, v10, :cond_26

    .line 1015
    .line 1016
    div-int/lit8 v5, v1, 0x2

    .line 1017
    .line 1018
    int-to-float v5, v5

    .line 1019
    goto :goto_19

    .line 1020
    :cond_26
    :goto_1a
    invoke-static {v9}, Ljava/lang/Math;->round(F)I

    .line 1021
    .line 1022
    .line 1023
    move-result v5

    .line 1024
    new-instance v9, Landroid/graphics/Rect;

    .line 1025
    .line 1026
    add-int/2addr v0, v2

    .line 1027
    add-int/2addr v1, v5

    .line 1028
    invoke-direct {v9, v2, v5, v0, v1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 1029
    .line 1030
    .line 1031
    iput-object v9, v11, LS7/a;->K:Landroid/graphics/Rect;

    .line 1032
    .line 1033
    goto :goto_15

    .line 1034
    :goto_1b
    invoke-virtual {v11, v1, v3}, LS7/a;->a(Landroid/graphics/Canvas;Z)V

    .line 1035
    .line 1036
    .line 1037
    :goto_1c
    add-int/lit8 v10, v19, 0x1

    .line 1038
    .line 1039
    move-object/from16 v0, p0

    .line 1040
    .line 1041
    move/from16 v9, v16

    .line 1042
    .line 1043
    move/from16 v2, v18

    .line 1044
    .line 1045
    move/from16 v4, v29

    .line 1046
    .line 1047
    move/from16 v5, v30

    .line 1048
    .line 1049
    goto/16 :goto_1

    .line 1050
    .line 1051
    :cond_27
    :goto_1d
    return-void
.end method

.method public setApplyEmbeddedFontSizes(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->e:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->e:Z

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setApplyEmbeddedStyles(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->d:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->e:Z

    .line 6
    .line 7
    if-ne v0, p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iput-boolean p1, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->d:Z

    .line 11
    .line 12
    iput-boolean p1, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->e:Z

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public setBottomPaddingFraction(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->g:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->g:F

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setCues(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerTimedTextItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->b:Ljava/util/List;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->b:Ljava/util/List;

    .line 7
    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    goto :goto_0

    .line 12
    :cond_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->a:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-ge v1, p1, :cond_2

    .line 23
    .line 24
    new-instance v1, LS7/a;

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-direct {v1, v2}, LS7/a;-><init>(Landroid/content/Context;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public setFractionalTextSize(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->c:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->c:F

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setStyle(Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->f:Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/common/closecaptions/SubtitleView;->f:Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
