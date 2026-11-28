.class public Lq6/e;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Lq6/c;)D
    .locals 6

    .line 1
    invoke-virtual {p0}, Lq6/c;->e()D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/high16 v2, 0x4000000000000000L    # 2.0

    .line 6
    .line 7
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-virtual {p0}, Lq6/c;->d()D

    .line 12
    .line 13
    .line 14
    move-result-wide v4

    .line 15
    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 16
    .line 17
    .line 18
    move-result-wide v2

    .line 19
    add-double/2addr v0, v2

    .line 20
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    return-wide v0
.end method

.method public static b(Ljava/util/List;D)Lq6/c;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lq6/b;",
            ">;D)",
            "Lq6/c;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    check-cast v0, Lq6/b;

    .line 7
    .line 8
    invoke-static {v0, p1, p2}, Lq6/e;->c(Lq6/b;D)Lq6/c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-ge v1, v2, :cond_0

    .line 18
    .line 19
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lq6/b;

    .line 24
    .line 25
    invoke-static {v2, p1, p2}, Lq6/e;->c(Lq6/b;D)Lq6/c;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v0, v2}, Lq6/c;->g(Lq6/c;)Lq6/c;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-object v0
.end method

.method public static c(Lq6/b;D)Lq6/c;
    .locals 3

    .line 1
    new-instance v0, Lq6/c;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/lang/Math;->cos(D)D

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    invoke-static {p1, p2}, Ljava/lang/Math;->sin(D)D

    .line 8
    .line 9
    .line 10
    move-result-wide p1

    .line 11
    neg-double p1, p1

    .line 12
    invoke-direct {v0, v1, v2, p1, p2}, Lq6/c;-><init>(DD)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v0}, Lq6/c;->g(Lq6/c;)Lq6/c;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0}, Lq6/b;->f()D

    .line 20
    .line 21
    .line 22
    move-result-wide v1

    .line 23
    invoke-virtual {p1, v1, v2}, Lq6/c;->f(D)Lq6/c;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0}, Lq6/b;->e()D

    .line 28
    .line 29
    .line 30
    move-result-wide v1

    .line 31
    invoke-virtual {v0, v1, v2}, Lq6/c;->f(D)Lq6/c;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-virtual {p1, p2}, Lq6/c;->b(Lq6/c;)Lq6/c;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p0}, Lq6/b;->d()D

    .line 40
    .line 41
    .line 42
    move-result-wide v1

    .line 43
    invoke-virtual {p1, v1, v2}, Lq6/c;->a(D)Lq6/c;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {v0, v0}, Lq6/c;->g(Lq6/c;)Lq6/c;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p0}, Lq6/b;->c()D

    .line 52
    .line 53
    .line 54
    move-result-wide v1

    .line 55
    invoke-virtual {p2, v1, v2}, Lq6/c;->f(D)Lq6/c;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p0}, Lq6/b;->b()D

    .line 60
    .line 61
    .line 62
    move-result-wide v1

    .line 63
    invoke-virtual {v0, v1, v2}, Lq6/c;->f(D)Lq6/c;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {p2, v0}, Lq6/c;->b(Lq6/c;)Lq6/c;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-virtual {p0}, Lq6/b;->a()D

    .line 72
    .line 73
    .line 74
    move-result-wide v0

    .line 75
    invoke-virtual {p2, v0, v1}, Lq6/c;->a(D)Lq6/c;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p1, p0}, Lq6/c;->c(Lq6/c;)Lq6/c;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    return-object p0
.end method

.method public static d(Lq6/b;D)D
    .locals 10

    .line 1
    invoke-virtual {p0}, Lq6/b;->d()D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0}, Lq6/b;->e()D

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    const-wide/high16 v4, -0x4010000000000000L    # -1.0

    .line 10
    .line 11
    invoke-static {p1, p2, v4, v5}, Ljava/lang/Math;->pow(DD)D

    .line 12
    .line 13
    .line 14
    move-result-wide v6

    .line 15
    mul-double v2, v2, v6

    .line 16
    .line 17
    add-double/2addr v0, v2

    .line 18
    invoke-virtual {p0}, Lq6/b;->f()D

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    const-wide/high16 v6, -0x4000000000000000L    # -2.0

    .line 23
    .line 24
    invoke-static {p1, p2, v6, v7}, Ljava/lang/Math;->pow(DD)D

    .line 25
    .line 26
    .line 27
    move-result-wide v8

    .line 28
    mul-double v2, v2, v8

    .line 29
    .line 30
    add-double/2addr v0, v2

    .line 31
    invoke-virtual {p0}, Lq6/b;->a()D

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    invoke-virtual {p0}, Lq6/b;->b()D

    .line 36
    .line 37
    .line 38
    move-result-wide v8

    .line 39
    invoke-static {p1, p2, v4, v5}, Ljava/lang/Math;->pow(DD)D

    .line 40
    .line 41
    .line 42
    move-result-wide v4

    .line 43
    mul-double v8, v8, v4

    .line 44
    .line 45
    add-double/2addr v2, v8

    .line 46
    invoke-virtual {p0}, Lq6/b;->c()D

    .line 47
    .line 48
    .line 49
    move-result-wide v4

    .line 50
    invoke-static {p1, p2, v6, v7}, Ljava/lang/Math;->pow(DD)D

    .line 51
    .line 52
    .line 53
    move-result-wide p0

    .line 54
    mul-double v4, v4, p0

    .line 55
    .line 56
    add-double/2addr v2, v4

    .line 57
    div-double/2addr v0, v2

    .line 58
    return-wide v0
