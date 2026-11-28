.class public Lׅ/w;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/r61;
.implements Lׅ/q61;
.implements Lׅ/u61;


# instance fields
.field public A:Lׅ/v;

.field public final B:Lׅ/qo;

.field public C:F

.field public H:Z

.field public K:I

.field public final O:Lׅ/og0;

.field public final P:F

.field public final X:Z

.field public a:F

.field public b:I

.field public c:Lׅ/ql0;

.field public final d:Lׅ/u;

.field public final e:Lׅ/u;

.field public o:Z

.field public final p:Lׅ/lg0;

.field public final x:F

.field public final y:F

.field public final О:Lׅ/og0;

.field public Р:Lׅ/p51;

.field public С:Z

.field public о:Lׅ/kg0;

.field public final р:F

.field public с:F


# direct methods
.method public constructor <init>(Lׅ/qo;Lׅ/v;FFZ)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lׅ/w;->B:Lׅ/qo;

    .line 3
    iput-object p2, p0, Lׅ/w;->A:Lׅ/v;

    .line 4
    iput-boolean p5, p0, Lׅ/w;->X:Z

    const p2, 0x3f19999a    # 0.6f

    .line 5
    iput p2, p0, Lׅ/w;->P:F

    const p2, 0x3e4ccccd    # 0.2f

    .line 6
    iput p2, p0, Lׅ/w;->р:F

    .line 7
    new-instance p2, Lׅ/lg0;

    new-instance p5, Lׅ/fj;

    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    double-to-float v0, v0

    const-wide v1, 0x3fb999999999999aL    # 0.1

    double-to-float v1, v1

    const-wide v2, 0x3fc3333333333333L    # 0.15

    double-to-float v2, v2

    const-wide v3, 0x3fefae147ae147aeL    # 0.99

    double-to-float v3, v3

    .line 8
    invoke-direct {p5, v0, v1, v2, v3}, Lׅ/fj;-><init>(FFFF)V

    .line 9
    invoke-direct {p2, p5}, Lׅ/lg0;-><init>(Lׅ/fj;)V

    iput-object p2, p0, Lׅ/w;->p:Lׅ/lg0;

    .line 10
    new-instance p5, Lׅ/og0;

    invoke-direct {p5}, Lׅ/og0;-><init>()V

    iput-object p5, p0, Lׅ/w;->О:Lׅ/og0;

    .line 11
    new-instance p5, Lׅ/og0;

    invoke-direct {p5}, Lׅ/og0;-><init>()V

    iput-object p5, p0, Lׅ/w;->O:Lׅ/og0;

    .line 12
    iput-object p2, p0, Lׅ/w;->о:Lׅ/kg0;

    const/4 p2, 0x0

    add-float/2addr p3, p2

    .line 13
    iput p3, p0, Lׅ/w;->с:F

    add-float/2addr p4, p2

    .line 14
    iput p4, p0, Lׅ/w;->a:F

    .line 15
    iget p1, p1, Lׅ/qo;->В:F

    const/high16 p2, 0x3f800000    # 1.0f

    mul-float p2, p2, p1

    .line 16
    iput p2, p0, Lׅ/w;->x:F

    const/high16 p2, 0x40800000    # 4.0f

    mul-float p1, p1, p2

    .line 17
    iput p1, p0, Lׅ/w;->y:F

    .line 18
    new-instance p1, Lׅ/u;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Lׅ/u;-><init>(Lׅ/w;I)V

    iput-object p1, p0, Lׅ/w;->d:Lׅ/u;

    .line 19
    new-instance p1, Lׅ/u;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, Lׅ/u;-><init>(Lׅ/w;I)V

    iput-object p1, p0, Lׅ/w;->e:Lׅ/u;

    return-void
.end method

.method public constructor <init>(Lׅ/qo;Lׅ/v;Z)V
    .locals 6

    const v3, 0x3f266666    # 0.65f

    const v4, 0x3f0ccccd    # 0.55f

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v5, p3

    .line 20
    invoke-direct/range {v0 .. v5}, Lׅ/w;-><init>(Lׅ/qo;Lׅ/v;FFZ)V

    return-void
.end method

