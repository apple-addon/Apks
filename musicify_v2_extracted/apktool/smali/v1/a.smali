.class public final Lv1/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/ScrollCaptureCallback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv1/a$a;
    }
.end annotation


# instance fields
.field public final a:Lw1/y;

.field public final b:LO1/k;

.field public final c:Lv1/a$a;

.field public final d:Landroidx/compose/ui/platform/a;

.field public final e:LUj/d;

.field public final f:LA1/m;


# direct methods
.method public constructor <init>(Lw1/y;LO1/k;LUj/d;Lv1/a$a;Landroidx/compose/ui/platform/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv1/a;->a:Lw1/y;

    .line 5
    .line 6
    iput-object p2, p0, Lv1/a;->b:LO1/k;

    .line 7
    .line 8
    iput-object p4, p0, Lv1/a;->c:Lv1/a$a;

    .line 9
    .line 10
    iput-object p5, p0, Lv1/a;->d:Landroidx/compose/ui/platform/a;

    .line 11
    .line 12
    sget-object p1, Lv1/f;->a:Lv1/f;

    .line 13
    .line 14
    new-instance p4, LUj/d;

    .line 15
    .line 16
    invoke-virtual {p3}, LUj/d;->getCoroutineContext()Lei/e;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-interface {p3, p1}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {p4, p1}, LUj/d;-><init>(Lei/e;)V

    .line 25
    .line 26
    .line 27
    iput-object p4, p0, Lv1/a;->e:LUj/d;

    .line 28
    .line 29
    new-instance p1, LA1/m;

    .line 30
    .line 31
    invoke-virtual {p2}, LO1/k;->b()I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    new-instance p3, Lv1/d;

    .line 36
    .line 37
    const/4 p4, 0x0

    .line 38
    invoke-direct {p3, p0, p4}, Lv1/d;-><init>(Lv1/a;Lkotlin/coroutines/Continuation;)V

    .line 39
    .line 40
    .line 41
    invoke-direct {p1, p2, p3}, LA1/m;-><init>(ILv1/d;)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lv1/a;->f:LA1/m;

    .line 45
    .line 46
    return-void
.end method

.method public static final a(Lv1/a;Landroid/view/ScrollCaptureSession;LO1/k;Lgi/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p3, Lv1/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lv1/b;

    .line 7
    .line 8
    iget v1, v0, Lv1/b;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lv1/b;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lv1/b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lv1/b;-><init>(Lv1/a;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lv1/b;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lv1/b;->g:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_4

    .line 35
    .line 36
    if-eq v2, v5, :cond_3

    .line 37
    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    iget p1, v0, Lv1/b;->d:I

    .line 43
    .line 44
    iget p2, v0, Lv1/b;->c:I

    .line 45
    .line 46
    iget-object v1, v0, Lv1/b;->b:LO1/k;

    .line 47
    .line 48
    iget-object v0, v0, Lv1/b;->a:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-static {v0}, LJ3/j0;->e(Ljava/lang/Object;)Landroid/view/ScrollCaptureSession;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto/16 :goto_6

    .line 58
    .line 59
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 62
    .line 63
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p0

    .line 67
    :cond_2
    iget p1, v0, Lv1/b;->d:I

    .line 68
    .line 69
    iget p2, v0, Lv1/b;->c:I

    .line 70
    .line 71
    iget-object v2, v0, Lv1/b;->b:LO1/k;

    .line 72
    .line 73
    iget-object v4, v0, Lv1/b;->a:Ljava/lang/Object;

    .line 74
    .line 75
    invoke-static {v4}, LJ3/j0;->e(Ljava/lang/Object;)Landroid/view/ScrollCaptureSession;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_3
    iget p1, v0, Lv1/b;->d:I

    .line 84
    .line 85
    iget p2, v0, Lv1/b;->c:I

    .line 86
    .line 87
    iget-object v2, v0, Lv1/b;->b:LO1/k;

    .line 88
    .line 89
    iget-object v4, v0, Lv1/b;->a:Ljava/lang/Object;

    .line 90
    .line 91
    invoke-static {v4}, LJ3/j0;->e(Ljava/lang/Object;)Landroid/view/ScrollCaptureSession;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    move v6, p1

    .line 99
    move p3, p2

    .line 100
    move-object p2, v2

    .line 101
    move-object p1, v4

    .line 102
    goto :goto_3

    .line 103
    :cond_4
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    iget p3, p2, LO1/k;->b:I

    .line 107
    .line 108
    iget-object v2, p0, Lv1/a;->f:LA1/m;

    .line 109
    .line 110
    iput-object p1, v0, Lv1/b;->a:Ljava/lang/Object;

    .line 111
    .line 112
    iput-object p2, v0, Lv1/b;->b:LO1/k;

    .line 113
    .line 114
    iput p3, v0, Lv1/b;->c:I

    .line 115
    .line 116
    iget v6, p2, LO1/k;->d:I

    .line 117
    .line 118
    iput v6, v0, Lv1/b;->d:I

    .line 119
    .line 120
    iput v5, v0, Lv1/b;->g:I

    .line 121
    .line 122
    if-gt p3, v6, :cond_c

    .line 123
    .line 124
    sub-int v5, v6, p3

    .line 125
    .line 126
    iget v7, v2, LA1/m;->a:I

    .line 127
    .line 128
    if-gt v5, v7, :cond_b

    .line 129
    .line 130
    int-to-float v8, p3

    .line 131
    iget v9, v2, LA1/m;->b:F

    .line 132
    .line 133
    cmpl-float v8, v8, v9

    .line 134
    .line 135
    if-ltz v8, :cond_5

    .line 136
    .line 137
    int-to-float v8, v6

    .line 138
    int-to-float v10, v7

    .line 139
    add-float/2addr v10, v9

    .line 140
    cmpg-float v8, v8, v10

    .line 141
    .line 142
    if-gtz v8, :cond_5

    .line 143
    .line 144
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_5
    div-int/2addr v5, v4

    .line 148
    add-int/2addr v5, p3

    .line 149
    div-int/2addr v7, v4

    .line 150
    sub-int/2addr v5, v7

    .line 151
    int-to-float v4, v5

    .line 152
    sub-float/2addr v4, v9

    .line 153
    invoke-virtual {v2, v4, v0}, LA1/m;->b(FLgi/c;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    if-ne v2, v1, :cond_6

    .line 158
    .line 159
    goto :goto_1

    .line 160
    :cond_6
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 161
    .line 162
    :goto_1
    if-ne v2, v1, :cond_7

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_7
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 166
    .line 167
    :goto_2
    if-ne v2, v1, :cond_8

    .line 168
    .line 169
    goto :goto_5

    .line 170
    :cond_8
    :goto_3
    move-object v4, p1

    .line 171
    move-object v2, p2

    .line 172
    move p2, p3

    .line 173
    move p1, v6

    .line 174
    :goto_4
    iput-object v4, v0, Lv1/b;->a:Ljava/lang/Object;

    .line 175
    .line 176
    iput-object v2, v0, Lv1/b;->b:LO1/k;

    .line 177
    .line 178
    iput p2, v0, Lv1/b;->c:I

    .line 179
    .line 180
    iput p1, v0, Lv1/b;->d:I

    .line 181
    .line 182
    iput v3, v0, Lv1/b;->g:I

    .line 183
    .line 184
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 185
    .line 186
    .line 187
    move-result-object p3

    .line 188
    invoke-static {p3}, Lz0/m0;->a(Lei/e;)Lz0/k0;

    .line 189
    .line 190
    .line 191
    move-result-object p3

    .line 192
    sget-object v3, Lv1/c;->a:Lv1/c;

    .line 193
    .line 194
    invoke-interface {p3, v3, v0}, Lz0/k0;->o(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object p3

    .line 198
    if-ne p3, v1, :cond_9

    .line 199
    .line 200
    :goto_5
    return-object v1

    .line 201
    :cond_9
    move-object v1, v2

    .line 202
    move-object v0, v4

    .line 203
    :goto_6
    iget-object p3, p0, Lv1/a;->f:LA1/m;

    .line 204
    .line 205
    iget v2, p3, LA1/m;->b:F

    .line 206
    .line 207
    invoke-static {v2}, Lqi/a;->b(F)I

    .line 208
    .line 209
    .line 210
    move-result v2

    .line 211
    sub-int/2addr p2, v2

    .line 212
    iget p3, p3, LA1/m;->a:I

    .line 213
    .line 214
    const/4 v2, 0x0

    .line 215
    invoke-static {p2, v2, p3}, Lui/j;->h(III)I

    .line 216
    .line 217
    .line 218
    move-result p2

    .line 219
    iget-object p3, p0, Lv1/a;->f:LA1/m;

    .line 220
    .line 221
    iget v3, p3, LA1/m;->b:F

    .line 222
    .line 223
    invoke-static {v3}, Lqi/a;->b(F)I

    .line 224
    .line 225
    .line 226
    move-result v3

    .line 227
    sub-int/2addr p1, v3

    .line 228
    iget p3, p3, LA1/m;->a:I

    .line 229
    .line 230
    invoke-static {p1, v2, p3}, Lui/j;->h(III)I

    .line 231
    .line 232
    .line 233
    move-result p1

    .line 234
    iget p3, v1, LO1/k;->a:I

    .line 235
    .line 236
    if-ne p2, p1, :cond_a

    .line 237
    .line 238
    sget-object p0, LO1/k;->e:LO1/k;

    .line 239
    .line 240
    return-object p0

    .line 241
    :cond_a
    invoke-static {v0}, LA1/i;->d(Landroid/view/ScrollCaptureSession;)Landroid/view/Surface;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    invoke-virtual {v2}, Landroid/view/Surface;->lockHardwareCanvas()Landroid/graphics/Canvas;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    :try_start_0
    invoke-virtual {v2}, Landroid/graphics/Canvas;->save()I

    .line 250
    .line 251
    .line 252
    int-to-float v3, p3

    .line 253
    neg-float v3, v3

    .line 254
    int-to-float v4, p2

    .line 255
    neg-float v4, v4

    .line 256
    invoke-virtual {v2, v3, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 257
    .line 258
    .line 259
    iget-object v3, p0, Lv1/a;->b:LO1/k;

    .line 260
    .line 261
    iget v4, v3, LO1/k;->a:I

    .line 262
    .line 263
    int-to-float v4, v4

    .line 264
    neg-float v4, v4

    .line 265
    iget v3, v3, LO1/k;->b:I

    .line 266
    .line 267
    int-to-float v3, v3

    .line 268
    neg-float v3, v3

    .line 269
    invoke-virtual {v2, v4, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 270
    .line 271
    .line 272
    iget-object v3, p0, Lv1/a;->d:Landroidx/compose/ui/platform/a;

    .line 273
    .line 274
    invoke-virtual {v3}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    invoke-virtual {v3, v2}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 279
    .line 280
    .line 281
    invoke-static {v0}, LA1/i;->d(Landroid/view/ScrollCaptureSession;)Landroid/view/Surface;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    invoke-virtual {v0, v2}, Landroid/view/Surface;->unlockCanvasAndPost(Landroid/graphics/Canvas;)V

    .line 286
    .line 287
    .line 288
    iget-object p0, p0, Lv1/a;->f:LA1/m;

    .line 289
    .line 290
    iget p0, p0, LA1/m;->b:F

    .line 291
    .line 292
    invoke-static {p0}, Lqi/a;->b(F)I

    .line 293
    .line 294
    .line 295
    move-result p0

    .line 296
    new-instance v0, LO1/k;

    .line 297
    .line 298
    add-int/2addr p2, p0

    .line 299
    add-int/2addr p1, p0

    .line 300
    iget p0, v1, LO1/k;->c:I

    .line 301
    .line 302
    invoke-direct {v0, p3, p2, p0, p1}, LO1/k;-><init>(IIII)V

    .line 303
    .line 304
    .line 305
    return-object v0

    .line 306
    :catchall_0
    move-exception p0

    .line 307
    invoke-static {v0}, LA1/i;->d(Landroid/view/ScrollCaptureSession;)Landroid/view/Surface;

    .line 308
    .line 309
    .line 310
    move-result-object p1

    .line 311
    invoke-virtual {p1, v2}, Landroid/view/Surface;->unlockCanvasAndPost(Landroid/graphics/Canvas;)V

    .line 312
    .line 313
    .line 314
    throw p0

    .line 315
    :cond_b
    const-string p0, "Expected range ("

    .line 316
    .line 317
    const-string p1, ") to be \u2264 viewportSize="

    .line 318
    .line 319
    invoke-static {v5, v7, p0, p1}, LJ3/r;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object p0

    .line 323
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 324
    .line 325
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object p0

    .line 329
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    throw p1

    .line 333
    :cond_c
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 334
    .line 335
    .line 336
    new-instance p0, Ljava/lang/StringBuilder;

    .line 337
    .line 338
    const-string p1, "Expected min="

    .line 339
    .line 340
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 344
    .line 345
    .line 346
    const-string p1, " \u2264 max="

    .line 347
    .line 348
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 352
    .line 353
    .line 354
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object p0

    .line 358
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 359
    .line 360
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object p0

    .line 364
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    throw p1
.end method


# virtual methods
.method public final onScrollCaptureEnd(Ljava/lang/Runnable;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lv1/a;->e:LUj/d;

    .line 2
    .line 3
    sget-object v1, LNj/C0;->a:LNj/C0;

    .line 4
    .line 5
    new-instance v2, Lv1/a$b;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v2, p0, p1, v3}, Lv1/a$b;-><init>(Lv1/a;Ljava/lang/Runnable;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x2

    .line 12
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onScrollCaptureImageRequest(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Landroid/graphics/Rect;Ljava/util/function/Consumer;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/ScrollCaptureSession;",
            "Landroid/os/CancellationSignal;",
            "Landroid/graphics/Rect;",
            "Ljava/util/function/Consumer<",
            "Landroid/graphics/Rect;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lv1/a;->e:LUj/d;

    .line 2
    .line 3
    new-instance v1, Lv1/a$c;

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    move-object v2, p0

    .line 7
    move-object v3, p1

    .line 8
    move-object v4, p3

    .line 9
    move-object v5, p4

    .line 10
    invoke-direct/range {v1 .. v6}, Lv1/a$c;-><init>(Lv1/a;Landroid/view/ScrollCaptureSession;Landroid/graphics/Rect;Ljava/util/function/Consumer;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x3

    .line 14
    const/4 p1, 0x0

    .line 15
    invoke-static {v0, p1, p1, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    new-instance p1, LS0/u;

    .line 20
    .line 21
    const/4 p3, 0x2

    .line 22
    invoke-direct {p1, p2, p3}, LS0/u;-><init>(Ljava/lang/Object;I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 26
    .line 27
    .line 28
    new-instance p1, Lv1/e;

    .line 29
    .line 30
    invoke-direct {p1, p0}, Lv1/e;-><init>(LNj/J0;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2, p1}, Landroid/os/CancellationSignal;->setOnCancelListener(Landroid/os/CancellationSignal$OnCancelListener;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final onScrollCaptureSearch(Landroid/os/CancellationSignal;Ljava/util/function/Consumer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/CancellationSignal;",
            "Ljava/util/function/Consumer<",
            "Landroid/graphics/Rect;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lv1/a;->b:LO1/k;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/q;->p(LO1/k;)Landroid/graphics/Rect;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p2, p0}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onScrollCaptureStart(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lv1/a;->f:LA1/m;

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    iput p2, p1, LA1/m;->b:F

    .line 5
    .line 6
    iget-object p0, p0, Lv1/a;->c:Lv1/a$a;

    .line 7
    .line 8
    invoke-interface {p0}, Lv1/a$a;->b()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p3}, Ljava/lang/Runnable;->run()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