.end method

.method public static e(Ljava/util/List;I)[D
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lq6/b;",
            ">;I)[D"
        }
    .end annotation

    .line 1
    add-int/lit8 v0, p1, -0x1

    .line 2
    .line 3
    new-array v0, v0, [D

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    :goto_0
    if-ge v1, p1, :cond_0

    .line 7
    .line 8
    int-to-double v2, v1

    .line 9
    const-wide v4, 0x400921fb54442d18L    # Math.PI

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    int-to-double v6, p1

    .line 15
    div-double/2addr v4, v6

    .line 16
    mul-double v2, v2, v4

    .line 17
    .line 18
    invoke-static {p0, v2, v3}, Lq6/e;->b(Ljava/util/List;D)Lq6/c;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    add-int/lit8 v3, v1, -0x1

    .line 23
    .line 24
    invoke-static {v2}, Lq6/e;->a(Lq6/c;)D

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    invoke-static {v4, v5}, Ljava/lang/Math;->abs(D)D

    .line 29
    .line 30
    .line 31
    move-result-wide v4

    .line 32
    invoke-static {v4, v5}, Ljava/lang/Math;->log10(D)D

    .line 33
    .line 34
    .line 35
    move-result-wide v4

    .line 36
    const-wide/high16 v6, 0x4034000000000000L    # 20.0

    .line 37
    .line 38
    mul-double v4, v4, v6

    .line 39
    .line 40
    aput-wide v4, v0, v3

    .line 41
    .line 42
    add-int/lit8 v1, v1, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    return-object v0
.end method

.method public static f(Ljava/util/List;I[D)[D
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lq6/b;",
            ">;I[D)[D"
        }
    .end annotation

    .line 1
    array-length v0, p2

    .line 2
    new-array v1, v0, [D

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v0, :cond_0

    .line 6
    .line 7
    const-wide v3, 0x401921fb54442d18L    # 6.283185307179586

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    aget-wide v5, p2, v2

    .line 13
    .line 14
    mul-double v5, v5, v3

    .line 15
    .line 16
    int-to-double v3, p1

    .line 17
    div-double/2addr v5, v3

    .line 18
    invoke-static {p0, v5, v6}, Lq6/e;->b(Ljava/util/List;D)Lq6/c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-static {v3}, Lq6/e;->a(Lq6/c;)D

    .line 23
    .line 24
    .line 25
    move-result-wide v3

    .line 26
    invoke-static {v3, v4}, Ljava/lang/Math;->abs(D)D

    .line 27
    .line 28
    .line 29
    move-result-wide v3

    .line 30
    invoke-static {v3, v4}, Ljava/lang/Math;->log10(D)D

    .line 31
    .line 32
    .line 33
    move-result-wide v3

    .line 34
    const-wide/high16 v5, 0x4034000000000000L    # 20.0

    .line 35
    .line 36
    mul-double v3, v3, v5

    .line 37
    .line 38
    aput-wide v3, v1, v2

    .line 39
    .line 40
    add-int/lit8 v2, v2, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    return-object v1
.end method

.method public static g(Lq6/b;I)[D
    .locals 8

    .line 1
    add-int/lit8 v0, p1, -0x1

    .line 2
    .line 3
    new-array v0, v0, [D

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    :goto_0
    if-ge v1, p1, :cond_0

    .line 7
    .line 8
    int-to-double v2, v1

    .line 9
    const-wide v4, 0x400921fb54442d18L    # Math.PI

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    int-to-double v6, p1

    .line 15
    div-double/2addr v4, v6

    .line 16
    mul-double v2, v2, v4

    .line 17
    .line 18
    invoke-static {p0, v2, v3}, Lq6/e;->c(Lq6/b;D)Lq6/c;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    add-int/lit8 v3, v1, -0x1

    .line 23
    .line 24
    invoke-static {v2}, Lq6/e;->a(Lq6/c;)D

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    invoke-static {v4, v5}, Ljava/lang/Math;->abs(D)D

    .line 29
    .line 30
    .line 31
    move-result-wide v4

    .line 32
    invoke-static {v4, v5}, Ljava/lang/Math;->log10(D)D

    .line 33
    .line 34
    .line 35
    move-result-wide v4

    .line 36
    const-wide/high16 v6, 0x4034000000000000L    # 20.0

    .line 37
    .line 38
    mul-double v4, v4, v6

    .line 39
    .line 40
    aput-wide v4, v0, v3

    .line 41
    .line 42
    add-int/lit8 v1, v1, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    return-object v0
.end method

.method public static h(Lq6/b;I[D)[D
    .locals 7

    .line 1
    array-length v0, p2

    .line 2
    new-array v1, v0, [D

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v0, :cond_0

    .line 6
    .line 7
    const-wide v3, 0x401921fb54442d18L    # 6.283185307179586

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    aget-wide v5, p2, v2

    .line 13
    .line 14
    mul-double v5, v5, v3

    .line 15
    .line 16
    int-to-double v3, p1

    .line 17
    div-double/2addr v5, v3

    .line 18
    invoke-static {p0, v5, v6}, Lq6/e;->c(Lq6/b;D)Lq6/c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-static {v3}, Lq6/e;->a(Lq6/c;)D

    .line 23
    .line 24
    .line 25
    move-result-wide v3

    .line 26
    invoke-static {v3, v4}, Ljava/lang/Math;->abs(D)D

    .line 27
    .line 28
    .line 29
    move-result-wide v3

    .line 30
    invoke-static {v3, v4}, Ljava/lang/Math;->log10(D)D

    .line 31
    .line 32
    .line 33
    move-result-wide v3

    .line 34
    const-wide/high16 v5, 0x4034000000000000L    # 20.0

    .line 35
    .line 36
    mul-double v3, v3, v5

    .line 37
    .line 38
    aput-wide v3, v1, v2

    .line 39
    .line 40
    add-int/lit8 v2, v2, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    return-object v1
.end method

.method public static i(Lq6/c;)D
    .locals 4

    .line 1
    invoke-virtual {p0}, Lq6/c;->d()D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0}, Lq6/c;->e()D

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    div-double/2addr v0, v2

    .line 10
    invoke-static {v0, v1}, Ljava/lang/Math;->atan(D)D

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    return-wide v0
.end method

.method public static j(I)[D
    .locals 9

    .line 1
    add-int/lit8 v0, p0, -0x1

    .line 2
    .line 3
    new-array v0, v0, [D

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    :goto_0
    if-ge v1, p0, :cond_0

    .line 7
    .line 8
    add-int/lit8 v2, v1, -0x1

    .line 9
    .line 10
    int-to-double v3, v1

    .line 11
    const-wide v5, 0x400921fb54442d18L    # Math.PI

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    int-to-double v7, p0

    .line 17
    div-double/2addr v5, v7

    .line 18
    mul-double v3, v3, v5

    .line 19
    .line 20
    aput-wide v3, v0, v2

    .line 21
    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-object v0
.end method

.method public static k(DDDDD)I
    .locals 3

    .line 1
    const-wide v0, 0x3f1a36e2eb1c432dL    # 1.0E-4

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    cmpg-double v2, p8, v0

    .line 7
    .line 8
    if-gez v2, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_0
    invoke-static {p8, p9}, Ljava/lang/Math;->log(D)D

    .line 13
    .line 14
    .line 15
    move-result-wide p8

    .line 16
    const-wide/high16 v0, 0x4024000000000000L    # 10.0

    .line 17
    .line 18
    invoke-static {v0, v1}, Ljava/lang/Math;->log(D)D

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    div-double/2addr p8, v0

    .line 23
    sub-double/2addr p8, p0

    .line 24
    sub-double/2addr p2, p0

    .line 25
    div-double/2addr p8, p2

    .line 26
    sub-double/2addr p6, p4

    .line 27
    mul-double p8, p8, p6

    .line 28
    .line 29
    add-double/2addr p8, p4

    .line 30
    double-to-int p0, p8

    .line 31
    return p0
.end method

.method public static l(DDDDD)D
    .locals 0

    .line 1
    sub-double/2addr p8, p4

    .line 2
    sub-double/2addr p6, p4

    .line 3
    div-double/2addr p8, p6

    .line 4
    sub-double/2addr p2, p0

    .line 5
    mul-double p8, p8, p2

    .line 6
    .line 7
    add-double/2addr p8, p0

    .line 8
    const-wide/high16 p0, 0x4024000000000000L    # 10.0

    .line 9
    .line 10
    invoke-static {p0, p1, p8, p9}, Ljava/lang/Math;->pow(DD)D

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    return-wide p0
.end method
