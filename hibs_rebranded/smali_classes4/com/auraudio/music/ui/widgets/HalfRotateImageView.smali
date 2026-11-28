.class public Lcom/auraudio/music/ui/widgets/HalfRotateImageView;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field public static final n:F = 0.0f

.field public static final o:F = 180.0f


# instance fields
.field public a:Landroid/graphics/Bitmap;

.field public b:Landroid/graphics/Paint;

.field public c:Landroid/graphics/Matrix;

.field public d:F

.field public e:F

.field public f:F

.field public g:F

.field public h:F

.field public i:F

.field public j:F

.field public k:F

.field public l:Z

.field public m:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lf/Q;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p3, 0x1

    .line 4
    iput-boolean p3, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->l:Z

    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->m:I

    .line 6
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->c:Landroid/graphics/Matrix;

    .line 7
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->b:Landroid/graphics/Paint;

    .line 8
    sget-object v0, Lcom/auraudio/music/R$styleable;->HalfRotateImageView:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p2

    const/4 v0, 0x0

    .line 9
    invoke-virtual {p2, p3, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    const/4 v1, 0x2

    .line 10
    invoke-virtual {p2, v1, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->l:Z

    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-static {p1, v0}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->a:Landroid/graphics/Bitmap;

    :cond_0
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->m:I

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->a:Landroid/graphics/Bitmap;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    invoke-virtual {p0, v0, v1, v2}, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->h(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->a:Landroid/graphics/Bitmap;

    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final b(FFFFFF)D
    .locals 13

    .line 1
    sub-float v0, p3, p5

    .line 2
    .line 3
    mul-float v0, v0, v0

    .line 4
    .line 5
    sub-float v1, p4, p6

    .line 6
    .line 7
    mul-float v1, v1, v1

    .line 8
    .line 9
    add-float/2addr v0, v1

    .line 10
    float-to-double v0, v0

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    sub-float v2, p1, p5

    .line 16
    .line 17
    mul-float v2, v2, v2

    .line 18
    .line 19
    sub-float v3, p2, p6

    .line 20
    .line 21
    mul-float v3, v3, v3

    .line 22
    .line 23
    add-float/2addr v2, v3

    .line 24
    float-to-double v2, v2

    .line 25
    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    sub-float v4, p3, p1

    .line 30
    .line 31
    mul-float v5, v4, v4

    .line 32
    .line 33
    sub-float v6, p4, p2

    .line 34
    .line 35
    mul-float v7, v6, v6

    .line 36
    .line 37
    add-float/2addr v5, v7

    .line 38
    float-to-double v7, v5

    .line 39
    invoke-static {v7, v8}, Ljava/lang/Math;->sqrt(D)D

    .line 40
    .line 41
    .line 42
    move-result-wide v7

    .line 43
    mul-double v9, v2, v2

    .line 44
    .line 45
    mul-double v11, v7, v7

    .line 46
    .line 47
    add-double/2addr v9, v11

    .line 48
    mul-double v0, v0, v0

    .line 49
    .line 50
    sub-double/2addr v9, v0

    .line 51
    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    .line 52
    .line 53
    mul-double v2, v2, v0

    .line 54
    .line 55
    mul-double v2, v2, v7

    .line 56
    .line 57
    div-double/2addr v9, v2

    .line 58
    invoke-static {v9, v10}, Ljava/lang/Math;->acos(D)D

    .line 59
    .line 60
    .line 61
    move-result-wide v0

    .line 62
    const-wide v2, 0x4066800000000000L    # 180.0

    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    mul-double v0, v0, v2

    .line 68
    .line 69
    const-wide v2, 0x400921fb54442d18L    # Math.PI

    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    div-double/2addr v0, v2

    .line 75
    cmpg-float v2, p4, p2

    .line 76
    .line 77
    if-gez v2, :cond_1

    .line 78
    .line 79
    cmpg-float v3, p6, p2

    .line 80
    .line 81
    if-gez v3, :cond_1

    .line 82
    .line 83
    cmpg-float v3, p3, p1

    .line 84
    .line 85
    if-gez v3, :cond_0

    .line 86
    .line 87
    cmpl-float v3, p5, p1

    .line 88
    .line 89
    if-lez v3, :cond_0

    .line 90
    .line 91
    return-wide v0

    .line 92
    :cond_0
    cmpl-float v3, p3, p1

    .line 93
    .line 94
    if-ltz v3, :cond_1

    .line 95
    .line 96
    cmpg-float v3, p5, p1

    .line 97
    .line 98
    if-gtz v3, :cond_1

    .line 99
    .line 100
    neg-double v0, v0

    .line 101
    return-wide v0

    .line 102
    :cond_1
    cmpl-float v3, p4, p2

    .line 103
    .line 104
    if-lez v3, :cond_3

    .line 105
    .line 106
    cmpl-float v5, p6, p2

    .line 107
    .line 108
    if-lez v5, :cond_3

    .line 109
    .line 110
    cmpg-float v5, p3, p1

    .line 111
    .line 112
    if-gez v5, :cond_2

    .line 113
    .line 114
    cmpl-float v5, p5, p1

    .line 115
    .line 116
    if-lez v5, :cond_2

    .line 117
    .line 118
    neg-double v0, v0

    .line 119
    return-wide v0

    .line 120
    :cond_2
    cmpl-float v5, p3, p1

    .line 121
    .line 122
    if-lez v5, :cond_3

    .line 123
    .line 124
    cmpg-float v5, p5, p1

    .line 125
    .line 126
    if-gez v5, :cond_3

    .line 127
    .line 128
    return-wide v0

    .line 129
    :cond_3
    cmpg-float v5, p3, p1

    .line 130
    .line 131
    if-gez v5, :cond_5

    .line 132
    .line 133
    cmpg-float v7, p5, p1

    .line 134
    .line 135
    if-gez v7, :cond_5

    .line 136
    .line 137
    if-gez v2, :cond_4

    .line 138
    .line 139
    cmpl-float v7, p6, p2

    .line 140
    .line 141
    if-lez v7, :cond_4

    .line 142
    .line 143
    neg-double v0, v0

    .line 144
    return-wide v0

    .line 145
    :cond_4
    if-lez v3, :cond_5

    .line 146
    .line 147
    cmpg-float v7, p6, p2

    .line 148
    .line 149
    if-gez v7, :cond_5

    .line 150
    .line 151
    return-wide v0

    .line 152
    :cond_5
    cmpl-float v7, p3, p1

    .line 153
    .line 154
    if-lez v7, :cond_7

    .line 155
    .line 156
    cmpl-float v8, p5, p1

    .line 157
    .line 158
    if-lez v8, :cond_7

    .line 159
    .line 160
    if-lez v3, :cond_6

    .line 161
    .line 162
    cmpg-float v8, p6, p2

    .line 163
    .line 164
    if-gez v8, :cond_6

    .line 165
    .line 166
    neg-double v0, v0

    .line 167
    return-wide v0

    .line 168
    :cond_6
    if-gez v2, :cond_7

    .line 169
    .line 170
    cmpl-float v8, p6, p2

    .line 171
    .line 172
    if-lez v8, :cond_7

    .line 173
    .line 174
    return-wide v0

    .line 175
    :cond_7
    div-float/2addr v6, v4

    .line 176
    sub-float v4, p6, p2

    .line 177
    .line 178
    sub-float v8, p5, p1

    .line 179
    .line 180
    div-float/2addr v4, v8

    .line 181
    if-lez v7, :cond_8

    .line 182
    .line 183
    if-lez v3, :cond_8

    .line 184
    .line 185
    cmpl-float v8, p5, p1

    .line 186
    .line 187
    if-lez v8, :cond_8

    .line 188
    .line 189
    cmpl-float v8, p6, p2

    .line 190
    .line 191
    if-lez v8, :cond_8

    .line 192
    .line 193
    cmpl-float v8, v6, v4

    .line 194
    .line 195
    if-gtz v8, :cond_b

    .line 196
    .line 197
    :cond_8
    if-lez v7, :cond_9

    .line 198
    .line 199
    if-gez v2, :cond_9

    .line 200
    .line 201
    cmpl-float v7, p5, p1

    .line 202
    .line 203
    if-lez v7, :cond_9

    .line 204
    .line 205
    cmpg-float v7, p6, p2

    .line 206
    .line 207
    if-gez v7, :cond_9

    .line 208
    .line 209
    cmpl-float v7, v6, v4

    .line 210
    .line 211
    if-gtz v7, :cond_b

    .line 212
    .line 213
    :cond_9
    if-gez v5, :cond_a

    .line 214
    .line 215
    if-gez v2, :cond_a

    .line 216
    .line 217
    cmpg-float v2, p5, p1

    .line 218
    .line 219
    if-gez v2, :cond_a

    .line 220
    .line 221
    cmpg-float v2, p6, p2

    .line 222
    .line 223
    if-gez v2, :cond_a

    .line 224
    .line 225
    cmpl-float v2, v6, v4

    .line 226
    .line 227
    if-gtz v2, :cond_b

    .line 228
    .line 229
    :cond_a
    if-gez v5, :cond_c

    .line 230
    .line 231
    if-lez v3, :cond_c

    .line 232
    .line 233
    cmpg-float v2, p5, p1

    .line 234
    .line 235
    if-gez v2, :cond_c

    .line 236
    .line 237
    cmpl-float v2, p6, p2

    .line 238
    .line 239
    if-lez v2, :cond_c

    .line 240
    .line 241
    cmpl-float v2, v6, v4

    .line 242
    .line 243
    if-lez v2, :cond_c

    .line 244
    .line 245
    :cond_b
    neg-double v0, v0

    .line 246
    :cond_c
    return-wide v0
.end method

.method public final c(Landroid/view/MotionEvent;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->f:F

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->g:F

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x2

    .line 20
    if-eq p1, v0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->d()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->g()V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method

.method public final d()V
    .locals 7

    .line 1
    iget v1, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->h:F

    .line 2
    .line 3
    iget v2, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->i:F

    .line 4
    .line 5
    iget v3, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->d:F

    .line 6
    .line 7
    iget v4, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->e:F

    .line 8
    .line 9
    iget v5, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->f:F

    .line 10
    .line 11
    iget v6, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->g:F

    .line 12
    .line 13
    move-object v0, p0

    .line 14
    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->b(FFFFFF)D

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    double-to-float v0, v0

    .line 19
    iput v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->k:F

    .line 20
    .line 21
    iget v1, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->j:F

    .line 22
    .line 23
    add-float/2addr v1, v0

    .line 24
    const/4 v0, 0x0

    .line 25
    cmpl-float v0, v1, v0

    .line 26
    .line 27
    if-ltz v0, :cond_0

    .line 28
    .line 29
    const/high16 v0, 0x43340000    # 180.0f

    .line 30
    .line 31
    cmpg-float v0, v1, v0

    .line 32
    .line 33
    if-gtz v0, :cond_0

    .line 34
    .line 35
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->f(F)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->c:Landroid/graphics/Matrix;

    .line 39
    .line 40
    iget v1, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->j:F

    .line 41
    .line 42
    iget v2, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->h:F

    .line 43
    .line 44
    iget v3, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->i:F

    .line 45
    .line 46
    invoke-virtual {v0, v1, v2, v3}, Landroid/graphics/Matrix;->setRotate(FFF)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 50
    .line 51
    .line 52
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->g()V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final e(II)I
    .locals 2

    .line 1
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/high16 v1, 0x40000000    # 2.0f

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    move p1, p2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/high16 v1, -0x80000000

    .line 16
    .line 17
    if-ne v0, v1, :cond_1

    .line 18
    .line 19
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    :cond_1
    :goto_0
    return p1
.end method

.method public final f(F)V
    .locals 1

    .line 1
    const/high16 v0, 0x43330000    # 179.0f

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    const/high16 p1, 0x43340000    # 180.0f

    .line 8
    .line 9
    iput p1, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->j:F

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 13
    .line 14
    cmpg-float v0, p1, v0

    .line 15
    .line 16
    if-gez v0, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    iput p1, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->j:F

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->j:F

    .line 23
    .line 24
    :goto_0
    return-void
.end method

.method public final g()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->f:F

    .line 2
    .line 3
    iput v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->d:F

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->g:F

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->e:F

    .line 8
    .line 9
    return-void
.end method

.method public getCurDegree()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->j:F

    .line 2
    .line 3
    return v0
.end method

.method public final h(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v4

    .line 9
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result v5

    .line 13
    if-eqz v4, :cond_2

    .line 14
    .line 15
    if-nez v5, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    int-to-float p2, p2

    .line 19
    int-to-float v0, v4

    .line 20
    div-float/2addr p2, v0

    .line 21
    int-to-float p3, p3

    .line 22
    int-to-float v0, v5

    .line 23
    div-float/2addr p3, v0

    .line 24
    new-instance v6, Landroid/graphics/Matrix;

    .line 25
    .line 26
    invoke-direct {v6}, Landroid/graphics/Matrix;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v6, p2, p3}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 30
    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v7, 0x1

    .line 34
    const/4 v2, 0x0

    .line 35
    move-object v1, p1

    .line 36
    invoke-static/range {v1 .. v7}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_2
    :goto_0
    return-object v0
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->a()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->a:Landroid/graphics/Bitmap;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->c:Landroid/graphics/Matrix;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->b:Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onMeasure(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->a:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->a:Landroid/graphics/Bitmap;

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    :cond_1
    div-int/lit8 v2, v0, 0x2

    .line 21
    .line 22
    int-to-float v2, v2

    .line 23
    iput v2, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->h:F

    .line 24
    .line 25
    div-int/lit8 v1, v1, 0x2

    .line 26
    .line 27
    int-to-float v2, v1

    .line 28
    iput v2, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->i:F

    .line 29
    .line 30
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->e(II)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    invoke-virtual {p0, v1, p2}, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->e(II)I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->c(Landroid/view/MotionEvent;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public setCurDegree(F)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 3
    .line 4
    if-ltz v0, :cond_0

    .line 5
    .line 6
    const/high16 v0, 0x43340000    # 180.0f

    .line 7
    .line 8
    cmpg-float v0, p1, v0

    .line 9
    .line 10
    if-gtz v0, :cond_0

    .line 11
    .line 12
    iput p1, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->j:F

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->c:Landroid/graphics/Matrix;

    .line 15
    .line 16
    iget v1, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->h:F

    .line 17
    .line 18
    iget v2, p0, Lcom/auraudio/music/ui/widgets/HalfRotateImageView;->i:F

    .line 19
    .line 20
    invoke-virtual {v0, p1, v1, v2}, Landroid/graphics/Matrix;->setRotate(FFF)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method
