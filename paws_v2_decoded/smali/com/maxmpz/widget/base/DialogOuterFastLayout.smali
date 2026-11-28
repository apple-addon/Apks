.class public Lcom/maxmpz/widget/base/DialogOuterFastLayout;
.super Lcom/maxmpz/widget/base/FastLayout;
.source "_"

# interfaces
.implements Lׅ/va2;


# instance fields
.field public t:Lcom/maxmpz/widget/base/DialogBehavior;

.field public u:Landroid/view/WindowInsets;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final T()Landroid/view/WindowInsets;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/DialogOuterFastLayout;->u:Landroid/view/WindowInsets;

    .line 2
    .line 3
    return-object v0
.end method

.method public final V(Landroid/view/WindowInsets;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/widget/base/DialogOuterFastLayout;->u:Landroid/view/WindowInsets;

    .line 2
    .line 3
    return-void
.end method

.method public final onNestedPreScroll(Landroid/view/View;II[I)V
    .locals 10

    .line 1
    iget-object p2, p0, Lcom/maxmpz/widget/base/DialogOuterFastLayout;->t:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 2
    .line 3
    if-eqz p2, :cond_3

    .line 4
    .line 5
    iget-object v0, p2, Lcom/maxmpz/widget/base/DialogBehavior;->о:Lׅ/em;

    .line 6
    .line 7
    iget-boolean v0, v0, Lׅ/em;->A:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p2, Lcom/maxmpz/widget/base/DialogBehavior;->p:Lׅ/gm;

    .line 13
    .line 14
    iget-object v1, p2, Lcom/maxmpz/widget/base/DialogBehavior;->C:Landroid/graphics/PointF;

    .line 15
    .line 16
    iget-object v2, p2, Lcom/maxmpz/widget/base/DialogBehavior;->O:Lׅ/mm1;

    .line 17
    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    if-eqz v2, :cond_3

    .line 21
    .line 22
    if-eqz v1, :cond_3

    .line 23
    .line 24
    check-cast v2, Lׅ/rm1;

    .line 25
    .line 26
    iget v2, v2, Lׅ/rm1;->A:F

    .line 27
    .line 28
    const v3, 0x3ccccccd    # 0.025f

    .line 29
    .line 30
    .line 31
    cmpl-float v3, v2, v3

    .line 32
    .line 33
    if-lez v3, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/view/View;->getScrollY()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-gez p1, :cond_2

    .line 40
    .line 41
    :cond_1
    const p1, -0x43333333    # -0.025f

    .line 42
    .line 43
    .line 44
    cmpg-float p1, v2, p1

    .line 45
    .line 46
    if-gez p1, :cond_3

    .line 47
    .line 48
    :cond_2
    iget p1, v1, Landroid/graphics/PointF;->y:F

    .line 49
    .line 50
    int-to-float v2, p3

    .line 51
    sub-float/2addr p1, v2

    .line 52
    iput p1, v1, Landroid/graphics/PointF;->y:F

    .line 53
    .line 54
    iget-wide v2, p2, Lcom/maxmpz/widget/base/DialogBehavior;->С:J

    .line 55
    .line 56
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 57
    .line 58
    .line 59
    move-result-wide v4

    .line 60
    iget v8, v1, Landroid/graphics/PointF;->y:F

    .line 61
    .line 62
    const/4 v9, 0x0

    .line 63
    const/4 v6, 0x2

    .line 64
    const/4 v7, 0x0

    .line 65
    invoke-static/range {v2 .. v9}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {v0, p1}, Lׅ/m0;->х(Landroid/view/MotionEvent;)I

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    .line 73
    .line 74
    .line 75
    const/4 p1, 0x1

    .line 76
    aput p3, p4, p1

    .line 77
    .line 78
    :cond_3
    :goto_0
    return-void
.end method

.method public final onNestedScroll(Landroid/view/View;IIII)V
    .locals 8

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/base/DialogOuterFastLayout;->t:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    iget-object p2, p1, Lcom/maxmpz/widget/base/DialogBehavior;->о:Lׅ/em;

    .line 6
    .line 7
    iget-boolean p2, p2, Lׅ/em;->A:Z

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p2, p1, Lcom/maxmpz/widget/base/DialogBehavior;->p:Lׅ/gm;

    .line 13
    .line 14
    if-eqz p2, :cond_1

    .line 15
    .line 16
    iget-object p3, p1, Lcom/maxmpz/widget/base/DialogBehavior;->C:Landroid/graphics/PointF;

    .line 17
    .line 18
    if-eqz p5, :cond_1

    .line 19
    .line 20
    if-eqz p3, :cond_1

    .line 21
    .line 22
    iget p4, p3, Landroid/graphics/PointF;->y:F

    .line 23
    .line 24
    int-to-float p5, p5

    .line 25
    sub-float/2addr p4, p5

    .line 26
    iput p4, p3, Landroid/graphics/PointF;->y:F

    .line 27
    .line 28
    iget-wide v0, p1, Lcom/maxmpz/widget/base/DialogBehavior;->С:J

    .line 29
    .line 30
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 31
    .line 32
    .line 33
    move-result-wide v2

    .line 34
    iget v6, p3, Landroid/graphics/PointF;->y:F

    .line 35
    .line 36
    const/4 v7, 0x0

    .line 37
    const/4 v4, 0x2

    .line 38
    const/4 v5, 0x0

    .line 39
    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p2, p1}, Lׅ/m0;->х(Landroid/view/MotionEvent;)I

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    .line 47
    .line 48
    .line 49
    :cond_1
    :goto_0
    return-void
.end method

.method public final onStartNestedScroll(Landroid/view/View;Landroid/view/View;I)Z
    .locals 12

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p3, :cond_4

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p3

    .line 10
    invoke-static {p3}, Lcom/maxmpz/widget/base/DialogBehavior;->K(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    iput-object p3, p0, Lcom/maxmpz/widget/base/DialogOuterFastLayout;->t:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 15
    .line 16
    if-eqz p3, :cond_4

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    iput-boolean v1, p3, Lcom/maxmpz/widget/base/DialogBehavior;->c:Z

    .line 20
    .line 21
    iget-object v2, p3, Lcom/maxmpz/widget/base/DialogBehavior;->о:Lׅ/em;

    .line 22
    .line 23
    iget-boolean v2, v2, Lׅ/em;->A:Z

    .line 24
    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    iget-object v2, p3, Lcom/maxmpz/widget/base/DialogBehavior;->C:Landroid/graphics/PointF;

    .line 29
    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    new-instance v2, Landroid/graphics/PointF;

    .line 33
    .line 34
    invoke-direct {v2}, Landroid/graphics/PointF;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v2, p3, Lcom/maxmpz/widget/base/DialogBehavior;->C:Landroid/graphics/PointF;

    .line 38
    .line 39
    :cond_1
    iget-object v3, p3, Lcom/maxmpz/widget/base/DialogBehavior;->p:Lׅ/gm;

    .line 40
    .line 41
    if-eqz v3, :cond_3

    .line 42
    .line 43
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 44
    .line 45
    .line 46
    move-result-wide v4

    .line 47
    iput-wide v4, p3, Lcom/maxmpz/widget/base/DialogBehavior;->С:J

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    div-int/lit8 p1, p1, 0x2

    .line 54
    .line 55
    instance-of v4, p2, Landroid/widget/ScrollView;

    .line 56
    .line 57
    if-eqz v4, :cond_2

    .line 58
    .line 59
    check-cast p2, Landroid/widget/ScrollView;

    .line 60
    .line 61
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    if-lez v4, :cond_2

    .line 66
    .line 67
    invoke-virtual {p2, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredHeight()I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    if-gt v4, p2, :cond_2

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    const/4 v0, 0x1

    .line 83
    :goto_0
    iput-boolean v0, p3, Lcom/maxmpz/widget/base/DialogBehavior;->с:Z

    .line 84
    .line 85
    const/high16 p2, 0x40000000    # 2.0f

    .line 86
    .line 87
    int-to-float p1, p1

    .line 88
    invoke-virtual {v2, p2, p1}, Landroid/graphics/PointF;->set(FF)V

    .line 89
    .line 90
    .line 91
    iget-wide v4, p3, Lcom/maxmpz/widget/base/DialogBehavior;->С:J

    .line 92
    .line 93
    const/4 v10, 0x0

    .line 94
    const/4 v11, 0x0

    .line 95
    const/4 v8, 0x0

    .line 96
    const/4 v9, 0x0

    .line 97
    move-wide v6, v4

    .line 98
    invoke-static/range {v4 .. v11}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {v3, p1}, Lׅ/m0;->х(Landroid/view/MotionEvent;)I

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    .line 106
    .line 107
    .line 108
    :cond_3
    :goto_1
    return v1

    .line 109
    :cond_4
    return v0
.end method

.method public final onStopNestedScroll(Landroid/view/View;)V
    .locals 13

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onStopNestedScroll(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/maxmpz/widget/base/DialogOuterFastLayout;->t:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 5
    .line 6
    if-eqz p1, :cond_3

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p1, Lcom/maxmpz/widget/base/DialogBehavior;->c:Z

    .line 10
    .line 11
    iget-object v1, p1, Lcom/maxmpz/widget/base/DialogBehavior;->о:Lׅ/em;

    .line 12
    .line 13
    iget-boolean v2, v1, Lׅ/em;->A:Z

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v2, p1, Lcom/maxmpz/widget/base/DialogBehavior;->p:Lׅ/gm;

    .line 19
    .line 20
    iget-object v3, p1, Lcom/maxmpz/widget/base/DialogBehavior;->О:Lׅ/fm;

    .line 21
    .line 22
    iget-object v4, p1, Lcom/maxmpz/widget/base/DialogBehavior;->C:Landroid/graphics/PointF;

    .line 23
    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    if-eqz v3, :cond_2

    .line 27
    .line 28
    if-eqz v4, :cond_2

    .line 29
    .line 30
    iget-wide v5, p1, Lcom/maxmpz/widget/base/DialogBehavior;->С:J

    .line 31
    .line 32
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 33
    .line 34
    .line 35
    move-result-wide v7

    .line 36
    iget v11, v4, Landroid/graphics/PointF;->y:F

    .line 37
    .line 38
    const/4 v12, 0x0

    .line 39
    const/4 v9, 0x1

    .line 40
    const/4 v10, 0x0

    .line 41
    invoke-static/range {v5 .. v12}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    iget-boolean p1, p1, Lcom/maxmpz/widget/base/DialogBehavior;->с:Z

    .line 46
    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    iget-boolean p1, v1, Lׅ/em;->x:Z

    .line 50
    .line 51
    if-nez p1, :cond_1

    .line 52
    .line 53
    const/4 p1, 0x1

    .line 54
    iput-boolean p1, v3, Lׅ/fm;->О:Z

    .line 55
    .line 56
    :cond_1
    invoke-virtual {v2, v4}, Lׅ/m0;->х(Landroid/view/MotionEvent;)I

    .line 57
    .line 58
    .line 59
    iput-boolean v0, v3, Lׅ/fm;->О:Z

    .line 60
    .line 61
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 62
    iput-object p1, p0, Lcom/maxmpz/widget/base/DialogOuterFastLayout;->t:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 63
    .line 64
    :cond_3
    return-void
.end method