.method public static synthetic К(Lׅ/w;F)V
    .locals 2

    .line 1
    sget-object v0, Lׅ/l61;->B:Lׅ/l61;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p0, p1, v0, v1}, Lׅ/w;->у(FLׅ/l61;Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public A(IIF)F
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    int-to-float p1, p1

    .line 6
    int-to-float p2, p2

    .line 7
    div-float/2addr p1, p2

    .line 8
    const/high16 p2, 0x3f800000    # 1.0f

    .line 9
    .line 10
    sub-float/2addr p2, p1

    .line 11
    mul-float p2, p2, p3

    .line 12
    .line 13
    return p2
.end method

.method public final B()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/w;->P()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/w;->x()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lׅ/w;->X()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lׅ/w;->Р:Lׅ/p51;

    .line 12
    .line 13
    return-void
.end method

.method public final H(FFFFLandroid/graphics/PointF;FF)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/w;->Р:Lׅ/p51;

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    goto :goto_2

    .line 7
    :cond_0
    invoke-static {p7}, Ljava/lang/Math;->abs(F)F

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    invoke-static {p6}, Ljava/lang/Math;->abs(F)F

    .line 12
    .line 13
    .line 14
    move-result p4

    .line 15
    const/4 p6, 0x1

    .line 16
    cmpl-float p3, p3, p4

    .line 17
    .line 18
    if-lez p3, :cond_1

    .line 19
    .line 20
    const/4 p3, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p3, 0x0

    .line 23
    :goto_0
    iput-boolean p3, p0, Lׅ/w;->С:Z

    .line 24
    .line 25
    if-eqz p3, :cond_2

    .line 26
    .line 27
    iget-boolean p3, p0, Lׅ/w;->X:Z

    .line 28
    .line 29
    if-eqz p3, :cond_2

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_2
    iget p3, p5, Landroid/graphics/PointF;->y:F

    .line 33
    .line 34
    iput p3, p0, Lׅ/w;->C:F

    .line 35
    .line 36
    iget-object p3, p0, Lׅ/w;->A:Lׅ/v;

    .line 37
    .line 38
    if-eqz p3, :cond_3

    .line 39
    .line 40
    invoke-interface {p3}, Lׅ/ys1;->p()F

    .line 41
    .line 42
    .line 43
    move-result p4

    .line 44
    iget-boolean p5, p0, Lׅ/w;->С:Z

    .line 45
    .line 46
    if-eqz p5, :cond_3

    .line 47
    .line 48
    const p5, 0x3d4ccccd    # 0.05f

    .line 49
    .line 50
    .line 51
    cmpl-float p5, p4, p5

    .line 52
    .line 53
    if-gez p5, :cond_6

    .line 54
    .line 55
    const p5, -0x42b33333    # -0.05f

    .line 56
    .line 57
    .line 58
    cmpg-float p4, p4, p5

    .line 59
    .line 60
    if-gtz p4, :cond_3

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_3
    instance-of p4, p1, Lׅ/v61;

    .line 64
    .line 65
    if-eqz p4, :cond_7

    .line 66
    .line 67
    iget-boolean p4, p0, Lׅ/w;->С:Z

    .line 68
    .line 69
    if-eqz p4, :cond_5

    .line 70
    .line 71
    invoke-virtual {p0}, Lׅ/w;->P()V

    .line 72
    .line 73
    .line 74
    instance-of p3, p3, Lׅ/qt1;

    .line 75
    .line 76
    if-eqz p3, :cond_6

    .line 77
    .line 78
    check-cast p1, Lׅ/v61;

    .line 79
    .line 80
    const/4 p3, 0x0

    .line 81
    cmpl-float p3, p7, p3

    .line 82
    .line 83
    if-lez p3, :cond_4

    .line 84
    .line 85
    const/4 p3, 0x1

    .line 86
    goto :goto_1

    .line 87
    :cond_4
    const/4 p3, 0x0

    .line 88
    :goto_1
    check-cast p1, Lcom/maxmpz/widget/list/PowerList;

    .line 89
    .line 90
    const-class p4, Lׅ/s61;

    .line 91
    .line 92
    invoke-virtual {p1, p4, p3}, Lcom/maxmpz/widget/list/PowerList;->d0(Ljava/lang/Class;Z)Lׅ/ql0;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-eqz p1, :cond_6

    .line 97
    .line 98
    iput-object p1, p0, Lׅ/w;->c:Lׅ/ql0;

    .line 99
    .line 100
    return p6

    .line 101
    :cond_5
    invoke-interface {p1}, Lׅ/b22;->N0()Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-nez p1, :cond_7

    .line 106
    .line 107
    :cond_6
    :goto_2
    return p2

    .line 108
    :cond_7
    invoke-virtual {p0}, Lׅ/w;->P()V

    .line 109
    .line 110
    .line 111
    return p6
.end method

.method public final K(FF)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/w;->c:Lׅ/ql0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/w;->A:Lׅ/v;

    .line 7
    .line 8
    instance-of v0, p1, Lׅ/qt1;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    move-object v1, p1

    .line 13
    check-cast v1, Lׅ/qt1;

    .line 14
    .line 15
    :cond_0
    if-eqz v1, :cond_5

    .line 16
    .line 17
    invoke-interface {v1}, Lׅ/qt1;->О()F

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget-object v0, p0, Lׅ/w;->c:Lׅ/ql0;

    .line 22
    .line 23
    if-eqz v0, :cond_5

    .line 24
    .line 25
    div-float p1, p2, p1

    .line 26
    .line 27
    iget-boolean v1, v0, Lׅ/ql0;->B:Z

    .line 28
    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0, p2, p1}, Lׅ/ql0;->у(FF)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    invoke-virtual {v0}, Lׅ/ql0;->Х()V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    invoke-virtual {p0}, Lׅ/w;->Р()Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_3

    .line 44
    .line 45
    invoke-static {p0, p1}, Lׅ/w;->К(Lׅ/w;F)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    const/4 p1, 0x6

    .line 50
    iput p1, p0, Lׅ/w;->K:I

    .line 51
    .line 52
    :goto_0
    iget-object p1, p0, Lׅ/w;->Р:Lׅ/p51;

    .line 53
    .line 54
    instance-of p2, p1, Lׅ/n61;

    .line 55
    .line 56
    if-eqz p2, :cond_4

    .line 57
    .line 58
    move-object v1, p1

    .line 59
    check-cast v1, Lׅ/n61;

    .line 60
    .line 61
    :cond_4
    if-eqz v1, :cond_5

    .line 62
    .line 63
    invoke-interface {v1}, Lׅ/n61;->о()V

    .line 64
    .line 65
    .line 66
    :cond_5
    return-void
