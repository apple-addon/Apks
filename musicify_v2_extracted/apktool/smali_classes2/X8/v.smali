.class public final synthetic LX8/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/common/BaseActivityFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V
    .locals 0

    .line 1
    iput p2, p0, LX8/v;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LX8/v;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    iget-object v3, v0, LX8/v;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 6
    .line 7
    iget v0, v0, LX8/v;->a:I

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v3, Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 13
    .line 14
    move-object/from16 v0, p1

    .line 15
    .line 16
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 17
    .line 18
    invoke-static {v3, v0}, Lcom/apple/android/music/listennow/ListenNowFragment;->y1(Lcom/apple/android/music/listennow/ListenNowFragment;Lcom/apple/android/music/common/T0;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    move-object/from16 v0, p1

    .line 23
    .line 24
    check-cast v0, Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;

    .line 25
    .line 26
    sget v4, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->k:I

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getError()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v4, v2

    .line 36
    :goto_0
    check-cast v3, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;

    .line 37
    .line 38
    if-eqz v4, :cond_5

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getDialog()Lcom/apple/android/music/commerce/model/ErrorDialog;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    if-eqz v4, :cond_5

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getError()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getDialog()Lcom/apple/android/music/commerce/model/ErrorDialog;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    if-eqz v0, :cond_b

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/ErrorDialog;->getMessage()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/ErrorDialog;->getExplanation()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/ErrorDialog;->getOkButtonString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iget-object v6, v3, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->a:Lq8/l4;

    .line 68
    .line 69
    const-string v7, "mBinding"

    .line 70
    .line 71
    if-eqz v6, :cond_4

    .line 72
    .line 73
    invoke-virtual {v6, v1}, Lq8/l4;->o0(Z)V

    .line 74
    .line 75
    .line 76
    iget-object v1, v3, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->a:Lq8/l4;

    .line 77
    .line 78
    if-eqz v1, :cond_3

    .line 79
    .line 80
    iget-object v1, v1, Lq8/l4;->Z:Lq8/j4;

    .line 81
    .line 82
    iget-object v1, v1, Lq8/j4;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 83
    .line 84
    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 85
    .line 86
    .line 87
    iget-object v1, v3, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->a:Lq8/l4;

    .line 88
    .line 89
    if-eqz v1, :cond_2

    .line 90
    .line 91
    iget-object v1, v1, Lq8/l4;->Z:Lq8/j4;

    .line 92
    .line 93
    iget-object v1, v1, Lq8/j4;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 94
    .line 95
    invoke-virtual {v1, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 96
    .line 97
    .line 98
    iget-object v1, v3, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->a:Lq8/l4;

    .line 99
    .line 100
    if-eqz v1, :cond_1

    .line 101
    .line 102
    iget-object v1, v1, Lq8/l4;->Z:Lq8/j4;

    .line 103
    .line 104
    iget-object v1, v1, Lq8/j4;->a0:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 105
    .line 106
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 107
    .line 108
    .line 109
    goto/16 :goto_2

    .line 110
    .line 111
    :cond_1
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    throw v2

    .line 115
    :cond_2
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    throw v2

    .line 119
    :cond_3
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    throw v2

    .line 123
    :cond_4
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    throw v2

    .line 127
    :cond_5
    if-eqz v0, :cond_6

    .line 128
    .line 129
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getError()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    :cond_6
    if-eqz v2, :cond_7

    .line 134
    .line 135
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getError()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_7
    if-eqz v0, :cond_b

    .line 140
    .line 141
    invoke-virtual {v3}, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->r1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-virtual {v2}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->getHasNavigatedToGoslo()Z

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    if-nez v2, :cond_b

    .line 150
    .line 151
    new-instance v6, Landroid/os/Bundle;

    .line 152
    .line 153
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 154
    .line 155
    .line 156
    new-instance v2, Ljava/util/HashMap;

    .line 157
    .line 158
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;->getSkuId()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    const-string v5, "sku_to_buy"

    .line 166
    .line 167
    if-eqz v4, :cond_8

    .line 168
    .line 169
    invoke-virtual {v2, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    check-cast v4, Ljava/lang/String;

    .line 174
    .line 175
    :cond_8
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;->getExternalOfferId()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    const-string v4, "pageParams"

    .line 179
    .line 180
    invoke-virtual {v6, v4, v2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;->getExternalOfferId()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    if-eqz v2, :cond_a

    .line 188
    .line 189
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 190
    .line 191
    .line 192
    move-result v4

    .line 193
    if-eqz v4, :cond_9

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_9
    const-string v4, "externa_offer_id"

    .line 197
    .line 198
    invoke-virtual {v6, v4, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    :cond_a
    :goto_1
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;->getSkuId()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-virtual {v6, v5, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    const-string v0, "skip_offers_call"

    .line 209
    .line 210
    invoke-virtual {v6, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 211
    .line 212
    .line 213
    new-instance v7, LO4/L;

    .line 214
    .line 215
    const/4 v8, 0x0

    .line 216
    const/4 v9, 0x0

    .line 217
    const v10, 0x7f0a00c9

    .line 218
    .line 219
    .line 220
    const/4 v11, 0x0

    .line 221
    const/4 v12, 0x0

    .line 222
    const/4 v13, -0x1

    .line 223
    move v14, v13

    .line 224
    move v15, v13

    .line 225
    move/from16 v16, v13

    .line 226
    .line 227
    invoke-direct/range {v7 .. v16}, LO4/L;-><init>(ZZIZZIIII)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v3}, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->r1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-virtual {v0, v1}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->setHasNavigatedToGoslo(Z)V

    .line 235
    .line 236
    .line 237
    invoke-static {v3}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 238
    .line 239
    .line 240
    move-result-object v4

    .line 241
    const v5, 0x7f0a060d

    .line 242
    .line 243
    .line 244
    const/4 v8, 0x0

    .line 245
    const/16 v9, 0x8

    .line 246
    .line 247
    invoke-static/range {v4 .. v9}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 248
    .line 249
    .line 250
    :cond_b
    :goto_2
    return-void

    .line 251
    :pswitch_1
    move-object/from16 v0, p1

    .line 252
    .line 253
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 254
    .line 255
    sget v4, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->j:I

    .line 256
    .line 257
    const-string v4, "badgingResult"

    .line 258
    .line 259
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    iget-object v4, v0, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 263
    .line 264
    if-nez v4, :cond_c

    .line 265
    .line 266
    const/4 v4, -0x1

    .line 267
    goto :goto_3

    .line 268
    :cond_c
    sget-object v5, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$a;->a:[I

    .line 269
    .line 270
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 271
    .line 272
    .line 273
    move-result v4

    .line 274
    aget v4, v5, v4

    .line 275
    .line 276
    :goto_3
    if-ne v4, v1, :cond_e

    .line 277
    .line 278
    check-cast v3, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;

    .line 279
    .line 280
    invoke-virtual {v3}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->r1()Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-virtual {v1}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->getGroupingsLiveResult()Landroidx/lifecycle/H;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    check-cast v1, Lcom/apple/android/music/common/T0;

    .line 293
    .line 294
    if-eqz v1, :cond_e

    .line 295
    .line 296
    invoke-virtual {v3}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->r1()Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;

    .line 297
    .line 298
    .line 299
    move-result-object v4

    .line 300
    invoke-virtual {v4}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->getExtrasLiveResult()Landroidx/lifecycle/H;

    .line 301
    .line 302
    .line 303
    move-result-object v4

    .line 304
    invoke-virtual {v4}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v4

    .line 308
    check-cast v4, LX8/o0;

    .line 309
    .line 310
    iget-object v1, v1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 311
    .line 312
    check-cast v1, Ljava/util/List;

    .line 313
    .line 314
    iget-object v0, v0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 315
    .line 316
    check-cast v0, Ljava/util/Map;

    .line 317
    .line 318
    invoke-virtual {v3}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 319
    .line 320
    .line 321
    iget-object v5, v3, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->c:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 322
    .line 323
    if-eqz v5, :cond_d

    .line 324
    .line 325
    invoke-virtual {v5, v2, v1, v4, v0}, Lcom/airbnb/epoxy/Typed4EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    :cond_d
    iget-object v0, v3, Lcom/apple/android/music/common/BaseActivityFragment;->pageUrl:Ljava/lang/String;

    .line 329
    .line 330
    invoke-virtual {v3, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    :cond_e
    return-void

    .line 334
    nop

    .line 335
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
