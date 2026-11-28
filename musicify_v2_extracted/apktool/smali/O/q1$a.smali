.class public final LO/q1$a;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO/q1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/h;",
        "Loi/p<",
        "Li1/c;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1"
    f = "TapGestureDetector.kt"
    l = {
        0x69,
        0x74,
        0x77,
        0x7a,
        0x95,
        0xa7,
        0xa9,
        0xb4
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Li1/x;

.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LNj/G;

.field public final synthetic g:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "LO/E0;",
            "LU0/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:LO/H0;


# direct methods
.method public constructor <init>(LNj/G;Loi/q;Loi/l;LK/a0;Loi/l;LO/H0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO/q1$a;->f:LNj/G;

    .line 2
    .line 3
    iput-object p2, p0, LO/q1$a;->g:Loi/q;

    .line 4
    .line 5
    iput-object p3, p0, LO/q1$a;->h:Loi/l;

    .line 6
    .line 7
    iput-object p5, p0, LO/q1$a;->j:Loi/l;

    .line 8
    .line 9
    iput-object p6, p0, LO/q1$a;->k:LO/H0;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p7}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, LO/q1$a;

    .line 2
    .line 3
    iget-object v5, p0, LO/q1$a;->j:Loi/l;

    .line 4
    .line 5
    iget-object v6, p0, LO/q1$a;->k:LO/H0;

    .line 6
    .line 7
    iget-object v3, p0, LO/q1$a;->h:Loi/l;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    iget-object v1, p0, LO/q1$a;->f:LNj/G;

    .line 11
    .line 12
    iget-object v2, p0, LO/q1$a;->g:Loi/q;

    .line 13
    .line 14
    move-object v7, p2

    .line 15
    invoke-direct/range {v0 .. v7}, LO/q1$a;-><init>(LNj/G;Loi/q;Loi/l;LK/a0;Loi/l;LO/H0;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, v0, LO/q1$a;->e:Ljava/lang/Object;

    .line 19
    .line 20
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li1/c;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LO/q1$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO/q1$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LO/q1$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v2, p0, LO/q1$a;->d:I

    .line 5
    .line 6
    iget-object v3, p0, LO/q1$a;->j:Loi/l;

    .line 7
    .line 8
    iget-object v4, p0, LO/q1$a;->k:LO/H0;

    .line 9
    .line 10
    const/4 v5, 0x3

    .line 11
    const/4 v6, 0x1

    .line 12
    iget-object v7, p0, LO/q1$a;->f:LNj/G;

    .line 13
    .line 14
    iget-object v8, p0, LO/q1$a;->g:Loi/q;

    .line 15
    .line 16
    iget-object v9, p0, LO/q1$a;->h:Loi/l;

    .line 17
    .line 18
    packed-switch v2, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :pswitch_0
    iget-object p0, p0, LO/q1$a;->e:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p0, LNj/r0;

    .line 32
    .line 33
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto/16 :goto_2

    .line 37
    .line 38
    :pswitch_1
    iget-object v2, p0, LO/q1$a;->c:Li1/x;

    .line 39
    .line 40
    iget-object v5, p0, LO/q1$a;->b:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v5, Li1/x;

    .line 43
    .line 44
    iget-object v6, p0, LO/q1$a;->a:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v6, LNj/r0;

    .line 47
    .line 48
    iget-object v8, p0, LO/q1$a;->e:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v8, Li1/c;

    .line 51
    .line 52
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    move-object v13, v5

    .line 56
    move-object v5, v2

    .line 57
    move-object v2, v6

    .line 58
    move-object v6, v13

    .line 59
    goto/16 :goto_1

    .line 60
    .line 61
    :pswitch_2
    iget-object v1, p0, LO/q1$a;->a:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v1, Li1/x;

    .line 64
    .line 65
    iget-object p0, p0, LO/q1$a;->e:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p0, LNj/r0;

    .line 68
    .line 69
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :pswitch_3
    iget-object v2, p0, LO/q1$a;->b:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v2, LNj/r0;

    .line 76
    .line 77
    iget-object v5, p0, LO/q1$a;->a:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v5, Li1/x;

    .line 80
    .line 81
    iget-object v10, p0, LO/q1$a;->e:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v10, Li1/c;

    .line 84
    .line 85
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    check-cast p1, Li1/x;

    .line 89
    .line 90
    if-nez p1, :cond_0

    .line 91
    .line 92
    iget-wide p0, v5, Li1/x;->c:J

    .line 93
    .line 94
    new-instance v0, LU0/c;

    .line 95
    .line 96
    invoke-direct {v0, p0, p1}, LU0/c;-><init>(J)V

    .line 97
    .line 98
    .line 99
    invoke-interface {v3, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    goto/16 :goto_d

    .line 103
    .line 104
    :cond_0
    sget-object v11, LO/n1;->a:LO/n1$a;

    .line 105
    .line 106
    sget-object v11, LNj/I;->UNDISPATCHED:LNj/I;

    .line 107
    .line 108
    new-instance v12, LO/q1$a$e;

    .line 109
    .line 110
    invoke-direct {v12, v2, v4, v0}, LO/q1$a$e;-><init>(LNj/r0;LO/H0;Lkotlin/coroutines/Continuation;)V

    .line 111
    .line 112
    .line 113
    invoke-static {v7, v0, v11, v12, v6}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    sget-object v6, LO/n1;->a:LO/n1$a;

    .line 118
    .line 119
    if-eq v8, v6, :cond_1

    .line 120
    .line 121
    new-instance v6, LO/q1$a$f;

    .line 122
    .line 123
    invoke-direct {v6, v8, v4, p1, v0}, LO/q1$a$f;-><init>(Loi/q;LO/H0;Li1/x;Lkotlin/coroutines/Continuation;)V

    .line 124
    .line 125
    .line 126
    invoke-static {v7, v2, v6}, LO/n1;->g(LNj/G;LNj/r0;Loi/p;)LNj/J0;

    .line 127
    .line 128
    .line 129
    :cond_1
    if-nez v9, :cond_3

    .line 130
    .line 131
    iput-object v2, p0, LO/q1$a;->e:Ljava/lang/Object;

    .line 132
    .line 133
    iput-object v5, p0, LO/q1$a;->a:Ljava/lang/Object;

    .line 134
    .line 135
    iput-object v0, p0, LO/q1$a;->b:Ljava/lang/Object;

    .line 136
    .line 137
    const/4 p1, 0x6

    .line 138
    iput p1, p0, LO/q1$a;->d:I

    .line 139
    .line 140
    sget-object p1, Li1/p;->Main:Li1/p;

    .line 141
    .line 142
    invoke-static {v10, p1, p0}, LO/n1;->i(Li1/c;Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    if-ne p1, v1, :cond_2

    .line 147
    .line 148
    goto/16 :goto_8

    .line 149
    .line 150
    :cond_2
    move-object p0, v2

    .line 151
    move-object v1, v5

    .line 152
    :goto_0
    check-cast p1, Li1/x;

    .line 153
    .line 154
    goto :goto_4

    .line 155
    :cond_3
    iput-object v10, p0, LO/q1$a;->e:Ljava/lang/Object;

    .line 156
    .line 157
    iput-object v2, p0, LO/q1$a;->a:Ljava/lang/Object;

    .line 158
    .line 159
    iput-object v5, p0, LO/q1$a;->b:Ljava/lang/Object;

    .line 160
    .line 161
    iput-object p1, p0, LO/q1$a;->c:Li1/x;

    .line 162
    .line 163
    const/4 v6, 0x7

    .line 164
    iput v6, p0, LO/q1$a;->d:I

    .line 165
    .line 166
    sget-object v6, Li1/p;->Main:Li1/p;

    .line 167
    .line 168
    invoke-static {v10, v6, p0}, LO/n1;->h(Li1/c;Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v6

    .line 172
    if-ne v6, v1, :cond_4

    .line 173
    .line 174
    goto/16 :goto_8

    .line 175
    .line 176
    :cond_4
    move-object v8, v5

    .line 177
    move-object v5, p1

    .line 178
    move-object p1, v6

    .line 179
    move-object v6, v8

    .line 180
    move-object v8, v10

    .line 181
    :goto_1
    check-cast p1, LO/l0;

    .line 182
    .line 183
    sget-object v10, LO/l0$c;->a:LO/l0$c;

    .line 184
    .line 185
    invoke-static {p1, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v10

    .line 189
    if-eqz v10, :cond_6

    .line 190
    .line 191
    iget-wide v5, v5, Li1/x;->c:J

    .line 192
    .line 193
    new-instance p1, LU0/c;

    .line 194
    .line 195
    invoke-direct {p1, v5, v6}, LU0/c;-><init>(J)V

    .line 196
    .line 197
    .line 198
    invoke-interface {v9, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    iput-object v2, p0, LO/q1$a;->e:Ljava/lang/Object;

    .line 202
    .line 203
    iput-object v0, p0, LO/q1$a;->a:Ljava/lang/Object;

    .line 204
    .line 205
    iput-object v0, p0, LO/q1$a;->b:Ljava/lang/Object;

    .line 206
    .line 207
    iput-object v0, p0, LO/q1$a;->c:Li1/x;

    .line 208
    .line 209
    const/16 p1, 0x8

    .line 210
    .line 211
    iput p1, p0, LO/q1$a;->d:I

    .line 212
    .line 213
    invoke-static {v8, p0}, LO/n1;->a(Li1/c;Lgi/a;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object p0

    .line 217
    if-ne p0, v1, :cond_5

    .line 218
    .line 219
    goto/16 :goto_8

    .line 220
    .line 221
    :cond_5
    move-object p0, v2

    .line 222
    :goto_2
    new-instance p1, LO/q1$a$j;

    .line 223
    .line 224
    invoke-direct {p1, v4, v0}, LO/q1$a$j;-><init>(LO/H0;Lkotlin/coroutines/Continuation;)V

    .line 225
    .line 226
    .line 227
    invoke-static {v7, p0, p1}, LO/n1;->g(LNj/G;LNj/r0;Loi/p;)LNj/J0;

    .line 228
    .line 229
    .line 230
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 231
    .line 232
    return-object p0

    .line 233
    :cond_6
    instance-of p0, p1, LO/l0$b;

    .line 234
    .line 235
    if-eqz p0, :cond_7

    .line 236
    .line 237
    check-cast p1, LO/l0$b;

    .line 238
    .line 239
    iget-object p1, p1, LO/l0$b;->a:Li1/x;

    .line 240
    .line 241
    :goto_3
    move-object p0, v2

    .line 242
    move-object v1, v6

    .line 243
    goto :goto_4

    .line 244
    :cond_7
    instance-of p0, p1, LO/l0$a;

    .line 245
    .line 246
    if-eqz p0, :cond_9

    .line 247
    .line 248
    move-object p1, v0

    .line 249
    goto :goto_3

    .line 250
    :goto_4
    if-nez p1, :cond_8

    .line 251
    .line 252
    new-instance p1, LO/q1$a$h;

    .line 253
    .line 254
    invoke-direct {p1, v4, v0}, LO/q1$a$h;-><init>(LO/H0;Lkotlin/coroutines/Continuation;)V

    .line 255
    .line 256
    .line 257
    invoke-static {v7, p0, p1}, LO/n1;->g(LNj/G;LNj/r0;Loi/p;)LNj/J0;

    .line 258
    .line 259
    .line 260
    iget-wide p0, v1, Li1/x;->c:J

    .line 261
    .line 262
    new-instance v0, LU0/c;

    .line 263
    .line 264
    invoke-direct {v0, p0, p1}, LU0/c;-><init>(J)V

    .line 265
    .line 266
    .line 267
    invoke-interface {v3, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    goto/16 :goto_d

    .line 271
    .line 272
    :cond_8
    invoke-virtual {p1}, Li1/x;->a()V

    .line 273
    .line 274
    .line 275
    new-instance p1, LO/q1$a$g;

    .line 276
    .line 277
    invoke-direct {p1, v4, v0}, LO/q1$a$g;-><init>(LO/H0;Lkotlin/coroutines/Continuation;)V

    .line 278
    .line 279
    .line 280
    invoke-static {v7, p0, p1}, LO/n1;->g(LNj/G;LNj/r0;Loi/p;)LNj/J0;

    .line 281
    .line 282
    .line 283
    throw v0

    .line 284
    :cond_9
    new-instance p0, Lai/n;

    .line 285
    .line 286
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 287
    .line 288
    .line 289
    throw p0

    .line 290
    :pswitch_4
    iget-object p0, p0, LO/q1$a;->e:Ljava/lang/Object;

    .line 291
    .line 292
    check-cast p0, LNj/r0;

    .line 293
    .line 294
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    goto/16 :goto_9

    .line 298
    .line 299
    :pswitch_5
    iget-object v2, p0, LO/q1$a;->b:Ljava/lang/Object;

    .line 300
    .line 301
    check-cast v2, LNj/r0;

    .line 302
    .line 303
    iget-object v5, p0, LO/q1$a;->a:Ljava/lang/Object;

    .line 304
    .line 305
    check-cast v5, Li1/x;

    .line 306
    .line 307
    iget-object v6, p0, LO/q1$a;->e:Ljava/lang/Object;

    .line 308
    .line 309
    check-cast v6, Li1/c;

    .line 310
    .line 311
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    goto/16 :goto_7

    .line 315
    .line 316
    :pswitch_6
    iget-object v1, p0, LO/q1$a;->a:Ljava/lang/Object;

    .line 317
    .line 318
    check-cast v1, LNj/r0;

    .line 319
    .line 320
    iget-object p0, p0, LO/q1$a;->e:Ljava/lang/Object;

    .line 321
    .line 322
    check-cast p0, Li1/c;

    .line 323
    .line 324
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    goto :goto_6

    .line 328
    :pswitch_7
    iget-object v2, p0, LO/q1$a;->e:Ljava/lang/Object;

    .line 329
    .line 330
    check-cast v2, Li1/c;

    .line 331
    .line 332
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    goto :goto_5

    .line 336
    :pswitch_8
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    iget-object p1, p0, LO/q1$a;->e:Ljava/lang/Object;

    .line 340
    .line 341
    check-cast p1, Li1/c;

    .line 342
    .line 343
    iput-object p1, p0, LO/q1$a;->e:Ljava/lang/Object;

    .line 344
    .line 345
    iput v6, p0, LO/q1$a;->d:I

    .line 346
    .line 347
    invoke-static {p1, v0, p0, v5}, LO/n1;->c(Li1/c;Li1/p;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    move-result-object v2

    .line 351
    if-ne v2, v1, :cond_a

    .line 352
    .line 353
    goto/16 :goto_8

    .line 354
    .line 355
    :cond_a
    move-object v13, v2

    .line 356
    move-object v2, p1

    .line 357
    move-object p1, v13

    .line 358
    :goto_5
    check-cast p1, Li1/x;

    .line 359
    .line 360
    invoke-virtual {p1}, Li1/x;->a()V

    .line 361
    .line 362
    .line 363
    sget-object v10, LO/n1;->a:LO/n1$a;

    .line 364
    .line 365
    sget-object v10, LNj/I;->UNDISPATCHED:LNj/I;

    .line 366
    .line 367
    new-instance v11, LO/q1$a$i;

    .line 368
    .line 369
    invoke-direct {v11, v4, v0}, LO/q1$a$i;-><init>(LO/H0;Lkotlin/coroutines/Continuation;)V

    .line 370
    .line 371
    .line 372
    invoke-static {v7, v0, v10, v11, v6}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 373
    .line 374
    .line 375
    move-result-object v6

    .line 376
    sget-object v10, LO/n1;->a:LO/n1$a;

    .line 377
    .line 378
    if-eq v8, v10, :cond_b

    .line 379
    .line 380
    new-instance v10, LO/q1$a$a;

    .line 381
    .line 382
    invoke-direct {v10, v8, v4, p1, v0}, LO/q1$a$a;-><init>(Loi/q;LO/H0;Li1/x;Lkotlin/coroutines/Continuation;)V

    .line 383
    .line 384
    .line 385
    invoke-static {v7, v6, v10}, LO/n1;->g(LNj/G;LNj/r0;Loi/p;)LNj/J0;

    .line 386
    .line 387
    .line 388
    :cond_b
    if-nez v9, :cond_d

    .line 389
    .line 390
    iput-object v2, p0, LO/q1$a;->e:Ljava/lang/Object;

    .line 391
    .line 392
    iput-object v6, p0, LO/q1$a;->a:Ljava/lang/Object;

    .line 393
    .line 394
    const/4 p1, 0x2

    .line 395
    iput p1, p0, LO/q1$a;->d:I

    .line 396
    .line 397
    sget-object p1, Li1/p;->Main:Li1/p;

    .line 398
    .line 399
    invoke-static {v2, p1, p0}, LO/n1;->i(Li1/c;Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object p1

    .line 403
    if-ne p1, v1, :cond_c

    .line 404
    .line 405
    goto :goto_8

    .line 406
    :cond_c
    move-object v1, v6

    .line 407
    :goto_6
    check-cast p1, Li1/x;

    .line 408
    .line 409
    goto :goto_b

    .line 410
    :cond_d
    iput-object v2, p0, LO/q1$a;->e:Ljava/lang/Object;

    .line 411
    .line 412
    iput-object p1, p0, LO/q1$a;->a:Ljava/lang/Object;

    .line 413
    .line 414
    iput-object v6, p0, LO/q1$a;->b:Ljava/lang/Object;

    .line 415
    .line 416
    iput v5, p0, LO/q1$a;->d:I

    .line 417
    .line 418
    sget-object v5, Li1/p;->Main:Li1/p;

    .line 419
    .line 420
    invoke-static {v2, v5, p0}, LO/n1;->h(Li1/c;Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object v5

    .line 424
    if-ne v5, v1, :cond_e

    .line 425
    .line 426
    goto :goto_8

    .line 427
    :cond_e
    move-object v13, v5

    .line 428
    move-object v5, p1

    .line 429
    move-object p1, v13

    .line 430
    move-object v13, v6

    .line 431
    move-object v6, v2

    .line 432
    move-object v2, v13

    .line 433
    :goto_7
    check-cast p1, LO/l0;

    .line 434
    .line 435
    sget-object v8, LO/l0$c;->a:LO/l0$c;

    .line 436
    .line 437
    invoke-static {p1, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    move-result v8

    .line 441
    if-eqz v8, :cond_10

    .line 442
    .line 443
    iget-wide v10, v5, Li1/x;->c:J

    .line 444
    .line 445
    new-instance p1, LU0/c;

    .line 446
    .line 447
    invoke-direct {p1, v10, v11}, LU0/c;-><init>(J)V

    .line 448
    .line 449
    .line 450
    invoke-interface {v9, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    iput-object v2, p0, LO/q1$a;->e:Ljava/lang/Object;

    .line 454
    .line 455
    iput-object v0, p0, LO/q1$a;->a:Ljava/lang/Object;

    .line 456
    .line 457
    iput-object v0, p0, LO/q1$a;->b:Ljava/lang/Object;

    .line 458
    .line 459
    const/4 p1, 0x4

    .line 460
    iput p1, p0, LO/q1$a;->d:I

    .line 461
    .line 462
    invoke-static {v6, p0}, LO/n1;->a(Li1/c;Lgi/a;)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object p0

    .line 466
    if-ne p0, v1, :cond_f

    .line 467
    .line 468
    :goto_8
    return-object v1

    .line 469
    :cond_f
    move-object p0, v2

    .line 470
    :goto_9
    new-instance p1, LO/q1$a$b;

    .line 471
    .line 472
    invoke-direct {p1, v4, v0}, LO/q1$a$b;-><init>(LO/H0;Lkotlin/coroutines/Continuation;)V

    .line 473
    .line 474
    .line 475
    invoke-static {v7, p0, p1}, LO/n1;->g(LNj/G;LNj/r0;Loi/p;)LNj/J0;

    .line 476
    .line 477
    .line 478
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 479
    .line 480
    return-object p0

    .line 481
    :cond_10
    instance-of p0, p1, LO/l0$b;

    .line 482
    .line 483
    if-eqz p0, :cond_11

    .line 484
    .line 485
    check-cast p1, LO/l0$b;

    .line 486
    .line 487
    iget-object p0, p1, LO/l0$b;->a:Li1/x;

    .line 488
    .line 489
    move-object p1, p0

    .line 490
    goto :goto_a

    .line 491
    :cond_11
    instance-of p0, p1, LO/l0$a;

    .line 492
    .line 493
    if-eqz p0, :cond_14

    .line 494
    .line 495
    move-object p1, v0

    .line 496
    :goto_a
    move-object v1, v2

    .line 497
    :goto_b
    if-nez p1, :cond_12

    .line 498
    .line 499
    new-instance p0, LO/q1$a$c;

    .line 500
    .line 501
    invoke-direct {p0, v4, v0}, LO/q1$a$c;-><init>(LO/H0;Lkotlin/coroutines/Continuation;)V

    .line 502
    .line 503
    .line 504
    invoke-static {v7, v1, p0}, LO/n1;->g(LNj/G;LNj/r0;Loi/p;)LNj/J0;

    .line 505
    .line 506
    .line 507
    goto :goto_c

    .line 508
    :cond_12
    invoke-virtual {p1}, Li1/x;->a()V

    .line 509
    .line 510
    .line 511
    new-instance p0, LO/q1$a$d;

    .line 512
    .line 513
    invoke-direct {p0, v4, v0}, LO/q1$a$d;-><init>(LO/H0;Lkotlin/coroutines/Continuation;)V

    .line 514
    .line 515
    .line 516
    invoke-static {v7, v1, p0}, LO/n1;->g(LNj/G;LNj/r0;Loi/p;)LNj/J0;

    .line 517
    .line 518
    .line 519
    :goto_c
    if-eqz p1, :cond_13

    .line 520
    .line 521
    new-instance p0, LU0/c;

    .line 522
    .line 523
    iget-wide v0, p1, Li1/x;->c:J

    .line 524
    .line 525
    invoke-direct {p0, v0, v1}, LU0/c;-><init>(J)V

    .line 526
    .line 527
    .line 528
    invoke-interface {v3, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 529
    .line 530
    .line 531
    :cond_13
    :goto_d
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 532
    .line 533
    return-object p0

    .line 534
    :cond_14
    new-instance p0, Lai/n;

    .line 535
    .line 536
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 537
    .line 538
    .line 539
    throw p0

    .line 540
    nop

    .line 541
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
