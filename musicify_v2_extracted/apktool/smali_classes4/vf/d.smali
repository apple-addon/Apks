.class public final Lvf/d;
.super Lvf/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Lvf/c;",
        ">",
        "Lvf/g;"
    }
.end annotation


# static fields
.field public static final Q:Lvf/d$a;


# instance fields
.field public final H:LQ2/d;

.field public final L:Lvf/h$a;

.field public M:Z

.field public final x:Lvf/k;

.field public final y:LQ2/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lvf/d$a;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, Lde/f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lvf/d;->Q:Lvf/d$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lvf/c;Lvf/k;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1, p2}, Lvf/g;-><init>(Landroid/content/Context;Lvf/c;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lvf/d;->M:Z

    .line 6
    .line 7
    iput-object p3, p0, Lvf/d;->x:Lvf/k;

    .line 8
    .line 9
    new-instance p1, Lvf/h$a;

    .line 10
    .line 11
    invoke-direct {p1}, Lvf/h$a;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lvf/d;->L:Lvf/h$a;

    .line 15
    .line 16
    new-instance p1, LQ2/e;

    .line 17
    .line 18
    invoke-direct {p1}, LQ2/e;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lvf/d;->y:LQ2/e;

    .line 22
    .line 23
    const/high16 p2, 0x3f800000    # 1.0f

    .line 24
    .line 25
    invoke-virtual {p1, p2}, LQ2/e;->a(F)V

    .line 26
    .line 27
    .line 28
    const/high16 p3, 0x42480000    # 50.0f

    .line 29
    .line 30
    invoke-virtual {p1, p3}, LQ2/e;->b(F)V

    .line 31
    .line 32
    .line 33
    new-instance p3, LQ2/d;

    .line 34
    .line 35
    sget-object v0, Lvf/d;->Q:Lvf/d$a;

    .line 36
    .line 37
    invoke-direct {p3, v0, p0}, LQ2/d;-><init>(Lde/f;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iput-object p3, p0, Lvf/d;->H:LQ2/d;

    .line 41
    .line 42
    iput-object p1, p3, LQ2/d;->s:LQ2/e;

    .line 43
    .line 44
    iget p1, p0, Lvf/g;->h:F

    .line 45
    .line 46
    cmpl-float p1, p1, p2

    .line 47
    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    iput p2, p0, Lvf/g;->h:F

    .line 51
    .line 52
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 53
    .line 54
    .line 55
    :cond_0
    return-void
.end method


# virtual methods
.method public final d(ZZZ)Z
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lvf/g;->d(ZZZ)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object p2, p0, Lvf/g;->c:Lvf/a;

    .line 6
    .line 7
    iget-object p3, p0, Lvf/g;->a:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {p3}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    const-string p2, "animator_duration_scale"

    .line 17
    .line 18
    const/high16 v0, 0x3f800000    # 1.0f

    .line 19
    .line 20
    invoke-static {p3, p2, v0}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    const/4 p3, 0x0

    .line 25
    cmpl-float p3, p2, p3

    .line 26
    .line 27
    if-nez p3, :cond_0

    .line 28
    .line 29
    const/4 p2, 0x1

    .line 30
    iput-boolean p2, p0, Lvf/d;->M:Z

    .line 31
    .line 32
    return p1

    .line 33
    :cond_0
    const/4 p3, 0x0

    .line 34
    iput-boolean p3, p0, Lvf/d;->M:Z

    .line 35
    .line 36
    const/high16 p3, 0x42480000    # 50.0f

    .line 37
    .line 38
    div-float/2addr p3, p2

    .line 39
    iget-object p0, p0, Lvf/d;->y:LQ2/e;

    .line 40
    .line 41
    invoke-virtual {p0, p3}, LQ2/e;->b(F)V

    .line 42
    .line 43
    .line 44
    return p1
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 14

    .line 1
    new-instance v1, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v2}, Landroid/graphics/Rect;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_8

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_8

    .line 21
    .line 22
    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->getClipBounds(Landroid/graphics/Rect;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    goto/16 :goto_8

    .line 29
    .line 30
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 31
    .line 32
    .line 33
    iget-object v3, p0, Lvf/d;->x:Lvf/k;

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {p0}, Lvf/g;->b()F

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    iget-object v1, p0, Lvf/g;->d:Landroid/animation/ObjectAnimator;

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    const/4 v9, 0x1

    .line 47
    if-eqz v1, :cond_2

    .line 48
    .line 49
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-nez v1, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    move v7, v9

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    :goto_0
    move v7, v2

    .line 59
    :goto_1
    iget-object v1, p0, Lvf/g;->e:Landroid/animation/ObjectAnimator;

    .line 60
    .line 61
    if-eqz v1, :cond_4

    .line 62
    .line 63
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_3

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_3
    move v8, v9

    .line 71
    :goto_2
    move-object v4, p1

    .line 72
    goto :goto_4

    .line 73
    :cond_4
    :goto_3
    move v8, v2

    .line 74
    goto :goto_2

    .line 75
    :goto_4
    invoke-virtual/range {v3 .. v8}, Lvf/h;->a(Landroid/graphics/Canvas;Landroid/graphics/Rect;FZZ)V

    .line 76
    .line 77
    .line 78
    iget-object v5, p0, Lvf/g;->j:Landroid/graphics/Paint;

    .line 79
    .line 80
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 81
    .line 82
    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v5, v9}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 86
    .line 87
    .line 88
    iget-object v11, p0, Lvf/g;->b:Lvf/c;

    .line 89
    .line 90
    iget-object v3, v11, Lvf/c;->c:[I

    .line 91
    .line 92
    aget v3, v3, v2

    .line 93
    .line 94
    iget-object v12, p0, Lvf/d;->L:Lvf/h$a;

    .line 95
    .line 96
    iput v3, v12, Lvf/h$a;->c:I

    .line 97
    .line 98
    iget v3, v11, Lvf/c;->g:I

    .line 99
    .line 100
    const/4 v13, 0x0

    .line 101
    if-lez v3, :cond_6

    .line 102
    .line 103
    iget-object v4, p0, Lvf/d;->x:Lvf/k;

    .line 104
    .line 105
    if-eqz v4, :cond_5

    .line 106
    .line 107
    :goto_5
    move v10, v3

    .line 108
    goto :goto_6

    .line 109
    :cond_5
    int-to-float v3, v3

    .line 110
    iget v4, v12, Lvf/h$a;->b:F

    .line 111
    .line 112
    const v6, 0x3c23d70a    # 0.01f

    .line 113
    .line 114
    .line 115
    invoke-static {v4, v13, v6}, LBd/c;->e(FFF)F

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    mul-float/2addr v4, v3

    .line 120
    div-float/2addr v4, v6

    .line 121
    float-to-int v3, v4

    .line 122
    goto :goto_5

    .line 123
    :goto_6
    iget-object v3, p0, Lvf/d;->x:Lvf/k;

    .line 124
    .line 125
    iget v6, v12, Lvf/h$a;->b:F

    .line 126
    .line 127
    iget v8, v11, Lvf/c;->d:I

    .line 128
    .line 129
    iget v9, p0, Lvf/g;->k:I

    .line 130
    .line 131
    const/high16 v7, 0x3f800000    # 1.0f

    .line 132
    .line 133
    move-object v4, p1

    .line 134
    invoke-virtual/range {v3 .. v10}, Lvf/k;->d(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 135
    .line 136
    .line 137
    goto :goto_7

    .line 138
    :cond_6
    iget-object v3, p0, Lvf/d;->x:Lvf/k;

    .line 139
    .line 140
    iget v8, v11, Lvf/c;->d:I

    .line 141
    .line 142
    iget v9, p0, Lvf/g;->k:I

    .line 143
    .line 144
    const/4 v6, 0x0

    .line 145
    const/high16 v7, 0x3f800000    # 1.0f

    .line 146
    .line 147
    const/4 v10, 0x0

    .line 148
    move-object v4, p1

    .line 149
    invoke-virtual/range {v3 .. v10}, Lvf/k;->d(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 150
    .line 151
    .line 152
    :goto_7
    iget-object v3, p0, Lvf/d;->x:Lvf/k;

    .line 153
    .line 154
    iget v4, p0, Lvf/g;->k:I

    .line 155
    .line 156
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    .line 158
    .line 159
    iget v6, v12, Lvf/h$a;->c:I

    .line 160
    .line 161
    invoke-static {v6, v4}, LF2/a;->d(II)I

    .line 162
    .line 163
    .line 164
    move-result v8

    .line 165
    iget v6, v12, Lvf/h$a;->a:F

    .line 166
    .line 167
    iget v7, v12, Lvf/h$a;->b:F

    .line 168
    .line 169
    iget v9, v12, Lvf/h$a;->d:I

    .line 170
    .line 171
    move v10, v9

    .line 172
    move-object v4, p1

    .line 173
    invoke-virtual/range {v3 .. v10}, Lvf/k;->b(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 174
    .line 175
    .line 176
    iget-object v3, p0, Lvf/d;->x:Lvf/k;

    .line 177
    .line 178
    iget-object v4, v11, Lvf/c;->c:[I

    .line 179
    .line 180
    aget v2, v4, v2

    .line 181
    .line 182
    iget v0, p0, Lvf/g;->k:I

    .line 183
    .line 184
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 185
    .line 186
    .line 187
    invoke-static {v2, v0}, LF2/a;->d(II)I

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    iget-object v2, v3, Lvf/h;->a:Lvf/c;

    .line 192
    .line 193
    check-cast v2, Lvf/q;

    .line 194
    .line 195
    iget v4, v2, Lvf/q;->k:I

    .line 196
    .line 197
    if-lez v4, :cond_7

    .line 198
    .line 199
    if-eqz v0, :cond_7

    .line 200
    .line 201
    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 205
    .line 206
    .line 207
    new-instance v6, Landroid/graphics/PointF;

    .line 208
    .line 209
    iget v0, v3, Lvf/k;->b:F

    .line 210
    .line 211
    const/high16 v1, 0x40000000    # 2.0f

    .line 212
    .line 213
    div-float/2addr v0, v1

    .line 214
    iget v4, v3, Lvf/k;->c:F

    .line 215
    .line 216
    div-float/2addr v4, v1

    .line 217
    sub-float/2addr v0, v4

    .line 218
    invoke-direct {v6, v0, v13}, Landroid/graphics/PointF;-><init>(FF)V

    .line 219
    .line 220
    .line 221
    iget v0, v2, Lvf/q;->k:I

    .line 222
    .line 223
    int-to-float v8, v0

    .line 224
    const/4 v7, 0x0

    .line 225
    move v9, v8

    .line 226
    move-object v4, p1

    .line 227
    invoke-virtual/range {v3 .. v9}, Lvf/k;->c(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/PointF;Landroid/graphics/PointF;FF)V

    .line 228
    .line 229
    .line 230
    :cond_7
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 231
    .line 232
    .line 233
    :cond_8
    :goto_8
    return-void
.end method

.method public final getIntrinsicHeight()I
    .locals 0

    .line 1
    iget-object p0, p0, Lvf/d;->x:Lvf/k;

    .line 2
    .line 3
    iget-object p0, p0, Lvf/h;->a:Lvf/c;

    .line 4
    .line 5
    check-cast p0, Lvf/q;

    .line 6
    .line 7
    iget p0, p0, Lvf/c;->a:I

    .line 8
    .line 9
    return p0
.end method

.method public final getIntrinsicWidth()I
    .locals 0

    .line 1
    iget-object p0, p0, Lvf/d;->x:Lvf/k;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 p0, -0x1

    .line 7
    return p0
.end method

.method public final jumpToCurrentState()V
    .locals 2

    .line 1
    iget-object v0, p0, Lvf/d;->H:LQ2/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LQ2/d;->e()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLevel()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    int-to-float v0, v0

    .line 11
    const v1, 0x461c4000    # 10000.0f

    .line 12
    .line 13
    .line 14
    div-float/2addr v0, v1

    .line 15
    iget-object v1, p0, Lvf/d;->L:Lvf/h$a;

    .line 16
    .line 17
    iput v0, v1, Lvf/h$a;->b:F

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final onLevelChange(I)Z
    .locals 5

    .line 1
    iget-boolean v0, p0, Lvf/d;->M:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, p0, Lvf/d;->L:Lvf/h$a;

    .line 5
    .line 6
    const v3, 0x461c4000    # 10000.0f

    .line 7
    .line 8
    .line 9
    iget-object v4, p0, Lvf/d;->H:LQ2/d;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v4}, LQ2/d;->e()V

    .line 14
    .line 15
    .line 16
    int-to-float p1, p1

    .line 17
    div-float/2addr p1, v3

    .line 18
    iput p1, v2, Lvf/h$a;->b:F

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget p0, v2, Lvf/h$a;->b:F

    .line 25
    .line 26
    mul-float/2addr p0, v3

    .line 27
    iput p0, v4, LQ2/b;->b:F

    .line 28
    .line 29
    iput-boolean v1, v4, LQ2/b;->c:Z

    .line 30
    .line 31
    int-to-float p0, p1

    .line 32
    iget-boolean p1, v4, LQ2/b;->f:Z

    .line 33
    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    iput p0, v4, LQ2/d;->t:F

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget-object p1, v4, LQ2/d;->s:LQ2/e;

    .line 40
    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    new-instance p1, LQ2/e;

    .line 44
    .line 45
    invoke-direct {p1, p0}, LQ2/e;-><init>(F)V

    .line 46
    .line 47
    .line 48
    iput-object p1, v4, LQ2/d;->s:LQ2/e;

    .line 49
    .line 50
    :cond_2
    iget-object p1, v4, LQ2/d;->s:LQ2/e;

    .line 51
    .line 52
    float-to-double v2, p0

    .line 53
    iput-wide v2, p1, LQ2/e;->i:D

    .line 54
    .line 55
    invoke-virtual {v4}, LQ2/d;->f()V

    .line 56
    .line 57
    .line 58
    :goto_0
    return v1
.end method
