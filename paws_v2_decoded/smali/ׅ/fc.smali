.class public Lׅ/fc;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/r61;


# instance fields
.field public final A:F

.field public final B:Lׅ/qo;

.field public C:F

.field public final H:F

.field public K:Lׅ/en1;

.field public final O:Lׅ/ng0;

.field public P:Z

.field public final X:F

.field public a:F

.field public b:F

.field public final c:F

.field public d:F

.field public e:F

.field public final f:Landroid/graphics/PointF;

.field public final g:Lׅ/dc;

.field public final h:Lׅ/dc;

.field public final i:Lׅ/dc;

.field public o:I

.field public final p:Lׅ/mg0;

.field public final x:Z

.field public y:I

.field public О:Lׅ/mg0;

.field public final Р:F

.field public final С:F

.field public final о:Lׅ/ng0;

.field public final р:Lׅ/mg0;

.field public с:Lׅ/ec;


# direct methods
.method public constructor <init>(Lׅ/qo;FFZ)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lׅ/fc;->B:Lׅ/qo;

    .line 3
    iput p2, p0, Lׅ/fc;->A:F

    .line 4
    iput p3, p0, Lׅ/fc;->X:F

    .line 5
    iput-boolean p4, p0, Lׅ/fc;->x:Z

    const p2, 0x44bb8000    # 1500.0f

    .line 6
    iput p2, p0, Lׅ/fc;->H:F

    const p2, 0x49742400    # 1000000.0f

    .line 7
    iput p2, p0, Lׅ/fc;->Р:F

    .line 8
    new-instance p2, Lׅ/mg0;

    .line 9
    new-instance p3, Lׅ/fj;

    const p4, 0x3ed70a3d    # 0.42f

    const/4 v0, 0x0

    const v1, 0x3f147ae1    # 0.58f

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-direct {p3, p4, v0, v1, v2}, Lׅ/fj;-><init>(FFFF)V

    .line 10
    invoke-direct {p2, p3}, Lׅ/mg0;-><init>(Lׅ/fj;)V

    iput-object p2, p0, Lׅ/fc;->р:Lׅ/mg0;

    .line 11
    new-instance p2, Lׅ/mg0;

    .line 12
    new-instance p3, Lׅ/fj;

    const p4, 0x3dd2f1aa    # 0.103f

    const v1, 0x3ec72b02    # 0.389f

    const v3, 0x3e9d2f1b    # 0.307f

    const v4, 0x3f774bc7    # 0.966f

    invoke-direct {p3, p4, v1, v3, v4}, Lׅ/fj;-><init>(FFFF)V

    .line 13
    invoke-direct {p2, p3}, Lׅ/mg0;-><init>(Lׅ/fj;)V

    iput-object p2, p0, Lׅ/fc;->p:Lׅ/mg0;

    .line 14
    iput-object p2, p0, Lׅ/fc;->О:Lׅ/mg0;

    .line 15
    new-instance p2, Lׅ/ng0;

    .line 16
    new-instance p3, Lׅ/fj;

    invoke-direct {p3, p4, v1, v3, v4}, Lׅ/fj;-><init>(FFFF)V

    .line 17
    invoke-direct {p2, p3}, Lׅ/ng0;-><init>(Lׅ/fj;)V

    iput-object p2, p0, Lׅ/fc;->O:Lׅ/ng0;

    .line 18
    new-instance p2, Lׅ/ng0;

    .line 19
    new-instance p3, Lׅ/fj;

    invoke-direct {p3, v0, v0, v2, v2}, Lׅ/fj;-><init>(FFFF)V

    .line 20
    invoke-direct {p2, p3}, Lׅ/ng0;-><init>(Lׅ/fj;)V

    iput-object p2, p0, Lׅ/fc;->о:Lׅ/ng0;

    .line 21
    iget-object p2, p1, Lׅ/qo;->B:Landroid/view/ViewConfiguration;

    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledMinimumFlingVelocity()I

    move-result p2

    int-to-float p2, p2

    .line 22
    iput p2, p0, Lׅ/fc;->С:F

    const/high16 p2, 0x415c0000    # 13.75f

    .line 23
    iget p1, p1, Lׅ/qo;->В:F

    mul-float p1, p1, p2

    .line 24
    iput p1, p0, Lׅ/fc;->c:F

    .line 25
    new-instance p1, Landroid/graphics/PointF;

    invoke-direct {p1}, Landroid/graphics/PointF;-><init>()V

    iput-object p1, p0, Lׅ/fc;->f:Landroid/graphics/PointF;

    .line 26
    new-instance p1, Lׅ/dc;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Lׅ/dc;-><init>(Lׅ/fc;I)V

    iput-object p1, p0, Lׅ/fc;->g:Lׅ/dc;

    .line 27
    new-instance p1, Lׅ/dc;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, Lׅ/dc;-><init>(Lׅ/fc;I)V

    iput-object p1, p0, Lׅ/fc;->h:Lׅ/dc;

    .line 28
    new-instance p1, Lׅ/dc;

    const/4 p2, 0x2

    invoke-direct {p1, p0, p2}, Lׅ/dc;-><init>(Lׅ/fc;I)V

    iput-object p1, p0, Lׅ/fc;->i:Lׅ/dc;

    return-void
