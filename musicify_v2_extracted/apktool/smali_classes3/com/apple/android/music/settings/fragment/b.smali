.class public final Lcom/apple/android/music/settings/fragment/b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$initPreferencesUI$1"
    f = "AccountSettingsSubscriptionFragment.kt"
    l = {
        0x91
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings/fragment/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/b;->b:Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/settings/fragment/b;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/b;->b:Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/settings/fragment/b;-><init>(Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings/fragment/b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings/fragment/b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings/fragment/b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/settings/fragment/b;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput v2, p0, Lcom/apple/android/music/settings/fragment/b;->a:I

    .line 26
    .line 27
    invoke-static {p0}, Lcom/apple/android/music/utils/I0;->l(Lkotlin/coroutines/Continuation;)Ljava/io/Serializable;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-ne p1, v0, :cond_2

    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_2
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/b;->b:Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 35
    .line 36
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->b:Ljava/lang/String;

    .line 37
    .line 38
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 39
    .line 40
    if-eqz p1, :cond_3

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->showDetailsForSubscription()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    if-eqz p1, :cond_4

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->showDetailsForSubscription()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    goto :goto_1

    .line 55
    :cond_4
    move-object p1, v0

    .line 56
    :goto_1
    const/4 v1, 0x0

    .line 57
    const v3, 0x7f0a0a66

    .line 58
    .line 59
    .line 60
    const/16 v4, 0x8

    .line 61
    .line 62
    if-nez p1, :cond_c

    .line 63
    .line 64
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 65
    .line 66
    if-eqz p1, :cond_5

    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->subscriptionsList()Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    goto :goto_2

    .line 73
    :cond_5
    move-object p1, v0

    .line 74
    :goto_2
    check-cast p1, Ljava/util/Collection;

    .line 75
    .line 76
    if-eqz p1, :cond_c

    .line 77
    .line 78
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-eqz p1, :cond_6

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 86
    .line 87
    if-eqz p1, :cond_7

    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->subscriptionsList()Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    :cond_7
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 97
    .line 98
    if-eqz p1, :cond_8

    .line 99
    .line 100
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 101
    .line 102
    .line 103
    :cond_8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    if-eqz p1, :cond_9

    .line 108
    .line 109
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    if-eqz p1, :cond_9

    .line 114
    .line 115
    invoke-virtual {p1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 116
    .line 117
    .line 118
    :cond_9
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->e:Lcom/apple/android/music/common/views/NonScrollableListView;

    .line 119
    .line 120
    if-eqz p1, :cond_a

    .line 121
    .line 122
    invoke-virtual {p1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 123
    .line 124
    .line 125
    :cond_a
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 126
    .line 127
    if-eqz p1, :cond_b

    .line 128
    .line 129
    new-instance v3, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 130
    .line 131
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 132
    .line 133
    .line 134
    invoke-direct {v3, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, v3}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 138
    .line 139
    .line 140
    :cond_b
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 141
    .line 142
    if-eqz p1, :cond_34

    .line 143
    .line 144
    new-instance v2, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$b;

    .line 145
    .line 146
    invoke-direct {v2, p0, v0}, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$b;-><init>(Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;Ljava/util/List;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1, v2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 150
    .line 151
    .line 152
    goto/16 :goto_11

    .line 153
    .line 154
    :cond_c
    :goto_3
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 155
    .line 156
    if-eqz p1, :cond_d

    .line 157
    .line 158
    invoke-virtual {p1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 159
    .line 160
    .line 161
    :cond_d
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    if-eqz p1, :cond_e

    .line 166
    .line 167
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    if-eqz p1, :cond_e

    .line 172
    .line 173
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 174
    .line 175
    .line 176
    :cond_e
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    if-eqz p1, :cond_f

    .line 181
    .line 182
    const v3, 0x7f0a02b3

    .line 183
    .line 184
    .line 185
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    if-eqz p1, :cond_f

    .line 190
    .line 191
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 192
    .line 193
    .line 194
    :cond_f
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 195
    .line 196
    if-eqz p1, :cond_10

    .line 197
    .line 198
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getCurrentSubscriptionUIDetails()LK7/a;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    goto :goto_4

    .line 203
    :cond_10
    move-object p1, v0

    .line 204
    :goto_4
    if-eqz p1, :cond_20

    .line 205
    .line 206
    invoke-virtual {p1}, LK7/a;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    iget-object v3, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->c:Lcom/apple/android/music/common/views/CustomTextView;

    .line 210
    .line 211
    if-eqz v3, :cond_11

    .line 212
    .line 213
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 214
    .line 215
    .line 216
    :cond_11
    iget-object v3, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->f:Landroid/view/View;

    .line 217
    .line 218
    if-eqz v3, :cond_12

    .line 219
    .line 220
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 221
    .line 222
    .line 223
    :cond_12
    iget-object v3, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->f:Landroid/view/View;

    .line 224
    .line 225
    if-eqz v3, :cond_13

    .line 226
    .line 227
    const v5, 0x7f0a0ad7

    .line 228
    .line 229
    .line 230
    invoke-virtual {v3, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 231
    .line 232
    .line 233
    move-result-object v3

    .line 234
    goto :goto_5

    .line 235
    :cond_13
    move-object v3, v0

    .line 236
    :goto_5
    const-string v5, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView"

    .line 237
    .line 238
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 242
    .line 243
    iget-object v6, p1, LK7/a;->b:Ljava/lang/String;

    .line 244
    .line 245
    invoke-virtual {v3, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 246
    .line 247
    .line 248
    iget-object v3, p1, LK7/a;->c:Ljava/lang/String;

    .line 249
    .line 250
    const v6, 0x7f0a02e9

    .line 251
    .line 252
    .line 253
    if-nez v3, :cond_14

    .line 254
    .line 255
    iget-object v3, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->f:Landroid/view/View;

    .line 256
    .line 257
    if-eqz v3, :cond_16

    .line 258
    .line 259
    invoke-virtual {v3, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    if-eqz v3, :cond_16

    .line 264
    .line 265
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 266
    .line 267
    .line 268
    goto :goto_7

    .line 269
    :cond_14
    iget-object v3, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->f:Landroid/view/View;

    .line 270
    .line 271
    if-eqz v3, :cond_15

    .line 272
    .line 273
    invoke-virtual {v3, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    goto :goto_6

    .line 278
    :cond_15
    move-object v3, v0

    .line 279
    :goto_6
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 283
    .line 284
    iget-object v7, p1, LK7/a;->c:Ljava/lang/String;

    .line 285
    .line 286
    invoke-virtual {v3, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 287
    .line 288
    .line 289
    :cond_16
    :goto_7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 290
    .line 291
    .line 292
    move-result-object v3

    .line 293
    if-eqz v3, :cond_17

    .line 294
    .line 295
    const v7, 0x7f0a0a64

    .line 296
    .line 297
    .line 298
    invoke-virtual {v3, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    goto :goto_8

    .line 303
    :cond_17
    move-object v3, v0

    .line 304
    :goto_8
    iget-object v7, p1, LK7/a;->e:Ljava/lang/String;

    .line 305
    .line 306
    if-eqz v7, :cond_1a

    .line 307
    .line 308
    if-eqz v3, :cond_18

    .line 309
    .line 310
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 311
    .line 312
    .line 313
    :cond_18
    if-eqz v3, :cond_19

    .line 314
    .line 315
    invoke-virtual {v3, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    goto :goto_9

    .line 320
    :cond_19
    move-object v3, v0

    .line 321
    :goto_9
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 325
    .line 326
    iget-object v5, p1, LK7/a;->e:Ljava/lang/String;

    .line 327
    .line 328
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 329
    .line 330
    .line 331
    :cond_1a
    iget-object v3, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->f:Landroid/view/View;

    .line 332
    .line 333
    if-eqz v3, :cond_1b

    .line 334
    .line 335
    const v5, 0x7f0a08d9

    .line 336
    .line 337
    .line 338
    invoke-virtual {v3, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 339
    .line 340
    .line 341
    move-result-object v3

    .line 342
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 343
    .line 344
    goto :goto_a

    .line 345
    :cond_1b
    move-object v3, v0

    .line 346
    :goto_a
    iget-object v5, p1, LK7/a;->d:Ljava/lang/String;

    .line 347
    .line 348
    if-eqz v5, :cond_1d

    .line 349
    .line 350
    if-eqz v3, :cond_1c

    .line 351
    .line 352
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 353
    .line 354
    .line 355
    :cond_1c
    if-eqz v3, :cond_1d

    .line 356
    .line 357
    iget-object v5, p1, LK7/a;->d:Ljava/lang/String;

    .line 358
    .line 359
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 360
    .line 361
    .line 362
    :cond_1d
    iget-object v3, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->f:Landroid/view/View;

    .line 363
    .line 364
    if-eqz v3, :cond_1e

    .line 365
    .line 366
    const v5, 0x7f0a0ab0

    .line 367
    .line 368
    .line 369
    invoke-virtual {v3, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 370
    .line 371
    .line 372
    move-result-object v3

    .line 373
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 374
    .line 375
    goto :goto_b

    .line 376
    :cond_1e
    move-object v3, v0

    .line 377
    :goto_b
    iget-object v5, p1, LK7/a;->f:Ljava/lang/String;

    .line 378
    .line 379
    if-eqz v5, :cond_21

    .line 380
    .line 381
    if-eqz v3, :cond_1f

    .line 382
    .line 383
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 384
    .line 385
    .line 386
    :cond_1f
    if-eqz v3, :cond_21

    .line 387
    .line 388
    iget-object p1, p1, LK7/a;->f:Ljava/lang/String;

    .line 389
    .line 390
    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 391
    .line 392
    .line 393
    goto :goto_c

    .line 394
    :cond_20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 395
    .line 396
    .line 397
    move-result-object v5

    .line 398
    const-string v6, "subscriptionoffers"

    .line 399
    .line 400
    const-string v7, "offers"

    .line 401
    .line 402
    const/4 v8, 0x0

    .line 403
    const-string v9, "settings"

    .line 404
    .line 405
    const/4 v10, 0x0

    .line 406
    invoke-static/range {v5 .. v10}, Lcom/apple/android/music/utils/J0;->e(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Landroid/content/Intent;

    .line 407
    .line 408
    .line 409
    move-result-object p1

    .line 410
    iget-object v3, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 411
    .line 412
    if-eqz v3, :cond_21

    .line 413
    .line 414
    invoke-virtual {v3}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getStartIntentLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 415
    .line 416
    .line 417
    move-result-object v3

    .line 418
    if-eqz v3, :cond_21

    .line 419
    .line 420
    new-instance v5, Lkotlin/Pair;

    .line 421
    .line 422
    const/16 v6, 0x91c

    .line 423
    .line 424
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 425
    .line 426
    .line 427
    move-result-object v6

    .line 428
    invoke-direct {v5, p1, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {v3, v5}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 432
    .line 433
    .line 434
    :cond_21
    :goto_c
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 435
    .line 436
    if-eqz p1, :cond_22

    .line 437
    .line 438
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getOffersUIDetails()Lkotlin/Pair;

    .line 439
    .line 440
    .line 441
    move-result-object p1

    .line 442
    goto :goto_d

    .line 443
    :cond_22
    move-object p1, v0

    .line 444
    :goto_d
    iget-object v3, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 445
    .line 446
    if-eqz v3, :cond_26

    .line 447
    .line 448
    invoke-virtual {v3}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->showRenewalOptions()Z

    .line 449
    .line 450
    .line 451
    move-result v3

    .line 452
    if-ne v3, v2, :cond_26

    .line 453
    .line 454
    if-eqz p1, :cond_26

    .line 455
    .line 456
    iget-object v3, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->d:Lcom/apple/android/music/common/views/CustomTextView;

    .line 457
    .line 458
    if-eqz v3, :cond_23

    .line 459
    .line 460
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 461
    .line 462
    .line 463
    :cond_23
    iget-object v3, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->d:Lcom/apple/android/music/common/views/CustomTextView;

    .line 464
    .line 465
    if-eqz v3, :cond_24

    .line 466
    .line 467
    invoke-virtual {p1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    move-result-object v5

    .line 471
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 472
    .line 473
    .line 474
    check-cast v5, LK7/a;

    .line 475
    .line 476
    iget-object v5, v5, LK7/a;->a:Ljava/lang/String;

    .line 477
    .line 478
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 479
    .line 480
    .line 481
    :cond_24
    invoke-virtual {p1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v3

    .line 485
    if-eqz v3, :cond_26

    .line 486
    .line 487
    invoke-virtual {p1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    move-result-object v3

    .line 491
    check-cast v3, Ljava/util/Collection;

    .line 492
    .line 493
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 494
    .line 495
    .line 496
    move-result v3

    .line 497
    if-nez v3, :cond_26

    .line 498
    .line 499
    new-instance v3, LJa/b;

    .line 500
    .line 501
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 502
    .line 503
    .line 504
    move-result-object v5

    .line 505
    invoke-virtual {p1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v6

    .line 509
    check-cast v6, Ljava/util/List;

    .line 510
    .line 511
    invoke-direct {v3, v5, v1, v6}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 512
    .line 513
    .line 514
    iget-object v5, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->e:Lcom/apple/android/music/common/views/NonScrollableListView;

    .line 515
    .line 516
    if-eqz v5, :cond_25

    .line 517
    .line 518
    invoke-virtual {v5, v3}, Landroid/widget/AbsListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 519
    .line 520
    .line 521
    :cond_25
    iget-object v3, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->e:Lcom/apple/android/music/common/views/NonScrollableListView;

    .line 522
    .line 523
    if-eqz v3, :cond_26

    .line 524
    .line 525
    new-instance v5, Lcom/apple/android/music/settings/fragment/a;

    .line 526
    .line 527
    invoke-direct {v5, p1, p0}, Lcom/apple/android/music/settings/fragment/a;-><init>(Lkotlin/Pair;Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;)V

    .line 528
    .line 529
    .line 530
    invoke-virtual {v3, v5}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 531
    .line 532
    .line 533
    :cond_26
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 534
    .line 535
    if-eqz p1, :cond_27

    .line 536
    .line 537
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getCancelSubUIDetails()LK7/a;

    .line 538
    .line 539
    .line 540
    :cond_27
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 541
    .line 542
    if-eqz p1, :cond_28

    .line 543
    .line 544
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getCancelSubUIDetails()LK7/a;

    .line 545
    .line 546
    .line 547
    move-result-object p1

    .line 548
    goto :goto_e

    .line 549
    :cond_28
    move-object p1, v0

    .line 550
    :goto_e
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 551
    .line 552
    .line 553
    move-result-object v3

    .line 554
    if-eqz v3, :cond_29

    .line 555
    .line 556
    const v5, 0x7f0a0a65

    .line 557
    .line 558
    .line 559
    invoke-virtual {v3, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 560
    .line 561
    .line 562
    move-result-object v3

    .line 563
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 564
    .line 565
    goto :goto_f

    .line 566
    :cond_29
    move-object v3, v0

    .line 567
    :goto_f
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 568
    .line 569
    .line 570
    move-result-object v5

    .line 571
    if-eqz v5, :cond_2a

    .line 572
    .line 573
    const v6, 0x7f0a0a79

    .line 574
    .line 575
    .line 576
    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 577
    .line 578
    .line 579
    move-result-object v5

    .line 580
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 581
    .line 582
    goto :goto_10

    .line 583
    :cond_2a
    move-object v5, v0

    .line 584
    :goto_10
    if-eqz p1, :cond_2b

    .line 585
    .line 586
    iget-object v0, p1, LK7/a;->a:Ljava/lang/String;

    .line 587
    .line 588
    :cond_2b
    if-nez v0, :cond_30

    .line 589
    .line 590
    if-eqz v3, :cond_2c

    .line 591
    .line 592
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 593
    .line 594
    .line 595
    :cond_2c
    if-eqz v5, :cond_2d

    .line 596
    .line 597
    invoke-virtual {v5, v1}, Landroid/view/View;->setVisibility(I)V

    .line 598
    .line 599
    .line 600
    :cond_2d
    if-eqz v5, :cond_2e

    .line 601
    .line 602
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setLinksClickable(Z)V

    .line 603
    .line 604
    .line 605
    :cond_2e
    if-eqz p1, :cond_2f

    .line 606
    .line 607
    iget-object p1, p1, LK7/a;->b:Ljava/lang/String;

    .line 608
    .line 609
    if-eqz p1, :cond_2f

    .line 610
    .line 611
    if-eqz v5, :cond_2f

    .line 612
    .line 613
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 614
    .line 615
    invoke-static {p1, v1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 616
    .line 617
    .line 618
    move-result-object p1

    .line 619
    const-string v0, "null cannot be cast to non-null type android.text.Spannable"

    .line 620
    .line 621
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 622
    .line 623
    .line 624
    check-cast p1, Landroid/text/Spannable;

    .line 625
    .line 626
    invoke-virtual {v5, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 627
    .line 628
    .line 629
    :cond_2f
    if-eqz v5, :cond_34

    .line 630
    .line 631
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 632
    .line 633
    .line 634
    move-result-object p1

    .line 635
    invoke-virtual {v5, p1}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 636
    .line 637
    .line 638
    goto :goto_11

    .line 639
    :cond_30
    if-eqz v5, :cond_31

    .line 640
    .line 641
    invoke-virtual {v5, v4}, Landroid/view/View;->setVisibility(I)V

    .line 642
    .line 643
    .line 644
    :cond_31
    if-eqz v3, :cond_32

    .line 645
    .line 646
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 647
    .line 648
    .line 649
    :cond_32
    if-eqz v3, :cond_33

    .line 650
    .line 651
    iget-object p1, p1, LK7/a;->a:Ljava/lang/String;

    .line 652
    .line 653
    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 654
    .line 655
    .line 656
    :cond_33
    if-eqz v3, :cond_34

    .line 657
    .line 658
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/u;

    .line 659
    .line 660
    const/4 v0, 0x2

    .line 661
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/u;-><init>(Ljava/lang/Object;I)V

    .line 662
    .line 663
    .line 664
    invoke-virtual {v3, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 665
    .line 666
    .line 667
    :cond_34
    :goto_11
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 668
    .line 669
    .line 670
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 671
    .line 672
    return-object p0
.end method
