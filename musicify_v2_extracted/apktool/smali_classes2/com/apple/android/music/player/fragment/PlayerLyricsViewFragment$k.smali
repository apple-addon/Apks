.class public final Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Q1(I)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final a:Landroid/animation/ArgbEvaluator;

.field public final b:Landroid/animation/FloatEvaluator;

.field public final c:[I

.field public final d:[F

.field public final e:[I

.field public final f:[F

.field public final synthetic g:I

.field public final synthetic h:[F

.field public final synthetic j:Landroidx/fragment/app/o;

.field public final synthetic k:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;I[FLandroidx/fragment/app/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->k:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->g:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->h:[F

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->j:Landroidx/fragment/app/o;

    .line 11
    .line 12
    new-instance p2, Landroid/animation/ArgbEvaluator;

    .line 13
    .line 14
    invoke-direct {p2}, Landroid/animation/ArgbEvaluator;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->a:Landroid/animation/ArgbEvaluator;

    .line 18
    .line 19
    new-instance p2, Landroid/animation/FloatEvaluator;

    .line 20
    .line 21
    invoke-direct {p2}, Landroid/animation/FloatEvaluator;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->b:Landroid/animation/FloatEvaluator;

    .line 25
    .line 26
    iget-object p2, p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 27
    .line 28
    iget-object p2, p2, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 29
    .line 30
    invoke-virtual {p2}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->getBottomFadeColors()[I

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->c:[I

    .line 35
    .line 36
    iget-object p2, p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 37
    .line 38
    iget-object p2, p2, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 39
    .line 40
    invoke-virtual {p2}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->getBottomFadePositions()[F

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->d:[F

    .line 45
    .line 46
    iget-object p2, p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 47
    .line 48
    iget-object p2, p2, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 49
    .line 50
    invoke-virtual {p2}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->getEndFadeColors()[I

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->e:[I

    .line 55
    .line 56
    iget-object p1, p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 57
    .line 58
    iget-object p1, p1, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->getEndFadePositions()[F

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->f:[F

    .line 65
    .line 66
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 13

    .line 1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->a:Landroid/animation/ArgbEvaluator;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->b:Landroid/animation/FloatEvaluator;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->g:I

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->k:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 13
    .line 14
    iget-object v5, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->d:[F

    .line 15
    .line 16
    if-eqz v5, :cond_3

    .line 17
    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    iget-object v6, v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->u0:[I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v6, v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->w0:[I

    .line 24
    .line 25
    :goto_0
    array-length v7, v6

    .line 26
    new-array v7, v7, [I

    .line 27
    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    iget-object v8, v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->v0:[F

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    iget-object v8, v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->x0:[F

    .line 34
    .line 35
    :goto_1
    array-length v9, v8

    .line 36
    new-array v9, v9, [F

    .line 37
    .line 38
    move v10, v3

    .line 39
    :goto_2
    array-length v11, v6

    .line 40
    if-ge v10, v11, :cond_2

    .line 41
    .line 42
    iget-object v11, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->c:[I

    .line 43
    .line 44
    aget v11, v11, v10

    .line 45
    .line 46
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v11

    .line 50
    aget v12, v6, v10

    .line 51
    .line 52
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object v12

    .line 56
    invoke-virtual {v0, p1, v11, v12}, Landroid/animation/ArgbEvaluator;->evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v11

    .line 60
    check-cast v11, Ljava/lang/Integer;

    .line 61
    .line 62
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 63
    .line 64
    .line 65
    move-result v11

    .line 66
    aput v11, v7, v10

    .line 67
    .line 68
    aget v11, v5, v10

    .line 69
    .line 70
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 71
    .line 72
    .line 73
    move-result-object v11

    .line 74
    aget v12, v8, v10

    .line 75
    .line 76
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 77
    .line 78
    .line 79
    move-result-object v12

    .line 80
    invoke-virtual {v1, p1, v11, v12}, Landroid/animation/FloatEvaluator;->evaluate(FLjava/lang/Number;Ljava/lang/Number;)Ljava/lang/Float;

    .line 81
    .line 82
    .line 83
    move-result-object v11

    .line 84
    invoke-virtual {v11}, Ljava/lang/Float;->floatValue()F

    .line 85
    .line 86
    .line 87
    move-result v11

    .line 88
    aput v11, v9, v10

    .line 89
    .line 90
    add-int/lit8 v10, v10, 0x1

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_2
    iget-object v5, v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 94
    .line 95
    iget-object v5, v5, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 96
    .line 97
    invoke-virtual {v5, v7, v9}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b([I[F)V

    .line 98
    .line 99
    .line 100
    :cond_3
    iget-object v5, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->f:[F

    .line 101
    .line 102
    if-eqz v5, :cond_7

    .line 103
    .line 104
    iget-object v6, v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 105
    .line 106
    iget-object v6, v6, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 107
    .line 108
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 109
    .line 110
    .line 111
    move-result v6

    .line 112
    const/16 v7, 0x8

    .line 113
    .line 114
    if-eq v6, v7, :cond_7

    .line 115
    .line 116
    if-nez v2, :cond_4

    .line 117
    .line 118
    iget-object v6, v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->y0:[I

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_4
    iget-object v6, v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->A0:[I

    .line 122
    .line 123
    :goto_3
    array-length v7, v6

    .line 124
    new-array v7, v7, [I

    .line 125
    .line 126
    if-nez v2, :cond_5

    .line 127
    .line 128
    iget-object v8, v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->z0:[F

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_5
    iget-object v8, v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->B0:[F

    .line 132
    .line 133
    :goto_4
    array-length v9, v8

    .line 134
    new-array v9, v9, [F

    .line 135
    .line 136
    move v10, v3

    .line 137
    :goto_5
    array-length v11, v6

    .line 138
    if-ge v10, v11, :cond_6

    .line 139
    .line 140
    iget-object v11, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->e:[I

    .line 141
    .line 142
    aget v11, v11, v10

    .line 143
    .line 144
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object v11

    .line 148
    aget v12, v6, v10

    .line 149
    .line 150
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 151
    .line 152
    .line 153
    move-result-object v12

    .line 154
    invoke-virtual {v0, p1, v11, v12}, Landroid/animation/ArgbEvaluator;->evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v11

    .line 158
    check-cast v11, Ljava/lang/Integer;

    .line 159
    .line 160
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 161
    .line 162
    .line 163
    move-result v11

    .line 164
    aput v11, v7, v10

    .line 165
    .line 166
    aget v11, v5, v10

    .line 167
    .line 168
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 169
    .line 170
    .line 171
    move-result-object v11

    .line 172
    aget v12, v8, v10

    .line 173
    .line 174
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 175
    .line 176
    .line 177
    move-result-object v12

    .line 178
    invoke-virtual {v1, p1, v11, v12}, Landroid/animation/FloatEvaluator;->evaluate(FLjava/lang/Number;Ljava/lang/Number;)Ljava/lang/Float;

    .line 179
    .line 180
    .line 181
    move-result-object v11

    .line 182
    invoke-virtual {v11}, Ljava/lang/Float;->floatValue()F

    .line 183
    .line 184
    .line 185
    move-result v11

    .line 186
    aput v11, v9, v10

    .line 187
    .line 188
    add-int/lit8 v10, v10, 0x1

    .line 189
    .line 190
    goto :goto_5

    .line 191
    :cond_6
    iget-object v0, v4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 192
    .line 193
    iget-object v0, v0, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 194
    .line 195
    invoke-virtual {v0, v7, v9}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c([I[F)V

    .line 196
    .line 197
    .line 198
    :cond_7
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->h:[F

    .line 199
    .line 200
    aget v5, v0, v3

    .line 201
    .line 202
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 203
    .line 204
    .line 205
    move-result v5

    .line 206
    if-nez v5, :cond_9

    .line 207
    .line 208
    invoke-virtual {v4}, Landroidx/fragment/app/o;->isHidden()Z

    .line 209
    .line 210
    .line 211
    move-result v4

    .line 212
    if-nez v4, :cond_9

    .line 213
    .line 214
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$k;->j:Landroidx/fragment/app/o;

    .line 215
    .line 216
    check-cast p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 217
    .line 218
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 219
    .line 220
    iget-object p0, p0, Lq8/Z4;->e0:Landroid/view/View;

    .line 221
    .line 222
    if-nez v2, :cond_8

    .line 223
    .line 224
    move v2, p1

    .line 225
    goto :goto_6

    .line 226
    :cond_8
    const/high16 v2, 0x3f800000    # 1.0f

    .line 227
    .line 228
    sub-float/2addr v2, p1

    .line 229
    :goto_6
    aget v0, v0, v3

    .line 230
    .line 231
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    invoke-virtual {v1, p1, v0, v2}, Landroid/animation/FloatEvaluator;->evaluate(FLjava/lang/Number;Ljava/lang/Number;)Ljava/lang/Float;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 244
    .line 245
    .line 246
    move-result p1

    .line 247
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 248
    .line 249
    .line 250
    :cond_9
    return-void
.end method
