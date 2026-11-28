.class public final Lf5/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lf5/b;


# instance fields
.field public final a:Lf5/h;

.field public final b:Lf5/h;

.field public final c:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Lf5/i;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final e:J


# direct methods
.method public constructor <init>(Landroidx/room/a$a;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Lf5/d;->c:Ljava/lang/ThreadLocal;

    .line 3
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lf5/d;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    sget v0, LHj/a;->d:I

    const/16 v0, 0x1e

    sget-object v1, LHj/c;->SECONDS:LHj/c;

    invoke-static {v0, v1}, LGj/a;->u(ILHj/c;)J

    move-result-wide v0

    iput-wide v0, p0, Lf5/d;->e:J

    .line 5
    new-instance v0, Lf5/h;

    new-instance v1, LF7/o;

    const/4 v2, 0x4

    invoke-direct {v1, p1, v2}, LF7/o;-><init>(Ljava/lang/Object;I)V

    const/4 p1, 0x1

    invoke-direct {v0, p1, v1}, Lf5/h;-><init>(ILoi/a;)V

    iput-object v0, p0, Lf5/d;->a:Lf5/h;

    .line 6
    iput-object v0, p0, Lf5/d;->b:Lf5/h;

    return-void
.end method

.method public constructor <init>(Landroidx/room/a$a;Ljava/lang/String;I)V
    .locals 3

    const/4 v0, 0x1

    const-string v1, "fileName"

    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance v1, Ljava/lang/ThreadLocal;

    invoke-direct {v1}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v1, p0, Lf5/d;->c:Ljava/lang/ThreadLocal;

    .line 9
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v1, p0, Lf5/d;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 10
    sget v1, LHj/a;->d:I

    const/16 v1, 0x1e

    sget-object v2, LHj/c;->SECONDS:LHj/c;

    invoke-static {v1, v2}, LGj/a;->u(ILHj/c;)J

    move-result-wide v1

    iput-wide v1, p0, Lf5/d;->e:J

    if-lez p3, :cond_0

    .line 11
    new-instance v1, Lf5/h;

    .line 12
    new-instance v2, LX/v;

    invoke-direct {v2, p1, v0, p2}, LX/v;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 13
    invoke-direct {v1, p3, v2}, Lf5/h;-><init>(ILoi/a;)V

    .line 14
    iput-object v1, p0, Lf5/d;->a:Lf5/h;

    .line 15
    new-instance p3, Lf5/h;

    new-instance v1, LX/w;

    invoke-direct {v1, p1, v0, p2}, LX/w;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-direct {p3, v0, v1}, Lf5/h;-><init>(ILoi/a;)V

    .line 16
    iput-object p3, p0, Lf5/d;->b:Lf5/h;

    return-void

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Maximum number of readers must be greater than 0"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final F0(ZLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(Z",
            "Loi/p<",
            "-",
            "Landroidx/room/G;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v0, p3

    .line 8
    .line 9
    instance-of v4, v0, Lf5/d$a;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v0

    .line 14
    check-cast v4, Lf5/d$a;

    .line 15
    .line 16
    iget v5, v4, Lf5/d$a;->k:I

    .line 17
    .line 18
    const/high16 v6, -0x80000000

    .line 19
    .line 20
    and-int v7, v5, v6

    .line 21
    .line 22
    if-eqz v7, :cond_0

    .line 23
    .line 24
    sub-int/2addr v5, v6

    .line 25
    iput v5, v4, Lf5/d$a;->k:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lf5/d$a;

    .line 29
    .line 30
    invoke-direct {v4, v1, v0}, Lf5/d$a;-><init>(Lf5/d;Lkotlin/coroutines/Continuation;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v0, v4, Lf5/d$a;->h:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v6, v4, Lf5/d$a;->k:I

    .line 38
    .line 39
    const-string v7, "ROLLBACK TRANSACTION"

    .line 40
    .line 41
    const-string v8, "<this>"

    .line 42
    .line 43
    const/4 v10, 0x1

    .line 44
    const/4 v11, 0x0

    .line 45
    const/4 v12, 0x4

    .line 46
    const/4 v13, 0x3

    .line 47
    const/4 v14, 0x2

    .line 48
    if-eqz v6, :cond_5

    .line 49
    .line 50
    if-eq v6, v10, :cond_4

    .line 51
    .line 52
    if-eq v6, v14, :cond_3

    .line 53
    .line 54
    if-eq v6, v13, :cond_2

    .line 55
    .line 56
    if-ne v6, v12, :cond_1

    .line 57
    .line 58
    iget-object v1, v4, Lf5/d$a;->b:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v1, Lkotlin/jvm/internal/F;

    .line 61
    .line 62
    iget-object v2, v4, Lf5/d$a;->a:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v2, Lf5/h;

    .line 65
    .line 66
    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    .line 68
    .line 69
    goto/16 :goto_d

    .line 70
    .line 71
    :catchall_0
    move-exception v0

    .line 72
    move-object v14, v1

    .line 73
    :goto_1
    move-object v1, v0

    .line 74
    goto/16 :goto_e

    .line 75
    .line 76
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 77
    .line 78
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 79
    .line 80
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw v0

    .line 84
    :cond_2
    iget-boolean v1, v4, Lf5/d$a;->g:Z

    .line 85
    .line 86
    iget-object v2, v4, Lf5/d$a;->f:Lkotlin/jvm/internal/F;

    .line 87
    .line 88
    iget-object v3, v4, Lf5/d$a;->e:Lei/e;

    .line 89
    .line 90
    iget-object v6, v4, Lf5/d$a;->d:Lkotlin/jvm/internal/F;

    .line 91
    .line 92
    iget-object v13, v4, Lf5/d$a;->c:Lf5/h;

    .line 93
    .line 94
    iget-object v14, v4, Lf5/d$a;->b:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v14, Loi/p;

    .line 97
    .line 98
    iget-object v15, v4, Lf5/d$a;->a:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v15, Lf5/d;

    .line 101
    .line 102
    :try_start_1
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 103
    .line 104
    .line 105
    goto/16 :goto_6

    .line 106
    .line 107
    :catchall_1
    move-exception v0

    .line 108
    move-object v9, v2

    .line 109
    move v2, v1

    .line 110
    move-object v1, v15

    .line 111
    move-object v15, v3

    .line 112
    move-object v3, v14

    .line 113
    goto/16 :goto_8

    .line 114
    .line 115
    :cond_3
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    return-object v0

    .line 119
    :cond_4
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    return-object v0

    .line 123
    :cond_5
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    iget-object v0, v1, Lf5/d;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 127
    .line 128
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    if-nez v0, :cond_1a

    .line 133
    .line 134
    iget-object v0, v1, Lf5/d;->c:Ljava/lang/ThreadLocal;

    .line 135
    .line 136
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    check-cast v6, Lf5/i;

    .line 141
    .line 142
    sget-object v15, Lf5/a;->b:Lf5/a$a;

    .line 143
    .line 144
    if-nez v6, :cond_7

    .line 145
    .line 146
    invoke-interface {v4}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    invoke-interface {v6, v15}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    check-cast v6, Lf5/a;

    .line 155
    .line 156
    if-eqz v6, :cond_6

    .line 157
    .line 158
    iget-object v6, v6, Lf5/a;->a:Lf5/i;

    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_6
    move-object v6, v11

    .line 162
    :cond_7
    :goto_2
    if-eqz v6, :cond_d

    .line 163
    .line 164
    if-nez v2, :cond_9

    .line 165
    .line 166
    iget-boolean v1, v6, Lf5/i;->b:Z

    .line 167
    .line 168
    if-nez v1, :cond_8

    .line 169
    .line 170
    goto :goto_3

    .line 171
    :cond_8
    const-string v0, "Cannot upgrade connection from reader to writer"

    .line 172
    .line 173
    invoke-static {v10, v0}, LH1/a;->o(ILjava/lang/String;)V

    .line 174
    .line 175
    .line 176
    throw v11

    .line 177
    :cond_9
    :goto_3
    invoke-interface {v4}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-interface {v1, v15}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    if-nez v1, :cond_b

    .line 186
    .line 187
    new-instance v1, Lf5/a;

    .line 188
    .line 189
    invoke-direct {v1, v6}, Lf5/a;-><init>(Lf5/i;)V

    .line 190
    .line 191
    .line 192
    invoke-static {v0, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    new-instance v2, LUj/D;

    .line 196
    .line 197
    invoke-direct {v2, v6, v0}, LUj/D;-><init>(Lf5/i;Ljava/lang/ThreadLocal;)V

    .line 198
    .line 199
    .line 200
    invoke-static {v1, v2}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    new-instance v1, Lf5/d$b;

    .line 205
    .line 206
    invoke-direct {v1, v3, v6, v11}, Lf5/d$b;-><init>(Loi/p;Lf5/i;Lkotlin/coroutines/Continuation;)V

    .line 207
    .line 208
    .line 209
    iput v10, v4, Lf5/d$a;->k:I

    .line 210
    .line 211
    invoke-static {v0, v1, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    if-ne v0, v5, :cond_a

    .line 216
    .line 217
    goto/16 :goto_c

    .line 218
    .line 219
    :cond_a
    return-object v0

    .line 220
    :cond_b
    iput v14, v4, Lf5/d$a;->k:I

    .line 221
    .line 222
    invoke-interface {v3, v6, v4}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    if-ne v0, v5, :cond_c

    .line 227
    .line 228
    goto/16 :goto_c

    .line 229
    .line 230
    :cond_c
    return-object v0

    .line 231
    :cond_d
    if-eqz v2, :cond_e

    .line 232
    .line 233
    iget-object v0, v1, Lf5/d;->a:Lf5/h;

    .line 234
    .line 235
    :goto_4
    move-object v6, v0

    .line 236
    goto :goto_5

    .line 237
    :cond_e
    iget-object v0, v1, Lf5/d;->b:Lf5/h;

    .line 238
    .line 239
    goto :goto_4

    .line 240
    :goto_5
    new-instance v14, Lkotlin/jvm/internal/F;

    .line 241
    .line 242
    invoke-direct {v14}, Lkotlin/jvm/internal/F;-><init>()V

    .line 243
    .line 244
    .line 245
    :try_start_2
    invoke-interface {v4}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 246
    .line 247
    .line 248
    move-result-object v15

    .line 249
    new-instance v9, Lkotlin/jvm/internal/F;

    .line 250
    .line 251
    invoke-direct {v9}, Lkotlin/jvm/internal/F;-><init>()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 252
    .line 253
    .line 254
    :try_start_3
    iget-wide v12, v1, Lf5/d;->e:J

    .line 255
    .line 256
    new-instance v0, Lf5/c;

    .line 257
    .line 258
    invoke-direct {v0, v9, v6, v11}, Lf5/c;-><init>(Lkotlin/jvm/internal/F;Lf5/h;Lkotlin/coroutines/Continuation;)V

    .line 259
    .line 260
    .line 261
    iput-object v1, v4, Lf5/d$a;->a:Ljava/lang/Object;

    .line 262
    .line 263
    iput-object v3, v4, Lf5/d$a;->b:Ljava/lang/Object;

    .line 264
    .line 265
    iput-object v6, v4, Lf5/d$a;->c:Lf5/h;

    .line 266
    .line 267
    iput-object v14, v4, Lf5/d$a;->d:Lkotlin/jvm/internal/F;

    .line 268
    .line 269
    iput-object v15, v4, Lf5/d$a;->e:Lei/e;

    .line 270
    .line 271
    iput-object v9, v4, Lf5/d$a;->f:Lkotlin/jvm/internal/F;

    .line 272
    .line 273
    iput-boolean v2, v4, Lf5/d$a;->g:Z

    .line 274
    .line 275
    const/4 v10, 0x3

    .line 276
    iput v10, v4, Lf5/d$a;->k:I

    .line 277
    .line 278
    invoke-static {v12, v13, v0, v4}, LNj/S0;->c(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 282
    if-ne v0, v5, :cond_f

    .line 283
    .line 284
    goto/16 :goto_c

    .line 285
    .line 286
    :cond_f
    move-object v13, v6

    .line 287
    move-object v6, v14

    .line 288
    move-object v14, v3

    .line 289
    move-object v3, v15

    .line 290
    move-object v15, v1

    .line 291
    move v1, v2

    .line 292
    move-object v2, v9

    .line 293
    :goto_6
    move-object v9, v2

    .line 294
    move-object v0, v11

    .line 295
    move v2, v1

    .line 296
    :goto_7
    move-object v1, v6

    .line 297
    goto :goto_9

    .line 298
    :catchall_2
    move-exception v0

    .line 299
    move-object v13, v6

    .line 300
    move-object v6, v14

    .line 301
    :goto_8
    move-object v14, v3

    .line 302
    move-object v3, v15

    .line 303
    move-object v15, v1

    .line 304
    goto :goto_7

    .line 305
    :goto_9
    :try_start_4
    iget-object v6, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 306
    .line 307
    new-instance v9, Lkotlin/Pair;

    .line 308
    .line 309
    invoke-direct {v9, v6, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v9}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    check-cast v0, Lf5/e;

    .line 317
    .line 318
    invoke-virtual {v9}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v6

    .line 322
    check-cast v6, Ljava/lang/Throwable;

    .line 323
    .line 324
    if-eqz v0, :cond_11

    .line 325
    .line 326
    new-instance v9, Lf5/i;

    .line 327
    .line 328
    const-string v10, "context"

    .line 329
    .line 330
    invoke-static {v3, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    iput-object v3, v0, Lf5/e;->c:Lei/e;

    .line 334
    .line 335
    new-instance v3, Ljava/lang/Throwable;

    .line 336
    .line 337
    invoke-direct {v3}, Ljava/lang/Throwable;-><init>()V

    .line 338
    .line 339
    .line 340
    iput-object v3, v0, Lf5/e;->d:Ljava/lang/Throwable;

    .line 341
    .line 342
    iget-object v3, v15, Lf5/d;->a:Lf5/h;

    .line 343
    .line 344
    iget-object v10, v15, Lf5/d;->b:Lf5/h;

    .line 345
    .line 346
    if-eq v3, v10, :cond_10

    .line 347
    .line 348
    if-eqz v2, :cond_10

    .line 349
    .line 350
    const/4 v3, 0x1

    .line 351
    goto :goto_a

    .line 352
    :cond_10
    const/4 v3, 0x0

    .line 353
    :goto_a
    invoke-direct {v9, v0, v3}, Lf5/i;-><init>(Lf5/e;Z)V

    .line 354
    .line 355
    .line 356
    goto :goto_b

    .line 357
    :catchall_3
    move-exception v0

    .line 358
    move-object v14, v1

    .line 359
    move-object v2, v13

    .line 360
    goto/16 :goto_1

    .line 361
    .line 362
    :cond_11
    move-object v9, v11

    .line 363
    :goto_b
    iput-object v9, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 364
    .line 365
    instance-of v0, v6, LNj/Q0;

    .line 366
    .line 367
    if-nez v0, :cond_17

    .line 368
    .line 369
    if-nez v6, :cond_16

    .line 370
    .line 371
    if-eqz v9, :cond_15

    .line 372
    .line 373
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    new-instance v0, Lf5/a;

    .line 377
    .line 378
    invoke-direct {v0, v9}, Lf5/a;-><init>(Lf5/i;)V

    .line 379
    .line 380
    .line 381
    iget-object v2, v15, Lf5/d;->c:Ljava/lang/ThreadLocal;

    .line 382
    .line 383
    invoke-static {v2, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    new-instance v3, LUj/D;

    .line 387
    .line 388
    invoke-direct {v3, v9, v2}, LUj/D;-><init>(Lf5/i;Ljava/lang/ThreadLocal;)V

    .line 389
    .line 390
    .line 391
    invoke-static {v0, v3}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    new-instance v2, Lf5/d$c;

    .line 396
    .line 397
    invoke-direct {v2, v14, v1, v11}, Lf5/d$c;-><init>(Loi/p;Lkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V

    .line 398
    .line 399
    .line 400
    iput-object v13, v4, Lf5/d$a;->a:Ljava/lang/Object;

    .line 401
    .line 402
    iput-object v1, v4, Lf5/d$a;->b:Ljava/lang/Object;

    .line 403
    .line 404
    iput-object v11, v4, Lf5/d$a;->c:Lf5/h;

    .line 405
    .line 406
    iput-object v11, v4, Lf5/d$a;->d:Lkotlin/jvm/internal/F;

    .line 407
    .line 408
    iput-object v11, v4, Lf5/d$a;->e:Lei/e;

    .line 409
    .line 410
    iput-object v11, v4, Lf5/d$a;->f:Lkotlin/jvm/internal/F;

    .line 411
    .line 412
    const/4 v3, 0x4

    .line 413
    iput v3, v4, Lf5/d$a;->k:I

    .line 414
    .line 415
    invoke-static {v0, v2, v4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 419
    if-ne v0, v5, :cond_12

    .line 420
    .line 421
    :goto_c
    return-object v5

    .line 422
    :cond_12
    move-object v2, v13

    .line 423
    :goto_d
    :try_start_5
    iget-object v1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 424
    .line 425
    check-cast v1, Lf5/i;

    .line 426
    .line 427
    if-eqz v1, :cond_14

    .line 428
    .line 429
    iget-object v3, v1, Lf5/i;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 430
    .line 431
    const/4 v4, 0x0

    .line 432
    const/4 v5, 0x1

    .line 433
    invoke-virtual {v3, v4, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 434
    .line 435
    .line 436
    move-result v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 437
    iget-object v1, v1, Lf5/i;->a:Lf5/e;

    .line 438
    .line 439
    if-eqz v3, :cond_13

    .line 440
    .line 441
    :try_start_6
    invoke-static {v7, v1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V
    :try_end_6
    .catch Landroid/database/SQLException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 442
    .line 443
    .line 444
    :catch_0
    :cond_13
    :try_start_7
    iput-object v11, v1, Lf5/e;->c:Lei/e;

    .line 445
    .line 446
    iput-object v11, v1, Lf5/e;->d:Ljava/lang/Throwable;

    .line 447
    .line 448
    invoke-virtual {v2, v1}, Lf5/h;->d(Lf5/e;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 449
    .line 450
    .line 451
    :catchall_4
    :cond_14
    return-object v0

    .line 452
    :cond_15
    :try_start_8
    const-string v0, "Required value was null."

    .line 453
    .line 454
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 455
    .line 456
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 457
    .line 458
    .line 459
    throw v2

    .line 460
    :cond_16
    throw v6

    .line 461
    :cond_17
    invoke-virtual {v15, v2}, Lf5/d;->a(Z)V

    .line 462
    .line 463
    .line 464
    throw v11
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 465
    :catchall_5
    move-exception v0

    .line 466
    move-object v1, v0

    .line 467
    move-object v2, v6

    .line 468
    :goto_e
    :try_start_9
    throw v1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 469
    :catchall_6
    move-exception v0

    .line 470
    move-object v3, v0

    .line 471
    :try_start_a
    iget-object v0, v14, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 472
    .line 473
    check-cast v0, Lf5/i;

    .line 474
    .line 475
    if-eqz v0, :cond_19

    .line 476
    .line 477
    iget-object v4, v0, Lf5/i;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 478
    .line 479
    const/4 v5, 0x0

    .line 480
    const/4 v6, 0x1

    .line 481
    invoke-virtual {v4, v5, v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 482
    .line 483
    .line 484
    move-result v4
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    .line 485
    iget-object v0, v0, Lf5/i;->a:Lf5/e;

    .line 486
    .line 487
    if-eqz v4, :cond_18

    .line 488
    .line 489
    :try_start_b
    invoke-static {v7, v0}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V
    :try_end_b
    .catch Landroid/database/SQLException; {:try_start_b .. :try_end_b} :catch_1
    .catchall {:try_start_b .. :try_end_b} :catchall_7

    .line 490
    .line 491
    .line 492
    :catch_1
    :cond_18
    :try_start_c
    iput-object v11, v0, Lf5/e;->c:Lei/e;

    .line 493
    .line 494
    iput-object v11, v0, Lf5/e;->d:Ljava/lang/Throwable;

    .line 495
    .line 496
    invoke-virtual {v2, v0}, Lf5/h;->d(Lf5/e;)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    .line 497
    .line 498
    .line 499
    goto :goto_f

    .line 500
    :catchall_7
    move-exception v0

    .line 501
    invoke-static {v1, v0}, LL0/a;->g(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 502
    .line 503
    .line 504
    :cond_19
    :goto_f
    throw v3

    .line 505
    :cond_1a
    const/16 v0, 0x15

    .line 506
    .line 507
    const-string v1, "Connection pool is closed"

    .line 508
    .line 509
    invoke-static {v0, v1}, LH1/a;->o(ILjava/lang/String;)V

    .line 510
    .line 511
    .line 512
    throw v11
.end method

.method public final a(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-string p1, "reader"

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string p1, "writer"

    .line 7
    .line 8
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v2, "Timed out attempting to acquire a "

    .line 16
    .line 17
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p1, " connection."

    .line 24
    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p1, "\n\nWriter pool:\n"

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lf5/d;->b:Lf5/h;

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Lf5/h;->c(Ljava/lang/StringBuilder;)V

    .line 43
    .line 44
    .line 45
    const-string p1, "Reader pool:"

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const/16 p1, 0xa

    .line 51
    .line 52
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    iget-object p0, p0, Lf5/d;->a:Lf5/h;

    .line 56
    .line 57
    invoke-virtual {p0, v0}, Lf5/h;->c(Ljava/lang/StringBuilder;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    const/4 p1, 0x5

    .line 65
    invoke-static {p1, p0}, LH1/a;->o(ILjava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const/4 p0, 0x0

    .line 69
    throw p0
.end method

.method public final close()V
    .locals 3

    .line 1
    iget-object v0, p0, Lf5/d;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lf5/d;->a:Lf5/h;

    .line 12
    .line 13
    invoke-virtual {v0}, Lf5/h;->b()V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lf5/d;->b:Lf5/h;

    .line 17
    .line 18
    invoke-virtual {p0}, Lf5/h;->b()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method
