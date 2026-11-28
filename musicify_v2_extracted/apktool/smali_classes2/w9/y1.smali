.class public final Lw9/y1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getUnsubscribedUpsellMarketingItems$apiCall$1"
    f = "MediaApiImpl.kt"
    l = {
        0x523,
        0x530,
        0x52e,
        0x538,
        0x535
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:Lx9/P0;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/String;

.field public e:I

.field public final synthetic f:Lw9/Q;

.field public final synthetic g:Ljava/util/LinkedHashMap;


# direct methods
.method public constructor <init>(Lw9/Q;Ljava/util/LinkedHashMap;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw9/y1;->f:Lw9/Q;

    .line 2
    .line 3
    iput-object p2, p0, Lw9/y1;->g:Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lw9/y1;

    .line 2
    .line 3
    iget-object v1, p0, Lw9/y1;->g:Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    iget-object p0, p0, Lw9/y1;->f:Lw9/Q;

    .line 6
    .line 7
    invoke-direct {v0, p0, v1, p1}, Lw9/y1;-><init>(Lw9/Q;Ljava/util/LinkedHashMap;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw9/y1;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/y1;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lw9/y1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lw9/y1;->e:I

    .line 4
    .line 5
    iget-object v6, p0, Lw9/y1;->g:Ljava/util/LinkedHashMap;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x5

    .line 9
    const/4 v4, 0x4

    .line 10
    const/4 v5, 0x3

    .line 11
    const/4 v7, 0x1

    .line 12
    const/4 v8, 0x2

    .line 13
    iget-object v9, p0, Lw9/y1;->f:Lw9/Q;

    .line 14
    .line 15
    const/4 v10, 0x0

    .line 16
    if-eqz v1, :cond_5

    .line 17
    .line 18
    if-eq v1, v7, :cond_4

    .line 19
    .line 20
    if-eq v1, v8, :cond_3

    .line 21
    .line 22
    if-eq v1, v5, :cond_2

    .line 23
    .line 24
    if-eq v1, v4, :cond_1

    .line 25
    .line 26
    if-ne v1, v3, :cond_0

    .line 27
    .line 28
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto/16 :goto_8

    .line 32
    .line 33
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 36
    .line 37
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p0

    .line 41
    :cond_1
    iget-object v1, p0, Lw9/y1;->d:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v2, p0, Lw9/y1;->c:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v2, Ljava/lang/Long;

    .line 46
    .line 47
    iget-object v4, p0, Lw9/y1;->b:Lx9/P0;

    .line 48
    .line 49
    iget-object v5, p0, Lw9/y1;->a:Ljava/lang/String;

    .line 50
    .line 51
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    move-object v7, p0

    .line 55
    move-object p0, v4

    .line 56
    :goto_0
    move-object v4, v1

    .line 57
    goto/16 :goto_6

    .line 58
    .line 59
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_5

    .line 63
    .line 64
    :cond_3
    iget-object v1, p0, Lw9/y1;->c:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v1, Ljava/lang/String;

    .line 67
    .line 68
    iget-object v2, p0, Lw9/y1;->b:Lx9/P0;

    .line 69
    .line 70
    iget-object v3, p0, Lw9/y1;->a:Ljava/lang/String;

    .line 71
    .line 72
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    move-object v13, v3

    .line 76
    move-object v3, v1

    .line 77
    move v1, v5

    .line 78
    move-object v5, v13

    .line 79
    goto/16 :goto_4

    .line 80
    .line 81
    :cond_4
    iget-object v1, p0, Lw9/y1;->a:Ljava/lang/String;

    .line 82
    .line 83
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    goto/16 :goto_2

    .line 87
    .line 88
    :cond_5
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    if-eqz p1, :cond_6

    .line 104
    .line 105
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getUnsubscribedUpsellMarketingBaseUrl()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    if-nez p1, :cond_7

    .line 110
    .line 111
    :cond_6
    const-string p1, "amp-api.music.apple.com"

    .line 112
    .line 113
    :cond_7
    new-instance v1, Landroid/net/Uri$Builder;

    .line 114
    .line 115
    invoke-direct {v1}, Landroid/net/Uri$Builder;-><init>()V

    .line 116
    .line 117
    .line 118
    const-string v11, "https"

    .line 119
    .line 120
    invoke-virtual {v1, v11}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v1, p1}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    const-string v1, "toString(...)"

    .line 137
    .line 138
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    const-string v11, "buildUpon(...)"

    .line 150
    .line 151
    invoke-static {p1, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 155
    .line 156
    .line 157
    move-result-object v11

    .line 158
    if-eqz v11, :cond_8

    .line 159
    .line 160
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/BagConfig;->getUnsubscribedUpsellMarketingUrl()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v11

    .line 164
    goto :goto_1

    .line 165
    :cond_8
    move-object v11, v10

    .line 166
    :goto_1
    if-eqz v11, :cond_a

    .line 167
    .line 168
    const-string v12, "/"

    .line 169
    .line 170
    invoke-static {v11, v12, v2}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 171
    .line 172
    .line 173
    move-result v12

    .line 174
    if-eqz v12, :cond_9

    .line 175
    .line 176
    invoke-static {v7, v11}, LGj/B;->m0(ILjava/lang/String;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v11

    .line 180
    :cond_9
    invoke-virtual {p1, v11}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 181
    .line 182
    .line 183
    :cond_a
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    iput-object p1, p0, Lw9/y1;->a:Ljava/lang/String;

    .line 191
    .line 192
    iput v7, p0, Lw9/y1;->e:I

    .line 193
    .line 194
    invoke-virtual {v9, p0}, Lw9/Q;->f0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    if-ne v1, v0, :cond_b

    .line 199
    .line 200
    goto/16 :goto_7

    .line 201
    .line 202
    :cond_b
    move-object v13, v1

    .line 203
    move-object v1, p1

    .line 204
    move-object p1, v13

    .line 205
    :goto_2
    check-cast p1, Ljava/lang/String;

    .line 206
    .line 207
    if-eqz p1, :cond_c

    .line 208
    .line 209
    const-string v7, "{cc}"

    .line 210
    .line 211
    invoke-static {v1, v7, v2}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    if-eqz v2, :cond_c

    .line 216
    .line 217
    invoke-static {v1, v7, p1}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    goto :goto_3

    .line 222
    :cond_c
    move-object p1, v1

    .line 223
    :goto_3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    if-nez v1, :cond_d

    .line 228
    .line 229
    goto/16 :goto_9

    .line 230
    .line 231
    :cond_d
    sget-object v1, Lw9/Q;->x:Lgk/r;

    .line 232
    .line 233
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    invoke-static {}, Lw9/Q;->v0()J

    .line 237
    .line 238
    .line 239
    move-result-wide v1

    .line 240
    const-wide/16 v11, 0x0

    .line 241
    .line 242
    cmp-long v1, v1, v11

    .line 243
    .line 244
    if-nez v1, :cond_10

    .line 245
    .line 246
    iget-object v2, v9, Lw9/Q;->e:Lx9/P0;

    .line 247
    .line 248
    if-eqz v2, :cond_13

    .line 249
    .line 250
    invoke-virtual {v9}, Lw9/Q;->E0()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    iput-object p1, p0, Lw9/y1;->a:Ljava/lang/String;

    .line 255
    .line 256
    iput-object v2, p0, Lw9/y1;->b:Lx9/P0;

    .line 257
    .line 258
    iput-object v1, p0, Lw9/y1;->c:Ljava/lang/Object;

    .line 259
    .line 260
    iput v8, p0, Lw9/y1;->e:I

    .line 261
    .line 262
    invoke-virtual {v9, p0}, Lw9/Q;->w0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v3

    .line 266
    if-ne v3, v0, :cond_e

    .line 267
    .line 268
    goto/16 :goto_7

    .line 269
    .line 270
    :cond_e
    move v13, v5

    .line 271
    move-object v5, p1

    .line 272
    move-object p1, v3

    .line 273
    move-object v3, v1

    .line 274
    move v1, v13

    .line 275
    :goto_4
    move-object v4, p1

    .line 276
    check-cast v4, Ljava/lang/String;

    .line 277
    .line 278
    iput-object v10, p0, Lw9/y1;->a:Ljava/lang/String;

    .line 279
    .line 280
    iput-object v10, p0, Lw9/y1;->b:Lx9/P0;

    .line 281
    .line 282
    iput-object v10, p0, Lw9/y1;->c:Ljava/lang/Object;

    .line 283
    .line 284
    iput v1, p0, Lw9/y1;->e:I

    .line 285
    .line 286
    move-object v7, p0

    .line 287
    invoke-interface/range {v2 .. v7}, Ly9/i;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object p1

    .line 291
    if-ne p1, v0, :cond_f

    .line 292
    .line 293
    goto :goto_7

    .line 294
    :cond_f
    :goto_5
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;

    .line 295
    .line 296
    return-object p1

    .line 297
    :cond_10
    move-object v7, p0

    .line 298
    iget-object p0, v9, Lw9/Q;->e:Lx9/P0;

    .line 299
    .line 300
    if-eqz p0, :cond_13

    .line 301
    .line 302
    invoke-static {}, Lw9/Q;->v0()J

    .line 303
    .line 304
    .line 305
    move-result-wide v1

    .line 306
    new-instance v5, Ljava/lang/Long;

    .line 307
    .line 308
    invoke-direct {v5, v1, v2}, Ljava/lang/Long;-><init>(J)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v9}, Lw9/Q;->E0()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v1

    .line 315
    iput-object p1, v7, Lw9/y1;->a:Ljava/lang/String;

    .line 316
    .line 317
    iput-object p0, v7, Lw9/y1;->b:Lx9/P0;

    .line 318
    .line 319
    iput-object v5, v7, Lw9/y1;->c:Ljava/lang/Object;

    .line 320
    .line 321
    iput-object v1, v7, Lw9/y1;->d:Ljava/lang/String;

    .line 322
    .line 323
    iput v4, v7, Lw9/y1;->e:I

    .line 324
    .line 325
    invoke-virtual {v9, v7}, Lw9/Q;->w0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    if-ne v2, v0, :cond_11

    .line 330
    .line 331
    goto :goto_7

    .line 332
    :cond_11
    move-object v4, v5

    .line 333
    move-object v5, p1

    .line 334
    move-object p1, v2

    .line 335
    move-object v2, v4

    .line 336
    goto/16 :goto_0

    .line 337
    .line 338
    :goto_6
    check-cast p1, Ljava/lang/String;

    .line 339
    .line 340
    iput-object v10, v7, Lw9/y1;->a:Ljava/lang/String;

    .line 341
    .line 342
    iput-object v10, v7, Lw9/y1;->b:Lx9/P0;

    .line 343
    .line 344
    iput-object v10, v7, Lw9/y1;->c:Ljava/lang/Object;

    .line 345
    .line 346
    iput-object v10, v7, Lw9/y1;->d:Ljava/lang/String;

    .line 347
    .line 348
    iput v3, v7, Lw9/y1;->e:I

    .line 349
    .line 350
    move-object v3, v2

    .line 351
    move-object v8, v7

    .line 352
    move-object v2, p0

    .line 353
    move-object v7, v6

    .line 354
    move-object v6, v5

    .line 355
    move-object v5, p1

    .line 356
    invoke-interface/range {v2 .. v8}, Ly9/i;->l(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object p1

    .line 360
    if-ne p1, v0, :cond_12

    .line 361
    .line 362
    :goto_7
    return-object v0

    .line 363
    :cond_12
    :goto_8
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;

    .line 364
    .line 365
    return-object p1

    .line 366
    :cond_13
    :goto_9
    return-object v10
.end method
