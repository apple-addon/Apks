.class public abstract Lcom/apple/android/music/player/fragment/m;
.super Lcom/apple/android/music/common/fragment/a;
.source "MusicApp"

# interfaces
.implements Lia/a$c;


# static fields
.field public static final Y:Ljava/util/LinkedList;


# instance fields
.field public H:Lq8/t2;

.field public L:Z

.field public M:Z

.field public Q:Landroid/util/Size;

.field public T:Landroid/animation/AnimatorSet;

.field public U:Z

.field public V:Landroid/os/Handler;

.field public W:Lcom/apple/android/music/player/fragment/m$j;

.field public X:Lcom/apple/android/music/player/fragment/m$a;

.field public a:Lcom/apple/android/music/player/e1;

.field public b:Lcom/apple/android/music/player/Y0;

.field public c:Lcom/apple/android/music/model/BaseContentItem;

.field public d:LN4/m;

.field public e:Lcom/apple/android/music/player/fragment/n;

.field public f:Z

.field public final g:Landroidx/databinding/k;

.field public h:Lcom/apple/android/music/player/fragment/m$e;

.field public j:Lcom/apple/android/music/player/fragment/m$f;

.field public k:Lcom/apple/android/music/player/fragment/m$g;

.field public l:Lcom/apple/android/music/player/fragment/m$h;

.field public x:Lcom/apple/android/music/player/fragment/m$i;