.end method

.method public final O(II)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/w;->A:Lׅ/v;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/u61;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lׅ/u61;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-interface {v0, p1, p2}, Lׅ/u61;->O(II)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_1
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method public final P()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/w;->c:Lׅ/ql0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/ql0;->А()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lׅ/w;->c:Lׅ/ql0;

    .line 10
    .line 11
    return-void
.end method

.method public final X()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/w;->Р:Lׅ/p51;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/w;->e:Lׅ/u;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lׅ/b22;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 8
    .line 9
    .line 10
    :cond_0
    iget v0, p0, Lׅ/w;->K:I

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput v0, p0, Lׅ/w;->K:I

    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final a(Z)Z
    .locals 0

    .line 1
    iget p1, p0, Lׅ/w;->K:I

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    return p1

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    return p1
.end method

.method public final c()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/w;->x()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final p(FFFFLandroid/graphics/PointF;)V
    .locals 9

    .line 1
    iget-object p1, p0, Lׅ/w;->Р:Lׅ/p51;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object p2, p0, Lׅ/w;->A:Lׅ/v;

    .line 7
    .line 8
    iget-boolean v0, p0, Lׅ/w;->С:Z

    .line 9
    .line 10
    if-eqz v0, :cond_5

    .line 11
    .line 12
    iget p1, p5, Landroid/graphics/PointF;->y:F

    .line 13
    .line 14
    sub-float p1, p4, p1

    .line 15
    .line 16
    iget-object p3, p0, Lׅ/w;->c:Lׅ/ql0;

    .line 17
    .line 18
    if-eqz p3, :cond_4

    .line 19
    .line 20
    if-nez p2, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    check-cast p2, Lׅ/qt1;

    .line 24
    .line 25
    invoke-interface {p2}, Lׅ/qt1;->О()F

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    iget p5, p0, Lׅ/w;->C:F

    .line 30
    .line 31
    sub-float/2addr p4, p5

    .line 32
    div-float/2addr p4, p2

    .line 33
    div-float/2addr p1, p2

    .line 34
    invoke-static {p4}, Ljava/lang/Float;->isNaN(F)Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    if-nez p2, :cond_4

    .line 39
    .line 40
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    if-eqz p2, :cond_2

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    iget-boolean p2, p3, Lׅ/ql0;->B:Z

    .line 48
    .line 49
    if-nez p2, :cond_3

    .line 50
    .line 51
    invoke-virtual {p3, p1}, Lׅ/ql0;->О(F)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_3
    invoke-virtual {p3, p1, p4}, Lׅ/ql0;->p(FF)V

    .line 56
    .line 57
    .line 58
    :cond_4
    :goto_0
    return-void

    .line 59
    :cond_5
    iget p5, p5, Landroid/graphics/PointF;->x:F

    .line 60
    .line 61
    sub-float p5, p3, p5

    .line 62
    .line 63
    const/4 v0, 0x1

    .line 64
    const/4 v1, 0x0

    .line 65
    if-eqz p2, :cond_c

    .line 66
    .line 67
    invoke-interface {p2}, Lׅ/sz0;->х()I

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    invoke-interface {p2}, Lׅ/sz0;->P()I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    and-int/lit16 v2, v4, 0x1000

    .line 76
    .line 77
    if-eqz v2, :cond_6

    .line 78
    .line 79
    const/4 v8, 0x0

    .line 80
    goto :goto_1

    .line 81
    :cond_6
    move v8, p5

    .line 82
    :goto_1
    if-eqz v3, :cond_b

    .line 83
    .line 84
    iget-boolean v2, p0, Lׅ/w;->o:Z

    .line 85
    .line 86
    if-nez v2, :cond_7

    .line 87
    .line 88
    iput-boolean v0, p0, Lׅ/w;->o:Z

    .line 89
    .line 90
    int-to-float v2, v3

    .line 91
    iput v3, p0, Lׅ/w;->b:I

    .line 92
    .line 93
    move v7, v2

    .line 94
    goto :goto_2

    .line 95
    :cond_7
    iget v2, p0, Lׅ/w;->b:I

    .line 96
    .line 97
    int-to-float v2, v2

    .line 98
    add-float/2addr v2, v8

    .line 99
    float-to-int v2, v2

    .line 100
    iput v2, p0, Lׅ/w;->b:I

    .line 101
    .line 102
    move v7, v8

    .line 103
    :goto_2
    iget-object v2, p0, Lׅ/w;->Р:Lׅ/p51;

    .line 104
    .line 105
    instance-of v5, v2, Lׅ/n61;

    .line 106
    .line 107
    if-eqz v5, :cond_8

    .line 108
    .line 109
    check-cast v2, Lׅ/n61;

    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_8
    const/4 v2, 0x0

    .line 113
    :goto_3
    if-eqz v2, :cond_9

    .line 114
    .line 115
    move v5, p3

    .line 116
    move v6, p4

    .line 117
    invoke-interface/range {v2 .. v7}, Lׅ/n61;->р(IIFFF)V

    .line 118
    .line 119
    .line 120
    :cond_9
    invoke-interface {p2}, Lׅ/sz0;->Х()I

    .line 121
    .line 122
    .line 123
    move-result p2

    .line 124
    if-lez v3, :cond_a

    .line 125
    .line 126
    cmpl-float p3, v8, v1

    .line 127
    .line 128
    if-lez p3, :cond_a

    .line 129
    .line 130
    invoke-virtual {p0, v3, p2, p5}, Lׅ/w;->A(IIF)F

    .line 131
    .line 132
    .line 133
    move-result p5

    .line 134
    goto :goto_4

    .line 135
    :cond_a
    if-gez v3, :cond_c

    .line 136
    .line 137
    cmpg-float p3, v8, v1

    .line 138
    .line 139
    if-gez p3, :cond_c

    .line 140
    .line 141
    invoke-virtual {p0, v3, p2, p5}, Lׅ/w;->A(IIF)F

    .line 142
    .line 143
    .line 144
    move-result p5

    .line 145
    goto :goto_4

    .line 146
    :cond_b
    const/4 p2, 0x0

    .line 147
    iput-boolean p2, p0, Lׅ/w;->o:Z

    .line 148
    .line 149
    :cond_c
    :goto_4
    invoke-interface {p1, p5, v1, v0}, Lׅ/en1;->у(FFI)V

    .line 150
    .line 151
    .line 152
    return-void
