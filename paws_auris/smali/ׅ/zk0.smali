.class public abstract Lׅ/zk0;
.super Landroid/view/ViewGroup;
.source "_"


# instance fields
.field public final A:I

.field public B:Z

.field public final C:I

.field public H:I

.field public final K:I

.field public final O:I

.field public final P:Z

.field public final o:I

.field public p:[I

.field public x:I

.field public y:I

.field public final О:Landroid/graphics/drawable/Drawable;

.field public final Р:F

.field public final о:I

.field public р:[I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 9

    .line 1
    const/4 v5, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v5}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    const/4 p3, 0x1

    .line 6
    iput-boolean p3, p0, Lׅ/zk0;->B:Z

    .line 7
    .line 8
    const/4 v6, -0x1

    .line 9
    iput v6, p0, Lׅ/zk0;->A:I

    .line 10
    .line 11
    const/4 v7, 0x0

    .line 12
    iput v7, p0, Lׅ/zk0;->x:I

    .line 13
    .line 14
    const v0, 0x800033

    .line 15
    .line 16
    .line 17
    iput v0, p0, Lׅ/zk0;->K:I

    .line 18
    .line 19
    sget-object v2, Lׅ/xa1;->Н:[I

    .line 20
    .line 21
    invoke-static {p1, p2, v2, v5}, Lׅ/ft0;->n(Landroid/content/Context;Landroid/util/AttributeSet;[II)Lׅ/ft0;

    .line 22
    .line 23
    .line 24
    move-result-object v8

    .line 25
    iget-object v0, v8, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 26
    .line 27
    move-object v4, v0

    .line 28
    check-cast v4, Landroid/content/res/TypedArray;

    .line 29
    .line 30
    move-object v0, p0

    .line 31
    move-object v1, p1

    .line 32
    move-object v3, p2

    .line 33
    invoke-static/range {v0 .. v5}, Lׅ/t72;->p(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;I)V

    .line 34
    .line 35
    .line 36
    iget-object p1, v8, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, Landroid/content/res/TypedArray;

    .line 39
    .line 40
    invoke-virtual {p1, p3, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    if-ltz p2, :cond_0

    .line 45
    .line 46
    iget v1, v0, Lׅ/zk0;->y:I

    .line 47
    .line 48
    if-eq v1, p2, :cond_0

    .line 49
    .line 50
    iput p2, v0, Lׅ/zk0;->y:I

    .line 51
    .line 52
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 53
    .line 54
    .line 55
    :cond_0
    invoke-virtual {p1, v7, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    if-ltz p2, :cond_3

    .line 60
    .line 61
    iget v1, v0, Lׅ/zk0;->K:I

    .line 62
    .line 63
    if-eq v1, p2, :cond_3

    .line 64
    .line 65
    const v1, 0x800007

    .line 66
    .line 67
    .line 68
    and-int/2addr v1, p2

    .line 69
    if-nez v1, :cond_1

    .line 70
    .line 71
    const v1, 0x800003

    .line 72
    .line 73
    .line 74
    or-int/2addr p2, v1

    .line 75
    :cond_1
    and-int/lit8 v1, p2, 0x70

    .line 76
    .line 77
    if-nez v1, :cond_2

    .line 78
    .line 79
    or-int/lit8 p2, p2, 0x30

    .line 80
    .line 81
    :cond_2
    iput p2, v0, Lׅ/zk0;->K:I

    .line 82
    .line 83
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 84
    .line 85
    .line 86
    :cond_3
    const/4 p2, 0x2

    .line 87
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 88
    .line 89
    .line 90
    move-result p2

    .line 91
    if-nez p2, :cond_4

    .line 92
    .line 93
    iput-boolean p2, v0, Lׅ/zk0;->B:Z

    .line 94
    .line 95
    :cond_4
    const/4 p2, 0x4

    .line 96
    const/high16 v1, -0x40800000    # -1.0f

    .line 97
    .line 98
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    iput p2, v0, Lׅ/zk0;->Р:F

    .line 103
    .line 104
    const/4 p2, 0x3

    .line 105
    invoke-virtual {p1, p2, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    iput p2, v0, Lׅ/zk0;->A:I

    .line 110
    .line 111
    const/4 p2, 0x6

    .line 112
    invoke-virtual {p1, p2, v7}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    iput-boolean p2, v0, Lׅ/zk0;->P:Z

    .line 117
    .line 118
    const/4 p2, 0x5

    .line 119
    invoke-virtual {v8, p2}, Lׅ/ft0;->с(I)Landroid/graphics/drawable/Drawable;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    iget-object v1, v0, Lׅ/zk0;->О:Landroid/graphics/drawable/Drawable;

    .line 124
    .line 125
    if-ne p2, v1, :cond_5

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_5
    iput-object p2, v0, Lׅ/zk0;->О:Landroid/graphics/drawable/Drawable;

    .line 129
    .line 130
    if-eqz p2, :cond_6

    .line 131
    .line 132
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    iput v1, v0, Lׅ/zk0;->O:I

    .line 137
    .line 138
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    iput v1, v0, Lׅ/zk0;->о:I

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_6
    iput v7, v0, Lׅ/zk0;->O:I

    .line 146
    .line 147
    iput v7, v0, Lׅ/zk0;->о:I

    .line 148
    .line 149
    :goto_0
    if-nez p2, :cond_7

    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_7
    const/4 p3, 0x0

    .line 153
    :goto_1
    invoke-virtual {p0, p3}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 157
    .line 158
    .line 159
    :goto_2
    const/4 p2, 0x7

    .line 160
    invoke-virtual {p1, p2, v7}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 161
    .line 162
    .line 163
    move-result p2

    .line 164
    iput p2, v0, Lׅ/zk0;->o:I

    .line 165
    .line 166
    const/16 p2, 0x8

    .line 167
    .line 168
    invoke-virtual {p1, p2, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 169
    .line 170
    .line 171
    move-result p1

    .line 172
    iput p1, v0, Lׅ/zk0;->C:I

    .line 173
    .line 174
    invoke-virtual {v8}, Lׅ/ft0;->t()V

    .line 175
    .line 176
    .line 177
    return-void
.end method


# virtual methods
.method public A()Lׅ/yk0;
    .locals 3

    .line 1
    iget v0, p0, Lׅ/zk0;->y:I

    .line 2
    .line 3
    const/4 v1, -0x2

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Lׅ/yk0;

    .line 7
    .line 8
    invoke-direct {v0, v1, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 9
    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v2, 0x1

    .line 13
    if-ne v0, v2, :cond_1

    .line 14
    .line 15
    new-instance v0, Lׅ/yk0;

    .line 16
    .line 17
    const/4 v2, -0x1

    .line 18
    invoke-direct {v0, v2, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 19
    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    return-object v0
.end method

.method public final B(Landroid/graphics/Canvas;I)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lׅ/zk0;->C:I

    .line 6
    .line 7
    add-int/2addr v0, v1

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    sub-int/2addr v2, v3

    .line 17
    sub-int/2addr v2, v1

    .line 18
    iget v1, p0, Lׅ/zk0;->о:I

    .line 19
    .line 20
    add-int/2addr v1, p2

    .line 21
    iget-object v3, p0, Lׅ/zk0;->О:Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    invoke-virtual {v3, v0, p2, v2, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, Lׅ/zk0;->О:Landroid/graphics/drawable/Drawable;

    .line 27
    .line 28
    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final X(I)Z
    .locals 4

    .line 1
    iget v0, p0, Lׅ/zk0;->o:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-nez p1, :cond_1

    .line 6
    .line 7
    and-int/lit8 p1, v0, 0x1

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    return v2

    .line 12
    :cond_0
    return v1

    .line 13
    :cond_1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-ne p1, v3, :cond_3

    .line 18
    .line 19
    and-int/lit8 p1, v0, 0x4

    .line 20
    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    return v1

    .line 25
    :cond_3
    and-int/lit8 v0, v0, 0x2

    .line 26
    .line 27
    if-eqz v0, :cond_5

    .line 28
    .line 29
    sub-int/2addr p1, v2

    .line 30
    :goto_0
    if-ltz p1, :cond_5

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const/16 v3, 0x8

    .line 41
    .line 42
    if-eq v0, v3, :cond_4

    .line 43
    .line 44
    return v2

    .line 45
    :cond_4
    add-int/lit8 p1, p1, -0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_5
    return v1
.end method

.method public checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/yk0;

    .line 2
    .line 3
    return p1
.end method

.method public bridge synthetic generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/zk0;->A()Lׅ/yk0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/zk0;->х(Landroid/util/AttributeSet;)Lׅ/yk0;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lׅ/zk0;->Х(Landroid/view/ViewGroup$LayoutParams;)Lׅ/yk0;

    move-result-object p1

    return-object p1
.end method

.method public final getBaseline()I
    .locals 5

    .line 1
    iget v0, p0, Lׅ/zk0;->A:I

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Landroid/view/ViewGroup;->getBaseline()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-le v1, v0, :cond_6

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Landroid/view/View;->getBaseline()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, -0x1

    .line 25
    if-ne v2, v3, :cond_2

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    return v3

    .line 30
    :cond_1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 31
    .line 32
    const-string v1, "mBaselineAlignedChildIndex of LinearLayout points to a View that doesn\'t know how to get its baseline."

    .line 33
    .line 34
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0

    .line 38
    :cond_2
    iget v0, p0, Lׅ/zk0;->x:I

    .line 39
    .line 40
    iget v3, p0, Lׅ/zk0;->y:I

    .line 41
    .line 42
    const/4 v4, 0x1

    .line 43
    if-ne v3, v4, :cond_5

    .line 44
    .line 45
    iget v3, p0, Lׅ/zk0;->K:I

    .line 46
    .line 47
    and-int/lit8 v3, v3, 0x70

    .line 48
    .line 49
    const/16 v4, 0x30

    .line 50
    .line 51
    if-eq v3, v4, :cond_5

    .line 52
    .line 53
    const/16 v4, 0x10

    .line 54
    .line 55
    if-eq v3, v4, :cond_4

    .line 56
    .line 57
    const/16 v4, 0x50

    .line 58
    .line 59
    if-eq v3, v4, :cond_3

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getBottom()I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    sub-int/2addr v0, v3

    .line 71
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    sub-int/2addr v0, v3

    .line 76
    iget v3, p0, Lׅ/zk0;->H:I

    .line 77
    .line 78
    sub-int/2addr v0, v3

    .line 79
    goto :goto_0

    .line 80
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getBottom()I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    sub-int/2addr v3, v4

    .line 89
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    sub-int/2addr v3, v4

    .line 94
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    sub-int/2addr v3, v4

    .line 99
    iget v4, p0, Lׅ/zk0;->H:I

    .line 100
    .line 101
    sub-int/2addr v3, v4

    .line 102
    div-int/lit8 v3, v3, 0x2

    .line 103
    .line 104
    add-int/2addr v0, v3

    .line 105
    :cond_5
    :goto_0
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    check-cast v1, Lׅ/yk0;

    .line 110
    .line 111
    iget v1, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 112
    .line 113
    add-int/2addr v0, v1

    .line 114
    add-int/2addr v0, v2

    .line 115
    return v0

    .line 116
    :cond_6
    new-instance v0, Ljava/lang/RuntimeException;

    .line 117
    .line 118
    const-string v1, "mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds."

    .line 119
    .line 120
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    throw v0
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/zk0;->О:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_6

    .line 6
    .line 7
    :cond_0
    iget v0, p0, Lׅ/zk0;->y:I

    .line 8
    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x1

    .line 13
    if-ne v0, v3, :cond_4

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    :goto_0
    iget v4, p0, Lׅ/zk0;->о:I

    .line 20
    .line 21
    if-ge v2, v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    if-eqz v5, :cond_1

    .line 28
    .line 29
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-eq v6, v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0, v2}, Lׅ/zk0;->X(I)Z

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    if-eqz v6, :cond_1

    .line 40
    .line 41
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    check-cast v6, Lׅ/yk0;

    .line 46
    .line 47
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    iget v6, v6, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 52
    .line 53
    sub-int/2addr v5, v6

    .line 54
    sub-int/2addr v5, v4

    .line 55
    invoke-virtual {p0, p1, v5}, Lׅ/zk0;->B(Landroid/graphics/Canvas;I)V

    .line 56
    .line 57
    .line 58
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    invoke-virtual {p0, v0}, Lׅ/zk0;->X(I)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_c

    .line 66
    .line 67
    sub-int/2addr v0, v3

    .line 68
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-nez v0, :cond_3

    .line 73
    .line 74
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    sub-int/2addr v0, v1

    .line 83
    sub-int/2addr v0, v4

    .line 84
    goto :goto_1

    .line 85
    :cond_3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Lׅ/yk0;

    .line 90
    .line 91
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    iget v1, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 96
    .line 97
    add-int/2addr v0, v1

    .line 98
    :goto_1
    invoke-virtual {p0, p1, v0}, Lׅ/zk0;->B(Landroid/graphics/Canvas;I)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    sget-boolean v4, Lׅ/s82;->В:Z

    .line 107
    .line 108
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    if-ne v4, v3, :cond_5

    .line 113
    .line 114
    const/4 v4, 0x1

    .line 115
    goto :goto_2

    .line 116
    :cond_5
    const/4 v4, 0x0

    .line 117
    :goto_2
    iget v5, p0, Lׅ/zk0;->O:I

    .line 118
    .line 119
    if-ge v2, v0, :cond_8

    .line 120
    .line 121
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    if-eqz v6, :cond_7

    .line 126
    .line 127
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 128
    .line 129
    .line 130
    move-result v7

    .line 131
    if-eq v7, v1, :cond_7

    .line 132
    .line 133
    invoke-virtual {p0, v2}, Lׅ/zk0;->X(I)Z

    .line 134
    .line 135
    .line 136
    move-result v7

    .line 137
    if-eqz v7, :cond_7

    .line 138
    .line 139
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    check-cast v7, Lׅ/yk0;

    .line 144
    .line 145
    if-eqz v4, :cond_6

    .line 146
    .line 147
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    iget v6, v7, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 152
    .line 153
    add-int/2addr v5, v6

    .line 154
    goto :goto_3

    .line 155
    :cond_6
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 156
    .line 157
    .line 158
    move-result v6

    .line 159
    iget v7, v7, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 160
    .line 161
    sub-int/2addr v6, v7

    .line 162
    sub-int v5, v6, v5

    .line 163
    .line 164
    :goto_3
    invoke-virtual {p0, p1, v5}, Lׅ/zk0;->А(Landroid/graphics/Canvas;I)V

    .line 165
    .line 166
    .line 167
    :cond_7
    add-int/lit8 v2, v2, 0x1

    .line 168
    .line 169
    goto :goto_2

    .line 170
    :cond_8
    invoke-virtual {p0, v0}, Lׅ/zk0;->X(I)Z

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    if-eqz v1, :cond_c

    .line 175
    .line 176
    sub-int/2addr v0, v3

    .line 177
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    if-nez v0, :cond_a

    .line 182
    .line 183
    if-eqz v4, :cond_9

    .line 184
    .line 185
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    goto :goto_5

    .line 190
    :cond_9
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    :goto_4
    sub-int/2addr v0, v1

    .line 199
    sub-int/2addr v0, v5

    .line 200
    goto :goto_5

    .line 201
    :cond_a
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    check-cast v1, Lׅ/yk0;

    .line 206
    .line 207
    if-eqz v4, :cond_b

    .line 208
    .line 209
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    iget v1, v1, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 214
    .line 215
    goto :goto_4

    .line 216
    :cond_b
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    iget v1, v1, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 221
    .line 222
    add-int/2addr v0, v1

    .line 223
    :goto_5
    invoke-virtual {p0, p1, v0}, Lׅ/zk0;->А(Landroid/graphics/Canvas;I)V

    .line 224
    .line 225
    .line 226
    :cond_c
    :goto_6
    return-void
.end method

.method public final onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "androidx.appcompat.widget.LinearLayoutCompat"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "androidx.appcompat.widget.LinearLayoutCompat"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onLayout(ZIIII)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lׅ/zk0;->y:I

    .line 4
    .line 5
    iget v2, v0, Lׅ/zk0;->K:I

    .line 6
    .line 7
    const/4 v3, 0x5

    .line 8
    const/16 v4, 0x8

    .line 9
    .line 10
    const/16 v6, 0x50

    .line 11
    .line 12
    const/16 v7, 0x10

    .line 13
    .line 14
    const v8, 0x800007

    .line 15
    .line 16
    .line 17
    const/4 v9, 0x2

    .line 18
    const/4 v10, 0x1

    .line 19
    if-ne v1, v10, :cond_8

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    sub-int v11, p4, p2

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 28
    .line 29
    .line 30
    move-result v12

    .line 31
    sub-int v12, v11, v12

    .line 32
    .line 33
    sub-int/2addr v11, v1

    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 35
    .line 36
    .line 37
    move-result v13

    .line 38
    sub-int/2addr v11, v13

    .line 39
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 40
    .line 41
    .line 42
    move-result v13

    .line 43
    and-int/lit8 v14, v2, 0x70

    .line 44
    .line 45
    and-int/2addr v2, v8

    .line 46
    if-eq v14, v7, :cond_1

    .line 47
    .line 48
    if-eq v14, v6, :cond_0

    .line 49
    .line 50
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    add-int v6, v6, p5

    .line 60
    .line 61
    sub-int v6, v6, p3

    .line 62
    .line 63
    iget v7, v0, Lׅ/zk0;->H:I

    .line 64
    .line 65
    sub-int/2addr v6, v7

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    sub-int v7, p5, p3

    .line 72
    .line 73
    iget v8, v0, Lׅ/zk0;->H:I

    .line 74
    .line 75
    sub-int/2addr v7, v8

    .line 76
    div-int/2addr v7, v9

    .line 77
    add-int/2addr v6, v7

    .line 78
    :goto_0
    const/4 v5, 0x0

    .line 79
    :goto_1
    if-ge v5, v13, :cond_17

    .line 80
    .line 81
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    if-nez v7, :cond_3

    .line 86
    .line 87
    :cond_2
    const/16 p1, 0x2

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_3
    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    if-eq v8, v4, :cond_2

    .line 95
    .line 96
    invoke-virtual {v7}, Landroid/view/View;->getMeasuredWidth()I

    .line 97
    .line 98
    .line 99
    move-result v8

    .line 100
    invoke-virtual {v7}, Landroid/view/View;->getMeasuredHeight()I

    .line 101
    .line 102
    .line 103
    move-result v14

    .line 104
    invoke-virtual {v7}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 105
    .line 106
    .line 107
    move-result-object v15

    .line 108
    check-cast v15, Lׅ/yk0;

    .line 109
    .line 110
    const/16 p1, 0x2

    .line 111
    .line 112
    iget v9, v15, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 113
    .line 114
    if-gez v9, :cond_4

    .line 115
    .line 116
    move v9, v2

    .line 117
    :cond_4
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    invoke-static {v9, v4}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    and-int/lit8 v4, v4, 0x7

    .line 126
    .line 127
    if-eq v4, v10, :cond_6

    .line 128
    .line 129
    if-eq v4, v3, :cond_5

    .line 130
    .line 131
    iget v4, v15, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 132
    .line 133
    add-int/2addr v4, v1

    .line 134
    goto :goto_3

    .line 135
    :cond_5
    sub-int v4, v12, v8

    .line 136
    .line 137
    iget v9, v15, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 138
    .line 139
    :goto_2
    sub-int/2addr v4, v9

    .line 140
    goto :goto_3

    .line 141
    :cond_6
    sub-int v4, v11, v8

    .line 142
    .line 143
    div-int/lit8 v4, v4, 0x2

    .line 144
    .line 145
    add-int/2addr v4, v1

    .line 146
    iget v9, v15, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 147
    .line 148
    add-int/2addr v4, v9

    .line 149
    iget v9, v15, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 150
    .line 151
    goto :goto_2

    .line 152
    :goto_3
    invoke-virtual {v0, v5}, Lׅ/zk0;->X(I)Z

    .line 153
    .line 154
    .line 155
    move-result v9

    .line 156
    if-eqz v9, :cond_7

    .line 157
    .line 158
    iget v9, v0, Lׅ/zk0;->о:I

    .line 159
    .line 160
    add-int/2addr v6, v9

    .line 161
    :cond_7
    iget v9, v15, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 162
    .line 163
    add-int/2addr v6, v9

    .line 164
    add-int/2addr v8, v4

    .line 165
    add-int v9, v6, v14

    .line 166
    .line 167
    invoke-virtual {v7, v4, v6, v8, v9}, Landroid/view/View;->layout(IIII)V

    .line 168
    .line 169
    .line 170
    iget v4, v15, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 171
    .line 172
    add-int/2addr v14, v4

    .line 173
    add-int/2addr v14, v6

    .line 174
    move v6, v14

    .line 175
    :goto_4
    add-int/lit8 v5, v5, 0x1

    .line 176
    .line 177
    const/16 v4, 0x8

    .line 178
    .line 179
    const/4 v9, 0x2

    .line 180
    goto :goto_1

    .line 181
    :cond_8
    const/16 p1, 0x2

    .line 182
    .line 183
    sget-boolean v1, Lׅ/s82;->В:Z

    .line 184
    .line 185
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    if-ne v1, v10, :cond_9

    .line 190
    .line 191
    const/4 v1, 0x1

    .line 192
    goto :goto_5

    .line 193
    :cond_9
    const/4 v1, 0x0

    .line 194
    :goto_5
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 195
    .line 196
    .line 197
    move-result v4

    .line 198
    sub-int v9, p5, p3

    .line 199
    .line 200
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 201
    .line 202
    .line 203
    move-result v11

    .line 204
    sub-int v11, v9, v11

    .line 205
    .line 206
    sub-int/2addr v9, v4

    .line 207
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 208
    .line 209
    .line 210
    move-result v12

    .line 211
    sub-int/2addr v9, v12

    .line 212
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 213
    .line 214
    .line 215
    move-result v12

    .line 216
    and-int/2addr v8, v2

    .line 217
    and-int/lit8 v2, v2, 0x70

    .line 218
    .line 219
    iget-boolean v13, v0, Lׅ/zk0;->B:Z

    .line 220
    .line 221
    iget-object v14, v0, Lׅ/zk0;->р:[I

    .line 222
    .line 223
    iget-object v15, v0, Lׅ/zk0;->p:[I

    .line 224
    .line 225
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    .line 226
    .line 227
    .line 228
    move-result v5

    .line 229
    invoke-static {v8, v5}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 230
    .line 231
    .line 232
    move-result v5

    .line 233
    if-eq v5, v10, :cond_b

    .line 234
    .line 235
    if-eq v5, v3, :cond_a

    .line 236
    .line 237
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 238
    .line 239
    .line 240
    move-result v3

    .line 241
    goto :goto_6

    .line 242
    :cond_a
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 243
    .line 244
    .line 245
    move-result v3

    .line 246
    add-int v3, v3, p4

    .line 247
    .line 248
    sub-int v3, v3, p2

    .line 249
    .line 250
    iget v5, v0, Lׅ/zk0;->H:I

    .line 251
    .line 252
    sub-int/2addr v3, v5

    .line 253
    goto :goto_6

    .line 254
    :cond_b
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 255
    .line 256
    .line 257
    move-result v3

    .line 258
    sub-int v5, p4, p2

    .line 259
    .line 260
    iget v8, v0, Lׅ/zk0;->H:I

    .line 261
    .line 262
    sub-int/2addr v5, v8

    .line 263
    div-int/lit8 v5, v5, 0x2

    .line 264
    .line 265
    add-int/2addr v3, v5

    .line 266
    :goto_6
    if-eqz v1, :cond_c

    .line 267
    .line 268
    add-int/lit8 v1, v12, -0x1

    .line 269
    .line 270
    const/4 v8, -0x1

    .line 271
    goto :goto_7

    .line 272
    :cond_c
    const/4 v1, 0x0

    .line 273
    const/4 v8, 0x1

    .line 274
    :goto_7
    const/4 v10, 0x0

    .line 275
    const/16 v17, 0x1

    .line 276
    .line 277
    :goto_8
    if-ge v10, v12, :cond_17

    .line 278
    .line 279
    mul-int v18, v8, v10

    .line 280
    .line 281
    add-int v6, v18, v1

    .line 282
    .line 283
    invoke-virtual {v0, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 284
    .line 285
    .line 286
    move-result-object v7

    .line 287
    if-nez v7, :cond_d

    .line 288
    .line 289
    move/from16 p3, v1

    .line 290
    .line 291
    move/from16 p5, v2

    .line 292
    .line 293
    :goto_9
    move/from16 v20, v4

    .line 294
    .line 295
    goto/16 :goto_e

    .line 296
    .line 297
    :cond_d
    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    .line 298
    .line 299
    .line 300
    move-result v5

    .line 301
    move/from16 p3, v1

    .line 302
    .line 303
    const/16 v1, 0x8

    .line 304
    .line 305
    if-eq v5, v1, :cond_16

    .line 306
    .line 307
    invoke-virtual {v7}, Landroid/view/View;->getMeasuredWidth()I

    .line 308
    .line 309
    .line 310
    move-result v5

    .line 311
    invoke-virtual {v7}, Landroid/view/View;->getMeasuredHeight()I

    .line 312
    .line 313
    .line 314
    move-result v16

    .line 315
    invoke-virtual {v7}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 316
    .line 317
    .line 318
    move-result-object v19

    .line 319
    move-object/from16 v1, v19

    .line 320
    .line 321
    check-cast v1, Lׅ/yk0;

    .line 322
    .line 323
    move/from16 p5, v2

    .line 324
    .line 325
    if-eqz v13, :cond_e

    .line 326
    .line 327
    iget v2, v1, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 328
    .line 329
    move/from16 v19, v3

    .line 330
    .line 331
    const/4 v3, -0x1

    .line 332
    if-eq v2, v3, :cond_f

    .line 333
    .line 334
    invoke-virtual {v7}, Landroid/view/View;->getBaseline()I

    .line 335
    .line 336
    .line 337
    move-result v3

    .line 338
    goto :goto_a

    .line 339
    :cond_e
    move/from16 v19, v3

    .line 340
    .line 341
    :cond_f
    const/4 v3, -0x1

    .line 342
    :goto_a
    iget v2, v1, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 343
    .line 344
    if-gez v2, :cond_10

    .line 345
    .line 346
    move/from16 v2, p5

    .line 347
    .line 348
    :cond_10
    and-int/lit8 v2, v2, 0x70

    .line 349
    .line 350
    move/from16 v20, v4

    .line 351
    .line 352
    const/16 v4, 0x10

    .line 353
    .line 354
    if-eq v2, v4, :cond_13

    .line 355
    .line 356
    const/16 v4, 0x30

    .line 357
    .line 358
    if-eq v2, v4, :cond_12

    .line 359
    .line 360
    const/16 v4, 0x50

    .line 361
    .line 362
    if-eq v2, v4, :cond_11

    .line 363
    .line 364
    move/from16 v2, v20

    .line 365
    .line 366
    const/4 v4, -0x1

    .line 367
    goto :goto_c

    .line 368
    :cond_11
    sub-int v2, v11, v16

    .line 369
    .line 370
    iget v4, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 371
    .line 372
    sub-int/2addr v2, v4

    .line 373
    const/4 v4, -0x1

    .line 374
    if-eq v3, v4, :cond_14

    .line 375
    .line 376
    invoke-virtual {v7}, Landroid/view/View;->getMeasuredHeight()I

    .line 377
    .line 378
    .line 379
    move-result v21

    .line 380
    sub-int v21, v21, v3

    .line 381
    .line 382
    aget v3, v15, p1

    .line 383
    .line 384
    sub-int v3, v3, v21

    .line 385
    .line 386
    :goto_b
    sub-int/2addr v2, v3

    .line 387
    goto :goto_c

    .line 388
    :cond_12
    const/4 v4, -0x1

    .line 389
    iget v2, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 390
    .line 391
    add-int v2, v20, v2

    .line 392
    .line 393
    if-eq v3, v4, :cond_14

    .line 394
    .line 395
    aget v21, v14, v17

    .line 396
    .line 397
    sub-int v21, v21, v3

    .line 398
    .line 399
    add-int v2, v21, v2

    .line 400
    .line 401
    goto :goto_c

    .line 402
    :cond_13
    const/4 v4, -0x1

    .line 403
    sub-int v2, v9, v16

    .line 404
    .line 405
    div-int/lit8 v2, v2, 0x2

    .line 406
    .line 407
    add-int v2, v2, v20

    .line 408
    .line 409
    iget v3, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 410
    .line 411
    add-int/2addr v2, v3

    .line 412
    iget v3, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 413
    .line 414
    goto :goto_b

    .line 415
    :cond_14
    :goto_c
    invoke-virtual {v0, v6}, Lׅ/zk0;->X(I)Z

    .line 416
    .line 417
    .line 418
    move-result v3

    .line 419
    if-eqz v3, :cond_15

    .line 420
    .line 421
    iget v3, v0, Lׅ/zk0;->O:I

    .line 422
    .line 423
    add-int v3, v19, v3

    .line 424
    .line 425
    goto :goto_d

    .line 426
    :cond_15
    move/from16 v3, v19

    .line 427
    .line 428
    :goto_d
    iget v6, v1, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 429
    .line 430
    add-int/2addr v3, v6

    .line 431
    add-int v6, v3, v5

    .line 432
    .line 433
    add-int v4, v2, v16

    .line 434
    .line 435
    invoke-virtual {v7, v3, v2, v6, v4}, Landroid/view/View;->layout(IIII)V

    .line 436
    .line 437
    .line 438
    iget v1, v1, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 439
    .line 440
    add-int/2addr v5, v1

    .line 441
    add-int/2addr v5, v3

    .line 442
    move v3, v5

    .line 443
    goto :goto_e

    .line 444
    :cond_16
    move/from16 p5, v2

    .line 445
    .line 446
    move/from16 v19, v3

    .line 447
    .line 448
    goto/16 :goto_9

    .line 449
    .line 450
    :goto_e
    add-int/lit8 v10, v10, 0x1

    .line 451
    .line 452
    move/from16 v1, p3

    .line 453
    .line 454
    move/from16 v2, p5

    .line 455
    .line 456
    move/from16 v4, v20

    .line 457
    .line 458
    const/16 v6, 0x50

    .line 459
    .line 460
    const/16 v7, 0x10

    .line 461
    .line 462
    goto/16 :goto_8

    .line 463
    .line 464
    :cond_17
    return-void
.end method

.method public onMeasure(II)V
    .locals 38

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lׅ/zk0;->y:I

    .line 4
    .line 5
    iget v6, v0, Lׅ/zk0;->Р:F

    .line 6
    .line 7
    const/4 v8, -0x2

    .line 8
    iget-boolean v9, v0, Lׅ/zk0;->P:Z

    .line 9
    .line 10
    const/4 v11, 0x0

    .line 11
    const/high16 v12, 0x40000000    # 2.0f

    .line 12
    .line 13
    const/16 v13, 0x8

    .line 14
    .line 15
    const/high16 v15, -0x80000000

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    if-ne v1, v2, :cond_29

    .line 19
    .line 20
    iput v11, v0, Lׅ/zk0;->H:I

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-static/range {p1 .. p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    invoke-static/range {p2 .. p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v7, 0x0

    .line 36
    const/4 v10, 0x0

    .line 37
    const/16 v16, 0x0

    .line 38
    .line 39
    const v17, 0xffffff

    .line 40
    .line 41
    .line 42
    const/16 v18, 0x0

    .line 43
    .line 44
    const/16 v19, 0x0

    .line 45
    .line 46
    const/16 v21, 0x0

    .line 47
    .line 48
    const/16 v22, 0x0

    .line 49
    .line 50
    const/16 v23, 0x0

    .line 51
    .line 52
    const/16 v24, 0x1

    .line 53
    .line 54
    :goto_0
    if-ge v5, v1, :cond_11

    .line 55
    .line 56
    move/from16 v25, v1

    .line 57
    .line 58
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    if-nez v1, :cond_0

    .line 63
    .line 64
    iget v1, v0, Lׅ/zk0;->H:I

    .line 65
    .line 66
    iput v1, v0, Lׅ/zk0;->H:I

    .line 67
    .line 68
    :goto_1
    move/from16 v2, p1

    .line 69
    .line 70
    move v8, v3

    .line 71
    move/from16 v28, v6

    .line 72
    .line 73
    move/from16 v29, v9

    .line 74
    .line 75
    move/from16 v14, v25

    .line 76
    .line 77
    const/16 v26, 0x1

    .line 78
    .line 79
    move v6, v4

    .line 80
    move v9, v5

    .line 81
    move/from16 v4, p2

    .line 82
    .line 83
    goto/16 :goto_c

    .line 84
    .line 85
    :cond_0
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-ne v2, v13, :cond_1

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_1
    invoke-virtual {v0, v5}, Lׅ/zk0;->X(I)Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-eqz v2, :cond_2

    .line 97
    .line 98
    iget v2, v0, Lׅ/zk0;->H:I

    .line 99
    .line 100
    iget v13, v0, Lׅ/zk0;->о:I

    .line 101
    .line 102
    add-int/2addr v2, v13

    .line 103
    iput v2, v0, Lׅ/zk0;->H:I

    .line 104
    .line 105
    :cond_2
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    move-object v13, v2

    .line 110
    check-cast v13, Lׅ/yk0;

    .line 111
    .line 112
    iget v2, v13, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 113
    .line 114
    add-float v16, v16, v2

    .line 115
    .line 116
    if-ne v4, v12, :cond_3

    .line 117
    .line 118
    iget v14, v13, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 119
    .line 120
    if-nez v14, :cond_3

    .line 121
    .line 122
    cmpl-float v14, v2, v18

    .line 123
    .line 124
    if-lez v14, :cond_3

    .line 125
    .line 126
    iget v2, v0, Lׅ/zk0;->H:I

    .line 127
    .line 128
    iget v14, v13, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 129
    .line 130
    add-int/2addr v14, v2

    .line 131
    iget v12, v13, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 132
    .line 133
    add-int/2addr v14, v12

    .line 134
    invoke-static {v2, v14}, Ljava/lang/Math;->max(II)I

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    iput v2, v0, Lׅ/zk0;->H:I

    .line 139
    .line 140
    move/from16 v2, p1

    .line 141
    .line 142
    move v8, v3

    .line 143
    move/from16 v28, v6

    .line 144
    .line 145
    move/from16 v29, v9

    .line 146
    .line 147
    move/from16 v14, v25

    .line 148
    .line 149
    const/16 v19, 0x1

    .line 150
    .line 151
    const/16 v26, 0x1

    .line 152
    .line 153
    move v6, v4

    .line 154
    move v9, v5

    .line 155
    move/from16 v4, p2

    .line 156
    .line 157
    goto :goto_5

    .line 158
    :cond_3
    iget v12, v13, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 159
    .line 160
    if-nez v12, :cond_4

    .line 161
    .line 162
    cmpl-float v2, v2, v18

    .line 163
    .line 164
    if-lez v2, :cond_4

    .line 165
    .line 166
    iput v8, v13, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 167
    .line 168
    const/4 v12, 0x0

    .line 169
    goto :goto_2

    .line 170
    :cond_4
    const/high16 v12, -0x80000000

    .line 171
    .line 172
    :goto_2
    cmpl-float v2, v16, v18

    .line 173
    .line 174
    if-nez v2, :cond_5

    .line 175
    .line 176
    iget v2, v0, Lׅ/zk0;->H:I

    .line 177
    .line 178
    move v14, v5

    .line 179
    move v5, v2

    .line 180
    move v2, v14

    .line 181
    :goto_3
    move v14, v3

    .line 182
    goto :goto_4

    .line 183
    :cond_5
    move v2, v5

    .line 184
    const/4 v5, 0x0

    .line 185
    goto :goto_3

    .line 186
    :goto_4
    const/4 v3, 0x0

    .line 187
    move/from16 v28, v6

    .line 188
    .line 189
    move/from16 v29, v9

    .line 190
    .line 191
    move v8, v14

    .line 192
    move/from16 v14, v25

    .line 193
    .line 194
    const/16 v26, 0x1

    .line 195
    .line 196
    move v9, v2

    .line 197
    move v6, v4

    .line 198
    move/from16 v2, p1

    .line 199
    .line 200
    move/from16 v4, p2

    .line 201
    .line 202
    invoke-virtual/range {v0 .. v5}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 203
    .line 204
    .line 205
    if-eq v12, v15, :cond_6

    .line 206
    .line 207
    iput v12, v13, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 208
    .line 209
    :cond_6
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    iget v5, v0, Lׅ/zk0;->H:I

    .line 214
    .line 215
    add-int v12, v5, v3

    .line 216
    .line 217
    iget v15, v13, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 218
    .line 219
    add-int/2addr v12, v15

    .line 220
    iget v15, v13, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 221
    .line 222
    add-int/2addr v12, v15

    .line 223
    invoke-static {v5, v12}, Ljava/lang/Math;->max(II)I

    .line 224
    .line 225
    .line 226
    move-result v5

    .line 227
    iput v5, v0, Lׅ/zk0;->H:I

    .line 228
    .line 229
    if-eqz v29, :cond_7

    .line 230
    .line 231
    invoke-static {v3, v11}, Ljava/lang/Math;->max(II)I

    .line 232
    .line 233
    .line 234
    move-result v11

    .line 235
    :cond_7
    :goto_5
    iget v3, v0, Lׅ/zk0;->A:I

    .line 236
    .line 237
    if-ltz v3, :cond_8

    .line 238
    .line 239
    add-int/lit8 v5, v9, 0x1

    .line 240
    .line 241
    if-ne v3, v5, :cond_8

    .line 242
    .line 243
    iget v5, v0, Lׅ/zk0;->H:I

    .line 244
    .line 245
    iput v5, v0, Lׅ/zk0;->x:I

    .line 246
    .line 247
    :cond_8
    if-ge v9, v3, :cond_9

    .line 248
    .line 249
    iget v3, v13, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 250
    .line 251
    cmpl-float v3, v3, v18

    .line 252
    .line 253
    if-gtz v3, :cond_a

    .line 254
    .line 255
    :cond_9
    const/high16 v3, 0x40000000    # 2.0f

    .line 256
    .line 257
    goto :goto_6

    .line 258
    :cond_a
    new-instance v1, Ljava/lang/RuntimeException;

    .line 259
    .line 260
    const-string v2, "A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won\'t work.  Either remove the weight, or don\'t set mBaselineAlignedChildIndex."

    .line 261
    .line 262
    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    throw v1

    .line 266
    :goto_6
    if-eq v8, v3, :cond_b

    .line 267
    .line 268
    iget v3, v13, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 269
    .line 270
    const/4 v5, -0x1

    .line 271
    if-ne v3, v5, :cond_b

    .line 272
    .line 273
    const/4 v3, 0x1

    .line 274
    const/16 v23, 0x1

    .line 275
    .line 276
    goto :goto_7

    .line 277
    :cond_b
    const/4 v3, 0x0

    .line 278
    :goto_7
    iget v5, v13, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 279
    .line 280
    iget v12, v13, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 281
    .line 282
    add-int/2addr v5, v12

    .line 283
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 284
    .line 285
    .line 286
    move-result v12

    .line 287
    add-int/2addr v12, v5

    .line 288
    move/from16 v15, v21

    .line 289
    .line 290
    invoke-static {v15, v12}, Ljava/lang/Math;->max(II)I

    .line 291
    .line 292
    .line 293
    move-result v15

    .line 294
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredState()I

    .line 295
    .line 296
    .line 297
    move-result v1

    .line 298
    move/from16 v21, v3

    .line 299
    .line 300
    move/from16 v3, v22

    .line 301
    .line 302
    invoke-static {v3, v1}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    if-eqz v24, :cond_c

    .line 307
    .line 308
    iget v3, v13, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 309
    .line 310
    move/from16 v22, v1

    .line 311
    .line 312
    const/4 v1, -0x1

    .line 313
    if-ne v3, v1, :cond_d

    .line 314
    .line 315
    const/4 v1, 0x1

    .line 316
    goto :goto_8

    .line 317
    :cond_c
    move/from16 v22, v1

    .line 318
    .line 319
    :cond_d
    const/4 v1, 0x0

    .line 320
    :goto_8
    iget v3, v13, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 321
    .line 322
    cmpl-float v3, v3, v18

    .line 323
    .line 324
    if-lez v3, :cond_f

    .line 325
    .line 326
    if-eqz v21, :cond_e

    .line 327
    .line 328
    goto :goto_9

    .line 329
    :cond_e
    move v5, v12

    .line 330
    :goto_9
    invoke-static {v10, v5}, Ljava/lang/Math;->max(II)I

    .line 331
    .line 332
    .line 333
    move-result v10

    .line 334
    goto :goto_b

    .line 335
    :cond_f
    if-eqz v21, :cond_10

    .line 336
    .line 337
    goto :goto_a

    .line 338
    :cond_10
    move v5, v12

    .line 339
    :goto_a
    invoke-static {v7, v5}, Ljava/lang/Math;->max(II)I

    .line 340
    .line 341
    .line 342
    move-result v7

    .line 343
    :goto_b
    move/from16 v24, v1

    .line 344
    .line 345
    move/from16 v21, v15

    .line 346
    .line 347
    :goto_c
    add-int/lit8 v5, v9, 0x1

    .line 348
    .line 349
    move v4, v6

    .line 350
    move v3, v8

    .line 351
    move v1, v14

    .line 352
    move/from16 v6, v28

    .line 353
    .line 354
    move/from16 v9, v29

    .line 355
    .line 356
    const/4 v2, 0x1

    .line 357
    const/4 v8, -0x2

    .line 358
    const/high16 v12, 0x40000000    # 2.0f

    .line 359
    .line 360
    const/16 v13, 0x8

    .line 361
    .line 362
    const/high16 v15, -0x80000000

    .line 363
    .line 364
    goto/16 :goto_0

    .line 365
    .line 366
    :cond_11
    move/from16 v2, p1

    .line 367
    .line 368
    move v14, v1

    .line 369
    move v8, v3

    .line 370
    move/from16 v28, v6

    .line 371
    .line 372
    move/from16 v29, v9

    .line 373
    .line 374
    move/from16 v15, v21

    .line 375
    .line 376
    move/from16 v3, v22

    .line 377
    .line 378
    const/16 v26, 0x1

    .line 379
    .line 380
    move v6, v4

    .line 381
    move/from16 v4, p2

    .line 382
    .line 383
    iget v1, v0, Lׅ/zk0;->H:I

    .line 384
    .line 385
    if-lez v1, :cond_12

    .line 386
    .line 387
    invoke-virtual {v0, v14}, Lׅ/zk0;->X(I)Z

    .line 388
    .line 389
    .line 390
    move-result v1

    .line 391
    if-eqz v1, :cond_12

    .line 392
    .line 393
    iget v1, v0, Lׅ/zk0;->H:I

    .line 394
    .line 395
    iget v5, v0, Lׅ/zk0;->о:I

    .line 396
    .line 397
    add-int/2addr v1, v5

    .line 398
    iput v1, v0, Lׅ/zk0;->H:I

    .line 399
    .line 400
    :cond_12
    if-eqz v29, :cond_16

    .line 401
    .line 402
    const/high16 v1, -0x80000000

    .line 403
    .line 404
    if-eq v6, v1, :cond_13

    .line 405
    .line 406
    if-nez v6, :cond_16

    .line 407
    .line 408
    :cond_13
    const/4 v1, 0x0

    .line 409
    iput v1, v0, Lׅ/zk0;->H:I

    .line 410
    .line 411
    const/4 v1, 0x0

    .line 412
    :goto_d
    if-ge v1, v14, :cond_16

    .line 413
    .line 414
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 415
    .line 416
    .line 417
    move-result-object v5

    .line 418
    if-nez v5, :cond_14

    .line 419
    .line 420
    iget v5, v0, Lׅ/zk0;->H:I

    .line 421
    .line 422
    iput v5, v0, Lׅ/zk0;->H:I

    .line 423
    .line 424
    goto :goto_e

    .line 425
    :cond_14
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 426
    .line 427
    .line 428
    move-result v9

    .line 429
    const/16 v12, 0x8

    .line 430
    .line 431
    if-ne v9, v12, :cond_15

    .line 432
    .line 433
    goto :goto_e

    .line 434
    :cond_15
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 435
    .line 436
    .line 437
    move-result-object v5

    .line 438
    check-cast v5, Lׅ/yk0;

    .line 439
    .line 440
    iget v9, v0, Lׅ/zk0;->H:I

    .line 441
    .line 442
    add-int v12, v9, v11

    .line 443
    .line 444
    iget v13, v5, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 445
    .line 446
    add-int/2addr v12, v13

    .line 447
    iget v5, v5, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 448
    .line 449
    add-int/2addr v12, v5

    .line 450
    invoke-static {v9, v12}, Ljava/lang/Math;->max(II)I

    .line 451
    .line 452
    .line 453
    move-result v5

    .line 454
    iput v5, v0, Lׅ/zk0;->H:I

    .line 455
    .line 456
    :goto_e
    add-int/lit8 v1, v1, 0x1

    .line 457
    .line 458
    goto :goto_d

    .line 459
    :cond_16
    iget v1, v0, Lׅ/zk0;->H:I

    .line 460
    .line 461
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 462
    .line 463
    .line 464
    move-result v5

    .line 465
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 466
    .line 467
    .line 468
    move-result v9

    .line 469
    add-int/2addr v9, v5

    .line 470
    add-int/2addr v9, v1

    .line 471
    iput v9, v0, Lׅ/zk0;->H:I

    .line 472
    .line 473
    invoke-virtual {v0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    .line 474
    .line 475
    .line 476
    move-result v1

    .line 477
    invoke-static {v9, v1}, Ljava/lang/Math;->max(II)I

    .line 478
    .line 479
    .line 480
    move-result v1

    .line 481
    const/4 v5, 0x0

    .line 482
    invoke-static {v1, v4, v5}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 483
    .line 484
    .line 485
    move-result v1

    .line 486
    and-int v5, v1, v17

    .line 487
    .line 488
    iget v9, v0, Lׅ/zk0;->H:I

    .line 489
    .line 490
    sub-int/2addr v5, v9

    .line 491
    if-nez v19, :cond_1b

    .line 492
    .line 493
    if-eqz v5, :cond_17

    .line 494
    .line 495
    cmpl-float v9, v16, v18

    .line 496
    .line 497
    if-lez v9, :cond_17

    .line 498
    .line 499
    goto :goto_12

    .line 500
    :cond_17
    invoke-static {v7, v10}, Ljava/lang/Math;->max(II)I

    .line 501
    .line 502
    .line 503
    move-result v5

    .line 504
    if-eqz v29, :cond_1a

    .line 505
    .line 506
    const/high16 v7, 0x40000000    # 2.0f

    .line 507
    .line 508
    if-eq v6, v7, :cond_1a

    .line 509
    .line 510
    const/4 v6, 0x0

    .line 511
    :goto_f
    if-ge v6, v14, :cond_1a

    .line 512
    .line 513
    invoke-virtual {v0, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 514
    .line 515
    .line 516
    move-result-object v7

    .line 517
    if-eqz v7, :cond_19

    .line 518
    .line 519
    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    .line 520
    .line 521
    .line 522
    move-result v9

    .line 523
    const/16 v12, 0x8

    .line 524
    .line 525
    if-ne v9, v12, :cond_18

    .line 526
    .line 527
    goto :goto_10

    .line 528
    :cond_18
    invoke-virtual {v7}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 529
    .line 530
    .line 531
    move-result-object v9

    .line 532
    check-cast v9, Lׅ/yk0;

    .line 533
    .line 534
    iget v9, v9, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 535
    .line 536
    cmpl-float v9, v9, v18

    .line 537
    .line 538
    if-lez v9, :cond_19

    .line 539
    .line 540
    invoke-virtual {v7}, Landroid/view/View;->getMeasuredWidth()I

    .line 541
    .line 542
    .line 543
    move-result v9

    .line 544
    const/high16 v10, 0x40000000    # 2.0f

    .line 545
    .line 546
    invoke-static {v9, v10}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 547
    .line 548
    .line 549
    move-result v9

    .line 550
    invoke-static {v11, v10}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 551
    .line 552
    .line 553
    move-result v12

    .line 554
    invoke-virtual {v7, v9, v12}, Landroid/view/View;->measure(II)V

    .line 555
    .line 556
    .line 557
    :cond_19
    :goto_10
    add-int/lit8 v6, v6, 0x1

    .line 558
    .line 559
    goto :goto_f

    .line 560
    :cond_1a
    :goto_11
    move/from16 v21, v15

    .line 561
    .line 562
    goto/16 :goto_1d

    .line 563
    .line 564
    :cond_1b
    :goto_12
    cmpl-float v9, v28, v18

    .line 565
    .line 566
    if-lez v9, :cond_1c

    .line 567
    .line 568
    :goto_13
    const/4 v9, 0x0

    .line 569
    goto :goto_14

    .line 570
    :cond_1c
    move/from16 v28, v16

    .line 571
    .line 572
    goto :goto_13

    .line 573
    :goto_14
    iput v9, v0, Lׅ/zk0;->H:I

    .line 574
    .line 575
    move v9, v3

    .line 576
    const/4 v3, 0x0

    .line 577
    :goto_15
    if-ge v3, v14, :cond_26

    .line 578
    .line 579
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 580
    .line 581
    .line 582
    move-result-object v10

    .line 583
    invoke-virtual {v10}, Landroid/view/View;->getVisibility()I

    .line 584
    .line 585
    .line 586
    move-result v11

    .line 587
    const/16 v12, 0x8

    .line 588
    .line 589
    if-ne v11, v12, :cond_1d

    .line 590
    .line 591
    move/from16 v16, v3

    .line 592
    .line 593
    goto/16 :goto_1c

    .line 594
    .line 595
    :cond_1d
    invoke-virtual {v10}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 596
    .line 597
    .line 598
    move-result-object v11

    .line 599
    check-cast v11, Lׅ/yk0;

    .line 600
    .line 601
    iget v12, v11, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 602
    .line 603
    cmpl-float v13, v12, v18

    .line 604
    .line 605
    if-lez v13, :cond_22

    .line 606
    .line 607
    int-to-float v13, v5

    .line 608
    mul-float v13, v13, v12

    .line 609
    .line 610
    div-float v13, v13, v28

    .line 611
    .line 612
    float-to-int v13, v13

    .line 613
    sub-float v28, v28, v12

    .line 614
    .line 615
    sub-int/2addr v5, v13

    .line 616
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 617
    .line 618
    .line 619
    move-result v12

    .line 620
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 621
    .line 622
    .line 623
    move-result v16

    .line 624
    add-int v16, v16, v12

    .line 625
    .line 626
    iget v12, v11, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 627
    .line 628
    add-int v16, v16, v12

    .line 629
    .line 630
    iget v12, v11, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 631
    .line 632
    add-int v12, v16, v12

    .line 633
    .line 634
    move/from16 v16, v3

    .line 635
    .line 636
    iget v3, v11, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 637
    .line 638
    invoke-static {v2, v12, v3}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 639
    .line 640
    .line 641
    move-result v3

    .line 642
    iget v12, v11, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 643
    .line 644
    if-nez v12, :cond_20

    .line 645
    .line 646
    const/high16 v12, 0x40000000    # 2.0f

    .line 647
    .line 648
    if-eq v6, v12, :cond_1e

    .line 649
    .line 650
    goto :goto_17

    .line 651
    :cond_1e
    if-lez v13, :cond_1f

    .line 652
    .line 653
    goto :goto_16

    .line 654
    :cond_1f
    const/4 v13, 0x0

    .line 655
    :goto_16
    invoke-static {v13, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 656
    .line 657
    .line 658
    move-result v13

    .line 659
    invoke-virtual {v10, v3, v13}, Landroid/view/View;->measure(II)V

    .line 660
    .line 661
    .line 662
    goto :goto_18

    .line 663
    :cond_20
    const/high16 v12, 0x40000000    # 2.0f

    .line 664
    .line 665
    :goto_17
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    .line 666
    .line 667
    .line 668
    move-result v17

    .line 669
    add-int v13, v17, v13

    .line 670
    .line 671
    if-gez v13, :cond_21

    .line 672
    .line 673
    const/4 v13, 0x0

    .line 674
    :cond_21
    invoke-static {v13, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 675
    .line 676
    .line 677
    move-result v13

    .line 678
    invoke-virtual {v10, v3, v13}, Landroid/view/View;->measure(II)V

    .line 679
    .line 680
    .line 681
    :goto_18
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredState()I

    .line 682
    .line 683
    .line 684
    move-result v3

    .line 685
    and-int/lit16 v3, v3, -0x100

    .line 686
    .line 687
    invoke-static {v9, v3}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 688
    .line 689
    .line 690
    move-result v9

    .line 691
    goto :goto_19

    .line 692
    :cond_22
    move/from16 v16, v3

    .line 693
    .line 694
    :goto_19
    iget v3, v11, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 695
    .line 696
    iget v12, v11, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 697
    .line 698
    add-int/2addr v3, v12

    .line 699
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredWidth()I

    .line 700
    .line 701
    .line 702
    move-result v12

    .line 703
    add-int/2addr v12, v3

    .line 704
    invoke-static {v15, v12}, Ljava/lang/Math;->max(II)I

    .line 705
    .line 706
    .line 707
    move-result v13

    .line 708
    const/high16 v15, 0x40000000    # 2.0f

    .line 709
    .line 710
    if-eq v8, v15, :cond_23

    .line 711
    .line 712
    iget v15, v11, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 713
    .line 714
    move/from16 v17, v3

    .line 715
    .line 716
    const/4 v3, -0x1

    .line 717
    if-ne v15, v3, :cond_24

    .line 718
    .line 719
    move/from16 v12, v17

    .line 720
    .line 721
    goto :goto_1a

    .line 722
    :cond_23
    const/4 v3, -0x1

    .line 723
    :cond_24
    :goto_1a
    invoke-static {v7, v12}, Ljava/lang/Math;->max(II)I

    .line 724
    .line 725
    .line 726
    move-result v7

    .line 727
    if-eqz v24, :cond_25

    .line 728
    .line 729
    iget v12, v11, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 730
    .line 731
    if-ne v12, v3, :cond_25

    .line 732
    .line 733
    const/4 v3, 0x1

    .line 734
    goto :goto_1b

    .line 735
    :cond_25
    const/4 v3, 0x0

    .line 736
    :goto_1b
    iget v12, v0, Lׅ/zk0;->H:I

    .line 737
    .line 738
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    .line 739
    .line 740
    .line 741
    move-result v10

    .line 742
    add-int/2addr v10, v12

    .line 743
    iget v15, v11, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 744
    .line 745
    add-int/2addr v10, v15

    .line 746
    iget v11, v11, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 747
    .line 748
    add-int/2addr v10, v11

    .line 749
    invoke-static {v12, v10}, Ljava/lang/Math;->max(II)I

    .line 750
    .line 751
    .line 752
    move-result v10

    .line 753
    iput v10, v0, Lׅ/zk0;->H:I

    .line 754
    .line 755
    move/from16 v24, v3

    .line 756
    .line 757
    move v15, v13

    .line 758
    :goto_1c
    add-int/lit8 v3, v16, 0x1

    .line 759
    .line 760
    goto/16 :goto_15

    .line 761
    .line 762
    :cond_26
    iget v3, v0, Lׅ/zk0;->H:I

    .line 763
    .line 764
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 765
    .line 766
    .line 767
    move-result v5

    .line 768
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 769
    .line 770
    .line 771
    move-result v6

    .line 772
    add-int/2addr v6, v5

    .line 773
    add-int/2addr v6, v3

    .line 774
    iput v6, v0, Lׅ/zk0;->H:I

    .line 775
    .line 776
    move v5, v7

    .line 777
    move v3, v9

    .line 778
    goto/16 :goto_11

    .line 779
    .line 780
    :goto_1d
    if-nez v24, :cond_27

    .line 781
    .line 782
    const/high16 v15, 0x40000000    # 2.0f

    .line 783
    .line 784
    if-eq v8, v15, :cond_27

    .line 785
    .line 786
    goto :goto_1e

    .line 787
    :cond_27
    move/from16 v5, v21

    .line 788
    .line 789
    :goto_1e
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 790
    .line 791
    .line 792
    move-result v6

    .line 793
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 794
    .line 795
    .line 796
    move-result v7

    .line 797
    add-int/2addr v7, v6

    .line 798
    add-int/2addr v7, v5

    .line 799
    invoke-virtual {v0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    .line 800
    .line 801
    .line 802
    move-result v5

    .line 803
    invoke-static {v7, v5}, Ljava/lang/Math;->max(II)I

    .line 804
    .line 805
    .line 806
    move-result v5

    .line 807
    invoke-static {v5, v2, v3}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 808
    .line 809
    .line 810
    move-result v2

    .line 811
    invoke-virtual {v0, v2, v1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 812
    .line 813
    .line 814
    if-eqz v23, :cond_63

    .line 815
    .line 816
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 817
    .line 818
    .line 819
    move-result v1

    .line 820
    const/high16 v15, 0x40000000    # 2.0f

    .line 821
    .line 822
    invoke-static {v1, v15}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 823
    .line 824
    .line 825
    move-result v2

    .line 826
    const/4 v11, 0x0

    .line 827
    :goto_1f
    if-ge v11, v14, :cond_63

    .line 828
    .line 829
    invoke-virtual {v0, v11}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 830
    .line 831
    .line 832
    move-result-object v1

    .line 833
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 834
    .line 835
    .line 836
    move-result v3

    .line 837
    const/16 v12, 0x8

    .line 838
    .line 839
    if-eq v3, v12, :cond_28

    .line 840
    .line 841
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 842
    .line 843
    .line 844
    move-result-object v3

    .line 845
    move-object v6, v3

    .line 846
    check-cast v6, Lׅ/yk0;

    .line 847
    .line 848
    iget v3, v6, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 849
    .line 850
    const/4 v5, -0x1

    .line 851
    if-ne v3, v5, :cond_28

    .line 852
    .line 853
    iget v7, v6, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 854
    .line 855
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 856
    .line 857
    .line 858
    move-result v3

    .line 859
    iput v3, v6, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 860
    .line 861
    const/4 v3, 0x0

    .line 862
    const/4 v5, 0x0

    .line 863
    invoke-virtual/range {v0 .. v5}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 864
    .line 865
    .line 866
    iput v7, v6, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 867
    .line 868
    :cond_28
    add-int/lit8 v11, v11, 0x1

    .line 869
    .line 870
    move/from16 v4, p2

    .line 871
    .line 872
    goto :goto_1f

    .line 873
    :cond_29
    move/from16 v2, p1

    .line 874
    .line 875
    move/from16 v28, v6

    .line 876
    .line 877
    move/from16 v29, v9

    .line 878
    .line 879
    const/4 v1, 0x0

    .line 880
    const v17, 0xffffff

    .line 881
    .line 882
    .line 883
    const/16 v18, 0x0

    .line 884
    .line 885
    const/16 v26, 0x1

    .line 886
    .line 887
    iput v1, v0, Lׅ/zk0;->H:I

    .line 888
    .line 889
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 890
    .line 891
    .line 892
    move-result v6

    .line 893
    invoke-static {v2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 894
    .line 895
    .line 896
    move-result v7

    .line 897
    invoke-static/range {p2 .. p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 898
    .line 899
    .line 900
    move-result v8

    .line 901
    iget-object v1, v0, Lׅ/zk0;->р:[I

    .line 902
    .line 903
    const/4 v9, 0x4

    .line 904
    if-eqz v1, :cond_2a

    .line 905
    .line 906
    iget-object v1, v0, Lׅ/zk0;->p:[I

    .line 907
    .line 908
    if-nez v1, :cond_2b

    .line 909
    .line 910
    :cond_2a
    new-array v1, v9, [I

    .line 911
    .line 912
    iput-object v1, v0, Lׅ/zk0;->р:[I

    .line 913
    .line 914
    new-array v1, v9, [I

    .line 915
    .line 916
    iput-object v1, v0, Lׅ/zk0;->p:[I

    .line 917
    .line 918
    :cond_2b
    iget-object v10, v0, Lׅ/zk0;->р:[I

    .line 919
    .line 920
    iget-object v11, v0, Lׅ/zk0;->p:[I

    .line 921
    .line 922
    const/4 v12, 0x3

    .line 923
    const/16 v27, -0x1

    .line 924
    .line 925
    aput v27, v10, v12

    .line 926
    .line 927
    const/4 v13, 0x2

    .line 928
    aput v27, v10, v13

    .line 929
    .line 930
    aput v27, v10, v26

    .line 931
    .line 932
    const/16 v20, 0x0

    .line 933
    .line 934
    aput v27, v10, v20

    .line 935
    .line 936
    aput v27, v11, v12

    .line 937
    .line 938
    aput v27, v11, v13

    .line 939
    .line 940
    aput v27, v11, v26

    .line 941
    .line 942
    aput v27, v11, v20

    .line 943
    .line 944
    iget-boolean v14, v0, Lׅ/zk0;->B:Z

    .line 945
    .line 946
    const/high16 v15, 0x40000000    # 2.0f

    .line 947
    .line 948
    if-ne v7, v15, :cond_2c

    .line 949
    .line 950
    const/4 v15, 0x1

    .line 951
    goto :goto_20

    .line 952
    :cond_2c
    const/4 v15, 0x0

    .line 953
    :goto_20
    const/4 v1, 0x0

    .line 954
    const/4 v3, 0x0

    .line 955
    const/4 v4, 0x0

    .line 956
    const/4 v5, 0x0

    .line 957
    const/4 v9, 0x0

    .line 958
    const/4 v12, 0x0

    .line 959
    const/16 v16, 0x0

    .line 960
    .line 961
    const/16 v19, 0x1

    .line 962
    .line 963
    const/16 v21, 0x0

    .line 964
    .line 965
    const/16 v22, 0x4

    .line 966
    .line 967
    const/16 v23, 0x3

    .line 968
    .line 969
    const/16 v24, 0x0

    .line 970
    .line 971
    :goto_21
    if-ge v1, v6, :cond_40

    .line 972
    .line 973
    const/16 v30, 0x2

    .line 974
    .line 975
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 976
    .line 977
    .line 978
    move-result-object v13

    .line 979
    if-nez v13, :cond_2d

    .line 980
    .line 981
    iget v13, v0, Lׅ/zk0;->H:I

    .line 982
    .line 983
    iput v13, v0, Lׅ/zk0;->H:I

    .line 984
    .line 985
    move/from16 v33, v1

    .line 986
    .line 987
    move v1, v4

    .line 988
    move-object/from16 v31, v10

    .line 989
    .line 990
    move-object/from16 v32, v11

    .line 991
    .line 992
    move/from16 v34, v14

    .line 993
    .line 994
    move/from16 v35, v15

    .line 995
    .line 996
    move/from16 v4, p2

    .line 997
    .line 998
    goto/16 :goto_2f

    .line 999
    .line 1000
    :cond_2d
    invoke-virtual {v13}, Landroid/view/View;->getVisibility()I

    .line 1001
    .line 1002
    .line 1003
    move-result v2

    .line 1004
    move/from16 v31, v3

    .line 1005
    .line 1006
    const/16 v3, 0x8

    .line 1007
    .line 1008
    if-ne v2, v3, :cond_2e

    .line 1009
    .line 1010
    move/from16 v2, p1

    .line 1011
    .line 1012
    move/from16 v33, v1

    .line 1013
    .line 1014
    move v1, v4

    .line 1015
    move-object/from16 v32, v11

    .line 1016
    .line 1017
    move/from16 v34, v14

    .line 1018
    .line 1019
    move/from16 v35, v15

    .line 1020
    .line 1021
    move/from16 v3, v31

    .line 1022
    .line 1023
    move/from16 v4, p2

    .line 1024
    .line 1025
    move-object/from16 v31, v10

    .line 1026
    .line 1027
    goto/16 :goto_2f

    .line 1028
    .line 1029
    :cond_2e
    invoke-virtual {v0, v1}, Lׅ/zk0;->X(I)Z

    .line 1030
    .line 1031
    .line 1032
    move-result v2

    .line 1033
    if-eqz v2, :cond_2f

    .line 1034
    .line 1035
    iget v2, v0, Lׅ/zk0;->H:I

    .line 1036
    .line 1037
    iget v3, v0, Lׅ/zk0;->O:I

    .line 1038
    .line 1039
    add-int/2addr v2, v3

    .line 1040
    iput v2, v0, Lׅ/zk0;->H:I

    .line 1041
    .line 1042
    :cond_2f
    invoke-virtual {v13}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v2

    .line 1046
    check-cast v2, Lׅ/yk0;

    .line 1047
    .line 1048
    iget v3, v2, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 1049
    .line 1050
    add-float v24, v24, v3

    .line 1051
    .line 1052
    move/from16 v32, v1

    .line 1053
    .line 1054
    const/high16 v1, 0x40000000    # 2.0f

    .line 1055
    .line 1056
    if-ne v7, v1, :cond_32

    .line 1057
    .line 1058
    iget v1, v2, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 1059
    .line 1060
    if-nez v1, :cond_32

    .line 1061
    .line 1062
    cmpl-float v1, v3, v18

    .line 1063
    .line 1064
    if-lez v1, :cond_32

    .line 1065
    .line 1066
    if-eqz v15, :cond_30

    .line 1067
    .line 1068
    iget v1, v0, Lׅ/zk0;->H:I

    .line 1069
    .line 1070
    iget v3, v2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 1071
    .line 1072
    move/from16 v33, v1

    .line 1073
    .line 1074
    iget v1, v2, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 1075
    .line 1076
    add-int/2addr v3, v1

    .line 1077
    add-int v3, v3, v33

    .line 1078
    .line 1079
    iput v3, v0, Lׅ/zk0;->H:I

    .line 1080
    .line 1081
    goto :goto_22

    .line 1082
    :cond_30
    iget v1, v0, Lׅ/zk0;->H:I

    .line 1083
    .line 1084
    iget v3, v2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 1085
    .line 1086
    add-int/2addr v3, v1

    .line 1087
    move/from16 v33, v3

    .line 1088
    .line 1089
    iget v3, v2, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 1090
    .line 1091
    add-int v3, v33, v3

    .line 1092
    .line 1093
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 1094
    .line 1095
    .line 1096
    move-result v1

    .line 1097
    iput v1, v0, Lׅ/zk0;->H:I

    .line 1098
    .line 1099
    :goto_22
    if-eqz v14, :cond_31

    .line 1100
    .line 1101
    const/4 v1, 0x0

    .line 1102
    invoke-static {v1, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 1103
    .line 1104
    .line 1105
    move-result v3

    .line 1106
    invoke-virtual {v13, v3, v3}, Landroid/view/View;->measure(II)V

    .line 1107
    .line 1108
    .line 1109
    move-object/from16 v36, v13

    .line 1110
    .line 1111
    move/from16 v34, v14

    .line 1112
    .line 1113
    move/from16 v35, v15

    .line 1114
    .line 1115
    move/from16 v13, v31

    .line 1116
    .line 1117
    move/from16 v33, v32

    .line 1118
    .line 1119
    move-object v14, v2

    .line 1120
    move-object/from16 v31, v10

    .line 1121
    .line 1122
    move-object/from16 v32, v11

    .line 1123
    .line 1124
    move/from16 v2, p1

    .line 1125
    .line 1126
    move v10, v4

    .line 1127
    move v11, v5

    .line 1128
    move/from16 v4, p2

    .line 1129
    .line 1130
    goto/16 :goto_27

    .line 1131
    .line 1132
    :cond_31
    move-object/from16 v36, v13

    .line 1133
    .line 1134
    move/from16 v34, v14

    .line 1135
    .line 1136
    move/from16 v35, v15

    .line 1137
    .line 1138
    move/from16 v13, v31

    .line 1139
    .line 1140
    move/from16 v33, v32

    .line 1141
    .line 1142
    const/high16 v15, 0x40000000    # 2.0f

    .line 1143
    .line 1144
    const/16 v16, 0x1

    .line 1145
    .line 1146
    move-object v14, v2

    .line 1147
    move-object/from16 v31, v10

    .line 1148
    .line 1149
    move-object/from16 v32, v11

    .line 1150
    .line 1151
    move/from16 v2, p1

    .line 1152
    .line 1153
    move v10, v4

    .line 1154
    move v11, v5

    .line 1155
    move/from16 v4, p2

    .line 1156
    .line 1157
    goto/16 :goto_28

    .line 1158
    .line 1159
    :cond_32
    iget v1, v2, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 1160
    .line 1161
    if-nez v1, :cond_33

    .line 1162
    .line 1163
    cmpl-float v1, v3, v18

    .line 1164
    .line 1165
    if-lez v1, :cond_33

    .line 1166
    .line 1167
    const/4 v1, -0x2

    .line 1168
    iput v1, v2, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 1169
    .line 1170
    const/4 v1, 0x0

    .line 1171
    goto :goto_23

    .line 1172
    :cond_33
    const/high16 v1, -0x80000000

    .line 1173
    .line 1174
    :goto_23
    cmpl-float v3, v24, v18

    .line 1175
    .line 1176
    if-nez v3, :cond_34

    .line 1177
    .line 1178
    iget v3, v0, Lׅ/zk0;->H:I

    .line 1179
    .line 1180
    :goto_24
    move/from16 v33, v5

    .line 1181
    .line 1182
    goto :goto_25

    .line 1183
    :cond_34
    const/4 v3, 0x0

    .line 1184
    goto :goto_24

    .line 1185
    :goto_25
    const/4 v5, 0x0

    .line 1186
    move/from16 v34, v32

    .line 1187
    .line 1188
    move-object/from16 v32, v11

    .line 1189
    .line 1190
    move/from16 v11, v33

    .line 1191
    .line 1192
    move/from16 v33, v34

    .line 1193
    .line 1194
    move/from16 v34, v14

    .line 1195
    .line 1196
    move/from16 v35, v15

    .line 1197
    .line 1198
    move v15, v1

    .line 1199
    move-object v14, v2

    .line 1200
    move-object v1, v13

    .line 1201
    move/from16 v13, v31

    .line 1202
    .line 1203
    move/from16 v2, p1

    .line 1204
    .line 1205
    move-object/from16 v31, v10

    .line 1206
    .line 1207
    move v10, v4

    .line 1208
    move/from16 v4, p2

    .line 1209
    .line 1210
    invoke-virtual/range {v0 .. v5}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 1211
    .line 1212
    .line 1213
    const/high16 v3, -0x80000000

    .line 1214
    .line 1215
    if-eq v15, v3, :cond_35

    .line 1216
    .line 1217
    iput v15, v14, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 1218
    .line 1219
    :cond_35
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 1220
    .line 1221
    .line 1222
    move-result v3

    .line 1223
    if-eqz v35, :cond_36

    .line 1224
    .line 1225
    iget v5, v0, Lׅ/zk0;->H:I

    .line 1226
    .line 1227
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 1228
    .line 1229
    add-int/2addr v15, v3

    .line 1230
    move-object/from16 v36, v1

    .line 1231
    .line 1232
    iget v1, v14, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 1233
    .line 1234
    add-int/2addr v15, v1

    .line 1235
    add-int/2addr v15, v5

    .line 1236
    iput v15, v0, Lׅ/zk0;->H:I

    .line 1237
    .line 1238
    goto :goto_26

    .line 1239
    :cond_36
    move-object/from16 v36, v1

    .line 1240
    .line 1241
    iget v1, v0, Lׅ/zk0;->H:I

    .line 1242
    .line 1243
    add-int v5, v1, v3

    .line 1244
    .line 1245
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 1246
    .line 1247
    add-int/2addr v5, v15

    .line 1248
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 1249
    .line 1250
    add-int/2addr v5, v15

    .line 1251
    invoke-static {v1, v5}, Ljava/lang/Math;->max(II)I

    .line 1252
    .line 1253
    .line 1254
    move-result v1

    .line 1255
    iput v1, v0, Lׅ/zk0;->H:I

    .line 1256
    .line 1257
    :goto_26
    if-eqz v29, :cond_37

    .line 1258
    .line 1259
    invoke-static {v3, v9}, Ljava/lang/Math;->max(II)I

    .line 1260
    .line 1261
    .line 1262
    move-result v9

    .line 1263
    :cond_37
    :goto_27
    const/high16 v15, 0x40000000    # 2.0f

    .line 1264
    .line 1265
    :goto_28
    if-eq v8, v15, :cond_38

    .line 1266
    .line 1267
    iget v1, v14, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 1268
    .line 1269
    const/4 v5, -0x1

    .line 1270
    if-ne v1, v5, :cond_38

    .line 1271
    .line 1272
    const/4 v1, 0x1

    .line 1273
    const/16 v21, 0x1

    .line 1274
    .line 1275
    goto :goto_29

    .line 1276
    :cond_38
    const/4 v1, 0x0

    .line 1277
    :goto_29
    iget v3, v14, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 1278
    .line 1279
    iget v5, v14, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 1280
    .line 1281
    add-int/2addr v3, v5

    .line 1282
    invoke-virtual/range {v36 .. v36}, Landroid/view/View;->getMeasuredHeight()I

    .line 1283
    .line 1284
    .line 1285
    move-result v5

    .line 1286
    add-int/2addr v5, v3

    .line 1287
    invoke-virtual/range {v36 .. v36}, Landroid/view/View;->getMeasuredState()I

    .line 1288
    .line 1289
    .line 1290
    move-result v15

    .line 1291
    invoke-static {v12, v15}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 1292
    .line 1293
    .line 1294
    move-result v12

    .line 1295
    if-eqz v34, :cond_3a

    .line 1296
    .line 1297
    invoke-virtual/range {v36 .. v36}, Landroid/view/View;->getBaseline()I

    .line 1298
    .line 1299
    .line 1300
    move-result v15

    .line 1301
    move/from16 v36, v1

    .line 1302
    .line 1303
    const/4 v1, -0x1

    .line 1304
    if-eq v15, v1, :cond_3b

    .line 1305
    .line 1306
    iget v1, v14, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 1307
    .line 1308
    if-gez v1, :cond_39

    .line 1309
    .line 1310
    iget v1, v0, Lׅ/zk0;->K:I

    .line 1311
    .line 1312
    :cond_39
    and-int/lit8 v1, v1, 0x70

    .line 1313
    .line 1314
    shr-int/lit8 v1, v1, 0x4

    .line 1315
    .line 1316
    const/16 v25, -0x2

    .line 1317
    .line 1318
    and-int/lit8 v1, v1, -0x2

    .line 1319
    .line 1320
    shr-int/lit8 v1, v1, 0x1

    .line 1321
    .line 1322
    move/from16 v37, v1

    .line 1323
    .line 1324
    aget v1, v31, v37

    .line 1325
    .line 1326
    invoke-static {v1, v15}, Ljava/lang/Math;->max(II)I

    .line 1327
    .line 1328
    .line 1329
    move-result v1

    .line 1330
    aput v1, v31, v37

    .line 1331
    .line 1332
    aget v1, v32, v37

    .line 1333
    .line 1334
    sub-int v15, v5, v15

    .line 1335
    .line 1336
    invoke-static {v1, v15}, Ljava/lang/Math;->max(II)I

    .line 1337
    .line 1338
    .line 1339
    move-result v1

    .line 1340
    aput v1, v32, v37

    .line 1341
    .line 1342
    goto :goto_2a

    .line 1343
    :cond_3a
    move/from16 v36, v1

    .line 1344
    .line 1345
    :cond_3b
    :goto_2a
    invoke-static {v13, v5}, Ljava/lang/Math;->max(II)I

    .line 1346
    .line 1347
    .line 1348
    move-result v1

    .line 1349
    if-eqz v19, :cond_3c

    .line 1350
    .line 1351
    iget v13, v14, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 1352
    .line 1353
    const/4 v15, -0x1

    .line 1354
    if-ne v13, v15, :cond_3c

    .line 1355
    .line 1356
    const/4 v13, 0x1

    .line 1357
    goto :goto_2b

    .line 1358
    :cond_3c
    const/4 v13, 0x0

    .line 1359
    :goto_2b
    iget v14, v14, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 1360
    .line 1361
    cmpl-float v14, v14, v18

    .line 1362
    .line 1363
    if-lez v14, :cond_3e

    .line 1364
    .line 1365
    if-eqz v36, :cond_3d

    .line 1366
    .line 1367
    goto :goto_2c

    .line 1368
    :cond_3d
    move v3, v5

    .line 1369
    :goto_2c
    invoke-static {v11, v3}, Ljava/lang/Math;->max(II)I

    .line 1370
    .line 1371
    .line 1372
    move-result v5

    .line 1373
    move v3, v10

    .line 1374
    goto :goto_2e

    .line 1375
    :cond_3e
    if-eqz v36, :cond_3f

    .line 1376
    .line 1377
    goto :goto_2d

    .line 1378
    :cond_3f
    move v3, v5

    .line 1379
    :goto_2d
    invoke-static {v10, v3}, Ljava/lang/Math;->max(II)I

    .line 1380
    .line 1381
    .line 1382
    move-result v3

    .line 1383
    move v5, v11

    .line 1384
    :goto_2e
    move/from16 v19, v3

    .line 1385
    .line 1386
    move v3, v1

    .line 1387
    move/from16 v1, v19

    .line 1388
    .line 1389
    move/from16 v19, v13

    .line 1390
    .line 1391
    :goto_2f
    add-int/lit8 v10, v33, 0x1

    .line 1392
    .line 1393
    move v4, v1

    .line 1394
    move v1, v10

    .line 1395
    move-object/from16 v10, v31

    .line 1396
    .line 1397
    move-object/from16 v11, v32

    .line 1398
    .line 1399
    move/from16 v14, v34

    .line 1400
    .line 1401
    move/from16 v15, v35

    .line 1402
    .line 1403
    const/4 v13, 0x2

    .line 1404
    goto/16 :goto_21

    .line 1405
    .line 1406
    :cond_40
    move v13, v3

    .line 1407
    move-object/from16 v31, v10

    .line 1408
    .line 1409
    move-object/from16 v32, v11

    .line 1410
    .line 1411
    move/from16 v34, v14

    .line 1412
    .line 1413
    move/from16 v35, v15

    .line 1414
    .line 1415
    const/16 v30, 0x2

    .line 1416
    .line 1417
    move v10, v4

    .line 1418
    move v11, v5

    .line 1419
    move/from16 v4, p2

    .line 1420
    .line 1421
    iget v1, v0, Lׅ/zk0;->H:I

    .line 1422
    .line 1423
    if-lez v1, :cond_41

    .line 1424
    .line 1425
    invoke-virtual {v0, v6}, Lׅ/zk0;->X(I)Z

    .line 1426
    .line 1427
    .line 1428
    move-result v1

    .line 1429
    if-eqz v1, :cond_41

    .line 1430
    .line 1431
    iget v1, v0, Lׅ/zk0;->H:I

    .line 1432
    .line 1433
    iget v3, v0, Lׅ/zk0;->O:I

    .line 1434
    .line 1435
    add-int/2addr v1, v3

    .line 1436
    iput v1, v0, Lׅ/zk0;->H:I

    .line 1437
    .line 1438
    :cond_41
    aget v1, v31, v26

    .line 1439
    .line 1440
    const/4 v5, -0x1

    .line 1441
    if-ne v1, v5, :cond_43

    .line 1442
    .line 1443
    const/16 v20, 0x0

    .line 1444
    .line 1445
    aget v3, v31, v20

    .line 1446
    .line 1447
    if-ne v3, v5, :cond_43

    .line 1448
    .line 1449
    aget v3, v31, v30

    .line 1450
    .line 1451
    if-ne v3, v5, :cond_43

    .line 1452
    .line 1453
    aget v3, v31, v23

    .line 1454
    .line 1455
    if-eq v3, v5, :cond_42

    .line 1456
    .line 1457
    goto :goto_30

    .line 1458
    :cond_42
    move v3, v13

    .line 1459
    goto :goto_31

    .line 1460
    :cond_43
    :goto_30
    aget v3, v31, v23

    .line 1461
    .line 1462
    const/16 v20, 0x0

    .line 1463
    .line 1464
    aget v5, v31, v20

    .line 1465
    .line 1466
    aget v14, v31, v30

    .line 1467
    .line 1468
    invoke-static {v1, v14}, Ljava/lang/Math;->max(II)I

    .line 1469
    .line 1470
    .line 1471
    move-result v1

    .line 1472
    invoke-static {v5, v1}, Ljava/lang/Math;->max(II)I

    .line 1473
    .line 1474
    .line 1475
    move-result v1

    .line 1476
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 1477
    .line 1478
    .line 1479
    move-result v1

    .line 1480
    aget v3, v32, v23

    .line 1481
    .line 1482
    aget v5, v32, v20

    .line 1483
    .line 1484
    aget v14, v32, v26

    .line 1485
    .line 1486
    aget v15, v32, v30

    .line 1487
    .line 1488
    invoke-static {v14, v15}, Ljava/lang/Math;->max(II)I

    .line 1489
    .line 1490
    .line 1491
    move-result v14

    .line 1492
    invoke-static {v5, v14}, Ljava/lang/Math;->max(II)I

    .line 1493
    .line 1494
    .line 1495
    move-result v5

    .line 1496
    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    .line 1497
    .line 1498
    .line 1499
    move-result v3

    .line 1500
    add-int/2addr v3, v1

    .line 1501
    invoke-static {v13, v3}, Ljava/lang/Math;->max(II)I

    .line 1502
    .line 1503
    .line 1504
    move-result v3

    .line 1505
    :goto_31
    if-eqz v29, :cond_48

    .line 1506
    .line 1507
    const/high16 v1, -0x80000000

    .line 1508
    .line 1509
    if-eq v7, v1, :cond_44

    .line 1510
    .line 1511
    if-nez v7, :cond_48

    .line 1512
    .line 1513
    :cond_44
    const/4 v1, 0x0

    .line 1514
    iput v1, v0, Lׅ/zk0;->H:I

    .line 1515
    .line 1516
    const/4 v1, 0x0

    .line 1517
    :goto_32
    if-ge v1, v6, :cond_48

    .line 1518
    .line 1519
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 1520
    .line 1521
    .line 1522
    move-result-object v5

    .line 1523
    if-nez v5, :cond_45

    .line 1524
    .line 1525
    iget v5, v0, Lׅ/zk0;->H:I

    .line 1526
    .line 1527
    iput v5, v0, Lׅ/zk0;->H:I

    .line 1528
    .line 1529
    goto :goto_33

    .line 1530
    :cond_45
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 1531
    .line 1532
    .line 1533
    move-result v13

    .line 1534
    const/16 v14, 0x8

    .line 1535
    .line 1536
    if-ne v13, v14, :cond_46

    .line 1537
    .line 1538
    goto :goto_33

    .line 1539
    :cond_46
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1540
    .line 1541
    .line 1542
    move-result-object v5

    .line 1543
    check-cast v5, Lׅ/yk0;

    .line 1544
    .line 1545
    if-eqz v35, :cond_47

    .line 1546
    .line 1547
    iget v13, v0, Lׅ/zk0;->H:I

    .line 1548
    .line 1549
    iget v14, v5, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 1550
    .line 1551
    add-int/2addr v14, v9

    .line 1552
    iget v5, v5, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 1553
    .line 1554
    add-int/2addr v14, v5

    .line 1555
    add-int/2addr v14, v13

    .line 1556
    iput v14, v0, Lׅ/zk0;->H:I

    .line 1557
    .line 1558
    goto :goto_33

    .line 1559
    :cond_47
    iget v13, v0, Lׅ/zk0;->H:I

    .line 1560
    .line 1561
    add-int v14, v13, v9

    .line 1562
    .line 1563
    iget v15, v5, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 1564
    .line 1565
    add-int/2addr v14, v15

    .line 1566
    iget v5, v5, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 1567
    .line 1568
    add-int/2addr v14, v5

    .line 1569
    invoke-static {v13, v14}, Ljava/lang/Math;->max(II)I

    .line 1570
    .line 1571
    .line 1572
    move-result v5

    .line 1573
    iput v5, v0, Lׅ/zk0;->H:I

    .line 1574
    .line 1575
    :goto_33
    add-int/lit8 v1, v1, 0x1

    .line 1576
    .line 1577
    goto :goto_32

    .line 1578
    :cond_48
    iget v1, v0, Lׅ/zk0;->H:I

    .line 1579
    .line 1580
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 1581
    .line 1582
    .line 1583
    move-result v5

    .line 1584
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 1585
    .line 1586
    .line 1587
    move-result v13

    .line 1588
    add-int/2addr v13, v5

    .line 1589
    add-int/2addr v13, v1

    .line 1590
    iput v13, v0, Lׅ/zk0;->H:I

    .line 1591
    .line 1592
    invoke-virtual {v0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    .line 1593
    .line 1594
    .line 1595
    move-result v1

    .line 1596
    invoke-static {v13, v1}, Ljava/lang/Math;->max(II)I

    .line 1597
    .line 1598
    .line 1599
    move-result v1

    .line 1600
    const/4 v5, 0x0

    .line 1601
    invoke-static {v1, v2, v5}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 1602
    .line 1603
    .line 1604
    move-result v1

    .line 1605
    and-int v5, v1, v17

    .line 1606
    .line 1607
    iget v13, v0, Lׅ/zk0;->H:I

    .line 1608
    .line 1609
    sub-int/2addr v5, v13

    .line 1610
    if-nez v16, :cond_4d

    .line 1611
    .line 1612
    if-eqz v5, :cond_49

    .line 1613
    .line 1614
    cmpl-float v14, v24, v18

    .line 1615
    .line 1616
    if-lez v14, :cond_49

    .line 1617
    .line 1618
    goto :goto_36

    .line 1619
    :cond_49
    invoke-static {v10, v11}, Ljava/lang/Math;->max(II)I

    .line 1620
    .line 1621
    .line 1622
    move-result v5

    .line 1623
    if-eqz v29, :cond_4c

    .line 1624
    .line 1625
    const/high16 v15, 0x40000000    # 2.0f

    .line 1626
    .line 1627
    if-eq v7, v15, :cond_4c

    .line 1628
    .line 1629
    const/4 v7, 0x0

    .line 1630
    :goto_34
    if-ge v7, v6, :cond_4c

    .line 1631
    .line 1632
    invoke-virtual {v0, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 1633
    .line 1634
    .line 1635
    move-result-object v10

    .line 1636
    if-eqz v10, :cond_4b

    .line 1637
    .line 1638
    invoke-virtual {v10}, Landroid/view/View;->getVisibility()I

    .line 1639
    .line 1640
    .line 1641
    move-result v11

    .line 1642
    const/16 v14, 0x8

    .line 1643
    .line 1644
    if-ne v11, v14, :cond_4a

    .line 1645
    .line 1646
    goto :goto_35

    .line 1647
    :cond_4a
    invoke-virtual {v10}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1648
    .line 1649
    .line 1650
    move-result-object v11

    .line 1651
    check-cast v11, Lׅ/yk0;

    .line 1652
    .line 1653
    iget v11, v11, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 1654
    .line 1655
    cmpl-float v11, v11, v18

    .line 1656
    .line 1657
    if-lez v11, :cond_4b

    .line 1658
    .line 1659
    const/high16 v15, 0x40000000    # 2.0f

    .line 1660
    .line 1661
    invoke-static {v9, v15}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 1662
    .line 1663
    .line 1664
    move-result v11

    .line 1665
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    .line 1666
    .line 1667
    .line 1668
    move-result v14

    .line 1669
    invoke-static {v14, v15}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 1670
    .line 1671
    .line 1672
    move-result v14

    .line 1673
    invoke-virtual {v10, v11, v14}, Landroid/view/View;->measure(II)V

    .line 1674
    .line 1675
    .line 1676
    :cond_4b
    :goto_35
    add-int/lit8 v7, v7, 0x1

    .line 1677
    .line 1678
    goto :goto_34

    .line 1679
    :cond_4c
    move/from16 v17, v1

    .line 1680
    .line 1681
    const/high16 v16, -0x1000000

    .line 1682
    .line 1683
    const/16 v20, 0x0

    .line 1684
    .line 1685
    goto/16 :goto_47

    .line 1686
    .line 1687
    :cond_4d
    :goto_36
    cmpl-float v3, v28, v18

    .line 1688
    .line 1689
    if-lez v3, :cond_4e

    .line 1690
    .line 1691
    :goto_37
    const/16 v27, -0x1

    .line 1692
    .line 1693
    goto :goto_38

    .line 1694
    :cond_4e
    move/from16 v28, v24

    .line 1695
    .line 1696
    goto :goto_37

    .line 1697
    :goto_38
    aput v27, v31, v23

    .line 1698
    .line 1699
    aput v27, v31, v30

    .line 1700
    .line 1701
    aput v27, v31, v26

    .line 1702
    .line 1703
    const/4 v9, 0x0

    .line 1704
    aput v27, v31, v9

    .line 1705
    .line 1706
    aput v27, v32, v23

    .line 1707
    .line 1708
    aput v27, v32, v30

    .line 1709
    .line 1710
    aput v27, v32, v26

    .line 1711
    .line 1712
    aput v27, v32, v9

    .line 1713
    .line 1714
    iput v9, v0, Lׅ/zk0;->H:I

    .line 1715
    .line 1716
    const/4 v3, -0x1

    .line 1717
    const/4 v9, 0x0

    .line 1718
    :goto_39
    if-ge v9, v6, :cond_5d

    .line 1719
    .line 1720
    invoke-virtual {v0, v9}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 1721
    .line 1722
    .line 1723
    move-result-object v11

    .line 1724
    if-eqz v11, :cond_4f

    .line 1725
    .line 1726
    invoke-virtual {v11}, Landroid/view/View;->getVisibility()I

    .line 1727
    .line 1728
    .line 1729
    move-result v14

    .line 1730
    const/16 v15, 0x8

    .line 1731
    .line 1732
    if-ne v14, v15, :cond_50

    .line 1733
    .line 1734
    :cond_4f
    move/from16 v17, v1

    .line 1735
    .line 1736
    const/high16 v16, -0x1000000

    .line 1737
    .line 1738
    const/16 v25, -0x2

    .line 1739
    .line 1740
    goto/16 :goto_44

    .line 1741
    .line 1742
    :cond_50
    invoke-virtual {v11}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1743
    .line 1744
    .line 1745
    move-result-object v14

    .line 1746
    check-cast v14, Lׅ/yk0;

    .line 1747
    .line 1748
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 1749
    .line 1750
    cmpl-float v16, v15, v18

    .line 1751
    .line 1752
    if-lez v16, :cond_55

    .line 1753
    .line 1754
    const/high16 v16, -0x1000000

    .line 1755
    .line 1756
    int-to-float v13, v5

    .line 1757
    mul-float v13, v13, v15

    .line 1758
    .line 1759
    div-float v13, v13, v28

    .line 1760
    .line 1761
    float-to-int v13, v13

    .line 1762
    sub-float v28, v28, v15

    .line 1763
    .line 1764
    sub-int/2addr v5, v13

    .line 1765
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 1766
    .line 1767
    .line 1768
    move-result v15

    .line 1769
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 1770
    .line 1771
    .line 1772
    move-result v17

    .line 1773
    add-int v17, v17, v15

    .line 1774
    .line 1775
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 1776
    .line 1777
    add-int v17, v17, v15

    .line 1778
    .line 1779
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 1780
    .line 1781
    add-int v15, v17, v15

    .line 1782
    .line 1783
    move/from16 v17, v1

    .line 1784
    .line 1785
    iget v1, v14, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 1786
    .line 1787
    invoke-static {v4, v15, v1}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 1788
    .line 1789
    .line 1790
    move-result v1

    .line 1791
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 1792
    .line 1793
    if-nez v15, :cond_53

    .line 1794
    .line 1795
    const/high16 v15, 0x40000000    # 2.0f

    .line 1796
    .line 1797
    if-eq v7, v15, :cond_51

    .line 1798
    .line 1799
    goto :goto_3b

    .line 1800
    :cond_51
    if-lez v13, :cond_52

    .line 1801
    .line 1802
    goto :goto_3a

    .line 1803
    :cond_52
    const/4 v13, 0x0

    .line 1804
    :goto_3a
    invoke-static {v13, v15}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 1805
    .line 1806
    .line 1807
    move-result v13

    .line 1808
    invoke-virtual {v11, v13, v1}, Landroid/view/View;->measure(II)V

    .line 1809
    .line 1810
    .line 1811
    goto :goto_3c

    .line 1812
    :cond_53
    const/high16 v15, 0x40000000    # 2.0f

    .line 1813
    .line 1814
    :goto_3b
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredWidth()I

    .line 1815
    .line 1816
    .line 1817
    move-result v24

    .line 1818
    add-int v13, v24, v13

    .line 1819
    .line 1820
    if-gez v13, :cond_54

    .line 1821
    .line 1822
    const/4 v13, 0x0

    .line 1823
    :cond_54
    invoke-static {v13, v15}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 1824
    .line 1825
    .line 1826
    move-result v13

    .line 1827
    invoke-virtual {v11, v13, v1}, Landroid/view/View;->measure(II)V

    .line 1828
    .line 1829
    .line 1830
    :goto_3c
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredState()I

    .line 1831
    .line 1832
    .line 1833
    move-result v1

    .line 1834
    and-int v1, v1, v16

    .line 1835
    .line 1836
    invoke-static {v12, v1}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 1837
    .line 1838
    .line 1839
    move-result v12

    .line 1840
    goto :goto_3d

    .line 1841
    :cond_55
    move/from16 v17, v1

    .line 1842
    .line 1843
    const/high16 v16, -0x1000000

    .line 1844
    .line 1845
    :goto_3d
    if-eqz v35, :cond_56

    .line 1846
    .line 1847
    iget v1, v0, Lׅ/zk0;->H:I

    .line 1848
    .line 1849
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredWidth()I

    .line 1850
    .line 1851
    .line 1852
    move-result v13

    .line 1853
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 1854
    .line 1855
    add-int/2addr v13, v15

    .line 1856
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 1857
    .line 1858
    add-int/2addr v13, v15

    .line 1859
    add-int/2addr v13, v1

    .line 1860
    iput v13, v0, Lׅ/zk0;->H:I

    .line 1861
    .line 1862
    :goto_3e
    const/high16 v15, 0x40000000    # 2.0f

    .line 1863
    .line 1864
    goto :goto_3f

    .line 1865
    :cond_56
    iget v1, v0, Lׅ/zk0;->H:I

    .line 1866
    .line 1867
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredWidth()I

    .line 1868
    .line 1869
    .line 1870
    move-result v13

    .line 1871
    add-int/2addr v13, v1

    .line 1872
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 1873
    .line 1874
    add-int/2addr v13, v15

    .line 1875
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 1876
    .line 1877
    add-int/2addr v13, v15

    .line 1878
    invoke-static {v1, v13}, Ljava/lang/Math;->max(II)I

    .line 1879
    .line 1880
    .line 1881
    move-result v1

    .line 1882
    iput v1, v0, Lׅ/zk0;->H:I

    .line 1883
    .line 1884
    goto :goto_3e

    .line 1885
    :goto_3f
    if-eq v8, v15, :cond_57

    .line 1886
    .line 1887
    iget v1, v14, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 1888
    .line 1889
    const/4 v15, -0x1

    .line 1890
    if-ne v1, v15, :cond_57

    .line 1891
    .line 1892
    const/4 v1, 0x1

    .line 1893
    goto :goto_40

    .line 1894
    :cond_57
    const/4 v1, 0x0

    .line 1895
    :goto_40
    iget v13, v14, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 1896
    .line 1897
    iget v15, v14, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 1898
    .line 1899
    add-int/2addr v13, v15

    .line 1900
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredHeight()I

    .line 1901
    .line 1902
    .line 1903
    move-result v15

    .line 1904
    add-int/2addr v15, v13

    .line 1905
    invoke-static {v3, v15}, Ljava/lang/Math;->max(II)I

    .line 1906
    .line 1907
    .line 1908
    move-result v3

    .line 1909
    if-eqz v1, :cond_58

    .line 1910
    .line 1911
    goto :goto_41

    .line 1912
    :cond_58
    move v13, v15

    .line 1913
    :goto_41
    invoke-static {v10, v13}, Ljava/lang/Math;->max(II)I

    .line 1914
    .line 1915
    .line 1916
    move-result v1

    .line 1917
    if-eqz v19, :cond_59

    .line 1918
    .line 1919
    iget v10, v14, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 1920
    .line 1921
    const/4 v13, -0x1

    .line 1922
    if-ne v10, v13, :cond_5a

    .line 1923
    .line 1924
    const/4 v10, 0x1

    .line 1925
    goto :goto_42

    .line 1926
    :cond_59
    const/4 v13, -0x1

    .line 1927
    :cond_5a
    const/4 v10, 0x0

    .line 1928
    :goto_42
    if-eqz v34, :cond_5c

    .line 1929
    .line 1930
    invoke-virtual {v11}, Landroid/view/View;->getBaseline()I

    .line 1931
    .line 1932
    .line 1933
    move-result v11

    .line 1934
    if-eq v11, v13, :cond_5c

    .line 1935
    .line 1936
    iget v13, v14, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 1937
    .line 1938
    if-gez v13, :cond_5b

    .line 1939
    .line 1940
    iget v13, v0, Lׅ/zk0;->K:I

    .line 1941
    .line 1942
    :cond_5b
    and-int/lit8 v13, v13, 0x70

    .line 1943
    .line 1944
    shr-int/lit8 v13, v13, 0x4

    .line 1945
    .line 1946
    const/16 v25, -0x2

    .line 1947
    .line 1948
    and-int/lit8 v13, v13, -0x2

    .line 1949
    .line 1950
    shr-int/lit8 v13, v13, 0x1

    .line 1951
    .line 1952
    aget v14, v31, v13

    .line 1953
    .line 1954
    invoke-static {v14, v11}, Ljava/lang/Math;->max(II)I

    .line 1955
    .line 1956
    .line 1957
    move-result v14

    .line 1958
    aput v14, v31, v13

    .line 1959
    .line 1960
    aget v14, v32, v13

    .line 1961
    .line 1962
    sub-int/2addr v15, v11

    .line 1963
    invoke-static {v14, v15}, Ljava/lang/Math;->max(II)I

    .line 1964
    .line 1965
    .line 1966
    move-result v11

    .line 1967
    aput v11, v32, v13

    .line 1968
    .line 1969
    goto :goto_43

    .line 1970
    :cond_5c
    const/16 v25, -0x2

    .line 1971
    .line 1972
    :goto_43
    move/from16 v19, v10

    .line 1973
    .line 1974
    move v10, v1

    .line 1975
    :goto_44
    add-int/lit8 v9, v9, 0x1

    .line 1976
    .line 1977
    move/from16 v1, v17

    .line 1978
    .line 1979
    goto/16 :goto_39

    .line 1980
    .line 1981
    :cond_5d
    move/from16 v17, v1

    .line 1982
    .line 1983
    const/high16 v16, -0x1000000

    .line 1984
    .line 1985
    iget v1, v0, Lׅ/zk0;->H:I

    .line 1986
    .line 1987
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 1988
    .line 1989
    .line 1990
    move-result v5

    .line 1991
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 1992
    .line 1993
    .line 1994
    move-result v7

    .line 1995
    add-int/2addr v7, v5

    .line 1996
    add-int/2addr v7, v1

    .line 1997
    iput v7, v0, Lׅ/zk0;->H:I

    .line 1998
    .line 1999
    aget v1, v31, v26

    .line 2000
    .line 2001
    const/4 v5, -0x1

    .line 2002
    if-ne v1, v5, :cond_5f

    .line 2003
    .line 2004
    const/16 v20, 0x0

    .line 2005
    .line 2006
    aget v7, v31, v20

    .line 2007
    .line 2008
    if-ne v7, v5, :cond_5f

    .line 2009
    .line 2010
    aget v7, v31, v30

    .line 2011
    .line 2012
    if-ne v7, v5, :cond_5f

    .line 2013
    .line 2014
    aget v7, v31, v23

    .line 2015
    .line 2016
    if-eq v7, v5, :cond_5e

    .line 2017
    .line 2018
    goto :goto_45

    .line 2019
    :cond_5e
    const/16 v20, 0x0

    .line 2020
    .line 2021
    goto :goto_46

    .line 2022
    :cond_5f
    :goto_45
    aget v5, v31, v23

    .line 2023
    .line 2024
    const/16 v20, 0x0

    .line 2025
    .line 2026
    aget v7, v31, v20

    .line 2027
    .line 2028
    aget v9, v31, v30

    .line 2029
    .line 2030
    invoke-static {v1, v9}, Ljava/lang/Math;->max(II)I

    .line 2031
    .line 2032
    .line 2033
    move-result v1

    .line 2034
    invoke-static {v7, v1}, Ljava/lang/Math;->max(II)I

    .line 2035
    .line 2036
    .line 2037
    move-result v1

    .line 2038
    invoke-static {v5, v1}, Ljava/lang/Math;->max(II)I

    .line 2039
    .line 2040
    .line 2041
    move-result v1

    .line 2042
    aget v5, v32, v23

    .line 2043
    .line 2044
    aget v7, v32, v20

    .line 2045
    .line 2046
    aget v9, v32, v26

    .line 2047
    .line 2048
    aget v11, v32, v30

    .line 2049
    .line 2050
    invoke-static {v9, v11}, Ljava/lang/Math;->max(II)I

    .line 2051
    .line 2052
    .line 2053
    move-result v9

    .line 2054
    invoke-static {v7, v9}, Ljava/lang/Math;->max(II)I

    .line 2055
    .line 2056
    .line 2057
    move-result v7

    .line 2058
    invoke-static {v5, v7}, Ljava/lang/Math;->max(II)I

    .line 2059
    .line 2060
    .line 2061
    move-result v5

    .line 2062
    add-int/2addr v5, v1

    .line 2063
    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    .line 2064
    .line 2065
    .line 2066
    move-result v1

    .line 2067
    move v3, v1

    .line 2068
    :goto_46
    move v5, v10

    .line 2069
    :goto_47
    if-nez v19, :cond_60

    .line 2070
    .line 2071
    const/high16 v15, 0x40000000    # 2.0f

    .line 2072
    .line 2073
    if-eq v8, v15, :cond_60

    .line 2074
    .line 2075
    move v3, v5

    .line 2076
    :cond_60
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 2077
    .line 2078
    .line 2079
    move-result v1

    .line 2080
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 2081
    .line 2082
    .line 2083
    move-result v5

    .line 2084
    add-int/2addr v5, v1

    .line 2085
    add-int/2addr v5, v3

    .line 2086
    invoke-virtual {v0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    .line 2087
    .line 2088
    .line 2089
    move-result v1

    .line 2090
    invoke-static {v5, v1}, Ljava/lang/Math;->max(II)I

    .line 2091
    .line 2092
    .line 2093
    move-result v1

    .line 2094
    and-int v3, v12, v16

    .line 2095
    .line 2096
    or-int v3, v17, v3

    .line 2097
    .line 2098
    shl-int/lit8 v5, v12, 0x10

    .line 2099
    .line 2100
    invoke-static {v1, v4, v5}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 2101
    .line 2102
    .line 2103
    move-result v1

    .line 2104
    invoke-virtual {v0, v3, v1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 2105
    .line 2106
    .line 2107
    if-eqz v21, :cond_63

    .line 2108
    .line 2109
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 2110
    .line 2111
    .line 2112
    move-result v1

    .line 2113
    const/high16 v15, 0x40000000    # 2.0f

    .line 2114
    .line 2115
    invoke-static {v1, v15}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 2116
    .line 2117
    .line 2118
    move-result v4

    .line 2119
    const/4 v11, 0x0

    .line 2120
    :goto_48
    if-ge v11, v6, :cond_63

    .line 2121
    .line 2122
    invoke-virtual {v0, v11}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 2123
    .line 2124
    .line 2125
    move-result-object v1

    .line 2126
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 2127
    .line 2128
    .line 2129
    move-result v3

    .line 2130
    const/16 v12, 0x8

    .line 2131
    .line 2132
    if-eq v3, v12, :cond_61

    .line 2133
    .line 2134
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2135
    .line 2136
    .line 2137
    move-result-object v3

    .line 2138
    move-object v7, v3

    .line 2139
    check-cast v7, Lׅ/yk0;

    .line 2140
    .line 2141
    iget v3, v7, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 2142
    .line 2143
    const/4 v15, -0x1

    .line 2144
    if-ne v3, v15, :cond_62

    .line 2145
    .line 2146
    iget v8, v7, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 2147
    .line 2148
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 2149
    .line 2150
    .line 2151
    move-result v3

    .line 2152
    iput v3, v7, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 2153
    .line 2154
    const/4 v3, 0x0

    .line 2155
    const/4 v5, 0x0

    .line 2156
    invoke-virtual/range {v0 .. v5}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 2157
    .line 2158
    .line 2159
    iput v8, v7, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 2160
    .line 2161
    goto :goto_49

    .line 2162
    :cond_61
    const/4 v15, -0x1

    .line 2163
    :cond_62
    :goto_49
    add-int/lit8 v11, v11, 0x1

    .line 2164
    .line 2165
    move-object/from16 v0, p0

    .line 2166
    .line 2167
    move/from16 v2, p1

    .line 2168
    .line 2169
    goto :goto_48

    .line 2170
    :cond_63
    return-void
.end method

.method public final shouldDelayChildPressedState()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final А(Landroid/graphics/Canvas;I)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lׅ/zk0;->C:I

    .line 6
    .line 7
    add-int/2addr v0, v1

    .line 8
    iget v2, p0, Lׅ/zk0;->O:I

    .line 9
    .line 10
    add-int/2addr v2, p2

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    sub-int/2addr v3, v4

    .line 20
    sub-int/2addr v3, v1

    .line 21
    iget-object v1, p0, Lׅ/zk0;->О:Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    invoke-virtual {v1, p2, v0, v2, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, Lׅ/zk0;->О:Landroid/graphics/drawable/Drawable;

    .line 27
    .line 28
    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public Х(Landroid/view/ViewGroup$LayoutParams;)Lׅ/yk0;
    .locals 1

    .line 1
    instance-of v0, p1, Lׅ/yk0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/yk0;

    .line 6
    .line 7
    check-cast p1, Lׅ/yk0;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    instance-of v0, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    new-instance v0, Lׅ/yk0;

    .line 18
    .line 19
    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 20
    .line 21
    invoke-direct {v0, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V

    .line 22
    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_1
    new-instance v0, Lׅ/yk0;

    .line 26
    .line 27
    invoke-direct {v0, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method public х(Landroid/util/AttributeSet;)Lׅ/yk0;
    .locals 2

    .line 1
    new-instance v0, Lׅ/yk0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
