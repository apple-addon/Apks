.class public final Lׅ/qq;
.super Landroid/graphics/drawable/Drawable;
.source "_"

# interfaces
.implements Landroid/graphics/drawable/Drawable$Callback;


# instance fields
.field public A:Z

.field public final B:Lׅ/bx;

.field public H:I

.field public K:I

.field public P:I

.field public X:Landroid/content/res/ColorStateList;

.field public p:I

.field public x:Landroid/graphics/Paint;

.field public y:Landroid/graphics/Paint;

.field public final О:I

.field public Р:I

.field public final р:Landroid/graphics/Path;


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/bx;

    .line 5
    .line 6
    const/16 v1, 0x10

    .line 7
    .line 8
    const-class v2, Lׅ/pq;

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    invoke-direct {v0, v3, v1, v2}, Lׅ/bx;-><init>(ZILjava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lׅ/qq;->B:Lׅ/bx;

    .line 15
    .line 16
    new-instance v0, Landroid/graphics/Path;

    .line 17
    .line 18
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lׅ/qq;->р:Landroid/graphics/Path;

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 28
    .line 29
    const/high16 v0, 0x40c00000    # 6.0f

    .line 30
    .line 31
    mul-float p1, p1, v0

    .line 32
    .line 33
    const/high16 v0, 0x3f000000    # 0.5f

    .line 34
    .line 35
    add-float/2addr p1, v0

    .line 36
    float-to-int p1, p1

    .line 37
    iput p1, p0, Lׅ/qq;->О:I

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final draw(Landroid/graphics/Canvas;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-boolean v2, v0, Lׅ/qq;->A:Z

    .line 8
    .line 9
    iget-object v3, v0, Lׅ/qq;->B:Lׅ/bx;

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    iget v2, v1, Landroid/graphics/Rect;->right:I

    .line 15
    .line 16
    iget v1, v1, Landroid/graphics/Rect;->left:I

    .line 17
    .line 18
    sub-int/2addr v2, v1

    .line 19
    const/4 v1, 0x0

    .line 20
    :goto_0
    iget v5, v3, Lׅ/bx;->A:I

    .line 21
    .line 22
    if-ge v1, v5, :cond_0

    .line 23
    .line 24
    iget-object v5, v3, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v5, [Lׅ/pq;

    .line 27
    .line 28
    aget-object v5, v5, v1

    .line 29
    .line 30
    iget-object v6, v5, Lׅ/pq;->В:Lׅ/f40;

    .line 31
    .line 32
    iget-object v5, v5, Lׅ/pq;->B:Landroid/graphics/Rect;

    .line 33
    .line 34
    iget v7, v6, Lׅ/f40;->X:I

    .line 35
    .line 36
    iget v8, v0, Lׅ/qq;->p:I

    .line 37
    .line 38
    invoke-static {v7, v4, v8}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    iget v8, v6, Lׅ/f40;->x:I

    .line 43
    .line 44
    iget v9, v0, Lׅ/qq;->p:I

    .line 45
    .line 46
    invoke-static {v8, v4, v9}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 47
    .line 48
    .line 49
    move-result v8

    .line 50
    sub-int v9, v2, v7

    .line 51
    .line 52
    div-int/lit8 v9, v9, 0x2

    .line 53
    .line 54
    iget v10, v5, Landroid/graphics/Rect;->top:I

    .line 55
    .line 56
    invoke-virtual {v5}, Landroid/graphics/Rect;->height()I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    sub-int/2addr v5, v8

    .line 61
    div-int/lit8 v5, v5, 0x2

    .line 62
    .line 63
    add-int/2addr v5, v10

    .line 64
    add-int/2addr v7, v9

    .line 65
    add-int/2addr v8, v5

    .line 66
    invoke-virtual {v6, v9, v5, v7, v8}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 67
    .line 68
    .line 69
    add-int/lit8 v1, v1, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    iget-object v1, v0, Lׅ/qq;->x:Landroid/graphics/Paint;

    .line 73
    .line 74
    iget-object v2, v0, Lׅ/qq;->y:Landroid/graphics/Paint;

    .line 75
    .line 76
    :goto_1
    iget v5, v3, Lׅ/bx;->A:I

    .line 77
    .line 78
    if-ge v4, v5, :cond_3

    .line 79
    .line 80
    iget-object v5, v3, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v5, [Lׅ/pq;

    .line 83
    .line 84
    aget-object v5, v5, v4

    .line 85
    .line 86
    iget-object v6, v5, Lׅ/pq;->В:Lׅ/f40;

    .line 87
    .line 88
    move-object/from16 v7, p1

    .line 89
    .line 90
    invoke-virtual {v6, v7}, Lׅ/dw;->draw(Landroid/graphics/Canvas;)V

    .line 91
    .line 92
    .line 93
    iget-boolean v5, v5, Lׅ/pq;->А:Z

    .line 94
    .line 95
    if-eqz v5, :cond_1

    .line 96
    .line 97
    add-int/lit8 v5, v4, 0x1

    .line 98
    .line 99
    iget v8, v3, Lׅ/bx;->A:I

    .line 100
    .line 101
    if-ge v5, v8, :cond_1

    .line 102
    .line 103
    if-nez v1, :cond_2

    .line 104
    .line 105
    if-eqz v2, :cond_1

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_1
    move-object/from16 v17, v1

    .line 109
    .line 110
    move-object/from16 v18, v2

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_2
    :goto_2
    invoke-virtual {v6}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 114
    .line 115
    .line 116
    move-result-object v6

    .line 117
    iget-object v8, v3, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v8, [Lׅ/pq;

    .line 120
    .line 121
    aget-object v5, v8, v5

    .line 122
    .line 123
    iget-object v5, v5, Lׅ/pq;->В:Lׅ/f40;

    .line 124
    .line 125
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    invoke-virtual {v6}, Landroid/graphics/Rect;->centerX()I

    .line 130
    .line 131
    .line 132
    move-result v8

    .line 133
    int-to-float v8, v8

    .line 134
    iget v6, v6, Landroid/graphics/Rect;->bottom:I

    .line 135
    .line 136
    iget v9, v0, Lׅ/qq;->О:I

    .line 137
    .line 138
    add-int/2addr v6, v9

    .line 139
    int-to-float v6, v6

    .line 140
    iget v5, v5, Landroid/graphics/Rect;->top:I

    .line 141
    .line 142
    sub-int/2addr v5, v9

    .line 143
    int-to-float v9, v5

    .line 144
    iget v5, v0, Lׅ/qq;->P:I

    .line 145
    .line 146
    int-to-float v10, v5

    .line 147
    iget v5, v0, Lׅ/qq;->K:I

    .line 148
    .line 149
    int-to-float v11, v5

    .line 150
    iget v5, v0, Lׅ/qq;->H:I

    .line 151
    .line 152
    int-to-float v12, v5

    .line 153
    iget v5, v0, Lׅ/qq;->Р:I

    .line 154
    .line 155
    int-to-float v13, v5

    .line 156
    const/4 v15, -0x1

    .line 157
    const/16 v19, 0x0

    .line 158
    .line 159
    const/4 v14, -0x1

    .line 160
    iget-object v5, v0, Lׅ/qq;->р:Landroid/graphics/Path;

    .line 161
    .line 162
    move v7, v6

    .line 163
    move v6, v8

    .line 164
    move-object/from16 v17, v1

    .line 165
    .line 166
    move-object/from16 v18, v2

    .line 167
    .line 168
    move-object/from16 v16, v5

    .line 169
    .line 170
    move-object/from16 v5, p1

    .line 171
    .line 172
    invoke-static/range {v5 .. v19}, Lׅ/qf0;->A(Landroid/graphics/Canvas;FFFFFFFFIILandroid/graphics/Path;Landroid/graphics/Paint;Landroid/graphics/Paint;I)V

    .line 173
    .line 174
    .line 175
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 176
    .line 177
    move-object/from16 v1, v17

    .line 178
    .line 179
    move-object/from16 v2, v18

    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_3
    return-void
.end method

.method public final getOpacity()I
    .locals 1

    .line 1
    const/16 v0, 0xff

    .line 2
    .line 3
    return v0
.end method

.method public final getOutline(Landroid/graphics/Outline;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, Landroid/graphics/Outline;->setRect(Landroid/graphics/Rect;)V

    .line 6
    .line 7
    .line 8
    const/high16 v0, 0x3f800000    # 1.0f

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/graphics/Outline;->setAlpha(F)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final invalidateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p0}, Landroid/graphics/drawable/Drawable$Callback;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final scheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p0, p2, p3, p4}, Landroid/graphics/drawable/Drawable$Callback;->scheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final setAlpha(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setBounds(IIII)V
    .locals 1

    .line 1
    sub-int v0, p3, p1

    .line 2
    .line 3
    iput v0, p0, Lׅ/qq;->p:I

    .line 4
    .line 5
    invoke-super {p0, p1, p2, p3, p4}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Lׅ/qq;->A:Z

    .line 10
    .line 11
    return-void
.end method

.method public final setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setTintList(Landroid/content/res/ColorStateList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/qq;->X:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    return-void
.end method

.method public final unscheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p0, p2}, Landroid/graphics/drawable/Drawable$Callback;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
