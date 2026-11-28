.class public final Lcom/apple/android/music/player/fragment/N0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

.field public final synthetic d:Lq8/Xf;

.field public final synthetic e:F

.field public final synthetic f:Lkotlin/jvm/internal/B;


# direct methods
.method public constructor <init>(ZLcom/apple/android/music/player/fragment/PlayerSongViewFragment;Lq8/Xf;FLkotlin/jvm/internal/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/N0;->b:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/N0;->c:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/N0;->d:Lq8/Xf;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/player/fragment/N0;->e:F

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/player/fragment/N0;->f:Lkotlin/jvm/internal/B;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-boolean v2, p0, Lcom/apple/android/music/player/fragment/N0;->a:Z

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iput-boolean v1, p0, Lcom/apple/android/music/player/fragment/N0;->a:Z

    .line 11
    .line 12
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/N0;->c:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    iget-boolean v4, p0, Lcom/apple/android/music/player/fragment/N0;->b:Z

    .line 16
    .line 17
    const/high16 v5, 0x3f800000    # 1.0f

    .line 18
    .line 19
    const/4 v6, 0x0

    .line 20
    if-eqz v4, :cond_4

    .line 21
    .line 22
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v0, v2, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->o0:Lq8/Z4;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v0, v0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/widget/ViewAnimator;->getOutAnimation()Landroid/view/animation/Animation;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    new-instance v1, Lcom/apple/android/music/player/fragment/N0$a;

    .line 39
    .line 40
    invoke-direct {v1, v2}, Lcom/apple/android/music/player/fragment/N0$a;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object v0, v2, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->o0:Lq8/Z4;

    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    iget-object v0, v0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 51
    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    invoke-virtual {v0}, Landroid/widget/ViewAnimator;->showNext()V

    .line 55
    .line 56
    .line 57
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/N0;->d:Lq8/Xf;

    .line 58
    .line 59
    if-eqz p0, :cond_3

    .line 60
    .line 61
    iget-object v0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 62
    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    invoke-virtual {v0}, Landroid/view/View;->getAlpha()F

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    :cond_3
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->b(Ljava/lang/Float;F)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_c

    .line 78
    .line 79
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 80
    .line 81
    invoke-virtual {p0, v5}, Landroid/view/View;->setAlpha(F)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_4
    iget-object v4, v2, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 86
    .line 87
    sget-object v7, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 88
    .line 89
    filled-new-array {v7}, [Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    iget v8, p0, Lcom/apple/android/music/player/fragment/N0;->e:F

    .line 94
    .line 95
    invoke-static {v4, v8, v7}, Lcom/apple/android/music/player/g1;->d(Lcom/apple/android/music/model/PlaybackItem;F[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    if-eqz v4, :cond_e

    .line 100
    .line 101
    sget-object v4, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 102
    .line 103
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/N0;->f:Lkotlin/jvm/internal/B;

    .line 104
    .line 105
    iget-boolean p0, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 106
    .line 107
    iget-object v4, v2, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->q0:Landroid/animation/Animator;

    .line 108
    .line 109
    if-eqz v4, :cond_5

    .line 110
    .line 111
    invoke-virtual {v4}, Landroid/animation/Animator;->cancel()V

    .line 112
    .line 113
    .line 114
    :cond_5
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isHidden()Z

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    const-string v7, "songViewBinding"

    .line 119
    .line 120
    if-nez v4, :cond_9

    .line 121
    .line 122
    const/4 v4, 0x3

    .line 123
    invoke-virtual {v2, v4}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    if-eqz v4, :cond_9

    .line 128
    .line 129
    iget-object v4, v2, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->o0:Lq8/Z4;

    .line 130
    .line 131
    if-eqz v4, :cond_6

    .line 132
    .line 133
    iget-object v4, v4, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_6
    move-object v4, v3

    .line 137
    :goto_0
    sget-object v8, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 138
    .line 139
    new-array v9, v1, [F

    .line 140
    .line 141
    aput v5, v9, v0

    .line 142
    .line 143
    invoke-static {v4, v8, v9}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    const v9, 0x10e0002

    .line 152
    .line 153
    .line 154
    invoke-virtual {v5, v9}, Landroid/content/res/Resources;->getInteger(I)I

    .line 155
    .line 156
    .line 157
    move-result v5

    .line 158
    int-to-long v9, v5

    .line 159
    invoke-virtual {v4, v9, v10}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 160
    .line 161
    .line 162
    new-instance v5, Landroid/view/animation/DecelerateInterpolator;

    .line 163
    .line 164
    invoke-direct {v5}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v4, v5}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 168
    .line 169
    .line 170
    iget-object v5, v2, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 171
    .line 172
    if-eqz v5, :cond_8

    .line 173
    .line 174
    iget-object v3, v5, Lq8/la;->g0:Lcom/google/android/material/card/MaterialCardView;

    .line 175
    .line 176
    new-array v5, v1, [F

    .line 177
    .line 178
    aput v6, v5, v0

    .line 179
    .line 180
    invoke-static {v3, v8, v5}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    const v6, 0x10e0001

    .line 189
    .line 190
    .line 191
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getInteger(I)I

    .line 192
    .line 193
    .line 194
    move-result v5

    .line 195
    int-to-long v5, v5

    .line 196
    invoke-virtual {v3, v5, v6}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 197
    .line 198
    .line 199
    new-instance v5, Landroid/view/animation/AccelerateInterpolator;

    .line 200
    .line 201
    invoke-direct {v5}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v3, v5}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 205
    .line 206
    .line 207
    if-eqz p0, :cond_7

    .line 208
    .line 209
    new-instance p0, Lcom/apple/android/music/player/fragment/F0;

    .line 210
    .line 211
    invoke-direct {p0, v2}, Lcom/apple/android/music/player/fragment/F0;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v3, p0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 215
    .line 216
    .line 217
    :cond_7
    new-instance p0, Landroid/animation/AnimatorSet;

    .line 218
    .line 219
    invoke-direct {p0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 220
    .line 221
    .line 222
    const/4 v5, 0x2

    .line 223
    new-array v5, v5, [Landroid/animation/Animator;

    .line 224
    .line 225
    aput-object v4, v5, v0

    .line 226
    .line 227
    aput-object v3, v5, v1

    .line 228
    .line 229
    invoke-virtual {p0, v5}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 230
    .line 231
    .line 232
    new-instance v0, Lcom/apple/android/music/player/fragment/E0;

    .line 233
    .line 234
    invoke-direct {v0, v2}, Lcom/apple/android/music/player/fragment/E0;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {p0, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0}, Landroid/animation/AnimatorSet;->start()V

    .line 241
    .line 242
    .line 243
    return-void

    .line 244
    :cond_8
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    throw v3

    .line 248
    :cond_9
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isHidden()Z

    .line 249
    .line 250
    .line 251
    move-result v0

    .line 252
    if-nez v0, :cond_a

    .line 253
    .line 254
    iget-object v0, v2, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->o0:Lq8/Z4;

    .line 255
    .line 256
    if-eqz v0, :cond_a

    .line 257
    .line 258
    iget-object v0, v0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 259
    .line 260
    if-eqz v0, :cond_a

    .line 261
    .line 262
    invoke-virtual {v0, v5}, Landroid/view/View;->setAlpha(F)V

    .line 263
    .line 264
    .line 265
    :cond_a
    iget-object v0, v2, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 266
    .line 267
    if-eqz v0, :cond_d

    .line 268
    .line 269
    iget-object v0, v0, Lq8/la;->g0:Lcom/google/android/material/card/MaterialCardView;

    .line 270
    .line 271
    invoke-virtual {v0, v6}, Landroid/view/View;->setAlpha(F)V

    .line 272
    .line 273
    .line 274
    if-eqz p0, :cond_c

    .line 275
    .line 276
    iget-object p0, v2, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->c0:Lcom/apple/android/music/player/E0;

    .line 277
    .line 278
    iget-object v0, v2, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 279
    .line 280
    if-eqz v0, :cond_b

    .line 281
    .line 282
    iget-object v1, v2, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 283
    .line 284
    iget-object v0, v0, Lq8/la;->Y:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 285
    .line 286
    invoke-virtual {v2, p0, v0, v1}, Lcom/apple/android/music/player/fragment/m;->F1(Lq8/w0;Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/model/PlaybackItem;)V

    .line 287
    .line 288
    .line 289
    return-void

    .line 290
    :cond_b
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    throw v3

    .line 294
    :cond_c
    return-void

    .line 295
    :cond_d
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    throw v3

    .line 299
    :cond_e
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 300
    .line 301
    return-void
.end method

.method public final bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/N0;->a()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method
