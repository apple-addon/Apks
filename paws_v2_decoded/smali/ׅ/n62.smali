.class public Lׅ/n62;
.super Lׅ/k0;
.source "_"

# interfaces
.implements Lׅ/q51;


# instance fields
.field public final D:F

.field public final E:F

.field public F:I

.field public G:Z

.field public I:F

.field public J:Lׅ/rh;

.field public s:I

.field public t:I

.field public u:I

.field public v:I

.field public w:I

.field public z:F


# direct methods
.method public constructor <init>(IIF)V
    .locals 8

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v2, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move v1, p1

    move v3, p2

    move v5, p3

    .line 1
    invoke-direct/range {v0 .. v7}, Lׅ/n62;-><init>(ILׅ/xk;IIFIZ)V

    return-void
.end method

.method public constructor <init>(ILׅ/xk;IIFIZ)V
    .locals 1

    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0, p5}, Lׅ/k0;-><init>(ILׅ/xk;ZF)V

    .line 3
    iput p3, p0, Lׅ/n62;->s:I

    .line 4
    iput p4, p0, Lׅ/n62;->t:I

    .line 5
    iput p6, p0, Lׅ/n62;->u:I

    const/high16 p1, 0x3f800000    # 1.0f

    .line 6
    iput p1, p0, Lׅ/n62;->I:F

    add-int/2addr p3, p4

    .line 7
    iput p3, p0, Lׅ/k0;->О:I

    const/high16 p2, 0x42d00000    # 104.0f

    mul-float p5, p5, p2

    .line 8
    iput p5, p0, Lׅ/n62;->D:F

    if-eqz p7, :cond_0

    const p1, 0x3f0ccccd    # 0.55f

    .line 9
    :cond_0
    iput p1, p0, Lׅ/n62;->E:F

    .line 10
    iput p1, p0, Lׅ/n62;->z:F

    return-void
.end method


# virtual methods
.method public final F()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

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
    iget-object v0, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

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
    iget-object v0, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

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
    iget v0, p0, Lׅ/k0;->О:I

    .line 2
    .line 3
    return v0
.end method

.method public final Q()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/aj0;->K:Landroid/graphics/Point;

    .line 2
    .line 3
    iget v0, v0, Landroid/graphics/Point;->y:I

    .line 4
    .line 5
    return v0
.end method

