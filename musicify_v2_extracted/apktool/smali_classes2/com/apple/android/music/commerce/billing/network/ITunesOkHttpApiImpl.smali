.class public final Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/commerce/billing/network/ITunesRetrofitApi;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J6\u0010\u000c\u001a\u00020\u000b2\u0014\u0010\u0008\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;",
        "Lcom/apple/android/music/commerce/billing/network/ITunesRetrofitApi;",
        "Ly9/k;",
        "okHttpService",
        "<init>",
        "(Ly9/k;)V",
        "",
        "",
        "headerParams",
        "clientId",
        "scope",
        "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;",
        "getBabyToken",
        "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Ly9/k;",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final okHttpService:Ly9/k;


# direct methods
.method public constructor <init>(Ly9/k;)V
    .locals 1

    .line 1
    const-string v0, "okHttpService"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;->okHttpService:Ly9/k;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getBabyToken(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    instance-of v4, v3, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;

    .line 15
    .line 16
    iget v5, v4, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->label:I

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
    iput v5, v4, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->label:I

    .line 26
    .line 27
    :goto_0
    move-object v12, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;-><init>(Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;Lkotlin/coroutines/Continuation;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->result:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->label:I

    .line 40
    .line 41
    const-string v13, "POST"

    .line 42
    .line 43
    const/4 v14, 0x4

    .line 44
    const/4 v15, 0x3

    .line 45
    const/4 v6, 0x2

    .line 46
    const/4 v7, 0x1

    .line 47
    if-eqz v5, :cond_5

    .line 48
    .line 49
    if-eq v5, v7, :cond_4

    .line 50
    .line 51
    if-eq v5, v6, :cond_3

    .line 52
    .line 53
    if-eq v5, v15, :cond_2

    .line 54
    .line 55
    if-eq v5, v14, :cond_1

    .line 56
    .line 57
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v0

    .line 65
    :cond_1
    iget-object v0, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$0:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, Ljava/lang/Throwable;

    .line 68
    .line 69
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto/16 :goto_f

    .line 73
    .line 74
    :cond_2
    iget-object v0, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$0:Ljava/lang/Object;

    .line 75
    .line 76
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    goto/16 :goto_b

    .line 80
    .line 81
    :cond_3
    iget-object v0, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$2:Ljava/lang/Object;

    .line 82
    .line 83
    move-object v1, v0

    .line 84
    check-cast v1, Ljk/D;

    .line 85
    .line 86
    iget-object v0, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$1:Ljava/lang/Object;

    .line 87
    .line 88
    move-object v2, v0

    .line 89
    check-cast v2, Ljava/lang/String;

    .line 90
    .line 91
    iget-object v0, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$0:Ljava/lang/Object;

    .line 92
    .line 93
    move-object v5, v0

    .line 94
    check-cast v5, Lx9/d1;

    .line 95
    .line 96
    :try_start_0
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    .line 98
    .line 99
    move-object v0, v2

    .line 100
    const/4 v2, 0x0

    .line 101
    goto/16 :goto_a

    .line 102
    .line 103
    :catchall_0
    move-exception v0

    .line 104
    move-object v3, v2

    .line 105
    const/4 v2, 0x0

    .line 106
    goto/16 :goto_d

    .line 107
    .line 108
    :catch_0
    move-exception v0

    .line 109
    move-object v3, v2

    .line 110
    const/4 v2, 0x0

    .line 111
    goto/16 :goto_c

    .line 112
    .line 113
    :cond_4
    iget-object v0, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$2:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v0, Ljava/lang/String;

    .line 116
    .line 117
    iget-object v1, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$1:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v1, Ljava/lang/String;

    .line 120
    .line 121
    iget-object v2, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$0:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v2, Lx9/d1;

    .line 124
    .line 125
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    move-object v5, v3

    .line 129
    move v3, v6

    .line 130
    move-object v6, v2

    .line 131
    const/4 v2, 0x0

    .line 132
    goto/16 :goto_6

    .line 133
    .line 134
    :cond_5
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    new-instance v3, Ljava/util/ArrayList;

    .line 138
    .line 139
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 140
    .line 141
    .line 142
    new-instance v5, Ljava/util/ArrayList;

    .line 143
    .line 144
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 145
    .line 146
    .line 147
    const-string v9, "client_id"

    .line 148
    .line 149
    const-string v10, "value"

    .line 150
    .line 151
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    const/4 v11, 0x0

    .line 155
    const-string v6, " \"\':;<=>@[]^`{}|/\\?#&!$(),~"

    .line 156
    .line 157
    const/16 v8, 0x5b

    .line 158
    .line 159
    invoke-static {v11, v11, v8, v9, v6}, Ljk/u$b;->a(IIILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v9

    .line 163
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    invoke-static {v11, v11, v8, v1, v6}, Ljk/u$b;->a(IIILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    const-string v1, "scope"

    .line 174
    .line 175
    invoke-static {v2, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-static {v11, v11, v8, v1, v6}, Ljk/u$b;->a(IIILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    invoke-static {v11, v11, v8, v2, v6}, Ljk/u$b;->a(IIILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    new-instance v11, Ljk/q;

    .line 193
    .line 194
    invoke-direct {v11, v3, v5}, Ljk/q;-><init>(Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 195
    .line 196
    .line 197
    sget-object v1, Lx9/d1;->a:Lx9/d1;

    .line 198
    .line 199
    iget-object v5, v0, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;->okHttpService:Ly9/k;

    .line 200
    .line 201
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    if-eqz v0, :cond_7

    .line 206
    .line 207
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getDirectAuthorizationCodeUrl()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    if-nez v0, :cond_6

    .line 212
    .line 213
    goto :goto_3

    .line 214
    :cond_6
    :goto_2
    move-object v6, v0

    .line 215
    goto :goto_4

    .line 216
    :cond_7
    :goto_3
    const-string v0, "https://auth.itunes.apple.com/auth/v1/oauth/direct-authorization-code"

    .line 217
    .line 218
    goto :goto_2

    .line 219
    :goto_4
    const-string v0, "POST "

    .line 220
    .line 221
    invoke-virtual {v0, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 226
    .line 227
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 228
    .line 229
    .line 230
    if-eqz p1, :cond_a

    .line 231
    .line 232
    invoke-interface/range {p1 .. p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    :cond_8
    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 241
    .line 242
    .line 243
    move-result v3

    .line 244
    if-eqz v3, :cond_a

    .line 245
    .line 246
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v3

    .line 250
    check-cast v3, Ljava/util/Map$Entry;

    .line 251
    .line 252
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v8

    .line 256
    check-cast v8, Ljava/lang/String;

    .line 257
    .line 258
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v3

    .line 262
    check-cast v3, Ljava/lang/String;

    .line 263
    .line 264
    if-eqz v3, :cond_8

    .line 265
    .line 266
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 267
    .line 268
    .line 269
    move-result v10

    .line 270
    if-eqz v10, :cond_9

    .line 271
    .line 272
    goto :goto_5

    .line 273
    :cond_9
    invoke-interface {v9, v8, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    goto :goto_5

    .line 277
    :cond_a
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    .line 279
    .line 280
    sget-object v2, Lx9/d1;->a:Lx9/d1;

    .line 281
    .line 282
    iput-object v1, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$0:Ljava/lang/Object;

    .line 283
    .line 284
    const-string v2, "POST"

    .line 285
    .line 286
    iput-object v2, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$1:Ljava/lang/Object;

    .line 287
    .line 288
    iput-object v0, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$2:Ljava/lang/Object;

    .line 289
    .line 290
    iput v7, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->label:I

    .line 291
    .line 292
    const/4 v8, 0x1

    .line 293
    const/4 v10, 0x0

    .line 294
    move-object v7, v2

    .line 295
    const/4 v2, 0x0

    .line 296
    const/4 v3, 0x2

    .line 297
    invoke-virtual/range {v5 .. v12}, Ly9/k;->a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v5

    .line 301
    if-ne v5, v4, :cond_b

    .line 302
    .line 303
    goto/16 :goto_e

    .line 304
    .line 305
    :cond_b
    move-object v6, v1

    .line 306
    move-object v1, v7

    .line 307
    :goto_6
    check-cast v5, Ljk/D;

    .line 308
    .line 309
    if-eqz v5, :cond_c

    .line 310
    .line 311
    :try_start_1
    iget v7, v5, Ljk/D;->d:I

    .line 312
    .line 313
    new-instance v8, Ljava/lang/Integer;

    .line 314
    .line 315
    invoke-direct {v8, v7}, Ljava/lang/Integer;-><init>(I)V

    .line 316
    .line 317
    .line 318
    goto :goto_9

    .line 319
    :goto_7
    move-object v3, v1

    .line 320
    move-object v1, v5

    .line 321
    move-object v5, v6

    .line 322
    goto/16 :goto_d

    .line 323
    .line 324
    :goto_8
    move-object v3, v1

    .line 325
    move-object v1, v5

    .line 326
    move-object v5, v6

    .line 327
    goto :goto_c

    .line 328
    :cond_c
    move-object v8, v2

    .line 329
    :goto_9
    sget-object v7, LNj/Y;->a:LXj/c;

    .line 330
    .line 331
    sget-object v7, LXj/b;->b:LXj/b;

    .line 332
    .line 333
    new-instance v9, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;

    .line 334
    .line 335
    invoke-direct {v9, v5, v0, v8, v2}, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 336
    .line 337
    .line 338
    iput-object v6, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$0:Ljava/lang/Object;

    .line 339
    .line 340
    iput-object v1, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$1:Ljava/lang/Object;

    .line 341
    .line 342
    iput-object v5, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$2:Ljava/lang/Object;

    .line 343
    .line 344
    iput v3, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->label:I

    .line 345
    .line 346
    invoke-static {v7, v9, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 350
    if-ne v3, v4, :cond_d

    .line 351
    .line 352
    goto/16 :goto_e

    .line 353
    .line 354
    :cond_d
    move-object v0, v1

    .line 355
    move-object v1, v5

    .line 356
    move-object v5, v6

    .line 357
    :goto_a
    invoke-virtual {v13, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v0

    .line 361
    if-eqz v0, :cond_f

    .line 362
    .line 363
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 368
    .line 369
    .line 370
    move-result-object v6

    .line 371
    if-ne v0, v6, :cond_f

    .line 372
    .line 373
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 377
    .line 378
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 379
    .line 380
    sget-object v0, LXj/b;->b:LXj/b;

    .line 381
    .line 382
    new-instance v5, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$2;

    .line 383
    .line 384
    invoke-direct {v5, v1, v2}, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$2;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 385
    .line 386
    .line 387
    iput-object v3, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$0:Ljava/lang/Object;

    .line 388
    .line 389
    iput-object v2, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$1:Ljava/lang/Object;

    .line 390
    .line 391
    iput-object v2, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$2:Ljava/lang/Object;

    .line 392
    .line 393
    iput v15, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->label:I

    .line 394
    .line 395
    invoke-static {v0, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    if-ne v0, v4, :cond_e

    .line 400
    .line 401
    goto :goto_e

    .line 402
    :cond_e
    move-object/from16 v16, v3

    .line 403
    .line 404
    move-object v3, v0

    .line 405
    move-object/from16 v0, v16

    .line 406
    .line 407
    :goto_b
    check-cast v3, Lkotlin/Unit;

    .line 408
    .line 409
    return-object v0

    .line 410
    :cond_f
    if-eqz v1, :cond_10

    .line 411
    .line 412
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 413
    .line 414
    .line 415
    :cond_10
    return-object v3

    .line 416
    :catchall_1
    move-exception v0

    .line 417
    goto :goto_7

    .line 418
    :catch_1
    move-exception v0

    .line 419
    goto :goto_8

    .line 420
    :goto_c
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 421
    .line 422
    .line 423
    sget-object v6, Lx9/d1;->a:Lx9/d1;

    .line 424
    .line 425
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 429
    :catchall_2
    move-exception v0

    .line 430
    :goto_d
    invoke-virtual {v13, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 431
    .line 432
    .line 433
    move-result v3

    .line 434
    if-eqz v3, :cond_12

    .line 435
    .line 436
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 437
    .line 438
    .line 439
    move-result-object v3

    .line 440
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 441
    .line 442
    .line 443
    move-result-object v6

    .line 444
    if-ne v3, v6, :cond_12

    .line 445
    .line 446
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 447
    .line 448
    .line 449
    sget-object v3, Lx9/d1;->a:Lx9/d1;

    .line 450
    .line 451
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 452
    .line 453
    sget-object v3, LXj/b;->b:LXj/b;

    .line 454
    .line 455
    new-instance v5, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$3;

    .line 456
    .line 457
    invoke-direct {v5, v1, v2}, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$3;-><init>(Ljk/D;Lkotlin/coroutines/Continuation;)V

    .line 458
    .line 459
    .line 460
    iput-object v0, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$0:Ljava/lang/Object;

    .line 461
    .line 462
    iput-object v2, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$1:Ljava/lang/Object;

    .line 463
    .line 464
    iput-object v2, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->L$2:Ljava/lang/Object;

    .line 465
    .line 466
    iput v14, v12, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$1;->label:I

    .line 467
    .line 468
    invoke-static {v3, v5, v12}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object v3

    .line 472
    if-ne v3, v4, :cond_11

    .line 473
    .line 474
    :goto_e
    return-object v4

    .line 475
    :cond_11
    :goto_f
    check-cast v3, Lkotlin/Unit;

    .line 476
    .line 477
    goto :goto_10

    .line 478
    :cond_12
    if-eqz v1, :cond_13

    .line 479
    .line 480
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 481
    .line 482
    .line 483
    :cond_13
    :goto_10
    throw v0
.end method
