.class public final Lׅ/bk0;
.super Lׅ/pd;
.source "_"

# interfaces
.implements Lׅ/z21;
.implements Lׅ/vu0;


# instance fields
.field public k:I

.field public l:Ljava/util/ArrayList;


# virtual methods
.method public final C0(Lׅ/hl0;)Lׅ/m22;
    .locals 3

    .line 1
    new-instance p1, Lׅ/m22;

    .line 2
    .line 3
    new-instance v0, Lׅ/sa0;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 6
    .line 7
    invoke-interface {v1}, Lׅ/h31;->х()Lׅ/xp;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v0, v1, v2}, Lׅ/sa0;-><init>(Lׅ/xp;Z)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p1, v0}, Lׅ/m22;-><init>(Lׅ/hc;)V

    .line 16
    .line 17
    .line 18
    return-object p1
.end method

.method public final F0(Lׅ/hl0;)I
    .locals 0

    .line 1
    iget p1, p1, Lׅ/hl0;->r:I

    .line 2
    .line 3
    return p1
.end method

.method public final H0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method

.method public final P(Ljava/lang/Object;)Lׅ/md;
    .locals 4

    .line 1
    check-cast p1, Lׅ/hl0;

    .line 2
    .line 3
    new-instance p1, Lׅ/yj0;

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 6
    .line 7
    invoke-interface {v0}, Lׅ/h31;->getViewCache()Lׅ/e72;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 12
    .line 13
    iget-object v2, p0, Lׅ/sd;->X:Lׅ/j;

    .line 14
    .line 15
    iget-object v3, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 16
    .line 17
    invoke-direct {p1, v3, v0, v1, v2}, Lׅ/md;-><init>(Landroid/content/Context;Lׅ/e72;Lׅ/tj1;Lׅ/j;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p1, Lׅ/md;->O:Lׅ/ld;

    .line 21
    .line 22
    check-cast v0, Lׅ/tc;

    .line 23
    .line 24
    const v1, 0x7f04006c

    .line 25
    .line 26
    .line 27
    iput v1, v0, Lׅ/ld;->А:I

    .line 28
    .line 29
    const/16 v1, 0xf

    .line 30
    .line 31
    iput v1, v0, Lׅ/ld;->A:I

    .line 32
    .line 33
    return-object p1
.end method

.method public final P0(Lׅ/hl0;Lׅ/em0;IIZ)V
    .locals 2

    .line 1
    check-cast p2, Lׅ/ak0;

    .line 2
    .line 3
    const/4 p2, -0x1

    .line 4
    const p5, 0x7f0d013a

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eq p3, p2, :cond_3

    .line 10
    .line 11
    if-eqz p3, :cond_2

    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    if-eq p3, p2, :cond_1

    .line 15
    .line 16
    if-eq p3, v0, :cond_0

    .line 17
    .line 18
    iput v1, p0, Lׅ/pd;->b:I

    .line 19
    .line 20
    iput v1, p0, Lׅ/pd;->d:I

    .line 21
    .line 22
    add-int/2addr p4, p2

    .line 23
    iput p4, p0, Lׅ/pd;->e:I

    .line 24
    .line 25
    iget p1, p1, Lׅ/hl0;->s:I

    .line 26
    .line 27
    iput p1, p0, Lׅ/pd;->f:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iput v1, p0, Lׅ/pd;->b:I

    .line 31
    .line 32
    iput v1, p0, Lׅ/pd;->d:I

    .line 33
    .line 34
    add-int/2addr p4, p2

    .line 35
    iput p4, p0, Lׅ/pd;->e:I

    .line 36
    .line 37
    iget p1, p1, Lׅ/hl0;->t:I

    .line 38
    .line 39
    iput p1, p0, Lׅ/pd;->f:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iput v1, p0, Lׅ/pd;->b:I

    .line 43
    .line 44
    iput v1, p0, Lׅ/pd;->d:I

    .line 45
    .line 46
    add-int/2addr p4, p2

    .line 47
    iput p4, p0, Lׅ/pd;->e:I

    .line 48
    .line 49
    iget p1, p1, Lׅ/hl0;->s:I

    .line 50
    .line 51
    iput p1, p0, Lׅ/pd;->f:I

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    iput p5, p0, Lׅ/pd;->b:I

    .line 55
    .line 56
    iput p5, p0, Lׅ/pd;->d:I

    .line 57
    .line 58
    add-int/2addr p4, v0

    .line 59
    iput p4, p0, Lׅ/pd;->e:I

    .line 60
    .line 61
    iget p1, p1, Lׅ/hl0;->s:I

    .line 62
    .line 63
    iput p1, p0, Lׅ/pd;->f:I

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    iput p5, p0, Lׅ/pd;->b:I

    .line 67
    .line 68
    iput p5, p0, Lׅ/pd;->d:I

    .line 69
    .line 70
    add-int/2addr p4, v0

    .line 71
    iput p4, p0, Lׅ/pd;->e:I

    .line 72
    .line 73
    iget p1, p1, Lׅ/hl0;->t:I

    .line 74
    .line 75
    iput p1, p0, Lׅ/pd;->f:I

    .line 76
    .line 77
    :goto_0
    iput v1, p0, Lׅ/pd;->g:I

    .line 78
    .line 79
    const p1, 0x7f0d028b

    .line 80
    .line 81
    .line 82
    iput p1, p0, Lׅ/pd;->h:I

    .line 83
    .line 84
    return-void
.end method

.method public final b()Z
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public final c()I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method

.method public final d()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final e()I
    .locals 1

    .line 1
    const v0, 0x7f0d0143

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final f(I)Landroid/net/Uri;
    .locals 2

    .line 1
    if-ltz p1, :cond_3

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 4
    .line 5
    check-cast v0, Lׅ/yj0;

    .line 6
    .line 7
    iget v0, v0, Lׅ/f71;->x:I

    .line 8
    .line 9
    if-lt p1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lׅ/bk0;->l:Ljava/util/ArrayList;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-lt p1, v1, :cond_2

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lׅ/zj0;

    .line 29
    .line 30
    iget-object v0, v0, Lׅ/zj0;->В:Landroid/net/Uri;

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const-string v1, "pos"

    .line 41
    .line 42
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {v0, v1, p1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    return-object p1

    .line 55
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 56
    return-object p1
.end method

.method public final m()Landroid/net/Uri;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final n([I)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, 0x7f0400ba

    .line 3
    .line 4
    .line 5
    aput v1, p1, v0

    .line 6
    .line 7
    const v0, 0x7f0d013c

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    aput v0, p1, v1

    .line 12
    .line 13
    return v1
.end method

.method public final p(IZ)Lׅ/sd;
    .locals 1

    .line 1
    new-instance v0, Lׅ/bk0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lׅ/pd;-><init>(Lׅ/pd;IZ)V

    .line 4
    .line 5
    .line 6
    iget p1, p0, Lׅ/bk0;->k:I

    .line 7
    .line 8
    iput p1, v0, Lׅ/bk0;->k:I

    .line 9
    .line 10
    iget-object p1, p0, Lׅ/bk0;->l:Ljava/util/ArrayList;

    .line 11
    .line 12
    iput-object p1, v0, Lׅ/bk0;->l:Ljava/util/ArrayList;

    .line 13
    .line 14
    return-object v0
.end method

.method public final s()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final t()I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method

.method public final Н(I)Lׅ/em0;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lׅ/ak0;

    .line 4
    .line 5
    sget-object v2, Lׅ/b40;->H0:Lׅ/ti0;

    .line 6
    .line 7
    iget v2, v2, Lׅ/qg0;->А:I

    .line 8
    .line 9
    iget-object v3, v0, Lׅ/bk0;->l:Ljava/util/ArrayList;

    .line 10
    .line 11
    iget v4, v0, Lׅ/bk0;->k:I

    .line 12
    .line 13
    if-ne v4, v2, :cond_0

    .line 14
    .line 15
    if-nez v3, :cond_3

    .line 16
    .line 17
    :cond_0
    iget-object v3, v0, Lׅ/sd;->K:Lׅ/mg1;

    .line 18
    .line 19
    iget-object v3, v3, Lׅ/mg1;->k:Lkotlin/Lazy;

    .line 20
    .line 21
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Lׅ/gi1;

    .line 26
    .line 27
    iget-object v3, v3, Lׅ/gi1;->В:[Lׅ/fi1;

    .line 28
    .line 29
    new-instance v4, Ljava/util/ArrayList;

    .line 30
    .line 31
    array-length v5, v3

    .line 32
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    .line 34
    .line 35
    iput-object v4, v0, Lׅ/bk0;->l:Ljava/util/ArrayList;

    .line 36
    .line 37
    sget-object v5, Lׅ/ma1;->В:[I

    .line 38
    .line 39
    iget-object v6, v0, Lׅ/sd;->A:Landroid/content/Context;

    .line 40
    .line 41
    invoke-virtual {v6, v5}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    array-length v6, v3

    .line 46
    const/4 v7, 0x0

    .line 47
    const/4 v8, 0x0

    .line 48
    :goto_0
    if-ge v8, v6, :cond_2

    .line 49
    .line 50
    aget-object v9, v3, v8

    .line 51
    .line 52
    iget v10, v9, Lׅ/fi1;->B:I

    .line 53
    .line 54
    and-int/2addr v10, v2

    .line 55
    if-eqz v10, :cond_1

    .line 56
    .line 57
    iget-object v10, v9, Lׅ/fi1;->А:Ljava/util/function/Supplier;

    .line 58
    .line 59
    invoke-interface {v10}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v10

    .line 63
    check-cast v10, Lׅ/th1;

    .line 64
    .line 65
    new-instance v11, Lׅ/zj0;

    .line 66
    .line 67
    invoke-interface {v10}, Lׅ/lf1;->A0()Landroid/net/Uri;

    .line 68
    .line 69
    .line 70
    move-result-object v12

    .line 71
    invoke-interface {v10}, Lׅ/lf1;->F0()I

    .line 72
    .line 73
    .line 74
    move-result v13

    .line 75
    invoke-interface {v10}, Lׅ/th1;->z()I

    .line 76
    .line 77
    .line 78
    move-result v14

    .line 79
    invoke-virtual {v5, v14, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 80
    .line 81
    .line 82
    move-result v14

    .line 83
    iget v15, v9, Lׅ/fi1;->В:I

    .line 84
    .line 85
    invoke-interface {v10}, Lׅ/ci1;->k()I

    .line 86
    .line 87
    .line 88
    move-result v16

    .line 89
    invoke-direct/range {v11 .. v16}, Lׅ/zj0;-><init>(Landroid/net/Uri;IIII)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    :cond_1
    add-int/lit8 v8, v8, 0x1

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_2
    invoke-virtual {v5}, Landroid/content/res/TypedArray;->recycle()V

    .line 99
    .line 100
    .line 101
    iput v2, v0, Lׅ/bk0;->k:I

    .line 102
    .line 103
    move-object v3, v4

    .line 104
    :cond_3
    invoke-direct {v1, v3}, Lׅ/ak0;-><init>(Ljava/util/ArrayList;)V

    .line 105
    .line 106
    .line 107
    return-object v1
.end method

.method public final Р(Lׅ/fs;Lׅ/p20;)Lׅ/t8;
    .locals 1

    .line 1
    new-instance p1, Lׅ/t8;

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    invoke-direct {p1, v0, p0}, Lׅ/t8;-><init>(ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object p2, p2, Lׅ/p20;->В:Lׅ/gd;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lׅ/j01;->y(Lׅ/l20;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final С()I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method

.method public final р(Ljava/lang/Object;)Lׅ/c81;
    .locals 3

    .line 1
    check-cast p1, Lׅ/hl0;

    .line 2
    .line 3
    new-instance p1, Lׅ/m22;

    .line 4
    .line 5
    new-instance v0, Lׅ/sa0;

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 8
    .line 9
    invoke-interface {v1}, Lׅ/h31;->х()Lׅ/xp;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-direct {v0, v1, v2}, Lׅ/sa0;-><init>(Lׅ/xp;Z)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p1, v0}, Lׅ/m22;-><init>(Lׅ/hc;)V

    .line 18
    .line 19
    .line 20
    return-object p1
.end method
