.class public final Landroidx/paging/Z;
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
    c = "androidx.paging.PagingDataPresenter$collectFrom$2$1$2"
    f = "PagingDataPresenter.kt"
    l = {
        0x8d,
        0x9e,
        0xaa,
        0xad,
        0xe1,
        0xe4
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Landroidx/paging/C;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/C<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Landroidx/paging/Y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/Y<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Landroidx/paging/W;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/W<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/paging/C;Landroidx/paging/Y;Landroidx/paging/W;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/C<",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/paging/Y<",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/paging/W<",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/Z;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/paging/Z;->b:Landroidx/paging/C;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/paging/Z;->d:Landroidx/paging/W;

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
    .locals 2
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
    new-instance p1, Landroidx/paging/Z;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/paging/Z;->d:Landroidx/paging/W;

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/paging/Z;->b:Landroidx/paging/C;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Landroidx/paging/Z;-><init>(Landroidx/paging/C;Landroidx/paging/Y;Landroidx/paging/W;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Landroidx/paging/Z;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/paging/Z;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/paging/Z;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Landroidx/paging/Z;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v7, 0x0

    .line 7
    packed-switch v1, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 13
    .line 14
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0

    .line 18
    :pswitch_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    move-object v9, p0

    .line 22
    goto/16 :goto_9

    .line 23
    .line 24
    :pswitch_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    move-object v9, p0

    .line 28
    goto/16 :goto_7

    .line 29
    .line 30
    :pswitch_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    move-object v9, p0

    .line 34
    goto/16 :goto_1

    .line 35
    .line 36
    :pswitch_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    move-object v9, p0

    .line 40
    goto/16 :goto_0

    .line 41
    .line 42
    :pswitch_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    move-object v9, p0

    .line 46
    goto/16 :goto_a

    .line 47
    .line 48
    :pswitch_5
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Landroidx/paging/Z;->b:Landroidx/paging/C;

    .line 52
    .line 53
    instance-of v1, p1, Landroidx/paging/C$d;

    .line 54
    .line 55
    if-eqz v1, :cond_0

    .line 56
    .line 57
    iget-object v3, p0, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 58
    .line 59
    new-instance p1, Landroidx/paging/n0;

    .line 60
    .line 61
    iget-object v1, p0, Landroidx/paging/Z;->b:Landroidx/paging/C;

    .line 62
    .line 63
    check-cast v1, Landroidx/paging/C$d;

    .line 64
    .line 65
    iget-object v1, v1, Landroidx/paging/C$d;->a:Ljava/util/List;

    .line 66
    .line 67
    invoke-direct {p1, v7, v1}, Landroidx/paging/n0;-><init>(ILjava/util/List;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    iget-object p1, p0, Landroidx/paging/Z;->b:Landroidx/paging/C;

    .line 75
    .line 76
    check-cast p1, Landroidx/paging/C$d;

    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, Landroidx/paging/Z;->d:Landroidx/paging/W;

    .line 91
    .line 92
    iget-object v10, p1, Landroidx/paging/W;->c:Landroidx/paging/F$b;

    .line 93
    .line 94
    iput v2, p0, Landroidx/paging/Z;->a:I

    .line 95
    .line 96
    const/4 v5, 0x0

    .line 97
    const/4 v6, 0x0

    .line 98
    const/4 v8, 0x0

    .line 99
    const/4 v9, 0x0

    .line 100
    move-object v11, p0

    .line 101
    invoke-static/range {v3 .. v11}, Landroidx/paging/Y;->a(Landroidx/paging/Y;Ljava/util/List;IIZLandroidx/paging/y;Landroidx/paging/y;Landroidx/paging/F$b;Lgi/c;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    move-object v9, v11

    .line 106
    if-ne p0, v0, :cond_14

    .line 107
    .line 108
    goto/16 :goto_8

    .line 109
    .line 110
    :cond_0
    move-object v9, p0

    .line 111
    instance-of p0, p1, Landroidx/paging/C$b;

    .line 112
    .line 113
    if-eqz p0, :cond_1

    .line 114
    .line 115
    move-object v1, p1

    .line 116
    check-cast v1, Landroidx/paging/C$b;

    .line 117
    .line 118
    iget-object v3, v1, Landroidx/paging/C$b;->a:LT4/D;

    .line 119
    .line 120
    sget-object v4, LT4/D;->REFRESH:LT4/D;

    .line 121
    .line 122
    if-ne v3, v4, :cond_1

    .line 123
    .line 124
    move-object v3, v1

    .line 125
    iget-object v1, v9, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 126
    .line 127
    iget-object v2, v3, Landroidx/paging/C$b;->b:Ljava/util/List;

    .line 128
    .line 129
    move-object p1, v3

    .line 130
    iget v3, p1, Landroidx/paging/C$b;->c:I

    .line 131
    .line 132
    iget v4, p1, Landroidx/paging/C$b;->d:I

    .line 133
    .line 134
    iget-object v6, p1, Landroidx/paging/C$b;->e:Landroidx/paging/y;

    .line 135
    .line 136
    iget-object v7, p1, Landroidx/paging/C$b;->f:Landroidx/paging/y;

    .line 137
    .line 138
    iget-object p0, v9, Landroidx/paging/Z;->d:Landroidx/paging/W;

    .line 139
    .line 140
    iget-object v8, p0, Landroidx/paging/W;->c:Landroidx/paging/F$b;

    .line 141
    .line 142
    const/4 p0, 0x2

    .line 143
    iput p0, v9, Landroidx/paging/Z;->a:I

    .line 144
    .line 145
    const/4 v5, 0x1

    .line 146
    invoke-static/range {v1 .. v9}, Landroidx/paging/Y;->a(Landroidx/paging/Y;Ljava/util/List;IIZLandroidx/paging/y;Landroidx/paging/y;Landroidx/paging/F$b;Lgi/c;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    if-ne p0, v0, :cond_14

    .line 151
    .line 152
    goto/16 :goto_8

    .line 153
    .line 154
    :cond_1
    if-eqz p0, :cond_10

    .line 155
    .line 156
    iget-object p0, v9, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 157
    .line 158
    iget-object p0, p0, Landroidx/paging/Y;->j:LQj/y0;

    .line 159
    .line 160
    invoke-virtual {p0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    check-cast p0, Ljava/lang/Boolean;

    .line 165
    .line 166
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 167
    .line 168
    .line 169
    move-result p0

    .line 170
    if-eqz p0, :cond_2

    .line 171
    .line 172
    const/4 p0, 0x3

    .line 173
    iput p0, v9, Landroidx/paging/Z;->a:I

    .line 174
    .line 175
    invoke-static {v9}, Lk8/V;->f(Lgi/c;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    if-ne p0, v0, :cond_2

    .line 180
    .line 181
    goto/16 :goto_8

    .line 182
    .line 183
    :cond_2
    :goto_0
    iget-object p0, v9, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 184
    .line 185
    iget-object p1, p0, Landroidx/paging/Y;->d:Landroidx/paging/S;

    .line 186
    .line 187
    iget-object v1, v9, Landroidx/paging/Z;->b:Landroidx/paging/C;

    .line 188
    .line 189
    invoke-virtual {p1, v1}, Landroidx/paging/S;->e(Landroidx/paging/C;)Landroidx/paging/X;

    .line 190
    .line 191
    .line 192
    const/4 p1, 0x4

    .line 193
    iput p1, v9, Landroidx/paging/Z;->a:I

    .line 194
    .line 195
    invoke-virtual {p0}, Landroidx/paging/Y;->b()Lkotlin/Unit;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    if-ne p0, v0, :cond_3

    .line 200
    .line 201
    goto/16 :goto_8

    .line 202
    .line 203
    :cond_3
    :goto_1
    iget-object p0, v9, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 204
    .line 205
    iget-object p0, p0, Landroidx/paging/Y;->e:Landroidx/paging/A;

    .line 206
    .line 207
    iget-object p1, v9, Landroidx/paging/Z;->b:Landroidx/paging/C;

    .line 208
    .line 209
    check-cast p1, Landroidx/paging/C$b;

    .line 210
    .line 211
    iget-object v0, p1, Landroidx/paging/C$b;->e:Landroidx/paging/y;

    .line 212
    .line 213
    iget-object p1, p1, Landroidx/paging/C$b;->f:Landroidx/paging/y;

    .line 214
    .line 215
    invoke-virtual {p0, v0, p1}, Landroidx/paging/A;->d(Landroidx/paging/y;Landroidx/paging/y;)V

    .line 216
    .line 217
    .line 218
    iget-object p0, v9, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 219
    .line 220
    iget-object p0, p0, Landroidx/paging/Y;->e:Landroidx/paging/A;

    .line 221
    .line 222
    iget-object p0, p0, Landroidx/paging/A;->c:LQj/l0;

    .line 223
    .line 224
    iget-object p0, p0, LQj/l0;->a:LQj/j0;

    .line 225
    .line 226
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    check-cast p0, LT4/n;

    .line 231
    .line 232
    if-eqz p0, :cond_4

    .line 233
    .line 234
    iget-object p0, p0, LT4/n;->d:Landroidx/paging/y;

    .line 235
    .line 236
    goto :goto_2

    .line 237
    :cond_4
    const/4 p0, 0x0

    .line 238
    :goto_2
    if-eqz p0, :cond_f

    .line 239
    .line 240
    iget-object p1, p0, Landroidx/paging/y;->b:Landroidx/paging/x;

    .line 241
    .line 242
    iget-boolean p1, p1, Landroidx/paging/x;->a:Z

    .line 243
    .line 244
    iget-object p0, p0, Landroidx/paging/y;->c:Landroidx/paging/x;

    .line 245
    .line 246
    iget-boolean p0, p0, Landroidx/paging/x;->a:Z

    .line 247
    .line 248
    iget-object v0, v9, Landroidx/paging/Z;->b:Landroidx/paging/C;

    .line 249
    .line 250
    check-cast v0, Landroidx/paging/C$b;

    .line 251
    .line 252
    iget-object v1, v0, Landroidx/paging/C$b;->a:LT4/D;

    .line 253
    .line 254
    sget-object v3, LT4/D;->PREPEND:LT4/D;

    .line 255
    .line 256
    if-ne v1, v3, :cond_5

    .line 257
    .line 258
    if-nez p1, :cond_6

    .line 259
    .line 260
    :cond_5
    sget-object p1, LT4/D;->APPEND:LT4/D;

    .line 261
    .line 262
    if-ne v1, p1, :cond_7

    .line 263
    .line 264
    if-nez p0, :cond_6

    .line 265
    .line 266
    goto :goto_3

    .line 267
    :cond_6
    move p0, v7

    .line 268
    goto :goto_4

    .line 269
    :cond_7
    :goto_3
    move p0, v2

    .line 270
    :goto_4
    iget-object p1, v0, Landroidx/paging/C$b;->b:Ljava/util/List;

    .line 271
    .line 272
    check-cast p1, Ljava/lang/Iterable;

    .line 273
    .line 274
    instance-of v0, p1, Ljava/util/Collection;

    .line 275
    .line 276
    if-eqz v0, :cond_8

    .line 277
    .line 278
    move-object v0, p1

    .line 279
    check-cast v0, Ljava/util/Collection;

    .line 280
    .line 281
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 282
    .line 283
    .line 284
    move-result v0

    .line 285
    if-eqz v0, :cond_8

    .line 286
    .line 287
    goto :goto_5

    .line 288
    :cond_8
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 289
    .line 290
    .line 291
    move-result-object p1

    .line 292
    :cond_9
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 293
    .line 294
    .line 295
    move-result v0

    .line 296
    if-eqz v0, :cond_a

    .line 297
    .line 298
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    check-cast v0, Landroidx/paging/n0;

    .line 303
    .line 304
    iget-object v0, v0, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 305
    .line 306
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 307
    .line 308
    .line 309
    move-result v0

    .line 310
    if-nez v0, :cond_9

    .line 311
    .line 312
    move v2, v7

    .line 313
    :cond_a
    :goto_5
    if-nez p0, :cond_b

    .line 314
    .line 315
    iget-object p0, v9, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 316
    .line 317
    iput-boolean v7, p0, Landroidx/paging/Y;->h:Z

    .line 318
    .line 319
    goto/16 :goto_a

    .line 320
    .line 321
    :cond_b
    iget-object p0, v9, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 322
    .line 323
    iget-boolean p0, p0, Landroidx/paging/Y;->h:Z

    .line 324
    .line 325
    if-nez p0, :cond_c

    .line 326
    .line 327
    if-eqz v2, :cond_14

    .line 328
    .line 329
    :cond_c
    if-nez v2, :cond_e

    .line 330
    .line 331
    iget-object p0, v9, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 332
    .line 333
    iget p0, p0, Landroidx/paging/Y;->i:I

    .line 334
    .line 335
    iget-object p1, v9, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 336
    .line 337
    iget-object v0, p1, Landroidx/paging/Y;->d:Landroidx/paging/S;

    .line 338
    .line 339
    iget v0, v0, Landroidx/paging/S;->c:I

    .line 340
    .line 341
    if-lt p0, v0, :cond_e

    .line 342
    .line 343
    iget p0, p1, Landroidx/paging/Y;->i:I

    .line 344
    .line 345
    iget-object p1, v9, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 346
    .line 347
    iget-object v0, p1, Landroidx/paging/Y;->d:Landroidx/paging/S;

    .line 348
    .line 349
    iget v1, v0, Landroidx/paging/S;->c:I

    .line 350
    .line 351
    iget v0, v0, Landroidx/paging/S;->b:I

    .line 352
    .line 353
    add-int/2addr v1, v0

    .line 354
    if-le p0, v1, :cond_d

    .line 355
    .line 356
    goto :goto_6

    .line 357
    :cond_d
    iput-boolean v7, p1, Landroidx/paging/Y;->h:Z

    .line 358
    .line 359
    goto/16 :goto_a

    .line 360
    .line 361
    :cond_e
    :goto_6
    iget-object p0, v9, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 362
    .line 363
    iget-object p1, p0, Landroidx/paging/Y;->b:Landroidx/paging/F$b;

    .line 364
    .line 365
    if-eqz p1, :cond_14

    .line 366
    .line 367
    iget-object v0, p0, Landroidx/paging/Y;->d:Landroidx/paging/S;

    .line 368
    .line 369
    iget p0, p0, Landroidx/paging/Y;->i:I

    .line 370
    .line 371
    invoke-virtual {v0, p0}, Landroidx/paging/S;->a(I)Landroidx/paging/o0$a;

    .line 372
    .line 373
    .line 374
    move-result-object p0

    .line 375
    invoke-virtual {p1, p0}, Landroidx/paging/F$b;->a(Landroidx/paging/o0;)V

    .line 376
    .line 377
    .line 378
    goto :goto_a

    .line 379
    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 380
    .line 381
    const-string p1, "PagingDataPresenter.combinedLoadStatesCollection.stateFlow should not hold null CombinedLoadStates after Insert event."

    .line 382
    .line 383
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    throw p0

    .line 387
    :cond_10
    instance-of p0, p1, Landroidx/paging/C$a;

    .line 388
    .line 389
    if-eqz p0, :cond_13

    .line 390
    .line 391
    iget-object p0, v9, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 392
    .line 393
    iget-object p0, p0, Landroidx/paging/Y;->j:LQj/y0;

    .line 394
    .line 395
    invoke-virtual {p0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object p0

    .line 399
    check-cast p0, Ljava/lang/Boolean;

    .line 400
    .line 401
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 402
    .line 403
    .line 404
    move-result p0

    .line 405
    if-eqz p0, :cond_11

    .line 406
    .line 407
    const/4 p0, 0x5

    .line 408
    iput p0, v9, Landroidx/paging/Z;->a:I

    .line 409
    .line 410
    invoke-static {v9}, Lk8/V;->f(Lgi/c;)Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object p0

    .line 414
    if-ne p0, v0, :cond_11

    .line 415
    .line 416
    goto :goto_8

    .line 417
    :cond_11
    :goto_7
    iget-object p0, v9, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 418
    .line 419
    iget-object p1, p0, Landroidx/paging/Y;->d:Landroidx/paging/S;

    .line 420
    .line 421
    iget-object v1, v9, Landroidx/paging/Z;->b:Landroidx/paging/C;

    .line 422
    .line 423
    invoke-virtual {p1, v1}, Landroidx/paging/S;->e(Landroidx/paging/C;)Landroidx/paging/X;

    .line 424
    .line 425
    .line 426
    const/4 p1, 0x6

    .line 427
    iput p1, v9, Landroidx/paging/Z;->a:I

    .line 428
    .line 429
    invoke-virtual {p0}, Landroidx/paging/Y;->b()Lkotlin/Unit;

    .line 430
    .line 431
    .line 432
    move-result-object p0

    .line 433
    if-ne p0, v0, :cond_12

    .line 434
    .line 435
    :goto_8
    return-object v0

    .line 436
    :cond_12
    :goto_9
    iget-object p0, v9, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 437
    .line 438
    iget-object p0, p0, Landroidx/paging/Y;->e:Landroidx/paging/A;

    .line 439
    .line 440
    iget-object p1, v9, Landroidx/paging/Z;->b:Landroidx/paging/C;

    .line 441
    .line 442
    check-cast p1, Landroidx/paging/C$a;

    .line 443
    .line 444
    iget-object p1, p1, Landroidx/paging/C$a;->a:LT4/D;

    .line 445
    .line 446
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 447
    .line 448
    .line 449
    const-string v0, "type"

    .line 450
    .line 451
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 452
    .line 453
    .line 454
    new-instance v0, LH/x;

    .line 455
    .line 456
    const/4 v1, 0x1

    .line 457
    invoke-direct {v0, p1, v1, p0}, LH/x;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {p0, v0}, Landroidx/paging/A;->c(Loi/l;)V

    .line 461
    .line 462
    .line 463
    iget-object p0, v9, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 464
    .line 465
    iput-boolean v7, p0, Landroidx/paging/Y;->h:Z

    .line 466
    .line 467
    goto :goto_a

    .line 468
    :cond_13
    instance-of p0, p1, Landroidx/paging/C$c;

    .line 469
    .line 470
    if-eqz p0, :cond_14

    .line 471
    .line 472
    iget-object p0, v9, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 473
    .line 474
    iget-object p0, p0, Landroidx/paging/Y;->e:Landroidx/paging/A;

    .line 475
    .line 476
    check-cast p1, Landroidx/paging/C$c;

    .line 477
    .line 478
    iget-object v0, p1, Landroidx/paging/C$c;->a:Landroidx/paging/y;

    .line 479
    .line 480
    iget-object p1, p1, Landroidx/paging/C$c;->b:Landroidx/paging/y;

    .line 481
    .line 482
    invoke-virtual {p0, v0, p1}, Landroidx/paging/A;->d(Landroidx/paging/y;Landroidx/paging/y;)V

    .line 483
    .line 484
    .line 485
    :cond_14
    :goto_a
    iget-object p0, v9, Landroidx/paging/Z;->b:Landroidx/paging/C;

    .line 486
    .line 487
    instance-of p1, p0, Landroidx/paging/C$b;

    .line 488
    .line 489
    if-nez p1, :cond_15

    .line 490
    .line 491
    instance-of p1, p0, Landroidx/paging/C$a;

    .line 492
    .line 493
    if-nez p1, :cond_15

    .line 494
    .line 495
    instance-of p0, p0, Landroidx/paging/C$d;

    .line 496
    .line 497
    if-eqz p0, :cond_16

    .line 498
    .line 499
    :cond_15
    iget-object p0, v9, Landroidx/paging/Z;->c:Landroidx/paging/Y;

    .line 500
    .line 501
    iget-object p0, p0, Landroidx/paging/Y;->f:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 502
    .line 503
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 504
    .line 505
    .line 506
    move-result-object p0

    .line 507
    :goto_b
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 508
    .line 509
    .line 510
    move-result p1

    .line 511
    if-eqz p1, :cond_16

    .line 512
    .line 513
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 514
    .line 515
    .line 516
    move-result-object p1

    .line 517
    check-cast p1, Loi/a;

    .line 518
    .line 519
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 520
    .line 521
    .line 522
    goto :goto_b

    .line 523
    :cond_16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 524
    .line 525
    return-object p0

    .line 526
    nop

    .line 527
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
