.class public abstract Lׅ/m0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/x61;


# instance fields
.field public final A:Landroid/graphics/PointF;

.field public final B:Lׅ/r61;

.field public C:F

.field public H:Lׅ/b22;

.field public final K:F

.field public O:Lׅ/a22;

.field public P:I

.field public final X:Landroid/graphics/PointF;

.field public o:Z

.field public p:F

.field public x:F

.field public y:Landroid/view/VelocityTracker;

.field public final О:I

.field public Р:I

.field public С:J

.field public о:Lׅ/w61;

.field public р:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lׅ/r61;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/m0;->B:Lׅ/r61;

    .line 5
    .line 6
    new-instance v0, Landroid/graphics/PointF;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lׅ/m0;->A:Landroid/graphics/PointF;

    .line 12
    .line 13
    new-instance v0, Landroid/graphics/PointF;

    .line 14
    .line 15
    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lׅ/m0;->X:Landroid/graphics/PointF;

    .line 19
    .line 20
    const/4 v0, -0x1

    .line 21
    iput v0, p0, Lׅ/m0;->Р:I

    .line 22
    .line 23
    iput v0, p0, Lׅ/m0;->P:I

    .line 24
    .line 25
    const/high16 v0, 0x3f800000    # 1.0f

    .line 26
    .line 27
    iput v0, p0, Lׅ/m0;->C:F

    .line 28
    .line 29
    invoke-interface {p1}, Lׅ/r61;->х()Lׅ/qo;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iget-object v0, p1, Lׅ/qo;->B:Landroid/view/ViewConfiguration;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledMaximumFlingVelocity()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    int-to-float v0, v0

    .line 40
    iput v0, p0, Lׅ/m0;->K:F

    .line 41
    .line 42
    iget-object p1, p1, Lׅ/qo;->B:Landroid/view/ViewConfiguration;

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    iput p1, p0, Lׅ/m0;->О:I

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final A(Landroid/view/MotionEvent;Z)V
    .locals 0

    .line 1
    iput-boolean p2, p0, Lׅ/m0;->o:Z

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lׅ/m0;->х(Landroid/view/MotionEvent;)I

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/m0;->O:Lׅ/a22;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lׅ/a22;->о()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lׅ/m0;->O:Lׅ/a22;

    .line 10
    .line 11
    iget-object v1, p0, Lׅ/m0;->о:Lׅ/w61;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    check-cast v1, Lׅ/ql0;

    .line 16
    .line 17
    invoke-virtual {v1}, Lׅ/ql0;->А()V

    .line 18
    .line 19
    .line 20
    :cond_1
    iput-object v0, p0, Lׅ/m0;->о:Lׅ/w61;

    .line 21
    .line 22
    iget-object v1, p0, Lׅ/m0;->y:Landroid/view/VelocityTracker;

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/view/VelocityTracker;->recycle()V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lׅ/m0;->y:Landroid/view/VelocityTracker;

    .line 30
    .line 31
    :cond_2
    iget-object v0, p0, Lׅ/m0;->B:Lׅ/r61;

    .line 32
    .line 33
    invoke-interface {v0}, Lׅ/r61;->B()V

    .line 34
    .line 35
    .line 36
    const/4 v0, -0x1

    .line 37
    iput v0, p0, Lׅ/m0;->P:I

    .line 38
    .line 39
    iput v0, p0, Lׅ/m0;->Р:I

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    iput v0, p0, Lׅ/m0;->р:I

    .line 43
    .line 44
    return-void
.end method

.method public final K(Landroid/view/MotionEvent;)Z
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/m0;->H:Lׅ/b22;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    invoke-interface {v0}, Lׅ/b22;->N0()Z

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-eqz v2, :cond_3

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-static {v2}, Lcom/maxmpz/utils/Utils;->B(F)F

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    invoke-static {v3}, Lcom/maxmpz/utils/Utils;->B(F)F

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    invoke-static {v2}, Lkotlin/math/MathKt;->А(F)I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    invoke-static {v3}, Lkotlin/math/MathKt;->А(F)I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    instance-of v6, v0, Lׅ/u61;

    .line 37
    .line 38
    const/4 v7, 0x1

    .line 39
    if-eqz v6, :cond_0

    .line 40
    .line 41
    move-object v6, v0

    .line 42
    check-cast v6, Lׅ/u61;

    .line 43
    .line 44
    invoke-interface {v6, v4, v5}, Lׅ/u61;->O(II)Z

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    if-eqz v6, :cond_0

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    iget-object v6, p0, Lׅ/m0;->B:Lׅ/r61;

    .line 52
    .line 53
    instance-of v8, v6, Lׅ/u61;

    .line 54
    .line 55
    if-eqz v8, :cond_1

    .line 56
    .line 57
    move-object v8, v6

    .line 58
    check-cast v8, Lׅ/u61;

    .line 59
    .line 60
    invoke-interface {v8, v4, v5}, Lׅ/u61;->O(II)Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-eqz v4, :cond_1

    .line 65
    .line 66
    :goto_0
    return v7

    .line 67
    :cond_1
    iput v7, p0, Lׅ/m0;->р:I

    .line 68
    .line 69
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    iput v1, p0, Lׅ/m0;->Р:I

    .line 74
    .line 75
    iget-object v1, p0, Lׅ/m0;->A:Landroid/graphics/PointF;

    .line 76
    .line 77
    invoke-virtual {v1, v2, v3}, Landroid/graphics/PointF;->set(FF)V

    .line 78
    .line 79
    .line 80
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    iput-object v1, p0, Lׅ/m0;->y:Landroid/view/VelocityTracker;

    .line 85
    .line 86
    invoke-virtual {p0, v1, p1}, Lׅ/m0;->x(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v6}, Lׅ/r61;->c()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, p1}, Lׅ/m0;->у(Landroid/view/MotionEvent;)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    instance-of v1, v0, Lׅ/dn1;

    .line 97
    .line 98
    if-eqz v1, :cond_2

    .line 99
    .line 100
    check-cast v0, Lׅ/dn1;

    .line 101
    .line 102
    check-cast v0, Lcom/maxmpz/widget/list/PowerList;

    .line 103
    .line 104
    invoke-virtual {v0}, Lcom/maxmpz/widget/list/PowerList;->e0()V

    .line 105
    .line 106
    .line 107
    :cond_2
    return p1

    .line 108
    :cond_3
    return v1
.end method

.method public final X()V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lׅ/m0;->С:J

    .line 6
    .line 7
    return-void
.end method

