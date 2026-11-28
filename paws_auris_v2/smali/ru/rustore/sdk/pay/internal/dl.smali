.class public final Lru/rustore/sdk/pay/internal/dl;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/el;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/el;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/dl;->a:Lru/rustore/sdk/pay/internal/el;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/fa;

    .line 2
    .line 3
    const-string v0, "purchaseWithSberPay"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/dl;->a:Lru/rustore/sdk/pay/internal/el;

    .line 9
    .line 10
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/el;->a:Lru/rustore/sdk/pay/internal/h7;

    .line 11
    .line 12
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 13
    .line 14
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 15
    .line 16
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 17
    .line 18
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/j$a;

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/el;->b:Lru/rustore/sdk/pay/internal/u7;

    .line 23
    .line 24
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 25
    .line 26
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 27
    .line 28
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 29
    .line 30
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/el;->e:Lru/rustore/sdk/pay/internal/gt;

    .line 31
    .line 32
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/fa;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/gt;->a(Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/j$b;

    .line 39
    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/el;->c:Lru/rustore/sdk/pay/internal/n7;

    .line 43
    .line 44
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 45
    .line 46
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 47
    .line 48
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 49
    .line 50
    instance-of v1, v1, Lru/rustore/sdk/pay/internal/j$a;

    .line 51
    .line 52
    if-eqz v1, :cond_3

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/j$c;

    .line 56
    .line 57
    if-eqz v2, :cond_5

    .line 58
    .line 59
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/el;->c:Lru/rustore/sdk/pay/internal/n7;

    .line 60
    .line 61
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 62
    .line 63
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 64
    .line 65
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 66
    .line 67
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/j$a;

    .line 68
    .line 69
    if-eqz v2, :cond_2

    .line 70
    .line 71
    :goto_0
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/el;->e:Lru/rustore/sdk/pay/internal/gt;

    .line 72
    .line 73
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/fa;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/gt;->a(Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    instance-of v1, v1, Lru/rustore/sdk/pay/internal/j$b;

    .line 80
    .line 81
    if-eqz v1, :cond_4

    .line 82
    .line 83
    :cond_3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/el;->f:Lru/rustore/sdk/pay/internal/mt;

    .line 84
    .line 85
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/fa;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/mt;->a(Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_4
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/el;->f:Lru/rustore/sdk/pay/internal/mt;

    .line 92
    .line 93
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/fa;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/mt;->a(Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_5
    if-nez v1, :cond_9

    .line 100
    .line 101
    new-instance v1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 102
    .line 103
    const-string v2, "Active purchase disappeared during SberPay type update"

    .line 104
    .line 105
    const/4 v3, 0x0

    .line 106
    const/4 v4, 0x2

    .line 107
    invoke-direct {v1, v2, v3, v4, v3}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 108
    .line 109
    .line 110
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/el;->h:Lru/rustore/sdk/pay/internal/r9;

    .line 111
    .line 112
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 116
    .line 117
    invoke-static {v2, v1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/el;->a(Ljava/lang/Throwable;)V

    .line 121
    .line 122
    .line 123
    :goto_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/dl;->a:Lru/rustore/sdk/pay/internal/el;

    .line 124
    .line 125
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/el;->d:Lru/rustore/sdk/pay/internal/zp;

    .line 126
    .line 127
    new-instance v1, Lru/rustore/sdk/pay/internal/vc$e;

    .line 128
    .line 129
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/fa;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 130
    .line 131
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/vc$e;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/zp;->a(Lru/rustore/sdk/pay/internal/vc;)V

    .line 135
    .line 136
    .line 137
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/dl;->a:Lru/rustore/sdk/pay/internal/el;

    .line 138
    .line 139
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/fa;->a:Lru/rustore/sdk/pay/model/Url;

    .line 140
    .line 141
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fa;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 142
    .line 143
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/el;->g:Lru/rustore/sdk/pay/internal/yk;

    .line 144
    .line 145
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    const-string v3, "paymentUrl"

    .line 149
    .line 150
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/yk;->a:Lru/rustore/sdk/pay/internal/an;

    .line 154
    .line 155
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    .line 161
    .line 162
    const-string v4, "uriString"

    .line 163
    .line 164
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    invoke-virtual {v3}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    invoke-virtual {v3}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    new-instance v5, Landroid/content/Intent;

    .line 180
    .line 181
    const-string v6, "android.intent.action.VIEW"

    .line 182
    .line 183
    invoke-direct {v5, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    const/high16 v7, 0x10000000

    .line 187
    .line 188
    invoke-virtual {v5, v7}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v5, v3}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 192
    .line 193
    .line 194
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/an;->a:Landroid/content/Context;

    .line 195
    .line 196
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    const/high16 v3, 0x10000

    .line 201
    .line 202
    invoke-virtual {v2, v5, v3}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    const-string v3, "bank100000000111"

    .line 211
    .line 212
    const-string v5, "\u0421\u0431\u0435\u0440\u0431\u0430\u043d\u043a"

    .line 213
    .line 214
    sget-object v8, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 215
    .line 216
    if-nez v2, :cond_8

    .line 217
    .line 218
    :try_start_0
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/el;->g:Lru/rustore/sdk/pay/internal/yk;

    .line 219
    .line 220
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    .line 222
    .line 223
    const-string v9, "purchaseId"

    .line 224
    .line 225
    invoke-static {p1, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/yk;->a:Lru/rustore/sdk/pay/internal/an;

    .line 229
    .line 230
    invoke-virtual {v2, p1}, Lru/rustore/sdk/pay/internal/an;->b(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 231
    .line 232
    .line 233
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/el;->g:Lru/rustore/sdk/pay/internal/yk;

    .line 234
    .line 235
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 236
    .line 237
    .line 238
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/yk;->a:Lru/rustore/sdk/pay/internal/an;

    .line 239
    .line 240
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 245
    .line 246
    .line 247
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    invoke-virtual {v1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    new-instance v2, Landroid/content/Intent;

    .line 263
    .line 264
    invoke-direct {v2, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v2, v7}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v2, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 271
    .line 272
    .line 273
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/an;->a:Landroid/content/Context;

    .line 274
    .line 275
    invoke-virtual {p1, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 276
    .line 277
    .line 278
    move-object p1, v8

    .line 279
    goto :goto_2

    .line 280
    :catchall_0
    move-exception p1

    .line 281
    invoke-static {p1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    :goto_2
    invoke-static {p1}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    if-eqz p1, :cond_7

    .line 290
    .line 291
    instance-of v1, p1, Landroid/content/ActivityNotFoundException;

    .line 292
    .line 293
    if-eqz v1, :cond_6

    .line 294
    .line 295
    new-instance p1, Lru/rustore/sdk/pay/internal/d2;

    .line 296
    .line 297
    invoke-direct {p1, v5, v3}, Lru/rustore/sdk/pay/internal/d2;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    :cond_6
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/el;->a(Ljava/lang/Throwable;)V

    .line 301
    .line 302
    .line 303
    :cond_7
    return-object v8

    .line 304
    :cond_8
    new-instance p1, Lru/rustore/sdk/pay/internal/d2;

    .line 305
    .line 306
    invoke-direct {p1, v5, v3}, Lru/rustore/sdk/pay/internal/d2;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/el;->a(Ljava/lang/Throwable;)V

    .line 310
    .line 311
    .line 312
    return-object v8

    .line 313
    :cond_9
    new-instance p1, Lׅ/zm;

    .line 314
    .line 315
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 316
    .line 317
    .line 318
    throw p1
.end method
