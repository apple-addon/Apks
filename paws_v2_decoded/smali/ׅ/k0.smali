.class public abstract Lׅ/k0;
.super Lׅ/aj0;
.source "_"

# interfaces
.implements Lׅ/ti0;
.implements Lׅ/vi0;
.implements Lׅ/yi0;
.implements Lׅ/xi0;
.implements Lׅ/si0;
.implements Lׅ/qt0;
.implements Lׅ/zi0;
.implements Lׅ/wi0;
.implements Lׅ/sz0;
.implements Lׅ/zm1;


# instance fields
.field public C:I

.field public O:Lׅ/xk;

.field public P:I

.field public final a:Lׅ/bx;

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

.field public С:Lׅ/qt0;

.field public о:I

.field public р:I

.field public с:I


# direct methods
.method public constructor <init>(ILׅ/xk;ZF)V
    .locals 5

    .line 1
    invoke-direct {p0}, Lׅ/aj0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    .line 6
    iput v0, p0, Lׅ/k0;->o:F

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput v0, p0, Lׅ/k0;->c:I

    .line 10
    .line 11
    new-instance v1, Lׅ/bx;

    .line 12
    .line 13
    const/4 v2, 0x4

    .line 14
    const-class v3, Lׅ/s51;

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-direct {v1, v4, v2, v3}, Lׅ/bx;-><init>(ZILjava/lang/Class;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lׅ/k0;->a:Lׅ/bx;

    .line 21
    .line 22
    iput-boolean v0, p0, Lׅ/k0;->h:Z

    .line 23
    .line 24
    if-lt p1, v0, :cond_1

    .line 25
    .line 26
    iput p1, p0, Lׅ/k0;->p:I

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lׅ/k0;->Z(Lׅ/xk;)V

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
    iput v4, p0, Lׅ/k0;->m:I

    .line 36
    .line 37
    iput-boolean v0, p0, Lׅ/k0;->f:Z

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
    iput p1, p0, Lׅ/k0;->P:I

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
    iput p1, p0, Lׅ/k0;->g:I

    .line 56
    .line 57
    new-instance p1, Lׅ/s51;

    .line 58
    .line 59
    invoke-direct {p1, v0}, Lׅ/s51;-><init>(Z)V

    .line 60
    .line 61
    .line 62
    const/4 p2, -0x4

    .line 63
    iput p2, p1, Lׅ/s51;->В:I

    .line 64
    .line 65
    iput-object p1, p0, Lׅ/aj0;->Р:Lׅ/s51;

    .line 66
    .line 67
    invoke-virtual {v1, p1}, Lׅ/bx;->B(Ljava/lang/Object;)V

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
    invoke-static {p1, p3}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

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
    iget v0, p0, Lׅ/k0;->p:I

    .line 2
    .line 3
    return v0
.end method

.method public D(IZ[I)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lׅ/k0;->L()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget v0, p0, Lׅ/k0;->p:I

    .line 6
    .line 7
    iget v1, p0, Lׅ/k0;->О:I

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
    iget-object v0, p0, Lׅ/k0;->O:Lׅ/xk;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/xk;->H:[Lׅ/s51;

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
    iget-object v4, p0, Lׅ/k0;->a:Lׅ/bx;

    .line 18
    .line 19
    invoke-virtual {v4, v1, v3}, Lׅ/bx;->X(Ljava/lang/Object;Z)Z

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
    iput-object v0, p0, Lׅ/k0;->O:Lׅ/xk;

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
    iget v0, p0, Lׅ/k0;->О:I

    .line 2
    .line 3
    return v0
.end method

.method public final K()F
    .locals 1

    .line 1
    iget v0, p0, Lׅ/k0;->o:F

    .line 2
    .line 3
    return v0
.end method

.method public L()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/k0;->O:Lׅ/xk;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lׅ/xk;->В(Lׅ/k0;)I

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
    iget-object v0, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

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
    iget-object v0, p0, Lׅ/aj0;->X:Landroid/graphics/Rect;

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
    iget v0, p0, Lׅ/k0;->C:I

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
    iget v0, p0, Lׅ/k0;->m:I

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

.method public T(Lׅ/s51;IIIII)I
    .locals 0

    .line 1
    invoke-virtual {p0, p5, p6}, Lׅ/k0;->V(II)I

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

.method public W(Lׅ/s51;IILׅ/bj0;I)V
    .locals 0

    .line 1
    const/high16 p1, 0x3f800000    # 1.0f

    .line 2
    .line 3
    iget p2, p0, Lׅ/k0;->o:F

    .line 4
    .line 5
    invoke-virtual {p4, p1, p2, p5}, Lׅ/bj0;->y(FFI)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public abstract Y(Lׅ/bj0;III)V
.end method

.method public final Z(Lׅ/xk;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/k0;->O:Lׅ/xk;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/k0;->E()V

    .line 6
    .line 7
    .line 8
    iget v1, v0, Lׅ/xk;->р:I

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/xk;->A()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    iput v1, v0, Lׅ/xk;->р:I

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    iput-object v1, v0, Lׅ/xk;->О:Lׅ/vx1;

    .line 21
    .line 22
    iget-object v2, p0, Lׅ/k0;->С:Lׅ/qt0;

    .line 23
    .line 24
    if-ne v2, v0, :cond_1

    .line 25
    .line 26
    iput-object v1, p0, Lׅ/k0;->С:Lׅ/qt0;

    .line 27
    .line 28
    :cond_1
    iput-object p1, p0, Lׅ/k0;->O:Lׅ/xk;

    .line 29
    .line 30
    iget-object v0, p0, Lׅ/k0;->С:Lׅ/qt0;

    .line 31
    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    iput-object p1, p0, Lׅ/k0;->С:Lׅ/qt0;

    .line 35
    .line 36
    :cond_2
    if-eqz p1, :cond_3

    .line 37
    .line 38
    iget-object p1, p1, Lׅ/xk;->H:[Lׅ/s51;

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
    iget-object v0, p0, Lׅ/k0;->a:Lׅ/bx;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    array-length v1, p1

    .line 51
    invoke-virtual {v0, v1, p1}, Lׅ/bx;->А(I[Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    :cond_3
    return-void
.end method

.method public a(IIZ)V
    .locals 12

    .line 1
    iget-object v0, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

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
    invoke-virtual {p0}, Lׅ/k0;->L()I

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
    iget v6, p0, Lׅ/k0;->p:I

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
    invoke-virtual {p0}, Lׅ/k0;->G()I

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
    sget-object v8, Lׅ/kx1;->х:[I

    .line 52
    .line 53
    aput p1, v8, v4

    .line 54
    .line 55
    aput v7, v8, v2

    .line 56
    .line 57
    invoke-virtual {p0, p2, v4, v8}, Lׅ/k0;->D(IZ[I)V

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
    invoke-virtual {p0, p2, v2, v8}, Lׅ/k0;->D(IZ[I)V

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
    iget v8, p0, Lׅ/k0;->d:I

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
    iget-object v5, p0, Lׅ/aj0;->X:Landroid/graphics/Rect;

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
    invoke-virtual/range {v0 .. v5}, Lׅ/aj0;->u(IIIII)V

    .line 144
    .line 145
    .line 146
    return-void
.end method

.method public abstract a0(Lׅ/bj0;IIIIIII)V
.end method

.method public abstract b0(I)V
.end method

.method public final c(FFF)V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    iput v0, p0, Lׅ/k0;->c:I

    .line 3
    .line 4
    iput p1, p0, Lׅ/k0;->n:F

    .line 5
    .line 6
    iput p2, p0, Lׅ/k0;->q:F

    .line 7
    .line 8
    iput p3, p0, Lׅ/k0;->r:F

    .line 9
    .line 10
    return-void
.end method

.method public c0(Lׅ/ej0;Lׅ/xk;IIII)Z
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
    iget-object p1, p2, Lׅ/xk;->p:Lׅ/s51;

    .line 6
    .line 7
    invoke-virtual {p1, p3}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    iget p1, p2, Lׅ/xk;->P:I

    .line 12
    .line 13
    invoke-virtual {v4, p1}, Lׅ/bj0;->H(I)V

    .line 14
    .line 15
    .line 16
    iget p1, p0, Lׅ/k0;->C:I

    .line 17
    .line 18
    invoke-virtual {p0, v4, p5, p6, p1}, Lׅ/k0;->Y(Lׅ/bj0;III)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p2, Lׅ/xk;->p:Lׅ/s51;

    .line 22
    .line 23
    const/4 v2, -0x2

    .line 24
    iget v5, v4, Lׅ/bj0;->х:I

    .line 25
    .line 26
    move-object v0, p0

    .line 27
    move v3, p4

    .line 28
    invoke-virtual/range {v0 .. v5}, Lׅ/k0;->W(Lׅ/s51;IILׅ/bj0;I)V

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    return p1
.end method

.method public d0(Lׅ/pt0;Lׅ/a61;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/k0;->С:Lׅ/qt0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lׅ/qt0;->d0(Lׅ/pt0;Lׅ/a61;)V

    .line 6
    .line 7
    .line 8
    sget-object p2, Lׅ/rt0;->x:Lׅ/rt0;

    .line 9
    .line 10
    iput-object p2, p1, Lׅ/pt0;->A:Lׅ/rt0;

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const/4 p2, 0x0

    .line 14
    iput p2, p1, Lׅ/pt0;->B:I

    .line 15
    .line 16
    return-void
.end method

.method public final e()[Lׅ/s51;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/k0;->a:Lׅ/bx;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, [Lׅ/s51;

    .line 6
    .line 7
    return-object v0
.end method

.method public h(IIIILׅ/ej0;)V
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
    iget v12, v0, Lׅ/k0;->p:I

    .line 10
    .line 11
    div-int v13, p2, v12

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/k0;->I()I

    .line 14
    .line 15
    .line 16
    move-result v14

    .line 17
    invoke-virtual {v0}, Lׅ/k0;->F()I

    .line 18
    .line 19
    .line 20
    move-result v15

    .line 21
    invoke-virtual {v0}, Lׅ/k0;->Q()I

    .line 22
    .line 23
    .line 24
    move-result v7

    .line 25
    iget v8, v0, Lׅ/k0;->P:I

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
    move/from16 v16, v1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v1, v7

    .line 38
    move/from16 v16, v8

    .line 39
    .line 40
    :goto_0
    iget v8, v0, Lׅ/k0;->C:I

    .line 41
    .line 42
    add-int v2, v14, v1

    .line 43
    .line 44
    iget-object v3, v0, Lׅ/k0;->O:Lׅ/xk;

    .line 45
    .line 46
    invoke-virtual {v0}, Lׅ/k0;->L()I

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-lez v6, :cond_1

    .line 51
    .line 52
    add-int/2addr v2, v6

    .line 53
    :cond_1
    iput v2, v0, Lׅ/k0;->e:I

    .line 54
    .line 55
    iput v2, v0, Lׅ/k0;->о:I

    .line 56
    .line 57
    move/from16 v17, v1

    .line 58
    .line 59
    move/from16 v18, v17

    .line 60
    .line 61
    move-object/from16 v23, v3

    .line 62
    .line 63
    move v3, v13

    .line 64
    move/from16 v22, v3

    .line 65
    .line 66
    const/16 v19, 0x0

    .line 67
    .line 68
    const/16 v20, 0x0

    .line 69
    .line 70
    const/16 v21, 0x0

    .line 71
    .line 72
    move/from16 v1, p2

    .line 73
    .line 74
    :goto_1
    const-string v9, "AbsGridLayoutEngine"

    .line 75
    .line 76
    move/from16 v24, v13

    .line 77
    .line 78
    const-string v13, " me="

    .line 79
    .line 80
    move/from16 v25, v15

    .line 81
    .line 82
    if-ge v1, v4, :cond_f

    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    const/4 v15, 0x0

    .line 86
    const/16 v28, 0x1

    .line 87
    .line 88
    :goto_2
    if-ge v5, v12, :cond_c

    .line 89
    .line 90
    mul-int v1, v3, v12

    .line 91
    .line 92
    add-int/2addr v1, v5

    .line 93
    if-ge v1, v4, :cond_b

    .line 94
    .line 95
    iget v2, v0, Lׅ/k0;->e:I

    .line 96
    .line 97
    invoke-virtual {v0, v1, v4}, Lׅ/k0;->V(II)I

    .line 98
    .line 99
    .line 100
    move-result v29

    .line 101
    if-gez v29, :cond_3

    .line 102
    .line 103
    move v4, v5

    .line 104
    move v5, v1

    .line 105
    invoke-virtual {v11, v0, v5}, Lׅ/ej0;->y(Lׅ/aj0;I)Lׅ/s51;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    if-nez v1, :cond_2

    .line 110
    .line 111
    new-instance v1, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    const-string v4, "DOWN !item !precalcMeasuredSize itemPos="

    .line 114
    .line 115
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    const/4 v4, 0x0

    .line 132
    invoke-static {v9, v1, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 133
    .line 134
    .line 135
    move/from16 v27, v2

    .line 136
    .line 137
    move/from16 v31, v3

    .line 138
    .line 139
    move/from16 v30, v6

    .line 140
    .line 141
    move/from16 v6, p1

    .line 142
    .line 143
    goto/16 :goto_7

    .line 144
    .line 145
    :cond_2
    move/from16 v27, v2

    .line 146
    .line 147
    move/from16 v30, v6

    .line 148
    .line 149
    move/from16 v2, p1

    .line 150
    .line 151
    move/from16 v6, p4

    .line 152
    .line 153
    invoke-virtual/range {v0 .. v6}, Lׅ/k0;->T(Lׅ/s51;IIIII)I

    .line 154
    .line 155
    .line 156
    move-result v29

    .line 157
    move v6, v2

    .line 158
    move/from16 v32, v4

    .line 159
    .line 160
    :goto_3
    move/from16 v31, v3

    .line 161
    .line 162
    goto :goto_4

    .line 163
    :cond_3
    move/from16 v27, v2

    .line 164
    .line 165
    move/from16 v32, v5

    .line 166
    .line 167
    move/from16 v30, v6

    .line 168
    .line 169
    move/from16 v6, p1

    .line 170
    .line 171
    move v5, v1

    .line 172
    const/4 v1, 0x0

    .line 173
    goto :goto_3

    .line 174
    :goto_4
    if-nez v32, :cond_5

    .line 175
    .line 176
    sub-int v2, p4, v5

    .line 177
    .line 178
    if-le v2, v12, :cond_5

    .line 179
    .line 180
    add-int v2, v27, v29

    .line 181
    .line 182
    if-gt v2, v14, :cond_5

    .line 183
    .line 184
    add-int/lit8 v22, v22, 0x1

    .line 185
    .line 186
    mul-int v1, v22, v12

    .line 187
    .line 188
    if-le v10, v1, :cond_4

    .line 189
    .line 190
    move v2, v10

    .line 191
    goto :goto_5

    .line 192
    :cond_4
    move v2, v1

    .line 193
    :goto_5
    invoke-static {v0, v1, v2}, Lׅ/s21;->q(Lׅ/aj0;II)V

    .line 194
    .line 195
    .line 196
    add-int v18, v18, v29

    .line 197
    .line 198
    add-int v17, v17, v29

    .line 199
    .line 200
    move/from16 v4, p4

    .line 201
    .line 202
    move v1, v5

    .line 203
    move/from16 v2, v27

    .line 204
    .line 205
    move/from16 v15, v29

    .line 206
    .line 207
    const/16 v21, 0x1

    .line 208
    .line 209
    :goto_6
    move/from16 v33, v16

    .line 210
    .line 211
    move/from16 v16, v7

    .line 212
    .line 213
    move/from16 v7, v25

    .line 214
    .line 215
    goto/16 :goto_9

    .line 216
    .line 217
    :cond_5
    if-nez v1, :cond_6

    .line 218
    .line 219
    invoke-virtual {v11, v0, v5}, Lׅ/ej0;->y(Lׅ/aj0;I)Lׅ/s51;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    if-nez v1, :cond_6

    .line 224
    .line 225
    new-instance v1, Ljava/lang/StringBuilder;

    .line 226
    .line 227
    const-string v2, "DOWN !item itemPos="

    .line 228
    .line 229
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    const/4 v4, 0x0

    .line 246
    invoke-static {v9, v1, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 247
    .line 248
    .line 249
    :goto_7
    move/from16 v4, p4

    .line 250
    .line 251
    move/from16 v33, v16

    .line 252
    .line 253
    move/from16 v2, v27

    .line 254
    .line 255
    goto/16 :goto_b

    .line 256
    .line 257
    :cond_6
    invoke-virtual {v1, v6}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 258
    .line 259
    .line 260
    move-result-object v4

    .line 261
    move v2, v5

    .line 262
    iget v5, v0, Lׅ/k0;->с:I

    .line 263
    .line 264
    move/from16 v3, p4

    .line 265
    .line 266
    invoke-virtual/range {v0 .. v5}, Lׅ/k0;->W(Lׅ/s51;IILׅ/bj0;I)V

    .line 267
    .line 268
    .line 269
    move v5, v3

    .line 270
    move-object v1, v4

    .line 271
    move/from16 v33, v16

    .line 272
    .line 273
    move/from16 v6, v27

    .line 274
    .line 275
    move/from16 v3, v32

    .line 276
    .line 277
    move v4, v2

    .line 278
    move/from16 v16, v7

    .line 279
    .line 280
    move/from16 v7, v29

    .line 281
    .line 282
    move/from16 v2, v31

    .line 283
    .line 284
    invoke-virtual/range {v0 .. v8}, Lׅ/k0;->a0(Lׅ/bj0;IIIIIII)V

    .line 285
    .line 286
    .line 287
    move/from16 v31, v5

    .line 288
    .line 289
    move v5, v4

    .line 290
    move/from16 v4, v31

    .line 291
    .line 292
    move/from16 v31, v2

    .line 293
    .line 294
    if-nez v21, :cond_7

    .line 295
    .line 296
    if-gt v6, v14, :cond_7

    .line 297
    .line 298
    const/16 v21, 0x1

    .line 299
    .line 300
    :cond_7
    if-le v7, v15, :cond_8

    .line 301
    .line 302
    move v15, v7

    .line 303
    :cond_8
    if-le v6, v14, :cond_9

    .line 304
    .line 305
    sub-int v2, v6, v7

    .line 306
    .line 307
    move/from16 v7, v25

    .line 308
    .line 309
    if-ge v2, v7, :cond_a

    .line 310
    .line 311
    const/16 v20, 0x1

    .line 312
    .line 313
    goto :goto_8

    .line 314
    :cond_9
    move/from16 v7, v25

    .line 315
    .line 316
    :cond_a
    :goto_8
    add-int/lit8 v1, v32, 0x1

    .line 317
    .line 318
    move v2, v5

    .line 319
    move v5, v1

    .line 320
    move v1, v2

    .line 321
    move v2, v6

    .line 322
    move/from16 v25, v7

    .line 323
    .line 324
    move/from16 v7, v16

    .line 325
    .line 326
    move/from16 v6, v30

    .line 327
    .line 328
    move/from16 v3, v31

    .line 329
    .line 330
    move/from16 v16, v33

    .line 331
    .line 332
    const/16 v19, 0x1

    .line 333
    .line 334
    goto/16 :goto_2

    .line 335
    .line 336
    :cond_b
    move/from16 v31, v3

    .line 337
    .line 338
    move/from16 v30, v6

    .line 339
    .line 340
    move/from16 v33, v16

    .line 341
    .line 342
    move/from16 v16, v7

    .line 343
    .line 344
    move/from16 v7, v25

    .line 345
    .line 346
    if-eqz v19, :cond_d

    .line 347
    .line 348
    add-int/2addr v2, v15

    .line 349
    iput v2, v0, Lׅ/k0;->e:I

    .line 350
    .line 351
    goto :goto_a

    .line 352
    :cond_c
    move/from16 v31, v3

    .line 353
    .line 354
    move/from16 v30, v6

    .line 355
    .line 356
    goto/16 :goto_6

    .line 357
    .line 358
    :goto_9
    add-int/2addr v2, v15

    .line 359
    iput v2, v0, Lׅ/k0;->e:I

    .line 360
    .line 361
    if-lt v2, v7, :cond_e

    .line 362
    .line 363
    sub-int v1, v2, v15

    .line 364
    .line 365
    if-ge v1, v7, :cond_d

    .line 366
    .line 367
    move v15, v2

    .line 368
    const/16 v20, 0x1

    .line 369
    .line 370
    goto :goto_c

    .line 371
    :cond_d
    :goto_a
    move v15, v2

    .line 372
    goto :goto_c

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
    const/16 v20, 0x1

    .line 385
    .line 386
    goto/16 :goto_1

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
    :goto_b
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
    add-int/lit8 v1, v4, -0x1

    .line 408
    .line 409
    if-lt v3, v1, :cond_10

    .line 410
    .line 411
    move v3, v1

    .line 412
    :cond_10
    add-int v6, v17, v30

    .line 413
    .line 414
    add-int v2, v14, v6

    .line 415
    .line 416
    iput v2, v0, Lׅ/k0;->e:I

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
    if-lez v22, :cond_1e

    .line 425
    .line 426
    sub-int v5, v2, v30

    .line 427
    .line 428
    :goto_d
    add-int/lit8 v6, v22, -0x1

    .line 429
    .line 430
    move/from16 v19, v15

    .line 431
    .line 432
    move/from16 v15, v24

    .line 433
    .line 434
    move/from16 v21, v1

    .line 435
    .line 436
    if-ge v6, v15, :cond_13

    .line 437
    .line 438
    mul-int v1, v6, v12

    .line 439
    .line 440
    if-nez v20, :cond_11

    .line 441
    .line 442
    move v3, v1

    .line 443
    move/from16 v18, v3

    .line 444
    .line 445
    goto :goto_e

    .line 446
    :cond_11
    move/from16 v18, v3

    .line 447
    .line 448
    if-le v1, v3, :cond_12

    .line 449
    .line 450
    move v3, v1

    .line 451
    :cond_12
    :goto_e
    invoke-static {v0, v1, v3}, Lׅ/s21;->q(Lׅ/aj0;II)V

    .line 452
    .line 453
    .line 454
    goto :goto_f

    .line 455
    :cond_13
    move/from16 v18, v3

    .line 456
    .line 457
    :goto_f
    move/from16 v22, v5

    .line 458
    .line 459
    const/4 v3, 0x0

    .line 460
    :goto_10
    if-ge v3, v12, :cond_1b

    .line 461
    .line 462
    mul-int v1, v6, v12

    .line 463
    .line 464
    add-int v5, v1, v3

    .line 465
    .line 466
    if-ge v5, v4, :cond_1a

    .line 467
    .line 468
    iget v1, v0, Lׅ/k0;->e:I

    .line 469
    .line 470
    invoke-virtual {v0, v5, v4}, Lׅ/k0;->V(II)I

    .line 471
    .line 472
    .line 473
    move-result v2

    .line 474
    if-gez v2, :cond_15

    .line 475
    .line 476
    move/from16 v24, v1

    .line 477
    .line 478
    invoke-virtual {v11, v0, v5}, Lׅ/ej0;->y(Lׅ/aj0;I)Lׅ/s51;

    .line 479
    .line 480
    .line 481
    move-result-object v1

    .line 482
    if-nez v1, :cond_14

    .line 483
    .line 484
    new-instance v1, Ljava/lang/StringBuilder;

    .line 485
    .line 486
    const-string v2, "UP !item !precalcMeasuredSize itemPos="

    .line 487
    .line 488
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 489
    .line 490
    .line 491
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 492
    .line 493
    .line 494
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 495
    .line 496
    .line 497
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 498
    .line 499
    .line 500
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v1

    .line 504
    const/4 v2, 0x0

    .line 505
    invoke-static {v9, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 506
    .line 507
    .line 508
    move/from16 v9, p1

    .line 509
    .line 510
    move v13, v7

    .line 511
    move/from16 v24, v12

    .line 512
    .line 513
    move/from16 v25, v15

    .line 514
    .line 515
    move/from16 v3, v18

    .line 516
    .line 517
    move/from16 v12, v21

    .line 518
    .line 519
    move/from16 v18, v22

    .line 520
    .line 521
    move/from16 v15, v30

    .line 522
    .line 523
    :goto_11
    move/from16 v22, v6

    .line 524
    .line 525
    goto/16 :goto_18

    .line 526
    .line 527
    :cond_14
    move v2, v4

    .line 528
    move v4, v3

    .line 529
    move v3, v6

    .line 530
    move v6, v2

    .line 531
    move/from16 v2, v24

    .line 532
    .line 533
    move/from16 v24, v12

    .line 534
    .line 535
    move/from16 v12, v21

    .line 536
    .line 537
    move/from16 v21, v2

    .line 538
    .line 539
    move/from16 v2, p1

    .line 540
    .line 541
    move/from16 v25, v15

    .line 542
    .line 543
    move/from16 v15, v30

    .line 544
    .line 545
    invoke-virtual/range {v0 .. v6}, Lׅ/k0;->T(Lׅ/s51;IIIII)I

    .line 546
    .line 547
    .line 548
    move-result v27

    .line 549
    move v6, v3

    .line 550
    move/from16 v29, v4

    .line 551
    .line 552
    move v3, v2

    .line 553
    :goto_12
    move v4, v5

    .line 554
    goto :goto_13

    .line 555
    :cond_15
    move/from16 v29, v3

    .line 556
    .line 557
    move/from16 v24, v12

    .line 558
    .line 559
    move/from16 v25, v15

    .line 560
    .line 561
    move/from16 v12, v21

    .line 562
    .line 563
    move/from16 v15, v30

    .line 564
    .line 565
    move/from16 v3, p1

    .line 566
    .line 567
    move/from16 v21, v1

    .line 568
    .line 569
    move/from16 v27, v2

    .line 570
    .line 571
    const/4 v1, 0x0

    .line 572
    goto :goto_12

    .line 573
    :goto_13
    if-nez v29, :cond_18

    .line 574
    .line 575
    sub-int v2, v21, v27

    .line 576
    .line 577
    iput v2, v0, Lׅ/k0;->e:I

    .line 578
    .line 579
    sub-int v5, v22, v27

    .line 580
    .line 581
    sub-int v17, v17, v27

    .line 582
    .line 583
    if-lt v2, v7, :cond_17

    .line 584
    .line 585
    move/from16 v4, p4

    .line 586
    .line 587
    if-lez v6, :cond_16

    .line 588
    .line 589
    move/from16 v22, v6

    .line 590
    .line 591
    move v1, v12

    .line 592
    move/from16 v30, v15

    .line 593
    .line 594
    move/from16 v3, v18

    .line 595
    .line 596
    move/from16 v15, v19

    .line 597
    .line 598
    move/from16 v12, v24

    .line 599
    .line 600
    move/from16 v24, v25

    .line 601
    .line 602
    goto/16 :goto_d

    .line 603
    .line 604
    :cond_16
    move-object/from16 v30, v9

    .line 605
    .line 606
    move v9, v3

    .line 607
    move-object/from16 v31, v13

    .line 608
    .line 609
    const/16 v26, 0x0

    .line 610
    .line 611
    move v3, v6

    .line 612
    :goto_14
    move v13, v7

    .line 613
    goto/16 :goto_16

    .line 614
    .line 615
    :cond_17
    move/from16 v21, v2

    .line 616
    .line 617
    move/from16 v22, v5

    .line 618
    .line 619
    :cond_18
    if-nez v1, :cond_19

    .line 620
    .line 621
    invoke-virtual {v11, v0, v4}, Lׅ/ej0;->y(Lׅ/aj0;I)Lׅ/s51;

    .line 622
    .line 623
    .line 624
    move-result-object v1

    .line 625
    if-nez v1, :cond_19

    .line 626
    .line 627
    new-instance v1, Ljava/lang/StringBuilder;

    .line 628
    .line 629
    const-string v2, "UP !item itemPos="

    .line 630
    .line 631
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 632
    .line 633
    .line 634
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 635
    .line 636
    .line 637
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 638
    .line 639
    .line 640
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 641
    .line 642
    .line 643
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 644
    .line 645
    .line 646
    move-result-object v1

    .line 647
    const/4 v2, 0x0

    .line 648
    invoke-static {v9, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 649
    .line 650
    .line 651
    move/from16 v4, p4

    .line 652
    .line 653
    move v9, v3

    .line 654
    move v13, v7

    .line 655
    move/from16 v3, v18

    .line 656
    .line 657
    move/from16 v18, v22

    .line 658
    .line 659
    goto/16 :goto_11

    .line 660
    .line 661
    :cond_19
    const/4 v2, 0x0

    .line 662
    move v5, v4

    .line 663
    invoke-virtual {v1, v3}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 664
    .line 665
    .line 666
    move-result-object v4

    .line 667
    move-object/from16 v26, v2

    .line 668
    .line 669
    move v2, v5

    .line 670
    iget v5, v0, Lׅ/k0;->с:I

    .line 671
    .line 672
    move-object/from16 v30, v9

    .line 673
    .line 674
    move v9, v3

    .line 675
    move/from16 v3, p4

    .line 676
    .line 677
    invoke-virtual/range {v0 .. v5}, Lׅ/k0;->W(Lׅ/s51;IILׅ/bj0;I)V

    .line 678
    .line 679
    .line 680
    move v5, v3

    .line 681
    move-object v1, v4

    .line 682
    move-object/from16 v31, v13

    .line 683
    .line 684
    move/from16 v3, v29

    .line 685
    .line 686
    move v4, v2

    .line 687
    move v2, v6

    .line 688
    move v13, v7

    .line 689
    move/from16 v6, v21

    .line 690
    .line 691
    move/from16 v7, v27

    .line 692
    .line 693
    invoke-virtual/range {v0 .. v8}, Lׅ/k0;->a0(Lׅ/bj0;IIIIIII)V

    .line 694
    .line 695
    .line 696
    move v4, v5

    .line 697
    move v3, v2

    .line 698
    move v2, v6

    .line 699
    goto :goto_15

    .line 700
    :cond_1a
    move/from16 v29, v3

    .line 701
    .line 702
    move v3, v6

    .line 703
    move/from16 v24, v12

    .line 704
    .line 705
    move-object/from16 v31, v13

    .line 706
    .line 707
    move/from16 v25, v15

    .line 708
    .line 709
    move/from16 v12, v21

    .line 710
    .line 711
    move/from16 v15, v30

    .line 712
    .line 713
    const/16 v26, 0x0

    .line 714
    .line 715
    move v13, v7

    .line 716
    move-object/from16 v30, v9

    .line 717
    .line 718
    move/from16 v9, p1

    .line 719
    .line 720
    :goto_15
    add-int/lit8 v1, v29, 0x1

    .line 721
    .line 722
    move v6, v3

    .line 723
    move/from16 v21, v12

    .line 724
    .line 725
    move v7, v13

    .line 726
    move/from16 v12, v24

    .line 727
    .line 728
    move-object/from16 v9, v30

    .line 729
    .line 730
    move-object/from16 v13, v31

    .line 731
    .line 732
    move v3, v1

    .line 733
    move/from16 v30, v15

    .line 734
    .line 735
    move/from16 v15, v25

    .line 736
    .line 737
    goto/16 :goto_10

    .line 738
    .line 739
    :cond_1b
    move/from16 v24, v12

    .line 740
    .line 741
    move/from16 v25, v15

    .line 742
    .line 743
    move/from16 v12, v21

    .line 744
    .line 745
    move/from16 v15, v30

    .line 746
    .line 747
    move-object/from16 v30, v9

    .line 748
    .line 749
    move/from16 v9, p1

    .line 750
    .line 751
    move/from16 v5, v22

    .line 752
    .line 753
    move v3, v6

    .line 754
    move-object/from16 v31, v13

    .line 755
    .line 756
    const/16 v26, 0x0

    .line 757
    .line 758
    goto/16 :goto_14

    .line 759
    .line 760
    :goto_16
    if-gt v2, v14, :cond_1c

    .line 761
    .line 762
    goto :goto_17

    .line 763
    :cond_1c
    if-nez v3, :cond_1d

    .line 764
    .line 765
    :goto_17
    move/from16 v22, v3

    .line 766
    .line 767
    move/from16 v3, v18

    .line 768
    .line 769
    move/from16 v18, v5

    .line 770
    .line 771
    goto :goto_18

    .line 772
    :cond_1d
    move/from16 v22, v3

    .line 773
    .line 774
    move v1, v12

    .line 775
    move v7, v13

    .line 776
    move/from16 v3, v18

    .line 777
    .line 778
    move/from16 v12, v24

    .line 779
    .line 780
    move/from16 v24, v25

    .line 781
    .line 782
    move-object/from16 v9, v30

    .line 783
    .line 784
    move-object/from16 v13, v31

    .line 785
    .line 786
    const/16 v20, 0x1

    .line 787
    .line 788
    move/from16 v30, v15

    .line 789
    .line 790
    move/from16 v15, v19

    .line 791
    .line 792
    goto/16 :goto_d

    .line 793
    .line 794
    :cond_1e
    move/from16 v9, p1

    .line 795
    .line 796
    move v13, v7

    .line 797
    move/from16 v19, v15

    .line 798
    .line 799
    move/from16 v25, v24

    .line 800
    .line 801
    move/from16 v15, v30

    .line 802
    .line 803
    move/from16 v24, v12

    .line 804
    .line 805
    move v12, v1

    .line 806
    :goto_18
    iget-object v1, v0, Lׅ/aj0;->Р:Lׅ/s51;

    .line 807
    .line 808
    if-eqz v1, :cond_1f

    .line 809
    .line 810
    const/4 v2, 0x1

    .line 811
    invoke-virtual {v1, v2}, Lׅ/s51;->х(Z)V

    .line 812
    .line 813
    .line 814
    :cond_1f
    :goto_19
    const/4 v7, 0x0

    .line 815
    :goto_1a
    move/from16 v5, v18

    .line 816
    .line 817
    goto :goto_1b

    .line 818
    :cond_20
    move/from16 v9, p1

    .line 819
    .line 820
    move v13, v7

    .line 821
    move/from16 v19, v15

    .line 822
    .line 823
    move/from16 v25, v24

    .line 824
    .line 825
    move/from16 v15, v30

    .line 826
    .line 827
    move/from16 v24, v12

    .line 828
    .line 829
    move v12, v1

    .line 830
    iget-object v1, v0, Lׅ/aj0;->Р:Lׅ/s51;

    .line 831
    .line 832
    if-eqz v1, :cond_1f

    .line 833
    .line 834
    const/4 v2, -0x4

    .line 835
    invoke-virtual {v11, v0, v1, v2}, Lׅ/ej0;->Р(Lׅ/aj0;Lׅ/s51;I)Z

    .line 836
    .line 837
    .line 838
    iget-object v2, v1, Lׅ/s51;->A:Landroid/view/View;

    .line 839
    .line 840
    if-nez v2, :cond_21

    .line 841
    .line 842
    goto :goto_19

    .line 843
    :cond_21
    invoke-virtual {v1, v9}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 844
    .line 845
    .line 846
    move-result-object v5

    .line 847
    const/4 v7, 0x0

    .line 848
    invoke-virtual {v0, v1, v2, v5, v7}, Lׅ/aj0;->i(Lׅ/s51;Landroid/view/View;Lׅ/bj0;I)V

    .line 849
    .line 850
    .line 851
    goto :goto_1a

    .line 852
    :goto_1b
    mul-int v1, v22, v24

    .line 853
    .line 854
    if-le v1, v4, :cond_22

    .line 855
    .line 856
    move v8, v4

    .line 857
    goto :goto_1c

    .line 858
    :cond_22
    move v8, v1

    .line 859
    :goto_1c
    if-ge v3, v8, :cond_23

    .line 860
    .line 861
    move v1, v8

    .line 862
    goto :goto_1d

    .line 863
    :cond_23
    move v1, v3

    .line 864
    :goto_1d
    if-lt v1, v4, :cond_24

    .line 865
    .line 866
    move v1, v12

    .line 867
    :cond_24
    move/from16 v2, p2

    .line 868
    .line 869
    if-ne v2, v8, :cond_25

    .line 870
    .line 871
    if-eq v1, v10, :cond_26

    .line 872
    .line 873
    :cond_25
    invoke-static {v0, v8, v1}, Lׅ/s21;->q(Lׅ/aj0;II)V

    .line 874
    .line 875
    .line 876
    :cond_26
    sub-int v3, v17, v16

    .line 877
    .line 878
    invoke-virtual {v0, v3}, Lׅ/k0;->U(I)V

    .line 879
    .line 880
    .line 881
    if-nez v22, :cond_27

    .line 882
    .line 883
    if-lez v15, :cond_27

    .line 884
    .line 885
    neg-int v3, v15

    .line 886
    if-lt v5, v3, :cond_27

    .line 887
    .line 888
    move v3, v9

    .line 889
    move v6, v15

    .line 890
    move-object/from16 v2, v23

    .line 891
    .line 892
    move v9, v1

    .line 893
    move-object v1, v11

    .line 894
    invoke-virtual/range {v0 .. v6}, Lׅ/k0;->c0(Lׅ/ej0;Lׅ/xk;IIII)Z

    .line 895
    .line 896
    .line 897
    move-result v6

    .line 898
    goto :goto_1e

    .line 899
    :cond_27
    move v9, v1

    .line 900
    move-object/from16 v2, v23

    .line 901
    .line 902
    const/4 v6, 0x0

    .line 903
    :goto_1e
    sub-int v15, v13, v14

    .line 904
    .line 905
    sub-int v1, v19, v5

    .line 906
    .line 907
    iget v3, v0, Lׅ/k0;->d:I

    .line 908
    .line 909
    add-int/2addr v1, v3

    .line 910
    add-int v3, v19, v3

    .line 911
    .line 912
    iput v3, v0, Lׅ/k0;->b:I

    .line 913
    .line 914
    const/4 v4, 0x2

    .line 915
    const/4 v10, 0x4

    .line 916
    const/16 v11, 0x20

    .line 917
    .line 918
    if-nez v1, :cond_2b

    .line 919
    .line 920
    if-lez p4, :cond_2a

    .line 921
    .line 922
    if-gez v17, :cond_28

    .line 923
    .line 924
    move/from16 v5, v17

    .line 925
    .line 926
    :goto_1f
    const/4 v1, 0x1

    .line 927
    const/16 v28, 0x4

    .line 928
    .line 929
    goto :goto_20

    .line 930
    :cond_28
    if-nez v17, :cond_29

    .line 931
    .line 932
    if-eqz p2, :cond_2a

    .line 933
    .line 934
    :cond_29
    neg-int v5, v15

    .line 935
    goto :goto_1f

    .line 936
    :cond_2a
    const/4 v1, 0x1

    .line 937
    const/4 v5, 0x0

    .line 938
    const/16 v28, 0x1

    .line 939
    .line 940
    :goto_20
    iput-boolean v1, v0, Lׅ/k0;->h:Z

    .line 941
    .line 942
    move v1, v5

    .line 943
    move/from16 v7, v28

    .line 944
    .line 945
    :goto_21
    const/16 v5, 0x20

    .line 946
    .line 947
    goto :goto_25

    .line 948
    :cond_2b
    const/4 v7, 0x1

    .line 949
    if-le v5, v14, :cond_2c

    .line 950
    .line 951
    if-nez v22, :cond_2e

    .line 952
    .line 953
    sub-int/2addr v5, v14

    .line 954
    move v1, v5

    .line 955
    const/4 v5, 0x0

    .line 956
    const/4 v7, 0x2

    .line 957
    goto :goto_24

    .line 958
    :cond_2c
    if-nez v5, :cond_2d

    .line 959
    .line 960
    if-nez v22, :cond_2e

    .line 961
    .line 962
    iput-boolean v7, v0, Lׅ/k0;->h:Z

    .line 963
    .line 964
    const/4 v1, 0x0

    .line 965
    const/4 v5, 0x0

    .line 966
    const/4 v7, 0x1

    .line 967
    goto :goto_24

    .line 968
    :cond_2d
    if-lt v1, v15, :cond_2f

    .line 969
    .line 970
    :cond_2e
    const/4 v1, 0x0

    .line 971
    const/4 v5, 0x0

    .line 972
    :goto_22
    const/4 v7, 0x4

    .line 973
    goto :goto_24

    .line 974
    :cond_2f
    if-nez v22, :cond_30

    .line 975
    .line 976
    sub-int/2addr v5, v14

    .line 977
    :goto_23
    move v1, v5

    .line 978
    const/16 v5, 0x20

    .line 979
    .line 980
    goto :goto_22

    .line 981
    :cond_30
    sub-int v15, v13, v3

    .line 982
    .line 983
    neg-int v5, v15

    .line 984
    goto :goto_23

    .line 985
    :goto_24
    if-nez v5, :cond_33

    .line 986
    .line 987
    if-ge v3, v13, :cond_31

    .line 988
    .line 989
    if-eq v7, v4, :cond_33

    .line 990
    .line 991
    if-eq v5, v11, :cond_33

    .line 992
    .line 993
    sub-int v15, v13, v3

    .line 994
    .line 995
    neg-int v5, v15

    .line 996
    move v1, v5

    .line 997
    goto :goto_21

    .line 998
    :cond_31
    if-ne v3, v13, :cond_32

    .line 999
    .line 1000
    if-lt v9, v12, :cond_32

    .line 1001
    .line 1002
    const/4 v3, 0x1

    .line 1003
    iput-boolean v3, v0, Lׅ/k0;->h:Z

    .line 1004
    .line 1005
    const/16 v5, 0x10

    .line 1006
    .line 1007
    goto :goto_25

    .line 1008
    :cond_32
    const/4 v3, 0x1

    .line 1009
    iput-boolean v3, v0, Lׅ/k0;->h:Z

    .line 1010
    .line 1011
    const/16 v5, 0x40

    .line 1012
    .line 1013
    :cond_33
    :goto_25
    if-ne v5, v11, :cond_35

    .line 1014
    .line 1015
    neg-int v3, v1

    .line 1016
    move/from16 v12, v33

    .line 1017
    .line 1018
    if-le v3, v12, :cond_34

    .line 1019
    .line 1020
    if-ne v7, v10, :cond_34

    .line 1021
    .line 1022
    sub-int/2addr v3, v12

    .line 1023
    add-int v3, v3, v17

    .line 1024
    .line 1025
    invoke-virtual {v0, v3}, Lׅ/k0;->b0(I)V

    .line 1026
    .line 1027
    .line 1028
    iget v1, v0, Lׅ/k0;->l:I

    .line 1029
    .line 1030
    const/16 v28, 0x1

    .line 1031
    .line 1032
    add-int/lit8 v1, v1, 0x1

    .line 1033
    .line 1034
    iput v1, v0, Lׅ/k0;->l:I

    .line 1035
    .line 1036
    move/from16 v1, p1

    .line 1037
    .line 1038
    move/from16 v4, p4

    .line 1039
    .line 1040
    move-object/from16 v5, p5

    .line 1041
    .line 1042
    move v2, v8

    .line 1043
    move v3, v9

    .line 1044
    invoke-virtual/range {v0 .. v5}, Lׅ/k0;->h(IIIILׅ/ej0;)V

    .line 1045
    .line 1046
    .line 1047
    iget v1, v0, Lׅ/k0;->l:I

    .line 1048
    .line 1049
    add-int/lit8 v1, v1, -0x1

    .line 1050
    .line 1051
    iput v1, v0, Lׅ/k0;->l:I

    .line 1052
    .line 1053
    return-void

    .line 1054
    :cond_34
    move-object/from16 v23, v2

    .line 1055
    .line 1056
    move v2, v8

    .line 1057
    move v3, v9

    .line 1058
    goto :goto_26

    .line 1059
    :cond_35
    move-object/from16 v23, v2

    .line 1060
    .line 1061
    move v2, v8

    .line 1062
    move v3, v9

    .line 1063
    move/from16 v12, v33

    .line 1064
    .line 1065
    :goto_26
    if-le v1, v12, :cond_37

    .line 1066
    .line 1067
    iget v4, v0, Lׅ/k0;->l:I

    .line 1068
    .line 1069
    const/4 v7, 0x1

    .line 1070
    if-ne v4, v7, :cond_36

    .line 1071
    .line 1072
    neg-int v1, v1

    .line 1073
    sub-int/2addr v1, v12

    .line 1074
    goto :goto_27

    .line 1075
    :cond_36
    sub-int v1, v12, v1

    .line 1076
    .line 1077
    :goto_27
    add-int v1, v17, v1

    .line 1078
    .line 1079
    invoke-virtual {v0, v1}, Lׅ/k0;->b0(I)V

    .line 1080
    .line 1081
    .line 1082
    iget v1, v0, Lׅ/k0;->l:I

    .line 1083
    .line 1084
    add-int/2addr v1, v7

    .line 1085
    iput v1, v0, Lׅ/k0;->l:I

    .line 1086
    .line 1087
    move/from16 v1, p1

    .line 1088
    .line 1089
    move/from16 v4, p4

    .line 1090
    .line 1091
    move-object/from16 v5, p5

    .line 1092
    .line 1093
    invoke-virtual/range {v0 .. v5}, Lׅ/k0;->h(IIIILׅ/ej0;)V

    .line 1094
    .line 1095
    .line 1096
    iget v1, v0, Lׅ/k0;->l:I

    .line 1097
    .line 1098
    add-int/lit8 v1, v1, -0x1

    .line 1099
    .line 1100
    iput v1, v0, Lׅ/k0;->l:I

    .line 1101
    .line 1102
    return-void

    .line 1103
    :cond_37
    move-object/from16 v8, p5

    .line 1104
    .line 1105
    move v9, v3

    .line 1106
    move/from16 v3, p1

    .line 1107
    .line 1108
    or-int v12, v7, v5

    .line 1109
    .line 1110
    iget v13, v0, Lׅ/k0;->m:I

    .line 1111
    .line 1112
    or-int/2addr v12, v13

    .line 1113
    iput v12, v0, Lׅ/aj0;->H:I

    .line 1114
    .line 1115
    iput v1, v0, Lׅ/k0;->р:I

    .line 1116
    .line 1117
    if-eqz v1, :cond_38

    .line 1118
    .line 1119
    if-eq v7, v4, :cond_39

    .line 1120
    .line 1121
    if-ne v7, v10, :cond_38

    .line 1122
    .line 1123
    if-ne v5, v11, :cond_38

    .line 1124
    .line 1125
    goto :goto_29

    .line 1126
    :cond_38
    :goto_28
    move/from16 v16, v1

    .line 1127
    .line 1128
    goto/16 :goto_2e

    .line 1129
    .line 1130
    :cond_39
    :goto_29
    iget-boolean v4, v0, Lׅ/k0;->f:Z

    .line 1131
    .line 1132
    if-nez v4, :cond_3a

    .line 1133
    .line 1134
    goto :goto_28

    .line 1135
    :cond_3a
    iget v4, v0, Lׅ/k0;->P:I

    .line 1136
    .line 1137
    iget-boolean v5, v0, Lׅ/k0;->h:Z

    .line 1138
    .line 1139
    if-eqz v5, :cond_38

    .line 1140
    .line 1141
    if-ltz v4, :cond_38

    .line 1142
    .line 1143
    if-eqz v1, :cond_38

    .line 1144
    .line 1145
    int-to-float v5, v1

    .line 1146
    int-to-float v4, v4

    .line 1147
    div-float/2addr v5, v4

    .line 1148
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 1149
    .line 1150
    .line 1151
    move-result v4

    .line 1152
    const v7, 0x3d23d70a    # 0.04f

    .line 1153
    .line 1154
    .line 1155
    mul-float v4, v4, v7

    .line 1156
    .line 1157
    iget v7, v0, Lׅ/k0;->p:I

    .line 1158
    .line 1159
    add-int v10, v9, v7

    .line 1160
    .line 1161
    div-int/2addr v10, v7

    .line 1162
    sub-int v7, v10, v25

    .line 1163
    .line 1164
    if-nez v7, :cond_3b

    .line 1165
    .line 1166
    goto :goto_28

    .line 1167
    :cond_3b
    int-to-float v7, v7

    .line 1168
    const/high16 v11, 0x3f800000    # 1.0f

    .line 1169
    .line 1170
    div-float v7, v11, v7

    .line 1171
    .line 1172
    move/from16 v15, v25

    .line 1173
    .line 1174
    if-gt v15, v10, :cond_38

    .line 1175
    .line 1176
    move v12, v15

    .line 1177
    :goto_2a
    iget v13, v0, Lׅ/k0;->g:I

    .line 1178
    .line 1179
    if-lez v1, :cond_3c

    .line 1180
    .line 1181
    sub-int v14, v12, v15

    .line 1182
    .line 1183
    const/16 v28, 0x1

    .line 1184
    .line 1185
    add-int/lit8 v14, v14, 0x1

    .line 1186
    .line 1187
    int-to-float v14, v14

    .line 1188
    mul-float v14, v14, v7

    .line 1189
    .line 1190
    mul-float v16, v14, v4

    .line 1191
    .line 1192
    add-float v16, v16, v11

    .line 1193
    .line 1194
    mul-float v14, v14, v5

    .line 1195
    .line 1196
    int-to-float v13, v13

    .line 1197
    mul-float v14, v14, v13

    .line 1198
    .line 1199
    invoke-static {v14}, Lkotlin/math/MathKt;->А(F)I

    .line 1200
    .line 1201
    .line 1202
    move-result v13

    .line 1203
    :goto_2b
    move/from16 v14, v16

    .line 1204
    .line 1205
    goto :goto_2c

    .line 1206
    :cond_3c
    const/16 v28, 0x1

    .line 1207
    .line 1208
    sub-int v14, v12, v15

    .line 1209
    .line 1210
    add-int/lit8 v14, v14, 0x1

    .line 1211
    .line 1212
    int-to-float v14, v14

    .line 1213
    mul-float v14, v14, v7

    .line 1214
    .line 1215
    mul-float v16, v14, v5

    .line 1216
    .line 1217
    int-to-float v13, v13

    .line 1218
    mul-float v16, v16, v13

    .line 1219
    .line 1220
    invoke-static/range {v16 .. v16}, Lkotlin/math/MathKt;->А(F)I

    .line 1221
    .line 1222
    .line 1223
    move-result v13

    .line 1224
    mul-float v14, v14, v4

    .line 1225
    .line 1226
    sub-float v16, v11, v14

    .line 1227
    .line 1228
    goto :goto_2b

    .line 1229
    :goto_2c
    move/from16 v16, v1

    .line 1230
    .line 1231
    const/4 v11, 0x0

    .line 1232
    :goto_2d
    iget v1, v0, Lׅ/k0;->p:I

    .line 1233
    .line 1234
    if-ge v11, v1, :cond_3e

    .line 1235
    .line 1236
    if-gt v2, v9, :cond_3e

    .line 1237
    .line 1238
    invoke-virtual {v8, v0, v2}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v1

    .line 1242
    if-eqz v1, :cond_3d

    .line 1243
    .line 1244
    invoke-virtual {v1, v3}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 1245
    .line 1246
    .line 1247
    move-result-object v1

    .line 1248
    if-eqz v1, :cond_3d

    .line 1249
    .line 1250
    invoke-virtual {v0, v1, v14, v13}, Lׅ/k0;->v(Lׅ/bj0;FI)V

    .line 1251
    .line 1252
    .line 1253
    :cond_3d
    add-int/lit8 v11, v11, 0x1

    .line 1254
    .line 1255
    add-int/lit8 v2, v2, 0x1

    .line 1256
    .line 1257
    goto :goto_2d

    .line 1258
    :cond_3e
    if-eq v12, v10, :cond_3f

    .line 1259
    .line 1260
    add-int/lit8 v12, v12, 0x1

    .line 1261
    .line 1262
    move/from16 v1, v16

    .line 1263
    .line 1264
    const/high16 v11, 0x3f800000    # 1.0f

    .line 1265
    .line 1266
    goto :goto_2a

    .line 1267
    :cond_3f
    :goto_2e
    iget v4, v0, Lׅ/aj0;->H:I

    .line 1268
    .line 1269
    move-object v1, v8

    .line 1270
    move/from16 v5, v16

    .line 1271
    .line 1272
    move-object/from16 v2, v23

    .line 1273
    .line 1274
    invoke-virtual/range {v0 .. v6}, Lׅ/k0;->z(Lׅ/ej0;Lׅ/xk;IIIZ)V

    .line 1275
    .line 1276
    .line 1277
    return-void
.end method

.method public j(Lׅ/bj0;Lׅ/s51;FZ)V
    .locals 7

    .line 1
    iget p2, p0, Lׅ/k0;->c:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iget-object v1, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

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
    iget p2, p1, Lׅ/bj0;->В:I

    .line 27
    .line 28
    int-to-float p2, p2

    .line 29
    iget p4, p0, Lׅ/k0;->n:F

    .line 30
    .line 31
    mul-float p4, p4, p3

    .line 32
    .line 33
    add-float/2addr p4, p2

    .line 34
    float-to-int p2, p4

    .line 35
    iget p4, p1, Lׅ/bj0;->B:I

    .line 36
    .line 37
    int-to-float p4, p4

    .line 38
    iget v0, p0, Lׅ/k0;->q:F

    .line 39
    .line 40
    mul-float v0, v0, p3

    .line 41
    .line 42
    add-float/2addr v0, p4

    .line 43
    float-to-int p3, v0

    .line 44
    invoke-virtual {p1, p2, p3}, Lׅ/bj0;->х(II)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    iget p2, p0, Lׅ/k0;->r:F

    .line 49
    .line 50
    invoke-static {p2, v3, p3, v3}, Lׅ/hw1;->X(FFFF)F

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    iget p4, p1, Lׅ/bj0;->В:I

    .line 55
    .line 56
    iget v1, p1, Lׅ/bj0;->А:I

    .line 57
    .line 58
    add-int/2addr v1, p4

    .line 59
    int-to-float v1, v1

    .line 60
    div-float/2addr v1, v0

    .line 61
    iget v2, p1, Lׅ/bj0;->B:I

    .line 62
    .line 63
    iget v4, p1, Lׅ/bj0;->A:I

    .line 64
    .line 65
    add-int/2addr v4, v2

    .line 66
    int-to-float v4, v4

    .line 67
    div-float/2addr v4, v0

    .line 68
    iget v0, p0, Lׅ/k0;->n:F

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
    iget v3, p0, Lׅ/k0;->q:F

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
    invoke-virtual {p1, p4, v0}, Lׅ/bj0;->х(II)V

    .line 87
    .line 88
    .line 89
    iget p4, p0, Lׅ/k0;->o:F

    .line 90
    .line 91
    mul-float p2, p2, p4

    .line 92
    .line 93
    invoke-virtual {p1, p2}, Lׅ/bj0;->K(F)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, p2}, Lׅ/bj0;->Н(F)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, p1, p3}, Lׅ/k0;->w(Lׅ/bj0;F)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_2
    invoke-virtual {p0, p1, p3}, Lׅ/k0;->w(Lׅ/bj0;F)V

    .line 104
    .line 105
    .line 106
    iget p2, p0, Lׅ/k0;->o:F

    .line 107
    .line 108
    invoke-virtual {p1, p2}, Lׅ/bj0;->K(F)V

    .line 109
    .line 110
    .line 111
    iget p2, p0, Lׅ/k0;->o:F

    .line 112
    .line 113
    invoke-virtual {p1, p2}, Lׅ/bj0;->Н(F)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_3
    iget-object p2, p0, Lׅ/k0;->i:Landroid/graphics/Rect;

    .line 118
    .line 119
    if-nez p2, :cond_4

    .line 120
    .line 121
    :goto_0
    return-void

    .line 122
    :cond_4
    iget p4, p0, Lׅ/k0;->j:F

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
    iput v1, p0, Lׅ/k0;->j:F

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
    iput v1, p0, Lׅ/k0;->k:F

    .line 175
    .line 176
    :cond_7
    iget p4, p0, Lׅ/k0;->j:F

    .line 177
    .line 178
    iget v0, p0, Lׅ/k0;->k:F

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
    iget v2, p1, Lׅ/bj0;->В:I

    .line 187
    .line 188
    int-to-float v2, v2

    .line 189
    iget v4, p1, Lׅ/bj0;->B:I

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
    iget p2, p0, Lׅ/k0;->о:I

    .line 199
    .line 200
    int-to-float p2, p2

    .line 201
    mul-float p2, p2, p4

    .line 202
    .line 203
    sub-float/2addr v1, p2

    .line 204
    invoke-virtual {p1}, Lׅ/bj0;->Р()I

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
    invoke-virtual {p1}, Lׅ/bj0;->B()I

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
    invoke-static {p4, v3, p3, v3}, Lׅ/hw1;->X(FFFF)F

    .line 221
    .line 222
    .line 223
    move-result p2

    .line 224
    invoke-static {v5, v2, p3, v2}, Lׅ/hw1;->X(FFFF)F

    .line 225
    .line 226
    .line 227
    move-result p4

    .line 228
    invoke-static {v1, v4, p3, v4}, Lׅ/hw1;->X(FFFF)F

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
    invoke-virtual {p1, p4, v0}, Lׅ/bj0;->х(II)V

    .line 239
    .line 240
    .line 241
    iget p4, p0, Lׅ/k0;->o:F

    .line 242
    .line 243
    mul-float p2, p2, p4

    .line 244
    .line 245
    invoke-virtual {p1, p2}, Lׅ/bj0;->K(F)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {p1, p2}, Lׅ/bj0;->Н(F)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {p0, p1, p3}, Lׅ/k0;->w(Lׅ/bj0;F)V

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
    invoke-virtual {p1, p2, p4}, Lׅ/bj0;->Х(II)V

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
    iget-object v1, p0, Lׅ/k0;->O:Lׅ/xk;

    .line 5
    .line 6
    if-eqz v1, :cond_3

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    iput-boolean v2, v1, Lׅ/xk;->o:Z

    .line 10
    .line 11
    if-ne p1, v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-boolean p1, v1, Lׅ/xk;->x:Z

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
    iget p1, v1, Lׅ/xk;->р:I

    .line 22
    .line 23
    if-ne p1, v2, :cond_2

    .line 24
    .line 25
    invoke-virtual {v1}, Lׅ/xk;->A()V

    .line 26
    .line 27
    .line 28
    :cond_2
    const/4 p1, 0x2

    .line 29
    iput p1, v1, Lׅ/xk;->р:I

    .line 30
    .line 31
    :cond_3
    :goto_0
    return-void
.end method

.method public m()V
    .locals 4

    .line 1
    invoke-super {p0}, Lׅ/aj0;->m()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/k0;->O:Lׅ/xk;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget v2, v0, Lׅ/xk;->р:I

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    if-ne v2, v3, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Lׅ/xk;->A()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iput v1, v0, Lׅ/xk;->р:I

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    iput-object v2, v0, Lׅ/xk;->О:Lׅ/vx1;

    .line 21
    .line 22
    :cond_1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 23
    .line 24
    iput v0, p0, Lׅ/k0;->o:F

    .line 25
    .line 26
    iput v1, p0, Lׅ/k0;->C:I

    .line 27
    .line 28
    iget v0, p0, Lׅ/k0;->р:I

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
    invoke-virtual {p0, v1}, Lׅ/k0;->b0(I)V

    .line 38
    .line 39
    .line 40
    iput v1, p0, Lׅ/k0;->р:I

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
    iget-object p1, p0, Lׅ/k0;->O:Lׅ/xk;

    .line 5
    .line 6
    if-eqz p1, :cond_3

    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    iput-boolean p2, p1, Lׅ/xk;->o:Z

    .line 10
    .line 11
    iput-boolean p2, p1, Lׅ/xk;->x:Z

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p1, Lׅ/xk;->о:Lׅ/q62;

    .line 15
    .line 16
    iget v0, p1, Lׅ/xk;->р:I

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
    iput p2, p1, Lׅ/xk;->р:I

    .line 25
    .line 26
    if-eqz p3, :cond_1

    .line 27
    .line 28
    iget p2, p1, Lׅ/xk;->y:I

    .line 29
    .line 30
    iput p2, p1, Lׅ/xk;->X:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget p2, p1, Lׅ/xk;->X:I

    .line 34
    .line 35
    iput p2, p1, Lׅ/xk;->y:I

    .line 36
    .line 37
    :cond_2
    :goto_0
    if-eqz p3, :cond_3

    .line 38
    .line 39
    iget-object p1, p1, Lׅ/xk;->p:Lׅ/s51;

    .line 40
    .line 41
    invoke-virtual {p1}, Lׅ/s51;->А()V

    .line 42
    .line 43
    .line 44
    :cond_3
    :goto_1
    const/4 p1, 0x1

    .line 45
    iput p1, p0, Lׅ/k0;->c:I

    .line 46
    .line 47
    iget-object p1, p0, Lׅ/k0;->i:Landroid/graphics/Rect;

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
    iput p1, p0, Lׅ/k0;->j:F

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
    iget v1, p0, Lׅ/k0;->p:I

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

.method public abstract v(Lׅ/bj0;FI)V
.end method

.method public w(Lׅ/bj0;F)V
    .locals 2

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p2, v0, v1}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    invoke-virtual {p1, p2}, Lׅ/bj0;->x(F)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public z(Lׅ/ej0;Lׅ/xk;IIIZ)V
    .locals 6

    .line 1
    if-eqz p2, :cond_b

    .line 2
    .line 3
    iget-object v0, p2, Lׅ/xk;->p:Lׅ/s51;

    .line 4
    .line 5
    invoke-virtual {v0, p3}, Lׅ/s51;->В(I)Lׅ/bj0;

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
    iget-boolean v3, v0, Lׅ/s51;->x:Z

    .line 13
    .line 14
    if-eqz v3, :cond_4

    .line 15
    .line 16
    iget-object v3, v0, Lׅ/s51;->A:Landroid/view/View;

    .line 17
    .line 18
    const/4 v4, -0x2

    .line 19
    invoke-virtual {p1, p0, v0, v4}, Lׅ/ej0;->Р(Lׅ/aj0;Lׅ/s51;I)Z

    .line 20
    .line 21
    .line 22
    iget-object v4, v0, Lׅ/s51;->A:Landroid/view/View;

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
    iget v3, p2, Lׅ/xk;->A:I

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
    instance-of v4, v3, Lׅ/vx1;

    .line 42
    .line 43
    if-eqz v4, :cond_0

    .line 44
    .line 45
    check-cast v3, Lׅ/vx1;

    .line 46
    .line 47
    iput-object v3, p2, Lׅ/xk;->О:Lׅ/vx1;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const/4 v3, 0x0

    .line 51
    iput-object v3, p2, Lׅ/xk;->О:Lׅ/vx1;

    .line 52
    .line 53
    :cond_1
    :goto_0
    iget-boolean v3, v0, Lׅ/s51;->x:Z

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
    iget-boolean v3, p2, Lׅ/xk;->o:Z

    .line 65
    .line 66
    if-nez v3, :cond_4

    .line 67
    .line 68
    invoke-virtual {v0, v2}, Lׅ/s51;->х(Z)V

    .line 69
    .line 70
    .line 71
    :cond_4
    :goto_1
    iget-object v0, p2, Lׅ/xk;->Р:Lׅ/s51;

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
    invoke-virtual {p1, p0, v0, v3}, Lׅ/ej0;->Р(Lׅ/aj0;Lׅ/s51;I)Z

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_5
    iget-boolean p1, p2, Lׅ/xk;->o:Z

    .line 83
    .line 84
    if-nez p1, :cond_6

    .line 85
    .line 86
    invoke-virtual {v0, v2}, Lׅ/s51;->х(Z)V

    .line 87
    .line 88
    .line 89
    :cond_6
    :goto_2
    if-eqz v1, :cond_7

    .line 90
    .line 91
    invoke-virtual {v1}, Lׅ/bj0;->A()Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-nez p1, :cond_7

    .line 96
    .line 97
    invoke-virtual {v0, p3}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    iget p3, p2, Lׅ/xk;->B:I

    .line 102
    .line 103
    iget v0, v1, Lׅ/bj0;->К:F

    .line 104
    .line 105
    iget v3, v1, Lׅ/bj0;->Х:F

    .line 106
    .line 107
    invoke-virtual {p1, v0, v3, p3}, Lׅ/bj0;->y(FFI)V

    .line 108
    .line 109
    .line 110
    iget p3, v1, Lׅ/bj0;->В:I

    .line 111
    .line 112
    iput p3, p1, Lׅ/bj0;->В:I

    .line 113
    .line 114
    iget p3, v1, Lׅ/bj0;->B:I

    .line 115
    .line 116
    iput p3, p1, Lׅ/bj0;->B:I

    .line 117
    .line 118
    iget p3, v1, Lׅ/bj0;->А:I

    .line 119
    .line 120
    iput p3, p1, Lׅ/bj0;->А:I

    .line 121
    .line 122
    iget p3, v1, Lׅ/bj0;->A:I

    .line 123
    .line 124
    iput p3, p1, Lׅ/bj0;->A:I

    .line 125
    .line 126
    :cond_7
    if-eqz p6, :cond_b

    .line 127
    .line 128
    iget-object p1, p2, Lׅ/xk;->О:Lׅ/vx1;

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
    iget p3, p2, Lׅ/xk;->р:I

    .line 140
    .line 141
    if-nez p3, :cond_9

    .line 142
    .line 143
    if-nez p3, :cond_9

    .line 144
    .line 145
    iput v2, p2, Lׅ/xk;->р:I

    .line 146
    .line 147
    check-cast p1, Lcom/maxmpz/widget/player/list/AAImageView;

    .line 148
    .line 149
    invoke-virtual {p1, v2}, Lcom/maxmpz/widget/player/list/AAImageView;->у(Z)V

    .line 150
    .line 151
    .line 152
    :cond_9
    iget p1, p2, Lׅ/xk;->р:I

    .line 153
    .line 154
    if-ne p1, v2, :cond_b

    .line 155
    .line 156
    iget-object p1, p2, Lׅ/xk;->О:Lׅ/vx1;

    .line 157
    .line 158
    if-eqz p1, :cond_b

    .line 159
    .line 160
    check-cast p1, Lcom/maxmpz/widget/player/list/AAImageView;

    .line 161
    .line 162
    iget-boolean p2, p1, Lcom/maxmpz/widget/player/list/AAImageView;->c0:Z

    .line 163
    .line 164
    if-eqz p2, :cond_b

    .line 165
    .line 166
    iget p2, p1, Lcom/maxmpz/widget/player/list/AAImageView;->b0:I

    .line 167
    .line 168
    if-eq p5, p2, :cond_b

    .line 169
    .line 170
    iput p5, p1, Lcom/maxmpz/widget/player/list/AAImageView;->b0:I

    .line 171
    .line 172
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    :cond_a
    iget p1, p2, Lׅ/xk;->р:I

    .line 177
    .line 178
    if-ne p1, v2, :cond_b

    .line 179
    .line 180
    invoke-virtual {p2}, Lׅ/xk;->A()V

    .line 181
    .line 182
    .line 183
    :cond_b
    :goto_3
    return-void
.end method

.method public final А(Lׅ/bj0;I)F
    .locals 3

    .line 1
    iget v0, p0, Lׅ/k0;->p:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-gt v0, v1, :cond_0

    .line 5
    .line 6
    iget p1, p1, Lׅ/bj0;->В:I

    .line 7
    .line 8
    int-to-float p1, p1

    .line 9
    return p1

    .line 10
    :cond_0
    iget v2, p0, Lׅ/k0;->m:I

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
    iget p1, p1, Lׅ/bj0;->В:I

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
    iget p1, p1, Lׅ/bj0;->А:I

    .line 25
    .line 26
    int-to-float p1, p1

    .line 27
    return p1

    .line 28
    :cond_2
    iget p2, p1, Lׅ/bj0;->А:I

    .line 29
    .line 30
    iget p1, p1, Lׅ/bj0;->В:I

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
    iput p1, p0, Lׅ/k0;->o:F

    .line 2
    .line 3
    return-void
.end method

.method public Н(Lׅ/ej0;IIIILׅ/fn1;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/k0;->L()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sget-object p2, Lׅ/kx1;->х:[I

    .line 6
    .line 7
    const/4 p4, 0x0

    .line 8
    aput p3, p2, p4

    .line 9
    .line 10
    iget p3, p0, Lׅ/k0;->p:I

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
    invoke-virtual {p0, p5, p4, p2}, Lׅ/k0;->D(IZ[I)V

    .line 18
    .line 19
    .line 20
    aget p3, p2, p4

    .line 21
    .line 22
    aget p2, p2, v0

    .line 23
    .line 24
    iget p5, p0, Lׅ/k0;->d:I

    .line 25
    .line 26
    add-int/2addr p2, p5

    .line 27
    sub-int/2addr p3, p1

    .line 28
    invoke-virtual {p0}, Lׅ/k0;->Q()I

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
    invoke-virtual {p0}, Lׅ/k0;->G()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-le p2, p1, :cond_2

    .line 41
    .line 42
    iget p5, p0, Lׅ/k0;->р:I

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
    iget p5, p0, Lׅ/k0;->m:I

    .line 50
    .line 51
    const/16 v0, 0x1000

    .line 52
    .line 53
    if-ne p5, v0, :cond_3

    .line 54
    .line 55
    iput p2, p6, Lׅ/fn1;->В:I

    .line 56
    .line 57
    iput p3, p6, Lׅ/fn1;->А:I

    .line 58
    .line 59
    iput p1, p6, Lׅ/fn1;->B:I

    .line 60
    .line 61
    iput p4, p6, Lׅ/fn1;->A:I

    .line 62
    .line 63
    iput p4, p6, Lׅ/fn1;->Х:I

    .line 64
    .line 65
    iput p4, p6, Lׅ/fn1;->х:I

    .line 66
    .line 67
    return-void

    .line 68
    :cond_3
    iput p2, p6, Lׅ/fn1;->A:I

    .line 69
    .line 70
    iput p3, p6, Lׅ/fn1;->Х:I

    .line 71
    .line 72
    iput p1, p6, Lׅ/fn1;->х:I

    .line 73
    .line 74
    iput p4, p6, Lׅ/fn1;->В:I

    .line 75
    .line 76
    iput p4, p6, Lׅ/fn1;->А:I

    .line 77
    .line 78
    iput p4, p6, Lׅ/fn1;->B:I

    .line 79
    .line 80
    return-void
.end method

.method public final С(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/k0;->P:I

    .line 2
    .line 3
    return-void
.end method

.method public final Х()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/k0;->P:I

    .line 2
    .line 3
    return v0
.end method

.method public final р(IILׅ/ej0;)Z
    .locals 10

    .line 1
    invoke-virtual {p0}, Lׅ/aj0;->g()Z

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
    iget-object v0, p0, Lׅ/aj0;->B:Lׅ/p9;

    .line 10
    .line 11
    iget-object v2, p0, Lׅ/k0;->O:Lׅ/xk;

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    invoke-virtual {v2, p0}, Lׅ/xk;->В(Lׅ/k0;)I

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
    invoke-virtual {v0}, Lׅ/p9;->А()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    invoke-virtual {v0}, Lׅ/p9;->B()I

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
    iget-object v8, p0, Lׅ/aj0;->X:Landroid/graphics/Rect;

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
    invoke-virtual {p0}, Lׅ/k0;->S()Z

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    if-eqz v8, :cond_4

    .line 60
    .line 61
    invoke-virtual {p0, v6, v7, v2, v3}, Lׅ/aj0;->b(DD)V

    .line 62
    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_4
    invoke-virtual {p0, v2, v3, v6, v7}, Lׅ/aj0;->b(DD)V

    .line 66
    .line 67
    .line 68
    :goto_2
    invoke-virtual {v0}, Lׅ/p9;->B()I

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
    invoke-static {p0, p1, p2}, Lׅ/s21;->q(Lׅ/aj0;II)V

    .line 88
    .line 89
    .line 90
    iget p1, p0, Lׅ/k0;->P:I

    .line 91
    .line 92
    iput v1, p0, Lׅ/k0;->P:I

    .line 93
    .line 94
    invoke-virtual {p3, v5, v1}, Lׅ/ej0;->р(ZZ)V

    .line 95
    .line 96
    .line 97
    iput p1, p0, Lׅ/k0;->P:I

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
    iget-object v0, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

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
    invoke-virtual {p0, v1, p1, p3}, Lׅ/k0;->c(FFF)V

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
    iput v0, p0, Lׅ/k0;->c:I

    .line 3
    .line 4
    return-void
.end method

.method public final х()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/k0;->р:I

    .line 2
    .line 3
    return v0
.end method
