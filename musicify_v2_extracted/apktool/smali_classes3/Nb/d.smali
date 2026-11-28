.class public final LNb/d;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lgi/c;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p0, LNb/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LNb/c;

    .line 7
    .line 8
    iget v1, v0, LNb/c;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LNb/c;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LNb/c;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LNb/c;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LNb/c;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object v0, v0, LNb/c;->a:Lcom/apple/android/music/storeapi/model/responses/subscription/FairplaySubscriptionStatus$Companion;

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_4

    .line 42
    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->activeAccount()Lcom/apple/android/music/storeapi/model/Account;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-eqz p0, :cond_a

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Account;->getDsid()J

    .line 69
    .line 70
    .line 71
    move-result-wide v4

    .line 72
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/subscription/FairplaySubscriptionStatus;->Companion:Lcom/apple/android/music/storeapi/model/responses/subscription/FairplaySubscriptionStatus$Companion;

    .line 73
    .line 74
    new-instance v2, Ltb/c$a;

    .line 75
    .line 76
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 77
    .line 78
    .line 79
    const-string v6, "getSubscriptionStatus"

    .line 80
    .line 81
    iput-object v6, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 82
    .line 83
    sget-object v6, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 84
    .line 85
    invoke-virtual {v2, v6}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 86
    .line 87
    .line 88
    const-string v6, "Content-Type"

    .line 89
    .line 90
    const-string v7, "application/json"

    .line 91
    .line 92
    invoke-virtual {v2, v6, v7}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    const/4 v6, 0x0

    .line 96
    :try_start_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    invoke-virtual {v7}, Llb/b;->h()Llb/b$b;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    iget-object v7, v7, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 105
    .line 106
    sget-object v8, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 107
    .line 108
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    sget-wide v8, Lcom/apple/android/music/foothill/javanative/ADIInterface;->f:J

    .line 112
    .line 113
    invoke-virtual {v7, v8, v9}, Lcom/apple/android/music/foothill/impl/a;->a(J)LS8/a;

    .line 114
    .line 115
    .line 116
    move-result-object v7
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 117
    goto :goto_1

    .line 118
    :catch_0
    move-object v7, v6

    .line 119
    :goto_1
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    if-eqz v7, :cond_4

    .line 123
    .line 124
    iget-object v7, v7, LS8/a;->a:[B

    .line 125
    .line 126
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 127
    .line 128
    .line 129
    move-result-object v8

    .line 130
    invoke-virtual {v8}, Llb/b;->h()Llb/b$b;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    iget-object v8, v8, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 135
    .line 136
    sget-object v9, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 137
    .line 138
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    .line 140
    .line 141
    sget-wide v9, Lcom/apple/android/music/foothill/javanative/ADIInterface;->b:J

    .line 142
    .line 143
    long-to-int v9, v9

    .line 144
    invoke-virtual {v8, v4, v5, v7, v9}, Lcom/apple/android/music/foothill/impl/e;->j(J[BI)[B

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    invoke-static {v4}, Lcom/apple/android/music/storeapi/bplist/e;->b([B)[B

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    invoke-static {v4}, LGj/w;->w([B)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 157
    .line 158
    .line 159
    move-result v5

    .line 160
    if-nez v5, :cond_3

    .line 161
    .line 162
    goto :goto_2

    .line 163
    :cond_3
    move-object v6, v4

    .line 164
    :cond_4
    :goto_2
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    invoke-virtual {v4}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    invoke-virtual {v4}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    new-instance v5, Lkotlin/Pair;

    .line 177
    .line 178
    const-string v7, "guid"

    .line 179
    .line 180
    invoke-direct {v5, v7, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    if-nez v6, :cond_5

    .line 184
    .line 185
    const-string v6, ""

    .line 186
    .line 187
    :cond_5
    new-instance v4, Lkotlin/Pair;

    .line 188
    .line 189
    const-string v7, "sbsync"

    .line 190
    .line 191
    invoke-direct {v4, v7, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 195
    .line 196
    new-instance v7, Lkotlin/Pair;

    .line 197
    .line 198
    const-string v8, "isRequestingSlot"

    .line 199
    .line 200
    invoke-direct {v7, v8, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    filled-new-array {v5, v4, v7}, [Lkotlin/Pair;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    invoke-static {v4}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    new-instance v5, Ljava/util/LinkedHashMap;

    .line 212
    .line 213
    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v4}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 217
    .line 218
    .line 219
    move-result-object v4

    .line 220
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    :cond_6
    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 225
    .line 226
    .line 227
    move-result v6

    .line 228
    if-eqz v6, :cond_8

    .line 229
    .line 230
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v6

    .line 234
    check-cast v6, Ljava/util/Map$Entry;

    .line 235
    .line 236
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v7

    .line 240
    instance-of v8, v7, Ljava/lang/String;

    .line 241
    .line 242
    if-eqz v8, :cond_7

    .line 243
    .line 244
    check-cast v7, Ljava/lang/CharSequence;

    .line 245
    .line 246
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    .line 247
    .line 248
    .line 249
    move-result v7

    .line 250
    if-lez v7, :cond_6

    .line 251
    .line 252
    :cond_7
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v7

    .line 256
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v6

    .line 260
    invoke-virtual {v5, v7, v6}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    goto :goto_3

    .line 264
    :cond_8
    new-instance v4, Lcom/google/gson/Gson;

    .line 265
    .line 266
    invoke-direct {v4}, Lcom/google/gson/Gson;-><init>()V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v4, v5}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v4

    .line 273
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 274
    .line 275
    .line 276
    sget-object v5, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 277
    .line 278
    invoke-virtual {v4, v5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 279
    .line 280
    .line 281
    move-result-object v4

    .line 282
    const-string v5, "getBytes(...)"

    .line 283
    .line 284
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v2, v4}, Ltb/c$a;->b([B)V

    .line 288
    .line 289
    .line 290
    iget-object v4, v2, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 291
    .line 292
    const/16 v5, 0xfa0

    .line 293
    .line 294
    invoke-virtual {v4, v5}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setConnectTimeout(I)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v4, v5}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setReadTimeout(I)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 298
    .line 299
    .line 300
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 301
    .line 302
    .line 303
    move-result-object v2

    .line 304
    iput-object p0, v0, LNb/c;->a:Lcom/apple/android/music/storeapi/model/responses/subscription/FairplaySubscriptionStatus$Companion;

    .line 305
    .line 306
    iput v3, v0, LNb/c;->c:I

    .line 307
    .line 308
    invoke-static {v2, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    if-ne v0, v1, :cond_9

    .line 313
    .line 314
    return-object v1

    .line 315
    :cond_9
    move-object v11, v0

    .line 316
    move-object v0, p0

    .line 317
    move-object p0, v11

    .line 318
    :goto_4
    check-cast p0, Ltb/f;

    .line 319
    .line 320
    invoke-virtual {v0, p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/FairplaySubscriptionStatus$Companion;->toFairplaySubscriptionStatus(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/subscription/FairplaySubscriptionStatus;

    .line 321
    .line 322
    .line 323
    move-result-object p0

    .line 324
    return-object p0

    .line 325
    :cond_a
    new-instance p0, Ljava/io/IOException;

    .line 326
    .line 327
    const-string v0, "Cannot retrieve active account"

    .line 328
    .line 329
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    throw p0
.end method
