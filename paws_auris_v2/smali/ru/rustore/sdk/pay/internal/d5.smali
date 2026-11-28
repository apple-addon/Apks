.class public final Lru/rustore/sdk/pay/internal/d5;
.super Lׅ/gb1;
.source "_"


# instance fields
.field public final a:Lkotlin/jvm/functions/Function1;

.field public final b:Landroid/view/View;

.field public final c:Landroid/widget/ImageView;

.field public final d:Landroid/widget/TextView;

.field public final e:Landroid/widget/TextView;

.field public final f:Landroid/widget/TextView;

.field public final g:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

.field public final h:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;Lru/rustore/sdk/pay/internal/pg;)V
    .locals 1

    .line 1
    const-string v0, "viewGroup"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onToggleChanged"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget v0, Lru/rustore/sdk/pay/R$layout;->sdk_pay_coupon_item:I

    .line 12
    .line 13
    invoke-static {p1, v0}, Lru/rustore/sdk/pay/internal/zt;->a(Landroid/view/ViewGroup;I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-direct {p0, p1}, Lׅ/gb1;-><init>(Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/d5;->a:Lkotlin/jvm/functions/Function1;

    .line 21
    .line 22
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_coupon_icon_bg:I

    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/d5;->b:Landroid/view/View;

    .line 29
    .line 30
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_coupon_icon:I

    .line 31
    .line 32
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    check-cast p2, Landroid/widget/ImageView;

    .line 37
    .line 38
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/d5;->c:Landroid/widget/ImageView;

    .line 39
    .line 40
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_coupon_item_nominal:I

    .line 41
    .line 42
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    check-cast p2, Landroid/widget/TextView;

    .line 47
    .line 48
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/d5;->d:Landroid/widget/TextView;

    .line 49
    .line 50
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_coupon_item_interval:I

    .line 51
    .line 52
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    check-cast p2, Landroid/widget/TextView;

    .line 57
    .line 58
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/d5;->e:Landroid/widget/TextView;

    .line 59
    .line 60
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_coupon_item_first_purchase:I

    .line 61
    .line 62
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    check-cast p2, Landroid/widget/TextView;

    .line 67
    .line 68
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/d5;->f:Landroid/widget/TextView;

    .line 69
    .line 70
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_coupon_item_switch:I

    .line 71
    .line 72
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    check-cast p2, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    .line 77
    .line 78
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/d5;->g:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    .line 79
    .line 80
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_coupon_item_container:I

    .line 81
    .line 82
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/d5;->h:Landroid/view/View;

    .line 87
    .line 88
    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/a5;)V
    .locals 9

    .line 1
    const-string v0, "coupon"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/d5;->d:Landroid/widget/TextView;

    .line 7
    .line 8
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/a5;->b:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/d5;->e:Landroid/widget/TextView;

    .line 14
    .line 15
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/a5;->d:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/d5;->f:Landroid/widget/TextView;

    .line 21
    .line 22
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/a5;->g:Lru/rustore/sdk/pay/internal/b5;

    .line 23
    .line 24
    sget-object v2, Lru/rustore/sdk/pay/internal/b5;->a:Lru/rustore/sdk/pay/internal/b5;

    .line 25
    .line 26
    if-ne v1, v2, :cond_0

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/16 v1, 0x8

    .line 31
    .line 32
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/d5;->h:Landroid/view/View;

    .line 36
    .line 37
    iget-object v1, p0, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iget-boolean v3, p1, Lru/rustore/sdk/pay/internal/a5;->f:Z

    .line 44
    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    sget v3, Lru/rustore/sdk/pay/R$string;->sdk_pay_coupon_selected:I

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    sget v3, Lru/rustore/sdk/pay/R$string;->sdk_pay_coupon_not_selected:I

    .line 51
    .line 52
    :goto_1
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/a5;->b:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/a5;->d:Ljava/lang/String;

    .line 59
    .line 60
    filled-new-array {v1, v3, v4}, [Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->о([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/a5;->g:Lru/rustore/sdk/pay/internal/b5;

    .line 69
    .line 70
    if-ne v1, v2, :cond_2

    .line 71
    .line 72
    iget-object v1, p0, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 73
    .line 74
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    sget v2, Lru/rustore/sdk/pay/R$string;->sdk_pay_coupon_first_purchase:I

    .line 79
    .line 80
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    :cond_2
    const/4 v7, 0x0

    .line 88
    const/16 v8, 0x3f

    .line 89
    .line 90
    const/4 v4, 0x0

    .line 91
    const/4 v5, 0x0

    .line 92
    const/4 v6, 0x0

    .line 93
    invoke-static/range {v3 .. v8}, Lkotlin/collections/CollectionsKt;->р(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/d5;->f:Landroid/widget/TextView;

    .line 101
    .line 102
    iget-boolean v1, p1, Lru/rustore/sdk/pay/internal/a5;->f:Z

    .line 103
    .line 104
    if-eqz v1, :cond_3

    .line 105
    .line 106
    sget v1, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_coupon_first_purchase_badge_selected:I

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_3
    sget v1, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_coupon_first_purchase_badge:I

    .line 110
    .line 111
    :goto_2
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/d5;->f:Landroid/widget/TextView;

    .line 115
    .line 116
    iget-object v1, p0, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 117
    .line 118
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    iget-boolean v2, p1, Lru/rustore/sdk/pay/internal/a5;->f:Z

    .line 123
    .line 124
    if-eqz v2, :cond_4

    .line 125
    .line 126
    sget v2, Lru/rustore/sdk/pay/R$attr;->sdk_pay_text_accent:I

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_4
    sget v2, Lru/rustore/sdk/pay/R$attr;->sdk_pay_text_secondary:I

    .line 130
    .line 131
    :goto_3
    invoke-static {v1, v2}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;I)I

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 136
    .line 137
    .line 138
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/d5;->h:Landroid/view/View;

    .line 139
    .line 140
    iget-object v1, p0, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 141
    .line 142
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    iget-boolean v2, p1, Lru/rustore/sdk/pay/internal/a5;->f:Z

    .line 147
    .line 148
    if-eqz v2, :cond_5

    .line 149
    .line 150
    sget v2, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_coupon_list_item_selected_background:I

    .line 151
    .line 152
    goto :goto_4

    .line 153
    :cond_5
    sget v2, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_coupon_list_item_background:I

    .line 154
    .line 155
    :goto_4
    invoke-virtual {v1, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 160
    .line 161
    .line 162
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/d5;->g:Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;

    .line 163
    .line 164
    const/4 v1, 0x0

    .line 165
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->b:Lkotlin/jvm/functions/Function1;

    .line 166
    .line 167
    iget-boolean v1, p1, Lru/rustore/sdk/pay/internal/a5;->f:Z

    .line 168
    .line 169
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->setChecked(Z)V

    .line 170
    .line 171
    .line 172
    new-instance v1, Lru/rustore/sdk/pay/internal/d5$a;

    .line 173
    .line 174
    invoke-direct {v1, p0, p1}, Lru/rustore/sdk/pay/internal/d5$a;-><init>(Lru/rustore/sdk/pay/internal/d5;Lru/rustore/sdk/pay/internal/a5;)V

    .line 175
    .line 176
    .line 177
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/presentation/ui/view/SdkPaySwitchView;->b:Lkotlin/jvm/functions/Function1;

    .line 178
    .line 179
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/a5;->e:Lru/rustore/sdk/pay/internal/t4;

    .line 180
    .line 181
    iget-object v0, p0, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 182
    .line 183
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    iget-object v1, p0, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 188
    .line 189
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    const-string v2, "segment"

    .line 194
    .line 195
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    packed-switch v2, :pswitch_data_0

    .line 203
    .line 204
    .line 205
    new-instance p1, Lׅ/zm;

    .line 206
    .line 207
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 208
    .line 209
    .line 210
    throw p1

    .line 211
    :pswitch_0
    sget v2, Lru/rustore/sdk/pay/R$attr;->sdk_pay_rainbow_green:I

    .line 212
    .line 213
    sget v3, Lru/rustore/sdk/pay/R$color;->sdk_pay_rainbow_green_light:I

    .line 214
    .line 215
    invoke-static {v1, v2, v3}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    goto :goto_5

    .line 220
    :pswitch_1
    sget v2, Lru/rustore/sdk/pay/R$attr;->sdk_pay_rainbow_raspberry_pink:I

    .line 221
    .line 222
    sget v3, Lru/rustore/sdk/pay/R$color;->sdk_pay_rainbow_raspberry_pink_light:I

    .line 223
    .line 224
    invoke-static {v1, v2, v3}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    .line 225
    .line 226
    .line 227
    move-result v1

    .line 228
    goto :goto_5

    .line 229
    :pswitch_2
    sget v2, Lru/rustore/sdk/pay/R$attr;->sdk_pay_rainbow_violet:I

    .line 230
    .line 231
    sget v3, Lru/rustore/sdk/pay/R$color;->sdk_pay_rainbow_violet_light:I

    .line 232
    .line 233
    invoke-static {v1, v2, v3}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    .line 234
    .line 235
    .line 236
    move-result v1

    .line 237
    goto :goto_5

    .line 238
    :pswitch_3
    sget v2, Lru/rustore/sdk/pay/R$attr;->sdk_pay_rainbow_purple:I

    .line 239
    .line 240
    sget v3, Lru/rustore/sdk/pay/R$color;->sdk_pay_rainbow_purple_light:I

    .line 241
    .line 242
    invoke-static {v1, v2, v3}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    :goto_5
    invoke-static {v0, v1}, Lׅ/t8;->B(Landroid/content/Context;I)I

    .line 247
    .line 248
    .line 249
    move-result v0

    .line 250
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/d5;->c:Landroid/widget/ImageView;

    .line 251
    .line 252
    new-instance v2, Landroid/graphics/PorterDuffColorFilter;

    .line 253
    .line 254
    sget-object v3, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 255
    .line 256
    invoke-direct {v2, v0, v3}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 260
    .line 261
    .line 262
    iget-object v0, p0, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 263
    .line 264
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    iget-object v1, p0, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 269
    .line 270
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 275
    .line 276
    .line 277
    move-result p1

    .line 278
    packed-switch p1, :pswitch_data_1

    .line 279
    .line 280
    .line 281
    new-instance p1, Lׅ/zm;

    .line 282
    .line 283
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 284
    .line 285
    .line 286
    throw p1

    .line 287
    :pswitch_4
    sget p1, Lru/rustore/sdk/pay/R$attr;->sdk_pay_rainbow_green_subdued:I

    .line 288
    .line 289
    sget v2, Lru/rustore/sdk/pay/R$color;->sdk_pay_rainbow_green_subdued_light:I

    .line 290
    .line 291
    invoke-static {v1, p1, v2}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    .line 292
    .line 293
    .line 294
    move-result p1

    .line 295
    goto :goto_6

    .line 296
    :pswitch_5
    sget p1, Lru/rustore/sdk/pay/R$attr;->sdk_pay_rainbow_raspberry_pink_subdued:I

    .line 297
    .line 298
    sget v2, Lru/rustore/sdk/pay/R$color;->sdk_pay_rainbow_raspberry_pink_subdued_light:I

    .line 299
    .line 300
    invoke-static {v1, p1, v2}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    .line 301
    .line 302
    .line 303
    move-result p1

    .line 304
    goto :goto_6

    .line 305
    :pswitch_6
    sget p1, Lru/rustore/sdk/pay/R$attr;->sdk_pay_rainbow_violet_subdued:I

    .line 306
    .line 307
    sget v2, Lru/rustore/sdk/pay/R$color;->sdk_pay_rainbow_violet_subdued_light:I

    .line 308
    .line 309
    invoke-static {v1, p1, v2}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    .line 310
    .line 311
    .line 312
    move-result p1

    .line 313
    goto :goto_6

    .line 314
    :pswitch_7
    sget p1, Lru/rustore/sdk/pay/R$attr;->sdk_pay_rainbow_purple_subdued:I

    .line 315
    .line 316
    sget v2, Lru/rustore/sdk/pay/R$color;->sdk_pay_rainbow_purple_subdued_light:I

    .line 317
    .line 318
    invoke-static {v1, p1, v2}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    .line 319
    .line 320
    .line 321
    move-result p1

    .line 322
    :goto_6
    invoke-static {v0, p1}, Lׅ/t8;->B(Landroid/content/Context;I)I

    .line 323
    .line 324
    .line 325
    move-result p1

    .line 326
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/d5;->b:Landroid/view/View;

    .line 327
    .line 328
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    if-eqz v0, :cond_6

    .line 333
    .line 334
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 335
    .line 336
    .line 337
    :cond_6
    return-void

    .line 338
    nop

    .line 339
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
    .end packed-switch

    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_7
    .end packed-switch
.end method
