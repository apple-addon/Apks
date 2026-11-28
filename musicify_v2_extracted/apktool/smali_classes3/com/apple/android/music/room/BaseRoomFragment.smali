.class public abstract Lcom/apple/android/music/room/BaseRoomFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lcom/apple/android/music/model/BaseResponse;",
        ">",
        "Lcom/apple/android/music/common/BaseActivityFragment;"
    }
.end annotation


# static fields
.field public static final synthetic h:I


# instance fields
.field public a:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public b:Landroidx/recyclerview/widget/RecyclerView;

.field public c:LZ6/e;

.field public d:Lcom/apple/android/music/common/r;

.field public e:I

.field public f:I

.field public g:Lcom/apple/android/music/room/BaseRoomViewModel;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/room/BaseRoomViewModel<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A1(Lcom/apple/android/music/model/BaseResponse;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public B1(Lcom/apple/android/music/common/w0;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 2
    .line 3
    iget-boolean v0, v0, Lcom/apple/android/music/room/BaseRoomViewModel;->isFromCache:Z

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->y1()Lcom/apple/android/music/common/x;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, p1}, Lcom/apple/android/music/common/x;->c(Lcom/apple/android/music/common/w0;)V

    .line 10
    .line 11
    .line 12
    iget-object v2, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 13
    .line 14
    invoke-virtual {v2}, Lcom/apple/android/music/room/BaseRoomViewModel;->getContentType()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    const/16 v3, 0x10

    .line 22
    .line 23
    const/16 v4, 0xf

    .line 24
    .line 25
    const/4 v5, 0x1

    .line 26
    const/16 v6, 0x25

    .line 27
    .line 28
    if-ne v2, v6, :cond_0

    .line 29
    .line 30
    new-instance v1, Lcom/apple/android/music/common/x;

    .line 31
    .line 32
    const v0, 0x7f0d04cd

    .line 33
    .line 34
    .line 35
    invoke-direct {v1, v0}, Lcom/apple/android/music/common/x;-><init>(I)V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    if-ne v2, v5, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->y1()Lcom/apple/android/music/common/x;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    if-eq v2, v3, :cond_3

    .line 47
    .line 48
    if-ne v2, v4, :cond_2

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    if-eqz v0, :cond_4

    .line 52
    .line 53
    new-instance v1, Lcom/apple/android/music/common/x;

    .line 54
    .line 55
    const v0, 0x7f0d0397

    .line 56
    .line 57
    .line 58
    invoke-direct {v1, v0}, Lcom/apple/android/music/common/x;-><init>(I)V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_3
    :goto_0
    new-instance v1, Lcom/apple/android/music/common/x;

    .line 63
    .line 64
    const v0, 0x7f0d03dc

    .line 65
    .line 66
    .line 67
    invoke-direct {v1, v0}, Lcom/apple/android/music/common/x;-><init>(I)V

    .line 68
    .line 69
    .line 70
    :cond_4
    :goto_1
    instance-of v0, v1, Lcom/apple/android/music/room/n;

    .line 71
    .line 72
    if-eqz v0, :cond_5

    .line 73
    .line 74
    move-object v0, v1

    .line 75
    check-cast v0, Lcom/apple/android/music/room/n;

    .line 76
    .line 77
    iget-object v2, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 78
    .line 79
    invoke-virtual {v2}, Lcom/apple/android/music/room/BaseRoomViewModel;->isHomogeneous()Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    iput-boolean v2, v0, Lcom/apple/android/music/room/n;->e:Z

    .line 84
    .line 85
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->c:LZ6/e;

    .line 86
    .line 87
    iput-object v1, v0, LZ6/a;->f:Lcom/apple/android/music/common/x;

    .line 88
    .line 89
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 90
    .line 91
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    const/16 v1, 0x2a

    .line 96
    .line 97
    const/4 v2, 0x0

    .line 98
    if-nez v0, :cond_d

    .line 99
    .line 100
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->y1()Lcom/apple/android/music/common/x;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/x;->c(Lcom/apple/android/music/common/w0;)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 108
    .line 109
    invoke-virtual {v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getContentType()I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 114
    .line 115
    .line 116
    if-ne v0, v5, :cond_6

    .line 117
    .line 118
    iget-object v7, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 119
    .line 120
    invoke-virtual {v7}, Lcom/apple/android/music/room/BaseRoomViewModel;->isShouldShowAsTracklist()Z

    .line 121
    .line 122
    .line 123
    move-result v7

    .line 124
    if-nez v7, :cond_7

    .line 125
    .line 126
    :cond_6
    if-ne v0, v1, :cond_8

    .line 127
    .line 128
    :cond_7
    move v7, v5

    .line 129
    goto :goto_2

    .line 130
    :cond_8
    move v7, v2

    .line 131
    :goto_2
    if-ne v0, v6, :cond_9

    .line 132
    .line 133
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 134
    .line 135
    invoke-direct {v0, v5}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 136
    .line 137
    .line 138
    iput-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->a:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 139
    .line 140
    goto :goto_4

    .line 141
    :cond_9
    if-eqz v7, :cond_a

    .line 142
    .line 143
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 144
    .line 145
    invoke-direct {v0, v5}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 146
    .line 147
    .line 148
    iput-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->a:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_a
    if-eq v0, v3, :cond_c

    .line 152
    .line 153
    if-ne v0, v4, :cond_b

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_b
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->t1()I

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    invoke-direct {v0, v7, v5}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(II)V

    .line 163
    .line 164
    .line 165
    iput-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->a:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 166
    .line 167
    new-instance v7, Lcom/apple/android/music/room/c;

    .line 168
    .line 169
    invoke-direct {v7, p0}, Lcom/apple/android/music/room/c;-><init>(Lcom/apple/android/music/room/BaseRoomFragment;)V

    .line 170
    .line 171
    .line 172
    iput-object v7, v0, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 173
    .line 174
    goto :goto_4

    .line 175
    :cond_c
    :goto_3
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 176
    .line 177
    invoke-direct {v0, v5}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 178
    .line 179
    .line 180
    iput-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->a:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 181
    .line 182
    :goto_4
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 183
    .line 184
    iget-object v7, p0, Lcom/apple/android/music/room/BaseRoomFragment;->a:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 185
    .line 186
    invoke-virtual {v0, v7}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 187
    .line 188
    .line 189
    :cond_d
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->c:LZ6/e;

    .line 190
    .line 191
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 192
    .line 193
    .line 194
    move-result-object v7

    .line 195
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->s1()Lq8/w0;

    .line 196
    .line 197
    .line 198
    move-result-object v8

    .line 199
    iput-object v8, v0, LZ6/a;->h:Lq8/w0;

    .line 200
    .line 201
    if-eqz p1, :cond_e

    .line 202
    .line 203
    iget-object v9, v0, LZ6/a;->g:Lcom/apple/android/music/common/R0;

    .line 204
    .line 205
    if-nez v9, :cond_e

    .line 206
    .line 207
    invoke-interface {v8, v7, p1}, Lq8/w0;->f(Landroid/content/Context;LZ6/f;)Lcom/apple/android/music/common/R0;

    .line 208
    .line 209
    .line 210
    move-result-object v8

    .line 211
    iput-object v8, v0, LZ6/a;->g:Lcom/apple/android/music/common/R0;

    .line 212
    .line 213
    if-nez v8, :cond_e

    .line 214
    .line 215
    new-instance v8, Lcom/apple/android/music/common/r;

    .line 216
    .line 217
    invoke-direct {v8, v7, p1}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 218
    .line 219
    .line 220
    iput-object v8, v0, LZ6/a;->g:Lcom/apple/android/music/common/R0;

    .line 221
    .line 222
    :cond_e
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->d:Lcom/apple/android/music/common/r;

    .line 223
    .line 224
    iput-object p1, v0, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 225
    .line 226
    :goto_5
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 227
    .line 228
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getItemDecorationCount()I

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    if-eqz v0, :cond_f

    .line 233
    .line 234
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 235
    .line 236
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->j0()V

    .line 237
    .line 238
    .line 239
    goto :goto_5

    .line 240
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->y1()Lcom/apple/android/music/common/x;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/x;->c(Lcom/apple/android/music/common/w0;)V

    .line 245
    .line 246
    .line 247
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 248
    .line 249
    invoke-virtual {v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getContentType()I

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-ne v0, v5, :cond_10

    .line 254
    .line 255
    iget-object v7, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 256
    .line 257
    invoke-virtual {v7}, Lcom/apple/android/music/room/BaseRoomViewModel;->isShouldShowAsTracklist()Z

    .line 258
    .line 259
    .line 260
    move-result v7

    .line 261
    if-nez v7, :cond_11

    .line 262
    .line 263
    :cond_10
    if-ne v0, v1, :cond_12

    .line 264
    .line 265
    :cond_11
    move v1, v5

    .line 266
    goto :goto_6

    .line 267
    :cond_12
    move v1, v2

    .line 268
    :goto_6
    if-ne v0, v6, :cond_13

    .line 269
    .line 270
    goto :goto_7

    .line 271
    :cond_13
    if-eqz v1, :cond_14

    .line 272
    .line 273
    goto :goto_7

    .line 274
    :cond_14
    if-eq v0, v3, :cond_16

    .line 275
    .line 276
    if-ne v0, v4, :cond_15

    .line 277
    .line 278
    goto :goto_7

    .line 279
    :cond_15
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->t1()I

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    if-eq v0, v5, :cond_16

    .line 284
    .line 285
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 286
    .line 287
    new-instance v1, Lcom/apple/android/music/room/b;

    .line 288
    .line 289
    invoke-direct {v1, p0}, Lcom/apple/android/music/room/b;-><init>(Lcom/apple/android/music/room/BaseRoomFragment;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 293
    .line 294
    .line 295
    :cond_16
    :goto_7
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 296
    .line 297
    iget-boolean v1, v0, Lcom/apple/android/music/room/BaseRoomViewModel;->isFromCache:Z

    .line 298
    .line 299
    invoke-virtual {v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getContentType()I

    .line 300
    .line 301
    .line 302
    move-result v0

    .line 303
    invoke-virtual {p1}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 304
    .line 305
    .line 306
    move-result v7

    .line 307
    if-lez v7, :cond_17

    .line 308
    .line 309
    if-eq v0, v6, :cond_17

    .line 310
    .line 311
    if-eq v0, v3, :cond_17

    .line 312
    .line 313
    if-eq v0, v4, :cond_17

    .line 314
    .line 315
    invoke-virtual {p0, p1, v1}, Lcom/apple/android/music/room/BaseRoomFragment;->v1(Lcom/apple/android/music/common/w0;Z)Landroidx/recyclerview/widget/RecyclerView$m;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    if-eqz v0, :cond_17

    .line 320
    .line 321
    iget-object v1, p0, Lcom/apple/android/music/room/BaseRoomFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 322
    .line 323
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 324
    .line 325
    .line 326
    :cond_17
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 327
    .line 328
    invoke-virtual {v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getTitle()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 333
    .line 334
    .line 335
    move-result v0

    .line 336
    iget-object v1, p0, Lcom/apple/android/music/room/BaseRoomFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 337
    .line 338
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 339
    .line 340
    .line 341
    move-result-object v4

    .line 342
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 343
    .line 344
    .line 345
    move-result-object v6

    .line 346
    invoke-virtual {v6}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 347
    .line 348
    .line 349
    move-result-object v6

    .line 350
    if-nez v0, :cond_19

    .line 351
    .line 352
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 353
    .line 354
    .line 355
    move-result v0

    .line 356
    if-eqz v0, :cond_18

    .line 357
    .line 358
    goto :goto_8

    .line 359
    :cond_18
    move v5, v2

    .line 360
    :cond_19
    :goto_8
    const-string v0, "recyclerView"

    .line 361
    .line 362
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    const-string v0, "lifecycleOwner"

    .line 366
    .line 367
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    invoke-static {v1, v4, v6, v5, v3}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;ZI)V

    .line 371
    .line 372
    .line 373
    new-instance v0, Landroidx/paging/T$d$a;

    .line 374
    .line 375
    invoke-direct {v0}, Landroidx/paging/T$d$a;-><init>()V

    .line 376
    .line 377
    .line 378
    iput-boolean v2, v0, Landroidx/paging/T$d$a;->d:Z

    .line 379
    .line 380
    invoke-virtual {p1}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 381
    .line 382
    .line 383
    move-result v1

    .line 384
    iput v1, v0, Landroidx/paging/T$d$a;->c:I

    .line 385
    .line 386
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->u1()I

    .line 387
    .line 388
    .line 389
    move-result v1

    .line 390
    mul-int/lit8 v1, v1, 0x3

    .line 391
    .line 392
    iput v1, v0, Landroidx/paging/T$d$a;->b:I

    .line 393
    .line 394
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->u1()I

    .line 395
    .line 396
    .line 397
    move-result v1

    .line 398
    invoke-virtual {v0, v1}, Landroidx/paging/T$d$a;->b(I)V

    .line 399
    .line 400
    .line 401
    invoke-virtual {v0}, Landroidx/paging/T$d$a;->a()Landroidx/paging/T$d;

    .line 402
    .line 403
    .line 404
    move-result-object v6

    .line 405
    const/4 v0, 0x5

    .line 406
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 407
    .line 408
    .line 409
    move-result-object v0

    .line 410
    new-instance v1, LZ7/f;

    .line 411
    .line 412
    const v3, 0x7fffffff

    .line 413
    .line 414
    .line 415
    invoke-direct {v1, p1, v2, v3}, LZ7/f;-><init>(LZ6/f;ZI)V

    .line 416
    .line 417
    .line 418
    sget-object v4, LNj/k0;->a:LNj/k0;

    .line 419
    .line 420
    sget-object p1, Lr/c;->e:Lr/b;

    .line 421
    .line 422
    invoke-static {p1}, LEi/N;->d(Ljava/util/concurrent/Executor;)LNj/C;

    .line 423
    .line 424
    .line 425
    const-string p1, "fetchExecutor"

    .line 426
    .line 427
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    invoke-static {v0}, LEi/N;->d(Ljava/util/concurrent/Executor;)LNj/C;

    .line 431
    .line 432
    .line 433
    move-result-object v10

    .line 434
    new-instance v8, LT4/x0;

    .line 435
    .line 436
    new-instance p1, Landroidx/paging/i;

    .line 437
    .line 438
    invoke-direct {p1, v10, v1}, Landroidx/paging/i;-><init>(LNj/C;Landroidx/paging/h$b;)V

    .line 439
    .line 440
    .line 441
    invoke-direct {v8, v10, p1}, LT4/x0;-><init>(LNj/C;Landroidx/paging/i;)V

    .line 442
    .line 443
    .line 444
    new-instance v3, Landroidx/paging/LivePagedList;

    .line 445
    .line 446
    sget-object p1, Lr/c;->d:Lr/a;

    .line 447
    .line 448
    invoke-static {p1}, LEi/N;->d(Ljava/util/concurrent/Executor;)LNj/C;

    .line 449
    .line 450
    .line 451
    move-result-object v9

    .line 452
    const/4 v5, 0x0

    .line 453
    const/4 v7, 0x0

    .line 454
    invoke-direct/range {v3 .. v10}, Landroidx/paging/LivePagedList;-><init>(LNj/G;Ljava/lang/Object;Landroidx/paging/T$d;Landroidx/paging/T$a;Loi/a;LNj/C;LNj/C;)V

    .line 455
    .line 456
    .line 457
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 458
    .line 459
    .line 460
    move-result-object p1

    .line 461
    new-instance v0, Lcom/apple/android/music/room/BaseRoomFragment$2;

    .line 462
    .line 463
    invoke-direct {v0, p0}, Lcom/apple/android/music/room/BaseRoomFragment$2;-><init>(Lcom/apple/android/music/room/BaseRoomFragment;)V

    .line 464
    .line 465
    .line 466
    invoke-virtual {v3, p1, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 467
    .line 468
    .line 469
    iget-object p1, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 470
    .line 471
    invoke-virtual {p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->getRoomUrl()Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object p1

    .line 475
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 476
    .line 477
    .line 478
    return-void
.end method

.method public final getCallback()Lcom/apple/android/music/common/I0$b;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getMetricPage()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->w1()Lcom/apple/android/music/model/MetricsBase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->w1()Lcom/apple/android/music/model/MetricsBase;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    iget-object p0, p0, Lcom/apple/android/music/model/MetricsBase;->page:Ljava/lang/String;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->getMetricPageType()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, "_"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->getMetricPageId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

.method public final getMetricPageDetails()Ljava/util/HashMap;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->w1()Lcom/apple/android/music/model/MetricsBase;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    if-eqz v1, :cond_6

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->w1()Lcom/apple/android/music/model/MetricsBase;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-object v1, v1, Lcom/apple/android/music/model/MetricsBase;->pageDetails:Ljava/lang/Object;

    .line 13
    .line 14
    instance-of v1, v1, Ljava/util/HashMap;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->w1()Lcom/apple/android/music/model/MetricsBase;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    iget-object p0, p0, Lcom/apple/android/music/model/MetricsBase;->pageDetails:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Ljava/util/HashMap;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->w1()Lcom/apple/android/music/model/MetricsBase;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object v1, v1, Lcom/apple/android/music/model/MetricsBase;->pageDetails:Ljava/lang/Object;

    .line 32
    .line 33
    instance-of v1, v1, Ljava/lang/String;

    .line 34
    .line 35
    if-eqz v1, :cond_5

    .line 36
    .line 37
    new-instance v1, Ljava/util/HashMap;

    .line 38
    .line 39
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->w1()Lcom/apple/android/music/model/MetricsBase;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    iget-object p0, p0, Lcom/apple/android/music/model/MetricsBase;->pageDetails:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p0, Ljava/lang/String;

    .line 49
    .line 50
    sget-object v2, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 51
    .line 52
    const-string v2, "text"

    .line 53
    .line 54
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 58
    .line 59
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 60
    .line 61
    .line 62
    new-instance v3, LGj/n;

    .line 63
    .line 64
    const-string v4, " *& *"

    .line 65
    .line 66
    invoke-direct {v3, v4}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const/4 v4, 0x0

    .line 70
    invoke-virtual {v3, v4, p0}, LGj/n;->h(ILjava/lang/CharSequence;)Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-nez v3, :cond_2

    .line 79
    .line 80
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    invoke-interface {p0, v3}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    :goto_0
    invoke-interface {v3}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    if-eqz v5, :cond_2

    .line 93
    .line 94
    invoke-interface {v3}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    check-cast v5, Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    if-nez v5, :cond_1

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_1
    check-cast p0, Ljava/lang/Iterable;

    .line 108
    .line 109
    invoke-interface {v3}, Ljava/util/ListIterator;->nextIndex()I

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    add-int/2addr v3, v0

    .line 114
    invoke-static {p0, v3}, Lbi/v;->G0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    goto :goto_1

    .line 119
    :cond_2
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 120
    .line 121
    :goto_1
    check-cast p0, Ljava/util/Collection;

    .line 122
    .line 123
    new-array v3, v4, [Ljava/lang/String;

    .line 124
    .line 125
    invoke-interface {p0, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    check-cast p0, [Ljava/lang/String;

    .line 130
    .line 131
    array-length v3, p0

    .line 132
    move v5, v4

    .line 133
    :goto_2
    if-ge v5, v3, :cond_4

    .line 134
    .line 135
    aget-object v6, p0, v5

    .line 136
    .line 137
    new-instance v7, LGj/n;

    .line 138
    .line 139
    const-string v8, " *= *"

    .line 140
    .line 141
    invoke-direct {v7, v8}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    const/4 v8, 0x2

    .line 145
    invoke-virtual {v7, v8, v6}, LGj/n;->h(ILjava/lang/CharSequence;)Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v6

    .line 149
    check-cast v6, Ljava/util/Collection;

    .line 150
    .line 151
    new-array v7, v4, [Ljava/lang/String;

    .line 152
    .line 153
    invoke-interface {v6, v7}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    check-cast v6, [Ljava/lang/String;

    .line 158
    .line 159
    aget-object v7, v6, v4

    .line 160
    .line 161
    array-length v8, v6

    .line 162
    if-ne v8, v0, :cond_3

    .line 163
    .line 164
    const-string v6, ""

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_3
    aget-object v6, v6, v0

    .line 168
    .line 169
    :goto_3
    invoke-interface {v2, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    add-int/2addr v5, v0

    .line 173
    goto :goto_2

    .line 174
    :cond_4
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 175
    .line 176
    .line 177
    return-object v1

    .line 178
    :cond_5
    const/4 p0, 0x0

    .line 179
    return-object p0

    .line 180
    :cond_6
    new-instance v0, Ljava/util/HashMap;

    .line 181
    .line 182
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 183
    .line 184
    .line 185
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 186
    .line 187
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getTitle()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    const-string v1, "room"

    .line 192
    .line 193
    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    return-object v0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->w1()Lcom/apple/android/music/model/MetricsBase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->w1()Lcom/apple/android/music/model/MetricsBase;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    iget-object p0, p0, Lcom/apple/android/music/model/MetricsBase;->pageId:Ljava/lang/String;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->w1()Lcom/apple/android/music/model/MetricsBase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->w1()Lcom/apple/android/music/model/MetricsBase;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    iget-object p0, p0, Lcom/apple/android/music/model/MetricsBase;->pageType:Ljava/lang/String;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p0, Lcom/apple/android/music/figarometrics/events/Event$PageType;->SeeAll:Lcom/apple/android/music/figarometrics/events/Event$PageType;

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public final initViewModels()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->initViewModels()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->z1()Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 9
    .line 10
    return-void
.end method

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->t1()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-static {p1, v0, p0}, Lcom/apple/android/music/utils/f1;->l(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/room/BaseRoomFragment;->r1(Landroid/os/Bundle;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string v0, "intent_key_playlist_track_count"

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iput p1, p0, Lcom/apple/android/music/room/BaseRoomFragment;->f:I

    .line 23
    .line 24
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 3

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    const/4 p3, 0x0

    .line 5
    invoke-virtual {p0, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Landroidx/databinding/g;->b:Lq8/W2;

    .line 9
    .line 10
    const v1, 0x7f0d0047

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static {p1, v1, p2, v2, v0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lq8/d0;

    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p1, p2}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-virtual {p1, p2}, Lq8/d0;->p0(Landroidx/lifecycle/H;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-eqz p2, :cond_0

    .line 43
    .line 44
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 49
    .line 50
    const-string v0, "context"

    .line 51
    .line 52
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p2}, LNj/u0;->b(Landroid/content/Context;)LO1/e;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    sget v0, Lw0/k6;->a:F

    .line 60
    .line 61
    iget p2, p2, LO1/e;->a:F

    .line 62
    .line 63
    mul-float/2addr p2, v0

    .line 64
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    :cond_0
    invoke-virtual {p1, v2}, Lq8/d0;->o0(I)V

    .line 69
    .line 70
    .line 71
    iget-object p2, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 72
    .line 73
    invoke-virtual {p2}, Lcom/apple/android/music/room/BaseRoomViewModel;->getTitle()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    invoke-virtual {p1, p2}, Lq8/d0;->setTitle(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object p2, p1, Lq8/d0;->a0:Landroidx/recyclerview/widget/RecyclerView;

    .line 81
    .line 82
    iput-object p2, p0, Lcom/apple/android/music/room/BaseRoomFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 83
    .line 84
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    const v0, 0x7f0703f3

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 92
    .line 93
    .line 94
    move-result p2

    .line 95
    iput p2, p0, Lcom/apple/android/music/room/BaseRoomFragment;->e:I

    .line 96
    .line 97
    new-instance p2, LZ6/e;

    .line 98
    .line 99
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-direct {p2, v0, p3}, LZ6/e;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/x;)V

    .line 104
    .line 105
    .line 106
    iput-object p2, p0, Lcom/apple/android/music/room/BaseRoomFragment;->c:LZ6/e;

    .line 107
    .line 108
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 109
    .line 110
    invoke-virtual {v0, p2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 111
    .line 112
    .line 113
    new-instance p2, Lcom/apple/android/music/common/r;

    .line 114
    .line 115
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-direct {p2, v0, p3}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 120
    .line 121
    .line 122
    iput-object p2, p0, Lcom/apple/android/music/room/BaseRoomFragment;->d:Lcom/apple/android/music/common/r;

    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    if-eqz p2, :cond_2

    .line 129
    .line 130
    iget-object p2, p0, Lcom/apple/android/music/room/BaseRoomFragment;->d:Lcom/apple/android/music/common/r;

    .line 131
    .line 132
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 133
    .line 134
    .line 135
    move-result-object p3

    .line 136
    if-eqz p3, :cond_1

    .line 137
    .line 138
    iput-object p3, p2, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    :goto_0
    iget-object p2, p0, Lcom/apple/android/music/room/BaseRoomFragment;->d:Lcom/apple/android/music/common/r;

    .line 145
    .line 146
    iget p3, p0, Lcom/apple/android/music/room/BaseRoomFragment;->f:I

    .line 147
    .line 148
    iput p3, p2, Lcom/apple/android/music/common/r;->c:I

    .line 149
    .line 150
    :cond_2
    iget-object p2, p0, Lcom/apple/android/music/room/BaseRoomFragment;->c:LZ6/e;

    .line 151
    .line 152
    iget-object p3, p0, Lcom/apple/android/music/room/BaseRoomFragment;->d:Lcom/apple/android/music/common/r;

    .line 153
    .line 154
    iput-object p3, p2, LZ6/a;->g:Lcom/apple/android/music/common/R0;

    .line 155
    .line 156
    if-eqz p3, :cond_3

    .line 157
    .line 158
    iput-object p3, p2, LZ6/a;->l:Ll7/b;

    .line 159
    .line 160
    :cond_3
    iget-object p2, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 161
    .line 162
    invoke-virtual {p2}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 163
    .line 164
    .line 165
    move-result-object p2

    .line 166
    invoke-virtual {p2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    check-cast p2, Lcom/apple/android/music/common/T0;

    .line 171
    .line 172
    if-eqz p2, :cond_4

    .line 173
    .line 174
    iget-object p2, p2, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 175
    .line 176
    if-eqz p2, :cond_4

    .line 177
    .line 178
    check-cast p2, Lcom/apple/android/music/common/w0;

    .line 179
    .line 180
    invoke-virtual {p0, p2}, Lcom/apple/android/music/room/BaseRoomFragment;->B1(Lcom/apple/android/music/common/w0;)V

    .line 181
    .line 182
    .line 183
    :cond_4
    iget-object p2, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 184
    .line 185
    invoke-virtual {p2}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 186
    .line 187
    .line 188
    move-result-object p2

    .line 189
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 190
    .line 191
    .line 192
    move-result-object p3

    .line 193
    new-instance v0, Lcom/apple/android/music/room/BaseRoomFragment$1;

    .line 194
    .line 195
    invoke-direct {v0, p0}, Lcom/apple/android/music/room/BaseRoomFragment$1;-><init>(Lcom/apple/android/music/room/BaseRoomFragment;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 199
    .line 200
    .line 201
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 202
    .line 203
    return-object p0
.end method

.method public final onDestroyView()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView;->M0:Ljava/util/ArrayList;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->a:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->onSaveInstanceState(Landroidx/recyclerview/widget/LinearLayoutManager;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const p2, 0x7f0a0156

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Leightbitlab/com/blurview/BlurTarget;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    if-eqz p2, :cond_1

    .line 26
    .line 27
    const v0, 0x7f0a03f4

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Landroidx/compose/ui/platform/ComposeView;

    .line 35
    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    sget-object v0, Lp1/i1$c;->a:Lp1/i1$c;

    .line 39
    .line 40
    invoke-virtual {p2, v0}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 41
    .line 42
    .line 43
    new-instance v0, Lcom/apple/android/music/room/l;

    .line 44
    .line 45
    invoke-direct {v0, p1}, Lcom/apple/android/music/room/l;-><init>(Leightbitlab/com/blurview/BlurTarget;)V

    .line 46
    .line 47
    .line 48
    new-instance p1, LH0/h;

    .line 49
    .line 50
    const v1, -0x1d62edfb

    .line 51
    .line 52
    .line 53
    const/4 v2, 0x1

    .line 54
    invoke-direct {p1, v1, v0, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, p1}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->onViewCreated()V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public r1(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->extractFromBundle(Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final reload()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/apple/android/music/room/BaseRoomFragment;->showLoader(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->reload()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public abstract s1()Lq8/w0;
.end method

.method public final showLoader(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 7
    .line 8
    const/16 p1, 0x8

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final t1()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x2

    .line 8
    if-eq v0, v1, :cond_2

    .line 9
    .line 10
    const/16 v2, 0xe

    .line 11
    .line 12
    if-ne v0, v2, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 27
    .line 28
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    :goto_0
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->e(Landroid/content/Context;)I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    return p0

    .line 37
    :cond_2
    :goto_1
    sget p0, Lcom/apple/android/music/utils/f1;->a:I

    .line 38
    .line 39
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 40
    .line 41
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const v0, 0x7f0b001e

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    invoke-static {v1, p0}, Ljava/lang/Math;->max(II)I

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    return p0
.end method

.method public u1()I
    .locals 0

    .line 1
    const/16 p0, 0x14

    .line 2
    .line 3
    return p0
.end method

.method public v1(Lcom/apple/android/music/common/w0;Z)Landroidx/recyclerview/widget/RecyclerView$m;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 12
    .line 13
    invoke-virtual {v3}, Lcom/apple/android/music/room/BaseRoomViewModel;->isShouldShowAsTracklist()Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-nez v3, :cond_1

    .line 18
    .line 19
    :cond_0
    const/16 v3, 0x2a

    .line 20
    .line 21
    if-ne v0, v3, :cond_2

    .line 22
    .line 23
    :cond_1
    move v3, v1

    .line 24
    goto :goto_0

    .line 25
    :cond_2
    move v3, v2

    .line 26
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->t1()I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    invoke-interface {p1, v2}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    const/4 v6, 0x0

    .line 35
    if-eqz v5, :cond_6

    .line 36
    .line 37
    instance-of v5, p1, Lcom/apple/android/music/room/BaseRoomViewModel$c;

    .line 38
    .line 39
    if-eqz v5, :cond_3

    .line 40
    .line 41
    if-eqz v3, :cond_4

    .line 42
    .line 43
    const/4 v1, 0x2

    .line 44
    goto :goto_1

    .line 45
    :cond_3
    instance-of v1, p1, LT8/a;

    .line 46
    .line 47
    if-nez v1, :cond_5

    .line 48
    .line 49
    const/4 v1, -0x1

    .line 50
    :cond_4
    :goto_1
    if-ne v1, v4, :cond_7

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_5
    check-cast p1, LT8/a;

    .line 54
    .line 55
    throw v6

    .line 56
    :cond_6
    :goto_2
    if-nez p2, :cond_7

    .line 57
    .line 58
    const/16 p1, 0x9

    .line 59
    .line 60
    if-eq v0, p1, :cond_8

    .line 61
    .line 62
    :cond_7
    if-nez v3, :cond_9

    .line 63
    .line 64
    :cond_8
    new-instance p1, Lcom/apple/android/music/room/d;

    .line 65
    .line 66
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-direct {p1, p0, p2, v4, v4}, Lcom/apple/android/music/room/d;-><init>(Lcom/apple/android/music/room/BaseRoomFragment;Landroid/content/Context;II)V

    .line 71
    .line 72
    .line 73
    iput-boolean v2, p1, Lcom/apple/android/music/common/F0;->j:Z

    .line 74
    .line 75
    iput v2, p1, Lcom/apple/android/music/common/F0;->f:I

    .line 76
    .line 77
    return-object p1

    .line 78
    :cond_9
    return-object v6
.end method

.method public final w1()Lcom/apple/android/music/model/MetricsBase;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getMetricsBase()Lcom/apple/android/music/model/MetricsBase;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public x1()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 11
    .line 12
    invoke-virtual {v2}, Lcom/apple/android/music/room/BaseRoomViewModel;->isShouldShowAsTracklist()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    :cond_0
    const/16 v2, 0x2a

    .line 19
    .line 20
    if-eq v0, v2, :cond_1

    .line 21
    .line 22
    const/16 v2, 0x25

    .line 23
    .line 24
    if-ne v0, v2, :cond_2

    .line 25
    .line 26
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->isHomogeneous()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomFragment;->t1()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0

    .line 39
    :cond_2
    return v1
.end method

.method public abstract y1()Lcom/apple/android/music/common/x;
.end method

.method public z1()Lcom/apple/android/music/room/BaseRoomViewModel;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/room/BaseRoomViewModel<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lic/b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lic/b;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v2, "store"

    .line 17
    .line 18
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v2, "defaultCreationExtras"

    .line 22
    .line 23
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance v2, Lu3/d;

    .line 27
    .line 28
    invoke-direct {v2, v1, v0, p0}, Lu3/d;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 29
    .line 30
    .line 31
    const-class p0, Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 32
    .line 33
    invoke-static {p0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-interface {p0}, Lvi/d;->h()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    const-string v1, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v2, v0, p0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 54
    .line 55
    return-object p0

    .line 56
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 57
    .line 58
    const-string v0, "Local and anonymous classes can not be ViewModels"

    .line 59
    .line 60
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0
.end method
