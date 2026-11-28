.class public final Lcom/auris/widget/player/AABounds;
.super Lcom/auris/widget/base/InvisibleView;
.source "_"


# instance fields
.field public final A:Lׅ/sj0;

.field public final B:Lׅ/P;

.field public final H:I

.field public final K:I

.field public final x:I

.field public final y:I

.field public final Р:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 29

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
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v1, v2, v3}, Lcom/auris/widget/base/InvisibleView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 9
    .line 10
    .line 11
    new-instance v4, Lׅ/x61;

    .line 12
    .line 13
    invoke-direct {v4, v3}, Lׅ/x61;-><init>(Z)V

    .line 14
    .line 15
    .line 16
    new-instance v4, Lׅ/sj0;

    .line 17
    .line 18
    invoke-direct {v4}, Lׅ/sj0;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v4, v0, Lcom/auris/widget/player/AABounds;->A:Lׅ/sj0;

    .line 22
    .line 23
    sget-object v4, Lׅ/wa1;->В:[I

    .line 24
    .line 25
    invoke-virtual {v1, v2, v4, v3, v3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const/16 v2, 0xe

    .line 30
    .line 31
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    const/4 v2, 0x2

    .line 38
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    iput v2, v0, Lcom/auris/widget/player/AABounds;->x:I

    .line 43
    .line 44
    sget-object v2, Lׅ/dc0;->B:Lׅ/dc0;

    .line 45
    .line 46
    new-instance v4, Lׅ/P;

    .line 47
    .line 48
    const/high16 v5, 0x3f800000    # 1.0f

    .line 49
    .line 50
    const/4 v6, 0x1

    .line 51
    invoke-virtual {v1, v3, v6, v6, v5}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    invoke-virtual {v1, v6, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    const/4 v6, 0x7

    .line 60
    invoke-virtual {v1, v6, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 61
    .line 62
    .line 63
    move-result v8

    .line 64
    const/16 v6, 0xd

    .line 65
    .line 66
    invoke-virtual {v1, v6, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 67
    .line 68
    .line 69
    move-result v9

    .line 70
    const/16 v6, 0x8

    .line 71
    .line 72
    invoke-virtual {v1, v6, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 73
    .line 74
    .line 75
    move-result v10

    .line 76
    const/16 v6, 0x9

    .line 77
    .line 78
    invoke-virtual {v2, v1, v6}, Lׅ/dc0;->y(Landroid/content/res/TypedArray;I)I

    .line 79
    .line 80
    .line 81
    move-result v11

    .line 82
    const/16 v6, 0xa

    .line 83
    .line 84
    invoke-virtual {v2, v1, v6}, Lׅ/dc0;->y(Landroid/content/res/TypedArray;I)I

    .line 85
    .line 86
    .line 87
    move-result v12

    .line 88
    const/16 v6, 0xb

    .line 89
    .line 90
    invoke-virtual {v2, v1, v6}, Lׅ/dc0;->y(Landroid/content/res/TypedArray;I)I

    .line 91
    .line 92
    .line 93
    move-result v13

    .line 94
    const/16 v6, 0xc

    .line 95
    .line 96
    invoke-virtual {v2, v1, v6}, Lׅ/dc0;->y(Landroid/content/res/TypedArray;I)I

    .line 97
    .line 98
    .line 99
    move-result v14

    .line 100
    const/4 v2, 0x3

    .line 101
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 102
    .line 103
    .line 104
    move-result v15

    .line 105
    const/4 v2, 0x4

    .line 106
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 107
    .line 108
    .line 109
    move-result v16

    .line 110
    const/4 v2, 0x5

    .line 111
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 112
    .line 113
    .line 114
    move-result v17

    .line 115
    const/4 v2, 0x6

    .line 116
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 117
    .line 118
    .line 119
    move-result v18

    .line 120
    const/16 v2, 0xf

    .line 121
    .line 122
    const/high16 v6, 0x3fe00000    # 1.75f

    .line 123
    .line 124
    invoke-virtual {v1, v2, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 125
    .line 126
    .line 127
    move-result v27

    .line 128
    const/16 v2, 0x10

    .line 129
    .line 130
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    int-to-float v2, v2

    .line 135
    move v6, v5

    .line 136
    const/4 v5, 0x1

    .line 137
    const/16 v19, 0x0

    .line 138
    .line 139
    const/16 v20, 0x0

    .line 140
    .line 141
    const/16 v21, 0x0

    .line 142
    .line 143
    const/16 v22, 0x0

    .line 144
    .line 145
    const/16 v23, 0x0

    .line 146
    .line 147
    const/16 v24, 0x0

    .line 148
    .line 149
    const/high16 v25, 0x3f800000    # 1.0f

    .line 150
    .line 151
    const/high16 v26, 0x3f800000    # 1.0f

    .line 152
    .line 153
    move/from16 v28, v2

    .line 154
    .line 155
    invoke-direct/range {v4 .. v28}, Lׅ/P;-><init>(IFIIIIIIIIIIIIFZFZFZFFFF)V

    .line 156
    .line 157
    .line 158
    iput-object v4, v0, Lcom/auris/widget/player/AABounds;->B:Lׅ/P;

    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_0
    const/4 v2, 0x0

    .line 162
    iput-object v2, v0, Lcom/auris/widget/player/AABounds;->B:Lׅ/P;

    .line 163
    .line 164
    :goto_0
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    iput v1, v0, Lcom/auris/widget/player/AABounds;->y:I

    .line 172
    .line 173
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    iput v1, v0, Lcom/auris/widget/player/AABounds;->K:I

    .line 178
    .line 179
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    iput v1, v0, Lcom/auris/widget/player/AABounds;->H:I

    .line 184
    .line 185
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    iput v1, v0, Lcom/auris/widget/player/AABounds;->Р:I

    .line 190
    .line 191
    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 8

    .line 1
    iget v0, p0, Lcom/auris/widget/player/AABounds;->x:I

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v2, 0x1e

    .line 8
    .line 9
    if-lt v1, v2, :cond_0

    .line 10
    .line 11
    invoke-static {}, Landroid/view/WindowInsets$Type;->systemBars()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {}, Landroid/view/WindowInsets$Type;->displayCutout()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    or-int/2addr v1, v2

    .line 20
    invoke-virtual {p1, v1}, Landroid/view/WindowInsets;->getInsetsIgnoringVisibility(I)Landroid/graphics/Insets;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Lׅ/ug;->у(Landroid/graphics/Insets;)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    invoke-static {v1}, Lׅ/ug;->Н(Landroid/graphics/Insets;)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    invoke-static {v1}, Lׅ/ug;->х(Landroid/graphics/Insets;)I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    invoke-static {v1}, Lׅ/ug;->K(Landroid/graphics/Insets;)I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/16 v2, 0x1d

    .line 42
    .line 43
    if-ne v1, v2, :cond_1

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getSystemWindowInsets()Landroid/graphics/Insets;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {v1}, Lׅ/ug;->у(Landroid/graphics/Insets;)I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    invoke-static {v1}, Lׅ/ug;->Н(Landroid/graphics/Insets;)I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    invoke-static {v1}, Lׅ/ug;->х(Landroid/graphics/Insets;)I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    invoke-static {v1}, Lׅ/ug;->K(Landroid/graphics/Insets;)I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getSystemWindowInsetTop()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getSystemWindowInsetBottom()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getSystemWindowInsetLeft()I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getSystemWindowInsetRight()I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    :goto_0
    and-int/lit8 v5, v0, 0x1

    .line 83
    .line 84
    iget v6, p0, Lcom/auris/widget/player/AABounds;->K:I

    .line 85
    .line 86
    if-eqz v5, :cond_2

    .line 87
    .line 88
    sget-object v5, Lׅ/c40;->р:Lׅ/xu1;

    .line 89
    .line 90
    iget-boolean v5, v5, Lׅ/ih;->А:Z

    .line 91
    .line 92
    if-nez v5, :cond_2

    .line 93
    .line 94
    add-int/2addr v6, v2

    .line 95
    :cond_2
    and-int/lit8 v0, v0, 0x2

    .line 96
    .line 97
    iget v2, p0, Lcom/auris/widget/player/AABounds;->H:I

    .line 98
    .line 99
    iget v5, p0, Lcom/auris/widget/player/AABounds;->Р:I

    .line 100
    .line 101
    iget v7, p0, Lcom/auris/widget/player/AABounds;->y:I

    .line 102
    .line 103
    if-eqz v0, :cond_4

    .line 104
    .line 105
    if-eqz v3, :cond_3

    .line 106
    .line 107
    add-int/2addr v5, v3

    .line 108
    :cond_3
    add-int/2addr v7, v4

    .line 109
    add-int/2addr v2, v1

    .line 110
    :cond_4
    invoke-virtual {p0, v7, v6, v2, v5}, Landroid/view/View;->setPadding(IIII)V

    .line 111
    .line 112
    .line 113
    :cond_5
    invoke-super {p0, p1}, Landroid/view/View;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    return-object p1
.end method

.method public final onMeasure(II)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/AABounds;->B:Lׅ/P;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    invoke-virtual/range {v0 .. v6}, Lׅ/P;->s(IIIIII)V

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    iget-object p2, p0, Lcom/auris/widget/player/AABounds;->A:Lׅ/sj0;

    .line 34
    .line 35
    invoke-virtual {v0, p1, p1, p2}, Lׅ/P;->w(IILׅ/sj0;)F

    .line 36
    .line 37
    .line 38
    iget v3, p2, Lׅ/sj0;->A:I

    .line 39
    .line 40
    iget v4, v0, Lׅ/P;->a:I

    .line 41
    .line 42
    sub-int/2addr v3, v4

    .line 43
    iput v3, p2, Lׅ/sj0;->A:I

    .line 44
    .line 45
    iget v3, p2, Lׅ/sj0;->В:I

    .line 46
    .line 47
    iget v4, v0, Lׅ/P;->С:I

    .line 48
    .line 49
    add-int/2addr v3, v4

    .line 50
    iput v3, p2, Lׅ/sj0;->В:I

    .line 51
    .line 52
    iget v3, p2, Lׅ/sj0;->А:I

    .line 53
    .line 54
    iget v0, v0, Lׅ/P;->с:I

    .line 55
    .line 56
    sub-int/2addr v3, v0

    .line 57
    iput v3, p2, Lׅ/sj0;->А:I

    .line 58
    .line 59
    invoke-virtual {p2}, Lׅ/sj0;->Р()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    invoke-virtual {p2}, Lׅ/sj0;->B()I

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    add-int/2addr v3, p2

    .line 80
    const/high16 p2, -0x80000000

    .line 81
    .line 82
    invoke-static {v1, p2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    invoke-static {v2, p2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    invoke-static {v0, v1, p1}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    invoke-static {v3, p2, p1}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    invoke-virtual {p0, v0, p1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/auris/widget/base/InvisibleView;->onMeasure(II)V

    .line 103
    .line 104
    .line 105
    return-void
.end method