.end method

.method public constructor <init>(Lׅ/qo;Z)V
    .locals 2

    const v0, 0x460ca000    # 9000.0f

    const/high16 v1, 0x3f400000    # 0.75f

    .line 29
    invoke-direct {p0, p1, v0, v1, p2}, Lׅ/fc;-><init>(Lׅ/qo;FFZ)V

    return-void
.end method


# virtual methods
.method public final A(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p0, v1}, Lׅ/fc;->X(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v1}, Lׅ/fc;->y(Z)V

    .line 11
    .line 12
    .line 13
    instance-of v1, v0, Lׅ/o61;

    .line 14
    .line 15
    if-eqz v1, :cond_3

    .line 16
    .line 17
    check-cast v0, Lׅ/o61;

    .line 18
    .line 19
    invoke-interface {v0}, Lׅ/o61;->х()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-interface {v0}, Lׅ/o61;->B()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-lez v1, :cond_3

    .line 28
    .line 29
    and-int/lit8 v0, v0, 0x2

    .line 30
    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget-object v0, p0, Lׅ/fc;->p:Lׅ/mg0;

    .line 35
    .line 36
    iput-object v0, p0, Lׅ/fc;->О:Lׅ/mg0;

    .line 37
    .line 38
    int-to-float v1, v1

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    const/high16 p1, 0x3e800000    # 0.25f

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/high16 p1, 0x3f000000    # 0.5f

    .line 45
    .line 46
    :goto_0
    const/4 v2, 0x0

    .line 47
    add-float/2addr p1, v2

    .line 48
    iget v2, p0, Lׅ/fc;->H:F

    .line 49
    .line 50
    const/4 v3, 0x1

    .line 51
    invoke-virtual {v0, v1, p1, v2, v3}, Lׅ/mg0;->В(FFFZ)V

    .line 52
    .line 53
    .line 54
    const/4 p1, 0x3

    .line 55
    iput p1, p0, Lׅ/fc;->y:I

    .line 56
    .line 57
    iget-object p1, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 58
    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    iget-object v0, p0, Lׅ/fc;->i:Lׅ/dc;

    .line 62
    .line 63
    invoke-interface {p1, v0}, Lׅ/b22;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 64
    .line 65
    .line 66
    invoke-interface {p1, v0}, Lׅ/b22;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    :goto_1
    return-void
.end method

.method public B()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/fc;->o()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 6
    .line 7
    return-void
.end method

.method public C()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/fc;->y:I

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    const/4 v2, 0x0

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, v2}, Lׅ/fc;->Р(Z)V

    .line 8
    .line 9
    .line 10
    iput v2, p0, Lׅ/fc;->y:I

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lׅ/fc;->с:Lׅ/ec;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-virtual {v0, v2, v1}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-interface {v0}, Lׅ/en1;->L()V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public H(FFFFLandroid/graphics/PointF;FF)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput p1, p0, Lׅ/fc;->o:I

    .line 3
    .line 4
    const/4 p2, 0x1

    .line 5
    iget-boolean p3, p0, Lׅ/fc;->x:Z

    .line 6
    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    invoke-static {p6}, Ljava/lang/Math;->abs(F)F

    .line 10
    .line 11
    .line 12
    move-result p4

    .line 13
    invoke-static {p7}, Ljava/lang/Math;->abs(F)F

    .line 14
    .line 15
    .line 16
    move-result p5

    .line 17
    cmpl-float p4, p4, p5

    .line 18
    .line 19
    if-lez p4, :cond_0

    .line 20
    .line 21
    return p2

    .line 22
    :cond_0
    if-nez p3, :cond_1

    .line 23
    .line 24
    invoke-static {p7}, Ljava/lang/Math;->abs(F)F

    .line 25
    .line 26
    .line 27
    move-result p3

    .line 28
    invoke-static {p6}, Ljava/lang/Math;->abs(F)F

    .line 29
    .line 30
    .line 31
    move-result p4

    .line 32
    cmpl-float p3, p3, p4

    .line 33
    .line 34
    if-lez p3, :cond_1

    .line 35
    .line 36
    return p2

    .line 37
    :cond_1
    return p1
