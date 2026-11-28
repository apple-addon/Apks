.class public final Lru/rustore/sdk/pay/internal/hj$a;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/hj;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/hj;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/hj;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hj$a;->a:Lru/rustore/sdk/pay/internal/hj;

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
    .locals 9

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/kj;

    .line 2
    .line 3
    const-string v0, "state"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/hj$a;->a:Lru/rustore/sdk/pay/internal/hj;

    .line 9
    .line 10
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/kj$c;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    const/16 v3, 0x8

    .line 14
    .line 15
    if-eqz v0, :cond_c

    .line 16
    .line 17
    check-cast p1, Lru/rustore/sdk/pay/internal/kj$c;

    .line 18
    .line 19
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/kj$c;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 20
    .line 21
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/v0;->e:Lru/rustore/sdk/pay/internal/u0;

    .line 22
    .line 23
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->d:Landroid/widget/TextView;

    .line 24
    .line 25
    if-nez v4, :cond_0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    iget-boolean p1, p1, Lru/rustore/sdk/pay/internal/kj$c;->b:Z

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/16 p1, 0x8

    .line 35
    .line 36
    :goto_0
    invoke-virtual {v4, p1}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    :goto_1
    iget-object p1, v1, Lru/rustore/sdk/pay/internal/hj;->c:Landroid/widget/ImageView;

    .line 40
    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 45
    .line 46
    .line 47
    :goto_2
    iget-object p1, v1, Lru/rustore/sdk/pay/internal/hj;->e:Landroid/view/View;

    .line 48
    .line 49
    if-nez p1, :cond_3

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_3
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 53
    .line 54
    .line 55
    :goto_3
    iget-object p1, v1, Lru/rustore/sdk/pay/internal/hj;->n:Landroid/widget/Button;

    .line 56
    .line 57
    if-nez p1, :cond_4

    .line 58
    .line 59
    goto :goto_4

    .line 60
    :cond_4
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 61
    .line 62
    .line 63
    :goto_4
    iget-object p1, v1, Lru/rustore/sdk/pay/internal/hj;->o:Landroid/widget/Button;

    .line 64
    .line 65
    if-nez p1, :cond_5

    .line 66
    .line 67
    goto :goto_5

    .line 68
    :cond_5
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 69
    .line 70
    .line 71
    :goto_5
    iget-object p1, v1, Lru/rustore/sdk/pay/internal/hj;->f:Landroid/widget/ImageView;

    .line 72
    .line 73
    if-eqz p1, :cond_6

    .line 74
    .line 75
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/u0;->a:Lru/rustore/sdk/pay/model/Url;

    .line 76
    .line 77
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    sget v4, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_ic_product_image_placeholder:I

    .line 82
    .line 83
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-virtual {v1}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    sget v6, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_bottom_sheet_image_product_radius:I

    .line 92
    .line 93
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimension(I)F

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    invoke-static {p1, v3, v4, v5}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;F)V

    .line 98
    .line 99
    .line 100
    :cond_6
    iget-object p1, v1, Lru/rustore/sdk/pay/internal/hj;->g:Landroid/widget/TextView;

    .line 101
    .line 102
    if-nez p1, :cond_7

    .line 103
    .line 104
    goto :goto_6

    .line 105
    :cond_7
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/u0;->b:Lru/rustore/sdk/pay/model/Description;

    .line 106
    .line 107
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/Description;->getValue()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 112
    .line 113
    .line 114
    :goto_6
    iget-object p1, v1, Lru/rustore/sdk/pay/internal/hj;->h:Landroid/widget/TextView;

    .line 115
    .line 116
    if-nez p1, :cond_8

    .line 117
    .line 118
    goto :goto_7

    .line 119
    :cond_8
    sget v0, Lru/rustore/sdk/pay/R$string;->sdk_pay_application_purchase_subtitle:I

    .line 120
    .line 121
    invoke-virtual {v1, v0}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 126
    .line 127
    .line 128
    :goto_7
    iget-object p1, v1, Lru/rustore/sdk/pay/internal/hj;->i:Landroid/widget/LinearLayout;

    .line 129
    .line 130
    if-nez p1, :cond_9

    .line 131
    .line 132
    goto :goto_8

    .line 133
    :cond_9
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 134
    .line 135
    .line 136
    :goto_8
    iget-object p1, v1, Lru/rustore/sdk/pay/internal/hj;->j:Landroid/widget/ImageView;

    .line 137
    .line 138
    if-eqz p1, :cond_a

    .line 139
    .line 140
    sget v0, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_illustration_success_result:I

    .line 141
    .line 142
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 143
    .line 144
    .line 145
    :cond_a
    iget-object p1, v1, Lru/rustore/sdk/pay/internal/hj;->k:Landroid/widget/TextView;

    .line 146
    .line 147
    if-eqz p1, :cond_b

    .line 148
    .line 149
    sget v0, Lru/rustore/sdk/pay/R$string;->sdk_pay_payment_result_success_message:I

    .line 150
    .line 151
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 152
    .line 153
    .line 154
    :cond_b
    sget-object p1, Lru/rustore/sdk/pay/internal/zm$a;->a:Lru/rustore/sdk/pay/internal/zm$a;

    .line 155
    .line 156
    invoke-virtual {v1, p1}, Lru/rustore/sdk/pay/internal/hj;->a(Lru/rustore/sdk/pay/internal/zm;)V

    .line 157
    .line 158
    .line 159
    goto/16 :goto_20

    .line 160
    .line 161
    :cond_c
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/kj$f;

    .line 162
    .line 163
    if-eqz v0, :cond_1e

    .line 164
    .line 165
    check-cast p1, Lru/rustore/sdk/pay/internal/kj$f;

    .line 166
    .line 167
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/kj$f;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 168
    .line 169
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 170
    .line 171
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->d:Landroid/widget/TextView;

    .line 172
    .line 173
    if-nez v4, :cond_d

    .line 174
    .line 175
    goto :goto_a

    .line 176
    :cond_d
    iget-boolean v5, p1, Lru/rustore/sdk/pay/internal/kj$f;->c:Z

    .line 177
    .line 178
    if-eqz v5, :cond_e

    .line 179
    .line 180
    const/4 v5, 0x0

    .line 181
    goto :goto_9

    .line 182
    :cond_e
    const/16 v5, 0x8

    .line 183
    .line 184
    :goto_9
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 185
    .line 186
    .line 187
    :goto_a
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->c:Landroid/widget/ImageView;

    .line 188
    .line 189
    if-nez v4, :cond_f

    .line 190
    .line 191
    goto :goto_c

    .line 192
    :cond_f
    iget-boolean v5, p1, Lru/rustore/sdk/pay/internal/kj$f;->d:Z

    .line 193
    .line 194
    if-nez v5, :cond_10

    .line 195
    .line 196
    const/4 v5, 0x0

    .line 197
    goto :goto_b

    .line 198
    :cond_10
    const/16 v5, 0x8

    .line 199
    .line 200
    :goto_b
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 201
    .line 202
    .line 203
    :goto_c
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->e:Landroid/view/View;

    .line 204
    .line 205
    if-nez v4, :cond_11

    .line 206
    .line 207
    goto :goto_e

    .line 208
    :cond_11
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/kj$f;->e:Lru/rustore/sdk/pay/internal/nt;

    .line 209
    .line 210
    if-eqz v5, :cond_12

    .line 211
    .line 212
    iget-boolean v5, p1, Lru/rustore/sdk/pay/internal/kj$f;->c:Z

    .line 213
    .line 214
    if-eqz v5, :cond_12

    .line 215
    .line 216
    const/4 v5, 0x0

    .line 217
    goto :goto_d

    .line 218
    :cond_12
    const/16 v5, 0x8

    .line 219
    .line 220
    :goto_d
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 221
    .line 222
    .line 223
    :goto_e
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->n:Landroid/widget/Button;

    .line 224
    .line 225
    if-nez v4, :cond_13

    .line 226
    .line 227
    goto :goto_f

    .line 228
    :cond_13
    invoke-virtual {v4, v3}, Landroid/view/View;->setVisibility(I)V

    .line 229
    .line 230
    .line 231
    :goto_f
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->f:Landroid/widget/ImageView;

    .line 232
    .line 233
    if-eqz v4, :cond_14

    .line 234
    .line 235
    invoke-interface {v0}, Lru/rustore/sdk/pay/internal/wi;->getIcon()Lru/rustore/sdk/pay/model/Url;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    invoke-virtual {v5}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v5

    .line 243
    sget v6, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_ic_product_image_placeholder:I

    .line 244
    .line 245
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 246
    .line 247
    .line 248
    move-result-object v6

    .line 249
    invoke-virtual {v1}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    .line 250
    .line 251
    .line 252
    move-result-object v7

    .line 253
    sget v8, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_bottom_sheet_image_product_radius:I

    .line 254
    .line 255
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    .line 256
    .line 257
    .line 258
    move-result v7

    .line 259
    invoke-static {v4, v5, v6, v7}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;F)V

    .line 260
    .line 261
    .line 262
    :cond_14
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->g:Landroid/widget/TextView;

    .line 263
    .line 264
    if-nez v4, :cond_15

    .line 265
    .line 266
    goto :goto_10

    .line 267
    :cond_15
    invoke-interface {v0}, Lru/rustore/sdk/pay/internal/wi;->getTitle()Lru/rustore/sdk/pay/model/Title;

    .line 268
    .line 269
    .line 270
    move-result-object v5

    .line 271
    invoke-virtual {v5}, Lru/rustore/sdk/pay/model/Title;->getValue()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v5

    .line 275
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 276
    .line 277
    .line 278
    :goto_10
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->h:Landroid/widget/TextView;

    .line 279
    .line 280
    if-nez v4, :cond_16

    .line 281
    .line 282
    goto :goto_12

    .line 283
    :cond_16
    instance-of v5, v0, Lru/rustore/sdk/pay/internal/wi$a;

    .line 284
    .line 285
    if-eqz v5, :cond_17

    .line 286
    .line 287
    sget v0, Lru/rustore/sdk/pay/R$string;->sdk_pay_product_purchase_subtitle:I

    .line 288
    .line 289
    invoke-virtual {v1, v0}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    goto :goto_11

    .line 294
    :cond_17
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/wi$b;

    .line 295
    .line 296
    if-eqz v0, :cond_1d

    .line 297
    .line 298
    sget v0, Lru/rustore/sdk/pay/R$string;->sdk_pay_subscription_purchase_subtitle:I

    .line 299
    .line 300
    invoke-virtual {v1, v0}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    :goto_11
    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 305
    .line 306
    .line 307
    :goto_12
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/hj;->i:Landroid/widget/LinearLayout;

    .line 308
    .line 309
    if-nez v0, :cond_18

    .line 310
    .line 311
    goto :goto_13

    .line 312
    :cond_18
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 313
    .line 314
    .line 315
    :goto_13
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/hj;->j:Landroid/widget/ImageView;

    .line 316
    .line 317
    if-eqz v0, :cond_19

    .line 318
    .line 319
    sget v4, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_illustration_success_result:I

    .line 320
    .line 321
    invoke-virtual {v0, v4}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 322
    .line 323
    .line 324
    :cond_19
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/hj;->k:Landroid/widget/TextView;

    .line 325
    .line 326
    if-eqz v0, :cond_1a

    .line 327
    .line 328
    sget v4, Lru/rustore/sdk/pay/R$string;->sdk_pay_payment_result_success_message:I

    .line 329
    .line 330
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(I)V

    .line 331
    .line 332
    .line 333
    :cond_1a
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/hj;->o:Landroid/widget/Button;

    .line 334
    .line 335
    if-nez v0, :cond_1b

    .line 336
    .line 337
    goto :goto_14

    .line 338
    :cond_1b
    iget-boolean v4, p1, Lru/rustore/sdk/pay/internal/kj$f;->b:Z

    .line 339
    .line 340
    if-eqz v4, :cond_1c

    .line 341
    .line 342
    const/4 v3, 0x0

    .line 343
    :cond_1c
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 344
    .line 345
    .line 346
    :goto_14
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/kj$f;->e:Lru/rustore/sdk/pay/internal/nt;

    .line 347
    .line 348
    invoke-virtual {v1, v0, v2}, Lru/rustore/sdk/pay/internal/hj;->a(Lru/rustore/sdk/pay/internal/nt;Z)V

    .line 349
    .line 350
    .line 351
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/kj$f;->f:Lru/rustore/sdk/pay/internal/zm;

    .line 352
    .line 353
    invoke-virtual {v1, p1}, Lru/rustore/sdk/pay/internal/hj;->a(Lru/rustore/sdk/pay/internal/zm;)V

    .line 354
    .line 355
    .line 356
    goto/16 :goto_20

    .line 357
    .line 358
    :cond_1d
    new-instance p1, Lׅ/zm;

    .line 359
    .line 360
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 361
    .line 362
    .line 363
    throw p1

    .line 364
    :cond_1e
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/kj$h;

    .line 365
    .line 366
    if-eqz v0, :cond_2c

    .line 367
    .line 368
    check-cast p1, Lru/rustore/sdk/pay/internal/kj$h;

    .line 369
    .line 370
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/kj$h;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 371
    .line 372
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 373
    .line 374
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->d:Landroid/widget/TextView;

    .line 375
    .line 376
    if-nez v4, :cond_1f

    .line 377
    .line 378
    goto :goto_16

    .line 379
    :cond_1f
    iget-boolean v5, p1, Lru/rustore/sdk/pay/internal/kj$h;->b:Z

    .line 380
    .line 381
    if-eqz v5, :cond_20

    .line 382
    .line 383
    const/4 v5, 0x0

    .line 384
    goto :goto_15

    .line 385
    :cond_20
    const/16 v5, 0x8

    .line 386
    .line 387
    :goto_15
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 388
    .line 389
    .line 390
    :goto_16
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->c:Landroid/widget/ImageView;

    .line 391
    .line 392
    if-nez v4, :cond_21

    .line 393
    .line 394
    goto :goto_17

    .line 395
    :cond_21
    invoke-virtual {v4, v2}, Landroid/view/View;->setVisibility(I)V

    .line 396
    .line 397
    .line 398
    :goto_17
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->e:Landroid/view/View;

    .line 399
    .line 400
    if-nez v4, :cond_22

    .line 401
    .line 402
    goto :goto_18

    .line 403
    :cond_22
    invoke-virtual {v4, v3}, Landroid/view/View;->setVisibility(I)V

    .line 404
    .line 405
    .line 406
    :goto_18
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->n:Landroid/widget/Button;

    .line 407
    .line 408
    if-nez v4, :cond_23

    .line 409
    .line 410
    goto :goto_19

    .line 411
    :cond_23
    invoke-virtual {v4, v3}, Landroid/view/View;->setVisibility(I)V

    .line 412
    .line 413
    .line 414
    :goto_19
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->o:Landroid/widget/Button;

    .line 415
    .line 416
    if-nez v4, :cond_24

    .line 417
    .line 418
    goto :goto_1a

    .line 419
    :cond_24
    invoke-virtual {v4, v3}, Landroid/view/View;->setVisibility(I)V

    .line 420
    .line 421
    .line 422
    :goto_1a
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->f:Landroid/widget/ImageView;

    .line 423
    .line 424
    if-eqz v4, :cond_25

    .line 425
    .line 426
    invoke-interface {v0}, Lru/rustore/sdk/pay/internal/wi;->getIcon()Lru/rustore/sdk/pay/model/Url;

    .line 427
    .line 428
    .line 429
    move-result-object v5

    .line 430
    invoke-virtual {v5}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v5

    .line 434
    sget v6, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_ic_product_image_placeholder:I

    .line 435
    .line 436
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 437
    .line 438
    .line 439
    move-result-object v6

    .line 440
    invoke-virtual {v1}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    .line 441
    .line 442
    .line 443
    move-result-object v7

    .line 444
    sget v8, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_bottom_sheet_image_product_radius:I

    .line 445
    .line 446
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    .line 447
    .line 448
    .line 449
    move-result v7

    .line 450
    invoke-static {v4, v5, v6, v7}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;F)V

    .line 451
    .line 452
    .line 453
    :cond_25
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->g:Landroid/widget/TextView;

    .line 454
    .line 455
    if-nez v4, :cond_26

    .line 456
    .line 457
    goto :goto_1b

    .line 458
    :cond_26
    invoke-interface {v0}, Lru/rustore/sdk/pay/internal/wi;->getTitle()Lru/rustore/sdk/pay/model/Title;

    .line 459
    .line 460
    .line 461
    move-result-object v5

    .line 462
    invoke-virtual {v5}, Lru/rustore/sdk/pay/model/Title;->getValue()Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v5

    .line 466
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 467
    .line 468
    .line 469
    :goto_1b
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->h:Landroid/widget/TextView;

    .line 470
    .line 471
    if-nez v4, :cond_27

    .line 472
    .line 473
    goto :goto_1c

    .line 474
    :cond_27
    sget v5, Lru/rustore/sdk/pay/R$string;->sdk_pay_subscription_subtitle:I

    .line 475
    .line 476
    invoke-virtual {v1, v5}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v5

    .line 480
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 481
    .line 482
    .line 483
    :goto_1c
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->i:Landroid/widget/LinearLayout;

    .line 484
    .line 485
    if-nez v4, :cond_28

    .line 486
    .line 487
    goto :goto_1d

    .line 488
    :cond_28
    invoke-virtual {v4, v2}, Landroid/view/View;->setVisibility(I)V

    .line 489
    .line 490
    .line 491
    :goto_1d
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->j:Landroid/widget/ImageView;

    .line 492
    .line 493
    if-eqz v4, :cond_29

    .line 494
    .line 495
    sget v5, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_illustration_success_result:I

    .line 496
    .line 497
    invoke-virtual {v4, v5}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 498
    .line 499
    .line 500
    :cond_29
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hj;->k:Landroid/widget/TextView;

    .line 501
    .line 502
    if-nez v4, :cond_2a

    .line 503
    .line 504
    goto :goto_1e

    .line 505
    :cond_2a
    sget v5, Lru/rustore/sdk/pay/R$string;->sdk_pay_subscription_transfer_success_message:I

    .line 506
    .line 507
    invoke-interface {v0}, Lru/rustore/sdk/pay/internal/wi;->getTitle()Lru/rustore/sdk/pay/model/Title;

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/Title;->getValue()Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    const/4 v6, 0x1

    .line 516
    new-array v6, v6, [Ljava/lang/Object;

    .line 517
    .line 518
    aput-object v0, v6, v2

    .line 519
    .line 520
    invoke-virtual {v1, v5, v6}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object v0

    .line 524
    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 525
    .line 526
    .line 527
    :goto_1e
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/hj;->p:Landroid/widget/LinearLayout;

    .line 528
    .line 529
    if-nez v0, :cond_2b

    .line 530
    .line 531
    goto :goto_1f

    .line 532
    :cond_2b
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 533
    .line 534
    .line 535
    :goto_1f
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/kj$h;->c:Lru/rustore/sdk/pay/internal/zm;

    .line 536
    .line 537
    invoke-virtual {v1, p1}, Lru/rustore/sdk/pay/internal/hj;->a(Lru/rustore/sdk/pay/internal/zm;)V

    .line 538
    .line 539
    .line 540
    goto :goto_20

    .line 541
    :cond_2c
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/kj$b;

    .line 542
    .line 543
    if-eqz v0, :cond_2d

    .line 544
    .line 545
    check-cast p1, Lru/rustore/sdk/pay/internal/kj$b;

    .line 546
    .line 547
    iget-boolean v2, p1, Lru/rustore/sdk/pay/internal/kj$b;->c:Z

    .line 548
    .line 549
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/kj$b;->a:Lru/rustore/sdk/pay/internal/ej$a$b;

    .line 550
    .line 551
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/ej$a$b;->d:Ljava/lang/Throwable;

    .line 552
    .line 553
    iget-boolean v4, p1, Lru/rustore/sdk/pay/internal/kj$b;->b:Z

    .line 554
    .line 555
    const/4 v6, 0x0

    .line 556
    const/4 v7, 0x0

    .line 557
    const/4 v5, 0x0

    .line 558
    invoke-virtual/range {v1 .. v7}, Lru/rustore/sdk/pay/internal/hj;->a(ZLjava/lang/Throwable;ZLru/rustore/sdk/pay/internal/nt;ZZ)V

    .line 559
    .line 560
    .line 561
    goto :goto_20

    .line 562
    :cond_2d
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/kj$e;

    .line 563
    .line 564
    if-eqz v0, :cond_2e

    .line 565
    .line 566
    check-cast p1, Lru/rustore/sdk/pay/internal/kj$e;

    .line 567
    .line 568
    iget-boolean v2, p1, Lru/rustore/sdk/pay/internal/kj$e;->c:Z

    .line 569
    .line 570
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/kj$e;->a:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 571
    .line 572
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/ej$b$b;->i:Ljava/lang/Throwable;

    .line 573
    .line 574
    iget-boolean v4, p1, Lru/rustore/sdk/pay/internal/kj$e;->b:Z

    .line 575
    .line 576
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/kj$e;->e:Lru/rustore/sdk/pay/internal/nt;

    .line 577
    .line 578
    iget-boolean v7, p1, Lru/rustore/sdk/pay/internal/kj$e;->d:Z

    .line 579
    .line 580
    const/4 v6, 0x1

    .line 581
    invoke-virtual/range {v1 .. v7}, Lru/rustore/sdk/pay/internal/hj;->a(ZLjava/lang/Throwable;ZLru/rustore/sdk/pay/internal/nt;ZZ)V

    .line 582
    .line 583
    .line 584
    goto :goto_20

    .line 585
    :cond_2e
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/kj$g;

    .line 586
    .line 587
    if-eqz v0, :cond_2f

    .line 588
    .line 589
    check-cast p1, Lru/rustore/sdk/pay/internal/kj$g;

    .line 590
    .line 591
    iget-boolean v2, p1, Lru/rustore/sdk/pay/internal/kj$g;->b:Z

    .line 592
    .line 593
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/kj$g;->a:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 594
    .line 595
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/ej$b$b;->i:Ljava/lang/Throwable;

    .line 596
    .line 597
    const/4 v6, 0x0

    .line 598
    const/4 v7, 0x0

    .line 599
    const/4 v4, 0x1

    .line 600
    const/4 v5, 0x0

    .line 601
    invoke-virtual/range {v1 .. v7}, Lru/rustore/sdk/pay/internal/hj;->a(ZLjava/lang/Throwable;ZLru/rustore/sdk/pay/internal/nt;ZZ)V

    .line 602
    .line 603
    .line 604
    goto :goto_20

    .line 605
    :cond_2f
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/kj$a;

    .line 606
    .line 607
    if-eqz v0, :cond_30

    .line 608
    .line 609
    check-cast p1, Lru/rustore/sdk/pay/internal/kj$a;

    .line 610
    .line 611
    iget-boolean v2, p1, Lru/rustore/sdk/pay/internal/kj$a;->a:Z

    .line 612
    .line 613
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/kj$a;->b:Ljava/lang/String;

    .line 614
    .line 615
    const/4 v5, 0x0

    .line 616
    const/4 v6, 0x0

    .line 617
    const/4 v4, 0x0

    .line 618
    invoke-virtual/range {v1 .. v6}, Lru/rustore/sdk/pay/internal/hj;->a(ZLjava/lang/String;ZLru/rustore/sdk/pay/internal/nt;Z)V

    .line 619
    .line 620
    .line 621
    goto :goto_20

    .line 622
    :cond_30
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/kj$d;

    .line 623
    .line 624
    if-eqz v0, :cond_31

    .line 625
    .line 626
    check-cast p1, Lru/rustore/sdk/pay/internal/kj$d;

    .line 627
    .line 628
    iget-boolean v2, p1, Lru/rustore/sdk/pay/internal/kj$d;->a:Z

    .line 629
    .line 630
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/kj$d;->c:Ljava/lang/String;

    .line 631
    .line 632
    iget-boolean v4, p1, Lru/rustore/sdk/pay/internal/kj$d;->d:Z

    .line 633
    .line 634
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/kj$d;->e:Lru/rustore/sdk/pay/internal/nt;

    .line 635
    .line 636
    const/4 v6, 0x1

    .line 637
    invoke-virtual/range {v1 .. v6}, Lru/rustore/sdk/pay/internal/hj;->a(ZLjava/lang/String;ZLru/rustore/sdk/pay/internal/nt;Z)V

    .line 638
    .line 639
    .line 640
    :cond_31
    :goto_20
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 641
    .line 642
    return-object p1
.end method
