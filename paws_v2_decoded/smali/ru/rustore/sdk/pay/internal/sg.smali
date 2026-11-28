.class public final Lru/rustore/sdk/pay/internal/sg;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/lg;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/lg;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/sg;->a:Lru/rustore/sdk/pay/internal/lg;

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
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lru/rustore/sdk/pay/internal/fh;

    .line 6
    .line 7
    const-string v2, "state"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/fh$a;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x1

    .line 16
    const/4 v5, 0x0

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/sg;->a:Lru/rustore/sdk/pay/internal/lg;

    .line 20
    .line 21
    check-cast v1, Lru/rustore/sdk/pay/internal/fh$a;

    .line 22
    .line 23
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/fh$a;->a:Ljava/util/List;

    .line 24
    .line 25
    invoke-virtual {v6, v2, v5, v5}, Lru/rustore/sdk/pay/internal/lg;->a(Ljava/util/List;ZZ)V

    .line 26
    .line 27
    .line 28
    iget-boolean v7, v1, Lru/rustore/sdk/pay/internal/fh$a;->h:Z

    .line 29
    .line 30
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/fh$a;->g:Lru/rustore/sdk/pay/internal/qb;

    .line 31
    .line 32
    sget-object v5, Lru/rustore/sdk/pay/internal/qb$a;->a:Lru/rustore/sdk/pay/internal/qb$a;

    .line 33
    .line 34
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    xor-int/lit8 v8, v2, 0x1

    .line 39
    .line 40
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/fh$a;->g:Lru/rustore/sdk/pay/internal/qb;

    .line 41
    .line 42
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v13

    .line 46
    const/4 v11, 0x0

    .line 47
    const/4 v12, 0x0

    .line 48
    const/4 v9, 0x0

    .line 49
    const/4 v10, 0x0

    .line 50
    invoke-virtual/range {v6 .. v13}, Lru/rustore/sdk/pay/internal/lg;->a(ZZZZZZZ)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v6, v3}, Lru/rustore/sdk/pay/internal/lg;->a(Lru/rustore/sdk/pay/internal/nt;)V

    .line 54
    .line 55
    .line 56
    iget-object v7, v1, Lru/rustore/sdk/pay/internal/fh$a;->d:Lru/rustore/sdk/pay/internal/dd;

    .line 57
    .line 58
    iget-object v8, v1, Lru/rustore/sdk/pay/internal/fh$a;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 59
    .line 60
    iget-object v9, v1, Lru/rustore/sdk/pay/internal/fh$a;->c:Lru/rustore/sdk/pay/internal/t3;

    .line 61
    .line 62
    iget-object v10, v1, Lru/rustore/sdk/pay/internal/fh$a;->a:Ljava/util/List;

    .line 63
    .line 64
    iget-object v11, v1, Lru/rustore/sdk/pay/internal/fh$a;->g:Lru/rustore/sdk/pay/internal/qb;

    .line 65
    .line 66
    iget-boolean v12, v1, Lru/rustore/sdk/pay/internal/fh$a;->e:Z

    .line 67
    .line 68
    const/4 v13, 0x0

    .line 69
    invoke-virtual/range {v6 .. v13}, Lru/rustore/sdk/pay/internal/lg;->a(Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;ZZ)V

    .line 70
    .line 71
    .line 72
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/fh$a;->f:Lru/rustore/sdk/pay/internal/v0;

    .line 73
    .line 74
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/v0;->e:Lru/rustore/sdk/pay/internal/u0;

    .line 75
    .line 76
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/u0;->a:Lru/rustore/sdk/pay/model/Url;

    .line 77
    .line 78
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/u0;->b:Lru/rustore/sdk/pay/model/Description;

    .line 83
    .line 84
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Description;->getValue()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    sget v3, Lru/rustore/sdk/pay/R$string;->sdk_pay_application_purchase_subtitle:I

    .line 89
    .line 90
    invoke-virtual {v6, v3}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-virtual {v6, v2, v1, v3}, Lru/rustore/sdk/pay/internal/lg;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    goto/16 :goto_2e

    .line 98
    .line 99
    :cond_0
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/fh$b;

    .line 100
    .line 101
    if-eqz v2, :cond_3

    .line 102
    .line 103
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/sg;->a:Lru/rustore/sdk/pay/internal/lg;

    .line 104
    .line 105
    check-cast v1, Lru/rustore/sdk/pay/internal/fh$b;

    .line 106
    .line 107
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/fh$b;->a:Ljava/util/List;

    .line 108
    .line 109
    iget-boolean v3, v1, Lru/rustore/sdk/pay/internal/fh$b;->j:Z

    .line 110
    .line 111
    invoke-virtual {v6, v2, v3, v5}, Lru/rustore/sdk/pay/internal/lg;->a(Ljava/util/List;ZZ)V

    .line 112
    .line 113
    .line 114
    iget-boolean v7, v1, Lru/rustore/sdk/pay/internal/fh$b;->h:Z

    .line 115
    .line 116
    iget-boolean v2, v1, Lru/rustore/sdk/pay/internal/fh$b;->j:Z

    .line 117
    .line 118
    if-nez v2, :cond_1

    .line 119
    .line 120
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/fh$b;->g:Lru/rustore/sdk/pay/internal/qb;

    .line 121
    .line 122
    sget-object v3, Lru/rustore/sdk/pay/internal/qb$a;->a:Lru/rustore/sdk/pay/internal/qb$a;

    .line 123
    .line 124
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    if-nez v2, :cond_1

    .line 129
    .line 130
    const/4 v8, 0x1

    .line 131
    goto :goto_0

    .line 132
    :cond_1
    const/4 v8, 0x0

    .line 133
    :goto_0
    iget-boolean v2, v1, Lru/rustore/sdk/pay/internal/fh$b;->j:Z

    .line 134
    .line 135
    if-eqz v2, :cond_2

    .line 136
    .line 137
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/fh$b;->g:Lru/rustore/sdk/pay/internal/qb;

    .line 138
    .line 139
    sget-object v3, Lru/rustore/sdk/pay/internal/qb$a;->a:Lru/rustore/sdk/pay/internal/qb$a;

    .line 140
    .line 141
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    if-nez v2, :cond_2

    .line 146
    .line 147
    const/4 v9, 0x1

    .line 148
    goto :goto_1

    .line 149
    :cond_2
    const/4 v9, 0x0

    .line 150
    :goto_1
    iget-boolean v12, v1, Lru/rustore/sdk/pay/internal/fh$b;->i:Z

    .line 151
    .line 152
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/fh$b;->g:Lru/rustore/sdk/pay/internal/qb;

    .line 153
    .line 154
    sget-object v3, Lru/rustore/sdk/pay/internal/qb$a;->a:Lru/rustore/sdk/pay/internal/qb$a;

    .line 155
    .line 156
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v13

    .line 160
    const/4 v10, 0x0

    .line 161
    const/4 v11, 0x0

    .line 162
    invoke-virtual/range {v6 .. v13}, Lru/rustore/sdk/pay/internal/lg;->a(ZZZZZZZ)V

    .line 163
    .line 164
    .line 165
    iget-object v7, v1, Lru/rustore/sdk/pay/internal/fh$b;->d:Lru/rustore/sdk/pay/internal/dd;

    .line 166
    .line 167
    iget-object v8, v1, Lru/rustore/sdk/pay/internal/fh$b;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 168
    .line 169
    iget-object v9, v1, Lru/rustore/sdk/pay/internal/fh$b;->c:Lru/rustore/sdk/pay/internal/t3;

    .line 170
    .line 171
    iget-object v10, v1, Lru/rustore/sdk/pay/internal/fh$b;->a:Ljava/util/List;

    .line 172
    .line 173
    iget-object v11, v1, Lru/rustore/sdk/pay/internal/fh$b;->g:Lru/rustore/sdk/pay/internal/qb;

    .line 174
    .line 175
    iget-boolean v12, v1, Lru/rustore/sdk/pay/internal/fh$b;->e:Z

    .line 176
    .line 177
    iget-boolean v13, v1, Lru/rustore/sdk/pay/internal/fh$b;->i:Z

    .line 178
    .line 179
    invoke-virtual/range {v6 .. v13}, Lru/rustore/sdk/pay/internal/lg;->a(Lru/rustore/sdk/pay/internal/dd;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;ZZ)V

    .line 180
    .line 181
    .line 182
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/fh$b;->f:Lru/rustore/sdk/pay/internal/rd;

    .line 183
    .line 184
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 185
    .line 186
    invoke-interface {v2}, Lru/rustore/sdk/pay/internal/wi;->getIcon()Lru/rustore/sdk/pay/model/Url;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    invoke-interface {v2}, Lru/rustore/sdk/pay/internal/wi;->getTitle()Lru/rustore/sdk/pay/model/Title;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/Title;->getValue()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    sget v4, Lru/rustore/sdk/pay/R$string;->sdk_pay_product_purchase_subtitle:I

    .line 203
    .line 204
    invoke-virtual {v6, v4}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    invoke-virtual {v6, v3, v2, v4}, Lru/rustore/sdk/pay/internal/lg;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/fh$b;->k:Lru/rustore/sdk/pay/internal/nt;

    .line 212
    .line 213
    invoke-virtual {v6, v1}, Lru/rustore/sdk/pay/internal/lg;->a(Lru/rustore/sdk/pay/internal/nt;)V

    .line 214
    .line 215
    .line 216
    goto/16 :goto_2e

    .line 217
    .line 218
    :cond_3
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/fh$d;

    .line 219
    .line 220
    const/16 v6, 0x8

    .line 221
    .line 222
    if-eqz v2, :cond_42

    .line 223
    .line 224
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/sg;->a:Lru/rustore/sdk/pay/internal/lg;

    .line 225
    .line 226
    check-cast v1, Lru/rustore/sdk/pay/internal/fh$d;

    .line 227
    .line 228
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/fh$d;->i:Ljava/util/ArrayList;

    .line 229
    .line 230
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->K(Ljava/util/List;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    check-cast v2, Lru/rustore/sdk/pay/internal/br;

    .line 235
    .line 236
    instance-of v15, v2, Lru/rustore/sdk/pay/internal/br$a;

    .line 237
    .line 238
    iget-object v8, v1, Lru/rustore/sdk/pay/internal/fh$d;->e:Lru/rustore/sdk/pay/internal/qb;

    .line 239
    .line 240
    sget-object v9, Lru/rustore/sdk/pay/internal/qb$a;->a:Lru/rustore/sdk/pay/internal/qb$a;

    .line 241
    .line 242
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v14

    .line 246
    iget-object v8, v1, Lru/rustore/sdk/pay/internal/fh$d;->a:Ljava/util/List;

    .line 247
    .line 248
    invoke-virtual {v7, v8, v5, v15}, Lru/rustore/sdk/pay/internal/lg;->a(Ljava/util/List;ZZ)V

    .line 249
    .line 250
    .line 251
    iget-boolean v8, v1, Lru/rustore/sdk/pay/internal/fh$d;->f:Z

    .line 252
    .line 253
    iget-boolean v10, v1, Lru/rustore/sdk/pay/internal/fh$d;->h:Z

    .line 254
    .line 255
    if-nez v10, :cond_4

    .line 256
    .line 257
    if-nez v15, :cond_4

    .line 258
    .line 259
    if-nez v14, :cond_4

    .line 260
    .line 261
    const/4 v9, 0x1

    .line 262
    goto :goto_2

    .line 263
    :cond_4
    const/4 v9, 0x0

    .line 264
    :goto_2
    iget-object v11, v1, Lru/rustore/sdk/pay/internal/fh$d;->k:Lru/rustore/sdk/pay/internal/nt;

    .line 265
    .line 266
    if-eqz v11, :cond_5

    .line 267
    .line 268
    if-eqz v8, :cond_5

    .line 269
    .line 270
    const/4 v11, 0x1

    .line 271
    goto :goto_3

    .line 272
    :cond_5
    const/4 v11, 0x0

    .line 273
    :goto_3
    if-eqz v15, :cond_6

    .line 274
    .line 275
    if-nez v14, :cond_6

    .line 276
    .line 277
    const/4 v12, 0x1

    .line 278
    goto :goto_4

    .line 279
    :cond_6
    const/4 v12, 0x0

    .line 280
    :goto_4
    iget-boolean v13, v1, Lru/rustore/sdk/pay/internal/fh$d;->g:Z

    .line 281
    .line 282
    invoke-virtual/range {v7 .. v14}, Lru/rustore/sdk/pay/internal/lg;->a(ZZZZZZZ)V

    .line 283
    .line 284
    .line 285
    iget-object v8, v1, Lru/rustore/sdk/pay/internal/fh$d;->b:Lru/rustore/sdk/pay/internal/v4;

    .line 286
    .line 287
    iget-object v9, v1, Lru/rustore/sdk/pay/internal/fh$d;->c:Lru/rustore/sdk/pay/internal/t3;

    .line 288
    .line 289
    invoke-virtual {v7, v8, v9}, Lru/rustore/sdk/pay/internal/lg;->a(Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;)V

    .line 290
    .line 291
    .line 292
    iget-object v8, v1, Lru/rustore/sdk/pay/internal/fh$d;->a:Ljava/util/List;

    .line 293
    .line 294
    iget-object v9, v1, Lru/rustore/sdk/pay/internal/fh$d;->e:Lru/rustore/sdk/pay/internal/qb;

    .line 295
    .line 296
    invoke-virtual {v7, v8, v9}, Lru/rustore/sdk/pay/internal/lg;->a(Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;)V

    .line 297
    .line 298
    .line 299
    iget-object v8, v1, Lru/rustore/sdk/pay/internal/fh$d;->i:Ljava/util/ArrayList;

    .line 300
    .line 301
    iget-boolean v9, v1, Lru/rustore/sdk/pay/internal/fh$d;->j:Z

    .line 302
    .line 303
    iget-object v10, v7, Lru/rustore/sdk/pay/internal/lg;->q:Landroid/view/View;

    .line 304
    .line 305
    if-nez v10, :cond_7

    .line 306
    .line 307
    goto :goto_5

    .line 308
    :cond_7
    invoke-virtual {v10, v6}, Landroid/view/View;->setVisibility(I)V

    .line 309
    .line 310
    .line 311
    :goto_5
    iget-object v10, v7, Lru/rustore/sdk/pay/internal/lg;->r0:Landroid/view/View;

    .line 312
    .line 313
    if-nez v10, :cond_8

    .line 314
    .line 315
    goto :goto_7

    .line 316
    :cond_8
    if-eqz v9, :cond_9

    .line 317
    .line 318
    const/4 v9, 0x0

    .line 319
    goto :goto_6

    .line 320
    :cond_9
    const/16 v9, 0x8

    .line 321
    .line 322
    :goto_6
    invoke-virtual {v10, v9}, Landroid/view/View;->setVisibility(I)V

    .line 323
    .line 324
    .line 325
    :goto_7
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 326
    .line 327
    .line 328
    move-result v9

    .line 329
    const/4 v10, 0x0

    .line 330
    :cond_a
    if-ge v10, v9, :cond_b

    .line 331
    .line 332
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v11

    .line 336
    add-int/lit8 v10, v10, 0x1

    .line 337
    .line 338
    move-object v12, v11

    .line 339
    check-cast v12, Lru/rustore/sdk/pay/internal/br;

    .line 340
    .line 341
    instance-of v12, v12, Lru/rustore/sdk/pay/internal/br$a;

    .line 342
    .line 343
    if-eqz v12, :cond_a

    .line 344
    .line 345
    goto :goto_8

    .line 346
    :cond_b
    move-object v11, v3

    .line 347
    :goto_8
    check-cast v11, Lru/rustore/sdk/pay/internal/br;

    .line 348
    .line 349
    if-nez v11, :cond_10

    .line 350
    .line 351
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 352
    .line 353
    .line 354
    move-result v9

    .line 355
    const/4 v10, 0x0

    .line 356
    :cond_c
    if-ge v10, v9, :cond_d

    .line 357
    .line 358
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v11

    .line 362
    add-int/lit8 v10, v10, 0x1

    .line 363
    .line 364
    move-object v12, v11

    .line 365
    check-cast v12, Lru/rustore/sdk/pay/internal/br;

    .line 366
    .line 367
    instance-of v12, v12, Lru/rustore/sdk/pay/internal/br$c;

    .line 368
    .line 369
    if-eqz v12, :cond_c

    .line 370
    .line 371
    goto :goto_9

    .line 372
    :cond_d
    move-object v11, v3

    .line 373
    :goto_9
    check-cast v11, Lru/rustore/sdk/pay/internal/br;

    .line 374
    .line 375
    if-nez v11, :cond_10

    .line 376
    .line 377
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 378
    .line 379
    .line 380
    move-result v9

    .line 381
    const/4 v10, 0x0

    .line 382
    :cond_e
    if-ge v10, v9, :cond_f

    .line 383
    .line 384
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v11

    .line 388
    add-int/lit8 v10, v10, 0x1

    .line 389
    .line 390
    move-object v12, v11

    .line 391
    check-cast v12, Lru/rustore/sdk/pay/internal/br;

    .line 392
    .line 393
    instance-of v12, v12, Lru/rustore/sdk/pay/internal/br$b;

    .line 394
    .line 395
    if-eqz v12, :cond_e

    .line 396
    .line 397
    goto :goto_a

    .line 398
    :cond_f
    move-object v11, v3

    .line 399
    :goto_a
    check-cast v11, Lru/rustore/sdk/pay/internal/br;

    .line 400
    .line 401
    :cond_10
    iget-object v9, v7, Lru/rustore/sdk/pay/internal/lg;->m:Landroid/widget/TextView;

    .line 402
    .line 403
    const/4 v10, 0x2

    .line 404
    const-string v12, ""

    .line 405
    .line 406
    if-nez v9, :cond_11

    .line 407
    .line 408
    goto :goto_c

    .line 409
    :cond_11
    instance-of v13, v11, Lru/rustore/sdk/pay/internal/br$a;

    .line 410
    .line 411
    if-eqz v13, :cond_12

    .line 412
    .line 413
    check-cast v11, Lru/rustore/sdk/pay/internal/br$a;

    .line 414
    .line 415
    iget-object v11, v11, Lru/rustore/sdk/pay/internal/br$a;->b:Lru/rustore/sdk/pay/internal/vq;

    .line 416
    .line 417
    invoke-virtual {v7, v11}, Lru/rustore/sdk/pay/internal/lg;->a(Lru/rustore/sdk/pay/internal/vq;)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v11

    .line 421
    sget v13, Lru/rustore/sdk/pay/R$string;->sdk_pay_subs_promo_period_price_title:I

    .line 422
    .line 423
    new-array v14, v4, [Ljava/lang/Object;

    .line 424
    .line 425
    aput-object v11, v14, v5

    .line 426
    .line 427
    invoke-virtual {v7, v13, v14}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v11

    .line 431
    goto :goto_b

    .line 432
    :cond_12
    instance-of v13, v11, Lru/rustore/sdk/pay/internal/br$c;

    .line 433
    .line 434
    if-eqz v13, :cond_13

    .line 435
    .line 436
    check-cast v11, Lru/rustore/sdk/pay/internal/br$c;

    .line 437
    .line 438
    iget-object v13, v11, Lru/rustore/sdk/pay/internal/br$c;->b:Lru/rustore/sdk/pay/internal/vq;

    .line 439
    .line 440
    invoke-virtual {v7, v13}, Lru/rustore/sdk/pay/internal/lg;->a(Lru/rustore/sdk/pay/internal/vq;)Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v13

    .line 444
    sget v14, Lru/rustore/sdk/pay/R$string;->sdk_pay_subs_start_period_price_title:I

    .line 445
    .line 446
    iget-object v11, v11, Lru/rustore/sdk/pay/internal/br$c;->a:Ljava/lang/String;

    .line 447
    .line 448
    new-array v3, v10, [Ljava/lang/Object;

    .line 449
    .line 450
    aput-object v13, v3, v5

    .line 451
    .line 452
    aput-object v11, v3, v4

    .line 453
    .line 454
    invoke-virtual {v7, v14, v3}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v3

    .line 458
    invoke-static {v3}, Lru/rustore/sdk/pay/internal/lg;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v11

    .line 462
    goto :goto_b

    .line 463
    :cond_13
    instance-of v3, v11, Lru/rustore/sdk/pay/internal/br$b;

    .line 464
    .line 465
    if-eqz v3, :cond_14

    .line 466
    .line 467
    check-cast v11, Lru/rustore/sdk/pay/internal/br$b;

    .line 468
    .line 469
    iget-object v3, v11, Lru/rustore/sdk/pay/internal/br$b;->b:Lru/rustore/sdk/pay/internal/vq;

    .line 470
    .line 471
    invoke-virtual {v7, v3}, Lru/rustore/sdk/pay/internal/lg;->a(Lru/rustore/sdk/pay/internal/vq;)Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v3

    .line 475
    sget v13, Lru/rustore/sdk/pay/R$string;->sdk_pay_subs_standard_period_price_title:I

    .line 476
    .line 477
    iget-object v11, v11, Lru/rustore/sdk/pay/internal/br$b;->a:Ljava/lang/String;

    .line 478
    .line 479
    new-array v14, v10, [Ljava/lang/Object;

    .line 480
    .line 481
    aput-object v11, v14, v5

    .line 482
    .line 483
    aput-object v3, v14, v4

    .line 484
    .line 485
    invoke-virtual {v7, v13, v14}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v3

    .line 489
    invoke-static {v3}, Lru/rustore/sdk/pay/internal/lg;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v11

    .line 493
    goto :goto_b

    .line 494
    :cond_14
    if-nez v11, :cond_41

    .line 495
    .line 496
    move-object v11, v12

    .line 497
    :goto_b
    invoke-virtual {v9, v11}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 498
    .line 499
    .line 500
    :goto_c
    new-instance v3, Ljava/util/ArrayList;

    .line 501
    .line 502
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 503
    .line 504
    .line 505
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 506
    .line 507
    .line 508
    move-result v9

    .line 509
    const/4 v11, 0x0

    .line 510
    :cond_15
    :goto_d
    if-ge v11, v9, :cond_16

    .line 511
    .line 512
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    move-result-object v13

    .line 516
    add-int/lit8 v11, v11, 0x1

    .line 517
    .line 518
    instance-of v14, v13, Lru/rustore/sdk/pay/internal/br$a;

    .line 519
    .line 520
    if-eqz v14, :cond_15

    .line 521
    .line 522
    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 523
    .line 524
    .line 525
    goto :goto_d

    .line 526
    :cond_16
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->Н(Ljava/util/List;)Ljava/lang/Object;

    .line 527
    .line 528
    .line 529
    move-result-object v3

    .line 530
    check-cast v3, Lru/rustore/sdk/pay/internal/br$a;

    .line 531
    .line 532
    new-instance v9, Ljava/util/ArrayList;

    .line 533
    .line 534
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 535
    .line 536
    .line 537
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 538
    .line 539
    .line 540
    move-result v11

    .line 541
    const/4 v13, 0x0

    .line 542
    :goto_e
    if-ge v13, v11, :cond_18

    .line 543
    .line 544
    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 545
    .line 546
    .line 547
    move-result-object v14

    .line 548
    add-int/lit8 v13, v13, 0x1

    .line 549
    .line 550
    instance-of v6, v14, Lru/rustore/sdk/pay/internal/br$c;

    .line 551
    .line 552
    if-eqz v6, :cond_17

    .line 553
    .line 554
    invoke-virtual {v9, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 555
    .line 556
    .line 557
    :cond_17
    const/16 v6, 0x8

    .line 558
    .line 559
    goto :goto_e

    .line 560
    :cond_18
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->Н(Ljava/util/List;)Ljava/lang/Object;

    .line 561
    .line 562
    .line 563
    move-result-object v6

    .line 564
    check-cast v6, Lru/rustore/sdk/pay/internal/br$c;

    .line 565
    .line 566
    new-instance v9, Ljava/util/ArrayList;

    .line 567
    .line 568
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 569
    .line 570
    .line 571
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 572
    .line 573
    .line 574
    move-result v11

    .line 575
    const/4 v13, 0x0

    .line 576
    :goto_f
    if-ge v13, v11, :cond_1a

    .line 577
    .line 578
    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    move-result-object v14

    .line 582
    add-int/lit8 v13, v13, 0x1

    .line 583
    .line 584
    const/16 v16, 0x0

    .line 585
    .line 586
    instance-of v5, v14, Lru/rustore/sdk/pay/internal/br$b;

    .line 587
    .line 588
    if-eqz v5, :cond_19

    .line 589
    .line 590
    invoke-virtual {v9, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 591
    .line 592
    .line 593
    :cond_19
    const/4 v5, 0x0

    .line 594
    goto :goto_f

    .line 595
    :cond_1a
    const/16 v16, 0x0

    .line 596
    .line 597
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->Н(Ljava/util/List;)Ljava/lang/Object;

    .line 598
    .line 599
    .line 600
    move-result-object v5

    .line 601
    check-cast v5, Lru/rustore/sdk/pay/internal/br$b;

    .line 602
    .line 603
    iget-object v8, v7, Lru/rustore/sdk/pay/internal/lg;->o:Landroid/widget/TextView;

    .line 604
    .line 605
    if-nez v8, :cond_1b

    .line 606
    .line 607
    goto :goto_11

    .line 608
    :cond_1b
    if-eqz v3, :cond_1c

    .line 609
    .line 610
    if-eqz v6, :cond_1c

    .line 611
    .line 612
    if-eqz v5, :cond_1c

    .line 613
    .line 614
    sget v9, Lru/rustore/sdk/pay/R$string;->sdk_pay_subs_start_period_details_title:I

    .line 615
    .line 616
    iget-object v11, v6, Lru/rustore/sdk/pay/internal/br$c;->a:Ljava/lang/String;

    .line 617
    .line 618
    new-array v13, v4, [Ljava/lang/Object;

    .line 619
    .line 620
    aput-object v11, v13, v16

    .line 621
    .line 622
    invoke-virtual {v7, v9, v13}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 623
    .line 624
    .line 625
    move-result-object v9

    .line 626
    sget v11, Lru/rustore/sdk/pay/R$string;->sdk_pay_subs_combine_period_purchase_interval_title:I

    .line 627
    .line 628
    iget-object v13, v5, Lru/rustore/sdk/pay/internal/br$b;->a:Ljava/lang/String;

    .line 629
    .line 630
    new-array v10, v10, [Ljava/lang/Object;

    .line 631
    .line 632
    aput-object v9, v10, v16

    .line 633
    .line 634
    aput-object v13, v10, v4

    .line 635
    .line 636
    invoke-virtual {v7, v11, v10}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 637
    .line 638
    .line 639
    move-result-object v9

    .line 640
    goto :goto_10

    .line 641
    :cond_1c
    if-nez v3, :cond_1d

    .line 642
    .line 643
    if-eqz v6, :cond_1e

    .line 644
    .line 645
    :cond_1d
    if-eqz v5, :cond_1e

    .line 646
    .line 647
    sget v9, Lru/rustore/sdk/pay/R$string;->sdk_pay_subs_start_period_purchase_interval_title:I

    .line 648
    .line 649
    iget-object v10, v5, Lru/rustore/sdk/pay/internal/br$b;->a:Ljava/lang/String;

    .line 650
    .line 651
    new-array v11, v4, [Ljava/lang/Object;

    .line 652
    .line 653
    aput-object v10, v11, v16

    .line 654
    .line 655
    invoke-virtual {v7, v9, v11}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 656
    .line 657
    .line 658
    move-result-object v9

    .line 659
    goto :goto_10

    .line 660
    :cond_1e
    if-eqz v5, :cond_1f

    .line 661
    .line 662
    sget v9, Lru/rustore/sdk/pay/R$string;->sdk_pay_subs_standard_period_purchase_interval_title:I

    .line 663
    .line 664
    invoke-virtual {v7, v9}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 665
    .line 666
    .line 667
    move-result-object v9

    .line 668
    goto :goto_10

    .line 669
    :cond_1f
    move-object v9, v12

    .line 670
    :goto_10
    invoke-virtual {v8, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 671
    .line 672
    .line 673
    :goto_11
    iget-object v8, v7, Lru/rustore/sdk/pay/internal/lg;->h0:Landroid/view/View;

    .line 674
    .line 675
    if-nez v8, :cond_20

    .line 676
    .line 677
    goto :goto_13

    .line 678
    :cond_20
    if-eqz v3, :cond_21

    .line 679
    .line 680
    const/4 v9, 0x0

    .line 681
    goto :goto_12

    .line 682
    :cond_21
    const/16 v9, 0x8

    .line 683
    .line 684
    :goto_12
    invoke-virtual {v8, v9}, Landroid/view/View;->setVisibility(I)V

    .line 685
    .line 686
    .line 687
    :goto_13
    if-eqz v3, :cond_22

    .line 688
    .line 689
    iget-object v8, v3, Lru/rustore/sdk/pay/internal/br$a;->b:Lru/rustore/sdk/pay/internal/vq;

    .line 690
    .line 691
    invoke-virtual {v7, v8}, Lru/rustore/sdk/pay/internal/lg;->a(Lru/rustore/sdk/pay/internal/vq;)Ljava/lang/String;

    .line 692
    .line 693
    .line 694
    move-result-object v8

    .line 695
    goto :goto_14

    .line 696
    :cond_22
    const/4 v8, 0x0

    .line 697
    :goto_14
    iget-object v9, v7, Lru/rustore/sdk/pay/internal/lg;->i0:Landroid/widget/TextView;

    .line 698
    .line 699
    if-nez v9, :cond_23

    .line 700
    .line 701
    goto :goto_16

    .line 702
    :cond_23
    if-eqz v8, :cond_24

    .line 703
    .line 704
    iget-object v10, v3, Lru/rustore/sdk/pay/internal/br$a;->b:Lru/rustore/sdk/pay/internal/vq;

    .line 705
    .line 706
    invoke-interface {v10}, Lru/rustore/sdk/pay/internal/vq;->getCount()I

    .line 707
    .line 708
    .line 709
    move-result v10

    .line 710
    if-ne v10, v4, :cond_25

    .line 711
    .line 712
    invoke-static {v8}, Lru/rustore/sdk/pay/internal/lg;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 713
    .line 714
    .line 715
    move-result-object v8

    .line 716
    goto :goto_15

    .line 717
    :cond_24
    const/4 v8, 0x0

    .line 718
    :cond_25
    :goto_15
    invoke-virtual {v9, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 719
    .line 720
    .line 721
    :goto_16
    iget-object v8, v7, Lru/rustore/sdk/pay/internal/lg;->j0:Landroid/widget/TextView;

    .line 722
    .line 723
    if-nez v8, :cond_26

    .line 724
    .line 725
    goto :goto_18

    .line 726
    :cond_26
    if-eqz v3, :cond_27

    .line 727
    .line 728
    iget-object v9, v3, Lru/rustore/sdk/pay/internal/br$a;->a:Ljava/lang/String;

    .line 729
    .line 730
    goto :goto_17

    .line 731
    :cond_27
    const/4 v9, 0x0

    .line 732
    :goto_17
    invoke-virtual {v8, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 733
    .line 734
    .line 735
    :goto_18
    iget-object v8, v7, Lru/rustore/sdk/pay/internal/lg;->k0:Landroid/view/View;

    .line 736
    .line 737
    if-nez v8, :cond_28

    .line 738
    .line 739
    goto :goto_1a

    .line 740
    :cond_28
    if-eqz v6, :cond_29

    .line 741
    .line 742
    const/4 v9, 0x0

    .line 743
    goto :goto_19

    .line 744
    :cond_29
    const/16 v9, 0x8

    .line 745
    .line 746
    :goto_19
    invoke-virtual {v8, v9}, Landroid/view/View;->setVisibility(I)V

    .line 747
    .line 748
    .line 749
    :goto_1a
    if-eqz v6, :cond_2a

    .line 750
    .line 751
    iget-object v8, v6, Lru/rustore/sdk/pay/internal/br$c;->b:Lru/rustore/sdk/pay/internal/vq;

    .line 752
    .line 753
    invoke-virtual {v7, v8}, Lru/rustore/sdk/pay/internal/lg;->a(Lru/rustore/sdk/pay/internal/vq;)Ljava/lang/String;

    .line 754
    .line 755
    .line 756
    move-result-object v8

    .line 757
    goto :goto_1b

    .line 758
    :cond_2a
    const/4 v8, 0x0

    .line 759
    :goto_1b
    iget-object v9, v7, Lru/rustore/sdk/pay/internal/lg;->l0:Landroid/widget/TextView;

    .line 760
    .line 761
    if-nez v9, :cond_2b

    .line 762
    .line 763
    goto :goto_1d

    .line 764
    :cond_2b
    if-eqz v8, :cond_2d

    .line 765
    .line 766
    if-eqz v3, :cond_2c

    .line 767
    .line 768
    sget v10, Lru/rustore/sdk/pay/R$string;->sdk_pay_subs_start_period_details_title:I

    .line 769
    .line 770
    new-array v11, v4, [Ljava/lang/Object;

    .line 771
    .line 772
    aput-object v8, v11, v16

    .line 773
    .line 774
    invoke-virtual {v7, v10, v11}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 775
    .line 776
    .line 777
    move-result-object v8

    .line 778
    goto :goto_1c

    .line 779
    :cond_2c
    invoke-static {v8}, Lru/rustore/sdk/pay/internal/lg;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 780
    .line 781
    .line 782
    move-result-object v8

    .line 783
    goto :goto_1c

    .line 784
    :cond_2d
    const/4 v8, 0x0

    .line 785
    :goto_1c
    invoke-virtual {v9, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 786
    .line 787
    .line 788
    :goto_1d
    iget-object v8, v7, Lru/rustore/sdk/pay/internal/lg;->m0:Landroid/widget/TextView;

    .line 789
    .line 790
    if-nez v8, :cond_2e

    .line 791
    .line 792
    goto :goto_1f

    .line 793
    :cond_2e
    if-eqz v6, :cond_2f

    .line 794
    .line 795
    iget-object v9, v6, Lru/rustore/sdk/pay/internal/br$c;->a:Ljava/lang/String;

    .line 796
    .line 797
    goto :goto_1e

    .line 798
    :cond_2f
    const/4 v9, 0x0

    .line 799
    :goto_1e
    invoke-virtual {v8, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 800
    .line 801
    .line 802
    :goto_1f
    iget-object v8, v7, Lru/rustore/sdk/pay/internal/lg;->n0:Landroid/view/View;

    .line 803
    .line 804
    if-nez v8, :cond_30

    .line 805
    .line 806
    goto :goto_21

    .line 807
    :cond_30
    if-eqz v5, :cond_31

    .line 808
    .line 809
    const/4 v9, 0x0

    .line 810
    goto :goto_20

    .line 811
    :cond_31
    const/16 v9, 0x8

    .line 812
    .line 813
    :goto_20
    invoke-virtual {v8, v9}, Landroid/view/View;->setVisibility(I)V

    .line 814
    .line 815
    .line 816
    :goto_21
    if-eqz v5, :cond_32

    .line 817
    .line 818
    iget-object v8, v5, Lru/rustore/sdk/pay/internal/br$b;->b:Lru/rustore/sdk/pay/internal/vq;

    .line 819
    .line 820
    invoke-virtual {v7, v8}, Lru/rustore/sdk/pay/internal/lg;->a(Lru/rustore/sdk/pay/internal/vq;)Ljava/lang/String;

    .line 821
    .line 822
    .line 823
    move-result-object v8

    .line 824
    goto :goto_22

    .line 825
    :cond_32
    const/4 v8, 0x0

    .line 826
    :goto_22
    iget-object v9, v7, Lru/rustore/sdk/pay/internal/lg;->o0:Landroid/widget/TextView;

    .line 827
    .line 828
    if-nez v9, :cond_33

    .line 829
    .line 830
    goto :goto_24

    .line 831
    :cond_33
    if-eqz v8, :cond_35

    .line 832
    .line 833
    if-nez v3, :cond_34

    .line 834
    .line 835
    if-nez v6, :cond_34

    .line 836
    .line 837
    sget v10, Lru/rustore/sdk/pay/R$string;->sdk_pay_subs_single_standard_period_details_title:I

    .line 838
    .line 839
    new-array v4, v4, [Ljava/lang/Object;

    .line 840
    .line 841
    aput-object v8, v4, v16

    .line 842
    .line 843
    invoke-virtual {v7, v10, v4}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 844
    .line 845
    .line 846
    move-result-object v4

    .line 847
    goto :goto_23

    .line 848
    :cond_34
    sget v10, Lru/rustore/sdk/pay/R$string;->sdk_pay_subs_standard_period_details_title:I

    .line 849
    .line 850
    new-array v4, v4, [Ljava/lang/Object;

    .line 851
    .line 852
    aput-object v8, v4, v16

    .line 853
    .line 854
    invoke-virtual {v7, v10, v4}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 855
    .line 856
    .line 857
    move-result-object v4

    .line 858
    goto :goto_23

    .line 859
    :cond_35
    const/4 v4, 0x0

    .line 860
    :goto_23
    invoke-virtual {v9, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 861
    .line 862
    .line 863
    :goto_24
    iget-object v4, v7, Lru/rustore/sdk/pay/internal/lg;->p0:Landroid/widget/TextView;

    .line 864
    .line 865
    if-nez v4, :cond_36

    .line 866
    .line 867
    goto :goto_26

    .line 868
    :cond_36
    if-eqz v5, :cond_37

    .line 869
    .line 870
    iget-object v8, v5, Lru/rustore/sdk/pay/internal/br$b;->a:Ljava/lang/String;

    .line 871
    .line 872
    goto :goto_25

    .line 873
    :cond_37
    const/4 v8, 0x0

    .line 874
    :goto_25
    invoke-virtual {v4, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 875
    .line 876
    .line 877
    :goto_26
    iget-object v4, v7, Lru/rustore/sdk/pay/internal/lg;->q0:Landroid/widget/TextView;

    .line 878
    .line 879
    if-nez v4, :cond_38

    .line 880
    .line 881
    goto :goto_28

    .line 882
    :cond_38
    if-eqz v3, :cond_39

    .line 883
    .line 884
    iget-object v12, v3, Lru/rustore/sdk/pay/internal/br$a;->a:Ljava/lang/String;

    .line 885
    .line 886
    goto :goto_27

    .line 887
    :cond_39
    if-eqz v6, :cond_3a

    .line 888
    .line 889
    iget-object v12, v6, Lru/rustore/sdk/pay/internal/br$c;->a:Ljava/lang/String;

    .line 890
    .line 891
    goto :goto_27

    .line 892
    :cond_3a
    if-eqz v5, :cond_3b

    .line 893
    .line 894
    iget-object v12, v5, Lru/rustore/sdk/pay/internal/br$b;->a:Ljava/lang/String;

    .line 895
    .line 896
    :cond_3b
    :goto_27
    invoke-virtual {v4, v12}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 897
    .line 898
    .line 899
    :goto_28
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/fh$d;->e:Lru/rustore/sdk/pay/internal/qb;

    .line 900
    .line 901
    iget-boolean v4, v1, Lru/rustore/sdk/pay/internal/fh$d;->g:Z

    .line 902
    .line 903
    invoke-virtual {v7}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    .line 904
    .line 905
    .line 906
    move-result-object v5

    .line 907
    invoke-static {v2, v5}, Lru/rustore/sdk/pay/internal/fs;->a(Lru/rustore/sdk/pay/internal/br;Landroid/content/res/Resources;)Ljava/lang/String;

    .line 908
    .line 909
    .line 910
    move-result-object v2

    .line 911
    iget-object v5, v7, Lru/rustore/sdk/pay/internal/lg;->V:Landroid/widget/Button;

    .line 912
    .line 913
    if-nez v5, :cond_3c

    .line 914
    .line 915
    goto :goto_29

    .line 916
    :cond_3c
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 917
    .line 918
    .line 919
    :goto_29
    iget-object v5, v7, Lru/rustore/sdk/pay/internal/lg;->X:Landroid/widget/TextView;

    .line 920
    .line 921
    if-nez v5, :cond_3d

    .line 922
    .line 923
    goto :goto_2a

    .line 924
    :cond_3d
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 925
    .line 926
    .line 927
    :goto_2a
    iget-object v5, v7, Lru/rustore/sdk/pay/internal/lg;->Z:Landroid/widget/TextView;

    .line 928
    .line 929
    if-nez v5, :cond_3e

    .line 930
    .line 931
    goto :goto_2b

    .line 932
    :cond_3e
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 933
    .line 934
    .line 935
    :goto_2b
    iget-object v5, v7, Lru/rustore/sdk/pay/internal/lg;->b0:Landroid/widget/TextView;

    .line 936
    .line 937
    if-nez v5, :cond_3f

    .line 938
    .line 939
    goto :goto_2c

    .line 940
    :cond_3f
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 941
    .line 942
    .line 943
    :goto_2c
    invoke-virtual {v7, v3, v4}, Lru/rustore/sdk/pay/internal/lg;->a(Lru/rustore/sdk/pay/internal/qb;Z)V

    .line 944
    .line 945
    .line 946
    if-eqz v15, :cond_40

    .line 947
    .line 948
    iget-object v2, v7, Lru/rustore/sdk/pay/internal/lg;->t0:Landroid/widget/TextView;

    .line 949
    .line 950
    if-eqz v2, :cond_40

    .line 951
    .line 952
    sget v3, Lru/rustore/sdk/pay/R$string;->sdk_pay_subs_promo_period_purchase_with_offer_title:I

    .line 953
    .line 954
    invoke-virtual {v7, v3}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 955
    .line 956
    .line 957
    move-result-object v3

    .line 958
    sget v4, Lru/rustore/sdk/pay/R$string;->sdk_pay_offer_link_text:I

    .line 959
    .line 960
    invoke-virtual {v7, v4}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 961
    .line 962
    .line 963
    move-result-object v4

    .line 964
    new-instance v5, Lru/rustore/sdk/pay/internal/tg;

    .line 965
    .line 966
    invoke-direct {v5, v7}, Lru/rustore/sdk/pay/internal/tg;-><init>(Lru/rustore/sdk/pay/internal/lg;)V

    .line 967
    .line 968
    .line 969
    invoke-static {v2, v3, v4, v5}, Lru/rustore/sdk/pay/internal/yt;->a(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    .line 970
    .line 971
    .line 972
    :cond_40
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/fh$d;->d:Lru/rustore/sdk/pay/internal/rd;

    .line 973
    .line 974
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 975
    .line 976
    invoke-interface {v2}, Lru/rustore/sdk/pay/internal/wi;->getIcon()Lru/rustore/sdk/pay/model/Url;

    .line 977
    .line 978
    .line 979
    move-result-object v3

    .line 980
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 981
    .line 982
    .line 983
    move-result-object v3

    .line 984
    invoke-interface {v2}, Lru/rustore/sdk/pay/internal/wi;->getTitle()Lru/rustore/sdk/pay/model/Title;

    .line 985
    .line 986
    .line 987
    move-result-object v2

    .line 988
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/Title;->getValue()Ljava/lang/String;

    .line 989
    .line 990
    .line 991
    move-result-object v2

    .line 992
    sget v4, Lru/rustore/sdk/pay/R$string;->sdk_pay_subscription_purchase_subtitle:I

    .line 993
    .line 994
    invoke-virtual {v7, v4}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 995
    .line 996
    .line 997
    move-result-object v4

    .line 998
    invoke-virtual {v7, v3, v2, v4}, Lru/rustore/sdk/pay/internal/lg;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 999
    .line 1000
    .line 1001
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/fh$d;->k:Lru/rustore/sdk/pay/internal/nt;

    .line 1002
    .line 1003
    invoke-virtual {v7, v1}, Lru/rustore/sdk/pay/internal/lg;->a(Lru/rustore/sdk/pay/internal/nt;)V

    .line 1004
    .line 1005
    .line 1006
    goto :goto_2e

    .line 1007
    :cond_41
    new-instance v1, Lׅ/zm;

    .line 1008
    .line 1009
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 1010
    .line 1011
    .line 1012
    throw v1

    .line 1013
    :cond_42
    const/16 v16, 0x0

    .line 1014
    .line 1015
    instance-of v1, v1, Lru/rustore/sdk/pay/internal/fh$c;

    .line 1016
    .line 1017
    if-eqz v1, :cond_45

    .line 1018
    .line 1019
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/sg;->a:Lru/rustore/sdk/pay/internal/lg;

    .line 1020
    .line 1021
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/lg;->g:Landroid/view/View;

    .line 1022
    .line 1023
    if-nez v2, :cond_43

    .line 1024
    .line 1025
    goto :goto_2d

    .line 1026
    :cond_43
    const/4 v3, 0x0

    .line 1027
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 1028
    .line 1029
    .line 1030
    :goto_2d
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/lg;->h:Landroid/widget/LinearLayout;

    .line 1031
    .line 1032
    if-nez v1, :cond_44

    .line 1033
    .line 1034
    goto :goto_2e

    .line 1035
    :cond_44
    const/16 v2, 0x8

    .line 1036
    .line 1037
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1038
    .line 1039
    .line 1040
    :cond_45
    :goto_2e
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 1041
    .line 1042
    return-object v1
.end method