.end method

.method public K(FF)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/o61;

    .line 4
    .line 5
    if-eqz v1, :cond_5

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lׅ/o61;

    .line 9
    .line 10
    invoke-interface {v1}, Lׅ/o61;->B()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    iget-boolean v2, p0, Lׅ/fc;->x:Z

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move p1, p2

    .line 20
    :goto_0
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    iget v2, p0, Lׅ/fc;->С:F

    .line 25
    .line 26
    cmpl-float p2, p2, v2

    .line 27
    .line 28
    if-ltz p2, :cond_3

    .line 29
    .line 30
    and-int/lit8 p2, v1, 0x2

    .line 31
    .line 32
    if-nez p2, :cond_3

    .line 33
    .line 34
    and-int/lit8 p2, v1, 0x20

    .line 35
    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/4 p2, 0x0

    .line 40
    cmpl-float p2, p1, p2

    .line 41
    .line 42
    if-lez p2, :cond_2

    .line 43
    .line 44
    and-int/lit8 p2, v1, 0x4

    .line 45
    .line 46
    if-eqz p2, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Lׅ/fc;->P(F)V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    and-int/lit8 p2, v1, 0x40

    .line 53
    .line 54
    if-eqz p2, :cond_3

    .line 55
    .line 56
    invoke-virtual {p0, p1}, Lׅ/fc;->P(F)V

    .line 57
    .line 58
    .line 59
    :cond_3
    :goto_1
    and-int/lit8 p1, v1, 0x2

    .line 60
    .line 61
    if-eqz p1, :cond_4

    .line 62
    .line 63
    const/4 p1, 0x0

    .line 64
    invoke-virtual {p0, p1}, Lׅ/fc;->A(Z)V

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_4
    and-int/lit8 p1, v1, 0x20

    .line 69
    .line 70
    if-eqz p1, :cond_5

    .line 71
    .line 72
    invoke-static {p0}, Lׅ/cz0;->Х(Lׅ/r61;)V

    .line 73
    .line 74
    .line 75
    :cond_5
    :goto_2
    instance-of p1, v0, Lׅ/n61;

    .line 76
    .line 77
    if-eqz p1, :cond_6

    .line 78
    .line 79
    check-cast v0, Lׅ/n61;

    .line 80
    .line 81
    invoke-interface {v0}, Lׅ/n61;->о()V

    .line 82
    .line 83
    .line 84
    :cond_6
    return-void
.end method

.method public final O(IIF)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/fc;->h:Lׅ/dc;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lׅ/b22;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 8
    .line 9
    .line 10
    :cond_0
    if-lez p1, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lׅ/fc;->P:Z

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    if-gez p1, :cond_2

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-boolean v0, p0, Lׅ/fc;->P:Z

    .line 20
    .line 21
    :cond_2
    :goto_0
    iget-object v0, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 22
    .line 23
    instance-of v2, v0, Lׅ/n61;

    .line 24
    .line 25
    if-eqz v2, :cond_3

    .line 26
    .line 27
    const-string v2, "null cannot be cast to non-null type com.maxmpz.widget.base.PowerScroller.OvershootIndicatorSupport"

    .line 28
    .line 29
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    check-cast v0, Lׅ/n61;

    .line 33
    .line 34
    invoke-interface {v0, p1, p2, p3}, Lׅ/n61;->K(IIF)V

    .line 35
    .line 36
    .line 37
    :cond_3
    iget p1, p0, Lׅ/fc;->Р:F

    .line 38
    .line 39
    const/4 p2, 0x0

    .line 40
    iget-object v0, p0, Lׅ/fc;->о:Lׅ/ng0;

    .line 41
    .line 42
    invoke-virtual {v0, p3, p1, p2}, Lׅ/ng0;->B(FFF)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 46
    .line 47
    if-eqz p1, :cond_4

    .line 48
    .line 49
    invoke-interface {p1, v1}, Lׅ/b22;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 50
    .line 51
    .line 52
    invoke-interface {p1, v1}, Lׅ/b22;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 53
    .line 54
    .line 55
    :cond_4
    return-void
