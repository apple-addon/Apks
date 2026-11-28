.class public final synthetic LR4/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LR4/j;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LR4/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, LR4/j;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LR4/j;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, Lb0/R0;

    .line 12
    .line 13
    const-string p0, "$this$KeyboardActions"

    .line 14
    .line 15
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast v3, Lp1/a1;

    .line 19
    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    invoke-interface {v3}, Lp1/a1;->b()V

    .line 23
    .line 24
    .line 25
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_0
    check-cast p1, LU0/c;

    .line 29
    .line 30
    check-cast v3, LT0/o;

    .line 31
    .line 32
    invoke-interface {v3, v2}, LT0/o;->x(Z)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0

    .line 38
    :pswitch_1
    check-cast p1, Ljava/util/List;

    .line 39
    .line 40
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-object p0, p1

    .line 44
    check-cast p0, Ljava/util/Collection;

    .line 45
    .line 46
    check-cast v3, LM0/q;

    .line 47
    .line 48
    if-eqz p0, :cond_3

    .line 49
    .line 50
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-eqz p0, :cond_1

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    invoke-virtual {v3}, LM0/q;->clear()V

    .line 58
    .line 59
    .line 60
    new-instance p0, Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 63
    .line 64
    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    check-cast p1, Ljava/lang/Iterable;

    .line 68
    .line 69
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_2

    .line 78
    .line 79
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 84
    .line 85
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    new-instance v1, Lw7/p0;

    .line 89
    .line 90
    new-instance v2, LG5/f;

    .line 91
    .line 92
    const/4 v4, 0x7

    .line 93
    invoke-direct {v2, v0, v4}, LG5/f;-><init>(Ljava/lang/Object;I)V

    .line 94
    .line 95
    .line 96
    invoke-direct {v1, v0, v2}, Lw7/p0;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;LG5/f;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_2
    new-instance p1, LM0/q;

    .line 104
    .line 105
    invoke-direct {p1}, LM0/q;-><init>()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1, p0}, LM0/q;->addAll(Ljava/util/Collection;)Z

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3, p1}, LM0/q;->addAll(Ljava/util/Collection;)Z

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_3
    :goto_1
    invoke-virtual {v3}, LM0/q;->clear()V

    .line 116
    .line 117
    .line 118
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
    .line 120
    return-object p0

    .line 121
    :pswitch_2
    check-cast p1, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;

    .line 122
    .line 123
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    check-cast v3, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;

    .line 127
    .line 128
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v3, v2}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->e1(Z)V

    .line 132
    .line 133
    .line 134
    new-instance p0, Ljava/util/ArrayList;

    .line 135
    .line 136
    invoke-direct {p0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    instance-of v1, p1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 144
    .line 145
    if-eqz v1, :cond_4

    .line 146
    .line 147
    check-cast p1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_4
    move-object p1, v0

    .line 151
    :goto_3
    const v1, 0x7f140983

    .line 152
    .line 153
    .line 154
    invoke-virtual {v3, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    new-instance v4, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 159
    .line 160
    const v5, 0x7f1407a7

    .line 161
    .line 162
    .line 163
    invoke-virtual {v3, v5}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    new-instance v6, Lcom/apple/android/music/settings/fragment/d;

    .line 168
    .line 169
    invoke-direct {v6, v3}, Lcom/apple/android/music/settings/fragment/d;-><init>(Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;)V

    .line 170
    .line 171
    .line 172
    invoke-direct {v4, v5, v6}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    if-eqz p1, :cond_5

    .line 179
    .line 180
    new-instance v3, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 181
    .line 182
    invoke-direct {v3}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 183
    .line 184
    .line 185
    iput-object v0, v3, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 186
    .line 187
    iput-object v1, v3, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 188
    .line 189
    iput-object p0, v3, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 190
    .line 191
    iput-boolean v2, v3, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 192
    .line 193
    invoke-virtual {p1, v3}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 194
    .line 195
    .line 196
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 197
    .line 198
    return-object p0

    .line 199
    :pswitch_3
    check-cast p1, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 200
    .line 201
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g0:Ljava/lang/String;

    .line 202
    .line 203
    check-cast v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 204
    .line 205
    invoke-virtual {v3}, Landroidx/fragment/app/o;->isStateSaved()Z

    .line 206
    .line 207
    .line 208
    move-result p0

    .line 209
    if-nez p0, :cond_6

    .line 210
    .line 211
    invoke-virtual {v3, p1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->j1(Lcom/apple/android/music/storeapi/model/BagConfig;)V

    .line 212
    .line 213
    .line 214
    goto :goto_4

    .line 215
    :cond_6
    iput-boolean v1, v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->b:Z

    .line 216
    .line 217
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 218
    .line 219
    return-object p0

    .line 220
    :pswitch_4
    check-cast v3, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 221
    .line 222
    check-cast p1, Ljava/lang/Integer;

    .line 223
    .line 224
    invoke-static {v3, p1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->b(Lcom/apple/android/music/common/fragment/MusicContentFragment;Ljava/lang/Integer;)Lkotlin/Unit;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    return-object p0

    .line 229
    :pswitch_5
    check-cast v3, LX/U;

    .line 230
    .line 231
    check-cast p1, LW/A0;

    .line 232
    .line 233
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    if-eqz p0, :cond_7

    .line 238
    .line 239
    invoke-virtual {p0}, LM0/g;->e()Loi/l;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    :cond_7
    invoke-static {p0}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    :try_start_0
    iget v2, v3, LX/U;->e:I

    .line 248
    .line 249
    invoke-interface {p1, v2}, LW/A0;->a(I)V

    .line 250
    .line 251
    .line 252
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 253
    .line 254
    invoke-static {p0, v1, v0}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 255
    .line 256
    .line 257
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 258
    .line 259
    return-object p0

    .line 260
    :catchall_0
    move-exception p1

    .line 261
    invoke-static {p0, v1, v0}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 262
    .line 263
    .line 264
    throw p1

    .line 265
    :pswitch_6
    check-cast p1, Ljava/lang/Integer;

    .line 266
    .line 267
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 268
    .line 269
    .line 270
    move-result p0

    .line 271
    check-cast v3, LWb/A;

    .line 272
    .line 273
    invoke-virtual {v3}, LWb/A;->d()F

    .line 274
    .line 275
    .line 276
    move-result p1

    .line 277
    invoke-static {p1}, Lqi/a;->b(F)I

    .line 278
    .line 279
    .line 280
    move-result p1

    .line 281
    invoke-static {p1, v2, p0}, Lui/j;->h(III)I

    .line 282
    .line 283
    .line 284
    move-result p0

    .line 285
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 286
    .line 287
    .line 288
    move-result-object p0

    .line 289
    return-object p0

    .line 290
    :pswitch_7
    check-cast p1, Lm1/y0$a;

    .line 291
    .line 292
    check-cast v3, Lm1/y0;

    .line 293
    .line 294
    invoke-static {p1, v3, v2, v2}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 295
    .line 296
    .line 297
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 298
    .line 299
    return-object p0

    .line 300
    :pswitch_8
    check-cast p1, LO4/G;

    .line 301
    .line 302
    const-string p0, "destination"

    .line 303
    .line 304
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    check-cast v3, LR4/m;

    .line 308
    .line 309
    iget-object p0, v3, LR4/m;->l:Ljava/util/LinkedHashMap;

    .line 310
    .line 311
    iget-object p1, p1, LO4/G;->b:LR4/o;

    .line 312
    .line 313
    iget p1, p1, LR4/o;->e:I

    .line 314
    .line 315
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 316
    .line 317
    .line 318
    move-result-object p1

    .line 319
    invoke-interface {p0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result p0

    .line 323
    xor-int/2addr p0, v1

    .line 324
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 325
    .line 326
    .line 327
    move-result-object p0

    .line 328
    return-object p0

    .line 329
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
