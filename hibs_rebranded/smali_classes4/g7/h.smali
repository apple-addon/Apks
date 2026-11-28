.class public Lg7/h;
.super Lg7/d;
.source "SourceFile"


# static fields
.field public static final o:I = 0x0

.field public static final p:I = 0x1


# instance fields
.field public k:F

.field public l:F

.field public final m:I

.field public n:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lg7/h;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 3
    invoke-direct {p0}, Lg7/d;-><init>()V

    .line 4
    iput p1, p0, Lg7/h;->m:I

    if-eqz p1, :cond_1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "You cannot pass in directions other than horizontal or vertical"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    return-void
.end method

.method public static synthetic r(Lg7/h;FLandroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lg7/h;->u(FLandroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic s(Lg7/h;FLandroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lg7/h;->v(FLandroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 7
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_c

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eq v0, v2, :cond_3

    .line 11
    .line 12
    const/4 v4, 0x2

    .line 13
    if-eq v0, v4, :cond_0

    .line 14
    .line 15
    const/4 v4, 0x3

    .line 16
    if-eq v0, v4, :cond_3

    .line 17
    .line 18
    goto/16 :goto_4

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawX()F

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-virtual {p0}, Lg7/d;->h()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    int-to-float v0, v0

    .line 29
    sub-float/2addr p1, v0

    .line 30
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-virtual {p0}, Lg7/d;->g()I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    int-to-float v4, v4

    .line 39
    sub-float/2addr v0, v4

    .line 40
    iget v4, p0, Lg7/h;->k:F

    .line 41
    .line 42
    sub-float/2addr p1, v4

    .line 43
    iget v4, p0, Lg7/h;->l:F

    .line 44
    .line 45
    sub-float/2addr v0, v4

    .line 46
    cmpg-float v4, p1, v3

    .line 47
    .line 48
    if-gez v4, :cond_1

    .line 49
    .line 50
    const/4 p1, 0x0

    .line 51
    :cond_1
    cmpg-float v4, v0, v3

    .line 52
    .line 53
    if-gez v4, :cond_2

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    move v3, v0

    .line 57
    :goto_0
    invoke-virtual {p0, p1, v3}, Lg7/d;->p(FF)V

    .line 58
    .line 59
    .line 60
    iget-boolean p1, p0, Lg7/h;->n:Z

    .line 61
    .line 62
    if-nez p1, :cond_d

    .line 63
    .line 64
    iget p1, p0, Lg7/h;->k:F

    .line 65
    .line 66
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    iget v3, p0, Lg7/h;->l:F

    .line 71
    .line 72
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    invoke-virtual {p0, p1, v0, v3, p2}, Lg7/d;->j(FFFF)Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-eqz p1, :cond_d

    .line 81
    .line 82
    iput-boolean v2, p0, Lg7/h;->n:Z

    .line 83
    .line 84
    goto/16 :goto_4

    .line 85
    .line 86
    :cond_3
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawX()F

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    invoke-virtual {p0}, Lg7/d;->h()I

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    int-to-float v4, v4

    .line 95
    sub-float/2addr v0, v4

    .line 96
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    invoke-virtual {p0}, Lg7/d;->g()I

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    int-to-float v4, v4

    .line 105
    sub-float/2addr p2, v4

    .line 106
    iget v4, p0, Lg7/h;->m:I

    .line 107
    .line 108
    const/high16 v5, 0x40000000    # 2.0f

    .line 109
    .line 110
    if-eqz v4, :cond_8

    .line 111
    .line 112
    if-eq v4, v2, :cond_4

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_4
    iget v2, p0, Lg7/h;->k:F

    .line 116
    .line 117
    sub-float/2addr v0, v2

    .line 118
    iget v2, p0, Lg7/h;->l:F

    .line 119
    .line 120
    sub-float v2, p2, v2

    .line 121
    .line 122
    cmpg-float v4, v2, v3

    .line 123
    .line 124
    if-gez v4, :cond_5

    .line 125
    .line 126
    const/4 v2, 0x0

    .line 127
    :cond_5
    invoke-virtual {p0}, Lg7/d;->f()I

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    int-to-float v6, v4

    .line 132
    div-float/2addr v6, v5

    .line 133
    cmpg-float p2, p2, v6

    .line 134
    .line 135
    if-gez p2, :cond_6

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_6
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    sub-int/2addr v4, p1

    .line 143
    int-to-float p1, v4

    .line 144
    cmpg-float p2, p1, v3

    .line 145
    .line 146
    if-gez p2, :cond_7

    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_7
    move v3, p1

    .line 150
    :goto_1
    invoke-virtual {p0, v0, v2, v3}, Lg7/h;->y(FFF)V

    .line 151
    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_8
    iget v2, p0, Lg7/h;->k:F

    .line 155
    .line 156
    sub-float v2, v0, v2

    .line 157
    .line 158
    cmpg-float v4, v2, v3

    .line 159
    .line 160
    if-gez v4, :cond_9

    .line 161
    .line 162
    const/4 v2, 0x0

    .line 163
    :cond_9
    invoke-virtual {p0}, Lg7/d;->i()I

    .line 164
    .line 165
    .line 166
    move-result v4

    .line 167
    int-to-float v6, v4

    .line 168
    div-float/2addr v6, v5

    .line 169
    cmpg-float v0, v0, v6

    .line 170
    .line 171
    if-gez v0, :cond_a

    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_a
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    sub-int/2addr v4, p1

    .line 179
    int-to-float p1, v4

    .line 180
    cmpg-float v0, p1, v3

    .line 181
    .line 182
    if-gez v0, :cond_b

    .line 183
    .line 184
    goto :goto_2

    .line 185
    :cond_b
    move v3, p1

    .line 186
    :goto_2
    iget p1, p0, Lg7/h;->l:F

    .line 187
    .line 188
    sub-float/2addr p2, p1

    .line 189
    invoke-virtual {p0, v2, v3, p2}, Lg7/h;->w(FFF)V

    .line 190
    .line 191
    .line 192
    :goto_3
    :try_start_0
    iget-boolean p1, p0, Lg7/h;->n:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 193
    .line 194
    iput-boolean v1, p0, Lg7/h;->n:Z

    .line 195
    .line 196
    return p1

    .line 197
    :catchall_0
    move-exception p1

    .line 198
    iput-boolean v1, p0, Lg7/h;->n:Z

    .line 199
    .line 200
    throw p1

    .line 201
    :cond_c
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 202
    .line 203
    .line 204
    move-result p1

    .line 205
    iput p1, p0, Lg7/h;->k:F

    .line 206
    .line 207
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 208
    .line 209
    .line 210
    move-result p1

    .line 211
    iput p1, p0, Lg7/h;->l:F

    .line 212
    .line 213
    iput-boolean v1, p0, Lg7/h;->n:Z

    .line 214
    .line 215
    :cond_d
    :goto_4
    return v1
.end method

.method public t(FF)J
    .locals 3

    .line 1
    sub-float/2addr p2, p1

    .line 2
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    const/high16 p2, 0x40000000    # 2.0f

    .line 7
    .line 8
    div-float/2addr p1, p2

    .line 9
    float-to-long p1, p1

    .line 10
    const-wide/16 v0, 0x320

    .line 11
    .line 12
    cmp-long v2, p1, v0

    .line 13
    .line 14
    if-lez v2, :cond_0

    .line 15
    .line 16
    move-wide p1, v0

    .line 17
    :cond_0
    return-wide p1
.end method

.method public final synthetic u(FLandroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    check-cast p2, Ljava/lang/Float;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    invoke-virtual {p0, p2, p1}, Lg7/d;->p(FF)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic v(FLandroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    check-cast p2, Ljava/lang/Float;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    invoke-virtual {p0, p1, p2}, Lg7/d;->p(FF)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public w(FFF)V
    .locals 6

    .line 1
    invoke-virtual {p0, p1, p2}, Lg7/h;->t(FF)J

    .line 2
    .line 3
    .line 4
    move-result-wide v4

    .line 5
    move-object v0, p0

    .line 6
    move v1, p1

    .line 7
    move v2, p2

    .line 8
    move v3, p3

    .line 9
    invoke-virtual/range {v0 .. v5}, Lg7/h;->x(FFFJ)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public x(FFFJ)V
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [F

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    aput p1, v0, v1

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    aput p2, v0, p1

    .line 9
    .line 10
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1, p4, p5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 15
    .line 16
    .line 17
    new-instance p2, Lg7/f;

    .line 18
    .line 19
    invoke-direct {p2, p0, p3}, Lg7/f;-><init>(Lg7/h;F)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public y(FFF)V
    .locals 6

    .line 1
    invoke-virtual {p0, p2, p3}, Lg7/h;->t(FF)J

    .line 2
    .line 3
    .line 4
    move-result-wide v4

    .line 5
    move-object v0, p0

    .line 6
    move v1, p1

    .line 7
    move v2, p2

    .line 8
    move v3, p3

    .line 9
    invoke-virtual/range {v0 .. v5}, Lg7/h;->z(FFFJ)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public z(FFFJ)V
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [F

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    aput p2, v0, v1

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    aput p3, v0, p2

    .line 9
    .line 10
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p2, p4, p5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 15
    .line 16
    .line 17
    new-instance p3, Lg7/g;

    .line 18
    .line 19
    invoke-direct {p3, p0, p1}, Lg7/g;-><init>(Lg7/h;F)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->start()V

    .line 26
    .line 27
    .line 28
    return-void
.end method
