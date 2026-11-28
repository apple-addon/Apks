.class public final LO/L;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
    c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2"
    f = "DragGestureDetector.kt"
    l = {
        0x402,
        0x418
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:Li1/o;

.field public b:I

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lkotlin/jvm/internal/B;

.field public final synthetic f:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Li1/x;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Li1/x;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/B;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/B;",
            "Lkotlin/jvm/internal/F<",
            "Li1/x;",
            ">;",
            "Lkotlin/jvm/internal/F<",
            "Li1/x;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO/L;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO/L;->e:Lkotlin/jvm/internal/B;

    .line 2
    .line 3
    iput-object p2, p0, LO/L;->f:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    iput-object p3, p0, LO/L;->g:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, LO/L;

    .line 2
    .line 3
    iget-object v1, p0, LO/L;->f:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    iget-object v2, p0, LO/L;->g:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    iget-object p0, p0, LO/L;->e:Lkotlin/jvm/internal/B;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, LO/L;-><init>(Lkotlin/jvm/internal/B;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, LO/L;->d:Ljava/lang/Object;

    .line 13
    .line 14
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
    invoke-virtual {p0, p1, p2}, LO/L;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO/L;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LO/L;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, LO/L;->c:I

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x2

    .line 10
    if-eqz v2, :cond_2

    .line 11
    .line 12
    if-eq v2, v3, :cond_1

    .line 13
    .line 14
    if-ne v2, v5, :cond_0

    .line 15
    .line 16
    iget v2, v0, LO/L;->b:I

    .line 17
    .line 18
    iget-object v7, v0, LO/L;->a:Li1/o;

    .line 19
    .line 20
    iget-object v8, v0, LO/L;->d:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v8, Li1/c;

    .line 23
    .line 24
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    move-object/from16 v6, p1

    .line 28
    .line 29
    goto/16 :goto_8

    .line 30
    .line 31
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 32
    .line 33
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 34
    .line 35
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v0

    .line 39
    :cond_1
    iget v2, v0, LO/L;->b:I

    .line 40
    .line 41
    iget-object v7, v0, LO/L;->d:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v7, Li1/c;

    .line 44
    .line 45
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    move-object/from16 v8, p1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object v2, v0, LO/L;->d:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v2, Li1/c;

    .line 57
    .line 58
    move-object v7, v2

    .line 59
    const/4 v2, 0x0

    .line 60
    :goto_0
    if-nez v2, :cond_13

    .line 61
    .line 62
    sget-object v8, Li1/p;->Main:Li1/p;

    .line 63
    .line 64
    iput-object v7, v0, LO/L;->d:Ljava/lang/Object;

    .line 65
    .line 66
    iput-object v4, v0, LO/L;->a:Li1/o;

    .line 67
    .line 68
    iput v2, v0, LO/L;->b:I

    .line 69
    .line 70
    iput v3, v0, LO/L;->c:I

    .line 71
    .line 72
    invoke-interface {v7, v8, v0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    if-ne v8, v1, :cond_3

    .line 77
    .line 78
    goto/16 :goto_7

    .line 79
    .line 80
    :cond_3
    :goto_1
    check-cast v8, Li1/o;

    .line 81
    .line 82
    iget-object v9, v8, Li1/o;->a:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v10, v9

    .line 85
    check-cast v10, Ljava/util/Collection;

    .line 86
    .line 87
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    .line 88
    .line 89
    .line 90
    move-result v10

    .line 91
    const/4 v11, 0x0

    .line 92
    :goto_2
    if-ge v11, v10, :cond_5

    .line 93
    .line 94
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v12

    .line 98
    check-cast v12, Li1/x;

    .line 99
    .line 100
    invoke-static {v12}, LOc/c;->g(Li1/x;)Z

    .line 101
    .line 102
    .line 103
    move-result v12

    .line 104
    if-nez v12, :cond_4

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_4
    add-int/lit8 v11, v11, 0x1

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_5
    move v2, v3

    .line 111
    :goto_3
    iget-object v9, v8, Li1/o;->a:Ljava/lang/Object;

    .line 112
    .line 113
    move-object v10, v9

    .line 114
    check-cast v10, Ljava/util/Collection;

    .line 115
    .line 116
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    .line 117
    .line 118
    .line 119
    move-result v10

    .line 120
    const/4 v11, 0x0

    .line 121
    :goto_4
    if-ge v11, v10, :cond_8

    .line 122
    .line 123
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v12

    .line 127
    check-cast v12, Li1/x;

    .line 128
    .line 129
    invoke-virtual {v12}, Li1/x;->b()Z

    .line 130
    .line 131
    .line 132
    move-result v13

    .line 133
    if-nez v13, :cond_7

    .line 134
    .line 135
    invoke-interface {v7}, Li1/c;->a()J

    .line 136
    .line 137
    .line 138
    move-result-wide v13

    .line 139
    move-object/from16 p1, v7

    .line 140
    .line 141
    invoke-interface/range {p1 .. p1}, Li1/c;->s0()J

    .line 142
    .line 143
    .line 144
    move-result-wide v6

    .line 145
    invoke-static {v12, v13, v14, v6, v7}, LOc/c;->k(Li1/x;JJ)Z

    .line 146
    .line 147
    .line 148
    move-result v6

    .line 149
    if-eqz v6, :cond_6

    .line 150
    .line 151
    goto :goto_5

    .line 152
    :cond_6
    add-int/lit8 v11, v11, 0x1

    .line 153
    .line 154
    move-object/from16 v7, p1

    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_7
    move-object/from16 p1, v7

    .line 158
    .line 159
    :goto_5
    move v2, v3

    .line 160
    goto :goto_6

    .line 161
    :cond_8
    move-object/from16 p1, v7

    .line 162
    .line 163
    :goto_6
    iget v6, v8, Li1/o;->c:I

    .line 164
    .line 165
    if-ne v6, v5, :cond_9

    .line 166
    .line 167
    iget-object v2, v0, LO/L;->e:Lkotlin/jvm/internal/B;

    .line 168
    .line 169
    iput-boolean v3, v2, Lkotlin/jvm/internal/B;->a:Z

    .line 170
    .line 171
    move v2, v3

    .line 172
    :cond_9
    sget-object v6, Li1/p;->Final:Li1/p;

    .line 173
    .line 174
    move-object/from16 v7, p1

    .line 175
    .line 176
    iput-object v7, v0, LO/L;->d:Ljava/lang/Object;

    .line 177
    .line 178
    iput-object v8, v0, LO/L;->a:Li1/o;

    .line 179
    .line 180
    iput v2, v0, LO/L;->b:I

    .line 181
    .line 182
    iput v5, v0, LO/L;->c:I

    .line 183
    .line 184
    invoke-interface {v7, v6, v0}, Li1/c;->H1(Li1/p;Lgi/a;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    if-ne v6, v1, :cond_a

    .line 189
    .line 190
    :goto_7
    return-object v1

    .line 191
    :cond_a
    move-object v15, v8

    .line 192
    move-object v8, v7

    .line 193
    move-object v7, v15

    .line 194
    :goto_8
    check-cast v6, Li1/o;

    .line 195
    .line 196
    iget-object v6, v6, Li1/o;->a:Ljava/lang/Object;

    .line 197
    .line 198
    move-object v9, v6

    .line 199
    check-cast v9, Ljava/util/Collection;

    .line 200
    .line 201
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 202
    .line 203
    .line 204
    move-result v9

    .line 205
    const/4 v10, 0x0

    .line 206
    :goto_9
    if-ge v10, v9, :cond_c

    .line 207
    .line 208
    invoke-interface {v6, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v11

    .line 212
    check-cast v11, Li1/x;

    .line 213
    .line 214
    invoke-virtual {v11}, Li1/x;->b()Z

    .line 215
    .line 216
    .line 217
    move-result v11

    .line 218
    if-eqz v11, :cond_b

    .line 219
    .line 220
    move v2, v3

    .line 221
    goto :goto_a

    .line 222
    :cond_b
    add-int/lit8 v10, v10, 0x1

    .line 223
    .line 224
    goto :goto_9

    .line 225
    :cond_c
    :goto_a
    iget-object v6, v0, LO/L;->f:Lkotlin/jvm/internal/F;

    .line 226
    .line 227
    iget-object v9, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 228
    .line 229
    check-cast v9, Li1/x;

    .line 230
    .line 231
    iget-wide v9, v9, Li1/x;->a:J

    .line 232
    .line 233
    invoke-static {v7, v9, v10}, LO/S;->h(Li1/o;J)Z

    .line 234
    .line 235
    .line 236
    move-result v9

    .line 237
    iget-object v10, v0, LO/L;->g:Lkotlin/jvm/internal/F;

    .line 238
    .line 239
    iget-object v7, v7, Li1/o;->a:Ljava/lang/Object;

    .line 240
    .line 241
    if-eqz v9, :cond_10

    .line 242
    .line 243
    move-object v9, v7

    .line 244
    check-cast v9, Ljava/util/Collection;

    .line 245
    .line 246
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 247
    .line 248
    .line 249
    move-result v9

    .line 250
    const/4 v11, 0x0

    .line 251
    :goto_b
    if-ge v11, v9, :cond_e

    .line 252
    .line 253
    invoke-interface {v7, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v12

    .line 257
    move-object v13, v12

    .line 258
    check-cast v13, Li1/x;

    .line 259
    .line 260
    iget-boolean v13, v13, Li1/x;->d:Z

    .line 261
    .line 262
    if-eqz v13, :cond_d

    .line 263
    .line 264
    goto :goto_c

    .line 265
    :cond_d
    add-int/lit8 v11, v11, 0x1

    .line 266
    .line 267
    goto :goto_b

    .line 268
    :cond_e
    move-object v12, v4

    .line 269
    :goto_c
    check-cast v12, Li1/x;

    .line 270
    .line 271
    if-eqz v12, :cond_f

    .line 272
    .line 273
    iput-object v12, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 274
    .line 275
    iput-object v12, v10, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 276
    .line 277
    goto :goto_f

    .line 278
    :cond_f
    move v2, v3

    .line 279
    move-object v7, v8

    .line 280
    goto/16 :goto_0

    .line 281
    .line 282
    :cond_10
    move-object v9, v7

    .line 283
    check-cast v9, Ljava/util/Collection;

    .line 284
    .line 285
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 286
    .line 287
    .line 288
    move-result v9

    .line 289
    const/4 v11, 0x0

    .line 290
    :goto_d
    if-ge v11, v9, :cond_12

    .line 291
    .line 292
    invoke-interface {v7, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v12

    .line 296
    move-object v13, v12

    .line 297
    check-cast v13, Li1/x;

    .line 298
    .line 299
    iget-wide v13, v13, Li1/x;->a:J

    .line 300
    .line 301
    iget-object v3, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 302
    .line 303
    check-cast v3, Li1/x;

    .line 304
    .line 305
    iget-wide v4, v3, Li1/x;->a:J

    .line 306
    .line 307
    invoke-static {v13, v14, v4, v5}, Li1/w;->a(JJ)Z

    .line 308
    .line 309
    .line 310
    move-result v3

    .line 311
    if-eqz v3, :cond_11

    .line 312
    .line 313
    goto :goto_e

    .line 314
    :cond_11
    add-int/lit8 v11, v11, 0x1

    .line 315
    .line 316
    const/4 v3, 0x1

    .line 317
    const/4 v4, 0x0

    .line 318
    const/4 v5, 0x2

    .line 319
    goto :goto_d

    .line 320
    :cond_12
    const/4 v12, 0x0

    .line 321
    :goto_e
    iput-object v12, v10, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 322
    .line 323
    :goto_f
    move-object v7, v8

    .line 324
    const/4 v3, 0x1

    .line 325
    const/4 v4, 0x0

    .line 326
    const/4 v5, 0x2

    .line 327
    goto/16 :goto_0

    .line 328
    .line 329
    :cond_13
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 330
    .line 331
    return-object v0
.end method
