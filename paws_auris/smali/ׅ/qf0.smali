.class public final Lׅ/qf0;
.super Lׅ/ox;
.source "_"


# instance fields
.field public O:Lׅ/ql;

.field public О:Lׅ/ol;


# virtual methods
.method public final A(ZZZ)Z
    .locals 3

    .line 1
    invoke-super {p0, p1, p2, p3}, Lׅ/ox;->A(ZZZ)Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-virtual {p0}, Lׅ/ox;->isRunning()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/qf0;->O:Lׅ/ql;

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/ql;->A:Landroid/animation/ObjectAnimator;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/animation/Animator;->cancel()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lׅ/ox;->B:Landroid/content/Context;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Lׅ/ox;->X:Lׅ/rs2;

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    const-string v1, "animator_duration_scale"

    .line 32
    .line 33
    const/high16 v2, 0x3f800000    # 1.0f

    .line 34
    .line 35
    invoke-static {v0, v1, v2}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    if-nez p3, :cond_1

    .line 42
    .line 43
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 44
    .line 45
    const/16 p3, 0x15

    .line 46
    .line 47
    if-gt p1, p3, :cond_2

    .line 48
    .line 49
    const/4 p1, 0x0

    .line 50
    cmpl-float p1, v0, p1

    .line 51
    .line 52
    if-lez p1, :cond_2

    .line 53
    .line 54
    :cond_1
    iget-object p1, p0, Lׅ/qf0;->O:Lׅ/ql;

    .line 55
    .line 56
    invoke-virtual {p1}, Lׅ/ql;->В()V

    .line 57
    .line 58
    .line 59
    :cond_2
    return p2
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/graphics/Rect;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_2

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->getClipBounds(Landroid/graphics/Rect;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lׅ/qf0;->О:Lׅ/ol;

    .line 33
    .line 34
    invoke-virtual {p0}, Lׅ/ox;->B()F

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-virtual {v0, p1, v1}, Lׅ/ol;->х(Landroid/graphics/Canvas;F)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lׅ/qf0;->О:Lׅ/ol;

    .line 42
    .line 43
    iget-object v3, p0, Lׅ/ox;->P:Landroid/graphics/Paint;

    .line 44
    .line 45
    invoke-virtual {v0, p1, v3}, Lׅ/ol;->А(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V

    .line 46
    .line 47
    .line 48
    const/4 v0, 0x0

    .line 49
    :goto_0
    iget-object v1, p0, Lׅ/qf0;->O:Lׅ/ql;

    .line 50
    .line 51
    iget-object v2, v1, Lׅ/pf0;->А:[I

    .line 52
    .line 53
    array-length v4, v2

    .line 54
    if-ge v0, v4, :cond_1

    .line 55
    .line 56
    move-object v4, v1

    .line 57
    iget-object v1, p0, Lׅ/qf0;->О:Lׅ/ol;

    .line 58
    .line 59
    iget-object v4, v4, Lׅ/pf0;->B:[F

    .line 60
    .line 61
    mul-int/lit8 v5, v0, 0x2

    .line 62
    .line 63
    move-object v6, v4

    .line 64
    aget v4, v6, v5

    .line 65
    .line 66
    add-int/lit8 v5, v5, 0x1

    .line 67
    .line 68
    aget v5, v6, v5

    .line 69
    .line 70
    aget v6, v2, v0

    .line 71
    .line 72
    move-object v2, p1

    .line 73
    invoke-virtual/range {v1 .. v6}, Lׅ/ol;->B(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFI)V

    .line 74
    .line 75
    .line 76
    add-int/lit8 v0, v0, 0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    move-object v2, p1

    .line 80
    invoke-virtual {v2}, Landroid/graphics/Canvas;->restore()V

    .line 81
    .line 82
    .line 83
    :cond_2
    :goto_1
    return-void
.end method

.method public final getIntrinsicHeight()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/qf0;->О:Lׅ/ol;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ol;->A()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final getIntrinsicWidth()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/qf0;->О:Lׅ/ol;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ol;->A()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