.method public x(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p1, p2}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public y(Landroid/view/MotionEvent;Landroid/graphics/PointF;FF)Lׅ/a22;
    .locals 8

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 2
    .line 3
    .line 4
    move-result v1

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    iget-object v0, p0, Lׅ/m0;->B:Lׅ/r61;

    .line 18
    .line 19
    move-object v5, p2

    .line 20
    move v6, p3

    .line 21
    move v7, p4

    .line 22
    invoke-interface/range {v0 .. v7}, Lׅ/r61;->H(FFFFLandroid/graphics/PointF;FF)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    return-object v0

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    return-object p1
.end method

.method public final А(Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/m0;->H:Lׅ/b22;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    iget p1, p0, Lׅ/m0;->р:I

    .line 11
    .line 12
    if-ne p1, v2, :cond_2

    .line 13
    .line 14
    instance-of p1, v0, Lׅ/dn1;

    .line 15
    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    check-cast v0, Lׅ/dn1;

    .line 19
    .line 20
    check-cast v0, Lcom/maxmpz/widget/list/PowerList;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/maxmpz/widget/list/PowerList;->e0()V

    .line 23
    .line 24
    .line 25
    return v2

    .line 26
    :cond_0
    invoke-virtual {p0, p1}, Lׅ/m0;->х(Landroid/view/MotionEvent;)I

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eq p1, v2, :cond_1

    .line 34
    .line 35
    const/4 v1, 0x3

    .line 36
    if-eq p1, v1, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    instance-of p1, v0, Lׅ/dn1;

    .line 40
    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    check-cast v0, Lׅ/dn1;

    .line 44
    .line 45
    invoke-interface {v0}, Lׅ/dn1;->stopNestedScroll()V

    .line 46
    .line 47
    .line 48
    :cond_2
    :goto_0
    return v2
.end method

.method public final В(Landroid/view/MotionEvent;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/m0;->B:Lׅ/r61;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/fc;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto/16 :goto_4

    .line 8
    .line 9
    :cond_0
    iget-object v1, p0, Lׅ/m0;->H:Lׅ/b22;

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    goto/16 :goto_4

    .line 14
    .line 15
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getSource()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    and-int/lit8 v2, v2, 0x2

    .line 20
    .line 21
    if-eqz v2, :cond_10

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/16 v3, 0x8

    .line 28
    .line 29
    if-ne v2, v3, :cond_10

    .line 30
    .line 31
    const/16 v2, 0x9

    .line 32
    .line 33
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getAxisValue(I)F

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    const/4 v2, 0x0

    .line 38
    cmpg-float v3, p1, v2

    .line 39
    .line 40
    if-nez v3, :cond_2

    .line 41
    .line 42
    goto/16 :goto_4

    .line 43
    .line 44
    :cond_2
    invoke-interface {v0}, Lׅ/r61;->х()Lׅ/qo;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    iget v4, v3, Lׅ/qo;->А:I

    .line 49
    .line 50
    const/4 v5, 0x1

    .line 51
    const/4 v6, 0x0

    .line 52
    if-nez v4, :cond_6

    .line 53
    .line 54
    instance-of v4, v1, Landroid/view/View;

    .line 55
    .line 56
    if-eqz v4, :cond_3

    .line 57
    .line 58
    check-cast v1, Landroid/view/View;

    .line 59
    .line 60
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    goto :goto_0

    .line 65
    :cond_3
    move-object v1, v6

    .line 66
    :goto_0
    if-nez v1, :cond_4

    .line 67
    .line 68
    const/16 v1, 0x32

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_4
    new-instance v4, Landroid/util/TypedValue;

    .line 72
    .line 73
    invoke-direct {v4}, Landroid/util/TypedValue;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 77
    .line 78
    .line 79
    move-result-object v7

    .line 80
    const v8, 0x101004d

    .line 81
    .line 82
    .line 83
    invoke-virtual {v7, v8, v4, v5}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    if-eqz v7, :cond_5

    .line 88
    .line 89
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v4, v1}, Landroid/util/TypedValue;->getDimension(Landroid/util/DisplayMetrics;)F

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    const/high16 v4, 0x40000000    # 2.0f

    .line 102
    .line 103
    div-float/2addr v1, v4

    .line 104
    const/high16 v4, 0x3f000000    # 0.5f

    .line 105
    .line 106
    add-float/2addr v1, v4

    .line 107
    float-to-int v1, v1

    .line 108
    iput v1, v3, Lׅ/qo;->А:I

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 112
    .line 113
    const-string v0, "Expected theme to define listPreferredItemHeight."

    .line 114
    .line 115
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    throw p1

    .line 119
    :cond_6
    :goto_1
    iget v1, v3, Lׅ/qo;->А:I

    .line 120
    .line 121
    :goto_2
    int-to-float v1, v1

    .line 122
    mul-float p1, p1, v1

    .line 123
    .line 124
    check-cast v0, Lׅ/fc;

    .line 125
    .line 126
    iget-object v1, v0, Lׅ/fc;->K:Lׅ/en1;

    .line 127
    .line 128
    if-nez v1, :cond_7

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_7
    invoke-interface {v1}, Lׅ/b22;->v()Z

    .line 132
    .line 133
    .line 134
    move-result v3

    .line 135
    if-nez v3, :cond_8

    .line 136
    .line 137
    goto :goto_4

    .line 138
    :cond_8
    instance-of v3, v1, Lׅ/o61;

    .line 139
    .line 140
    if-eqz v3, :cond_9

    .line 141
    .line 142
    move-object v4, v1

    .line 143
    check-cast v4, Lׅ/o61;

    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_9
    move-object v4, v6

    .line 147
    :goto_3
    if-eqz v4, :cond_c

    .line 148
    .line 149
    invoke-interface {v4}, Lׅ/o61;->B()I

    .line 150
    .line 151
    .line 152
    move-result v7

    .line 153
    and-int/lit16 v8, v7, 0x1000

    .line 154
    .line 155
    if-eqz v8, :cond_c

    .line 156
    .line 157
    invoke-interface {v4}, Lׅ/o61;->х()I

    .line 158
    .line 159
    .line 160
    move-result v4

    .line 161
    if-eqz v4, :cond_a

    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_a
    and-int/lit8 v4, v7, 0x1

    .line 165
    .line 166
    if-eqz v4, :cond_b

    .line 167
    .line 168
    cmpl-float v4, p1, v2

    .line 169
    .line 170
    if-gtz v4, :cond_10

    .line 171
    .line 172
    :cond_b
    and-int/lit8 v4, v7, 0x10

    .line 173
    .line 174
    if-eqz v4, :cond_c

    .line 175
    .line 176
    cmpg-float v4, p1, v2

    .line 177
    .line 178
    if-gez v4, :cond_c

    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_c
    invoke-interface {v1, v2, p1, v5}, Lׅ/en1;->e(FFZ)Z

    .line 182
    .line 183
    .line 184
    move-result v4

    .line 185
    if-eqz v4, :cond_10

    .line 186
    .line 187
    if-eqz v3, :cond_d

    .line 188
    .line 189
    move-object v6, v1

    .line 190
    check-cast v6, Lׅ/o61;

    .line 191
    .line 192
    :cond_d
    if-eqz v6, :cond_f

    .line 193
    .line 194
    invoke-interface {v6}, Lׅ/o61;->х()I

    .line 195
    .line 196
    .line 197
    move-result v3

    .line 198
    invoke-interface {v6}, Lׅ/o61;->B()I

    .line 199
    .line 200
    .line 201
    move-result v4

    .line 202
    and-int/lit16 v6, v4, 0x1000

    .line 203
    .line 204
    if-eqz v6, :cond_f

    .line 205
    .line 206
    int-to-float v6, v3

    .line 207
    add-float/2addr p1, v6

    .line 208
    instance-of v7, v1, Lׅ/n61;

    .line 209
    .line 210
    if-eqz v7, :cond_e

    .line 211
    .line 212
    move-object v7, v1

    .line 213
    check-cast v7, Lׅ/n61;

    .line 214
    .line 215
    const/high16 v8, 0x42c80000    # 100.0f

    .line 216
    .line 217
    mul-float v6, v6, v8

    .line 218
    .line 219
    invoke-interface {v7, v3, v4, v6}, Lׅ/n61;->K(IIF)V

    .line 220
    .line 221
    .line 222
    :cond_e
    invoke-static {v0}, Lׅ/cz0;->х(Lׅ/r61;)V

    .line 223
    .line 224
    .line 225
    :cond_f
    invoke-interface {v1, v2, p1, v5}, Lׅ/en1;->j(FFZ)V

    .line 226
    .line 227
    .line 228
    :cond_10
    :goto_4
    return-void
.end method

.method public abstract К()V
.end method

.method public final Х(Lׅ/b22;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lׅ/m0;->H:Lׅ/b22;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/m0;->B:Lׅ/r61;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lׅ/r61;->Х(Lׅ/b22;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public abstract у(Landroid/view/MotionEvent;)Z
.end method

.method public final х(Landroid/view/MotionEvent;)I
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/m0;->H:Lׅ/b22;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    goto/16 :goto_d

    .line 11
    .line 12
    :cond_0
    iget-boolean v4, v0, Lׅ/m0;->o:Z

    .line 13
    .line 14
    if-eqz v4, :cond_1

    .line 15
    .line 16
    goto/16 :goto_d

    .line 17
    .line 18
    :cond_1
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getEventTime()J

    .line 19
    .line 20
    .line 21
    move-result-wide v4

    .line 22
    iput-wide v4, v0, Lׅ/m0;->С:J

    .line 23
    .line 24
    iget-object v4, v0, Lׅ/m0;->y:Landroid/view/VelocityTracker;

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    if-eqz v5, :cond_3b

    .line 31
    .line 32
    iget v6, v0, Lׅ/m0;->K:F

    .line 33
    .line 34
    const/16 v7, 0x3e8

    .line 35
    .line 36
    const/4 v10, 0x2

    .line 37
    const/4 v11, 0x3

    .line 38
    const/4 v12, -0x1

    .line 39
    const/4 v13, 0x1

    .line 40
    if-eq v5, v13, :cond_2b

    .line 41
    .line 42
    iget-object v15, v0, Lׅ/m0;->X:Landroid/graphics/PointF;

    .line 43
    .line 44
    iget-object v8, v0, Lׅ/m0;->A:Landroid/graphics/PointF;

    .line 45
    .line 46
    const v17, 0x7f7fffff    # Float.MAX_VALUE

    .line 47
    .line 48
    .line 49
    const/16 v18, 0x0

    .line 50
    .line 51
    const/high16 v14, 0x3f800000    # 1.0f

    .line 52
    .line 53
    if-eq v5, v10, :cond_12

    .line 54
    .line 55
    if-eq v5, v11, :cond_2c

    .line 56
    .line 57
    const/4 v2, 0x5

    .line 58
    if-eq v5, v2, :cond_d

    .line 59
    .line 60
    const/4 v2, 0x6

    .line 61
    if-eq v5, v2, :cond_3

    .line 62
    .line 63
    :cond_2
    :goto_0
    const/16 v19, -0x1

    .line 64
    .line 65
    goto/16 :goto_5

    .line 66
    .line 67
    :cond_3
    if-eqz v4, :cond_4

    .line 68
    .line 69
    invoke-virtual {v0, v4, v1}, Lׅ/m0;->x(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;)V

    .line 70
    .line 71
    .line 72
    :cond_4
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    iget v5, v0, Lׅ/m0;->P:I

    .line 77
    .line 78
    if-eq v5, v12, :cond_2a

    .line 79
    .line 80
    iget v5, v0, Lׅ/m0;->р:I

    .line 81
    .line 82
    if-ne v5, v11, :cond_9

    .line 83
    .line 84
    if-eqz v4, :cond_6

    .line 85
    .line 86
    invoke-virtual {v4, v7, v6}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    .line 87
    .line 88
    .line 89
    iget v5, v0, Lׅ/m0;->Р:I

    .line 90
    .line 91
    invoke-virtual {v4, v5}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    iget v6, v0, Lׅ/m0;->Р:I

    .line 96
    .line 97
    invoke-virtual {v4, v6}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    iget v7, v0, Lׅ/m0;->P:I

    .line 102
    .line 103
    invoke-virtual {v4, v7}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 104
    .line 105
    .line 106
    move-result v7

    .line 107
    iget v15, v0, Lׅ/m0;->P:I

    .line 108
    .line 109
    invoke-virtual {v4, v15}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    .line 110
    .line 111
    .line 112
    move-result v15

    .line 113
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 114
    .line 115
    .line 116
    move-result v12

    .line 117
    if-lt v12, v10, :cond_5

    .line 118
    .line 119
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getX(I)F

    .line 120
    .line 121
    .line 122
    move-result v10

    .line 123
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getY(I)F

    .line 124
    .line 125
    .line 126
    move-result v3

    .line 127
    invoke-virtual {v1, v13}, Landroid/view/MotionEvent;->getX(I)F

    .line 128
    .line 129
    .line 130
    move-result v12

    .line 131
    invoke-virtual {v1, v13}, Landroid/view/MotionEvent;->getY(I)F

    .line 132
    .line 133
    .line 134
    move-result v16

    .line 135
    sub-float/2addr v12, v10

    .line 136
    sub-float v3, v16, v3

    .line 137
    .line 138
    mul-float v10, v12, v12

    .line 139
    .line 140
    mul-float v16, v3, v3

    .line 141
    .line 142
    add-float v10, v16, v10

    .line 143
    .line 144
    float-to-double v9, v10

    .line 145
    invoke-static {v9, v10}, Ljava/lang/Math;->sqrt(D)D

    .line 146
    .line 147
    .line 148
    move-result-wide v9

    .line 149
    double-to-float v9, v9

    .line 150
    const v10, 0x3c23d70a    # 0.01f

    .line 151
    .line 152
    .line 153
    invoke-static {v7, v5, v10, v12}, Lׅ/hw1;->X(FFFF)F

    .line 154
    .line 155
    .line 156
    move-result v5

    .line 157
    invoke-static {v15, v6, v10, v3}, Lׅ/hw1;->X(FFFF)F

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    mul-float v5, v5, v5

    .line 162
    .line 163
    mul-float v3, v3, v3

    .line 164
    .line 165
    add-float/2addr v3, v5

    .line 166
    float-to-double v5, v3

    .line 167
    invoke-static {v5, v6}, Ljava/lang/Math;->sqrt(D)D

    .line 168
    .line 169
    .line 170
    move-result-wide v5

    .line 171
    double-to-float v3, v5

    .line 172
    sub-float/2addr v3, v9

    .line 173
    div-float/2addr v3, v10

    .line 174
    move/from16 v18, v3

    .line 175
    .line 176
    :cond_5
    invoke-virtual {v4}, Landroid/view/VelocityTracker;->clear()V

    .line 177
    .line 178
    .line 179
    invoke-static/range {v18 .. v18}, Lcom/maxmpz/utils/Utils;->B(F)F

    .line 180
    .line 181
    .line 182
    move-result v3

    .line 183
    goto :goto_1

    .line 184
    :cond_6
    const/4 v3, 0x0

    .line 185
    :goto_1
    iget v4, v0, Lׅ/m0;->x:F

    .line 186
    .line 187
    invoke-static {v14, v4}, Ljava/lang/Math;->max(FF)F

    .line 188
    .line 189
    .line 190
    move-result v4

    .line 191
    div-float v4, v3, v4

    .line 192
    .line 193
    invoke-static {v4}, Lcom/maxmpz/utils/Utils;->B(F)F

    .line 194
    .line 195
    .line 196
    move-result v4

    .line 197
    iget v5, v0, Lׅ/m0;->р:I

    .line 198
    .line 199
    if-ne v5, v11, :cond_7

    .line 200
    .line 201
    iget-object v5, v0, Lׅ/m0;->о:Lׅ/w61;

    .line 202
    .line 203
    if-eqz v5, :cond_7

    .line 204
    .line 205
    check-cast v5, Lׅ/ql0;

    .line 206
    .line 207
    iget-boolean v6, v5, Lׅ/ql0;->B:Z

    .line 208
    .line 209
    if-nez v6, :cond_8

    .line 210
    .line 211
    invoke-virtual {v5, v3, v4}, Lׅ/ql0;->у(FF)V

    .line 212
    .line 213
    .line 214
    :cond_7
    :goto_2
    const/4 v3, 0x4

    .line 215
    goto :goto_3

    .line 216
    :cond_8
    invoke-virtual {v5}, Lׅ/ql0;->Х()V

    .line 217
    .line 218
    .line 219
    goto :goto_2

    .line 220
    :goto_3
    iput v3, v0, Lׅ/m0;->р:I

    .line 221
    .line 222
    :cond_9
    invoke-virtual {v1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    iget v3, v0, Lׅ/m0;->Р:I

    .line 227
    .line 228
    if-ne v2, v3, :cond_a

    .line 229
    .line 230
    iget v3, v0, Lׅ/m0;->P:I

    .line 231
    .line 232
    :cond_a
    const/4 v2, -0x1

    .line 233
    if-eq v3, v2, :cond_c

    .line 234
    .line 235
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 236
    .line 237
    .line 238
    move-result v4

    .line 239
    if-eq v4, v2, :cond_b

    .line 240
    .line 241
    invoke-virtual {v1, v4}, Landroid/view/MotionEvent;->getX(I)F

    .line 242
    .line 243
    .line 244
    move-result v5

    .line 245
    invoke-static {v5}, Lcom/maxmpz/utils/Utils;->B(F)F

    .line 246
    .line 247
    .line 248
    move-result v5

    .line 249
    invoke-virtual {v1, v4}, Landroid/view/MotionEvent;->getY(I)F

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    invoke-static {v1}, Lcom/maxmpz/utils/Utils;->B(F)F

    .line 254
    .line 255
    .line 256
    move-result v1

    .line 257
    invoke-virtual {v8, v5, v1}, Landroid/graphics/PointF;->set(FF)V

    .line 258
    .line 259
    .line 260
    :cond_b
    iput v3, v0, Lׅ/m0;->Р:I

    .line 261
    .line 262
    :cond_c
    iput v2, v0, Lׅ/m0;->P:I

    .line 263
    .line 264
    return v13

    .line 265
    :cond_d
    const/4 v2, -0x1

    .line 266
    iget v3, v0, Lׅ/m0;->Р:I

    .line 267
    .line 268
    if-ne v3, v2, :cond_e

    .line 269
    .line 270
    invoke-virtual/range {p0 .. p1}, Lׅ/m0;->K(Landroid/view/MotionEvent;)Z

    .line 271
    .line 272
    .line 273
    :cond_e
    iget v2, v0, Lׅ/m0;->р:I

    .line 274
    .line 275
    if-nez v2, :cond_f

    .line 276
    .line 277
    goto/16 :goto_0

    .line 278
    .line 279
    :cond_f
    if-eqz v4, :cond_10

    .line 280
    .line 281
    invoke-virtual {v0, v4, v1}, Lׅ/m0;->x(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;)V

    .line 282
    .line 283
    .line 284
    :cond_10
    iget v2, v0, Lׅ/m0;->P:I

    .line 285
    .line 286
    const/4 v3, -0x1

    .line 287
    if-ne v2, v3, :cond_2

    .line 288
    .line 289
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    invoke-virtual {v1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 294
    .line 295
    .line 296
    move-result v3

    .line 297
    invoke-virtual {v1, v2}, Landroid/view/MotionEvent;->getX(I)F

    .line 298
    .line 299
    .line 300
    move-result v4

    .line 301
    invoke-virtual {v1, v2}, Landroid/view/MotionEvent;->getY(I)F

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 306
    .line 307
    .line 308
    move-result v2

    .line 309
    cmpg-float v2, v2, v17

    .line 310
    .line 311
    if-gtz v2, :cond_2

    .line 312
    .line 313
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 314
    .line 315
    .line 316
    move-result v2

    .line 317
    cmpg-float v2, v2, v17

    .line 318
    .line 319
    if-gtz v2, :cond_2

    .line 320
    .line 321
    invoke-virtual {v15, v4, v1}, Landroid/graphics/PointF;->set(FF)V

    .line 322
    .line 323
    .line 324
    iget v1, v15, Landroid/graphics/PointF;->x:F

    .line 325
    .line 326
    iget v2, v8, Landroid/graphics/PointF;->x:F

    .line 327
    .line 328
    sub-float/2addr v1, v2

    .line 329
    iget v2, v15, Landroid/graphics/PointF;->y:F

    .line 330
    .line 331
    iget v4, v8, Landroid/graphics/PointF;->y:F

    .line 332
    .line 333
    sub-float/2addr v2, v4

    .line 334
    mul-float v1, v1, v1

    .line 335
    .line 336
    mul-float v2, v2, v2

    .line 337
    .line 338
    add-float/2addr v2, v1

    .line 339
    float-to-double v1, v2

    .line 340
    invoke-static {v1, v2}, Ljava/lang/Math;->sqrt(D)D

    .line 341
    .line 342
    .line 343
    move-result-wide v1

    .line 344
    double-to-float v1, v1

    .line 345
    iput v3, v0, Lׅ/m0;->P:I

    .line 346
    .line 347
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 348
    .line 349
    .line 350
    move-result v2

    .line 351
    cmpg-float v2, v2, v17

    .line 352
    .line 353
    if-gtz v2, :cond_11

    .line 354
    .line 355
    goto :goto_4

    .line 356
    :cond_11
    const/high16 v1, 0x3f800000    # 1.0f

    .line 357
    .line 358
    :goto_4
    invoke-static {v14, v1}, Ljava/lang/Math;->max(FF)F

    .line 359
    .line 360
    .line 361
    move-result v1

    .line 362
    iput v1, v0, Lׅ/m0;->x:F

    .line 363
    .line 364
    const/16 v19, -0x1

    .line 365
    .line 366
    :goto_5
    return v19

    .line 367
    :cond_12
    iget v5, v0, Lׅ/m0;->р:I

    .line 368
    .line 369
    const/4 v6, 0x4

    .line 370
    if-ne v5, v6, :cond_13

    .line 371
    .line 372
    goto/16 :goto_c

    .line 373
    .line 374
    :cond_13
    if-nez v5, :cond_14

    .line 375
    .line 376
    invoke-interface {v2}, Lׅ/b22;->N0()Z

    .line 377
    .line 378
    .line 379
    move-result v5

    .line 380
    if-eqz v5, :cond_14

    .line 381
    .line 382
    invoke-virtual/range {p0 .. p1}, Lׅ/m0;->K(Landroid/view/MotionEvent;)Z

    .line 383
    .line 384
    .line 385
    :cond_14
    iget v5, v0, Lׅ/m0;->р:I

    .line 386
    .line 387
    if-nez v5, :cond_15

    .line 388
    .line 389
    goto/16 :goto_d

    .line 390
    .line 391
    :cond_15
    iget v5, v0, Lׅ/m0;->Р:I

    .line 392
    .line 393
    invoke-virtual {v1, v5}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 394
    .line 395
    .line 396
    move-result v5

    .line 397
    const/4 v6, -0x1

    .line 398
    if-ne v5, v6, :cond_16

    .line 399
    .line 400
    goto/16 :goto_c

    .line 401
    .line 402
    :cond_16
    if-eqz v4, :cond_17

    .line 403
    .line 404
    invoke-virtual {v0, v4, v1}, Lׅ/m0;->x(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;)V

    .line 405
    .line 406
    .line 407
    :cond_17
    invoke-virtual {v1, v5}, Landroid/view/MotionEvent;->getX(I)F

    .line 408
    .line 409
    .line 410
    move-result v4

    .line 411
    invoke-virtual {v1, v5}, Landroid/view/MotionEvent;->getY(I)F

    .line 412
    .line 413
    .line 414
    move-result v5

    .line 415
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 416
    .line 417
    .line 418
    move-result v6

    .line 419
    cmpg-float v6, v6, v17

    .line 420
    .line 421
    if-gtz v6, :cond_2a

    .line 422
    .line 423
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 424
    .line 425
    .line 426
    move-result v6

    .line 427
    cmpg-float v6, v6, v17

    .line 428
    .line 429
    if-gtz v6, :cond_2a

    .line 430
    .line 431
    iget v6, v0, Lׅ/m0;->P:I

    .line 432
    .line 433
    iget v7, v0, Lׅ/m0;->О:I

    .line 434
    .line 435
    const/4 v9, -0x1

    .line 436
    if-eq v6, v9, :cond_1d

    .line 437
    .line 438
    invoke-virtual {v1, v6}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 439
    .line 440
    .line 441
    move-result v6

    .line 442
    if-eq v6, v9, :cond_29

    .line 443
    .line 444
    invoke-virtual {v1, v6}, Landroid/view/MotionEvent;->getX(I)F

    .line 445
    .line 446
    .line 447
    move-result v9

    .line 448
    invoke-virtual {v1, v6}, Landroid/view/MotionEvent;->getY(I)F

    .line 449
    .line 450
    .line 451
    move-result v1

    .line 452
    invoke-static {v9}, Ljava/lang/Math;->abs(F)F

    .line 453
    .line 454
    .line 455
    move-result v6

    .line 456
    cmpg-float v6, v6, v17

    .line 457
    .line 458
    if-gtz v6, :cond_2a

    .line 459
    .line 460
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 461
    .line 462
    .line 463
    move-result v6

    .line 464
    cmpg-float v6, v6, v17

    .line 465
    .line 466
    if-gtz v6, :cond_2a

    .line 467
    .line 468
    invoke-virtual {v8, v4, v5}, Landroid/graphics/PointF;->set(FF)V

    .line 469
    .line 470
    .line 471
    invoke-virtual {v15, v9, v1}, Landroid/graphics/PointF;->set(FF)V

    .line 472
    .line 473
    .line 474
    sub-float/2addr v9, v4

    .line 475
    sub-float/2addr v1, v5

    .line 476
    mul-float v4, v9, v9

    .line 477
    .line 478
    mul-float v5, v1, v1

    .line 479
    .line 480
    add-float/2addr v5, v4

    .line 481
    float-to-double v4, v5

    .line 482
    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    .line 483
    .line 484
    .line 485
    move-result-wide v4

    .line 486
    double-to-float v4, v4

    .line 487
    iget v5, v0, Lׅ/m0;->x:F

    .line 488
    .line 489
    invoke-static {v14, v5}, Ljava/lang/Math;->max(FF)F

    .line 490
    .line 491
    .line 492
    move-result v5

    .line 493
    iget v6, v0, Lׅ/m0;->р:I

    .line 494
    .line 495
    if-ne v6, v11, :cond_19

    .line 496
    .line 497
    mul-float v2, v9, v18

    .line 498
    .line 499
    mul-float v6, v1, v14

    .line 500
    .line 501
    add-float/2addr v6, v2

    .line 502
    mul-float v1, v1, v18

    .line 503
    .line 504
    mul-float v9, v9, v14

    .line 505
    .line 506
    sub-float/2addr v1, v9

    .line 507
    float-to-double v1, v1

    .line 508
    float-to-double v6, v6

    .line 509
    invoke-static {v1, v2, v6, v7}, Ljava/lang/Math;->atan2(DD)D

    .line 510
    .line 511
    .line 512
    div-float/2addr v4, v5

    .line 513
    iget v1, v0, Lׅ/m0;->p:F

    .line 514
    .line 515
    sub-float/2addr v1, v4

    .line 516
    iput v4, v0, Lׅ/m0;->p:F

    .line 517
    .line 518
    iget v2, v0, Lׅ/m0;->р:I

    .line 519
    .line 520
    if-ne v2, v11, :cond_29

    .line 521
    .line 522
    iget-object v2, v0, Lׅ/m0;->о:Lׅ/w61;

    .line 523
    .line 524
    if-eqz v2, :cond_29

    .line 525
    .line 526
    neg-float v1, v1

    .line 527
    iget v5, v0, Lׅ/m0;->C:F

    .line 528
    .line 529
    mul-float v1, v1, v5

    .line 530
    .line 531
    sub-float/2addr v14, v4

    .line 532
    check-cast v2, Lׅ/ql0;

    .line 533
    .line 534
    iget-boolean v4, v2, Lׅ/ql0;->B:Z

    .line 535
    .line 536
    if-nez v4, :cond_18

    .line 537
    .line 538
    invoke-virtual {v2, v1}, Lׅ/ql0;->О(F)V

    .line 539
    .line 540
    .line 541
    goto/16 :goto_b

    .line 542
    .line 543
    :cond_18
    invoke-virtual {v2, v1, v14}, Lׅ/ql0;->p(FF)V

    .line 544
    .line 545
    .line 546
    goto/16 :goto_b

    .line 547
    .line 548
    :cond_19
    instance-of v6, v2, Lׅ/v61;

    .line 549
    .line 550
    if-eqz v6, :cond_29

    .line 551
    .line 552
    invoke-interface {v2}, Lׅ/b22;->v()Z

    .line 553
    .line 554
    .line 555
    move-result v6

    .line 556
    if-eqz v6, :cond_29

    .line 557
    .line 558
    sub-float v5, v4, v5

    .line 559
    .line 560
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 561
    .line 562
    .line 563
    move-result v6

    .line 564
    int-to-float v7, v7

    .line 565
    cmpl-float v6, v6, v7

    .line 566
    .line 567
    if-ltz v6, :cond_29

    .line 568
    .line 569
    cmpl-float v5, v5, v18

    .line 570
    .line 571
    if-lez v5, :cond_1a

    .line 572
    .line 573
    const/4 v5, 0x1

    .line 574
    goto :goto_6

    .line 575
    :cond_1a
    const/4 v5, 0x0

    .line 576
    :goto_6
    check-cast v2, Lׅ/v61;

    .line 577
    .line 578
    const-class v6, Lׅ/w61;

    .line 579
    .line 580
    check-cast v2, Lcom/maxmpz/widget/list/PowerList;

    .line 581
    .line 582
    invoke-virtual {v2, v6, v5}, Lcom/maxmpz/widget/list/PowerList;->d0(Ljava/lang/Class;Z)Lׅ/ql0;

    .line 583
    .line 584
    .line 585
    move-result-object v2

    .line 586
    if-eqz v2, :cond_29

    .line 587
    .line 588
    mul-float v5, v9, v18

    .line 589
    .line 590
    mul-float v6, v1, v14

    .line 591
    .line 592
    add-float/2addr v6, v5

    .line 593
    mul-float v1, v1, v18

    .line 594
    .line 595
    mul-float v9, v9, v14

    .line 596
    .line 597
    sub-float/2addr v1, v9

    .line 598
    float-to-double v7, v1

    .line 599
    float-to-double v5, v6

    .line 600
    invoke-static {v7, v8, v5, v6}, Ljava/lang/Math;->atan2(DD)D

    .line 601
    .line 602
    .line 603
    invoke-static {v14, v4}, Ljava/lang/Math;->max(FF)F

    .line 604
    .line 605
    .line 606
    move-result v1

    .line 607
    iput v1, v0, Lׅ/m0;->x:F

    .line 608
    .line 609
    iput v14, v0, Lׅ/m0;->p:F

    .line 610
    .line 611
    iput v11, v0, Lׅ/m0;->р:I

    .line 612
    .line 613
    instance-of v1, v2, Lׅ/w61;

    .line 614
    .line 615
    if-eqz v1, :cond_1b

    .line 616
    .line 617
    move-object v8, v2

    .line 618
    check-cast v8, Lׅ/w61;

    .line 619
    .line 620
    goto :goto_7

    .line 621
    :cond_1b
    const/4 v8, 0x0

    .line 622
    :goto_7
    iget-object v1, v0, Lׅ/m0;->о:Lׅ/w61;

    .line 623
    .line 624
    if-eq v8, v1, :cond_29

    .line 625
    .line 626
    if-eqz v1, :cond_1c

    .line 627
    .line 628
    check-cast v1, Lׅ/ql0;

    .line 629
    .line 630
    invoke-virtual {v1}, Lׅ/ql0;->А()V

    .line 631
    .line 632
    .line 633
    :cond_1c
    iput-object v8, v0, Lׅ/m0;->о:Lׅ/w61;

    .line 634
    .line 635
    goto/16 :goto_b

    .line 636
    .line 637
    :cond_1d
    iget v6, v0, Lׅ/m0;->р:I

    .line 638
    .line 639
    if-ne v6, v10, :cond_1f

    .line 640
    .line 641
    iget-object v2, v0, Lׅ/m0;->O:Lׅ/a22;

    .line 642
    .line 643
    if-eqz v2, :cond_1e

    .line 644
    .line 645
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawX()F

    .line 646
    .line 647
    .line 648
    move-result v17

    .line 649
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawY()F

    .line 650
    .line 651
    .line 652
    move-result v18

    .line 653
    move-object/from16 v16, v2

    .line 654
    .line 655
    move/from16 v19, v4

    .line 656
    .line 657
    move/from16 v20, v5

    .line 658
    .line 659
    move-object/from16 v21, v8

    .line 660
    .line 661
    invoke-interface/range {v16 .. v21}, Lׅ/a22;->p(FFFFLandroid/graphics/PointF;)V

    .line 662
    .line 663
    .line 664
    move-object/from16 v6, v21

    .line 665
    .line 666
    goto :goto_8

    .line 667
    :cond_1e
    move-object v6, v8

    .line 668
    :goto_8
    invoke-virtual {v6, v4, v5}, Landroid/graphics/PointF;->set(FF)V

    .line 669
    .line 670
    .line 671
    goto/16 :goto_b

    .line 672
    .line 673
    :cond_1f
    move-object v6, v8

    .line 674
    iget v8, v6, Landroid/graphics/PointF;->x:F

    .line 675
    .line 676
    sub-float v8, v4, v8

    .line 677
    .line 678
    iget v9, v6, Landroid/graphics/PointF;->y:F

    .line 679
    .line 680
    sub-float v9, v5, v9

    .line 681
    .line 682
    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    .line 683
    .line 684
    .line 685
    move-result v11

    .line 686
    invoke-static {v9}, Ljava/lang/Math;->abs(F)F

    .line 687
    .line 688
    .line 689
    move-result v12

    .line 690
    int-to-float v7, v7

    .line 691
    cmpl-float v14, v11, v7

    .line 692
    .line 693
    if-gez v14, :cond_20

    .line 694
    .line 695
    cmpl-float v14, v12, v7

    .line 696
    .line 697
    if-ltz v14, :cond_29

    .line 698
    .line 699
    :cond_20
    invoke-interface {v2}, Lׅ/b22;->v()Z

    .line 700
    .line 701
    .line 702
    move-result v14

    .line 703
    if-eqz v14, :cond_29

    .line 704
    .line 705
    cmpl-float v11, v11, v12

    .line 706
    .line 707
    if-lez v11, :cond_21

    .line 708
    .line 709
    instance-of v11, v2, Lׅ/u61;

    .line 710
    .line 711
    if-eqz v11, :cond_21

    .line 712
    .line 713
    check-cast v2, Lׅ/u61;

    .line 714
    .line 715
    iget v11, v6, Landroid/graphics/PointF;->x:F

    .line 716
    .line 717
    invoke-static {v11}, Lkotlin/math/MathKt;->А(F)I

    .line 718
    .line 719
    .line 720
    move-result v11

    .line 721
    iget v12, v6, Landroid/graphics/PointF;->y:F

    .line 722
    .line 723
    invoke-static {v12}, Lkotlin/math/MathKt;->А(F)I

    .line 724
    .line 725
    .line 726
    move-result v12

    .line 727
    invoke-interface {v2, v11, v12}, Lׅ/u61;->y(II)Z

    .line 728
    .line 729
    .line 730
    move-result v2

    .line 731
    if-eqz v2, :cond_21

    .line 732
    .line 733
    goto :goto_c

    .line 734
    :cond_21
    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    .line 735
    .line 736
    .line 737
    move-result v2

    .line 738
    cmpl-float v2, v2, v7

    .line 739
    .line 740
    if-ltz v2, :cond_23

    .line 741
    .line 742
    cmpl-float v2, v8, v18

    .line 743
    .line 744
    if-lez v2, :cond_22

    .line 745
    .line 746
    iget v2, v6, Landroid/graphics/PointF;->x:F

    .line 747
    .line 748
    add-float/2addr v2, v7

    .line 749
    iput v2, v6, Landroid/graphics/PointF;->x:F

    .line 750
    .line 751
    goto :goto_9

    .line 752
    :cond_22
    iget v2, v6, Landroid/graphics/PointF;->x:F

    .line 753
    .line 754
    sub-float/2addr v2, v7

    .line 755
    iput v2, v6, Landroid/graphics/PointF;->x:F

    .line 756
    .line 757
    :cond_23
    :goto_9
    invoke-static {v9}, Ljava/lang/Math;->abs(F)F

    .line 758
    .line 759
    .line 760
    move-result v2

    .line 761
    cmpl-float v2, v2, v7

    .line 762
    .line 763
    if-ltz v2, :cond_25

    .line 764
    .line 765
    cmpl-float v2, v9, v18

    .line 766
    .line 767
    if-lez v2, :cond_24

    .line 768
    .line 769
    iget v2, v6, Landroid/graphics/PointF;->y:F

    .line 770
    .line 771
    add-float/2addr v2, v7

    .line 772
    iput v2, v6, Landroid/graphics/PointF;->y:F

    .line 773
    .line 774
    goto :goto_a

    .line 775
    :cond_24
    iget v2, v6, Landroid/graphics/PointF;->y:F

    .line 776
    .line 777
    sub-float/2addr v2, v7

    .line 778
    iput v2, v6, Landroid/graphics/PointF;->y:F

    .line 779
    .line 780
    :cond_25
    :goto_a
    invoke-virtual {v0, v1, v6, v8, v9}, Lׅ/m0;->y(Landroid/view/MotionEvent;Landroid/graphics/PointF;FF)Lׅ/a22;

    .line 781
    .line 782
    .line 783
    move-result-object v1

    .line 784
    iget-object v2, v0, Lׅ/m0;->O:Lׅ/a22;

    .line 785
    .line 786
    if-eq v1, v2, :cond_27

    .line 787
    .line 788
    if-eqz v2, :cond_26

    .line 789
    .line 790
    invoke-interface {v2}, Lׅ/a22;->о()V

    .line 791
    .line 792
    .line 793
    :cond_26
    iput-object v1, v0, Lׅ/m0;->O:Lׅ/a22;

    .line 794
    .line 795
    :cond_27
    iget-object v1, v0, Lׅ/m0;->O:Lׅ/a22;

    .line 796
    .line 797
    if-eqz v1, :cond_28

    .line 798
    .line 799
    iput v10, v0, Lׅ/m0;->р:I

    .line 800
    .line 801
    goto :goto_b

    .line 802
    :cond_28
    invoke-virtual {v6, v4, v5}, Landroid/graphics/PointF;->set(FF)V

    .line 803
    .line 804
    .line 805
    :cond_29
    :goto_b
    iget v1, v0, Lׅ/m0;->р:I

    .line 806
    .line 807
    if-eq v1, v13, :cond_2d

    .line 808
    .line 809
    :cond_2a
    :goto_c
    return v13

    .line 810
    :cond_2b
    const/16 v18, 0x0

    .line 811
    .line 812
    :cond_2c
    iget v8, v0, Lׅ/m0;->р:I

    .line 813
    .line 814
    if-nez v8, :cond_2e

    .line 815
    .line 816
    :cond_2d
    :goto_d
    return v3

    .line 817
    :cond_2e
    instance-of v8, v2, Lׅ/dn1;

    .line 818
    .line 819
    if-eqz v8, :cond_2f

    .line 820
    .line 821
    check-cast v2, Lׅ/dn1;

    .line 822
    .line 823
    invoke-interface {v2}, Lׅ/dn1;->stopNestedScroll()V

    .line 824
    .line 825
    .line 826
    :cond_2f
    iget v2, v0, Lׅ/m0;->р:I

    .line 827
    .line 828
    const/4 v8, 0x4

    .line 829
    if-eq v2, v8, :cond_31

    .line 830
    .line 831
    if-eqz v4, :cond_31

    .line 832
    .line 833
    if-ne v5, v11, :cond_30

    .line 834
    .line 835
    invoke-virtual {v4}, Landroid/view/VelocityTracker;->clear()V

    .line 836
    .line 837
    .line 838
    goto :goto_e

    .line 839
    :cond_30
    invoke-virtual {v0, v4, v1}, Lׅ/m0;->x(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;)V

    .line 840
    .line 841
    .line 842
    :goto_e
    invoke-virtual {v4, v7, v6}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    .line 843
    .line 844
    .line 845
    :cond_31
    if-ne v5, v11, :cond_34

    .line 846
    .line 847
    iget v1, v0, Lׅ/m0;->р:I

    .line 848
    .line 849
    if-ne v1, v10, :cond_32

    .line 850
    .line 851
    iget-object v1, v0, Lׅ/m0;->O:Lׅ/a22;

    .line 852
    .line 853
    if-eqz v1, :cond_38

    .line 854
    .line 855
    const/4 v2, 0x0

    .line 856
    invoke-interface {v1, v2, v2}, Lׅ/a22;->K(FF)V

    .line 857
    .line 858
    .line 859
    goto :goto_10

    .line 860
    :cond_32
    const/4 v2, 0x0

    .line 861
    if-ne v1, v11, :cond_38

    .line 862
    .line 863
    if-ne v1, v11, :cond_38

    .line 864
    .line 865
    iget-object v1, v0, Lׅ/m0;->о:Lׅ/w61;

    .line 866
    .line 867
    if-eqz v1, :cond_38

    .line 868
    .line 869
    check-cast v1, Lׅ/ql0;

    .line 870
    .line 871
    iget-boolean v5, v1, Lׅ/ql0;->B:Z

    .line 872
    .line 873
    if-nez v5, :cond_33

    .line 874
    .line 875
    invoke-virtual {v1, v2, v2}, Lׅ/ql0;->у(FF)V

    .line 876
    .line 877
    .line 878
    goto :goto_10

    .line 879
    :cond_33
    invoke-virtual {v1}, Lׅ/ql0;->Х()V

    .line 880
    .line 881
    .line 882
    goto :goto_10

    .line 883
    :cond_34
    iget v1, v0, Lׅ/m0;->р:I

    .line 884
    .line 885
    if-ne v1, v10, :cond_36

    .line 886
    .line 887
    iget-object v1, v0, Lׅ/m0;->O:Lׅ/a22;

    .line 888
    .line 889
    if-eqz v1, :cond_38

    .line 890
    .line 891
    if-eqz v4, :cond_35

    .line 892
    .line 893
    iget v2, v0, Lׅ/m0;->Р:I

    .line 894
    .line 895
    invoke-virtual {v4, v2}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 896
    .line 897
    .line 898
    move-result v14

    .line 899
    iget v2, v0, Lׅ/m0;->Р:I

    .line 900
    .line 901
    invoke-virtual {v4, v2}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    .line 902
    .line 903
    .line 904
    move-result v2

    .line 905
    goto :goto_f

    .line 906
    :cond_35
    const/4 v2, 0x0

    .line 907
    const/4 v14, 0x0

    .line 908
    :goto_f
    invoke-interface {v1, v14, v2}, Lׅ/a22;->K(FF)V

    .line 909
    .line 910
    .line 911
    const/4 v1, 0x0

    .line 912
    iput-object v1, v0, Lׅ/m0;->O:Lׅ/a22;

    .line 913
    .line 914
    goto :goto_10

    .line 915
    :cond_36
    if-ne v1, v11, :cond_38

    .line 916
    .line 917
    if-ne v1, v11, :cond_38

    .line 918
    .line 919
    iget-object v1, v0, Lׅ/m0;->о:Lׅ/w61;

    .line 920
    .line 921
    if-eqz v1, :cond_38

    .line 922
    .line 923
    check-cast v1, Lׅ/ql0;

    .line 924
    .line 925
    iget-boolean v2, v1, Lׅ/ql0;->B:Z

    .line 926
    .line 927
    if-nez v2, :cond_37

    .line 928
    .line 929
    const/4 v2, 0x0

    .line 930
    invoke-virtual {v1, v2, v2}, Lׅ/ql0;->у(FF)V

    .line 931
    .line 932
    .line 933
    goto :goto_10

    .line 934
    :cond_37
    invoke-virtual {v1}, Lׅ/ql0;->Х()V

    .line 935
    .line 936
    .line 937
    :cond_38
    :goto_10
    invoke-virtual {v0}, Lׅ/m0;->К()V

    .line 938
    .line 939
    .line 940
    iget v1, v0, Lׅ/m0;->р:I

    .line 941
    .line 942
    if-ne v1, v13, :cond_39

    .line 943
    .line 944
    const/4 v13, 0x0

    .line 945
    :cond_39
    if-eqz v4, :cond_3a

    .line 946
    .line 947
    invoke-virtual {v4}, Landroid/view/VelocityTracker;->recycle()V

    .line 948
    .line 949
    .line 950
    :cond_3a
    const/4 v1, 0x0

    .line 951
    iput-object v1, v0, Lׅ/m0;->y:Landroid/view/VelocityTracker;

    .line 952
    .line 953
    const/4 v2, -0x1

    .line 954
    iput v2, v0, Lׅ/m0;->P:I

    .line 955
    .line 956
    iput v2, v0, Lׅ/m0;->Р:I

    .line 957
    .line 958
    iput v3, v0, Lׅ/m0;->р:I

    .line 959
    .line 960
    return v13

    .line 961
    :cond_3b
    invoke-virtual/range {p0 .. p1}, Lׅ/m0;->K(Landroid/view/MotionEvent;)Z

    .line 962
    .line 963
    .line 964
    move-result v1

    .line 965
    return v1
.end method
