.class public Lׅ/P;
.super Lׅ/rj0;
.source "_"

# interfaces
.implements Lׅ/oj0;
.implements Lׅ/kj0;
.implements Lׅ/mj0;
.implements Lׅ/qj0;
.implements Lׅ/lj0;
.implements Lׅ/v;
.implements Lׅ/z71;
.implements Lׅ/bv1;
.implements Lׅ/vu0;
.implements Lׅ/lo1;
.implements Lׅ/ju1;


# instance fields
.field public final C:I

.field public D:I

.field public final E:I

.field public F:F

.field public G:Z

.field public I:Lׅ/ol0;

.field public J:Lׅ/x61;

.field public L:Lׅ/x61;

.field public M:F

.field public N:F

.field public final O:I

.field public final P:F

.field public Q:I

.field public R:F

.field public S:F

.field public T:Z

.field public U:Z

.field public V:Z

.field public W:Z

.field public final Y:Z

.field public final Z:Z

.field public final a:I

.field public final b:F

.field public final c:I

.field public final d:Z

.field public final e:F

.field public final f:Z

.field public final g:F

.field public final h:Z

.field public final i:F

.field public final j:F

.field public final k:F

.field public final l:F

.field public m:F

.field public n:F

.field public final o:I

.field public final p:I

.field public q:I

.field public r:I

.field public s:F

.field public t:F

