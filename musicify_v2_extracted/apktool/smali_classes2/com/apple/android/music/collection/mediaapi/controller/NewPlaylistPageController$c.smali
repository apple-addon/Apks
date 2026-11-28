.class public final Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;
.super Landroidx/recyclerview/widget/v;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/v<",
        "Ln7/a$a;",
        "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$b;",
        ">;"
    }
.end annotation


# instance fields
.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public f:Ln7/a$d;

.field public g:[Ljava/lang/String;

.field public final synthetic h:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Ljava/util/List;Ln7/a$d;[Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ln7/a$d;",
            "[",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "colors"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "initState"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;->h:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 12
    .line 13
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$a;

    .line 14
    .line 15
    invoke-direct {p1}, Landroidx/recyclerview/widget/m$e;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/v;-><init>(Landroidx/recyclerview/widget/m$e;)V

    .line 19
    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;->e:Ljava/util/List;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;->f:Ln7/a$d;

    .line 24
    .line 25
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;->g:[Ljava/lang/String;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final f(I)I
    .locals 0

    .line 1
    const p0, 0x7f0d01e7

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 8

    .line 1
    check-cast p1, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$b;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/recyclerview/widget/v;->d:Landroidx/recyclerview/widget/e;

    .line 4
    .line 5
    iget-object v0, v0, Landroidx/recyclerview/widget/e;->f:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;->h:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 12
    .line 13
    if-lt p2, v0, :cond_0

    .line 14
    .line 15
    invoke-static {v1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$isPlaylistCollaborator$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto/16 :goto_8

    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/v;->w(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string v0, "getItem(...)"

    .line 28
    .line 29
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    check-cast p0, Ln7/a$a;

    .line 33
    .line 34
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Ln7/a$a;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Ln7/a$a;->i:Ljava/util/List;

    .line 41
    .line 42
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    iget-object v2, p1, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$b;->u:Lq8/E2;

    .line 46
    .line 47
    iget-object v3, v2, Lq8/E2;->b0:Landroidx/compose/ui/platform/ComposeView;

    .line 48
    .line 49
    const-string v4, "composeView"

    .line 50
    .line 51
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object v4, p0, Ln7/a$a;->h:Lp1/a;

    .line 55
    .line 56
    const/16 v5, 0x8

    .line 57
    .line 58
    const/4 v6, 0x0

    .line 59
    if-eqz v4, :cond_1

    .line 60
    .line 61
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/controller/c;

    .line 62
    .line 63
    invoke-direct {p1, p0}, Lcom/apple/android/music/collection/mediaapi/controller/c;-><init>(Ln7/a$a;)V

    .line 64
    .line 65
    .line 66
    new-instance v0, LH0/h;

    .line 67
    .line 68
    const v4, -0x46726d6a

    .line 69
    .line 70
    .line 71
    const/4 v7, 0x1

    .line 72
    invoke-direct {v0, v4, p1, v7}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3, v0}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_1
    invoke-virtual {v3}, Lp1/a;->d()V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 86
    .line 87
    .line 88
    iget-object v3, p0, Ln7/a$a;->e:Ljava/lang/Integer;

    .line 89
    .line 90
    invoke-virtual {v2, v3}, Lq8/E2;->o0(Ljava/lang/Integer;)V

    .line 91
    .line 92
    .line 93
    iget-object v3, p0, Ln7/a$a;->f:Landroid/graphics/drawable/Drawable;

    .line 94
    .line 95
    invoke-virtual {v2, v3}, Lq8/E2;->p0(Landroid/graphics/drawable/Drawable;)V

    .line 96
    .line 97
    .line 98
    iget-boolean v3, p0, Ln7/a$a;->j:Z

    .line 99
    .line 100
    if-eqz v3, :cond_2

    .line 101
    .line 102
    iget-object p1, p1, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$b;->v:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 103
    .line 104
    invoke-static {p1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getCtx$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Landroid/content/Context;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    const v3, 0x7f0807a0

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, v3}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {v2, p1}, Lq8/E2;->q0(Landroid/graphics/drawable/Drawable;)V

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_2
    iget-object p1, p0, Ln7/a$a;->g:Landroid/graphics/drawable/Drawable;

    .line 120
    .line 121
    invoke-virtual {v2, p1}, Lq8/E2;->q0(Landroid/graphics/drawable/Drawable;)V

    .line 122
    .line 123
    .line 124
    :goto_0
    if-eqz v0, :cond_3

    .line 125
    .line 126
    check-cast v0, Ljava/util/Collection;

    .line 127
    .line 128
    new-array p1, v6, [Ljava/lang/String;

    .line 129
    .line 130
    invoke-interface {v0, p1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    check-cast p1, [Ljava/lang/String;

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_3
    const/4 p1, 0x0

    .line 138
    :goto_1
    invoke-virtual {v2, p1}, Lq8/E2;->setImageUrls([Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    :goto_2
    iget-object p1, p0, Ln7/a$a;->a:Ljava/lang/String;

    .line 142
    .line 143
    invoke-virtual {v2, p1}, Lq8/E2;->setTitle(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    iget-object p0, p0, Ln7/a$a;->d:Ljava/lang/Integer;

    .line 147
    .line 148
    invoke-virtual {v2, p0}, Lq8/E2;->r0(Ljava/lang/Integer;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v2}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 152
    .line 153
    .line 154
    iget-object p0, v2, Lq8/E2;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 155
    .line 156
    const-string p1, "playlistTitleTextview"

    .line 157
    .line 158
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    if-nez p2, :cond_4

    .line 162
    .line 163
    invoke-static {v1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$isPlaylistCollaborator$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-nez p1, :cond_4

    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_4
    move v5, v6

    .line 171
    :goto_3
    invoke-virtual {p0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 172
    .line 173
    .line 174
    if-lez p2, :cond_9

    .line 175
    .line 176
    invoke-static {v1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$isPlaylistCollaborator$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Z

    .line 177
    .line 178
    .line 179
    move-result p1

    .line 180
    if-nez p1, :cond_9

    .line 181
    .line 182
    const p1, -0x42f4bc6a    # -0.034f

    .line 183
    .line 184
    .line 185
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    const p2, 0x7f070069

    .line 197
    .line 198
    .line 199
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    instance-of v0, p2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 208
    .line 209
    if-eqz v0, :cond_5

    .line 210
    .line 211
    check-cast p2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 212
    .line 213
    invoke-virtual {p2}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 214
    .line 215
    .line 216
    move-result p2

    .line 217
    goto :goto_4

    .line 218
    :cond_5
    move p2, v6

    .line 219
    :goto_4
    int-to-float p2, p2

    .line 220
    sub-float/2addr p1, p2

    .line 221
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    instance-of v0, p2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 226
    .line 227
    if-eqz v0, :cond_6

    .line 228
    .line 229
    check-cast p2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 230
    .line 231
    invoke-virtual {p2}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    .line 232
    .line 233
    .line 234
    move-result p2

    .line 235
    goto :goto_5

    .line 236
    :cond_6
    move p2, v6

    .line 237
    :goto_5
    int-to-float p2, p2

    .line 238
    sub-float/2addr p1, p2

    .line 239
    float-to-int p1, p1

    .line 240
    const/high16 p2, 0x40000000    # 2.0f

    .line 241
    .line 242
    invoke-static {p1, p2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 243
    .line 244
    .line 245
    move-result p1

    .line 246
    invoke-static {v6, v6}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 247
    .line 248
    .line 249
    move-result p2

    .line 250
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->measure(II)V

    .line 251
    .line 252
    .line 253
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 257
    .line 258
    .line 259
    move-result-object p1

    .line 260
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 261
    .line 262
    .line 263
    invoke-virtual {p0}, Landroid/widget/TextView;->getTextSize()F

    .line 264
    .line 265
    .line 266
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 271
    .line 272
    .line 273
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 281
    .line 282
    .line 283
    move-result p1

    .line 284
    const/16 p2, 0x1e

    .line 285
    .line 286
    const/high16 v0, 0x3f800000    # 1.0f

    .line 287
    .line 288
    if-gt p1, p2, :cond_7

    .line 289
    .line 290
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    const p2, 0x7f07006e

    .line 299
    .line 300
    .line 301
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 302
    .line 303
    .line 304
    move-result p1

    .line 305
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    const p2, 0x7f07006a

    .line 317
    .line 318
    .line 319
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 320
    .line 321
    .line 322
    move-result p1

    .line 323
    invoke-virtual {p0, p1, v0}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 324
    .line 325
    .line 326
    goto :goto_6

    .line 327
    :cond_7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 328
    .line 329
    .line 330
    move-result-object p1

    .line 331
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    const p2, 0x7f07006f

    .line 336
    .line 337
    .line 338
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 339
    .line 340
    .line 341
    move-result p1

    .line 342
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 346
    .line 347
    .line 348
    move-result-object p1

    .line 349
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 350
    .line 351
    .line 352
    move-result-object p1

    .line 353
    const p2, 0x7f07006c

    .line 354
    .line 355
    .line 356
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 357
    .line 358
    .line 359
    move-result p1

    .line 360
    invoke-virtual {p0, p1, v0}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 361
    .line 362
    .line 363
    :goto_6
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 364
    .line 365
    .line 366
    move-result-object p1

    .line 367
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object p1

    .line 371
    invoke-static {p1}, Lcom/apple/android/music/utils/L0;->a(Ljava/lang/String;)Z

    .line 372
    .line 373
    .line 374
    move-result p1

    .line 375
    if-eqz p1, :cond_8

    .line 376
    .line 377
    const/4 p1, 0x6

    .line 378
    goto :goto_7

    .line 379
    :cond_8
    const/4 p1, 0x5

    .line 380
    :goto_7
    invoke-virtual {p0, p1}, Landroid/view/View;->setTextAlignment(I)V

    .line 381
    .line 382
    .line 383
    :cond_9
    :goto_8
    return-void
.end method

.method public final n(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Landroidx/databinding/g;->b:Lq8/W2;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {v0, p2, p1, v2, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lq8/E2;

    .line 17
    .line 18
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$b;

    .line 19
    .line 20
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;->h:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 24
    .line 25
    invoke-direct {p2, p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$b;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lq8/E2;)V

    .line 26
    .line 27
    .line 28
    return-object p2
.end method
