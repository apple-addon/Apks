.class public final synthetic LF7/r;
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
    iput p2, p0, LF7/r;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LF7/r;->b:Ljava/lang/Object;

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
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, -0x1

    .line 4
    iget-object v3, p0, LF7/r;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LF7/r;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, LU0/c;

    .line 12
    .line 13
    check-cast v3, Lm0/q;

    .line 14
    .line 15
    iget-object p0, v3, Lm0/q;->t:Lz0/C0;

    .line 16
    .line 17
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Lm0/L;

    .line 22
    .line 23
    sget-object p1, Lm0/L;->Cursor:Lm0/L;

    .line 24
    .line 25
    if-ne p0, p1, :cond_0

    .line 26
    .line 27
    sget-object p1, Lm0/L;->None:Lm0/L;

    .line 28
    .line 29
    :cond_0
    invoke-virtual {v3, p1}, Lm0/q;->w(Lm0/L;)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_0
    check-cast v3, LNj/s;

    .line 36
    .line 37
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;

    .line 38
    .line 39
    invoke-static {v3, p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthenticationKt;->a(LNj/s;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :pswitch_1
    check-cast p1, Ljava/lang/Integer;

    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    sget p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 50
    .line 51
    sget-object p0, Lja/c;->a:Lja/c;

    .line 52
    .line 53
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    sget-object v0, Lja/c;->v:LO2/e$a;

    .line 61
    .line 62
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    check-cast v3, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 66
    .line 67
    invoke-static {v3}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    const p0, 0x7f140942

    .line 72
    .line 73
    .line 74
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    new-instance v5, Lkotlin/Pair;

    .line 79
    .line 80
    const-string v0, "title"

    .line 81
    .line 82
    invoke-direct {v5, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    new-instance v6, Lkotlin/Pair;

    .line 90
    .line 91
    const-string v0, "default_value"

    .line 92
    .line 93
    invoke-direct {v6, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    new-instance v7, Lkotlin/Pair;

    .line 97
    .line 98
    const-string p0, "selected_value"

    .line 99
    .line 100
    invoke-direct {v7, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    new-instance v8, Lkotlin/Pair;

    .line 104
    .line 105
    const-string p0, "preference_key"

    .line 106
    .line 107
    const-string p1, "key_light_dark_theme"

    .line 108
    .line 109
    invoke-direct {v8, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v3}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getThemeOptions()[LSa/Q;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    new-instance v9, Lkotlin/Pair;

    .line 121
    .line 122
    const-string p1, "entries"

    .line 123
    .line 124
    invoke-direct {v9, p1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    const p0, 0x7f140944

    .line 128
    .line 129
    .line 130
    invoke-virtual {v3, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    new-instance v10, Lkotlin/Pair;

    .line 135
    .line 136
    const-string p1, "preference_description"

    .line 137
    .line 138
    invoke-direct {v10, p1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    filled-new-array/range {v5 .. v10}, [Lkotlin/Pair;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-static {p0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 146
    .line 147
    .line 148
    move-result-object v6

    .line 149
    iget-object v7, v3, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->d:LO4/L;

    .line 150
    .line 151
    const/4 v8, 0x0

    .line 152
    const v5, 0x7f0a09bd

    .line 153
    .line 154
    .line 155
    const/16 v9, 0x8

    .line 156
    .line 157
    invoke-static/range {v4 .. v9}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 158
    .line 159
    .line 160
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 161
    .line 162
    return-object p0

    .line 163
    :pswitch_2
    check-cast p1, Ljava/lang/Boolean;

    .line 164
    .line 165
    check-cast v3, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 166
    .line 167
    iget-object p0, v3, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 168
    .line 169
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 170
    .line 171
    .line 172
    invoke-static {v3}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 173
    .line 174
    .line 175
    invoke-static {v3}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    new-instance p1, Lcom/apple/android/music/settings/fragment/b;

    .line 180
    .line 181
    invoke-direct {p1, v3, v1}, Lcom/apple/android/music/settings/fragment/b;-><init>(Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;Lkotlin/coroutines/Continuation;)V

    .line 182
    .line 183
    .line 184
    const/4 v0, 0x3

    .line 185
    invoke-static {p0, v1, v1, p1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 186
    .line 187
    .line 188
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 189
    .line 190
    return-object p0

    .line 191
    :pswitch_3
    check-cast v3, Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 192
    .line 193
    check-cast p1, Lai/u;

    .line 194
    .line 195
    invoke-static {v3, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->l(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lai/u;)Lkotlin/Unit;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    return-object p0

    .line 200
    :pswitch_4
    check-cast p1, Lw6/c;

    .line 201
    .line 202
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 203
    .line 204
    if-eqz p1, :cond_1

    .line 205
    .line 206
    iget-object v1, p1, Lw6/c;->a:Lw6/c$a;

    .line 207
    .line 208
    :cond_1
    sget-object p0, Lw6/c$a;->REVISION_NUMBER_UPDATE:Lw6/c$a;

    .line 209
    .line 210
    if-ne v1, p0, :cond_2

    .line 211
    .line 212
    instance-of p0, p1, Lw6/a;

    .line 213
    .line 214
    if-eqz p0, :cond_2

    .line 215
    .line 216
    check-cast p1, Lw6/a;

    .line 217
    .line 218
    iget-wide v1, p1, Lw6/a;->b:J

    .line 219
    .line 220
    iget-wide p0, p1, Lw6/a;->c:J

    .line 221
    .line 222
    cmp-long p0, p0, v1

    .line 223
    .line 224
    if-lez p0, :cond_2

    .line 225
    .line 226
    check-cast v3, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 227
    .line 228
    invoke-interface {v3, v0}, Lcom/apple/android/music/library2/J;->l(Z)V

    .line 229
    .line 230
    .line 231
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 232
    .line 233
    return-object p0

    .line 234
    :pswitch_5
    check-cast p1, Ljava/lang/String;

    .line 235
    .line 236
    check-cast v3, Lcom/apple/android/music/common/views/EmojiKeyboard;

    .line 237
    .line 238
    invoke-virtual {v3}, Lcom/apple/android/music/common/views/EmojiKeyboard;->d1()Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->saveEmojiAsRecentlyUsed(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    new-instance p0, Landroid/os/Bundle;

    .line 249
    .line 250
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 251
    .line 252
    .line 253
    const-string v0, "emoji"

    .line 254
    .line 255
    invoke-virtual {p0, v0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 259
    .line 260
    const-string p1, "result_emojikeyboard"

    .line 261
    .line 262
    invoke-static {p0, v3, p1}, Lk8/V;->d(Landroid/os/Bundle;Landroidx/fragment/app/o;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    invoke-static {v3}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 266
    .line 267
    .line 268
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 269
    .line 270
    return-object p0

    .line 271
    :pswitch_6
    check-cast v3, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 272
    .line 273
    check-cast p1, Ljava/lang/Boolean;

    .line 274
    .line 275
    invoke-static {v3, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->m1(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Boolean;)Lkotlin/Unit;

    .line 276
    .line 277
    .line 278
    move-result-object p0

    .line 279
    return-object p0

    .line 280
    :pswitch_7
    check-cast p1, Ljava/lang/String;

    .line 281
    .line 282
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 283
    .line 284
    const-string p0, "newVal"

    .line 285
    .line 286
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    check-cast v3, Loi/l;

    .line 290
    .line 291
    invoke-interface {v3, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 295
    .line 296
    return-object p0

    .line 297
    :pswitch_8
    check-cast p1, Lr9/h;

    .line 298
    .line 299
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorDetailsFragment;

    .line 303
    .line 304
    invoke-static {v3}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 305
    .line 306
    .line 307
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 308
    .line 309
    return-object p0

    .line 310
    :pswitch_9
    check-cast v3, LW/r0;

    .line 311
    .line 312
    iget-object p0, v3, LW/r0;->L:Lvi/m;

    .line 313
    .line 314
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object p0

    .line 318
    check-cast p0, LW/L;

    .line 319
    .line 320
    invoke-interface {p0}, LW/L;->getItemCount()I

    .line 321
    .line 322
    .line 323
    move-result v1

    .line 324
    :goto_0
    if-ge v0, v1, :cond_4

    .line 325
    .line 326
    invoke-interface {p0, v0}, LW/L;->f(I)Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v3

    .line 330
    invoke-virtual {v3, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 331
    .line 332
    .line 333
    move-result v3

    .line 334
    if-eqz v3, :cond_3

    .line 335
    .line 336
    move v2, v0

    .line 337
    goto :goto_1

    .line 338
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 339
    .line 340
    goto :goto_0

    .line 341
    :cond_4
    :goto_1
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 342
    .line 343
    .line 344
    move-result-object p0

    .line 345
    return-object p0

    .line 346
    :pswitch_a
    check-cast p1, Lyb/b;

    .line 347
    .line 348
    const-string p0, "currentButton"

    .line 349
    .line 350
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    check-cast v3, Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 354
    .line 355
    invoke-virtual {v3, p1}, Lcom/apple/android/music/account/DialogConnectorViewModel;->continueStandardDialog(Lyb/b;)V

    .line 356
    .line 357
    .line 358
    sget-object p0, Lcom/apple/android/music/utils/W;->a:LPj/c;

    .line 359
    .line 360
    sget-object p0, Lcom/apple/android/music/utils/M;->a:Lcom/apple/android/music/utils/M;

    .line 361
    .line 362
    invoke-static {p0}, Lcom/apple/android/music/utils/W;->a(Lcom/apple/android/music/utils/V;)V

    .line 363
    .line 364
    .line 365
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 366
    .line 367
    return-object p0

    .line 368
    :pswitch_b
    check-cast p1, Ljava/lang/Boolean;

    .line 369
    .line 370
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 371
    .line 372
    .line 373
    move-result p0

    .line 374
    check-cast v3, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 375
    .line 376
    invoke-static {v3, p0}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->a(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;

    .line 377
    .line 378
    .line 379
    move-result-object p0

    .line 380
    return-object p0

    .line 381
    :pswitch_c
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 382
    .line 383
    check-cast v3, LF7/x;

    .line 384
    .line 385
    iget-object p0, v3, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 386
    .line 387
    invoke-interface {p0}, LF7/q;->currentContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 388
    .line 389
    .line 390
    move-result-object p0

    .line 391
    if-eqz p0, :cond_5

    .line 392
    .line 393
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

    .line 394
    .line 395
    .line 396
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 397
    .line 398
    return-object p0

    .line 399
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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
