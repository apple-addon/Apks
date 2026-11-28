.class public abstract Lׅ/h0;
.super Lׅ/rj0;
.source "_"

# interfaces
.implements Lׅ/kj0;
.implements Lׅ/mj0;
.implements Lׅ/pj0;
.implements Lׅ/oj0;
.implements Lׅ/jj0;
.implements Lׅ/vu0;
.implements Lׅ/qj0;
.implements Lׅ/nj0;
.implements Lׅ/w01;
.implements Lׅ/lo1;


# instance fields
.field public C:I

.field public O:Lׅ/el;

.field public P:I

.field public final a:Lׅ/oy;

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public final f:Z

.field public final g:I

.field public h:Z

.field public i:Landroid/graphics/Rect;

.field public j:F

.field public k:F

.field public l:I

.field public final m:I

.field public n:F

.field public o:F

.field public p:I

.field public q:F

.field public r:F

.field public О:I

.field public С:Lׅ/vu0;

.field public о:I

.field public р:I

.field public с:I


# direct methods
.method public constructor <init>(ILׅ/el;ZF)V
    .locals 5

    .line 1
    invoke-direct {p0}, Lׅ/rj0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    .line 6
    iput v0, p0, Lׅ/h0;->o:F

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput v0, p0, Lׅ/h0;->c:I

    .line 10
    .line 11
    new-instance v1, Lׅ/oy;

    .line 12
    .line 13
    const/4 v2, 0x4

    .line 14
    const-class v3, Lׅ/x61;

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-direct {v1, v4, v2, v3}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lׅ/h0;->a:Lׅ/oy;

    .line 21
    .line 22
    iput-boolean v0, p0, Lׅ/h0;->h:Z

    .line 23
    .line 24
    if-lt p1, v0, :cond_1

    .line 25
    .line 26
    iput p1, p0, Lׅ/h0;->p:I

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lׅ/h0;->Z(Lׅ/el;)V

    .line 29
    .line 30
    .line 31
    if-eqz p3, :cond_0

    .line 32
    .line 33
    const/16 v4, 0x1000

    .line 34
    .line 35
    :cond_0
    iput v4, p0, Lׅ/h0;->m:I

    .line 36
    .line 37
    iput-boolean v0, p0, Lׅ/h0;->f:Z

    .line 38
    .line 39
    const/high16 p1, 0x42300000    # 44.0f

    .line 40
    .line 41
    mul-float p1, p1, p4

    .line 42
    .line 43
    const/high16 p2, 0x3f000000    # 0.5f

    .line 44
    .line 45
    add-float/2addr p1, p2

    .line 46
    float-to-int p1, p1

    .line 47
    iput p1, p0, Lׅ/h0;->P:I

    .line 48
    .line 49
    const/high16 p1, 0x41f00000    # 30.0f

    .line 50
    .line 51
    mul-float p4, p4, p1

    .line 52
    .line 53
    add-float/2addr p4, p2

    .line 54
    float-to-int p1, p4

    .line 55
    iput p1, p0, Lׅ/h0;->g:I

    .line 56
    .line 57
    new-instance p1, Lׅ/x61;

    .line 58
    .line 59
    invoke-direct {p1, v0}, Lׅ/x61;-><init>(Z)V

    .line 60
    .line 61
    .line 62
    const/4 p2, -0x4

    .line 63
    iput p2, p1, Lׅ/x61;->В:I

    .line 64
    .line 65
    iput-object p1, p0, Lׅ/rj0;->Р:Lׅ/x61;

    .line 66
    .line 67
    invoke-virtual {v1, p1}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_1
    new-instance p2, Ljava/lang/RuntimeException;

    .line 72
    .line 73
    const-string p3, "Bad cols="

    .line 74
    .line 75
    invoke-static {p1, p3}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw p2
.end method


# virtual methods
.method public A()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/h0;->p:I

    .line 2
    .line 3
    return v0
.end method

