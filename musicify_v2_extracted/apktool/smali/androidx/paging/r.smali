.class public final Landroidx/paging/r;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/r$a;,
        Landroidx/paging/r$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LNj/G;

.field public final b:Landroidx/paging/T$d;

.field public final c:Landroidx/paging/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/b0<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public final d:LNj/C;

.field public final e:LNj/C;

.field public final f:Landroidx/paging/g;

.field public final g:Landroidx/paging/r$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/r$a<",
            "TK;>;"
        }
    .end annotation
.end field

.field public final h:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final i:Landroidx/paging/s;


# direct methods
.method public constructor <init>(LNj/G;Landroidx/paging/T$d;Landroidx/paging/b0;LNj/C;LNj/C;Landroidx/paging/g;Landroidx/paging/r$a;)V
    .locals 1

    .line 1
    const-string v0, "pagedListScope"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "config"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "source"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "notifyDispatcher"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "fetchDispatcher"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "keyProvider"

    .line 27
    .line 28
    invoke-static {p7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Landroidx/paging/r;->a:LNj/G;

    .line 35
    .line 36
    iput-object p2, p0, Landroidx/paging/r;->b:Landroidx/paging/T$d;

    .line 37
    .line 38
    iput-object p3, p0, Landroidx/paging/r;->c:Landroidx/paging/b0;

    .line 39
    .line 40
    iput-object p4, p0, Landroidx/paging/r;->d:LNj/C;

    .line 41
    .line 42
    iput-object p5, p0, Landroidx/paging/r;->e:LNj/C;

    .line 43
    .line 44
    iput-object p6, p0, Landroidx/paging/r;->f:Landroidx/paging/g;

    .line 45
    .line 46
    iput-object p7, p0, Landroidx/paging/r;->g:Landroidx/paging/r$a;

    .line 47
    .line 48
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 49
    .line 50
    const/4 p2, 0x0

    .line 51
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Landroidx/paging/r;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 55
    .line 56
    new-instance p1, Landroidx/paging/s;

    .line 57
    .line 58
    invoke-direct {p1, p0}, Landroidx/paging/s;-><init>(Landroidx/paging/r;)V

    .line 59
    .line 60
    .line 61
    iput-object p1, p0, Landroidx/paging/r;->i:Landroidx/paging/s;

    .line 62
    .line 63
    return-void
.end method


# virtual methods
.method public final a(LT4/D;Landroidx/paging/b0$b$b;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT4/D;",
            "Landroidx/paging/b0$b$b<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, Landroidx/paging/r;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 8
    .line 9
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v3, v0, Landroidx/paging/r;->f:Landroidx/paging/g;

    .line 17
    .line 18
    const-string v4, "type"

    .line 19
    .line 20
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v4, "page"

    .line 24
    .line 25
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v4, v3, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 29
    .line 30
    iget v5, v4, Landroidx/paging/V;->b:I

    .line 31
    .line 32
    iget v6, v4, Landroidx/paging/V;->g:I

    .line 33
    .line 34
    add-int/2addr v6, v5

    .line 35
    iget v7, v4, Landroidx/paging/V;->f:I

    .line 36
    .line 37
    const/4 v8, 0x2

    .line 38
    div-int/2addr v7, v8

    .line 39
    add-int/2addr v7, v5

    .line 40
    const/4 v5, 0x1

    .line 41
    const/4 v9, 0x0

    .line 42
    if-le v6, v7, :cond_1

    .line 43
    .line 44
    move v6, v5

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    move v6, v9

    .line 47
    :goto_0
    iget-object v7, v4, Landroidx/paging/V;->a:Ljava/util/ArrayList;

    .line 48
    .line 49
    iget-object v10, v2, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 50
    .line 51
    iget-boolean v11, v3, Landroidx/paging/g;->W:Z

    .line 52
    .line 53
    iget v12, v3, Landroidx/paging/T;->g:I

    .line 54
    .line 55
    iget-object v13, v3, Landroidx/paging/T;->e:Landroidx/paging/T$d;

    .line 56
    .line 57
    if-eqz v11, :cond_2

    .line 58
    .line 59
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 63
    .line 64
    .line 65
    move-result v14

    .line 66
    iget v15, v4, Landroidx/paging/V;->f:I

    .line 67
    .line 68
    add-int/2addr v15, v14

    .line 69
    const v14, 0x7fffffff

    .line 70
    .line 71
    .line 72
    if-le v15, v14, :cond_2

    .line 73
    .line 74
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 75
    .line 76
    .line 77
    move-result v14

    .line 78
    if-le v14, v5, :cond_2

    .line 79
    .line 80
    iget v14, v4, Landroidx/paging/V;->f:I

    .line 81
    .line 82
    if-lt v14, v12, :cond_2

    .line 83
    .line 84
    move v14, v5

    .line 85
    goto :goto_1

    .line 86
    :cond_2
    move v14, v9

    .line 87
    :goto_1
    sget-object v15, LT4/D;->APPEND:LT4/D;

    .line 88
    .line 89
    if-ne v1, v15, :cond_6

    .line 90
    .line 91
    if-eqz v14, :cond_3

    .line 92
    .line 93
    if-nez v6, :cond_3

    .line 94
    .line 95
    iput v9, v3, Landroidx/paging/g;->L:I

    .line 96
    .line 97
    move/from16 v16, v5

    .line 98
    .line 99
    goto/16 :goto_5

    .line 100
    .line 101
    :cond_3
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 102
    .line 103
    .line 104
    move-result v14

    .line 105
    if-nez v14, :cond_4

    .line 106
    .line 107
    move/from16 v16, v5

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_4
    invoke-virtual {v7, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    iget v2, v4, Landroidx/paging/V;->f:I

    .line 114
    .line 115
    add-int/2addr v2, v14

    .line 116
    iput v2, v4, Landroidx/paging/V;->f:I

    .line 117
    .line 118
    iget v2, v4, Landroidx/paging/V;->c:I

    .line 119
    .line 120
    invoke-static {v2, v14}, Ljava/lang/Math;->min(II)I

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    sub-int v15, v14, v2

    .line 125
    .line 126
    if-eqz v2, :cond_5

    .line 127
    .line 128
    iget v8, v4, Landroidx/paging/V;->c:I

    .line 129
    .line 130
    sub-int/2addr v8, v2

    .line 131
    iput v8, v4, Landroidx/paging/V;->c:I

    .line 132
    .line 133
    :cond_5
    iget v8, v4, Landroidx/paging/V;->b:I

    .line 134
    .line 135
    move/from16 v16, v5

    .line 136
    .line 137
    iget v5, v4, Landroidx/paging/V;->f:I

    .line 138
    .line 139
    add-int/2addr v8, v5

    .line 140
    sub-int/2addr v8, v14

    .line 141
    invoke-virtual {v3, v8, v2}, Landroidx/paging/T;->y(II)V

    .line 142
    .line 143
    .line 144
    add-int/2addr v8, v2

    .line 145
    invoke-virtual {v3, v8, v15}, Landroidx/paging/T;->A(II)V

    .line 146
    .line 147
    .line 148
    :goto_2
    iget v2, v3, Landroidx/paging/g;->L:I

    .line 149
    .line 150
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 151
    .line 152
    .line 153
    move-result v5

    .line 154
    sub-int/2addr v2, v5

    .line 155
    iput v2, v3, Landroidx/paging/g;->L:I

    .line 156
    .line 157
    if-lez v2, :cond_a

    .line 158
    .line 159
    move-object v2, v10

    .line 160
    check-cast v2, Ljava/util/Collection;

    .line 161
    .line 162
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    if-nez v2, :cond_a

    .line 167
    .line 168
    :goto_3
    move/from16 v2, v16

    .line 169
    .line 170
    goto :goto_6

    .line 171
    :cond_6
    move/from16 v16, v5

    .line 172
    .line 173
    sget-object v5, LT4/D;->PREPEND:LT4/D;

    .line 174
    .line 175
    if-ne v1, v5, :cond_19

    .line 176
    .line 177
    if-eqz v14, :cond_7

    .line 178
    .line 179
    if-eqz v6, :cond_7

    .line 180
    .line 181
    iput v9, v3, Landroidx/paging/g;->H:I

    .line 182
    .line 183
    goto :goto_5

    .line 184
    :cond_7
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 185
    .line 186
    .line 187
    move-result v5

    .line 188
    if-nez v5, :cond_8

    .line 189
    .line 190
    goto :goto_4

    .line 191
    :cond_8
    invoke-virtual {v7, v9, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    iget v2, v4, Landroidx/paging/V;->f:I

    .line 195
    .line 196
    add-int/2addr v2, v5

    .line 197
    iput v2, v4, Landroidx/paging/V;->f:I

    .line 198
    .line 199
    iget v2, v4, Landroidx/paging/V;->b:I

    .line 200
    .line 201
    invoke-static {v2, v5}, Ljava/lang/Math;->min(II)I

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    sub-int/2addr v5, v2

    .line 206
    if-eqz v2, :cond_9

    .line 207
    .line 208
    iget v8, v4, Landroidx/paging/V;->b:I

    .line 209
    .line 210
    sub-int/2addr v8, v2

    .line 211
    iput v8, v4, Landroidx/paging/V;->b:I

    .line 212
    .line 213
    :cond_9
    iget v8, v4, Landroidx/paging/V;->d:I

    .line 214
    .line 215
    sub-int/2addr v8, v5

    .line 216
    iput v8, v4, Landroidx/paging/V;->d:I

    .line 217
    .line 218
    iget v8, v4, Landroidx/paging/V;->b:I

    .line 219
    .line 220
    invoke-virtual {v3, v8, v2}, Landroidx/paging/T;->y(II)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v3, v9, v5}, Landroidx/paging/T;->A(II)V

    .line 224
    .line 225
    .line 226
    iget v2, v3, Landroidx/paging/g;->T:I

    .line 227
    .line 228
    add-int/2addr v2, v5

    .line 229
    iput v2, v3, Landroidx/paging/g;->T:I

    .line 230
    .line 231
    iget v2, v3, Landroidx/paging/g;->U:I

    .line 232
    .line 233
    add-int/2addr v2, v5

    .line 234
    iput v2, v3, Landroidx/paging/g;->U:I

    .line 235
    .line 236
    :goto_4
    iget v2, v3, Landroidx/paging/g;->H:I

    .line 237
    .line 238
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 239
    .line 240
    .line 241
    move-result v5

    .line 242
    sub-int/2addr v2, v5

    .line 243
    iput v2, v3, Landroidx/paging/g;->H:I

    .line 244
    .line 245
    if-lez v2, :cond_a

    .line 246
    .line 247
    move-object v2, v10

    .line 248
    check-cast v2, Ljava/util/Collection;

    .line 249
    .line 250
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 251
    .line 252
    .line 253
    move-result v2

    .line 254
    if-nez v2, :cond_a

    .line 255
    .line 256
    goto :goto_3

    .line 257
    :cond_a
    :goto_5
    move v2, v9

    .line 258
    :goto_6
    sget-object v5, Landroidx/paging/x$c;->c:Landroidx/paging/x$c;

    .line 259
    .line 260
    if-eqz v11, :cond_14

    .line 261
    .line 262
    iget-object v8, v3, Landroidx/paging/g;->X:Landroidx/paging/r;

    .line 263
    .line 264
    if-eqz v6, :cond_f

    .line 265
    .line 266
    iget-object v6, v8, Landroidx/paging/r;->i:Landroidx/paging/s;

    .line 267
    .line 268
    iget-object v6, v6, Landroidx/paging/T$e;->b:Landroidx/paging/x;

    .line 269
    .line 270
    instance-of v6, v6, Landroidx/paging/x$b;

    .line 271
    .line 272
    if-nez v6, :cond_14

    .line 273
    .line 274
    iget-boolean v6, v3, Landroidx/paging/g;->V:Z

    .line 275
    .line 276
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 277
    .line 278
    .line 279
    move v11, v9

    .line 280
    :goto_7
    invoke-virtual {v4, v12, v9}, Landroidx/paging/V;->r(II)Z

    .line 281
    .line 282
    .line 283
    move-result v13

    .line 284
    if-eqz v13, :cond_b

    .line 285
    .line 286
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v13

    .line 290
    check-cast v13, Landroidx/paging/b0$b$b;

    .line 291
    .line 292
    iget-object v13, v13, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 293
    .line 294
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 295
    .line 296
    .line 297
    move-result v13

    .line 298
    add-int/2addr v11, v13

    .line 299
    iget v14, v4, Landroidx/paging/V;->f:I

    .line 300
    .line 301
    sub-int/2addr v14, v13

    .line 302
    iput v14, v4, Landroidx/paging/V;->f:I

    .line 303
    .line 304
    goto :goto_7

    .line 305
    :cond_b
    iget v7, v4, Landroidx/paging/V;->g:I

    .line 306
    .line 307
    sub-int/2addr v7, v11

    .line 308
    if-gez v7, :cond_c

    .line 309
    .line 310
    goto :goto_8

    .line 311
    :cond_c
    move v9, v7

    .line 312
    :goto_8
    iput v9, v4, Landroidx/paging/V;->g:I

    .line 313
    .line 314
    if-lez v11, :cond_e

    .line 315
    .line 316
    if-eqz v6, :cond_d

    .line 317
    .line 318
    iget v6, v4, Landroidx/paging/V;->b:I

    .line 319
    .line 320
    add-int v7, v6, v11

    .line 321
    .line 322
    iput v7, v4, Landroidx/paging/V;->b:I

    .line 323
    .line 324
    invoke-virtual {v3, v6, v11}, Landroidx/paging/T;->y(II)V

    .line 325
    .line 326
    .line 327
    goto :goto_9

    .line 328
    :cond_d
    iget v6, v4, Landroidx/paging/V;->d:I

    .line 329
    .line 330
    add-int/2addr v6, v11

    .line 331
    iput v6, v4, Landroidx/paging/V;->d:I

    .line 332
    .line 333
    iget v4, v4, Landroidx/paging/V;->b:I

    .line 334
    .line 335
    invoke-virtual {v3, v4, v11}, Landroidx/paging/g;->F(II)V

    .line 336
    .line 337
    .line 338
    :cond_e
    :goto_9
    if-lez v11, :cond_14

    .line 339
    .line 340
    iget-object v4, v8, Landroidx/paging/r;->i:Landroidx/paging/s;

    .line 341
    .line 342
    sget-object v6, LT4/D;->PREPEND:LT4/D;

    .line 343
    .line 344
    invoke-virtual {v4, v6, v5}, Landroidx/paging/T$e;->b(LT4/D;Landroidx/paging/x;)V

    .line 345
    .line 346
    .line 347
    goto :goto_c

    .line 348
    :cond_f
    iget-object v6, v8, Landroidx/paging/r;->i:Landroidx/paging/s;

    .line 349
    .line 350
    iget-object v6, v6, Landroidx/paging/T$e;->c:Landroidx/paging/x;

    .line 351
    .line 352
    instance-of v6, v6, Landroidx/paging/x$b;

    .line 353
    .line 354
    if-nez v6, :cond_14

    .line 355
    .line 356
    iget-boolean v6, v3, Landroidx/paging/g;->V:Z

    .line 357
    .line 358
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 359
    .line 360
    .line 361
    :goto_a
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 362
    .line 363
    .line 364
    move-result v11

    .line 365
    add-int/lit8 v11, v11, -0x1

    .line 366
    .line 367
    invoke-virtual {v4, v12, v11}, Landroidx/paging/V;->r(II)Z

    .line 368
    .line 369
    .line 370
    move-result v11

    .line 371
    if-eqz v11, :cond_10

    .line 372
    .line 373
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 374
    .line 375
    .line 376
    move-result v11

    .line 377
    add-int/lit8 v11, v11, -0x1

    .line 378
    .line 379
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object v11

    .line 383
    check-cast v11, Landroidx/paging/b0$b$b;

    .line 384
    .line 385
    iget-object v11, v11, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 386
    .line 387
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 388
    .line 389
    .line 390
    move-result v11

    .line 391
    add-int/2addr v9, v11

    .line 392
    iget v13, v4, Landroidx/paging/V;->f:I

    .line 393
    .line 394
    sub-int/2addr v13, v11

    .line 395
    iput v13, v4, Landroidx/paging/V;->f:I

    .line 396
    .line 397
    goto :goto_a

    .line 398
    :cond_10
    iget v7, v4, Landroidx/paging/V;->g:I

    .line 399
    .line 400
    iget v11, v4, Landroidx/paging/V;->f:I

    .line 401
    .line 402
    add-int/lit8 v12, v11, -0x1

    .line 403
    .line 404
    if-le v7, v12, :cond_11

    .line 405
    .line 406
    move v7, v12

    .line 407
    :cond_11
    iput v7, v4, Landroidx/paging/V;->g:I

    .line 408
    .line 409
    if-lez v9, :cond_13

    .line 410
    .line 411
    iget v7, v4, Landroidx/paging/V;->b:I

    .line 412
    .line 413
    add-int/2addr v7, v11

    .line 414
    if-eqz v6, :cond_12

    .line 415
    .line 416
    iget v6, v4, Landroidx/paging/V;->c:I

    .line 417
    .line 418
    add-int/2addr v6, v9

    .line 419
    iput v6, v4, Landroidx/paging/V;->c:I

    .line 420
    .line 421
    invoke-virtual {v3, v7, v9}, Landroidx/paging/T;->y(II)V

    .line 422
    .line 423
    .line 424
    goto :goto_b

    .line 425
    :cond_12
    invoke-virtual {v3, v7, v9}, Landroidx/paging/g;->F(II)V

    .line 426
    .line 427
    .line 428
    :cond_13
    :goto_b
    if-lez v9, :cond_14

    .line 429
    .line 430
    iget-object v4, v8, Landroidx/paging/r;->i:Landroidx/paging/s;

    .line 431
    .line 432
    sget-object v6, LT4/D;->APPEND:LT4/D;

    .line 433
    .line 434
    invoke-virtual {v4, v6, v5}, Landroidx/paging/T$e;->b(LT4/D;Landroidx/paging/x;)V

    .line 435
    .line 436
    .line 437
    :cond_14
    :goto_c
    invoke-virtual {v3, v1, v10}, Landroidx/paging/g;->H(LT4/D;Ljava/util/List;)V

    .line 438
    .line 439
    .line 440
    if-eqz v2, :cond_17

    .line 441
    .line 442
    sget-object v2, Landroidx/paging/r$b;->a:[I

    .line 443
    .line 444
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 445
    .line 446
    .line 447
    move-result v1

    .line 448
    aget v1, v2, v1

    .line 449
    .line 450
    move/from16 v2, v16

    .line 451
    .line 452
    if-eq v1, v2, :cond_16

    .line 453
    .line 454
    const/4 v2, 0x2

    .line 455
    if-ne v1, v2, :cond_15

    .line 456
    .line 457
    invoke-virtual {v0}, Landroidx/paging/r;->b()V

    .line 458
    .line 459
    .line 460
    return-void

    .line 461
    :cond_15
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 462
    .line 463
    const-string v1, "Can only fetch more during append/prepend"

    .line 464
    .line 465
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    throw v0

    .line 469
    :cond_16
    invoke-virtual {v0}, Landroidx/paging/r;->c()V

    .line 470
    .line 471
    .line 472
    return-void

    .line 473
    :cond_17
    iget-object v0, v0, Landroidx/paging/r;->i:Landroidx/paging/s;

    .line 474
    .line 475
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    .line 476
    .line 477
    .line 478
    move-result v2

    .line 479
    if-eqz v2, :cond_18

    .line 480
    .line 481
    sget-object v5, Landroidx/paging/x$c;->b:Landroidx/paging/x$c;

    .line 482
    .line 483
    :cond_18
    invoke-virtual {v0, v1, v5}, Landroidx/paging/T$e;->b(LT4/D;Landroidx/paging/x;)V

    .line 484
    .line 485
    .line 486
    return-void

    .line 487
    :cond_19
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 488
    .line 489
    new-instance v2, Ljava/lang/StringBuilder;

    .line 490
    .line 491
    const-string v3, "unexpected result type "

    .line 492
    .line 493
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 497
    .line 498
    .line 499
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object v1

    .line 503
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 504
    .line 505
    .line 506
    throw v0
.end method

.method public final b()V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/paging/r;->g:Landroidx/paging/r$a;

    .line 2
    .line 3
    invoke-interface {v0}, Landroidx/paging/r$a;->e()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, LT4/D;->APPEND:LT4/D;

    .line 10
    .line 11
    sget-object v1, Landroidx/paging/b0$b$b;->f:Landroidx/paging/b0$b$b;

    .line 12
    .line 13
    const-string v2, "null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Page<Key of androidx.paging.PagingSource.LoadResult.Page.Companion.empty, Value of androidx.paging.PagingSource.LoadResult.Page.Companion.empty>"

    .line 14
    .line 15
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0, v1}, Landroidx/paging/r;->a(LT4/D;Landroidx/paging/b0$b$b;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v1, p0, Landroidx/paging/r;->i:Landroidx/paging/s;

    .line 23
    .line 24
    sget-object v2, LT4/D;->APPEND:LT4/D;

    .line 25
    .line 26
    sget-object v3, Landroidx/paging/x$b;->b:Landroidx/paging/x$b;

    .line 27
    .line 28
    invoke-virtual {v1, v2, v3}, Landroidx/paging/T$e;->b(LT4/D;Landroidx/paging/x;)V

    .line 29
    .line 30
    .line 31
    new-instance v1, Landroidx/paging/b0$a$a;

    .line 32
    .line 33
    iget-object v3, p0, Landroidx/paging/r;->b:Landroidx/paging/T$d;

    .line 34
    .line 35
    iget v4, v3, Landroidx/paging/T$d;->a:I

    .line 36
    .line 37
    iget-boolean v3, v3, Landroidx/paging/T$d;->c:Z

    .line 38
    .line 39
    invoke-direct {v1, v4, v0, v3}, Landroidx/paging/b0$a$a;-><init>(ILjava/lang/Object;Z)V

    .line 40
    .line 41
    .line 42
    new-instance v0, Landroidx/paging/t;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    invoke-direct {v0, p0, v1, v2, v3}, Landroidx/paging/t;-><init>(Landroidx/paging/r;Landroidx/paging/b0$a;LT4/D;Lkotlin/coroutines/Continuation;)V

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Landroidx/paging/r;->e:LNj/C;

    .line 49
    .line 50
    const/4 v2, 0x2

    .line 51
    iget-object p0, p0, Landroidx/paging/r;->a:LNj/G;

    .line 52
    .line 53
    invoke-static {p0, v1, v3, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final c()V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/paging/r;->g:Landroidx/paging/r$a;

    .line 2
    .line 3
    invoke-interface {v0}, Landroidx/paging/r$a;->g()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, LT4/D;->PREPEND:LT4/D;

    .line 10
    .line 11
    sget-object v1, Landroidx/paging/b0$b$b;->f:Landroidx/paging/b0$b$b;

    .line 12
    .line 13
    const-string v2, "null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Page<Key of androidx.paging.PagingSource.LoadResult.Page.Companion.empty, Value of androidx.paging.PagingSource.LoadResult.Page.Companion.empty>"

    .line 14
    .line 15
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0, v1}, Landroidx/paging/r;->a(LT4/D;Landroidx/paging/b0$b$b;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v1, p0, Landroidx/paging/r;->i:Landroidx/paging/s;

    .line 23
    .line 24
    sget-object v2, LT4/D;->PREPEND:LT4/D;

    .line 25
    .line 26
    sget-object v3, Landroidx/paging/x$b;->b:Landroidx/paging/x$b;

    .line 27
    .line 28
    invoke-virtual {v1, v2, v3}, Landroidx/paging/T$e;->b(LT4/D;Landroidx/paging/x;)V

    .line 29
    .line 30
    .line 31
    new-instance v1, Landroidx/paging/b0$a$b;

    .line 32
    .line 33
    iget-object v3, p0, Landroidx/paging/r;->b:Landroidx/paging/T$d;

    .line 34
    .line 35
    iget v4, v3, Landroidx/paging/T$d;->a:I

    .line 36
    .line 37
    iget-boolean v3, v3, Landroidx/paging/T$d;->c:Z

    .line 38
    .line 39
    invoke-direct {v1, v4, v0, v3}, Landroidx/paging/b0$a$b;-><init>(ILjava/lang/Object;Z)V

    .line 40
    .line 41
    .line 42
    new-instance v0, Landroidx/paging/t;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    invoke-direct {v0, p0, v1, v2, v3}, Landroidx/paging/t;-><init>(Landroidx/paging/r;Landroidx/paging/b0$a;LT4/D;Lkotlin/coroutines/Continuation;)V

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Landroidx/paging/r;->e:LNj/C;

    .line 49
    .line 50
    const/4 v2, 0x2

    .line 51
    iget-object p0, p0, Landroidx/paging/r;->a:LNj/G;

    .line 52
    .line 53
    invoke-static {p0, v1, v3, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 54
    .line 55
    .line 56
    return-void
.end method
