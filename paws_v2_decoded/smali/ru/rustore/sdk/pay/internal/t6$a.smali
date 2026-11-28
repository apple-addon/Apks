.class public final Lru/rustore/sdk/pay/internal/t6$a;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/t6;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/t6;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/t6;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/t6$a;->a:Lru/rustore/sdk/pay/internal/t6;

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
    check-cast p1, Lru/rustore/sdk/pay/internal/v6;

    .line 2
    .line 3
    const-string v0, "state"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/v6$a;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_5

    .line 12
    .line 13
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/t6$a;->a:Lru/rustore/sdk/pay/internal/t6;

    .line 14
    .line 15
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/t6;->g:Landroid/widget/ImageView;

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    :goto_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/t6$a;->a:Lru/rustore/sdk/pay/internal/t6;

    .line 24
    .line 25
    check-cast p1, Lru/rustore/sdk/pay/internal/v6$a;

    .line 26
    .line 27
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/v6$a;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 28
    .line 29
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/v0;->e:Lru/rustore/sdk/pay/internal/u0;

    .line 30
    .line 31
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/t6;->c:Landroid/widget/ImageView;

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/u0;->a:Lru/rustore/sdk/pay/model/Url;

    .line 36
    .line 37
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    sget v3, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_ic_product_image_placeholder:I

    .line 42
    .line 43
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v0}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    sget v5, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_bottom_sheet_image_product_radius:I

    .line 52
    .line 53
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    invoke-static {v1, v2, v3, v4}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;F)V

    .line 58
    .line 59
    .line 60
    :cond_1
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/t6;->d:Landroid/widget/TextView;

    .line 61
    .line 62
    if-nez v1, :cond_2

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/u0;->b:Lru/rustore/sdk/pay/model/Description;

    .line 66
    .line 67
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/Description;->getValue()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 72
    .line 73
    .line 74
    :goto_1
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/t6;->e:Landroid/widget/TextView;

    .line 75
    .line 76
    if-nez p1, :cond_3

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_3
    sget v1, Lru/rustore/sdk/pay/R$string;->sdk_pay_application_purchase_subtitle:I

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 86
    .line 87
    .line 88
    :goto_2
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/t6;->f:Landroid/widget/TextView;

    .line 89
    .line 90
    if-nez p1, :cond_4

    .line 91
    .line 92
    goto/16 :goto_e

    .line 93
    .line 94
    :cond_4
    sget v1, Lru/rustore/sdk/pay/R$string;->sdk_pay_waiting_payment_result_text:I

    .line 95
    .line 96
    invoke-virtual {v0, v1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 101
    .line 102
    .line 103
    goto/16 :goto_e

    .line 104
    .line 105
    :cond_5
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/v6$c;

    .line 106
    .line 107
    const/16 v2, 0x8

    .line 108
    .line 109
    if-eqz v0, :cond_13

    .line 110
    .line 111
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/t6$a;->a:Lru/rustore/sdk/pay/internal/t6;

    .line 112
    .line 113
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/t6;->g:Landroid/widget/ImageView;

    .line 114
    .line 115
    if-nez v0, :cond_6

    .line 116
    .line 117
    goto :goto_4

    .line 118
    :cond_6
    move-object v3, p1

    .line 119
    check-cast v3, Lru/rustore/sdk/pay/internal/v6$c;

    .line 120
    .line 121
    iget-boolean v3, v3, Lru/rustore/sdk/pay/internal/v6$c;->c:Z

    .line 122
    .line 123
    if-nez v3, :cond_7

    .line 124
    .line 125
    const/4 v3, 0x0

    .line 126
    goto :goto_3

    .line 127
    :cond_7
    const/16 v3, 0x8

    .line 128
    .line 129
    :goto_3
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 130
    .line 131
    .line 132
    :goto_4
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/t6$a;->a:Lru/rustore/sdk/pay/internal/t6;

    .line 133
    .line 134
    check-cast p1, Lru/rustore/sdk/pay/internal/v6$c;

    .line 135
    .line 136
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/v6$c;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 137
    .line 138
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 139
    .line 140
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/v6$c;->b:Lru/rustore/sdk/pay/internal/nt;

    .line 141
    .line 142
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/t6;->c:Landroid/widget/ImageView;

    .line 143
    .line 144
    if-eqz v4, :cond_8

    .line 145
    .line 146
    invoke-interface {v3}, Lru/rustore/sdk/pay/internal/wi;->getIcon()Lru/rustore/sdk/pay/model/Url;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    invoke-virtual {v5}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    sget v6, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_ic_product_image_placeholder:I

    .line 155
    .line 156
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 157
    .line 158
    .line 159
    move-result-object v6

    .line 160
    invoke-virtual {v0}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    sget v8, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_bottom_sheet_image_product_radius:I

    .line 165
    .line 166
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    .line 167
    .line 168
    .line 169
    move-result v7

    .line 170
    invoke-static {v4, v5, v6, v7}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;F)V

    .line 171
    .line 172
    .line 173
    :cond_8
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/t6;->d:Landroid/widget/TextView;

    .line 174
    .line 175
    if-nez v4, :cond_9

    .line 176
    .line 177
    goto :goto_5

    .line 178
    :cond_9
    invoke-interface {v3}, Lru/rustore/sdk/pay/internal/wi;->getTitle()Lru/rustore/sdk/pay/model/Title;

    .line 179
    .line 180
    .line 181
    move-result-object v5

    .line 182
    invoke-virtual {v5}, Lru/rustore/sdk/pay/model/Title;->getValue()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 187
    .line 188
    .line 189
    :goto_5
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/t6;->e:Landroid/widget/TextView;

    .line 190
    .line 191
    if-nez v4, :cond_a

    .line 192
    .line 193
    goto :goto_7

    .line 194
    :cond_a
    instance-of v5, v3, Lru/rustore/sdk/pay/internal/wi$a;

    .line 195
    .line 196
    if-eqz v5, :cond_b

    .line 197
    .line 198
    sget v3, Lru/rustore/sdk/pay/R$string;->sdk_pay_product_purchase_subtitle:I

    .line 199
    .line 200
    invoke-virtual {v0, v3}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    goto :goto_6

    .line 205
    :cond_b
    instance-of v3, v3, Lru/rustore/sdk/pay/internal/wi$b;

    .line 206
    .line 207
    if-eqz v3, :cond_12

    .line 208
    .line 209
    sget v3, Lru/rustore/sdk/pay/R$string;->sdk_pay_subscription_purchase_subtitle:I

    .line 210
    .line 211
    invoke-virtual {v0, v3}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    :goto_6
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 216
    .line 217
    .line 218
    :goto_7
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/t6;->f:Landroid/widget/TextView;

    .line 219
    .line 220
    if-nez v3, :cond_c

    .line 221
    .line 222
    goto :goto_8

    .line 223
    :cond_c
    sget v4, Lru/rustore/sdk/pay/R$string;->sdk_pay_waiting_payment_result_text:I

    .line 224
    .line 225
    invoke-virtual {v0, v4}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v4

    .line 229
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 230
    .line 231
    .line 232
    :goto_8
    if-eqz p1, :cond_10

    .line 233
    .line 234
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/t6;->i:Landroid/widget/TextView;

    .line 235
    .line 236
    if-nez v2, :cond_d

    .line 237
    .line 238
    goto :goto_9

    .line 239
    :cond_d
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/nt;->a:Ljava/lang/String;

    .line 240
    .line 241
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 242
    .line 243
    .line 244
    :goto_9
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/nt;->b:Lru/rustore/sdk/pay/model/Url;

    .line 245
    .line 246
    if-eqz p1, :cond_e

    .line 247
    .line 248
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/t6;->j:Landroid/widget/ImageView;

    .line 249
    .line 250
    if-eqz v2, :cond_e

    .line 251
    .line 252
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    sget v3, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_no_user_avatar:I

    .line 257
    .line 258
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 259
    .line 260
    .line 261
    move-result-object v3

    .line 262
    const/4 v4, 0x4

    .line 263
    invoke-static {v2, p1, v3, v4}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;I)V

    .line 264
    .line 265
    .line 266
    :cond_e
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/t6;->h:Landroid/widget/LinearLayout;

    .line 267
    .line 268
    if-nez p1, :cond_f

    .line 269
    .line 270
    goto/16 :goto_e

    .line 271
    .line 272
    :cond_f
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 273
    .line 274
    .line 275
    goto/16 :goto_e

    .line 276
    .line 277
    :cond_10
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/t6;->h:Landroid/widget/LinearLayout;

    .line 278
    .line 279
    if-nez p1, :cond_11

    .line 280
    .line 281
    goto/16 :goto_e

    .line 282
    .line 283
    :cond_11
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 284
    .line 285
    .line 286
    goto/16 :goto_e

    .line 287
    .line 288
    :cond_12
    new-instance p1, Lׅ/zm;

    .line 289
    .line 290
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 291
    .line 292
    .line 293
    throw p1

    .line 294
    :cond_13
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/v6$d;

    .line 295
    .line 296
    if-eqz v0, :cond_1a

    .line 297
    .line 298
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/t6$a;->a:Lru/rustore/sdk/pay/internal/t6;

    .line 299
    .line 300
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/t6;->g:Landroid/widget/ImageView;

    .line 301
    .line 302
    if-nez v0, :cond_14

    .line 303
    .line 304
    goto :goto_a

    .line 305
    :cond_14
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 306
    .line 307
    .line 308
    :goto_a
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/t6$a;->a:Lru/rustore/sdk/pay/internal/t6;

    .line 309
    .line 310
    check-cast p1, Lru/rustore/sdk/pay/internal/v6$d;

    .line 311
    .line 312
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/v6$d;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 313
    .line 314
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 315
    .line 316
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/t6;->c:Landroid/widget/ImageView;

    .line 317
    .line 318
    if-eqz v1, :cond_15

    .line 319
    .line 320
    invoke-interface {p1}, Lru/rustore/sdk/pay/internal/wi;->getIcon()Lru/rustore/sdk/pay/model/Url;

    .line 321
    .line 322
    .line 323
    move-result-object v3

    .line 324
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v3

    .line 328
    sget v4, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_ic_product_image_placeholder:I

    .line 329
    .line 330
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 331
    .line 332
    .line 333
    move-result-object v4

    .line 334
    invoke-virtual {v0}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    .line 335
    .line 336
    .line 337
    move-result-object v5

    .line 338
    sget v6, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_bottom_sheet_image_product_radius:I

    .line 339
    .line 340
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimension(I)F

    .line 341
    .line 342
    .line 343
    move-result v5

    .line 344
    invoke-static {v1, v3, v4, v5}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;F)V

    .line 345
    .line 346
    .line 347
    :cond_15
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/t6;->d:Landroid/widget/TextView;

    .line 348
    .line 349
    if-nez v1, :cond_16

    .line 350
    .line 351
    goto :goto_b

    .line 352
    :cond_16
    invoke-interface {p1}, Lru/rustore/sdk/pay/internal/wi;->getTitle()Lru/rustore/sdk/pay/model/Title;

    .line 353
    .line 354
    .line 355
    move-result-object p1

    .line 356
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/Title;->getValue()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object p1

    .line 360
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 361
    .line 362
    .line 363
    :goto_b
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/t6;->e:Landroid/widget/TextView;

    .line 364
    .line 365
    if-nez p1, :cond_17

    .line 366
    .line 367
    goto :goto_c

    .line 368
    :cond_17
    sget v1, Lru/rustore/sdk/pay/R$string;->sdk_pay_subscription_subtitle:I

    .line 369
    .line 370
    invoke-virtual {v0, v1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 375
    .line 376
    .line 377
    :goto_c
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/t6;->f:Landroid/widget/TextView;

    .line 378
    .line 379
    if-nez p1, :cond_18

    .line 380
    .line 381
    goto :goto_d

    .line 382
    :cond_18
    sget v1, Lru/rustore/sdk/pay/R$string;->sdk_pay_waiting_subscription_update_result_text:I

    .line 383
    .line 384
    invoke-virtual {v0, v1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 389
    .line 390
    .line 391
    :goto_d
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/t6;->h:Landroid/widget/LinearLayout;

    .line 392
    .line 393
    if-nez p1, :cond_19

    .line 394
    .line 395
    goto :goto_e

    .line 396
    :cond_19
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 397
    .line 398
    .line 399
    :cond_1a
    :goto_e
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 400
    .line 401
    return-object p1
.end method