.method public D(IZ[I)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lׅ/h0;->N()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget v0, p0, Lׅ/h0;->p:I

    .line 6
    .line 7
    iget v1, p0, Lׅ/h0;->О:I

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    move p2, v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p2, 0x0

    .line 15
    :goto_0
    array-length v3, p3

    .line 16
    :goto_1
    if-ge v2, v3, :cond_2

    .line 17
    .line 18
    aget v4, p3, v2

    .line 19
    .line 20
    if-gez v4, :cond_1

    .line 21
    .line 22
    goto :goto_2

    .line 23
    :cond_1
    add-int/2addr v4, p2

    .line 24
    div-int/2addr v4, v0

    .line 25
    mul-int v4, v4, v1

    .line 26
    .line 27
    add-int/2addr v4, p1

    .line 28
    aput v4, p3, v2

    .line 29
    .line 30
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    return-void
.end method

.method public final E()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/h0;->O:Lׅ/el;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/el;->H:[Lׅ/x61;

    .line 6
    .line 7
    array-length v1, v0

    .line 8
    add-int/lit8 v1, v1, -0x1

    .line 9
    .line 10
    if-ltz v1, :cond_1

    .line 11
    .line 12
    :goto_0
    add-int/lit8 v2, v1, -0x1

    .line 13
    .line 14
    aget-object v1, v0, v1

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    iget-object v4, p0, Lׅ/h0;->a:Lׅ/oy;

    .line 18
    .line 19
    invoke-virtual {v4, v1, v3}, Lׅ/oy;->X(Ljava/lang/Object;Z)Z

    .line 20
    .line 21
    .line 22
    if-gez v2, :cond_0

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    move v1, v2

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    :goto_1
    const/4 v0, 0x0

    .line 28
    iput-object v0, p0, Lׅ/h0;->O:Lׅ/el;

    .line 29
    .line 30
    :cond_2
    return-void
.end method

.method public abstract F()I
.end method

.method public abstract G()I
.end method

.method public abstract I()I
.end method

.method public J()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/h0;->О:I

    .line 2
    .line 3
    return v0
.end method

.method public final K()F
    .locals 1

    .line 1
    iget v0, p0, Lׅ/h0;->o:F

    .line 2
    .line 3
    return v0
.end method

.method public N()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/h0;->O:Lׅ/el;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lׅ/el;->В(Lׅ/h0;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public abstract Q()I
.end method

.method public final R()F
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    iget v1, v0, Landroid/graphics/Rect;->right:I

    .line 4
    .line 5
    iget v0, v0, Landroid/graphics/Rect;->left:I

    .line 6
    .line 7
    sub-int/2addr v1, v0

    .line 8
    iget-object v0, p0, Lׅ/rj0;->X:Landroid/graphics/Rect;

    .line 9
    .line 10
    iget v2, v0, Landroid/graphics/Rect;->left:I

    .line 11
    .line 12
    sub-int/2addr v1, v2

    .line 13
    iget v0, v0, Landroid/graphics/Rect;->right:I

    .line 14
    .line 15
    sub-int/2addr v1, v0

    .line 16
    iget v0, p0, Lׅ/h0;->C:I

    .line 17
    .line 18
    int-to-float v0, v0

    .line 19
    const/high16 v2, 0x3e800000    # 0.25f

    .line 20
    .line 21
    int-to-float v1, v1

    .line 22
    mul-float v1, v1, v2

    .line 23
    .line 24
    div-float/2addr v0, v1

    .line 25
    return v0
.end method

.method public final S()Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/h0;->m:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x1000

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public T(Lׅ/x61;IIIII)I
    .locals 0

    .line 1
    invoke-virtual {p0, p5, p6}, Lׅ/h0;->V(II)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public abstract U(I)V
.end method

.method public abstract V(II)I
.end method

.method public W(Lׅ/x61;IILׅ/sj0;I)V
    .locals 0

    .line 1
    const/high16 p1, 0x3f800000    # 1.0f

    .line 2
    .line 3
    iget p2, p0, Lׅ/h0;->o:F

    .line 4
    .line 5
    invoke-virtual {p4, p1, p2, p5}, Lׅ/sj0;->y(FFI)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public abstract Y(Lׅ/sj0;III)V
.end method

.method public final Z(Lׅ/el;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/h0;->O:Lׅ/el;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/h0;->E()V

    .line 6
    .line 7
    .line 8
    iget v1, v0, Lׅ/el;->р:I

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/el;->A()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    iput v1, v0, Lׅ/el;->р:I

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    iput-object v1, v0, Lׅ/el;->О:Lׅ/by1;

    .line 21
    .line 22
    iget-object v2, p0, Lׅ/h0;->С:Lׅ/vu0;

    .line 23
    .line 24
    if-ne v2, v0, :cond_1

    .line 25
    .line 26
    iput-object v1, p0, Lׅ/h0;->С:Lׅ/vu0;

    .line 27
    .line 28
    :cond_1
    iput-object p1, p0, Lׅ/h0;->O:Lׅ/el;

    .line 29
    .line 30
    iget-object v0, p0, Lׅ/h0;->С:Lׅ/vu0;

    .line 31
    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    iput-object p1, p0, Lׅ/h0;->С:Lׅ/vu0;

    .line 35
    .line 36
    :cond_2
    if-eqz p1, :cond_3

    .line 37
    .line 38
    iget-object p1, p1, Lׅ/el;->H:[Lׅ/x61;

    .line 39
    .line 40
    array-length v0, p1

    .line 41
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iget-object v0, p0, Lׅ/h0;->a:Lׅ/oy;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    array-length v1, p1

    .line 51
    invoke-virtual {v0, v1, p1}, Lׅ/oy;->А(I[Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    :cond_3
    return-void
.end method

.method public a(IIZ)V
    .locals 12

    .line 1
    iget-object v0, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    if-lez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-lez v1, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    :goto_0
    invoke-virtual {p0}, Lׅ/h0;->N()I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-lt p1, p2, :cond_1

    .line 25
    .line 26
    add-int/lit8 p1, p2, -0x1

    .line 27
    .line 28
    :cond_1
    if-gez p1, :cond_2

    .line 29
    .line 30
    const/4 p1, 0x0

    .line 31
    :cond_2
    iget v6, p0, Lׅ/h0;->p:I

    .line 32
    .line 33
    if-ge p1, v6, :cond_4

    .line 34
    .line 35
    :cond_3
    :goto_1
    const/4 v1, 0x0

    .line 36
    const/4 v5, 0x0

    .line 37
    goto/16 :goto_6

    .line 38
    .line 39
    :cond_4
    invoke-virtual {p0}, Lׅ/h0;->G()I

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    div-int/lit8 v6, v6, 0x2

    .line 44
    .line 45
    if-lez p2, :cond_5

    .line 46
    .line 47
    add-int/lit8 v7, p2, -0x1

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_5
    const/4 v7, 0x0

    .line 51
    :goto_2
    sget-object v8, Lׅ/rx1;->х:[I

    .line 52
    .line 53
    aput p1, v8, v4

    .line 54
    .line 55
    aput v7, v8, v2

    .line 56
    .line 57
    invoke-virtual {p0, p2, v4, v8}, Lׅ/h0;->D(IZ[I)V

    .line 58
    .line 59
    .line 60
    aget v9, v8, v4

    .line 61
    .line 62
    aget v10, v8, v2

    .line 63
    .line 64
    aput p1, v8, v4

    .line 65
    .line 66
    aput v7, v8, v2

    .line 67
    .line 68
    invoke-virtual {p0, p2, v2, v8}, Lׅ/h0;->D(IZ[I)V

    .line 69
    .line 70
    .line 71
    aget v7, v8, v4

    .line 72
    .line 73
    sub-int/2addr v7, v9

    .line 74
    aget v2, v8, v2

    .line 75
    .line 76
    iget v8, p0, Lׅ/h0;->d:I

    .line 77
    .line 78
    add-int/2addr v2, v8

    .line 79
    sub-int v11, v2, v9

    .line 80
    .line 81
    if-eqz p3, :cond_8

    .line 82
    .line 83
    if-eqz v1, :cond_7

    .line 84
    .line 85
    div-int/lit8 v1, v7, 0x2

    .line 86
    .line 87
    sub-int v1, v11, v1

    .line 88
    .line 89
    if-ge v1, v6, :cond_7

    .line 90
    .line 91
    iget v1, v0, Landroid/graphics/Rect;->bottom:I

    .line 92
    .line 93
    sub-int v7, v1, v8

    .line 94
    .line 95
    if-gt v2, v7, :cond_6

    .line 96
    .line 97
    sub-int/2addr v10, v5

    .line 98
    goto :goto_5

    .line 99
    :cond_6
    sub-int/2addr v1, v11

    .line 100
    :goto_3
    sub-int v10, v1, v5

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_7
    div-int/lit8 v7, v7, 0x2

    .line 104
    .line 105
    sub-int v1, v6, v7

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_8
    if-lez p1, :cond_a

    .line 109
    .line 110
    if-eqz v1, :cond_a

    .line 111
    .line 112
    iget v1, v0, Landroid/graphics/Rect;->bottom:I

    .line 113
    .line 114
    if-gt v11, v1, :cond_9

    .line 115
    .line 116
    sub-int/2addr v1, v11

    .line 117
    sub-int/2addr v1, v5

    .line 118
    :goto_4
    move v10, v1

    .line 119
    goto :goto_5

    .line 120
    :cond_9
    neg-int v1, v5

    .line 121
    iget-object v5, p0, Lׅ/rj0;->X:Landroid/graphics/Rect;

    .line 122
    .line 123
    iget v5, v5, Landroid/graphics/Rect;->top:I

    .line 124
    .line 125
    add-int/2addr v1, v5

    .line 126
    goto :goto_4

    .line 127
    :cond_a
    const/4 v10, 0x0

    .line 128
    :goto_5
    if-lt v9, v6, :cond_3

    .line 129
    .line 130
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-ge v2, v0, :cond_b

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_b
    move v1, p1

    .line 138
    move v5, v10

    .line 139
    :goto_6
    const/4 v4, 0x0

    .line 140
    move v2, v1

    .line 141
    move-object v0, p0

    .line 142
    move v3, p2

    .line 143
    invoke-virtual/range {v0 .. v5}, Lׅ/rj0;->u(IIIII)V

    .line 144
    .line 145
    .line 146
    return-void
.end method

.method public abstract a0(Lׅ/sj0;IIIIIII)V
.end method

.method public abstract b0(I)V
.end method

.method public final c(FFF)V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    iput v0, p0, Lׅ/h0;->c:I

    .line 3
    .line 4
    iput p1, p0, Lׅ/h0;->n:F

    .line 5
    .line 6
    iput p2, p0, Lׅ/h0;->q:F

    .line 7
    .line 8
    iput p3, p0, Lׅ/h0;->r:F

    .line 9
    .line 10
    return-void
.end method

.method public c0(Lׅ/uu0;Lׅ/f71;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/h0;->С:Lׅ/vu0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lׅ/vu0;->c0(Lׅ/uu0;Lׅ/f71;)V

    .line 6
    .line 7
    .line 8
    sget-object p2, Lׅ/wu0;->x:Lׅ/wu0;

    .line 9
    .line 10
    iput-object p2, p1, Lׅ/uu0;->A:Lׅ/wu0;

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const/4 p2, 0x0

    .line 14
    iput p2, p1, Lׅ/uu0;->B:I

    .line 15
    .line 16
    return-void
.end method

.method public d0(Lׅ/vj0;Lׅ/el;IIII)Z
    .locals 6

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    iget-object p1, p2, Lׅ/el;->p:Lׅ/x61;

    .line 6
    .line 7
    invoke-virtual {p1, p3}, Lׅ/x61;->B(I)Lׅ/sj0;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    iget p1, p2, Lׅ/el;->P:I

    .line 12
    .line 13
    invoke-virtual {v4, p1}, Lׅ/sj0;->H(I)V

    .line 14
    .line 15
    .line 16
    iget p1, p0, Lׅ/h0;->C:I

    .line 17
    .line 18
    invoke-virtual {p0, v4, p5, p6, p1}, Lׅ/h0;->Y(Lׅ/sj0;III)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p2, Lׅ/el;->p:Lׅ/x61;

    .line 22
    .line 23
    const/4 v2, -0x2

    .line 24
    iget v5, v4, Lׅ/sj0;->х:I

    .line 25
    .line 26
    move-object v0, p0

    .line 27
    move v3, p4

    .line 28
    invoke-virtual/range {v0 .. v5}, Lׅ/h0;->W(Lׅ/x61;IILׅ/sj0;I)V

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    return p1
.end method

.method public final e()[Lׅ/x61;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/h0;->a:Lׅ/oy;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, [Lׅ/x61;

    .line 6
    .line 7
    return-object v0
.end method

.method public h(IIIILׅ/vj0;)V
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v10, p3

    .line 4
    .line 5
    move/from16 v4, p4

    .line 6
    .line 7
    move-object/from16 v11, p5

    .line 8
    .line 9
    iget v12, v0, Lׅ/h0;->p:I

    .line 10
    .line 11
    div-int v13, p2, v12

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/h0;->I()I

    .line 14
    .line 15
    .line 16
    move-result v14

    .line 17
    invoke-virtual {v0}, Lׅ/h0;->F()I

    .line 18
    .line 19
    .line 20
    move-result v15

    .line 21
    invoke-virtual {v0}, Lׅ/h0;->Q()I

    .line 22
    .line 23
    .line 24
    move-result v7

    .line 25
    iget v8, v0, Lׅ/h0;->P:I

    .line 26
    .line 27
    if-nez p2, :cond_0

    .line 28
    .line 29
    if-lez v7, :cond_0

    .line 30
    .line 31
    if-le v7, v8, :cond_0

    .line 32
    .line 33
    move v1, v8

    .line 34
    :goto_0
    move/from16 v16, v8

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    move v1, v7

    .line 38
    goto :goto_0

    .line 39
    :goto_1
    iget v8, v0, Lׅ/h0;->C:I

    .line 40
    .line 41
    add-int v2, v14, v1

    .line 42
    .line 43
    iget-object v3, v0, Lׅ/h0;->O:Lׅ/el;

    .line 44
    .line 45
    invoke-virtual {v0}, Lׅ/h0;->N()I

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    if-lez v6, :cond_1

    .line 50
    .line 51
    add-int/2addr v2, v6

    .line 52
    :cond_1
    iput v2, v0, Lׅ/h0;->e:I

    .line 53
    .line 54
    iput v2, v0, Lׅ/h0;->о:I

    .line 55
    .line 56
    move/from16 v17, v1

    .line 57
    .line 58
    move/from16 v18, v17

    .line 59
    .line 60
    move-object/from16 v20, v3

    .line 61
    .line 62
    move v3, v13

    .line 63
    move/from16 v19, v3

    .line 64
    .line 65
    const/16 v21, 0x0

    .line 66
    .line 67
    const/16 v22, 0x0

    .line 68
    .line 69
    const/16 v23, 0x0

    .line 70
    .line 71
    move/from16 v1, p2

    .line 72
    .line 73
    :goto_2
    const-string v9, " me="

    .line 74
    .line 75
    move/from16 v24, v13

    .line 76
    .line 77
    const-string v13, "AbsGridLayoutEngine"

    .line 78
    .line 79
    move/from16 v25, v15

    .line 80
    .line 81
    if-ge v1, v4, :cond_f

    .line 82
    .line 83
    const/4 v5, 0x0

    .line 84
    const/4 v15, 0x0

    .line 85
    const/16 v28, 0x1

    .line 86
    .line 87
    :goto_3
    if-ge v5, v12, :cond_d

    .line 88
    .line 89
    mul-int v1, v3, v12

    .line 90
    .line 91
    add-int/2addr v1, v5

    .line 92
    if-ge v1, v4, :cond_b

    .line 93
    .line 94
    iget v2, v0, Lׅ/h0;->e:I

    .line 95
    .line 96
    invoke-virtual {v0, v1, v4}, Lׅ/h0;->V(II)I

    .line 97
    .line 98
    .line 99
    move-result v29

    .line 100
    if-gez v29, :cond_3

    .line 101
    .line 102
    move v4, v5

    .line 103
    move v5, v1

    .line 104
    invoke-virtual {v11, v0, v5}, Lׅ/vj0;->y(Lׅ/rj0;I)Lׅ/x61;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    if-nez v1, :cond_2

    .line 109
    .line 110
    new-instance v1, Ljava/lang/StringBuilder;

    .line 111
    .line 112
    const-string v4, "DOWN !item !precalcMeasuredSize itemPos="

    .line 113
    .line 114
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    const/4 v4, 0x0

    .line 131
    invoke-static {v13, v1, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 132
    .line 133
    .line 134
    move/from16 v27, v2

    .line 135
    .line 136
    move/from16 v31, v3

    .line 137
    .line 138
    move/from16 v30, v6

    .line 139
    .line 140
    move/from16 v6, p1

    .line 141
    .line 142
    goto/16 :goto_8

    .line 143
    .line 144
    :cond_2
    move/from16 v27, v2

    .line 145
    .line 146
    move/from16 v30, v6

    .line 147
    .line 148
    move/from16 v2, p1

    .line 149
    .line 150
    move/from16 v6, p4

    .line 151
    .line 152
    invoke-virtual/range {v0 .. v6}, Lׅ/h0;->T(Lׅ/x61;IIIII)I

    .line 153
    .line 154
    .line 155
    move-result v29

    .line 156
    move v6, v2

    .line 157
    move/from16 v32, v4

    .line 158
    .line 159
    :goto_4
    move/from16 v31, v3

    .line 160
    .line 161
    goto :goto_5

    .line 162
    :cond_3
    move/from16 v27, v2

    .line 163
    .line 164
    move/from16 v32, v5

    .line 165
    .line 166
    move/from16 v30, v6

    .line 167
    .line 168
    move/from16 v6, p1

    .line 169
    .line 170
    move v5, v1

    .line 171
    const/4 v1, 0x0

    .line 172
    goto :goto_4

    .line 173
    :goto_5
    if-nez v32, :cond_5

    .line 174
    .line 175
    sub-int v2, p4, v5

    .line 176
    .line 177
    if-le v2, v12, :cond_5

    .line 178
    .line 179
    add-int v2, v27, v29

    .line 180
    .line 181
    if-gt v2, v14, :cond_5

    .line 182
    .line 183
    add-int/lit8 v19, v19, 0x1

    .line 184
    .line 185
    mul-int v1, v19, v12

    .line 186
    .line 187
    if-le v10, v1, :cond_4

    .line 188
    .line 189
    move v2, v10

    .line 190
    goto :goto_6

    .line 191
    :cond_4
    move v2, v1

    .line 192
    :goto_6
    invoke-static {v0, v1, v2}, Lׅ/yu0;->i(Lׅ/rj0;II)V

    .line 193
    .line 194
    .line 195
    add-int v18, v18, v29

    .line 196
    .line 197
    add-int v17, v17, v29

    .line 198
    .line 199
    move/from16 v4, p4

    .line 200
    .line 201
    move v1, v5

    .line 202
    move/from16 v2, v27

    .line 203
    .line 204
    move/from16 v15, v29

    .line 205
    .line 206
    const/16 v21, 0x1

    .line 207
    .line 208
    :goto_7
    move/from16 v33, v16

    .line 209
    .line 210
    move/from16 v16, v7

    .line 211
    .line 212
    move/from16 v7, v25

    .line 213
    .line 214
    goto/16 :goto_b

    .line 215
    .line 216
    :cond_5
    if-nez v1, :cond_6

    .line 217
    .line 218
    invoke-virtual {v11, v0, v5}, Lׅ/vj0;->y(Lׅ/rj0;I)Lׅ/x61;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    if-nez v1, :cond_6

    .line 223
    .line 224
    new-instance v1, Ljava/lang/StringBuilder;

    .line 225
    .line 226
    const-string v2, "DOWN !item itemPos="

    .line 227
    .line 228
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    const/4 v4, 0x0

    .line 245
    invoke-static {v13, v1, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 246
    .line 247
    .line 248
    :goto_8
    move/from16 v4, p4

    .line 249
    .line 250
    move/from16 v33, v16

    .line 251
    .line 252
    move/from16 v16, v7

    .line 253
    .line 254
    move/from16 v7, v25

    .line 255
    .line 256
    goto/16 :goto_c

    .line 257
    .line 258
    :cond_6
    invoke-virtual {v1, v6}, Lׅ/x61;->B(I)Lׅ/sj0;

    .line 259
    .line 260
    .line 261
    move-result-object v4

    .line 262
    move v2, v5

    .line 263
    iget v5, v0, Lׅ/h0;->с:I

    .line 264
    .line 265
    move/from16 v3, p4

    .line 266
    .line 267
    invoke-virtual/range {v0 .. v5}, Lׅ/h0;->W(Lׅ/x61;IILׅ/sj0;I)V

    .line 268
    .line 269
    .line 270
    move v5, v3

    .line 271
    move-object v1, v4

    .line 272
    move/from16 v33, v16

    .line 273
    .line 274
    move/from16 v6, v27

    .line 275
    .line 276
    move/from16 v3, v32

    .line 277
    .line 278
    move v4, v2

    .line 279
    move/from16 v16, v7

    .line 280
    .line 281
    move/from16 v7, v29

    .line 282
    .line 283
    move/from16 v2, v31

    .line 284
    .line 285
    invoke-virtual/range {v0 .. v8}, Lׅ/h0;->a0(Lׅ/sj0;IIIIIII)V

    .line 286
    .line 287
    .line 288
    move/from16 v31, v5

    .line 289
    .line 290
    move v5, v4

    .line 291
    move/from16 v4, v31

    .line 292
    .line 293
    move/from16 v31, v2

    .line 294
    .line 295
    if-nez v21, :cond_7

    .line 296
    .line 297
    if-gt v6, v14, :cond_7

    .line 298
    .line 299
    const/16 v21, 0x1

    .line 300
    .line 301
    :cond_7
    if-le v7, v15, :cond_8

    .line 302
    .line 303
    move v15, v7

    .line 304
    :cond_8
    if-le v6, v14, :cond_9

    .line 305
    .line 306
    sub-int v2, v6, v7

    .line 307
    .line 308
    move/from16 v7, v25

    .line 309
    .line 310
    if-ge v2, v7, :cond_a

    .line 311
    .line 312
    const/16 v23, 0x1

    .line 313
    .line 314
    goto :goto_9

    .line 315
    :cond_9
    move/from16 v7, v25

    .line 316
    .line 317
    :cond_a
    :goto_9
    add-int/lit8 v1, v32, 0x1

    .line 318
    .line 319
    move v2, v5

    .line 320
    move v5, v1

    .line 321
    move v1, v2

    .line 322
    move v2, v6

    .line 323
    move/from16 v25, v7

    .line 324
    .line 325
    move/from16 v7, v16

    .line 326
    .line 327
    move/from16 v6, v30

    .line 328
    .line 329
    move/from16 v3, v31

    .line 330
    .line 331
    move/from16 v16, v33

    .line 332
    .line 333
    const/16 v22, 0x1

    .line 334
    .line 335
    goto/16 :goto_3

    .line 336
    .line 337
    :cond_b
    move/from16 v31, v3

    .line 338
    .line 339
    move/from16 v30, v6

    .line 340
    .line 341
    move/from16 v33, v16

    .line 342
    .line 343
    move/from16 v16, v7

    .line 344
    .line 345
    move/from16 v7, v25

    .line 346
    .line 347
    if-eqz v22, :cond_c

    .line 348
    .line 349
    add-int/2addr v2, v15

    .line 350
    iput v2, v0, Lׅ/h0;->e:I

    .line 351
    .line 352
    :cond_c
    :goto_a
    move/from16 v27, v2

    .line 353
    .line 354
    goto :goto_c

    .line 355
    :cond_d
    move/from16 v31, v3

    .line 356
    .line 357
    move/from16 v30, v6

    .line 358
    .line 359
    goto/16 :goto_7

    .line 360
    .line 361
    :goto_b
    add-int/2addr v2, v15

    .line 362
    iput v2, v0, Lׅ/h0;->e:I

    .line 363
    .line 364
    if-lt v2, v7, :cond_e

    .line 365
    .line 366
    sub-int v1, v2, v15

    .line 367
    .line 368
    if-ge v1, v7, :cond_c

    .line 369
    .line 370
    const/16 v23, 0x1

    .line 371
    .line 372
    goto :goto_a

    .line 373
    :cond_e
    add-int/lit8 v3, v31, 0x1

    .line 374
    .line 375
    move v15, v7

    .line 376
    move/from16 v7, v16

    .line 377
    .line 378
    move/from16 v13, v24

    .line 379
    .line 380
    move/from16 v6, v30

    .line 381
    .line 382
    move/from16 v16, v33

    .line 383
    .line 384
    const/16 v23, 0x1

    .line 385
    .line 386
    goto/16 :goto_2

    .line 387
    .line 388
    :cond_f
    move/from16 v31, v3

    .line 389
    .line 390
    move/from16 v30, v6

    .line 391
    .line 392
    move/from16 v33, v16

    .line 393
    .line 394
    const/16 v28, 0x1

    .line 395
    .line 396
    move/from16 v16, v7

    .line 397
    .line 398
    move/from16 v7, v25

    .line 399
    .line 400
    goto :goto_a

    .line 401
    :goto_c
    add-int/lit8 v3, v31, 0x1

    .line 402
    .line 403
    mul-int v3, v3, v12

    .line 404
    .line 405
    add-int/lit8 v3, v3, -0x1

    .line 406
    .line 407
    add-int/lit8 v15, v4, -0x1

    .line 408
    .line 409
    if-lt v3, v15, :cond_10

    .line 410
    .line 411
    move v3, v15

    .line 412
    :cond_10
    add-int v6, v17, v30

    .line 413
    .line 414
    add-int v1, v14, v6

    .line 415
    .line 416
    iput v1, v0, Lׅ/h0;->e:I

    .line 417
    .line 418
    if-lez v4, :cond_20

    .line 419
    .line 420
    if-lez v6, :cond_1e

    .line 421
    .line 422
    if-nez v21, :cond_1e

    .line 423
    .line 424
    if-lez v19, :cond_1e

    .line 425
    .line 426
    sub-int v2, v1, v30

    .line 427
    .line 428
    :goto_d
    add-int/lit8 v5, v19, -0x1

    .line 429
    .line 430
    move/from16 v6, v24

    .line 431
    .line 432
    move/from16 v18, v1

    .line 433
    .line 434
    if-ge v5, v6, :cond_13

    .line 435
    .line 436
    mul-int v1, v5, v12

    .line 437
    .line 438
    if-nez v23, :cond_11

    .line 439
    .line 440
    move v3, v1

    .line 441
    move/from16 v19, v3

    .line 442
    .line 443
    goto :goto_e

    .line 444
    :cond_11
    move/from16 v19, v3

    .line 445
    .line 446
    if-le v1, v3, :cond_12

    .line 447
    .line 448
    move v3, v1

    .line 449
    :cond_12
    :goto_e
    invoke-static {v0, v1, v3}, Lׅ/yu0;->i(Lׅ/rj0;II)V

    .line 450
    .line 451
    .line 452
    goto :goto_f

    .line 453
    :cond_13
    move/from16 v19, v3

    .line 454
    .line 455
    :goto_f
    move/from16 v1, v18

    .line 456
    .line 457
    const/4 v3, 0x0

    .line 458
    move/from16 v18, v2

    .line 459
    .line 460
    :goto_10
    if-ge v3, v12, :cond_1b

    .line 461
    .line 462
    mul-int v2, v5, v12

    .line 463
    .line 464
    add-int/2addr v2, v3

    .line 465
    if-ge v2, v4, :cond_1a

    .line 466
    .line 467
    iget v1, v0, Lׅ/h0;->e:I

    .line 468
    .line 469
    invoke-virtual {v0, v2, v4}, Lׅ/h0;->V(II)I

    .line 470
    .line 471
    .line 472
    move-result v21

    .line 473
    move/from16 v22, v1

    .line 474
    .line 475
    if-gez v21, :cond_15

    .line 476
    .line 477
    invoke-virtual {v11, v0, v2}, Lׅ/vj0;->y(Lׅ/rj0;I)Lׅ/x61;

    .line 478
    .line 479
    .line 480
    move-result-object v1

    .line 481
    if-nez v1, :cond_14

    .line 482
    .line 483
    new-instance v1, Ljava/lang/StringBuilder;

    .line 484
    .line 485
    const-string v3, "UP !item !precalcMeasuredSize itemPos="

    .line 486
    .line 487
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 488
    .line 489
    .line 490
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 491
    .line 492
    .line 493
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 494
    .line 495
    .line 496
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 497
    .line 498
    .line 499
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object v1

    .line 503
    const/4 v2, 0x0

    .line 504
    invoke-static {v13, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 505
    .line 506
    .line 507
    move/from16 v9, p1

    .line 508
    .line 509
    move/from16 v25, v6

    .line 510
    .line 511
    move v13, v7

    .line 512
    move/from16 v24, v12

    .line 513
    .line 514
    move/from16 v3, v19

    .line 515
    .line 516
    move/from16 v12, v30

    .line 517
    .line 518
    move/from16 v19, v5

    .line 519
    .line 520
    goto/16 :goto_16

    .line 521
    .line 522
    :cond_14
    move/from16 v25, v6

    .line 523
    .line 524
    move/from16 v24, v12

    .line 525
    .line 526
    move/from16 v12, v30

    .line 527
    .line 528
    move v6, v4

    .line 529
    move v4, v3

    .line 530
    move v3, v5

    .line 531
    move v5, v2

    .line 532
    move/from16 v2, p1

    .line 533
    .line 534
    invoke-virtual/range {v0 .. v6}, Lׅ/h0;->T(Lׅ/x61;IIIII)I

    .line 535
    .line 536
    .line 537
    move-result v21

    .line 538
    move v6, v3

    .line 539
    move/from16 v29, v4

    .line 540
    .line 541
    move v4, v5

    .line 542
    goto :goto_11

    .line 543
    :cond_15
    move v4, v2

    .line 544
    move/from16 v29, v3

    .line 545
    .line 546
    move/from16 v25, v6

    .line 547
    .line 548
    move/from16 v24, v12

    .line 549
    .line 550
    move/from16 v12, v30

    .line 551
    .line 552
    move/from16 v2, p1

    .line 553
    .line 554
    move v6, v5

    .line 555
    const/4 v1, 0x0

    .line 556
    :goto_11
    if-nez v29, :cond_18

    .line 557
    .line 558
    sub-int v3, v22, v21

    .line 559
    .line 560
    iput v3, v0, Lׅ/h0;->e:I

    .line 561
    .line 562
    sub-int v5, v18, v21

    .line 563
    .line 564
    sub-int v17, v17, v21

    .line 565
    .line 566
    if-lt v3, v7, :cond_17

    .line 567
    .line 568
    if-lez v6, :cond_16

    .line 569
    .line 570
    move/from16 v4, p4

    .line 571
    .line 572
    move v1, v3

    .line 573
    move v2, v5

    .line 574
    move/from16 v30, v12

    .line 575
    .line 576
    move/from16 v3, v19

    .line 577
    .line 578
    move/from16 v12, v24

    .line 579
    .line 580
    move/from16 v24, v25

    .line 581
    .line 582
    move/from16 v19, v6

    .line 583
    .line 584
    goto/16 :goto_d

    .line 585
    .line 586
    :cond_16
    move/from16 v4, p4

    .line 587
    .line 588
    move v1, v3

    .line 589
    move/from16 v18, v5

    .line 590
    .line 591
    move-object/from16 v26, v9

    .line 592
    .line 593
    move v9, v2

    .line 594
    move v2, v6

    .line 595
    :goto_12
    move-object/from16 v31, v13

    .line 596
    .line 597
    const/16 v30, 0x0

    .line 598
    .line 599
    move v13, v7

    .line 600
    goto/16 :goto_14

    .line 601
    .line 602
    :cond_17
    move/from16 v22, v3

    .line 603
    .line 604
    move/from16 v18, v5

    .line 605
    .line 606
    :cond_18
    if-nez v1, :cond_19

    .line 607
    .line 608
    invoke-virtual {v11, v0, v4}, Lׅ/vj0;->y(Lׅ/rj0;I)Lׅ/x61;

    .line 609
    .line 610
    .line 611
    move-result-object v1

    .line 612
    if-nez v1, :cond_19

    .line 613
    .line 614
    new-instance v1, Ljava/lang/StringBuilder;

    .line 615
    .line 616
    const-string v3, "UP !item itemPos="

    .line 617
    .line 618
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 619
    .line 620
    .line 621
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 622
    .line 623
    .line 624
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 625
    .line 626
    .line 627
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 628
    .line 629
    .line 630
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 631
    .line 632
    .line 633
    move-result-object v1

    .line 634
    const/4 v3, 0x0

    .line 635
    invoke-static {v13, v1, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 636
    .line 637
    .line 638
    move/from16 v4, p4

    .line 639
    .line 640
    move v9, v2

    .line 641
    move v13, v7

    .line 642
    move/from16 v3, v19

    .line 643
    .line 644
    move/from16 v19, v6

    .line 645
    .line 646
    goto/16 :goto_16

    .line 647
    .line 648
    :cond_19
    const/4 v3, 0x0

    .line 649
    move v5, v4

    .line 650
    invoke-virtual {v1, v2}, Lׅ/x61;->B(I)Lׅ/sj0;

    .line 651
    .line 652
    .line 653
    move-result-object v4

    .line 654
    move v2, v5

    .line 655
    iget v5, v0, Lׅ/h0;->с:I

    .line 656
    .line 657
    move-object/from16 v30, v3

    .line 658
    .line 659
    move-object/from16 v26, v9

    .line 660
    .line 661
    move/from16 v9, p1

    .line 662
    .line 663
    move/from16 v3, p4

    .line 664
    .line 665
    invoke-virtual/range {v0 .. v5}, Lׅ/h0;->W(Lׅ/x61;IILׅ/sj0;I)V

    .line 666
    .line 667
    .line 668
    move v5, v3

    .line 669
    move-object v1, v4

    .line 670
    move-object/from16 v31, v13

    .line 671
    .line 672
    move/from16 v3, v29

    .line 673
    .line 674
    move v4, v2

    .line 675
    move v2, v6

    .line 676
    move v13, v7

    .line 677
    move/from16 v7, v21

    .line 678
    .line 679
    move/from16 v6, v22

    .line 680
    .line 681
    invoke-virtual/range {v0 .. v8}, Lׅ/h0;->a0(Lׅ/sj0;IIIIIII)V

    .line 682
    .line 683
    .line 684
    move v4, v5

    .line 685
    move v1, v6

    .line 686
    goto :goto_13

    .line 687
    :cond_1a
    move v2, v5

    .line 688
    move/from16 v25, v6

    .line 689
    .line 690
    move-object/from16 v26, v9

    .line 691
    .line 692
    move/from16 v24, v12

    .line 693
    .line 694
    move-object/from16 v31, v13

    .line 695
    .line 696
    move/from16 v12, v30

    .line 697
    .line 698
    const/16 v30, 0x0

    .line 699
    .line 700
    move/from16 v9, p1

    .line 701
    .line 702
    move v13, v7

    .line 703
    move/from16 v29, v3

    .line 704
    .line 705
    :goto_13
    add-int/lit8 v3, v29, 0x1

    .line 706
    .line 707
    move v5, v2

    .line 708
    move/from16 v30, v12

    .line 709
    .line 710
    move v7, v13

    .line 711
    move/from16 v12, v24

    .line 712
    .line 713
    move/from16 v6, v25

    .line 714
    .line 715
    move-object/from16 v9, v26

    .line 716
    .line 717
    move-object/from16 v13, v31

    .line 718
    .line 719
    goto/16 :goto_10

    .line 720
    .line 721
    :cond_1b
    move v2, v5

    .line 722
    move/from16 v25, v6

    .line 723
    .line 724
    move-object/from16 v26, v9

    .line 725
    .line 726
    move/from16 v24, v12

    .line 727
    .line 728
    move/from16 v12, v30

    .line 729
    .line 730
    move/from16 v9, p1

    .line 731
    .line 732
    goto/16 :goto_12

    .line 733
    .line 734
    :goto_14
    if-gt v1, v14, :cond_1c

    .line 735
    .line 736
    goto :goto_15

    .line 737
    :cond_1c
    if-nez v2, :cond_1d

    .line 738
    .line 739
    :goto_15
    move/from16 v3, v19

    .line 740
    .line 741
    move/from16 v19, v2

    .line 742
    .line 743
    goto :goto_16

    .line 744
    :cond_1d
    move/from16 v30, v12

    .line 745
    .line 746
    move v7, v13

    .line 747
    move/from16 v3, v19

    .line 748
    .line 749
    move/from16 v12, v24

    .line 750
    .line 751
    move/from16 v24, v25

    .line 752
    .line 753
    move-object/from16 v9, v26

    .line 754
    .line 755
    move-object/from16 v13, v31

    .line 756
    .line 757
    const/16 v23, 0x1

    .line 758
    .line 759
    move/from16 v19, v2

    .line 760
    .line 761
    move/from16 v2, v18

    .line 762
    .line 763
    goto/16 :goto_d

    .line 764
    .line 765
    :cond_1e
    move/from16 v9, p1

    .line 766
    .line 767
    move v13, v7

    .line 768
    move/from16 v25, v24

    .line 769
    .line 770
    move/from16 v24, v12

    .line 771
    .line 772
    move/from16 v12, v30

    .line 773
    .line 774
    :goto_16
    iget-object v1, v0, Lׅ/rj0;->Р:Lׅ/x61;

    .line 775
    .line 776
    if-eqz v1, :cond_1f

    .line 777
    .line 778
    const/4 v2, 0x1

    .line 779
    invoke-virtual {v1, v2}, Lׅ/x61;->х(Z)V

    .line 780
    .line 781
    .line 782
    :cond_1f
    :goto_17
    const/4 v7, 0x0

    .line 783
    :goto_18
    move/from16 v5, v18

    .line 784
    .line 785
    goto :goto_19

    .line 786
    :cond_20
    move/from16 v9, p1

    .line 787
    .line 788
    move v13, v7

    .line 789
    move/from16 v25, v24

    .line 790
    .line 791
    move/from16 v24, v12

    .line 792
    .line 793
    move/from16 v12, v30

    .line 794
    .line 795
    iget-object v1, v0, Lׅ/rj0;->Р:Lׅ/x61;

    .line 796
    .line 797
    if-eqz v1, :cond_1f

    .line 798
    .line 799
    const/4 v2, -0x4

    .line 800
    invoke-virtual {v11, v0, v1, v2}, Lׅ/vj0;->Р(Lׅ/rj0;Lׅ/x61;I)Z

    .line 801
    .line 802
    .line 803
    iget-object v2, v1, Lׅ/x61;->A:Landroid/view/View;

    .line 804
    .line 805
    if-nez v2, :cond_21

    .line 806
    .line 807
    goto :goto_17

    .line 808
    :cond_21
    invoke-virtual {v1, v9}, Lׅ/x61;->B(I)Lׅ/sj0;

    .line 809
    .line 810
    .line 811
    move-result-object v5

    .line 812
    const/4 v7, 0x0

    .line 813
    invoke-virtual {v0, v1, v2, v5, v7}, Lׅ/rj0;->i(Lׅ/x61;Landroid/view/View;Lׅ/sj0;I)V

    .line 814
    .line 815
    .line 816
    goto :goto_18

    .line 817
    :goto_19
    mul-int v1, v19, v24

    .line 818
    .line 819
    if-le v1, v4, :cond_22

    .line 820
    .line 821
    move v8, v4

    .line 822
    goto :goto_1a

    .line 823
    :cond_22
    move v8, v1

    .line 824
    :goto_1a
    if-ge v3, v8, :cond_23

    .line 825
    .line 826
    move v3, v8

    .line 827
    :cond_23
    if-lt v3, v4, :cond_24

    .line 828
    .line 829
    move v1, v15

    .line 830
    :goto_1b
    move/from16 v2, p2

    .line 831
    .line 832
    goto :goto_1c

    .line 833
    :cond_24
    move v1, v3

    .line 834
    goto :goto_1b

    .line 835
    :goto_1c
    if-ne v2, v8, :cond_25

    .line 836
    .line 837
    if-eq v1, v10, :cond_26

    .line 838
    .line 839
    :cond_25
    invoke-static {v0, v8, v1}, Lׅ/yu0;->i(Lׅ/rj0;II)V

    .line 840
    .line 841
    .line 842
    :cond_26
    sub-int v3, v17, v16

    .line 843
    .line 844
    invoke-virtual {v0, v3}, Lׅ/h0;->U(I)V

    .line 845
    .line 846
    .line 847
    if-nez v19, :cond_27

    .line 848
    .line 849
    if-lez v12, :cond_27

    .line 850
    .line 851
    neg-int v3, v12

    .line 852
    if-lt v5, v3, :cond_27

    .line 853
    .line 854
    move v3, v9

    .line 855
    move v6, v12

    .line 856
    move-object/from16 v2, v20

    .line 857
    .line 858
    move v9, v1

    .line 859
    move-object v1, v11

    .line 860
    invoke-virtual/range {v0 .. v6}, Lׅ/h0;->d0(Lׅ/vj0;Lׅ/el;IIII)Z

    .line 861
    .line 862
    .line 863
    move-result v6

    .line 864
    goto :goto_1d

    .line 865
    :cond_27
    move v9, v1

    .line 866
    move-object/from16 v2, v20

    .line 867
    .line 868
    const/4 v6, 0x0

    .line 869
    :goto_1d
    sub-int v1, v13, v14

    .line 870
    .line 871
    sub-int v3, v27, v5

    .line 872
    .line 873
    iget v4, v0, Lׅ/h0;->d:I

    .line 874
    .line 875
    add-int/2addr v3, v4

    .line 876
    add-int v4, v27, v4

    .line 877
    .line 878
    iput v4, v0, Lׅ/h0;->b:I

    .line 879
    .line 880
    const/4 v10, 0x2

    .line 881
    const/16 v11, 0x20

    .line 882
    .line 883
    const/4 v12, 0x4

    .line 884
    if-nez v3, :cond_2b

    .line 885
    .line 886
    if-lez p4, :cond_29

    .line 887
    .line 888
    if-gez v17, :cond_28

    .line 889
    .line 890
    move/from16 v5, v17

    .line 891
    .line 892
    :goto_1e
    const/4 v1, 0x1

    .line 893
    const/16 v28, 0x4

    .line 894
    .line 895
    goto :goto_20

    .line 896
    :cond_28
    if-nez v17, :cond_2a

    .line 897
    .line 898
    if-eqz p2, :cond_29

    .line 899
    .line 900
    goto :goto_1f

    .line 901
    :cond_29
    const/4 v1, 0x1

    .line 902
    const/4 v5, 0x0

    .line 903
    const/16 v28, 0x1

    .line 904
    .line 905
    goto :goto_20

    .line 906
    :cond_2a
    :goto_1f
    neg-int v5, v1

    .line 907
    goto :goto_1e

    .line 908
    :goto_20
    iput-boolean v1, v0, Lׅ/h0;->h:Z

    .line 909
    .line 910
    move v1, v5

    .line 911
    move/from16 v3, v28

    .line 912
    .line 913
    :goto_21
    const/16 v5, 0x20

    .line 914
    .line 915
    goto :goto_26

    .line 916
    :cond_2b
    const/4 v7, 0x1

    .line 917
    if-le v5, v14, :cond_2d

    .line 918
    .line 919
    if-nez v19, :cond_2c

    .line 920
    .line 921
    sub-int/2addr v5, v14

    .line 922
    move v1, v5

    .line 923
    const/4 v3, 0x2

    .line 924
    :goto_22
    const/4 v5, 0x0

    .line 925
    goto :goto_25

    .line 926
    :cond_2c
    :goto_23
    const/4 v1, 0x0

    .line 927
    const/4 v3, 0x4

    .line 928
    goto :goto_22

    .line 929
    :cond_2d
    if-nez v5, :cond_2e

    .line 930
    .line 931
    if-nez v19, :cond_2c

    .line 932
    .line 933
    iput-boolean v7, v0, Lׅ/h0;->h:Z

    .line 934
    .line 935
    const/4 v1, 0x0

    .line 936
    const/4 v3, 0x1

    .line 937
    goto :goto_22

    .line 938
    :cond_2e
    if-lt v3, v1, :cond_2f

    .line 939
    .line 940
    goto :goto_23

    .line 941
    :cond_2f
    if-nez v19, :cond_30

    .line 942
    .line 943
    sub-int/2addr v5, v14

    .line 944
    :goto_24
    move v1, v5

    .line 945
    const/4 v3, 0x4

    .line 946
    const/16 v5, 0x20

    .line 947
    .line 948
    goto :goto_25

    .line 949
    :cond_30
    sub-int v1, v13, v4

    .line 950
    .line 951
    neg-int v5, v1

    .line 952
    goto :goto_24

    .line 953
    :goto_25
    if-nez v5, :cond_33

    .line 954
    .line 955
    if-ge v4, v13, :cond_31

    .line 956
    .line 957
    if-eq v3, v10, :cond_33

    .line 958
    .line 959
    if-eq v5, v11, :cond_33

    .line 960
    .line 961
    sub-int v15, v13, v4

    .line 962
    .line 963
    neg-int v5, v15

    .line 964
    move v1, v5

    .line 965
    goto :goto_21

    .line 966
    :cond_31
    if-ne v4, v13, :cond_32

    .line 967
    .line 968
    if-lt v9, v15, :cond_32

    .line 969
    .line 970
    const/4 v7, 0x1

    .line 971
    iput-boolean v7, v0, Lׅ/h0;->h:Z

    .line 972
    .line 973
    const/16 v5, 0x10

    .line 974
    .line 975
    goto :goto_26

    .line 976
    :cond_32
    const/4 v7, 0x1

    .line 977
    iput-boolean v7, v0, Lׅ/h0;->h:Z

    .line 978
    .line 979
    const/16 v5, 0x40

    .line 980
    .line 981
    :cond_33
    :goto_26
    if-ne v5, v11, :cond_35

    .line 982
    .line 983
    neg-int v4, v1

    .line 984
    move/from16 v7, v33

    .line 985
    .line 986
    if-le v4, v7, :cond_34

    .line 987
    .line 988
    if-ne v3, v12, :cond_34

    .line 989
    .line 990
    sub-int/2addr v4, v7

    .line 991
    add-int v4, v4, v17

    .line 992
    .line 993
    invoke-virtual {v0, v4}, Lׅ/h0;->b0(I)V

    .line 994
    .line 995
    .line 996
    iget v1, v0, Lׅ/h0;->l:I

    .line 997
    .line 998
    const/16 v28, 0x1

    .line 999
    .line 1000
    add-int/lit8 v1, v1, 0x1

    .line 1001
    .line 1002
    iput v1, v0, Lׅ/h0;->l:I

    .line 1003
    .line 1004
    move/from16 v1, p1

    .line 1005
    .line 1006
    move/from16 v4, p4

    .line 1007
    .line 1008
    move-object/from16 v5, p5

    .line 1009
    .line 1010
    move v2, v8

    .line 1011
    move v3, v9

    .line 1012
    invoke-virtual/range {v0 .. v5}, Lׅ/h0;->h(IIIILׅ/vj0;)V

    .line 1013
    .line 1014
    .line 1015
    iget v1, v0, Lׅ/h0;->l:I

    .line 1016
    .line 1017
    add-int/lit8 v1, v1, -0x1

    .line 1018
    .line 1019
    iput v1, v0, Lׅ/h0;->l:I

    .line 1020
    .line 1021
    return-void

    .line 1022
    :cond_34
    move-object/from16 v20, v2

    .line 1023
    .line 1024
    move v2, v8

    .line 1025
    goto :goto_27

    .line 1026
    :cond_35
    move-object/from16 v20, v2

    .line 1027
    .line 1028
    move v2, v8

    .line 1029
    move/from16 v7, v33

    .line 1030
    .line 1031
    :goto_27
    if-le v1, v7, :cond_37

    .line 1032
    .line 1033
    iget v3, v0, Lׅ/h0;->l:I

    .line 1034
    .line 1035
    const/4 v4, 0x1

    .line 1036
    if-ne v3, v4, :cond_36

    .line 1037
    .line 1038
    neg-int v1, v1

    .line 1039
    sub-int/2addr v1, v7

    .line 1040
    goto :goto_28

    .line 1041
    :cond_36
    sub-int v1, v7, v1

    .line 1042
    .line 1043
    :goto_28
    add-int v1, v17, v1

    .line 1044
    .line 1045
    invoke-virtual {v0, v1}, Lׅ/h0;->b0(I)V

    .line 1046
    .line 1047
    .line 1048
    iget v1, v0, Lׅ/h0;->l:I

    .line 1049
    .line 1050
    add-int/2addr v1, v4

    .line 1051
    iput v1, v0, Lׅ/h0;->l:I

    .line 1052
    .line 1053
    move/from16 v1, p1

    .line 1054
    .line 1055
    move/from16 v4, p4

    .line 1056
    .line 1057
    move-object/from16 v5, p5

    .line 1058
    .line 1059
    move v3, v9

    .line 1060
    invoke-virtual/range {v0 .. v5}, Lׅ/h0;->h(IIIILׅ/vj0;)V

    .line 1061
    .line 1062
    .line 1063
    iget v1, v0, Lׅ/h0;->l:I

    .line 1064
    .line 1065
    add-int/lit8 v1, v1, -0x1

    .line 1066
    .line 1067
    iput v1, v0, Lׅ/h0;->l:I

    .line 1068
    .line 1069
    return-void

    .line 1070
    :cond_37
    move-object/from16 v4, p5

    .line 1071
    .line 1072
    move v15, v9

    .line 1073
    move/from16 v9, p1

    .line 1074
    .line 1075
    or-int v7, v3, v5

    .line 1076
    .line 1077
    iget v8, v0, Lׅ/h0;->m:I

    .line 1078
    .line 1079
    or-int/2addr v7, v8

    .line 1080
    iput v7, v0, Lׅ/rj0;->H:I

    .line 1081
    .line 1082
    iput v1, v0, Lׅ/h0;->р:I

    .line 1083
    .line 1084
    if-eqz v1, :cond_38

    .line 1085
    .line 1086
    if-eq v3, v10, :cond_39

    .line 1087
    .line 1088
    if-ne v3, v12, :cond_38

    .line 1089
    .line 1090
    if-ne v5, v11, :cond_38

    .line 1091
    .line 1092
    goto :goto_2a

    .line 1093
    :cond_38
    :goto_29
    move/from16 v16, v1

    .line 1094
    .line 1095
    goto/16 :goto_2f

    .line 1096
    .line 1097
    :cond_39
    :goto_2a
    iget-boolean v3, v0, Lׅ/h0;->f:Z

    .line 1098
    .line 1099
    if-nez v3, :cond_3a

    .line 1100
    .line 1101
    goto :goto_29

    .line 1102
    :cond_3a
    iget v3, v0, Lׅ/h0;->P:I

    .line 1103
    .line 1104
    iget-boolean v5, v0, Lׅ/h0;->h:Z

    .line 1105
    .line 1106
    if-eqz v5, :cond_38

    .line 1107
    .line 1108
    if-ltz v3, :cond_38

    .line 1109
    .line 1110
    if-eqz v1, :cond_38

    .line 1111
    .line 1112
    int-to-float v5, v1

    .line 1113
    int-to-float v3, v3

    .line 1114
    div-float/2addr v5, v3

    .line 1115
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 1116
    .line 1117
    .line 1118
    move-result v3

    .line 1119
    const v7, 0x3d23d70a    # 0.04f

    .line 1120
    .line 1121
    .line 1122
    mul-float v3, v3, v7

    .line 1123
    .line 1124
    iget v7, v0, Lׅ/h0;->p:I

    .line 1125
    .line 1126
    add-int v8, v15, v7

    .line 1127
    .line 1128
    div-int/2addr v8, v7

    .line 1129
    sub-int v7, v8, v25

    .line 1130
    .line 1131
    if-nez v7, :cond_3b

    .line 1132
    .line 1133
    goto :goto_29

    .line 1134
    :cond_3b
    int-to-float v7, v7

    .line 1135
    const/high16 v10, 0x3f800000    # 1.0f

    .line 1136
    .line 1137
    div-float v7, v10, v7

    .line 1138
    .line 1139
    move/from16 v11, v25

    .line 1140
    .line 1141
    if-gt v11, v8, :cond_38

    .line 1142
    .line 1143
    move v12, v2

    .line 1144
    move v2, v11

    .line 1145
    :goto_2b
    iget v13, v0, Lׅ/h0;->g:I

    .line 1146
    .line 1147
    if-lez v1, :cond_3c

    .line 1148
    .line 1149
    sub-int v14, v2, v11

    .line 1150
    .line 1151
    const/16 v28, 0x1

    .line 1152
    .line 1153
    add-int/lit8 v14, v14, 0x1

    .line 1154
    .line 1155
    int-to-float v14, v14

    .line 1156
    mul-float v14, v14, v7

    .line 1157
    .line 1158
    mul-float v16, v14, v3

    .line 1159
    .line 1160
    add-float v16, v16, v10

    .line 1161
    .line 1162
    mul-float v14, v14, v5

    .line 1163
    .line 1164
    int-to-float v13, v13

    .line 1165
    mul-float v14, v14, v13

    .line 1166
    .line 1167
    invoke-static {v14}, Lkotlin/math/MathKt;->А(F)I

    .line 1168
    .line 1169
    .line 1170
    move-result v13

    .line 1171
    :goto_2c
    move/from16 v14, v16

    .line 1172
    .line 1173
    goto :goto_2d

    .line 1174
    :cond_3c
    const/16 v28, 0x1

    .line 1175
    .line 1176
    sub-int v14, v2, v11

    .line 1177
    .line 1178
    add-int/lit8 v14, v14, 0x1

    .line 1179
    .line 1180
    int-to-float v14, v14

    .line 1181
    mul-float v14, v14, v7

    .line 1182
    .line 1183
    mul-float v16, v14, v5

    .line 1184
    .line 1185
    int-to-float v13, v13

    .line 1186
    mul-float v16, v16, v13

    .line 1187
    .line 1188
    invoke-static/range {v16 .. v16}, Lkotlin/math/MathKt;->А(F)I

    .line 1189
    .line 1190
    .line 1191
    move-result v13

    .line 1192
    mul-float v14, v14, v3

    .line 1193
    .line 1194
    sub-float v16, v10, v14

    .line 1195
    .line 1196
    goto :goto_2c

    .line 1197
    :goto_2d
    move/from16 v16, v1

    .line 1198
    .line 1199
    move v10, v12

    .line 1200
    const/4 v12, 0x0

    .line 1201
    :goto_2e
    iget v1, v0, Lׅ/h0;->p:I

    .line 1202
    .line 1203
    if-ge v12, v1, :cond_3e

    .line 1204
    .line 1205
    if-gt v10, v15, :cond_3e

    .line 1206
    .line 1207
    invoke-virtual {v4, v0, v10}, Lׅ/vj0;->у(Lׅ/rj0;I)Lׅ/x61;

    .line 1208
    .line 1209
    .line 1210
    move-result-object v1

    .line 1211
    if-eqz v1, :cond_3d

    .line 1212
    .line 1213
    invoke-virtual {v1, v9}, Lׅ/x61;->В(I)Lׅ/sj0;

    .line 1214
    .line 1215
    .line 1216
    move-result-object v1

    .line 1217
    if-eqz v1, :cond_3d

    .line 1218
    .line 1219
    invoke-virtual {v0, v1, v14, v13}, Lׅ/h0;->v(Lׅ/sj0;FI)V

    .line 1220
    .line 1221
    .line 1222
    :cond_3d
    add-int/lit8 v12, v12, 0x1

    .line 1223
    .line 1224
    add-int/lit8 v10, v10, 0x1

    .line 1225
    .line 1226
    goto :goto_2e

    .line 1227
    :cond_3e
    if-eq v2, v8, :cond_3f

    .line 1228
    .line 1229
    add-int/lit8 v2, v2, 0x1

    .line 1230
    .line 1231
    move v12, v10

    .line 1232
    move/from16 v1, v16

    .line 1233
    .line 1234
    const/high16 v10, 0x3f800000    # 1.0f

    .line 1235
    .line 1236
    goto :goto_2b

    .line 1237
    :cond_3f
    :goto_2f
    iget v4, v0, Lׅ/rj0;->H:I

    .line 1238
    .line 1239
    move-object/from16 v1, p5

    .line 1240
    .line 1241
    move v3, v9

    .line 1242
    move/from16 v5, v16

    .line 1243
    .line 1244
    move-object/from16 v2, v20

    .line 1245
    .line 1246
    invoke-virtual/range {v0 .. v6}, Lׅ/h0;->z(Lׅ/vj0;Lׅ/el;IIIZ)V

    .line 1247
    .line 1248
    .line 1249
    return-void
.end method

.method public j(Lׅ/sj0;Lׅ/x61;FZ)V
    .locals 7

    .line 1
    iget p2, p0, Lׅ/h0;->c:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iget-object v1, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eq p2, v0, :cond_8

    .line 8
    .line 9
    const/4 p4, 0x2

    .line 10
    const/high16 v0, 0x40000000    # 2.0f

    .line 11
    .line 12
    const/high16 v3, 0x3f800000    # 1.0f

    .line 13
    .line 14
    if-eq p2, p4, :cond_3

    .line 15
    .line 16
    const/4 p4, 0x3

    .line 17
    if-eq p2, p4, :cond_2

    .line 18
    .line 19
    const/4 p4, 0x4

    .line 20
    if-eq p2, p4, :cond_1

    .line 21
    .line 22
    const/4 p4, 0x5

    .line 23
    if-eq p2, p4, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget p2, p1, Lׅ/sj0;->В:I

    .line 27
    .line 28
    int-to-float p2, p2

    .line 29
    iget p4, p0, Lׅ/h0;->n:F

    .line 30
    .line 31
    mul-float p4, p4, p3

    .line 32
    .line 33
    add-float/2addr p4, p2

    .line 34
    float-to-int p2, p4

    .line 35
    iget p4, p1, Lׅ/sj0;->B:I

    .line 36
    .line 37
    int-to-float p4, p4

    .line 38
    iget v0, p0, Lׅ/h0;->q:F

    .line 39
    .line 40
    mul-float v0, v0, p3

    .line 41
    .line 42
    add-float/2addr v0, p4

    .line 43
    float-to-int p3, v0

    .line 44
    invoke-virtual {p1, p2, p3}, Lׅ/sj0;->х(II)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    iget p2, p0, Lׅ/h0;->r:F

    .line 49
    .line 50
    invoke-static {p2, v3, p3, v3}, Lׅ/fw1;->А(FFFF)F

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    iget p4, p1, Lׅ/sj0;->В:I

    .line 55
    .line 56
    iget v1, p1, Lׅ/sj0;->А:I

    .line 57
    .line 58
    add-int/2addr v1, p4

    .line 59
    int-to-float v1, v1

    .line 60
    div-float/2addr v1, v0

    .line 61
    iget v2, p1, Lׅ/sj0;->B:I

    .line 62
    .line 63
    iget v4, p1, Lׅ/sj0;->A:I

    .line 64
    .line 65
    add-int/2addr v4, v2

    .line 66
    int-to-float v4, v4

    .line 67
    div-float/2addr v4, v0

    .line 68
    iget v0, p0, Lׅ/h0;->n:F

    .line 69
    .line 70
    sub-float/2addr v1, v0

    .line 71
    sub-float v0, p2, v3

    .line 72
    .line 73
    mul-float v1, v1, v0

    .line 74
    .line 75
    iget v3, p0, Lׅ/h0;->q:F

    .line 76
    .line 77
    sub-float/2addr v4, v3

    .line 78
    mul-float v4, v4, v0

    .line 79
    .line 80
    int-to-float p4, p4

    .line 81
    add-float/2addr p4, v1

    .line 82
    float-to-int p4, p4

    .line 83
    int-to-float v0, v2

    .line 84
    add-float/2addr v0, v4

    .line 85
    float-to-int v0, v0

    .line 86
    invoke-virtual {p1, p4, v0}, Lׅ/sj0;->х(II)V

    .line 87
    .line 88
    .line 89
    iget p4, p0, Lׅ/h0;->o:F

    .line 90
    .line 91
    mul-float p2, p2, p4

    .line 92
    .line 93
    invoke-virtual {p1, p2}, Lׅ/sj0;->K(F)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, p2}, Lׅ/sj0;->Н(F)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, p1, p3}, Lׅ/h0;->w(Lׅ/sj0;F)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_2
    invoke-virtual {p0, p1, p3}, Lׅ/h0;->w(Lׅ/sj0;F)V

    .line 104
    .line 105
    .line 106
    iget p2, p0, Lׅ/h0;->o:F

    .line 107
    .line 108
    invoke-virtual {p1, p2}, Lׅ/sj0;->K(F)V

    .line 109
    .line 110
    .line 111
    iget p2, p0, Lׅ/h0;->o:F

    .line 112
    .line 113
    invoke-virtual {p1, p2}, Lׅ/sj0;->Н(F)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_3
    iget-object p2, p0, Lׅ/h0;->i:Landroid/graphics/Rect;

    .line 118
    .line 119
    if-nez p2, :cond_4

    .line 120
    .line 121
    :goto_0
    return-void

    .line 122
    :cond_4
    iget p4, p0, Lׅ/h0;->j:F

    .line 123
    .line 124
    cmpg-float p4, p4, v2

    .line 125
    .line 126
    if-nez p4, :cond_7

    .line 127
    .line 128
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    .line 129
    .line 130
    .line 131
    move-result p4

    .line 132
    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-le v1, p4, :cond_5

    .line 137
    .line 138
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    if-ge v2, p4, :cond_5

    .line 143
    .line 144
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    int-to-float v1, v1

    .line 149
    int-to-float p4, p4

    .line 150
    div-float/2addr v1, p4

    .line 151
    goto :goto_1

    .line 152
    :cond_5
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 153
    .line 154
    .line 155
    move-result p4

    .line 156
    int-to-float p4, p4

    .line 157
    int-to-float v1, v1

    .line 158
    div-float v1, p4, v1

    .line 159
    .line 160
    :goto_1
    iput v1, p0, Lׅ/h0;->j:F

    .line 161
    .line 162
    cmpg-float p4, v1, v3

    .line 163
    .line 164
    if-gez p4, :cond_6

    .line 165
    .line 166
    sub-float/2addr v1, v3

    .line 167
    div-float/2addr v1, v0

    .line 168
    goto :goto_2

    .line 169
    :cond_6
    sub-float p4, v3, v1

    .line 170
    .line 171
    neg-float p4, p4

    .line 172
    div-float v1, p4, v0

    .line 173
    .line 174
    :goto_2
    iput v1, p0, Lׅ/h0;->k:F

    .line 175
    .line 176
    :cond_7
    iget p4, p0, Lׅ/h0;->j:F

    .line 177
    .line 178
    iget v0, p0, Lׅ/h0;->k:F

    .line 179
    .line 180
    iget v1, p2, Landroid/graphics/Rect;->left:I

    .line 181
    .line 182
    int-to-float v1, v1

    .line 183
    iget p2, p2, Landroid/graphics/Rect;->top:I

    .line 184
    .line 185
    int-to-float p2, p2

    .line 186
    iget v2, p1, Lׅ/sj0;->В:I

    .line 187
    .line 188
    int-to-float v2, v2

    .line 189
    iget v4, p1, Lׅ/sj0;->B:I

    .line 190
    .line 191
    int-to-float v4, v4

    .line 192
    mul-float v5, v2, p4

    .line 193
    .line 194
    add-float/2addr v5, v1

    .line 195
    mul-float v1, v4, p4

    .line 196
    .line 197
    add-float/2addr v1, p2

    .line 198
    iget p2, p0, Lׅ/h0;->о:I

    .line 199
    .line 200
    int-to-float p2, p2

    .line 201
    mul-float p2, p2, p4

    .line 202
    .line 203
    sub-float/2addr v1, p2

    .line 204
    invoke-virtual {p1}, Lׅ/sj0;->Р()I

    .line 205
    .line 206
    .line 207
    move-result p2

    .line 208
    int-to-float p2, p2

    .line 209
    mul-float p2, p2, v0

    .line 210
    .line 211
    invoke-virtual {p1}, Lׅ/sj0;->B()I

    .line 212
    .line 213
    .line 214
    move-result v6

    .line 215
    int-to-float v6, v6

    .line 216
    mul-float v6, v6, v0

    .line 217
    .line 218
    add-float/2addr v5, p2

    .line 219
    add-float/2addr v1, v6

    .line 220
    invoke-static {p4, v3, p3, v3}, Lׅ/fw1;->А(FFFF)F

    .line 221
    .line 222
    .line 223
    move-result p2

    .line 224
    invoke-static {v5, v2, p3, v2}, Lׅ/fw1;->А(FFFF)F

    .line 225
    .line 226
    .line 227
    move-result p4

    .line 228
    invoke-static {v1, v4, p3, v4}, Lׅ/fw1;->А(FFFF)F

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    const/high16 v1, 0x3f000000    # 0.5f

    .line 233
    .line 234
    add-float/2addr p4, v1

    .line 235
    float-to-int p4, p4

    .line 236
    add-float/2addr v0, v1

    .line 237
    float-to-int v0, v0

    .line 238
    invoke-virtual {p1, p4, v0}, Lׅ/sj0;->х(II)V

    .line 239
    .line 240
    .line 241
    iget p4, p0, Lׅ/h0;->o:F

    .line 242
    .line 243
    mul-float p2, p2, p4

    .line 244
    .line 245
    invoke-virtual {p1, p2}, Lׅ/sj0;->K(F)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {p1, p2}, Lׅ/sj0;->Н(F)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {p0, p1, p3}, Lׅ/h0;->w(Lׅ/sj0;F)V

    .line 252
    .line 253
    .line 254
    return-void

    .line 255
    :cond_8
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    .line 256
    .line 257
    .line 258
    move-result p2

    .line 259
    int-to-float p2, p2

    .line 260
    if-nez p4, :cond_9

    .line 261
    .line 262
    add-float/2addr p2, v2

    .line 263
    goto :goto_3

    .line 264
    :cond_9
    sub-float p2, v2, p2

    .line 265
    .line 266
    :goto_3
    const/4 p4, 0x0

    .line 267
    int-to-float v0, p4

    .line 268
    mul-float p3, p3, p2

    .line 269
    .line 270
    add-float/2addr p3, v0

    .line 271
    float-to-int p2, p3

    .line 272
    invoke-virtual {p1, p2, p4}, Lׅ/sj0;->Х(II)V

    .line 273
    .line 274
    .line 275
    return-void
.end method

.method public l(IZ)V
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    if-eq p1, v0, :cond_3

    .line 3
    .line 4
    iget-object v1, p0, Lׅ/h0;->O:Lׅ/el;

    .line 5
    .line 6
    if-eqz v1, :cond_3

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    iput-boolean v2, v1, Lׅ/el;->o:Z

    .line 10
    .line 11
    if-ne p1, v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-boolean p1, v1, Lׅ/el;->x:Z

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    if-nez p2, :cond_3

    .line 20
    .line 21
    iget p1, v1, Lׅ/el;->р:I

    .line 22
    .line 23
    if-ne p1, v2, :cond_2

    .line 24
    .line 25
    invoke-virtual {v1}, Lׅ/el;->A()V

    .line 26
    .line 27
    .line 28
    :cond_2
    const/4 p1, 0x2

    .line 29
    iput p1, v1, Lׅ/el;->р:I

    .line 30
    .line 31
    :cond_3
    :goto_0
    return-void
.end method

.method public m()V
    .locals 4

    .line 1
    invoke-super {p0}, Lׅ/rj0;->m()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/h0;->O:Lׅ/el;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget v2, v0, Lׅ/el;->р:I

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    if-ne v2, v3, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Lׅ/el;->A()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iput v1, v0, Lׅ/el;->р:I

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    iput-object v2, v0, Lׅ/el;->О:Lׅ/by1;

    .line 21
    .line 22
    :cond_1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 23
    .line 24
    iput v0, p0, Lׅ/h0;->o:F

    .line 25
    .line 26
    iput v1, p0, Lׅ/h0;->C:I

    .line 27
    .line 28
    iget v0, p0, Lׅ/h0;->р:I

    .line 29
    .line 30
    int-to-float v0, v0

    .line 31
    const/4 v2, 0x0

    .line 32
    cmpg-float v0, v0, v2

    .line 33
    .line 34
    if-nez v0, :cond_2

    .line 35
    .line 36
    return-void

    .line 37
    :cond_2
    invoke-virtual {p0, v1}, Lׅ/h0;->b0(I)V

    .line 38
    .line 39
    .line 40
    iput v1, p0, Lׅ/h0;->р:I

    .line 41
    .line 42
    return-void
.end method

.method public n(IZZ)V
    .locals 2

    .line 1
    const/4 p2, 0x3

    .line 2
    if-eq p1, p2, :cond_3

    .line 3
    .line 4
    iget-object p1, p0, Lׅ/h0;->O:Lׅ/el;

    .line 5
    .line 6
    if-eqz p1, :cond_3

    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    iput-boolean p2, p1, Lׅ/el;->o:Z

    .line 10
    .line 11
    iput-boolean p2, p1, Lׅ/el;->x:Z

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p1, Lׅ/el;->о:Lׅ/z62;

    .line 15
    .line 16
    iget v0, p1, Lׅ/el;->р:I

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const/4 v1, 0x2

    .line 22
    if-ne v0, v1, :cond_2

    .line 23
    .line 24
    iput p2, p1, Lׅ/el;->р:I

    .line 25
    .line 26
    if-eqz p3, :cond_1

    .line 27
    .line 28
    iget p2, p1, Lׅ/el;->y:I

    .line 29
    .line 30
    iput p2, p1, Lׅ/el;->X:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget p2, p1, Lׅ/el;->X:I

    .line 34
    .line 35
    iput p2, p1, Lׅ/el;->y:I

    .line 36
    .line 37
    :cond_2
    :goto_0
    if-eqz p3, :cond_3

    .line 38
    .line 39
    iget-object p1, p1, Lׅ/el;->p:Lׅ/x61;

    .line 40
    .line 41
    invoke-virtual {p1}, Lׅ/x61;->А()V

    .line 42
    .line 43
    .line 44
    :cond_3
    :goto_1
    const/4 p1, 0x1

    .line 45
    iput p1, p0, Lׅ/h0;->c:I

    .line 46
    .line 47
    iget-object p1, p0, Lׅ/h0;->i:Landroid/graphics/Rect;

    .line 48
    .line 49
    if-eqz p1, :cond_4

    .line 50
    .line 51
    const/4 p2, -0x1

    .line 52
    iput p2, p1, Landroid/graphics/Rect;->right:I

    .line 53
    .line 54
    iput p2, p1, Landroid/graphics/Rect;->left:I

    .line 55
    .line 56
    const/4 p1, 0x0

    .line 57
    iput p1, p0, Lׅ/h0;->j:F

    .line 58
    .line 59
    :cond_4
    return-void
.end method

.method public final r(II[I)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    aget v1, p3, v0

    .line 3
    .line 4
    const/4 v2, 0x1

    .line 5
    aget v3, p3, v2

    .line 6
    .line 7
    if-lt v1, v3, :cond_0

    .line 8
    .line 9
    sub-int/2addr v3, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-eq p1, v1, :cond_6

    .line 13
    .line 14
    iget v1, p0, Lׅ/h0;->p:I

    .line 15
    .line 16
    div-int v4, p1, v1

    .line 17
    .line 18
    mul-int v4, v4, v1

    .line 19
    .line 20
    if-gez v4, :cond_1

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    :cond_1
    if-le v4, p1, :cond_2

    .line 24
    .line 25
    if-ltz p1, :cond_2

    .line 26
    .line 27
    move v4, p1

    .line 28
    :cond_2
    add-int/2addr v3, v4

    .line 29
    if-lt v3, v4, :cond_3

    .line 30
    .line 31
    if-lt v3, p2, :cond_5

    .line 32
    .line 33
    :cond_3
    if-ge v4, p1, :cond_4

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_4
    move p2, v3

    .line 37
    :cond_5
    :goto_1
    aput v4, p3, v0

    .line 38
    .line 39
    aput p2, p3, v2

    .line 40
    .line 41
    :cond_6
    return-void
.end method

.method public abstract v(Lׅ/sj0;FI)V
.end method

.method public w(Lׅ/sj0;F)V
    .locals 2

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p2, v0, v1}, Lcom/auris/utils/Utils;->Х(FFF)F

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    invoke-virtual {p1, p2}, Lׅ/sj0;->x(F)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public z(Lׅ/vj0;Lׅ/el;IIIZ)V
    .locals 6

    .line 1
    if-eqz p2, :cond_b

    .line 2
    .line 3
    iget-object v0, p2, Lׅ/el;->p:Lׅ/x61;

    .line 4
    .line 5
    invoke-virtual {v0, p3}, Lׅ/x61;->В(I)Lׅ/sj0;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz p6, :cond_3

    .line 11
    .line 12
    iget-boolean v3, v0, Lׅ/x61;->x:Z

    .line 13
    .line 14
    if-eqz v3, :cond_4

    .line 15
    .line 16
    iget-object v3, v0, Lׅ/x61;->A:Landroid/view/View;

    .line 17
    .line 18
    const/4 v4, -0x2

    .line 19
    invoke-virtual {p1, p0, v0, v4}, Lׅ/vj0;->Р(Lׅ/rj0;Lׅ/x61;I)Z

    .line 20
    .line 21
    .line 22
    iget-object v4, v0, Lׅ/x61;->A:Landroid/view/View;

    .line 23
    .line 24
    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-nez v3, :cond_1

    .line 29
    .line 30
    iget v3, p2, Lׅ/el;->A:I

    .line 31
    .line 32
    const/4 v5, -0x1

    .line 33
    if-eq v3, v5, :cond_0

    .line 34
    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    invoke-virtual {v4, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    instance-of v4, v3, Lׅ/by1;

    .line 42
    .line 43
    if-eqz v4, :cond_0

    .line 44
    .line 45
    check-cast v3, Lׅ/by1;

    .line 46
    .line 47
    iput-object v3, p2, Lׅ/el;->О:Lׅ/by1;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const/4 v3, 0x0

    .line 51
    iput-object v3, p2, Lׅ/el;->О:Lׅ/by1;

    .line 52
    .line 53
    :cond_1
    :goto_0
    iget-boolean v3, v0, Lׅ/x61;->x:Z

    .line 54
    .line 55
    if-nez v3, :cond_2

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    new-instance p1, Ljava/lang/AssertionError;

    .line 59
    .line 60
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    throw p1

    .line 64
    :cond_3
    iget-boolean v3, p2, Lׅ/el;->o:Z

    .line 65
    .line 66
    if-nez v3, :cond_4

    .line 67
    .line 68
    invoke-virtual {v0, v2}, Lׅ/x61;->х(Z)V

    .line 69
    .line 70
    .line 71
    :cond_4
    :goto_1
    iget-object v0, p2, Lׅ/el;->Р:Lׅ/x61;

    .line 72
    .line 73
    if-eqz v0, :cond_7

    .line 74
    .line 75
    if-eqz p6, :cond_5

    .line 76
    .line 77
    const/4 v3, -0x5

    .line 78
    invoke-virtual {p1, p0, v0, v3}, Lׅ/vj0;->Р(Lׅ/rj0;Lׅ/x61;I)Z

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_5
    iget-boolean p1, p2, Lׅ/el;->o:Z

    .line 83
    .line 84
    if-nez p1, :cond_6

    .line 85
    .line 86
    invoke-virtual {v0, v2}, Lׅ/x61;->х(Z)V

    .line 87
    .line 88
    .line 89
    :cond_6
    :goto_2
    if-eqz v1, :cond_7

    .line 90
    .line 91
    invoke-virtual {v1}, Lׅ/sj0;->A()Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-nez p1, :cond_7

    .line 96
    .line 97
    invoke-virtual {v0, p3}, Lׅ/x61;->B(I)Lׅ/sj0;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    iget p3, p2, Lׅ/el;->B:I

    .line 102
    .line 103
    iget v0, v1, Lׅ/sj0;->К:F

    .line 104
    .line 105
    iget v3, v1, Lׅ/sj0;->Х:F

    .line 106
    .line 107
    invoke-virtual {p1, v0, v3, p3}, Lׅ/sj0;->y(FFI)V

    .line 108
    .line 109
    .line 110
    iget p3, v1, Lׅ/sj0;->В:I

    .line 111
    .line 112
    iput p3, p1, Lׅ/sj0;->В:I

    .line 113
    .line 114
    iget p3, v1, Lׅ/sj0;->B:I

    .line 115
    .line 116
    iput p3, p1, Lׅ/sj0;->B:I

    .line 117
    .line 118
    iget p3, v1, Lׅ/sj0;->А:I

    .line 119
    .line 120
    iput p3, p1, Lׅ/sj0;->А:I

    .line 121
    .line 122
    iget p3, v1, Lׅ/sj0;->A:I

    .line 123
    .line 124
    iput p3, p1, Lׅ/sj0;->A:I

    .line 125
    .line 126
    :cond_7
    if-eqz p6, :cond_b

    .line 127
    .line 128
    iget-object p1, p2, Lׅ/el;->О:Lׅ/by1;

    .line 129
    .line 130
    if-nez p1, :cond_8

    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_8
    and-int/lit8 p3, p4, 0x2

    .line 134
    .line 135
    if-eqz p3, :cond_a

    .line 136
    .line 137
    if-eqz p5, :cond_a

    .line 138
    .line 139
    iget p3, p2, Lׅ/el;->р:I

    .line 140
    .line 141
    if-nez p3, :cond_9

    .line 142
    .line 143
    if-nez p3, :cond_9

    .line 144
    .line 145
    iput v2, p2, Lׅ/el;->р:I

    .line 146
    .line 147
    check-cast p1, Lcom/auris/widget/player/list/AAImageView;

    .line 148
    .line 149
    invoke-virtual {p1, v2}, Lcom/auris/widget/player/list/AAImageView;->x(Z)V

    .line 150
    .line 151
    .line 152
    :cond_9
    iget p1, p2, Lׅ/el;->р:I

    .line 153
    .line 154
    if-ne p1, v2, :cond_b

    .line 155
    .line 156
    iget-object p1, p2, Lׅ/el;->О:Lׅ/by1;

    .line 157
    .line 158
    if-eqz p1, :cond_b

    .line 159
    .line 160
    check-cast p1, Lcom/auris/widget/player/list/AAImageView;

    .line 161
    .line 162
    iget-boolean p2, p1, Lcom/auris/widget/player/list/AAImageView;->F:Z

    .line 163
    .line 164
    if-eqz p2, :cond_b

    .line 165
    .line 166
    iget p2, p1, Lcom/auris/widget/player/list/AAImageView;->E:I

    .line 167
    .line 168
    if-eq p5, p2, :cond_b

    .line 169
    .line 170
    iput p5, p1, Lcom/auris/widget/player/list/AAImageView;->E:I

    .line 171
    .line 172
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    :cond_a
    iget p1, p2, Lׅ/el;->р:I

    .line 177
    .line 178
    if-ne p1, v2, :cond_b

    .line 179
    .line 180
    invoke-virtual {p2}, Lׅ/el;->A()V

    .line 181
    .line 182
    .line 183
    :cond_b
    :goto_3
    return-void
.end method

.method public final А(Lׅ/sj0;I)F
    .locals 3

    .line 1
    iget v0, p0, Lׅ/h0;->p:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-gt v0, v1, :cond_0

    .line 5
    .line 6
    iget p1, p1, Lׅ/sj0;->В:I

    .line 7
    .line 8
    int-to-float p1, p1

    .line 9
    return p1

    .line 10
    :cond_0
    iget v2, p0, Lׅ/h0;->m:I

    .line 11
    .line 12
    if-eqz v2, :cond_2

    .line 13
    .line 14
    rem-int/2addr p2, v0

    .line 15
    if-nez p2, :cond_1

    .line 16
    .line 17
    iget p1, p1, Lׅ/sj0;->В:I

    .line 18
    .line 19
    int-to-float p1, p1

    .line 20
    return p1

    .line 21
    :cond_1
    sub-int/2addr v0, v1

    .line 22
    if-ne p2, v0, :cond_2

    .line 23
    .line 24
    iget p1, p1, Lׅ/sj0;->А:I

    .line 25
    .line 26
    int-to-float p1, p1

    .line 27
    return p1

    .line 28
    :cond_2
    iget p2, p1, Lׅ/sj0;->А:I

    .line 29
    .line 30
    iget p1, p1, Lׅ/sj0;->В:I

    .line 31
    .line 32
    add-int/2addr p2, p1

    .line 33
    div-int/lit8 p2, p2, 0x2

    .line 34
    .line 35
    int-to-float p1, p2

    .line 36
    return p1
.end method

.method public final В(F)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/h0;->o:F

    .line 2
    .line 3
    return-void
.end method

.method public Н(Lׅ/vj0;IIIILׅ/ro1;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/h0;->N()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sget-object p2, Lׅ/rx1;->х:[I

    .line 6
    .line 7
    const/4 p4, 0x0

    .line 8
    aput p3, p2, p4

    .line 9
    .line 10
    iget p3, p0, Lׅ/h0;->p:I

    .line 11
    .line 12
    add-int/2addr p3, p5

    .line 13
    const/4 v0, 0x1

    .line 14
    sub-int/2addr p3, v0

    .line 15
    aput p3, p2, v0

    .line 16
    .line 17
    invoke-virtual {p0, p5, p4, p2}, Lׅ/h0;->D(IZ[I)V

    .line 18
    .line 19
    .line 20
    aget p3, p2, p4

    .line 21
    .line 22
    aget p2, p2, v0

    .line 23
    .line 24
    iget p5, p0, Lׅ/h0;->d:I

    .line 25
    .line 26
    add-int/2addr p2, p5

    .line 27
    sub-int/2addr p3, p1

    .line 28
    invoke-virtual {p0}, Lׅ/h0;->Q()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    sub-int/2addr p3, p1

    .line 33
    if-gez p3, :cond_0

    .line 34
    .line 35
    const/4 p3, 0x0

    .line 36
    :cond_0
    invoke-virtual {p0}, Lׅ/h0;->G()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-le p2, p1, :cond_2

    .line 41
    .line 42
    iget p5, p0, Lׅ/h0;->р:I

    .line 43
    .line 44
    if-gez p5, :cond_1

    .line 45
    .line 46
    add-int/2addr p1, p5

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    sub-int/2addr p1, p5

    .line 49
    :cond_2
    :goto_0
    iget p5, p0, Lׅ/h0;->m:I

    .line 50
    .line 51
    const/16 v0, 0x1000

    .line 52
    .line 53
    if-ne p5, v0, :cond_3

    .line 54
    .line 55
    iput p2, p6, Lׅ/ro1;->В:I

    .line 56
    .line 57
    iput p3, p6, Lׅ/ro1;->А:I

    .line 58
    .line 59
    iput p1, p6, Lׅ/ro1;->B:I

    .line 60
    .line 61
    iput p4, p6, Lׅ/ro1;->A:I

    .line 62
    .line 63
    iput p4, p6, Lׅ/ro1;->Х:I

    .line 64
    .line 65
    iput p4, p6, Lׅ/ro1;->х:I

    .line 66
    .line 67
    return-void

    .line 68
    :cond_3
    iput p2, p6, Lׅ/ro1;->A:I

    .line 69
    .line 70
    iput p3, p6, Lׅ/ro1;->Х:I

    .line 71
    .line 72
    iput p1, p6, Lׅ/ro1;->х:I

    .line 73
    .line 74
    iput p4, p6, Lׅ/ro1;->В:I

    .line 75
    .line 76
    iput p4, p6, Lׅ/ro1;->А:I

    .line 77
    .line 78
    iput p4, p6, Lׅ/ro1;->B:I

    .line 79
    .line 80
    return-void
.end method

.method public final С(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/h0;->P:I

    .line 2
    .line 3
    return-void
.end method

.method public final Х()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/h0;->P:I

    .line 2
    .line 3
    return v0
.end method

.method public final р(IILׅ/vj0;)Z
    .locals 10

    .line 1
    invoke-virtual {p0}, Lׅ/rj0;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_3

    .line 9
    :cond_0
    iget-object v0, p0, Lׅ/rj0;->B:Lׅ/u9;

    .line 10
    .line 11
    iget-object v2, p0, Lׅ/h0;->O:Lׅ/el;

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    invoke-virtual {v2, p0}, Lׅ/el;->В(Lׅ/h0;)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v2, 0x0

    .line 21
    :goto_0
    int-to-double v2, v2

    .line 22
    neg-double v2, v2

    .line 23
    invoke-virtual {v0}, Lׅ/u9;->А()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    invoke-virtual {v0}, Lׅ/u9;->B()I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    sub-int/2addr v4, v5

    .line 32
    const/4 v5, 0x1

    .line 33
    add-int/2addr v4, v5

    .line 34
    invoke-static {v5, v4}, Ljava/lang/Math;->max(II)I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-lt p1, p2, :cond_2

    .line 39
    .line 40
    add-int/lit8 p1, p2, -0x1

    .line 41
    .line 42
    :cond_2
    const-wide/16 v6, 0x0

    .line 43
    .line 44
    if-gtz p1, :cond_3

    .line 45
    .line 46
    move-wide v2, v6

    .line 47
    const/4 p1, 0x0

    .line 48
    goto :goto_1

    .line 49
    :cond_3
    iget-object v8, p0, Lׅ/rj0;->X:Landroid/graphics/Rect;

    .line 50
    .line 51
    iget v8, v8, Landroid/graphics/Rect;->top:I

    .line 52
    .line 53
    int-to-double v8, v8

    .line 54
    add-double/2addr v2, v8

    .line 55
    :goto_1
    invoke-virtual {p0}, Lׅ/h0;->S()Z

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    if-eqz v8, :cond_4

    .line 60
    .line 61
    invoke-virtual {p0, v6, v7, v2, v3}, Lׅ/rj0;->b(DD)V

    .line 62
    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_4
    invoke-virtual {p0, v2, v3, v6, v7}, Lׅ/rj0;->b(DD)V

    .line 66
    .line 67
    .line 68
    :goto_2
    invoke-virtual {v0}, Lׅ/u9;->B()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-ne v0, p1, :cond_6

    .line 73
    .line 74
    if-nez p1, :cond_5

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_5
    :goto_3
    return v1

    .line 78
    :cond_6
    :goto_4
    sub-int/2addr p2, v5

    .line 79
    add-int/2addr v4, p1

    .line 80
    sub-int/2addr v4, v5

    .line 81
    invoke-static {p2, v4}, Ljava/lang/Math;->min(II)I

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    if-eqz p3, :cond_7

    .line 86
    .line 87
    invoke-static {p0, p1, p2}, Lׅ/yu0;->i(Lׅ/rj0;II)V

    .line 88
    .line 89
    .line 90
    iget p1, p0, Lׅ/h0;->P:I

    .line 91
    .line 92
    iput v1, p0, Lׅ/h0;->P:I

    .line 93
    .line 94
    invoke-virtual {p3, v5, v1}, Lׅ/vj0;->р(ZZ)V

    .line 95
    .line 96
    .line 97
    iput p1, p0, Lׅ/h0;->P:I

    .line 98
    .line 99
    :cond_7
    return v5
.end method

.method public final с(IIZ)V
    .locals 3

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    const/high16 p3, 0x3f000000    # 0.5f

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/high16 p3, 0x3fc00000    # 1.5f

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
    invoke-virtual {p0, v1, p1, p3}, Lׅ/h0;->c(FFF)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final у()V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    iput v0, p0, Lׅ/h0;->c:I

    .line 3
    .line 4
    return-void
.end method

.method public final х()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/h0;->р:I

    .line 2
    .line 3
    return v0
.end method
