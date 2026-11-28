.class public final Lz0/k;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/h;",
        "Loi/p<",
        "LFj/k<",
        "-",
        "Ljava/lang/String;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.runtime.ComposePausableCompositionException$operationsSequence$1"
    f = "PausableComposition.kt"
    l = {
        0x243
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lz0/l;


# direct methods
.method public constructor <init>(Lz0/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/l;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lz0/k;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lz0/k;->f:Lz0/l;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance v0, Lz0/k;

    .line 2
    .line 3
    iget-object p0, p0, Lz0/k;->f:Lz0/l;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lz0/k;-><init>(Lz0/l;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lz0/k;->e:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LFj/k;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lz0/k;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lz0/k;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lz0/k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lz0/k;->d:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget v1, p0, Lz0/k;->c:I

    .line 11
    .line 12
    iget v3, p0, Lz0/k;->b:I

    .line 13
    .line 14
    iget v4, p0, Lz0/k;->a:I

    .line 15
    .line 16
    iget-object v5, p0, Lz0/k;->e:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v5, LFj/k;

    .line 19
    .line 20
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    move p1, v3

    .line 24
    move v3, v1

    .line 25
    move v1, v4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 30
    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0

    .line 35
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lz0/k;->e:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, LFj/k;

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    move-object v5, p1

    .line 44
    move p1, v1

    .line 45
    move v3, p1

    .line 46
    :goto_0
    iget-object v4, p0, Lz0/k;->f:Lz0/l;

    .line 47
    .line 48
    iget v6, v4, Lz0/l;->d:I

    .line 49
    .line 50
    add-int/lit8 v6, v6, 0xa

    .line 51
    .line 52
    iget-object v7, v4, Lz0/l;->c:LF/i;

    .line 53
    .line 54
    iget v8, v7, LF/i;->b:I

    .line 55
    .line 56
    invoke-static {v6, v8}, Ljava/lang/Math;->min(II)I

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    if-ge v1, v6, :cond_3

    .line 61
    .line 62
    add-int/lit8 v6, v1, 0x1

    .line 63
    .line 64
    invoke-virtual {v7, v1}, LF/i;->b(I)I

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    iget-object v9, v4, Lz0/l;->a:LF/P;

    .line 69
    .line 70
    const/16 v10, 0x20

    .line 71
    .line 72
    packed-switch v8, :pswitch_data_0

    .line 73
    .line 74
    .line 75
    const-string v4, "unknown op: "

    .line 76
    .line 77
    invoke-static {v8, v4}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    goto/16 :goto_2

    .line 82
    .line 83
    :pswitch_0
    const-string v4, "recompose pending"

    .line 84
    .line 85
    goto/16 :goto_2

    .line 86
    .line 87
    :pswitch_1
    new-instance v7, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    const-string v8, "reuse "

    .line 90
    .line 91
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    add-int/lit8 v8, v3, 0x1

    .line 95
    .line 96
    iget-object v4, v4, Lz0/l;->b:LF/H;

    .line 97
    .line 98
    invoke-virtual {v4, v3}, LF/P;->b(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    move v3, v8

    .line 110
    goto/16 :goto_2

    .line 111
    .line 112
    :pswitch_2
    invoke-virtual {v9, p1}, LF/P;->b(I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    const-string v7, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>"

    .line 117
    .line 118
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    const/4 v7, 0x2

    .line 122
    invoke-static {v7, v4}, Lkotlin/jvm/internal/J;->d(ILjava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    check-cast v4, Loi/p;

    .line 126
    .line 127
    add-int/lit8 p1, p1, 0x2

    .line 128
    .line 129
    new-instance v7, Ljava/lang/StringBuilder;

    .line 130
    .line 131
    const-string v8, "apply "

    .line 132
    .line 133
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    goto/16 :goto_2

    .line 144
    .line 145
    :pswitch_3
    add-int/lit8 v4, v1, 0x2

    .line 146
    .line 147
    invoke-virtual {v7, v6}, LF/i;->b(I)I

    .line 148
    .line 149
    .line 150
    move-result v6

    .line 151
    add-int/lit8 v7, p1, 0x1

    .line 152
    .line 153
    invoke-virtual {v9, p1}, LF/P;->b(I)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    new-instance v8, Ljava/lang/StringBuilder;

    .line 158
    .line 159
    const-string v9, "insertTopDown "

    .line 160
    .line 161
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v8, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    :goto_1
    move v6, v4

    .line 178
    move-object v4, p1

    .line 179
    move p1, v7

    .line 180
    goto/16 :goto_2

    .line 181
    .line 182
    :pswitch_4
    add-int/lit8 v4, v1, 0x2

    .line 183
    .line 184
    invoke-virtual {v7, v6}, LF/i;->b(I)I

    .line 185
    .line 186
    .line 187
    move-result v6

    .line 188
    add-int/lit8 v7, p1, 0x1

    .line 189
    .line 190
    invoke-virtual {v9, p1}, LF/P;->b(I)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    new-instance v8, Ljava/lang/StringBuilder;

    .line 195
    .line 196
    const-string v9, "insertBottomUp "

    .line 197
    .line 198
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v8, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    goto :goto_1

    .line 215
    :pswitch_5
    const-string v4, "clear"

    .line 216
    .line 217
    goto :goto_2

    .line 218
    :pswitch_6
    add-int/lit8 v4, v1, 0x2

    .line 219
    .line 220
    invoke-virtual {v7, v6}, LF/i;->b(I)I

    .line 221
    .line 222
    .line 223
    move-result v6

    .line 224
    add-int/lit8 v8, v1, 0x3

    .line 225
    .line 226
    invoke-virtual {v7, v4}, LF/i;->b(I)I

    .line 227
    .line 228
    .line 229
    move-result v4

    .line 230
    add-int/lit8 v9, v1, 0x4

    .line 231
    .line 232
    invoke-virtual {v7, v8}, LF/i;->b(I)I

    .line 233
    .line 234
    .line 235
    move-result v7

    .line 236
    new-instance v8, Ljava/lang/StringBuilder;

    .line 237
    .line 238
    const-string v11, "move "

    .line 239
    .line 240
    invoke-direct {v8, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 247
    .line 248
    .line 249
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v4

    .line 262
    move v6, v9

    .line 263
    goto :goto_2

    .line 264
    :pswitch_7
    add-int/lit8 v4, v1, 0x2

    .line 265
    .line 266
    invoke-virtual {v7, v6}, LF/i;->b(I)I

    .line 267
    .line 268
    .line 269
    move-result v6

    .line 270
    add-int/lit8 v8, v1, 0x3

    .line 271
    .line 272
    invoke-virtual {v7, v4}, LF/i;->b(I)I

    .line 273
    .line 274
    .line 275
    move-result v4

    .line 276
    new-instance v7, Ljava/lang/StringBuilder;

    .line 277
    .line 278
    const-string v9, "remove "

    .line 279
    .line 280
    invoke-direct {v7, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v4

    .line 296
    move v6, v8

    .line 297
    goto :goto_2

    .line 298
    :pswitch_8
    add-int/lit8 v4, p1, 0x1

    .line 299
    .line 300
    invoke-virtual {v9, p1}, LF/P;->b(I)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object p1

    .line 304
    const-string v7, "down "

    .line 305
    .line 306
    invoke-static {p1, v7}, LG4/A;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object p1

    .line 310
    move v12, v4

    .line 311
    move-object v4, p1

    .line 312
    move p1, v12

    .line 313
    goto :goto_2

    .line 314
    :pswitch_9
    const-string v4, "up"

    .line 315
    .line 316
    :goto_2
    new-instance v7, Ljava/lang/StringBuilder;

    .line 317
    .line 318
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    const-string v1, ": "

    .line 325
    .line 326
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    iput-object v5, p0, Lz0/k;->e:Ljava/lang/Object;

    .line 337
    .line 338
    iput v6, p0, Lz0/k;->a:I

    .line 339
    .line 340
    iput p1, p0, Lz0/k;->b:I

    .line 341
    .line 342
    iput v3, p0, Lz0/k;->c:I

    .line 343
    .line 344
    iput v2, p0, Lz0/k;->d:I

    .line 345
    .line 346
    invoke-virtual {v5, v1, p0}, LFj/k;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lfi/a;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    if-ne v1, v0, :cond_2

    .line 351
    .line 352
    return-object v0

    .line 353
    :cond_2
    move v1, v6

    .line 354
    goto/16 :goto_0

    .line 355
    .line 356
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 357
    .line 358
    return-object p0

    .line 359
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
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
