.class public final Lru/rustore/sdk/pay/internal/yi;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/de;

.field public final b:Lru/rustore/sdk/pay/internal/uj;

.field public final c:Lru/rustore/sdk/pay/internal/ae;

.field public final d:Lru/rustore/sdk/pay/internal/f1;

.field public final e:Lru/rustore/sdk/pay/internal/xq;

.field public final f:Lru/rustore/sdk/pay/internal/h;

.field public final g:Lru/rustore/sdk/pay/internal/o5;

.field public final h:Lru/rustore/sdk/pay/internal/r9;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/de;Lru/rustore/sdk/pay/internal/uj;Lru/rustore/sdk/pay/internal/ae;Lru/rustore/sdk/pay/internal/f1;Lru/rustore/sdk/pay/internal/xq;Lru/rustore/sdk/pay/internal/h;Lru/rustore/sdk/pay/internal/o5;Lru/rustore/sdk/pay/internal/r9;)V
    .locals 1

    .line 1
    const-string v0, "productTypeMapper"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "purchaseTypeMapper"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "productPurchaseStatusMapper"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "applicationPurchaseStatusMapper"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "subscriptionPurchaseStatusMapper"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "acknowledgementStateMapper"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "dateTimeMapper"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "logger"

    .line 37
    .line 38
    invoke-static {p8, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/yi;->a:Lru/rustore/sdk/pay/internal/de;

    .line 45
    .line 46
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/yi;->b:Lru/rustore/sdk/pay/internal/uj;

    .line 47
    .line 48
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/yi;->c:Lru/rustore/sdk/pay/internal/ae;

    .line 49
    .line 50
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/yi;->d:Lru/rustore/sdk/pay/internal/f1;

    .line 51
    .line 52
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/yi;->e:Lru/rustore/sdk/pay/internal/xq;

    .line 53
    .line 54
    iput-object p6, p0, Lru/rustore/sdk/pay/internal/yi;->f:Lru/rustore/sdk/pay/internal/h;

    .line 55
    .line 56
    iput-object p7, p0, Lru/rustore/sdk/pay/internal/yi;->g:Lru/rustore/sdk/pay/internal/o5;

    .line 57
    .line 58
    iput-object p8, p0, Lru/rustore/sdk/pay/internal/yi;->h:Lru/rustore/sdk/pay/internal/r9;

    .line 59
    .line 60
    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/ii;)Lru/rustore/sdk/pay/model/Purchase;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "dto"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/ii;->f:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const v4, -0x618abee3

    .line 17
    .line 18
    .line 19
    if-eq v3, v4, :cond_6

    .line 20
    .line 21
    const v4, -0x230866d0

    .line 22
    .line 23
    .line 24
    if-eq v3, v4, :cond_3

    .line 25
    .line 26
    const v4, 0x12ff4a63

    .line 27
    .line 28
    .line 29
    if-eq v3, v4, :cond_0

    .line 30
    .line 31
    const v4, 0x18007335

    .line 32
    .line 33
    .line 34
    if-ne v3, v4, :cond_c

    .line 35
    .line 36
    const-string v3, "NON_CONSUMABLE"

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_c

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const-string v3, "CONSUMABLE"

    .line 46
    .line 47
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_c

    .line 52
    .line 53
    :goto_0
    new-instance v7, Lru/rustore/sdk/pay/model/PurchaseId;

    .line 54
    .line 55
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/ii;->a:Ljava/lang/String;

    .line 56
    .line 57
    invoke-direct {v7, v2}, Lru/rustore/sdk/pay/model/PurchaseId;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    new-instance v2, Lru/rustore/sdk/pay/model/ProductId;

    .line 61
    .line 62
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/ii;->b:Ljava/lang/String;

    .line 63
    .line 64
    invoke-direct {v2, v3}, Lru/rustore/sdk/pay/model/ProductId;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    new-instance v8, Lru/rustore/sdk/pay/model/InvoiceId;

    .line 68
    .line 69
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/ii;->c:Ljava/lang/String;

    .line 70
    .line 71
    invoke-direct {v8, v3}, Lru/rustore/sdk/pay/model/InvoiceId;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/ii;->d:Ljava/lang/String;

    .line 75
    .line 76
    if-eqz v3, :cond_1

    .line 77
    .line 78
    new-instance v4, Lru/rustore/sdk/pay/model/OrderId;

    .line 79
    .line 80
    invoke-direct {v4, v3}, Lru/rustore/sdk/pay/model/OrderId;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    move-object v9, v4

    .line 84
    goto :goto_1

    .line 85
    :cond_1
    const/4 v9, 0x0

    .line 86
    :goto_1
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/yi;->a:Lru/rustore/sdk/pay/internal/de;

    .line 87
    .line 88
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/ii;->f:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    invoke-static {v4}, Lru/rustore/sdk/pay/internal/de;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/ProductType;

    .line 94
    .line 95
    .line 96
    move-result-object v21

    .line 97
    new-instance v12, Lru/rustore/sdk/pay/model/Description;

    .line 98
    .line 99
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/ii;->g:Ljava/lang/String;

    .line 100
    .line 101
    invoke-direct {v12, v3}, Lru/rustore/sdk/pay/model/Description;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/yi;->b:Lru/rustore/sdk/pay/internal/uj;

    .line 105
    .line 106
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/ii;->e:Ljava/lang/String;

    .line 107
    .line 108
    invoke-virtual {v3, v4}, Lru/rustore/sdk/pay/internal/uj;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/PurchaseType;

    .line 109
    .line 110
    .line 111
    move-result-object v10

    .line 112
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/yi;->g:Lru/rustore/sdk/pay/internal/o5;

    .line 113
    .line 114
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/ii;->m:Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    invoke-static {v4}, Lru/rustore/sdk/pay/internal/o5;->a(Ljava/lang/String;)Ljava/util/Date;

    .line 120
    .line 121
    .line 122
    move-result-object v13

    .line 123
    new-instance v14, Lru/rustore/sdk/pay/model/Price;

    .line 124
    .line 125
    iget v3, v1, Lru/rustore/sdk/pay/internal/ii;->i:I

    .line 126
    .line 127
    invoke-direct {v14, v3}, Lru/rustore/sdk/pay/model/Price;-><init>(I)V

    .line 128
    .line 129
    .line 130
    new-instance v15, Lru/rustore/sdk/pay/model/AmountLabel;

    .line 131
    .line 132
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/ii;->h:Ljava/lang/String;

    .line 133
    .line 134
    invoke-direct {v15, v3}, Lru/rustore/sdk/pay/model/AmountLabel;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    new-instance v3, Lru/rustore/sdk/pay/model/Currency;

    .line 138
    .line 139
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/ii;->j:Ljava/lang/String;

    .line 140
    .line 141
    invoke-direct {v3, v4}, Lru/rustore/sdk/pay/model/Currency;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    new-instance v4, Lru/rustore/sdk/pay/model/Quantity;

    .line 145
    .line 146
    iget v6, v1, Lru/rustore/sdk/pay/internal/ii;->k:I

    .line 147
    .line 148
    invoke-direct {v4, v6}, Lru/rustore/sdk/pay/model/Quantity;-><init>(I)V

    .line 149
    .line 150
    .line 151
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/yi;->c:Lru/rustore/sdk/pay/internal/ae;

    .line 152
    .line 153
    iget-object v11, v1, Lru/rustore/sdk/pay/internal/ii;->l:Ljava/lang/String;

    .line 154
    .line 155
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    invoke-static {v11}, Lru/rustore/sdk/pay/internal/ae;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    .line 159
    .line 160
    .line 161
    move-result-object v11

    .line 162
    iget-object v6, v1, Lru/rustore/sdk/pay/internal/ii;->n:Ljava/lang/String;

    .line 163
    .line 164
    if-eqz v6, :cond_2

    .line 165
    .line 166
    new-instance v5, Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 167
    .line 168
    invoke-direct {v5, v6}, Lru/rustore/sdk/pay/model/DeveloperPayload;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    move-object/from16 v17, v5

    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_2
    const/16 v17, 0x0

    .line 175
    .line 176
    :goto_2
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/ii;->p:Lru/rustore/sdk/pay/internal/c9;

    .line 177
    .line 178
    iget-boolean v5, v5, Lru/rustore/sdk/pay/internal/c9;->a:Z

    .line 179
    .line 180
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/yi;->f:Lru/rustore/sdk/pay/internal/h;

    .line 181
    .line 182
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ii;->o:Ljava/lang/String;

    .line 183
    .line 184
    invoke-virtual {v6, v1}, Lru/rustore/sdk/pay/internal/h;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/AcknowledgementState;

    .line 185
    .line 186
    .line 187
    move-result-object v22

    .line 188
    new-instance v6, Lru/rustore/sdk/pay/model/ProductPurchase;

    .line 189
    .line 190
    move-object/from16 v19, v2

    .line 191
    .line 192
    move-object/from16 v16, v3

    .line 193
    .line 194
    move-object/from16 v20, v4

    .line 195
    .line 196
    move/from16 v18, v5

    .line 197
    .line 198
    invoke-direct/range {v6 .. v22}, Lru/rustore/sdk/pay/model/ProductPurchase;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/model/ProductPurchaseStatus;Lru/rustore/sdk/pay/model/Description;Ljava/util/Date;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/AmountLabel;Lru/rustore/sdk/pay/model/Currency;Lru/rustore/sdk/pay/model/DeveloperPayload;ZLru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/ProductType;Lru/rustore/sdk/pay/model/AcknowledgementState;)V

    .line 199
    .line 200
    .line 201
    return-object v6

    .line 202
    :cond_3
    const-string v3, "APPLICATION"

    .line 203
    .line 204
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    if-eqz v2, :cond_c

    .line 209
    .line 210
    new-instance v7, Lru/rustore/sdk/pay/model/PurchaseId;

    .line 211
    .line 212
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/ii;->a:Ljava/lang/String;

    .line 213
    .line 214
    invoke-direct {v7, v2}, Lru/rustore/sdk/pay/model/PurchaseId;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    new-instance v2, Lru/rustore/sdk/pay/model/PackageName;

    .line 218
    .line 219
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/ii;->b:Ljava/lang/String;

    .line 220
    .line 221
    invoke-direct {v2, v3}, Lru/rustore/sdk/pay/model/PackageName;-><init>(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    new-instance v8, Lru/rustore/sdk/pay/model/InvoiceId;

    .line 225
    .line 226
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/ii;->c:Ljava/lang/String;

    .line 227
    .line 228
    invoke-direct {v8, v3}, Lru/rustore/sdk/pay/model/InvoiceId;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/ii;->d:Ljava/lang/String;

    .line 232
    .line 233
    if-eqz v3, :cond_4

    .line 234
    .line 235
    new-instance v4, Lru/rustore/sdk/pay/model/OrderId;

    .line 236
    .line 237
    invoke-direct {v4, v3}, Lru/rustore/sdk/pay/model/OrderId;-><init>(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    move-object v9, v4

    .line 241
    goto :goto_3

    .line 242
    :cond_4
    const/4 v9, 0x0

    .line 243
    :goto_3
    new-instance v12, Lru/rustore/sdk/pay/model/Description;

    .line 244
    .line 245
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/ii;->g:Ljava/lang/String;

    .line 246
    .line 247
    invoke-direct {v12, v3}, Lru/rustore/sdk/pay/model/Description;-><init>(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/yi;->b:Lru/rustore/sdk/pay/internal/uj;

    .line 251
    .line 252
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/ii;->e:Ljava/lang/String;

    .line 253
    .line 254
    invoke-virtual {v3, v4}, Lru/rustore/sdk/pay/internal/uj;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/PurchaseType;

    .line 255
    .line 256
    .line 257
    move-result-object v10

    .line 258
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/yi;->g:Lru/rustore/sdk/pay/internal/o5;

    .line 259
    .line 260
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/ii;->m:Ljava/lang/String;

    .line 261
    .line 262
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 263
    .line 264
    .line 265
    invoke-static {v4}, Lru/rustore/sdk/pay/internal/o5;->a(Ljava/lang/String;)Ljava/util/Date;

    .line 266
    .line 267
    .line 268
    move-result-object v13

    .line 269
    new-instance v14, Lru/rustore/sdk/pay/model/Price;

    .line 270
    .line 271
    iget v3, v1, Lru/rustore/sdk/pay/internal/ii;->i:I

    .line 272
    .line 273
    invoke-direct {v14, v3}, Lru/rustore/sdk/pay/model/Price;-><init>(I)V

    .line 274
    .line 275
    .line 276
    new-instance v15, Lru/rustore/sdk/pay/model/AmountLabel;

    .line 277
    .line 278
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/ii;->h:Ljava/lang/String;

    .line 279
    .line 280
    invoke-direct {v15, v3}, Lru/rustore/sdk/pay/model/AmountLabel;-><init>(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    new-instance v3, Lru/rustore/sdk/pay/model/Currency;

    .line 284
    .line 285
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/ii;->j:Ljava/lang/String;

    .line 286
    .line 287
    invoke-direct {v3, v4}, Lru/rustore/sdk/pay/model/Currency;-><init>(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/yi;->d:Lru/rustore/sdk/pay/internal/f1;

    .line 291
    .line 292
    iget-object v6, v1, Lru/rustore/sdk/pay/internal/ii;->l:Ljava/lang/String;

    .line 293
    .line 294
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 295
    .line 296
    .line 297
    invoke-static {v6}, Lru/rustore/sdk/pay/internal/f1;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/ApplicationPurchaseStatus;

    .line 298
    .line 299
    .line 300
    move-result-object v11

    .line 301
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/ii;->n:Ljava/lang/String;

    .line 302
    .line 303
    if-eqz v4, :cond_5

    .line 304
    .line 305
    new-instance v5, Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 306
    .line 307
    invoke-direct {v5, v4}, Lru/rustore/sdk/pay/model/DeveloperPayload;-><init>(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    move-object/from16 v17, v5

    .line 311
    .line 312
    goto :goto_4

    .line 313
    :cond_5
    const/16 v17, 0x0

    .line 314
    .line 315
    :goto_4
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ii;->p:Lru/rustore/sdk/pay/internal/c9;

    .line 316
    .line 317
    iget-boolean v1, v1, Lru/rustore/sdk/pay/internal/c9;->a:Z

    .line 318
    .line 319
    new-instance v6, Lru/rustore/sdk/pay/model/ApplicationPurchase;

    .line 320
    .line 321
    move/from16 v18, v1

    .line 322
    .line 323
    move-object/from16 v19, v2

    .line 324
    .line 325
    move-object/from16 v16, v3

    .line 326
    .line 327
    invoke-direct/range {v6 .. v19}, Lru/rustore/sdk/pay/model/ApplicationPurchase;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/model/ApplicationPurchaseStatus;Lru/rustore/sdk/pay/model/Description;Ljava/util/Date;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/AmountLabel;Lru/rustore/sdk/pay/model/Currency;Lru/rustore/sdk/pay/model/DeveloperPayload;ZLru/rustore/sdk/pay/model/PackageName;)V

    .line 328
    .line 329
    .line 330
    return-object v6

    .line 331
    :cond_6
    const-string v3, "SUBSCRIPTION"

    .line 332
    .line 333
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    if-eqz v2, :cond_c

    .line 338
    .line 339
    new-instance v7, Lru/rustore/sdk/pay/model/PurchaseId;

    .line 340
    .line 341
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/ii;->a:Ljava/lang/String;

    .line 342
    .line 343
    invoke-direct {v7, v2}, Lru/rustore/sdk/pay/model/PurchaseId;-><init>(Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    new-instance v2, Lru/rustore/sdk/pay/model/ProductId;

    .line 347
    .line 348
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/ii;->b:Ljava/lang/String;

    .line 349
    .line 350
    invoke-direct {v2, v3}, Lru/rustore/sdk/pay/model/ProductId;-><init>(Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    new-instance v8, Lru/rustore/sdk/pay/model/InvoiceId;

    .line 354
    .line 355
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/ii;->c:Ljava/lang/String;

    .line 356
    .line 357
    invoke-direct {v8, v3}, Lru/rustore/sdk/pay/model/InvoiceId;-><init>(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/ii;->d:Ljava/lang/String;

    .line 361
    .line 362
    if-eqz v3, :cond_7

    .line 363
    .line 364
    new-instance v4, Lru/rustore/sdk/pay/model/OrderId;

    .line 365
    .line 366
    invoke-direct {v4, v3}, Lru/rustore/sdk/pay/model/OrderId;-><init>(Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    move-object v9, v4

    .line 370
    goto :goto_5

    .line 371
    :cond_7
    const/4 v9, 0x0

    .line 372
    :goto_5
    new-instance v12, Lru/rustore/sdk/pay/model/Description;

    .line 373
    .line 374
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/ii;->g:Ljava/lang/String;

    .line 375
    .line 376
    invoke-direct {v12, v3}, Lru/rustore/sdk/pay/model/Description;-><init>(Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/yi;->b:Lru/rustore/sdk/pay/internal/uj;

    .line 380
    .line 381
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/ii;->e:Ljava/lang/String;

    .line 382
    .line 383
    invoke-virtual {v3, v4}, Lru/rustore/sdk/pay/internal/uj;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/PurchaseType;

    .line 384
    .line 385
    .line 386
    move-result-object v10

    .line 387
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/yi;->g:Lru/rustore/sdk/pay/internal/o5;

    .line 388
    .line 389
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/ii;->m:Ljava/lang/String;

    .line 390
    .line 391
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 392
    .line 393
    .line 394
    invoke-static {v4}, Lru/rustore/sdk/pay/internal/o5;->a(Ljava/lang/String;)Ljava/util/Date;

    .line 395
    .line 396
    .line 397
    move-result-object v13

    .line 398
    new-instance v14, Lru/rustore/sdk/pay/model/Price;

    .line 399
    .line 400
    iget v3, v1, Lru/rustore/sdk/pay/internal/ii;->i:I

    .line 401
    .line 402
    invoke-direct {v14, v3}, Lru/rustore/sdk/pay/model/Price;-><init>(I)V

    .line 403
    .line 404
    .line 405
    new-instance v15, Lru/rustore/sdk/pay/model/AmountLabel;

    .line 406
    .line 407
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/ii;->h:Ljava/lang/String;

    .line 408
    .line 409
    invoke-direct {v15, v3}, Lru/rustore/sdk/pay/model/AmountLabel;-><init>(Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    new-instance v3, Lru/rustore/sdk/pay/model/Currency;

    .line 413
    .line 414
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/ii;->j:Ljava/lang/String;

    .line 415
    .line 416
    invoke-direct {v3, v4}, Lru/rustore/sdk/pay/model/Currency;-><init>(Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/yi;->e:Lru/rustore/sdk/pay/internal/xq;

    .line 420
    .line 421
    iget-object v6, v1, Lru/rustore/sdk/pay/internal/ii;->l:Ljava/lang/String;

    .line 422
    .line 423
    invoke-virtual {v4, v6}, Lru/rustore/sdk/pay/internal/xq;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 424
    .line 425
    .line 426
    move-result-object v11

    .line 427
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/ii;->n:Ljava/lang/String;

    .line 428
    .line 429
    if-eqz v4, :cond_8

    .line 430
    .line 431
    new-instance v6, Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 432
    .line 433
    invoke-direct {v6, v4}, Lru/rustore/sdk/pay/model/DeveloperPayload;-><init>(Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    move-object/from16 v17, v6

    .line 437
    .line 438
    goto :goto_6

    .line 439
    :cond_8
    const/16 v17, 0x0

    .line 440
    .line 441
    :goto_6
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/ii;->p:Lru/rustore/sdk/pay/internal/c9;

    .line 442
    .line 443
    iget-boolean v4, v4, Lru/rustore/sdk/pay/internal/c9;->a:Z

    .line 444
    .line 445
    iget-object v6, v1, Lru/rustore/sdk/pay/internal/ii;->q:Lru/rustore/sdk/pay/internal/wq;

    .line 446
    .line 447
    if-eqz v6, :cond_9

    .line 448
    .line 449
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/wq;->b:Ljava/lang/String;

    .line 450
    .line 451
    goto :goto_7

    .line 452
    :cond_9
    const/4 v6, 0x0

    .line 453
    :goto_7
    const-string v5, "GRACE"

    .line 454
    .line 455
    invoke-static {v6, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    move-result v21

    .line 459
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/yi;->g:Lru/rustore/sdk/pay/internal/o5;

    .line 460
    .line 461
    iget-object v6, v1, Lru/rustore/sdk/pay/internal/ii;->q:Lru/rustore/sdk/pay/internal/wq;

    .line 462
    .line 463
    if-eqz v6, :cond_a

    .line 464
    .line 465
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/wq;->a:Ljava/lang/String;

    .line 466
    .line 467
    move-object/from16 v16, v6

    .line 468
    .line 469
    goto :goto_8

    .line 470
    :cond_a
    const/16 v16, 0x0

    .line 471
    .line 472
    :goto_8
    if-eqz v16, :cond_b

    .line 473
    .line 474
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 475
    .line 476
    .line 477
    invoke-static/range {v16 .. v16}, Lru/rustore/sdk/pay/internal/o5;->a(Ljava/lang/String;)Ljava/util/Date;

    .line 478
    .line 479
    .line 480
    move-result-object v20

    .line 481
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/yi;->f:Lru/rustore/sdk/pay/internal/h;

    .line 482
    .line 483
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ii;->o:Ljava/lang/String;

    .line 484
    .line 485
    invoke-virtual {v5, v1}, Lru/rustore/sdk/pay/internal/h;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/AcknowledgementState;

    .line 486
    .line 487
    .line 488
    move-result-object v22

    .line 489
    new-instance v6, Lru/rustore/sdk/pay/model/SubscriptionPurchase;

    .line 490
    .line 491
    move-object/from16 v19, v2

    .line 492
    .line 493
    move-object/from16 v16, v3

    .line 494
    .line 495
    move/from16 v18, v4

    .line 496
    .line 497
    invoke-direct/range {v6 .. v22}, Lru/rustore/sdk/pay/model/SubscriptionPurchase;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;Lru/rustore/sdk/pay/model/Description;Ljava/util/Date;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/AmountLabel;Lru/rustore/sdk/pay/model/Currency;Lru/rustore/sdk/pay/model/DeveloperPayload;ZLru/rustore/sdk/pay/model/ProductId;Ljava/util/Date;ZLru/rustore/sdk/pay/model/AcknowledgementState;)V

    .line 498
    .line 499
    .line 500
    return-object v6

    .line 501
    :cond_b
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 502
    .line 503
    const-string v2, "Required value was null."

    .line 504
    .line 505
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 506
    .line 507
    .line 508
    throw v1

    .line 509
    :cond_c
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 510
    .line 511
    new-instance v3, Ljava/lang/StringBuilder;

    .line 512
    .line 513
    const-string v4, "Unknown product type: "

    .line 514
    .line 515
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 516
    .line 517
    .line 518
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ii;->f:Ljava/lang/String;

    .line 519
    .line 520
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 521
    .line 522
    .line 523
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    move-result-object v1

    .line 527
    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/yi;->h:Lru/rustore/sdk/pay/internal/r9;

    .line 531
    .line 532
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 533
    .line 534
    .line 535
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 536
    .line 537
    invoke-static {v1, v2}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 538
    .line 539
    .line 540
    throw v2
.end method
