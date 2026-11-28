.class public final Lׅ/ng0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:J

.field public B:J

.field public X:F

.field public x:Z

.field public А:F

.field public final В:Lׅ/fj;

.field public Х:F

.field public х:F


# direct methods
.method public constructor <init>(Lׅ/fj;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ng0;->В:Lׅ/fj;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final B(FFF)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/lang/Math;->signum(F)F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    mul-float v0, v0, p2

    .line 6
    .line 7
    div-float p2, p1, v0

    .line 8
    .line 9
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    invoke-static {p3, p2}, Ljava/lang/Math;->max(FF)F

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    iput p2, p0, Lׅ/ng0;->х:F

    .line 18
    .line 19
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 20
    .line 21
    .line 22
    move-result-wide p2

    .line 23
    iput-wide p2, p0, Lׅ/ng0;->B:J

    .line 24
    .line 25
    iput-wide p2, p0, Lׅ/ng0;->A:J

    .line 26
    .line 27
    iput p1, p0, Lׅ/ng0;->А:F

    .line 28
    .line 29
    iget p2, p0, Lׅ/ng0;->х:F

    .line 30
    .line 31
    const/high16 p3, 0x43fa0000    # 500.0f

    .line 32
    .line 33
    mul-float p2, p2, p3

    .line 34
    .line 35
    const/high16 p3, 0x3f800000    # 1.0f

    .line 36
    .line 37
    div-float/2addr p3, p2

    .line 38
    iput p3, p0, Lׅ/ng0;->Х:F

    .line 39
    .line 40
    iput p1, p0, Lׅ/ng0;->X:F

    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    iput-boolean p1, p0, Lׅ/ng0;->x:Z

    .line 44
    .line 45
    return-void
.end method

.method public final В()F
    .locals 7

    .line 1
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lׅ/ng0;->B:J

    .line 6
    .line 7
    sub-long v2, v0, v2

    .line 8
    .line 9
    long-to-float v2, v2

    .line 10
    const/high16 v3, 0x447a0000    # 1000.0f

    .line 11
    .line 12
    div-float/2addr v2, v3

    .line 13
    iget v4, p0, Lׅ/ng0;->х:F

    .line 14
    .line 15
    div-float/2addr v2, v4

    .line 16
    const/high16 v4, 0x3f800000    # 1.0f

    .line 17
    .line 18
    invoke-static {v4, v2}, Ljava/lang/Math;->min(FF)F

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    iget-object v5, p0, Lׅ/ng0;->В:Lׅ/fj;

    .line 23
    .line 24
    iget v6, p0, Lׅ/ng0;->Х:F

    .line 25
    .line 26
    invoke-virtual {v5, v2, v6}, Lׅ/fj;->А(FF)F

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    iget-wide v5, p0, Lׅ/ng0;->A:J

    .line 31
    .line 32
    sub-long v5, v0, v5

    .line 33
    .line 34
    long-to-float v5, v5

    .line 35
    div-float/2addr v5, v3

    .line 36
    cmpl-float v3, v2, v4

    .line 37
    .line 38
    if-ltz v3, :cond_0

    .line 39
    .line 40
    const/4 v3, 0x1

    .line 41
    iput-boolean v3, p0, Lׅ/ng0;->x:Z

    .line 42
    .line 43
    sub-float v3, v2, v4

    .line 44
    .line 45
    mul-float v5, v5, v3

    .line 46
    .line 47
    :cond_0
    sub-float/2addr v4, v2

    .line 48
    iget v2, p0, Lׅ/ng0;->А:F

    .line 49
    .line 50
    mul-float v4, v4, v2

    .line 51
    .line 52
    iget v2, p0, Lׅ/ng0;->X:F

    .line 53
    .line 54
    add-float/2addr v2, v4

    .line 55
    mul-float v2, v2, v5

    .line 56
    .line 57
    const/high16 v3, 0x40000000    # 2.0f

    .line 58
    .line 59
    div-float/2addr v2, v3

    .line 60
    iput v4, p0, Lׅ/ng0;->X:F

    .line 61
    .line 62
    iput-wide v0, p0, Lׅ/ng0;->A:J

    .line 63
    .line 64
    return v2
.end method
