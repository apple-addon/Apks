.class public final synthetic Lcom/apple/android/music/commerce/activities/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/activities/i;->a:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/commerce/activities/i;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 11

    .line 1
    check-cast p1, Ltb/f;

    .line 2
    .line 3
    sget v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0:I

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/i;->a:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v1, p1, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 11
    .line 12
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const-string v3, "content-type"

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const-string v3, "Content-Type"

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    :cond_0
    const-string v3, ""

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move-object v2, v3

    .line 40
    :goto_0
    iget-object p1, p1, Ltb/f;->a:Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    const-string p1, "text/html"

    .line 58
    .line 59
    invoke-virtual {v2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    const/4 v5, 0x0

    .line 64
    const/4 v6, 0x0

    .line 65
    if-eqz p1, :cond_8

    .line 66
    .line 67
    iget-object p0, v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->j0:Lcom/apple/android/music/utils/J0;

    .line 68
    .line 69
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    new-instance p1, Ljava/util/HashMap;

    .line 77
    .line 78
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->iterator()Ljava/util/Iterator;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    :cond_2
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    if-eqz v7, :cond_7

    .line 94
    .line 95
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    check-cast v7, Lkotlin/Pair;

    .line 100
    .line 101
    invoke-virtual {v7}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v8

    .line 105
    check-cast v8, Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v7}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v9

    .line 111
    if-eqz v9, :cond_3

    .line 112
    .line 113
    invoke-virtual {v7}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v7

    .line 121
    goto :goto_2

    .line 122
    :cond_3
    move-object v7, v5

    .line 123
    :goto_2
    const-string v9, "set-cookie"

    .line 124
    .line 125
    invoke-virtual {v8, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 126
    .line 127
    .line 128
    move-result v9

    .line 129
    if-eqz v9, :cond_4

    .line 130
    .line 131
    if-eqz v7, :cond_2

    .line 132
    .line 133
    const-string v8, "wosid-lite=;"

    .line 134
    .line 135
    invoke-virtual {v7, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 136
    .line 137
    .line 138
    move-result v8

    .line 139
    if-nez v8, :cond_2

    .line 140
    .line 141
    invoke-virtual {p0, v4, v7}, Landroid/webkit/CookieManager;->setCookie(Ljava/lang/String;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_4
    invoke-virtual {v8}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v9

    .line 149
    const-string v10, "x-apple"

    .line 150
    .line 151
    invoke-virtual {v9, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 152
    .line 153
    .line 154
    move-result v9

    .line 155
    if-nez v9, :cond_5

    .line 156
    .line 157
    invoke-virtual {v8}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v9

    .line 161
    const-string v10, "expires"

    .line 162
    .line 163
    invoke-virtual {v9, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 164
    .line 165
    .line 166
    move-result v9

    .line 167
    if-eqz v9, :cond_2

    .line 168
    .line 169
    :cond_5
    new-instance v9, Ljava/lang/StringBuilder;

    .line 170
    .line 171
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    const-string v8, "="

    .line 182
    .line 183
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    if-eqz v7, :cond_6

    .line 187
    .line 188
    invoke-virtual {v7}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v7

    .line 192
    goto :goto_3

    .line 193
    :cond_6
    move-object v7, v3

    .line 194
    :goto_3
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v7

    .line 201
    invoke-virtual {p0, v4, v7}, Landroid/webkit/CookieManager;->setCookie(Ljava/lang/String;Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    const-string v8, "Cookie"

    .line 205
    .line 206
    invoke-virtual {p1, v8, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    goto :goto_1

    .line 210
    :cond_7
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    iget-object p0, v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->j0:Lcom/apple/android/music/utils/J0;

    .line 214
    .line 215
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 216
    .line 217
    .line 218
    invoke-static {v1}, Lcom/apple/android/music/utils/J0;->a(Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/HashMap;

    .line 219
    .line 220
    .line 221
    move-result-object p0

    .line 222
    invoke-virtual {v0, v4, v6, p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->r0(Ljava/lang/String;ZLjava/util/HashMap;)V

    .line 223
    .line 224
    .line 225
    goto/16 :goto_6

    .line 226
    .line 227
    :cond_8
    const-string p1, "text/xml"

    .line 228
    .line 229
    invoke-virtual {v2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 230
    .line 231
    .line 232
    move-result p1

    .line 233
    iget-object p0, p0, Lcom/apple/android/music/commerce/activities/i;->b:Ljava/lang/String;

    .line 234
    .line 235
    if-eqz p1, :cond_a

    .line 236
    .line 237
    new-instance p1, Ljava/util/HashMap;

    .line 238
    .line 239
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p1}, Ljava/util/HashMap;->isEmpty()Z

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    if-eqz v1, :cond_9

    .line 247
    .line 248
    goto :goto_4

    .line 249
    :cond_9
    move-object v5, p1

    .line 250
    :goto_4
    const-string p1, "url"

    .line 251
    .line 252
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    new-instance p1, Lkb/G;

    .line 256
    .line 257
    const-string v1, "GET"

    .line 258
    .line 259
    invoke-direct {p1, v1, p0, v5}, Lkb/G;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V

    .line 260
    .line 261
    .line 262
    new-instance v1, LMh/a;

    .line 263
    .line 264
    invoke-direct {v1, p1}, LMh/a;-><init>(Lzh/p;)V

    .line 265
    .line 266
    .line 267
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    invoke-virtual {v1, p1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    new-instance v1, Lcom/apple/android/music/commerce/activities/m;

    .line 276
    .line 277
    invoke-direct {v1, v0, p0}, Lcom/apple/android/music/commerce/activities/m;-><init>(Landroid/content/ContextWrapper;Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 281
    .line 282
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 283
    .line 284
    .line 285
    new-instance v2, LI3/F;

    .line 286
    .line 287
    const/4 v3, 0x5

    .line 288
    invoke-direct {v2, v0, v3}, LI3/F;-><init>(Ljava/lang/Object;I)V

    .line 289
    .line 290
    .line 291
    iput-object v2, p0, Lcom/apple/android/music/common/D0;->a:LDh/e;

    .line 292
    .line 293
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 294
    .line 295
    .line 296
    move-result-object p0

    .line 297
    invoke-virtual {p1, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 298
    .line 299
    .line 300
    goto :goto_6

    .line 301
    :cond_a
    const-string p1, "application/json"

    .line 302
    .line 303
    invoke-virtual {v2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 304
    .line 305
    .line 306
    move-result p1

    .line 307
    if-eqz p1, :cond_e

    .line 308
    .line 309
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object p1

    .line 313
    if-eqz p1, :cond_d

    .line 314
    .line 315
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 316
    .line 317
    .line 318
    move-result v1

    .line 319
    if-eqz v1, :cond_b

    .line 320
    .line 321
    goto :goto_5

    .line 322
    :cond_b
    sget-object v1, Lcom/apple/android/music/utils/StoreListener;->a:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 323
    .line 324
    new-instance v1, LG7/a$a;

    .line 325
    .line 326
    invoke-direct {v1, p0, p1}, LG7/a$a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    sget-object p0, Lcom/apple/android/music/utils/StoreListener;->e:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 330
    .line 331
    if-eqz p0, :cond_c

    .line 332
    .line 333
    invoke-virtual {p0}, Landroidx/lifecycle/H;->hasActiveObservers()Z

    .line 334
    .line 335
    .line 336
    :cond_c
    invoke-virtual {v1}, LG7/a$a;->toString()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    if-eqz p0, :cond_f

    .line 340
    .line 341
    invoke-virtual {p0, v1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->postEvent(Ljava/lang/Object;)V

    .line 342
    .line 343
    .line 344
    goto :goto_6

    .line 345
    :cond_d
    :goto_5
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 346
    .line 347
    .line 348
    move-result-object p1

    .line 349
    new-instance v1, Lcom/apple/android/music/commerce/events/OpenAppInternalUriEvent;

    .line 350
    .line 351
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 352
    .line 353
    .line 354
    move-result-object p0

    .line 355
    invoke-direct {v1, p0}, Lcom/apple/android/music/commerce/events/OpenAppInternalUriEvent;-><init>(Landroid/net/Uri;)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {p1, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->finish()V

    .line 362
    .line 363
    .line 364
    goto :goto_6

    .line 365
    :cond_e
    invoke-virtual {v0, v6}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 366
    .line 367
    .line 368
    :cond_f
    :goto_6
    invoke-virtual {v0, v6}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 369
    .line 370
    .line 371
    return-void
.end method
