.class public final Lru/rustore/sdk/pay/internal/qk$c;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/qk;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/qk;

.field public final synthetic b:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/qk;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/qk$c;->a:Lru/rustore/sdk/pay/internal/qk;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/qk$c;->b:Landroid/os/Bundle;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/qn;

    .line 2
    .line 3
    const-string v0, "state"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qn$a;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_5

    .line 12
    .line 13
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/qk$c;->a:Lru/rustore/sdk/pay/internal/qk;

    .line 14
    .line 15
    check-cast p1, Lru/rustore/sdk/pay/internal/qn$a;

    .line 16
    .line 17
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/qk$c;->b:Landroid/os/Bundle;

    .line 18
    .line 19
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/qk;->g:Landroid/widget/ImageView;

    .line 20
    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/qn$a;->b:Lru/rustore/sdk/pay/internal/v0;

    .line 28
    .line 29
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/v0;->e:Lru/rustore/sdk/pay/internal/u0;

    .line 30
    .line 31
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/qk;->c:Landroid/widget/ImageView;

    .line 32
    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/u0;->a:Lru/rustore/sdk/pay/model/Url;

    .line 36
    .line 37
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    sget v5, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_ic_product_image_placeholder:I

    .line 42
    .line 43
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    invoke-virtual {v0}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    sget v7, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_bottom_sheet_image_product_radius:I

    .line 52
    .line 53
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    invoke-static {v3, v4, v5, v6}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;F)V

    .line 58
    .line 59
    .line 60
    :cond_1
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/qk;->d:Landroid/widget/TextView;

    .line 61
    .line 62
    if-nez v3, :cond_2

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/u0;->b:Lru/rustore/sdk/pay/model/Description;

    .line 66
    .line 67
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Description;->getValue()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 72
    .line 73
    .line 74
    :goto_1
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/qk;->e:Landroid/widget/TextView;

    .line 75
    .line 76
    if-nez v1, :cond_3

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_3
    sget v3, Lru/rustore/sdk/pay/R$string;->sdk_pay_application_purchase_subtitle:I

    .line 80
    .line 81
    invoke-virtual {v0, v3}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 86
    .line 87
    .line 88
    :goto_2
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/qk;->f:Landroid/widget/TextView;

    .line 89
    .line 90
    if-nez v1, :cond_4

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_4
    sget v3, Lru/rustore/sdk/pay/R$string;->sdk_pay_waiting_payment_result_text:I

    .line 94
    .line 95
    invoke-virtual {v0, v3}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 100
    .line 101
    .line 102
    :goto_3
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/qn$a;->a:Lru/rustore/sdk/pay/model/Url;

    .line 103
    .line 104
    invoke-virtual {v0, p1, v2}, Lru/rustore/sdk/pay/internal/qk;->a(Lru/rustore/sdk/pay/model/Url;Landroid/os/Bundle;)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_11

    .line 108
    .line 109
    :cond_5
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qn$c;

    .line 110
    .line 111
    const/16 v2, 0x8

    .line 112
    .line 113
    if-eqz v0, :cond_13

    .line 114
    .line 115
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/qk$c;->a:Lru/rustore/sdk/pay/internal/qk;

    .line 116
    .line 117
    check-cast p1, Lru/rustore/sdk/pay/internal/qn$c;

    .line 118
    .line 119
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/qk$c;->b:Landroid/os/Bundle;

    .line 120
    .line 121
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/qk;->g:Landroid/widget/ImageView;

    .line 122
    .line 123
    if-nez v4, :cond_6

    .line 124
    .line 125
    goto :goto_5

    .line 126
    :cond_6
    iget-boolean v5, p1, Lru/rustore/sdk/pay/internal/qn$c;->d:Z

    .line 127
    .line 128
    if-nez v5, :cond_7

    .line 129
    .line 130
    const/4 v5, 0x0

    .line 131
    goto :goto_4

    .line 132
    :cond_7
    const/16 v5, 0x8

    .line 133
    .line 134
    :goto_4
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 135
    .line 136
    .line 137
    :goto_5
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/qn$c;->b:Lru/rustore/sdk/pay/internal/rd;

    .line 138
    .line 139
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 140
    .line 141
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/qn$c;->c:Lru/rustore/sdk/pay/internal/nt;

    .line 142
    .line 143
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/qk;->c:Landroid/widget/ImageView;

    .line 144
    .line 145
    if-eqz v6, :cond_8

    .line 146
    .line 147
    invoke-interface {v4}, Lru/rustore/sdk/pay/internal/wi;->getIcon()Lru/rustore/sdk/pay/model/Url;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    invoke-virtual {v7}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v7

    .line 155
    sget v8, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_ic_product_image_placeholder:I

    .line 156
    .line 157
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object v8

    .line 161
    invoke-virtual {v0}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    .line 162
    .line 163
    .line 164
    move-result-object v9

    .line 165
    sget v10, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_bottom_sheet_image_product_radius:I

    .line 166
    .line 167
    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getDimension(I)F

    .line 168
    .line 169
    .line 170
    move-result v9

    .line 171
    invoke-static {v6, v7, v8, v9}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;F)V

    .line 172
    .line 173
    .line 174
    :cond_8
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/qk;->d:Landroid/widget/TextView;

    .line 175
    .line 176
    if-nez v6, :cond_9

    .line 177
    .line 178
    goto :goto_6

    .line 179
    :cond_9
    invoke-interface {v4}, Lru/rustore/sdk/pay/internal/wi;->getTitle()Lru/rustore/sdk/pay/model/Title;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    invoke-virtual {v7}, Lru/rustore/sdk/pay/model/Title;->getValue()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v7

    .line 187
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 188
    .line 189
    .line 190
    :goto_6
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/qk;->e:Landroid/widget/TextView;

    .line 191
    .line 192
    if-nez v6, :cond_a

    .line 193
    .line 194
    goto :goto_8

    .line 195
    :cond_a
    instance-of v7, v4, Lru/rustore/sdk/pay/internal/wi$a;

    .line 196
    .line 197
    if-eqz v7, :cond_b

    .line 198
    .line 199
    sget v4, Lru/rustore/sdk/pay/R$string;->sdk_pay_product_purchase_subtitle:I

    .line 200
    .line 201
    invoke-virtual {v0, v4}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    goto :goto_7

    .line 206
    :cond_b
    instance-of v4, v4, Lru/rustore/sdk/pay/internal/wi$b;

    .line 207
    .line 208
    if-eqz v4, :cond_12

    .line 209
    .line 210
    sget v4, Lru/rustore/sdk/pay/R$string;->sdk_pay_subscription_purchase_subtitle:I

    .line 211
    .line 212
    invoke-virtual {v0, v4}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v4

    .line 216
    :goto_7
    invoke-virtual {v6, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 217
    .line 218
    .line 219
    :goto_8
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/qk;->f:Landroid/widget/TextView;

    .line 220
    .line 221
    if-nez v4, :cond_c

    .line 222
    .line 223
    goto :goto_9

    .line 224
    :cond_c
    sget v6, Lru/rustore/sdk/pay/R$string;->sdk_pay_waiting_payment_result_text:I

    .line 225
    .line 226
    invoke-virtual {v0, v6}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v6

    .line 230
    invoke-virtual {v4, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 231
    .line 232
    .line 233
    :goto_9
    if-eqz v5, :cond_10

    .line 234
    .line 235
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/qk;->k:Landroid/widget/TextView;

    .line 236
    .line 237
    if-nez v2, :cond_d

    .line 238
    .line 239
    goto :goto_a

    .line 240
    :cond_d
    iget-object v4, v5, Lru/rustore/sdk/pay/internal/nt;->a:Ljava/lang/String;

    .line 241
    .line 242
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 243
    .line 244
    .line 245
    :goto_a
    iget-object v2, v5, Lru/rustore/sdk/pay/internal/nt;->b:Lru/rustore/sdk/pay/model/Url;

    .line 246
    .line 247
    if-eqz v2, :cond_e

    .line 248
    .line 249
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/qk;->l:Landroid/widget/ImageView;

    .line 250
    .line 251
    if-eqz v4, :cond_e

    .line 252
    .line 253
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    sget v5, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_no_user_avatar:I

    .line 258
    .line 259
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 260
    .line 261
    .line 262
    move-result-object v5

    .line 263
    const/4 v6, 0x4

    .line 264
    invoke-static {v4, v2, v5, v6}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;I)V

    .line 265
    .line 266
    .line 267
    :cond_e
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/qk;->j:Landroid/widget/LinearLayout;

    .line 268
    .line 269
    if-nez v2, :cond_f

    .line 270
    .line 271
    goto :goto_b

    .line 272
    :cond_f
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 273
    .line 274
    .line 275
    goto :goto_b

    .line 276
    :cond_10
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/qk;->j:Landroid/widget/LinearLayout;

    .line 277
    .line 278
    if-nez v1, :cond_11

    .line 279
    .line 280
    goto :goto_b

    .line 281
    :cond_11
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 282
    .line 283
    .line 284
    :goto_b
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/qn$c;->a:Lru/rustore/sdk/pay/model/Url;

    .line 285
    .line 286
    invoke-virtual {v0, p1, v3}, Lru/rustore/sdk/pay/internal/qk;->a(Lru/rustore/sdk/pay/model/Url;Landroid/os/Bundle;)V

    .line 287
    .line 288
    .line 289
    goto/16 :goto_11

    .line 290
    .line 291
    :cond_12
    new-instance p1, Lׅ/zm;

    .line 292
    .line 293
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 294
    .line 295
    .line 296
    throw p1

    .line 297
    :cond_13
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qn$d;

    .line 298
    .line 299
    if-eqz v0, :cond_1a

    .line 300
    .line 301
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/qk$c;->a:Lru/rustore/sdk/pay/internal/qk;

    .line 302
    .line 303
    check-cast p1, Lru/rustore/sdk/pay/internal/qn$d;

    .line 304
    .line 305
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/qk$c;->b:Landroid/os/Bundle;

    .line 306
    .line 307
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/qk;->g:Landroid/widget/ImageView;

    .line 308
    .line 309
    if-nez v4, :cond_14

    .line 310
    .line 311
    goto :goto_c

    .line 312
    :cond_14
    invoke-virtual {v4, v1}, Landroid/view/View;->setVisibility(I)V

    .line 313
    .line 314
    .line 315
    :goto_c
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/qn$d;->b:Lru/rustore/sdk/pay/internal/rd;

    .line 316
    .line 317
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 318
    .line 319
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/qk;->c:Landroid/widget/ImageView;

    .line 320
    .line 321
    if-eqz v4, :cond_15

    .line 322
    .line 323
    invoke-interface {v1}, Lru/rustore/sdk/pay/internal/wi;->getIcon()Lru/rustore/sdk/pay/model/Url;

    .line 324
    .line 325
    .line 326
    move-result-object v5

    .line 327
    invoke-virtual {v5}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v5

    .line 331
    sget v6, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_ic_product_image_placeholder:I

    .line 332
    .line 333
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 334
    .line 335
    .line 336
    move-result-object v6

    .line 337
    invoke-virtual {v0}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    .line 338
    .line 339
    .line 340
    move-result-object v7

    .line 341
    sget v8, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_bottom_sheet_image_product_radius:I

    .line 342
    .line 343
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    .line 344
    .line 345
    .line 346
    move-result v7

    .line 347
    invoke-static {v4, v5, v6, v7}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;F)V

    .line 348
    .line 349
    .line 350
    :cond_15
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/qk;->d:Landroid/widget/TextView;

    .line 351
    .line 352
    if-nez v4, :cond_16

    .line 353
    .line 354
    goto :goto_d

    .line 355
    :cond_16
    invoke-interface {v1}, Lru/rustore/sdk/pay/internal/wi;->getTitle()Lru/rustore/sdk/pay/model/Title;

    .line 356
    .line 357
    .line 358
    move-result-object v1

    .line 359
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Title;->getValue()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v1

    .line 363
    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 364
    .line 365
    .line 366
    :goto_d
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/qk;->e:Landroid/widget/TextView;

    .line 367
    .line 368
    if-nez v1, :cond_17

    .line 369
    .line 370
    goto :goto_e

    .line 371
    :cond_17
    sget v4, Lru/rustore/sdk/pay/R$string;->sdk_pay_subscription_subtitle:I

    .line 372
    .line 373
    invoke-virtual {v0, v4}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v4

    .line 377
    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 378
    .line 379
    .line 380
    :goto_e
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/qk;->f:Landroid/widget/TextView;

    .line 381
    .line 382
    if-nez v1, :cond_18

    .line 383
    .line 384
    goto :goto_f

    .line 385
    :cond_18
    sget v4, Lru/rustore/sdk/pay/R$string;->sdk_pay_waiting_subscription_update_result_text:I

    .line 386
    .line 387
    invoke-virtual {v0, v4}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v4

    .line 391
    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 392
    .line 393
    .line 394
    :goto_f
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/qk;->j:Landroid/widget/LinearLayout;

    .line 395
    .line 396
    if-nez v1, :cond_19

    .line 397
    .line 398
    goto :goto_10

    .line 399
    :cond_19
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 400
    .line 401
    .line 402
    :goto_10
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/qn$d;->a:Lru/rustore/sdk/pay/model/Url;

    .line 403
    .line 404
    invoke-virtual {v0, p1, v3}, Lru/rustore/sdk/pay/internal/qk;->a(Lru/rustore/sdk/pay/model/Url;Landroid/os/Bundle;)V

    .line 405
    .line 406
    .line 407
    :cond_1a
    :goto_11
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 408
    .line 409
    return-object p1
.end method