.field public final u:[Lׅ/x61;

.field public v:I

.field public w:F

.field public z:F

.field public final О:I

.field public final С:I

.field public final о:I

.field public final р:I

.field public final с:I


# direct methods
.method public constructor <init>(IFIIIIIIIIIIIIFZFZFZFFFF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lׅ/rj0;-><init>()V

    .line 2
    iput p2, p0, Lׅ/P;->P:F

    .line 3
    iput p3, p0, Lׅ/P;->р:I

    .line 4
    iput p4, p0, Lׅ/P;->p:I

    .line 5
    iput p5, p0, Lׅ/P;->О:I

    .line 6
    iput p7, p0, Lׅ/P;->O:I

    .line 7
    iput p8, p0, Lׅ/P;->о:I

    .line 8
    iput p9, p0, Lׅ/P;->o:I

    .line 9
    iput p10, p0, Lׅ/P;->C:I

    .line 10
    iput p11, p0, Lׅ/P;->С:I

    .line 11
    iput p12, p0, Lׅ/P;->c:I

    .line 12
    iput p13, p0, Lׅ/P;->с:I

    .line 13
    iput p14, p0, Lׅ/P;->a:I

    .line 14
    iput p15, p0, Lׅ/P;->b:F

    move/from16 p2, p16

    .line 15
    iput-boolean p2, p0, Lׅ/P;->d:Z

    move/from16 p2, p17

    .line 16
    iput p2, p0, Lׅ/P;->e:F

    move/from16 p2, p18

    .line 17
    iput-boolean p2, p0, Lׅ/P;->f:Z

    move/from16 p2, p19

    .line 18
    iput p2, p0, Lׅ/P;->g:F

    move/from16 p2, p20

    .line 19
    iput-boolean p2, p0, Lׅ/P;->h:Z

    move/from16 p2, p21

    .line 20
    iput p2, p0, Lׅ/P;->i:F

    move/from16 p2, p22

    .line 21
    iput p2, p0, Lׅ/P;->j:F

    move/from16 p2, p23

    .line 22
    iput p2, p0, Lׅ/P;->k:F

    move/from16 p2, p24

    .line 23
    iput p2, p0, Lׅ/P;->l:F

    const/high16 p2, 0x3f800000    # 1.0f

    .line 24
    iput p2, p0, Lׅ/P;->s:F

    .line 25
    new-instance p2, Lׅ/x61;

    const/4 p3, 0x1

    invoke-direct {p2, p3}, Lׅ/x61;-><init>(Z)V

    .line 26
    new-instance p4, Lׅ/x61;

    invoke-direct {p4, p3}, Lׅ/x61;-><init>(Z)V

    .line 27
    new-instance p5, Lׅ/x61;

    invoke-direct {p5, p3}, Lׅ/x61;-><init>(Z)V

    const/4 p7, 0x3

    new-array p7, p7, [Lׅ/x61;

    const/4 p8, 0x0

    aput-object p2, p7, p8

    aput-object p4, p7, p3

    const/4 p2, 0x2

    aput-object p5, p7, p2

    .line 28
    iput-object p7, p0, Lׅ/P;->u:[Lׅ/x61;

    .line 29
    invoke-static {p1, p3}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Lׅ/P;->E:I

    and-int/lit8 p1, p6, 0x1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 30
    :goto_0
    iput-boolean p1, p0, Lׅ/P;->Y:Z

    and-int/lit8 p1, p6, 0x2

    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    const/4 p3, 0x0

    .line 31
    :goto_1
    iput-boolean p3, p0, Lׅ/P;->Z:Z

    .line 32
    aget-object p1, p7, p2

    iput-object p1, p0, Lׅ/rj0;->Р:Lׅ/x61;

    return-void
.end method


# virtual methods
.method public final D(IIILׅ/vj0;)V
    .locals 1

    .line 1
    invoke-virtual {p4, p0, p2}, Lׅ/vj0;->y(Lׅ/rj0;I)Lׅ/x61;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    if-nez p4, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p4, p1}, Lׅ/x61;->B(I)Lׅ/sj0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p2, p3, p1}, Lׅ/P;->w(IILׅ/sj0;)F

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iget-object p2, p0, Lׅ/P;->L:Lׅ/x61;

    .line 17
    .line 18
    if-nez p2, :cond_2

    .line 19
    .line 20
    const p2, -0x408872b0    # -0.967f

    .line 21
    .line 22
    .line 23
    cmpl-float p2, p1, p2

    .line 24
    .line 25
    if-lez p2, :cond_2

    .line 26
    .line 27
    const p2, 0x3f778d50    # 0.967f

    .line 28
    .line 29
    .line 30
    cmpg-float p3, p1, p2

    .line 31
    .line 32
    if-gez p3, :cond_2

    .line 33
    .line 34
    iget-object p3, p0, Lׅ/P;->J:Lׅ/x61;

    .line 35
    .line 36
    const v0, 0x3d072b02    # 0.033f

    .line 37
    .line 38
    .line 39
    if-nez p3, :cond_1

    .line 40
    .line 41
    iput-object p4, p0, Lׅ/P;->J:Lׅ/x61;

    .line 42
    .line 43
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    sub-float/2addr p1, v0

    .line 48
    div-float/2addr p1, p2

    .line 49
    iput p1, p0, Lׅ/P;->M:F

    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    iput-object p4, p0, Lׅ/P;->L:Lׅ/x61;

    .line 53
    .line 54
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    sub-float/2addr p1, v0

    .line 59
    div-float/2addr p1, p2

    .line 60
    iput p1, p0, Lׅ/P;->N:F

    .line 61
    .line 62
    :cond_2
    :goto_0
    return-void
.end method

.method public final H()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/P;->q:I

    .line 2
    .line 3
    return v0
.end method

.method public final K()F
    .locals 1

    .line 1
    iget v0, p0, Lׅ/P;->s:F

    .line 2
    .line 3
    return v0
.end method

.method public final O(II)Z
    .locals 2

    .line 1
    iget-object p1, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    iget p1, p1, Landroid/graphics/Rect;->top:I

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/rj0;->X:Landroid/graphics/Rect;

    .line 6
    .line 7
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 8
    .line 9
    add-int/2addr p1, v0

    .line 10
    iget v0, p0, Lׅ/P;->о:I

    .line 11
    .line 12
    add-int/2addr p1, v0

    .line 13
    iget v0, p0, Lׅ/P;->c:I

    .line 14
    .line 15
    add-int/2addr p1, v0

    .line 16
    iget v0, p0, Lׅ/P;->m:F

    .line 17
    .line 18
    const/high16 v1, 0x3f000000    # 0.5f

    .line 19
    .line 20
    add-float/2addr v0, v1

    .line 21
    float-to-int v0, v0

    .line 22
    add-int/2addr p1, v0

    .line 23
    iget v0, p0, Lׅ/P;->a:I

    .line 24
    .line 25
    add-int/2addr p1, v0

    .line 26
    if-le p2, p1, :cond_0

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    return p1

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    return p1
.end method

.method public final a(IIZ)V
    .locals 6

    .line 1
    iget v1, p0, Lׅ/P;->q:I

    .line 2
    .line 3
    const/4 v4, 0x0

    .line 4
    const/4 v5, 0x0

    .line 5
    move v2, v1

    .line 6
    move-object v0, p0

    .line 7
    move v3, p2

    .line 8
    invoke-virtual/range {v0 .. v5}, Lׅ/P;->u(IIIII)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final c(FFF)V
    .locals 0

    .line 1
    const/4 p1, 0x4

    .line 2
    iput p1, p0, Lׅ/P;->Q:I

    .line 3
    .line 4
    iput p3, p0, Lׅ/P;->R:F

    .line 5
    .line 6
    return-void
.end method

.method public final c0(Lׅ/uu0;Lׅ/f71;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/P;->J:Lׅ/x61;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v2, p0, Lׅ/P;->L:Lׅ/x61;

    .line 7
    .line 8
    if-eqz v2, :cond_1

    .line 9
    .line 10
    iget v0, p0, Lׅ/P;->M:F

    .line 11
    .line 12
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v2, p0, Lׅ/P;->N:F

    .line 17
    .line 18
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    cmpg-float v0, v0, v2

    .line 23
    .line 24
    if-gez v0, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, Lׅ/P;->J:Lׅ/x61;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Lׅ/P;->L:Lׅ/x61;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    if-eqz v0, :cond_5

    .line 33
    .line 34
    :goto_0
    if-eqz v0, :cond_2

    .line 35
    .line 36
    iget-object v2, v0, Lׅ/x61;->A:Landroid/view/View;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    const/4 v2, 0x0

    .line 40
    :goto_1
    instance-of v3, v2, Lׅ/vu0;

    .line 41
    .line 42
    if-eqz v3, :cond_3

    .line 43
    .line 44
    check-cast v2, Lׅ/vu0;

    .line 45
    .line 46
    invoke-interface {v2, p1, p2}, Lׅ/vu0;->c0(Lׅ/uu0;Lׅ/f71;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_3
    instance-of v2, p2, Lׅ/xc;

    .line 51
    .line 52
    if-eqz v2, :cond_4

    .line 53
    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    check-cast p2, Lׅ/xc;

    .line 57
    .line 58
    iget v0, v0, Lׅ/x61;->В:I

    .line 59
    .line 60
    invoke-virtual {p2, v0, p1}, Lׅ/xc;->t(ILׅ/uu0;)I

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_4
    iput v1, p1, Lׅ/uu0;->B:I

    .line 65
    .line 66
    return-void

    .line 67
    :cond_5
    iput v1, p1, Lׅ/uu0;->B:I

    .line 68
    .line 69
    return-void
.end method

.method public final e()[Lׅ/x61;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/P;->u:[Lׅ/x61;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Landroid/graphics/Rect;)V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/P;->w:F

    .line 2
    .line 3
    iget v1, p0, Lׅ/P;->z:F

    .line 4
    .line 5
    sub-float/2addr v0, v1

    .line 6
    const/high16 v1, 0x3f000000    # 0.5f

    .line 7
    .line 8
    add-float v2, v0, v1

    .line 9
    .line 10
    float-to-int v2, v2

    .line 11
    iget v3, p0, Lׅ/P;->С:I

    .line 12
    .line 13
    sub-int/2addr v2, v3

    .line 14
    iput v2, p1, Landroid/graphics/Rect;->left:I

    .line 15
    .line 16
    iget v2, p0, Lׅ/P;->m:F

    .line 17
    .line 18
    add-float/2addr v0, v2

    .line 19
    add-float/2addr v0, v1

    .line 20
    float-to-int v0, v0

    .line 21
    iget v3, p0, Lׅ/P;->с:I

    .line 22
    .line 23
    add-int/2addr v0, v3

    .line 24
    iput v0, p1, Landroid/graphics/Rect;->right:I

    .line 25
    .line 26
    iget-object v0, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 27
    .line 28
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 29
    .line 30
    iget-object v3, p0, Lׅ/rj0;->X:Landroid/graphics/Rect;

    .line 31
    .line 32
    iget v3, v3, Landroid/graphics/Rect;->top:I

    .line 33
    .line 34
    add-int/2addr v0, v3

    .line 35
    iget v3, p0, Lׅ/P;->о:I

    .line 36
    .line 37
    add-int/2addr v0, v3

    .line 38
    iput v0, p1, Landroid/graphics/Rect;->top:I

    .line 39
    .line 40
    iget v3, p0, Lׅ/P;->c:I

    .line 41
    .line 42
    add-int/2addr v0, v3

    .line 43
    add-float/2addr v2, v1

    .line 44
    float-to-int v1, v2

    .line 45
    add-int/2addr v0, v1

    .line 46
    iget v1, p0, Lׅ/P;->a:I

    .line 47
    .line 48
    add-int/2addr v0, v1

    .line 49
    iput v0, p1, Landroid/graphics/Rect;->bottom:I

    .line 50
    .line 51
    return-void
.end method

.method public final h(IIIILׅ/vj0;)V
    .locals 9

    .line 1
    const/4 v6, 0x0

    .line 2
    if-nez p4, :cond_2

    .line 3
    .line 4
    iget-object p2, p0, Lׅ/rj0;->Р:Lׅ/x61;

    .line 5
    .line 6
    if-eqz p2, :cond_1

    .line 7
    .line 8
    const/4 p3, -0x4

    .line 9
    invoke-virtual {p5, p0, p2, p3}, Lׅ/vj0;->Р(Lׅ/rj0;Lׅ/x61;I)Z

    .line 10
    .line 11
    .line 12
    iget-object p3, p2, Lׅ/x61;->A:Landroid/view/View;

    .line 13
    .line 14
    if-nez p3, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p2, p1}, Lׅ/x61;->B(I)Lׅ/sj0;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p0, p2, p3, p1, v6}, Lׅ/rj0;->i(Lׅ/x61;Landroid/view/View;Lׅ/sj0;I)V

    .line 22
    .line 23
    .line 24
    :cond_1
    :goto_0
    iget-object p1, p0, Lׅ/P;->I:Lׅ/ol0;

    .line 25
    .line 26
    if-eqz p1, :cond_18

    .line 27
    .line 28
    invoke-virtual {p1, v6}, Lׅ/ol0;->X(Z)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_2
    iget-object v0, p0, Lׅ/rj0;->Р:Lׅ/x61;

    .line 33
    .line 34
    const/4 v7, 0x1

    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    invoke-virtual {v0, v7}, Lׅ/x61;->х(Z)V

    .line 38
    .line 39
    .line 40
    :cond_3
    iget-object v0, p0, Lׅ/rj0;->y:Lׅ/i61;

    .line 41
    .line 42
    iget-wide v0, v0, Lׅ/i61;->В:D

    .line 43
    .line 44
    invoke-static {v0, v1}, Ljava/lang/Double;->isNaN(D)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_4

    .line 49
    .line 50
    invoke-static {v0, v1}, Ljava/lang/Double;->isInfinite(D)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_5

    .line 55
    .line 56
    :cond_4
    const-wide/16 v0, 0x0

    .line 57
    .line 58
    :cond_5
    double-to-float v0, v0

    .line 59
    invoke-virtual {p0}, Lׅ/P;->К()F

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    div-float/2addr v0, v1

    .line 64
    iput v0, p0, Lׅ/P;->n:F

    .line 65
    .line 66
    const v1, 0x3ac49ba6    # 0.0015f

    .line 67
    .line 68
    .line 69
    const/4 v2, 0x0

    .line 70
    cmpg-float v1, v0, v1

    .line 71
    .line 72
    if-gtz v1, :cond_6

    .line 73
    .line 74
    const v1, -0x453b645a    # -0.0015f

    .line 75
    .line 76
    .line 77
    cmpl-float v0, v0, v1

    .line 78
    .line 79
    if-ltz v0, :cond_6

    .line 80
    .line 81
    iput v2, p0, Lׅ/P;->n:F

    .line 82
    .line 83
    :cond_6
    iget v0, p0, Lׅ/P;->q:I

    .line 84
    .line 85
    if-gez v0, :cond_7

    .line 86
    .line 87
    const/4 v0, 0x0

    .line 88
    goto :goto_1

    .line 89
    :cond_7
    if-lt v0, p4, :cond_8

    .line 90
    .line 91
    add-int/lit8 v0, p4, -0x1

    .line 92
    .line 93
    :cond_8
    :goto_1
    iget v1, p0, Lׅ/P;->n:F

    .line 94
    .line 95
    const/high16 v3, 0x3f800000    # 1.0f

    .line 96
    .line 97
    cmpg-float v3, v1, v3

    .line 98
    .line 99
    if-gez v3, :cond_9

    .line 100
    .line 101
    const/high16 v3, -0x40800000    # -1.0f

    .line 102
    .line 103
    cmpl-float v1, v1, v3

    .line 104
    .line 105
    if-lez v1, :cond_9

    .line 106
    .line 107
    const/4 v1, 0x1

    .line 108
    goto :goto_2

    .line 109
    :cond_9
    iget v1, p0, Lׅ/P;->E:I

    .line 110
    .line 111
    :goto_2
    sub-int v3, v0, v1

    .line 112
    .line 113
    if-gez v3, :cond_a

    .line 114
    .line 115
    const/4 v3, 0x0

    .line 116
    :cond_a
    add-int v4, v0, v1

    .line 117
    .line 118
    if-lt v4, p4, :cond_b

    .line 119
    .line 120
    add-int/lit8 v4, p4, -0x1

    .line 121
    .line 122
    :cond_b
    if-ne v3, p2, :cond_c

    .line 123
    .line 124
    if-eq p3, v4, :cond_d

    .line 125
    .line 126
    :cond_c
    invoke-static {p0, v3, v4}, Lׅ/yu0;->i(Lׅ/rj0;II)V

    .line 127
    .line 128
    .line 129
    :cond_d
    const/4 p2, 0x0

    .line 130
    iput-object p2, p0, Lׅ/P;->J:Lׅ/x61;

    .line 131
    .line 132
    iput-object p2, p0, Lׅ/P;->L:Lׅ/x61;

    .line 133
    .line 134
    iput v2, p0, Lׅ/P;->M:F

    .line 135
    .line 136
    iput v2, p0, Lׅ/P;->N:F

    .line 137
    .line 138
    neg-int p2, v1

    .line 139
    :goto_3
    if-gez p2, :cond_f

    .line 140
    .line 141
    add-int p3, v0, p2

    .line 142
    .line 143
    if-ltz p3, :cond_e

    .line 144
    .line 145
    if-ge p3, p4, :cond_e

    .line 146
    .line 147
    invoke-virtual {p0, p1, p3, p2, p5}, Lׅ/P;->D(IIILׅ/vj0;)V

    .line 148
    .line 149
    .line 150
    :cond_e
    add-int/lit8 p2, p2, 0x1

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_f
    if-ge v0, p4, :cond_11

    .line 154
    .line 155
    invoke-virtual {p0, p1, v0, v6, p5}, Lׅ/P;->D(IIILׅ/vj0;)V

    .line 156
    .line 157
    .line 158
    if-gt v7, v1, :cond_11

    .line 159
    .line 160
    const/4 p2, 0x1

    .line 161
    :goto_4
    add-int p3, v0, p2

    .line 162
    .line 163
    if-lt p3, p4, :cond_10

    .line 164
    .line 165
    goto :goto_5

    .line 166
    :cond_10
    invoke-virtual {p0, p1, p3, p2, p5}, Lׅ/P;->D(IIILׅ/vj0;)V

    .line 167
    .line 168
    .line 169
    if-eq p2, v1, :cond_11

    .line 170
    .line 171
    add-int/lit8 p2, p2, 0x1

    .line 172
    .line 173
    goto :goto_4

    .line 174
    :cond_11
    :goto_5
    iput v6, p0, Lׅ/rj0;->H:I

    .line 175
    .line 176
    iget p2, p0, Lׅ/P;->q:I

    .line 177
    .line 178
    sub-int/2addr p4, v7

    .line 179
    iget-object p3, p0, Lׅ/rj0;->K:Landroid/graphics/Point;

    .line 180
    .line 181
    if-ne p2, p4, :cond_13

    .line 182
    .line 183
    iget p4, p3, Landroid/graphics/Point;->x:I

    .line 184
    .line 185
    if-ltz p4, :cond_12

    .line 186
    .line 187
    if-gt p4, v7, :cond_12

    .line 188
    .line 189
    const/16 p4, 0x10

    .line 190
    .line 191
    iput p4, p0, Lׅ/rj0;->H:I

    .line 192
    .line 193
    goto :goto_6

    .line 194
    :cond_12
    if-gez p4, :cond_13

    .line 195
    .line 196
    const/16 p4, 0x24

    .line 197
    .line 198
    iput p4, p0, Lׅ/rj0;->H:I

    .line 199
    .line 200
    :cond_13
    :goto_6
    const/4 p4, 0x2

    .line 201
    if-nez p2, :cond_15

    .line 202
    .line 203
    iget p2, p3, Landroid/graphics/Point;->x:I

    .line 204
    .line 205
    if-le p2, v7, :cond_14

    .line 206
    .line 207
    iput p4, p0, Lׅ/rj0;->H:I

    .line 208
    .line 209
    goto :goto_7

    .line 210
    :cond_14
    if-ltz p2, :cond_15

    .line 211
    .line 212
    iput v7, p0, Lׅ/rj0;->H:I

    .line 213
    .line 214
    :cond_15
    :goto_7
    iget p2, p0, Lׅ/rj0;->H:I

    .line 215
    .line 216
    and-int/lit8 p3, p2, 0x2

    .line 217
    .line 218
    iget-object v8, p0, Lׅ/P;->u:[Lׅ/x61;

    .line 219
    .line 220
    if-ne p3, p4, :cond_16

    .line 221
    .line 222
    iget-boolean p2, p0, Lׅ/P;->V:Z

    .line 223
    .line 224
    if-eqz p2, :cond_17

    .line 225
    .line 226
    aget-object v1, v8, v6

    .line 227
    .line 228
    const/4 v3, -0x1

    .line 229
    const/16 v4, -0x3e8

    .line 230
    .line 231
    move-object v0, p0

    .line 232
    move v2, p1

    .line 233
    move-object v5, p5

    .line 234
    invoke-virtual/range {v0 .. v5}, Lׅ/P;->z(Lׅ/x61;IIILׅ/vj0;)V

    .line 235
    .line 236
    .line 237
    aget-object p1, v8, v7

    .line 238
    .line 239
    invoke-virtual {p1, v7}, Lׅ/x61;->х(Z)V

    .line 240
    .line 241
    .line 242
    goto :goto_8

    .line 243
    :cond_16
    const/16 p3, 0x20

    .line 244
    .line 245
    and-int/2addr p2, p3

    .line 246
    if-ne p2, p3, :cond_17

    .line 247
    .line 248
    iget-boolean p2, p0, Lׅ/P;->W:Z

    .line 249
    .line 250
    if-eqz p2, :cond_17

    .line 251
    .line 252
    aget-object v1, v8, v7

    .line 253
    .line 254
    const/4 v3, 0x1

    .line 255
    const/16 v4, -0x7d0

    .line 256
    .line 257
    move-object v0, p0

    .line 258
    move v2, p1

    .line 259
    move-object v5, p5

    .line 260
    invoke-virtual/range {v0 .. v5}, Lׅ/P;->z(Lׅ/x61;IIILׅ/vj0;)V

    .line 261
    .line 262
    .line 263
    aget-object p1, v8, v6

    .line 264
    .line 265
    invoke-virtual {p1, v7}, Lׅ/x61;->х(Z)V

    .line 266
    .line 267
    .line 268
    goto :goto_8

    .line 269
    :cond_17
    aget-object p1, v8, v7

    .line 270
    .line 271
    invoke-virtual {p1, v7}, Lׅ/x61;->х(Z)V

    .line 272
    .line 273
    .line 274
    aget-object p1, v8, v6

    .line 275
    .line 276
    invoke-virtual {p1, v7}, Lׅ/x61;->х(Z)V

    .line 277
    .line 278
    .line 279
    :goto_8
    iget-object p1, p0, Lׅ/P;->I:Lׅ/ol0;

    .line 280
    .line 281
    if-nez p1, :cond_19

    .line 282
    .line 283
    :cond_18
    return-void

    .line 284
    :cond_19
    invoke-virtual {p1, v7}, Lׅ/ol0;->X(Z)V

    .line 285
    .line 286
    .line 287
    return-void
.end method

.method public final j(Lׅ/sj0;Lׅ/x61;FZ)V
    .locals 1

    .line 1
    iget p2, p0, Lׅ/P;->Q:I

    .line 2
    .line 3
    const/4 p4, 0x1

    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    .line 6
    if-eq p2, p4, :cond_1

    .line 7
    .line 8
    const/4 p4, 0x2

    .line 9
    if-eq p2, p4, :cond_2

    .line 10
    .line 11
    const/4 p4, 0x4

    .line 12
    if-eq p2, p4, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget p2, p0, Lׅ/P;->R:F

    .line 16
    .line 17
    invoke-static {p3, v0, p2}, Lcom/auris/utils/Utils;->Х(FFF)F

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    iget p4, p1, Lׅ/sj0;->Х:F

    .line 22
    .line 23
    mul-float p4, p4, p2

    .line 24
    .line 25
    invoke-virtual {p1, p4}, Lׅ/sj0;->K(F)V

    .line 26
    .line 27
    .line 28
    iget p4, p1, Lׅ/sj0;->X:F

    .line 29
    .line 30
    mul-float p4, p4, p2

    .line 31
    .line 32
    invoke-virtual {p1, p4}, Lׅ/sj0;->Н(F)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    sub-float/2addr v0, p3

    .line 37
    iget p2, p1, Lׅ/sj0;->Х:F

    .line 38
    .line 39
    mul-float p2, p2, v0

    .line 40
    .line 41
    invoke-virtual {p1, p2}, Lׅ/sj0;->K(F)V

    .line 42
    .line 43
    .line 44
    iget p2, p1, Lׅ/sj0;->X:F

    .line 45
    .line 46
    mul-float p2, p2, v0

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Lׅ/sj0;->Н(F)V

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_0
    iget p2, p1, Lׅ/sj0;->К:F

    .line 52
    .line 53
    const/4 p4, 0x0

    .line 54
    invoke-static {p3, p2, p4}, Lcom/auris/utils/Utils;->Х(FFF)F

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    invoke-virtual {p1, p2}, Lׅ/sj0;->x(F)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public m()V
    .locals 3

    .line 1
    invoke-super {p0}, Lׅ/rj0;->m()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/rj0;->K:Landroid/graphics/Point;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput v1, v0, Landroid/graphics/Point;->y:I

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/rj0;->y:Lׅ/i61;

    .line 10
    .line 11
    const-wide/16 v1, 0x0

    .line 12
    .line 13
    iput-wide v1, v0, Lׅ/i61;->B:D

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput v0, p0, Lׅ/P;->S:F

    .line 17
    .line 18
    iget v1, p0, Lׅ/P;->q:I

    .line 19
    .line 20
    invoke-virtual {p0, v1, v0}, Lׅ/P;->Р(IF)V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    iput-object v0, p0, Lׅ/P;->I:Lׅ/ol0;

    .line 25
    .line 26
    return-void
.end method

.method public final n(IZZ)V
    .locals 0

    .line 1
    const/4 p2, 0x3

    .line 2
    if-eq p1, p2, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lׅ/P;->T:Z

    .line 6
    .line 7
    :cond_0
    return-void
.end method

.method public final p()F
    .locals 1

    .line 1
    iget v0, p0, Lׅ/P;->n:F

    .line 2
    .line 3
    return v0
.end method

.method public final q([I)Z
    .locals 6

    .line 1
    iget v0, p0, Lׅ/P;->q:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aput v0, p1, v1

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    aput v0, p1, v2

    .line 8
    .line 9
    iget v3, p0, Lׅ/P;->n:F

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    cmpl-float v5, v3, v4

    .line 13
    .line 14
    if-lez v5, :cond_0

    .line 15
    .line 16
    add-int/lit8 v0, v0, -0x1

    .line 17
    .line 18
    aput v0, p1, v1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    cmpg-float v1, v3, v4

    .line 22
    .line 23
    if-gez v1, :cond_1

    .line 24
    .line 25
    add-int/2addr v0, v2

    .line 26
    aput v0, p1, v2

    .line 27
    .line 28
    :cond_1
    :goto_0
    return v2
.end method

.method public final r(II[I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p3}, Lׅ/P;->q([I)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public s(IIIIII)V
    .locals 8

    .line 1
    invoke-super/range {p0 .. p6}, Lׅ/rj0;->s(IIIIII)V

    .line 2
    .line 3
    .line 4
    move p2, p1

    .line 5
    move-object p1, p0

    .line 6
    invoke-virtual {p0}, Lׅ/P;->v()Z

    .line 7
    .line 8
    .line 9
    move-result p4

    .line 10
    iget p6, p1, Lׅ/P;->m:F

    .line 11
    .line 12
    const/high16 v0, 0x40000000    # 2.0f

    .line 13
    .line 14
    div-float v0, p6, v0

    .line 15
    .line 16
    iput v0, p1, Lׅ/P;->z:F

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    iput-boolean v1, p1, Lׅ/P;->G:Z

    .line 20
    .line 21
    iget v1, p1, Lׅ/P;->р:I

    .line 22
    .line 23
    and-int/lit8 v1, v1, 0x7

    .line 24
    .line 25
    iget-object v2, p1, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    if-eq v1, v3, :cond_3

    .line 29
    .line 30
    const/4 v4, 0x3

    .line 31
    iget v5, p1, Lׅ/P;->С:I

    .line 32
    .line 33
    iget v6, p1, Lׅ/P;->O:I

    .line 34
    .line 35
    iget-object v7, p1, Lׅ/rj0;->X:Landroid/graphics/Rect;

    .line 36
    .line 37
    if-eq v1, v4, :cond_2

    .line 38
    .line 39
    const/4 v4, 0x5

    .line 40
    if-eq v1, v4, :cond_1

    .line 41
    .line 42
    if-eqz p4, :cond_0

    .line 43
    .line 44
    iget p4, v7, Landroid/graphics/Rect;->left:I

    .line 45
    .line 46
    int-to-float p4, p4

    .line 47
    add-float/2addr v0, p4

    .line 48
    int-to-float p4, v6

    .line 49
    add-float/2addr v0, p4

    .line 50
    int-to-float p4, v5

    .line 51
    add-float/2addr v0, p4

    .line 52
    iput v0, p1, Lׅ/P;->w:F

    .line 53
    .line 54
    iput-boolean v3, p1, Lׅ/P;->G:Z

    .line 55
    .line 56
    sub-int/2addr p2, p3

    .line 57
    sub-int/2addr p2, p5

    .line 58
    int-to-float p2, p2

    .line 59
    invoke-static {p2, p6}, Ljava/lang/Math;->max(FF)F

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    iput p2, p1, Lׅ/P;->F:F

    .line 64
    .line 65
    return-void

    .line 66
    :cond_0
    invoke-virtual {v2}, Landroid/graphics/Rect;->centerX()I

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    int-to-float p2, p2

    .line 71
    iput p2, p1, Lׅ/P;->w:F

    .line 72
    .line 73
    return-void

    .line 74
    :cond_1
    iget p2, v2, Landroid/graphics/Rect;->right:I

    .line 75
    .line 76
    iget p3, v7, Landroid/graphics/Rect;->right:I

    .line 77
    .line 78
    sub-int/2addr p2, p3

    .line 79
    iget p3, p1, Lׅ/P;->o:I

    .line 80
    .line 81
    sub-int/2addr p2, p3

    .line 82
    iget p3, p1, Lׅ/P;->с:I

    .line 83
    .line 84
    sub-int/2addr p2, p3

    .line 85
    int-to-float p2, p2

    .line 86
    sub-float/2addr p2, v0

    .line 87
    iput p2, p1, Lׅ/P;->w:F

    .line 88
    .line 89
    return-void

    .line 90
    :cond_2
    iget p2, v7, Landroid/graphics/Rect;->left:I

    .line 91
    .line 92
    int-to-float p2, p2

    .line 93
    add-float/2addr v0, p2

    .line 94
    int-to-float p2, v6

    .line 95
    add-float/2addr v0, p2

    .line 96
    int-to-float p2, v5

    .line 97
    add-float/2addr v0, p2

    .line 98
    iput v0, p1, Lׅ/P;->w:F

    .line 99
    .line 100
    return-void

    .line 101
    :cond_3
    invoke-virtual {v2}, Landroid/graphics/Rect;->centerX()I

    .line 102
    .line 103
    .line 104
    move-result p2

    .line 105
    int-to-float p2, p2

    .line 106
    iput p2, p1, Lׅ/P;->w:F

    .line 107
    .line 108
    return-void
.end method

.method public final t(FZ)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/P;->T:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    iget-boolean p2, p0, Lׅ/P;->U:Z

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    iput p1, p0, Lׅ/P;->S:F

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final u(IIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Lׅ/rj0;->u(IIIII)V

    .line 2
    .line 3
    .line 4
    move p2, p1

    .line 5
    move-object p1, p0

    .line 6
    const/4 p4, 0x0

    .line 7
    invoke-virtual {p0, p2, p3, p4}, Lׅ/P;->р(IILׅ/vj0;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public v()Z
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object v2, p0, Lׅ/rj0;->X:Landroid/graphics/Rect;

    .line 8
    .line 9
    iget v3, v2, Landroid/graphics/Rect;->left:I

    .line 10
    .line 11
    sub-int/2addr v1, v3

    .line 12
    iget v3, v2, Landroid/graphics/Rect;->right:I

    .line 13
    .line 14
    sub-int/2addr v1, v3

    .line 15
    iget v3, p0, Lׅ/P;->С:I

    .line 16
    .line 17
    sub-int/2addr v1, v3

    .line 18
    iget v4, p0, Lׅ/P;->с:I

    .line 19
    .line 20
    sub-int/2addr v1, v4

    .line 21
    iget v5, p0, Lׅ/P;->O:I

    .line 22
    .line 23
    sub-int/2addr v1, v5

    .line 24
    iget v5, p0, Lׅ/P;->o:I

    .line 25
    .line 26
    sub-int/2addr v1, v5

    .line 27
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget v5, v2, Landroid/graphics/Rect;->top:I

    .line 32
    .line 33
    sub-int/2addr v0, v5

    .line 34
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 35
    .line 36
    sub-int/2addr v0, v2

    .line 37
    iget v2, p0, Lׅ/P;->c:I

    .line 38
    .line 39
    sub-int/2addr v0, v2

    .line 40
    iget v5, p0, Lׅ/P;->a:I

    .line 41
    .line 42
    sub-int/2addr v0, v5

    .line 43
    iget v6, p0, Lׅ/P;->о:I

    .line 44
    .line 45
    sub-int/2addr v0, v6

    .line 46
    iget v6, p0, Lׅ/P;->C:I

    .line 47
    .line 48
    sub-int/2addr v0, v6

    .line 49
    iget v6, p0, Lׅ/P;->О:I

    .line 50
    .line 51
    if-ge v1, v6, :cond_0

    .line 52
    .line 53
    move v1, v6

    .line 54
    :cond_0
    if-ge v0, v6, :cond_1

    .line 55
    .line 56
    move v0, v6

    .line 57
    :cond_1
    iget v7, p0, Lׅ/P;->p:I

    .line 58
    .line 59
    iget v8, p0, Lׅ/P;->P:F

    .line 60
    .line 61
    if-le v1, v0, :cond_2

    .line 62
    .line 63
    int-to-float v3, v0

    .line 64
    mul-float v3, v3, v8

    .line 65
    .line 66
    iput v3, p0, Lׅ/P;->m:F

    .line 67
    .line 68
    if-lez v7, :cond_3

    .line 69
    .line 70
    sub-int v4, v7, v2

    .line 71
    .line 72
    sub-int/2addr v4, v5

    .line 73
    int-to-float v4, v4

    .line 74
    cmpl-float v3, v3, v4

    .line 75
    .line 76
    if-lez v3, :cond_3

    .line 77
    .line 78
    sub-int/2addr v7, v2

    .line 79
    sub-int/2addr v7, v5

    .line 80
    int-to-float v2, v7

    .line 81
    iput v2, p0, Lׅ/P;->m:F

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    int-to-float v2, v1

    .line 85
    mul-float v2, v2, v8

    .line 86
    .line 87
    iput v2, p0, Lׅ/P;->m:F

    .line 88
    .line 89
    if-lez v7, :cond_3

    .line 90
    .line 91
    sub-int v5, v7, v3

    .line 92
    .line 93
    sub-int/2addr v5, v4

    .line 94
    int-to-float v5, v5

    .line 95
    cmpl-float v2, v2, v5

    .line 96
    .line 97
    if-lez v2, :cond_3

    .line 98
    .line 99
    sub-int/2addr v7, v3

    .line 100
    sub-int/2addr v7, v4

    .line 101
    int-to-float v2, v7

    .line 102
    iput v2, p0, Lׅ/P;->m:F

    .line 103
    .line 104
    :cond_3
    :goto_0
    iget v2, p0, Lׅ/P;->m:F

    .line 105
    .line 106
    int-to-float v0, v0

    .line 107
    cmpl-float v2, v2, v0

    .line 108
    .line 109
    if-lez v2, :cond_4

    .line 110
    .line 111
    iput v0, p0, Lׅ/P;->m:F

    .line 112
    .line 113
    :cond_4
    iget v2, p0, Lׅ/P;->m:F

    .line 114
    .line 115
    int-to-float v1, v1

    .line 116
    cmpl-float v2, v2, v1

    .line 117
    .line 118
    if-lez v2, :cond_5

    .line 119
    .line 120
    iput v1, p0, Lׅ/P;->m:F

    .line 121
    .line 122
    :cond_5
    iget v2, p0, Lׅ/P;->m:F

    .line 123
    .line 124
    int-to-float v3, v6

    .line 125
    cmpg-float v2, v2, v3

    .line 126
    .line 127
    if-gez v2, :cond_6

    .line 128
    .line 129
    int-to-float v2, v6

    .line 130
    iput v2, p0, Lׅ/P;->m:F

    .line 131
    .line 132
    :cond_6
    iget v2, p0, Lׅ/P;->m:F

    .line 133
    .line 134
    iput v2, p0, Lׅ/P;->F:F

    .line 135
    .line 136
    const/high16 v3, 0x3f000000    # 0.5f

    .line 137
    .line 138
    add-float/2addr v2, v3

    .line 139
    float-to-int v2, v2

    .line 140
    iput v2, p0, Lׅ/P;->r:I

    .line 141
    .line 142
    iget v2, p0, Lׅ/P;->l:F

    .line 143
    .line 144
    cmpg-float v2, v0, v2

    .line 145
    .line 146
    if-gtz v2, :cond_7

    .line 147
    .line 148
    div-float/2addr v1, v0

    .line 149
    iget v0, p0, Lׅ/P;->k:F

    .line 150
    .line 151
    cmpl-float v0, v1, v0

    .line 152
    .line 153
    if-ltz v0, :cond_7

    .line 154
    .line 155
    const/4 v0, 0x1

    .line 156
    return v0

    .line 157
    :cond_7
    const/4 v0, 0x0

    .line 158
    return v0
.end method

.method public w(IILׅ/sj0;)F
    .locals 9

    .line 1
    iget v0, p0, Lׅ/P;->n:F

    .line 2
    .line 3
    int-to-float p2, p2

    .line 4
    add-float/2addr v0, p2

    .line 5
    iget-object p2, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 6
    .line 7
    iget v1, p2, Landroid/graphics/Rect;->top:I

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/rj0;->X:Landroid/graphics/Rect;

    .line 10
    .line 11
    iget v3, v2, Landroid/graphics/Rect;->top:I

    .line 12
    .line 13
    add-int/2addr v1, v3

    .line 14
    iget v3, p0, Lׅ/P;->о:I

    .line 15
    .line 16
    add-int/2addr v1, v3

    .line 17
    iget v3, p0, Lׅ/P;->s:F

    .line 18
    .line 19
    iget v4, p0, Lׅ/P;->i:F

    .line 20
    .line 21
    mul-float v3, v3, v4

    .line 22
    .line 23
    mul-float v3, v3, v0

    .line 24
    .line 25
    iget v4, p0, Lׅ/P;->m:F

    .line 26
    .line 27
    mul-float v3, v3, v4

    .line 28
    .line 29
    const/high16 v5, 0x3f000000    # 0.5f

    .line 30
    .line 31
    add-float/2addr v3, v5

    .line 32
    float-to-int v3, v3

    .line 33
    add-float/2addr v4, v5

    .line 34
    float-to-int v4, v4

    .line 35
    iget-boolean v5, p0, Lׅ/P;->Y:Z

    .line 36
    .line 37
    iget v6, p0, Lׅ/P;->o:I

    .line 38
    .line 39
    if-eqz v5, :cond_0

    .line 40
    .line 41
    iget v5, p2, Landroid/graphics/Rect;->left:I

    .line 42
    .line 43
    iget v7, v2, Landroid/graphics/Rect;->left:I

    .line 44
    .line 45
    add-int/2addr v5, v7

    .line 46
    iget v7, p0, Lׅ/P;->O:I

    .line 47
    .line 48
    add-int/2addr v5, v7

    .line 49
    add-int/2addr v5, v3

    .line 50
    iget v7, p2, Landroid/graphics/Rect;->right:I

    .line 51
    .line 52
    iget v8, v2, Landroid/graphics/Rect;->right:I

    .line 53
    .line 54
    :goto_0
    sub-int/2addr v7, v8

    .line 55
    sub-int/2addr v7, v6

    .line 56
    add-int/2addr v7, v3

    .line 57
    goto :goto_1

    .line 58
    :cond_0
    iget v5, p0, Lׅ/P;->w:F

    .line 59
    .line 60
    iget v7, p0, Lׅ/P;->z:F

    .line 61
    .line 62
    sub-float/2addr v5, v7

    .line 63
    invoke-static {v5}, Lkotlin/math/MathKt;->А(F)I

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    iget v7, p0, Lׅ/P;->С:I

    .line 68
    .line 69
    sub-int/2addr v5, v7

    .line 70
    add-int/2addr v5, v3

    .line 71
    iget-boolean v8, p0, Lׅ/P;->G:Z

    .line 72
    .line 73
    if-eqz v8, :cond_1

    .line 74
    .line 75
    iget v7, p2, Landroid/graphics/Rect;->right:I

    .line 76
    .line 77
    iget v8, v2, Landroid/graphics/Rect;->right:I

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    add-int v3, v5, v4

    .line 81
    .line 82
    add-int/2addr v3, v7

    .line 83
    iget v6, p0, Lׅ/P;->с:I

    .line 84
    .line 85
    add-int/2addr v3, v6

    .line 86
    move v7, v3

    .line 87
    :goto_1
    iget-boolean v3, p0, Lׅ/P;->Z:Z

    .line 88
    .line 89
    if-eqz v3, :cond_2

    .line 90
    .line 91
    iget p2, p2, Landroid/graphics/Rect;->bottom:I

    .line 92
    .line 93
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 94
    .line 95
    sub-int/2addr p2, v2

    .line 96
    iget v2, p0, Lׅ/P;->C:I

    .line 97
    .line 98
    sub-int/2addr p2, v2

    .line 99
    goto :goto_2

    .line 100
    :cond_2
    add-int/2addr v4, v1

    .line 101
    iget p2, p0, Lׅ/P;->c:I

    .line 102
    .line 103
    add-int/2addr v4, p2

    .line 104
    iget p2, p0, Lׅ/P;->a:I

    .line 105
    .line 106
    add-int/2addr p2, v4

    .line 107
    :goto_2
    iget v2, p0, Lׅ/P;->D:I

    .line 108
    .line 109
    if-ne p1, v2, :cond_3

    .line 110
    .line 111
    iget v2, p0, Lׅ/P;->S:F

    .line 112
    .line 113
    iget v3, p0, Lׅ/P;->m:F

    .line 114
    .line 115
    mul-float v2, v2, v3

    .line 116
    .line 117
    invoke-static {v2}, Lkotlin/math/MathKt;->А(F)I

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    add-int/2addr v1, v2

    .line 122
    add-int/2addr p2, v2

    .line 123
    :cond_3
    invoke-virtual {p3, v5, v1, v7, p2}, Lׅ/sj0;->у(IIII)V

    .line 124
    .line 125
    .line 126
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 127
    .line 128
    .line 129
    move-result p2

    .line 130
    iget v1, p0, Lׅ/P;->j:F

    .line 131
    .line 132
    const/high16 v2, 0x3f800000    # 1.0f

    .line 133
    .line 134
    sub-float v1, v2, v1

    .line 135
    .line 136
    const/high16 v3, 0x40000000    # 2.0f

    .line 137
    .line 138
    div-float/2addr v1, v3

    .line 139
    mul-float v1, v1, p2

    .line 140
    .line 141
    sub-float v1, v2, v1

    .line 142
    .line 143
    iget v3, p0, Lׅ/P;->s:F

    .line 144
    .line 145
    mul-float v1, v1, v3

    .line 146
    .line 147
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 148
    .line 149
    const/16 v4, 0x1c

    .line 150
    .line 151
    if-lt v3, v4, :cond_6

    .line 152
    .line 153
    const v3, 0x3a83126f    # 0.001f

    .line 154
    .line 155
    .line 156
    cmpg-float v4, v1, v3

    .line 157
    .line 158
    if-gez v4, :cond_4

    .line 159
    .line 160
    const v1, 0x3a83126f    # 0.001f

    .line 161
    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_4
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    const v4, 0x7f7fffff    # Float.MAX_VALUE

    .line 169
    .line 170
    .line 171
    cmpg-float v3, v3, v4

    .line 172
    .line 173
    if-gtz v3, :cond_5

    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_5
    const/high16 v1, 0x3f800000    # 1.0f

    .line 177
    .line 178
    :cond_6
    :goto_3
    const v3, 0x7f0d028d

    .line 179
    .line 180
    .line 181
    if-gez p1, :cond_7

    .line 182
    .line 183
    goto :goto_4

    .line 184
    :cond_7
    iget p1, p0, Lׅ/P;->v:I

    .line 185
    .line 186
    and-int/lit8 p1, p1, 0xf

    .line 187
    .line 188
    if-eqz p1, :cond_a

    .line 189
    .line 190
    const/4 v4, 0x1

    .line 191
    if-eq p1, v4, :cond_9

    .line 192
    .line 193
    const/4 v4, 0x2

    .line 194
    if-eq p1, v4, :cond_8

    .line 195
    .line 196
    goto :goto_4

    .line 197
    :cond_8
    const v3, 0x7f0d0294

    .line 198
    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_9
    const v3, 0x7f0d0295

    .line 202
    .line 203
    .line 204
    :cond_a
    :goto_4
    invoke-virtual {p3, v3}, Lׅ/sj0;->H(I)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p3, v1}, Lׅ/sj0;->K(F)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {p3, v1}, Lׅ/sj0;->Н(F)V

    .line 211
    .line 212
    .line 213
    sget-boolean p1, Lׅ/i90;->B:Z

    .line 214
    .line 215
    if-nez p1, :cond_f

    .line 216
    .line 217
    iget-boolean p1, p0, Lׅ/P;->d:Z

    .line 218
    .line 219
    if-eqz p1, :cond_b

    .line 220
    .line 221
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 222
    .line 223
    .line 224
    move-result p1

    .line 225
    goto :goto_5

    .line 226
    :cond_b
    move p1, v0

    .line 227
    :goto_5
    iget v1, p0, Lׅ/P;->b:F

    .line 228
    .line 229
    mul-float p1, p1, v1

    .line 230
    .line 231
    iget-boolean v1, p0, Lׅ/P;->f:Z

    .line 232
    .line 233
    if-eqz v1, :cond_c

    .line 234
    .line 235
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    goto :goto_6

    .line 240
    :cond_c
    move v1, v0

    .line 241
    :goto_6
    iget v3, p0, Lׅ/P;->e:F

    .line 242
    .line 243
    mul-float v1, v1, v3

    .line 244
    .line 245
    iget v3, p3, Lׅ/sj0;->y:F

    .line 246
    .line 247
    cmpg-float v3, v3, p1

    .line 248
    .line 249
    if-nez v3, :cond_d

    .line 250
    .line 251
    goto :goto_7

    .line 252
    :cond_d
    iput p1, p3, Lׅ/sj0;->y:F

    .line 253
    .line 254
    iget p1, p3, Lׅ/sj0;->K:I

    .line 255
    .line 256
    or-int/lit8 p1, p1, 0x8

    .line 257
    .line 258
    iput p1, p3, Lׅ/sj0;->K:I

    .line 259
    .line 260
    :goto_7
    iget p1, p3, Lׅ/sj0;->у:F

    .line 261
    .line 262
    cmpg-float p1, p1, v1

    .line 263
    .line 264
    if-nez p1, :cond_e

    .line 265
    .line 266
    goto :goto_8

    .line 267
    :cond_e
    iput v1, p3, Lׅ/sj0;->у:F

    .line 268
    .line 269
    iget p1, p3, Lׅ/sj0;->K:I

    .line 270
    .line 271
    or-int/lit8 p1, p1, 0x10

    .line 272
    .line 273
    iput p1, p3, Lׅ/sj0;->K:I

    .line 274
    .line 275
    :cond_f
    :goto_8
    sget-boolean p1, Lׅ/i90;->х:Z

    .line 276
    .line 277
    if-nez p1, :cond_12

    .line 278
    .line 279
    iget-boolean p1, p0, Lׅ/P;->h:Z

    .line 280
    .line 281
    if-eqz p1, :cond_10

    .line 282
    .line 283
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 284
    .line 285
    .line 286
    move-result p1

    .line 287
    goto :goto_9

    .line 288
    :cond_10
    move p1, v0

    .line 289
    :goto_9
    iget v1, p0, Lׅ/P;->g:F

    .line 290
    .line 291
    mul-float p1, p1, v1

    .line 292
    .line 293
    iget v1, p3, Lׅ/sj0;->x:F

    .line 294
    .line 295
    cmpg-float v1, v1, p1

    .line 296
    .line 297
    if-nez v1, :cond_11

    .line 298
    .line 299
    goto :goto_a

    .line 300
    :cond_11
    iput p1, p3, Lׅ/sj0;->x:F

    .line 301
    .line 302
    iget p1, p3, Lׅ/sj0;->K:I

    .line 303
    .line 304
    or-int/lit8 p1, p1, 0x4

    .line 305
    .line 306
    iput p1, p3, Lׅ/sj0;->K:I

    .line 307
    .line 308
    :cond_12
    :goto_a
    sub-float/2addr v2, p2

    .line 309
    iget p1, p0, Lׅ/P;->s:F

    .line 310
    .line 311
    mul-float v2, v2, p1

    .line 312
    .line 313
    const p1, 0x3d4ccccd    # 0.05f

    .line 314
    .line 315
    .line 316
    cmpg-float p2, v2, p1

    .line 317
    .line 318
    if-gez p2, :cond_13

    .line 319
    .line 320
    const/4 p1, 0x0

    .line 321
    goto :goto_b

    .line 322
    :cond_13
    sub-float/2addr v2, p1

    .line 323
    const p1, 0x3f86bca2

    .line 324
    .line 325
    .line 326
    mul-float p1, p1, v2

    .line 327
    .line 328
    :goto_b
    invoke-virtual {p3, p1}, Lׅ/sj0;->x(F)V

    .line 329
    .line 330
    .line 331
    return v0
.end method

.method public final y(II)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final z(Lׅ/x61;IIILׅ/vj0;)V
    .locals 0

    .line 1
    invoke-virtual {p5, p0, p1, p4}, Lׅ/vj0;->Р(Lׅ/rj0;Lׅ/x61;I)Z

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, p2}, Lׅ/x61;->B(I)Lׅ/sj0;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0, p4, p3, p1}, Lׅ/P;->w(IILׅ/sj0;)F

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    const/high16 p3, 0x3f800000    # 1.0f

    .line 17
    .line 18
    sub-float p2, p3, p2

    .line 19
    .line 20
    const p4, 0x3eb33333    # 0.35f

    .line 21
    .line 22
    .line 23
    cmpg-float p5, p2, p4

    .line 24
    .line 25
    if-gez p5, :cond_0

    .line 26
    .line 27
    const/4 p3, 0x0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const p5, 0x3f19999a    # 0.6f

    .line 30
    .line 31
    .line 32
    cmpl-float p5, p2, p5

    .line 33
    .line 34
    if-lez p5, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    sub-float/2addr p2, p4

    .line 38
    const p3, 0x3e800001    # 0.25000003f

    .line 39
    .line 40
    .line 41
    div-float p3, p2, p3

    .line 42
    .line 43
    :goto_0
    invoke-virtual {p1, p3}, Lׅ/sj0;->x(F)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final А(Lׅ/sj0;I)F
    .locals 0

    .line 1
    iget p1, p1, Lׅ/sj0;->В:I

    .line 2
    .line 3
    int-to-float p1, p1

    .line 4
    return p1
.end method

.method public final В(F)V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 12
    .line 13
    .line 14
    cmpg-float v0, v0, v1

    .line 15
    .line 16
    if-gtz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    cmpg-float v0, p1, v0

    .line 20
    .line 21
    if-gez v0, :cond_1

    .line 22
    .line 23
    :cond_0
    const/high16 p1, 0x3f800000    # 1.0f

    .line 24
    .line 25
    :cond_1
    iput p1, p0, Lׅ/P;->s:F

    .line 26
    .line 27
    return-void
.end method

.method public К()F
    .locals 2

    .line 1
    iget v0, p0, Lׅ/P;->F:F

    .line 2
    .line 3
    iget v1, p0, Lׅ/P;->i:F

    .line 4
    .line 5
    mul-float v0, v0, v1

    .line 6
    .line 7
    return v0
.end method

.method public final Н(Lׅ/vj0;IIIILׅ/ro1;)V
    .locals 4

    .line 1
    sget-object p1, Lׅ/rx1;->х:[I

    .line 2
    .line 3
    iget p2, p0, Lׅ/P;->q:I

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    aput p2, p1, p3

    .line 7
    .line 8
    const/4 p2, 0x1

    .line 9
    aput p5, p1, p2

    .line 10
    .line 11
    array-length p4, p1

    .line 12
    const/4 p5, 0x0

    .line 13
    :goto_0
    iget v0, p0, Lׅ/P;->j:F

    .line 14
    .line 15
    const/high16 v1, 0x3f000000    # 0.5f

    .line 16
    .line 17
    if-ge p5, p4, :cond_0

    .line 18
    .line 19
    aget v2, p1, p5

    .line 20
    .line 21
    int-to-float v2, v2

    .line 22
    iget v3, p0, Lׅ/P;->m:F

    .line 23
    .line 24
    mul-float v2, v2, v3

    .line 25
    .line 26
    mul-float v2, v2, v0

    .line 27
    .line 28
    add-float/2addr v2, v1

    .line 29
    float-to-int v0, v2

    .line 30
    aput v0, p1, p5

    .line 31
    .line 32
    add-int/lit8 p5, p5, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    aget p2, p1, p2

    .line 36
    .line 37
    iget p4, p0, Lׅ/P;->m:F

    .line 38
    .line 39
    mul-float p5, p4, v0

    .line 40
    .line 41
    add-float/2addr p5, v1

    .line 42
    float-to-int p5, p5

    .line 43
    iget v2, p0, Lׅ/rj0;->H:I

    .line 44
    .line 45
    and-int/lit8 v2, v2, 0x22

    .line 46
    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    aget p1, p1, p3

    .line 50
    .line 51
    iget-object p4, p0, Lׅ/rj0;->K:Landroid/graphics/Point;

    .line 52
    .line 53
    iget p4, p4, Landroid/graphics/Point;->x:I

    .line 54
    .line 55
    if-gez p4, :cond_1

    .line 56
    .line 57
    add-int/2addr p5, p4

    .line 58
    :goto_1
    sub-int/2addr p1, p4

    .line 59
    goto :goto_2

    .line 60
    :cond_1
    sub-int/2addr p5, p4

    .line 61
    goto :goto_2

    .line 62
    :cond_2
    aget p1, p1, p3

    .line 63
    .line 64
    iget v2, p0, Lׅ/P;->n:F

    .line 65
    .line 66
    mul-float v2, v2, p4

    .line 67
    .line 68
    mul-float v2, v2, v0

    .line 69
    .line 70
    add-float/2addr v2, v1

    .line 71
    float-to-int p4, v2

    .line 72
    goto :goto_1

    .line 73
    :goto_2
    iput p2, p6, Lׅ/ro1;->A:I

    .line 74
    .line 75
    iput p1, p6, Lׅ/ro1;->Х:I

    .line 76
    .line 77
    iput p5, p6, Lׅ/ro1;->х:I

    .line 78
    .line 79
    iput p3, p6, Lׅ/ro1;->В:I

    .line 80
    .line 81
    iput p3, p6, Lׅ/ro1;->А:I

    .line 82
    .line 83
    iput p3, p6, Lׅ/ro1;->B:I

    .line 84
    .line 85
    return-void
.end method

.method public final О()F
    .locals 1

    .line 1
    iget v0, p0, Lׅ/P;->m:F

    .line 2
    .line 3
    return v0
.end method

.method public final Р(IF)V
    .locals 1

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iput p1, p0, Lׅ/P;->q:I

    .line 5
    .line 6
    const p1, 0x3ac49ba6    # 0.0015f

    .line 7
    .line 8
    .line 9
    cmpg-float p1, p2, p1

    .line 10
    .line 11
    if-gtz p1, :cond_1

    .line 12
    .line 13
    const p1, -0x453b645a    # -0.0015f

    .line 14
    .line 15
    .line 16
    cmpl-float p1, p2, p1

    .line 17
    .line 18
    if-ltz p1, :cond_1

    .line 19
    .line 20
    const/4 p2, 0x0

    .line 21
    :cond_1
    iput p2, p0, Lׅ/P;->n:F

    .line 22
    .line 23
    invoke-virtual {p0}, Lׅ/P;->К()F

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    mul-float p1, p1, p2

    .line 28
    .line 29
    float-to-double p1, p1

    .line 30
    invoke-static {p1, p2}, Ljava/lang/Double;->isNaN(D)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_2

    .line 35
    .line 36
    invoke-static {p1, p2}, Ljava/lang/Double;->isInfinite(D)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    :cond_2
    const-wide/16 p1, 0x0

    .line 43
    .line 44
    :cond_3
    iget-object v0, p0, Lׅ/rj0;->y:Lׅ/i61;

    .line 45
    .line 46
    iput-wide p1, v0, Lׅ/i61;->В:D

    .line 47
    .line 48
    iget-object v0, p0, Lׅ/rj0;->K:Landroid/graphics/Point;

    .line 49
    .line 50
    invoke-static {p1, p2}, Lkotlin/math/MathKt;->B(D)I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    iput p1, v0, Landroid/graphics/Point;->x:I

    .line 55
    .line 56
    return-void
.end method

.method public final С(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/P;->r:I

    .line 2
    .line 3
    return-void
.end method

.method public final Х()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/P;->r:I

    .line 2
    .line 3
    return v0
.end method

.method public final р(IILׅ/vj0;)Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/P;->q:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eq v0, p1, :cond_3

    .line 5
    .line 6
    iput p1, p0, Lׅ/P;->q:I

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    if-gez p1, :cond_0

    .line 10
    .line 11
    iput v1, p0, Lׅ/P;->q:I

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    if-lt p1, p2, :cond_1

    .line 15
    .line 16
    sub-int/2addr p2, v0

    .line 17
    iput p2, p0, Lׅ/P;->q:I

    .line 18
    .line 19
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 20
    iput p1, p0, Lׅ/P;->n:F

    .line 21
    .line 22
    if-eqz p3, :cond_2

    .line 23
    .line 24
    invoke-virtual {p3, v0, v1}, Lׅ/vj0;->р(ZZ)V

    .line 25
    .line 26
    .line 27
    :cond_2
    return v0

    .line 28
    :cond_3
    return v1
.end method

.method public final с(IIZ)V
    .locals 3

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    const/high16 p3, 0x3f400000    # 0.75f

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/high16 p3, 0x3fa00000    # 1.25f

    .line 7
    .line 8
    :goto_0
    iget-object v0, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    int-to-float v1, v1

    .line 15
    const/high16 v2, 0x40000000    # 2.0f

    .line 16
    .line 17
    div-float/2addr v1, v2

    .line 18
    int-to-float p1, p1

    .line 19
    add-float/2addr v1, p1

    .line 20
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    int-to-float p1, p1

    .line 25
    div-float/2addr p1, v2

    .line 26
    int-to-float p2, p2

    .line 27
    add-float/2addr p1, p2

    .line 28
    invoke-virtual {p0, v1, p1, p3}, Lׅ/P;->c(FFF)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final у()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    iput v0, p0, Lׅ/P;->Q:I

    .line 3
    .line 4
    return-void
.end method

.method public final х()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/rj0;->H:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x22

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/rj0;->K:Landroid/graphics/Point;

    .line 8
    .line 9
    iget v0, v0, Landroid/graphics/Point;->x:I

    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method
