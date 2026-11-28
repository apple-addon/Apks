.class public final Lׅ/og0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/kg0;


# instance fields
.field public A:F

.field public B:F

.field public X:F

.field public x:J

.field public y:Z

.field public А:F

.field public В:F

.field public final Х:Landroid/graphics/PointF;

.field public final у:Z

.field public х:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/PointF;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/og0;->Х:Landroid/graphics/PointF;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lׅ/og0;->у:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final B(FFFZ)V
    .locals 6

    .line 1
    invoke-static {p1}, Lcom/maxmpz/utils/Utils;->B(F)F

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p2}, Lcom/maxmpz/utils/Utils;->B(F)F

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-static {v0}, Lcom/maxmpz/utils/Utils;->B(F)F

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const v2, 0x3089705f    # 1.0E-9f

    .line 15
    .line 16
    .line 17
    invoke-static {p3}, Lcom/maxmpz/utils/Utils;->B(F)F

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    invoke-static {v2, p3}, Ljava/lang/Math;->max(FF)F

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    iput p1, p0, Lׅ/og0;->В:F

    .line 26
    .line 27
    iput p2, p0, Lׅ/og0;->B:F

    .line 28
    .line 29
    mul-float v2, p1, p1

    .line 30
    .line 31
    mul-float p2, p2, p2

    .line 32
    .line 33
    add-float/2addr p2, v2

    .line 34
    float-to-double v2, p2

    .line 35
    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    .line 36
    .line 37
    .line 38
    move-result-wide v2

    .line 39
    float-to-double v4, v1

    .line 40
    float-to-double p2, p3

    .line 41
    div-double/2addr v2, p2

    .line 42
    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->max(DD)D

    .line 43
    .line 44
    .line 45
    move-result-wide p2

    .line 46
    double-to-float p2, p2

    .line 47
    iput p2, p0, Lׅ/og0;->X:F

    .line 48
    .line 49
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 50
    .line 51
    .line 52
    move-result-wide p2

    .line 53
    iput-wide p2, p0, Lׅ/og0;->x:J

    .line 54
    .line 55
    const/4 p2, 0x0

    .line 56
    iput-boolean p2, p0, Lׅ/og0;->y:Z

    .line 57
    .line 58
    if-eqz p4, :cond_0

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    const/4 p1, 0x0

    .line 62
    :goto_0
    iput p1, p0, Lׅ/og0;->А:F

    .line 63
    .line 64
    iput v0, p0, Lׅ/og0;->A:F

    .line 65
    .line 66
    iput-boolean p4, p0, Lׅ/og0;->х:Z

    .line 67
    .line 68
    return-void
.end method

.method public final isDone()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/og0;->y:Z

    .line 2
    .line 3
    return v0
.end method

.method public final В()Landroid/graphics/PointF;
    .locals 5

    .line 1
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lׅ/og0;->x:J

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
    iget v1, p0, Lׅ/og0;->X:F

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
    iget-boolean v2, p0, Lׅ/og0;->у:Z

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    sub-float v0, v1, v0

    .line 26
    .line 27
    mul-float v2, v0, v0

    .line 28
    .line 29
    mul-float v2, v2, v0

    .line 30
    .line 31
    sub-float v0, v1, v2

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    mul-float v2, v0, v0

    .line 35
    .line 36
    mul-float v0, v0, v2

    .line 37
    .line 38
    :goto_0
    cmpl-float v2, v0, v1

    .line 39
    .line 40
    if-ltz v2, :cond_1

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    iput-boolean v2, p0, Lׅ/og0;->y:Z

    .line 44
    .line 45
    :cond_1
    iget-boolean v2, p0, Lׅ/og0;->х:Z

    .line 46
    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    sub-float/2addr v1, v0

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    move v1, v0

    .line 52
    :goto_1
    iget v2, p0, Lׅ/og0;->В:F

    .line 53
    .line 54
    mul-float v2, v2, v1

    .line 55
    .line 56
    invoke-static {v2}, Lcom/maxmpz/utils/Utils;->B(F)F

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    iget-object v2, p0, Lׅ/og0;->Х:Landroid/graphics/PointF;

    .line 61
    .line 62
    iput v1, v2, Landroid/graphics/PointF;->x:F

    .line 63
    .line 64
    iget v1, p0, Lׅ/og0;->B:F

    .line 65
    .line 66
    mul-float v1, v1, v0

    .line 67
    .line 68
    invoke-static {v1}, Lcom/maxmpz/utils/Utils;->B(F)F

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    iput v0, v2, Landroid/graphics/PointF;->y:F

    .line 73
    .line 74
    iget v1, v2, Landroid/graphics/PointF;->x:F

    .line 75
    .line 76
    iget v3, p0, Lׅ/og0;->А:F

    .line 77
    .line 78
    sub-float v3, v1, v3

    .line 79
    .line 80
    iget v4, p0, Lׅ/og0;->A:F

    .line 81
    .line 82
    sub-float v4, v0, v4

    .line 83
    .line 84
    iput v1, p0, Lׅ/og0;->А:F

    .line 85
    .line 86
    iput v0, p0, Lׅ/og0;->A:F

    .line 87
    .line 88
    invoke-static {v3}, Lcom/maxmpz/utils/Utils;->B(F)F

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    iput v0, v2, Landroid/graphics/PointF;->x:F

    .line 93
    .line 94
    invoke-static {v4}, Lcom/maxmpz/utils/Utils;->B(F)F

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    iput v0, v2, Landroid/graphics/PointF;->y:F

    .line 99
    .line 100
    return-object v2
.end method
