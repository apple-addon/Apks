.class public final Lru/rustore/sdk/pay/internal/ck;
.super Lׅ/s72;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/model/PurchaseId;

.field public final b:Lru/rustore/sdk/pay/internal/zp;

.field public final c:Lru/rustore/sdk/pay/internal/gt;

.field public final d:Lru/rustore/sdk/pay/internal/mt;

.field public final e:Lru/rustore/sdk/pay/internal/xj;

.field public final f:Lru/rustore/sdk/pay/internal/r9;

.field public final g:Lru/rustore/sdk/pay/internal/vj;

.field public final h:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

.field public final i:Lru/rustore/sdk/reactive/subject/Subject;

.field public final j:Lru/rustore/sdk/reactive/core/Disposable;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 12

    .line 1
    sget-object v0, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_b

    .line 6
    .line 7
    const-string v3, "purchaseId"

    .line 8
    .line 9
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Lׅ/s72;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ck;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 16
    .line 17
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 18
    .line 19
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Lru/rustore/sdk/pay/internal/h7;

    .line 24
    .line 25
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/hp;->v2:Lkotlin/Lazy;

    .line 26
    .line 27
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    check-cast v4, Lru/rustore/sdk/pay/internal/u7;

    .line 32
    .line 33
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 34
    .line 35
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    check-cast v5, Lru/rustore/sdk/pay/internal/n7;

    .line 40
    .line 41
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/hp;->r4:Lkotlin/Lazy;

    .line 42
    .line 43
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    move-object v9, v6

    .line 48
    check-cast v9, Lru/rustore/sdk/pay/internal/zj;

    .line 49
    .line 50
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/hp;->w3:Lkotlin/Lazy;

    .line 51
    .line 52
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    check-cast v6, Lru/rustore/sdk/pay/internal/zp;

    .line 57
    .line 58
    iput-object v6, p0, Lru/rustore/sdk/pay/internal/ck;->b:Lru/rustore/sdk/pay/internal/zp;

    .line 59
    .line 60
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/hp;->D2:Lkotlin/Lazy;

    .line 61
    .line 62
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    check-cast v6, Lru/rustore/sdk/pay/internal/gt;

    .line 67
    .line 68
    iput-object v6, p0, Lru/rustore/sdk/pay/internal/ck;->c:Lru/rustore/sdk/pay/internal/gt;

    .line 69
    .line 70
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/hp;->E2:Lkotlin/Lazy;

    .line 71
    .line 72
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    check-cast v6, Lru/rustore/sdk/pay/internal/mt;

    .line 77
    .line 78
    iput-object v6, p0, Lru/rustore/sdk/pay/internal/ck;->d:Lru/rustore/sdk/pay/internal/mt;

    .line 79
    .line 80
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/hp;->q4:Lkotlin/Lazy;

    .line 81
    .line 82
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    check-cast v6, Lru/rustore/sdk/pay/internal/xj;

    .line 87
    .line 88
    iput-object v6, p0, Lru/rustore/sdk/pay/internal/ck;->e:Lru/rustore/sdk/pay/internal/xj;

    .line 89
    .line 90
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 91
    .line 92
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    check-cast v6, Lru/rustore/sdk/pay/internal/r9;

    .line 97
    .line 98
    iput-object v6, p0, Lru/rustore/sdk/pay/internal/ck;->f:Lru/rustore/sdk/pay/internal/r9;

    .line 99
    .line 100
    iget-object v8, v0, Lru/rustore/sdk/pay/internal/hp;->P1:Lkotlin/Lazy;

    .line 101
    .line 102
    invoke-interface {v8}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    check-cast v8, Lru/rustore/sdk/pay/internal/tt;

    .line 107
    .line 108
    iget-object v10, v0, Lru/rustore/sdk/pay/internal/hp;->i2:Lkotlin/Lazy;

    .line 109
    .line 110
    invoke-interface {v10}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v10

    .line 114
    check-cast v10, Lru/rustore/sdk/pay/internal/mf;

    .line 115
    .line 116
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->s4:Lkotlin/Lazy;

    .line 117
    .line 118
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    check-cast v0, Lru/rustore/sdk/pay/internal/vj;

    .line 123
    .line 124
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/ck;->g:Lru/rustore/sdk/pay/internal/vj;

    .line 125
    .line 126
    new-instance v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 127
    .line 128
    sget-object v11, Lru/rustore/sdk/pay/internal/r6$b;->a:Lru/rustore/sdk/pay/internal/r6$b;

    .line 129
    .line 130
    invoke-direct {v0, v11}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/ck;->h:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 134
    .line 135
    invoke-static {v0}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 136
    .line 137
    .line 138
    move-result-object v11

    .line 139
    iput-object v11, p0, Lru/rustore/sdk/pay/internal/ck;->i:Lru/rustore/sdk/reactive/subject/Subject;

    .line 140
    .line 141
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 142
    .line 143
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 144
    .line 145
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 146
    .line 147
    instance-of v11, v3, Lru/rustore/sdk/pay/internal/j$a;

    .line 148
    .line 149
    if-eqz v11, :cond_1

    .line 150
    .line 151
    iget-object v3, v4, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 152
    .line 153
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 154
    .line 155
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 156
    .line 157
    if-nez v3, :cond_0

    .line 158
    .line 159
    const-string v3, "Application purchase is null."

    .line 160
    .line 161
    invoke-static {v3, v2, v1, v2, v6}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    iget-object v3, v6, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 166
    .line 167
    invoke-static {v3, v1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0, v1}, Lru/rustore/sdk/pay/internal/ck;->a(Ljava/lang/Throwable;)V

    .line 171
    .line 172
    .line 173
    goto/16 :goto_0

    .line 174
    .line 175
    :cond_0
    new-instance v1, Lru/rustore/sdk/pay/internal/r6$a;

    .line 176
    .line 177
    invoke-direct {v1, v3}, Lru/rustore/sdk/pay/internal/r6$a;-><init>(Lru/rustore/sdk/pay/internal/v0;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    goto :goto_0

    .line 184
    :cond_1
    instance-of v4, v3, Lru/rustore/sdk/pay/internal/j$b;

    .line 185
    .line 186
    if-eqz v4, :cond_3

    .line 187
    .line 188
    iget-object v3, v5, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 189
    .line 190
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 191
    .line 192
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 193
    .line 194
    if-nez v3, :cond_2

    .line 195
    .line 196
    const-string v3, "Product purchase is null."

    .line 197
    .line 198
    invoke-static {v3, v2, v1, v2, v6}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    iget-object v3, v6, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 203
    .line 204
    invoke-static {v3, v1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p0, v1}, Lru/rustore/sdk/pay/internal/ck;->a(Ljava/lang/Throwable;)V

    .line 208
    .line 209
    .line 210
    goto :goto_0

    .line 211
    :cond_2
    new-instance v1, Lru/rustore/sdk/pay/internal/r6$c;

    .line 212
    .line 213
    invoke-virtual {v8}, Lru/rustore/sdk/pay/internal/tt;->a()Lru/rustore/sdk/pay/internal/nt;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    iget-object v5, v10, Lru/rustore/sdk/pay/internal/mf;->a:Lru/rustore/sdk/pay/internal/lf;

    .line 218
    .line 219
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/lf;->a:Lru/rustore/sdk/pay/internal/kf;

    .line 220
    .line 221
    iget-boolean v5, v5, Lru/rustore/sdk/pay/internal/kf;->a:Z

    .line 222
    .line 223
    invoke-direct {v1, v3, v4, v5}, Lru/rustore/sdk/pay/internal/r6$c;-><init>(Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/internal/nt;Z)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    goto :goto_0

    .line 230
    :cond_3
    instance-of v4, v3, Lru/rustore/sdk/pay/internal/j$c;

    .line 231
    .line 232
    if-eqz v4, :cond_5

    .line 233
    .line 234
    iget-object v3, v5, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 235
    .line 236
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 237
    .line 238
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 239
    .line 240
    if-nez v3, :cond_4

    .line 241
    .line 242
    const-string v3, "Update subscription purchase is null."

    .line 243
    .line 244
    invoke-static {v3, v2, v1, v2, v6}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    iget-object v3, v6, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 249
    .line 250
    invoke-static {v3, v1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {p0, v1}, Lru/rustore/sdk/pay/internal/ck;->a(Ljava/lang/Throwable;)V

    .line 254
    .line 255
    .line 256
    goto :goto_0

    .line 257
    :cond_4
    new-instance v1, Lru/rustore/sdk/pay/internal/r6$c;

    .line 258
    .line 259
    invoke-virtual {v8}, Lru/rustore/sdk/pay/internal/tt;->a()Lru/rustore/sdk/pay/internal/nt;

    .line 260
    .line 261
    .line 262
    move-result-object v4

    .line 263
    const/4 v5, 0x0

    .line 264
    invoke-direct {v1, v3, v4, v5}, Lru/rustore/sdk/pay/internal/r6$c;-><init>(Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/internal/nt;Z)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    goto :goto_0

    .line 271
    :cond_5
    if-nez v3, :cond_6

    .line 272
    .line 273
    const-string v3, "Active purchase is null"

    .line 274
    .line 275
    invoke-static {v3, v2, v1, v2, v6}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    iget-object v3, v6, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 280
    .line 281
    invoke-static {v3, v1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {p0, v1}, Lru/rustore/sdk/pay/internal/ck;->a(Ljava/lang/Throwable;)V

    .line 285
    .line 286
    .line 287
    :cond_6
    :goto_0
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 288
    .line 289
    check-cast v0, Lru/rustore/sdk/pay/internal/r6;

    .line 290
    .line 291
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/r6$b;

    .line 292
    .line 293
    if-eqz v1, :cond_7

    .line 294
    .line 295
    goto :goto_1

    .line 296
    :cond_7
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/r6$a;

    .line 297
    .line 298
    if-eqz v1, :cond_8

    .line 299
    .line 300
    check-cast v0, Lru/rustore/sdk/pay/internal/r6$a;

    .line 301
    .line 302
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r6$a;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 303
    .line 304
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 305
    .line 306
    goto :goto_1

    .line 307
    :cond_8
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/r6$c;

    .line 308
    .line 309
    if-eqz v1, :cond_a

    .line 310
    .line 311
    check-cast v0, Lru/rustore/sdk/pay/internal/r6$c;

    .line 312
    .line 313
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r6$c;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 314
    .line 315
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 316
    .line 317
    :goto_1
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 318
    .line 319
    .line 320
    iget-object v0, v9, Lru/rustore/sdk/pay/internal/zj;->b:Lru/rustore/sdk/pay/internal/n;

    .line 321
    .line 322
    sget-object v1, Lru/rustore/sdk/pay/internal/m$b;->a:Lru/rustore/sdk/pay/internal/m$b;

    .line 323
    .line 324
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 325
    .line 326
    .line 327
    const-string v3, "state"

    .line 328
    .line 329
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/n;->a:Lru/rustore/sdk/pay/internal/m;

    .line 333
    .line 334
    if-eqz v2, :cond_9

    .line 335
    .line 336
    new-instance v0, Lru/rustore/sdk/pay/internal/ki$e;

    .line 337
    .line 338
    invoke-direct {v0, p1, v2}, Lru/rustore/sdk/pay/internal/ki$e;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 339
    .line 340
    .line 341
    iget-object v1, v9, Lru/rustore/sdk/pay/internal/zj;->c:Lru/rustore/sdk/pay/internal/mi;

    .line 342
    .line 343
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 344
    .line 345
    .line 346
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/mi;->a:Lru/rustore/sdk/pay/internal/li;

    .line 347
    .line 348
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 349
    .line 350
    .line 351
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/li;->a:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 352
    .line 353
    invoke-virtual {v1, v0}, Lru/rustore/sdk/reactive/subject/MutableSubject;->emit(Ljava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    :cond_9
    iget-object v10, v9, Lru/rustore/sdk/pay/internal/zj;->a:Lru/rustore/sdk/pay/internal/uc;

    .line 357
    .line 358
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 359
    .line 360
    .line 361
    iget-object v11, v10, Lru/rustore/sdk/pay/internal/uc;->a:Lru/rustore/sdk/pay/internal/pa;

    .line 362
    .line 363
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 364
    .line 365
    .line 366
    iget-object v0, v11, Lru/rustore/sdk/pay/internal/pa;->a:Lru/rustore/sdk/pay/internal/ob;

    .line 367
    .line 368
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 369
    .line 370
    .line 371
    const-string v6, "ERIP"

    .line 372
    .line 373
    const/16 v8, 0x1f

    .line 374
    .line 375
    const/4 v1, 0x0

    .line 376
    const/4 v2, 0x0

    .line 377
    const/4 v3, 0x0

    .line 378
    const/4 v4, 0x0

    .line 379
    const/4 v5, 0x0

    .line 380
    move-object v7, p1

    .line 381
    invoke-static/range {v0 .. v8}, Lru/rustore/sdk/pay/internal/ob;->a(Lru/rustore/sdk/pay/internal/ob;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Url;Ljava/lang/String;Lru/rustore/sdk/pay/model/SdkTheme;Ljava/lang/String;Lru/rustore/sdk/pay/model/PurchaseId;I)Lru/rustore/sdk/reactive/single/Single;

    .line 382
    .line 383
    .line 384
    move-result-object v1

    .line 385
    new-instance v2, Lru/rustore/sdk/pay/internal/hb;

    .line 386
    .line 387
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ob;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 388
    .line 389
    invoke-direct {v2, v0}, Lru/rustore/sdk/pay/internal/hb;-><init>(Ljava/lang/Object;)V

    .line 390
    .line 391
    .line 392
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    new-instance v1, Lru/rustore/sdk/pay/internal/ia;

    .line 397
    .line 398
    invoke-direct {v1, v11}, Lru/rustore/sdk/pay/internal/ia;-><init>(Ljava/lang/Object;)V

    .line 399
    .line 400
    .line 401
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 402
    .line 403
    .line 404
    move-result-object v0

    .line 405
    new-instance v1, Lru/rustore/sdk/pay/internal/nc;

    .line 406
    .line 407
    iget-object v2, v10, Lru/rustore/sdk/pay/internal/uc;->b:Lru/rustore/sdk/pay/internal/pb;

    .line 408
    .line 409
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/nc;-><init>(Ljava/lang/Object;)V

    .line 410
    .line 411
    .line 412
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    new-instance v1, Lru/rustore/sdk/pay/internal/yj;

    .line 417
    .line 418
    invoke-direct {v1, p1, v9}, Lru/rustore/sdk/pay/internal/yj;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/zj;)V

    .line 419
    .line 420
    .line 421
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    sget-object v1, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 426
    .line 427
    invoke-virtual {v1}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 428
    .line 429
    .line 430
    move-result-object v1

    .line 431
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    new-instance v1, Lru/rustore/sdk/pay/internal/ak;

    .line 436
    .line 437
    invoke-direct {v1, p0}, Lru/rustore/sdk/pay/internal/ak;-><init>(Lru/rustore/sdk/pay/internal/ck;)V

    .line 438
    .line 439
    .line 440
    new-instance v2, Lru/rustore/sdk/pay/internal/bk;

    .line 441
    .line 442
    invoke-direct {v2, p0}, Lru/rustore/sdk/pay/internal/bk;-><init>(Lru/rustore/sdk/pay/internal/ck;)V

    .line 443
    .line 444
    .line 445
    invoke-static {v0, v1, v2}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 446
    .line 447
    .line 448
    move-result-object v0

    .line 449
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/ck;->j:Lru/rustore/sdk/reactive/core/Disposable;

    .line 450
    .line 451
    return-void

    .line 452
    :cond_a
    new-instance v0, Lׅ/zm;

    .line 453
    .line 454
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 455
    .line 456
    .line 457
    throw v0

    .line 458
    :cond_b
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 459
    .line 460
    const-string v3, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 461
    .line 462
    invoke-direct {v0, v3, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 463
    .line 464
    .line 465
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
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ck;->a:Lru/rustore/sdk/pay/model/PurchaseId;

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
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ck;->h:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 2
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 3
    check-cast v0, Lru/rustore/sdk/pay/internal/r6;

    .line 4
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/r6$b;

    if-eqz v1, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0, p1}, Lru/rustore/sdk/pay/internal/ck;->a(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/Throwable;)Lru/rustore/sdk/pay/internal/ej$b$b;

    move-result-object p1

    goto :goto_0

    .line 5
    :cond_0
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/r6$a;

    if-eqz v1, :cond_1

    .line 6
    check-cast v0, Lru/rustore/sdk/pay/internal/r6$a;

    .line 7
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r6$a;->a:Lru/rustore/sdk/pay/internal/v0;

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
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/r6$c;

    if-eqz v1, :cond_2

    check-cast v0, Lru/rustore/sdk/pay/internal/r6$c;

    .line 13
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r6$c;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 14
    invoke-virtual {p0, v0, p1}, Lru/rustore/sdk/pay/internal/ck;->a(Lru/rustore/sdk/pay/internal/rd;Ljava/lang/Throwable;)Lru/rustore/sdk/pay/internal/ej$b$b;

    move-result-object p1

    .line 15
    :goto_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ck;->e:Lru/rustore/sdk/pay/internal/xj;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/xj;->a:Lru/rustore/sdk/pay/internal/an;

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
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ck;->j:Lru/rustore/sdk/reactive/core/Disposable;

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
