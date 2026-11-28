.class public final synthetic Lru/rustore/sdk/pay/internal/fk$a;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/fk;->a(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/mk;)V
    .locals 6

    .line 1
    const-string v4, "handlePostMessage"

    .line 2
    .line 3
    const-string v5, "handlePostMessage(Ljava/lang/String;)V"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const-class v2, Lru/rustore/sdk/pay/internal/mk;

    .line 7
    .line 8
    move-object v0, p0

    .line 9
    move-object v3, p1

    .line 10
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/FunctionReference;-><init>(ILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    const-string v0, "operatorName"

    .line 2
    .line 3
    const-string v1, "action"

    .line 4
    .line 5
    check-cast p1, Ljava/lang/String;

    .line 6
    .line 7
    const-string v2, "p0"

    .line 8
    .line 9
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v2, p0, Lkotlin/jvm/internal/CallableReference;->receiver:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lru/rustore/sdk/pay/internal/mk;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/mk;->c:Lru/rustore/sdk/pay/internal/h7;

    .line 20
    .line 21
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 22
    .line 23
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 24
    .line 25
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 26
    .line 27
    if-nez v3, :cond_0

    .line 28
    .line 29
    goto/16 :goto_4

    .line 30
    .line 31
    :cond_0
    iget-object v4, v2, Lru/rustore/sdk/pay/internal/mk;->g:Lru/rustore/sdk/pay/internal/zc;

    .line 32
    .line 33
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    new-instance v4, Lorg/json/JSONObject;

    .line 37
    .line 38
    invoke-direct {v4, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :try_start_0
    const-string p1, "type"

    .line 42
    .line 43
    invoke-virtual {v4, p1}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const-string v5, "billing"

    .line 48
    .line 49
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-nez p1, :cond_1

    .line 54
    .line 55
    sget-object p1, Lru/rustore/sdk/pay/internal/yc$f;->a:Lru/rustore/sdk/pay/internal/yc$f;

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :catchall_0
    move-exception p1

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    invoke-virtual {v4, v1}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const-string v5, "mkPhoneFormShown"

    .line 65
    .line 66
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-eqz p1, :cond_2

    .line 71
    .line 72
    sget-object p1, Lru/rustore/sdk/pay/internal/yc$a;->a:Lru/rustore/sdk/pay/internal/yc$a;

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_2
    invoke-virtual {v4, v1}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    const-string v5, "mkPhoneValidationError"

    .line 80
    .line 81
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_3

    .line 86
    .line 87
    sget-object p1, Lru/rustore/sdk/pay/internal/yc$c;->a:Lru/rustore/sdk/pay/internal/yc$c;

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    invoke-virtual {v4, v1}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    const-string v5, "mkPhoneFormSubmit"

    .line 95
    .line 96
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-eqz p1, :cond_4

    .line 101
    .line 102
    const-string p1, "action_params"

    .line 103
    .line 104
    invoke-virtual {v4, p1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    const-string v1, "Unknown operator"

    .line 109
    .line 110
    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    new-instance v1, Lru/rustore/sdk/pay/internal/yc$b;

    .line 115
    .line 116
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/yc$b;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    move-object p1, v1

    .line 120
    goto :goto_1

    .line 121
    :cond_4
    invoke-virtual {v4, v1}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    const-string v5, "mkOtpValidationError"

    .line 126
    .line 127
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    if-eqz p1, :cond_5

    .line 132
    .line 133
    sget-object p1, Lru/rustore/sdk/pay/internal/yc$e;->a:Lru/rustore/sdk/pay/internal/yc$e;

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_5
    invoke-virtual {v4, v1}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    const-string v1, "mkResendOtpSms"

    .line 141
    .line 142
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    if-eqz p1, :cond_6

    .line 147
    .line 148
    sget-object p1, Lru/rustore/sdk/pay/internal/yc$d;->a:Lru/rustore/sdk/pay/internal/yc$d;

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_6
    sget-object p1, Lru/rustore/sdk/pay/internal/yc$f;->a:Lru/rustore/sdk/pay/internal/yc$f;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :goto_0
    invoke-static {p1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    :goto_1
    invoke-static {p1}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    if-nez v1, :cond_7

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_7
    sget-object p1, Lru/rustore/sdk/pay/internal/yc$f;->a:Lru/rustore/sdk/pay/internal/yc$f;

    .line 166
    .line 167
    :goto_2
    check-cast p1, Lru/rustore/sdk/pay/internal/yc;

    .line 168
    .line 169
    instance-of v1, v3, Lru/rustore/sdk/pay/internal/j$a;

    .line 170
    .line 171
    if-eqz v1, :cond_9

    .line 172
    .line 173
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/mk;->d:Lru/rustore/sdk/pay/internal/u7;

    .line 174
    .line 175
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 176
    .line 177
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 178
    .line 179
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 180
    .line 181
    if-nez v1, :cond_8

    .line 182
    .line 183
    goto/16 :goto_4

    .line 184
    .line 185
    :cond_8
    new-instance v3, Lkotlin/Triple;

    .line 186
    .line 187
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 188
    .line 189
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 190
    .line 191
    sget-object v5, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    .line 192
    .line 193
    invoke-direct {v3, v4, v1, v5}, Lkotlin/Triple;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lru/rustore/sdk/pay/internal/t;)V

    .line 194
    .line 195
    .line 196
    goto :goto_3

    .line 197
    :cond_9
    instance-of v1, v3, Lru/rustore/sdk/pay/internal/j$b;

    .line 198
    .line 199
    if-eqz v1, :cond_b

    .line 200
    .line 201
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/mk;->e:Lru/rustore/sdk/pay/internal/n7;

    .line 202
    .line 203
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 204
    .line 205
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 206
    .line 207
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 208
    .line 209
    if-nez v1, :cond_a

    .line 210
    .line 211
    goto/16 :goto_4

    .line 212
    .line 213
    :cond_a
    new-instance v3, Lkotlin/Triple;

    .line 214
    .line 215
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 216
    .line 217
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 218
    .line 219
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 220
    .line 221
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    invoke-direct {v3, v4, v5, v1}, Lkotlin/Triple;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lru/rustore/sdk/pay/internal/t;)V

    .line 226
    .line 227
    .line 228
    goto :goto_3

    .line 229
    :cond_b
    instance-of v1, v3, Lru/rustore/sdk/pay/internal/j$c;

    .line 230
    .line 231
    if-eqz v1, :cond_12

    .line 232
    .line 233
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/mk;->e:Lru/rustore/sdk/pay/internal/n7;

    .line 234
    .line 235
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 236
    .line 237
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 238
    .line 239
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 240
    .line 241
    if-nez v1, :cond_c

    .line 242
    .line 243
    goto/16 :goto_4

    .line 244
    .line 245
    :cond_c
    new-instance v3, Lkotlin/Triple;

    .line 246
    .line 247
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 248
    .line 249
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 250
    .line 251
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 252
    .line 253
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    invoke-direct {v3, v4, v5, v1}, Lkotlin/Triple;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lru/rustore/sdk/pay/internal/t;)V

    .line 258
    .line 259
    .line 260
    :goto_3
    invoke-virtual {v3}, Lkotlin/Triple;->component1()Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    check-cast v1, Lru/rustore/sdk/pay/model/InvoiceId;

    .line 265
    .line 266
    invoke-virtual {v3}, Lkotlin/Triple;->component2()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v4

    .line 270
    check-cast v4, Lru/rustore/sdk/pay/model/PurchaseId;

    .line 271
    .line 272
    invoke-virtual {v3}, Lkotlin/Triple;->component3()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    check-cast v3, Lru/rustore/sdk/pay/internal/t;

    .line 277
    .line 278
    sget-object v5, Lru/rustore/sdk/pay/internal/yc$a;->a:Lru/rustore/sdk/pay/internal/yc$a;

    .line 279
    .line 280
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v5

    .line 284
    const-string v6, "mobile"

    .line 285
    .line 286
    const-string v7, "method_type"

    .line 287
    .line 288
    const-string v8, "rustore_payment"

    .line 289
    .line 290
    const-string v9, "analyticsProductType"

    .line 291
    .line 292
    const-string v10, "purchaseId"

    .line 293
    .line 294
    const-string v11, "invoiceId"

    .line 295
    .line 296
    if-eqz v5, :cond_d

    .line 297
    .line 298
    iget-object p1, v2, Lru/rustore/sdk/pay/internal/mk;->h:Lru/rustore/sdk/pay/internal/ek;

    .line 299
    .line 300
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 301
    .line 302
    .line 303
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    invoke-static {v1, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    invoke-static {v4, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 313
    .line 314
    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 315
    .line 316
    .line 317
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/ek;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 318
    .line 319
    invoke-virtual {v2}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    invoke-virtual {v0, v2}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 324
    .line 325
    .line 326
    iget-object v2, v3, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 327
    .line 328
    invoke-static {v0, v8, v2, v1, v11}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v1

    .line 335
    invoke-virtual {v0, v10, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    invoke-virtual {v0, v7, v6}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ek;->b:Lru/rustore/sdk/pay/internal/v;

    .line 346
    .line 347
    const-string v1, "PaySheetPhoneNumberOpened"

    .line 348
    .line 349
    invoke-virtual {p1, v1, v0}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 350
    .line 351
    .line 352
    goto/16 :goto_4

    .line 353
    .line 354
    :cond_d
    instance-of v5, p1, Lru/rustore/sdk/pay/internal/yc$b;

    .line 355
    .line 356
    if-eqz v5, :cond_e

    .line 357
    .line 358
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/mk;->h:Lru/rustore/sdk/pay/internal/ek;

    .line 359
    .line 360
    check-cast p1, Lru/rustore/sdk/pay/internal/yc$b;

    .line 361
    .line 362
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/yc$b;->a:Ljava/lang/String;

    .line 363
    .line 364
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 365
    .line 366
    .line 367
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    invoke-static {v1, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    invoke-static {v4, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 380
    .line 381
    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 382
    .line 383
    .line 384
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/ek;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 385
    .line 386
    invoke-virtual {v5}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 387
    .line 388
    .line 389
    move-result-object v5

    .line 390
    invoke-virtual {v0, v5}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 391
    .line 392
    .line 393
    const-string v5, "operator"

    .line 394
    .line 395
    invoke-virtual {v0, v5, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    iget-object p1, v3, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 399
    .line 400
    invoke-static {v0, v8, p1, v1, v11}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object p1

    .line 407
    invoke-virtual {v0, v10, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    invoke-virtual {v0, v7, v6}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 414
    .line 415
    .line 416
    move-result-object p1

    .line 417
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/ek;->b:Lru/rustore/sdk/pay/internal/v;

    .line 418
    .line 419
    const-string v1, "PaySheetPhoneNumberConfirmed"

    .line 420
    .line 421
    invoke-virtual {v0, v1, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 422
    .line 423
    .line 424
    goto/16 :goto_4

    .line 425
    .line 426
    :cond_e
    sget-object v0, Lru/rustore/sdk/pay/internal/yc$d;->a:Lru/rustore/sdk/pay/internal/yc$d;

    .line 427
    .line 428
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 429
    .line 430
    .line 431
    move-result v0

    .line 432
    if-eqz v0, :cond_f

    .line 433
    .line 434
    iget-object p1, v2, Lru/rustore/sdk/pay/internal/mk;->h:Lru/rustore/sdk/pay/internal/ek;

    .line 435
    .line 436
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 437
    .line 438
    .line 439
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 440
    .line 441
    .line 442
    invoke-static {v1, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 443
    .line 444
    .line 445
    invoke-static {v4, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 449
    .line 450
    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 451
    .line 452
    .line 453
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/ek;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 454
    .line 455
    invoke-virtual {v2}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 456
    .line 457
    .line 458
    move-result-object v2

    .line 459
    invoke-virtual {v0, v2}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 460
    .line 461
    .line 462
    iget-object v2, v3, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 463
    .line 464
    invoke-static {v0, v8, v2, v1, v11}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v1

    .line 471
    invoke-virtual {v0, v10, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 472
    .line 473
    .line 474
    invoke-virtual {v0, v7, v6}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 478
    .line 479
    .line 480
    move-result-object v0

    .line 481
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ek;->b:Lru/rustore/sdk/pay/internal/v;

    .line 482
    .line 483
    const-string v1, "PaySheetPhoneNumberCodeAgain"

    .line 484
    .line 485
    invoke-virtual {p1, v1, v0}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 486
    .line 487
    .line 488
    goto/16 :goto_4

    .line 489
    .line 490
    :cond_f
    sget-object v0, Lru/rustore/sdk/pay/internal/yc$c;->a:Lru/rustore/sdk/pay/internal/yc$c;

    .line 491
    .line 492
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 493
    .line 494
    .line 495
    move-result v0

    .line 496
    const-string v5, "PaySheetPhoneNumberError"

    .line 497
    .line 498
    const-string v12, "error_message"

    .line 499
    .line 500
    if-eqz v0, :cond_10

    .line 501
    .line 502
    iget-object p1, v2, Lru/rustore/sdk/pay/internal/mk;->h:Lru/rustore/sdk/pay/internal/ek;

    .line 503
    .line 504
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 505
    .line 506
    .line 507
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 508
    .line 509
    .line 510
    invoke-static {v1, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    invoke-static {v4, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 514
    .line 515
    .line 516
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 517
    .line 518
    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 519
    .line 520
    .line 521
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/ek;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 522
    .line 523
    invoke-virtual {v2}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 524
    .line 525
    .line 526
    move-result-object v2

    .line 527
    invoke-virtual {v0, v2}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 528
    .line 529
    .line 530
    iget-object v2, v3, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 531
    .line 532
    invoke-static {v0, v8, v2, v1, v11}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 533
    .line 534
    .line 535
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 536
    .line 537
    .line 538
    move-result-object v1

    .line 539
    invoke-virtual {v0, v10, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 540
    .line 541
    .line 542
    invoke-virtual {v0, v7, v6}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 543
    .line 544
    .line 545
    const-string v1, "Invalid phone number"

    .line 546
    .line 547
    invoke-virtual {v0, v12, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 548
    .line 549
    .line 550
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 551
    .line 552
    .line 553
    move-result-object v0

    .line 554
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ek;->b:Lru/rustore/sdk/pay/internal/v;

    .line 555
    .line 556
    invoke-virtual {p1, v5, v0}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 557
    .line 558
    .line 559
    goto :goto_4

    .line 560
    :cond_10
    sget-object v0, Lru/rustore/sdk/pay/internal/yc$e;->a:Lru/rustore/sdk/pay/internal/yc$e;

    .line 561
    .line 562
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 563
    .line 564
    .line 565
    move-result v0

    .line 566
    if-eqz v0, :cond_11

    .line 567
    .line 568
    iget-object p1, v2, Lru/rustore/sdk/pay/internal/mk;->h:Lru/rustore/sdk/pay/internal/ek;

    .line 569
    .line 570
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 571
    .line 572
    .line 573
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 574
    .line 575
    .line 576
    invoke-static {v1, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 577
    .line 578
    .line 579
    invoke-static {v4, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 580
    .line 581
    .line 582
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 583
    .line 584
    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 585
    .line 586
    .line 587
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/ek;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 588
    .line 589
    invoke-virtual {v2}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 590
    .line 591
    .line 592
    move-result-object v2

    .line 593
    invoke-virtual {v0, v2}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 594
    .line 595
    .line 596
    iget-object v2, v3, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 597
    .line 598
    invoke-static {v0, v8, v2, v1, v11}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 599
    .line 600
    .line 601
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 602
    .line 603
    .line 604
    move-result-object v1

    .line 605
    invoke-virtual {v0, v10, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    invoke-virtual {v0, v7, v6}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 609
    .line 610
    .line 611
    const-string v1, "Invalid confirmation code"

    .line 612
    .line 613
    invoke-virtual {v0, v12, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 614
    .line 615
    .line 616
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 617
    .line 618
    .line 619
    move-result-object v0

    .line 620
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ek;->b:Lru/rustore/sdk/pay/internal/v;

    .line 621
    .line 622
    invoke-virtual {p1, v5, v0}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 623
    .line 624
    .line 625
    goto :goto_4

    .line 626
    :cond_11
    sget-object v0, Lru/rustore/sdk/pay/internal/yc$f;->a:Lru/rustore/sdk/pay/internal/yc$f;

    .line 627
    .line 628
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 629
    .line 630
    .line 631
    :goto_4
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 632
    .line 633
    return-object p1

    .line 634
    :cond_12
    new-instance p1, Lׅ/zm;

    .line 635
    .line 636
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 637
    .line 638
    .line 639
    throw p1
.end method
