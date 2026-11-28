.class public Lcom/viewpagerindicator/CirclePageIndicator;
.super Landroid/view/View;
.source "_"

# interfaces
.implements Lׅ/i31;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/viewpagerindicator/CirclePageIndicator$SavedState;
    }
.end annotation


# instance fields
.field public final A:Landroid/graphics/Paint;

.field public final B:F

.field public C:F

.field public H:Lׅ/m82;

.field public K:Landroidx/viewpager/widget/ViewPager;

.field public final O:Z

.field public P:I

.field public c:Z

.field public final o:I

.field public p:I

.field public final x:Landroid/graphics/Paint;

.field public final y:Landroid/graphics/Paint;

.field public final О:I

.field public Р:I

.field public С:I

.field public final о:Z

.field public р:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const v3, 0x7f010cba

    .line 8
    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 11
    .line 12
    .line 13
    new-instance v4, Landroid/graphics/Paint;

    .line 14
    .line 15
    const/4 v5, 0x1

    .line 16
    invoke-direct {v4, v5}, Landroid/graphics/Paint;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object v4, v0, Lcom/viewpagerindicator/CirclePageIndicator;->A:Landroid/graphics/Paint;

    .line 20
    .line 21
    new-instance v6, Landroid/graphics/Paint;

    .line 22
    .line 23
    invoke-direct {v6, v5}, Landroid/graphics/Paint;-><init>(I)V

    .line 24
    .line 25
    .line 26
    iput-object v6, v0, Lcom/viewpagerindicator/CirclePageIndicator;->x:Landroid/graphics/Paint;

    .line 27
    .line 28
    new-instance v7, Landroid/graphics/Paint;

    .line 29
    .line 30
    invoke-direct {v7, v5}, Landroid/graphics/Paint;-><init>(I)V

    .line 31
    .line 32
    .line 33
    iput-object v7, v0, Lcom/viewpagerindicator/CirclePageIndicator;->y:Landroid/graphics/Paint;

    .line 34
    .line 35
    const/high16 v8, -0x40800000    # -1.0f

    .line 36
    .line 37
    iput v8, v0, Lcom/viewpagerindicator/CirclePageIndicator;->C:F

    .line 38
    .line 39
    const/4 v8, -0x1

    .line 40
    iput v8, v0, Lcom/viewpagerindicator/CirclePageIndicator;->С:I

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/view/View;->isInEditMode()Z

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    if-eqz v8, :cond_0

    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    const v9, 0x7f0a0055

    .line 54
    .line 55
    .line 56
    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getColor(I)I

    .line 57
    .line 58
    .line 59
    move-result v9

    .line 60
    const v10, 0x7f0a0054

    .line 61
    .line 62
    .line 63
    invoke-virtual {v8, v10}, Landroid/content/res/Resources;->getColor(I)I

    .line 64
    .line 65
    .line 66
    move-result v10

    .line 67
    const v11, 0x7f0c0028

    .line 68
    .line 69
    .line 70
    invoke-virtual {v8, v11}, Landroid/content/res/Resources;->getInteger(I)I

    .line 71
    .line 72
    .line 73
    move-result v11

    .line 74
    const v12, 0x7f0a0056

    .line 75
    .line 76
    .line 77
    invoke-virtual {v8, v12}, Landroid/content/res/Resources;->getColor(I)I

    .line 78
    .line 79
    .line 80
    move-result v12

    .line 81
    const v13, 0x7f0b01cf

    .line 82
    .line 83
    .line 84
    invoke-virtual {v8, v13}, Landroid/content/res/Resources;->getDimension(I)F

    .line 85
    .line 86
    .line 87
    move-result v13

    .line 88
    const v14, 0x7f0b01ce

    .line 89
    .line 90
    .line 91
    invoke-virtual {v8, v14}, Landroid/content/res/Resources;->getDimension(I)F

    .line 92
    .line 93
    .line 94
    move-result v14

    .line 95
    const v15, 0x7f060004

    .line 96
    .line 97
    .line 98
    invoke-virtual {v8, v15}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 99
    .line 100
    .line 101
    move-result v15

    .line 102
    const v5, 0x7f060005

    .line 103
    .line 104
    .line 105
    invoke-virtual {v8, v5}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    sget-object v8, Lׅ/wa1;->p:[I

    .line 110
    .line 111
    move/from16 v16, v5

    .line 112
    .line 113
    const/4 v5, 0x0

    .line 114
    invoke-virtual {v1, v2, v8, v3, v5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    const/4 v3, 0x2

    .line 119
    invoke-virtual {v2, v3, v15}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    iput-boolean v3, v0, Lcom/viewpagerindicator/CirclePageIndicator;->O:Z

    .line 124
    .line 125
    invoke-virtual {v2, v5, v11}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    iput v3, v0, Lcom/viewpagerindicator/CirclePageIndicator;->О:I

    .line 130
    .line 131
    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 132
    .line 133
    invoke-virtual {v4, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 134
    .line 135
    .line 136
    const/4 v5, 0x5

    .line 137
    invoke-virtual {v2, v5, v9}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 138
    .line 139
    .line 140
    move-result v5

    .line 141
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 142
    .line 143
    .line 144
    sget-object v4, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 145
    .line 146
    invoke-virtual {v6, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 147
    .line 148
    .line 149
    const/16 v4, 0x8

    .line 150
    .line 151
    invoke-virtual {v2, v4, v12}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 152
    .line 153
    .line 154
    move-result v4

    .line 155
    invoke-virtual {v6, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 156
    .line 157
    .line 158
    const/4 v4, 0x3

    .line 159
    invoke-virtual {v2, v4, v13}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 160
    .line 161
    .line 162
    move-result v4

    .line 163
    invoke-virtual {v6, v4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v7, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 167
    .line 168
    .line 169
    const/4 v3, 0x4

    .line 170
    invoke-virtual {v2, v3, v10}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    invoke-virtual {v7, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 175
    .line 176
    .line 177
    const/4 v3, 0x6

    .line 178
    invoke-virtual {v2, v3, v14}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    iput v3, v0, Lcom/viewpagerindicator/CirclePageIndicator;->B:F

    .line 183
    .line 184
    const/4 v3, 0x7

    .line 185
    move/from16 v4, v16

    .line 186
    .line 187
    invoke-virtual {v2, v3, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    iput-boolean v3, v0, Lcom/viewpagerindicator/CirclePageIndicator;->о:Z

    .line 192
    .line 193
    const/4 v3, 0x1

    .line 194
    invoke-virtual {v2, v3}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    if-eqz v3, :cond_1

    .line 199
    .line 200
    invoke-virtual {v0, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 201
    .line 202
    .line 203
    :cond_1
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 204
    .line 205
    .line 206
    invoke-static {v1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-virtual {v1}, Landroid/view/ViewConfiguration;->getScaledPagingTouchSlop()I

    .line 211
    .line 212
    .line 213
    move-result v1

    .line 214
    iput v1, v0, Lcom/viewpagerindicator/CirclePageIndicator;->o:I

    .line 215
    .line 216
    return-void
.end method


# virtual methods
.method public final A(Landroidx/viewpager/widget/ViewPager;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->K:Landroidx/viewpager/widget/ViewPager;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p1, Landroidx/viewpager/widget/ViewPager;->K:Lׅ/h80;

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iput-object p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->K:Landroidx/viewpager/widget/ViewPager;

    .line 11
    .line 12
    iget-object v0, p1, Landroidx/viewpager/widget/ViewPager;->E:Ljava/util/ArrayList;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p1, Landroidx/viewpager/widget/ViewPager;->E:Ljava/util/ArrayList;

    .line 22
    .line 23
    :cond_1
    iget-object p1, p1, Landroidx/viewpager/widget/ViewPager;->E:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    const-string v0, "ViewPager does not have adapter instance."

    .line 35
    .line 36
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p1
.end method

.method public final B()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final X(Landroidx/viewpager/widget/ViewPager;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/viewpagerindicator/CirclePageIndicator;->A(Landroidx/viewpager/widget/ViewPager;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->K:Landroidx/viewpager/widget/ViewPager;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroidx/viewpager/widget/ViewPager;->с(I)V

    .line 9
    .line 10
    .line 11
    iput p2, p0, Lcom/viewpagerindicator/CirclePageIndicator;->Р:I

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p2, "ViewPager has not been bound."

    .line 20
    .line 21
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p1
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 14

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->K:Landroidx/viewpager/widget/ViewPager;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, v0, Landroidx/viewpager/widget/ViewPager;->K:Lׅ/h80;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    invoke-virtual {v0}, Lׅ/h80;->А()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    :goto_0
    return-void

    .line 21
    :cond_2
    iget v1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->Р:I

    .line 22
    .line 23
    if-lt v1, v0, :cond_4

    .line 24
    .line 25
    add-int/lit8 v0, v0, -0x1

    .line 26
    .line 27
    iget-object p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->K:Landroidx/viewpager/widget/ViewPager;

    .line 28
    .line 29
    if-eqz p1, :cond_3

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->с(I)V

    .line 32
    .line 33
    .line 34
    iput v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->Р:I

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string v0, "ViewPager has not been bound."

    .line 43
    .line 44
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p1

    .line 48
    :cond_4
    iget v1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->О:I

    .line 49
    .line 50
    if-nez v1, :cond_5

    .line 51
    .line 52
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    goto :goto_1

    .line 69
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    :goto_1
    const/high16 v6, 0x40400000    # 3.0f

    .line 86
    .line 87
    iget v7, p0, Lcom/viewpagerindicator/CirclePageIndicator;->B:F

    .line 88
    .line 89
    mul-float v6, v6, v7

    .line 90
    .line 91
    int-to-float v5, v5

    .line 92
    add-float/2addr v5, v7

    .line 93
    int-to-float v8, v3

    .line 94
    add-float/2addr v8, v7

    .line 95
    iget-boolean v9, p0, Lcom/viewpagerindicator/CirclePageIndicator;->O:Z

    .line 96
    .line 97
    const/high16 v10, 0x40000000    # 2.0f

    .line 98
    .line 99
    if-eqz v9, :cond_6

    .line 100
    .line 101
    sub-int/2addr v2, v3

    .line 102
    sub-int/2addr v2, v4

    .line 103
    int-to-float v2, v2

    .line 104
    div-float/2addr v2, v10

    .line 105
    int-to-float v3, v0

    .line 106
    mul-float v3, v3, v6

    .line 107
    .line 108
    div-float/2addr v3, v10

    .line 109
    sub-float/2addr v2, v3

    .line 110
    add-float/2addr v8, v2

    .line 111
    :cond_6
    iget-object v2, p0, Lcom/viewpagerindicator/CirclePageIndicator;->x:Landroid/graphics/Paint;

    .line 112
    .line 113
    invoke-virtual {v2}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    const/4 v4, 0x0

    .line 118
    cmpl-float v3, v3, v4

    .line 119
    .line 120
    if-lez v3, :cond_7

    .line 121
    .line 122
    invoke-virtual {v2}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    div-float/2addr v3, v10

    .line 127
    sub-float v3, v7, v3

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_7
    move v3, v7

    .line 131
    :goto_2
    const/4 v4, 0x0

    .line 132
    :goto_3
    if-ge v4, v0, :cond_b

    .line 133
    .line 134
    int-to-float v9, v4

    .line 135
    mul-float v9, v9, v6

    .line 136
    .line 137
    add-float/2addr v9, v8

    .line 138
    if-nez v1, :cond_8

    .line 139
    .line 140
    move v10, v5

    .line 141
    goto :goto_4

    .line 142
    :cond_8
    move v10, v9

    .line 143
    move v9, v5

    .line 144
    :goto_4
    iget-object v11, p0, Lcom/viewpagerindicator/CirclePageIndicator;->A:Landroid/graphics/Paint;

    .line 145
    .line 146
    invoke-virtual {v11}, Landroid/graphics/Paint;->getAlpha()I

    .line 147
    .line 148
    .line 149
    move-result v12

    .line 150
    if-lez v12, :cond_9

    .line 151
    .line 152
    invoke-virtual {p1, v9, v10, v3, v11}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 153
    .line 154
    .line 155
    :cond_9
    cmpl-float v11, v3, v7

    .line 156
    .line 157
    if-eqz v11, :cond_a

    .line 158
    .line 159
    invoke-virtual {p1, v9, v10, v7, v2}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 160
    .line 161
    .line 162
    :cond_a
    add-int/lit8 v4, v4, 0x1

    .line 163
    .line 164
    goto :goto_3

    .line 165
    :cond_b
    iget-boolean v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->о:Z

    .line 166
    .line 167
    if-eqz v0, :cond_c

    .line 168
    .line 169
    iget v2, p0, Lcom/viewpagerindicator/CirclePageIndicator;->P:I

    .line 170
    .line 171
    goto :goto_5

    .line 172
    :cond_c
    iget v2, p0, Lcom/viewpagerindicator/CirclePageIndicator;->Р:I

    .line 173
    .line 174
    :goto_5
    int-to-float v2, v2

    .line 175
    mul-float v2, v2, v6

    .line 176
    .line 177
    if-nez v0, :cond_d

    .line 178
    .line 179
    iget v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->р:F

    .line 180
    .line 181
    mul-float v0, v0, v6

    .line 182
    .line 183
    add-float/2addr v2, v0

    .line 184
    :cond_d
    if-nez v1, :cond_e

    .line 185
    .line 186
    add-float/2addr v8, v2

    .line 187
    move v13, v8

    .line 188
    move v8, v5

    .line 189
    move v5, v13

    .line 190
    goto :goto_6

    .line 191
    :cond_e
    add-float/2addr v8, v2

    .line 192
    :goto_6
    iget-object v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->y:Landroid/graphics/Paint;

    .line 193
    .line 194
    invoke-virtual {p1, v5, v8, v7, v0}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 195
    .line 196
    .line 197
    return-void
.end method

.method public final onMeasure(II)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->О:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/viewpagerindicator/CirclePageIndicator;->x(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0, p2}, Lcom/viewpagerindicator/CirclePageIndicator;->y(I)I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p0, p1}, Lcom/viewpagerindicator/CirclePageIndicator;->y(I)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-virtual {p0, p2}, Lcom/viewpagerindicator/CirclePageIndicator;->x(I)I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/viewpagerindicator/CirclePageIndicator$SavedState;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/AbsSavedState;->getSuperState()Landroid/os/Parcelable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-super {p0, v0}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 8
    .line 9
    .line 10
    iget p1, p1, Lcom/viewpagerindicator/CirclePageIndicator$SavedState;->currentPage:I

    .line 11
    .line 12
    iput p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->Р:I

    .line 13
    .line 14
    iput p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->P:I

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onSaveInstanceState()Landroid/os/Parcelable;
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/viewpagerindicator/CirclePageIndicator$SavedState;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Lcom/viewpagerindicator/CirclePageIndicator$SavedState;-><init>(Landroid/os/Parcelable;)V

    .line 8
    .line 9
    .line 10
    iget v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->Р:I

    .line 11
    .line 12
    iput v0, v1, Lcom/viewpagerindicator/CirclePageIndicator$SavedState;->currentPage:I

    .line 13
    .line 14
    return-object v1
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 11

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    goto/16 :goto_2

    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->K:Landroidx/viewpager/widget/ViewPager;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    goto/16 :goto_3

    .line 16
    .line 17
    :cond_1
    iget-object v0, v0, Landroidx/viewpager/widget/ViewPager;->K:Lׅ/h80;

    .line 18
    .line 19
    if-eqz v0, :cond_f

    .line 20
    .line 21
    invoke-virtual {v0}, Lׅ/h80;->А()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_2

    .line 26
    .line 27
    goto/16 :goto_3

    .line 28
    .line 29
    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    and-int/lit16 v3, v3, 0xff

    .line 34
    .line 35
    if-eqz v3, :cond_e

    .line 36
    .line 37
    const-string v4, ""

    .line 38
    .line 39
    const-string v5, "CirclePageIndicator"

    .line 40
    .line 41
    const/4 v6, 0x3

    .line 42
    if-eq v3, v1, :cond_a

    .line 43
    .line 44
    const/4 v7, 0x2

    .line 45
    if-eq v3, v7, :cond_7

    .line 46
    .line 47
    if-eq v3, v6, :cond_a

    .line 48
    .line 49
    const/4 v0, 0x5

    .line 50
    if-eq v3, v0, :cond_6

    .line 51
    .line 52
    const/4 v0, 0x6

    .line 53
    if-eq v3, v0, :cond_3

    .line 54
    .line 55
    goto/16 :goto_2

    .line 56
    .line 57
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    iget v4, p0, Lcom/viewpagerindicator/CirclePageIndicator;->С:I

    .line 66
    .line 67
    if-ne v3, v4, :cond_5

    .line 68
    .line 69
    if-nez v0, :cond_4

    .line 70
    .line 71
    const/4 v2, 0x1

    .line 72
    :cond_4
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    iput v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->С:I

    .line 77
    .line 78
    :cond_5
    iget v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->С:I

    .line 79
    .line 80
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    iput p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->C:F

    .line 89
    .line 90
    return v1

    .line 91
    :cond_6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    iput v2, p0, Lcom/viewpagerindicator/CirclePageIndicator;->C:F

    .line 100
    .line 101
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    iput p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->С:I

    .line 106
    .line 107
    return v1

    .line 108
    :cond_7
    iget v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->С:I

    .line 109
    .line 110
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    iget v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->C:F

    .line 119
    .line 120
    sub-float v0, p1, v0

    .line 121
    .line 122
    iget-boolean v2, p0, Lcom/viewpagerindicator/CirclePageIndicator;->c:Z

    .line 123
    .line 124
    if-nez v2, :cond_8

    .line 125
    .line 126
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    iget v3, p0, Lcom/viewpagerindicator/CirclePageIndicator;->o:I

    .line 131
    .line 132
    int-to-float v3, v3

    .line 133
    cmpl-float v2, v2, v3

    .line 134
    .line 135
    if-lez v2, :cond_8

    .line 136
    .line 137
    iput-boolean v1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->c:Z

    .line 138
    .line 139
    :cond_8
    iget-boolean v2, p0, Lcom/viewpagerindicator/CirclePageIndicator;->c:Z

    .line 140
    .line 141
    if-eqz v2, :cond_d

    .line 142
    .line 143
    iput p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->C:F

    .line 144
    .line 145
    :try_start_0
    iget-object p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->K:Landroidx/viewpager/widget/ViewPager;

    .line 146
    .line 147
    iget-boolean v2, p1, Landroidx/viewpager/widget/ViewPager;->s:Z

    .line 148
    .line 149
    if-nez v2, :cond_9

    .line 150
    .line 151
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->А()Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    if-eqz p1, :cond_d

    .line 156
    .line 157
    goto :goto_0

    .line 158
    :catchall_0
    move-exception p1

    .line 159
    goto :goto_1

    .line 160
    :cond_9
    :goto_0
    iget-object p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->K:Landroidx/viewpager/widget/ViewPager;

    .line 161
    .line 162
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->у(F)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 163
    .line 164
    .line 165
    return v1

    .line 166
    :goto_1
    invoke-static {v5, v4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 167
    .line 168
    .line 169
    goto :goto_2

    .line 170
    :cond_a
    iget-boolean v7, p0, Lcom/viewpagerindicator/CirclePageIndicator;->c:Z

    .line 171
    .line 172
    if-nez v7, :cond_c

    .line 173
    .line 174
    invoke-virtual {v0}, Lׅ/h80;->А()I

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 179
    .line 180
    .line 181
    move-result v7

    .line 182
    int-to-float v7, v7

    .line 183
    const/high16 v8, 0x40000000    # 2.0f

    .line 184
    .line 185
    div-float v8, v7, v8

    .line 186
    .line 187
    const/high16 v9, 0x40c00000    # 6.0f

    .line 188
    .line 189
    div-float/2addr v7, v9

    .line 190
    iget v9, p0, Lcom/viewpagerindicator/CirclePageIndicator;->Р:I

    .line 191
    .line 192
    if-lez v9, :cond_b

    .line 193
    .line 194
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 195
    .line 196
    .line 197
    move-result v9

    .line 198
    sub-float v10, v8, v7

    .line 199
    .line 200
    cmpg-float v9, v9, v10

    .line 201
    .line 202
    if-gez v9, :cond_b

    .line 203
    .line 204
    if-eq v3, v6, :cond_d

    .line 205
    .line 206
    iget-object p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->K:Landroidx/viewpager/widget/ViewPager;

    .line 207
    .line 208
    iget v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->Р:I

    .line 209
    .line 210
    sub-int/2addr v0, v1

    .line 211
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->с(I)V

    .line 212
    .line 213
    .line 214
    return v1

    .line 215
    :cond_b
    iget v9, p0, Lcom/viewpagerindicator/CirclePageIndicator;->Р:I

    .line 216
    .line 217
    sub-int/2addr v0, v1

    .line 218
    if-ge v9, v0, :cond_c

    .line 219
    .line 220
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 221
    .line 222
    .line 223
    move-result p1

    .line 224
    add-float/2addr v8, v7

    .line 225
    cmpl-float p1, p1, v8

    .line 226
    .line 227
    if-lez p1, :cond_c

    .line 228
    .line 229
    if-eq v3, v6, :cond_d

    .line 230
    .line 231
    iget-object p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->K:Landroidx/viewpager/widget/ViewPager;

    .line 232
    .line 233
    iget v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->Р:I

    .line 234
    .line 235
    add-int/2addr v0, v1

    .line 236
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->с(I)V

    .line 237
    .line 238
    .line 239
    return v1

    .line 240
    :cond_c
    iput-boolean v2, p0, Lcom/viewpagerindicator/CirclePageIndicator;->c:Z

    .line 241
    .line 242
    const/4 p1, -0x1

    .line 243
    iput p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->С:I

    .line 244
    .line 245
    :try_start_1
    iget-object p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->K:Landroidx/viewpager/widget/ViewPager;

    .line 246
    .line 247
    iget-boolean v0, p1, Landroidx/viewpager/widget/ViewPager;->s:Z

    .line 248
    .line 249
    if-eqz v0, :cond_d

    .line 250
    .line 251
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->y()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 252
    .line 253
    .line 254
    return v1

    .line 255
    :catchall_1
    move-exception p1

    .line 256
    invoke-static {v5, v4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 257
    .line 258
    .line 259
    :cond_d
    :goto_2
    return v1

    .line 260
    :cond_e
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 261
    .line 262
    .line 263
    move-result v0

    .line 264
    iput v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->С:I

    .line 265
    .line 266
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 267
    .line 268
    .line 269
    move-result p1

    .line 270
    iput p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->C:F

    .line 271
    .line 272
    return v1

    .line 273
    :cond_f
    :goto_3
    return v2
.end method

.method public final x(I)I
    .locals 5

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/high16 v1, 0x40000000    # 2.0f

    .line 10
    .line 11
    if-eq v0, v1, :cond_3

    .line 12
    .line 13
    iget-object v1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->K:Landroidx/viewpager/widget/ViewPager;

    .line 14
    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v1, v1, Landroidx/viewpager/widget/ViewPager;->K:Lׅ/h80;

    .line 19
    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-virtual {v1}, Lׅ/h80;->А()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    add-int/2addr v3, v2

    .line 36
    int-to-float v2, v3

    .line 37
    mul-int/lit8 v3, v1, 0x2

    .line 38
    .line 39
    int-to-float v3, v3

    .line 40
    iget v4, p0, Lcom/viewpagerindicator/CirclePageIndicator;->B:F

    .line 41
    .line 42
    mul-float v3, v3, v4

    .line 43
    .line 44
    add-float/2addr v3, v2

    .line 45
    add-int/lit8 v1, v1, -0x1

    .line 46
    .line 47
    int-to-float v1, v1

    .line 48
    mul-float v1, v1, v4

    .line 49
    .line 50
    add-float/2addr v1, v3

    .line 51
    const/high16 v2, 0x3f800000    # 1.0f

    .line 52
    .line 53
    add-float/2addr v1, v2

    .line 54
    float-to-int v1, v1

    .line 55
    const/high16 v2, -0x80000000

    .line 56
    .line 57
    if-ne v0, v2, :cond_2

    .line 58
    .line 59
    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    return p1

    .line 64
    :cond_2
    return v1

    .line 65
    :cond_3
    :goto_0
    return p1
.end method

.method public final y(I)I
    .locals 3

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/high16 v1, 0x40000000    # 2.0f

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    return p1

    .line 14
    :cond_0
    const/high16 v1, 0x40000000    # 2.0f

    .line 15
    .line 16
    iget v2, p0, Lcom/viewpagerindicator/CirclePageIndicator;->B:F

    .line 17
    .line 18
    mul-float v2, v2, v1

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    int-to-float v1, v1

    .line 25
    add-float/2addr v2, v1

    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    int-to-float v1, v1

    .line 31
    add-float/2addr v2, v1

    .line 32
    const/high16 v1, 0x3f800000    # 1.0f

    .line 33
    .line 34
    add-float/2addr v2, v1

    .line 35
    float-to-int v1, v2

    .line 36
    const/high16 v2, -0x80000000

    .line 37
    .line 38
    if-ne v0, v2, :cond_1

    .line 39
    .line 40
    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    return p1

    .line 45
    :cond_1
    return v1
.end method

.method public final А(I)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->о:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->p:I

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    :cond_0
    iput p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->Р:I

    .line 10
    .line 11
    iput p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->P:I

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 14
    .line 15
    .line 16
    :cond_1
    iget-object v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->H:Lׅ/m82;

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    invoke-interface {v0, p1}, Lׅ/m82;->А(I)V

    .line 21
    .line 22
    .line 23
    :cond_2
    return-void
.end method

.method public final В(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->p:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->H:Lׅ/m82;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lׅ/m82;->В(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final Х(Lׅ/vf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->H:Lׅ/m82;

    .line 2
    .line 3
    return-void
.end method

.method public final х(IIF)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/viewpagerindicator/CirclePageIndicator;->Р:I

    .line 2
    .line 3
    iput p3, p0, Lcom/viewpagerindicator/CirclePageIndicator;->р:F

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/viewpagerindicator/CirclePageIndicator;->H:Lׅ/m82;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0, p1, p2, p3}, Lׅ/m82;->х(IIF)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
