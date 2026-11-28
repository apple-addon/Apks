.class public final synthetic Lru/rustore/sdk/pay/internal/lg$b;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/lg;->a()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/gh;)V
    .locals 6

    .line 1
    const-string v4, "changeBonusesStatus"

    .line 2
    .line 3
    const-string v5, "changeBonusesStatus(Z)V"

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
    .locals 21

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result v8

    .line 9
    move-object/from16 v0, p0

    .line 10
    .line 11
    iget-object v1, v0, Lkotlin/jvm/internal/CallableReference;->receiver:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v1, Lru/rustore/sdk/pay/internal/gh;

    .line 14
    .line 15
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/gh;->b:Lkotlin/Lazy;

    .line 16
    .line 17
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    goto/16 :goto_5

    .line 30
    .line 31
    :cond_0
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 32
    .line 33
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/hp;->B3:Lkotlin/Lazy;

    .line 34
    .line 35
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Lru/rustore/sdk/pay/internal/zf;

    .line 40
    .line 41
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 42
    .line 43
    iget-object v3, v3, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v3, Lru/rustore/sdk/pay/internal/fh;

    .line 46
    .line 47
    new-instance v9, Lru/rustore/sdk/pay/internal/hh;

    .line 48
    .line 49
    invoke-direct {v9, v1}, Lru/rustore/sdk/pay/internal/hh;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 50
    .line 51
    .line 52
    new-instance v10, Lru/rustore/sdk/pay/internal/ih;

    .line 53
    .line 54
    invoke-direct {v10, v1}, Lru/rustore/sdk/pay/internal/ih;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 55
    .line 56
    .line 57
    new-instance v11, Lru/rustore/sdk/pay/internal/jh;

    .line 58
    .line 59
    invoke-direct {v11, v1}, Lru/rustore/sdk/pay/internal/jh;-><init>(Lru/rustore/sdk/pay/internal/gh;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    const-string v1, "state"

    .line 66
    .line 67
    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    instance-of v1, v3, Lru/rustore/sdk/pay/internal/fh$a;

    .line 71
    .line 72
    const/4 v4, 0x0

    .line 73
    const/4 v5, 0x1

    .line 74
    if-eqz v1, :cond_8

    .line 75
    .line 76
    move-object v7, v3

    .line 77
    check-cast v7, Lru/rustore/sdk/pay/internal/fh$a;

    .line 78
    .line 79
    if-eqz v8, :cond_2

    .line 80
    .line 81
    iget-object v1, v7, Lru/rustore/sdk/pay/internal/fh$a;->c:Lru/rustore/sdk/pay/internal/t3;

    .line 82
    .line 83
    instance-of v3, v1, Lru/rustore/sdk/pay/internal/t3$c$c;

    .line 84
    .line 85
    if-nez v3, :cond_1

    .line 86
    .line 87
    instance-of v3, v1, Lru/rustore/sdk/pay/internal/t3$c$d;

    .line 88
    .line 89
    if-nez v3, :cond_1

    .line 90
    .line 91
    instance-of v1, v1, Lru/rustore/sdk/pay/internal/t3$c$e;

    .line 92
    .line 93
    if-eqz v1, :cond_2

    .line 94
    .line 95
    :cond_1
    const/4 v4, 0x1

    .line 96
    :cond_2
    iget-boolean v1, v7, Lru/rustore/sdk/pay/internal/fh$a;->e:Z

    .line 97
    .line 98
    if-nez v1, :cond_6

    .line 99
    .line 100
    iget-object v1, v7, Lru/rustore/sdk/pay/internal/fh$a;->c:Lru/rustore/sdk/pay/internal/t3;

    .line 101
    .line 102
    instance-of v3, v1, Lru/rustore/sdk/pay/internal/t3$b;

    .line 103
    .line 104
    if-eqz v3, :cond_3

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_3
    if-eqz v4, :cond_4

    .line 108
    .line 109
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/zf;->a(Lru/rustore/sdk/pay/internal/t3;)Lru/rustore/sdk/pay/internal/t3;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-static {v7, v1, v9, v11}, Lru/rustore/sdk/pay/internal/zf;->a(Lru/rustore/sdk/pay/internal/fh;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/hh;Lru/rustore/sdk/pay/internal/jh;)V

    .line 114
    .line 115
    .line 116
    goto/16 :goto_5

    .line 117
    .line 118
    :cond_4
    instance-of v3, v1, Lru/rustore/sdk/pay/internal/t3$c;

    .line 119
    .line 120
    if-nez v3, :cond_17

    .line 121
    .line 122
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/zf;->c:Lru/rustore/sdk/pay/internal/u3;

    .line 123
    .line 124
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    invoke-static {v1, v8}, Lru/rustore/sdk/pay/internal/u3;->a(Lru/rustore/sdk/pay/internal/t3;Z)Lru/rustore/sdk/pay/internal/s3;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    if-nez v5, :cond_5

    .line 132
    .line 133
    goto/16 :goto_5

    .line 134
    .line 135
    :cond_5
    sget-object v15, Lru/rustore/sdk/pay/internal/t3$b;->a:Lru/rustore/sdk/pay/internal/t3$b;

    .line 136
    .line 137
    const/16 v17, 0x0

    .line 138
    .line 139
    const/16 v18, 0xfb

    .line 140
    .line 141
    const/4 v13, 0x0

    .line 142
    const/4 v14, 0x0

    .line 143
    const/16 v16, 0x0

    .line 144
    .line 145
    move-object v12, v7

    .line 146
    invoke-static/range {v12 .. v18}, Lru/rustore/sdk/pay/internal/fh$a;->a(Lru/rustore/sdk/pay/internal/fh$a;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;I)Lru/rustore/sdk/pay/internal/fh$a;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {v9, v1}, Lru/rustore/sdk/pay/internal/hh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    iget-object v1, v7, Lru/rustore/sdk/pay/internal/fh$a;->f:Lru/rustore/sdk/pay/internal/v0;

    .line 154
    .line 155
    move-object v3, v2

    .line 156
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 157
    .line 158
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 159
    .line 160
    sget-object v4, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    .line 161
    .line 162
    iget-object v6, v7, Lru/rustore/sdk/pay/internal/fh$a;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 163
    .line 164
    move-object/from16 v20, v3

    .line 165
    .line 166
    move-object v3, v1

    .line 167
    move-object/from16 v1, v20

    .line 168
    .line 169
    invoke-virtual/range {v1 .. v11}, Lru/rustore/sdk/pay/internal/zf;->a(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/internal/s3;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/fh;ZLru/rustore/sdk/pay/internal/hh;Lru/rustore/sdk/pay/internal/ih;Lru/rustore/sdk/pay/internal/jh;)V

    .line 170
    .line 171
    .line 172
    goto/16 :goto_5

    .line 173
    .line 174
    :cond_6
    :goto_0
    if-eqz v8, :cond_7

    .line 175
    .line 176
    sget-object v1, Lru/rustore/sdk/pay/internal/u5;->a:Lru/rustore/sdk/pay/internal/u5;

    .line 177
    .line 178
    goto :goto_1

    .line 179
    :cond_7
    sget-object v1, Lru/rustore/sdk/pay/internal/w5;->a:Lru/rustore/sdk/pay/internal/w5;

    .line 180
    .line 181
    :goto_1
    invoke-virtual {v10, v1}, Lru/rustore/sdk/pay/internal/ih;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    goto/16 :goto_5

    .line 185
    .line 186
    :cond_8
    move-object v1, v2

    .line 187
    instance-of v2, v3, Lru/rustore/sdk/pay/internal/fh$b;

    .line 188
    .line 189
    if-eqz v2, :cond_10

    .line 190
    .line 191
    move-object v7, v3

    .line 192
    check-cast v7, Lru/rustore/sdk/pay/internal/fh$b;

    .line 193
    .line 194
    if-eqz v8, :cond_a

    .line 195
    .line 196
    iget-object v2, v7, Lru/rustore/sdk/pay/internal/fh$b;->c:Lru/rustore/sdk/pay/internal/t3;

    .line 197
    .line 198
    instance-of v3, v2, Lru/rustore/sdk/pay/internal/t3$c$c;

    .line 199
    .line 200
    if-nez v3, :cond_9

    .line 201
    .line 202
    instance-of v3, v2, Lru/rustore/sdk/pay/internal/t3$c$d;

    .line 203
    .line 204
    if-nez v3, :cond_9

    .line 205
    .line 206
    instance-of v2, v2, Lru/rustore/sdk/pay/internal/t3$c$e;

    .line 207
    .line 208
    if-eqz v2, :cond_a

    .line 209
    .line 210
    :cond_9
    const/4 v4, 0x1

    .line 211
    :cond_a
    iget-boolean v2, v7, Lru/rustore/sdk/pay/internal/fh$b;->e:Z

    .line 212
    .line 213
    if-nez v2, :cond_e

    .line 214
    .line 215
    iget-object v2, v7, Lru/rustore/sdk/pay/internal/fh$b;->c:Lru/rustore/sdk/pay/internal/t3;

    .line 216
    .line 217
    instance-of v3, v2, Lru/rustore/sdk/pay/internal/t3$b;

    .line 218
    .line 219
    if-eqz v3, :cond_b

    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_b
    if-eqz v4, :cond_c

    .line 223
    .line 224
    invoke-static {v2}, Lru/rustore/sdk/pay/internal/zf;->a(Lru/rustore/sdk/pay/internal/t3;)Lru/rustore/sdk/pay/internal/t3;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    invoke-static {v7, v1, v9, v11}, Lru/rustore/sdk/pay/internal/zf;->a(Lru/rustore/sdk/pay/internal/fh;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/hh;Lru/rustore/sdk/pay/internal/jh;)V

    .line 229
    .line 230
    .line 231
    goto/16 :goto_5

    .line 232
    .line 233
    :cond_c
    instance-of v3, v2, Lru/rustore/sdk/pay/internal/t3$c;

    .line 234
    .line 235
    if-nez v3, :cond_17

    .line 236
    .line 237
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/zf;->c:Lru/rustore/sdk/pay/internal/u3;

    .line 238
    .line 239
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 240
    .line 241
    .line 242
    invoke-static {v2, v8}, Lru/rustore/sdk/pay/internal/u3;->a(Lru/rustore/sdk/pay/internal/t3;Z)Lru/rustore/sdk/pay/internal/s3;

    .line 243
    .line 244
    .line 245
    move-result-object v5

    .line 246
    if-nez v5, :cond_d

    .line 247
    .line 248
    goto/16 :goto_5

    .line 249
    .line 250
    :cond_d
    sget-object v15, Lru/rustore/sdk/pay/internal/t3$b;->a:Lru/rustore/sdk/pay/internal/t3$b;

    .line 251
    .line 252
    const/16 v18, 0x0

    .line 253
    .line 254
    const/16 v19, 0xffb

    .line 255
    .line 256
    const/4 v13, 0x0

    .line 257
    const/4 v14, 0x0

    .line 258
    const/16 v16, 0x0

    .line 259
    .line 260
    const/16 v17, 0x0

    .line 261
    .line 262
    move-object v12, v7

    .line 263
    invoke-static/range {v12 .. v19}, Lru/rustore/sdk/pay/internal/fh$b;->a(Lru/rustore/sdk/pay/internal/fh$b;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$b;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    invoke-virtual {v9, v2}, Lru/rustore/sdk/pay/internal/hh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    iget-object v2, v7, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 271
    .line 272
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 273
    .line 274
    move-object v4, v3

    .line 275
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 276
    .line 277
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 278
    .line 279
    invoke-static {v2}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    iget-object v6, v7, Lru/rustore/sdk/pay/internal/fh$b;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 284
    .line 285
    move-object/from16 v20, v4

    .line 286
    .line 287
    move-object v4, v2

    .line 288
    move-object/from16 v2, v20

    .line 289
    .line 290
    invoke-virtual/range {v1 .. v11}, Lru/rustore/sdk/pay/internal/zf;->a(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/internal/s3;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/fh;ZLru/rustore/sdk/pay/internal/hh;Lru/rustore/sdk/pay/internal/ih;Lru/rustore/sdk/pay/internal/jh;)V

    .line 291
    .line 292
    .line 293
    goto/16 :goto_5

    .line 294
    .line 295
    :cond_e
    :goto_2
    if-eqz v8, :cond_f

    .line 296
    .line 297
    sget-object v1, Lru/rustore/sdk/pay/internal/u5;->a:Lru/rustore/sdk/pay/internal/u5;

    .line 298
    .line 299
    goto :goto_3

    .line 300
    :cond_f
    sget-object v1, Lru/rustore/sdk/pay/internal/w5;->a:Lru/rustore/sdk/pay/internal/w5;

    .line 301
    .line 302
    :goto_3
    invoke-virtual {v10, v1}, Lru/rustore/sdk/pay/internal/ih;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    goto/16 :goto_5

    .line 306
    .line 307
    :cond_10
    instance-of v2, v3, Lru/rustore/sdk/pay/internal/fh$d;

    .line 308
    .line 309
    if-eqz v2, :cond_17

    .line 310
    .line 311
    move-object v7, v3

    .line 312
    check-cast v7, Lru/rustore/sdk/pay/internal/fh$d;

    .line 313
    .line 314
    if-eqz v8, :cond_12

    .line 315
    .line 316
    iget-object v2, v7, Lru/rustore/sdk/pay/internal/fh$d;->c:Lru/rustore/sdk/pay/internal/t3;

    .line 317
    .line 318
    instance-of v3, v2, Lru/rustore/sdk/pay/internal/t3$c$c;

    .line 319
    .line 320
    if-nez v3, :cond_11

    .line 321
    .line 322
    instance-of v3, v2, Lru/rustore/sdk/pay/internal/t3$c$d;

    .line 323
    .line 324
    if-nez v3, :cond_11

    .line 325
    .line 326
    instance-of v2, v2, Lru/rustore/sdk/pay/internal/t3$c$e;

    .line 327
    .line 328
    if-eqz v2, :cond_12

    .line 329
    .line 330
    :cond_11
    const/4 v4, 0x1

    .line 331
    :cond_12
    iget-object v2, v7, Lru/rustore/sdk/pay/internal/fh$d;->c:Lru/rustore/sdk/pay/internal/t3;

    .line 332
    .line 333
    instance-of v3, v2, Lru/rustore/sdk/pay/internal/t3$b;

    .line 334
    .line 335
    if-eqz v3, :cond_14

    .line 336
    .line 337
    if-eqz v8, :cond_13

    .line 338
    .line 339
    sget-object v1, Lru/rustore/sdk/pay/internal/u5;->a:Lru/rustore/sdk/pay/internal/u5;

    .line 340
    .line 341
    goto :goto_4

    .line 342
    :cond_13
    sget-object v1, Lru/rustore/sdk/pay/internal/w5;->a:Lru/rustore/sdk/pay/internal/w5;

    .line 343
    .line 344
    :goto_4
    invoke-virtual {v10, v1}, Lru/rustore/sdk/pay/internal/ih;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    goto :goto_5

    .line 348
    :cond_14
    if-eqz v4, :cond_15

    .line 349
    .line 350
    invoke-static {v2}, Lru/rustore/sdk/pay/internal/zf;->a(Lru/rustore/sdk/pay/internal/t3;)Lru/rustore/sdk/pay/internal/t3;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    invoke-static {v7, v1, v9, v11}, Lru/rustore/sdk/pay/internal/zf;->a(Lru/rustore/sdk/pay/internal/fh;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/hh;Lru/rustore/sdk/pay/internal/jh;)V

    .line 355
    .line 356
    .line 357
    goto :goto_5

    .line 358
    :cond_15
    instance-of v3, v2, Lru/rustore/sdk/pay/internal/t3$c;

    .line 359
    .line 360
    if-nez v3, :cond_17

    .line 361
    .line 362
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/zf;->c:Lru/rustore/sdk/pay/internal/u3;

    .line 363
    .line 364
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 365
    .line 366
    .line 367
    invoke-static {v2, v8}, Lru/rustore/sdk/pay/internal/u3;->a(Lru/rustore/sdk/pay/internal/t3;Z)Lru/rustore/sdk/pay/internal/s3;

    .line 368
    .line 369
    .line 370
    move-result-object v5

    .line 371
    if-nez v5, :cond_16

    .line 372
    .line 373
    goto :goto_5

    .line 374
    :cond_16
    sget-object v15, Lru/rustore/sdk/pay/internal/t3$b;->a:Lru/rustore/sdk/pay/internal/t3$b;

    .line 375
    .line 376
    const/16 v18, 0x0

    .line 377
    .line 378
    const/16 v19, 0xffb

    .line 379
    .line 380
    const/4 v13, 0x0

    .line 381
    const/4 v14, 0x0

    .line 382
    const/16 v16, 0x0

    .line 383
    .line 384
    const/16 v17, 0x0

    .line 385
    .line 386
    move-object v12, v7

    .line 387
    invoke-static/range {v12 .. v19}, Lru/rustore/sdk/pay/internal/fh$d;->a(Lru/rustore/sdk/pay/internal/fh$d;Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/qb;ZLru/rustore/sdk/pay/internal/ue;I)Lru/rustore/sdk/pay/internal/fh$d;

    .line 388
    .line 389
    .line 390
    move-result-object v2

    .line 391
    invoke-virtual {v9, v2}, Lru/rustore/sdk/pay/internal/hh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    iget-object v2, v7, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 395
    .line 396
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 397
    .line 398
    move-object v4, v3

    .line 399
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 400
    .line 401
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 402
    .line 403
    invoke-static {v2}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 404
    .line 405
    .line 406
    move-result-object v2

    .line 407
    iget-object v6, v7, Lru/rustore/sdk/pay/internal/fh$d;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 408
    .line 409
    move-object/from16 v20, v4

    .line 410
    .line 411
    move-object v4, v2

    .line 412
    move-object/from16 v2, v20

    .line 413
    .line 414
    invoke-virtual/range {v1 .. v11}, Lru/rustore/sdk/pay/internal/zf;->a(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/internal/s3;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/fh;ZLru/rustore/sdk/pay/internal/hh;Lru/rustore/sdk/pay/internal/ih;Lru/rustore/sdk/pay/internal/jh;)V

    .line 415
    .line 416
    .line 417
    :cond_17
    :goto_5
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 418
    .line 419
    return-object v1
.end method
