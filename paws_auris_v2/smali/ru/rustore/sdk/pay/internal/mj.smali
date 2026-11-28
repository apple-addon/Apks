.class public final Lru/rustore/sdk/pay/internal/mj;
.super Lׅ/s72;
.source "_"


# static fields
.field public static final f:Ljava/util/List;


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/cp;

.field public final b:Lru/rustore/sdk/pay/internal/ej;

.field public final c:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

.field public final d:Lru/rustore/sdk/reactive/subject/Subject;

.field public e:Lru/rustore/sdk/reactive/core/Disposable;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "4000021"

    .line 2
    .line 3
    const-string v1, "4010004"

    .line 4
    .line 5
    const-string v2, "4000019"

    .line 6
    .line 7
    const-string v3, "4000020"

    .line 8
    .line 9
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->O([Ljava/lang/Object;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lru/rustore/sdk/pay/internal/mj;->f:Ljava/util/List;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Lru/rustore/sdk/pay/internal/ej;)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    sget-object v2, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v2, :cond_29

    .line 9
    .line 10
    const-string v4, "result"

    .line 11
    .line 12
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0}, Lׅ/s72;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v2, v0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 19
    .line 20
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/mj;->b:Lru/rustore/sdk/pay/internal/ej;

    .line 21
    .line 22
    new-instance v4, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 23
    .line 24
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/hp;->P1:Lkotlin/Lazy;

    .line 25
    .line 26
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    check-cast v5, Lru/rustore/sdk/pay/internal/tt;

    .line 31
    .line 32
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/tt;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 33
    .line 34
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/kp;->c:Lru/rustore/sdk/pay/internal/q;

    .line 35
    .line 36
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/q;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 37
    .line 38
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    check-cast v5, Lru/rustore/sdk/pay/internal/jp;

    .line 43
    .line 44
    instance-of v5, v5, Lru/rustore/sdk/pay/internal/jp$b;

    .line 45
    .line 46
    const/4 v6, 0x0

    .line 47
    const/4 v7, 0x1

    .line 48
    if-nez v5, :cond_0

    .line 49
    .line 50
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/hp;->P1:Lkotlin/Lazy;

    .line 51
    .line 52
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    check-cast v5, Lru/rustore/sdk/pay/internal/tt;

    .line 57
    .line 58
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/tt;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 59
    .line 60
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/kp;->c:Lru/rustore/sdk/pay/internal/q;

    .line 61
    .line 62
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/q;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 63
    .line 64
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    check-cast v5, Lru/rustore/sdk/pay/internal/jp;

    .line 69
    .line 70
    instance-of v5, v5, Lru/rustore/sdk/pay/internal/jp$c;

    .line 71
    .line 72
    if-nez v5, :cond_0

    .line 73
    .line 74
    const/4 v10, 0x1

    .line 75
    goto :goto_0

    .line 76
    :cond_0
    const/4 v10, 0x0

    .line 77
    :goto_0
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/hp;->h3:Lkotlin/Lazy;

    .line 78
    .line 79
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    check-cast v5, Lru/rustore/sdk/pay/internal/w7;

    .line 84
    .line 85
    invoke-virtual {v5}, Lru/rustore/sdk/pay/internal/w7;->a()Lru/rustore/sdk/pay/internal/nn;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    iget-boolean v14, v5, Lru/rustore/sdk/pay/internal/nn;->a:Z

    .line 90
    .line 91
    instance-of v5, v1, Lru/rustore/sdk/pay/internal/ej$a$c;

    .line 92
    .line 93
    if-eqz v5, :cond_1

    .line 94
    .line 95
    new-instance v6, Lru/rustore/sdk/pay/internal/kj$c;

    .line 96
    .line 97
    move-object v7, v1

    .line 98
    check-cast v7, Lru/rustore/sdk/pay/internal/ej$a$c;

    .line 99
    .line 100
    iget-object v7, v7, Lru/rustore/sdk/pay/internal/ej$a$c;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 101
    .line 102
    invoke-direct {v6, v7, v14}, Lru/rustore/sdk/pay/internal/kj$c;-><init>(Lru/rustore/sdk/pay/internal/v0;Z)V

    .line 103
    .line 104
    .line 105
    goto/16 :goto_4

    .line 106
    .line 107
    :cond_1
    instance-of v8, v1, Lru/rustore/sdk/pay/internal/ej$b$c;

    .line 108
    .line 109
    if-eqz v8, :cond_3

    .line 110
    .line 111
    move-object v6, v1

    .line 112
    check-cast v6, Lru/rustore/sdk/pay/internal/ej$b$c;

    .line 113
    .line 114
    iget-object v7, v2, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 115
    .line 116
    invoke-interface {v7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    check-cast v7, Lru/rustore/sdk/pay/internal/h7;

    .line 121
    .line 122
    iget-object v7, v7, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 123
    .line 124
    iget-object v7, v7, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 125
    .line 126
    iget-object v7, v7, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 127
    .line 128
    instance-of v7, v7, Lru/rustore/sdk/pay/internal/j$c;

    .line 129
    .line 130
    if-eqz v7, :cond_2

    .line 131
    .line 132
    new-instance v7, Lru/rustore/sdk/pay/internal/kj$h;

    .line 133
    .line 134
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/ej$b$c;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 135
    .line 136
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/mj;->b()Lru/rustore/sdk/pay/internal/zm;

    .line 137
    .line 138
    .line 139
    move-result-object v8

    .line 140
    invoke-direct {v7, v6, v14, v8}, Lru/rustore/sdk/pay/internal/kj$h;-><init>(Lru/rustore/sdk/pay/internal/rd;ZLru/rustore/sdk/pay/internal/zm;)V

    .line 141
    .line 142
    .line 143
    move-object v6, v7

    .line 144
    goto/16 :goto_4

    .line 145
    .line 146
    :cond_2
    new-instance v8, Lru/rustore/sdk/pay/internal/kj$f;

    .line 147
    .line 148
    iget-object v9, v6, Lru/rustore/sdk/pay/internal/ej$b$c;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 149
    .line 150
    iget-object v6, v2, Lru/rustore/sdk/pay/internal/hp;->i2:Lkotlin/Lazy;

    .line 151
    .line 152
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    check-cast v6, Lru/rustore/sdk/pay/internal/mf;

    .line 157
    .line 158
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/mf;->a:Lru/rustore/sdk/pay/internal/lf;

    .line 159
    .line 160
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/lf;->a:Lru/rustore/sdk/pay/internal/kf;

    .line 161
    .line 162
    iget-boolean v12, v6, Lru/rustore/sdk/pay/internal/kf;->a:Z

    .line 163
    .line 164
    iget-object v6, v2, Lru/rustore/sdk/pay/internal/hp;->P1:Lkotlin/Lazy;

    .line 165
    .line 166
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    check-cast v6, Lru/rustore/sdk/pay/internal/tt;

    .line 171
    .line 172
    invoke-virtual {v6}, Lru/rustore/sdk/pay/internal/tt;->a()Lru/rustore/sdk/pay/internal/nt;

    .line 173
    .line 174
    .line 175
    move-result-object v13

    .line 176
    move v11, v14

    .line 177
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/mj;->b()Lru/rustore/sdk/pay/internal/zm;

    .line 178
    .line 179
    .line 180
    move-result-object v14

    .line 181
    invoke-direct/range {v8 .. v14}, Lru/rustore/sdk/pay/internal/kj$f;-><init>(Lru/rustore/sdk/pay/internal/rd;ZZZLru/rustore/sdk/pay/internal/nt;Lru/rustore/sdk/pay/internal/zm;)V

    .line 182
    .line 183
    .line 184
    move-object v6, v8

    .line 185
    goto/16 :goto_4

    .line 186
    .line 187
    :cond_3
    instance-of v8, v1, Lru/rustore/sdk/pay/internal/ej$a$b;

    .line 188
    .line 189
    if-eqz v8, :cond_7

    .line 190
    .line 191
    move-object v8, v1

    .line 192
    check-cast v8, Lru/rustore/sdk/pay/internal/ej$a$b;

    .line 193
    .line 194
    iget-object v9, v8, Lru/rustore/sdk/pay/internal/ej$a$b;->d:Ljava/lang/Throwable;

    .line 195
    .line 196
    instance-of v10, v9, Lru/rustore/sdk/pay/internal/d2;

    .line 197
    .line 198
    if-eqz v10, :cond_4

    .line 199
    .line 200
    new-instance v6, Lru/rustore/sdk/pay/internal/kj$a;

    .line 201
    .line 202
    check-cast v9, Lru/rustore/sdk/pay/internal/d2;

    .line 203
    .line 204
    iget-object v7, v9, Lru/rustore/sdk/pay/internal/d2;->a:Ljava/lang/String;

    .line 205
    .line 206
    invoke-direct {v6, v7, v14}, Lru/rustore/sdk/pay/internal/kj$a;-><init>(Ljava/lang/String;Z)V

    .line 207
    .line 208
    .line 209
    goto/16 :goto_4

    .line 210
    .line 211
    :cond_4
    new-instance v10, Lru/rustore/sdk/pay/internal/kj$b;

    .line 212
    .line 213
    instance-of v11, v9, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;

    .line 214
    .line 215
    if-eqz v11, :cond_5

    .line 216
    .line 217
    sget-object v11, Lru/rustore/sdk/pay/internal/mj;->f:Ljava/util/List;

    .line 218
    .line 219
    check-cast v9, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;

    .line 220
    .line 221
    invoke-virtual {v9}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;->getCode()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v9

    .line 225
    invoke-static {v11, v9}, Lkotlin/collections/CollectionsKt;->y(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v9

    .line 229
    if-nez v9, :cond_6

    .line 230
    .line 231
    :cond_5
    const/4 v6, 0x1

    .line 232
    :cond_6
    invoke-direct {v10, v8, v6, v14}, Lru/rustore/sdk/pay/internal/kj$b;-><init>(Lru/rustore/sdk/pay/internal/ej$a$b;ZZ)V

    .line 233
    .line 234
    .line 235
    move-object v6, v10

    .line 236
    goto/16 :goto_4

    .line 237
    .line 238
    :cond_7
    instance-of v8, v1, Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 239
    .line 240
    if-eqz v8, :cond_c

    .line 241
    .line 242
    move-object v12, v1

    .line 243
    check-cast v12, Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 244
    .line 245
    iget-object v8, v12, Lru/rustore/sdk/pay/internal/ej$b$b;->i:Ljava/lang/Throwable;

    .line 246
    .line 247
    instance-of v9, v8, Lru/rustore/sdk/pay/internal/d2;

    .line 248
    .line 249
    if-eqz v9, :cond_8

    .line 250
    .line 251
    check-cast v8, Lru/rustore/sdk/pay/internal/d2;

    .line 252
    .line 253
    iget-object v6, v8, Lru/rustore/sdk/pay/internal/d2;->a:Ljava/lang/String;

    .line 254
    .line 255
    iget-object v7, v2, Lru/rustore/sdk/pay/internal/hp;->i2:Lkotlin/Lazy;

    .line 256
    .line 257
    invoke-interface {v7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v7

    .line 261
    check-cast v7, Lru/rustore/sdk/pay/internal/mf;

    .line 262
    .line 263
    iget-object v7, v7, Lru/rustore/sdk/pay/internal/mf;->a:Lru/rustore/sdk/pay/internal/lf;

    .line 264
    .line 265
    iget-object v7, v7, Lru/rustore/sdk/pay/internal/lf;->a:Lru/rustore/sdk/pay/internal/kf;

    .line 266
    .line 267
    iget-boolean v15, v7, Lru/rustore/sdk/pay/internal/kf;->a:Z

    .line 268
    .line 269
    iget-object v7, v2, Lru/rustore/sdk/pay/internal/hp;->P1:Lkotlin/Lazy;

    .line 270
    .line 271
    invoke-interface {v7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v7

    .line 275
    check-cast v7, Lru/rustore/sdk/pay/internal/tt;

    .line 276
    .line 277
    invoke-virtual {v7}, Lru/rustore/sdk/pay/internal/tt;->a()Lru/rustore/sdk/pay/internal/nt;

    .line 278
    .line 279
    .line 280
    move-result-object v16

    .line 281
    new-instance v11, Lru/rustore/sdk/pay/internal/kj$d;

    .line 282
    .line 283
    move-object v13, v12

    .line 284
    move v12, v14

    .line 285
    move-object v14, v6

    .line 286
    invoke-direct/range {v11 .. v16}, Lru/rustore/sdk/pay/internal/kj$d;-><init>(ZLru/rustore/sdk/pay/internal/ej$b$b;Ljava/lang/String;ZLru/rustore/sdk/pay/internal/nt;)V

    .line 287
    .line 288
    .line 289
    :goto_1
    move-object v6, v11

    .line 290
    goto/16 :goto_4

    .line 291
    .line 292
    :cond_8
    iget-object v8, v2, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 293
    .line 294
    invoke-interface {v8}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v8

    .line 298
    check-cast v8, Lru/rustore/sdk/pay/internal/h7;

    .line 299
    .line 300
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 301
    .line 302
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 303
    .line 304
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 305
    .line 306
    instance-of v8, v8, Lru/rustore/sdk/pay/internal/j$c;

    .line 307
    .line 308
    if-eqz v8, :cond_9

    .line 309
    .line 310
    new-instance v6, Lru/rustore/sdk/pay/internal/kj$g;

    .line 311
    .line 312
    invoke-direct {v6, v12, v14}, Lru/rustore/sdk/pay/internal/kj$g;-><init>(Lru/rustore/sdk/pay/internal/ej$b$b;Z)V

    .line 313
    .line 314
    .line 315
    goto/16 :goto_4

    .line 316
    .line 317
    :cond_9
    iget-object v8, v12, Lru/rustore/sdk/pay/internal/ej$b$b;->i:Ljava/lang/Throwable;

    .line 318
    .line 319
    instance-of v9, v8, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;

    .line 320
    .line 321
    if-eqz v9, :cond_b

    .line 322
    .line 323
    sget-object v9, Lru/rustore/sdk/pay/internal/mj;->f:Ljava/util/List;

    .line 324
    .line 325
    check-cast v8, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;

    .line 326
    .line 327
    invoke-virtual {v8}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;->getCode()Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v8

    .line 331
    invoke-static {v9, v8}, Lkotlin/collections/CollectionsKt;->y(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v8

    .line 335
    if-nez v8, :cond_a

    .line 336
    .line 337
    goto :goto_2

    .line 338
    :cond_a
    const/4 v13, 0x0

    .line 339
    goto :goto_3

    .line 340
    :cond_b
    :goto_2
    const/4 v13, 0x1

    .line 341
    :goto_3
    iget-object v6, v2, Lru/rustore/sdk/pay/internal/hp;->i2:Lkotlin/Lazy;

    .line 342
    .line 343
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v6

    .line 347
    check-cast v6, Lru/rustore/sdk/pay/internal/mf;

    .line 348
    .line 349
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/mf;->a:Lru/rustore/sdk/pay/internal/lf;

    .line 350
    .line 351
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/lf;->a:Lru/rustore/sdk/pay/internal/kf;

    .line 352
    .line 353
    iget-boolean v15, v6, Lru/rustore/sdk/pay/internal/kf;->a:Z

    .line 354
    .line 355
    iget-object v6, v2, Lru/rustore/sdk/pay/internal/hp;->P1:Lkotlin/Lazy;

    .line 356
    .line 357
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v6

    .line 361
    check-cast v6, Lru/rustore/sdk/pay/internal/tt;

    .line 362
    .line 363
    invoke-virtual {v6}, Lru/rustore/sdk/pay/internal/tt;->a()Lru/rustore/sdk/pay/internal/nt;

    .line 364
    .line 365
    .line 366
    move-result-object v16

    .line 367
    new-instance v11, Lru/rustore/sdk/pay/internal/kj$e;

    .line 368
    .line 369
    invoke-direct/range {v11 .. v16}, Lru/rustore/sdk/pay/internal/kj$e;-><init>(Lru/rustore/sdk/pay/internal/ej$b$b;ZZZLru/rustore/sdk/pay/internal/nt;)V

    .line 370
    .line 371
    .line 372
    goto :goto_1

    .line 373
    :cond_c
    instance-of v6, v1, Lru/rustore/sdk/pay/internal/ej$a$a;

    .line 374
    .line 375
    const-string v8, "Incorrect or unhandled type of purchase result: "

    .line 376
    .line 377
    if-eqz v6, :cond_d

    .line 378
    .line 379
    new-instance v6, Ljava/lang/IllegalStateException;

    .line 380
    .line 381
    new-instance v9, Ljava/lang/StringBuilder;

    .line 382
    .line 383
    invoke-direct {v9, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v8

    .line 393
    invoke-direct {v6, v8}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    iget-object v8, v2, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 397
    .line 398
    invoke-interface {v8}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v8

    .line 402
    check-cast v8, Lru/rustore/sdk/pay/internal/r9;

    .line 403
    .line 404
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 405
    .line 406
    .line 407
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 408
    .line 409
    invoke-static {v8, v6}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 410
    .line 411
    .line 412
    move-object v8, v1

    .line 413
    check-cast v8, Lru/rustore/sdk/pay/internal/ej$a$a;

    .line 414
    .line 415
    iget-object v9, v8, Lru/rustore/sdk/pay/internal/ej$a$a;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 416
    .line 417
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/ej$a$a;->b:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 418
    .line 419
    new-instance v10, Lru/rustore/sdk/pay/internal/ej$a$b;

    .line 420
    .line 421
    invoke-direct {v10, v9, v3, v8, v6}, Lru/rustore/sdk/pay/internal/ej$a$b;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Throwable;)V

    .line 422
    .line 423
    .line 424
    new-instance v6, Lru/rustore/sdk/pay/internal/kj$b;

    .line 425
    .line 426
    invoke-direct {v6, v10, v7, v14}, Lru/rustore/sdk/pay/internal/kj$b;-><init>(Lru/rustore/sdk/pay/internal/ej$a$b;ZZ)V

    .line 427
    .line 428
    .line 429
    goto :goto_4

    .line 430
    :cond_d
    instance-of v6, v1, Lru/rustore/sdk/pay/internal/ej$b$a;

    .line 431
    .line 432
    if-eqz v6, :cond_28

    .line 433
    .line 434
    move-object v6, v1

    .line 435
    check-cast v6, Lru/rustore/sdk/pay/internal/ej$b$a;

    .line 436
    .line 437
    new-instance v7, Ljava/lang/IllegalStateException;

    .line 438
    .line 439
    new-instance v9, Ljava/lang/StringBuilder;

    .line 440
    .line 441
    invoke-direct {v9, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 445
    .line 446
    .line 447
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v8

    .line 451
    invoke-direct {v7, v8}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 452
    .line 453
    .line 454
    iget-object v8, v2, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 455
    .line 456
    invoke-interface {v8}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v8

    .line 460
    check-cast v8, Lru/rustore/sdk/pay/internal/r9;

    .line 461
    .line 462
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 463
    .line 464
    .line 465
    iget-object v8, v8, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 466
    .line 467
    invoke-static {v8, v7}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 468
    .line 469
    .line 470
    iget-object v8, v6, Lru/rustore/sdk/pay/internal/ej$b$a;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 471
    .line 472
    iget-object v9, v6, Lru/rustore/sdk/pay/internal/ej$b$a;->b:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 473
    .line 474
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/ej$b$a;->c:Lru/rustore/sdk/pay/model/ProductType;

    .line 475
    .line 476
    new-instance v15, Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 477
    .line 478
    invoke-static {v14}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 479
    .line 480
    .line 481
    move-result-object v22

    .line 482
    const/16 v19, 0x0

    .line 483
    .line 484
    const/16 v20, 0x0

    .line 485
    .line 486
    const/16 v16, 0x0

    .line 487
    .line 488
    const/16 v18, 0x0

    .line 489
    .line 490
    move-object/from16 v23, v6

    .line 491
    .line 492
    move-object/from16 v24, v7

    .line 493
    .line 494
    move-object/from16 v17, v8

    .line 495
    .line 496
    move-object/from16 v21, v9

    .line 497
    .line 498
    invoke-direct/range {v15 .. v24}, Lru/rustore/sdk/pay/internal/ej$b$b;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    .line 499
    .line 500
    .line 501
    iget-object v6, v2, Lru/rustore/sdk/pay/internal/hp;->i2:Lkotlin/Lazy;

    .line 502
    .line 503
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v6

    .line 507
    check-cast v6, Lru/rustore/sdk/pay/internal/mf;

    .line 508
    .line 509
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/mf;->a:Lru/rustore/sdk/pay/internal/lf;

    .line 510
    .line 511
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/lf;->a:Lru/rustore/sdk/pay/internal/kf;

    .line 512
    .line 513
    iget-boolean v6, v6, Lru/rustore/sdk/pay/internal/kf;->a:Z

    .line 514
    .line 515
    iget-object v7, v2, Lru/rustore/sdk/pay/internal/hp;->P1:Lkotlin/Lazy;

    .line 516
    .line 517
    invoke-interface {v7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 518
    .line 519
    .line 520
    move-result-object v7

    .line 521
    check-cast v7, Lru/rustore/sdk/pay/internal/tt;

    .line 522
    .line 523
    invoke-virtual {v7}, Lru/rustore/sdk/pay/internal/tt;->a()Lru/rustore/sdk/pay/internal/nt;

    .line 524
    .line 525
    .line 526
    move-result-object v16

    .line 527
    new-instance v11, Lru/rustore/sdk/pay/internal/kj$e;

    .line 528
    .line 529
    const/4 v13, 0x1

    .line 530
    move-object v12, v15

    .line 531
    move v15, v6

    .line 532
    invoke-direct/range {v11 .. v16}, Lru/rustore/sdk/pay/internal/kj$e;-><init>(Lru/rustore/sdk/pay/internal/ej$b$b;ZZZLru/rustore/sdk/pay/internal/nt;)V

    .line 533
    .line 534
    .line 535
    goto/16 :goto_1

    .line 536
    .line 537
    :goto_4
    invoke-direct {v4, v6}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 538
    .line 539
    .line 540
    iput-object v4, v0, Lru/rustore/sdk/pay/internal/mj;->c:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 541
    .line 542
    invoke-static {v4}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 543
    .line 544
    .line 545
    move-result-object v6

    .line 546
    iput-object v6, v0, Lru/rustore/sdk/pay/internal/mj;->d:Lru/rustore/sdk/reactive/subject/Subject;

    .line 547
    .line 548
    instance-of v6, v1, Lru/rustore/sdk/pay/internal/ej$b;

    .line 549
    .line 550
    if-eqz v6, :cond_e

    .line 551
    .line 552
    iget-object v6, v2, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 553
    .line 554
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 555
    .line 556
    .line 557
    move-result-object v6

    .line 558
    check-cast v6, Lru/rustore/sdk/pay/internal/n7;

    .line 559
    .line 560
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 561
    .line 562
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 563
    .line 564
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 565
    .line 566
    if-eqz v6, :cond_f

    .line 567
    .line 568
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/rd;->e:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 569
    .line 570
    goto :goto_5

    .line 571
    :cond_e
    instance-of v6, v1, Lru/rustore/sdk/pay/internal/ej$a;

    .line 572
    .line 573
    if-eqz v6, :cond_27

    .line 574
    .line 575
    iget-object v6, v2, Lru/rustore/sdk/pay/internal/hp;->v2:Lkotlin/Lazy;

    .line 576
    .line 577
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 578
    .line 579
    .line 580
    move-result-object v6

    .line 581
    check-cast v6, Lru/rustore/sdk/pay/internal/u7;

    .line 582
    .line 583
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 584
    .line 585
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 586
    .line 587
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 588
    .line 589
    if-eqz v6, :cond_f

    .line 590
    .line 591
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/v0;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 592
    .line 593
    goto :goto_5

    .line 594
    :cond_f
    move-object v6, v3

    .line 595
    :goto_5
    if-nez v6, :cond_10

    .line 596
    .line 597
    goto :goto_6

    .line 598
    :cond_10
    instance-of v7, v1, Lru/rustore/sdk/pay/internal/ej$b$c;

    .line 599
    .line 600
    if-eqz v7, :cond_11

    .line 601
    .line 602
    check-cast v1, Lru/rustore/sdk/pay/internal/ej$b$c;

    .line 603
    .line 604
    new-instance v5, Lru/rustore/sdk/pay/internal/ej$b$c;

    .line 605
    .line 606
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ej$b$c;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 607
    .line 608
    const/16 v7, 0x1ef

    .line 609
    .line 610
    invoke-static {v1, v6, v3, v7}, Lru/rustore/sdk/pay/internal/rd;->a(Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/internal/wi$a;I)Lru/rustore/sdk/pay/internal/rd;

    .line 611
    .line 612
    .line 613
    move-result-object v1

    .line 614
    invoke-direct {v5, v1}, Lru/rustore/sdk/pay/internal/ej$b$c;-><init>(Lru/rustore/sdk/pay/internal/rd;)V

    .line 615
    .line 616
    .line 617
    goto :goto_7

    .line 618
    :cond_11
    instance-of v7, v1, Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 619
    .line 620
    if-eqz v7, :cond_13

    .line 621
    .line 622
    check-cast v1, Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 623
    .line 624
    const/16 v5, 0x1df

    .line 625
    .line 626
    invoke-static {v1, v6, v3, v5}, Lru/rustore/sdk/pay/internal/ej$b$b;->a(Lru/rustore/sdk/pay/internal/ej$b$b;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;I)Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 627
    .line 628
    .line 629
    move-result-object v1

    .line 630
    :cond_12
    :goto_6
    move-object v5, v1

    .line 631
    goto :goto_7

    .line 632
    :cond_13
    instance-of v7, v1, Lru/rustore/sdk/pay/internal/ej$b$a;

    .line 633
    .line 634
    if-eqz v7, :cond_14

    .line 635
    .line 636
    check-cast v1, Lru/rustore/sdk/pay/internal/ej$b$a;

    .line 637
    .line 638
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/ej$b$a;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 639
    .line 640
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ej$b$a;->c:Lru/rustore/sdk/pay/model/ProductType;

    .line 641
    .line 642
    new-instance v7, Lru/rustore/sdk/pay/internal/ej$b$a;

    .line 643
    .line 644
    invoke-direct {v7, v5, v6, v1}, Lru/rustore/sdk/pay/internal/ej$b$a;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/model/ProductType;)V

    .line 645
    .line 646
    .line 647
    move-object v5, v7

    .line 648
    goto :goto_7

    .line 649
    :cond_14
    if-eqz v5, :cond_15

    .line 650
    .line 651
    check-cast v1, Lru/rustore/sdk/pay/internal/ej$a$c;

    .line 652
    .line 653
    new-instance v5, Lru/rustore/sdk/pay/internal/ej$a$c;

    .line 654
    .line 655
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ej$a$c;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 656
    .line 657
    const/16 v7, 0x17

    .line 658
    .line 659
    invoke-static {v1, v6, v3, v7}, Lru/rustore/sdk/pay/internal/v0;->a(Lru/rustore/sdk/pay/internal/v0;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/internal/u0;I)Lru/rustore/sdk/pay/internal/v0;

    .line 660
    .line 661
    .line 662
    move-result-object v1

    .line 663
    invoke-direct {v5, v1}, Lru/rustore/sdk/pay/internal/ej$a$c;-><init>(Lru/rustore/sdk/pay/internal/v0;)V

    .line 664
    .line 665
    .line 666
    goto :goto_7

    .line 667
    :cond_15
    instance-of v5, v1, Lru/rustore/sdk/pay/internal/ej$a$b;

    .line 668
    .line 669
    if-eqz v5, :cond_16

    .line 670
    .line 671
    check-cast v1, Lru/rustore/sdk/pay/internal/ej$a$b;

    .line 672
    .line 673
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/ej$a$b;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 674
    .line 675
    iget-object v7, v1, Lru/rustore/sdk/pay/internal/ej$a$b;->c:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 676
    .line 677
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ej$a$b;->d:Ljava/lang/Throwable;

    .line 678
    .line 679
    const-string v8, "cause"

    .line 680
    .line 681
    invoke-static {v1, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 682
    .line 683
    .line 684
    new-instance v8, Lru/rustore/sdk/pay/internal/ej$a$b;

    .line 685
    .line 686
    invoke-direct {v8, v5, v7, v6, v1}, Lru/rustore/sdk/pay/internal/ej$a$b;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Throwable;)V

    .line 687
    .line 688
    .line 689
    move-object v5, v8

    .line 690
    goto :goto_7

    .line 691
    :cond_16
    instance-of v5, v1, Lru/rustore/sdk/pay/internal/ej$a$a;

    .line 692
    .line 693
    if-eqz v5, :cond_12

    .line 694
    .line 695
    check-cast v1, Lru/rustore/sdk/pay/internal/ej$a$a;

    .line 696
    .line 697
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ej$a$a;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 698
    .line 699
    new-instance v5, Lru/rustore/sdk/pay/internal/ej$a$a;

    .line 700
    .line 701
    invoke-direct {v5, v1, v6}, Lru/rustore/sdk/pay/internal/ej$a$a;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 702
    .line 703
    .line 704
    :goto_7
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/hp;->s3:Lkotlin/Lazy;

    .line 705
    .line 706
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 707
    .line 708
    .line 709
    move-result-object v1

    .line 710
    check-cast v1, Lru/rustore/sdk/pay/internal/n;

    .line 711
    .line 712
    new-instance v6, Lru/rustore/sdk/pay/internal/m$a;

    .line 713
    .line 714
    invoke-direct {v6, v5}, Lru/rustore/sdk/pay/internal/m$a;-><init>(Lru/rustore/sdk/pay/internal/ej;)V

    .line 715
    .line 716
    .line 717
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 718
    .line 719
    .line 720
    iput-object v6, v1, Lru/rustore/sdk/pay/internal/n;->a:Lru/rustore/sdk/pay/internal/m;

    .line 721
    .line 722
    iget-object v1, v4, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 723
    .line 724
    check-cast v1, Lru/rustore/sdk/pay/internal/kj;

    .line 725
    .line 726
    instance-of v5, v1, Lru/rustore/sdk/pay/internal/kj$c;

    .line 727
    .line 728
    if-eqz v5, :cond_19

    .line 729
    .line 730
    check-cast v1, Lru/rustore/sdk/pay/internal/kj$c;

    .line 731
    .line 732
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/kj$c;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 733
    .line 734
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/mj;->a()Lru/rustore/sdk/pay/internal/n4;

    .line 735
    .line 736
    .line 737
    move-result-object v5

    .line 738
    if-eqz v5, :cond_17

    .line 739
    .line 740
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/n4;->a:Ljava/lang/String;

    .line 741
    .line 742
    move-object v7, v5

    .line 743
    goto :goto_8

    .line 744
    :cond_17
    move-object v7, v3

    .line 745
    :goto_8
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/mj;->a()Lru/rustore/sdk/pay/internal/n4;

    .line 746
    .line 747
    .line 748
    move-result-object v5

    .line 749
    if-eqz v5, :cond_18

    .line 750
    .line 751
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/n4;->h:Lru/rustore/sdk/pay/internal/b5;

    .line 752
    .line 753
    move-object v8, v5

    .line 754
    goto :goto_9

    .line 755
    :cond_18
    move-object v8, v3

    .line 756
    :goto_9
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/hp;->Z2:Lkotlin/Lazy;

    .line 757
    .line 758
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 759
    .line 760
    .line 761
    move-result-object v5

    .line 762
    move-object v6, v5

    .line 763
    check-cast v6, Lru/rustore/sdk/pay/internal/fj;

    .line 764
    .line 765
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 766
    .line 767
    .line 768
    const-string v5, "applicationPurchase"

    .line 769
    .line 770
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 771
    .line 772
    .line 773
    sget-object v9, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    .line 774
    .line 775
    iget-object v10, v1, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 776
    .line 777
    iget-object v11, v1, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 778
    .line 779
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/v0;->e:Lru/rustore/sdk/pay/internal/u0;

    .line 780
    .line 781
    iget-object v13, v5, Lru/rustore/sdk/pay/internal/u0;->e:Lru/rustore/sdk/pay/model/Price;

    .line 782
    .line 783
    iget-object v14, v5, Lru/rustore/sdk/pay/internal/u0;->d:Lru/rustore/sdk/pay/model/Price;

    .line 784
    .line 785
    const/4 v12, 0x0

    .line 786
    invoke-virtual/range {v6 .. v14}, Lru/rustore/sdk/pay/internal/fj;->a(Ljava/lang/String;Lru/rustore/sdk/pay/internal/b5;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/Price;)V

    .line 787
    .line 788
    .line 789
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 790
    .line 791
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 792
    .line 793
    invoke-virtual {v0, v9, v5, v1}, Lru/rustore/sdk/pay/internal/mj;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 794
    .line 795
    .line 796
    goto/16 :goto_f

    .line 797
    .line 798
    :cond_19
    instance-of v5, v1, Lru/rustore/sdk/pay/internal/kj$f;

    .line 799
    .line 800
    const-string v6, "analyticsProductType"

    .line 801
    .line 802
    if-eqz v5, :cond_1c

    .line 803
    .line 804
    check-cast v1, Lru/rustore/sdk/pay/internal/kj$f;

    .line 805
    .line 806
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/kj$f;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 807
    .line 808
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 809
    .line 810
    invoke-static {v5}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 811
    .line 812
    .line 813
    move-result-object v10

    .line 814
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/mj;->a()Lru/rustore/sdk/pay/internal/n4;

    .line 815
    .line 816
    .line 817
    move-result-object v5

    .line 818
    if-eqz v5, :cond_1a

    .line 819
    .line 820
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/n4;->a:Ljava/lang/String;

    .line 821
    .line 822
    move-object v8, v5

    .line 823
    goto :goto_a

    .line 824
    :cond_1a
    move-object v8, v3

    .line 825
    :goto_a
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/mj;->a()Lru/rustore/sdk/pay/internal/n4;

    .line 826
    .line 827
    .line 828
    move-result-object v5

    .line 829
    if-eqz v5, :cond_1b

    .line 830
    .line 831
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/n4;->h:Lru/rustore/sdk/pay/internal/b5;

    .line 832
    .line 833
    move-object v9, v5

    .line 834
    goto :goto_b

    .line 835
    :cond_1b
    move-object v9, v3

    .line 836
    :goto_b
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/hp;->Z2:Lkotlin/Lazy;

    .line 837
    .line 838
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 839
    .line 840
    .line 841
    move-result-object v5

    .line 842
    move-object v7, v5

    .line 843
    check-cast v7, Lru/rustore/sdk/pay/internal/fj;

    .line 844
    .line 845
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 846
    .line 847
    .line 848
    invoke-static {v10, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 849
    .line 850
    .line 851
    iget-object v11, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 852
    .line 853
    iget-object v12, v1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 854
    .line 855
    iget-object v13, v1, Lru/rustore/sdk/pay/internal/rd;->a:Lru/rustore/sdk/pay/model/OrderId;

    .line 856
    .line 857
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 858
    .line 859
    invoke-interface {v5}, Lru/rustore/sdk/pay/internal/wi;->a()Lru/rustore/sdk/pay/model/Price;

    .line 860
    .line 861
    .line 862
    move-result-object v14

    .line 863
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 864
    .line 865
    invoke-interface {v1}, Lru/rustore/sdk/pay/internal/wi;->b()Lru/rustore/sdk/pay/model/Price;

    .line 866
    .line 867
    .line 868
    move-result-object v15

    .line 869
    invoke-virtual/range {v7 .. v15}, Lru/rustore/sdk/pay/internal/fj;->a(Ljava/lang/String;Lru/rustore/sdk/pay/internal/b5;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/Price;)V

    .line 870
    .line 871
    .line 872
    goto/16 :goto_f

    .line 873
    .line 874
    :cond_1c
    instance-of v5, v1, Lru/rustore/sdk/pay/internal/kj$h;

    .line 875
    .line 876
    if-eqz v5, :cond_1f

    .line 877
    .line 878
    check-cast v1, Lru/rustore/sdk/pay/internal/kj$h;

    .line 879
    .line 880
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/kj$h;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 881
    .line 882
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 883
    .line 884
    invoke-static {v5}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 885
    .line 886
    .line 887
    move-result-object v10

    .line 888
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/mj;->a()Lru/rustore/sdk/pay/internal/n4;

    .line 889
    .line 890
    .line 891
    move-result-object v5

    .line 892
    if-eqz v5, :cond_1d

    .line 893
    .line 894
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/n4;->a:Ljava/lang/String;

    .line 895
    .line 896
    move-object v8, v5

    .line 897
    goto :goto_c

    .line 898
    :cond_1d
    move-object v8, v3

    .line 899
    :goto_c
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/mj;->a()Lru/rustore/sdk/pay/internal/n4;

    .line 900
    .line 901
    .line 902
    move-result-object v5

    .line 903
    if-eqz v5, :cond_1e

    .line 904
    .line 905
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/n4;->h:Lru/rustore/sdk/pay/internal/b5;

    .line 906
    .line 907
    move-object v9, v5

    .line 908
    goto :goto_d

    .line 909
    :cond_1e
    move-object v9, v3

    .line 910
    :goto_d
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/hp;->Z2:Lkotlin/Lazy;

    .line 911
    .line 912
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 913
    .line 914
    .line 915
    move-result-object v5

    .line 916
    move-object v7, v5

    .line 917
    check-cast v7, Lru/rustore/sdk/pay/internal/fj;

    .line 918
    .line 919
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 920
    .line 921
    .line 922
    invoke-static {v10, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 923
    .line 924
    .line 925
    iget-object v11, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 926
    .line 927
    iget-object v12, v1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 928
    .line 929
    iget-object v13, v1, Lru/rustore/sdk/pay/internal/rd;->a:Lru/rustore/sdk/pay/model/OrderId;

    .line 930
    .line 931
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 932
    .line 933
    invoke-interface {v5}, Lru/rustore/sdk/pay/internal/wi;->a()Lru/rustore/sdk/pay/model/Price;

    .line 934
    .line 935
    .line 936
    move-result-object v14

    .line 937
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 938
    .line 939
    invoke-interface {v1}, Lru/rustore/sdk/pay/internal/wi;->b()Lru/rustore/sdk/pay/model/Price;

    .line 940
    .line 941
    .line 942
    move-result-object v15

    .line 943
    invoke-virtual/range {v7 .. v15}, Lru/rustore/sdk/pay/internal/fj;->a(Ljava/lang/String;Lru/rustore/sdk/pay/internal/b5;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/Price;)V

    .line 944
    .line 945
    .line 946
    goto/16 :goto_f

    .line 947
    .line 948
    :cond_1f
    instance-of v5, v1, Lru/rustore/sdk/pay/internal/kj$b;

    .line 949
    .line 950
    if-eqz v5, :cond_20

    .line 951
    .line 952
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/hp;->Z2:Lkotlin/Lazy;

    .line 953
    .line 954
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 955
    .line 956
    .line 957
    move-result-object v5

    .line 958
    move-object v6, v5

    .line 959
    check-cast v6, Lru/rustore/sdk/pay/internal/fj;

    .line 960
    .line 961
    sget-object v7, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    .line 962
    .line 963
    check-cast v1, Lru/rustore/sdk/pay/internal/kj$b;

    .line 964
    .line 965
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/kj$b;->a:Lru/rustore/sdk/pay/internal/ej$a$b;

    .line 966
    .line 967
    iget-object v8, v5, Lru/rustore/sdk/pay/internal/ej$a$b;->c:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 968
    .line 969
    iget-object v9, v5, Lru/rustore/sdk/pay/internal/ej$a$b;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 970
    .line 971
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/ej$a$b;->d:Ljava/lang/Throwable;

    .line 972
    .line 973
    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 974
    .line 975
    .line 976
    move-result-object v10

    .line 977
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/kj$b;->a:Lru/rustore/sdk/pay/internal/ej$a$b;

    .line 978
    .line 979
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ej$a$b;->d:Ljava/lang/Throwable;

    .line 980
    .line 981
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/s;->a(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 982
    .line 983
    .line 984
    move-result-object v11

    .line 985
    invoke-virtual/range {v6 .. v11}, Lru/rustore/sdk/pay/internal/fj;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Ljava/lang/String;Ljava/lang/String;)V

    .line 986
    .line 987
    .line 988
    goto :goto_f

    .line 989
    :cond_20
    instance-of v5, v1, Lru/rustore/sdk/pay/internal/kj$e;

    .line 990
    .line 991
    if-eqz v5, :cond_22

    .line 992
    .line 993
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 994
    .line 995
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 996
    .line 997
    .line 998
    move-result-object v5

    .line 999
    check-cast v5, Lru/rustore/sdk/pay/internal/n7;

    .line 1000
    .line 1001
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 1002
    .line 1003
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 1004
    .line 1005
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 1006
    .line 1007
    iget-object v6, v2, Lru/rustore/sdk/pay/internal/hp;->Z2:Lkotlin/Lazy;

    .line 1008
    .line 1009
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v6

    .line 1013
    move-object v7, v6

    .line 1014
    check-cast v7, Lru/rustore/sdk/pay/internal/fj;

    .line 1015
    .line 1016
    if-eqz v5, :cond_21

    .line 1017
    .line 1018
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 1019
    .line 1020
    if-eqz v5, :cond_21

    .line 1021
    .line 1022
    invoke-static {v5}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v5

    .line 1026
    move-object v8, v5

    .line 1027
    goto :goto_e

    .line 1028
    :cond_21
    move-object v8, v3

    .line 1029
    :goto_e
    check-cast v1, Lru/rustore/sdk/pay/internal/kj$e;

    .line 1030
    .line 1031
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/kj$e;->a:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 1032
    .line 1033
    iget-object v9, v5, Lru/rustore/sdk/pay/internal/ej$b$b;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 1034
    .line 1035
    iget-object v10, v5, Lru/rustore/sdk/pay/internal/ej$b$b;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 1036
    .line 1037
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/ej$b$b;->i:Ljava/lang/Throwable;

    .line 1038
    .line 1039
    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1040
    .line 1041
    .line 1042
    move-result-object v11

    .line 1043
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/kj$e;->a:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 1044
    .line 1045
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ej$b$b;->i:Ljava/lang/Throwable;

    .line 1046
    .line 1047
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/s;->a(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v12

    .line 1051
    invoke-virtual/range {v7 .. v12}, Lru/rustore/sdk/pay/internal/fj;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Ljava/lang/String;Ljava/lang/String;)V

    .line 1052
    .line 1053
    .line 1054
    goto :goto_f

    .line 1055
    :cond_22
    instance-of v5, v1, Lru/rustore/sdk/pay/internal/kj$g;

    .line 1056
    .line 1057
    if-eqz v5, :cond_23

    .line 1058
    .line 1059
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/hp;->Z2:Lkotlin/Lazy;

    .line 1060
    .line 1061
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v5

    .line 1065
    move-object v6, v5

    .line 1066
    check-cast v6, Lru/rustore/sdk/pay/internal/fj;

    .line 1067
    .line 1068
    sget-object v7, Lru/rustore/sdk/pay/internal/t;->e:Lru/rustore/sdk/pay/internal/t;

    .line 1069
    .line 1070
    check-cast v1, Lru/rustore/sdk/pay/internal/kj$g;

    .line 1071
    .line 1072
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/kj$g;->a:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 1073
    .line 1074
    iget-object v8, v5, Lru/rustore/sdk/pay/internal/ej$b$b;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 1075
    .line 1076
    iget-object v9, v5, Lru/rustore/sdk/pay/internal/ej$b$b;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 1077
    .line 1078
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/ej$b$b;->i:Ljava/lang/Throwable;

    .line 1079
    .line 1080
    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v10

    .line 1084
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/kj$g;->a:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 1085
    .line 1086
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ej$b$b;->i:Ljava/lang/Throwable;

    .line 1087
    .line 1088
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/s;->a(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v11

    .line 1092
    invoke-virtual/range {v6 .. v11}, Lru/rustore/sdk/pay/internal/fj;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Ljava/lang/String;Ljava/lang/String;)V

    .line 1093
    .line 1094
    .line 1095
    :cond_23
    :goto_f
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/hp;->x3:Lkotlin/Lazy;

    .line 1096
    .line 1097
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 1098
    .line 1099
    .line 1100
    move-result-object v1

    .line 1101
    check-cast v1, Lru/rustore/sdk/pay/internal/g4;

    .line 1102
    .line 1103
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/g4;->a:Lru/rustore/sdk/pay/internal/xc;

    .line 1104
    .line 1105
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/xc;->a:Lru/rustore/sdk/pay/internal/wc;

    .line 1106
    .line 1107
    iput-object v3, v1, Lru/rustore/sdk/pay/internal/wc;->a:Lru/rustore/sdk/pay/internal/vc;

    .line 1108
    .line 1109
    iget-object v1, v4, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 1110
    .line 1111
    check-cast v1, Lru/rustore/sdk/pay/internal/kj;

    .line 1112
    .line 1113
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/kj$c;

    .line 1114
    .line 1115
    if-eqz v2, :cond_24

    .line 1116
    .line 1117
    sget-object v2, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    .line 1118
    .line 1119
    check-cast v1, Lru/rustore/sdk/pay/internal/kj$c;

    .line 1120
    .line 1121
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/kj$c;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 1122
    .line 1123
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 1124
    .line 1125
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 1126
    .line 1127
    invoke-virtual {v0, v2, v3, v1}, Lru/rustore/sdk/pay/internal/mj;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 1128
    .line 1129
    .line 1130
    return-void

    .line 1131
    :cond_24
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/kj$f;

    .line 1132
    .line 1133
    if-eqz v2, :cond_25

    .line 1134
    .line 1135
    move-object v2, v1

    .line 1136
    check-cast v2, Lru/rustore/sdk/pay/internal/kj$f;

    .line 1137
    .line 1138
    iget-boolean v3, v2, Lru/rustore/sdk/pay/internal/kj$f;->b:Z

    .line 1139
    .line 1140
    if-nez v3, :cond_25

    .line 1141
    .line 1142
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/kj$f;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 1143
    .line 1144
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 1145
    .line 1146
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 1147
    .line 1148
    .line 1149
    move-result-object v1

    .line 1150
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/kj$f;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 1151
    .line 1152
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 1153
    .line 1154
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 1155
    .line 1156
    invoke-virtual {v0, v1, v3, v2}, Lru/rustore/sdk/pay/internal/mj;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 1157
    .line 1158
    .line 1159
    return-void

    .line 1160
    :cond_25
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/kj$h;

    .line 1161
    .line 1162
    if-eqz v2, :cond_26

    .line 1163
    .line 1164
    sget-object v2, Lru/rustore/sdk/pay/internal/t;->e:Lru/rustore/sdk/pay/internal/t;

    .line 1165
    .line 1166
    check-cast v1, Lru/rustore/sdk/pay/internal/kj$h;

    .line 1167
    .line 1168
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/kj$h;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 1169
    .line 1170
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 1171
    .line 1172
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 1173
    .line 1174
    invoke-virtual {v0, v2, v3, v1}, Lru/rustore/sdk/pay/internal/mj;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 1175
    .line 1176
    .line 1177
    :cond_26
    return-void

    .line 1178
    :cond_27
    new-instance v1, Lׅ/zm;

    .line 1179
    .line 1180
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 1181
    .line 1182
    .line 1183
    throw v1

    .line 1184
    :cond_28
    new-instance v1, Lׅ/zm;

    .line 1185
    .line 1186
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 1187
    .line 1188
    .line 1189
    throw v1

    .line 1190
    :cond_29
    new-instance v1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 1191
    .line 1192
    const-string v2, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 1193
    .line 1194
    const/4 v4, 0x2

    .line 1195
    invoke-direct {v1, v2, v3, v4, v3}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1196
    .line 1197
    .line 1198
    throw v1
.end method


# virtual methods
.method public final a()Lru/rustore/sdk/pay/internal/n4;
    .locals 6

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->o2:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/h6;

    .line 4
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h6;->a:Lru/rustore/sdk/pay/internal/x3;

    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/x3;->a:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 6
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 7
    check-cast v0, Lru/rustore/sdk/pay/internal/q5;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    .line 8
    :cond_0
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/q5;->a:Lru/rustore/sdk/pay/internal/e5;

    .line 9
    instance-of v2, v0, Lru/rustore/sdk/pay/internal/e5$a;

    if-eqz v2, :cond_3

    .line 10
    check-cast v0, Lru/rustore/sdk/pay/internal/e5$a;

    .line 11
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e5$a;->a:Ljava/util/List;

    .line 12
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lru/rustore/sdk/pay/internal/n4;

    .line 13
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/n4;->e:Lru/rustore/sdk/pay/internal/x4;

    .line 14
    instance-of v3, v3, Lru/rustore/sdk/pay/internal/x4$c;

    if-eqz v3, :cond_1

    move-object v1, v2

    :cond_2
    check-cast v1, Lru/rustore/sdk/pay/internal/n4;

    return-object v1

    .line 15
    :cond_3
    instance-of v2, v0, Lru/rustore/sdk/pay/internal/e5$b;

    if-eqz v2, :cond_7

    .line 16
    check-cast v0, Lru/rustore/sdk/pay/internal/e5$b;

    .line 17
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/e5$b;->b:Ljava/util/ArrayList;

    .line 18
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->Н(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lru/rustore/sdk/pay/internal/ap;

    if-eqz v2, :cond_6

    .line 19
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e5$b;->a:Ljava/util/List;

    .line 20
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lru/rustore/sdk/pay/internal/n4;

    .line 21
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/n4;->a:Ljava/lang/String;

    .line 22
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/ap;->a:Ljava/lang/String;

    .line 23
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    move-object v1, v3

    :cond_5
    check-cast v1, Lru/rustore/sdk/pay/internal/n4;

    :cond_6
    return-object v1

    .line 24
    :cond_7
    instance-of v2, v0, Lru/rustore/sdk/pay/internal/e5$c;

    const/4 v3, 0x1

    if-eqz v2, :cond_8

    const/4 v2, 0x1

    goto :goto_0

    .line 25
    :cond_8
    instance-of v2, v0, Lru/rustore/sdk/pay/internal/e5$d;

    :goto_0
    if-eqz v2, :cond_9

    goto :goto_1

    .line 26
    :cond_9
    instance-of v3, v0, Lru/rustore/sdk/pay/internal/e5$e;

    :goto_1
    if-eqz v3, :cond_a

    return-object v1

    .line 27
    :cond_a
    new-instance v0, Lׅ/zm;

    .line 28
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 29
    throw v0
.end method

.method public final a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 8

    .line 30
    sget-object v0, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    sget-object v1, Lru/rustore/sdk/pay/internal/mj$a;->a:Lru/rustore/sdk/pay/internal/mj$a;

    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v2

    const/4 v6, 0x2

    const/4 v7, 0x0

    const-wide/16 v3, 0xbb8

    const/4 v5, 0x0

    .line 31
    invoke-static/range {v2 .. v7}, Lru/rustore/sdk/reactive/single/SingleDelayKt;->delay$default(Lru/rustore/sdk/reactive/single/Single;JLru/rustore/sdk/reactive/core/Dispatcher;ILjava/lang/Object;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v0

    .line 32
    sget-object v1, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    invoke-virtual {v1}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object v2

    invoke-static {v0, v2}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v0

    .line 33
    invoke-virtual {v1}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object v1

    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v0

    .line 34
    new-instance v1, Lru/rustore/sdk/pay/internal/mj$b;

    invoke-direct {v1, p0, p1, p2, p3}, Lru/rustore/sdk/pay/internal/mj$b;-><init>(Lru/rustore/sdk/pay/internal/mj;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    const/4 p1, 0x0

    const/4 p2, 0x1

    invoke-static {v0, p1, v1, p2, p1}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    move-result-object p1

    .line 35
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/mj;->e:Lru/rustore/sdk/reactive/core/Disposable;

    return-void
.end method

.method public final b()Lru/rustore/sdk/pay/internal/zm;
    .locals 4

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->v3:Lkotlin/Lazy;

    .line 4
    .line 5
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lru/rustore/sdk/pay/internal/mo;

    .line 10
    .line 11
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/mo;->a()Lru/rustore/sdk/pay/internal/jo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-boolean v0, v0, Lru/rustore/sdk/pay/internal/jo;->a:Z

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    sget-object v0, Lru/rustore/sdk/pay/internal/zm$a;->a:Lru/rustore/sdk/pay/internal/zm$a;

    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mj;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 23
    .line 24
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->o2:Lkotlin/Lazy;

    .line 25
    .line 26
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Lru/rustore/sdk/pay/internal/h6;

    .line 31
    .line 32
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h6;->a:Lru/rustore/sdk/pay/internal/x3;

    .line 33
    .line 34
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/x3;->a:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 35
    .line 36
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Lru/rustore/sdk/pay/internal/q5;

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/q5;->b:Lru/rustore/sdk/pay/internal/n3;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const/4 v0, 0x0

    .line 46
    :goto_0
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/n3$a;

    .line 47
    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    check-cast v0, Lru/rustore/sdk/pay/internal/n3$a;

    .line 51
    .line 52
    iget v0, v0, Lru/rustore/sdk/pay/internal/n3$a;->c:I

    .line 53
    .line 54
    goto :goto_4

    .line 55
    :cond_2
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/n3$b;

    .line 56
    .line 57
    if-eqz v1, :cond_3

    .line 58
    .line 59
    check-cast v0, Lru/rustore/sdk/pay/internal/n3$b;

    .line 60
    .line 61
    iget v0, v0, Lru/rustore/sdk/pay/internal/n3$b;->c:I

    .line 62
    .line 63
    goto :goto_4

    .line 64
    :cond_3
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/n3$d;

    .line 65
    .line 66
    const/4 v2, 0x1

    .line 67
    if-eqz v1, :cond_4

    .line 68
    .line 69
    const/4 v1, 0x1

    .line 70
    goto :goto_1

    .line 71
    :cond_4
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/n3$e;

    .line 72
    .line 73
    :goto_1
    if-eqz v1, :cond_5

    .line 74
    .line 75
    const/4 v1, 0x1

    .line 76
    goto :goto_2

    .line 77
    :cond_5
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/n3$c;

    .line 78
    .line 79
    :goto_2
    const/4 v3, 0x0

    .line 80
    if-eqz v1, :cond_6

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_6
    if-nez v0, :cond_7

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_7
    const/4 v2, 0x0

    .line 87
    :goto_3
    if-eqz v2, :cond_9

    .line 88
    .line 89
    const/4 v0, 0x0

    .line 90
    :goto_4
    if-lez v0, :cond_8

    .line 91
    .line 92
    new-instance v1, Lru/rustore/sdk/pay/internal/zm$b;

    .line 93
    .line 94
    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/internal/zm$b;-><init>(I)V

    .line 95
    .line 96
    .line 97
    return-object v1

    .line 98
    :cond_8
    sget-object v0, Lru/rustore/sdk/pay/internal/zm$a;->a:Lru/rustore/sdk/pay/internal/zm$a;

    .line 99
    .line 100
    return-object v0

    .line 101
    :cond_9
    new-instance v0, Lׅ/zm;

    .line 102
    .line 103
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 104
    .line 105
    .line 106
    throw v0
.end method

.method public final onCleared()V
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mj;->e:Lru/rustore/sdk/reactive/core/Disposable;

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
