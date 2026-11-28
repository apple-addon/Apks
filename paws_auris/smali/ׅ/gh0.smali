.class public final Lׅ/gh0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Z

.field public B:F

.field public А:J

.field public В:F

.field public х:Z


# virtual methods
.method public final B(FFFZ)V
    .locals 2

    .line 1
    iput p1, p0, Lׅ/gh0;->B:F

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    cmpl-float v1, p3, v0

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    div-float v0, p1, p3

    .line 14
    .line 15
    :goto_0
    invoke-static {p2, v0}, Ljava/lang/Math;->max(FF)F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iput p1, p0, Lׅ/gh0;->В:F

    .line 20
    .line 21
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 22
    .line 23
    .line 24
    move-result-wide p1

    .line 25
    iput-wide p1, p0, Lׅ/gh0;->А:J

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    iput-boolean p1, p0, Lׅ/gh0;->A:Z

    .line 29
    .line 30
    iput-boolean p4, p0, Lׅ/gh0;->х:Z

    .line 31
    .line 32
    return-void
.end method

.method public final В()F
    .locals 4

    .line 1
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lׅ/gh0;->А:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    long-to-float v0, v0

    .line 9
    const/high16 v1, 0x447a0000    # 1000.0f

    .line 10
    .line 11
    div-float/2addr v0, v1

    .line 12
    iget v1, p0, Lׅ/gh0;->В:F

    .line 13
    .line 14
    div-float/2addr v0, v1

    .line 15
    const/high16 v1, 0x3f800000    # 1.0f

    .line 16
    .line 17
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    sub-float v0, v1, v0

    .line 22
    .line 23
    mul-float v2, v0, v0

    .line 24
    .line 25
    mul-float v2, v2, v0

    .line 26
    .line 27
    sub-float v0, v1, v2

    .line 28
    .line 29
    cmpl-float v2, v0, v1

    .line 30
    .line 31
    if-ltz v2, :cond_0

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    iput-boolean v0, p0, Lׅ/gh0;->A:Z

    .line 35
    .line 36
    const/high16 v0, 0x3f800000    # 1.0f

    .line 37
    .line 38
    :cond_0
    iget-boolean v2, p0, Lׅ/gh0;->х:Z

    .line 39
    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    sub-float v0, v1, v0

    .line 43
    .line 44
    :cond_1
    iget v1, p0, Lׅ/gh0;->B:F

    .line 45
    .line 46
    mul-float v1, v1, v0

    .line 47
    .line 48
    return v1
.end method
