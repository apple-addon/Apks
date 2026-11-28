.class public final Lmh/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lmh/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lmh/M$a;
    }
.end annotation


# static fields
.field public static final h:Lmh/M$a;

.field public static i:Z


# instance fields
.field public final a:Lmh/k;

.field public final b:Landroid/renderscript/RenderScript;

.field public c:Lmh/U;

.field public final d:LX0/a;

.field public e:LNj/J0;

.field public f:Z

.field public final g:LY0/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lmh/M$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lmh/M;->h:Lmh/M$a;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    sput-boolean v0, Lmh/M;->i:Z

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lmh/k;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lmh/M;->a:Lmh/k;

    .line 5
    .line 6
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/content/Context;

    .line 13
    .line 14
    invoke-static {v0}, Landroid/renderscript/RenderScript;->create(Landroid/content/Context;)Landroid/renderscript/RenderScript;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lmh/M;->b:Landroid/renderscript/RenderScript;

    .line 19
    .line 20
    new-instance v0, LX0/a;

    .line 21
    .line 22
    invoke-direct {v0}, LX0/a;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lmh/M;->d:LX0/a;

    .line 26
    .line 27
    sget-object v0, Lp1/o0;->g:Lz0/E1;

    .line 28
    .line 29
    invoke-static {p1, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, LV0/I;

    .line 34
    .line 35
    invoke-interface {p1}, LV0/I;->c()LY0/e;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Lmh/M;->g:LY0/e;

    .line 40
    .line 41
    return-void
.end method

.method public static final c(Lmh/M;LY0/e;FLgi/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    .line 4
    .line 5
    instance-of v1, p3, Lmh/P;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-object v1, p3

    .line 10
    check-cast v1, Lmh/P;

    .line 11
    .line 12
    iget v2, v1, Lmh/P;->k:I

    .line 13
    .line 14
    const/high16 v3, -0x80000000

    .line 15
    .line 16
    and-int v4, v2, v3

    .line 17
    .line 18
    if-eqz v4, :cond_0

    .line 19
    .line 20
    sub-int/2addr v2, v3

    .line 21
    iput v2, v1, Lmh/P;->k:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v1, Lmh/P;

    .line 25
    .line 26
    invoke-direct {v1, p0, p3}, Lmh/P;-><init>(Lmh/M;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object p3, v1, Lmh/P;->h:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v3, v1, Lmh/P;->k:I

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    const/4 v5, 0x2

    .line 37
    if-eqz v3, :cond_3

    .line 38
    .line 39
    if-eq v3, v0, :cond_2

    .line 40
    .line 41
    if-ne v3, v5, :cond_1

    .line 42
    .line 43
    iget p0, v1, Lmh/P;->g:I

    .line 44
    .line 45
    iget-object p1, v1, Lmh/P;->d:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p1, Ljava/lang/String;

    .line 48
    .line 49
    iget-object p2, v1, Lmh/P;->c:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p2, Lmh/U;

    .line 52
    .line 53
    iget-object v0, v1, Lmh/P;->b:Ljava/lang/Object;

    .line 54
    .line 55
    move-object v2, v0

    .line 56
    check-cast v2, Ljava/lang/String;

    .line 57
    .line 58
    iget-object v0, v1, Lmh/P;->a:Lmh/M;

    .line 59
    .line 60
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    .line 63
    goto/16 :goto_5

    .line 64
    .line 65
    :catchall_0
    move-exception v0

    .line 66
    move-object p2, v0

    .line 67
    goto/16 :goto_7

    .line 68
    .line 69
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 70
    .line 71
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 72
    .line 73
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p0

    .line 77
    :cond_2
    iget p0, v1, Lmh/P;->g:I

    .line 78
    .line 79
    iget p2, v1, Lmh/P;->f:F

    .line 80
    .line 81
    iget-object p1, v1, Lmh/P;->e:Ljava/lang/String;

    .line 82
    .line 83
    iget-object v3, v1, Lmh/P;->d:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v3, Lmh/U;

    .line 86
    .line 87
    iget-object v6, v1, Lmh/P;->c:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v6, Ljava/lang/String;

    .line 90
    .line 91
    iget-object v7, v1, Lmh/P;->b:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v7, LY0/e;

    .line 94
    .line 95
    iget-object v8, v1, Lmh/P;->a:Lmh/M;

    .line 96
    .line 97
    :try_start_1
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 98
    .line 99
    .line 100
    move-object p3, v3

    .line 101
    move-object v3, p1

    .line 102
    move p1, p0

    .line 103
    move-object p0, v8

    .line 104
    goto/16 :goto_3

    .line 105
    .line 106
    :catchall_1
    move-exception v0

    .line 107
    move-object p2, v0

    .line 108
    goto/16 :goto_c

    .line 109
    .line 110
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    const-string v6, "Haze-RenderScriptBlurEffect-updateSurface"

    .line 114
    .line 115
    invoke-static {v4, v6}, Lu5/a;->a(ILjava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :try_start_2
    iget-wide v7, p1, LY0/e;->u:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_c

    .line 119
    .line 120
    :try_start_3
    iget-object p3, p0, Lmh/M;->c:Lmh/U;

    .line 121
    .line 122
    if-eqz p3, :cond_4

    .line 123
    .line 124
    iget-wide v9, p3, Lmh/U;->b:J

    .line 125
    .line 126
    invoke-static {v9, v10, v7, v8}, LO1/l;->b(JJ)Z

    .line 127
    .line 128
    .line 129
    move-result v3

    .line 130
    if-eqz v3, :cond_4

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_4
    if-eqz p3, :cond_5

    .line 134
    .line 135
    iput-boolean v0, p3, Lmh/U;->h:Z

    .line 136
    .line 137
    iget-object v3, p3, Lmh/U;->c:Landroid/renderscript/ScriptIntrinsicBlur;

    .line 138
    .line 139
    invoke-virtual {v3}, Landroid/renderscript/BaseObj;->destroy()V

    .line 140
    .line 141
    .line 142
    iget-object v3, p3, Lmh/U;->d:Landroid/renderscript/Allocation;

    .line 143
    .line 144
    invoke-virtual {v3}, Landroid/renderscript/Allocation;->destroy()V

    .line 145
    .line 146
    .line 147
    iget-object v3, p3, Lmh/U;->e:Landroid/renderscript/Allocation;

    .line 148
    .line 149
    invoke-virtual {v3}, Landroid/renderscript/Allocation;->destroy()V

    .line 150
    .line 151
    .line 152
    iget-object p3, p3, Lmh/U;->a:Landroid/renderscript/RenderScript;

    .line 153
    .line 154
    invoke-virtual {p3}, Landroid/renderscript/RenderScript;->destroy()V

    .line 155
    .line 156
    .line 157
    :cond_5
    new-instance p3, Lmh/U;

    .line 158
    .line 159
    iget-object v3, p0, Lmh/M;->b:Landroid/renderscript/RenderScript;

    .line 160
    .line 161
    const-string v9, "renderScript"

    .line 162
    .line 163
    invoke-static {v3, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-direct {p3, v3, v7, v8}, Lmh/U;-><init>(Landroid/renderscript/RenderScript;J)V

    .line 167
    .line 168
    .line 169
    iput-object p3, p0, Lmh/M;->c:Lmh/U;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_d

    .line 170
    .line 171
    :goto_1
    :try_start_4
    const-string v3, "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface"

    .line 172
    .line 173
    invoke-static {v4, v3}, Lu5/a;->a(ILjava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_c

    .line 174
    .line 175
    .line 176
    :try_start_5
    iget-object v7, p3, Lmh/U;->d:Landroid/renderscript/Allocation;

    .line 177
    .line 178
    invoke-virtual {v7}, Landroid/renderscript/Allocation;->getSurface()Landroid/view/Surface;

    .line 179
    .line 180
    .line 181
    move-result-object v7

    .line 182
    const-string v8, "getSurface(...)"

    .line 183
    .line 184
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_a

    .line 185
    .line 186
    .line 187
    :try_start_6
    iget-object v8, p0, Lmh/M;->a:Lmh/k;

    .line 188
    .line 189
    invoke-static {v8}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 190
    .line 191
    .line 192
    move-result-object v8

    .line 193
    iget-object v8, v8, Lo1/E;->b0:LO1/c;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_9

    .line 194
    .line 195
    :try_start_7
    iget-object v9, p0, Lmh/M;->d:LX0/a;

    .line 196
    .line 197
    invoke-static {v7, p1, v8, v9}, Lmh/S;->a(Landroid/view/Surface;LY0/e;LO1/c;LX0/a;)V

    .line 198
    .line 199
    .line 200
    iput-object p0, v1, Lmh/P;->a:Lmh/M;

    .line 201
    .line 202
    iput-object p1, v1, Lmh/P;->b:Ljava/lang/Object;

    .line 203
    .line 204
    iput-object v6, v1, Lmh/P;->c:Ljava/lang/Object;

    .line 205
    .line 206
    iput-object p3, v1, Lmh/P;->d:Ljava/lang/Object;

    .line 207
    .line 208
    iput-object v3, v1, Lmh/P;->e:Ljava/lang/String;

    .line 209
    .line 210
    iput p2, v1, Lmh/P;->f:F

    .line 211
    .line 212
    iput v4, v1, Lmh/P;->g:I

    .line 213
    .line 214
    iput v0, v1, Lmh/P;->k:I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_8

    .line 215
    .line 216
    :try_start_8
    iget-object v7, p3, Lmh/U;->g:LPj/c;

    .line 217
    .line 218
    invoke-virtual {v7, v1}, LPj/c;->F(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v7

    .line 222
    if-ne v7, v2, :cond_6

    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_6
    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_7

    .line 226
    .line 227
    :goto_2
    if-ne v7, v2, :cond_7

    .line 228
    .line 229
    goto :goto_4

    .line 230
    :cond_7
    move-object v7, p1

    .line 231
    move p1, v4

    .line 232
    :goto_3
    :try_start_9
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 233
    .line 234
    :try_start_a
    invoke-static {v4, v3}, Lu5/a;->c(ILjava/lang/String;)V

    .line 235
    .line 236
    .line 237
    iget-object v3, p0, Lmh/M;->a:Lmh/k;

    .line 238
    .line 239
    iget-boolean v8, v3, LO0/i$c;->H:Z

    .line 240
    .line 241
    if-nez v8, :cond_8

    .line 242
    .line 243
    goto/16 :goto_9

    .line 244
    .line 245
    :cond_8
    const/4 v8, 0x0

    .line 246
    cmpl-float v8, p2, v8

    .line 247
    .line 248
    if-lez v8, :cond_a

    .line 249
    .line 250
    const-string v3, "Haze-RenderScriptBlurEffect-updateSurface-applyBlur"

    .line 251
    .line 252
    invoke-static {v4, v3}, Lu5/a;->a(ILjava/lang/String;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 253
    .line 254
    .line 255
    :try_start_b
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 256
    .line 257
    new-instance v7, Lmh/Q;

    .line 258
    .line 259
    const/4 v8, 0x0

    .line 260
    invoke-direct {v7, p3, p2, v8}, Lmh/Q;-><init>(Lmh/U;FLkotlin/coroutines/Continuation;)V

    .line 261
    .line 262
    .line 263
    iput-object p0, v1, Lmh/P;->a:Lmh/M;

    .line 264
    .line 265
    iput-object v6, v1, Lmh/P;->b:Ljava/lang/Object;

    .line 266
    .line 267
    iput-object p3, v1, Lmh/P;->c:Ljava/lang/Object;

    .line 268
    .line 269
    iput-object v3, v1, Lmh/P;->d:Ljava/lang/Object;

    .line 270
    .line 271
    iput-object v8, v1, Lmh/P;->e:Ljava/lang/String;

    .line 272
    .line 273
    iput p1, v1, Lmh/P;->g:I

    .line 274
    .line 275
    iput v5, v1, Lmh/P;->k:I

    .line 276
    .line 277
    invoke-static {v0, v7, v1}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object p2
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 281
    if-ne p2, v2, :cond_9

    .line 282
    .line 283
    :goto_4
    return-object v2

    .line 284
    :cond_9
    move-object v0, p0

    .line 285
    move p0, p1

    .line 286
    move-object p2, p3

    .line 287
    move-object p1, v3

    .line 288
    move-object v2, v6

    .line 289
    :goto_5
    :try_start_c
    sget-object p3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 290
    .line 291
    :try_start_d
    invoke-static {v4, p1}, Lu5/a;->c(ILjava/lang/String;)V

    .line 292
    .line 293
    .line 294
    const-string p1, "Haze-RenderScriptBlurEffect-updateSurface-drawToContentLayer"

    .line 295
    .line 296
    invoke-static {p1}, Lu5/a;->b(Ljava/lang/String;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_3

    .line 297
    .line 298
    .line 299
    :try_start_e
    iget-object p1, p2, Lmh/U;->f:Landroid/graphics/Bitmap;

    .line 300
    .line 301
    iget-object v3, v0, Lmh/M;->g:LY0/e;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    .line 302
    .line 303
    iget-object p2, v0, Lmh/M;->a:Lmh/k;

    .line 304
    .line 305
    :try_start_f
    invoke-static {p2}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 306
    .line 307
    .line 308
    move-result-object p3

    .line 309
    iget-object v4, p3, Lo1/E;->b0:LO1/c;

    .line 310
    .line 311
    sget-object p3, Lp1/o0;->n:Lz0/E1;

    .line 312
    .line 313
    invoke-static {p2, p3}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object p2

    .line 317
    move-object v5, p2

    .line 318
    check-cast v5, LO1/n;

    .line 319
    .line 320
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 321
    .line 322
    .line 323
    move-result p2

    .line 324
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 325
    .line 326
    .line 327
    move-result p3

    .line 328
    int-to-long v0, p2

    .line 329
    const/16 p2, 0x20

    .line 330
    .line 331
    shl-long/2addr v0, p2

    .line 332
    int-to-long p2, p3

    .line 333
    const-wide v6, 0xffffffffL

    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    and-long/2addr p2, v6

    .line 339
    or-long v6, v0, p2

    .line 340
    .line 341
    new-instance v8, LDi/r;

    .line 342
    .line 343
    const/4 p2, 0x3

    .line 344
    invoke-direct {v8, p1, p2}, LDi/r;-><init>(Ljava/lang/Object;I)V

    .line 345
    .line 346
    .line 347
    invoke-virtual/range {v3 .. v8}, LY0/e;->g(LO1/c;LO1/n;JLoi/l;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_2

    .line 348
    .line 349
    .line 350
    :try_start_10
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 351
    .line 352
    .line 353
    move p1, p0

    .line 354
    move-object v6, v2

    .line 355
    goto :goto_9

    .line 356
    :goto_6
    move v4, p0

    .line 357
    move-object v6, v2

    .line 358
    goto/16 :goto_d

    .line 359
    .line 360
    :catchall_2
    move-exception v0

    .line 361
    move-object p1, v0

    .line 362
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 363
    .line 364
    .line 365
    throw p1

    .line 366
    :catchall_3
    move-exception v0

    .line 367
    move-object p1, v0

    .line 368
    goto :goto_6

    .line 369
    :catchall_4
    move-exception v0

    .line 370
    move-object p2, v0

    .line 371
    move p0, p1

    .line 372
    move-object p1, v3

    .line 373
    move-object v2, v6

    .line 374
    :goto_7
    invoke-static {v4, p1}, Lu5/a;->c(ILjava/lang/String;)V

    .line 375
    .line 376
    .line 377
    throw p2
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_3

    .line 378
    :catchall_5
    move-exception v0

    .line 379
    move-object p0, v0

    .line 380
    move v4, p1

    .line 381
    :goto_8
    move-object p1, p0

    .line 382
    goto :goto_d

    .line 383
    :cond_a
    move p2, v0

    .line 384
    :try_start_11
    iget-object v0, p0, Lmh/M;->g:LY0/e;

    .line 385
    .line 386
    invoke-static {v3}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 387
    .line 388
    .line 389
    move-result-object p3

    .line 390
    iget-object v1, p3, Lo1/E;->b0:LO1/c;

    .line 391
    .line 392
    iget-object p0, p0, Lmh/M;->a:Lmh/k;

    .line 393
    .line 394
    sget-object p3, Lp1/o0;->n:Lz0/E1;

    .line 395
    .line 396
    invoke-static {p0, p3}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object p0

    .line 400
    move-object v2, p0

    .line 401
    check-cast v2, LO1/n;

    .line 402
    .line 403
    iget-wide v3, v7, LY0/e;->u:J

    .line 404
    .line 405
    new-instance v5, LVi/c;

    .line 406
    .line 407
    invoke-direct {v5, v7, p2}, LVi/c;-><init>(Ljava/lang/Object;I)V

    .line 408
    .line 409
    .line 410
    invoke-virtual/range {v0 .. v5}, LY0/e;->g(LO1/c;LO1/n;JLoi/l;)V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_5

    .line 411
    .line 412
    .line 413
    :goto_9
    invoke-static {p1, v6}, Lu5/a;->c(ILjava/lang/String;)V

    .line 414
    .line 415
    .line 416
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 417
    .line 418
    return-object p0

    .line 419
    :catchall_6
    move-exception v0

    .line 420
    move-object p2, v0

    .line 421
    move p0, p1

    .line 422
    move-object p1, v3

    .line 423
    goto :goto_c

    .line 424
    :goto_a
    move-object p2, p0

    .line 425
    goto :goto_b

    .line 426
    :catchall_7
    move-exception v0

    .line 427
    move-object p0, v0

    .line 428
    goto :goto_a

    .line 429
    :goto_b
    move-object p1, v3

    .line 430
    move p0, v4

    .line 431
    goto :goto_c

    .line 432
    :catchall_8
    move-exception v0

    .line 433
    move-object p2, v0

    .line 434
    goto :goto_b

    .line 435
    :catchall_9
    move-exception v0

    .line 436
    move-object p0, v0

    .line 437
    goto :goto_a

    .line 438
    :catchall_a
    move-exception v0

    .line 439
    move-object p0, v0

    .line 440
    goto :goto_a

    .line 441
    :goto_c
    :try_start_12
    invoke-static {v4, p1}, Lu5/a;->c(ILjava/lang/String;)V

    .line 442
    .line 443
    .line 444
    throw p2
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_b

    .line 445
    :catchall_b
    move-exception v0

    .line 446
    move-object p1, v0

    .line 447
    move v4, p0

    .line 448
    goto :goto_d

    .line 449
    :catchall_c
    move-exception v0

    .line 450
    move-object p1, v0

    .line 451
    goto :goto_d

    .line 452
    :catchall_d
    move-exception v0

    .line 453
    move-object p0, v0

    .line 454
    goto :goto_8

    .line 455
    :goto_d
    invoke-static {v4, v6}, Lu5/a;->c(ILjava/lang/String;)V

    .line 456
    .line 457
    .line 458
    throw p1
.end method


# virtual methods
.method public final a(LX0/c;)V
    .locals 13

    .line 1
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 2
    .line 3
    iget-object v2, p0, Lmh/M;->a:Lmh/k;

    .line 4
    .line 5
    invoke-static {v2, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    move-object v9, v0

    .line 10
    check-cast v9, Landroid/content/Context;

    .line 11
    .line 12
    iget-wide v6, v2, Lmh/k;->b0:J

    .line 13
    .line 14
    new-instance v8, Lkotlin/jvm/internal/C;

    .line 15
    .line 16
    invoke-direct {v8}, Lkotlin/jvm/internal/C;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-static {v2}, Lmh/m;->a(Lmh/k;)F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, v8, Lkotlin/jvm/internal/C;->a:F

    .line 24
    .line 25
    new-instance v0, Lkotlin/jvm/internal/C;

    .line 26
    .line 27
    invoke-direct {v0}, Lkotlin/jvm/internal/C;-><init>()V

    .line 28
    .line 29
    .line 30
    iget v1, v8, Lkotlin/jvm/internal/C;->a:F

    .line 31
    .line 32
    invoke-interface {p1}, LO1/c;->getDensity()F

    .line 33
    .line 34
    .line 35
    invoke-static {v2}, Lmh/m;->f(Lmh/k;)F

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    invoke-interface {p1, v3}, LO1/c;->A1(F)F

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    mul-float/2addr v3, v1

    .line 44
    iput v3, v0, Lkotlin/jvm/internal/C;->a:F

    .line 45
    .line 46
    const/high16 v1, 0x41c80000    # 25.0f

    .line 47
    .line 48
    cmpl-float v4, v3, v1

    .line 49
    .line 50
    if-lez v4, :cond_0

    .line 51
    .line 52
    iget v4, v8, Lkotlin/jvm/internal/C;->a:F

    .line 53
    .line 54
    div-float v3, v1, v3

    .line 55
    .line 56
    mul-float/2addr v3, v4

    .line 57
    iput v3, v8, Lkotlin/jvm/internal/C;->a:F

    .line 58
    .line 59
    iput v1, v0, Lkotlin/jvm/internal/C;->a:F

    .line 60
    .line 61
    :cond_0
    iget-object v10, p0, Lmh/M;->g:LY0/e;

    .line 62
    .line 63
    iget-wide v3, v10, LY0/e;->u:J

    .line 64
    .line 65
    const-wide/16 v11, 0x0

    .line 66
    .line 67
    invoke-static {v3, v4, v11, v12}, LO1/l;->b(JJ)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    iget-object v1, p0, Lmh/M;->e:LNj/J0;

    .line 75
    .line 76
    if-eqz v1, :cond_2

    .line 77
    .line 78
    invoke-virtual {v1}, LNj/x0;->isActive()Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    const/4 v3, 0x1

    .line 83
    if-ne v1, v3, :cond_2

    .line 84
    .line 85
    iput-boolean v3, p0, Lmh/M;->f:Z

    .line 86
    .line 87
    move-object v1, p1

    .line 88
    goto :goto_1

    .line 89
    :cond_2
    :goto_0
    const/4 v1, 0x0

    .line 90
    iput-boolean v1, p0, Lmh/M;->f:Z

    .line 91
    .line 92
    iget v3, v8, Lkotlin/jvm/internal/C;->a:F

    .line 93
    .line 94
    iget-wide v4, v2, Lmh/k;->a0:J

    .line 95
    .line 96
    move-object v1, p1

    .line 97
    invoke-static/range {v1 .. v7}, Lmh/d;->a(LX0/c;Lmh/k;FJJ)LY0/e;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-eqz p1, :cond_4

    .line 102
    .line 103
    invoke-static {v2}, Lmh/m;->i(Lmh/k;)Z

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    invoke-virtual {p1, v3}, LY0/e;->i(Z)V

    .line 108
    .line 109
    .line 110
    iget-wide v3, v10, LY0/e;->u:J

    .line 111
    .line 112
    invoke-static {v3, v4, v11, v12}, LO1/l;->b(JJ)Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    const/4 v4, 0x0

    .line 117
    if-eqz v3, :cond_3

    .line 118
    .line 119
    new-instance v3, Lmh/N;

    .line 120
    .line 121
    invoke-direct {v3, p0, p1, v0, v4}, Lmh/N;-><init>(Lmh/M;LY0/e;Lkotlin/jvm/internal/C;Lkotlin/coroutines/Continuation;)V

    .line 122
    .line 123
    .line 124
    invoke-static {v3}, LNj/g;->e(Loi/p;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_3
    invoke-virtual {v2}, LO0/i$c;->f2()LNj/G;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    sget-object v5, LNj/Y;->a:LXj/c;

    .line 133
    .line 134
    sget-object v5, LUj/q;->a:LOj/e;

    .line 135
    .line 136
    invoke-virtual {v5}, LOj/e;->z0()LOj/e;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    new-instance v10, Lmh/O;

    .line 141
    .line 142
    invoke-direct {v10, p0, p1, v0, v4}, Lmh/O;-><init>(Lmh/M;LY0/e;Lkotlin/jvm/internal/C;Lkotlin/coroutines/Continuation;)V

    .line 143
    .line 144
    .line 145
    const/4 p1, 0x2

    .line 146
    invoke-static {v3, v5, v4, v10, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    iput-object p1, p0, Lmh/M;->e:LNj/J0;

    .line 151
    .line 152
    :cond_4
    :goto_1
    new-instance v3, Lmh/K;

    .line 153
    .line 154
    move-object v4, p0

    .line 155
    move-object v5, v1

    .line 156
    invoke-direct/range {v3 .. v9}, Lmh/K;-><init>(Lmh/M;LX0/c;JLkotlin/jvm/internal/C;Landroid/content/Context;)V

    .line 157
    .line 158
    .line 159
    invoke-static {v2, v3}, Lg1/c;->m(Lo1/h;Loi/l;)V

    .line 160
    .line 161
    .line 162
    return-void
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lmh/M;->e:LNj/J0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    sget-object v0, Lp1/o0;->g:Lz0/E1;

    .line 10
    .line 11
    iget-object v1, p0, Lmh/M;->a:Lmh/k;

    .line 12
    .line 13
    invoke-static {v1, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LV0/I;

    .line 18
    .line 19
    iget-object v1, p0, Lmh/M;->g:LY0/e;

    .line 20
    .line 21
    invoke-interface {v0, v1}, LV0/I;->a(LY0/e;)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lmh/M;->c:Lmh/U;

    .line 25
    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    iput-boolean v0, p0, Lmh/U;->h:Z

    .line 30
    .line 31
    iget-object v0, p0, Lmh/U;->c:Landroid/renderscript/ScriptIntrinsicBlur;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/renderscript/BaseObj;->destroy()V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lmh/U;->d:Landroid/renderscript/Allocation;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/renderscript/Allocation;->destroy()V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lmh/U;->e:Landroid/renderscript/Allocation;

    .line 42
    .line 43
    invoke-virtual {v0}, Landroid/renderscript/Allocation;->destroy()V

    .line 44
    .line 45
    .line 46
    iget-object p0, p0, Lmh/U;->a:Landroid/renderscript/RenderScript;

    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/renderscript/RenderScript;->destroy()V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void
.end method
