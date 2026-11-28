.class public final Lׅ/m22;
.super Lׅ/j0;
.source "_"


# instance fields
.field public a:Lׅ/kw0;

.field public b:Lׅ/l22;

.field public c:I

.field public d:Z

.field public e:Lׅ/ip1;

.field public final с:Lׅ/hc;


# direct methods
.method public constructor <init>(Lׅ/hc;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lׅ/j0;-><init>(Lׅ/w71;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lׅ/m22;->d:Z

    .line 6
    .line 7
    iput-object p1, p0, Lׅ/m22;->с:Lׅ/hc;

    .line 8
    .line 9
    const/high16 p1, 0x3fa00000    # 1.25f

    .line 10
    .line 11
    iput p1, p0, Lׅ/j0;->C:F

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final y(Landroid/view/MotionEvent;Landroid/graphics/PointF;FF)Lׅ/n22;
    .locals 11

    .line 1
    iget v0, p0, Lׅ/m22;->c:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    iget-object p2, p0, Lׅ/m22;->e:Lׅ/ip1;

    .line 7
    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    new-instance p2, Lׅ/ip1;

    .line 11
    .line 12
    const/4 p3, 0x7

    .line 13
    invoke-direct {p2, p3, p0}, Lׅ/ip1;-><init>(ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Lׅ/m22;->e:Lׅ/ip1;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 28
    .line 29
    .line 30
    return-object p2

    .line 31
    :cond_1
    invoke-super {p0, p1, p2, p3, p4}, Lׅ/j0;->y(Landroid/view/MotionEvent;Landroid/graphics/PointF;FF)Lׅ/n22;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_3

    .line 36
    .line 37
    iget v1, p0, Lׅ/m22;->c:I

    .line 38
    .line 39
    if-nez v1, :cond_3

    .line 40
    .line 41
    iget-boolean v1, p0, Lׅ/m22;->d:Z

    .line 42
    .line 43
    if-eqz v1, :cond_3

    .line 44
    .line 45
    iget-object v1, p0, Lׅ/j0;->H:Lׅ/o22;

    .line 46
    .line 47
    instance-of v2, v1, Lׅ/a81;

    .line 48
    .line 49
    if-eqz v2, :cond_3

    .line 50
    .line 51
    iget-object v2, p0, Lׅ/m22;->b:Lׅ/l22;

    .line 52
    .line 53
    if-nez v2, :cond_2

    .line 54
    .line 55
    new-instance v2, Lׅ/l22;

    .line 56
    .line 57
    const-string v3, "null cannot be cast to non-null type com.auris.widget.base.PowerTouchHandler.TouchInteractivityHandlerView"

    .line 58
    .line 59
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    check-cast v1, Lׅ/a81;

    .line 63
    .line 64
    invoke-direct {v2, v1}, Lׅ/l22;-><init>(Lׅ/a81;)V

    .line 65
    .line 66
    .line 67
    iput-object v2, p0, Lׅ/m22;->b:Lׅ/l22;

    .line 68
    .line 69
    :cond_2
    move-object v3, v2

    .line 70
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    move-object v8, p2

    .line 87
    move v9, p3

    .line 88
    move v10, p4

    .line 89
    invoke-virtual/range {v3 .. v10}, Lׅ/l22;->О(FFFFLandroid/graphics/PointF;FF)Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-eqz p1, :cond_3

    .line 94
    .line 95
    const/4 p1, 0x1

    .line 96
    iput p1, p0, Lׅ/m22;->c:I

    .line 97
    .line 98
    return-object v3

    .line 99
    :cond_3
    return-object v0
.end method

.method public final К()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/m22;->c:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/m22;->a:Lׅ/kw0;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {v0, v1}, Lׅ/kw0;->x(Z)V

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lׅ/m22;->a:Lׅ/kw0;

    .line 16
    .line 17
    :cond_1
    iget-object v0, p0, Lׅ/j0;->B:Lׅ/w71;

    .line 18
    .line 19
    move-object v1, v0

    .line 20
    check-cast v1, Lׅ/hc;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-virtual {v1, v2}, Lׅ/hc;->h(Z)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    invoke-static {v0}, Lׅ/su0;->Х(Lׅ/w71;)V

    .line 30
    .line 31
    .line 32
    :cond_2
    iput v2, p0, Lׅ/m22;->c:I

    .line 33
    .line 34
    return-void
.end method

.method public final у(Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lׅ/m22;->с:Lׅ/hc;

    .line 3
    .line 4
    if-eqz v1, :cond_1

    .line 5
    .line 6
    iget-object v2, p0, Lׅ/j0;->H:Lׅ/o22;

    .line 7
    .line 8
    check-cast v2, Lׅ/qo1;

    .line 9
    .line 10
    iget-object v3, p0, Lׅ/j0;->B:Lׅ/w71;

    .line 11
    .line 12
    check-cast v3, Lׅ/hc;

    .line 13
    .line 14
    const/4 v4, 0x1

    .line 15
    invoke-virtual {v3, v4}, Lׅ/hc;->h(Z)Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-interface {v2, p1}, Lׅ/qo1;->Н(Landroid/view/MotionEvent;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-interface {v2}, Lׅ/qo1;->cancelLongPress()V

    .line 30
    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    :cond_0
    invoke-virtual {v1}, Lׅ/hc;->x()V

    .line 34
    .line 35
    .line 36
    :cond_1
    return v0
.end method
