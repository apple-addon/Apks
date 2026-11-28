.class public final Le7/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le7/l$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le7/l;->a:Landroid/content/Context;

    .line 5
    .line 6
    sget-object p1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 7
    .line 8
    const-class v0, Le7/l;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1}, Lvi/d;->i()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Le7/l;->b:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method

.method public static a(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;)Lcom/apple/android/music/storeapi/modelprivate/Request$Method;
    .locals 1

    .line 1
    sget-object v0, Le7/l$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    new-instance p0, Lai/n;

    .line 13
    .line 14
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0

    .line 18
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->Trace:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 19
    .line 20
    return-object p0

    .line 21
    :pswitch_1
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->Put:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_2
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->Patch:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 25
    .line 26
    return-object p0

    .line 27
    :pswitch_3
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->Options:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 28
    .line 29
    return-object p0

    .line 30
    :pswitch_4
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->Head:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_5
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->Delete:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_6
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->Connect:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_7
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 40
    .line 41
    return-object p0

    .line 42
    :pswitch_8
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_data_0
    .packed-switch 0x1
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


# virtual methods
.method public final shutdown()V
    .locals 0

    .line 1
    return-void
.end method

.method public final submitRequest(Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;Ljava/lang/Iterable;[BILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;",
            "Ljava/lang/Iterable<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;[BI",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    move-object/from16 v6, p4

    .line 4
    .line 5
    move-object/from16 v1, p6

    .line 6
    .line 7
    instance-of v2, v1, Le7/l$b;

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    move-object v2, v1

    .line 12
    check-cast v2, Le7/l$b;

    .line 13
    .line 14
    iget v3, v2, Le7/l$b;->e:I

    .line 15
    .line 16
    const/high16 v4, -0x80000000

    .line 17
    .line 18
    and-int v5, v3, v4

    .line 19
    .line 20
    if-eqz v5, :cond_0

    .line 21
    .line 22
    sub-int/2addr v3, v4

    .line 23
    iput v3, v2, Le7/l$b;->e:I

    .line 24
    .line 25
    :goto_0
    move-object v7, v2

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    new-instance v2, Le7/l$b;

    .line 28
    .line 29
    invoke-direct {v2, p0, v1}, Le7/l$b;-><init>(Le7/l;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :goto_1
    iget-object v1, v7, Le7/l$b;->c:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v8, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v2, v7, Le7/l$b;->e:I

    .line 38
    .line 39
    const/16 v9, 0xa

    .line 40
    .line 41
    const/4 v10, 0x1

    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    if-ne v2, v10, :cond_1

    .line 45
    .line 46
    iget-object p0, v7, Le7/l$b;->b:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;

    .line 47
    .line 48
    iget-object p1, v7, Le7/l$b;->a:Le7/l;

    .line 49
    .line 50
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    move-object v12, v1

    .line 54
    move-object v1, p0

    .line 55
    move-object p0, p1

    .line 56
    move-object p1, v12

    .line 57
    goto/16 :goto_7

    .line 58
    .line 59
    :catch_0
    move-exception v0

    .line 60
    move-object p0, v0

    .line 61
    goto/16 :goto_9

    .line 62
    .line 63
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 64
    .line 65
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 66
    .line 67
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p0

    .line 71
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :try_start_1
    const-string v1, "<this>"

    .line 75
    .line 76
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    instance-of v1, v0, Ljava/util/Collection;

    .line 80
    .line 81
    const/4 v11, 0x0

    .line 82
    if-eqz v1, :cond_3

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Ljava/util/Collection;

    .line 86
    .line 87
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 88
    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    move v2, v11

    .line 96
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    if-eqz v3, :cond_5

    .line 101
    .line 102
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    add-int/2addr v2, v10

    .line 106
    if-ltz v2, :cond_4

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_4
    invoke-static {}, Lbi/o;->y()V

    .line 110
    .line 111
    .line 112
    const/4 p1, 0x0

    .line 113
    throw p1

    .line 114
    :cond_5
    :goto_3
    if-eqz v6, :cond_6

    .line 115
    .line 116
    array-length v1, v6

    .line 117
    new-instance v2, Ljava/lang/Integer;

    .line 118
    .line 119
    invoke-direct {v2, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 120
    .line 121
    .line 122
    goto :goto_5

    .line 123
    :goto_4
    move-object v12, p1

    .line 124
    move-object p1, p0

    .line 125
    move-object p0, v12

    .line 126
    goto/16 :goto_9

    .line 127
    .line 128
    :catch_1
    move-exception v0

    .line 129
    move-object p1, v0

    .line 130
    goto :goto_4

    .line 131
    :cond_6
    :goto_5
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    const-string v1, ",   "

    .line 135
    .line 136
    const/16 v5, 0x3e

    .line 137
    .line 138
    const/4 v2, 0x0

    .line 139
    const/4 v3, 0x0

    .line 140
    const/4 v4, 0x0

    .line 141
    invoke-static/range {v0 .. v5}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    new-instance v1, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;

    .line 145
    .line 146
    invoke-direct {v1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;-><init>()V

    .line 147
    .line 148
    .line 149
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    new-instance v2, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 154
    .line 155
    invoke-direct {v2}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;-><init>()V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v2, p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setUri(Landroid/net/Uri;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-virtual {p1, v11}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->followRedirects(Z)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-static {p2}, Le7/l;->a(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;)Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    invoke-virtual {p1, p2}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setMethod(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-static {v0, v9}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 175
    .line 176
    .line 177
    move-result p2

    .line 178
    invoke-static {p2}, Lbi/G;->n(I)I

    .line 179
    .line 180
    .line 181
    move-result p2

    .line 182
    const/16 v2, 0x10

    .line 183
    .line 184
    if-ge p2, v2, :cond_7

    .line 185
    .line 186
    move p2, v2

    .line 187
    :cond_7
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 188
    .line 189
    invoke-direct {v2, p2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 190
    .line 191
    .line 192
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 193
    .line 194
    .line 195
    move-result-object p2

    .line 196
    :goto_6
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    if-eqz v0, :cond_8

    .line 201
    .line 202
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    check-cast v0, Lkotlin/Pair;

    .line 207
    .line 208
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    invoke-virtual {v0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    check-cast v0, Ljava/lang/String;

    .line 217
    .line 218
    invoke-virtual {v0}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    new-instance v4, Lkotlin/Pair;

    .line 223
    .line 224
    invoke-direct {v4, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v4}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    invoke-virtual {v4}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v3

    .line 235
    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    goto :goto_6

    .line 239
    :cond_8
    invoke-virtual {p1, v2}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->addHeaders(Ljava/util/Map;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    invoke-virtual {p1, v6}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setBodyOptional([B)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    invoke-virtual {p1, v10}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->enableCache(Z)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    invoke-virtual {p1, v10}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->enforceIdmsOidPinning(Z)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    const-string p2, "okhttp3_listener"

    .line 256
    .line 257
    invoke-virtual {p1, p2, v1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->tagger(Ljava/lang/String;Ljava/lang/Object;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->build()Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    iput-object p0, v7, Le7/l$b;->a:Le7/l;

    .line 266
    .line 267
    iput-object v1, v7, Le7/l$b;->b:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;

    .line 268
    .line 269
    iput v10, v7, Le7/l$b;->e:I

    .line 270
    .line 271
    sget-object p2, Lsb/d;->a:Lsb/d$b;

    .line 272
    .line 273
    invoke-static {}, Lsb/d$a;->a()Lsb/c;

    .line 274
    .line 275
    .line 276
    move-result-object p2

    .line 277
    invoke-interface {p2, p1, v7}, Lsb/c;->a(Lcom/apple/android/music/storeapi/modelprivate/Request;Lgi/c;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object p1

    .line 281
    if-ne p1, v8, :cond_9

    .line 282
    .line 283
    return-object v8

    .line 284
    :cond_9
    :goto_7
    check-cast p1, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 285
    .line 286
    iget-object p2, p0, Le7/l;->b:Ljava/lang/String;

    .line 287
    .line 288
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    const-string v3, ",   "

    .line 293
    .line 294
    const/16 v7, 0x3e

    .line 295
    .line 296
    const/4 v4, 0x0

    .line 297
    const/4 v5, 0x0

    .line 298
    const/4 v6, 0x0

    .line 299
    invoke-static/range {v2 .. v7}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getStatusCode()I

    .line 303
    .line 304
    .line 305
    move-result p2

    .line 306
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    new-instance v2, Ljava/util/ArrayList;

    .line 311
    .line 312
    invoke-static {v0, v9}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 313
    .line 314
    .line 315
    move-result v3

    .line 316
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 317
    .line 318
    .line 319
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 324
    .line 325
    .line 326
    move-result v3

    .line 327
    if-eqz v3, :cond_a

    .line 328
    .line 329
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v3

    .line 333
    check-cast v3, Lkotlin/Pair;

    .line 334
    .line 335
    invoke-virtual {v3}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v4

    .line 339
    invoke-virtual {v3}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v3

    .line 347
    new-instance v5, Lkotlin/Pair;

    .line 348
    .line 349
    invoke-direct {v5, v4, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    goto :goto_8

    .line 356
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getBody()[B

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    iget-object v3, p0, Le7/l;->a:Landroid/content/Context;

    .line 361
    .line 362
    invoke-virtual {v1, v3}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->getMetrics(Landroid/content/Context;)Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 363
    .line 364
    .line 365
    move-result-object v1

    .line 366
    new-instance v3, Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;

    .line 367
    .line 368
    invoke-direct {v3, p2, v2, v0, v1}, Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;-><init>(ILjava/lang/Iterable;[BLcom/apple/mediaservices/amskit/network/HTTPMetrics;)V

    .line 369
    .line 370
    .line 371
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getStatusCode()I

    .line 372
    .line 373
    .line 374
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 375
    .line 376
    .line 377
    move-result-object p2

    .line 378
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->count()I

    .line 379
    .line 380
    .line 381
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getBody()[B

    .line 382
    .line 383
    .line 384
    move-result-object p1

    .line 385
    array-length p0, p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 386
    return-object v3

    .line 387
    :goto_9
    iget-object p1, p1, Le7/l;->b:Ljava/lang/String;

    .line 388
    .line 389
    throw p0
.end method
