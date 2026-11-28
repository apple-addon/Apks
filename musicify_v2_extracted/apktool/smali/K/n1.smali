.class public final synthetic LK/n1;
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
    iput p2, p0, LK/n1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK/n1;->b:Ljava/lang/Object;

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
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LK/n1;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LK/n1;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, LU0/c;

    .line 10
    .line 11
    check-cast v1, Lw0/M4;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Lw0/M4;->b(F)V

    .line 14
    .line 15
    .line 16
    iget-object p0, v1, Lw0/M4;->o:LAa/f;

    .line 17
    .line 18
    invoke-virtual {p0}, LAa/f;->invoke()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_0
    check-cast p1, LX0/c;

    .line 25
    .line 26
    const-string p0, "$this$drawWithContent"

    .line 27
    .line 28
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p1}, LX0/e;->E1()LX0/a$b;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, LX0/a$b;->a()LV0/x;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    new-instance v2, LU0/d;

    .line 40
    .line 41
    invoke-interface {p1}, LX0/e;->c()J

    .line 42
    .line 43
    .line 44
    move-result-wide v3

    .line 45
    const/16 v5, 0x20

    .line 46
    .line 47
    shr-long/2addr v3, v5

    .line 48
    long-to-int v3, v3

    .line 49
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    invoke-interface {p1}, LX0/e;->c()J

    .line 54
    .line 55
    .line 56
    move-result-wide v4

    .line 57
    const-wide v6, 0xffffffffL

    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    and-long/2addr v4, v6

    .line 63
    long-to-int v4, v4

    .line 64
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    invoke-direct {v2, v0, v0, v3, v4}, LU0/d;-><init>(FFFF)V

    .line 69
    .line 70
    .line 71
    check-cast v1, LV0/W;

    .line 72
    .line 73
    invoke-interface {p0, v2, v1}, LV0/x;->n(LU0/d;LV0/W;)V

    .line 74
    .line 75
    .line 76
    invoke-interface {p1}, LX0/c;->Z1()V

    .line 77
    .line 78
    .line 79
    invoke-interface {p0}, LV0/x;->g()V

    .line 80
    .line 81
    .line 82
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    return-object p0

    .line 85
    :pswitch_1
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 86
    .line 87
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 88
    .line 89
    invoke-static {v1, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->c(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Z

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    return-object p0

    .line 98
    :pswitch_2
    check-cast v1, Loi/l;

    .line 99
    .line 100
    check-cast p1, Ljava/lang/String;

    .line 101
    .line 102
    invoke-static {p1, v1}, Lcom/apple/mediaservices/amsuikit/pageview/controls/PhoneNumberFieldKt;->b(Ljava/lang/String;Loi/l;)Lkotlin/Unit;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    return-object p0

    .line 107
    :pswitch_3
    check-cast p1, Ljava/lang/Integer;

    .line 108
    .line 109
    check-cast v1, Landroid/view/View;

    .line 110
    .line 111
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    if-eqz p0, :cond_0

    .line 116
    .line 117
    check-cast p0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 118
    .line 119
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    iput p1, p0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 124
    .line 125
    invoke-virtual {v1, p0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 126
    .line 127
    .line 128
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    return-object p0

    .line 131
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 132
    .line 133
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    .line 134
    .line 135
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    throw p0

    .line 139
    :pswitch_4
    check-cast p1, Lcom/apple/android/music/common/actionsheet/v;

    .line 140
    .line 141
    sget-object p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    .line 142
    .line 143
    iget-object p0, p1, Lcom/apple/android/music/common/actionsheet/v;->U:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 144
    .line 145
    new-instance v0, Lcom/apple/android/music/common/actionsheet/lyrics/g;

    .line 146
    .line 147
    check-cast v1, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 148
    .line 149
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/common/actionsheet/lyrics/g;-><init>(Lcom/apple/android/music/common/actionsheet/v;Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->x(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    if-eqz p0, :cond_3

    .line 160
    .line 161
    invoke-virtual {p0}, Landroid/view/View;->isLaidOut()Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-eqz v0, :cond_2

    .line 166
    .line 167
    invoke-virtual {p0}, Landroid/view/View;->isLayoutRequested()Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-nez v0, :cond_2

    .line 172
    .line 173
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    if-eqz p0, :cond_1

    .line 178
    .line 179
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    const v1, 0x7f060032

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0, v1}, Landroid/content/Context;->getColor(I)I

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    invoke-virtual {p0, v0}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 191
    .line 192
    .line 193
    :cond_1
    iget-object p0, p1, Lcom/apple/android/music/common/actionsheet/v;->U:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 194
    .line 195
    const/4 p1, 0x3

    .line 196
    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(I)V

    .line 197
    .line 198
    .line 199
    goto :goto_0

    .line 200
    :cond_2
    new-instance v0, Lcom/apple/android/music/common/actionsheet/lyrics/h;

    .line 201
    .line 202
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/common/actionsheet/lyrics/h;-><init>(Lcom/apple/android/music/common/actionsheet/v;Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p0, v0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 206
    .line 207
    .line 208
    :cond_3
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 209
    .line 210
    return-object p0

    .line 211
    :pswitch_5
    check-cast p1, Landroid/net/Uri;

    .line 212
    .line 213
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 214
    .line 215
    const-string p0, "uri"

    .line 216
    .line 217
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 221
    .line 222
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->updatePlaylistWithCroppedImage(Landroid/net/Uri;)V

    .line 227
    .line 228
    .line 229
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 230
    .line 231
    return-object p0

    .line 232
    :pswitch_6
    check-cast p1, Ljava/lang/Integer;

    .line 233
    .line 234
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 235
    .line 236
    .line 237
    move-result p0

    .line 238
    check-cast v1, LV/S;

    .line 239
    .line 240
    invoke-virtual {v1, p0}, LV/S;->c(I)I

    .line 241
    .line 242
    .line 243
    move-result p0

    .line 244
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 245
    .line 246
    .line 247
    move-result-object p0

    .line 248
    return-object p0

    .line 249
    :pswitch_7
    check-cast p1, Ljava/lang/Integer;

    .line 250
    .line 251
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 252
    .line 253
    .line 254
    move-result p0

    .line 255
    check-cast v1, Lcom/apple/android/music/settings2/model/b$a;

    .line 256
    .line 257
    iget-object p1, v1, Lcom/apple/android/music/settings2/model/b$a;->a:Ljava/lang/String;

    .line 258
    .line 259
    iget-object v0, v1, Lcom/apple/android/music/settings2/model/b$a;->c:Ljava/util/List;

    .line 260
    .line 261
    invoke-interface {v0, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    check-cast v0, Lcom/apple/android/music/settings2/model/b$b;

    .line 266
    .line 267
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/model/b;->a()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    new-instance v1, Ljava/lang/StringBuilder;

    .line 272
    .line 273
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    const-string p1, "_"

    .line 280
    .line 281
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 282
    .line 283
    .line 284
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object p0

    .line 297
    return-object p0

    .line 298
    :pswitch_8
    check-cast p1, Ljava/lang/Float;

    .line 299
    .line 300
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 301
    .line 302
    .line 303
    move-result p0

    .line 304
    check-cast v1, LK/p1;

    .line 305
    .line 306
    iget-object p1, v1, LK/p1;->a:Lz0/A0;

    .line 307
    .line 308
    invoke-virtual {p1}, Lz0/q1;->p()I

    .line 309
    .line 310
    .line 311
    move-result p1

    .line 312
    int-to-float p1, p1

    .line 313
    add-float/2addr p1, p0

    .line 314
    iget v2, v1, LK/p1;->f:F

    .line 315
    .line 316
    add-float/2addr p1, v2

    .line 317
    iget-object v2, v1, LK/p1;->e:Lz0/A0;

    .line 318
    .line 319
    invoke-virtual {v2}, Lz0/q1;->p()I

    .line 320
    .line 321
    .line 322
    move-result v2

    .line 323
    int-to-float v2, v2

    .line 324
    invoke-static {p1, v0, v2}, Lui/j;->g(FFF)F

    .line 325
    .line 326
    .line 327
    move-result v0

    .line 328
    cmpg-float p1, p1, v0

    .line 329
    .line 330
    if-nez p1, :cond_4

    .line 331
    .line 332
    const/4 p1, 0x1

    .line 333
    goto :goto_1

    .line 334
    :cond_4
    const/4 p1, 0x0

    .line 335
    :goto_1
    iget-object v2, v1, LK/p1;->a:Lz0/A0;

    .line 336
    .line 337
    invoke-virtual {v2}, Lz0/q1;->p()I

    .line 338
    .line 339
    .line 340
    move-result v3

    .line 341
    int-to-float v3, v3

    .line 342
    sub-float/2addr v0, v3

    .line 343
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 344
    .line 345
    .line 346
    move-result v3

    .line 347
    invoke-virtual {v2}, Lz0/q1;->p()I

    .line 348
    .line 349
    .line 350
    move-result v4

    .line 351
    add-int/2addr v4, v3

    .line 352
    invoke-virtual {v2, v4}, Lz0/q1;->f(I)V

    .line 353
    .line 354
    .line 355
    int-to-float v2, v3

    .line 356
    sub-float v2, v0, v2

    .line 357
    .line 358
    iput v2, v1, LK/p1;->f:F

    .line 359
    .line 360
    if-nez p1, :cond_5

    .line 361
    .line 362
    move p0, v0

    .line 363
    :cond_5
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 364
    .line 365
    .line 366
    move-result-object p0

    .line 367
    return-object p0

    .line 368
    nop

    .line 369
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
