.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/c;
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
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/c;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/c;->b:Lcom/apple/android/music/common/BaseActivityFragment;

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
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/c;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/c;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Ljava/lang/Boolean;

    .line 11
    .line 12
    check-cast v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 13
    .line 14
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->h0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->h0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Lcom/google/android/material/appbar/AppBarLayout;->setVisibility(I)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isArtistDetailPage()Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-nez p0, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    const/16 p1, 0x8

    .line 41
    .line 42
    if-eqz p0, :cond_4

    .line 43
    .line 44
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->l0:Landroid/widget/LinearLayout;

    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-eqz p0, :cond_2

    .line 51
    .line 52
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->l0:Landroid/widget/LinearLayout;

    .line 53
    .line 54
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    :cond_2
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->k0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 58
    .line 59
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-eq p0, p1, :cond_3

    .line 64
    .line 65
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->k0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 66
    .line 67
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 68
    .line 69
    .line 70
    :cond_3
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 71
    .line 72
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    if-eq p0, p1, :cond_7

    .line 77
    .line 78
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 79
    .line 80
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->l0:Landroid/widget/LinearLayout;

    .line 85
    .line 86
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    if-eq p0, p1, :cond_5

    .line 91
    .line 92
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->l0:Landroid/widget/LinearLayout;

    .line 93
    .line 94
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 95
    .line 96
    .line 97
    :cond_5
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 98
    .line 99
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    if-eqz p0, :cond_6

    .line 104
    .line 105
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 106
    .line 107
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 108
    .line 109
    .line 110
    :cond_6
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->k0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 111
    .line 112
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    if-eqz p0, :cond_7

    .line 117
    .line 118
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->k0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 119
    .line 120
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 121
    .line 122
    .line 123
    :cond_7
    :goto_0
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 124
    .line 125
    iget-object p0, p0, Lq8/s8;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 126
    .line 127
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    const/4 p1, -0x2

    .line 132
    iput p1, p0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 133
    .line 134
    iget-object p1, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 135
    .line 136
    iget-object p1, p1, Lq8/s8;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 137
    .line 138
    invoke-virtual {p1, p0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 139
    .line 140
    .line 141
    :goto_1
    return-void

    .line 142
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 143
    .line 144
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 145
    .line 146
    const-string p0, "it"

    .line 147
    .line 148
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    iget-object p0, p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 152
    .line 153
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 157
    .line 158
    invoke-virtual {v2}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->isShown()Z

    .line 163
    .line 164
    .line 165
    move-result p0

    .line 166
    if-eqz p0, :cond_8

    .line 167
    .line 168
    invoke-virtual {v2}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 173
    .line 174
    .line 175
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;->a()Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    if-nez p0, :cond_9

    .line 180
    .line 181
    const/4 p0, -0x1

    .line 182
    goto :goto_2

    .line 183
    :cond_9
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$b;->a:[I

    .line 184
    .line 185
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 186
    .line 187
    .line 188
    move-result p0

    .line 189
    aget p0, p1, p0

    .line 190
    .line 191
    :goto_2
    const/4 p1, 0x0

    .line 192
    const v3, 0x7f1407a7

    .line 193
    .line 194
    .line 195
    packed-switch p0, :pswitch_data_1

    .line 196
    .line 197
    .line 198
    goto/16 :goto_3

    .line 199
    .line 200
    :pswitch_1
    new-instance p0, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 201
    .line 202
    invoke-direct {p0}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 203
    .line 204
    .line 205
    const v0, 0x7f140321

    .line 206
    .line 207
    .line 208
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 213
    .line 214
    const v0, 0x7f14031a

    .line 215
    .line 216
    .line 217
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 222
    .line 223
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 224
    .line 225
    invoke-virtual {v2, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    invoke-direct {v0, v1, p1}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 230
    .line 231
    .line 232
    filled-new-array {v0}, [Lcom/apple/android/music/commerce/fragments/b$d;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    invoke-static {p1}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 241
    .line 242
    invoke-virtual {v2, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->showCommonDialog(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 243
    .line 244
    .line 245
    goto/16 :goto_3

    .line 246
    .line 247
    :pswitch_2
    new-instance p0, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 248
    .line 249
    invoke-direct {p0}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 250
    .line 251
    .line 252
    const v0, 0x7f14031c

    .line 253
    .line 254
    .line 255
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 260
    .line 261
    const v0, 0x7f140315

    .line 262
    .line 263
    .line 264
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 269
    .line 270
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 271
    .line 272
    invoke-virtual {v2, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    invoke-direct {v0, v1, p1}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 277
    .line 278
    .line 279
    filled-new-array {v0}, [Lcom/apple/android/music/commerce/fragments/b$d;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    invoke-static {p1}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 284
    .line 285
    .line 286
    move-result-object p1

    .line 287
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 288
    .line 289
    invoke-virtual {v2, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->showCommonDialog(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 290
    .line 291
    .line 292
    goto/16 :goto_3

    .line 293
    .line 294
    :pswitch_3
    new-instance p0, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 295
    .line 296
    invoke-direct {p0}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 297
    .line 298
    .line 299
    const v0, 0x7f140322

    .line 300
    .line 301
    .line 302
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 307
    .line 308
    const v0, 0x7f14031b

    .line 309
    .line 310
    .line 311
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 316
    .line 317
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 318
    .line 319
    invoke-virtual {v2, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    invoke-direct {v0, v1, p1}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 324
    .line 325
    .line 326
    filled-new-array {v0}, [Lcom/apple/android/music/commerce/fragments/b$d;

    .line 327
    .line 328
    .line 329
    move-result-object p1

    .line 330
    invoke-static {p1}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 331
    .line 332
    .line 333
    move-result-object p1

    .line 334
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 335
    .line 336
    invoke-virtual {v2, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->showCommonDialog(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 337
    .line 338
    .line 339
    goto/16 :goto_3

    .line 340
    .line 341
    :pswitch_4
    new-instance p0, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 342
    .line 343
    invoke-direct {p0}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 344
    .line 345
    .line 346
    const v0, 0x7f14031e

    .line 347
    .line 348
    .line 349
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 354
    .line 355
    const v0, 0x7f140317

    .line 356
    .line 357
    .line 358
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 363
    .line 364
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 365
    .line 366
    invoke-virtual {v2, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    invoke-direct {v0, v1, p1}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 371
    .line 372
    .line 373
    filled-new-array {v0}, [Lcom/apple/android/music/commerce/fragments/b$d;

    .line 374
    .line 375
    .line 376
    move-result-object p1

    .line 377
    invoke-static {p1}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 378
    .line 379
    .line 380
    move-result-object p1

    .line 381
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 382
    .line 383
    invoke-virtual {v2, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->showCommonDialog(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 384
    .line 385
    .line 386
    goto/16 :goto_3

    .line 387
    .line 388
    :pswitch_5
    new-instance p0, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 389
    .line 390
    invoke-direct {p0}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 391
    .line 392
    .line 393
    const v0, 0x7f14031f

    .line 394
    .line 395
    .line 396
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 401
    .line 402
    const v0, 0x7f140318

    .line 403
    .line 404
    .line 405
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 410
    .line 411
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 412
    .line 413
    invoke-virtual {v2, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v1

    .line 417
    invoke-direct {v0, v1, p1}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 418
    .line 419
    .line 420
    filled-new-array {v0}, [Lcom/apple/android/music/commerce/fragments/b$d;

    .line 421
    .line 422
    .line 423
    move-result-object p1

    .line 424
    invoke-static {p1}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 425
    .line 426
    .line 427
    move-result-object p1

    .line 428
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 429
    .line 430
    invoke-virtual {v2, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->showCommonDialog(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 431
    .line 432
    .line 433
    goto/16 :goto_3

    .line 434
    .line 435
    :pswitch_6
    new-instance p0, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 436
    .line 437
    invoke-direct {p0}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 438
    .line 439
    .line 440
    const v0, 0x7f140320

    .line 441
    .line 442
    .line 443
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 448
    .line 449
    const v0, 0x7f140319

    .line 450
    .line 451
    .line 452
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v0

    .line 456
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 457
    .line 458
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 459
    .line 460
    invoke-virtual {v2, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v1

    .line 464
    invoke-direct {v0, v1, p1}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 465
    .line 466
    .line 467
    filled-new-array {v0}, [Lcom/apple/android/music/commerce/fragments/b$d;

    .line 468
    .line 469
    .line 470
    move-result-object p1

    .line 471
    invoke-static {p1}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 472
    .line 473
    .line 474
    move-result-object p1

    .line 475
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 476
    .line 477
    invoke-virtual {v2, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->showCommonDialog(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 478
    .line 479
    .line 480
    goto/16 :goto_3

    .line 481
    .line 482
    :pswitch_7
    invoke-virtual {v2, v0}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 483
    .line 484
    .line 485
    goto/16 :goto_3

    .line 486
    .line 487
    :pswitch_8
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isAdded()Z

    .line 488
    .line 489
    .line 490
    move-result p0

    .line 491
    if-eqz p0, :cond_c

    .line 492
    .line 493
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 494
    .line 495
    .line 496
    move-result-object p0

    .line 497
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 498
    .line 499
    .line 500
    goto :goto_3

    .line 501
    :pswitch_9
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->showUpsell()V

    .line 502
    .line 503
    .line 504
    goto :goto_3

    .line 505
    :pswitch_a
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 506
    .line 507
    .line 508
    move-result-object p0

    .line 509
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 510
    .line 511
    .line 512
    goto :goto_3

    .line 513
    :pswitch_b
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 514
    .line 515
    .line 516
    move-result-object p0

    .line 517
    instance-of p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 518
    .line 519
    if-eqz p0, :cond_c

    .line 520
    .line 521
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 522
    .line 523
    .line 524
    move-result-object p0

    .line 525
    const-string v4, "null cannot be cast to non-null type com.apple.android.music.common.activity.BaseActivity"

    .line 526
    .line 527
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 531
    .line 532
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 533
    .line 534
    .line 535
    move-result-object p0

    .line 536
    const-string v4, "b"

    .line 537
    .line 538
    invoke-virtual {p0, v4}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 539
    .line 540
    .line 541
    move-result-object p0

    .line 542
    instance-of v4, p0, Lcom/apple/android/music/commerce/fragments/b;

    .line 543
    .line 544
    if-eqz v4, :cond_a

    .line 545
    .line 546
    move-object p1, p0

    .line 547
    check-cast p1, Lcom/apple/android/music/commerce/fragments/b;

    .line 548
    .line 549
    :cond_a
    if-eqz p1, :cond_b

    .line 550
    .line 551
    invoke-virtual {p1}, Landroidx/fragment/app/DialogFragment;->dismissAllowingStateLoss()V

    .line 552
    .line 553
    .line 554
    :cond_b
    new-instance p0, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 555
    .line 556
    invoke-direct {p0}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 557
    .line 558
    .line 559
    const p1, 0x7f1407bb

    .line 560
    .line 561
    .line 562
    invoke-virtual {v2, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 563
    .line 564
    .line 565
    move-result-object p1

    .line 566
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 567
    .line 568
    const p1, 0x7f140793

    .line 569
    .line 570
    .line 571
    invoke-virtual {v2, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object p1

    .line 575
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 576
    .line 577
    iput-boolean v1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 578
    .line 579
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 580
    .line 581
    invoke-virtual {v2, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 582
    .line 583
    .line 584
    move-result-object v1

    .line 585
    new-instance v3, La7/h;

    .line 586
    .line 587
    invoke-direct {v3, v2, v0}, La7/h;-><init>(Landroidx/fragment/app/o;I)V

    .line 588
    .line 589
    .line 590
    invoke-direct {p1, v1, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 591
    .line 592
    .line 593
    filled-new-array {p1}, [Lcom/apple/android/music/commerce/fragments/b$d;

    .line 594
    .line 595
    .line 596
    move-result-object p1

    .line 597
    invoke-static {p1}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 598
    .line 599
    .line 600
    move-result-object p1

    .line 601
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 602
    .line 603
    invoke-virtual {v2, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->showCommonDialog(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 604
    .line 605
    .line 606
    :cond_c
    :goto_3
    return-void

    .line 607
    :pswitch_c
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;

    .line 608
    .line 609
    check-cast p1, Ljava/util/List;

    .line 610
    .line 611
    invoke-static {v2, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->v1(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Ljava/util/List;)V

    .line 612
    .line 613
    .line 614
    return-void

    .line 615
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_0
    .end packed-switch

    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    :pswitch_data_1
    .packed-switch 0x1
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
    .end packed-switch
.end method