.field public y:LHh/f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/player/fragment/m;->Y:Ljava/util/LinkedList;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/fragment/a;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/databinding/k;

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    invoke-direct {v0, v1}, Landroidx/databinding/k;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/m;->g:Landroidx/databinding/k;

    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/player/fragment/m$d;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/fragment/m$d;-><init>(Lcom/apple/android/music/player/fragment/m;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroidx/databinding/a;->addOnPropertyChangedCallback(Landroidx/databinding/h$a;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/m;->U:Z

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public A1(Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->H:Lq8/t2;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p1, Lq8/t2;->s0:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lq8/t2;->r0(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->H:Lq8/t2;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final B1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->H:Lq8/t2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lq8/t2;->t0(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    instance-of v0, v2, Lk/d;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    check-cast v2, Lk/d;

    .line 21
    .line 22
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v2, "SharePlaySessionManagerFragment"

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, LWa/d;

    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    invoke-static {v0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    const/4 v0, 0x0

    .line 46
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/m;->M:Z

    .line 47
    .line 48
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->X:Lcom/apple/android/music/player/fragment/m$a;

    .line 49
    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Lcom/apple/android/music/player/X;->b()LZ9/a;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    if-eqz v0, :cond_1

    .line 61
    .line 62
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/m;->X:Lcom/apple/android/music/player/fragment/m$a;

    .line 63
    .line 64
    invoke-interface {v0, v2}, LZ9/a;->f(LZ9/a$a;)V

    .line 65
    .line 66
    .line 67
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/m;->X:Lcom/apple/android/music/player/fragment/m$a;

    .line 68
    .line 69
    :cond_1
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/ChromecastHelper;->isChromecastEnabled()Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/m;->I1(Z)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final C1()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->H1()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 5
    .line 6
    const v0, 0x7f0a0a47

    .line 7
    .line 8
    .line 9
    const-wide/16 v1, 0xbb8

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public abstract D1()V
.end method

.method public final E1(ZLandroid/util/Size;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v5, p2

    .line 6
    .line 7
    const/4 v10, 0x2

    .line 8
    const/4 v11, 0x1

    .line 9
    const/4 v12, 0x0

    .line 10
    iget-boolean v2, v0, Lcom/apple/android/music/player/fragment/m;->L:Z

    .line 11
    .line 12
    if-ne v2, v1, :cond_0

    .line 13
    .line 14
    iget-object v2, v0, Lcom/apple/android/music/player/fragment/m;->Q:Landroid/util/Size;

    .line 15
    .line 16
    if-eq v5, v2, :cond_c

    .line 17
    .line 18
    invoke-virtual {v5, v2}, Landroid/util/Size;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    goto/16 :goto_7

    .line 25
    .line 26
    :cond_0
    iput-boolean v1, v0, Lcom/apple/android/music/player/fragment/m;->L:Z

    .line 27
    .line 28
    iput-object v5, v0, Lcom/apple/android/music/player/fragment/m;->Q:Landroid/util/Size;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/m;->u1()Landroid/view/TextureView;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/m;->m1()Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    if-eqz v7, :cond_c

    .line 39
    .line 40
    if-nez v3, :cond_1

    .line 41
    .line 42
    goto/16 :goto_7

    .line 43
    .line 44
    :cond_1
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    .line 53
    .line 54
    .line 55
    move-result v8

    .line 56
    invoke-virtual {v7}, Landroid/view/View;->getHeight()I

    .line 57
    .line 58
    .line 59
    move-result v9

    .line 60
    invoke-virtual {v5}, Landroid/util/Size;->getWidth()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-ne v4, v2, :cond_3

    .line 65
    .line 66
    invoke-virtual {v5}, Landroid/util/Size;->getHeight()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-ne v6, v2, :cond_3

    .line 71
    .line 72
    invoke-virtual {v5}, Landroid/util/Size;->getWidth()I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-ne v8, v2, :cond_3

    .line 77
    .line 78
    invoke-virtual {v5}, Landroid/util/Size;->getHeight()I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-eq v9, v2, :cond_2

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    move v2, v12

    .line 86
    goto :goto_1

    .line 87
    :cond_3
    :goto_0
    move v2, v11

    .line 88
    :goto_1
    iget-boolean v13, v0, Lcom/apple/android/music/player/fragment/m;->U:Z

    .line 89
    .line 90
    const/4 v15, 0x0

    .line 91
    if-nez v13, :cond_8

    .line 92
    .line 93
    if-eqz v2, :cond_8

    .line 94
    .line 95
    sget-object v2, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 96
    .line 97
    if-eqz v1, :cond_4

    .line 98
    .line 99
    move v13, v15

    .line 100
    goto :goto_2

    .line 101
    :cond_4
    const/high16 v13, 0x3f800000    # 1.0f

    .line 102
    .line 103
    :goto_2
    new-array v14, v11, [F

    .line 104
    .line 105
    aput v13, v14, v12

    .line 106
    .line 107
    invoke-static {v3, v2, v14}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 108
    .line 109
    .line 110
    move-result-object v13

    .line 111
    if-eqz v1, :cond_5

    .line 112
    .line 113
    const/high16 v14, 0x3f800000    # 1.0f

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_5
    move v14, v15

    .line 117
    :goto_3
    new-array v15, v11, [F

    .line 118
    .line 119
    aput v14, v15, v12

    .line 120
    .line 121
    invoke-static {v7, v2, v15}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 122
    .line 123
    .line 124
    move-result-object v14

    .line 125
    new-array v2, v10, [F

    .line 126
    .line 127
    fill-array-data v2, :array_0

    .line 128
    .line 129
    .line 130
    invoke-static {v2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 131
    .line 132
    .line 133
    move-result-object v15

    .line 134
    new-instance v2, Lcom/apple/android/music/player/fragment/m$b;

    .line 135
    .line 136
    invoke-direct/range {v2 .. v9}, Lcom/apple/android/music/player/fragment/m$b;-><init>(Lcom/apple/android/music/player/PlayerTransitionImageView;ILandroid/util/Size;ILandroid/view/TextureView;II)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v15, v2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 140
    .line 141
    .line 142
    if-nez v1, :cond_6

    .line 143
    .line 144
    invoke-virtual {v3, v12}, Lcom/apple/android/music/player/PlayerTransitionImageView;->setVisibility(I)V

    .line 145
    .line 146
    .line 147
    new-instance v2, Landroid/view/animation/AccelerateInterpolator;

    .line 148
    .line 149
    invoke-direct {v2}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v13, v2}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 153
    .line 154
    .line 155
    new-instance v2, Landroid/view/animation/DecelerateInterpolator;

    .line 156
    .line 157
    invoke-direct {v2}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v14, v2}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 161
    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_6
    new-instance v2, Landroid/view/animation/DecelerateInterpolator;

    .line 165
    .line 166
    invoke-direct {v2}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v13, v2}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 170
    .line 171
    .line 172
    new-instance v2, Landroid/view/animation/AccelerateInterpolator;

    .line 173
    .line 174
    invoke-direct {v2}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v14, v2}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 178
    .line 179
    .line 180
    :goto_4
    new-instance v2, Landroid/animation/AnimatorSet;

    .line 181
    .line 182
    invoke-direct {v2}, Landroid/animation/AnimatorSet;-><init>()V

    .line 183
    .line 184
    .line 185
    const/4 v4, 0x3

    .line 186
    new-array v4, v4, [Landroid/animation/Animator;

    .line 187
    .line 188
    aput-object v13, v4, v12

    .line 189
    .line 190
    aput-object v14, v4, v11

    .line 191
    .line 192
    aput-object v15, v4, v10

    .line 193
    .line 194
    invoke-virtual {v2, v4}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 195
    .line 196
    .line 197
    new-instance v4, Lcom/apple/android/music/player/fragment/m$c;

    .line 198
    .line 199
    invoke-direct {v4, v0, v1, v3}, Lcom/apple/android/music/player/fragment/m$c;-><init>(Lcom/apple/android/music/player/fragment/m;ZLcom/apple/android/music/player/PlayerTransitionImageView;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v2, v4}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 203
    .line 204
    .line 205
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/m;->T:Landroid/animation/AnimatorSet;

    .line 206
    .line 207
    if-eqz v1, :cond_7

    .line 208
    .line 209
    invoke-virtual {v1}, Landroid/animation/AnimatorSet;->cancel()V

    .line 210
    .line 211
    .line 212
    :cond_7
    iput-object v2, v0, Lcom/apple/android/music/player/fragment/m;->T:Landroid/animation/AnimatorSet;

    .line 213
    .line 214
    invoke-virtual {v2}, Landroid/animation/AnimatorSet;->start()V

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :cond_8
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    invoke-virtual/range {p2 .. p2}, Landroid/util/Size;->getWidth()I

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    iput v2, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 227
    .line 228
    invoke-virtual/range {p2 .. p2}, Landroid/util/Size;->getHeight()I

    .line 229
    .line 230
    .line 231
    move-result v2

    .line 232
    iput v2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 233
    .line 234
    invoke-virtual {v3, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v7}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-virtual/range {p2 .. p2}, Landroid/util/Size;->getWidth()I

    .line 242
    .line 243
    .line 244
    move-result v2

    .line 245
    iput v2, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 246
    .line 247
    invoke-virtual/range {p2 .. p2}, Landroid/util/Size;->getHeight()I

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    iput v2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 252
    .line 253
    invoke-virtual {v7, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 254
    .line 255
    .line 256
    if-eqz v1, :cond_9

    .line 257
    .line 258
    const/4 v12, 0x4

    .line 259
    :cond_9
    invoke-virtual {v3, v12}, Lcom/apple/android/music/player/PlayerTransitionImageView;->setVisibility(I)V

    .line 260
    .line 261
    .line 262
    if-eqz v1, :cond_a

    .line 263
    .line 264
    move v0, v15

    .line 265
    goto :goto_5

    .line 266
    :cond_a
    const/high16 v0, 0x3f800000    # 1.0f

    .line 267
    .line 268
    :goto_5
    invoke-virtual {v3, v0}, Landroid/view/View;->setAlpha(F)V

    .line 269
    .line 270
    .line 271
    if-eqz v1, :cond_b

    .line 272
    .line 273
    const/high16 v14, 0x3f800000    # 1.0f

    .line 274
    .line 275
    goto :goto_6

    .line 276
    :cond_b
    move v14, v15

    .line 277
    :goto_6
    invoke-virtual {v7, v14}, Landroid/view/View;->setAlpha(F)V

    .line 278
    .line 279
    .line 280
    :cond_c
    :goto_7
    return-void

    .line 281
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final F1(Lq8/w0;Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/model/PlaybackItem;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/common/CustomImageView;->k()V

    .line 15
    .line 16
    .line 17
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionPersistentId()J

    .line 22
    .line 23
    .line 24
    move-result-wide v2

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    const-string v0, "content://"

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    sget-object v0, Li7/f;->INSTANCE:Li7/f;

    .line 36
    .line 37
    invoke-virtual {v0, v2, v3}, Li7/f;->g(J)Ljava/io/InputStream;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    :cond_1
    move-object v2, p1

    .line 44
    move-object v3, p2

    .line 45
    move-object v4, p3

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    invoke-static {v2, v3}, Li7/a;->i(J)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-nez v0, :cond_1

    .line 52
    .line 53
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->y:LHh/f;

    .line 54
    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 58
    .line 59
    .line 60
    :cond_3
    const/4 v0, 0x0

    .line 61
    invoke-virtual {p2, v0}, Lcom/apple/android/music/common/CustomImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p3}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 65
    .line 66
    .line 67
    move-result-wide v2

    .line 68
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    invoke-virtual {p0, v0, v2, v3}, Lcom/apple/android/music/player/fragment/m;->l1(IJ)Lzh/m;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v0, v2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    new-instance v7, Lcom/apple/android/music/player/fragment/f;

    .line 85
    .line 86
    invoke-direct {v7, p0, p1, p2, p3}, Lcom/apple/android/music/player/fragment/f;-><init>(Lcom/apple/android/music/player/fragment/m;Lq8/w0;Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/model/PlaybackItem;)V

    .line 87
    .line 88
    .line 89
    move-object v3, v1

    .line 90
    new-instance v1, Lcom/apple/android/music/player/fragment/g;

    .line 91
    .line 92
    move-object v2, p0

    .line 93
    move-object v4, p1

    .line 94
    move-object v5, p2

    .line 95
    move-object v6, p3

    .line 96
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/player/fragment/g;-><init>(Lcom/apple/android/music/player/fragment/m;Ljava/lang/String;Lq8/w0;Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/model/PlaybackItem;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v7, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    iput-object p0, v2, Lcom/apple/android/music/player/fragment/m;->y:LHh/f;

    .line 104
    .line 105
    return-void

    .line 106
    :goto_0
    const/4 v5, 0x1

    .line 107
    const/4 v6, 0x0

    .line 108
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/player/g1;->i(Ljava/lang/String;Lq8/w0;Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/model/PlaybackItem;ZLcom/apple/android/music/player/fragment/I0;)V

    .line 109
    .line 110
    .line 111
    :cond_4
    :goto_1
    return-void
.end method

.method public final G1()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->t1()Lcom/apple/android/music/common/views/CustomTextView;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->s1()Lcom/apple/android/music/common/views/CustomTextView;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/views/CustomTextView;->setBlockAccessibilityAnnounceForMarquee(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/apple/android/music/common/views/CustomTextView;->setBlockAccessibilityAnnounceForMarquee(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v2}, Landroid/view/View;->setSelected(Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/view/View;->setSelected(Z)V

    .line 20
    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/views/CustomTextView;->setBlockAccessibilityAnnounceForMarquee(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v2}, Lcom/apple/android/music/common/views/CustomTextView;->setBlockAccessibilityAnnounceForMarquee(Z)V

    .line 27
    .line 28
    .line 29
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/m;->W:Lcom/apple/android/music/player/fragment/m$j;

    .line 30
    .line 31
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/views/CustomTextView;->setMarqueeListener(Lcom/apple/android/music/common/views/CustomTextView$e;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->W:Lcom/apple/android/music/player/fragment/m$j;

    .line 35
    .line 36
    invoke-virtual {v1, p0}, Lcom/apple/android/music/common/views/CustomTextView;->setMarqueeListener(Lcom/apple/android/music/common/views/CustomTextView$e;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final H1()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->t1()Lcom/apple/android/music/common/views/CustomTextView;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->s1()Lcom/apple/android/music/common/views/CustomTextView;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/views/CustomTextView;->setMarqueeListener(Lcom/apple/android/music/common/views/CustomTextView$e;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/apple/android/music/common/views/CustomTextView;->setMarqueeListener(Lcom/apple/android/music/common/views/CustomTextView$e;)V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 17
    .line 18
    const v3, 0x7f0a0a47

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 25
    .line 26
    const v2, 0x7f0a01ef

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x0

    .line 33
    invoke-virtual {v0, p0}, Landroid/view/View;->setSelected(Z)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p0}, Landroid/view/View;->setSelected(Z)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final I1(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->n1()Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/m;->M:Z

    .line 8
    .line 9
    const/4 v1, 0x4

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    if-eqz p1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->n1()Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0, v1}, Landroidx/mediarouter/app/c;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    :cond_2
    return-void
.end method

.method public final J1(Landroid/os/Bundle;)V
    .locals 7

    .line 1
    invoke-static {p1}, Lcom/apple/android/music/playback/PlaybackExtras;->readPlaybackFormat(Landroid/os/Bundle;)Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getBitDepth()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v2, v1

    .line 14
    :goto_0
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getSampleRate()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move v3, v1

    .line 22
    :goto_1
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getCodecMimeType()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_2

    .line 29
    :cond_2
    const/4 v0, 0x0

    .line 30
    :goto_2
    const-string v4, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_AUDIO_VARIANT"

    .line 31
    .line 32
    invoke-virtual {p1, v4, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    sget-object v1, Lcom/apple/android/music/model/AudioCapability;->Undefined:Lcom/apple/android/music/model/AudioCapability;

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/apple/android/music/model/AudioCapability;->getValue()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    if-eqz v5, :cond_3

    .line 47
    .line 48
    invoke-virtual {v5}, LJ4/B;->i0()Lz3/y;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    iget-object v6, v6, Lz3/y;->J:Landroid/os/Bundle;

    .line 53
    .line 54
    if-eqz v6, :cond_3

    .line 55
    .line 56
    invoke-virtual {v5}, LJ4/B;->i0()Lz3/y;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    iget-object v4, v4, Lz3/y;->J:Landroid/os/Bundle;

    .line 61
    .line 62
    const-string v5, "com.apple.android.music.playback.metadata.METADATA_KEY_AUDIO_FLAVOR"

    .line 63
    .line 64
    invoke-virtual {v1}, Lcom/apple/android/music/model/AudioCapability;->getValue()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    invoke-virtual {v4, v5, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 73
    .line 74
    iput v2, v1, Lcom/apple/android/music/player/Y0;->T:I

    .line 75
    .line 76
    const/16 v2, 0x1e

    .line 77
    .line 78
    invoke-virtual {v1, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 79
    .line 80
    .line 81
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 82
    .line 83
    iput v3, v1, Lcom/apple/android/music/player/Y0;->U:I

    .line 84
    .line 85
    const/16 v2, 0x1f

    .line 86
    .line 87
    invoke-virtual {v1, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 88
    .line 89
    .line 90
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 91
    .line 92
    iput-object v0, v1, Lcom/apple/android/music/player/Y0;->V:Ljava/lang/String;

    .line 93
    .line 94
    const/16 v0, 0x51

    .line 95
    .line 96
    invoke-virtual {v1, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 100
    .line 101
    iput p1, v0, Lcom/apple/android/music/player/Y0;->W:I

    .line 102
    .line 103
    const/16 p1, 0x21

    .line 104
    .line 105
    invoke-virtual {v0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 109
    .line 110
    iput v4, p1, Lcom/apple/android/music/player/Y0;->X:I

    .line 111
    .line 112
    const/16 v0, 0x20

    .line 113
    .line 114
    invoke-virtual {p1, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 115
    .line 116
    .line 117
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 118
    .line 119
    invoke-virtual {p0}, Landroidx/databinding/a;->notifyChange()V

    .line 120
    .line 121
    .line 122
    return-void
.end method

.method public final K1()V
    .locals 4

    .line 1
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, LJ4/B;->g()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 21
    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, LJ4/B;->getCurrentPosition()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    iget-boolean v2, p0, Lcom/apple/android/music/player/e1;->X:Z

    .line 29
    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iput-wide v0, p0, Lcom/apple/android/music/player/e1;->b0:J

    .line 34
    .line 35
    iget-object p0, p0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 36
    .line 37
    long-to-int v0, v0

    .line 38
    div-int/lit16 v0, v0, 0x3e8

    .line 39
    .line 40
    iput v0, p0, Lcom/apple/android/music/player/Y0;->b:I

    .line 41
    .line 42
    const/16 v0, 0x7a

    .line 43
    .line 44
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 45
    .line 46
    .line 47
    const/16 v0, 0x1c0

    .line 48
    .line 49
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 50
    .line 51
    .line 52
    const/16 v0, 0x7b

    .line 53
    .line 54
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 55
    .line 56
    .line 57
    const/16 v0, 0x1c1

    .line 58
    .line 59
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 60
    .line 61
    .line 62
    :cond_1
    :goto_0
    return-void
.end method

.method public final L1([Lwc/a;)V
    .locals 2

    .line 1
    array-length v0, p1

    .line 2
    array-length v0, p1

    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    array-length v0, p1

    .line 6
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->H:Lq8/t2;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Lq8/t2;->t0(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->H:Lq8/t2;

    .line 16
    .line 17
    array-length p1, p1

    .line 18
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const v1, 0x7f14079f

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v1, p1}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {v0, p0}, Lq8/t2;->u0(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public final M1(FII)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->u1()Landroid/view/TextureView;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    if-eqz p2, :cond_2

    .line 9
    .line 10
    if-nez p3, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    int-to-float p2, p2

    .line 14
    mul-float/2addr p2, p1

    .line 15
    int-to-float p1, p3

    .line 16
    div-float/2addr p2, p1

    .line 17
    invoke-virtual {p0, p2}, Lcom/apple/android/music/player/fragment/m;->i1(F)Landroid/util/Size;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/4 p2, 0x1

    .line 22
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/player/fragment/m;->E1(ZLandroid/util/Size;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->p1()Landroid/util/Size;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Landroid/util/Size;->getWidth()I

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    if-lez p2, :cond_3

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/util/Size;->getHeight()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    if-lez p2, :cond_3

    .line 41
    .line 42
    const/4 p2, 0x0

    .line 43
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/player/fragment/m;->E1(ZLandroid/util/Size;)V

    .line 44
    .line 45
    .line 46
    :cond_3
    :goto_1
    return-void
.end method

.method public abstract f1()V
.end method

.method public final g1()V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->g:Landroidx/databinding/k;

    .line 2
    .line 3
    iget v0, p0, Landroidx/databinding/k;->a:I

    .line 4
    .line 5
    add-int/lit8 v1, v0, -0x1

    .line 6
    .line 7
    if-eq v1, v0, :cond_0

    .line 8
    .line 9
    iput v1, p0, Landroidx/databinding/k;->a:I

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/databinding/a;->notifyChange()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final h1(I)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    instance-of v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    check-cast p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    iget p0, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, -0x1

    .line 21
    :goto_0
    if-ne p0, p1, :cond_1

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method public abstract i1(F)Landroid/util/Size;
.end method

.method public final j1()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "owner"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v0}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-interface {v0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v3, "factory"

    .line 23
    .line 24
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v3, "defaultCreationExtras"

    .line 28
    .line 29
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    new-instance v3, Lu3/d;

    .line 33
    .line 34
    invoke-direct {v3, v1, v2, v0}, Lu3/d;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 35
    .line 36
    .line 37
    const-class v0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 38
    .line 39
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-eqz v1, :cond_7

    .line 48
    .line 49
    const-string v2, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 50
    .line 51
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v3, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->getSharePlayConnected()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_6

    .line 66
    .line 67
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1}, Lcom/apple/android/music/player/X;->b()LZ9/a;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-interface {v1}, LZ9/a;->d()[Lwc/a;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    array-length v3, v2

    .line 80
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    array-length v3, v2

    .line 84
    if-lez v3, :cond_5

    .line 85
    .line 86
    iget-boolean v3, p0, Lcom/apple/android/music/player/fragment/m;->M:Z

    .line 87
    .line 88
    if-nez v3, :cond_4

    .line 89
    .line 90
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/m;->X:Lcom/apple/android/music/player/fragment/m$a;

    .line 91
    .line 92
    if-nez v3, :cond_0

    .line 93
    .line 94
    new-instance v3, Lcom/apple/android/music/player/fragment/m$a;

    .line 95
    .line 96
    invoke-direct {v3, p0}, Lcom/apple/android/music/player/fragment/m$a;-><init>(Lcom/apple/android/music/player/fragment/m;)V

    .line 97
    .line 98
    .line 99
    iput-object v3, p0, Lcom/apple/android/music/player/fragment/m;->X:Lcom/apple/android/music/player/fragment/m$a;

    .line 100
    .line 101
    invoke-interface {v1, v3}, LZ9/a;->a(LZ9/a$a;)V

    .line 102
    .line 103
    .line 104
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v0, v1}, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->getRouteTypeString(Landroid/content/Context;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    const/4 v1, 0x1

    .line 113
    iput-boolean v1, p0, Lcom/apple/android/music/player/fragment/m;->M:Z

    .line 114
    .line 115
    array-length v1, v2

    .line 116
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/m;->H:Lq8/t2;

    .line 121
    .line 122
    invoke-virtual {v3, v1}, Lq8/t2;->t0(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->H:Lq8/t2;

    .line 126
    .line 127
    array-length v3, v2

    .line 128
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    const v4, 0x7f14079f

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0, v4, v3}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    invoke-virtual {v1, v3}, Lq8/t2;->u0(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    array-length v1, v2

    .line 147
    const/4 v3, 0x0

    .line 148
    :goto_0
    if-ge v3, v1, :cond_3

    .line 149
    .line 150
    aget-object v4, v2, v3

    .line 151
    .line 152
    iget-boolean v5, v4, Lwc/a;->e:Z

    .line 153
    .line 154
    if-eqz v5, :cond_2

    .line 155
    .line 156
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    iget-object v2, v4, Lwc/a;->d:Ljava/lang/String;

    .line 161
    .line 162
    if-nez v1, :cond_1

    .line 163
    .line 164
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->H:Lq8/t2;

    .line 165
    .line 166
    const v3, 0x7f1409c5

    .line 167
    .line 168
    .line 169
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-virtual {p0, v3, v0}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-virtual {v1, v0}, Lq8/t2;->v0(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->H:Lq8/t2;

    .line 182
    .line 183
    const v1, 0x7f1409c1

    .line 184
    .line 185
    .line 186
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    invoke-virtual {p0, v1, v2}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    invoke-virtual {v0, v1}, Lq8/t2;->v0(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    goto :goto_1

    .line 198
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 199
    .line 200
    goto :goto_0

    .line 201
    :cond_3
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->H:Lq8/t2;

    .line 202
    .line 203
    iget-object v0, v0, Lq8/t2;->i0:Landroid/widget/LinearLayout;

    .line 204
    .line 205
    new-instance v1, Lcom/apple/android/music/player/fragment/l;

    .line 206
    .line 207
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/fragment/l;-><init>(Lcom/apple/android/music/player/fragment/m;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 211
    .line 212
    .line 213
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/ChromecastHelper;->isChromecastEnabled()Z

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/m;->I1(Z)V

    .line 218
    .line 219
    .line 220
    return-void

    .line 221
    :cond_4
    invoke-virtual {p0, v2}, Lcom/apple/android/music/player/fragment/m;->L1([Lwc/a;)V

    .line 222
    .line 223
    .line 224
    return-void

    .line 225
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->B1()V

    .line 226
    .line 227
    .line 228
    return-void

    .line 229
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->B1()V

    .line 230
    .line 231
    .line 232
    return-void

    .line 233
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 234
    .line 235
    const-string v0, "Local and anonymous classes can not be ViewModels"

    .line 236
    .line 237
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    throw p0
.end method

.method public final k1()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const v1, 0x7f050007

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->x1()Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    instance-of p0, v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 36
    .line 37
    if-eqz p0, :cond_1

    .line 38
    .line 39
    check-cast v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 40
    .line 41
    iget-object p0, v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 42
    .line 43
    iget-object p0, p0, Lq8/Z4;->e0:Landroid/view/View;

    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/view/View;->getAlpha()F

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    const/high16 v1, 0x3f800000    # 1.0f

    .line 50
    .line 51
    cmpl-float v0, v0, v1

    .line 52
    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p0, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    new-instance v0, Landroid/view/animation/AccelerateInterpolator;

    .line 64
    .line 65
    invoke-direct {v0}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v0}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-virtual {p0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 73
    .line 74
    .line 75
    :cond_1
    return-void
.end method

.method public final l1(IJ)Lzh/m;
    .locals 7

    .line 1
    new-instance v5, Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v5, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {p1, v1}, LF9/o;->i(ILjava/lang/String;)LM6/d;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    sget-object v1, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 22
    .line 23
    const-string v2, "observable is null"

    .line 24
    .line 25
    invoke-static {v1, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    new-instance v6, LKh/t;

    .line 29
    .line 30
    invoke-direct {v6, v1, v0}, LKh/t;-><init>(Lzh/i;Ljava/lang/Boolean;)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Lcom/apple/android/music/player/fragment/h;

    .line 34
    .line 35
    move-object v1, p0

    .line 36
    move v4, p1

    .line 37
    move-wide v2, p2

    .line 38
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/fragment/h;-><init>(Lcom/apple/android/music/player/fragment/m;JILjava/util/concurrent/atomic/AtomicReference;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v6, v0}, Lzh/m;->f(LDh/g;)LMh/i;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_0
    move-wide v2, p2

    .line 47
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 56
    .line 57
    invoke-virtual {p0, p1}, Lcom/apple/android/medialibrary/library/a;->q(Ljava/util/List;)Lzh/m;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    new-instance p1, Lcom/apple/android/music/player/fragment/i;

    .line 62
    .line 63
    invoke-direct {p1, v1, v5, v2, v3}, Lcom/apple/android/music/player/fragment/i;-><init>(LM6/d;Ljava/util/concurrent/atomic/AtomicReference;J)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, p1}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0
.end method

.method public abstract m1()Lcom/apple/android/music/player/PlayerTransitionImageView;
.end method

.method public abstract n1()Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;
.end method

.method public abstract o1()[Landroid/view/View;
.end method

.method public onBottomSheetSlide(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/apple/android/music/player/Y0;

    .line 5
    .line 6
    invoke-direct {p1}, Lcom/apple/android/music/player/Y0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 10
    .line 11
    new-instance p1, Lcom/apple/android/music/player/e1;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 18
    .line 19
    invoke-direct {p1, v0, v1}, Lcom/apple/android/music/player/e1;-><init>(Landroid/content/Context;Lcom/apple/android/music/player/Y0;)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 23
    .line 24
    new-instance p1, Lcom/apple/android/music/player/fragment/m$e;

    .line 25
    .line 26
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/m$e;-><init>(Lcom/apple/android/music/player/fragment/m;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/m;->h:Lcom/apple/android/music/player/fragment/m$e;

    .line 30
    .line 31
    new-instance p1, Lcom/apple/android/music/player/fragment/m$f;

    .line 32
    .line 33
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/m$f;-><init>(Lcom/apple/android/music/player/fragment/m;)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/m;->j:Lcom/apple/android/music/player/fragment/m$f;

    .line 37
    .line 38
    new-instance p1, Lcom/apple/android/music/player/fragment/m$g;

    .line 39
    .line 40
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/m$g;-><init>(Lcom/apple/android/music/player/fragment/m;)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/m;->k:Lcom/apple/android/music/player/fragment/m$g;

    .line 44
    .line 45
    new-instance p1, Lcom/apple/android/music/player/fragment/m$h;

    .line 46
    .line 47
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/m$h;-><init>(Lcom/apple/android/music/player/fragment/m;)V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/m;->l:Lcom/apple/android/music/player/fragment/m$h;

    .line 51
    .line 52
    new-instance p1, Lcom/apple/android/music/player/fragment/m$i;

    .line 53
    .line 54
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/m$i;-><init>(Lcom/apple/android/music/player/fragment/m;)V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/m;->x:Lcom/apple/android/music/player/fragment/m$i;

    .line 58
    .line 59
    new-instance p1, Lcom/apple/android/music/player/fragment/m$j;

    .line 60
    .line 61
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/m$j;-><init>(Lcom/apple/android/music/player/fragment/m;)V

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/m;->W:Lcom/apple/android/music/player/fragment/m$j;

    .line 65
    .line 66
    new-instance p1, Landroid/os/Handler;

    .line 67
    .line 68
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    new-instance v1, Lcom/apple/android/music/player/fragment/m$k;

    .line 73
    .line 74
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/fragment/m$k;-><init>(Lcom/apple/android/music/player/fragment/m;)V

    .line 75
    .line 76
    .line 77
    invoke-direct {p1, v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 78
    .line 79
    .line 80
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 81
    .line 82
    return-void
.end method

.method public onDestroyView()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->y:LHh/f;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/m;->y:LHh/f;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->h:Lcom/apple/android/music/player/fragment/m$e;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/m;->h:Lcom/apple/android/music/player/fragment/m$e;

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Llh/b;->l(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->j:Lcom/apple/android/music/player/fragment/m$f;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/m;->j:Lcom/apple/android/music/player/fragment/m$f;

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Llh/b;->l(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->k:Lcom/apple/android/music/player/fragment/m$g;

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/m;->k:Lcom/apple/android/music/player/fragment/m$g;

    .line 49
    .line 50
    invoke-virtual {v0, v2}, Llh/b;->l(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->l:Lcom/apple/android/music/player/fragment/m$h;

    .line 54
    .line 55
    if-eqz v0, :cond_4

    .line 56
    .line 57
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/m;->l:Lcom/apple/android/music/player/fragment/m$h;

    .line 62
    .line 63
    invoke-virtual {v0, v2}, Llh/b;->l(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->x:Lcom/apple/android/music/player/fragment/m$i;

    .line 67
    .line 68
    if-eqz v0, :cond_5

    .line 69
    .line 70
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/m;->x:Lcom/apple/android/music/player/fragment/m$i;

    .line 75
    .line 76
    invoke-virtual {v0, v2}, Llh/b;->l(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->d:LN4/m;

    .line 80
    .line 81
    if-eqz v0, :cond_6

    .line 82
    .line 83
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/m;->e:Lcom/apple/android/music/player/fragment/n;

    .line 84
    .line 85
    if-eqz v2, :cond_6

    .line 86
    .line 87
    invoke-virtual {v0, v2}, LN4/m;->j(LN4/m$a;)V

    .line 88
    .line 89
    .line 90
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/m;->d:LN4/m;

    .line 91
    .line 92
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->X:Lcom/apple/android/music/player/fragment/m$a;

    .line 98
    .line 99
    if-eqz v0, :cond_7

    .line 100
    .line 101
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {v0}, Lcom/apple/android/music/player/X;->b()LZ9/a;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    if-eqz v0, :cond_7

    .line 110
    .line 111
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/m;->X:Lcom/apple/android/music/player/fragment/m$a;

    .line 112
    .line 113
    invoke-interface {v0, v2}, LZ9/a;->f(LZ9/a$a;)V

    .line 114
    .line 115
    .line 116
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/m;->X:Lcom/apple/android/music/player/fragment/m$a;

    .line 117
    .line 118
    :cond_7
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_3

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->u1()Landroid/view/TextureView;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->u1()Landroid/view/TextureView;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    new-instance v1, Landroid/view/Surface;

    .line 28
    .line 29
    invoke-direct {v1, v0}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p1}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iget-object p1, p1, Lcom/apple/android/music/player/X;->b:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 43
    .line 44
    if-eqz p1, :cond_0

    .line 45
    .line 46
    invoke-interface {p1, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setVideoOutputSurface(Landroid/view/Surface;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->k1()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->C1()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->j1()V

    .line 56
    .line 57
    .line 58
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-eqz p1, :cond_1

    .line 63
    .line 64
    invoke-virtual {p1}, LJ4/B;->g()Landroid/os/Bundle;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/m;->J1(Landroid/os/Bundle;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isResumed()Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_2

    .line 76
    .line 77
    const/4 p1, 0x3

    .line 78
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-eqz p1, :cond_2

    .line 83
    .line 84
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->f1()V

    .line 85
    .line 86
    .line 87
    :cond_2
    return-void

    .line 88
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->o1()[Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-static {p0}, Lcom/apple/android/music/player/f1;->e([Landroid/view/View;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public onPause()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/m;->f:Z

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/m;->f:Z

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 26
    .line 27
    invoke-interface {v0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v0, v0, Lcom/apple/android/music/player/X;->b:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setVideoOutputSurface(Landroid/view/Surface;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->o1()[Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-static {p0}, Lcom/apple/android/music/player/f1;->e([Landroid/view/View;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public onResume()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onResume()V

    .line 2
    .line 3
    .line 4
    :goto_0
    sget-object v0, Lcom/apple/android/music/player/fragment/m;->Y:Ljava/util/LinkedList;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/LinkedList;->remove()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroid/graphics/SurfaceTexture;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/graphics/SurfaceTexture;->release()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/m;->f:Z

    .line 23
    .line 24
    const/4 v1, 0x3

    .line 25
    if-nez v0, :cond_5

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/m;->f:Z

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->u1()Landroid/view/TextureView;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    if-eqz v2, :cond_4

    .line 39
    .line 40
    invoke-virtual {p0, v1}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-nez v3, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_3

    .line 57
    .line 58
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    new-instance v3, Landroid/view/Surface;

    .line 64
    .line 65
    invoke-direct {v3, v2}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 66
    .line 67
    .line 68
    invoke-interface {v0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-eqz v0, :cond_2

    .line 73
    .line 74
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    iget-object v0, v0, Lcom/apple/android/music/player/X;->b:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 79
    .line 80
    if-eqz v0, :cond_2

    .line 81
    .line 82
    invoke-interface {v0, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setVideoOutputSurface(Landroid/view/Surface;)V

    .line 83
    .line 84
    .line 85
    :cond_2
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/m;->L:Z

    .line 86
    .line 87
    if-nez v0, :cond_3

    .line 88
    .line 89
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->D1()V

    .line 90
    .line 91
    .line 92
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->g1()V

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_4
    const/4 v0, 0x0

    .line 97
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/m;->f:Z

    .line 98
    .line 99
    :cond_5
    :goto_1
    invoke-virtual {p0, v1}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_6

    .line 104
    .line 105
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-nez v0, :cond_6

    .line 110
    .line 111
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->f1()V

    .line 112
    .line 113
    .line 114
    :cond_6
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/fragment/a;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->k1()V

    .line 5
    .line 6
    .line 7
    const p2, 0x7f0a08c3

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const v0, 0x7f0a013d

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const v1, 0x7f0a09e5

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    filled-new-array {v0, v1}, [Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const v2, 0x7f0a08c1

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    invoke-static {v1}, Landroidx/databinding/g;->c(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Lq8/t2;

    .line 50
    .line 51
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/m;->H:Lq8/t2;

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    if-eqz p2, :cond_1

    .line 55
    .line 56
    invoke-static {p2}, Landroidx/databinding/g;->c(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Lq8/t2;

    .line 61
    .line 62
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/m;->H:Lq8/t2;

    .line 63
    .line 64
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    const v2, 0x7f050016

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    const v2, 0x7f070073

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eqz v1, :cond_2

    .line 87
    .line 88
    invoke-virtual {p2}, Landroid/view/View;->getPaddingEnd()I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    int-to-float v1, v1

    .line 93
    sub-float/2addr v1, p1

    .line 94
    goto :goto_1

    .line 95
    :cond_2
    invoke-virtual {p2}, Landroid/view/View;->getPaddingEnd()I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    neg-int v1, v1

    .line 100
    int-to-float v1, v1

    .line 101
    add-float/2addr v1, p1

    .line 102
    :goto_1
    invoke-virtual {p2}, Landroid/view/View;->getPaddingTop()I

    .line 103
    .line 104
    .line 105
    move-result p2

    .line 106
    int-to-float p2, p2

    .line 107
    sub-float/2addr p2, p1

    .line 108
    const/4 p1, 0x0

    .line 109
    move v2, p1

    .line 110
    :goto_2
    const/4 v3, 0x2

    .line 111
    if-ge v2, v3, :cond_3

    .line 112
    .line 113
    aget-object v3, v0, v2

    .line 114
    .line 115
    invoke-virtual {v3, v1}, Landroid/view/View;->setTranslationX(F)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v3, p2}, Landroid/view/View;->setTranslationY(F)V

    .line 119
    .line 120
    .line 121
    add-int/lit8 v2, v2, 0x1

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_3
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->h:Lcom/apple/android/music/player/fragment/m$e;

    .line 129
    .line 130
    invoke-virtual {p2, p1, v0, p1}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 131
    .line 132
    .line 133
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->j:Lcom/apple/android/music/player/fragment/m$f;

    .line 138
    .line 139
    invoke-virtual {p2, p1, v0, p1}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 140
    .line 141
    .line 142
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->k:Lcom/apple/android/music/player/fragment/m$g;

    .line 147
    .line 148
    invoke-virtual {p2, p1, v0, p1}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 149
    .line 150
    .line 151
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->l:Lcom/apple/android/music/player/fragment/m$h;

    .line 156
    .line 157
    invoke-virtual {p2, p1, v0, p1}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 158
    .line 159
    .line 160
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->x:Lcom/apple/android/music/player/fragment/m$i;

    .line 165
    .line 166
    invoke-virtual {p2, p1, v0, p1}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 167
    .line 168
    .line 169
    const/4 p2, 0x1

    .line 170
    iput-boolean p2, p0, Lcom/apple/android/music/player/fragment/m;->f:Z

    .line 171
    .line 172
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->u1()Landroid/view/TextureView;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/m;->f:Z

    .line 177
    .line 178
    new-instance v0, Lcom/apple/android/music/player/fragment/o;

    .line 179
    .line 180
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/o;-><init>(Lcom/apple/android/music/player/fragment/m;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p2, v0}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getSharedElementEnterTransition()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p2

    .line 190
    instance-of v0, p2, Lv5/p;

    .line 191
    .line 192
    if-eqz v0, :cond_4

    .line 193
    .line 194
    check-cast p2, Lv5/p;

    .line 195
    .line 196
    new-instance p1, Lcom/apple/android/music/player/fragment/j;

    .line 197
    .line 198
    invoke-direct {p1, p0}, Lcom/apple/android/music/player/fragment/j;-><init>(Lcom/apple/android/music/player/fragment/m;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p2, p1}, Lv5/p;->a(Lv5/p$d;)V

    .line 202
    .line 203
    .line 204
    goto :goto_3

    .line 205
    :cond_4
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/m;->U:Z

    .line 206
    .line 207
    :goto_3
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->j1()V

    .line 208
    .line 209
    .line 210
    return-void
.end method

.method public abstract p1()Landroid/util/Size;
.end method

.method public abstract q1()LN8/e;
.end method

.method public abstract r1(Landroid/os/Message;)Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/Message;",
            ")",
            "Landroid/util/SparseArray<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end method

.method public abstract s1()Lcom/apple/android/music/common/views/CustomTextView;
.end method

.method public abstract t1()Lcom/apple/android/music/common/views/CustomTextView;
.end method

.method public abstract u1()Landroid/view/TextureView;
.end method

.method public abstract v1()Landroid/graphics/Matrix;
.end method

.method public final w1()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/ChromecastHelper;->isChromecastEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->n1()Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x4

    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 13
    .line 14
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v1, :cond_4

    .line 19
    .line 20
    invoke-static {v0}, LN4/m;->d(Landroid/content/Context;)LN4/m;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    iput-object v3, p0, Lcom/apple/android/music/player/fragment/m;->d:LN4/m;

    .line 25
    .line 26
    sget-object v3, Lce/a;->a:Ljava/util/ArrayList;

    .line 27
    .line 28
    const-string v3, "Must be called from the main thread."

    .line 29
    .line 30
    invoke-static {v3}, Lne/m;->d(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v3, "Must be called from the main thread."

    .line 34
    .line 35
    invoke-static {v3}, Lne/m;->d(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    sget-object v4, Lce/b;->n:Lge/b;

    .line 39
    .line 40
    invoke-static {v3}, Lne/m;->d(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :try_start_0
    invoke-static {v0}, Lce/b;->e(Landroid/content/Context;)Lce/b;

    .line 44
    .line 45
    .line 46
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    goto :goto_0

    .line 48
    :catch_0
    move-exception v3

    .line 49
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    sget-object v4, Lce/b;->n:Lge/b;

    .line 54
    .line 55
    const-string v5, "Failed to load module from Google Play services. Cast will not work properly. Might due to outdated Google Play services. Ignoring this failure silently."

    .line 56
    .line 57
    invoke-virtual {v4, v5, v3}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    :goto_0
    if-eqz v3, :cond_0

    .line 62
    .line 63
    invoke-virtual {v3}, Lce/b;->b()LN4/l;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    if-eqz v3, :cond_0

    .line 68
    .line 69
    invoke-virtual {v1, v3}, Landroidx/mediarouter/app/c;->setRouteSelector(LN4/l;)V

    .line 70
    .line 71
    .line 72
    :cond_0
    sget-object v3, Lce/a;->b:Ljava/lang/Object;

    .line 73
    .line 74
    monitor-enter v3

    .line 75
    :try_start_1
    sget-object v4, Lce/a;->a:Ljava/util/ArrayList;

    .line 76
    .line 77
    new-instance v5, Ljava/lang/ref/WeakReference;

    .line 78
    .line 79
    invoke-direct {v5, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 86
    sget-object v3, Lcom/google/android/gms/internal/cast/N2;->zzH:Lcom/google/android/gms/internal/cast/N2;

    .line 87
    .line 88
    invoke-static {v3}, Lcom/google/android/gms/internal/cast/t3;->a(Lcom/google/android/gms/internal/cast/N2;)V

    .line 89
    .line 90
    .line 91
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/m;->d:LN4/m;

    .line 92
    .line 93
    invoke-static {v0}, Lce/b;->e(Landroid/content/Context;)Lce/b;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    invoke-virtual {v4}, Lce/b;->b()LN4/l;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    const/4 v3, 0x0

    .line 105
    invoke-static {v4, v3}, LN4/m;->i(LN4/l;I)Z

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-eqz v4, :cond_2

    .line 110
    .line 111
    iget-boolean v4, p0, Lcom/apple/android/music/player/fragment/m;->M:Z

    .line 112
    .line 113
    if-eqz v4, :cond_1

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_1
    move v2, v3

    .line 117
    :cond_2
    :goto_1
    invoke-virtual {v1, v2}, Landroidx/mediarouter/app/c;->setVisibility(I)V

    .line 118
    .line 119
    .line 120
    new-instance v2, Lcom/apple/android/music/player/fragment/n;

    .line 121
    .line 122
    invoke-direct {v2, p0, v0, v1}, Lcom/apple/android/music/player/fragment/n;-><init>(Lcom/apple/android/music/player/fragment/m;Landroid/content/Context;Landroidx/mediarouter/app/c;)V

    .line 123
    .line 124
    .line 125
    iput-object v2, p0, Lcom/apple/android/music/player/fragment/m;->e:Lcom/apple/android/music/player/fragment/n;

    .line 126
    .line 127
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->d:LN4/m;

    .line 128
    .line 129
    invoke-static {v0}, Lce/b;->e(Landroid/content/Context;)Lce/b;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v0}, Lce/b;->b()LN4/l;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->e:Lcom/apple/android/music/player/fragment/n;

    .line 138
    .line 139
    const/4 v2, 0x2

    .line 140
    invoke-virtual {v1, v0, p0, v2}, LN4/m;->a(LN4/l;LN4/m$a;I)V

    .line 141
    .line 142
    .line 143
    goto :goto_2

    .line 144
    :catchall_0
    move-exception p0

    .line 145
    :try_start_2
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 146
    throw p0

    .line 147
    :cond_3
    if-eqz v1, :cond_4

    .line 148
    .line 149
    invoke-virtual {v1, v2}, Landroidx/mediarouter/app/c;->setVisibility(I)V

    .line 150
    .line 151
    .line 152
    :cond_4
    :goto_2
    return-void
.end method

.method public abstract x1()Z
.end method

.method public y1(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/fragment/app/o;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-ne v0, p1, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 18
    .line 19
    iget-object v0, p1, Lcom/apple/android/music/player/e1;->Z:Ljava/lang/Runnable;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    iput-object v0, p1, Lcom/apple/android/music/player/e1;->Z:Ljava/lang/Runnable;

    .line 28
    .line 29
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->H1()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->o1()[Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0}, Lcom/apple/android/music/player/f1;->e([Landroid/view/View;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public z1(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/fragment/app/o;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-ne v0, p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->C1()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isResumed()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->f1()V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method