.method public final U(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/aj0;->y:Lׅ/f51;

    .line 2
    .line 3
    iget-wide v1, v0, Lׅ/f51;->B:D

    .line 4
    .line 5
    int-to-double v3, p1

    .line 6
    add-double/2addr v1, v3

    .line 7
    iput-wide v1, v0, Lׅ/f51;->B:D

    .line 8
    .line 9
    iget-object p1, p0, Lׅ/aj0;->K:Landroid/graphics/Point;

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

.method public V(II)I
    .locals 0

    .line 1
    iget p1, p0, Lׅ/k0;->О:I

    .line 2
    .line 3
    return p1
.end method

.method public final Y(Lׅ/bj0;III)V
    .locals 2

    .line 1
    iput p2, p1, Lׅ/bj0;->B:I

    .line 2
    .line 3
    add-int/2addr p2, p3

    .line 4
    iput p2, p1, Lׅ/bj0;->A:I

    .line 5
    .line 6
    iget-object p2, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 7
    .line 8
    iget p3, p2, Landroid/graphics/Rect;->left:I

    .line 9
    .line 10
    add-int/2addr p3, p4

    .line 11
    iget-object v0, p0, Lׅ/aj0;->X:Landroid/graphics/Rect;

    .line 12
    .line 13
    iget v1, v0, Landroid/graphics/Rect;->left:I

    .line 14
    .line 15
    add-int/2addr p3, v1

    .line 16
    iput p3, p1, Lׅ/bj0;->В:I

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
    iput p2, p1, Lׅ/bj0;->А:I

    .line 25
    .line 26
    return-void
.end method

.method public a0(Lׅ/bj0;IIIIIII)V
    .locals 0

    .line 1
    iget-object p2, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    iget p2, p2, Landroid/graphics/Rect;->left:I

    .line 4
    .line 5
    iget p4, p0, Lׅ/n62;->v:I

    .line 6
    .line 7
    mul-int p3, p3, p4

    .line 8
    .line 9
    add-int/2addr p3, p2

    .line 10
    add-int/2addr p3, p8

    .line 11
    iget-object p2, p0, Lׅ/aj0;->X:Landroid/graphics/Rect;

    .line 12
    .line 13
    iget p2, p2, Landroid/graphics/Rect;->left:I

    .line 14
    .line 15
    add-int/2addr p3, p2

    .line 16
    add-int/2addr p4, p3

    .line 17
    add-int/2addr p7, p6

    .line 18
    invoke-virtual {p1, p3, p6, p4, p7}, Lׅ/bj0;->у(IIII)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final b0(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/aj0;->y:Lׅ/f51;

    .line 2
    .line 3
    int-to-double v1, p1

    .line 4
    iput-wide v1, v0, Lׅ/f51;->B:D

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/aj0;->K:Landroid/graphics/Point;

    .line 7
    .line 8
    iput p1, v0, Landroid/graphics/Point;->y:I

    .line 9
    .line 10
    return-void
.end method

.method public final e0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/n62;->J:Lׅ/rh;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/rh;->x:[Lׅ/s51;

    .line 6
    .line 7
    array-length v1, v0

    .line 8
    add-int/lit8 v1, v1, -0x1

    .line 9
    .line 10
    if-ltz v1, :cond_1

    .line 11
    .line 12
    :goto_0
    add-int/lit8 v2, v1, -0x1

    .line 13
    .line 14
    aget-object v1, v0, v1

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    iget-object v4, p0, Lׅ/k0;->a:Lׅ/bx;

    .line 18
    .line 19
    invoke-virtual {v4, v1, v3}, Lׅ/bx;->X(Ljava/lang/Object;Z)Z

    .line 20
    .line 21
    .line 22
    if-gez v2, :cond_0

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    move v1, v2

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    :goto_1
    const/4 v0, 0x0

    .line 28
    iput-object v0, p0, Lׅ/n62;->J:Lׅ/rh;

    .line 29
    .line 30
    :cond_2
    return-void
.end method

.method public final f0(Lׅ/ej0;)V
    .locals 12

    .line 1
    iget-object v0, p0, Lׅ/n62;->J:Lׅ/rh;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, Lׅ/n62;->G:Z

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v2, p0, Lׅ/aj0;->B:Lׅ/p9;

    .line 10
    .line 11
    iget v2, v2, Lׅ/p9;->В:I

    .line 12
    .line 13
    iget-object v3, v0, Lׅ/rh;->X:Lׅ/s51;

    .line 14
    .line 15
    invoke-virtual {v3, v2}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget v4, v0, Lׅ/rh;->B:I

    .line 20
    .line 21
    invoke-virtual {v2, v4}, Lׅ/bj0;->H(I)V

    .line 22
    .line 23
    .line 24
    iget-object v4, v0, Lׅ/rh;->K:Lׅ/su0;

    .line 25
    .line 26
    const/4 v5, 0x1

    .line 27
    if-nez v4, :cond_1

    .line 28
    .line 29
    iput-boolean v1, p0, Lׅ/n62;->G:Z

    .line 30
    .line 31
    invoke-virtual {v3, v5}, Lׅ/s51;->х(Z)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    invoke-interface {v4}, Lׅ/su0;->H()I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    iget v0, v0, Lׅ/rh;->A:I

    .line 40
    .line 41
    iget-object v6, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 42
    .line 43
    iget v6, v6, Landroid/graphics/Rect;->bottom:I

    .line 44
    .line 45
    iget v7, p0, Lׅ/n62;->w:I

    .line 46
    .line 47
    sub-int v7, v6, v7

    .line 48
    .line 49
    sub-int/2addr v7, v0

    .line 50
    add-int/2addr v7, v4

    .line 51
    add-int v4, v7, v0

    .line 52
    .line 53
    iget-object v8, p0, Lׅ/aj0;->X:Landroid/graphics/Rect;

    .line 54
    .line 55
    iget v8, v8, Landroid/graphics/Rect;->bottom:I

    .line 56
    .line 57
    sub-int v9, v6, v8

    .line 58
    .line 59
    if-le v4, v9, :cond_2

    .line 60
    .line 61
    sub-int/2addr v6, v0

    .line 62
    sub-int v7, v6, v8

    .line 63
    .line 64
    :cond_2
    invoke-virtual {p0, v2, v7, v0, v1}, Lׅ/n62;->Y(Lׅ/bj0;III)V

    .line 65
    .line 66
    .line 67
    iget v0, p0, Lׅ/n62;->u:I

    .line 68
    .line 69
    iget v4, p0, Lׅ/n62;->E:F

    .line 70
    .line 71
    const/high16 v6, 0x3f800000    # 1.0f

    .line 72
    .line 73
    if-eqz v0, :cond_3

    .line 74
    .line 75
    iget-object v8, p0, Lׅ/aj0;->y:Lׅ/f51;

    .line 76
    .line 77
    const/4 v9, 0x0

    .line 78
    if-eq v0, v5, :cond_6

    .line 79
    .line 80
    const/4 v10, 0x2

    .line 81
    if-eq v0, v10, :cond_4

    .line 82
    .line 83
    :cond_3
    const/high16 v0, 0x3f800000    # 1.0f

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_4
    iget-object v0, p0, Lׅ/aj0;->B:Lׅ/p9;

    .line 87
    .line 88
    check-cast v0, Lׅ/ki0;

    .line 89
    .line 90
    iget v0, v0, Lׅ/ki0;->А:I

    .line 91
    .line 92
    const/4 v10, 0x3

    .line 93
    if-ge v0, v10, :cond_3

    .line 94
    .line 95
    iget-object v10, p0, Lׅ/k0;->O:Lׅ/xk;

    .line 96
    .line 97
    if-eqz v10, :cond_5

    .line 98
    .line 99
    invoke-virtual {v10, p0}, Lׅ/xk;->В(Lׅ/k0;)I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    :cond_5
    iget-wide v10, v8, Lׅ/f51;->B:D

    .line 104
    .line 105
    double-to-float v8, v10

    .line 106
    neg-float v8, v8

    .line 107
    int-to-float v1, v1

    .line 108
    sub-float/2addr v8, v1

    .line 109
    iget v1, p0, Lׅ/k0;->О:I

    .line 110
    .line 111
    mul-int v0, v0, v1

    .line 112
    .line 113
    int-to-float v0, v0

    .line 114
    add-float/2addr v8, v0

    .line 115
    invoke-static {v8, v9}, Ljava/lang/Math;->max(FF)F

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    iget v1, p0, Lׅ/n62;->D:F

    .line 120
    .line 121
    div-float/2addr v0, v1

    .line 122
    invoke-static {v6, v0}, Ljava/lang/Math;->min(FF)F

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    mul-float v4, v4, v0

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_6
    iget-object v0, p0, Lׅ/aj0;->B:Lׅ/p9;

    .line 130
    .line 131
    check-cast v0, Lׅ/ki0;

    .line 132
    .line 133
    iget v0, v0, Lׅ/ki0;->А:I

    .line 134
    .line 135
    if-nez v0, :cond_3

    .line 136
    .line 137
    iget-object v0, p0, Lׅ/k0;->O:Lׅ/xk;

    .line 138
    .line 139
    if-eqz v0, :cond_7

    .line 140
    .line 141
    invoke-virtual {v0, p0}, Lׅ/xk;->В(Lׅ/k0;)I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    :cond_7
    if-nez v1, :cond_8

    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_8
    iget-wide v10, v8, Lׅ/f51;->B:D

    .line 149
    .line 150
    double-to-float v0, v10

    .line 151
    neg-float v0, v0

    .line 152
    invoke-static {v0, v9}, Ljava/lang/Math;->max(FF)F

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    int-to-float v1, v1

    .line 157
    div-float/2addr v0, v1

    .line 158
    invoke-static {v6, v0}, Ljava/lang/Math;->min(FF)F

    .line 159
    .line 160
    .line 161
    move-result v9

    .line 162
    :goto_0
    mul-float v4, v4, v9

    .line 163
    .line 164
    move v0, v9

    .line 165
    :goto_1
    iput v4, p0, Lׅ/n62;->z:F

    .line 166
    .line 167
    iput v7, p0, Lׅ/n62;->F:I

    .line 168
    .line 169
    iput-boolean v5, p0, Lׅ/n62;->G:Z

    .line 170
    .line 171
    const v1, 0x3f59999a    # 0.85f

    .line 172
    .line 173
    .line 174
    invoke-static {v0, v1, v6}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    iput v0, p0, Lׅ/n62;->I:F

    .line 179
    .line 180
    const/16 v1, -0xa

    .line 181
    .line 182
    invoke-virtual {p1, p0, v3, v1}, Lׅ/ej0;->Р(Lׅ/aj0;Lׅ/s51;I)Z

    .line 183
    .line 184
    .line 185
    iget p1, v2, Lׅ/bj0;->х:I

    .line 186
    .line 187
    iget v1, p0, Lׅ/k0;->o:F

    .line 188
    .line 189
    mul-float v1, v1, v0

    .line 190
    .line 191
    invoke-virtual {v2, v4, v1, p1}, Lׅ/bj0;->y(FFI)V

    .line 192
    .line 193
    .line 194
    return-void
.end method

.method public final j(Lׅ/bj0;Lׅ/s51;FZ)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lׅ/k0;->j(Lׅ/bj0;Lׅ/s51;FZ)V

    .line 2
    .line 3
    .line 4
    iget p2, p2, Lׅ/s51;->В:I

    .line 5
    .line 6
    const/16 p4, -0xa

    .line 7
    .line 8
    if-ne p2, p4, :cond_1

    .line 9
    .line 10
    iget p2, p0, Lׅ/k0;->c:I

    .line 11
    .line 12
    const/4 p4, 0x2

    .line 13
    if-eq p2, p4, :cond_0

    .line 14
    .line 15
    const/4 p4, 0x3

    .line 16
    if-eq p2, p4, :cond_0

    .line 17
    .line 18
    const/4 p4, 0x4

    .line 19
    if-eq p2, p4, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget p2, p0, Lׅ/n62;->z:F

    .line 23
    .line 24
    const/4 p4, 0x0

    .line 25
    invoke-static {p3, p2, p4}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    invoke-virtual {p1, p2}, Lׅ/bj0;->x(F)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iget p2, p0, Lׅ/k0;->o:F

    .line 33
    .line 34
    iget p3, p0, Lׅ/n62;->I:F

    .line 35
    .line 36
    mul-float p2, p2, p3

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Lׅ/bj0;->К(F)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public l(IZ)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/k0;->l(IZ)V

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x3

    .line 5
    if-eq p1, p2, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lׅ/n62;->J:Lׅ/rh;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p2, 0x1

    .line 12
    iput p2, p1, Lׅ/rh;->y:I

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public m()V
    .locals 2

    .line 1
    invoke-super {p0}, Lׅ/k0;->m()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/n62;->J:Lׅ/rh;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput v1, v0, Lׅ/rh;->y:I

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public n(IZZ)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lׅ/k0;->n(IZZ)V

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x3

    .line 5
    if-eq p1, p2, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lׅ/n62;->J:Lׅ/rh;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget p2, p1, Lׅ/rh;->y:I

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    if-ne p2, v0, :cond_0

    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    iput p2, p1, Lׅ/rh;->y:I

    .line 18
    .line 19
    if-eqz p3, :cond_0

    .line 20
    .line 21
    iget-object p1, p1, Lׅ/rh;->X:Lׅ/s51;

    .line 22
    .line 23
    invoke-virtual {p1}, Lׅ/s51;->А()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final s(IIIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p6}, Lׅ/aj0;->s(IIIIII)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    iget-object p2, p1, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    iget-object p3, p1, Lׅ/aj0;->X:Landroid/graphics/Rect;

    .line 12
    .line 13
    iget p4, p3, Landroid/graphics/Rect;->left:I

    .line 14
    .line 15
    sub-int/2addr p2, p4

    .line 16
    iget p3, p3, Landroid/graphics/Rect;->right:I

    .line 17
    .line 18
    sub-int/2addr p2, p3

    .line 19
    iget p3, p1, Lׅ/k0;->p:I

    .line 20
    .line 21
    div-int/2addr p2, p3

    .line 22
    iput p2, p1, Lׅ/n62;->v:I

    .line 23
    .line 24
    iget p3, p1, Lׅ/n62;->s:I

    .line 25
    .line 26
    if-gtz p3, :cond_0

    .line 27
    .line 28
    iget p3, p1, Lׅ/n62;->t:I

    .line 29
    .line 30
    add-int/2addr p2, p3

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget p2, p1, Lׅ/n62;->t:I

    .line 33
    .line 34
    add-int/2addr p2, p3

    .line 35
    :goto_0
    iput p2, p1, Lׅ/k0;->О:I

    .line 36
    .line 37
    return-void
.end method

.method public final v(Lׅ/bj0;FI)V
    .locals 1

    .line 1
    iget v0, p1, Lׅ/bj0;->X:F

    .line 2
    .line 3
    mul-float v0, v0, p2

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lׅ/bj0;->Н(F)V

    .line 6
    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    invoke-virtual {p1, p2, p3}, Lׅ/bj0;->Х(II)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public z(Lׅ/ej0;Lׅ/xk;IIIZ)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p6}, Lׅ/k0;->z(Lׅ/ej0;Lׅ/xk;IIIZ)V

    .line 2
    .line 3
    .line 4
    move-object p2, p1

    .line 5
    move-object p1, p0

    .line 6
    iget-object p4, p1, Lׅ/n62;->J:Lׅ/rh;

    .line 7
    .line 8
    if-eqz p4, :cond_1

    .line 9
    .line 10
    iget-boolean p5, p1, Lׅ/n62;->G:Z

    .line 11
    .line 12
    if-eqz p5, :cond_0

    .line 13
    .line 14
    iget-object p2, p4, Lׅ/rh;->X:Lׅ/s51;

    .line 15
    .line 16
    invoke-virtual {p2, p3}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iget p3, p4, Lׅ/rh;->B:I

    .line 21
    .line 22
    invoke-virtual {p2, p3}, Lׅ/bj0;->H(I)V

    .line 23
    .line 24
    .line 25
    iget p3, p4, Lׅ/rh;->A:I

    .line 26
    .line 27
    iget p4, p1, Lׅ/n62;->F:I

    .line 28
    .line 29
    const/4 p5, 0x0

    .line 30
    invoke-virtual {p0, p2, p4, p3, p5}, Lׅ/n62;->Y(Lׅ/bj0;III)V

    .line 31
    .line 32
    .line 33
    iget p3, p2, Lׅ/bj0;->х:I

    .line 34
    .line 35
    iget p4, p1, Lׅ/n62;->z:F

    .line 36
    .line 37
    iget p5, p1, Lׅ/k0;->o:F

    .line 38
    .line 39
    iget p6, p1, Lׅ/n62;->I:F

    .line 40
    .line 41
    mul-float p5, p5, p6

    .line 42
    .line 43
    invoke-virtual {p2, p4, p5, p3}, Lׅ/bj0;->y(FFI)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    invoke-virtual {p0, p2}, Lׅ/n62;->f0(Lׅ/ej0;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void
.end method
