.class public final Lru/rustore/sdk/pay/internal/dc$a;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/dc;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/dc;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/dc;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/dc$a;->a:Lru/rustore/sdk/pay/internal/dc;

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
    check-cast p1, Lru/rustore/sdk/pay/internal/gc;

    .line 2
    .line 3
    const-string v0, "state"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/gc$b;

    .line 9
    .line 10
    if-nez v0, :cond_20

    .line 11
    .line 12
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/gc$a;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/16 v2, 0x8

    .line 16
    .line 17
    if-eqz v0, :cond_18

    .line 18
    .line 19
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/dc$a;->a:Lru/rustore/sdk/pay/internal/dc;

    .line 20
    .line 21
    check-cast p1, Lru/rustore/sdk/pay/internal/gc$a;

    .line 22
    .line 23
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/dc;->o:Landroid/widget/LinearLayout;

    .line 24
    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {v3, v2}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/dc;->c:Landroid/widget/LinearLayout;

    .line 32
    .line 33
    if-nez v3, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    :goto_1
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/dc;->r:Lru/rustore/sdk/pay/internal/ub;

    .line 40
    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/gc$a;->a:Ljava/util/List;

    .line 44
    .line 45
    const-string v5, "items"

    .line 46
    .line 47
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/ub;->c:Lׅ/m9;

    .line 51
    .line 52
    invoke-virtual {v3, v4}, Lׅ/m9;->B(Ljava/util/List;)V

    .line 53
    .line 54
    .line 55
    :cond_2
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/dc;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 56
    .line 57
    if-nez v3, :cond_3

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_3
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 61
    .line 62
    .line 63
    :goto_2
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/dc;->p:Landroid/view/View;

    .line 64
    .line 65
    if-nez v3, :cond_4

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_4
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/gc$a;->d:Lru/rustore/sdk/pay/internal/br;

    .line 69
    .line 70
    instance-of v4, v4, Lru/rustore/sdk/pay/internal/br$a;

    .line 71
    .line 72
    if-eqz v4, :cond_5

    .line 73
    .line 74
    const/4 v4, 0x0

    .line 75
    goto :goto_3

    .line 76
    :cond_5
    const/16 v4, 0x8

    .line 77
    .line 78
    :goto_3
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 79
    .line 80
    .line 81
    :goto_4
    sget v3, Lru/rustore/sdk/pay/R$string;->sdk_pay_purchase_button:I

    .line 82
    .line 83
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/gc$a;->c:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 84
    .line 85
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/AmountLabel;->getValue()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    const/4 v5, 0x1

    .line 90
    new-array v6, v5, [Ljava/lang/Object;

    .line 91
    .line 92
    aput-object v4, v6, v1

    .line 93
    .line 94
    invoke-virtual {v0, v3, v6}, Landroidx/fragment/app/B;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    iget-boolean v4, p1, Lru/rustore/sdk/pay/internal/gc$a;->e:Z

    .line 99
    .line 100
    if-eqz v4, :cond_6

    .line 101
    .line 102
    sget v3, Lru/rustore/sdk/pay/R$string;->sdk_pay_confirm_payment_method_button:I

    .line 103
    .line 104
    invoke-virtual {v0, v3}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    goto :goto_5

    .line 109
    :cond_6
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/gc$a;->d:Lru/rustore/sdk/pay/internal/br;

    .line 110
    .line 111
    if-eqz v4, :cond_7

    .line 112
    .line 113
    invoke-virtual {v0}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    invoke-static {v4, v3}, Lru/rustore/sdk/pay/internal/fs;->a(Lru/rustore/sdk/pay/internal/br;Landroid/content/res/Resources;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    :cond_7
    :goto_5
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/dc;->h:Landroid/widget/Button;

    .line 122
    .line 123
    if-nez v4, :cond_8

    .line 124
    .line 125
    goto :goto_6

    .line 126
    :cond_8
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 127
    .line 128
    .line 129
    :goto_6
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/dc;->j:Landroid/widget/TextView;

    .line 130
    .line 131
    if-nez v4, :cond_9

    .line 132
    .line 133
    goto :goto_7

    .line 134
    :cond_9
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 135
    .line 136
    .line 137
    :goto_7
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/dc;->l:Landroid/widget/TextView;

    .line 138
    .line 139
    if-nez v4, :cond_a

    .line 140
    .line 141
    goto :goto_8

    .line 142
    :cond_a
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 143
    .line 144
    .line 145
    :goto_8
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/dc;->n:Landroid/widget/TextView;

    .line 146
    .line 147
    if-nez v4, :cond_b

    .line 148
    .line 149
    goto :goto_9

    .line 150
    :cond_b
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 151
    .line 152
    .line 153
    :goto_9
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/gc$a;->b:Lru/rustore/sdk/pay/internal/qb;

    .line 154
    .line 155
    iget-boolean p1, p1, Lru/rustore/sdk/pay/internal/gc$a;->f:Z

    .line 156
    .line 157
    instance-of v4, v3, Lru/rustore/sdk/pay/internal/qb$c;

    .line 158
    .line 159
    if-nez v4, :cond_d

    .line 160
    .line 161
    instance-of v4, v3, Lru/rustore/sdk/pay/internal/qb$e;

    .line 162
    .line 163
    if-eqz v4, :cond_c

    .line 164
    .line 165
    goto :goto_a

    .line 166
    :cond_c
    const/4 v5, 0x0

    .line 167
    :cond_d
    :goto_a
    sget-object v4, Lru/rustore/sdk/pay/internal/qb$f;->a:Lru/rustore/sdk/pay/internal/qb$f;

    .line 168
    .line 169
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v4

    .line 173
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/dc;->g:Landroid/widget/FrameLayout;

    .line 174
    .line 175
    if-nez v6, :cond_e

    .line 176
    .line 177
    goto :goto_d

    .line 178
    :cond_e
    if-nez v5, :cond_10

    .line 179
    .line 180
    sget-object v5, Lru/rustore/sdk/pay/internal/qb$b;->a:Lru/rustore/sdk/pay/internal/qb$b;

    .line 181
    .line 182
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v5

    .line 186
    if-nez v5, :cond_10

    .line 187
    .line 188
    if-eqz v4, :cond_f

    .line 189
    .line 190
    if-eqz p1, :cond_f

    .line 191
    .line 192
    goto :goto_b

    .line 193
    :cond_f
    const/16 v5, 0x8

    .line 194
    .line 195
    goto :goto_c

    .line 196
    :cond_10
    :goto_b
    const/4 v5, 0x0

    .line 197
    :goto_c
    invoke-virtual {v6, v5}, Landroid/view/View;->setVisibility(I)V

    .line 198
    .line 199
    .line 200
    :goto_d
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/dc;->i:Landroid/widget/FrameLayout;

    .line 201
    .line 202
    if-nez v5, :cond_11

    .line 203
    .line 204
    goto :goto_10

    .line 205
    :cond_11
    sget-object v6, Lru/rustore/sdk/pay/internal/qb$g;->a:Lru/rustore/sdk/pay/internal/qb$g;

    .line 206
    .line 207
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v6

    .line 211
    if-nez v6, :cond_13

    .line 212
    .line 213
    instance-of v6, v3, Lru/rustore/sdk/pay/internal/qb$h;

    .line 214
    .line 215
    if-eqz v6, :cond_12

    .line 216
    .line 217
    goto :goto_e

    .line 218
    :cond_12
    const/16 v6, 0x8

    .line 219
    .line 220
    goto :goto_f

    .line 221
    :cond_13
    :goto_e
    const/4 v6, 0x0

    .line 222
    :goto_f
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 223
    .line 224
    .line 225
    :goto_10
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/dc;->k:Landroid/widget/FrameLayout;

    .line 226
    .line 227
    if-nez v5, :cond_14

    .line 228
    .line 229
    goto :goto_12

    .line 230
    :cond_14
    if-eqz v4, :cond_15

    .line 231
    .line 232
    if-nez p1, :cond_15

    .line 233
    .line 234
    const/4 p1, 0x0

    .line 235
    goto :goto_11

    .line 236
    :cond_15
    const/16 p1, 0x8

    .line 237
    .line 238
    :goto_11
    invoke-virtual {v5, p1}, Landroid/view/View;->setVisibility(I)V

    .line 239
    .line 240
    .line 241
    :goto_12
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/dc;->m:Landroid/widget/FrameLayout;

    .line 242
    .line 243
    if-nez p1, :cond_16

    .line 244
    .line 245
    goto :goto_1a

    .line 246
    :cond_16
    sget-object v0, Lru/rustore/sdk/pay/internal/qb$a;->a:Lru/rustore/sdk/pay/internal/qb$a;

    .line 247
    .line 248
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v0

    .line 252
    if-eqz v0, :cond_17

    .line 253
    .line 254
    goto :goto_13

    .line 255
    :cond_17
    const/16 v1, 0x8

    .line 256
    .line 257
    :goto_13
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 258
    .line 259
    .line 260
    goto :goto_1a

    .line 261
    :cond_18
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/gc$c;

    .line 262
    .line 263
    if-eqz p1, :cond_20

    .line 264
    .line 265
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/dc$a;->a:Lru/rustore/sdk/pay/internal/dc;

    .line 266
    .line 267
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/dc;->c:Landroid/widget/LinearLayout;

    .line 268
    .line 269
    if-nez v0, :cond_19

    .line 270
    .line 271
    goto :goto_14

    .line 272
    :cond_19
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 273
    .line 274
    .line 275
    :goto_14
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/dc;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 276
    .line 277
    if-nez v0, :cond_1a

    .line 278
    .line 279
    goto :goto_15

    .line 280
    :cond_1a
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 281
    .line 282
    .line 283
    :goto_15
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/dc;->g:Landroid/widget/FrameLayout;

    .line 284
    .line 285
    if-nez v0, :cond_1b

    .line 286
    .line 287
    goto :goto_16

    .line 288
    :cond_1b
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 289
    .line 290
    .line 291
    :goto_16
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/dc;->i:Landroid/widget/FrameLayout;

    .line 292
    .line 293
    if-nez v0, :cond_1c

    .line 294
    .line 295
    goto :goto_17

    .line 296
    :cond_1c
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 297
    .line 298
    .line 299
    :goto_17
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/dc;->k:Landroid/widget/FrameLayout;

    .line 300
    .line 301
    if-nez v0, :cond_1d

    .line 302
    .line 303
    goto :goto_18

    .line 304
    :cond_1d
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 305
    .line 306
    .line 307
    :goto_18
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/dc;->m:Landroid/widget/FrameLayout;

    .line 308
    .line 309
    if-nez v0, :cond_1e

    .line 310
    .line 311
    goto :goto_19

    .line 312
    :cond_1e
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 313
    .line 314
    .line 315
    :goto_19
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/dc;->o:Landroid/widget/LinearLayout;

    .line 316
    .line 317
    if-nez p1, :cond_1f

    .line 318
    .line 319
    goto :goto_1a

    .line 320
    :cond_1f
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 321
    .line 322
    .line 323
    :cond_20
    :goto_1a
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 324
    .line 325
    return-object p1
.end method
