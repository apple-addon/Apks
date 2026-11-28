.class public Lcom/auraudio/music/peq/view/IndTextView;
.super Landroid/widget/TextView;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/peq/view/IndTextView$a;
    }
.end annotation


# static fields
.field public static final l:I = 0x5


# instance fields
.field public a:Landroid/graphics/Paint;

.field public b:Z

.field public final c:Landroid/graphics/Path;

.field public final d:Landroid/graphics/Path;

.field public final e:Landroid/graphics/Path;

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public k:Lcom/auraudio/music/peq/view/IndTextView$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/peq/view/IndTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 3
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/peq/view/IndTextView;->a:Landroid/graphics/Paint;

    .line 4
    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/peq/view/IndTextView;->c:Landroid/graphics/Path;

    .line 5
    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/peq/view/IndTextView;->d:Landroid/graphics/Path;

    .line 6
    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/peq/view/IndTextView;->e:Landroid/graphics/Path;

    const/16 p1, 0x8c

    .line 7
    iput p1, p0, Lcom/auraudio/music/peq/view/IndTextView;->g:I

    const/16 p1, 0x1e

    .line 8
    iput p1, p0, Lcom/auraudio/music/peq/view/IndTextView;->h:I

    const/4 p1, 0x3

    .line 9
    iput p1, p0, Lcom/auraudio/music/peq/view/IndTextView;->i:I

    const/16 p1, 0x32

    .line 10
    iput p1, p0, Lcom/auraudio/music/peq/view/IndTextView;->j:I

    return-void
.end method


