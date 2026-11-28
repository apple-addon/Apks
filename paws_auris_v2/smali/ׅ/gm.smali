.class public final Lׅ/gm;
.super Lׅ/m0;
.source "_"


# instance fields
.field public final c:Ljava/lang/Object;

.field public final с:Landroid/view/View;


# direct methods
.method public constructor <init>(Lׅ/b22;Landroid/view/View;Lׅ/fm;)V
    .locals 0

    .line 1
    invoke-direct {p0, p3}, Lׅ/m0;-><init>(Lׅ/r61;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/gm;->c:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/gm;->с:Landroid/view/View;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lׅ/m0;->Х(Lׅ/b22;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final H(Landroid/view/MotionEvent;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    if-eq v0, v2, :cond_0

    .line 12
    .line 13
    const/4 v2, 0x3

    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    sub-float/2addr v2, v3

    .line 26
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    sub-float/2addr v3, v4

    .line 35
    sget-object v4, Lׅ/kx1;->х:[I

    .line 36
    .line 37
    iget-object v5, p0, Lׅ/gm;->с:Landroid/view/View;

    .line 38
    .line 39
    invoke-virtual {v5, v4}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 40
    .line 41
    .line 42
    const/4 v5, 0x0

    .line 43
    aget v5, v4, v5

    .line 44
    .line 45
    int-to-float v5, v5

    .line 46
    sub-float/2addr v2, v5

    .line 47
    aget v4, v4, v1

    .line 48
    .line 49
    int-to-float v4, v4

    .line 50
    sub-float/2addr v3, v4

    .line 51
    invoke-virtual {p1, v2, v3}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 52
    .line 53
    .line 54
    if-ne v0, v1, :cond_1

    .line 55
    .line 56
    iget-object v0, p0, Lׅ/m0;->B:Lׅ/r61;

    .line 57
    .line 58
    check-cast v0, Lׅ/fm;

    .line 59
    .line 60
    iget v0, v0, Lׅ/fm;->Р:I

    .line 61
    .line 62
    if-nez v0, :cond_1

    .line 63
    .line 64
    iget-object v0, p0, Lׅ/gm;->c:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v0, Lׅ/cm;

    .line 67
    .line 68
    invoke-interface {v0, v1, v1}, Lׅ/cm;->d(ZZ)V

    .line 69
    .line 70
    .line 71
    :cond_1
    invoke-virtual {p0, p1}, Lׅ/m0;->х(Landroid/view/MotionEvent;)I

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final x(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-float/2addr v0, v1

    .line 10
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    sub-float/2addr v1, v2

    .line 19
    invoke-virtual {p2, v0, v1}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p2}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 23
    .line 24
    .line 25
    neg-float p1, v0

    .line 26
    neg-float v0, v1

    .line 27
    invoke-virtual {p2, p1, v0}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final К()V
    .locals 0

    .line 1
    return-void
.end method

.method public final Н()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/m0;->B:Lׅ/r61;

    .line 2
    .line 3
    check-cast v0, Lׅ/fm;

    .line 4
    .line 5
    iget v0, v0, Lׅ/fm;->Р:I

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/gm;->c:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, Lׅ/cm;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-interface {v0, v1, v1}, Lׅ/cm;->d(ZZ)V

    .line 15
    .line 16
    .line 17
    return v1

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0
.end method

.method public final у(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method
