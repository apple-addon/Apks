.class public final synthetic LO/g1;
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
    iput p2, p0, LO/g1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LO/g1;->b:Ljava/lang/Object;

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
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LO/g1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LO/g1;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, LV0/M;

    .line 11
    .line 12
    check-cast v2, LI/C0$d;

    .line 13
    .line 14
    iget-object p0, v2, LI/C0$d;->h:Lz0/C0;

    .line 15
    .line 16
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Ljava/lang/Number;

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    invoke-interface {p1, p0}, LV0/M;->r(F)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_0
    check-cast v2, Lcom/apple/mediaservices/amskit/webcontainers/IView;

    .line 33
    .line 34
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 35
    .line 36
    invoke-static {v2, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->g(Lcom/apple/mediaservices/amskit/webcontainers/IView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :pswitch_1
    check-cast p1, Lkotlin/Pair;

    .line 46
    .line 47
    invoke-virtual {p1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Landroid/content/Intent;

    .line 52
    .line 53
    invoke-virtual {p1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Ljava/lang/Number;

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    check-cast v2, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 64
    .line 65
    const/16 v0, 0x20

    .line 66
    .line 67
    if-ne p1, v0, :cond_5

    .line 68
    .line 69
    invoke-virtual {p0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    :try_start_0
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 74
    .line 75
    .line 76
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    goto :goto_0

    .line 78
    :catchall_0
    move-exception v0

    .line 79
    move-object p0, v0

    .line 80
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    :goto_0
    instance-of p1, p0, Lai/q$a;

    .line 85
    .line 86
    if-eqz p1, :cond_0

    .line 87
    .line 88
    move-object p0, v1

    .line 89
    :cond_0
    move-object v3, p0

    .line 90
    check-cast v3, LO4/w;

    .line 91
    .line 92
    const/4 p0, 0x0

    .line 93
    if-eqz v3, :cond_1

    .line 94
    .line 95
    invoke-virtual {v2, p0}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 96
    .line 97
    .line 98
    const v4, 0x7f0a09c0

    .line 99
    .line 100
    .line 101
    const/16 v8, 0xc

    .line 102
    .line 103
    const/4 v6, 0x0

    .line 104
    const/4 v7, 0x0

    .line 105
    invoke-static/range {v3 .. v8}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_1
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    if-nez p1, :cond_2

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_2
    invoke-virtual {p1}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_3

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_3
    invoke-virtual {v2, p0}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 128
    .line 129
    .line 130
    const v0, 0x7f0a0747

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    if-nez v0, :cond_4

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_4
    new-instance v2, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 141
    .line 142
    invoke-direct {v2}, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;-><init>()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v2, v5}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    .line 154
    .line 155
    new-instance v3, Landroidx/fragment/app/a;

    .line 156
    .line 157
    invoke-direct {v3, p1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    invoke-virtual {v3, p1, v2, v1}, Landroidx/fragment/app/S;->e(ILandroidx/fragment/app/o;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    const-string p1, "DetailFragment"

    .line 168
    .line 169
    invoke-virtual {v3, p1}, Landroidx/fragment/app/S;->c(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v3, p0}, Landroidx/fragment/app/a;->h(Z)I

    .line 173
    .line 174
    .line 175
    goto :goto_1

    .line 176
    :cond_5
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    instance-of v3, v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 181
    .line 182
    if-eqz v3, :cond_6

    .line 183
    .line 184
    move-object v1, v0

    .line 185
    check-cast v1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 186
    .line 187
    :cond_6
    if-eqz v1, :cond_7

    .line 188
    .line 189
    invoke-virtual {v1, p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->s0(Landroid/content/Intent;I)V

    .line 190
    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_7
    invoke-virtual {v2, p0}, Lcom/apple/android/music/commerce/fragments/F;->startActivity(Landroid/content/Intent;)V

    .line 194
    .line 195
    .line 196
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 197
    .line 198
    return-object p0

    .line 199
    :pswitch_2
    check-cast p1, Ljava/lang/Boolean;

    .line 200
    .line 201
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 202
    .line 203
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result p0

    .line 207
    if-eqz p0, :cond_8

    .line 208
    .line 209
    check-cast v2, Lcom/apple/android/music/common/MainContentActivity;

    .line 210
    .line 211
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->Z()V

    .line 212
    .line 213
    .line 214
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 215
    .line 216
    return-object p0

    .line 217
    :pswitch_3
    check-cast v2, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 218
    .line 219
    check-cast p1, Ljava/lang/Boolean;

    .line 220
    .line 221
    invoke-static {v2, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->n1(Lcom/apple/android/music/common/BaseActivityFragment;Ljava/lang/Boolean;)Lkotlin/Unit;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    return-object p0

    .line 226
    :pswitch_4
    check-cast p1, Lm1/A;

    .line 227
    .line 228
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 229
    .line 230
    if-eqz p1, :cond_9

    .line 231
    .line 232
    invoke-static {p1}, LGj/a;->m(Lm1/A;)Lm1/A;

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    invoke-interface {p0, p1, v0}, Lm1/A;->N(Lm1/A;Z)LU0/d;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    :cond_9
    check-cast v2, Loi/l;

    .line 241
    .line 242
    invoke-interface {v2, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 246
    .line 247
    return-object p0

    .line 248
    :pswitch_5
    check-cast p1, Ljava/lang/Integer;

    .line 249
    .line 250
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 251
    .line 252
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->c:Landroid/view/View;

    .line 253
    .line 254
    if-eqz p0, :cond_b

    .line 255
    .line 256
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    if-eqz v0, :cond_a

    .line 261
    .line 262
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 263
    .line 264
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 265
    .line 266
    .line 267
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 268
    .line 269
    .line 270
    move-result p1

    .line 271
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    invoke-static {v1}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    add-int/2addr v1, p1

    .line 280
    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 281
    .line 282
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 283
    .line 284
    .line 285
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 286
    .line 287
    return-object p0

    .line 288
    :cond_a
    new-instance p0, Ljava/lang/NullPointerException;

    .line 289
    .line 290
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    .line 291
    .line 292
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    throw p0

    .line 296
    :cond_b
    const-string p0, "collaborationToolbarTooltipViewLayout"

    .line 297
    .line 298
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    throw v1

    .line 302
    :pswitch_6
    check-cast p1, Ljava/lang/Integer;

    .line 303
    .line 304
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 305
    .line 306
    .line 307
    move-result p0

    .line 308
    check-cast v2, Lz0/r0;

    .line 309
    .line 310
    invoke-interface {v2, p0}, Lz0/r0;->f(I)V

    .line 311
    .line 312
    .line 313
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 314
    .line 315
    return-object p0

    .line 316
    :pswitch_7
    check-cast p1, Lr9/g;

    .line 317
    .line 318
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorDetailsFragment;

    .line 322
    .line 323
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorDetailsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 324
    .line 325
    .line 326
    move-result-object p0

    .line 327
    new-instance p1, Landroid/os/Bundle;

    .line 328
    .line 329
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 330
    .line 331
    .line 332
    const-string v1, "leaveCollab"

    .line 333
    .line 334
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->setResultBundle(Landroid/os/Bundle;)V

    .line 338
    .line 339
    .line 340
    invoke-static {v2}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 341
    .line 342
    .line 343
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 344
    .line 345
    return-object p0

    .line 346
    :pswitch_8
    check-cast p1, LU0/c;

    .line 347
    .line 348
    check-cast v2, LO/m1;

    .line 349
    .line 350
    iget-object p0, v2, LO/m1;->k:LO/O0;

    .line 351
    .line 352
    iget-wide v0, p1, LU0/c;->a:J

    .line 353
    .line 354
    iget p1, v2, LO/m1;->j:I

    .line 355
    .line 356
    invoke-virtual {v2, p0, v0, v1, p1}, LO/m1;->c(LO/O0;JI)J

    .line 357
    .line 358
    .line 359
    move-result-wide p0

    .line 360
    new-instance v0, LU0/c;

    .line 361
    .line 362
    invoke-direct {v0, p0, p1}, LU0/c;-><init>(J)V

    .line 363
    .line 364
    .line 365
    return-object v0

    .line 366
    nop

    .line 367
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