.end method

.method public final P(F)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p0, v1}, Lׅ/fc;->X(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v1}, Lׅ/fc;->y(Z)V

    .line 11
    .line 12
    .line 13
    iget v1, p0, Lׅ/fc;->A:F

    .line 14
    .line 15
    iget v2, p0, Lׅ/fc;->X:F

    .line 16
    .line 17
    iget-object v3, p0, Lׅ/fc;->O:Lׅ/ng0;

    .line 18
    .line 19
    invoke-virtual {v3, p1, v1, v2}, Lׅ/ng0;->B(FFF)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    iput p1, p0, Lׅ/fc;->y:I

    .line 24
    .line 25
    invoke-interface {v0}, Lׅ/en1;->w()V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    iget-object v0, p0, Lׅ/fc;->g:Lׅ/dc;

    .line 33
    .line 34
    invoke-interface {p1, v0}, Lׅ/b22;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 35
    .line 36
    .line 37
    invoke-interface {p1, v0}, Lׅ/b22;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    return-void
.end method

.method public final X(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/fc;->i:Lׅ/dc;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lׅ/b22;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 8
    .line 9
    .line 10
    iget v0, p0, Lׅ/fc;->y:I

    .line 11
    .line 12
    const/4 v1, 0x4

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    iput v0, p0, Lׅ/fc;->y:I

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    iget-object p1, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-interface {p1}, Lׅ/en1;->L()V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public final a(Z)Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/fc;->y:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lׅ/fc;->O:Lׅ/ng0;

    .line 11
    .line 12
    iget p1, p1, Lׅ/ng0;->X:F

    .line 13
    .line 14
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iget v0, p0, Lׅ/fc;->c:F

    .line 19
    .line 20
    cmpl-float p1, p1, v0

    .line 21
    .line 22
    if-lez p1, :cond_1

    .line 23
    .line 24
    :cond_0
    return v1

    .line 25
    :cond_1
    const/4 p1, 0x0

    .line 26
    return p1
.end method

.method public final c()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lׅ/fc;->X(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public o()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lׅ/fc;->X(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lׅ/fc;->y(Z)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lׅ/fc;->h:Lׅ/dc;

    .line 13
    .line 14
    invoke-interface {v0, v1}, Lׅ/b22;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Lׅ/fc;->C()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public p(FFFFLandroid/graphics/PointF;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p5

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/fc;->K:Lׅ/en1;

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    goto/16 :goto_8

    .line 10
    .line 11
    :cond_0
    iget-boolean v3, v0, Lׅ/fc;->x:Z

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    if-eqz v3, :cond_1

    .line 15
    .line 16
    iget v1, v1, Landroid/graphics/PointF;->x:F

    .line 17
    .line 18
    sub-float v1, p3, v1

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget v1, v1, Landroid/graphics/PointF;->y:F

    .line 23
    .line 24
    sub-float v1, p4, v1

    .line 25
    .line 26
    move v3, v1

    .line 27
    const/4 v1, 0x0

    .line 28
    :goto_0
    const/4 v7, 0x1

    .line 29
    invoke-interface {v2, v1, v3, v7}, Lׅ/en1;->e(FFZ)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_e

    .line 34
    .line 35
    instance-of v5, v2, Lׅ/o61;

    .line 36
    .line 37
    if-eqz v5, :cond_2

    .line 38
    .line 39
    move-object v5, v2

    .line 40
    check-cast v5, Lׅ/o61;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    const/4 v5, 0x0

    .line 44
    :goto_1
    if-eqz v5, :cond_d

    .line 45
    .line 46
    invoke-interface {v5}, Lׅ/o61;->х()I

    .line 47
    .line 48
    .line 49
    move-result v9

    .line 50
    invoke-interface {v5}, Lׅ/o61;->B()I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    and-int/lit16 v8, v6, 0x1000

    .line 55
    .line 56
    const/4 v10, 0x0

    .line 57
    if-eqz v8, :cond_3

    .line 58
    .line 59
    const/4 v14, 0x1

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    const/4 v14, 0x0

    .line 62
    :goto_2
    move-object v15, v5

    .line 63
    if-eqz v14, :cond_4

    .line 64
    .line 65
    move v5, v3

    .line 66
    goto :goto_3

    .line 67
    :cond_4
    move v5, v1

    .line 68
    :goto_3
    and-int/lit8 v8, v6, 0x20

    .line 69
    .line 70
    if-eqz v8, :cond_5

    .line 71
    .line 72
    and-int/lit8 v8, v6, 0x3

    .line 73
    .line 74
    if-eqz v8, :cond_5

    .line 75
    .line 76
    and-int/lit8 v6, v6, -0x21

    .line 77
    .line 78
    :cond_5
    if-eqz v9, :cond_7

    .line 79
    .line 80
    and-int/lit8 v8, v6, 0x22

    .line 81
    .line 82
    iget v10, v0, Lׅ/fc;->o:I

    .line 83
    .line 84
    if-eq v10, v8, :cond_6

    .line 85
    .line 86
    iput v8, v0, Lׅ/fc;->o:I

    .line 87
    .line 88
    int-to-float v8, v9

    .line 89
    iput v8, v0, Lׅ/fc;->C:F

    .line 90
    .line 91
    move v13, v8

    .line 92
    goto :goto_4

    .line 93
    :cond_6
    iget v8, v0, Lׅ/fc;->C:F

    .line 94
    .line 95
    add-float/2addr v8, v5

    .line 96
    iput v8, v0, Lׅ/fc;->C:F

    .line 97
    .line 98
    move v13, v5

    .line 99
    :goto_4
    instance-of v8, v2, Lׅ/n61;

    .line 100
    .line 101
    if-eqz v8, :cond_8

    .line 102
    .line 103
    move-object v8, v2

    .line 104
    check-cast v8, Lׅ/n61;

    .line 105
    .line 106
    move/from16 v11, p3

    .line 107
    .line 108
    move/from16 v12, p4

    .line 109
    .line 110
    move v10, v6

    .line 111
    invoke-interface/range {v8 .. v13}, Lׅ/n61;->р(IIFFF)V

    .line 112
    .line 113
    .line 114
    goto :goto_5

    .line 115
    :cond_7
    iput v10, v0, Lׅ/fc;->o:I

    .line 116
    .line 117
    :cond_8
    :goto_5
    if-lez v9, :cond_9

    .line 118
    .line 119
    cmpl-float v6, v5, v4

    .line 120
    .line 121
    if-gtz v6, :cond_b

    .line 122
    .line 123
    :cond_9
    if-gez v9, :cond_a

    .line 124
    .line 125
    cmpg-float v4, v5, v4

    .line 126
    .line 127
    if-ltz v4, :cond_b

    .line 128
    .line 129
    :cond_a
    move-object v0, v2

    .line 130
    goto :goto_6

    .line 131
    :cond_b
    iget-object v6, v0, Lׅ/fc;->f:Landroid/graphics/PointF;

    .line 132
    .line 133
    iput v1, v6, Landroid/graphics/PointF;->x:F

    .line 134
    .line 135
    iput v3, v6, Landroid/graphics/PointF;->y:F

    .line 136
    .line 137
    move-object v1, v2

    .line 138
    move v4, v9

    .line 139
    move v3, v14

    .line 140
    move-object v2, v15

    .line 141
    invoke-virtual/range {v0 .. v6}, Lׅ/fc;->у(Lׅ/en1;Lׅ/o61;ZIFLandroid/graphics/PointF;)Z

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    move-object v0, v1

    .line 146
    if-nez v2, :cond_c

    .line 147
    .line 148
    goto :goto_8

    .line 149
    :cond_c
    iget v1, v6, Landroid/graphics/PointF;->x:F

    .line 150
    .line 151
    iget v3, v6, Landroid/graphics/PointF;->y:F

    .line 152
    .line 153
    goto :goto_7

    .line 154
    :goto_6
    invoke-interface {v0, v1, v3, v7}, Lׅ/en1;->j(FFZ)V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    :cond_d
    move-object v0, v2

    .line 159
    :goto_7
    invoke-interface {v0, v1, v3, v7}, Lׅ/en1;->j(FFZ)V

    .line 160
    .line 161
    .line 162
    :cond_e
    :goto_8
    return-void
.end method

.method public x()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lׅ/fc;->y(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/fc;->C()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final y(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/fc;->h:Lׅ/dc;

    .line 9
    .line 10
    invoke-interface {v0, v1}, Lׅ/b22;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    :cond_1
    iget-object v1, p0, Lׅ/fc;->g:Lׅ/dc;

    .line 14
    .line 15
    invoke-interface {v0, v1}, Lׅ/b22;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    iget v0, p0, Lׅ/fc;->y:I

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    if-ne v0, v1, :cond_2

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    iput v0, p0, Lׅ/fc;->y:I

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    iget-object p1, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 29
    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    invoke-interface {p1}, Lׅ/en1;->L()V

    .line 33
    .line 34
    .line 35
    :cond_2
    :goto_0
    return-void
.end method

.method public final А(Lׅ/l61;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/o61;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lׅ/o61;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    if-eqz v0, :cond_2

    .line 12
    .line 13
    invoke-interface {v0}, Lׅ/o61;->х()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-interface {v0}, Lׅ/o61;->B()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    and-int/lit8 v1, v0, 0x2

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    invoke-virtual {p0, p1}, Lׅ/fc;->A(Z)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    and-int/lit8 v1, v0, 0x20

    .line 33
    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    and-int/lit8 v0, v0, 0x1

    .line 37
    .line 38
    if-nez v0, :cond_2

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Lׅ/fc;->О(Lׅ/l61;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void
.end method

.method public К()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/fc;->C()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public Н(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public final О(Lׅ/l61;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p0, v1}, Lׅ/fc;->X(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v1}, Lׅ/fc;->y(Z)V

    .line 11
    .line 12
    .line 13
    instance-of v2, v0, Lׅ/o61;

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    check-cast v0, Lׅ/o61;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    :goto_0
    if-eqz v0, :cond_4

    .line 22
    .line 23
    invoke-interface {v0}, Lׅ/o61;->х()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-interface {v0}, Lׅ/o61;->B()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-gez v2, :cond_4

    .line 32
    .line 33
    and-int/lit8 v0, v0, 0x20

    .line 34
    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    sget-object v0, Lׅ/l61;->X:Lׅ/l61;

    .line 39
    .line 40
    if-ne p1, v0, :cond_3

    .line 41
    .line 42
    iget-object p1, p0, Lׅ/fc;->р:Lׅ/mg0;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    iget-object p1, p0, Lׅ/fc;->p:Lׅ/mg0;

    .line 46
    .line 47
    :goto_1
    iput-object p1, p0, Lׅ/fc;->О:Lׅ/mg0;

    .line 48
    .line 49
    int-to-float v0, v2

    .line 50
    neg-float v0, v0

    .line 51
    const/high16 v2, 0x3f000000    # 0.5f

    .line 52
    .line 53
    iget v3, p0, Lׅ/fc;->H:F

    .line 54
    .line 55
    invoke-virtual {p1, v0, v2, v3, v1}, Lׅ/mg0;->В(FFFZ)V

    .line 56
    .line 57
    .line 58
    const/4 p1, 0x4

    .line 59
    iput p1, p0, Lׅ/fc;->y:I

    .line 60
    .line 61
    iget-object p1, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 62
    .line 63
    if-eqz p1, :cond_4

    .line 64
    .line 65
    iget-object v0, p0, Lׅ/fc;->i:Lׅ/dc;

    .line 66
    .line 67
    invoke-interface {p1, v0}, Lׅ/b22;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 68
    .line 69
    .line 70
    invoke-interface {p1, v0}, Lׅ/b22;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 71
    .line 72
    .line 73
    :cond_4
    :goto_2
    return-void
.end method

.method public Р(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public Х(Lׅ/b22;)V
    .locals 0

    .line 1
    check-cast p1, Lׅ/en1;

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 4
    .line 5
    return-void
.end method

.method public о()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v0}, Lׅ/fc;->K(FF)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public р(FFII)V
    .locals 1

    .line 1
    iput p1, p0, Lׅ/fc;->a:F

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lׅ/fc;->b:F

    .line 5
    .line 6
    iput p2, p0, Lׅ/fc;->d:F

    .line 7
    .line 8
    iput v0, p0, Lׅ/fc;->e:F

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/fc;->с:Lׅ/ec;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance v0, Lׅ/ec;

    .line 15
    .line 16
    invoke-direct {v0, p0, p4}, Lׅ/ec;-><init>(Lׅ/fc;I)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lׅ/fc;->с:Lׅ/ec;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 23
    .line 24
    .line 25
    :goto_0
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    invoke-static {p1, p2}, Ljava/lang/Math;->max(FF)F

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    const p2, 0x49742400    # 1000000.0f

    .line 38
    .line 39
    .line 40
    invoke-static {p2, p1}, Ljava/lang/Math;->min(FF)F

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    div-float/2addr p1, p2

    .line 45
    const/high16 p2, 0x3f800000    # 1.0f

    .line 46
    .line 47
    add-float/2addr p1, p2

    .line 48
    new-instance p2, Landroid/view/animation/DecelerateInterpolator;

    .line 49
    .line 50
    invoke-direct {p2, p1}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 51
    .line 52
    .line 53
    iput-object p2, v0, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 54
    .line 55
    iget p1, p0, Lׅ/fc;->y:I

    .line 56
    .line 57
    const/4 p2, 0x5

    .line 58
    if-eq p1, p2, :cond_2

    .line 59
    .line 60
    iput p2, p0, Lׅ/fc;->y:I

    .line 61
    .line 62
    iget-object p1, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 63
    .line 64
    if-eqz p1, :cond_1

    .line 65
    .line 66
    invoke-interface {p1}, Lׅ/en1;->w()V

    .line 67
    .line 68
    .line 69
    :cond_1
    const/4 p1, 0x1

    .line 70
    invoke-virtual {p0, p1}, Lׅ/fc;->Р(Z)V

    .line 71
    .line 72
    .line 73
    :cond_2
    int-to-long p1, p3

    .line 74
    invoke-virtual {v0, p1, p2}, Lׅ/e5;->X(J)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public у(Lׅ/en1;Lׅ/o61;ZIFLandroid/graphics/PointF;)Z
    .locals 5

    .line 1
    iget v0, p0, Lׅ/fc;->C:F

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {p4}, Ljava/lang/Math;->abs(I)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    int-to-float v1, v1

    .line 12
    invoke-interface {p2}, Lׅ/o61;->Х()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    const/4 v2, 0x1

    .line 17
    if-ltz p2, :cond_3

    .line 18
    .line 19
    const v3, 0x7fffffff

    .line 20
    .line 21
    .line 22
    if-eq p2, v3, :cond_3

    .line 23
    .line 24
    int-to-float p2, p2

    .line 25
    const/high16 v3, 0x40800000    # 4.0f

    .line 26
    .line 27
    div-float/2addr p2, v3

    .line 28
    div-float/2addr v0, p2

    .line 29
    const/high16 v3, 0x3f800000    # 1.0f

    .line 30
    .line 31
    add-float/2addr v0, v3

    .line 32
    float-to-double v3, v0

    .line 33
    invoke-static {v3, v4}, Ljava/lang/Math;->log(D)D

    .line 34
    .line 35
    .line 36
    move-result-wide v3

    .line 37
    double-to-float v0, v3

    .line 38
    mul-float v0, v0, p2

    .line 39
    .line 40
    sub-float/2addr v1, v0

    .line 41
    invoke-static {p5}, Ljava/lang/Math;->abs(F)F

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    cmpg-float p2, v1, p2

    .line 46
    .line 47
    if-gez p2, :cond_1

    .line 48
    .line 49
    if-gez p4, :cond_0

    .line 50
    .line 51
    neg-float p5, v1

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    move p5, v1

    .line 54
    :cond_1
    :goto_0
    const/4 p2, 0x0

    .line 55
    if-eqz p3, :cond_2

    .line 56
    .line 57
    neg-float p3, p5

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    neg-float p3, p5

    .line 60
    move p2, p3

    .line 61
    const/4 p3, 0x0

    .line 62
    :goto_1
    iget p4, p6, Landroid/graphics/PointF;->x:F

    .line 63
    .line 64
    add-float/2addr p4, p2

    .line 65
    iput p4, p6, Landroid/graphics/PointF;->x:F

    .line 66
    .line 67
    iget p4, p6, Landroid/graphics/PointF;->y:F

    .line 68
    .line 69
    add-float/2addr p4, p3

    .line 70
    iput p4, p6, Landroid/graphics/PointF;->y:F

    .line 71
    .line 72
    invoke-interface {p1, p2, p3, v2}, Lׅ/en1;->e(FFZ)Z

    .line 73
    .line 74
    .line 75
    :cond_3
    return v2
.end method

.method public final х()Lׅ/qo;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/fc;->B:Lׅ/qo;

    .line 2
    .line 3
    return-object v0
.end method
