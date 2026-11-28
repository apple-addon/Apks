.class public final Lcom/apple/android/music/collection/mediaapi/fragment/R1;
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
    c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$launchSearchFilterMode$1"
    f = "PlaylistFragment.kt"
    l = {
        0x1b7,
        0x1bf,
        0x1c2,
        0x1c6
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/fragment/R1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R1;->c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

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
    .locals 1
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
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/R1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R1;->c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/R1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/collection/mediaapi/fragment/R1;->b:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/R1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/R1;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/R1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R1;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R1;->c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x4

    .line 9
    const/4 v5, 0x3

    .line 10
    const/4 v6, 0x2

    .line 11
    const/4 v7, 0x1

    .line 12
    const-string v8, "mBinding"

    .line 13
    .line 14
    if-eqz v1, :cond_4

    .line 15
    .line 16
    if-eq v1, v7, :cond_3

    .line 17
    .line 18
    if-eq v1, v6, :cond_2

    .line 19
    .line 20
    if-eq v1, v5, :cond_1

    .line 21
    .line 22
    if-ne v1, v4, :cond_0

    .line 23
    .line 24
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    goto/16 :goto_8

    .line 28
    .line 29
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 32
    .line 33
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p0

    .line 37
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_4

    .line 41
    .line 42
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_3

    .line 46
    .line 47
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R1;->b:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v1, LNj/G;

    .line 50
    .line 51
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R1;->b:Ljava/lang/Object;

    .line 59
    .line 60
    move-object v1, p1

    .line 61
    check-cast v1, LNj/G;

    .line 62
    .line 63
    new-instance p1, Lcom/apple/android/music/K;

    .line 64
    .line 65
    invoke-direct {p1}, Lcom/apple/android/music/K;-><init>()V

    .line 66
    .line 67
    .line 68
    const-string v9, "Header"

    .line 69
    .line 70
    invoke-virtual {p1, v9}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 71
    .line 72
    .line 73
    iget-wide v9, p1, Lcom/airbnb/epoxy/w;->a:J

    .line 74
    .line 75
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 76
    .line 77
    iget-object p1, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 78
    .line 79
    if-eqz p1, :cond_1b

    .line 80
    .line 81
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-eqz p1, :cond_6

    .line 86
    .line 87
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R1;->b:Ljava/lang/Object;

    .line 88
    .line 89
    iput v7, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R1;->a:I

    .line 90
    .line 91
    invoke-static {p1, v9, v10, p0}, Lcom/apple/android/music/common/views/G;->c(Landroidx/recyclerview/widget/RecyclerView$f;JLgi/i;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    if-ne p1, v0, :cond_5

    .line 96
    .line 97
    goto/16 :goto_7

    .line 98
    .line 99
    :cond_5
    :goto_0
    check-cast p1, Ljava/lang/Integer;

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_6
    move-object p1, v3

    .line 103
    :goto_1
    sget-object v9, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 104
    .line 105
    if-eqz p1, :cond_19

    .line 106
    .line 107
    iget-boolean p1, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y:Z

    .line 108
    .line 109
    if-nez p1, :cond_d

    .line 110
    .line 111
    iget-object p1, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 112
    .line 113
    if-eqz p1, :cond_c

    .line 114
    .line 115
    iget-object p1, p1, Lq8/tb;->f0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 116
    .line 117
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    if-nez p1, :cond_d

    .line 122
    .line 123
    iget-object p1, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 124
    .line 125
    if-eqz p1, :cond_b

    .line 126
    .line 127
    invoke-virtual {p1}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    if-nez p1, :cond_d

    .line 132
    .line 133
    iget-object p1, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 134
    .line 135
    if-eqz p1, :cond_a

    .line 136
    .line 137
    iput-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R1;->b:Ljava/lang/Object;

    .line 138
    .line 139
    iput v6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R1;->a:I

    .line 140
    .line 141
    new-instance v1, LNj/l;

    .line 142
    .line 143
    invoke-static {p0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    invoke-direct {v1, v7, v6}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1}, LNj/l;->s()V

    .line 151
    .line 152
    .line 153
    new-instance v6, Lcom/apple/android/music/common/views/w;

    .line 154
    .line 155
    invoke-direct {v6, p1, v1}, Lcom/apple/android/music/common/views/w;-><init>(Landroidx/databinding/h;LNj/l;)V

    .line 156
    .line 157
    .line 158
    new-instance v9, Lcom/apple/android/music/common/views/v;

    .line 159
    .line 160
    invoke-direct {v9, p1, v6}, Lcom/apple/android/music/common/views/v;-><init>(Landroidx/databinding/h;Lcom/apple/android/music/common/views/w;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v1, v9}, LNj/l;->u(Loi/l;)V

    .line 164
    .line 165
    .line 166
    invoke-interface {p1, v6}, Landroidx/databinding/h;->addOnPropertyChangedCallback(Landroidx/databinding/h$a;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v1}, LNj/l;->r()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    if-ne p1, v0, :cond_7

    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_7
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 177
    .line 178
    :goto_2
    if-ne p1, v0, :cond_8

    .line 179
    .line 180
    goto :goto_7

    .line 181
    :cond_8
    :goto_3
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 182
    .line 183
    iget-object p1, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 184
    .line 185
    if-eqz p1, :cond_9

    .line 186
    .line 187
    iput v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R1;->a:I

    .line 188
    .line 189
    invoke-static {p1, p0}, Lcom/apple/android/music/common/views/G;->e(Landroidx/databinding/ViewDataBinding;Lgi/i;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    if-ne p1, v0, :cond_d

    .line 194
    .line 195
    goto :goto_7

    .line 196
    :cond_9
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    throw v3

    .line 200
    :cond_a
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    throw v3

    .line 204
    :cond_b
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw v3

    .line 208
    :cond_c
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    throw v3

    .line 212
    :cond_d
    :goto_4
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 213
    .line 214
    iget-object p1, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 215
    .line 216
    if-eqz p1, :cond_18

    .line 217
    .line 218
    iput-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R1;->b:Ljava/lang/Object;

    .line 219
    .line 220
    iput v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R1;->a:I

    .line 221
    .line 222
    new-instance v1, LNj/l;

    .line 223
    .line 224
    invoke-static {p0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    invoke-direct {v1, v7, p0}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v1}, LNj/l;->s()V

    .line 232
    .line 233
    .line 234
    new-instance p0, Lcom/apple/android/music/common/views/s;

    .line 235
    .line 236
    invoke-direct {p0, p1, v1}, Lcom/apple/android/music/common/views/s;-><init>(Lc8/j;LNj/l;)V

    .line 237
    .line 238
    .line 239
    new-instance v4, Lcom/apple/android/music/common/views/r;

    .line 240
    .line 241
    invoke-direct {v4, p1, p0}, Lcom/apple/android/music/common/views/r;-><init>(Lc8/j;Lcom/apple/android/music/common/views/s;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v1, v4}, LNj/l;->u(Loi/l;)V

    .line 245
    .line 246
    .line 247
    invoke-interface {p1}, Lc8/j;->isBuildingModelsInProgress()Z

    .line 248
    .line 249
    .line 250
    move-result v4

    .line 251
    if-eqz v4, :cond_e

    .line 252
    .line 253
    invoke-interface {p1, p0}, Lc8/j;->addModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 254
    .line 255
    .line 256
    goto :goto_5

    .line 257
    :cond_e
    invoke-virtual {v1}, LNj/l;->isActive()Z

    .line 258
    .line 259
    .line 260
    move-result p0

    .line 261
    if-eqz p0, :cond_f

    .line 262
    .line 263
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 264
    .line 265
    invoke-virtual {v1, p0}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    :cond_f
    :goto_5
    invoke-virtual {v1}, LNj/l;->r()Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object p0

    .line 272
    if-ne p0, v0, :cond_10

    .line 273
    .line 274
    goto :goto_6

    .line 275
    :cond_10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 276
    .line 277
    :goto_6
    if-ne p0, v0, :cond_11

    .line 278
    .line 279
    :goto_7
    return-object v0

    .line 280
    :cond_11
    :goto_8
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 281
    .line 282
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 283
    .line 284
    if-eqz p0, :cond_17

    .line 285
    .line 286
    iget-object p0, p0, Lq8/tb;->f0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 287
    .line 288
    const-string p1, "playlistFragmentContainer"

    .line 289
    .line 290
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {p0}, Landroid/view/View;->isLaidOut()Z

    .line 294
    .line 295
    .line 296
    move-result p1

    .line 297
    if-eqz p1, :cond_16

    .line 298
    .line 299
    invoke-virtual {p0}, Landroid/view/View;->isLayoutRequested()Z

    .line 300
    .line 301
    .line 302
    move-result p1

    .line 303
    if-nez p1, :cond_16

    .line 304
    .line 305
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->A1()Lq8/R1;

    .line 306
    .line 307
    .line 308
    move-result-object p0

    .line 309
    if-eqz p0, :cond_1a

    .line 310
    .line 311
    iget-boolean p1, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y:Z

    .line 312
    .line 313
    if-nez p1, :cond_13

    .line 314
    .line 315
    iget-object p1, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 316
    .line 317
    if-eqz p1, :cond_12

    .line 318
    .line 319
    iget-object p1, p1, Lq8/tb;->f0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 320
    .line 321
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 322
    .line 323
    .line 324
    move-result p1

    .line 325
    new-instance v0, Ljava/lang/StringBuilder;

    .line 326
    .line 327
    const-string v1, "launchSearchFilterMode(): after layout, fragment root view padding: "

    .line 328
    .line 329
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object p1

    .line 339
    const-string v0, "PlaylistFragment"

    .line 340
    .line 341
    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 342
    .line 343
    .line 344
    move-result p1

    .line 345
    invoke-static {p1}, LNj/K;->c(I)V

    .line 346
    .line 347
    .line 348
    goto :goto_9

    .line 349
    :cond_12
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    throw v3

    .line 353
    :cond_13
    iget-object p1, p0, Lq8/R1;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 354
    .line 355
    const v0, 0x7f0a0884

    .line 356
    .line 357
    .line 358
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object p1

    .line 362
    instance-of v0, p1, Ljava/lang/Integer;

    .line 363
    .line 364
    if-eqz v0, :cond_14

    .line 365
    .line 366
    move-object v3, p1

    .line 367
    check-cast v3, Ljava/lang/Integer;

    .line 368
    .line 369
    :cond_14
    if-eqz v3, :cond_15

    .line 370
    .line 371
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 372
    .line 373
    .line 374
    move-result p1

    .line 375
    invoke-virtual {v2, p1, v7}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->u1(IZ)Landroid/animation/ObjectAnimator;

    .line 376
    .line 377
    .line 378
    :cond_15
    :goto_9
    iget-object p1, p0, Lq8/R1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 379
    .line 380
    invoke-virtual {p1}, Landroid/view/View;->performClick()Z

    .line 381
    .line 382
    .line 383
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 384
    .line 385
    .line 386
    move-result-object p1

    .line 387
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistSearchTerm()Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 391
    .line 392
    .line 393
    move-result-object p1

    .line 394
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistSearchTerm()Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object p1

    .line 398
    const/4 v0, 0x0

    .line 399
    iget-object p0, p0, Lq8/R1;->b0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 400
    .line 401
    invoke-virtual {p0, p1, v0}, Landroidx/appcompat/widget/SearchView;->s(Ljava/lang/CharSequence;Z)V

    .line 402
    .line 403
    .line 404
    goto :goto_a

    .line 405
    :cond_16
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/R1$a;

    .line 406
    .line 407
    invoke-direct {p1, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/R1$a;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 408
    .line 409
    .line 410
    invoke-virtual {p0, p1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 411
    .line 412
    .line 413
    goto :goto_a

    .line 414
    :cond_17
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    throw v3

    .line 418
    :cond_18
    const-string p0, "playlistPageController"

    .line 419
    .line 420
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    throw v3

    .line 424
    :cond_19
    new-instance p0, Ljava/util/concurrent/CancellationException;

    .line 425
    .line 426
    const-string p1, "recyclerView adapter is null. This should never happen!"

    .line 427
    .line 428
    invoke-direct {p0, p1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 429
    .line 430
    .line 431
    invoke-static {v1, p0}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 432
    .line 433
    .line 434
    :cond_1a
    :goto_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 435
    .line 436
    return-object p0

    .line 437
    :cond_1b
    const-string p0, "recyclerView"

    .line 438
    .line 439
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 440
    .line 441
    .line 442
    throw v3
.end method
