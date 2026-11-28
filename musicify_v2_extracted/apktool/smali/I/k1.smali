.class public final LI/k1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LI/t;
.implements LRf/q;
.implements Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>(FFLI/s;)V
    .locals 5

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    invoke-virtual {p3}, LI/s;->b()I

    move-result v0

    new-array v1, v0, [LI/I;

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_0

    .line 9
    new-instance v3, LI/I;

    invoke-virtual {p3, v2}, LI/s;->a(I)F

    move-result v4

    invoke-direct {v3, p1, p2, v4}, LI/I;-><init>(FFF)V

    aput-object v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 10
    :cond_0
    iput-object v1, p0, LI/k1;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(ILjava/util/concurrent/TimeUnit;)V
    .locals 2

    const-string v0, "timeUnit"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lnk/k;

    .line 3
    sget-object v1, Lmk/d;->h:Lmk/d;

    .line 4
    invoke-direct {v0, v1, p1, p2}, Lnk/k;-><init>(Lmk/d;ILjava/util/concurrent/TimeUnit;)V

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object v0, p0, LI/k1;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI/k1;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, Lk9/d;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lk9/d;

    .line 11
    .line 12
    iget v3, v2, Lk9/d;->f:I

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
    iput v3, v2, Lk9/d;->f:I

    .line 22
    .line 23
    :goto_0
    move-object v10, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v2, Lk9/d;

    .line 26
    .line 27
    invoke-direct {v2, v0, v1}, Lk9/d;-><init>(LI/k1;Lgi/c;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v1, v10, Lk9/d;->d:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v3, v10, Lk9/d;->f:I

    .line 36
    .line 37
    const-string v11, "POST"

    .line 38
    .line 39
    const/4 v12, 0x4

    .line 40
    const/4 v13, 0x3

    .line 41
    const/4 v14, 0x2

    .line 42
    const/4 v4, 0x1

    .line 43
    const/4 v15, 0x0

    .line 44
    if-eqz v3, :cond_5

    .line 45
    .line 46
    if-eq v3, v4, :cond_4

    .line 47
    .line 48
    if-eq v3, v14, :cond_3

    .line 49
    .line 50
    if-eq v3, v13, :cond_2

    .line 51
    .line 52
    if-eq v3, v12, :cond_1

    .line 53
    .line 54
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0

    .line 62
    :cond_1
    iget-object v0, v10, Lk9/d;->a:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v0, Ljava/lang/Throwable;

    .line 65
    .line 66
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_a

    .line 70
    .line 71
    :cond_2
    iget-object v0, v10, Lk9/d;->a:Ljava/lang/Object;

    .line 72
    .line 73
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    goto/16 :goto_6

    .line 77
    .line 78
    :cond_3
    iget-object v0, v10, Lk9/d;->c:Ljava/lang/Object;

    .line 79
    .line 80
    move-object v3, v0

    .line 81
    check-cast v3, Ljk/D;

    .line 82
    .line 83
    iget-object v4, v10, Lk9/d;->b:Ljava/lang/String;

    .line 84
    .line 85
    iget-object v0, v10, Lk9/d;->a:Ljava/lang/Object;

    .line 86
    .line 87
    move-object v5, v0

    .line 88
    check-cast v5, Lx9/d1;

    .line 89
    .line 90
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    .line 92
    .line 93
    goto/16 :goto_5

    .line 94
    .line 95
    :catchall_0
    move-exception v0

    .line 96
    goto/16 :goto_8

    .line 97
    .line 98
    :catch_0
    move-exception v0

    .line 99
    goto/16 :goto_7

    .line 100
    .line 101
    :cond_4
    iget-object v0, v10, Lk9/d;->c:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v0, Ljava/lang/String;

    .line 104
    .line 105
    iget-object v3, v10, Lk9/d;->b:Ljava/lang/String;

    .line 106
    .line 107
    iget-object v4, v10, Lk9/d;->a:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v4, Lx9/d1;

    .line 110
    .line 111
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    move-object v5, v4

    .line 115
    move-object v4, v3

    .line 116
    goto :goto_3

    .line 117
    :cond_5
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    sget-object v1, Lx9/d1;->a:Lx9/d1;

    .line 121
    .line 122
    const-string v3, "Bearer "

    .line 123
    .line 124
    move-object/from16 v5, p2

    .line 125
    .line 126
    invoke-static {v3, v5}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    new-instance v7, Ljava/util/LinkedHashMap;

    .line 131
    .line 132
    invoke-direct {v7}, Ljava/util/LinkedHashMap;-><init>()V

    .line 133
    .line 134
    .line 135
    if-eqz v3, :cond_7

    .line 136
    .line 137
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 138
    .line 139
    .line 140
    move-result v5

    .line 141
    if-eqz v5, :cond_6

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_6
    const-string v5, "Authorization"

    .line 145
    .line 146
    invoke-interface {v7, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    :cond_7
    :goto_2
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    .line 151
    .line 152
    iput-object v1, v10, Lk9/d;->a:Ljava/lang/Object;

    .line 153
    .line 154
    const-string v5, "GET"

    .line 155
    .line 156
    iput-object v5, v10, Lk9/d;->b:Ljava/lang/String;

    .line 157
    .line 158
    const-string v3, "GET /v1/token"

    .line 159
    .line 160
    iput-object v3, v10, Lk9/d;->c:Ljava/lang/Object;

    .line 161
    .line 162
    iput v4, v10, Lk9/d;->f:I

    .line 163
    .line 164
    iget-object v0, v0, LI/k1;->a:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v0, Ly9/k;

    .line 167
    .line 168
    const/4 v6, 0x0

    .line 169
    const/4 v9, 0x0

    .line 170
    const-string v4, "/v1/token"

    .line 171
    .line 172
    move-object v8, v3

    .line 173
    move-object v3, v0

    .line 174
    move-object v0, v8

    .line 175
    move-object/from16 v8, p3

    .line 176
    .line 177
    invoke-virtual/range {v3 .. v10}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    if-ne v3, v2, :cond_8

    .line 182
    .line 183
    goto/16 :goto_9

    .line 184
    .line 185
    :cond_8
    move-object v4, v5

    .line 186
    move-object v5, v1

    .line 187
    move-object v1, v3

    .line 188
    :goto_3
    move-object v3, v1

    .line 189
    check-cast v3, Ljk/D;

    .line 190
    .line 191
    if-eqz v3, :cond_9

    .line 192
    .line 193
    :try_start_1
    iget v1, v3, Ljk/D;->d:I

    .line 194
    .line 195
    new-instance v6, Ljava/lang/Integer;

    .line 196
    .line 197
    invoke-direct {v6, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 198
    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_9
    move-object v6, v15

    .line 202
    :goto_4
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 203
    .line 204
    sget-object v1, LXj/b;->b:LXj/b;

    .line 205
    .line 206
    new-instance v7, Lk9/c;

    .line 207
    .line 208
    invoke-direct {v7, v3, v0, v6, v15}, Lk9/c;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 209
    .line 210
    .line 211
    iput-object v5, v10, Lk9/d;->a:Ljava/lang/Object;

    .line 212
    .line 213
    iput-object v4, v10, Lk9/d;->b:Ljava/lang/String;

    .line 214
    .line 215
    iput-object v3, v10, Lk9/d;->c:Ljava/lang/Object;

    .line 216
    .line 217
    iput v14, v10, Lk9/d;->f:I

    .line 218
    .line 219
    invoke-static {v1, v7, v10}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 223
    if-ne v1, v2, :cond_a

    .line 224
    .line 225
    goto/16 :goto_9

    .line 226
    .line 227
    :cond_a
    :goto_5
    invoke-virtual {v11, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    if-eqz v0, :cond_c

    .line 232
    .line 233
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 238
    .line 239
    .line 240
    move-result-object v4

    .line 241
    if-ne v0, v4, :cond_c

    .line 242
    .line 243
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 244
    .line 245
    .line 246
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 247
    .line 248
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 249
    .line 250
    sget-object v0, LXj/b;->b:LXj/b;

    .line 251
    .line 252
    new-instance v4, Lx9/e1;

    .line 253
    .line 254
    invoke-direct {v4, v3, v15}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 255
    .line 256
    .line 257
    iput-object v1, v10, Lk9/d;->a:Ljava/lang/Object;

    .line 258
    .line 259
    iput-object v15, v10, Lk9/d;->b:Ljava/lang/String;

    .line 260
    .line 261
    iput-object v15, v10, Lk9/d;->c:Ljava/lang/Object;

    .line 262
    .line 263
    iput v13, v10, Lk9/d;->f:I

    .line 264
    .line 265
    invoke-static {v0, v4, v10}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    if-ne v0, v2, :cond_b

    .line 270
    .line 271
    goto :goto_9

    .line 272
    :cond_b
    move-object/from16 v16, v1

    .line 273
    .line 274
    move-object v1, v0

    .line 275
    move-object/from16 v0, v16

    .line 276
    .line 277
    :goto_6
    check-cast v1, Lkotlin/Unit;

    .line 278
    .line 279
    return-object v0

    .line 280
    :cond_c
    if-eqz v3, :cond_d

    .line 281
    .line 282
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 283
    .line 284
    .line 285
    :cond_d
    return-object v1

    .line 286
    :goto_7
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 287
    .line 288
    .line 289
    sget-object v1, Lx9/d1;->a:Lx9/d1;

    .line 290
    .line 291
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 295
    :goto_8
    invoke-virtual {v11, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    move-result v1

    .line 299
    if-eqz v1, :cond_f

    .line 300
    .line 301
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 306
    .line 307
    .line 308
    move-result-object v4

    .line 309
    if-ne v1, v4, :cond_f

    .line 310
    .line 311
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 312
    .line 313
    .line 314
    sget-object v1, Lx9/d1;->a:Lx9/d1;

    .line 315
    .line 316
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 317
    .line 318
    sget-object v1, LXj/b;->b:LXj/b;

    .line 319
    .line 320
    new-instance v4, Lx9/e1;

    .line 321
    .line 322
    invoke-direct {v4, v3, v15}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 323
    .line 324
    .line 325
    iput-object v0, v10, Lk9/d;->a:Ljava/lang/Object;

    .line 326
    .line 327
    iput-object v15, v10, Lk9/d;->b:Ljava/lang/String;

    .line 328
    .line 329
    iput-object v15, v10, Lk9/d;->c:Ljava/lang/Object;

    .line 330
    .line 331
    iput v12, v10, Lk9/d;->f:I

    .line 332
    .line 333
    invoke-static {v1, v4, v10}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v1

    .line 337
    if-ne v1, v2, :cond_e

    .line 338
    .line 339
    :goto_9
    return-object v2

    .line 340
    :cond_e
    :goto_a
    check-cast v1, Lkotlin/Unit;

    .line 341
    .line 342
    goto :goto_b

    .line 343
    :cond_f
    if-eqz v3, :cond_10

    .line 344
    .line 345
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 346
    .line 347
    .line 348
    :cond_10
    :goto_b
    throw v0
.end method

.method public b(Lgi/c;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, Lk9/f;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lk9/f;

    .line 11
    .line 12
    iget v3, v2, Lk9/f;->f:I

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
    iput v3, v2, Lk9/f;->f:I

    .line 22
    .line 23
    :goto_0
    move-object v10, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v2, Lk9/f;

    .line 26
    .line 27
    invoke-direct {v2, v0, v1}, Lk9/f;-><init>(LI/k1;Lgi/c;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v1, v10, Lk9/f;->d:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v3, v10, Lk9/f;->f:I

    .line 36
    .line 37
    const-string v11, "POST"

    .line 38
    .line 39
    const/4 v12, 0x4

    .line 40
    const/4 v13, 0x3

    .line 41
    const/4 v14, 0x2

    .line 42
    const/4 v4, 0x1

    .line 43
    const/4 v15, 0x0

    .line 44
    if-eqz v3, :cond_5

    .line 45
    .line 46
    if-eq v3, v4, :cond_4

    .line 47
    .line 48
    if-eq v3, v14, :cond_3

    .line 49
    .line 50
    if-eq v3, v13, :cond_2

    .line 51
    .line 52
    if-eq v3, v12, :cond_1

    .line 53
    .line 54
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0

    .line 62
    :cond_1
    iget-object v0, v10, Lk9/f;->a:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v0, Ljava/lang/Throwable;

    .line 65
    .line 66
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_a

    .line 70
    .line 71
    :cond_2
    iget-object v0, v10, Lk9/f;->a:Ljava/lang/Object;

    .line 72
    .line 73
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    goto/16 :goto_6

    .line 77
    .line 78
    :cond_3
    iget-object v0, v10, Lk9/f;->c:Ljava/lang/Object;

    .line 79
    .line 80
    move-object v3, v0

    .line 81
    check-cast v3, Ljk/D;

    .line 82
    .line 83
    iget-object v4, v10, Lk9/f;->b:Ljava/lang/String;

    .line 84
    .line 85
    iget-object v0, v10, Lk9/f;->a:Ljava/lang/Object;

    .line 86
    .line 87
    move-object v5, v0

    .line 88
    check-cast v5, Lx9/d1;

    .line 89
    .line 90
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    .line 92
    .line 93
    goto/16 :goto_5

    .line 94
    .line 95
    :catchall_0
    move-exception v0

    .line 96
    goto/16 :goto_8

    .line 97
    .line 98
    :catch_0
    move-exception v0

    .line 99
    goto/16 :goto_7

    .line 100
    .line 101
    :cond_4
    iget-object v0, v10, Lk9/f;->c:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v0, Ljava/lang/String;

    .line 104
    .line 105
    iget-object v3, v10, Lk9/f;->b:Ljava/lang/String;

    .line 106
    .line 107
    iget-object v4, v10, Lk9/f;->a:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v4, Lx9/d1;

    .line 110
    .line 111
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    move-object v5, v4

    .line 115
    move-object v4, v3

    .line 116
    goto :goto_3

    .line 117
    :cond_5
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    new-instance v1, Lkotlin/Pair;

    .line 121
    .line 122
    const-string v3, "locations"

    .line 123
    .line 124
    move-object/from16 v5, p3

    .line 125
    .line 126
    invoke-direct {v1, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    move-object/from16 v3, p4

    .line 130
    .line 131
    invoke-static {v3, v1}, Lbi/H;->w(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-virtual {v3}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    new-instance v5, Lkotlin/Pair;

    .line 144
    .line 145
    const-string v6, "lang"

    .line 146
    .line 147
    invoke-direct {v5, v6, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    invoke-static {v1, v5}, Lbi/H;->w(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;

    .line 151
    .line 152
    .line 153
    move-result-object v8

    .line 154
    sget-object v1, Lx9/d1;->a:Lx9/d1;

    .line 155
    .line 156
    const-string v3, "Bearer "

    .line 157
    .line 158
    move-object/from16 v5, p2

    .line 159
    .line 160
    invoke-static {v3, v5}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    new-instance v7, Ljava/util/LinkedHashMap;

    .line 165
    .line 166
    invoke-direct {v7}, Ljava/util/LinkedHashMap;-><init>()V

    .line 167
    .line 168
    .line 169
    if-eqz v3, :cond_7

    .line 170
    .line 171
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    if-eqz v5, :cond_6

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_6
    const-string v5, "Authorization"

    .line 179
    .line 180
    invoke-interface {v7, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    :cond_7
    :goto_2
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 184
    .line 185
    .line 186
    iput-object v1, v10, Lk9/f;->a:Ljava/lang/Object;

    .line 187
    .line 188
    const-string v5, "GET"

    .line 189
    .line 190
    iput-object v5, v10, Lk9/f;->b:Ljava/lang/String;

    .line 191
    .line 192
    const-string v3, "GET /v1/bulkReverseGeocode"

    .line 193
    .line 194
    iput-object v3, v10, Lk9/f;->c:Ljava/lang/Object;

    .line 195
    .line 196
    iput v4, v10, Lk9/f;->f:I

    .line 197
    .line 198
    iget-object v0, v0, LI/k1;->a:Ljava/lang/Object;

    .line 199
    .line 200
    check-cast v0, Ly9/k;

    .line 201
    .line 202
    const/4 v6, 0x0

    .line 203
    const/4 v9, 0x0

    .line 204
    const-string v4, "/v1/bulkReverseGeocode"

    .line 205
    .line 206
    move-object/from16 v16, v3

    .line 207
    .line 208
    move-object v3, v0

    .line 209
    move-object/from16 v0, v16

    .line 210
    .line 211
    invoke-virtual/range {v3 .. v10}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    if-ne v3, v2, :cond_8

    .line 216
    .line 217
    goto/16 :goto_9

    .line 218
    .line 219
    :cond_8
    move-object v4, v5

    .line 220
    move-object v5, v1

    .line 221
    move-object v1, v3

    .line 222
    :goto_3
    move-object v3, v1

    .line 223
    check-cast v3, Ljk/D;

    .line 224
    .line 225
    if-eqz v3, :cond_9

    .line 226
    .line 227
    :try_start_1
    iget v1, v3, Ljk/D;->d:I

    .line 228
    .line 229
    new-instance v6, Ljava/lang/Integer;

    .line 230
    .line 231
    invoke-direct {v6, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 232
    .line 233
    .line 234
    goto :goto_4

    .line 235
    :cond_9
    move-object v6, v15

    .line 236
    :goto_4
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 237
    .line 238
    sget-object v1, LXj/b;->b:LXj/b;

    .line 239
    .line 240
    new-instance v7, Lk9/e;

    .line 241
    .line 242
    invoke-direct {v7, v3, v0, v6, v15}, Lk9/e;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 243
    .line 244
    .line 245
    iput-object v5, v10, Lk9/f;->a:Ljava/lang/Object;

    .line 246
    .line 247
    iput-object v4, v10, Lk9/f;->b:Ljava/lang/String;

    .line 248
    .line 249
    iput-object v3, v10, Lk9/f;->c:Ljava/lang/Object;

    .line 250
    .line 251
    iput v14, v10, Lk9/f;->f:I

    .line 252
    .line 253
    invoke-static {v1, v7, v10}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 257
    if-ne v1, v2, :cond_a

    .line 258
    .line 259
    goto/16 :goto_9

    .line 260
    .line 261
    :cond_a
    :goto_5
    invoke-virtual {v11, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    if-eqz v0, :cond_c

    .line 266
    .line 267
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 272
    .line 273
    .line 274
    move-result-object v4

    .line 275
    if-ne v0, v4, :cond_c

    .line 276
    .line 277
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    .line 279
    .line 280
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 281
    .line 282
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 283
    .line 284
    sget-object v0, LXj/b;->b:LXj/b;

    .line 285
    .line 286
    new-instance v4, Lx9/e1;

    .line 287
    .line 288
    invoke-direct {v4, v3, v15}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 289
    .line 290
    .line 291
    iput-object v1, v10, Lk9/f;->a:Ljava/lang/Object;

    .line 292
    .line 293
    iput-object v15, v10, Lk9/f;->b:Ljava/lang/String;

    .line 294
    .line 295
    iput-object v15, v10, Lk9/f;->c:Ljava/lang/Object;

    .line 296
    .line 297
    iput v13, v10, Lk9/f;->f:I

    .line 298
    .line 299
    invoke-static {v0, v4, v10}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    if-ne v0, v2, :cond_b

    .line 304
    .line 305
    goto :goto_9

    .line 306
    :cond_b
    move-object/from16 v16, v1

    .line 307
    .line 308
    move-object v1, v0

    .line 309
    move-object/from16 v0, v16

    .line 310
    .line 311
    :goto_6
    check-cast v1, Lkotlin/Unit;

    .line 312
    .line 313
    return-object v0

    .line 314
    :cond_c
    if-eqz v3, :cond_d

    .line 315
    .line 316
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 317
    .line 318
    .line 319
    :cond_d
    return-object v1

    .line 320
    :goto_7
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 321
    .line 322
    .line 323
    sget-object v1, Lx9/d1;->a:Lx9/d1;

    .line 324
    .line 325
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 329
    :goto_8
    invoke-virtual {v11, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v1

    .line 333
    if-eqz v1, :cond_f

    .line 334
    .line 335
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 336
    .line 337
    .line 338
    move-result-object v1

    .line 339
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 340
    .line 341
    .line 342
    move-result-object v4

    .line 343
    if-ne v1, v4, :cond_f

    .line 344
    .line 345
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 346
    .line 347
    .line 348
    sget-object v1, Lx9/d1;->a:Lx9/d1;

    .line 349
    .line 350
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 351
    .line 352
    sget-object v1, LXj/b;->b:LXj/b;

    .line 353
    .line 354
    new-instance v4, Lx9/e1;

    .line 355
    .line 356
    invoke-direct {v4, v3, v15}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 357
    .line 358
    .line 359
    iput-object v0, v10, Lk9/f;->a:Ljava/lang/Object;

    .line 360
    .line 361
    iput-object v15, v10, Lk9/f;->b:Ljava/lang/String;

    .line 362
    .line 363
    iput-object v15, v10, Lk9/f;->c:Ljava/lang/Object;

    .line 364
    .line 365
    iput v12, v10, Lk9/f;->f:I

    .line 366
    .line 367
    invoke-static {v1, v4, v10}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v1

    .line 371
    if-ne v1, v2, :cond_e

    .line 372
    .line 373
    :goto_9
    return-object v2

    .line 374
    :cond_e
    :goto_a
    check-cast v1, Lkotlin/Unit;

    .line 375
    .line 376
    goto :goto_b

    .line 377
    :cond_f
    if-eqz v3, :cond_10

    .line 378
    .line 379
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 380
    .line 381
    .line 382
    :cond_10
    :goto_b
    throw v0
.end method

.method public c(Lgi/c;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, Lk9/h;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lk9/h;

    .line 11
    .line 12
    iget v3, v2, Lk9/h;->f:I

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
    iput v3, v2, Lk9/h;->f:I

    .line 22
    .line 23
    :goto_0
    move-object v10, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v2, Lk9/h;

    .line 26
    .line 27
    invoke-direct {v2, v0, v1}, Lk9/h;-><init>(LI/k1;Lgi/c;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v1, v10, Lk9/h;->d:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v3, v10, Lk9/h;->f:I

    .line 36
    .line 37
    const-string v11, "POST"

    .line 38
    .line 39
    const/4 v12, 0x4

    .line 40
    const/4 v13, 0x3

    .line 41
    const/4 v14, 0x2

    .line 42
    const/4 v4, 0x1

    .line 43
    const/4 v15, 0x0

    .line 44
    if-eqz v3, :cond_5

    .line 45
    .line 46
    if-eq v3, v4, :cond_4

    .line 47
    .line 48
    if-eq v3, v14, :cond_3

    .line 49
    .line 50
    if-eq v3, v13, :cond_2

    .line 51
    .line 52
    if-eq v3, v12, :cond_1

    .line 53
    .line 54
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0

    .line 62
    :cond_1
    iget-object v0, v10, Lk9/h;->a:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v0, Ljava/lang/Throwable;

    .line 65
    .line 66
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_a

    .line 70
    .line 71
    :cond_2
    iget-object v0, v10, Lk9/h;->a:Ljava/lang/Object;

    .line 72
    .line 73
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    goto/16 :goto_6

    .line 77
    .line 78
    :cond_3
    iget-object v0, v10, Lk9/h;->c:Ljava/lang/Object;

    .line 79
    .line 80
    move-object v3, v0

    .line 81
    check-cast v3, Ljk/D;

    .line 82
    .line 83
    iget-object v4, v10, Lk9/h;->b:Ljava/lang/String;

    .line 84
    .line 85
    iget-object v0, v10, Lk9/h;->a:Ljava/lang/Object;

    .line 86
    .line 87
    move-object v5, v0

    .line 88
    check-cast v5, Lx9/d1;

    .line 89
    .line 90
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    .line 92
    .line 93
    goto/16 :goto_5

    .line 94
    .line 95
    :catchall_0
    move-exception v0

    .line 96
    goto/16 :goto_8

    .line 97
    .line 98
    :catch_0
    move-exception v0

    .line 99
    goto/16 :goto_7

    .line 100
    .line 101
    :cond_4
    iget-object v0, v10, Lk9/h;->c:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v0, Ljava/lang/String;

    .line 104
    .line 105
    iget-object v3, v10, Lk9/h;->b:Ljava/lang/String;

    .line 106
    .line 107
    iget-object v4, v10, Lk9/h;->a:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v4, Lx9/d1;

    .line 110
    .line 111
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    move-object v5, v4

    .line 115
    move-object v4, v3

    .line 116
    goto :goto_3

    .line 117
    :cond_5
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    new-instance v1, Lkotlin/Pair;

    .line 121
    .line 122
    const-string v3, "loc"

    .line 123
    .line 124
    move-object/from16 v5, p3

    .line 125
    .line 126
    invoke-direct {v1, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    move-object/from16 v3, p4

    .line 130
    .line 131
    invoke-static {v3, v1}, Lbi/H;->w(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-virtual {v3}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    new-instance v5, Lkotlin/Pair;

    .line 144
    .line 145
    const-string v6, "lang"

    .line 146
    .line 147
    invoke-direct {v5, v6, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    invoke-static {v1, v5}, Lbi/H;->w(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;

    .line 151
    .line 152
    .line 153
    move-result-object v8

    .line 154
    sget-object v1, Lx9/d1;->a:Lx9/d1;

    .line 155
    .line 156
    const-string v3, "Bearer "

    .line 157
    .line 158
    move-object/from16 v5, p2

    .line 159
    .line 160
    invoke-static {v3, v5}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    new-instance v7, Ljava/util/LinkedHashMap;

    .line 165
    .line 166
    invoke-direct {v7}, Ljava/util/LinkedHashMap;-><init>()V

    .line 167
    .line 168
    .line 169
    if-eqz v3, :cond_7

    .line 170
    .line 171
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    if-eqz v5, :cond_6

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_6
    const-string v5, "Authorization"

    .line 179
    .line 180
    invoke-interface {v7, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    :cond_7
    :goto_2
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 184
    .line 185
    .line 186
    iput-object v1, v10, Lk9/h;->a:Ljava/lang/Object;

    .line 187
    .line 188
    const-string v5, "GET"

    .line 189
    .line 190
    iput-object v5, v10, Lk9/h;->b:Ljava/lang/String;

    .line 191
    .line 192
    const-string v3, "GET /v1/reverseGeocode"

    .line 193
    .line 194
    iput-object v3, v10, Lk9/h;->c:Ljava/lang/Object;

    .line 195
    .line 196
    iput v4, v10, Lk9/h;->f:I

    .line 197
    .line 198
    iget-object v0, v0, LI/k1;->a:Ljava/lang/Object;

    .line 199
    .line 200
    check-cast v0, Ly9/k;

    .line 201
    .line 202
    const/4 v6, 0x0

    .line 203
    const/4 v9, 0x0

    .line 204
    const-string v4, "/v1/reverseGeocode"

    .line 205
    .line 206
    move-object/from16 v16, v3

    .line 207
    .line 208
    move-object v3, v0

    .line 209
    move-object/from16 v0, v16

    .line 210
    .line 211
    invoke-virtual/range {v3 .. v10}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    if-ne v3, v2, :cond_8

    .line 216
    .line 217
    goto/16 :goto_9

    .line 218
    .line 219
    :cond_8
    move-object v4, v5

    .line 220
    move-object v5, v1

    .line 221
    move-object v1, v3

    .line 222
    :goto_3
    move-object v3, v1

    .line 223
    check-cast v3, Ljk/D;

    .line 224
    .line 225
    if-eqz v3, :cond_9

    .line 226
    .line 227
    :try_start_1
    iget v1, v3, Ljk/D;->d:I

    .line 228
    .line 229
    new-instance v6, Ljava/lang/Integer;

    .line 230
    .line 231
    invoke-direct {v6, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 232
    .line 233
    .line 234
    goto :goto_4

    .line 235
    :cond_9
    move-object v6, v15

    .line 236
    :goto_4
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 237
    .line 238
    sget-object v1, LXj/b;->b:LXj/b;

    .line 239
    .line 240
    new-instance v7, Lk9/g;

    .line 241
    .line 242
    invoke-direct {v7, v3, v0, v6, v15}, Lk9/g;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 243
    .line 244
    .line 245
    iput-object v5, v10, Lk9/h;->a:Ljava/lang/Object;

    .line 246
    .line 247
    iput-object v4, v10, Lk9/h;->b:Ljava/lang/String;

    .line 248
    .line 249
    iput-object v3, v10, Lk9/h;->c:Ljava/lang/Object;

    .line 250
    .line 251
    iput v14, v10, Lk9/h;->f:I

    .line 252
    .line 253
    invoke-static {v1, v7, v10}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 257
    if-ne v1, v2, :cond_a

    .line 258
    .line 259
    goto/16 :goto_9

    .line 260
    .line 261
    :cond_a
    :goto_5
    invoke-virtual {v11, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    if-eqz v0, :cond_c

    .line 266
    .line 267
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 272
    .line 273
    .line 274
    move-result-object v4

    .line 275
    if-ne v0, v4, :cond_c

    .line 276
    .line 277
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    .line 279
    .line 280
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 281
    .line 282
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 283
    .line 284
    sget-object v0, LXj/b;->b:LXj/b;

    .line 285
    .line 286
    new-instance v4, Lx9/e1;

    .line 287
    .line 288
    invoke-direct {v4, v3, v15}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 289
    .line 290
    .line 291
    iput-object v1, v10, Lk9/h;->a:Ljava/lang/Object;

    .line 292
    .line 293
    iput-object v15, v10, Lk9/h;->b:Ljava/lang/String;

    .line 294
    .line 295
    iput-object v15, v10, Lk9/h;->c:Ljava/lang/Object;

    .line 296
    .line 297
    iput v13, v10, Lk9/h;->f:I

    .line 298
    .line 299
    invoke-static {v0, v4, v10}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    if-ne v0, v2, :cond_b

    .line 304
    .line 305
    goto :goto_9

    .line 306
    :cond_b
    move-object/from16 v16, v1

    .line 307
    .line 308
    move-object v1, v0

    .line 309
    move-object/from16 v0, v16

    .line 310
    .line 311
    :goto_6
    check-cast v1, Lkotlin/Unit;

    .line 312
    .line 313
    return-object v0

    .line 314
    :cond_c
    if-eqz v3, :cond_d

    .line 315
    .line 316
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 317
    .line 318
    .line 319
    :cond_d
    return-object v1

    .line 320
    :goto_7
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 321
    .line 322
    .line 323
    sget-object v1, Lx9/d1;->a:Lx9/d1;

    .line 324
    .line 325
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 329
    :goto_8
    invoke-virtual {v11, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v1

    .line 333
    if-eqz v1, :cond_f

    .line 334
    .line 335
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 336
    .line 337
    .line 338
    move-result-object v1

    .line 339
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 340
    .line 341
    .line 342
    move-result-object v4

    .line 343
    if-ne v1, v4, :cond_f

    .line 344
    .line 345
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 346
    .line 347
    .line 348
    sget-object v1, Lx9/d1;->a:Lx9/d1;

    .line 349
    .line 350
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 351
    .line 352
    sget-object v1, LXj/b;->b:LXj/b;

    .line 353
    .line 354
    new-instance v4, Lx9/e1;

    .line 355
    .line 356
    invoke-direct {v4, v3, v15}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 357
    .line 358
    .line 359
    iput-object v0, v10, Lk9/h;->a:Ljava/lang/Object;

    .line 360
    .line 361
    iput-object v15, v10, Lk9/h;->b:Ljava/lang/String;

    .line 362
    .line 363
    iput-object v15, v10, Lk9/h;->c:Ljava/lang/Object;

    .line 364
    .line 365
    iput v12, v10, Lk9/h;->f:I

    .line 366
    .line 367
    invoke-static {v1, v4, v10}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v1

    .line 371
    if-ne v1, v2, :cond_e

    .line 372
    .line 373
    :goto_9
    return-object v2

    .line 374
    :cond_e
    :goto_a
    check-cast v1, Lkotlin/Unit;

    .line 375
    .line 376
    goto :goto_b

    .line 377
    :cond_f
    if-eqz v3, :cond_10

    .line 378
    .line 379
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 380
    .line 381
    .line 382
    :cond_10
    :goto_b
    throw v0
.end method

.method public d(Lgi/c;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, Lk9/j;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lk9/j;

    .line 11
    .line 12
    iget v3, v2, Lk9/j;->f:I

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
    iput v3, v2, Lk9/j;->f:I

    .line 22
    .line 23
    :goto_0
    move-object v10, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v2, Lk9/j;

    .line 26
    .line 27
    invoke-direct {v2, v0, v1}, Lk9/j;-><init>(LI/k1;Lgi/c;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v1, v10, Lk9/j;->d:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v3, v10, Lk9/j;->f:I

    .line 36
    .line 37
    const-string v11, "POST"

    .line 38
    .line 39
    const/4 v12, 0x4

    .line 40
    const/4 v13, 0x3

    .line 41
    const/4 v14, 0x2

    .line 42
    const/4 v4, 0x1

    .line 43
    const/4 v15, 0x0

    .line 44
    if-eqz v3, :cond_5

    .line 45
    .line 46
    if-eq v3, v4, :cond_4

    .line 47
    .line 48
    if-eq v3, v14, :cond_3

    .line 49
    .line 50
    if-eq v3, v13, :cond_2

    .line 51
    .line 52
    if-eq v3, v12, :cond_1

    .line 53
    .line 54
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0

    .line 62
    :cond_1
    iget-object v0, v10, Lk9/j;->a:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v0, Ljava/lang/Throwable;

    .line 65
    .line 66
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_a

    .line 70
    .line 71
    :cond_2
    iget-object v0, v10, Lk9/j;->a:Ljava/lang/Object;

    .line 72
    .line 73
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    goto/16 :goto_6

    .line 77
    .line 78
    :cond_3
    iget-object v0, v10, Lk9/j;->c:Ljava/lang/Object;

    .line 79
    .line 80
    move-object v3, v0

    .line 81
    check-cast v3, Ljk/D;

    .line 82
    .line 83
    iget-object v4, v10, Lk9/j;->b:Ljava/lang/String;

    .line 84
    .line 85
    iget-object v0, v10, Lk9/j;->a:Ljava/lang/Object;

    .line 86
    .line 87
    move-object v5, v0

    .line 88
    check-cast v5, Lx9/d1;

    .line 89
    .line 90
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    .line 92
    .line 93
    goto/16 :goto_5

    .line 94
    .line 95
    :catchall_0
    move-exception v0

    .line 96
    goto/16 :goto_8

    .line 97
    .line 98
    :catch_0
    move-exception v0

    .line 99
    goto/16 :goto_7

    .line 100
    .line 101
    :cond_4
    iget-object v0, v10, Lk9/j;->c:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v0, Ljava/lang/String;

    .line 104
    .line 105
    iget-object v3, v10, Lk9/j;->b:Ljava/lang/String;

    .line 106
    .line 107
    iget-object v4, v10, Lk9/j;->a:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v4, Lx9/d1;

    .line 110
    .line 111
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    move-object v5, v4

    .line 115
    move-object v4, v3

    .line 116
    goto :goto_3

    .line 117
    :cond_5
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    new-instance v1, Lkotlin/Pair;

    .line 121
    .line 122
    const-string v3, "q"

    .line 123
    .line 124
    move-object/from16 v5, p3

    .line 125
    .line 126
    invoke-direct {v1, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    move-object/from16 v3, p4

    .line 130
    .line 131
    invoke-static {v3, v1}, Lbi/H;->w(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-virtual {v3}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    new-instance v5, Lkotlin/Pair;

    .line 144
    .line 145
    const-string v6, "lang"

    .line 146
    .line 147
    invoke-direct {v5, v6, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    invoke-static {v1, v5}, Lbi/H;->w(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;

    .line 151
    .line 152
    .line 153
    move-result-object v8

    .line 154
    sget-object v1, Lx9/d1;->a:Lx9/d1;

    .line 155
    .line 156
    const-string v3, "Bearer "

    .line 157
    .line 158
    move-object/from16 v5, p2

    .line 159
    .line 160
    invoke-static {v3, v5}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    new-instance v7, Ljava/util/LinkedHashMap;

    .line 165
    .line 166
    invoke-direct {v7}, Ljava/util/LinkedHashMap;-><init>()V

    .line 167
    .line 168
    .line 169
    if-eqz v3, :cond_7

    .line 170
    .line 171
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    if-eqz v5, :cond_6

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_6
    const-string v5, "Authorization"

    .line 179
    .line 180
    invoke-interface {v7, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    :cond_7
    :goto_2
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 184
    .line 185
    .line 186
    iput-object v1, v10, Lk9/j;->a:Ljava/lang/Object;

    .line 187
    .line 188
    const-string v5, "GET"

    .line 189
    .line 190
    iput-object v5, v10, Lk9/j;->b:Ljava/lang/String;

    .line 191
    .line 192
    const-string v3, "GET /v1/searchAutocomplete"

    .line 193
    .line 194
    iput-object v3, v10, Lk9/j;->c:Ljava/lang/Object;

    .line 195
    .line 196
    iput v4, v10, Lk9/j;->f:I

    .line 197
    .line 198
    iget-object v0, v0, LI/k1;->a:Ljava/lang/Object;

    .line 199
    .line 200
    check-cast v0, Ly9/k;

    .line 201
    .line 202
    const/4 v6, 0x0

    .line 203
    const/4 v9, 0x0

    .line 204
    const-string v4, "/v1/searchAutocomplete"

    .line 205
    .line 206
    move-object/from16 v16, v3

    .line 207
    .line 208
    move-object v3, v0

    .line 209
    move-object/from16 v0, v16

    .line 210
    .line 211
    invoke-virtual/range {v3 .. v10}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    if-ne v3, v2, :cond_8

    .line 216
    .line 217
    goto/16 :goto_9

    .line 218
    .line 219
    :cond_8
    move-object v4, v5

    .line 220
    move-object v5, v1

    .line 221
    move-object v1, v3

    .line 222
    :goto_3
    move-object v3, v1

    .line 223
    check-cast v3, Ljk/D;

    .line 224
    .line 225
    if-eqz v3, :cond_9

    .line 226
    .line 227
    :try_start_1
    iget v1, v3, Ljk/D;->d:I

    .line 228
    .line 229
    new-instance v6, Ljava/lang/Integer;

    .line 230
    .line 231
    invoke-direct {v6, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 232
    .line 233
    .line 234
    goto :goto_4

    .line 235
    :cond_9
    move-object v6, v15

    .line 236
    :goto_4
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 237
    .line 238
    sget-object v1, LXj/b;->b:LXj/b;

    .line 239
    .line 240
    new-instance v7, Lk9/i;

    .line 241
    .line 242
    invoke-direct {v7, v3, v0, v6, v15}, Lk9/i;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 243
    .line 244
    .line 245
    iput-object v5, v10, Lk9/j;->a:Ljava/lang/Object;

    .line 246
    .line 247
    iput-object v4, v10, Lk9/j;->b:Ljava/lang/String;

    .line 248
    .line 249
    iput-object v3, v10, Lk9/j;->c:Ljava/lang/Object;

    .line 250
    .line 251
    iput v14, v10, Lk9/j;->f:I

    .line 252
    .line 253
    invoke-static {v1, v7, v10}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 257
    if-ne v1, v2, :cond_a

    .line 258
    .line 259
    goto/16 :goto_9

    .line 260
    .line 261
    :cond_a
    :goto_5
    invoke-virtual {v11, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    if-eqz v0, :cond_c

    .line 266
    .line 267
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 272
    .line 273
    .line 274
    move-result-object v4

    .line 275
    if-ne v0, v4, :cond_c

    .line 276
    .line 277
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    .line 279
    .line 280
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 281
    .line 282
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 283
    .line 284
    sget-object v0, LXj/b;->b:LXj/b;

    .line 285
    .line 286
    new-instance v4, Lx9/e1;

    .line 287
    .line 288
    invoke-direct {v4, v3, v15}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 289
    .line 290
    .line 291
    iput-object v1, v10, Lk9/j;->a:Ljava/lang/Object;

    .line 292
    .line 293
    iput-object v15, v10, Lk9/j;->b:Ljava/lang/String;

    .line 294
    .line 295
    iput-object v15, v10, Lk9/j;->c:Ljava/lang/Object;

    .line 296
    .line 297
    iput v13, v10, Lk9/j;->f:I

    .line 298
    .line 299
    invoke-static {v0, v4, v10}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    if-ne v0, v2, :cond_b

    .line 304
    .line 305
    goto :goto_9

    .line 306
    :cond_b
    move-object/from16 v16, v1

    .line 307
    .line 308
    move-object v1, v0

    .line 309
    move-object/from16 v0, v16

    .line 310
    .line 311
    :goto_6
    check-cast v1, Lkotlin/Unit;

    .line 312
    .line 313
    return-object v0

    .line 314
    :cond_c
    if-eqz v3, :cond_d

    .line 315
    .line 316
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 317
    .line 318
    .line 319
    :cond_d
    return-object v1

    .line 320
    :goto_7
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 321
    .line 322
    .line 323
    sget-object v1, Lx9/d1;->a:Lx9/d1;

    .line 324
    .line 325
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 329
    :goto_8
    invoke-virtual {v11, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v1

    .line 333
    if-eqz v1, :cond_f

    .line 334
    .line 335
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 336
    .line 337
    .line 338
    move-result-object v1

    .line 339
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 340
    .line 341
    .line 342
    move-result-object v4

    .line 343
    if-ne v1, v4, :cond_f

    .line 344
    .line 345
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 346
    .line 347
    .line 348
    sget-object v1, Lx9/d1;->a:Lx9/d1;

    .line 349
    .line 350
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 351
    .line 352
    sget-object v1, LXj/b;->b:LXj/b;

    .line 353
    .line 354
    new-instance v4, Lx9/e1;

    .line 355
    .line 356
    invoke-direct {v4, v3, v15}, Lx9/e1;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 357
    .line 358
    .line 359
    iput-object v0, v10, Lk9/j;->a:Ljava/lang/Object;

    .line 360
    .line 361
    iput-object v15, v10, Lk9/j;->b:Ljava/lang/String;

    .line 362
    .line 363
    iput-object v15, v10, Lk9/j;->c:Ljava/lang/Object;

    .line 364
    .line 365
    iput v12, v10, Lk9/j;->f:I

    .line 366
    .line 367
    invoke-static {v1, v4, v10}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v1

    .line 371
    if-ne v1, v2, :cond_e

    .line 372
    .line 373
    :goto_9
    return-object v2

    .line 374
    :cond_e
    :goto_a
    check-cast v1, Lkotlin/Unit;

    .line 375
    .line 376
    goto :goto_b

    .line 377
    :cond_f
    if-eqz v3, :cond_10

    .line 378
    .line 379
    invoke-virtual {v3}, Ljk/D;->close()V

    .line 380
    .line 381
    .line 382
    :cond_10
    :goto_b
    throw v0
.end method

.method public get(I)LI/F;
    .locals 0

    .line 1
    iget-object p0, p0, LI/k1;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, [LI/I;

    .line 4
    .line 5
    aget-object p0, p0, p1

    .line 6
    .line 7
    return-object p0
.end method

.method public getDeviceType()I
    .locals 0

    .line 1
    iget-object p0, p0, LI/k1;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/foothill/impl/c;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/c;->a()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public o()Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, LMf/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