# virtual methods
.method public draw(Landroid/graphics/Canvas;)V
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->k:Lcom/auraudio/music/peq/view/IndTextView$a;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/peq/view/IndTextView$a;->a:Lcom/auraudio/music/peq/view/IndTextView$a;

    .line 4
    .line 5
    const/high16 v2, 0x40a00000    # 5.0f

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->c:Landroid/graphics/Path;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->c:Landroid/graphics/Path;

    .line 16
    .line 17
    iget v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->g:I

    .line 18
    .line 19
    int-to-float v1, v1

    .line 20
    invoke-virtual {v0, v1, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 21
    .line 22
    .line 23
    iget-object v4, p0, Lcom/auraudio/music/peq/view/IndTextView;->c:Landroid/graphics/Path;

    .line 24
    .line 25
    iget v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->g:I

    .line 26
    .line 27
    iget v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->h:I

    .line 28
    .line 29
    add-int v5, v0, v1

    .line 30
    .line 31
    int-to-float v5, v5

    .line 32
    iget v6, p0, Lcom/auraudio/music/peq/view/IndTextView;->i:I

    .line 33
    .line 34
    int-to-float v6, v6

    .line 35
    iget v7, p0, Lcom/auraudio/music/peq/view/IndTextView;->j:I

    .line 36
    .line 37
    add-int/2addr v0, v7

    .line 38
    sub-int/2addr v0, v1

    .line 39
    int-to-float v7, v0

    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iget v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->i:I

    .line 45
    .line 46
    sub-int/2addr v0, v1

    .line 47
    int-to-float v8, v0

    .line 48
    iget v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->g:I

    .line 49
    .line 50
    iget v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->j:I

    .line 51
    .line 52
    add-int/2addr v0, v1

    .line 53
    int-to-float v9, v0

    .line 54
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    int-to-float v10, v0

    .line 59
    invoke-virtual/range {v4 .. v10}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->c:Landroid/graphics/Path;

    .line 63
    .line 64
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    int-to-float v1, v1

    .line 69
    invoke-virtual {v0, v3, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->c:Landroid/graphics/Path;

    .line 73
    .line 74
    invoke-virtual {v0, v3, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->a:Landroid/graphics/Paint;

    .line 78
    .line 79
    iget v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->f:I

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->c:Landroid/graphics/Path;

    .line 85
    .line 86
    iget-object v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->a:Landroid/graphics/Paint;

    .line 87
    .line 88
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 89
    .line 90
    .line 91
    goto/16 :goto_0

    .line 92
    .line 93
    :cond_0
    sget-object v1, Lcom/auraudio/music/peq/view/IndTextView$a;->c:Lcom/auraudio/music/peq/view/IndTextView$a;

    .line 94
    .line 95
    if-ne v0, v1, :cond_1

    .line 96
    .line 97
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->d:Landroid/graphics/Path;

    .line 98
    .line 99
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->d:Landroid/graphics/Path;

    .line 103
    .line 104
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    int-to-float v1, v1

    .line 109
    invoke-virtual {v0, v1, v3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 110
    .line 111
    .line 112
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->d:Landroid/graphics/Path;

    .line 113
    .line 114
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    iget v4, p0, Lcom/auraudio/music/peq/view/IndTextView;->g:I

    .line 119
    .line 120
    sub-int/2addr v1, v4

    .line 121
    int-to-float v1, v1

    .line 122
    invoke-virtual {v0, v1, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 123
    .line 124
    .line 125
    iget-object v4, p0, Lcom/auraudio/music/peq/view/IndTextView;->d:Landroid/graphics/Path;

    .line 126
    .line 127
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    iget v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->g:I

    .line 132
    .line 133
    sub-int/2addr v0, v1

    .line 134
    iget v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->h:I

    .line 135
    .line 136
    sub-int/2addr v0, v1

    .line 137
    int-to-float v5, v0

    .line 138
    iget v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->i:I

    .line 139
    .line 140
    int-to-float v6, v0

    .line 141
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    iget v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->g:I

    .line 146
    .line 147
    sub-int/2addr v0, v1

    .line 148
    iget v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->j:I

    .line 149
    .line 150
    sub-int/2addr v0, v1

    .line 151
    iget v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->h:I

    .line 152
    .line 153
    add-int/2addr v0, v1

    .line 154
    int-to-float v7, v0

    .line 155
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    iget v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->i:I

    .line 160
    .line 161
    sub-int/2addr v0, v1

    .line 162
    int-to-float v8, v0

    .line 163
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    iget v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->g:I

    .line 168
    .line 169
    sub-int/2addr v0, v1

    .line 170
    iget v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->j:I

    .line 171
    .line 172
    sub-int/2addr v0, v1

    .line 173
    int-to-float v9, v0

    .line 174
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    int-to-float v10, v0

    .line 179
    invoke-virtual/range {v4 .. v10}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 180
    .line 181
    .line 182
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->d:Landroid/graphics/Path;

    .line 183
    .line 184
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    int-to-float v1, v1

    .line 189
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 190
    .line 191
    .line 192
    move-result v4

    .line 193
    int-to-float v4, v4

    .line 194
    invoke-virtual {v0, v1, v4}, Landroid/graphics/Path;->lineTo(FF)V

    .line 195
    .line 196
    .line 197
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->d:Landroid/graphics/Path;

    .line 198
    .line 199
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    int-to-float v1, v1

    .line 204
    invoke-virtual {v0, v1, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 205
    .line 206
    .line 207
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->a:Landroid/graphics/Paint;

    .line 208
    .line 209
    iget v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->f:I

    .line 210
    .line 211
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 212
    .line 213
    .line 214
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->d:Landroid/graphics/Path;

    .line 215
    .line 216
    iget-object v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->a:Landroid/graphics/Paint;

    .line 217
    .line 218
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 219
    .line 220
    .line 221
    goto/16 :goto_0

    .line 222
    .line 223
    :cond_1
    sget-object v1, Lcom/auraudio/music/peq/view/IndTextView$a;->b:Lcom/auraudio/music/peq/view/IndTextView$a;

    .line 224
    .line 225
    if-ne v0, v1, :cond_2

    .line 226
    .line 227
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->e:Landroid/graphics/Path;

    .line 228
    .line 229
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 230
    .line 231
    .line 232
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->e:Landroid/graphics/Path;

    .line 233
    .line 234
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    int-to-float v1, v1

    .line 239
    invoke-virtual {v0, v3, v1}, Landroid/graphics/Path;->moveTo(FF)V

    .line 240
    .line 241
    .line 242
    iget-object v4, p0, Lcom/auraudio/music/peq/view/IndTextView;->e:Landroid/graphics/Path;

    .line 243
    .line 244
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    int-to-float v0, v0

    .line 249
    const/high16 v1, 0x41000000    # 8.0f

    .line 250
    .line 251
    div-float v5, v0, v1

    .line 252
    .line 253
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    add-int/lit8 v0, v0, -0xa

    .line 258
    .line 259
    int-to-float v6, v0

    .line 260
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 261
    .line 262
    .line 263
    move-result v0

    .line 264
    int-to-float v0, v0

    .line 265
    div-float v9, v0, v2

    .line 266
    .line 267
    const/4 v10, 0x0

    .line 268
    const/4 v7, 0x0

    .line 269
    const/high16 v8, 0x41200000    # 10.0f

    .line 270
    .line 271
    invoke-virtual/range {v4 .. v10}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 272
    .line 273
    .line 274
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->e:Landroid/graphics/Path;

    .line 275
    .line 276
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 277
    .line 278
    .line 279
    move-result v4

    .line 280
    int-to-float v4, v4

    .line 281
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 282
    .line 283
    .line 284
    move-result v5

    .line 285
    int-to-float v5, v5

    .line 286
    div-float/2addr v5, v2

    .line 287
    sub-float/2addr v4, v5

    .line 288
    invoke-virtual {v0, v4, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 289
    .line 290
    .line 291
    iget-object v5, p0, Lcom/auraudio/music/peq/view/IndTextView;->e:Landroid/graphics/Path;

    .line 292
    .line 293
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 294
    .line 295
    .line 296
    move-result v0

    .line 297
    int-to-float v6, v0

    .line 298
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 299
    .line 300
    .line 301
    move-result v0

    .line 302
    int-to-float v0, v0

    .line 303
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 304
    .line 305
    .line 306
    move-result v4

    .line 307
    int-to-float v4, v4

    .line 308
    div-float/2addr v4, v1

    .line 309
    sub-float v8, v0, v4

    .line 310
    .line 311
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 312
    .line 313
    .line 314
    move-result v0

    .line 315
    add-int/lit8 v0, v0, -0xa

    .line 316
    .line 317
    int-to-float v9, v0

    .line 318
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 319
    .line 320
    .line 321
    move-result v0

    .line 322
    int-to-float v10, v0

    .line 323
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 324
    .line 325
    .line 326
    move-result v0

    .line 327
    int-to-float v11, v0

    .line 328
    const/high16 v7, 0x41200000    # 10.0f

    .line 329
    .line 330
    invoke-virtual/range {v5 .. v11}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 331
    .line 332
    .line 333
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->e:Landroid/graphics/Path;

    .line 334
    .line 335
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 336
    .line 337
    .line 338
    move-result v1

    .line 339
    int-to-float v1, v1

    .line 340
    invoke-virtual {v0, v3, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 341
    .line 342
    .line 343
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->a:Landroid/graphics/Paint;

    .line 344
    .line 345
    iget v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->f:I

    .line 346
    .line 347
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 348
    .line 349
    .line 350
    iget-object v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->e:Landroid/graphics/Path;

    .line 351
    .line 352
    iget-object v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->a:Landroid/graphics/Paint;

    .line 353
    .line 354
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 355
    .line 356
    .line 357
    :cond_2
    :goto_0
    invoke-super {p0, p1}, Landroid/widget/TextView;->draw(Landroid/graphics/Canvas;)V

    .line 358
    .line 359
    .line 360
    iget-boolean v0, p0, Lcom/auraudio/music/peq/view/IndTextView;->b:Z

    .line 361
    .line 362
    if-eqz v0, :cond_4

    .line 363
    .line 364
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    invoke-static {v0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    const-string v1, "miku"

    .line 373
    .line 374
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 375
    .line 376
    .line 377
    move-result v0

    .line 378
    if-eqz v0, :cond_3

    .line 379
    .line 380
    const v0, -0x1bb8a

    .line 381
    .line 382
    .line 383
    goto :goto_1

    .line 384
    :cond_3
    const v0, -0xff0100

    .line 385
    .line 386
    .line 387
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/peq/view/IndTextView;->a:Landroid/graphics/Paint;

    .line 388
    .line 389
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 393
    .line 394
    .line 395
    move-result v0

    .line 396
    add-int/lit8 v0, v0, -0x5

    .line 397
    .line 398
    int-to-float v0, v0

    .line 399
    const/high16 v1, 0x40000000    # 2.0f

    .line 400
    .line 401
    div-float/2addr v0, v1

    .line 402
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 403
    .line 404
    .line 405
    move-result v1

    .line 406
    add-int/lit8 v1, v1, -0x5

    .line 407
    .line 408
    int-to-float v1, v1

    .line 409
    iget-object v3, p0, Lcom/auraudio/music/peq/view/IndTextView;->a:Landroid/graphics/Paint;

    .line 410
    .line 411
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 412
    .line 413
    .line 414
    :cond_4
    return-void
.end method

.method public onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/TextView;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/TextView;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iget p2, p0, Lcom/auraudio/music/peq/view/IndTextView;->j:I

    .line 5
    .line 6
    sub-int/2addr p1, p2

    .line 7
    iput p1, p0, Lcom/auraudio/music/peq/view/IndTextView;->g:I

    .line 8
    .line 9
    return-void
.end method

.method public setIndEnable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/peq/view/IndTextView;->b:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setSelectColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/peq/view/IndTextView;->f:I

    .line 2
    .line 3
    return-void
.end method

.method public setTabStyle(Lcom/auraudio/music/peq/view/IndTextView$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/peq/view/IndTextView;->k:Lcom/auraudio/music/peq/view/IndTextView$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
