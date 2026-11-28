.class public final Lׅ/v62;
.super Lׅ/h0;
.source "_"


# instance fields
.field public s:I

.field public t:Z

.field public u:I


# virtual methods
.method public final A()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/h0;->p:I

    .line 2
    .line 3
    return v0
.end method

.method public final D(IZ[I)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-static {p3, p1}, Lkotlin/collections/ArraysKt;->Н([II)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final F()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 4
    .line 5
    return v0
.end method

.method public final G()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    iget v1, v0, Landroid/graphics/Rect;->bottom:I

    .line 4
    .line 5
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 6
    .line 7
    sub-int/2addr v1, v0

    .line 8
    return v1
.end method

.method public final I()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 4
    .line 5
    return v0
.end method

.method public final J()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final Q()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/rj0;->K:Landroid/graphics/Point;

    .line 2
    .line 3
    iget v0, v0, Landroid/graphics/Point;->y:I

    .line 4
    .line 5
    return v0
.end method

.method public final T(Lׅ/x61;IIIII)I
    .locals 0

    .line 1
    iget-object p1, p1, Lׅ/x61;->A:Landroid/view/View;

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-object p3, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 7
    .line 8
    invoke-virtual {p3}, Landroid/graphics/Rect;->width()I

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    iget-object p4, p0, Lׅ/rj0;->X:Landroid/graphics/Rect;

    .line 13
    .line 14
    iget p5, p4, Landroid/graphics/Rect;->left:I

    .line 15
    .line 16
    sub-int/2addr p3, p5

    .line 17
    iget p4, p4, Landroid/graphics/Rect;->right:I

    .line 18
    .line 19
    sub-int/2addr p3, p4

    .line 20
    const/high16 p4, 0x40000000    # 2.0f

    .line 21
    .line 22
    invoke-static {p3, p4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    const p4, 0x3fffffff    # 1.9999999f

    .line 27
    .line 28
    .line 29
    invoke-static {p4, p2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    invoke-virtual {p1, p3, p2}, Landroid/view/View;->measure(II)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    return p1

    .line 41
    :cond_0
    return p2
.end method

.method public final U(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/rj0;->y:Lׅ/i61;

    .line 2
    .line 3
    iget-wide v1, v0, Lׅ/i61;->B:D

    .line 4
    .line 5
    int-to-double v3, p1

    .line 6
    add-double/2addr v1, v3

    .line 7
    iput-wide v1, v0, Lׅ/i61;->B:D

    .line 8
    .line 9
    iget-object p1, p0, Lׅ/rj0;->K:Landroid/graphics/Point;

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/math/MathKt;->B(D)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p1, Landroid/graphics/Point;->y:I

    .line 16
    .line 17
    return-void
.end method

.method public final V(II)I
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    return p1
.end method

.method public final Y(Lׅ/sj0;III)V
    .locals 2

    .line 1
    iput p2, p1, Lׅ/sj0;->B:I

    .line 2
    .line 3
    add-int/2addr p2, p3

    .line 4
    iput p2, p1, Lׅ/sj0;->A:I

    .line 5
    .line 6
    iget-object p2, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 7
    .line 8
    iget p3, p2, Landroid/graphics/Rect;->left:I

    .line 9
    .line 10
    add-int/2addr p3, p4

    .line 11
    iget-object v0, p0, Lׅ/rj0;->X:Landroid/graphics/Rect;

    .line 12
    .line 13
    iget v1, v0, Landroid/graphics/Rect;->left:I

    .line 14
    .line 15
    add-int/2addr p3, v1

    .line 16
    iput p3, p1, Lׅ/sj0;->В:I

    .line 17
    .line 18
    iget p2, p2, Landroid/graphics/Rect;->right:I

    .line 19
    .line 20
    add-int/2addr p2, p4

    .line 21
    iget p3, v0, Landroid/graphics/Rect;->right:I

    .line 22
    .line 23
    sub-int/2addr p2, p3

    .line 24
    iput p2, p1, Lׅ/sj0;->А:I

    .line 25
    .line 26
    return-void
.end method

.method public final a0(Lׅ/sj0;IIIIIII)V
    .locals 0

    .line 1
    iget-object p2, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    iget p3, p2, Landroid/graphics/Rect;->left:I

    .line 4
    .line 5
    add-int/2addr p3, p8

    .line 6
    iget-object p4, p0, Lׅ/rj0;->X:Landroid/graphics/Rect;

    .line 7
    .line 8
    iget p5, p4, Landroid/graphics/Rect;->left:I

    .line 9
    .line 10
    add-int/2addr p3, p5

    .line 11
    iget p2, p2, Landroid/graphics/Rect;->right:I

    .line 12
    .line 13
    add-int/2addr p2, p8

    .line 14
    iget p4, p4, Landroid/graphics/Rect;->right:I

    .line 15
    .line 16
    sub-int/2addr p2, p4

    .line 17
    add-int/2addr p7, p6

    .line 18
    invoke-virtual {p1, p3, p6, p2, p7}, Lׅ/sj0;->у(IIII)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final b0(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/rj0;->y:Lׅ/i61;

    .line 2
    .line 3
    int-to-double v1, p1

    .line 4
    iput-wide v1, v0, Lׅ/i61;->B:D

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/rj0;->K:Landroid/graphics/Point;

    .line 7
    .line 8
    iput p1, v0, Landroid/graphics/Point;->y:I

    .line 9
    .line 10
    return-void
.end method

.method public final s(IIIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p6}, Lׅ/rj0;->s(IIIIII)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    const/4 p2, 0x0

    .line 6
    iput p2, p1, Lׅ/v62;->s:I

    .line 7
    .line 8
    iput-boolean p2, p1, Lׅ/v62;->t:Z

    .line 9
    .line 10
    return-void
.end method

.method public final v(Lׅ/sj0;FI)V
    .locals 1

    .line 1
    iget v0, p1, Lׅ/sj0;->X:F

    .line 2
    .line 3
    mul-float v0, v0, p2

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lׅ/sj0;->Н(F)V

    .line 6
    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    invoke-virtual {p1, p2, p3}, Lׅ/sj0;->Х(II)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final Н(Lׅ/vj0;IIIILׅ/ro1;)V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p6, Lׅ/ro1;->A:I

    .line 3
    .line 4
    iput v0, p6, Lׅ/ro1;->Х:I

    .line 5
    .line 6
    iput v0, p6, Lׅ/ro1;->х:I

    .line 7
    .line 8
    invoke-virtual {p1, p0, p3}, Lׅ/vj0;->у(Lׅ/rj0;I)Lׅ/x61;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/16 v2, 0x64

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget-object v1, v1, Lׅ/x61;->A:Landroid/view/View;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/16 v1, 0x64

    .line 26
    .line 27
    :goto_0
    iget-object v3, p0, Lׅ/rj0;->K:Landroid/graphics/Point;

    .line 28
    .line 29
    iget v3, v3, Landroid/graphics/Point;->y:I

    .line 30
    .line 31
    neg-int v3, v3

    .line 32
    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    int-to-float v3, v3

    .line 37
    int-to-float v1, v1

    .line 38
    div-float/2addr v3, v1

    .line 39
    sub-int v1, p4, p3

    .line 40
    .line 41
    const/4 v4, 0x1

    .line 42
    add-int/2addr v1, v4

    .line 43
    iget v5, p0, Lׅ/v62;->u:I

    .line 44
    .line 45
    if-eq p5, v5, :cond_1

    .line 46
    .line 47
    iput p5, p0, Lׅ/v62;->u:I

    .line 48
    .line 49
    iput-boolean v0, p0, Lׅ/v62;->t:Z

    .line 50
    .line 51
    :cond_1
    iget-boolean v5, p0, Lׅ/v62;->t:Z

    .line 52
    .line 53
    if-nez v5, :cond_3

    .line 54
    .line 55
    if-lt v1, p5, :cond_3

    .line 56
    .line 57
    iget v5, p0, Lׅ/rj0;->H:I

    .line 58
    .line 59
    const/16 v6, 0x41

    .line 60
    .line 61
    and-int/2addr v5, v6

    .line 62
    if-ne v5, v6, :cond_2

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    iput v0, p6, Lׅ/ro1;->В:I

    .line 66
    .line 67
    iput v2, p6, Lׅ/ro1;->А:I

    .line 68
    .line 69
    iput v2, p6, Lׅ/ro1;->B:I

    .line 70
    .line 71
    return-void

    .line 72
    :cond_3
    :goto_1
    iput-boolean v4, p0, Lׅ/v62;->t:Z

    .line 73
    .line 74
    add-int/lit8 v5, p5, 0x1

    .line 75
    .line 76
    invoke-static {v0, v5}, Ljava/lang/Math;->max(II)I

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    mul-int/lit8 v5, v5, 0x64

    .line 81
    .line 82
    mul-int/lit8 v6, v1, 0x64

    .line 83
    .line 84
    iget v7, p0, Lׅ/v62;->s:I

    .line 85
    .line 86
    if-nez v7, :cond_4

    .line 87
    .line 88
    iput v6, p0, Lׅ/v62;->s:I

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_4
    move v6, v7

    .line 92
    :goto_2
    mul-int/lit8 p3, p3, 0x64

    .line 93
    .line 94
    int-to-float v2, v2

    .line 95
    mul-float v3, v3, v2

    .line 96
    .line 97
    invoke-static {v3}, Lkotlin/math/MathKt;->А(F)I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    add-int/2addr v3, p3

    .line 102
    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    .line 103
    .line 104
    .line 105
    move-result p3

    .line 106
    if-le v1, p5, :cond_5

    .line 107
    .line 108
    add-int v0, p3, v6

    .line 109
    .line 110
    if-le v0, v5, :cond_5

    .line 111
    .line 112
    sub-int v6, v5, p3

    .line 113
    .line 114
    iput v6, p0, Lׅ/v62;->s:I

    .line 115
    .line 116
    :cond_5
    sub-int/2addr p5, v4

    .line 117
    if-ne p4, p5, :cond_6

    .line 118
    .line 119
    invoke-virtual {p1, p0, p4}, Lׅ/vj0;->у(Lׅ/rj0;I)Lׅ/x61;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    if-eqz p1, :cond_6

    .line 124
    .line 125
    invoke-virtual {p1, p2}, Lׅ/x61;->В(I)Lׅ/sj0;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    if-eqz p1, :cond_6

    .line 130
    .line 131
    iget p2, p1, Lׅ/sj0;->A:I

    .line 132
    .line 133
    iget-object p4, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 134
    .line 135
    iget p4, p4, Landroid/graphics/Rect;->bottom:I

    .line 136
    .line 137
    iget-object p5, p0, Lׅ/rj0;->X:Landroid/graphics/Rect;

    .line 138
    .line 139
    iget p5, p5, Landroid/graphics/Rect;->bottom:I

    .line 140
    .line 141
    sub-int/2addr p4, p5

    .line 142
    sub-int/2addr p2, p4

    .line 143
    int-to-float p2, p2

    .line 144
    invoke-virtual {p1}, Lׅ/sj0;->B()I

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    int-to-float p1, p1

    .line 149
    div-float/2addr p2, p1

    .line 150
    mul-float v2, v2, p2

    .line 151
    .line 152
    sub-int p1, v5, v6

    .line 153
    .line 154
    sub-int/2addr p1, p3

    .line 155
    int-to-float p1, p1

    .line 156
    sub-float/2addr p1, v2

    .line 157
    const/high16 p4, 0x3f800000    # 1.0f

    .line 158
    .line 159
    sub-float/2addr p4, p2

    .line 160
    mul-float p4, p4, p1

    .line 161
    .line 162
    invoke-static {p4}, Lkotlin/math/MathKt;->А(F)I

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    add-int/2addr p3, p1

    .line 167
    :cond_6
    if-le v5, v6, :cond_8

    .line 168
    .line 169
    iget p1, p0, Lׅ/h0;->р:I

    .line 170
    .line 171
    if-gez p1, :cond_7

    .line 172
    .line 173
    add-int p2, p3, v6

    .line 174
    .line 175
    if-lt p2, v5, :cond_8

    .line 176
    .line 177
    add-int/2addr v6, p1

    .line 178
    goto :goto_3

    .line 179
    :cond_7
    sub-int/2addr v6, p1

    .line 180
    :cond_8
    :goto_3
    iput v5, p6, Lׅ/ro1;->В:I

    .line 181
    .line 182
    iput p3, p6, Lׅ/ro1;->А:I

    .line 183
    .line 184
    iput v6, p6, Lׅ/ro1;->B:I

    .line 185
    .line 186
    return-void
.end method