.end method

.method public final x()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/w;->Р:Lׅ/p51;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/w;->d:Lׅ/u;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lׅ/b22;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 8
    .line 9
    .line 10
    :cond_0
    iget v0, p0, Lׅ/w;->K:I

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-eq v0, v1, :cond_3

    .line 14
    .line 15
    const/4 v1, 0x4

    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v1, 0x2

    .line 20
    if-ne v0, v1, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0}, Lׅ/w;->X()V

    .line 23
    .line 24
    .line 25
    :cond_2
    return-void

    .line 26
    :cond_3
    :goto_0
    const/4 v0, 0x0

    .line 27
    iput v0, p0, Lׅ/w;->K:I

    .line 28
    .line 29
    return-void
.end method

.method public final y(II)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/w;->A:Lׅ/v;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/u61;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lׅ/u61;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-interface {v0, p1, p2}, Lׅ/u61;->y(II)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_1
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method public final А(Lׅ/l61;)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/w;->K:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0, p1, v1}, Lׅ/w;->у(FLׅ/l61;Z)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget p1, p0, Lׅ/w;->K:I

    .line 11
    .line 12
    const/4 v0, 0x6

    .line 13
    if-ne p1, v0, :cond_1

    .line 14
    .line 15
    iput v1, p0, Lׅ/w;->K:I

    .line 16
    .line 17
    :cond_1
    return-void
