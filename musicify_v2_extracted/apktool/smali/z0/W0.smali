.class public final Lz0/W0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.runtime.Recomposer$recompositionRunner$2"
    f = "Recomposer.kt"
    l = {
        0x495
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:LJ4/o3;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lz0/U0;

.field public final synthetic e:Lz0/Y0;

.field public final synthetic f:Lz0/k0;


# direct methods
.method public constructor <init>(Lz0/U0;Lz0/Y0;Lz0/k0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz0/W0;->d:Lz0/U0;

    .line 2
    .line 3
    iput-object p2, p0, Lz0/W0;->e:Lz0/Y0;

    .line 4
    .line 5
    iput-object p3, p0, Lz0/W0;->f:Lz0/k0;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lz0/W0;

    .line 2
    .line 3
    iget-object v1, p0, Lz0/W0;->e:Lz0/Y0;

    .line 4
    .line 5
    iget-object v2, p0, Lz0/W0;->f:Lz0/k0;

    .line 6
    .line 7
    iget-object p0, p0, Lz0/W0;->d:Lz0/U0;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, Lz0/W0;-><init>(Lz0/U0;Lz0/Y0;Lz0/k0;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lz0/W0;->c:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lz0/W0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lz0/W0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lz0/W0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v2, p0, Lz0/W0;->b:I

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz v2, :cond_1

    .line 8
    .line 9
    if-ne v2, v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lz0/W0;->a:LJ4/o3;

    .line 12
    .line 13
    iget-object v1, p0, Lz0/W0;->c:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, LNj/r0;

    .line 16
    .line 17
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    goto/16 :goto_1

    .line 21
    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto/16 :goto_4

    .line 24
    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lz0/W0;->c:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, LNj/G;

    .line 39
    .line 40
    invoke-interface {p1}, LNj/G;->getCoroutineContext()Lei/e;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p1}, LNj/u0;->k(Lei/e;)LNj/r0;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iget-object v2, p0, Lz0/W0;->d:Lz0/U0;

    .line 49
    .line 50
    iget-object v4, v2, Lz0/U0;->d:Ljava/lang/Object;

    .line 51
    .line 52
    monitor-enter v4

    .line 53
    :try_start_1
    iget-object v5, v2, Lz0/U0;->f:Ljava/lang/Throwable;

    .line 54
    .line 55
    if-nez v5, :cond_d

    .line 56
    .line 57
    iget-object v5, v2, Lz0/U0;->v:LQj/y0;

    .line 58
    .line 59
    invoke-virtual {v5}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    check-cast v5, Lz0/U0$d;

    .line 64
    .line 65
    sget-object v6, Lz0/U0$d;->ShuttingDown:Lz0/U0$d;

    .line 66
    .line 67
    invoke-virtual {v5, v6}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    if-lez v5, :cond_c

    .line 72
    .line 73
    iget-object v5, v2, Lz0/U0;->e:LNj/r0;

    .line 74
    .line 75
    if-nez v5, :cond_b

    .line 76
    .line 77
    iput-object p1, v2, Lz0/U0;->e:LNj/r0;

    .line 78
    .line 79
    invoke-virtual {v2}, Lz0/U0;->B()LNj/j;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_6

    .line 80
    .line 81
    .line 82
    monitor-exit v4

    .line 83
    iget-object v2, p0, Lz0/W0;->d:Lz0/U0;

    .line 84
    .line 85
    new-instance v4, LSb/n;

    .line 86
    .line 87
    const/4 v5, 0x4

    .line 88
    invoke-direct {v4, v2, v5}, LSb/n;-><init>(Ljava/lang/Object;I)V

    .line 89
    .line 90
    .line 91
    sget-object v2, LM0/n;->a:LCk/J;

    .line 92
    .line 93
    invoke-static {v2}, LM0/n;->e(Loi/l;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    sget-object v2, LM0/n;->c:Ljava/lang/Object;

    .line 97
    .line 98
    monitor-enter v2

    .line 99
    :try_start_2
    sget-object v5, LM0/n;->h:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v5, Ljava/util/Collection;

    .line 102
    .line 103
    invoke-static {v4, v5}, Lbi/v;->v0(Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    sput-object v5, LM0/n;->h:Ljava/lang/Object;

    .line 108
    .line 109
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 110
    .line 111
    monitor-exit v2

    .line 112
    new-instance v2, LJ4/o3;

    .line 113
    .line 114
    invoke-direct {v2, v4, v0}, LJ4/o3;-><init>(Ljava/lang/Object;I)V

    .line 115
    .line 116
    .line 117
    sget-object v4, Lz0/U0;->A:LQj/y0;

    .line 118
    .line 119
    iget-object v4, p0, Lz0/W0;->d:Lz0/U0;

    .line 120
    .line 121
    iget-object v4, v4, Lz0/U0;->z:Lz0/U0$c;

    .line 122
    .line 123
    :cond_2
    sget-object v5, Lz0/U0;->A:LQj/y0;

    .line 124
    .line 125
    invoke-virtual {v5}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    check-cast v6, LC0/b;

    .line 130
    .line 131
    invoke-interface {v6, v4}, LC0/b;->add(Ljava/lang/Object;)LF0/b;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    if-eq v6, v7, :cond_3

    .line 136
    .line 137
    invoke-virtual {v5, v6, v7}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v5

    .line 141
    if-eqz v5, :cond_2

    .line 142
    .line 143
    :cond_3
    :try_start_3
    iget-object v4, p0, Lz0/W0;->d:Lz0/U0;

    .line 144
    .line 145
    iget-object v5, v4, Lz0/U0;->d:Ljava/lang/Object;

    .line 146
    .line 147
    monitor-enter v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 148
    :try_start_4
    invoke-virtual {v4}, Lz0/U0;->G()Ljava/util/List;

    .line 149
    .line 150
    .line 151
    move-result-object v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 152
    :try_start_5
    monitor-exit v5

    .line 153
    move-object v5, v4

    .line 154
    check-cast v5, Ljava/util/Collection;

    .line 155
    .line 156
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 157
    .line 158
    .line 159
    move-result v5

    .line 160
    const/4 v6, 0x0

    .line 161
    :goto_0
    if-ge v6, v5, :cond_4

    .line 162
    .line 163
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v7

    .line 167
    check-cast v7, Lz0/L;

    .line 168
    .line 169
    invoke-interface {v7}, Lz0/L;->A()V

    .line 170
    .line 171
    .line 172
    add-int/2addr v6, v0

    .line 173
    goto :goto_0

    .line 174
    :catchall_1
    move-exception v0

    .line 175
    move-object v1, p1

    .line 176
    move-object p1, v0

    .line 177
    move-object v0, v2

    .line 178
    goto :goto_4

    .line 179
    :cond_4
    new-instance v4, Lz0/W0$a;

    .line 180
    .line 181
    iget-object v5, p0, Lz0/W0;->e:Lz0/Y0;

    .line 182
    .line 183
    iget-object v6, p0, Lz0/W0;->f:Lz0/k0;

    .line 184
    .line 185
    invoke-direct {v4, v5, v6, v3}, Lz0/W0$a;-><init>(Lz0/Y0;Lz0/k0;Lkotlin/coroutines/Continuation;)V

    .line 186
    .line 187
    .line 188
    iput-object p1, p0, Lz0/W0;->c:Ljava/lang/Object;

    .line 189
    .line 190
    iput-object v2, p0, Lz0/W0;->a:LJ4/o3;

    .line 191
    .line 192
    iput v0, p0, Lz0/W0;->b:I

    .line 193
    .line 194
    invoke-static {v4, p0}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 198
    if-ne v0, v1, :cond_5

    .line 199
    .line 200
    return-object v1

    .line 201
    :cond_5
    move-object v1, p1

    .line 202
    move-object v0, v2

    .line 203
    :goto_1
    invoke-interface {v0}, LM0/e;->dispose()V

    .line 204
    .line 205
    .line 206
    iget-object p1, p0, Lz0/W0;->d:Lz0/U0;

    .line 207
    .line 208
    iget-object v0, p1, Lz0/U0;->d:Ljava/lang/Object;

    .line 209
    .line 210
    monitor-enter v0

    .line 211
    :try_start_6
    iget-object v2, p1, Lz0/U0;->e:LNj/r0;

    .line 212
    .line 213
    if-ne v2, v1, :cond_6

    .line 214
    .line 215
    iput-object v3, p1, Lz0/U0;->e:LNj/r0;

    .line 216
    .line 217
    goto :goto_2

    .line 218
    :catchall_2
    move-exception p0

    .line 219
    goto :goto_3

    .line 220
    :cond_6
    :goto_2
    invoke-virtual {p1}, Lz0/U0;->B()LNj/j;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 221
    .line 222
    .line 223
    monitor-exit v0

    .line 224
    sget-object p1, Lz0/U0;->A:LQj/y0;

    .line 225
    .line 226
    iget-object p0, p0, Lz0/W0;->d:Lz0/U0;

    .line 227
    .line 228
    iget-object p0, p0, Lz0/U0;->z:Lz0/U0$c;

    .line 229
    .line 230
    :cond_7
    sget-object p1, Lz0/U0;->A:LQj/y0;

    .line 231
    .line 232
    invoke-virtual {p1}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    check-cast v0, LC0/b;

    .line 237
    .line 238
    invoke-interface {v0, p0}, LC0/b;->o0(Lz0/U0$c;)LF0/b;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    if-eq v0, v1, :cond_8

    .line 243
    .line 244
    invoke-virtual {p1, v0, v1}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result p1

    .line 248
    if-eqz p1, :cond_7

    .line 249
    .line 250
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 251
    .line 252
    return-object p0

    .line 253
    :goto_3
    monitor-exit v0

    .line 254
    throw p0

    .line 255
    :catchall_3
    move-exception v0

    .line 256
    :try_start_7
    monitor-exit v5

    .line 257
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 258
    :goto_4
    invoke-interface {v0}, LM0/e;->dispose()V

    .line 259
    .line 260
    .line 261
    iget-object v0, p0, Lz0/W0;->d:Lz0/U0;

    .line 262
    .line 263
    iget-object v2, v0, Lz0/U0;->d:Ljava/lang/Object;

    .line 264
    .line 265
    monitor-enter v2

    .line 266
    :try_start_8
    iget-object v4, v0, Lz0/U0;->e:LNj/r0;

    .line 267
    .line 268
    if-ne v4, v1, :cond_9

    .line 269
    .line 270
    iput-object v3, v0, Lz0/U0;->e:LNj/r0;

    .line 271
    .line 272
    goto :goto_5

    .line 273
    :catchall_4
    move-exception p0

    .line 274
    goto :goto_7

    .line 275
    :cond_9
    :goto_5
    invoke-virtual {v0}, Lz0/U0;->B()LNj/j;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 276
    .line 277
    .line 278
    monitor-exit v2

    .line 279
    sget-object v0, Lz0/U0;->A:LQj/y0;

    .line 280
    .line 281
    iget-object p0, p0, Lz0/W0;->d:Lz0/U0;

    .line 282
    .line 283
    iget-object p0, p0, Lz0/U0;->z:Lz0/U0$c;

    .line 284
    .line 285
    :goto_6
    sget-object v0, Lz0/U0;->A:LQj/y0;

    .line 286
    .line 287
    invoke-virtual {v0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    check-cast v1, LC0/b;

    .line 292
    .line 293
    invoke-interface {v1, p0}, LC0/b;->o0(Lz0/U0$c;)LF0/b;

    .line 294
    .line 295
    .line 296
    move-result-object v2

    .line 297
    if-eq v1, v2, :cond_a

    .line 298
    .line 299
    invoke-virtual {v0, v1, v2}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 300
    .line 301
    .line 302
    move-result v0

    .line 303
    if-nez v0, :cond_a

    .line 304
    .line 305
    goto :goto_6

    .line 306
    :cond_a
    throw p1

    .line 307
    :goto_7
    monitor-exit v2

    .line 308
    throw p0

    .line 309
    :catchall_5
    move-exception p0

    .line 310
    monitor-exit v2

    .line 311
    throw p0

    .line 312
    :catchall_6
    move-exception p0

    .line 313
    goto :goto_8

    .line 314
    :cond_b
    :try_start_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 315
    .line 316
    const-string p1, "Recomposer already running"

    .line 317
    .line 318
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    throw p0

    .line 322
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 323
    .line 324
    const-string p1, "Recomposer shut down"

    .line 325
    .line 326
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    throw p0

    .line 330
    :cond_d
    throw v5
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 331
    :goto_8
    monitor-exit v4

    .line 332
    throw p0
.end method
