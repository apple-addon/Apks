.class public final Lru/rustore/sdk/pay/internal/x2;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/y2;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/y1;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/y2;Lru/rustore/sdk/pay/internal/y1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/x2;->a:Lru/rustore/sdk/pay/internal/y2;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/x2;->b:Lru/rustore/sdk/pay/internal/y1;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/ga;

    .line 2
    .line 3
    const-string v0, "purchaseWithSbp"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/x2;->a:Lru/rustore/sdk/pay/internal/y2;

    .line 9
    .line 10
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/y2;->k:Lru/rustore/sdk/pay/internal/h2;

    .line 11
    .line 12
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/x2;->b:Lru/rustore/sdk/pay/internal/y1;

    .line 13
    .line 14
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/y1;->c:Lru/rustore/sdk/pay/model/PackageName;

    .line 15
    .line 16
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/y2;->a(Lru/rustore/sdk/pay/internal/y2;)Lru/rustore/sdk/pay/internal/t;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/ga;->c:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 21
    .line 22
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/ga;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    const-string v5, "selectedAppPackage"

    .line 28
    .line 29
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v5, "invoiceId"

    .line 33
    .line 34
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string v6, "purchaseId"

    .line 38
    .line 39
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    new-instance v7, Lkotlin/collections/builders/MapBuilder;

    .line 43
    .line 44
    invoke-direct {v7}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    iget-object v8, v1, Lru/rustore/sdk/pay/internal/h2;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 48
    .line 49
    invoke-virtual {v8}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    invoke-virtual {v7, v8}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/PackageName;->getValue()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const-string v8, "selectedBankName"

    .line 61
    .line 62
    invoke-virtual {v7, v8, v2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    if-eqz v0, :cond_0

    .line 66
    .line 67
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 68
    .line 69
    const-string v2, "rustore_payment"

    .line 70
    .line 71
    invoke-virtual {v7, v2, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Ljava/lang/String;

    .line 76
    .line 77
    :cond_0
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/InvoiceId;->getValue()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v7, v5, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {v7, v6, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v7}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/h2;->b:Lru/rustore/sdk/pay/internal/v;

    .line 96
    .line 97
    const-string v2, "PaySheetPaymentSBP.selected"

    .line 98
    .line 99
    invoke-virtual {v1, v2, v0}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/x2;->a:Lru/rustore/sdk/pay/internal/y2;

    .line 103
    .line 104
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/y2;->b:Lru/rustore/sdk/pay/internal/h7;

    .line 105
    .line 106
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 107
    .line 108
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 109
    .line 110
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 111
    .line 112
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/j$a;

    .line 113
    .line 114
    if-eqz v2, :cond_1

    .line 115
    .line 116
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/y2;->g:Lru/rustore/sdk/pay/internal/gt;

    .line 117
    .line 118
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ga;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/gt;->a(Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_1
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/j$b;

    .line 125
    .line 126
    if-eqz v2, :cond_2

    .line 127
    .line 128
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/y2;->h:Lru/rustore/sdk/pay/internal/mt;

    .line 129
    .line 130
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ga;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 131
    .line 132
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/mt;->a(Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 133
    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_2
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/j$c;

    .line 137
    .line 138
    if-eqz v2, :cond_3

    .line 139
    .line 140
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/y2;->h:Lru/rustore/sdk/pay/internal/mt;

    .line 141
    .line 142
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ga;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 143
    .line 144
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/mt;->a(Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_3
    if-nez v1, :cond_4

    .line 149
    .line 150
    new-instance v1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 151
    .line 152
    const/4 v2, 0x3

    .line 153
    const/4 v3, 0x0

    .line 154
    invoke-direct {v1, v3, v3, v2, v3}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/y2;->a(Ljava/lang/Throwable;)V

    .line 158
    .line 159
    .line 160
    :cond_4
    :goto_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/x2;->a:Lru/rustore/sdk/pay/internal/y2;

    .line 161
    .line 162
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/y2;->j:Lru/rustore/sdk/pay/internal/zp;

    .line 163
    .line 164
    new-instance v1, Lru/rustore/sdk/pay/internal/vc$f;

    .line 165
    .line 166
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/ga;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 167
    .line 168
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/vc$f;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/zp;->a(Lru/rustore/sdk/pay/internal/vc;)V

    .line 172
    .line 173
    .line 174
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/x2;->a:Lru/rustore/sdk/pay/internal/y2;

    .line 175
    .line 176
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/x2;->b:Lru/rustore/sdk/pay/internal/y1;

    .line 177
    .line 178
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/y2;->i:Lru/rustore/sdk/pay/internal/s2;

    .line 179
    .line 180
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/ga;->a:Lru/rustore/sdk/pay/model/Url;

    .line 181
    .line 182
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/y1;->d:Lru/rustore/sdk/pay/internal/a3;

    .line 183
    .line 184
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 185
    .line 186
    .line 187
    const-string v5, "paymentUrl"

    .line 188
    .line 189
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    const-string v7, "schema"

    .line 193
    .line 194
    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/s2;->a:Lru/rustore/sdk/pay/internal/an;

    .line 198
    .line 199
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/a3;->a:Ljava/lang/String;

    .line 204
    .line 205
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    const-string v8, "uriString"

    .line 209
    .line 210
    invoke-static {v3, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    invoke-virtual {v3}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    if-eqz v4, :cond_5

    .line 222
    .line 223
    invoke-virtual {v3, v4}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    :cond_5
    invoke-virtual {v3}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    new-instance v4, Landroid/content/Intent;

    .line 232
    .line 233
    const-string v9, "android.intent.action.VIEW"

    .line 234
    .line 235
    invoke-direct {v4, v9}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    const/high16 v10, 0x10000000

    .line 239
    .line 240
    invoke-virtual {v4, v10}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 241
    .line 242
    .line 243
    invoke-virtual {v4, v3}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 244
    .line 245
    .line 246
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/an;->a:Landroid/content/Context;

    .line 247
    .line 248
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    const/high16 v3, 0x10000

    .line 253
    .line 254
    invoke-virtual {v2, v4, v3}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 259
    .line 260
    .line 261
    move-result v2

    .line 262
    if-nez v2, :cond_7

    .line 263
    .line 264
    :try_start_0
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/y2;->i:Lru/rustore/sdk/pay/internal/s2;

    .line 265
    .line 266
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/ga;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 267
    .line 268
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 269
    .line 270
    .line 271
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/s2;->a:Lru/rustore/sdk/pay/internal/an;

    .line 275
    .line 276
    invoke-virtual {v2, v3}, Lru/rustore/sdk/pay/internal/an;->b(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 277
    .line 278
    .line 279
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/y2;->i:Lru/rustore/sdk/pay/internal/s2;

    .line 280
    .line 281
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ga;->a:Lru/rustore/sdk/pay/model/Url;

    .line 282
    .line 283
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/y1;->d:Lru/rustore/sdk/pay/internal/a3;

    .line 284
    .line 285
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 286
    .line 287
    .line 288
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    invoke-static {v3, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/s2;->a:Lru/rustore/sdk/pay/internal/an;

    .line 295
    .line 296
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object p1

    .line 300
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/a3;->a:Ljava/lang/String;

    .line 301
    .line 302
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 303
    .line 304
    .line 305
    invoke-static {p1, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    invoke-virtual {p1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    if-eqz v3, :cond_6

    .line 317
    .line 318
    invoke-virtual {p1, v3}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    :cond_6
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 323
    .line 324
    .line 325
    move-result-object p1

    .line 326
    new-instance v3, Landroid/content/Intent;

    .line 327
    .line 328
    invoke-direct {v3, v9}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v3, v10}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 332
    .line 333
    .line 334
    invoke-virtual {v3, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 335
    .line 336
    .line 337
    iget-object p1, v2, Lru/rustore/sdk/pay/internal/an;->a:Landroid/content/Context;

    .line 338
    .line 339
    invoke-virtual {p1, v3}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 340
    .line 341
    .line 342
    goto :goto_1

    .line 343
    :catch_0
    new-instance p1, Lru/rustore/sdk/pay/internal/d2;

    .line 344
    .line 345
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/y1;->a:Lru/rustore/sdk/pay/internal/l0;

    .line 346
    .line 347
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/l0;->a:Ljava/lang/String;

    .line 348
    .line 349
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/y1;->d:Lru/rustore/sdk/pay/internal/a3;

    .line 350
    .line 351
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a3;->a:Ljava/lang/String;

    .line 352
    .line 353
    invoke-direct {p1, v2, v1}, Lru/rustore/sdk/pay/internal/d2;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/y2;->a(Ljava/lang/Throwable;)V

    .line 357
    .line 358
    .line 359
    goto :goto_1

    .line 360
    :cond_7
    new-instance p1, Lru/rustore/sdk/pay/internal/d2;

    .line 361
    .line 362
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/y1;->a:Lru/rustore/sdk/pay/internal/l0;

    .line 363
    .line 364
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/l0;->a:Ljava/lang/String;

    .line 365
    .line 366
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/y1;->d:Lru/rustore/sdk/pay/internal/a3;

    .line 367
    .line 368
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a3;->a:Ljava/lang/String;

    .line 369
    .line 370
    invoke-direct {p1, v2, v1}, Lru/rustore/sdk/pay/internal/d2;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/y2;->a(Ljava/lang/Throwable;)V

    .line 374
    .line 375
    .line 376
    :goto_1
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 377
    .line 378
    return-object p1
.end method
