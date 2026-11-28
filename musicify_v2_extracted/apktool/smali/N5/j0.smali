.class public final LN5/j0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN5/j0$a;,
        LN5/j0$b;
    }
.end annotation


# instance fields
.field public final a:LU5/z;

.field public final b:Landroid/content/Context;

.field public final c:Ljava/lang/String;

.field public final d:Landroidx/work/WorkerParameters$a;

.field public final e:LV5/c;

.field public final f:Landroidx/work/a;

.field public final g:LC4/f;

.field public final h:LT5/a;

.field public final i:Landroidx/work/impl/WorkDatabase;

.field public final j:LU5/A;

.field public final k:LU5/b;

.field public final l:Ljava/util/ArrayList;

.field public final m:LNj/t0;


# direct methods
.method public constructor <init>(LN5/j0$a;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LN5/j0$a;->e:LU5/z;

    .line 5
    .line 6
    iput-object v0, p0, LN5/j0;->a:LU5/z;

    .line 7
    .line 8
    iget-object v1, p1, LN5/j0$a;->g:Landroid/content/Context;

    .line 9
    .line 10
    iput-object v1, p0, LN5/j0;->b:Landroid/content/Context;

    .line 11
    .line 12
    iget-object v0, v0, LU5/z;->a:Ljava/lang/String;

    .line 13
    .line 14
    iput-object v0, p0, LN5/j0;->c:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v0, p1, LN5/j0$a;->h:Landroidx/work/WorkerParameters$a;

    .line 17
    .line 18
    iput-object v0, p0, LN5/j0;->d:Landroidx/work/WorkerParameters$a;

    .line 19
    .line 20
    iget-object v0, p1, LN5/j0$a;->b:LV5/c;

    .line 21
    .line 22
    iput-object v0, p0, LN5/j0;->e:LV5/c;

    .line 23
    .line 24
    iget-object v0, p1, LN5/j0$a;->a:Landroidx/work/a;

    .line 25
    .line 26
    iput-object v0, p0, LN5/j0;->f:Landroidx/work/a;

    .line 27
    .line 28
    iget-object v0, v0, Landroidx/work/a;->d:LC4/f;

    .line 29
    .line 30
    iput-object v0, p0, LN5/j0;->g:LC4/f;

    .line 31
    .line 32
    iget-object v0, p1, LN5/j0$a;->c:LT5/a;

    .line 33
    .line 34
    iput-object v0, p0, LN5/j0;->h:LT5/a;

    .line 35
    .line 36
    iget-object v0, p1, LN5/j0$a;->d:Landroidx/work/impl/WorkDatabase;

    .line 37
    .line 38
    iput-object v0, p0, LN5/j0;->i:Landroidx/work/impl/WorkDatabase;

    .line 39
    .line 40
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iput-object v1, p0, LN5/j0;->j:LU5/A;

    .line 45
    .line 46
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->b()LU5/b;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, LN5/j0;->k:LU5/b;

    .line 51
    .line 52
    iget-object v1, p1, LN5/j0$a;->f:Ljava/util/ArrayList;

    .line 53
    .line 54
    iput-object v1, p0, LN5/j0;->l:Ljava/util/ArrayList;

    .line 55
    .line 56
    const/4 v4, 0x0

    .line 57
    const/16 v6, 0x3e

    .line 58
    .line 59
    const-string v2, ","

    .line 60
    .line 61
    const/4 v3, 0x0

    .line 62
    const/4 v5, 0x0

    .line 63
    invoke-static/range {v1 .. v6}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    invoke-static {}, LNj/u0;->c()LNj/t0;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p1, p0, LN5/j0;->m:LNj/t0;

    .line 71
    .line 72
    return-void
.end method

.method public static final a(LN5/j0;Lgi/c;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, LN5/m0;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, LN5/m0;

    .line 11
    .line 12
    iget v3, v2, LN5/m0;->c:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, LN5/m0;->c:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, LN5/m0;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, LN5/m0;-><init>(LN5/j0;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, LN5/m0;->a:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, LN5/m0;->c:I

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    iget-object v6, v0, LN5/j0;->f:Landroidx/work/a;

    .line 37
    .line 38
    const/4 v7, 0x1

    .line 39
    if-eqz v4, :cond_2

    .line 40
    .line 41
    if-ne v4, v7, :cond_1

    .line 42
    .line 43
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v0

    .line 56
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object v1, v6, Landroidx/work/a;->m:LM5/c;

    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-static {}, Landroid/os/Trace;->isEnabled()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    iget-object v4, v0, LN5/j0;->a:LU5/z;

    .line 69
    .line 70
    iget-object v8, v4, LU5/z;->x:Ljava/lang/String;

    .line 71
    .line 72
    if-eqz v1, :cond_3

    .line 73
    .line 74
    if-eqz v8, :cond_3

    .line 75
    .line 76
    invoke-virtual {v4}, LU5/z;->hashCode()I

    .line 77
    .line 78
    .line 79
    move-result v9

    .line 80
    iget-object v10, v6, Landroidx/work/a;->m:LM5/c;

    .line 81
    .line 82
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    invoke-static {v9, v8}, Lu5/a;->a(ILjava/lang/String;)V

    .line 86
    .line 87
    .line 88
    :cond_3
    new-instance v9, LN5/g0;

    .line 89
    .line 90
    invoke-direct {v9, v0}, LN5/g0;-><init>(LN5/j0;)V

    .line 91
    .line 92
    .line 93
    iget-object v10, v0, LN5/j0;->i:Landroidx/work/impl/WorkDatabase;

    .line 94
    .line 95
    invoke-virtual {v10, v9}, Landroidx/room/w;->runInTransaction(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v9

    .line 99
    check-cast v9, Ljava/lang/Boolean;

    .line 100
    .line 101
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 102
    .line 103
    .line 104
    move-result v9

    .line 105
    const/4 v11, 0x0

    .line 106
    if-eqz v9, :cond_4

    .line 107
    .line 108
    new-instance v0, LN5/j0$b$c;

    .line 109
    .line 110
    invoke-direct {v0, v11}, LN5/j0$b$c;-><init>(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    return-object v0

    .line 114
    :cond_4
    invoke-virtual {v4}, LU5/z;->c()Z

    .line 115
    .line 116
    .line 117
    move-result v9

    .line 118
    iget-object v12, v0, LN5/j0;->c:Ljava/lang/String;

    .line 119
    .line 120
    if-eqz v9, :cond_5

    .line 121
    .line 122
    iget-object v9, v4, LU5/z;->e:Landroidx/work/b;

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_5
    iget-object v9, v6, Landroidx/work/a;->f:LM5/t;

    .line 126
    .line 127
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    iget-object v9, v4, LU5/z;->d:Ljava/lang/String;

    .line 131
    .line 132
    const-string v13, "className"

    .line 133
    .line 134
    invoke-static {v9, v13}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    sget v13, LM5/m;->a:I

    .line 138
    .line 139
    :try_start_1
    invoke-static {v9}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    move-result-object v9

    .line 143
    new-array v13, v5, [Ljava/lang/Class;

    .line 144
    .line 145
    invoke-virtual {v9, v13}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 146
    .line 147
    .line 148
    move-result-object v9

    .line 149
    new-array v13, v5, [Ljava/lang/Object;

    .line 150
    .line 151
    invoke-virtual {v9, v13}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v9

    .line 155
    const-string v13, "null cannot be cast to non-null type androidx.work.InputMerger"

    .line 156
    .line 157
    invoke-static {v9, v13}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    check-cast v9, LM5/l;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 161
    .line 162
    goto :goto_1

    .line 163
    :catch_0
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 164
    .line 165
    .line 166
    move-result-object v9

    .line 167
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 168
    .line 169
    .line 170
    move-object v9, v11

    .line 171
    :goto_1
    if-nez v9, :cond_6

    .line 172
    .line 173
    sget v0, LN5/p0;->a:I

    .line 174
    .line 175
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 180
    .line 181
    .line 182
    new-instance v3, LN5/j0$b$a;

    .line 183
    .line 184
    invoke-direct {v3, v5}, LN5/j0$b$a;-><init>(I)V

    .line 185
    .line 186
    .line 187
    goto/16 :goto_4

    .line 188
    .line 189
    :cond_6
    iget-object v13, v4, LU5/z;->e:Landroidx/work/b;

    .line 190
    .line 191
    invoke-static {v13}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 192
    .line 193
    .line 194
    move-result-object v13

    .line 195
    check-cast v13, Ljava/util/Collection;

    .line 196
    .line 197
    iget-object v14, v0, LN5/j0;->j:LU5/A;

    .line 198
    .line 199
    invoke-interface {v14, v12}, LU5/A;->l(Ljava/lang/String;)Ljava/util/List;

    .line 200
    .line 201
    .line 202
    move-result-object v14

    .line 203
    check-cast v14, Ljava/lang/Iterable;

    .line 204
    .line 205
    invoke-static {v14, v13}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 206
    .line 207
    .line 208
    move-result-object v13

    .line 209
    invoke-virtual {v9, v13}, LM5/l;->a(Ljava/util/ArrayList;)Landroidx/work/b;

    .line 210
    .line 211
    .line 212
    move-result-object v9

    .line 213
    :goto_2
    new-instance v13, Landroidx/work/WorkerParameters;

    .line 214
    .line 215
    invoke-static {v12}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 216
    .line 217
    .line 218
    move-result-object v12

    .line 219
    iget-object v14, v0, LN5/j0;->l:Ljava/util/ArrayList;

    .line 220
    .line 221
    new-instance v15, Landroidx/work/impl/utils/w;

    .line 222
    .line 223
    iget-object v5, v0, LN5/j0;->e:LV5/c;

    .line 224
    .line 225
    invoke-direct {v15, v10, v5}, Landroidx/work/impl/utils/w;-><init>(Landroidx/work/impl/WorkDatabase;LV5/c;)V

    .line 226
    .line 227
    .line 228
    new-instance v7, Landroidx/work/impl/utils/u;

    .line 229
    .line 230
    iget-object v11, v0, LN5/j0;->h:LT5/a;

    .line 231
    .line 232
    invoke-direct {v7, v10, v11, v5}, Landroidx/work/impl/utils/u;-><init>(Landroidx/work/impl/WorkDatabase;LT5/a;LV5/c;)V

    .line 233
    .line 234
    .line 235
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    .line 236
    .line 237
    .line 238
    iput-object v12, v13, Landroidx/work/WorkerParameters;->a:Ljava/util/UUID;

    .line 239
    .line 240
    iput-object v9, v13, Landroidx/work/WorkerParameters;->b:Landroidx/work/b;

    .line 241
    .line 242
    new-instance v9, Ljava/util/HashSet;

    .line 243
    .line 244
    invoke-direct {v9, v14}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 245
    .line 246
    .line 247
    iput-object v9, v13, Landroidx/work/WorkerParameters;->c:Ljava/util/HashSet;

    .line 248
    .line 249
    iget-object v9, v0, LN5/j0;->d:Landroidx/work/WorkerParameters$a;

    .line 250
    .line 251
    iput-object v9, v13, Landroidx/work/WorkerParameters;->d:Landroidx/work/WorkerParameters$a;

    .line 252
    .line 253
    iget v9, v4, LU5/z;->k:I

    .line 254
    .line 255
    iput v9, v13, Landroidx/work/WorkerParameters;->e:I

    .line 256
    .line 257
    iget-object v9, v6, Landroidx/work/a;->a:Ljava/util/concurrent/ExecutorService;

    .line 258
    .line 259
    iput-object v9, v13, Landroidx/work/WorkerParameters;->f:Ljava/util/concurrent/ExecutorService;

    .line 260
    .line 261
    iget-object v9, v6, Landroidx/work/a;->b:LXj/c;

    .line 262
    .line 263
    iput-object v9, v13, Landroidx/work/WorkerParameters;->g:LNj/C;

    .line 264
    .line 265
    iput-object v5, v13, Landroidx/work/WorkerParameters;->h:LV5/c;

    .line 266
    .line 267
    iget-object v9, v6, Landroidx/work/a;->e:LM5/g;

    .line 268
    .line 269
    iput-object v9, v13, Landroidx/work/WorkerParameters;->i:LM5/g;

    .line 270
    .line 271
    iput-object v15, v13, Landroidx/work/WorkerParameters;->j:Landroidx/work/impl/utils/w;

    .line 272
    .line 273
    iput-object v7, v13, Landroidx/work/WorkerParameters;->k:Landroidx/work/impl/utils/u;

    .line 274
    .line 275
    :try_start_2
    iget-object v11, v0, LN5/j0;->b:Landroid/content/Context;

    .line 276
    .line 277
    iget-object v4, v4, LU5/z;->c:Ljava/lang/String;

    .line 278
    .line 279
    invoke-virtual {v9, v11, v4, v13}, LM5/F;->b(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Landroidx/work/c;

    .line 280
    .line 281
    .line 282
    move-result-object v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 283
    invoke-virtual {v4}, Landroidx/work/c;->setUsed()V

    .line 284
    .line 285
    .line 286
    invoke-interface {v2}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 287
    .line 288
    .line 289
    move-result-object v9

    .line 290
    sget-object v11, LNj/r0$a;->a:LNj/r0$a;

    .line 291
    .line 292
    invoke-interface {v9, v11}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 293
    .line 294
    .line 295
    move-result-object v9

    .line 296
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    check-cast v9, LNj/r0;

    .line 300
    .line 301
    new-instance v11, LN5/h0;

    .line 302
    .line 303
    invoke-direct {v11, v4, v1, v8, v0}, LN5/h0;-><init>(Landroidx/work/c;ZLjava/lang/String;LN5/j0;)V

    .line 304
    .line 305
    .line 306
    invoke-interface {v9, v11}, LNj/r0;->G(Loi/l;)LNj/a0;

    .line 307
    .line 308
    .line 309
    new-instance v1, LN5/i0;

    .line 310
    .line 311
    invoke-direct {v1, v0}, LN5/i0;-><init>(LN5/j0;)V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v10, v1}, Landroidx/room/w;->runInTransaction(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    const-string v8, "runInTransaction(...)"

    .line 319
    .line 320
    invoke-static {v1, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    check-cast v1, Ljava/lang/Boolean;

    .line 324
    .line 325
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 326
    .line 327
    .line 328
    move-result v1

    .line 329
    if-nez v1, :cond_7

    .line 330
    .line 331
    new-instance v3, LN5/j0$b$c;

    .line 332
    .line 333
    const/4 v1, 0x0

    .line 334
    invoke-direct {v3, v1}, LN5/j0$b$c;-><init>(Ljava/lang/Object;)V

    .line 335
    .line 336
    .line 337
    goto :goto_4

    .line 338
    :cond_7
    const/4 v1, 0x0

    .line 339
    invoke-interface {v9}, LNj/r0;->e0()Z

    .line 340
    .line 341
    .line 342
    move-result v8

    .line 343
    if-eqz v8, :cond_8

    .line 344
    .line 345
    new-instance v3, LN5/j0$b$c;

    .line 346
    .line 347
    invoke-direct {v3, v1}, LN5/j0$b$c;-><init>(Ljava/lang/Object;)V

    .line 348
    .line 349
    .line 350
    goto :goto_4

    .line 351
    :cond_8
    const-string v8, "getMainThreadExecutor(...)"

    .line 352
    .line 353
    iget-object v5, v5, LV5/c;->d:LV5/c$a;

    .line 354
    .line 355
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    invoke-static {v5}, LEi/N;->d(Ljava/util/concurrent/Executor;)LNj/C;

    .line 359
    .line 360
    .line 361
    move-result-object v5

    .line 362
    :try_start_3
    new-instance v8, LN5/n0;

    .line 363
    .line 364
    invoke-direct {v8, v0, v4, v7, v1}, LN5/n0;-><init>(LN5/j0;Landroidx/work/c;Landroidx/work/impl/utils/u;Lkotlin/coroutines/Continuation;)V

    .line 365
    .line 366
    .line 367
    const/4 v0, 0x1

    .line 368
    iput v0, v2, LN5/m0;->c:I

    .line 369
    .line 370
    invoke-static {v5, v8, v2}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    if-ne v1, v3, :cond_9

    .line 375
    .line 376
    goto :goto_4

    .line 377
    :cond_9
    :goto_3
    check-cast v1, Landroidx/work/c$a;

    .line 378
    .line 379
    new-instance v3, LN5/j0$b$b;

    .line 380
    .line 381
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 382
    .line 383
    .line 384
    invoke-direct {v3, v1}, LN5/j0$b$b;-><init>(Landroidx/work/c$a;)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 385
    .line 386
    .line 387
    goto :goto_4

    .line 388
    :catchall_0
    sget v0, LN5/p0;->a:I

    .line 389
    .line 390
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 391
    .line 392
    .line 393
    move-result-object v0

    .line 394
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 398
    .line 399
    .line 400
    new-instance v3, LN5/j0$b$a;

    .line 401
    .line 402
    const/4 v0, 0x0

    .line 403
    invoke-direct {v3, v0}, LN5/j0$b$a;-><init>(I)V

    .line 404
    .line 405
    .line 406
    goto :goto_4

    .line 407
    :catch_1
    move-exception v0

    .line 408
    sget v1, LN5/p0;->a:I

    .line 409
    .line 410
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 415
    .line 416
    .line 417
    throw v0

    .line 418
    :catchall_1
    sget v0, LN5/p0;->a:I

    .line 419
    .line 420
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 425
    .line 426
    .line 427
    new-instance v3, LN5/j0$b$a;

    .line 428
    .line 429
    const/4 v0, 0x0

    .line 430
    invoke-direct {v3, v0}, LN5/j0$b$a;-><init>(I)V

    .line 431
    .line 432
    .line 433
    :goto_4
    return-object v3
.end method


# virtual methods
.method public final b(I)V
    .locals 5

    .line 1
    sget-object v0, LM5/C$b;->ENQUEUED:LM5/C$b;

    .line 2
    .line 3
    iget-object v1, p0, LN5/j0;->j:LU5/A;

    .line 4
    .line 5
    iget-object v2, p0, LN5/j0;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v1, v0, v2}, LU5/A;->o(LM5/C$b;Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LN5/j0;->g:LC4/f;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 16
    .line 17
    .line 18
    move-result-wide v3

    .line 19
    invoke-interface {v1, v3, v4, v2}, LU5/A;->t(JLjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, LN5/j0;->a:LU5/z;

    .line 23
    .line 24
    iget p0, p0, LU5/z;->v:I

    .line 25
    .line 26
    invoke-interface {v1, p0, v2}, LU5/A;->e(ILjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-wide/16 v3, -0x1

    .line 30
    .line 31
    invoke-interface {v1, v3, v4, v2}, LU5/A;->c(JLjava/lang/String;)I

    .line 32
    .line 33
    .line 34
    invoke-interface {v1, v2, p1}, LU5/A;->setStopReason(Ljava/lang/String;I)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final c()V
    .locals 4

    .line 1
    iget-object v0, p0, LN5/j0;->g:LC4/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iget-object v2, p0, LN5/j0;->j:LU5/A;

    .line 11
    .line 12
    iget-object v3, p0, LN5/j0;->c:Ljava/lang/String;

    .line 13
    .line 14
    invoke-interface {v2, v0, v1, v3}, LU5/A;->t(JLjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget-object v0, LM5/C$b;->ENQUEUED:LM5/C$b;

    .line 18
    .line 19
    invoke-interface {v2, v0, v3}, LU5/A;->o(LM5/C$b;Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    invoke-interface {v2, v3}, LU5/A;->z(Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, LN5/j0;->a:LU5/z;

    .line 26
    .line 27
    iget p0, p0, LU5/z;->v:I

    .line 28
    .line 29
    invoke-interface {v2, p0, v3}, LU5/A;->e(ILjava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {v2, v3}, LU5/A;->b(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-wide/16 v0, -0x1

    .line 36
    .line 37
    invoke-interface {v2, v0, v1, v3}, LU5/A;->c(JLjava/lang/String;)I

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final d(Landroidx/work/c$a;)V
    .locals 6

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN5/j0;->c:Ljava/lang/String;

    .line 7
    .line 8
    filled-new-array {v0}, [Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v1}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    iget-object v3, p0, LN5/j0;->j:LU5/A;

    .line 21
    .line 22
    if-nez v2, :cond_1

    .line 23
    .line 24
    invoke-static {v1}, Lbi/s;->M(Ljava/util/List;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Ljava/lang/String;

    .line 29
    .line 30
    invoke-interface {v3, v2}, LU5/A;->h(Ljava/lang/String;)LM5/C$b;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    sget-object v5, LM5/C$b;->CANCELLED:LM5/C$b;

    .line 35
    .line 36
    if-eq v4, v5, :cond_0

    .line 37
    .line 38
    sget-object v4, LM5/C$b;->FAILED:LM5/C$b;

    .line 39
    .line 40
    invoke-interface {v3, v4, v2}, LU5/A;->o(LM5/C$b;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object v3, p0, LN5/j0;->k:LU5/b;

    .line 44
    .line 45
    invoke-interface {v3, v2}, LU5/b;->a(Ljava/lang/String;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Ljava/util/Collection;

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    check-cast p1, Landroidx/work/c$a$a;

    .line 56
    .line 57
    iget-object p1, p1, Landroidx/work/c$a$a;->a:Landroidx/work/b;

    .line 58
    .line 59
    const-string v1, "getOutputData(...)"

    .line 60
    .line 61
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object p0, p0, LN5/j0;->a:LU5/z;

    .line 65
    .line 66
    iget p0, p0, LU5/z;->v:I

    .line 67
    .line 68
    invoke-interface {v3, p0, v0}, LU5/A;->e(ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v3, v0, p1}, LU5/A;->u(Ljava/lang/String;Landroidx/work/b;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method
