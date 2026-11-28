.class public final Lpc/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Z

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:Lz0/t0;

.field public final synthetic e:Lz0/t0;

.field public final synthetic f:Z

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:F

.field public final synthetic j:Z

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:LH0/h;


# direct methods
.method public constructor <init>(Landroid/content/Context;ZLz0/t0;Lz0/t0;Lz0/t0;ZLjava/lang/String;FZLjava/lang/String;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/k;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-boolean p2, p0, Lpc/k;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lpc/k;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lpc/k;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p5, p0, Lpc/k;->e:Lz0/t0;

    .line 13
    .line 14
    iput-boolean p6, p0, Lpc/k;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, Lpc/k;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput p8, p0, Lpc/k;->h:F

    .line 19
    .line 20
    iput-boolean p9, p0, Lpc/k;->j:Z

    .line 21
    .line 22
    iput-object p10, p0, Lpc/k;->k:Ljava/lang/String;

    .line 23
    .line 24
    iput-object p11, p0, Lpc/k;->l:LH0/h;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    check-cast v3, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v7, 0x2

    .line 18
    if-ne v1, v7, :cond_1

    .line 19
    .line 20
    invoke-interface {v3}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v3}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_5

    .line 31
    .line 32
    :cond_1
    :goto_0
    iget-object v1, v0, Lpc/k;->c:Lz0/t0;

    .line 33
    .line 34
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Ljava/lang/Boolean;

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 41
    .line 42
    .line 43
    move-result v8

    .line 44
    iget-object v9, v0, Lpc/k;->d:Lz0/t0;

    .line 45
    .line 46
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 53
    .line 54
    .line 55
    move-result v10

    .line 56
    iget-object v1, v0, Lpc/k;->e:Lz0/t0;

    .line 57
    .line 58
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    move-object v11, v1

    .line 63
    check-cast v11, Lmc/O$d;

    .line 64
    .line 65
    const-string v1, "context"

    .line 66
    .line 67
    iget-object v2, v0, Lpc/k;->a:Landroid/content/Context;

    .line 68
    .line 69
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const-string v1, "playbackInfo"

    .line 73
    .line 74
    invoke-static {v11, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    const v1, 0x35deb86e

    .line 78
    .line 79
    .line 80
    invoke-interface {v3, v1}, Lz0/n;->P(I)V

    .line 81
    .line 82
    .line 83
    sget-object v12, LX2/s$a;->a:LX2/s$a;

    .line 84
    .line 85
    new-instance v1, LX2/a;

    .line 86
    .line 87
    const v13, 0x7f080351

    .line 88
    .line 89
    .line 90
    invoke-direct {v1, v13}, LX2/a;-><init>(I)V

    .line 91
    .line 92
    .line 93
    const/4 v2, 0x6

    .line 94
    const/4 v14, 0x0

    .line 95
    invoke-static {v12, v1, v14, v2}, LX2/c;->a(LX2/s;LX2/E;LX2/f;I)LX2/s;

    .line 96
    .line 97
    .line 98
    move-result-object v15

    .line 99
    const v1, -0x26dd7e7e

    .line 100
    .line 101
    .line 102
    invoke-interface {v3, v1}, Lz0/n;->P(I)V

    .line 103
    .line 104
    .line 105
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 110
    .line 111
    if-ne v1, v2, :cond_2

    .line 112
    .line 113
    invoke-static {}, Lja/h1;->a()LQj/b0;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-interface {v3, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    :cond_2
    check-cast v1, LQj/g;

    .line 121
    .line 122
    invoke-interface {v3}, Lz0/n;->J()V

    .line 123
    .line 124
    .line 125
    sget-object v2, Lja/h1;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 126
    .line 127
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    check-cast v4, Ljava/lang/Boolean;

    .line 132
    .line 133
    if-eqz v4, :cond_3

    .line 134
    .line 135
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    goto :goto_2

    .line 140
    :cond_3
    sget-object v4, LNj/Y;->a:LXj/c;

    .line 141
    .line 142
    sget-object v4, LXj/b;->b:LXj/b;

    .line 143
    .line 144
    new-instance v5, Lja/g1;

    .line 145
    .line 146
    invoke-direct {v5, v7, v14}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 147
    .line 148
    .line 149
    invoke-static {v4, v5}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    check-cast v4, Ljava/lang/Boolean;

    .line 154
    .line 155
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    :cond_4
    invoke-virtual {v2, v14, v4}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v6

    .line 163
    if-eqz v6, :cond_5

    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_5
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    if-eqz v6, :cond_4

    .line 171
    .line 172
    :goto_1
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    check-cast v2, Ljava/lang/Boolean;

    .line 177
    .line 178
    if-eqz v2, :cond_6

    .line 179
    .line 180
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    goto :goto_2

    .line 185
    :cond_6
    move v2, v5

    .line 186
    :goto_2
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    const/4 v5, 0x0

    .line 191
    const/4 v6, 0x2

    .line 192
    move-object v4, v3

    .line 193
    const/4 v3, 0x0

    .line 194
    invoke-static/range {v1 .. v6}, LC4/f;->b(LQj/g;Ljava/lang/Object;Lei/e;Lz0/n;II)Lz0/t0;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    if-eqz v8, :cond_8

    .line 199
    .line 200
    iget-boolean v2, v0, Lpc/k;->b:Z

    .line 201
    .line 202
    if-eqz v2, :cond_8

    .line 203
    .line 204
    iget-object v2, v11, Lmc/O$d;->g:Landroid/graphics/Bitmap;

    .line 205
    .line 206
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 207
    .line 208
    const/16 v5, 0x1f

    .line 209
    .line 210
    if-lt v3, v5, :cond_7

    .line 211
    .line 212
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    check-cast v1, Ljava/lang/Boolean;

    .line 217
    .line 218
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    if-eqz v1, :cond_7

    .line 223
    .line 224
    if-eqz v2, :cond_7

    .line 225
    .line 226
    iget-object v1, v11, Lmc/O$d;->h:Landroid/graphics/Bitmap;

    .line 227
    .line 228
    if-eqz v1, :cond_7

    .line 229
    .line 230
    new-instance v2, LX2/e;

    .line 231
    .line 232
    invoke-direct {v2, v1}, LX2/e;-><init>(Landroid/graphics/Bitmap;)V

    .line 233
    .line 234
    .line 235
    const/4 v1, 0x4

    .line 236
    invoke-static {v12, v2, v14, v1}, LX2/c;->a(LX2/s;LX2/E;LX2/f;I)LX2/s;

    .line 237
    .line 238
    .line 239
    move-result-object v15

    .line 240
    invoke-interface {v4}, Lz0/n;->J()V

    .line 241
    .line 242
    .line 243
    :goto_3
    move-object v10, v15

    .line 244
    goto :goto_4

    .line 245
    :cond_7
    iget v1, v11, Lmc/O$d;->f:I

    .line 246
    .line 247
    new-instance v2, LX2/a;

    .line 248
    .line 249
    invoke-direct {v2, v13}, LX2/a;-><init>(I)V

    .line 250
    .line 251
    .line 252
    invoke-static {v1}, LF3/m;->c(I)J

    .line 253
    .line 254
    .line 255
    move-result-wide v5

    .line 256
    invoke-static {v1}, LF3/m;->c(I)J

    .line 257
    .line 258
    .line 259
    move-result-wide v10

    .line 260
    new-instance v1, Lf3/c;

    .line 261
    .line 262
    invoke-direct {v1, v5, v6, v10, v11}, Lf3/c;-><init>(JJ)V

    .line 263
    .line 264
    .line 265
    new-instance v3, LX2/f;

    .line 266
    .line 267
    new-instance v5, LX2/F;

    .line 268
    .line 269
    invoke-direct {v5, v1}, LX2/F;-><init>(Lm3/a;)V

    .line 270
    .line 271
    .line 272
    invoke-direct {v3, v5}, LX2/f;-><init>(LX2/F;)V

    .line 273
    .line 274
    .line 275
    invoke-static {v12, v2, v3, v7}, LX2/c;->a(LX2/s;LX2/E;LX2/f;I)LX2/s;

    .line 276
    .line 277
    .line 278
    move-result-object v15

    .line 279
    invoke-interface {v4}, Lz0/n;->J()V

    .line 280
    .line 281
    .line 282
    goto :goto_3

    .line 283
    :cond_8
    if-eqz v10, :cond_9

    .line 284
    .line 285
    new-instance v1, LX2/a;

    .line 286
    .line 287
    invoke-direct {v1, v13}, LX2/a;-><init>(I)V

    .line 288
    .line 289
    .line 290
    sget-object v2, LX2/j;->e:Lz0/E1;

    .line 291
    .line 292
    invoke-interface {v4, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    check-cast v2, Lf3/a;

    .line 297
    .line 298
    iget-object v2, v2, Lf3/a;->A:Lm3/a;

    .line 299
    .line 300
    new-instance v3, LX2/f;

    .line 301
    .line 302
    new-instance v5, LX2/F;

    .line 303
    .line 304
    invoke-direct {v5, v2}, LX2/F;-><init>(Lm3/a;)V

    .line 305
    .line 306
    .line 307
    invoke-direct {v3, v5}, LX2/f;-><init>(LX2/F;)V

    .line 308
    .line 309
    .line 310
    invoke-static {v12, v1, v3, v7}, LX2/c;->a(LX2/s;LX2/E;LX2/f;I)LX2/s;

    .line 311
    .line 312
    .line 313
    move-result-object v15

    .line 314
    :cond_9
    invoke-interface {v4}, Lz0/n;->J()V

    .line 315
    .line 316
    .line 317
    goto :goto_3

    .line 318
    :goto_4
    invoke-static {v12}, Lg3/B;->b(LX2/s;)LX2/s;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    move-object v2, v1

    .line 323
    sget-object v1, Lg3/a;->e:Lg3/a;

    .line 324
    .line 325
    move-object/from16 v18, v9

    .line 326
    .line 327
    new-instance v9, Lpc/j;

    .line 328
    .line 329
    iget-object v3, v0, Lpc/k;->l:LH0/h;

    .line 330
    .line 331
    iget-boolean v11, v0, Lpc/k;->f:Z

    .line 332
    .line 333
    iget-object v12, v0, Lpc/k;->a:Landroid/content/Context;

    .line 334
    .line 335
    iget-object v13, v0, Lpc/k;->g:Ljava/lang/String;

    .line 336
    .line 337
    iget v14, v0, Lpc/k;->h:F

    .line 338
    .line 339
    iget-boolean v15, v0, Lpc/k;->j:Z

    .line 340
    .line 341
    iget-object v0, v0, Lpc/k;->k:Ljava/lang/String;

    .line 342
    .line 343
    move-object/from16 v16, v0

    .line 344
    .line 345
    move-object/from16 v17, v3

    .line 346
    .line 347
    invoke-direct/range {v9 .. v18}, Lpc/j;-><init>(LX2/s;ZLandroid/content/Context;Ljava/lang/String;FZLjava/lang/String;LH0/h;Lz0/t0;)V

    .line 348
    .line 349
    .line 350
    const v0, -0x34399929    # -2.600491E7f

    .line 351
    .line 352
    .line 353
    const/4 v3, 0x1

    .line 354
    invoke-static {v0, v3, v9, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    move-object v3, v4

    .line 359
    const/16 v4, 0x180

    .line 360
    .line 361
    const/4 v5, 0x0

    .line 362
    move-object/from16 v19, v2

    .line 363
    .line 364
    move-object v2, v0

    .line 365
    move-object/from16 v0, v19

    .line 366
    .line 367
    invoke-static/range {v0 .. v5}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 368
    .line 369
    .line 370
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 371
    .line 372
    return-object v0
.end method
