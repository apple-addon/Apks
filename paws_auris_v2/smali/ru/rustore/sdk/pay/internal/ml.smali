.class public final Lru/rustore/sdk/pay/internal/ml;
.super Lׅ/s72;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/model/PurchaseId;

.field public final b:Lru/rustore/sdk/pay/internal/zp;

.field public final c:Lru/rustore/sdk/pay/internal/gt;

.field public final d:Lru/rustore/sdk/pay/internal/mt;

.field public final e:Lru/rustore/sdk/pay/internal/hl;

.field public final f:Lru/rustore/sdk/pay/internal/r9;

.field public final g:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

.field public final h:Lru/rustore/sdk/reactive/subject/Subject;

.field public final i:Lru/rustore/sdk/reactive/core/Disposable;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 13

    .line 1
    move-object v7, p2

    .line 2
    sget-object v0, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 3
    .line 4
    const/4 v1, 0x2

    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_b

    .line 7
    .line 8
    const-string v3, "bindingId"

    .line 9
    .line 10
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v3, "purchaseId"

    .line 14
    .line 15
    invoke-static {p2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0}, Lׅ/s72;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v7, p0, Lru/rustore/sdk/pay/internal/ml;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 22
    .line 23
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 24
    .line 25
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Lru/rustore/sdk/pay/internal/h7;

    .line 30
    .line 31
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/hp;->v2:Lkotlin/Lazy;

    .line 32
    .line 33
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    check-cast v5, Lru/rustore/sdk/pay/internal/u7;

    .line 38
    .line 39
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 40
    .line 41
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    check-cast v6, Lru/rustore/sdk/pay/internal/n7;

    .line 46
    .line 47
    iget-object v8, v0, Lru/rustore/sdk/pay/internal/hp;->k4:Lkotlin/Lazy;

    .line 48
    .line 49
    invoke-interface {v8}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    move-object v9, v8

    .line 54
    check-cast v9, Lru/rustore/sdk/pay/internal/jl;

    .line 55
    .line 56
    iget-object v8, v0, Lru/rustore/sdk/pay/internal/hp;->w3:Lkotlin/Lazy;

    .line 57
    .line 58
    invoke-interface {v8}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v8

    .line 62
    check-cast v8, Lru/rustore/sdk/pay/internal/zp;

    .line 63
    .line 64
    iput-object v8, p0, Lru/rustore/sdk/pay/internal/ml;->b:Lru/rustore/sdk/pay/internal/zp;

    .line 65
    .line 66
    iget-object v8, v0, Lru/rustore/sdk/pay/internal/hp;->D2:Lkotlin/Lazy;

    .line 67
    .line 68
    invoke-interface {v8}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    check-cast v8, Lru/rustore/sdk/pay/internal/gt;

    .line 73
    .line 74
    iput-object v8, p0, Lru/rustore/sdk/pay/internal/ml;->c:Lru/rustore/sdk/pay/internal/gt;

    .line 75
    .line 76
    iget-object v8, v0, Lru/rustore/sdk/pay/internal/hp;->E2:Lkotlin/Lazy;

    .line 77
    .line 78
    invoke-interface {v8}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    check-cast v8, Lru/rustore/sdk/pay/internal/mt;

    .line 83
    .line 84
    iput-object v8, p0, Lru/rustore/sdk/pay/internal/ml;->d:Lru/rustore/sdk/pay/internal/mt;

    .line 85
    .line 86
    iget-object v8, v0, Lru/rustore/sdk/pay/internal/hp;->j4:Lkotlin/Lazy;

    .line 87
    .line 88
    invoke-interface {v8}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    check-cast v8, Lru/rustore/sdk/pay/internal/hl;

    .line 93
    .line 94
    iput-object v8, p0, Lru/rustore/sdk/pay/internal/ml;->e:Lru/rustore/sdk/pay/internal/hl;

    .line 95
    .line 96
    iget-object v8, v0, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 97
    .line 98
    invoke-interface {v8}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    check-cast v8, Lru/rustore/sdk/pay/internal/r9;

    .line 103
    .line 104
    iput-object v8, p0, Lru/rustore/sdk/pay/internal/ml;->f:Lru/rustore/sdk/pay/internal/r9;

    .line 105
    .line 106
    iget-object v10, v0, Lru/rustore/sdk/pay/internal/hp;->P1:Lkotlin/Lazy;

    .line 107
    .line 108
    invoke-interface {v10}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v10

    .line 112
    check-cast v10, Lru/rustore/sdk/pay/internal/tt;

    .line 113
    .line 114
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->i2:Lkotlin/Lazy;

    .line 115
    .line 116
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, Lru/rustore/sdk/pay/internal/mf;

    .line 121
    .line 122
    new-instance v11, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 123
    .line 124
    sget-object v12, Lru/rustore/sdk/pay/internal/wn$b;->a:Lru/rustore/sdk/pay/internal/wn$b;

    .line 125
    .line 126
    invoke-direct {v11, v12}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    iput-object v11, p0, Lru/rustore/sdk/pay/internal/ml;->g:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 130
    .line 131
    invoke-static {v11}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 132
    .line 133
    .line 134
    move-result-object v12

    .line 135
    iput-object v12, p0, Lru/rustore/sdk/pay/internal/ml;->h:Lru/rustore/sdk/reactive/subject/Subject;

    .line 136
    .line 137
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 138
    .line 139
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 140
    .line 141
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 142
    .line 143
    instance-of v12, v3, Lru/rustore/sdk/pay/internal/j$a;

    .line 144
    .line 145
    if-eqz v12, :cond_1

    .line 146
    .line 147
    iget-object v0, v5, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 148
    .line 149
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 150
    .line 151
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 152
    .line 153
    if-nez v0, :cond_0

    .line 154
    .line 155
    const-string v0, "Application purchase is null"

    .line 156
    .line 157
    invoke-static {v0, v2, v1, v2, v8}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    iget-object v1, v8, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 162
    .line 163
    invoke-static {v1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0, v0}, Lru/rustore/sdk/pay/internal/ml;->a(Ljava/lang/Throwable;)V

    .line 167
    .line 168
    .line 169
    goto/16 :goto_0

    .line 170
    .line 171
    :cond_0
    new-instance v1, Lru/rustore/sdk/pay/internal/wn$a;

    .line 172
    .line 173
    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/internal/wn$a;-><init>(Lru/rustore/sdk/pay/internal/v0;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v11, v1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    goto :goto_0

    .line 180
    :cond_1
    instance-of v5, v3, Lru/rustore/sdk/pay/internal/j$b;

    .line 181
    .line 182
    if-eqz v5, :cond_3

    .line 183
    .line 184
    iget-object v3, v6, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 185
    .line 186
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 187
    .line 188
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 189
    .line 190
    if-nez v3, :cond_2

    .line 191
    .line 192
    const-string v0, "Product purchase is null"

    .line 193
    .line 194
    invoke-static {v0, v2, v1, v2, v8}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    iget-object v1, v8, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 199
    .line 200
    invoke-static {v1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p0, v0}, Lru/rustore/sdk/pay/internal/ml;->a(Ljava/lang/Throwable;)V

    .line 204
    .line 205
    .line 206
    goto :goto_0

    .line 207
    :cond_2
    new-instance v1, Lru/rustore/sdk/pay/internal/wn$c;

    .line 208
    .line 209
    invoke-virtual {v10}, Lru/rustore/sdk/pay/internal/tt;->a()Lru/rustore/sdk/pay/internal/nt;

    .line 210
    .line 211
    .line 212
    move-result-object v5

    .line 213
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/mf;->a:Lru/rustore/sdk/pay/internal/lf;

    .line 214
    .line 215
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/lf;->a:Lru/rustore/sdk/pay/internal/kf;

    .line 216
    .line 217
    iget-boolean v0, v0, Lru/rustore/sdk/pay/internal/kf;->a:Z

    .line 218
    .line 219
    invoke-direct {v1, v3, v5, v0}, Lru/rustore/sdk/pay/internal/wn$c;-><init>(Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/internal/nt;Z)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v11, v1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    goto :goto_0

    .line 226
    :cond_3
    instance-of v0, v3, Lru/rustore/sdk/pay/internal/j$c;

    .line 227
    .line 228
    if-eqz v0, :cond_5

    .line 229
    .line 230
    iget-object v0, v6, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 231
    .line 232
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 233
    .line 234
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 235
    .line 236
    if-nez v0, :cond_4

    .line 237
    .line 238
    const-string v0, "Update subscription purchase is null"

    .line 239
    .line 240
    invoke-static {v0, v2, v1, v2, v8}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    iget-object v1, v8, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 245
    .line 246
    invoke-static {v1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {p0, v0}, Lru/rustore/sdk/pay/internal/ml;->a(Ljava/lang/Throwable;)V

    .line 250
    .line 251
    .line 252
    goto :goto_0

    .line 253
    :cond_4
    new-instance v1, Lru/rustore/sdk/pay/internal/wn$c;

    .line 254
    .line 255
    invoke-virtual {v10}, Lru/rustore/sdk/pay/internal/tt;->a()Lru/rustore/sdk/pay/internal/nt;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    const/4 v5, 0x0

    .line 260
    invoke-direct {v1, v0, v3, v5}, Lru/rustore/sdk/pay/internal/wn$c;-><init>(Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/internal/nt;Z)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v11, v1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 264
    .line 265
    .line 266
    goto :goto_0

    .line 267
    :cond_5
    if-nez v3, :cond_6

    .line 268
    .line 269
    const-string v0, "Active purchase is null."

    .line 270
    .line 271
    invoke-static {v0, v2, v1, v2, v8}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    iget-object v1, v8, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 276
    .line 277
    invoke-static {v1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {p0, v0}, Lru/rustore/sdk/pay/internal/ml;->a(Ljava/lang/Throwable;)V

    .line 281
    .line 282
    .line 283
    :cond_6
    :goto_0
    iget-object v0, v11, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 284
    .line 285
    check-cast v0, Lru/rustore/sdk/pay/internal/wn;

    .line 286
    .line 287
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/wn$b;

    .line 288
    .line 289
    if-eqz v1, :cond_7

    .line 290
    .line 291
    goto :goto_1

    .line 292
    :cond_7
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/wn$a;

    .line 293
    .line 294
    if-eqz v1, :cond_8

    .line 295
    .line 296
    check-cast v0, Lru/rustore/sdk/pay/internal/wn$a;

    .line 297
    .line 298
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/wn$a;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 299
    .line 300
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 301
    .line 302
    goto :goto_1

    .line 303
    :cond_8
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/wn$c;

    .line 304
    .line 305
    if-eqz v1, :cond_a

    .line 306
    .line 307
    check-cast v0, Lru/rustore/sdk/pay/internal/wn$c;

    .line 308
    .line 309
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/wn$c;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 310
    .line 311
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 312
    .line 313
    :goto_1
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 314
    .line 315
    .line 316
    iget-object v0, v9, Lru/rustore/sdk/pay/internal/jl;->b:Lru/rustore/sdk/pay/internal/n;

    .line 317
    .line 318
    sget-object v1, Lru/rustore/sdk/pay/internal/m$b;->a:Lru/rustore/sdk/pay/internal/m$b;

    .line 319
    .line 320
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 321
    .line 322
    .line 323
    const-string v3, "state"

    .line 324
    .line 325
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/n;->a:Lru/rustore/sdk/pay/internal/m;

    .line 329
    .line 330
    if-eqz v2, :cond_9

    .line 331
    .line 332
    new-instance v0, Lru/rustore/sdk/pay/internal/ki$e;

    .line 333
    .line 334
    invoke-direct {v0, p2, v2}, Lru/rustore/sdk/pay/internal/ki$e;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 335
    .line 336
    .line 337
    iget-object v1, v9, Lru/rustore/sdk/pay/internal/jl;->c:Lru/rustore/sdk/pay/internal/mi;

    .line 338
    .line 339
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 340
    .line 341
    .line 342
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/mi;->a:Lru/rustore/sdk/pay/internal/li;

    .line 343
    .line 344
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 345
    .line 346
    .line 347
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/li;->a:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 348
    .line 349
    invoke-virtual {v1, v0}, Lru/rustore/sdk/reactive/subject/MutableSubject;->emit(Ljava/lang/Object;)V

    .line 350
    .line 351
    .line 352
    :cond_9
    iget-object v10, v9, Lru/rustore/sdk/pay/internal/jl;->a:Lru/rustore/sdk/pay/internal/uc;

    .line 353
    .line 354
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 355
    .line 356
    .line 357
    iget-object v11, v10, Lru/rustore/sdk/pay/internal/uc;->a:Lru/rustore/sdk/pay/internal/pa;

    .line 358
    .line 359
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 360
    .line 361
    .line 362
    iget-object v0, v11, Lru/rustore/sdk/pay/internal/pa;->a:Lru/rustore/sdk/pay/internal/ob;

    .line 363
    .line 364
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 365
    .line 366
    .line 367
    const-string v6, "SBP_BINDING"

    .line 368
    .line 369
    const/16 v8, 0x17

    .line 370
    .line 371
    const/4 v1, 0x0

    .line 372
    const/4 v2, 0x0

    .line 373
    const/4 v3, 0x0

    .line 374
    const/4 v5, 0x0

    .line 375
    move-object v4, p1

    .line 376
    invoke-static/range {v0 .. v8}, Lru/rustore/sdk/pay/internal/ob;->a(Lru/rustore/sdk/pay/internal/ob;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Url;Ljava/lang/String;Lru/rustore/sdk/pay/model/SdkTheme;Ljava/lang/String;Lru/rustore/sdk/pay/model/PurchaseId;I)Lru/rustore/sdk/reactive/single/Single;

    .line 377
    .line 378
    .line 379
    move-result-object v1

    .line 380
    new-instance v2, Lru/rustore/sdk/pay/internal/nb;

    .line 381
    .line 382
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ob;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 383
    .line 384
    invoke-direct {v2, v0}, Lru/rustore/sdk/pay/internal/nb;-><init>(Ljava/lang/Object;)V

    .line 385
    .line 386
    .line 387
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    new-instance v1, Lru/rustore/sdk/pay/internal/oa;

    .line 392
    .line 393
    invoke-direct {v1, v11}, Lru/rustore/sdk/pay/internal/oa;-><init>(Ljava/lang/Object;)V

    .line 394
    .line 395
    .line 396
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    new-instance v1, Lru/rustore/sdk/pay/internal/tc;

    .line 401
    .line 402
    iget-object v2, v10, Lru/rustore/sdk/pay/internal/uc;->b:Lru/rustore/sdk/pay/internal/pb;

    .line 403
    .line 404
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/tc;-><init>(Ljava/lang/Object;)V

    .line 405
    .line 406
    .line 407
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    new-instance v1, Lru/rustore/sdk/pay/internal/il;

    .line 412
    .line 413
    invoke-direct {v1, p2, v9}, Lru/rustore/sdk/pay/internal/il;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/jl;)V

    .line 414
    .line 415
    .line 416
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 417
    .line 418
    .line 419
    move-result-object v0

    .line 420
    sget-object v1, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 421
    .line 422
    invoke-virtual {v1}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 423
    .line 424
    .line 425
    move-result-object v1

    .line 426
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    new-instance v1, Lru/rustore/sdk/pay/internal/kl;

    .line 431
    .line 432
    invoke-direct {v1, p0}, Lru/rustore/sdk/pay/internal/kl;-><init>(Lru/rustore/sdk/pay/internal/ml;)V

    .line 433
    .line 434
    .line 435
    new-instance v2, Lru/rustore/sdk/pay/internal/ll;

    .line 436
    .line 437
    invoke-direct {v2, p0}, Lru/rustore/sdk/pay/internal/ll;-><init>(Lru/rustore/sdk/pay/internal/ml;)V

    .line 438
    .line 439
    .line 440
    invoke-static {v0, v1, v2}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 441
    .line 442
    .line 443
    move-result-object v0

    .line 444
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/ml;->i:Lru/rustore/sdk/reactive/core/Disposable;

    .line 445
    .line 446
    return-void

    .line 447
    :cond_a
    new-instance v0, Lׅ/zm;

    .line 448
    .line 449
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 450
    .line 451
    .line 452
    throw v0

    .line 453
    :cond_b
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 454
    .line 455
    const-string v3, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 456
    .line 457
    invoke-direct {v0, v3, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 458
    .line 459
    .line 460
    throw v0
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/Throwable;)Lru/rustore/sdk/pay/internal/ej$b$b;
    .locals 10

    .line 21
    new-instance v0, Lru/rustore/sdk/pay/internal/ej$b$b;

    if-eqz p1, :cond_0

    .line 22
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    :goto_0
    move-object v2, v1

    goto :goto_1

    .line 23
    :cond_0
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ml;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    goto :goto_0

    :goto_1
    const/4 v1, 0x0

    if-eqz p1, :cond_1

    .line 24
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    move-object v4, v3

    goto :goto_2

    :cond_1
    move-object v4, v1

    :goto_2
    if-eqz p1, :cond_2

    .line 25
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/rd;->a:Lru/rustore/sdk/pay/model/OrderId;

    goto :goto_3

    :cond_2
    move-object v3, v1

    :goto_3
    if-eqz p1, :cond_3

    .line 26
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    if-eqz v5, :cond_3

    .line 27
    invoke-interface {v5}, Lru/rustore/sdk/pay/internal/wi;->getQuantity()Lru/rustore/sdk/pay/model/Quantity;

    move-result-object v5

    goto :goto_4

    :cond_3
    move-object v5, v1

    :goto_4
    if-eqz p1, :cond_4

    .line 28
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/rd;->b:Lru/rustore/sdk/pay/model/ProductId;

    goto :goto_5

    :cond_4
    move-object v6, v1

    :goto_5
    if-eqz p1, :cond_5

    .line 29
    iget-object v7, p1, Lru/rustore/sdk/pay/internal/rd;->e:Lru/rustore/sdk/pay/model/PurchaseType;

    goto :goto_6

    :cond_5
    move-object v7, v1

    :goto_6
    if-eqz p1, :cond_6

    .line 30
    iget-object v8, p1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    goto :goto_7

    :cond_6
    move-object v8, v1

    :goto_7
    if-eqz p1, :cond_7

    .line 31
    iget-boolean p1, p1, Lru/rustore/sdk/pay/internal/rd;->h:Z

    .line 32
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    :cond_7
    move-object v9, v7

    move-object v7, v1

    move-object v1, v3

    move-object v3, v6

    move-object v6, v9

    move-object v9, p2

    .line 33
    invoke-direct/range {v0 .. v9}, Lru/rustore/sdk/pay/internal/ej$b$b;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public final a(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ml;->g:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 2
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 3
    check-cast v0, Lru/rustore/sdk/pay/internal/wn;

    .line 4
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/wn$b;

    if-eqz v1, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0, p1}, Lru/rustore/sdk/pay/internal/ml;->a(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/Throwable;)Lru/rustore/sdk/pay/internal/ej$b$b;

    move-result-object p1

    goto :goto_0

    .line 5
    :cond_0
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/wn$a;

    if-eqz v1, :cond_1

    .line 6
    check-cast v0, Lru/rustore/sdk/pay/internal/wn$a;

    .line 7
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/wn$a;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 8
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 9
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 10
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/v0;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 11
    new-instance v3, Lru/rustore/sdk/pay/internal/ej$a$b;

    invoke-direct {v3, v1, v2, v0, p1}, Lru/rustore/sdk/pay/internal/ej$a$b;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Throwable;)V

    move-object p1, v3

    goto :goto_0

    .line 12
    :cond_1
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/wn$c;

    if-eqz v1, :cond_2

    check-cast v0, Lru/rustore/sdk/pay/internal/wn$c;

    .line 13
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/wn$c;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 14
    invoke-virtual {p0, v0, p1}, Lru/rustore/sdk/pay/internal/ml;->a(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/Throwable;)Lru/rustore/sdk/pay/internal/ej$b$b;

    move-result-object p1

    .line 15
    :goto_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ml;->e:Lru/rustore/sdk/pay/internal/hl;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hl;->a:Lru/rustore/sdk/pay/internal/an;

    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, p1, v1}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void

    .line 18
    :cond_2
    new-instance p1, Lׅ/zm;

    .line 19
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 20
    throw p1
.end method

.method public final onCleared()V
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ml;->i:Lru/rustore/sdk/reactive/core/Disposable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
