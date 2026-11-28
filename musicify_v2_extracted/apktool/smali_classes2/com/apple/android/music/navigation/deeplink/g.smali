.class public final Lcom/apple/android/music/navigation/deeplink/g;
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
    c = "com.apple.android.music.navigation.deeplink.DeepLinkHandler$handleUri$1"
    f = "DeepLinkHandler.kt"
    l = {
        0x39,
        0x45
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Z

.field public b:I

.field public final synthetic c:Landroid/net/Uri;

.field public final synthetic d:Landroidx/fragment/app/t;

.field public final synthetic e:Z

.field public final synthetic f:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Landroid/net/Uri;Landroidx/fragment/app/t;ZLandroid/os/Bundle;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Landroidx/fragment/app/t;",
            "Z",
            "Landroid/os/Bundle;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/navigation/deeplink/g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/navigation/deeplink/g;->c:Landroid/net/Uri;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/navigation/deeplink/g;->d:Landroidx/fragment/app/t;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/navigation/deeplink/g;->e:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/navigation/deeplink/g;->f:Landroid/os/Bundle;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lcom/apple/android/music/navigation/deeplink/g;

    .line 2
    .line 3
    iget-boolean v3, p0, Lcom/apple/android/music/navigation/deeplink/g;->e:Z

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/navigation/deeplink/g;->f:Landroid/os/Bundle;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/navigation/deeplink/g;->c:Landroid/net/Uri;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/navigation/deeplink/g;->d:Landroidx/fragment/app/t;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/navigation/deeplink/g;-><init>(Landroid/net/Uri;Landroidx/fragment/app/t;ZLandroid/os/Bundle;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/navigation/deeplink/g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/navigation/deeplink/g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/navigation/deeplink/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 5
    .line 6
    iget v3, v0, Lcom/apple/android/music/navigation/deeplink/g;->b:I

    .line 7
    .line 8
    iget-object v4, v0, Lcom/apple/android/music/navigation/deeplink/g;->d:Landroidx/fragment/app/t;

    .line 9
    .line 10
    const/4 v5, 0x2

    .line 11
    const-string v8, "adamId"

    .line 12
    .line 13
    const-string v9, "url"

    .line 14
    .line 15
    const-string v10, "true"

    .line 16
    .line 17
    const-string v12, "p"

    .line 18
    .line 19
    if-eqz v3, :cond_2

    .line 20
    .line 21
    if-eq v3, v1, :cond_1

    .line 22
    .line 23
    if-ne v3, v5, :cond_0

    .line 24
    .line 25
    iget-boolean v2, v0, Lcom/apple/android/music/navigation/deeplink/g;->a:Z

    .line 26
    .line 27
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    move-object/from16 v1, p1

    .line 31
    .line 32
    goto/16 :goto_c

    .line 33
    .line 34
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 37
    .line 38
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw v0

    .line 42
    :cond_1
    iget-boolean v3, v0, Lcom/apple/android/music/navigation/deeplink/g;->a:Z

    .line 43
    .line 44
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    move-object/from16 v1, p1

    .line 48
    .line 49
    move v14, v3

    .line 50
    goto/16 :goto_3

    .line 51
    .line 52
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    sget-object v3, Lcom/apple/android/music/navigation/deeplink/e;->a:Lcom/apple/android/music/navigation/deeplink/e;

    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    iget-object v13, v0, Lcom/apple/android/music/navigation/deeplink/g;->c:Landroid/net/Uri;

    .line 61
    .line 62
    invoke-virtual {v13}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v14

    .line 66
    const-string v15, "apple-music"

    .line 67
    .line 68
    invoke-static {v14, v15}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v14

    .line 72
    const-string v5, "apple-musics"

    .line 73
    .line 74
    if-nez v14, :cond_4

    .line 75
    .line 76
    invoke-virtual {v13}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v14

    .line 80
    invoke-static {v14, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v14

    .line 84
    if-eqz v14, :cond_3

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_3
    const/4 v14, 0x0

    .line 88
    goto :goto_1

    .line 89
    :cond_4
    :goto_0
    move v14, v1

    .line 90
    :goto_1
    invoke-virtual {v13}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    if-eqz v6, :cond_8

    .line 95
    .line 96
    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    .line 97
    .line 98
    .line 99
    move-result v11

    .line 100
    const v7, -0x7babdb3f

    .line 101
    .line 102
    .line 103
    const-string v1, "build(...)"

    .line 104
    .line 105
    if-eq v11, v7, :cond_6

    .line 106
    .line 107
    const v5, 0x2d8f19f2

    .line 108
    .line 109
    .line 110
    if-eq v11, v5, :cond_5

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_5
    invoke-virtual {v6, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    if-eqz v5, :cond_8

    .line 118
    .line 119
    invoke-virtual {v13}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    const-string v6, "http"

    .line 124
    .line 125
    invoke-virtual {v5, v6}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    invoke-virtual {v5}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 130
    .line 131
    .line 132
    move-result-object v13

    .line 133
    invoke-static {v13, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_6
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v5

    .line 141
    if-nez v5, :cond_7

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_7
    invoke-virtual {v13}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    const-string v6, "https"

    .line 149
    .line 150
    invoke-virtual {v5, v6}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    invoke-virtual {v5}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 155
    .line 156
    .line 157
    move-result-object v13

    .line 158
    invoke-static {v13, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    :cond_8
    :goto_2
    iput-boolean v14, v0, Lcom/apple/android/music/navigation/deeplink/g;->a:Z

    .line 162
    .line 163
    const/4 v1, 0x1

    .line 164
    iput v1, v0, Lcom/apple/android/music/navigation/deeplink/g;->b:I

    .line 165
    .line 166
    invoke-static {v3, v13, v4, v0}, Lcom/apple/android/music/navigation/deeplink/e;->b(Lcom/apple/android/music/navigation/deeplink/e;Landroid/net/Uri;Landroidx/fragment/app/t;Lgi/c;)Ljava/lang/Comparable;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    if-ne v1, v2, :cond_9

    .line 171
    .line 172
    goto/16 :goto_b

    .line 173
    .line 174
    :cond_9
    :goto_3
    check-cast v1, Landroid/net/Uri;

    .line 175
    .line 176
    if-nez v1, :cond_a

    .line 177
    .line 178
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 179
    .line 180
    return-object v0

    .line 181
    :cond_a
    sget-object v3, Lcom/apple/android/music/navigation/deeplink/e;->a:Lcom/apple/android/music/navigation/deeplink/e;

    .line 182
    .line 183
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 184
    .line 185
    .line 186
    invoke-static {v4}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 187
    .line 188
    .line 189
    move-result v5

    .line 190
    if-eqz v5, :cond_b

    .line 191
    .line 192
    invoke-virtual {v1, v12}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    const-string v6, "redeem"

    .line 197
    .line 198
    invoke-virtual {v6, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 199
    .line 200
    .line 201
    move-result v5

    .line 202
    if-eqz v5, :cond_b

    .line 203
    .line 204
    invoke-static {v1, v4}, Lcom/apple/android/music/navigation/deeplink/e;->d(Landroid/net/Uri;Landroidx/fragment/app/t;)V

    .line 205
    .line 206
    .line 207
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 208
    .line 209
    return-object v0

    .line 210
    :cond_b
    invoke-virtual {v1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v5

    .line 214
    const-string v6, "musicsdk"

    .line 215
    .line 216
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v5

    .line 220
    if-eqz v5, :cond_1c

    .line 221
    .line 222
    sget-object v2, Lcom/apple/android/music/navigation/deeplink/A;->a:Lcom/apple/android/music/navigation/deeplink/A;

    .line 223
    .line 224
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 225
    .line 226
    .line 227
    sget-object v2, Lcom/apple/android/music/navigation/deeplink/A;->b:Lcom/apple/android/music/navigation/deeplink/A$a;

    .line 228
    .line 229
    if-eqz v2, :cond_c

    .line 230
    .line 231
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    goto/16 :goto_a

    .line 235
    .line 236
    :cond_c
    new-instance v11, Lcom/apple/android/music/navigation/deeplink/A$a;

    .line 237
    .line 238
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    const-string v3, "getPathSegments(...)"

    .line 246
    .line 247
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    check-cast v2, Ljava/lang/Iterable;

    .line 251
    .line 252
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    :cond_d
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 257
    .line 258
    .line 259
    move-result v3

    .line 260
    const-string v5, "authenticate-v"

    .line 261
    .line 262
    if-eqz v3, :cond_e

    .line 263
    .line 264
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    move-object v7, v3

    .line 269
    check-cast v7, Ljava/lang/String;

    .line 270
    .line 271
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    const/4 v12, 0x0

    .line 275
    invoke-static {v7, v5, v12}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 276
    .line 277
    .line 278
    move-result v7

    .line 279
    if-eqz v7, :cond_d

    .line 280
    .line 281
    goto :goto_4

    .line 282
    :cond_e
    const/4 v3, 0x0

    .line 283
    :goto_4
    check-cast v3, Ljava/lang/String;

    .line 284
    .line 285
    if-eqz v3, :cond_f

    .line 286
    .line 287
    invoke-static {v3, v5}, LGj/A;->e0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    goto :goto_5

    .line 292
    :cond_f
    const/4 v2, 0x0

    .line 293
    :goto_5
    if-eqz v2, :cond_10

    .line 294
    .line 295
    invoke-static {v2}, LGj/v;->q(Ljava/lang/String;)Ljava/lang/Integer;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    goto :goto_6

    .line 300
    :cond_10
    const/4 v2, 0x0

    .line 301
    :goto_6
    if-eqz v2, :cond_11

    .line 302
    .line 303
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 304
    .line 305
    .line 306
    move-result v2

    .line 307
    move v12, v2

    .line 308
    goto :goto_7

    .line 309
    :cond_11
    const/4 v12, 0x0

    .line 310
    :goto_7
    const-string v2, "appPackage"

    .line 311
    .line 312
    invoke-virtual {v1, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v13

    .line 316
    const-string v2, "devToken"

    .line 317
    .line 318
    invoke-virtual {v1, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v14

    .line 322
    const-string v2, "appName"

    .line 323
    .line 324
    invoke-virtual {v1, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v15

    .line 328
    iget-boolean v0, v0, Lcom/apple/android/music/navigation/deeplink/g;->e:Z

    .line 329
    .line 330
    move/from16 v16, v0

    .line 331
    .line 332
    invoke-direct/range {v11 .. v16}, Lcom/apple/android/music/navigation/deeplink/A$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 333
    .line 334
    .line 335
    sput-object v11, Lcom/apple/android/music/navigation/deeplink/A;->b:Lcom/apple/android/music/navigation/deeplink/A$a;

    .line 336
    .line 337
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    const/4 v0, 0x3

    .line 341
    if-lt v12, v0, :cond_12

    .line 342
    .line 343
    const-string v0, "install"

    .line 344
    .line 345
    invoke-virtual {v1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    if-eqz v0, :cond_12

    .line 350
    .line 351
    new-instance v0, Landroid/net/Uri$Builder;

    .line 352
    .line 353
    invoke-direct {v0}, Landroid/net/Uri$Builder;-><init>()V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v0, v6}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    invoke-virtual {v0, v13}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    const-string v1, "authenticateresult"

    .line 365
    .line 366
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    const-string v1, "aminstalled"

    .line 371
    .line 372
    invoke-virtual {v0, v1, v10}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 381
    .line 382
    .line 383
    invoke-static {v4, v13, v0}, Lcom/apple/android/music/navigation/deeplink/A;->d(Landroidx/fragment/app/t;Ljava/lang/String;Landroid/net/Uri;)V

    .line 384
    .line 385
    .line 386
    const/4 v0, 0x0

    .line 387
    const/4 v12, 0x0

    .line 388
    invoke-static {v12, v0}, Lcom/apple/android/music/navigation/deeplink/A;->b(ILandroid/content/Intent;)V

    .line 389
    .line 390
    .line 391
    goto/16 :goto_a

    .line 392
    .line 393
    :cond_12
    sget-object v0, LQb/a;->a:LQb/a;

    .line 394
    .line 395
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 396
    .line 397
    .line 398
    invoke-static {}, LQb/a;->h()Z

    .line 399
    .line 400
    .line 401
    move-result v0

    .line 402
    if-eqz v0, :cond_13

    .line 403
    .line 404
    invoke-static {v14, v15, v13, v4}, Lcom/apple/android/music/navigation/deeplink/A;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/fragment/app/t;)V

    .line 405
    .line 406
    .line 407
    goto/16 :goto_a

    .line 408
    .line 409
    :cond_13
    invoke-static {v4}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 410
    .line 411
    .line 412
    move-result v0

    .line 413
    const-string v2, "sdk_app_name"

    .line 414
    .line 415
    const-string v3, "sdk_app_package"

    .line 416
    .line 417
    const-string v5, "developer_token"

    .line 418
    .line 419
    if-eqz v0, :cond_19

    .line 420
    .line 421
    new-instance v0, Ljava/util/HashMap;

    .line 422
    .line 423
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 424
    .line 425
    .line 426
    if-eqz v14, :cond_14

    .line 427
    .line 428
    invoke-virtual {v0, v5, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v1

    .line 432
    check-cast v1, Ljava/lang/String;

    .line 433
    .line 434
    :cond_14
    if-eqz v13, :cond_15

    .line 435
    .line 436
    invoke-virtual {v0, v3, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v1

    .line 440
    check-cast v1, Ljava/lang/String;

    .line 441
    .line 442
    :cond_15
    if-eqz v15, :cond_16

    .line 443
    .line 444
    invoke-virtual {v0, v2, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    :cond_16
    instance-of v1, v4, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 448
    .line 449
    if-eqz v1, :cond_17

    .line 450
    .line 451
    move-object v1, v4

    .line 452
    check-cast v1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 453
    .line 454
    goto :goto_8

    .line 455
    :cond_17
    const/4 v1, 0x0

    .line 456
    :goto_8
    if-eqz v1, :cond_18

    .line 457
    .line 458
    new-instance v2, Lcom/apple/android/music/utils/K0;

    .line 459
    .line 460
    const-string v3, "sdk_upsell"

    .line 461
    .line 462
    invoke-direct {v2, v3}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 463
    .line 464
    .line 465
    iput-object v0, v2, Lcom/apple/android/music/utils/K0;->d:Ljava/util/HashMap;

    .line 466
    .line 467
    invoke-virtual {v1, v2}, Lcom/apple/android/music/common/activity/BaseActivity;->q0(Lcom/apple/android/music/utils/K0;)V

    .line 468
    .line 469
    .line 470
    goto :goto_a

    .line 471
    :cond_18
    const/4 v0, 0x0

    .line 472
    const/4 v12, 0x0

    .line 473
    invoke-static {v12, v0}, Lcom/apple/android/music/navigation/deeplink/A;->b(ILandroid/content/Intent;)V

    .line 474
    .line 475
    .line 476
    goto :goto_a

    .line 477
    :cond_19
    new-instance v0, Lcom/apple/android/music/commerce/fragments/C;

    .line 478
    .line 479
    invoke-direct {v0}, Lcom/apple/android/music/commerce/fragments/C;-><init>()V

    .line 480
    .line 481
    .line 482
    const-string v6, "https://finance-app.itunes.apple.com/sdkSubscribe"

    .line 483
    .line 484
    invoke-static {v9, v6}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 485
    .line 486
    .line 487
    move-result-object v6

    .line 488
    const-string v7, "contextualId"

    .line 489
    .line 490
    invoke-virtual {v1, v7}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 491
    .line 492
    .line 493
    move-result-object v1

    .line 494
    if-eqz v1, :cond_1b

    .line 495
    .line 496
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 497
    .line 498
    .line 499
    move-result v7

    .line 500
    if-lez v7, :cond_1a

    .line 501
    .line 502
    goto :goto_9

    .line 503
    :cond_1a
    const/4 v1, 0x0

    .line 504
    :goto_9
    if-eqz v1, :cond_1b

    .line 505
    .line 506
    invoke-static {v8, v1}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 507
    .line 508
    .line 509
    move-result-object v1

    .line 510
    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 511
    .line 512
    const-string v7, "request_params"

    .line 513
    .line 514
    invoke-virtual {v6, v7, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 515
    .line 516
    .line 517
    :cond_1b
    const-string v1, "fragment_requestcode"

    .line 518
    .line 519
    const/16 v7, 0xd81

    .line 520
    .line 521
    invoke-virtual {v6, v1, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 522
    .line 523
    .line 524
    invoke-virtual {v6, v5, v14}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 525
    .line 526
    .line 527
    invoke-virtual {v6, v3, v13}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    invoke-virtual {v6, v2, v15}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 531
    .line 532
    .line 533
    invoke-virtual {v0, v6}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 534
    .line 535
    .line 536
    :try_start_0
    invoke-virtual {v4}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 537
    .line 538
    .line 539
    move-result-object v1

    .line 540
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 541
    .line 542
    .line 543
    new-instance v2, Landroidx/fragment/app/a;

    .line 544
    .line 545
    invoke-direct {v2, v1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 546
    .line 547
    .line 548
    const-class v1, Lcom/apple/android/music/commerce/fragments/C;

    .line 549
    .line 550
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object v1

    .line 554
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/music/commerce/fragments/F;->show(Landroidx/fragment/app/S;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 555
    .line 556
    .line 557
    goto :goto_a

    .line 558
    :catch_0
    const/4 v0, 0x0

    .line 559
    const/4 v12, 0x0

    .line 560
    invoke-static {v12, v0}, Lcom/apple/android/music/navigation/deeplink/A;->b(ILandroid/content/Intent;)V

    .line 561
    .line 562
    .line 563
    :goto_a
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 564
    .line 565
    return-object v0

    .line 566
    :cond_1c
    iput-boolean v14, v0, Lcom/apple/android/music/navigation/deeplink/g;->a:Z

    .line 567
    .line 568
    const/4 v5, 0x2

    .line 569
    iput v5, v0, Lcom/apple/android/music/navigation/deeplink/g;->b:I

    .line 570
    .line 571
    invoke-static {v3, v1, v0}, Lcom/apple/android/music/navigation/deeplink/e;->a(Lcom/apple/android/music/navigation/deeplink/e;Landroid/net/Uri;Lgi/c;)Ljava/lang/Comparable;

    .line 572
    .line 573
    .line 574
    move-result-object v1

    .line 575
    if-ne v1, v2, :cond_1d

    .line 576
    .line 577
    :goto_b
    return-object v2

    .line 578
    :cond_1d
    move v2, v14

    .line 579
    :goto_c
    check-cast v1, Landroid/net/Uri;

    .line 580
    .line 581
    sget-object v3, Lcom/apple/android/music/navigation/deeplink/e;->a:Lcom/apple/android/music/navigation/deeplink/e;

    .line 582
    .line 583
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 584
    .line 585
    .line 586
    iget-object v3, v4, Lk2/f;->a:Landroidx/lifecycle/D;

    .line 587
    .line 588
    iget-object v3, v3, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 589
    .line 590
    sget-object v5, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 591
    .line 592
    invoke-virtual {v3, v5}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 593
    .line 594
    .line 595
    move-result v3

    .line 596
    if-nez v3, :cond_1e

    .line 597
    .line 598
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 602
    .line 603
    return-object v0

    .line 604
    :cond_1e
    sget-object v3, Lcom/apple/android/music/navigation/deeplink/I;->a:Lcom/apple/android/music/navigation/deeplink/I;

    .line 605
    .line 606
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 607
    .line 608
    .line 609
    invoke-static {v1}, Lcom/apple/android/music/navigation/deeplink/I;->a(Landroid/net/Uri;)Z

    .line 610
    .line 611
    .line 612
    move-result v3

    .line 613
    if-nez v3, :cond_1f

    .line 614
    .line 615
    goto/16 :goto_10

    .line 616
    .line 617
    :cond_1f
    invoke-virtual {v1, v12}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 618
    .line 619
    .line 620
    move-result-object v3

    .line 621
    if-eqz v3, :cond_25

    .line 622
    .line 623
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 624
    .line 625
    .line 626
    move-result v5

    .line 627
    if-nez v5, :cond_20

    .line 628
    .line 629
    goto :goto_d

    .line 630
    :cond_20
    const/4 v3, 0x0

    .line 631
    :goto_d
    if-nez v3, :cond_21

    .line 632
    .line 633
    goto :goto_10

    .line 634
    :cond_21
    const-string v5, "/"

    .line 635
    .line 636
    invoke-static {v3, v5}, LGj/A;->V(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 637
    .line 638
    .line 639
    move-result-object v3

    .line 640
    invoke-virtual {v5, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 641
    .line 642
    .line 643
    move-result-object v3

    .line 644
    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 645
    .line 646
    .line 647
    move-result-object v3

    .line 648
    invoke-virtual {v3}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 649
    .line 650
    .line 651
    move-result-object v5

    .line 652
    invoke-virtual {v1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 653
    .line 654
    .line 655
    move-result-object v6

    .line 656
    invoke-virtual {v3}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 657
    .line 658
    .line 659
    move-result-object v7

    .line 660
    invoke-virtual {v6, v7}, Landroid/net/Uri$Builder;->path(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 661
    .line 662
    .line 663
    move-result-object v6

    .line 664
    invoke-virtual {v6}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 665
    .line 666
    .line 667
    move-result-object v6

    .line 668
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 669
    .line 670
    .line 671
    move-result-object v7

    .line 672
    :goto_e
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 673
    .line 674
    .line 675
    move-result v11

    .line 676
    if-eqz v11, :cond_22

    .line 677
    .line 678
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 679
    .line 680
    .line 681
    move-result-object v11

    .line 682
    check-cast v11, Ljava/lang/String;

    .line 683
    .line 684
    invoke-virtual {v3, v11}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 685
    .line 686
    .line 687
    move-result-object v12

    .line 688
    invoke-virtual {v6, v11, v12}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 689
    .line 690
    .line 691
    goto :goto_e

    .line 692
    :cond_22
    invoke-virtual {v1}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 693
    .line 694
    .line 695
    move-result-object v3

    .line 696
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 697
    .line 698
    .line 699
    move-result-object v3

    .line 700
    :cond_23
    :goto_f
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 701
    .line 702
    .line 703
    move-result v7

    .line 704
    if-eqz v7, :cond_24

    .line 705
    .line 706
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 707
    .line 708
    .line 709
    move-result-object v7

    .line 710
    check-cast v7, Ljava/lang/String;

    .line 711
    .line 712
    invoke-interface {v5, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 713
    .line 714
    .line 715
    move-result v11

    .line 716
    if-nez v11, :cond_23

    .line 717
    .line 718
    invoke-virtual {v1, v7}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 719
    .line 720
    .line 721
    move-result-object v11

    .line 722
    invoke-virtual {v6, v7, v11}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 723
    .line 724
    .line 725
    goto :goto_f

    .line 726
    :cond_24
    invoke-virtual {v6}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 727
    .line 728
    .line 729
    move-result-object v3

    .line 730
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 731
    .line 732
    .line 733
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 734
    .line 735
    .line 736
    const-string v1, "also(...)"

    .line 737
    .line 738
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 739
    .line 740
    .line 741
    move-object v1, v3

    .line 742
    :cond_25
    :goto_10
    sget-object v3, Lcom/apple/android/music/navigation/deeplink/I;->a:Lcom/apple/android/music/navigation/deeplink/I;

    .line 743
    .line 744
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 745
    .line 746
    .line 747
    invoke-static {v1}, Lcom/apple/android/music/navigation/deeplink/I;->b(Landroid/net/Uri;)Lkotlin/Pair;

    .line 748
    .line 749
    .line 750
    move-result-object v3

    .line 751
    if-eqz v3, :cond_26

    .line 752
    .line 753
    invoke-virtual {v3}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 754
    .line 755
    .line 756
    move-result-object v3

    .line 757
    check-cast v3, Lcom/apple/android/music/navigation/deeplink/j;

    .line 758
    .line 759
    new-instance v20, Lcom/apple/android/music/navigation/deeplink/I$a;

    .line 760
    .line 761
    iget-object v5, v3, Lcom/apple/android/music/navigation/deeplink/j;->b:Lcom/apple/android/music/navigation/deeplink/y;

    .line 762
    .line 763
    iget-object v6, v3, Lcom/apple/android/music/navigation/deeplink/j;->f:Ljava/util/Set;

    .line 764
    .line 765
    iget-object v7, v3, Lcom/apple/android/music/navigation/deeplink/j;->g:LN9/a;

    .line 766
    .line 767
    iget v11, v3, Lcom/apple/android/music/navigation/deeplink/j;->c:I

    .line 768
    .line 769
    iget-object v12, v3, Lcom/apple/android/music/navigation/deeplink/j;->d:Lcom/apple/android/music/common/z;

    .line 770
    .line 771
    iget-object v13, v3, Lcom/apple/android/music/navigation/deeplink/j;->e:Ljava/lang/String;

    .line 772
    .line 773
    iget-object v14, v3, Lcom/apple/android/music/navigation/deeplink/j;->i:Lcom/apple/android/music/navigation/deeplink/a;

    .line 774
    .line 775
    iget-object v3, v3, Lcom/apple/android/music/navigation/deeplink/j;->j:Ljava/lang/Class;

    .line 776
    .line 777
    move-object/from16 v28, v3

    .line 778
    .line 779
    move-object/from16 v21, v5

    .line 780
    .line 781
    move-object/from16 v25, v6

    .line 782
    .line 783
    move-object/from16 v26, v7

    .line 784
    .line 785
    move/from16 v22, v11

    .line 786
    .line 787
    move-object/from16 v23, v12

    .line 788
    .line 789
    move-object/from16 v24, v13

    .line 790
    .line 791
    move-object/from16 v27, v14

    .line 792
    .line 793
    invoke-direct/range {v20 .. v28}, Lcom/apple/android/music/navigation/deeplink/I$a;-><init>(Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;)V

    .line 794
    .line 795
    .line 796
    move-object/from16 v3, v20

    .line 797
    .line 798
    goto :goto_11

    .line 799
    :cond_26
    const/4 v3, 0x0

    .line 800
    :goto_11
    if-nez v3, :cond_28

    .line 801
    .line 802
    if-eqz v2, :cond_27

    .line 803
    .line 804
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 805
    .line 806
    .line 807
    goto/16 :goto_1f

    .line 808
    .line 809
    :cond_27
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 810
    .line 811
    .line 812
    invoke-static {v1, v4}, Lcom/apple/android/music/navigation/deeplink/e;->d(Landroid/net/Uri;Landroidx/fragment/app/t;)V

    .line 813
    .line 814
    .line 815
    goto/16 :goto_1f

    .line 816
    .line 817
    :cond_28
    iget-object v2, v3, Lcom/apple/android/music/navigation/deeplink/I$a;->h:Ljava/lang/Class;

    .line 818
    .line 819
    if-eqz v2, :cond_29

    .line 820
    .line 821
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 822
    .line 823
    .line 824
    new-instance v0, Landroid/content/Intent;

    .line 825
    .line 826
    invoke-direct {v0, v4, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 827
    .line 828
    .line 829
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 830
    .line 831
    .line 832
    move-result-object v1

    .line 833
    invoke-virtual {v0, v9, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 834
    .line 835
    .line 836
    invoke-virtual {v4, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 837
    .line 838
    .line 839
    goto/16 :goto_1f

    .line 840
    .line 841
    :cond_29
    const/4 v2, 0x6

    .line 842
    const v5, 0x7f0a0087

    .line 843
    .line 844
    .line 845
    const/4 v6, 0x0

    .line 846
    invoke-static {v4, v5, v6, v2}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 847
    .line 848
    .line 849
    sget-object v2, Lcom/apple/android/music/navigation/deeplink/e$a;->a:[I

    .line 850
    .line 851
    iget-object v5, v3, Lcom/apple/android/music/navigation/deeplink/I$a;->a:Lcom/apple/android/music/navigation/deeplink/y;

    .line 852
    .line 853
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 854
    .line 855
    .line 856
    move-result v7

    .line 857
    aget v2, v2, v7

    .line 858
    .line 859
    const/4 v7, 0x1

    .line 860
    if-eq v2, v7, :cond_43

    .line 861
    .line 862
    const/4 v7, 0x2

    .line 863
    if-eq v2, v7, :cond_42

    .line 864
    .line 865
    const/4 v7, 0x3

    .line 866
    if-eq v2, v7, :cond_2a

    .line 867
    .line 868
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 869
    .line 870
    .line 871
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 872
    .line 873
    .line 874
    goto/16 :goto_1f

    .line 875
    .line 876
    :cond_2a
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 877
    .line 878
    .line 879
    iget-object v0, v3, Lcom/apple/android/music/navigation/deeplink/I$a;->g:Lcom/apple/android/music/navigation/deeplink/a;

    .line 880
    .line 881
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 882
    .line 883
    .line 884
    if-nez v0, :cond_2b

    .line 885
    .line 886
    const/4 v0, -0x1

    .line 887
    goto :goto_12

    .line 888
    :cond_2b
    sget-object v2, Lcom/apple/android/music/navigation/deeplink/e$a;->b:[I

    .line 889
    .line 890
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 891
    .line 892
    .line 893
    move-result v0

    .line 894
    aget v0, v2, v0

    .line 895
    .line 896
    :goto_12
    const/4 v2, 0x4

    .line 897
    const-string v3, "deepLink"

    .line 898
    .line 899
    const-string v5, ""

    .line 900
    .line 901
    const-string v7, "student"

    .line 902
    .line 903
    packed-switch v0, :pswitch_data_0

    .line 904
    .line 905
    .line 906
    invoke-static {v1, v4}, Lcom/apple/android/music/navigation/deeplink/e;->d(Landroid/net/Uri;Landroidx/fragment/app/t;)V

    .line 907
    .line 908
    .line 909
    goto/16 :goto_1f

    .line 910
    .line 911
    :pswitch_0
    new-instance v0, Landroid/os/Bundle;

    .line 912
    .line 913
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 914
    .line 915
    .line 916
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 917
    .line 918
    .line 919
    move-result-object v1

    .line 920
    invoke-virtual {v0, v9, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 921
    .line 922
    .line 923
    const v1, 0x7f0a0a5b

    .line 924
    .line 925
    .line 926
    invoke-static {v4, v1, v0, v2}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 927
    .line 928
    .line 929
    goto/16 :goto_1f

    .line 930
    .line 931
    :pswitch_1
    new-instance v0, Landroid/os/Bundle;

    .line 932
    .line 933
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 934
    .line 935
    .line 936
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 937
    .line 938
    .line 939
    move-result-object v1

    .line 940
    invoke-virtual {v0, v9, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 941
    .line 942
    .line 943
    const v1, 0x7f0a0a1d

    .line 944
    .line 945
    .line 946
    invoke-static {v4, v1, v0, v2}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 947
    .line 948
    .line 949
    goto/16 :goto_1f

    .line 950
    .line 951
    :pswitch_2
    new-instance v0, Landroid/os/Bundle;

    .line 952
    .line 953
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 954
    .line 955
    .line 956
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 957
    .line 958
    .line 959
    move-result-object v1

    .line 960
    invoke-virtual {v0, v9, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 961
    .line 962
    .line 963
    const v1, 0x7f0a03cd

    .line 964
    .line 965
    .line 966
    invoke-static {v4, v1, v0, v2}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 967
    .line 968
    .line 969
    goto/16 :goto_1f

    .line 970
    .line 971
    :pswitch_3
    const-string v0, "code"

    .line 972
    .line 973
    invoke-virtual {v1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 974
    .line 975
    .line 976
    move-result-object v3

    .line 977
    if-nez v3, :cond_2d

    .line 978
    .line 979
    const-string v3, "returnPath"

    .line 980
    .line 981
    invoke-virtual {v1, v3}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 982
    .line 983
    .line 984
    move-result-object v1

    .line 985
    if-eqz v1, :cond_2c

    .line 986
    .line 987
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 988
    .line 989
    .line 990
    move-result-object v1

    .line 991
    if-eqz v1, :cond_2c

    .line 992
    .line 993
    invoke-virtual {v1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 994
    .line 995
    .line 996
    move-result-object v0

    .line 997
    goto :goto_13

    .line 998
    :cond_2c
    move-object v0, v6

    .line 999
    goto :goto_13

    .line 1000
    :cond_2d
    move-object v0, v3

    .line 1001
    :goto_13
    invoke-static {v4}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 1002
    .line 1003
    .line 1004
    move-result v1

    .line 1005
    if-eqz v1, :cond_2f

    .line 1006
    .line 1007
    invoke-static {}, Lcom/apple/android/music/utils/i;->u()Z

    .line 1008
    .line 1009
    .line 1010
    move-result v1

    .line 1011
    if-eqz v1, :cond_2f

    .line 1012
    .line 1013
    new-instance v1, Landroid/os/Bundle;

    .line 1014
    .line 1015
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 1016
    .line 1017
    .line 1018
    if-eqz v0, :cond_2e

    .line 1019
    .line 1020
    const-string v3, "intent_fragment_redeem_code"

    .line 1021
    .line 1022
    invoke-virtual {v1, v3, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1023
    .line 1024
    .line 1025
    :cond_2e
    const v0, 0x7f0a00c9

    .line 1026
    .line 1027
    .line 1028
    invoke-static {v4, v0, v1, v2}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 1029
    .line 1030
    .line 1031
    goto/16 :goto_1f

    .line 1032
    .line 1033
    :cond_2f
    instance-of v1, v4, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1034
    .line 1035
    if-eqz v1, :cond_30

    .line 1036
    .line 1037
    move-object v6, v4

    .line 1038
    check-cast v6, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1039
    .line 1040
    :cond_30
    invoke-static {v6, v0}, LNj/K;->k(Lcom/apple/android/music/common/activity/BaseActivity;Ljava/lang/String;)V

    .line 1041
    .line 1042
    .line 1043
    goto/16 :goto_1f

    .line 1044
    .line 1045
    :pswitch_4
    instance-of v0, v4, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1046
    .line 1047
    if-eqz v0, :cond_31

    .line 1048
    .line 1049
    move-object v6, v4

    .line 1050
    check-cast v6, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1051
    .line 1052
    :cond_31
    move-object v11, v6

    .line 1053
    if-nez v11, :cond_32

    .line 1054
    .line 1055
    goto/16 :goto_1f

    .line 1056
    .line 1057
    :cond_32
    invoke-static {v1}, Lcom/apple/android/music/navigation/deeplink/I;->d(Landroid/net/Uri;)Ljava/lang/String;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v0

    .line 1061
    const-string v2, "/student"

    .line 1062
    .line 1063
    const/4 v6, 0x1

    .line 1064
    invoke-static {v0, v2, v6}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1065
    .line 1066
    .line 1067
    move-result v0

    .line 1068
    if-eqz v0, :cond_34

    .line 1069
    .line 1070
    const-string v0, "ud_h"

    .line 1071
    .line 1072
    invoke-virtual {v1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v0

    .line 1076
    if-eqz v0, :cond_33

    .line 1077
    .line 1078
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1079
    .line 1080
    .line 1081
    move-result v0

    .line 1082
    if-nez v0, :cond_34

    .line 1083
    .line 1084
    :cond_33
    :goto_14
    move-object v12, v7

    .line 1085
    goto :goto_15

    .line 1086
    :cond_34
    const-string v7, "studentsubscriptionoffers"

    .line 1087
    .line 1088
    goto :goto_14

    .line 1089
    :goto_15
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1090
    .line 1091
    .line 1092
    invoke-virtual {v1}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v0

    .line 1096
    const-string v2, "getQueryParameterNames(...)"

    .line 1097
    .line 1098
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1099
    .line 1100
    .line 1101
    check-cast v0, Ljava/lang/Iterable;

    .line 1102
    .line 1103
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 1104
    .line 1105
    const/16 v6, 0xa

    .line 1106
    .line 1107
    invoke-static {v0, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 1108
    .line 1109
    .line 1110
    move-result v6

    .line 1111
    invoke-static {v6}, Lbi/G;->n(I)I

    .line 1112
    .line 1113
    .line 1114
    move-result v6

    .line 1115
    const/16 v7, 0x10

    .line 1116
    .line 1117
    if-ge v6, v7, :cond_35

    .line 1118
    .line 1119
    move v6, v7

    .line 1120
    :cond_35
    invoke-direct {v2, v6}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 1121
    .line 1122
    .line 1123
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v0

    .line 1127
    :goto_16
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1128
    .line 1129
    .line 1130
    move-result v6

    .line 1131
    if-eqz v6, :cond_37

    .line 1132
    .line 1133
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v6

    .line 1137
    move-object v7, v6

    .line 1138
    check-cast v7, Ljava/lang/String;

    .line 1139
    .line 1140
    invoke-virtual {v1, v7}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 1141
    .line 1142
    .line 1143
    move-result-object v7

    .line 1144
    if-nez v7, :cond_36

    .line 1145
    .line 1146
    move-object v7, v5

    .line 1147
    :cond_36
    invoke-interface {v2, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1148
    .line 1149
    .line 1150
    goto :goto_16

    .line 1151
    :cond_37
    new-instance v0, Ljava/util/HashMap;

    .line 1152
    .line 1153
    invoke-direct {v0, v2}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 1154
    .line 1155
    .line 1156
    invoke-static {v4, v12}, Lcom/apple/android/music/utils/J0;->h(Landroid/content/Context;Ljava/lang/String;)Z

    .line 1157
    .line 1158
    .line 1159
    move-result v2

    .line 1160
    if-eqz v2, :cond_38

    .line 1161
    .line 1162
    new-instance v1, Lcom/apple/android/music/utils/K0;

    .line 1163
    .line 1164
    invoke-direct {v1, v12}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 1165
    .line 1166
    .line 1167
    iput-object v0, v1, Lcom/apple/android/music/utils/K0;->d:Ljava/util/HashMap;

    .line 1168
    .line 1169
    invoke-virtual {v11, v1}, Lcom/apple/android/music/common/activity/BaseActivity;->q0(Lcom/apple/android/music/utils/K0;)V

    .line 1170
    .line 1171
    .line 1172
    goto/16 :goto_1f

    .line 1173
    .line 1174
    :cond_38
    new-instance v2, Lcom/apple/android/music/utils/J0;

    .line 1175
    .line 1176
    invoke-direct {v2}, Lcom/apple/android/music/utils/J0;-><init>()V

    .line 1177
    .line 1178
    .line 1179
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1180
    .line 1181
    .line 1182
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1183
    .line 1184
    .line 1185
    invoke-virtual {v1, v8}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 1186
    .line 1187
    .line 1188
    move-result-object v2

    .line 1189
    if-eqz v2, :cond_39

    .line 1190
    .line 1191
    invoke-virtual {v1, v8}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 1192
    .line 1193
    .line 1194
    move-result-object v2

    .line 1195
    invoke-virtual {v0, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1196
    .line 1197
    .line 1198
    :cond_39
    invoke-virtual {v0, v3, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1199
    .line 1200
    .line 1201
    const-string v15, "entry"

    .line 1202
    .line 1203
    const-string v13, "upsell"

    .line 1204
    .line 1205
    const/4 v14, 0x0

    .line 1206
    move-object/from16 v16, v0

    .line 1207
    .line 1208
    invoke-static/range {v11 .. v16}, Lcom/apple/android/music/utils/J0;->e(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Landroid/content/Intent;

    .line 1209
    .line 1210
    .line 1211
    move-result-object v0

    .line 1212
    const-string v2, "startEnterTransition"

    .line 1213
    .line 1214
    const/4 v12, 0x0

    .line 1215
    invoke-virtual {v0, v2, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 1216
    .line 1217
    .line 1218
    const-string v2, "startExitTransition"

    .line 1219
    .line 1220
    invoke-virtual {v0, v2, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 1221
    .line 1222
    .line 1223
    const-string v2, "finishEnterTransition"

    .line 1224
    .line 1225
    invoke-virtual {v0, v2, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 1226
    .line 1227
    .line 1228
    const-string v2, "finishExitTransition"

    .line 1229
    .line 1230
    invoke-virtual {v0, v2, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 1231
    .line 1232
    .line 1233
    const-string v2, "original_url"

    .line 1234
    .line 1235
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 1236
    .line 1237
    .line 1238
    move-result-object v1

    .line 1239
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 1240
    .line 1241
    .line 1242
    const/16 v1, 0x3e9

    .line 1243
    .line 1244
    invoke-virtual {v11, v0, v1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->s0(Landroid/content/Intent;I)V

    .line 1245
    .line 1246
    .line 1247
    goto/16 :goto_1f

    .line 1248
    .line 1249
    :pswitch_5
    invoke-static {v1}, Lcom/apple/android/music/navigation/deeplink/I;->d(Landroid/net/Uri;)Ljava/lang/String;

    .line 1250
    .line 1251
    .line 1252
    move-result-object v0

    .line 1253
    if-nez v0, :cond_3a

    .line 1254
    .line 1255
    goto :goto_17

    .line 1256
    :cond_3a
    move-object v5, v0

    .line 1257
    :goto_17
    new-instance v0, Ljava/util/HashMap;

    .line 1258
    .line 1259
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 1260
    .line 1261
    .line 1262
    invoke-virtual {v1, v8}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 1263
    .line 1264
    .line 1265
    move-result-object v1

    .line 1266
    if-eqz v1, :cond_3b

    .line 1267
    .line 1268
    invoke-virtual {v0, v8, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1269
    .line 1270
    .line 1271
    :cond_3b
    invoke-virtual {v0, v3, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1272
    .line 1273
    .line 1274
    const/16 v1, 0x2d

    .line 1275
    .line 1276
    const/4 v2, 0x2

    .line 1277
    const/4 v12, 0x0

    .line 1278
    invoke-static {v5, v1, v12, v2}, LGj/A;->N(Ljava/lang/CharSequence;CII)I

    .line 1279
    .line 1280
    .line 1281
    move-result v1

    .line 1282
    const/4 v2, 0x1

    .line 1283
    if-gez v1, :cond_3c

    .line 1284
    .line 1285
    goto :goto_18

    .line 1286
    :cond_3c
    add-int/lit8 v3, v1, 0x1

    .line 1287
    .line 1288
    const/16 v8, 0x2f

    .line 1289
    .line 1290
    invoke-static {v8}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v8

    .line 1294
    invoke-static {v5, v1, v3, v8}, LGj/A;->X(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 1295
    .line 1296
    .line 1297
    move-result-object v1

    .line 1298
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1299
    .line 1300
    .line 1301
    move-result-object v5

    .line 1302
    :goto_18
    const-string v1, "/subscribe/family"

    .line 1303
    .line 1304
    invoke-static {v5, v1, v2}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1305
    .line 1306
    .line 1307
    move-result v1

    .line 1308
    if-nez v1, :cond_40

    .line 1309
    .line 1310
    const-string v3, "/upsell"

    .line 1311
    .line 1312
    invoke-static {v5, v3, v2}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1313
    .line 1314
    .line 1315
    move-result v3

    .line 1316
    if-eqz v3, :cond_3d

    .line 1317
    .line 1318
    goto :goto_19

    .line 1319
    :cond_3d
    const-string v3, "/subscribe/student"

    .line 1320
    .line 1321
    invoke-static {v5, v3, v2}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1322
    .line 1323
    .line 1324
    move-result v3

    .line 1325
    if-eqz v3, :cond_3e

    .line 1326
    .line 1327
    goto :goto_1a

    .line 1328
    :cond_3e
    const-string v3, "/carrier"

    .line 1329
    .line 1330
    invoke-static {v5, v3, v2}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 1331
    .line 1332
    .line 1333
    move-result v2

    .line 1334
    if-eqz v2, :cond_3f

    .line 1335
    .line 1336
    const-string v7, "carrier"

    .line 1337
    .line 1338
    goto :goto_1a

    .line 1339
    :cond_3f
    const-string v7, "subscribe"

    .line 1340
    .line 1341
    goto :goto_1a

    .line 1342
    :cond_40
    :goto_19
    const-string v7, "subscriptionoffers"

    .line 1343
    .line 1344
    :goto_1a
    new-instance v2, Lcom/apple/android/music/utils/K0;

    .line 1345
    .line 1346
    invoke-direct {v2, v7}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 1347
    .line 1348
    .line 1349
    iput-boolean v1, v2, Lcom/apple/android/music/utils/K0;->f:Z

    .line 1350
    .line 1351
    iput-object v0, v2, Lcom/apple/android/music/utils/K0;->d:Ljava/util/HashMap;

    .line 1352
    .line 1353
    instance-of v0, v4, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1354
    .line 1355
    if-eqz v0, :cond_41

    .line 1356
    .line 1357
    move-object v6, v4

    .line 1358
    check-cast v6, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 1359
    .line 1360
    :cond_41
    if-eqz v6, :cond_4e

    .line 1361
    .line 1362
    invoke-virtual {v6, v2}, Lcom/apple/android/music/common/activity/BaseActivity;->q0(Lcom/apple/android/music/utils/K0;)V

    .line 1363
    .line 1364
    .line 1365
    goto/16 :goto_1f

    .line 1366
    .line 1367
    :cond_42
    const/4 v2, 0x1

    .line 1368
    :goto_1b
    const/4 v12, 0x0

    .line 1369
    goto :goto_1c

    .line 1370
    :cond_43
    move v2, v7

    .line 1371
    goto :goto_1b

    .line 1372
    :goto_1c
    iget-object v7, v3, Lcom/apple/android/music/navigation/deeplink/I$a;->f:LN9/a;

    .line 1373
    .line 1374
    if-eqz v7, :cond_45

    .line 1375
    .line 1376
    iget-object v8, v7, LN9/a;->b:Loi/l;

    .line 1377
    .line 1378
    invoke-interface {v8, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1379
    .line 1380
    .line 1381
    move-result-object v8

    .line 1382
    check-cast v8, Ljava/lang/Boolean;

    .line 1383
    .line 1384
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1385
    .line 1386
    .line 1387
    move-result v8

    .line 1388
    if-eqz v8, :cond_44

    .line 1389
    .line 1390
    move-object v6, v7

    .line 1391
    :cond_44
    if-eqz v6, :cond_45

    .line 1392
    .line 1393
    iget-object v0, v6, LN9/a;->a:Lkotlin/jvm/internal/k;

    .line 1394
    .line 1395
    invoke-interface {v0, v1, v4}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1396
    .line 1397
    .line 1398
    goto/16 :goto_1f

    .line 1399
    .line 1400
    :cond_45
    iget v6, v3, Lcom/apple/android/music/navigation/deeplink/I$a;->b:I

    .line 1401
    .line 1402
    const v7, 0x7f0a02f3

    .line 1403
    .line 1404
    .line 1405
    iget-object v8, v3, Lcom/apple/android/music/navigation/deeplink/I$a;->d:Ljava/lang/String;

    .line 1406
    .line 1407
    if-ne v6, v7, :cond_46

    .line 1408
    .line 1409
    const-string v6, "intent_key_play_content_url"

    .line 1410
    .line 1411
    invoke-static {v8, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1412
    .line 1413
    .line 1414
    move-result v6

    .line 1415
    if-nez v6, :cond_46

    .line 1416
    .line 1417
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1418
    .line 1419
    .line 1420
    goto/16 :goto_1f

    .line 1421
    .line 1422
    :cond_46
    iget-object v6, v3, Lcom/apple/android/music/navigation/deeplink/I$a;->e:Ljava/util/Set;

    .line 1423
    .line 1424
    check-cast v6, Ljava/lang/Iterable;

    .line 1425
    .line 1426
    instance-of v7, v6, Ljava/util/Collection;

    .line 1427
    .line 1428
    if-eqz v7, :cond_47

    .line 1429
    .line 1430
    move-object v7, v6

    .line 1431
    check-cast v7, Ljava/util/Collection;

    .line 1432
    .line 1433
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 1434
    .line 1435
    .line 1436
    move-result v7

    .line 1437
    if-eqz v7, :cond_47

    .line 1438
    .line 1439
    goto :goto_1d

    .line 1440
    :cond_47
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1441
    .line 1442
    .line 1443
    move-result-object v6

    .line 1444
    :cond_48
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 1445
    .line 1446
    .line 1447
    move-result v7

    .line 1448
    if-eqz v7, :cond_49

    .line 1449
    .line 1450
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1451
    .line 1452
    .line 1453
    move-result-object v7

    .line 1454
    check-cast v7, Lcom/apple/android/music/navigation/deeplink/c;

    .line 1455
    .line 1456
    invoke-virtual {v7, v1, v4}, Lcom/apple/android/music/navigation/deeplink/c;->a(Landroid/net/Uri;Landroidx/fragment/app/t;)Z

    .line 1457
    .line 1458
    .line 1459
    move-result v7

    .line 1460
    if-nez v7, :cond_48

    .line 1461
    .line 1462
    goto :goto_1f

    .line 1463
    :cond_49
    :goto_1d
    new-instance v15, Landroid/os/Bundle;

    .line 1464
    .line 1465
    invoke-direct {v15}, Landroid/os/Bundle;-><init>()V

    .line 1466
    .line 1467
    .line 1468
    iget-object v0, v0, Lcom/apple/android/music/navigation/deeplink/g;->f:Landroid/os/Bundle;

    .line 1469
    .line 1470
    if-eqz v0, :cond_4a

    .line 1471
    .line 1472
    invoke-virtual {v15, v0}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 1473
    .line 1474
    .line 1475
    :cond_4a
    sget-object v0, Lcom/apple/android/music/navigation/deeplink/I;->a:Lcom/apple/android/music/navigation/deeplink/I;

    .line 1476
    .line 1477
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1478
    .line 1479
    .line 1480
    invoke-static {v1, v15}, Lcom/apple/android/music/navigation/deeplink/I;->c(Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 1481
    .line 1482
    .line 1483
    if-eqz v8, :cond_4b

    .line 1484
    .line 1485
    const-string v0, "content_uri"

    .line 1486
    .line 1487
    invoke-virtual {v15, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1488
    .line 1489
    .line 1490
    move-result-object v0

    .line 1491
    if-eqz v0, :cond_4b

    .line 1492
    .line 1493
    invoke-virtual {v15, v8, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1494
    .line 1495
    .line 1496
    :cond_4b
    const-string v0, "intent_key_auto_play_station_id"

    .line 1497
    .line 1498
    invoke-virtual {v15, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1499
    .line 1500
    .line 1501
    move-result-object v0

    .line 1502
    if-eqz v0, :cond_4c

    .line 1503
    .line 1504
    invoke-static {v4, v0}, Lcom/apple/android/music/player/L0;->J(Landroid/content/Context;Ljava/lang/String;)V

    .line 1505
    .line 1506
    .line 1507
    :cond_4c
    new-instance v13, Lcom/apple/android/music/navigation/deeplink/b;

    .line 1508
    .line 1509
    sget-object v0, Lcom/apple/android/music/navigation/deeplink/y;->APP_ACTIVITY_LEVEL:Lcom/apple/android/music/navigation/deeplink/y;

    .line 1510
    .line 1511
    if-ne v5, v0, :cond_4d

    .line 1512
    .line 1513
    move/from16 v18, v2

    .line 1514
    .line 1515
    goto :goto_1e

    .line 1516
    :cond_4d
    move/from16 v18, v12

    .line 1517
    .line 1518
    :goto_1e
    iget v14, v3, Lcom/apple/android/music/navigation/deeplink/I$a;->b:I

    .line 1519
    .line 1520
    const/16 v19, 0x8

    .line 1521
    .line 1522
    iget-object v0, v3, Lcom/apple/android/music/navigation/deeplink/I$a;->c:Lcom/apple/android/music/common/z;

    .line 1523
    .line 1524
    const/16 v17, 0x0

    .line 1525
    .line 1526
    move-object/from16 v16, v0

    .line 1527
    .line 1528
    invoke-direct/range {v13 .. v19}, Lcom/apple/android/music/navigation/deeplink/b;-><init>(ILandroid/os/Bundle;Lcom/apple/android/music/common/z;LO4/L;ZI)V

    .line 1529
    .line 1530
    .line 1531
    sget-object v0, LM9/p;->f:LPj/c;

    .line 1532
    .line 1533
    invoke-interface {v0, v13}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1534
    .line 1535
    .line 1536
    :cond_4e
    :goto_1f
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1537
    .line 1538
    return-object v0

    .line 1539
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
