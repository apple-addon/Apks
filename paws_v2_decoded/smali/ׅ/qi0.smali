.class public final Lׅ/qi0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final p:F

.field public static final О:F


# instance fields
.field public A:F

.field public B:F

.field public H:F

.field public final K:Landroid/graphics/Rect;

.field public P:F

.field public X:J

.field public x:F

.field public final y:Landroid/view/animation/DecelerateInterpolator;

.field public А:F

.field public В:F

.field public К:F

.field public final Н:Landroid/graphics/Paint;

.field public Р:F

.field public Х:F

.field public р:F

.field public у:I

.field public х:F


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-wide v0, 0x3fe0c152382d7365L    # 0.5235987755982988

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    .line 7
    .line 8
    .line 9
    move-result-wide v2

    .line 10
    double-to-float v2, v2

    .line 11
    sput v2, Lׅ/qi0;->p:F

    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    double-to-float v0, v0

    .line 18
    sput v0, Lׅ/qi0;->О:F

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lׅ/qi0;->у:I

    .line 6
    .line 7
    new-instance v0, Landroid/graphics/Rect;

    .line 8
    .line 9
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lׅ/qi0;->K:Landroid/graphics/Rect;

    .line 13
    .line 14
    new-instance v0, Landroid/graphics/Paint;

    .line 15
    .line 16
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lׅ/qi0;->Н:Landroid/graphics/Paint;

    .line 20
    .line 21
    const/high16 v1, 0x3f000000    # 0.5f

    .line 22
    .line 23
    iput v1, p0, Lׅ/qi0;->P:F

    .line 24
    .line 25
    iput v1, p0, Lׅ/qi0;->р:F

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 29
    .line 30
    .line 31
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 37
    .line 38
    .line 39
    new-instance p1, Landroid/view/animation/DecelerateInterpolator;

    .line 40
    .line 41
    invoke-direct {p1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lׅ/qi0;->y:Landroid/view/animation/DecelerateInterpolator;

    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    iput v0, p0, Lׅ/qi0;->у:I

    .line 3
    .line 4
    const/16 v0, 0x64

    .line 5
    .line 6
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    const/16 v0, 0x2710

    .line 15
    .line 16
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    iput-wide v0, p0, Lׅ/qi0;->X:J

    .line 25
    .line 26
    int-to-float v0, p1

    .line 27
    const v1, 0x3ca3d70a    # 0.02f

    .line 28
    .line 29
    .line 30
    mul-float v0, v0, v1

    .line 31
    .line 32
    const v1, 0x3e19999a    # 0.15f

    .line 33
    .line 34
    .line 35
    add-float/2addr v0, v1

    .line 36
    iput v0, p0, Lׅ/qi0;->x:F

    .line 37
    .line 38
    const v0, 0x3e99999a    # 0.3f

    .line 39
    .line 40
    .line 41
    iput v0, p0, Lׅ/qi0;->А:F

    .line 42
    .line 43
    iget v0, p0, Lׅ/qi0;->B:F

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    iput v0, p0, Lׅ/qi0;->х:F

    .line 51
    .line 52
    div-int/lit8 v0, p1, 0x64

    .line 53
    .line 54
    mul-int v0, v0, p1

    .line 55
    .line 56
    int-to-float v0, v0

    .line 57
    const v1, 0x391d4952    # 1.5E-4f

    .line 58
    .line 59
    .line 60
    mul-float v0, v0, v1

    .line 61
    .line 62
    const/high16 v1, 0x40000000    # 2.0f

    .line 63
    .line 64
    div-float/2addr v0, v1

    .line 65
    const v1, 0x3ccccccd    # 0.025f

    .line 66
    .line 67
    .line 68
    add-float/2addr v0, v1

    .line 69
    const/high16 v1, 0x3f800000    # 1.0f

    .line 70
    .line 71
    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    iput v0, p0, Lׅ/qi0;->Х:F

    .line 76
    .line 77
    iget v0, p0, Lׅ/qi0;->А:F

    .line 78
    .line 79
    mul-int/lit8 p1, p1, 0x6

    .line 80
    .line 81
    int-to-float p1, p1

    .line 82
    const v1, 0x3727c5ac    # 1.0E-5f

    .line 83
    .line 84
    .line 85
    mul-float p1, p1, v1

    .line 86
    .line 87
    const/high16 v1, 0x3f000000    # 0.5f

    .line 88
    .line 89
    invoke-static {p1, v1}, Ljava/lang/Math;->min(FF)F

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    iput p1, p0, Lׅ/qi0;->A:F

    .line 98
    .line 99
    iput v1, p0, Lׅ/qi0;->р:F

    .line 100
    .line 101
    return-void
.end method

.method public final B()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/qi0;->K:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    int-to-float v0, v0

    .line 8
    const/high16 v1, 0x40000000    # 2.0f

    .line 9
    .line 10
    mul-float v0, v0, v1

    .line 11
    .line 12
    const/high16 v1, 0x3f000000    # 0.5f

    .line 13
    .line 14
    add-float/2addr v0, v1

    .line 15
    float-to-int v0, v0

    .line 16
    return v0
.end method

.method public final X(IIF)V
    .locals 4

    .line 1
    int-to-float v0, p1

    .line 2
    mul-float v0, v0, p3

    .line 3
    .line 4
    sget p3, Lׅ/qi0;->p:F

    .line 5
    .line 6
    div-float/2addr v0, p3

    .line 7
    sget v1, Lׅ/qi0;->О:F

    .line 8
    .line 9
    mul-float v2, v1, v0

    .line 10
    .line 11
    sub-float v2, v0, v2

    .line 12
    .line 13
    int-to-float p2, p2

    .line 14
    const/high16 v3, 0x3f400000    # 0.75f

    .line 15
    .line 16
    mul-float v3, v3, p2

    .line 17
    .line 18
    div-float/2addr v3, p3

    .line 19
    mul-float v1, v1, v3

    .line 20
    .line 21
    sub-float/2addr v3, v1

    .line 22
    iput v0, p0, Lׅ/qi0;->H:F

    .line 23
    .line 24
    const/4 p3, 0x0

    .line 25
    const/high16 v0, 0x3f800000    # 1.0f

    .line 26
    .line 27
    cmpl-float p3, v2, p3

    .line 28
    .line 29
    if-lez p3, :cond_0

    .line 30
    .line 31
    div-float/2addr v3, v2

    .line 32
    invoke-static {v3, v0}, Ljava/lang/Math;->min(FF)F

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    :cond_0
    iput v0, p0, Lׅ/qi0;->Р:F

    .line 37
    .line 38
    iget-object p3, p0, Lׅ/qi0;->K:Landroid/graphics/Rect;

    .line 39
    .line 40
    iget v0, p3, Landroid/graphics/Rect;->left:I

    .line 41
    .line 42
    iget v1, p3, Landroid/graphics/Rect;->top:I

    .line 43
    .line 44
    invoke-static {p2, v2}, Ljava/lang/Math;->min(FF)F

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    float-to-int p2, p2

    .line 49
    invoke-virtual {p3, v0, v1, p1, p2}, Landroid/graphics/Rect;->set(IIII)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final А()Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/qi0;->у:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final В(Landroid/graphics/Canvas;)Z
    .locals 11

    .line 1
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lׅ/qi0;->X:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    long-to-float v0, v0

    .line 9
    iget v1, p0, Lׅ/qi0;->x:F

    .line 10
    .line 11
    div-float/2addr v0, v1

    .line 12
    const/high16 v1, 0x3f800000    # 1.0f

    .line 13
    .line 14
    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-object v2, p0, Lׅ/qi0;->y:Landroid/view/animation/DecelerateInterpolator;

    .line 19
    .line 20
    invoke-virtual {v2, v0}, Landroid/view/animation/DecelerateInterpolator;->getInterpolation(F)F

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    iget v3, p0, Lׅ/qi0;->А:F

    .line 25
    .line 26
    iget v4, p0, Lׅ/qi0;->A:F

    .line 27
    .line 28
    invoke-static {v4, v3, v2, v3}, Lׅ/hw1;->X(FFFF)F

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    iput v3, p0, Lׅ/qi0;->В:F

    .line 33
    .line 34
    iget v3, p0, Lׅ/qi0;->х:F

    .line 35
    .line 36
    iget v4, p0, Lׅ/qi0;->Х:F

    .line 37
    .line 38
    invoke-static {v4, v3, v2, v3}, Lׅ/hw1;->X(FFFF)F

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    iput v2, p0, Lׅ/qi0;->B:F

    .line 43
    .line 44
    iget v2, p0, Lׅ/qi0;->P:F

    .line 45
    .line 46
    iget v3, p0, Lׅ/qi0;->р:F

    .line 47
    .line 48
    add-float/2addr v2, v3

    .line 49
    const/high16 v3, 0x40000000    # 2.0f

    .line 50
    .line 51
    div-float/2addr v2, v3

    .line 52
    iput v2, p0, Lׅ/qi0;->P:F

    .line 53
    .line 54
    const v2, 0x3f7fbe77    # 0.999f

    .line 55
    .line 56
    .line 57
    const/4 v4, 0x1

    .line 58
    const/4 v5, 0x0

    .line 59
    const/4 v6, 0x3

    .line 60
    const/4 v7, 0x0

    .line 61
    cmpl-float v0, v0, v2

    .line 62
    .line 63
    if-ltz v0, :cond_4

    .line 64
    .line 65
    iget v0, p0, Lׅ/qi0;->у:I

    .line 66
    .line 67
    const/4 v2, 0x4

    .line 68
    if-eq v0, v4, :cond_3

    .line 69
    .line 70
    const/4 v8, 0x2

    .line 71
    if-eq v0, v8, :cond_2

    .line 72
    .line 73
    if-eq v0, v6, :cond_1

    .line 74
    .line 75
    if-eq v0, v2, :cond_0

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    iput v6, p0, Lׅ/qi0;->у:I

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    iput v5, p0, Lׅ/qi0;->у:I

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    iput v6, p0, Lׅ/qi0;->у:I

    .line 85
    .line 86
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 87
    .line 88
    .line 89
    move-result-wide v8

    .line 90
    iput-wide v8, p0, Lׅ/qi0;->X:J

    .line 91
    .line 92
    const/high16 v0, 0x44160000    # 600.0f

    .line 93
    .line 94
    iput v0, p0, Lׅ/qi0;->x:F

    .line 95
    .line 96
    iget v0, p0, Lׅ/qi0;->В:F

    .line 97
    .line 98
    iput v0, p0, Lׅ/qi0;->А:F

    .line 99
    .line 100
    iget v0, p0, Lׅ/qi0;->B:F

    .line 101
    .line 102
    iput v0, p0, Lׅ/qi0;->х:F

    .line 103
    .line 104
    iput v7, p0, Lׅ/qi0;->A:F

    .line 105
    .line 106
    iput v7, p0, Lׅ/qi0;->Х:F

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_3
    iput v2, p0, Lׅ/qi0;->у:I

    .line 110
    .line 111
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 112
    .line 113
    .line 114
    move-result-wide v8

    .line 115
    iput-wide v8, p0, Lׅ/qi0;->X:J

    .line 116
    .line 117
    const/high16 v0, 0x44fa0000    # 2000.0f

    .line 118
    .line 119
    iput v0, p0, Lׅ/qi0;->x:F

    .line 120
    .line 121
    iget v0, p0, Lׅ/qi0;->В:F

    .line 122
    .line 123
    iput v0, p0, Lׅ/qi0;->А:F

    .line 124
    .line 125
    iget v0, p0, Lׅ/qi0;->B:F

    .line 126
    .line 127
    iput v0, p0, Lׅ/qi0;->х:F

    .line 128
    .line 129
    iput v7, p0, Lׅ/qi0;->A:F

    .line 130
    .line 131
    iput v7, p0, Lׅ/qi0;->Х:F

    .line 132
    .line 133
    :cond_4
    :goto_0
    iget-object v0, p0, Lׅ/qi0;->K:Landroid/graphics/Rect;

    .line 134
    .line 135
    invoke-virtual {v0}, Landroid/graphics/Rect;->centerX()I

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    int-to-float v2, v2

    .line 140
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 141
    .line 142
    .line 143
    move-result v8

    .line 144
    int-to-float v8, v8

    .line 145
    iget v9, p0, Lׅ/qi0;->H:F

    .line 146
    .line 147
    sub-float/2addr v8, v9

    .line 148
    iget v9, p0, Lׅ/qi0;->B:F

    .line 149
    .line 150
    invoke-static {v9, v1}, Ljava/lang/Math;->min(FF)F

    .line 151
    .line 152
    .line 153
    move-result v9

    .line 154
    iget v10, p0, Lׅ/qi0;->Р:F

    .line 155
    .line 156
    mul-float v9, v9, v10

    .line 157
    .line 158
    invoke-virtual {p1, v1, v9, v2, v7}, Landroid/graphics/Canvas;->scale(FFFF)V

    .line 159
    .line 160
    .line 161
    iget v9, p0, Lׅ/qi0;->P:F

    .line 162
    .line 163
    invoke-static {v9, v1}, Ljava/lang/Math;->min(FF)F

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    invoke-static {v7, v1}, Ljava/lang/Math;->max(FF)F

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    const/high16 v9, 0x3f000000    # 0.5f

    .line 172
    .line 173
    sub-float/2addr v1, v9

    .line 174
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    int-to-float v0, v0

    .line 179
    mul-float v0, v0, v1

    .line 180
    .line 181
    div-float/2addr v0, v3

    .line 182
    const/high16 v1, 0x437f0000    # 255.0f

    .line 183
    .line 184
    iget v3, p0, Lׅ/qi0;->В:F

    .line 185
    .line 186
    mul-float v3, v3, v1

    .line 187
    .line 188
    float-to-int v1, v3

    .line 189
    iget-object v3, p0, Lׅ/qi0;->Н:Landroid/graphics/Paint;

    .line 190
    .line 191
    invoke-virtual {v3, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 192
    .line 193
    .line 194
    add-float/2addr v2, v0

    .line 195
    iget v0, p0, Lׅ/qi0;->H:F

    .line 196
    .line 197
    invoke-virtual {p1, v2, v8, v0, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 198
    .line 199
    .line 200
    iget p1, p0, Lׅ/qi0;->у:I

    .line 201
    .line 202
    if-ne p1, v6, :cond_5

    .line 203
    .line 204
    iget p1, p0, Lׅ/qi0;->B:F

    .line 205
    .line 206
    cmpl-float p1, p1, v7

    .line 207
    .line 208
    if-nez p1, :cond_5

    .line 209
    .line 210
    iput v5, p0, Lׅ/qi0;->у:I

    .line 211
    .line 212
    const/4 p1, 0x1

    .line 213
    goto :goto_1

    .line 214
    :cond_5
    const/4 p1, 0x0

    .line 215
    :goto_1
    iget v0, p0, Lׅ/qi0;->у:I

    .line 216
    .line 217
    if-nez v0, :cond_7

    .line 218
    .line 219
    if-eqz p1, :cond_6

    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_6
    return v5

    .line 223
    :cond_7
    :goto_2
    return v4
.end method

.method public final Х()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lׅ/qi0;->К:F

    .line 3
    .line 4
    iget v1, p0, Lׅ/qi0;->у:I

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v1, v2, :cond_0

    .line 8
    .line 9
    const/4 v2, 0x4

    .line 10
    if-eq v1, v2, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const/4 v1, 0x3

    .line 14
    iput v1, p0, Lׅ/qi0;->у:I

    .line 15
    .line 16
    iget v1, p0, Lׅ/qi0;->В:F

    .line 17
    .line 18
    iput v1, p0, Lׅ/qi0;->А:F

    .line 19
    .line 20
    iget v1, p0, Lׅ/qi0;->B:F

    .line 21
    .line 22
    iput v1, p0, Lׅ/qi0;->х:F

    .line 23
    .line 24
    iput v0, p0, Lׅ/qi0;->A:F

    .line 25
    .line 26
    iput v0, p0, Lׅ/qi0;->Х:F

    .line 27
    .line 28
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    iput-wide v0, p0, Lׅ/qi0;->X:J

    .line 33
    .line 34
    const/high16 v0, 0x44160000    # 600.0f

    .line 35
    .line 36
    iput v0, p0, Lׅ/qi0;->x:F

    .line 37
    .line 38
    return-void
.end method

.method public final х(FF)V
    .locals 4

    .line 1
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput p2, p0, Lׅ/qi0;->р:F

    .line 6
    .line 7
    iget p2, p0, Lׅ/qi0;->у:I

    .line 8
    .line 9
    const/4 v2, 0x4

    .line 10
    if-ne p2, v2, :cond_0

    .line 11
    .line 12
    iget-wide v2, p0, Lׅ/qi0;->X:J

    .line 13
    .line 14
    sub-long v2, v0, v2

    .line 15
    .line 16
    long-to-float v2, v2

    .line 17
    iget v3, p0, Lׅ/qi0;->x:F

    .line 18
    .line 19
    cmpg-float v2, v2, v3

    .line 20
    .line 21
    if-gez v2, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    const/4 v2, 0x1

    .line 25
    const/4 v3, 0x0

    .line 26
    if-eq p2, v2, :cond_1

    .line 27
    .line 28
    iget p2, p0, Lׅ/qi0;->B:F

    .line 29
    .line 30
    invoke-static {v3, p2}, Ljava/lang/Math;->max(FF)F

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    iput p2, p0, Lׅ/qi0;->B:F

    .line 35
    .line 36
    :cond_1
    iput v2, p0, Lׅ/qi0;->у:I

    .line 37
    .line 38
    iput-wide v0, p0, Lׅ/qi0;->X:J

    .line 39
    .line 40
    const/high16 p2, 0x43270000    # 167.0f

    .line 41
    .line 42
    iput p2, p0, Lׅ/qi0;->x:F

    .line 43
    .line 44
    iget p2, p0, Lׅ/qi0;->К:F

    .line 45
    .line 46
    add-float/2addr p2, p1

    .line 47
    iput p2, p0, Lׅ/qi0;->К:F

    .line 48
    .line 49
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    iget p2, p0, Lׅ/qi0;->В:F

    .line 54
    .line 55
    const v0, 0x3f4ccccd    # 0.8f

    .line 56
    .line 57
    .line 58
    mul-float p1, p1, v0

    .line 59
    .line 60
    add-float/2addr p1, p2

    .line 61
    const/high16 p2, 0x3f000000    # 0.5f

    .line 62
    .line 63
    invoke-static {p2, p1}, Ljava/lang/Math;->min(FF)F

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    iput p1, p0, Lׅ/qi0;->А:F

    .line 68
    .line 69
    iput p1, p0, Lׅ/qi0;->В:F

    .line 70
    .line 71
    iget p1, p0, Lׅ/qi0;->К:F

    .line 72
    .line 73
    cmpg-float p2, p1, v3

    .line 74
    .line 75
    if-gtz p2, :cond_2

    .line 76
    .line 77
    iput v3, p0, Lׅ/qi0;->К:F

    .line 78
    .line 79
    iput v3, p0, Lׅ/qi0;->х:F

    .line 80
    .line 81
    iput v3, p0, Lׅ/qi0;->B:F

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    iget-object p2, p0, Lׅ/qi0;->K:Landroid/graphics/Rect;

    .line 89
    .line 90
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 91
    .line 92
    .line 93
    move-result p2

    .line 94
    int-to-float p2, p2

    .line 95
    mul-float p1, p1, p2

    .line 96
    .line 97
    float-to-double p1, p1

    .line 98
    invoke-static {p1, p2}, Ljava/lang/Math;->sqrt(D)D

    .line 99
    .line 100
    .line 101
    move-result-wide p1

    .line 102
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 103
    .line 104
    div-double p1, v0, p1

    .line 105
    .line 106
    sub-double/2addr v0, p1

    .line 107
    const-wide p1, 0x3fd3333333333333L    # 0.3

    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    sub-double/2addr v0, p1

    .line 113
    const-wide/16 p1, 0x0

    .line 114
    .line 115
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->max(DD)D

    .line 116
    .line 117
    .line 118
    move-result-wide p1

    .line 119
    const-wide v0, 0x3fe6666666666666L    # 0.7

    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    div-double/2addr p1, v0

    .line 125
    double-to-float p1, p1

    .line 126
    iput p1, p0, Lׅ/qi0;->х:F

    .line 127
    .line 128
    iput p1, p0, Lׅ/qi0;->B:F

    .line 129
    .line 130
    :goto_0
    iget p1, p0, Lׅ/qi0;->В:F

    .line 131
    .line 132
    iput p1, p0, Lׅ/qi0;->A:F

    .line 133
    .line 134
    iget p1, p0, Lׅ/qi0;->B:F

    .line 135
    .line 136
    iput p1, p0, Lׅ/qi0;->Х:F

    .line 137
    .line 138
    return-void
.end method
