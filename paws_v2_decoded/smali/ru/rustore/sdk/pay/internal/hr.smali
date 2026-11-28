.class public final Lru/rustore/sdk/pay/internal/hr;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/ir;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ir;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hr;->a:Lru/rustore/sdk/pay/internal/ir;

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
    .locals 7

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/kr;

    .line 2
    .line 3
    const-string v0, "state"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/kr$a;

    .line 9
    .line 10
    const/16 v1, 0x8

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v0, :cond_1e

    .line 14
    .line 15
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hr;->a:Lru/rustore/sdk/pay/internal/ir;

    .line 16
    .line 17
    check-cast p1, Lru/rustore/sdk/pay/internal/kr$a;

    .line 18
    .line 19
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/ir;->c:Landroid/view/View;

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
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/ir;->d:Landroid/widget/LinearLayout;

    .line 28
    .line 29
    if-nez v3, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    invoke-virtual {v3, v2}, Landroid/view/View;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    :goto_1
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/kr$a;->b:Ljava/util/List;

    .line 36
    .line 37
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/kr$a;->c:Lru/rustore/sdk/pay/internal/qb;

    .line 38
    .line 39
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/ir;->s:Lru/rustore/sdk/pay/internal/wb;

    .line 40
    .line 41
    if-eqz v5, :cond_2

    .line 42
    .line 43
    const-string v6, "newMethods"

    .line 44
    .line 45
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/wb;->b:Lׅ/m9;

    .line 49
    .line 50
    invoke-virtual {v5, v3}, Lׅ/m9;->B(Ljava/util/List;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    const/4 v5, 0x0

    .line 58
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-eqz v6, :cond_4

    .line 63
    .line 64
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    check-cast v6, Lru/rustore/sdk/pay/internal/ct;

    .line 69
    .line 70
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/ct;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 71
    .line 72
    invoke-static {v6, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    if-eqz v6, :cond_3

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_4
    const/4 v5, -0x1

    .line 83
    :goto_3
    invoke-static {v5, v2}, Ljava/lang/Math;->max(II)I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/ir;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 88
    .line 89
    if-eqz v4, :cond_7

    .line 90
    .line 91
    iget-boolean v5, v4, Landroidx/recyclerview/widget/RecyclerView;->d:Z

    .line 92
    .line 93
    if-eqz v5, :cond_5

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_5
    iget-object v5, v4, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/za1;

    .line 97
    .line 98
    if-nez v5, :cond_6

    .line 99
    .line 100
    const-string v3, "RecyclerView"

    .line 101
    .line 102
    const-string v4, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument."

    .line 103
    .line 104
    invoke-static {v3, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 105
    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_6
    invoke-virtual {v5, v4, v3}, Lׅ/za1;->g0(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 109
    .line 110
    .line 111
    :cond_7
    :goto_4
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/kr$a;->c:Lru/rustore/sdk/pay/internal/qb;

    .line 112
    .line 113
    instance-of v4, v3, Lru/rustore/sdk/pay/internal/qb$c;

    .line 114
    .line 115
    if-eqz v4, :cond_8

    .line 116
    .line 117
    sget v5, Lru/rustore/sdk/pay/R$string;->sdk_pay_add_payment_method_button:I

    .line 118
    .line 119
    invoke-virtual {v0, v5}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    goto :goto_5

    .line 124
    :cond_8
    sget v5, Lru/rustore/sdk/pay/R$string;->sdk_pay_confirm_payment_method_button:I

    .line 125
    .line 126
    invoke-virtual {v0, v5}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    :goto_5
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/ir;->i:Landroid/widget/Button;

    .line 131
    .line 132
    if-nez v6, :cond_9

    .line 133
    .line 134
    goto :goto_6

    .line 135
    :cond_9
    invoke-virtual {v6, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 136
    .line 137
    .line 138
    :goto_6
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/ir;->k:Landroid/widget/TextView;

    .line 139
    .line 140
    if-nez v6, :cond_a

    .line 141
    .line 142
    goto :goto_7

    .line 143
    :cond_a
    invoke-virtual {v6, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 144
    .line 145
    .line 146
    :goto_7
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/ir;->m:Landroid/widget/TextView;

    .line 147
    .line 148
    if-nez v6, :cond_b

    .line 149
    .line 150
    goto :goto_8

    .line 151
    :cond_b
    invoke-virtual {v6, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 152
    .line 153
    .line 154
    :goto_8
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/ir;->o:Landroid/widget/TextView;

    .line 155
    .line 156
    if-nez v6, :cond_c

    .line 157
    .line 158
    goto :goto_9

    .line 159
    :cond_c
    invoke-virtual {v6, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 160
    .line 161
    .line 162
    :goto_9
    if-nez v4, :cond_e

    .line 163
    .line 164
    instance-of v5, v3, Lru/rustore/sdk/pay/internal/qb$e;

    .line 165
    .line 166
    if-eqz v5, :cond_d

    .line 167
    .line 168
    goto :goto_a

    .line 169
    :cond_d
    const/4 v5, 0x0

    .line 170
    goto :goto_b

    .line 171
    :cond_e
    :goto_a
    const/4 v5, 0x1

    .line 172
    :goto_b
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/ir;->h:Landroid/widget/FrameLayout;

    .line 173
    .line 174
    if-nez v6, :cond_f

    .line 175
    .line 176
    goto :goto_e

    .line 177
    :cond_f
    if-nez v5, :cond_11

    .line 178
    .line 179
    instance-of v5, v3, Lru/rustore/sdk/pay/internal/qb$b;

    .line 180
    .line 181
    if-eqz v5, :cond_10

    .line 182
    .line 183
    goto :goto_c

    .line 184
    :cond_10
    const/16 v5, 0x8

    .line 185
    .line 186
    goto :goto_d

    .line 187
    :cond_11
    :goto_c
    const/4 v5, 0x0

    .line 188
    :goto_d
    invoke-virtual {v6, v5}, Landroid/view/View;->setVisibility(I)V

    .line 189
    .line 190
    .line 191
    :goto_e
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/ir;->j:Landroid/widget/FrameLayout;

    .line 192
    .line 193
    if-nez v5, :cond_12

    .line 194
    .line 195
    goto :goto_11

    .line 196
    :cond_12
    sget-object v6, Lru/rustore/sdk/pay/internal/qb$g;->a:Lru/rustore/sdk/pay/internal/qb$g;

    .line 197
    .line 198
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v6

    .line 202
    if-nez v6, :cond_14

    .line 203
    .line 204
    instance-of v6, v3, Lru/rustore/sdk/pay/internal/qb$h;

    .line 205
    .line 206
    if-eqz v6, :cond_13

    .line 207
    .line 208
    goto :goto_f

    .line 209
    :cond_13
    const/16 v6, 0x8

    .line 210
    .line 211
    goto :goto_10

    .line 212
    :cond_14
    :goto_f
    const/4 v6, 0x0

    .line 213
    :goto_10
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 214
    .line 215
    .line 216
    :goto_11
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/ir;->l:Landroid/widget/FrameLayout;

    .line 217
    .line 218
    if-nez v5, :cond_15

    .line 219
    .line 220
    goto :goto_13

    .line 221
    :cond_15
    sget-object v6, Lru/rustore/sdk/pay/internal/qb$f;->a:Lru/rustore/sdk/pay/internal/qb$f;

    .line 222
    .line 223
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v6

    .line 227
    if-eqz v6, :cond_16

    .line 228
    .line 229
    const/4 v6, 0x0

    .line 230
    goto :goto_12

    .line 231
    :cond_16
    const/16 v6, 0x8

    .line 232
    .line 233
    :goto_12
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 234
    .line 235
    .line 236
    :goto_13
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/ir;->n:Landroid/widget/FrameLayout;

    .line 237
    .line 238
    if-nez v5, :cond_17

    .line 239
    .line 240
    goto :goto_15

    .line 241
    :cond_17
    sget-object v6, Lru/rustore/sdk/pay/internal/qb$a;->a:Lru/rustore/sdk/pay/internal/qb$a;

    .line 242
    .line 243
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result v3

    .line 247
    if-eqz v3, :cond_18

    .line 248
    .line 249
    const/4 v3, 0x0

    .line 250
    goto :goto_14

    .line 251
    :cond_18
    const/16 v3, 0x8

    .line 252
    .line 253
    :goto_14
    invoke-virtual {v5, v3}, Landroid/view/View;->setVisibility(I)V

    .line 254
    .line 255
    .line 256
    :goto_15
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/ir;->p:Landroid/widget/TextView;

    .line 257
    .line 258
    if-nez v3, :cond_19

    .line 259
    .line 260
    goto :goto_16

    .line 261
    :cond_19
    if-eqz v4, :cond_1a

    .line 262
    .line 263
    const/4 v1, 0x0

    .line 264
    :cond_1a
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 265
    .line 266
    .line 267
    :goto_16
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/kr$a;->d:Ljava/lang/String;

    .line 268
    .line 269
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/kr$a;->e:Ljava/lang/String;

    .line 270
    .line 271
    sget v2, Lru/rustore/sdk/pay/R$string;->sdk_pay_subscription_subtitle:I

    .line 272
    .line 273
    invoke-virtual {v0, v2}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/ir;->e:Landroid/widget/ImageView;

    .line 278
    .line 279
    if-eqz v3, :cond_1b

    .line 280
    .line 281
    sget v4, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_ic_product_image_placeholder:I

    .line 282
    .line 283
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 284
    .line 285
    .line 286
    move-result-object v4

    .line 287
    invoke-virtual {v0}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    .line 288
    .line 289
    .line 290
    move-result-object v5

    .line 291
    sget v6, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_bottom_sheet_image_product_radius:I

    .line 292
    .line 293
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimension(I)F

    .line 294
    .line 295
    .line 296
    move-result v5

    .line 297
    invoke-static {v3, v1, v4, v5}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;F)V

    .line 298
    .line 299
    .line 300
    :cond_1b
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/ir;->f:Landroid/widget/TextView;

    .line 301
    .line 302
    if-nez v1, :cond_1c

    .line 303
    .line 304
    goto :goto_17

    .line 305
    :cond_1c
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 306
    .line 307
    .line 308
    :goto_17
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/ir;->g:Landroid/widget/TextView;

    .line 309
    .line 310
    if-nez p1, :cond_1d

    .line 311
    .line 312
    goto :goto_19

    .line 313
    :cond_1d
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 314
    .line 315
    .line 316
    goto :goto_19

    .line 317
    :cond_1e
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/kr$b;

    .line 318
    .line 319
    if-eqz p1, :cond_21

    .line 320
    .line 321
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/hr;->a:Lru/rustore/sdk/pay/internal/ir;

    .line 322
    .line 323
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/ir;->c:Landroid/view/View;

    .line 324
    .line 325
    if-nez v0, :cond_1f

    .line 326
    .line 327
    goto :goto_18

    .line 328
    :cond_1f
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 329
    .line 330
    .line 331
    :goto_18
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ir;->d:Landroid/widget/LinearLayout;

    .line 332
    .line 333
    if-nez p1, :cond_20

    .line 334
    .line 335
    goto :goto_19

    .line 336
    :cond_20
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 337
    .line 338
    .line 339
    :cond_21
    :goto_19
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 340
    .line 341
    return-object p1
.end method
