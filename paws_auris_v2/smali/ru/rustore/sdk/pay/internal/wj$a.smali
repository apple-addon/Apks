.class public final Lru/rustore/sdk/pay/internal/wj$a;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/wj;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/wj;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/wj;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/wj$a;->a:Lru/rustore/sdk/pay/internal/wj;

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
    check-cast p1, Lru/rustore/sdk/pay/internal/r6;

    .line 2
    .line 3
    const-string v0, "state"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/r6$b;

    .line 9
    .line 10
    if-nez v0, :cond_11

    .line 11
    .line 12
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/r6$a;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_4

    .line 16
    .line 17
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wj$a;->a:Lru/rustore/sdk/pay/internal/wj;

    .line 18
    .line 19
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/wj;->f:Landroid/widget/ImageView;

    .line 20
    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wj$a;->a:Lru/rustore/sdk/pay/internal/wj;

    .line 28
    .line 29
    check-cast p1, Lru/rustore/sdk/pay/internal/r6$a;

    .line 30
    .line 31
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/r6$a;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 32
    .line 33
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/v0;->e:Lru/rustore/sdk/pay/internal/u0;

    .line 34
    .line 35
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/wj;->c:Landroid/widget/ImageView;

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/u0;->a:Lru/rustore/sdk/pay/model/Url;

    .line 40
    .line 41
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    sget v3, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_ic_product_image_placeholder:I

    .line 46
    .line 47
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v0}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    sget v5, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_bottom_sheet_image_product_radius:I

    .line 56
    .line 57
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    invoke-static {v1, v2, v3, v4}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;F)V

    .line 62
    .line 63
    .line 64
    :cond_1
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/wj;->d:Landroid/widget/TextView;

    .line 65
    .line 66
    if-nez v1, :cond_2

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/u0;->b:Lru/rustore/sdk/pay/model/Description;

    .line 70
    .line 71
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/Description;->getValue()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 76
    .line 77
    .line 78
    :goto_1
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/wj;->e:Landroid/widget/TextView;

    .line 79
    .line 80
    if-nez p1, :cond_3

    .line 81
    .line 82
    goto/16 :goto_8

    .line 83
    .line 84
    :cond_3
    sget v1, Lru/rustore/sdk/pay/R$string;->sdk_pay_application_purchase_subtitle:I

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 91
    .line 92
    .line 93
    goto/16 :goto_8

    .line 94
    .line 95
    :cond_4
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/r6$c;

    .line 96
    .line 97
    if-eqz v0, :cond_11

    .line 98
    .line 99
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wj$a;->a:Lru/rustore/sdk/pay/internal/wj;

    .line 100
    .line 101
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/wj;->f:Landroid/widget/ImageView;

    .line 102
    .line 103
    const/16 v2, 0x8

    .line 104
    .line 105
    if-nez v0, :cond_5

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_5
    move-object v3, p1

    .line 109
    check-cast v3, Lru/rustore/sdk/pay/internal/r6$c;

    .line 110
    .line 111
    iget-boolean v3, v3, Lru/rustore/sdk/pay/internal/r6$c;->c:Z

    .line 112
    .line 113
    if-nez v3, :cond_6

    .line 114
    .line 115
    const/4 v3, 0x0

    .line 116
    goto :goto_2

    .line 117
    :cond_6
    const/16 v3, 0x8

    .line 118
    .line 119
    :goto_2
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 120
    .line 121
    .line 122
    :goto_3
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wj$a;->a:Lru/rustore/sdk/pay/internal/wj;

    .line 123
    .line 124
    check-cast p1, Lru/rustore/sdk/pay/internal/r6$c;

    .line 125
    .line 126
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/r6$c;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 127
    .line 128
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 129
    .line 130
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/r6$c;->b:Lru/rustore/sdk/pay/internal/nt;

    .line 131
    .line 132
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/wj;->c:Landroid/widget/ImageView;

    .line 133
    .line 134
    if-eqz v4, :cond_7

    .line 135
    .line 136
    invoke-interface {v3}, Lru/rustore/sdk/pay/internal/wi;->getIcon()Lru/rustore/sdk/pay/model/Url;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    invoke-virtual {v5}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    sget v6, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_ic_product_image_placeholder:I

    .line 145
    .line 146
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    invoke-virtual {v0}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    sget v8, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_bottom_sheet_image_product_radius:I

    .line 155
    .line 156
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    .line 157
    .line 158
    .line 159
    move-result v7

    .line 160
    invoke-static {v4, v5, v6, v7}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;F)V

    .line 161
    .line 162
    .line 163
    :cond_7
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/wj;->d:Landroid/widget/TextView;

    .line 164
    .line 165
    if-nez v4, :cond_8

    .line 166
    .line 167
    goto :goto_4

    .line 168
    :cond_8
    invoke-interface {v3}, Lru/rustore/sdk/pay/internal/wi;->getTitle()Lru/rustore/sdk/pay/model/Title;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    invoke-virtual {v5}, Lru/rustore/sdk/pay/model/Title;->getValue()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v5

    .line 176
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 177
    .line 178
    .line 179
    :goto_4
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/wj;->e:Landroid/widget/TextView;

    .line 180
    .line 181
    if-nez v4, :cond_9

    .line 182
    .line 183
    goto :goto_6

    .line 184
    :cond_9
    instance-of v5, v3, Lru/rustore/sdk/pay/internal/wi$a;

    .line 185
    .line 186
    if-eqz v5, :cond_a

    .line 187
    .line 188
    sget v3, Lru/rustore/sdk/pay/R$string;->sdk_pay_product_purchase_subtitle:I

    .line 189
    .line 190
    invoke-virtual {v0, v3}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    goto :goto_5

    .line 195
    :cond_a
    instance-of v3, v3, Lru/rustore/sdk/pay/internal/wi$b;

    .line 196
    .line 197
    if-eqz v3, :cond_10

    .line 198
    .line 199
    sget v3, Lru/rustore/sdk/pay/R$string;->sdk_pay_subscription_purchase_subtitle:I

    .line 200
    .line 201
    invoke-virtual {v0, v3}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    :goto_5
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 206
    .line 207
    .line 208
    :goto_6
    if-eqz p1, :cond_e

    .line 209
    .line 210
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/wj;->h:Landroid/widget/TextView;

    .line 211
    .line 212
    if-nez v2, :cond_b

    .line 213
    .line 214
    goto :goto_7

    .line 215
    :cond_b
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/nt;->a:Ljava/lang/String;

    .line 216
    .line 217
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 218
    .line 219
    .line 220
    :goto_7
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/nt;->b:Lru/rustore/sdk/pay/model/Url;

    .line 221
    .line 222
    if-eqz p1, :cond_c

    .line 223
    .line 224
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/wj;->i:Landroid/widget/ImageView;

    .line 225
    .line 226
    if-eqz v2, :cond_c

    .line 227
    .line 228
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    sget v3, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_no_user_avatar:I

    .line 233
    .line 234
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 235
    .line 236
    .line 237
    move-result-object v3

    .line 238
    const/4 v4, 0x4

    .line 239
    invoke-static {v2, p1, v3, v4}, Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;I)V

    .line 240
    .line 241
    .line 242
    :cond_c
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/wj;->g:Landroid/widget/LinearLayout;

    .line 243
    .line 244
    if-nez p1, :cond_d

    .line 245
    .line 246
    goto :goto_8

    .line 247
    :cond_d
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 248
    .line 249
    .line 250
    goto :goto_8

    .line 251
    :cond_e
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/wj;->g:Landroid/widget/LinearLayout;

    .line 252
    .line 253
    if-nez p1, :cond_f

    .line 254
    .line 255
    goto :goto_8

    .line 256
    :cond_f
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 257
    .line 258
    .line 259
    goto :goto_8

    .line 260
    :cond_10
    new-instance p1, Lׅ/zm;

    .line 261
    .line 262
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 263
    .line 264
    .line 265
    throw p1

    .line 266
    :cond_11
    :goto_8
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 267
    .line 268
    return-object p1
.end method
