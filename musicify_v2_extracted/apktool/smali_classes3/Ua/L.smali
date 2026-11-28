.class public final LUa/L;
.super Landroid/view/View;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LUa/L$a;
    }
.end annotation


# instance fields
.field public H:I

.field public L:I

.field public M:F

.field public Q:Landroid/animation/ValueAnimator;

.field public T:LUa/e;

.field public U:I

.field public V:[F

.field public W:F

.field public a:Landroid/graphics/Bitmap;

.field public a0:I

.field public b:F

.field public final b0:Landroid/graphics/Canvas;

.field public c:F

.field public c0:Landroid/graphics/Bitmap;

.field public d:F

.field public final d0:Landroid/graphics/Paint;

.field public e:F

.field public final e0:Landroid/graphics/Paint;

.field public final f:Ljava/util/LinkedHashMap;

.field public final f0:Landroid/graphics/Paint;

.field public g:Landroid/graphics/Bitmap;

.field public final g0:Landroid/graphics/Paint;

.field public h:Landroid/graphics/BitmapShader;

.field public final h0:Landroid/graphics/Matrix;

.field public j:Landroid/graphics/Bitmap;

.field public k:Landroid/graphics/BitmapShader;

.field public l:Landroid/graphics/Bitmap;

.field public x:F

.field public y:Landroid/animation/ValueAnimator;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, v0}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 8
    .line 9
    .line 10
    const/high16 p1, 0x3f800000    # 1.0f

    .line 11
    .line 12
    iput p1, p0, LUa/L;->c:F

    .line 13
    .line 14
    const/high16 v0, 0x40200000    # 2.5f

    .line 15
    .line 16
    iput v0, p0, LUa/L;->e:F

    .line 17
    .line 18
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LUa/L;->f:Ljava/util/LinkedHashMap;

    .line 24
    .line 25
    iput p1, p0, LUa/L;->x:F

    .line 26
    .line 27
    const/high16 v0, -0x1000000

    .line 28
    .line 29
    iput v0, p0, LUa/L;->H:I

    .line 30
    .line 31
    iput v0, p0, LUa/L;->L:I

    .line 32
    .line 33
    iput p1, p0, LUa/L;->M:F

    .line 34
    .line 35
    sget-object p1, LUa/e;->FULL:LUa/e;

    .line 36
    .line 37
    iput-object p1, p0, LUa/L;->T:LUa/e;

    .line 38
    .line 39
    const/16 p1, 0x19

    .line 40
    .line 41
    iput p1, p0, LUa/L;->a0:I

    .line 42
    .line 43
    new-instance p1, Landroid/graphics/Canvas;

    .line 44
    .line 45
    invoke-direct {p1}, Landroid/graphics/Canvas;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object p1, p0, LUa/L;->b0:Landroid/graphics/Canvas;

    .line 49
    .line 50
    new-instance p1, Landroid/graphics/Paint;

    .line 51
    .line 52
    const/4 v0, 0x7

    .line 53
    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 54
    .line 55
    .line 56
    new-instance v1, Landroid/graphics/ColorMatrix;

    .line 57
    .line 58
    invoke-direct {v1}, Landroid/graphics/ColorMatrix;-><init>()V

    .line 59
    .line 60
    .line 61
    iget v2, p0, LUa/L;->e:F

    .line 62
    .line 63
    invoke-virtual {v1, v2}, Landroid/graphics/ColorMatrix;->setSaturation(F)V

    .line 64
    .line 65
    .line 66
    new-instance v2, Landroid/graphics/ColorMatrixColorFilter;

    .line 67
    .line 68
    invoke-direct {v2, v1}, Landroid/graphics/ColorMatrixColorFilter;-><init>(Landroid/graphics/ColorMatrix;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 72
    .line 73
    .line 74
    iput-object p1, p0, LUa/L;->d0:Landroid/graphics/Paint;

    .line 75
    .line 76
    new-instance p1, Landroid/graphics/Paint;

    .line 77
    .line 78
    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 79
    .line 80
    .line 81
    iput-object p1, p0, LUa/L;->e0:Landroid/graphics/Paint;

    .line 82
    .line 83
    new-instance p1, Landroid/graphics/Paint;

    .line 84
    .line 85
    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 86
    .line 87
    .line 88
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 89
    .line 90
    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 91
    .line 92
    .line 93
    iput-object p1, p0, LUa/L;->f0:Landroid/graphics/Paint;

    .line 94
    .line 95
    new-instance p1, Landroid/graphics/Paint;

    .line 96
    .line 97
    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 101
    .line 102
    .line 103
    iput-object p1, p0, LUa/L;->g0:Landroid/graphics/Paint;

    .line 104
    .line 105
    new-instance p1, Landroid/graphics/Matrix;

    .line 106
    .line 107
    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    .line 108
    .line 109
    .line 110
    iput-object p1, p0, LUa/L;->h0:Landroid/graphics/Matrix;

    .line 111
    .line 112
    return-void
.end method


# virtual methods
.method public final a(F)V
    .locals 2

    .line 1
    iget v0, p0, LUa/L;->e:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, LUa/L;->e:F

    .line 9
    .line 10
    new-instance v0, Landroid/graphics/ColorMatrix;

    .line 11
    .line 12
    invoke-direct {v0}, Landroid/graphics/ColorMatrix;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1}, Landroid/graphics/ColorMatrix;->setSaturation(F)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LUa/L;->d0:Landroid/graphics/Paint;

    .line 19
    .line 20
    new-instance v1, Landroid/graphics/ColorMatrixColorFilter;

    .line 21
    .line 22
    invoke-direct {v1, v0}, Landroid/graphics/ColorMatrixColorFilter;-><init>(Landroid/graphics/ColorMatrix;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 5

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LUa/L;->y:Landroid/animation/ValueAnimator;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, LUa/L;->y:Landroid/animation/ValueAnimator;

    .line 13
    .line 14
    iget-object v1, p0, LUa/L;->Q:Landroid/animation/ValueAnimator;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 19
    .line 20
    .line 21
    :cond_1
    iput-object v0, p0, LUa/L;->Q:Landroid/animation/ValueAnimator;

    .line 22
    .line 23
    iget-object v1, p0, LUa/L;->c0:Landroid/graphics/Bitmap;

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 28
    .line 29
    .line 30
    :cond_2
    iput-object v0, p0, LUa/L;->c0:Landroid/graphics/Bitmap;

    .line 31
    .line 32
    iget-object v1, p0, LUa/L;->j:Landroid/graphics/Bitmap;

    .line 33
    .line 34
    iget-object v2, p0, LUa/L;->l:Landroid/graphics/Bitmap;

    .line 35
    .line 36
    filled-new-array {v1, v2}, [Landroid/graphics/Bitmap;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 41
    .line 42
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 43
    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    :goto_0
    const/4 v4, 0x2

    .line 47
    if-ge v3, v4, :cond_4

    .line 48
    .line 49
    aget-object v4, v1, v3

    .line 50
    .line 51
    if-eqz v4, :cond_3

    .line 52
    .line 53
    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_4
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_5

    .line 68
    .line 69
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    check-cast v2, Landroid/graphics/Bitmap;

    .line 74
    .line 75
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->recycle()V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_5
    iput-object v0, p0, LUa/L;->j:Landroid/graphics/Bitmap;

    .line 80
    .line 81
    iput-object v0, p0, LUa/L;->l:Landroid/graphics/Bitmap;

    .line 82
    .line 83
    iget-object p0, p0, LUa/L;->f:Ljava/util/LinkedHashMap;

    .line 84
    .line 85
    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Ljava/lang/Iterable;

    .line 90
    .line 91
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_6

    .line 100
    .line 101
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    check-cast v1, Lkotlin/Pair;

    .line 106
    .line 107
    invoke-virtual {v1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    check-cast v2, Landroid/graphics/Bitmap;

    .line 112
    .line 113
    invoke-virtual {v1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    check-cast v1, Landroid/graphics/Bitmap;

    .line 118
    .line 119
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->recycle()V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 123
    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_6
    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->clear()V

    .line 127
    .line 128
    .line 129
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "canvas"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-super/range {p0 .. p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_21

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    goto/16 :goto_f

    .line 26
    .line 27
    :cond_0
    iget v2, v0, LUa/L;->M:F

    .line 28
    .line 29
    const/high16 v9, 0x3f800000    # 1.0f

    .line 30
    .line 31
    cmpg-float v2, v2, v9

    .line 32
    .line 33
    iget-object v6, v0, LUa/L;->e0:Landroid/graphics/Paint;

    .line 34
    .line 35
    const/16 v10, 0xff

    .line 36
    .line 37
    if-gez v2, :cond_1

    .line 38
    .line 39
    iget v2, v0, LUa/L;->L:I

    .line 40
    .line 41
    invoke-virtual {v6, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 42
    .line 43
    .line 44
    iget v2, v0, LUa/L;->M:F

    .line 45
    .line 46
    sub-float v2, v9, v2

    .line 47
    .line 48
    int-to-float v3, v10

    .line 49
    mul-float/2addr v2, v3

    .line 50
    float-to-int v2, v2

    .line 51
    invoke-virtual {v6, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, v6}, Landroid/graphics/Canvas;->drawPaint(Landroid/graphics/Paint;)V

    .line 55
    .line 56
    .line 57
    iget v2, v0, LUa/L;->H:I

    .line 58
    .line 59
    invoke-virtual {v6, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 60
    .line 61
    .line 62
    iget v2, v0, LUa/L;->M:F

    .line 63
    .line 64
    mul-float/2addr v2, v3

    .line 65
    float-to-int v2, v2

    .line 66
    invoke-virtual {v6, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, v6}, Landroid/graphics/Canvas;->drawPaint(Landroid/graphics/Paint;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v6, v10}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    iget v2, v0, LUa/L;->H:I

    .line 77
    .line 78
    invoke-virtual {v6, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, v6}, Landroid/graphics/Canvas;->drawPaint(Landroid/graphics/Paint;)V

    .line 82
    .line 83
    .line 84
    :goto_0
    iget-object v2, v0, LUa/L;->a:Landroid/graphics/Bitmap;

    .line 85
    .line 86
    if-eqz v2, :cond_21

    .line 87
    .line 88
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    if-eqz v3, :cond_2

    .line 93
    .line 94
    goto/16 :goto_f

    .line 95
    .line 96
    :cond_2
    iget v3, v0, LUa/L;->b:F

    .line 97
    .line 98
    const/4 v4, 0x0

    .line 99
    cmpg-float v3, v3, v4

    .line 100
    .line 101
    const/4 v5, 0x0

    .line 102
    if-nez v3, :cond_3

    .line 103
    .line 104
    iget v3, v0, LUa/L;->c:F

    .line 105
    .line 106
    cmpg-float v3, v3, v9

    .line 107
    .line 108
    if-nez v3, :cond_3

    .line 109
    .line 110
    iget v3, v0, LUa/L;->d:F

    .line 111
    .line 112
    cmpg-float v3, v3, v4

    .line 113
    .line 114
    if-nez v3, :cond_3

    .line 115
    .line 116
    move v11, v5

    .line 117
    goto :goto_1

    .line 118
    :cond_3
    const/4 v11, 0x1

    .line 119
    :goto_1
    if-eqz v11, :cond_4

    .line 120
    .line 121
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 122
    .line 123
    .line 124
    move-result-wide v14

    .line 125
    goto :goto_2

    .line 126
    :cond_4
    const-wide/16 v14, 0x0

    .line 127
    .line 128
    :goto_2
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    int-to-float v3, v3

    .line 133
    const v16, 0x3fa66666    # 1.3f

    .line 134
    .line 135
    .line 136
    mul-float v3, v3, v16

    .line 137
    .line 138
    move/from16 v17, v9

    .line 139
    .line 140
    const/16 v9, 0x18

    .line 141
    .line 142
    move/from16 v18, v4

    .line 143
    .line 144
    int-to-float v4, v9

    .line 145
    div-float/2addr v3, v4

    .line 146
    float-to-int v3, v3

    .line 147
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 148
    .line 149
    .line 150
    move-result v9

    .line 151
    int-to-float v9, v9

    .line 152
    mul-float v9, v9, v16

    .line 153
    .line 154
    div-float/2addr v9, v4

    .line 155
    float-to-int v4, v9

    .line 156
    new-instance v9, Lkotlin/Pair;

    .line 157
    .line 158
    const-wide/16 v19, 0x0

    .line 159
    .line 160
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v12

    .line 164
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 165
    .line 166
    .line 167
    move-result-object v13

    .line 168
    invoke-direct {v9, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    iget-object v12, v0, LUa/L;->f:Ljava/util/LinkedHashMap;

    .line 172
    .line 173
    invoke-interface {v12, v9}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v13

    .line 177
    if-eqz v13, :cond_9

    .line 178
    .line 179
    invoke-virtual {v12, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v9

    .line 183
    check-cast v9, Lkotlin/Pair;

    .line 184
    .line 185
    if-eqz v9, :cond_5

    .line 186
    .line 187
    invoke-virtual {v9}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v12

    .line 191
    check-cast v12, Landroid/graphics/Bitmap;

    .line 192
    .line 193
    if-nez v12, :cond_6

    .line 194
    .line 195
    :cond_5
    sget-object v12, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 196
    .line 197
    invoke-static {v3, v4, v12}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 198
    .line 199
    .line 200
    move-result-object v12

    .line 201
    :cond_6
    if-eqz v9, :cond_7

    .line 202
    .line 203
    invoke-virtual {v9}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v9

    .line 207
    check-cast v9, Landroid/graphics/Bitmap;

    .line 208
    .line 209
    if-nez v9, :cond_8

    .line 210
    .line 211
    :cond_7
    sget-object v9, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 212
    .line 213
    invoke-static {v3, v4, v9}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 214
    .line 215
    .line 216
    move-result-object v9

    .line 217
    :cond_8
    const/16 v21, 0x1

    .line 218
    .line 219
    goto :goto_3

    .line 220
    :cond_9
    invoke-interface {v12}, Ljava/util/Map;->size()I

    .line 221
    .line 222
    .line 223
    move-result v13

    .line 224
    const/16 v21, 0x1

    .line 225
    .line 226
    const/16 v8, 0x14

    .line 227
    .line 228
    if-lt v13, v8, :cond_c

    .line 229
    .line 230
    invoke-virtual {v12}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 231
    .line 232
    .line 233
    move-result-object v8

    .line 234
    check-cast v8, Ljava/lang/Iterable;

    .line 235
    .line 236
    invoke-static {v8}, Lbi/v;->c0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v8

    .line 240
    check-cast v8, Ljava/util/Map$Entry;

    .line 241
    .line 242
    if-eqz v8, :cond_a

    .line 243
    .line 244
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v13

    .line 248
    check-cast v13, Lkotlin/Pair;

    .line 249
    .line 250
    if-eqz v13, :cond_a

    .line 251
    .line 252
    invoke-virtual {v13}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v13

    .line 256
    check-cast v13, Landroid/graphics/Bitmap;

    .line 257
    .line 258
    if-eqz v13, :cond_a

    .line 259
    .line 260
    invoke-virtual {v13}, Landroid/graphics/Bitmap;->recycle()V

    .line 261
    .line 262
    .line 263
    :cond_a
    if-eqz v8, :cond_b

    .line 264
    .line 265
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v13

    .line 269
    check-cast v13, Lkotlin/Pair;

    .line 270
    .line 271
    if-eqz v13, :cond_b

    .line 272
    .line 273
    invoke-virtual {v13}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v13

    .line 277
    check-cast v13, Landroid/graphics/Bitmap;

    .line 278
    .line 279
    if-eqz v13, :cond_b

    .line 280
    .line 281
    invoke-virtual {v13}, Landroid/graphics/Bitmap;->recycle()V

    .line 282
    .line 283
    .line 284
    :cond_b
    if-eqz v8, :cond_c

    .line 285
    .line 286
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v8

    .line 290
    check-cast v8, Lkotlin/Pair;

    .line 291
    .line 292
    if-eqz v8, :cond_c

    .line 293
    .line 294
    invoke-interface {v12, v8}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v8

    .line 298
    check-cast v8, Lkotlin/Pair;

    .line 299
    .line 300
    :cond_c
    sget-object v8, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 301
    .line 302
    invoke-static {v3, v4, v8}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 303
    .line 304
    .line 305
    move-result-object v13

    .line 306
    invoke-static {v3, v4, v8}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 307
    .line 308
    .line 309
    move-result-object v8

    .line 310
    new-instance v10, Lkotlin/Pair;

    .line 311
    .line 312
    invoke-direct {v10, v13, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 313
    .line 314
    .line 315
    invoke-interface {v12, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-object v9, v8

    .line 319
    move-object v12, v13

    .line 320
    :goto_3
    iget-object v8, v0, LUa/L;->g:Landroid/graphics/Bitmap;

    .line 321
    .line 322
    invoke-static {v8, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-result v8

    .line 326
    if-nez v8, :cond_d

    .line 327
    .line 328
    move-object v9, v12

    .line 329
    :cond_d
    iput-object v9, v0, LUa/L;->g:Landroid/graphics/Bitmap;

    .line 330
    .line 331
    iget-object v8, v0, LUa/L;->b0:Landroid/graphics/Canvas;

    .line 332
    .line 333
    invoke-virtual {v8, v9}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 334
    .line 335
    .line 336
    sget-object v10, Landroid/graphics/PorterDuff$Mode;->CLEAR:Landroid/graphics/PorterDuff$Mode;

    .line 337
    .line 338
    invoke-virtual {v8, v5, v10}, Landroid/graphics/Canvas;->drawColor(ILandroid/graphics/PorterDuff$Mode;)V

    .line 339
    .line 340
    .line 341
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 342
    .line 343
    .line 344
    move-result v10

    .line 345
    int-to-float v10, v10

    .line 346
    mul-float v10, v10, v16

    .line 347
    .line 348
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 349
    .line 350
    .line 351
    move-result v12

    .line 352
    int-to-float v12, v12

    .line 353
    div-float v12, v10, v12

    .line 354
    .line 355
    move v13, v5

    .line 356
    :goto_4
    const/4 v5, 0x3

    .line 357
    const/high16 v31, 0x40000000    # 2.0f

    .line 358
    .line 359
    if-ge v13, v5, :cond_f

    .line 360
    .line 361
    invoke-virtual {v8}, Landroid/graphics/Canvas;->save()I

    .line 362
    .line 363
    .line 364
    move-result v5

    .line 365
    :try_start_0
    sget-object v7, LUa/c0;->c:Ljava/util/List;

    .line 366
    .line 367
    invoke-interface {v7, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v7

    .line 371
    check-cast v7, Ljava/lang/Number;

    .line 372
    .line 373
    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    .line 374
    .line 375
    .line 376
    move-result v7

    .line 377
    iget v1, v0, LUa/L;->c:F

    .line 378
    .line 379
    mul-float/2addr v7, v1

    .line 380
    iget v1, v0, LUa/L;->b:F

    .line 381
    .line 382
    move/from16 v22, v1

    .line 383
    .line 384
    sget-object v1, LUa/c0;->d:Ljava/util/List;

    .line 385
    .line 386
    invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v1

    .line 390
    check-cast v1, Ljava/lang/Number;

    .line 391
    .line 392
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 393
    .line 394
    .line 395
    move-result v1

    .line 396
    mul-float v1, v1, v22

    .line 397
    .line 398
    move/from16 v22, v7

    .line 399
    .line 400
    sget-object v7, LUa/c0;->a:Ljava/util/List;

    .line 401
    .line 402
    invoke-interface {v7, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v7

    .line 406
    check-cast v7, Ljava/lang/Number;

    .line 407
    .line 408
    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    .line 409
    .line 410
    .line 411
    move-result v7

    .line 412
    move/from16 v23, v7

    .line 413
    .line 414
    sget-object v7, LUa/c0;->b:Ljava/util/List;

    .line 415
    .line 416
    invoke-interface {v7, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object v7

    .line 420
    check-cast v7, Ljava/lang/Number;

    .line 421
    .line 422
    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    .line 423
    .line 424
    .line 425
    move-result v7

    .line 426
    move/from16 v24, v7

    .line 427
    .line 428
    int-to-float v7, v4

    .line 429
    mul-float v24, v24, v7

    .line 430
    .line 431
    if-eqz v13, :cond_e

    .line 432
    .line 433
    move/from16 v25, v4

    .line 434
    .line 435
    move/from16 v26, v7

    .line 436
    .line 437
    const/4 v4, 0x2

    .line 438
    int-to-float v7, v4

    .line 439
    mul-float/2addr v7, v10

    .line 440
    add-float v7, v7, v26

    .line 441
    .line 442
    iget v4, v0, LUa/L;->d:F

    .line 443
    .line 444
    mul-float/2addr v4, v7

    .line 445
    sub-float/2addr v4, v10

    .line 446
    add-float v24, v4, v24

    .line 447
    .line 448
    goto :goto_5

    .line 449
    :catchall_0
    move-exception v0

    .line 450
    goto :goto_6

    .line 451
    :cond_e
    move/from16 v25, v4

    .line 452
    .line 453
    move/from16 v26, v7

    .line 454
    .line 455
    :goto_5
    int-to-float v4, v3

    .line 456
    div-float v7, v4, v31

    .line 457
    .line 458
    mul-float v4, v4, v23

    .line 459
    .line 460
    add-float/2addr v4, v7

    .line 461
    div-float v7, v26, v31

    .line 462
    .line 463
    add-float v7, v7, v24

    .line 464
    .line 465
    invoke-virtual {v8, v4, v7}, Landroid/graphics/Canvas;->translate(FF)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v8, v1}, Landroid/graphics/Canvas;->rotate(F)V

    .line 469
    .line 470
    .line 471
    mul-float v7, v12, v22

    .line 472
    .line 473
    invoke-virtual {v8, v7, v7}, Landroid/graphics/Canvas;->scale(FF)V

    .line 474
    .line 475
    .line 476
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 477
    .line 478
    .line 479
    move-result v1

    .line 480
    neg-int v1, v1

    .line 481
    int-to-float v1, v1

    .line 482
    div-float v1, v1, v31

    .line 483
    .line 484
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 485
    .line 486
    .line 487
    move-result v4

    .line 488
    neg-int v4, v4

    .line 489
    int-to-float v4, v4

    .line 490
    div-float v4, v4, v31

    .line 491
    .line 492
    iget-object v7, v0, LUa/L;->d0:Landroid/graphics/Paint;

    .line 493
    .line 494
    invoke-virtual {v8, v2, v1, v4, v7}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 495
    .line 496
    .line 497
    invoke-virtual {v8}, Landroid/graphics/Canvas;->restore()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 498
    .line 499
    .line 500
    invoke-virtual {v8, v5}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 501
    .line 502
    .line 503
    add-int/lit8 v13, v13, 0x1

    .line 504
    .line 505
    move-object/from16 v1, p1

    .line 506
    .line 507
    move/from16 v4, v25

    .line 508
    .line 509
    goto/16 :goto_4

    .line 510
    .line 511
    :goto_6
    invoke-virtual {v8, v5}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 512
    .line 513
    .line 514
    throw v0

    .line 515
    :cond_f
    iget v1, v0, LUa/L;->W:F

    .line 516
    .line 517
    cmpl-float v2, v1, v18

    .line 518
    .line 519
    if-lez v2, :cond_10

    .line 520
    .line 521
    iget-object v2, v0, LUa/L;->f0:Landroid/graphics/Paint;

    .line 522
    .line 523
    const/16 v3, 0xff

    .line 524
    .line 525
    int-to-float v4, v3

    .line 526
    mul-float/2addr v1, v4

    .line 527
    float-to-int v1, v1

    .line 528
    const/4 v4, 0x0

    .line 529
    invoke-static {v1, v4, v4, v4}, Landroid/graphics/Color;->argb(IIII)I

    .line 530
    .line 531
    .line 532
    move-result v1

    .line 533
    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 534
    .line 535
    .line 536
    invoke-virtual {v8, v2}, Landroid/graphics/Canvas;->drawPaint(Landroid/graphics/Paint;)V

    .line 537
    .line 538
    .line 539
    iget-object v1, v0, LUa/L;->g0:Landroid/graphics/Paint;

    .line 540
    .line 541
    const/4 v2, 0x5

    .line 542
    invoke-static {v2, v3, v3, v3}, Landroid/graphics/Color;->argb(IIII)I

    .line 543
    .line 544
    .line 545
    move-result v2

    .line 546
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 547
    .line 548
    .line 549
    invoke-virtual {v8, v1}, Landroid/graphics/Canvas;->drawPaint(Landroid/graphics/Paint;)V

    .line 550
    .line 551
    .line 552
    :cond_10
    iget-object v1, v0, LUa/L;->T:LUa/e;

    .line 553
    .line 554
    sget-object v2, LUa/e;->STATIC:LUa/e;

    .line 555
    .line 556
    const/4 v3, 0x6

    .line 557
    if-ne v1, v2, :cond_16

    .line 558
    .line 559
    iget-object v1, v0, LUa/L;->V:[F

    .line 560
    .line 561
    if-eqz v1, :cond_16

    .line 562
    .line 563
    iget-object v1, v0, LUa/L;->c0:Landroid/graphics/Bitmap;

    .line 564
    .line 565
    if-eqz v1, :cond_12

    .line 566
    .line 567
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 568
    .line 569
    .line 570
    move-result v2

    .line 571
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getWidth()I

    .line 572
    .line 573
    .line 574
    move-result v4

    .line 575
    if-ne v2, v4, :cond_11

    .line 576
    .line 577
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 578
    .line 579
    .line 580
    move-result v2

    .line 581
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getHeight()I

    .line 582
    .line 583
    .line 584
    move-result v4

    .line 585
    if-ne v2, v4, :cond_11

    .line 586
    .line 587
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 588
    .line 589
    .line 590
    move-result v2

    .line 591
    if-nez v2, :cond_11

    .line 592
    .line 593
    goto :goto_7

    .line 594
    :cond_11
    const/4 v1, 0x0

    .line 595
    :goto_7
    if-nez v1, :cond_13

    .line 596
    .line 597
    :cond_12
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getWidth()I

    .line 598
    .line 599
    .line 600
    move-result v1

    .line 601
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getHeight()I

    .line 602
    .line 603
    .line 604
    move-result v2

    .line 605
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 606
    .line 607
    invoke-static {v1, v2, v4}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 608
    .line 609
    .line 610
    move-result-object v1

    .line 611
    iput-object v1, v0, LUa/L;->c0:Landroid/graphics/Bitmap;

    .line 612
    .line 613
    :cond_13
    new-instance v2, Landroid/graphics/Canvas;

    .line 614
    .line 615
    invoke-direct {v2, v1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 616
    .line 617
    .line 618
    sget-object v4, Landroid/graphics/PorterDuff$Mode;->CLEAR:Landroid/graphics/PorterDuff$Mode;

    .line 619
    .line 620
    const/4 v7, 0x0

    .line 621
    invoke-virtual {v2, v7, v4}, Landroid/graphics/Canvas;->drawColor(ILandroid/graphics/PorterDuff$Mode;)V

    .line 622
    .line 623
    .line 624
    iget-object v4, v0, LUa/L;->V:[F

    .line 625
    .line 626
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 627
    .line 628
    .line 629
    sget-object v7, LUa/X;->a:Lz0/T;

    .line 630
    .line 631
    const-string v7, "bm"

    .line 632
    .line 633
    invoke-static {v9, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 634
    .line 635
    .line 636
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getWidth()I

    .line 637
    .line 638
    .line 639
    move-result v7

    .line 640
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getHeight()I

    .line 641
    .line 642
    .line 643
    move-result v8

    .line 644
    const/16 v10, 0x48

    .line 645
    .line 646
    new-array v10, v10, [F

    .line 647
    .line 648
    const/4 v12, 0x0

    .line 649
    :goto_8
    if-ge v12, v3, :cond_15

    .line 650
    .line 651
    const/4 v13, 0x0

    .line 652
    :goto_9
    if-ge v13, v3, :cond_14

    .line 653
    .line 654
    mul-int/lit8 v18, v12, 0xc

    .line 655
    .line 656
    const/16 v32, 0x2

    .line 657
    .line 658
    mul-int/lit8 v22, v13, 0x2

    .line 659
    .line 660
    add-int v22, v22, v18

    .line 661
    .line 662
    add-int/lit8 v18, v22, 0x1

    .line 663
    .line 664
    aget v23, v4, v22

    .line 665
    .line 666
    int-to-float v5, v7

    .line 667
    mul-float v23, v23, v5

    .line 668
    .line 669
    aput v23, v10, v22

    .line 670
    .line 671
    aget v5, v4, v18

    .line 672
    .line 673
    int-to-float v3, v8

    .line 674
    mul-float/2addr v5, v3

    .line 675
    aput v5, v10, v18

    .line 676
    .line 677
    add-int/lit8 v13, v13, 0x1

    .line 678
    .line 679
    const/4 v3, 0x6

    .line 680
    const/4 v5, 0x3

    .line 681
    goto :goto_9

    .line 682
    :cond_14
    add-int/lit8 v12, v12, 0x1

    .line 683
    .line 684
    const/4 v3, 0x6

    .line 685
    const/4 v5, 0x3

    .line 686
    goto :goto_8

    .line 687
    :cond_15
    const/16 v27, 0x0

    .line 688
    .line 689
    const/16 v28, 0x0

    .line 690
    .line 691
    const/16 v24, 0x5

    .line 692
    .line 693
    const/16 v25, 0x5

    .line 694
    .line 695
    const/16 v29, 0x0

    .line 696
    .line 697
    const/16 v30, 0x0

    .line 698
    .line 699
    move-object/from16 v22, v2

    .line 700
    .line 701
    move-object/from16 v23, v9

    .line 702
    .line 703
    move-object/from16 v26, v10

    .line 704
    .line 705
    invoke-virtual/range {v22 .. v30}, Landroid/graphics/Canvas;->drawBitmapMesh(Landroid/graphics/Bitmap;II[FI[IILandroid/graphics/Paint;)V

    .line 706
    .line 707
    .line 708
    new-instance v3, Landroid/util/Pair;

    .line 709
    .line 710
    invoke-direct {v3, v9, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 711
    .line 712
    .line 713
    move-object v9, v1

    .line 714
    :cond_16
    sget-object v1, Lcom/google/android/renderscript/Toolkit;->a:Lcom/google/android/renderscript/Toolkit;

    .line 715
    .line 716
    iget v2, v0, LUa/L;->a0:I

    .line 717
    .line 718
    invoke-static {v1, v9, v2}, Lcom/google/android/renderscript/Toolkit;->a(Lcom/google/android/renderscript/Toolkit;Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 719
    .line 720
    .line 721
    move-result-object v1

    .line 722
    iget-object v2, v0, LUa/L;->h0:Landroid/graphics/Matrix;

    .line 723
    .line 724
    invoke-virtual {v2}, Landroid/graphics/Matrix;->reset()V

    .line 725
    .line 726
    .line 727
    const/high16 v3, 0x41c00000    # 24.0f

    .line 728
    .line 729
    invoke-virtual {v2, v3, v3}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 730
    .line 731
    .line 732
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 733
    .line 734
    .line 735
    move-result v3

    .line 736
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 737
    .line 738
    .line 739
    move-result v4

    .line 740
    int-to-float v3, v3

    .line 741
    div-float v5, v3, v16

    .line 742
    .line 743
    sub-float/2addr v3, v5

    .line 744
    neg-float v3, v3

    .line 745
    div-float v3, v3, v31

    .line 746
    .line 747
    int-to-float v4, v4

    .line 748
    div-float v5, v4, v16

    .line 749
    .line 750
    sub-float/2addr v4, v5

    .line 751
    neg-float v4, v4

    .line 752
    div-float v4, v4, v31

    .line 753
    .line 754
    invoke-virtual {v2, v3, v4}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 755
    .line 756
    .line 757
    new-instance v3, Landroid/graphics/BitmapShader;

    .line 758
    .line 759
    sget-object v4, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 760
    .line 761
    sget-object v5, Landroid/graphics/Shader$TileMode;->MIRROR:Landroid/graphics/Shader$TileMode;

    .line 762
    .line 763
    invoke-direct {v3, v1, v4, v5}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    .line 764
    .line 765
    .line 766
    invoke-virtual {v3, v2}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 767
    .line 768
    .line 769
    new-instance v2, Lkotlin/Pair;

    .line 770
    .line 771
    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 772
    .line 773
    .line 774
    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 775
    .line 776
    .line 777
    move-result-object v1

    .line 778
    check-cast v1, Landroid/graphics/BitmapShader;

    .line 779
    .line 780
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 781
    .line 782
    .line 783
    move-result-object v2

    .line 784
    check-cast v2, Landroid/graphics/Bitmap;

    .line 785
    .line 786
    iput-object v1, v0, LUa/L;->h:Landroid/graphics/BitmapShader;

    .line 787
    .line 788
    iput-object v2, v0, LUa/L;->j:Landroid/graphics/Bitmap;

    .line 789
    .line 790
    if-eqz v11, :cond_1a

    .line 791
    .line 792
    cmp-long v1, v14, v19

    .line 793
    .line 794
    if-lez v1, :cond_1a

    .line 795
    .line 796
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 797
    .line 798
    .line 799
    move-result-wide v1

    .line 800
    sub-long/2addr v1, v14

    .line 801
    const-wide/16 v3, 0xf

    .line 802
    .line 803
    cmp-long v1, v1, v3

    .line 804
    .line 805
    if-lez v1, :cond_17

    .line 806
    .line 807
    iget v1, v0, LUa/L;->U:I

    .line 808
    .line 809
    add-int/lit8 v1, v1, 0x1

    .line 810
    .line 811
    iput v1, v0, LUa/L;->U:I

    .line 812
    .line 813
    goto :goto_a

    .line 814
    :cond_17
    iget-object v1, v0, LUa/L;->T:LUa/e;

    .line 815
    .line 816
    sget-object v2, LUa/e;->FULL:LUa/e;

    .line 817
    .line 818
    if-eq v1, v2, :cond_18

    .line 819
    .line 820
    iput-object v2, v0, LUa/L;->T:LUa/e;

    .line 821
    .line 822
    :cond_18
    const/4 v4, 0x0

    .line 823
    iput v4, v0, LUa/L;->U:I

    .line 824
    .line 825
    :goto_a
    iget v1, v0, LUa/L;->U:I

    .line 826
    .line 827
    const/4 v2, 0x6

    .line 828
    if-le v1, v2, :cond_19

    .line 829
    .line 830
    iget-object v1, v0, LUa/L;->T:LUa/e;

    .line 831
    .line 832
    sget-object v2, LUa/e;->STATIC:LUa/e;

    .line 833
    .line 834
    if-eq v1, v2, :cond_1a

    .line 835
    .line 836
    iput-object v2, v0, LUa/L;->T:LUa/e;

    .line 837
    .line 838
    goto :goto_b

    .line 839
    :cond_19
    const/4 v2, 0x3

    .line 840
    if-le v1, v2, :cond_1b

    .line 841
    .line 842
    iget-object v1, v0, LUa/L;->T:LUa/e;

    .line 843
    .line 844
    sget-object v3, LUa/e;->REDUCED:LUa/e;

    .line 845
    .line 846
    if-eq v1, v3, :cond_1b

    .line 847
    .line 848
    iput-object v3, v0, LUa/L;->T:LUa/e;

    .line 849
    .line 850
    goto :goto_c

    .line 851
    :cond_1a
    :goto_b
    const/4 v2, 0x3

    .line 852
    :cond_1b
    :goto_c
    iget v1, v0, LUa/L;->x:F

    .line 853
    .line 854
    cmpg-float v1, v1, v17

    .line 855
    .line 856
    if-gez v1, :cond_1c

    .line 857
    .line 858
    iget-object v1, v0, LUa/L;->k:Landroid/graphics/BitmapShader;

    .line 859
    .line 860
    if-eqz v1, :cond_1c

    .line 861
    .line 862
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 863
    .line 864
    .line 865
    iget v1, v0, LUa/L;->x:F

    .line 866
    .line 867
    sub-float v9, v17, v1

    .line 868
    .line 869
    const/16 v3, 0xff

    .line 870
    .line 871
    int-to-float v7, v3

    .line 872
    mul-float/2addr v9, v7

    .line 873
    float-to-int v1, v9

    .line 874
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 875
    .line 876
    .line 877
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 878
    .line 879
    .line 880
    move-result v1

    .line 881
    int-to-float v4, v1

    .line 882
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 883
    .line 884
    .line 885
    move-result v1

    .line 886
    int-to-float v5, v1

    .line 887
    move/from16 v33, v2

    .line 888
    .line 889
    const/4 v2, 0x0

    .line 890
    const/4 v3, 0x0

    .line 891
    move-object/from16 v1, p1

    .line 892
    .line 893
    move/from16 v8, v33

    .line 894
    .line 895
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 896
    .line 897
    .line 898
    iget-object v1, v0, LUa/L;->h:Landroid/graphics/BitmapShader;

    .line 899
    .line 900
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 901
    .line 902
    .line 903
    iget v1, v0, LUa/L;->x:F

    .line 904
    .line 905
    mul-float/2addr v1, v7

    .line 906
    float-to-int v1, v1

    .line 907
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 908
    .line 909
    .line 910
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 911
    .line 912
    .line 913
    move-result v1

    .line 914
    int-to-float v4, v1

    .line 915
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 916
    .line 917
    .line 918
    move-result v1

    .line 919
    int-to-float v5, v1

    .line 920
    move-object/from16 v1, p1

    .line 921
    .line 922
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 923
    .line 924
    .line 925
    const/16 v3, 0xff

    .line 926
    .line 927
    invoke-virtual {v6, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 928
    .line 929
    .line 930
    goto :goto_d

    .line 931
    :cond_1c
    move v8, v2

    .line 932
    iget-object v1, v0, LUa/L;->h:Landroid/graphics/BitmapShader;

    .line 933
    .line 934
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 935
    .line 936
    .line 937
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 938
    .line 939
    .line 940
    move-result v1

    .line 941
    int-to-float v4, v1

    .line 942
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 943
    .line 944
    .line 945
    move-result v1

    .line 946
    int-to-float v5, v1

    .line 947
    const/4 v2, 0x0

    .line 948
    const/4 v3, 0x0

    .line 949
    move-object/from16 v1, p1

    .line 950
    .line 951
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 952
    .line 953
    .line 954
    :goto_d
    if-nez v11, :cond_1d

    .line 955
    .line 956
    iget v1, v0, LUa/L;->x:F

    .line 957
    .line 958
    cmpg-float v1, v1, v17

    .line 959
    .line 960
    if-ltz v1, :cond_1d

    .line 961
    .line 962
    iget v1, v0, LUa/L;->M:F

    .line 963
    .line 964
    cmpg-float v1, v1, v17

    .line 965
    .line 966
    if-gez v1, :cond_21

    .line 967
    .line 968
    :cond_1d
    iget-object v1, v0, LUa/L;->T:LUa/e;

    .line 969
    .line 970
    sget-object v2, LUa/L$a;->a:[I

    .line 971
    .line 972
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 973
    .line 974
    .line 975
    move-result v1

    .line 976
    aget v1, v2, v1

    .line 977
    .line 978
    move/from16 v2, v21

    .line 979
    .line 980
    if-eq v1, v2, :cond_20

    .line 981
    .line 982
    const/4 v4, 0x2

    .line 983
    if-eq v1, v4, :cond_1e

    .line 984
    .line 985
    if-ne v1, v8, :cond_1f

    .line 986
    .line 987
    :cond_1e
    const/16 v9, 0x18

    .line 988
    .line 989
    goto :goto_e

    .line 990
    :cond_1f
    new-instance v0, Lai/n;

    .line 991
    .line 992
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 993
    .line 994
    .line 995
    throw v0

    .line 996
    :cond_20
    const/16 v9, 0x3c

    .line 997
    .line 998
    :goto_e
    const-wide/16 v1, 0x3e8

    .line 999
    .line 1000
    int-to-long v3, v9

    .line 1001
    div-long/2addr v1, v3

    .line 1002
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->postInvalidateDelayed(J)V

    .line 1003
    .line 1004
    .line 1005
    :cond_21
    :goto_f
    return-void
.end method

.method public final setRotation(F)V
    .locals 1

    .line 1
    iget v0, p0, LUa/L;->b:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, LUa/L;->b:F

    .line 9
    .line 10
    return-void
.end method

.method public final setTranslationY(F)V
    .locals 1

    .line 1
    iget v0, p0, LUa/L;->d:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, LUa/L;->d:F

    .line 9
    .line 10
    return-void
.end method