.end method

.method public final В(ILׅ/q51;)V
    .locals 10

    .line 1
    iget-object p2, p0, Lׅ/w;->Р:Lׅ/p51;

    .line 2
    .line 3
    iget-object v2, p0, Lׅ/w;->A:Lׅ/v;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    if-nez v2, :cond_1

    .line 8
    .line 9
    :cond_0
    :goto_0
    move-object v0, p0

    .line 10
    goto/16 :goto_8

    .line 11
    .line 12
    :cond_1
    invoke-interface {p2}, Lׅ/b22;->v()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_2
    invoke-interface {p2, v2}, Lׅ/p51;->r0(Lׅ/q51;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x1

    .line 24
    const/4 v7, 0x0

    .line 25
    if-ltz p1, :cond_4

    .line 26
    .line 27
    if-nez v0, :cond_3

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_3
    if-lt p1, v0, :cond_5

    .line 31
    .line 32
    add-int/lit8 p1, v0, -0x1

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_4
    :goto_1
    const/4 p1, 0x0

    .line 36
    :cond_5
    :goto_2
    invoke-interface {p2}, Lׅ/p51;->X()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const/4 v3, 0x0

    .line 41
    if-ne p1, v0, :cond_7

    .line 42
    .line 43
    invoke-interface {v2}, Lׅ/ys1;->p()F

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    cmpg-float v4, v4, v3

    .line 48
    .line 49
    if-nez v4, :cond_6

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_6
    iget v4, p0, Lׅ/w;->K:I

    .line 53
    .line 54
    if-eqz v4, :cond_7

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_7
    instance-of v4, p2, Landroid/view/ViewGroup;

    .line 58
    .line 59
    const/4 v8, 0x0

    .line 60
    if-eqz v4, :cond_8

    .line 61
    .line 62
    move-object v4, p2

    .line 63
    check-cast v4, Landroid/view/ViewGroup;

    .line 64
    .line 65
    invoke-virtual {v4}, Landroid/view/ViewGroup;->getFocusedChild()Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    goto :goto_3

    .line 70
    :cond_8
    move-object v4, v8

    .line 71
    :goto_3
    if-eqz v4, :cond_9

    .line 72
    .line 73
    const/4 v6, 0x1

    .line 74
    goto :goto_4

    .line 75
    :cond_9
    const/4 v6, 0x0

    .line 76
    :goto_4
    invoke-virtual {p0}, Lׅ/w;->x()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Lׅ/w;->X()V

    .line 80
    .line 81
    .line 82
    sub-int v9, p1, v0

    .line 83
    .line 84
    const/4 v0, 0x2

    .line 85
    if-gt v9, v0, :cond_d

    .line 86
    .line 87
    const/4 v0, -0x2

    .line 88
    if-lt v9, v0, :cond_d

    .line 89
    .line 90
    invoke-interface {v2}, Lׅ/ys1;->p()F

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v9, :cond_a

    .line 95
    .line 96
    int-to-float v1, v9

    .line 97
    add-float/2addr v1, v0

    .line 98
    invoke-interface {v2, p1, v1}, Lׅ/ys1;->Р(IF)V

    .line 99
    .line 100
    .line 101
    :cond_a
    const p1, 0x3dcccccd    # 0.1f

    .line 102
    .line 103
    .line 104
    cmpl-float p1, v0, p1

    .line 105
    .line 106
    if-gtz p1, :cond_c

    .line 107
    .line 108
    const p1, -0x42333333    # -0.1f

    .line 109
    .line 110
    .line 111
    cmpg-float p1, v0, p1

    .line 112
    .line 113
    if-gez p1, :cond_b

    .line 114
    .line 115
    goto :goto_5

    .line 116
    :cond_b
    const/4 v4, 0x0

    .line 117
    goto :goto_6

    .line 118
    :cond_c
    :goto_5
    iget v3, p0, Lׅ/w;->y:F

    .line 119
    .line 120
    move v4, v3

    .line 121
    :goto_6
    iget v3, p0, Lׅ/w;->a:F

    .line 122
    .line 123
    const/4 v5, 0x1

    .line 124
    const/4 v1, 0x0

    .line 125
    move-object v0, p0

    .line 126
    invoke-virtual/range {v0 .. v6}, Lׅ/w;->Н(FLׅ/v;FFZZ)V

    .line 127
    .line 128
    .line 129
    if-eqz v9, :cond_e

    .line 130
    .line 131
    invoke-interface {p2, v7, v7}, Lׅ/p51;->Y0(IZ)Z

    .line 132
    .line 133
    .line 134
    goto :goto_7

    .line 135
    :cond_d
    move-object v0, p0

    .line 136
    invoke-interface {p2, p1}, Lׅ/p51;->A(I)V

    .line 137
    .line 138
    .line 139
    :cond_e
    :goto_7
    if-eqz v6, :cond_10

    .line 140
    .line 141
    iget-object p1, v0, Lׅ/w;->Р:Lׅ/p51;

    .line 142
    .line 143
    instance-of p2, p1, Lׅ/m61;

    .line 144
    .line 145
    if-eqz p2, :cond_f

    .line 146
    .line 147
    move-object v8, p1

    .line 148
    check-cast v8, Lׅ/m61;

    .line 149
    .line 150
    :cond_f
    if-eqz v8, :cond_10

    .line 151
    .line 152
    check-cast v8, Lcom/maxmpz/widget/list/PowerList;

    .line 153
    .line 154
    iget-object p1, v8, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 155
    .line 156
    invoke-virtual {p1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 157
    .line 158
    .line 159
    move-result-object p2

    .line 160
    invoke-virtual {v8}, Lcom/maxmpz/widget/list/PowerList;->X()I

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    invoke-virtual {p1, p2, v1}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    if-eqz p1, :cond_10

    .line 169
    .line 170
    iget-object p1, p1, Lׅ/s51;->A:Landroid/view/View;

    .line 171
    .line 172
    if-eqz p1, :cond_10

    .line 173
    .line 174
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 175
    .line 176
    .line 177
    :cond_10
    :goto_8
    return-void
.end method

.method public final Н(FLׅ/v;FFZZ)V
    .locals 11

    .line 1
    invoke-interface {p2}, Lׅ/ys1;->p()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    cmpg-float v2, v0, v1

    .line 7
    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    goto/16 :goto_5

    .line 11
    .line 12
    :cond_0
    invoke-interface {p2}, Lׅ/ys1;->К()F

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x1

    .line 18
    cmpl-float v4, v0, v1

    .line 19
    .line 20
    if-lez v4, :cond_1

    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v4, 0x0

    .line 25
    :goto_0
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    float-to-double v5, v0

    .line 30
    invoke-static {v5, v6}, Ljava/lang/Math;->floor(D)D

    .line 31
    .line 32
    .line 33
    move-result-wide v5

    .line 34
    double-to-float v5, v5

    .line 35
    sub-float v5, v0, v5

    .line 36
    .line 37
    iget v6, p0, Lׅ/w;->x:F

    .line 38
    .line 39
    cmpg-float v7, v6, v1

    .line 40
    .line 41
    if-nez v7, :cond_2

    .line 42
    .line 43
    const/4 v2, 0x1

    .line 44
    :cond_2
    if-nez v2, :cond_4

    .line 45
    .line 46
    cmpg-float v7, p1, v1

    .line 47
    .line 48
    if-nez v7, :cond_3

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    const v7, 0x3f7fbe77    # 0.999f

    .line 52
    .line 53
    .line 54
    cmpg-float v7, v5, v7

    .line 55
    .line 56
    if-gez v7, :cond_4

    .line 57
    .line 58
    mul-float v6, v6, v5

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_4
    :goto_1
    const/4 v6, 0x0

    .line 62
    :goto_2
    if-eqz v4, :cond_5

    .line 63
    .line 64
    cmpg-float v5, p1, v1

    .line 65
    .line 66
    if-ltz v5, :cond_6

    .line 67
    .line 68
    :cond_5
    if-nez v4, :cond_7

    .line 69
    .line 70
    cmpl-float v5, p1, v1

    .line 71
    .line 72
    if-lez v5, :cond_7

    .line 73
    .line 74
    :cond_6
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    const v5, 0x3e4ccccd    # 0.2f

    .line 79
    .line 80
    .line 81
    mul-float p1, p1, v5

    .line 82
    .line 83
    add-float/2addr p1, v1

    .line 84
    if-nez v2, :cond_8

    .line 85
    .line 86
    const v2, 0x3c23d70a    # 0.01f

    .line 87
    .line 88
    .line 89
    mul-float v2, v2, p1

    .line 90
    .line 91
    add-float/2addr v6, v2

    .line 92
    goto :goto_3

    .line 93
    :cond_7
    const/4 p1, 0x0

    .line 94
    :cond_8
    :goto_3
    add-float/2addr v6, p4

    .line 95
    mul-float v0, v0, p2

    .line 96
    .line 97
    add-float/2addr v0, v6

    .line 98
    float-to-double v5, v0

    .line 99
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 100
    .line 101
    .line 102
    move-result p2

    .line 103
    mul-float p2, p2, v1

    .line 104
    .line 105
    float-to-double v0, p2

    .line 106
    mul-double v7, v5, v5

    .line 107
    .line 108
    mul-double v9, v0, v0

    .line 109
    .line 110
    add-double/2addr v9, v7

    .line 111
    invoke-static {v9, v10}, Ljava/lang/Math;->sqrt(D)D

    .line 112
    .line 113
    .line 114
    move-result-wide v7

    .line 115
    float-to-double p2, p3

    .line 116
    div-double/2addr v7, p2

    .line 117
    float-to-double p1, p1

    .line 118
    add-double/2addr v7, p1

    .line 119
    if-eqz p5, :cond_9

    .line 120
    .line 121
    iget-object p1, p0, Lׅ/w;->p:Lׅ/lg0;

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_9
    iget-object p1, p0, Lׅ/w;->О:Lׅ/og0;

    .line 125
    .line 126
    :goto_4
    iput-object p1, p0, Lׅ/w;->о:Lׅ/kg0;

    .line 127
    .line 128
    double-to-float p2, v5

    .line 129
    double-to-float p3, v0

    .line 130
    double-to-float p4, v7

    .line 131
    invoke-interface {p1, p2, p3, p4, v4}, Lׅ/kg0;->B(FFFZ)V

    .line 132
    .line 133
    .line 134
    iput v3, p0, Lׅ/w;->K:I

    .line 135
    .line 136
    move/from16 p1, p6

    .line 137
    .line 138
    iput-boolean p1, p0, Lׅ/w;->H:Z

    .line 139
    .line 140
    iget-object p1, p0, Lׅ/w;->Р:Lׅ/p51;

    .line 141
    .line 142
    if-eqz p1, :cond_a

    .line 143
    .line 144
    iget-object p2, p0, Lׅ/w;->d:Lׅ/u;

    .line 145
    .line 146
    invoke-interface {p1, p2}, Lׅ/b22;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 147
    .line 148
    .line 149
    invoke-interface {p1, p2}, Lׅ/b22;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 150
    .line 151
    .line 152
    :cond_a
    :goto_5
    return-void
.end method

.method public final О(Lׅ/l61;)V
    .locals 0

    .line 1
    iget p1, p0, Lׅ/w;->K:I

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-static {p0, p1}, Lׅ/w;->К(Lׅ/w;F)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final Р()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/w;->A:Lׅ/v;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    invoke-interface {v0}, Lׅ/sz0;->х()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-eqz v2, :cond_2

    .line 11
    .line 12
    invoke-interface {v0}, Lׅ/ys1;->p()F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget v3, p0, Lׅ/w;->P:F

    .line 21
    .line 22
    cmpl-float v0, v0, v3

    .line 23
    .line 24
    if-lez v0, :cond_2

    .line 25
    .line 26
    iget-object v0, p0, Lׅ/w;->Р:Lׅ/p51;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    if-gez v2, :cond_0

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v2, -0x1

    .line 35
    :goto_0
    invoke-interface {v0, v2, v1}, Lׅ/p51;->Y0(IZ)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    :cond_1
    const/4 v0, 0x0

    .line 42
    return v0

    .line 43
    :cond_2
    return v1
.end method

.method public final Х(Lׅ/b22;)V
    .locals 0

    .line 1
    check-cast p1, Lׅ/p51;

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/w;->Р:Lׅ/p51;

    .line 4
    .line 5
    return-void
.end method

.method public final о()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/w;->c:Lׅ/ql0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/w;->P()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0}, Lׅ/w;->x()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/w;->X()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lׅ/w;->Р:Lׅ/p51;

    .line 15
    .line 16
    instance-of v1, v0, Lׅ/n61;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    check-cast v0, Lׅ/n61;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    :goto_0
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-interface {v0}, Lׅ/n61;->о()V

    .line 27
    .line 28
    .line 29
    :cond_2
    return-void
.end method

.method public final у(FLׅ/l61;Z)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lׅ/w;->x()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/w;->X()V

    .line 5
    .line 6
    .line 7
    iget-object v2, p0, Lׅ/w;->A:Lׅ/v;

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/w;->Р:Lׅ/p51;

    .line 10
    .line 11
    if-eqz v2, :cond_9

    .line 12
    .line 13
    if-eqz v0, :cond_9

    .line 14
    .line 15
    invoke-interface {v2}, Lׅ/v;->o()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_9

    .line 20
    .line 21
    const v1, 0x38d1b717    # 1.0E-4f

    .line 22
    .line 23
    .line 24
    mul-float v1, v1, p1

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    if-eqz p3, :cond_5

    .line 28
    .line 29
    invoke-interface {v0, v2}, Lׅ/p51;->r0(Lׅ/q51;)I

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    invoke-interface {v2}, Lׅ/ys1;->p()F

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    float-to-int v4, v0

    .line 38
    neg-int v4, v4

    .line 39
    int-to-float v5, v3

    .line 40
    rem-float/2addr v0, v5

    .line 41
    iget-object v5, p0, Lׅ/w;->A:Lׅ/v;

    .line 42
    .line 43
    const/4 v6, 0x0

    .line 44
    if-eqz v5, :cond_0

    .line 45
    .line 46
    invoke-interface {v5}, Lׅ/ys1;->H()I

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    invoke-interface {v5}, Lׅ/sz0;->P()I

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    const/4 v5, 0x0

    .line 56
    const/4 v7, 0x0

    .line 57
    :goto_0
    add-int/2addr v7, v4

    .line 58
    add-float/2addr v1, v0

    .line 59
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    iget v4, p0, Lׅ/w;->р:F

    .line 64
    .line 65
    cmpl-float v1, v1, v4

    .line 66
    .line 67
    if-ltz v1, :cond_2

    .line 68
    .line 69
    const/4 v1, 0x0

    .line 70
    const/high16 v4, 0x3f800000    # 1.0f

    .line 71
    .line 72
    cmpl-float v1, v0, v1

    .line 73
    .line 74
    if-lez v1, :cond_1

    .line 75
    .line 76
    add-int/lit8 v7, v7, -0x1

    .line 77
    .line 78
    and-int/lit8 v1, v5, 0x1

    .line 79
    .line 80
    if-nez v1, :cond_2

    .line 81
    .line 82
    if-ltz v7, :cond_2

    .line 83
    .line 84
    sub-float/2addr v0, v4

    .line 85
    goto :goto_1

    .line 86
    :cond_1
    and-int/lit8 v1, v5, 0x10

    .line 87
    .line 88
    if-nez v1, :cond_2

    .line 89
    .line 90
    add-int/lit8 v7, v7, 0x1

    .line 91
    .line 92
    if-ge v7, p3, :cond_2

    .line 93
    .line 94
    add-float/2addr v0, v4

    .line 95
    :cond_2
    :goto_1
    if-gez v7, :cond_3

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_3
    if-lt v7, p3, :cond_4

    .line 99
    .line 100
    add-int/lit8 v6, p3, -0x1

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_4
    move v6, v7

    .line 104
    :goto_2
    invoke-interface {v2, v6, v0}, Lׅ/ys1;->Р(IF)V

    .line 105
    .line 106
    .line 107
    :cond_5
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 108
    .line 109
    .line 110
    move-result p2

    .line 111
    if-eqz p2, :cond_8

    .line 112
    .line 113
    if-eq p2, v3, :cond_7

    .line 114
    .line 115
    const/4 p3, 0x2

    .line 116
    if-ne p2, p3, :cond_6

    .line 117
    .line 118
    iget p2, p0, Lׅ/w;->с:F

    .line 119
    .line 120
    const/high16 p3, 0x3fc00000    # 1.5f

    .line 121
    .line 122
    mul-float p2, p2, p3

    .line 123
    .line 124
    :goto_3
    move v3, p2

    .line 125
    goto :goto_4

    .line 126
    :cond_6
    new-instance p1, Lׅ/zm;

    .line 127
    .line 128
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 129
    .line 130
    .line 131
    throw p1

    .line 132
    :cond_7
    const p2, 0x3dcccccd    # 0.1f

    .line 133
    .line 134
    .line 135
    const v3, 0x3dcccccd    # 0.1f

    .line 136
    .line 137
    .line 138
    goto :goto_4

    .line 139
    :cond_8
    iget p2, p0, Lׅ/w;->с:F

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :goto_4
    const/4 v5, 0x0

    .line 143
    const/4 v6, 0x0

    .line 144
    const/4 v4, 0x0

    .line 145
    move-object v0, p0

    .line 146
    move v1, p1

    .line 147
    invoke-virtual/range {v0 .. v6}, Lׅ/w;->Н(FLׅ/v;FFZZ)V

    .line 148
    .line 149
    .line 150
    :cond_9
    return-void
.end method

.method public final х()Lׅ/qo;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/w;->B:Lׅ/qo;

    .line 2
    .line 3
    return-object v0
.end method
