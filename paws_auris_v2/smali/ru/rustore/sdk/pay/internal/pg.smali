.class public final synthetic Lru/rustore/sdk/pay/internal/pg;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/gh;)V
    .locals 6

    .line 1
    const-string v4, "changeCouponStatus"

    .line 2
    .line 3
    const-string v5, "changeCouponStatus(Lru/rustore/sdk/pay/internal/presentation/model/CouponUiModel;)V"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const-class v2, Lru/rustore/sdk/pay/internal/gh;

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
    .locals 20

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lru/rustore/sdk/pay/internal/a5;

    .line 4
    .line 5
    const-string v1, "p0"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p0

    .line 11
    .line 12
    iget-object v2, v1, Lkotlin/jvm/internal/CallableReference;->receiver:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lru/rustore/sdk/pay/internal/gh;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 20
    .line 21
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/hp;->C3:Lkotlin/Lazy;

    .line 22
    .line 23
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    move-object v5, v3

    .line 28
    check-cast v5, Lru/rustore/sdk/pay/internal/kg;

    .line 29
    .line 30
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 31
    .line 32
    iget-object v3, v3, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v3, Lru/rustore/sdk/pay/internal/fh;

    .line 35
    .line 36
    new-instance v4, Lru/rustore/sdk/pay/internal/kh;

    .line 37
    .line 38
    invoke-direct {v4, v2}, Lru/rustore/sdk/pay/internal/kh;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 39
    .line 40
    .line 41
    new-instance v7, Lru/rustore/sdk/pay/internal/lh;

    .line 42
    .line 43
    invoke-direct {v7, v2}, Lru/rustore/sdk/pay/internal/lh;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 44
    .line 45
    .line 46
    new-instance v11, Lru/rustore/sdk/pay/internal/mh;

    .line 47
    .line 48
    invoke-direct {v11, v2}, Lru/rustore/sdk/pay/internal/mh;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    const-string v2, "state"

    .line 55
    .line 56
    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-boolean v2, v0, Lru/rustore/sdk/pay/internal/a5;->f:Z

    .line 60
    .line 61
    if-eqz v2, :cond_0

    .line 62
    .line 63
    invoke-virtual {v5, v3, v4, v7, v11}, Lru/rustore/sdk/pay/internal/kg;->a(Lru/rustore/sdk/pay/internal/fh;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 64
    .line 65
    .line 66
    goto/16 :goto_2

    .line 67
    .line 68
    :cond_0
    instance-of v2, v3, Lru/rustore/sdk/pay/internal/fh$a;

    .line 69
    .line 70
    if-eqz v2, :cond_4

    .line 71
    .line 72
    move-object v6, v3

    .line 73
    check-cast v6, Lru/rustore/sdk/pay/internal/fh$a;

    .line 74
    .line 75
    iget-object v2, v6, Lru/rustore/sdk/pay/internal/fh$a;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 76
    .line 77
    instance-of v3, v2, Lru/rustore/sdk/pay/internal/v4$c;

    .line 78
    .line 79
    if-eqz v3, :cond_1

    .line 80
    .line 81
    goto/16 :goto_2

    .line 82
    .line 83
    :cond_1
    iget-boolean v3, v6, Lru/rustore/sdk/pay/internal/fh$a;->e:Z

    .line 84
    .line 85
    if-nez v3, :cond_3

    .line 86
    .line 87
    invoke-static {v2}, Lru/rustore/sdk/pay/internal/kg;->a(Lru/rustore/sdk/pay/internal/v4;)Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-eqz v2, :cond_2

    .line 92
    .line 93
    goto/16 :goto_0

    .line 94
    .line 95
    :cond_2
    new-instance v14, Lru/rustore/sdk/pay/internal/v4$c;

    .line 96
    .line 97
    iget-object v2, v6, Lru/rustore/sdk/pay/internal/fh$a;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 98
    .line 99
    invoke-interface {v2}, Lru/rustore/sdk/pay/internal/v4;->a()Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    invoke-direct {v14, v2}, Lru/rustore/sdk/pay/internal/v4$c;-><init>(Z)V

    .line 104
    .line 105
    .line 106
    const/16 v17, 0x0

    .line 107
    .line 108
    const/16 v18, 0xfd

    .line 109
    .line 110
    const/4 v13, 0x0

    .line 111
    const/4 v15, 0x0

    .line 112
    const/16 v16, 0x0

    .line 113
    .line 114
    move-object v12, v6

    .line 115
    invoke-static/range {v12 .. v18}, Lru/rustore/sdk/pay/internal/fh$a;->a(Lru/rustore/sdk/pay/internal/fh$a;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;I)Lru/rustore/sdk/pay/internal/fh$a;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-virtual {v4, v2}, Lru/rustore/sdk/pay/internal/kh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    iget-object v2, v6, Lru/rustore/sdk/pay/internal/fh$a;->f:Lru/rustore/sdk/pay/internal/v0;

    .line 123
    .line 124
    iget-object v8, v2, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 125
    .line 126
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/a5;->a:Ljava/lang/String;

    .line 127
    .line 128
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 129
    .line 130
    sget-object v10, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    .line 131
    .line 132
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a5;->g:Lru/rustore/sdk/pay/internal/b5;

    .line 133
    .line 134
    iget-object v12, v6, Lru/rustore/sdk/pay/internal/fh$a;->c:Lru/rustore/sdk/pay/internal/t3;

    .line 135
    .line 136
    move-object v9, v8

    .line 137
    move-object v8, v5

    .line 138
    move-object v5, v4

    .line 139
    new-instance v4, Lru/rustore/sdk/pay/internal/eg;

    .line 140
    .line 141
    invoke-direct/range {v4 .. v9}, Lru/rustore/sdk/pay/internal/eg;-><init>(Lru/rustore/sdk/pay/internal/kh;Lru/rustore/sdk/pay/internal/fh$a;Lru/rustore/sdk/pay/internal/lh;Lru/rustore/sdk/pay/internal/kg;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 142
    .line 143
    .line 144
    iget-object v5, v8, Lru/rustore/sdk/pay/internal/kg;->b:Lru/rustore/sdk/pay/internal/n6;

    .line 145
    .line 146
    invoke-static {v3}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    invoke-static {v2, v6, v12}, Lru/rustore/sdk/pay/internal/n6;->a(Lru/rustore/sdk/pay/model/PurchaseId;Ljava/util/List;Lru/rustore/sdk/pay/internal/t3;)Lru/rustore/sdk/pay/internal/m6;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    iget-object v5, v8, Lru/rustore/sdk/pay/internal/kg;->a:Lru/rustore/sdk/pay/internal/kt;

    .line 158
    .line 159
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    .line 161
    .line 162
    sget-object v6, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 163
    .line 164
    new-instance v7, Lru/rustore/sdk/pay/internal/ht;

    .line 165
    .line 166
    invoke-direct {v7, v5, v2}, Lru/rustore/sdk/pay/internal/ht;-><init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/m6;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v6, v7}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    new-instance v7, Lru/rustore/sdk/pay/internal/jt;

    .line 174
    .line 175
    invoke-direct {v7, v5, v2}, Lru/rustore/sdk/pay/internal/jt;-><init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/m6;)V

    .line 176
    .line 177
    .line 178
    invoke-static {v6, v7}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    sget-object v5, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 183
    .line 184
    invoke-virtual {v5}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    invoke-static {v2, v5}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    new-instance v12, Lru/rustore/sdk/pay/internal/ag;

    .line 193
    .line 194
    invoke-direct {v12, v4}, Lru/rustore/sdk/pay/internal/ag;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 195
    .line 196
    .line 197
    new-instance v4, Lru/rustore/sdk/pay/internal/bg;

    .line 198
    .line 199
    move-object v6, v3

    .line 200
    move-object v5, v8

    .line 201
    move-object v8, v9

    .line 202
    move-object v7, v10

    .line 203
    move-object v9, v0

    .line 204
    invoke-direct/range {v4 .. v9}, Lru/rustore/sdk/pay/internal/bg;-><init>(Lru/rustore/sdk/pay/internal/kg;Ljava/lang/String;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/internal/b5;)V

    .line 205
    .line 206
    .line 207
    invoke-static {v2, v12, v4}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-virtual {v11, v0}, Lru/rustore/sdk/pay/internal/mh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    goto/16 :goto_2

    .line 215
    .line 216
    :cond_3
    :goto_0
    sget-object v0, Lru/rustore/sdk/pay/internal/y5;->a:Lru/rustore/sdk/pay/internal/y5;

    .line 217
    .line 218
    invoke-virtual {v7, v0}, Lru/rustore/sdk/pay/internal/lh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    goto/16 :goto_2

    .line 222
    .line 223
    :cond_4
    move-object v8, v5

    .line 224
    move-object v5, v4

    .line 225
    instance-of v2, v3, Lru/rustore/sdk/pay/internal/fh$b;

    .line 226
    .line 227
    if-eqz v2, :cond_8

    .line 228
    .line 229
    move-object v6, v3

    .line 230
    check-cast v6, Lru/rustore/sdk/pay/internal/fh$b;

    .line 231
    .line 232
    iget-object v2, v6, Lru/rustore/sdk/pay/internal/fh$b;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 233
    .line 234
    instance-of v2, v2, Lru/rustore/sdk/pay/internal/v4$c;

    .line 235
    .line 236
    if-eqz v2, :cond_5

    .line 237
    .line 238
    goto/16 :goto_2

    .line 239
    .line 240
    :cond_5
    iget-object v2, v6, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 241
    .line 242
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 243
    .line 244
    invoke-static {v2}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 245
    .line 246
    .line 247
    move-result-object v9

    .line 248
    iget-boolean v2, v6, Lru/rustore/sdk/pay/internal/fh$b;->e:Z

    .line 249
    .line 250
    if-nez v2, :cond_7

    .line 251
    .line 252
    iget-object v2, v6, Lru/rustore/sdk/pay/internal/fh$b;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 253
    .line 254
    invoke-static {v2}, Lru/rustore/sdk/pay/internal/kg;->a(Lru/rustore/sdk/pay/internal/v4;)Z

    .line 255
    .line 256
    .line 257
    move-result v2

    .line 258
    if-eqz v2, :cond_6

    .line 259
    .line 260
    goto/16 :goto_1

    .line 261
    .line 262
    :cond_6
    new-instance v14, Lru/rustore/sdk/pay/internal/v4$c;

    .line 263
    .line 264
    iget-object v2, v6, Lru/rustore/sdk/pay/internal/fh$b;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 265
    .line 266
    invoke-interface {v2}, Lru/rustore/sdk/pay/internal/v4;->a()Z

    .line 267
    .line 268
    .line 269
    move-result v2

    .line 270
    invoke-direct {v14, v2}, Lru/rustore/sdk/pay/internal/v4$c;-><init>(Z)V

    .line 271
    .line 272
    .line 273
    const/16 v18, 0x0

    .line 274
    .line 275
    const/16 v19, 0xffd

    .line 276
    .line 277
    const/4 v13, 0x0

    .line 278
    const/4 v15, 0x0

    .line 279
    const/16 v16, 0x0

    .line 280
    .line 281
    const/16 v17, 0x0

    .line 282
    .line 283
    move-object v12, v6

    .line 284
    invoke-static/range {v12 .. v19}, Lru/rustore/sdk/pay/internal/fh$b;->a(Lru/rustore/sdk/pay/internal/fh$b;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$b;

    .line 285
    .line 286
    .line 287
    move-result-object v2

    .line 288
    invoke-virtual {v5, v2}, Lru/rustore/sdk/pay/internal/kh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    iget-object v2, v6, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 292
    .line 293
    iget-object v10, v2, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 294
    .line 295
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/a5;->a:Ljava/lang/String;

    .line 296
    .line 297
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 298
    .line 299
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a5;->g:Lru/rustore/sdk/pay/internal/b5;

    .line 300
    .line 301
    iget-object v12, v6, Lru/rustore/sdk/pay/internal/fh$b;->c:Lru/rustore/sdk/pay/internal/t3;

    .line 302
    .line 303
    new-instance v4, Lru/rustore/sdk/pay/internal/fg;

    .line 304
    .line 305
    invoke-direct/range {v4 .. v10}, Lru/rustore/sdk/pay/internal/fg;-><init>(Lru/rustore/sdk/pay/internal/kh;Lru/rustore/sdk/pay/internal/fh$b;Lru/rustore/sdk/pay/internal/lh;Lru/rustore/sdk/pay/internal/kg;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 306
    .line 307
    .line 308
    move-object v7, v9

    .line 309
    iget-object v5, v8, Lru/rustore/sdk/pay/internal/kg;->b:Lru/rustore/sdk/pay/internal/n6;

    .line 310
    .line 311
    invoke-static {v3}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 312
    .line 313
    .line 314
    move-result-object v6

    .line 315
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 316
    .line 317
    .line 318
    invoke-static {v2, v6, v12}, Lru/rustore/sdk/pay/internal/n6;->a(Lru/rustore/sdk/pay/model/PurchaseId;Ljava/util/List;Lru/rustore/sdk/pay/internal/t3;)Lru/rustore/sdk/pay/internal/m6;

    .line 319
    .line 320
    .line 321
    move-result-object v2

    .line 322
    iget-object v5, v8, Lru/rustore/sdk/pay/internal/kg;->a:Lru/rustore/sdk/pay/internal/kt;

    .line 323
    .line 324
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 325
    .line 326
    .line 327
    sget-object v6, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 328
    .line 329
    new-instance v9, Lru/rustore/sdk/pay/internal/ht;

    .line 330
    .line 331
    invoke-direct {v9, v5, v2}, Lru/rustore/sdk/pay/internal/ht;-><init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/m6;)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v6, v9}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 335
    .line 336
    .line 337
    move-result-object v6

    .line 338
    new-instance v9, Lru/rustore/sdk/pay/internal/jt;

    .line 339
    .line 340
    invoke-direct {v9, v5, v2}, Lru/rustore/sdk/pay/internal/jt;-><init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/m6;)V

    .line 341
    .line 342
    .line 343
    invoke-static {v6, v9}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 344
    .line 345
    .line 346
    move-result-object v2

    .line 347
    sget-object v5, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 348
    .line 349
    invoke-virtual {v5}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 350
    .line 351
    .line 352
    move-result-object v5

    .line 353
    invoke-static {v2, v5}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    new-instance v12, Lru/rustore/sdk/pay/internal/ag;

    .line 358
    .line 359
    invoke-direct {v12, v4}, Lru/rustore/sdk/pay/internal/ag;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 360
    .line 361
    .line 362
    new-instance v4, Lru/rustore/sdk/pay/internal/bg;

    .line 363
    .line 364
    move-object v9, v0

    .line 365
    move-object v6, v3

    .line 366
    move-object v5, v8

    .line 367
    move-object v8, v10

    .line 368
    invoke-direct/range {v4 .. v9}, Lru/rustore/sdk/pay/internal/bg;-><init>(Lru/rustore/sdk/pay/internal/kg;Ljava/lang/String;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/internal/b5;)V

    .line 369
    .line 370
    .line 371
    invoke-static {v2, v12, v4}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    invoke-virtual {v11, v0}, Lru/rustore/sdk/pay/internal/mh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    goto/16 :goto_2

    .line 379
    .line 380
    :cond_7
    :goto_1
    sget-object v0, Lru/rustore/sdk/pay/internal/y5;->a:Lru/rustore/sdk/pay/internal/y5;

    .line 381
    .line 382
    invoke-virtual {v7, v0}, Lru/rustore/sdk/pay/internal/lh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    goto/16 :goto_2

    .line 386
    .line 387
    :cond_8
    instance-of v2, v3, Lru/rustore/sdk/pay/internal/fh$d;

    .line 388
    .line 389
    if-eqz v2, :cond_b

    .line 390
    .line 391
    move-object v6, v3

    .line 392
    check-cast v6, Lru/rustore/sdk/pay/internal/fh$d;

    .line 393
    .line 394
    iget-object v2, v6, Lru/rustore/sdk/pay/internal/fh$d;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 395
    .line 396
    instance-of v2, v2, Lru/rustore/sdk/pay/internal/v4$c;

    .line 397
    .line 398
    if-eqz v2, :cond_9

    .line 399
    .line 400
    goto/16 :goto_2

    .line 401
    .line 402
    :cond_9
    iget-object v2, v6, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 403
    .line 404
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 405
    .line 406
    invoke-static {v2}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 407
    .line 408
    .line 409
    move-result-object v9

    .line 410
    iget-object v2, v6, Lru/rustore/sdk/pay/internal/fh$d;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 411
    .line 412
    invoke-static {v2}, Lru/rustore/sdk/pay/internal/kg;->a(Lru/rustore/sdk/pay/internal/v4;)Z

    .line 413
    .line 414
    .line 415
    move-result v2

    .line 416
    if-eqz v2, :cond_a

    .line 417
    .line 418
    sget-object v0, Lru/rustore/sdk/pay/internal/y5;->a:Lru/rustore/sdk/pay/internal/y5;

    .line 419
    .line 420
    invoke-virtual {v7, v0}, Lru/rustore/sdk/pay/internal/lh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    goto/16 :goto_2

    .line 424
    .line 425
    :cond_a
    new-instance v14, Lru/rustore/sdk/pay/internal/v4$c;

    .line 426
    .line 427
    iget-object v2, v6, Lru/rustore/sdk/pay/internal/fh$d;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 428
    .line 429
    invoke-interface {v2}, Lru/rustore/sdk/pay/internal/v4;->a()Z

    .line 430
    .line 431
    .line 432
    move-result v2

    .line 433
    invoke-direct {v14, v2}, Lru/rustore/sdk/pay/internal/v4$c;-><init>(Z)V

    .line 434
    .line 435
    .line 436
    const/16 v18, 0x0

    .line 437
    .line 438
    const/16 v19, 0xffd

    .line 439
    .line 440
    const/4 v13, 0x0

    .line 441
    const/4 v15, 0x0

    .line 442
    const/16 v16, 0x0

    .line 443
    .line 444
    const/16 v17, 0x0

    .line 445
    .line 446
    move-object v12, v6

    .line 447
    invoke-static/range {v12 .. v19}, Lru/rustore/sdk/pay/internal/fh$d;->a(Lru/rustore/sdk/pay/internal/fh$d;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/qb;ZLru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$d;

    .line 448
    .line 449
    .line 450
    move-result-object v2

    .line 451
    invoke-virtual {v5, v2}, Lru/rustore/sdk/pay/internal/kh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 452
    .line 453
    .line 454
    iget-object v2, v6, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 455
    .line 456
    iget-object v10, v2, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 457
    .line 458
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/a5;->a:Ljava/lang/String;

    .line 459
    .line 460
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 461
    .line 462
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a5;->g:Lru/rustore/sdk/pay/internal/b5;

    .line 463
    .line 464
    iget-object v12, v6, Lru/rustore/sdk/pay/internal/fh$d;->c:Lru/rustore/sdk/pay/internal/t3;

    .line 465
    .line 466
    new-instance v4, Lru/rustore/sdk/pay/internal/gg;

    .line 467
    .line 468
    invoke-direct/range {v4 .. v10}, Lru/rustore/sdk/pay/internal/gg;-><init>(Lru/rustore/sdk/pay/internal/kh;Lru/rustore/sdk/pay/internal/fh$d;Lru/rustore/sdk/pay/internal/lh;Lru/rustore/sdk/pay/internal/kg;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 469
    .line 470
    .line 471
    move-object v7, v9

    .line 472
    iget-object v5, v8, Lru/rustore/sdk/pay/internal/kg;->b:Lru/rustore/sdk/pay/internal/n6;

    .line 473
    .line 474
    invoke-static {v3}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 475
    .line 476
    .line 477
    move-result-object v6

    .line 478
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 479
    .line 480
    .line 481
    invoke-static {v2, v6, v12}, Lru/rustore/sdk/pay/internal/n6;->a(Lru/rustore/sdk/pay/model/PurchaseId;Ljava/util/List;Lru/rustore/sdk/pay/internal/t3;)Lru/rustore/sdk/pay/internal/m6;

    .line 482
    .line 483
    .line 484
    move-result-object v2

    .line 485
    iget-object v5, v8, Lru/rustore/sdk/pay/internal/kg;->a:Lru/rustore/sdk/pay/internal/kt;

    .line 486
    .line 487
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 488
    .line 489
    .line 490
    sget-object v6, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 491
    .line 492
    new-instance v9, Lru/rustore/sdk/pay/internal/ht;

    .line 493
    .line 494
    invoke-direct {v9, v5, v2}, Lru/rustore/sdk/pay/internal/ht;-><init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/m6;)V

    .line 495
    .line 496
    .line 497
    invoke-virtual {v6, v9}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 498
    .line 499
    .line 500
    move-result-object v6

    .line 501
    new-instance v9, Lru/rustore/sdk/pay/internal/jt;

    .line 502
    .line 503
    invoke-direct {v9, v5, v2}, Lru/rustore/sdk/pay/internal/jt;-><init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/m6;)V

    .line 504
    .line 505
    .line 506
    invoke-static {v6, v9}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 507
    .line 508
    .line 509
    move-result-object v2

    .line 510
    sget-object v5, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 511
    .line 512
    invoke-virtual {v5}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 513
    .line 514
    .line 515
    move-result-object v5

    .line 516
    invoke-static {v2, v5}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 517
    .line 518
    .line 519
    move-result-object v2

    .line 520
    new-instance v12, Lru/rustore/sdk/pay/internal/ag;

    .line 521
    .line 522
    invoke-direct {v12, v4}, Lru/rustore/sdk/pay/internal/ag;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 523
    .line 524
    .line 525
    new-instance v4, Lru/rustore/sdk/pay/internal/bg;

    .line 526
    .line 527
    move-object v9, v0

    .line 528
    move-object v6, v3

    .line 529
    move-object v5, v8

    .line 530
    move-object v8, v10

    .line 531
    invoke-direct/range {v4 .. v9}, Lru/rustore/sdk/pay/internal/bg;-><init>(Lru/rustore/sdk/pay/internal/kg;Ljava/lang/String;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/internal/b5;)V

    .line 532
    .line 533
    .line 534
    invoke-static {v2, v12, v4}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 535
    .line 536
    .line 537
    move-result-object v0

    .line 538
    invoke-virtual {v11, v0}, Lru/rustore/sdk/pay/internal/mh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 539
    .line 540
    .line 541
    :cond_b
    :goto_2
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 542
    .line 543
    return-object v0
.end method
