.class public final LF3/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LNg/f;
.implements LRe/Q;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LF3/m;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static final A(JJ)J
    .locals 9

    .line 1
    invoke-static {p2, p3}, LV0/y;->f(J)LW0/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, p1, v0}, LV0/y;->a(JLW0/c;)J

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    invoke-static {p2, p3}, LV0/y;->d(J)F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p0, p1}, LV0/y;->d(J)F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/high16 v2, 0x3f800000    # 1.0f

    .line 18
    .line 19
    sub-float/2addr v2, v1

    .line 20
    mul-float v3, v0, v2

    .line 21
    .line 22
    add-float/2addr v3, v1

    .line 23
    invoke-static {p0, p1}, LV0/y;->h(J)F

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    invoke-static {p2, p3}, LV0/y;->h(J)F

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    const/4 v6, 0x0

    .line 32
    cmpg-float v7, v3, v6

    .line 33
    .line 34
    if-nez v7, :cond_0

    .line 35
    .line 36
    move v5, v6

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    mul-float/2addr v4, v1

    .line 39
    mul-float/2addr v5, v0

    .line 40
    mul-float/2addr v5, v2

    .line 41
    add-float/2addr v5, v4

    .line 42
    div-float/2addr v5, v3

    .line 43
    :goto_0
    invoke-static {p0, p1}, LV0/y;->g(J)F

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    invoke-static {p2, p3}, LV0/y;->g(J)F

    .line 48
    .line 49
    .line 50
    move-result v8

    .line 51
    if-nez v7, :cond_1

    .line 52
    .line 53
    move v8, v6

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    mul-float/2addr v4, v1

    .line 56
    mul-float/2addr v8, v0

    .line 57
    mul-float/2addr v8, v2

    .line 58
    add-float/2addr v8, v4

    .line 59
    div-float/2addr v8, v3

    .line 60
    :goto_1
    invoke-static {p0, p1}, LV0/y;->e(J)F

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    invoke-static {p2, p3}, LV0/y;->e(J)F

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-nez v7, :cond_2

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_2
    mul-float/2addr p0, v1

    .line 72
    mul-float/2addr p1, v0

    .line 73
    mul-float/2addr p1, v2

    .line 74
    add-float/2addr p1, p0

    .line 75
    div-float v6, p1, v3

    .line 76
    .line 77
    :goto_2
    invoke-static {p2, p3}, LV0/y;->f(J)LW0/c;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-static {v5, v8, v6, v3, p0}, LF3/m;->h(FFFFLW0/c;)J

    .line 82
    .line 83
    .line 84
    move-result-wide p0

    .line 85
    return-wide p0
.end method

.method public static B(I)Ljava/lang/Object;
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    if-lt p0, v0, :cond_2

    .line 3
    .line 4
    const/high16 v0, 0x40000000    # 2.0f

    .line 5
    .line 6
    if-gt p0, v0, :cond_2

    .line 7
    .line 8
    invoke-static {p0}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-ne v0, p0, :cond_2

    .line 13
    .line 14
    const/16 v0, 0x100

    .line 15
    .line 16
    if-gt p0, v0, :cond_0

    .line 17
    .line 18
    new-array p0, p0, [B

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    const/high16 v0, 0x10000

    .line 22
    .line 23
    if-gt p0, v0, :cond_1

    .line 24
    .line 25
    new-array p0, p0, [S

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_1
    new-array p0, p0, [I

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 32
    .line 33
    const/16 v1, 0x34

    .line 34
    .line 35
    const-string v2, "must be power of 2 between 2^1 and 2^30: "

    .line 36
    .line 37
    invoke-static {v1, p0, v2}, LJ3/q;->b(IILjava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v0
.end method

.method public static final C(JJF)J
    .locals 9

    .line 1
    sget-object v0, LW0/e;->x:LW0/l;

    .line 2
    .line 3
    invoke-static {p0, p1, v0}, LV0/y;->a(JLW0/c;)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    invoke-static {p2, p3, v0}, LV0/y;->a(JLW0/c;)J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    invoke-static {p0, p1}, LV0/y;->d(J)F

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    invoke-static {p0, p1}, LV0/y;->h(J)F

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    invoke-static {p0, p1}, LV0/y;->g(J)F

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    invoke-static {p0, p1}, LV0/y;->e(J)F

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    invoke-static {v1, v2}, LV0/y;->d(J)F

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-static {v1, v2}, LV0/y;->h(J)F

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    invoke-static {v1, v2}, LV0/y;->g(J)F

    .line 36
    .line 37
    .line 38
    move-result v7

    .line 39
    invoke-static {v1, v2}, LV0/y;->e(J)F

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    const/4 v2, 0x0

    .line 44
    cmpg-float v8, p4, v2

    .line 45
    .line 46
    if-gez v8, :cond_0

    .line 47
    .line 48
    move p4, v2

    .line 49
    :cond_0
    const/high16 v2, 0x3f800000    # 1.0f

    .line 50
    .line 51
    cmpl-float v8, p4, v2

    .line 52
    .line 53
    if-lez v8, :cond_1

    .line 54
    .line 55
    move p4, v2

    .line 56
    :cond_1
    invoke-static {v4, v6, p4}, LO1/q;->m(FFF)F

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    invoke-static {v5, v7, p4}, LO1/q;->m(FFF)F

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    invoke-static {p0, v1, p4}, LO1/q;->m(FFF)F

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    invoke-static {v3, p1, p4}, LO1/q;->m(FFF)F

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    invoke-static {v2, v4, p0, p1, v0}, LF3/m;->h(FFFFLW0/c;)J

    .line 73
    .line 74
    .line 75
    move-result-wide p0

    .line 76
    invoke-static {p2, p3}, LV0/y;->f(J)LW0/c;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-static {p0, p1, p2}, LV0/y;->a(JLW0/c;)J

    .line 81
    .line 82
    .line 83
    move-result-wide p0

    .line 84
    return-wide p0
.end method

.method public static final D(J)F
    .locals 7

    .line 1
    invoke-static {p0, p1}, LV0/y;->f(J)LW0/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-wide v1, v0, LW0/c;->b:J

    .line 6
    .line 7
    sget-wide v3, LW0/b;->a:J

    .line 8
    .line 9
    invoke-static {v1, v2, v3, v4}, LW0/b;->a(JJ)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v2, "The specified color must be encoded in an RGB color space. The supplied color space is "

    .line 18
    .line 19
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-wide v2, v0, LW0/c;->b:J

    .line 23
    .line 24
    invoke-static {v2, v3}, LW0/b;->b(J)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v1}, LV0/Q;->a(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    check-cast v0, LW0/o;

    .line 39
    .line 40
    invoke-static {p0, p1}, LV0/y;->h(J)F

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    float-to-double v1, v1

    .line 45
    iget-object v0, v0, LW0/o;->p:LJ4/L0;

    .line 46
    .line 47
    invoke-virtual {v0, v1, v2}, LJ4/L0;->h(D)D

    .line 48
    .line 49
    .line 50
    move-result-wide v1

    .line 51
    invoke-static {p0, p1}, LV0/y;->g(J)F

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    float-to-double v3, v3

    .line 56
    invoke-virtual {v0, v3, v4}, LJ4/L0;->h(D)D

    .line 57
    .line 58
    .line 59
    move-result-wide v3

    .line 60
    invoke-static {p0, p1}, LV0/y;->e(J)F

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    float-to-double p0, p0

    .line 65
    invoke-virtual {v0, p0, p1}, LJ4/L0;->h(D)D

    .line 66
    .line 67
    .line 68
    move-result-wide p0

    .line 69
    const-wide v5, 0x3fcb367a0f9096bcL    # 0.2126

    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    mul-double/2addr v1, v5

    .line 75
    const-wide v5, 0x3fe6e2eb1c432ca5L    # 0.7152

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    mul-double/2addr v3, v5

    .line 81
    add-double/2addr v3, v1

    .line 82
    const-wide v0, 0x3fb27bb2fec56d5dL    # 0.0722

    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    mul-double/2addr p0, v0

    .line 88
    add-double/2addr p0, v3

    .line 89
    double-to-float p0, p0

    .line 90
    const/4 p1, 0x0

    .line 91
    cmpg-float v0, p0, p1

    .line 92
    .line 93
    if-gez v0, :cond_1

    .line 94
    .line 95
    move p0, p1

    .line 96
    :cond_1
    const/high16 p1, 0x3f800000    # 1.0f

    .line 97
    .line 98
    cmpl-float v0, p0, p1

    .line 99
    .line 100
    if-lez v0, :cond_2

    .line 101
    .line 102
    return p1

    .line 103
    :cond_2
    return p0
.end method

.method public static E(III)I
    .locals 1

    .line 1
    not-int v0, p2

    .line 2
    and-int/2addr p0, v0

    .line 3
    and-int/2addr p1, p2

    .line 4
    or-int/2addr p0, p1

    .line 5
    return p0
.end method

.method public static F(I)I
    .locals 1

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    if-ge p0, v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x4

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x2

    .line 8
    :goto_0
    add-int/lit8 p0, p0, 0x1

    .line 9
    .line 10
    mul-int/2addr p0, v0

    .line 11
    return p0
.end method

.method public static final G(Ljava/io/InputStream;)[B
    .locals 4

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/io/InputStream;->available()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/16 v2, 0x2000

    .line 13
    .line 14
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-direct {v0, v1}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    .line 19
    .line 20
    .line 21
    new-array v1, v2, [B

    .line 22
    .line 23
    invoke-virtual {p0, v1}, Ljava/io/InputStream;->read([B)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    :goto_0
    if-ltz v2, :cond_0

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-virtual {v0, v1, v3, v2}, Ljava/io/OutputStream;->write([BII)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v1}, Ljava/io/InputStream;->read([B)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    const-string v0, "toByteArray(...)"

    .line 43
    .line 44
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-object p0
.end method

.method public static H(Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;[I[Ljava/lang/Object;[Ljava/lang/Object;)I
    .locals 9

    .line 1
    invoke-static {p0}, LBd/c;->o(Ljava/lang/Object;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    and-int v1, v0, p2

    .line 6
    .line 7
    invoke-static {v1, p3}, LF3/m;->J(ILjava/lang/Object;)I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, -0x1

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    not-int v4, p2

    .line 16
    and-int/2addr v0, v4

    .line 17
    move v5, v3

    .line 18
    :goto_0
    add-int/lit8 v2, v2, -0x1

    .line 19
    .line 20
    aget v6, p4, v2

    .line 21
    .line 22
    and-int v7, v6, v4

    .line 23
    .line 24
    if-ne v7, v0, :cond_3

    .line 25
    .line 26
    aget-object v7, p5, v2

    .line 27
    .line 28
    invoke-static {p0, v7}, Lla/f0;->r(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v7

    .line 32
    if-eqz v7, :cond_3

    .line 33
    .line 34
    if-eqz p6, :cond_1

    .line 35
    .line 36
    aget-object v7, p6, v2

    .line 37
    .line 38
    invoke-static {p1, v7}, Lla/f0;->r(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    if-eqz v7, :cond_3

    .line 43
    .line 44
    :cond_1
    and-int p0, v6, p2

    .line 45
    .line 46
    if-ne v5, v3, :cond_2

    .line 47
    .line 48
    invoke-static {v1, p0, p3}, LF3/m;->K(IILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return v2

    .line 52
    :cond_2
    aget p1, p4, v5

    .line 53
    .line 54
    invoke-static {p1, p0, p2}, LF3/m;->E(III)I

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    aput p0, p4, v5

    .line 59
    .line 60
    return v2

    .line 61
    :cond_3
    and-int v5, v6, p2

    .line 62
    .line 63
    if-nez v5, :cond_4

    .line 64
    .line 65
    :goto_1
    return v3

    .line 66
    :cond_4
    move v8, v5

    .line 67
    move v5, v2

    .line 68
    move v2, v8

    .line 69
    goto :goto_0
.end method

.method public static final I(LO0/i;FF)LO0/i;
    .locals 9

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    cmpg-float v1, p1, v0

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    cmpg-float v0, p2, v0

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 v6, 0x0

    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const v8, 0x7fffc

    .line 17
    .line 18
    .line 19
    move-object v1, p0

    .line 20
    move v2, p1

    .line 21
    move v3, p2

    .line 22
    invoke-static/range {v1 .. v8}, LV0/L;->c(LO0/i;FFFFLV0/f0;ZI)LO0/i;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static J(ILjava/lang/Object;)I
    .locals 1

    .line 1
    instance-of v0, p1, [B

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, [B

    .line 6
    .line 7
    aget-byte p0, p1, p0

    .line 8
    .line 9
    and-int/lit16 p0, p0, 0xff

    .line 10
    .line 11
    return p0

    .line 12
    :cond_0
    instance-of v0, p1, [S

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    check-cast p1, [S

    .line 17
    .line 18
    aget-short p0, p1, p0

    .line 19
    .line 20
    const p1, 0xffff

    .line 21
    .line 22
    .line 23
    and-int/2addr p0, p1

    .line 24
    return p0

    .line 25
    :cond_1
    check-cast p1, [I

    .line 26
    .line 27
    aget p0, p1, p0

    .line 28
    .line 29
    return p0
.end method

.method public static K(IILjava/lang/Object;)V
    .locals 1

    .line 1
    instance-of v0, p2, [B

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p2, [B

    .line 6
    .line 7
    int-to-byte p1, p1

    .line 8
    aput-byte p1, p2, p0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    instance-of v0, p2, [S

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    check-cast p2, [S

    .line 16
    .line 17
    int-to-short p1, p1

    .line 18
    aput-short p1, p2, p0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    check-cast p2, [I

    .line 22
    .line 23
    aput p1, p2, p0

    .line 24
    .line 25
    return-void
.end method

.method public static final L(J)I
    .locals 1

    .line 1
    sget-object v0, LW0/e;->a:[F

    .line 2
    .line 3
    sget-object v0, LW0/e;->e:LW0/o;

    .line 4
    .line 5
    invoke-static {p0, p1, v0}, LV0/y;->a(JLW0/c;)J

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    const/16 v0, 0x20

    .line 10
    .line 11
    ushr-long/2addr p0, v0

    .line 12
    long-to-int p0, p0

    .line 13
    return p0
.end method

.method public static final b(FFFFLW0/c;)J
    .locals 20

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/16 v2, 0x1f

    .line 5
    .line 6
    invoke-virtual {v0}, LW0/c;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/16 v4, 0x10

    .line 11
    .line 12
    const/16 v5, 0x20

    .line 13
    .line 14
    const/high16 v6, 0x3f000000    # 0.5f

    .line 15
    .line 16
    const/high16 v7, 0x3f800000    # 1.0f

    .line 17
    .line 18
    const/4 v8, 0x0

    .line 19
    if-eqz v3, :cond_8

    .line 20
    .line 21
    cmpg-float v0, p3, v8

    .line 22
    .line 23
    if-gez v0, :cond_0

    .line 24
    .line 25
    move v0, v8

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move/from16 v0, p3

    .line 28
    .line 29
    :goto_0
    cmpl-float v1, v0, v7

    .line 30
    .line 31
    if-lez v1, :cond_1

    .line 32
    .line 33
    move v0, v7

    .line 34
    :cond_1
    const/high16 v1, 0x437f0000    # 255.0f

    .line 35
    .line 36
    mul-float/2addr v0, v1

    .line 37
    add-float/2addr v0, v6

    .line 38
    float-to-int v0, v0

    .line 39
    shl-int/lit8 v0, v0, 0x18

    .line 40
    .line 41
    cmpg-float v2, p0, v8

    .line 42
    .line 43
    if-gez v2, :cond_2

    .line 44
    .line 45
    move v2, v8

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    move/from16 v2, p0

    .line 48
    .line 49
    :goto_1
    cmpl-float v3, v2, v7

    .line 50
    .line 51
    if-lez v3, :cond_3

    .line 52
    .line 53
    move v2, v7

    .line 54
    :cond_3
    mul-float/2addr v2, v1

    .line 55
    add-float/2addr v2, v6

    .line 56
    float-to-int v2, v2

    .line 57
    shl-int/2addr v2, v4

    .line 58
    or-int/2addr v0, v2

    .line 59
    cmpg-float v2, p1, v8

    .line 60
    .line 61
    if-gez v2, :cond_4

    .line 62
    .line 63
    move v2, v8

    .line 64
    goto :goto_2

    .line 65
    :cond_4
    move/from16 v2, p1

    .line 66
    .line 67
    :goto_2
    cmpl-float v3, v2, v7

    .line 68
    .line 69
    if-lez v3, :cond_5

    .line 70
    .line 71
    move v2, v7

    .line 72
    :cond_5
    mul-float/2addr v2, v1

    .line 73
    add-float/2addr v2, v6

    .line 74
    float-to-int v2, v2

    .line 75
    shl-int/lit8 v2, v2, 0x8

    .line 76
    .line 77
    or-int/2addr v0, v2

    .line 78
    cmpg-float v2, p2, v8

    .line 79
    .line 80
    if-gez v2, :cond_6

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_6
    move/from16 v8, p2

    .line 84
    .line 85
    :goto_3
    cmpl-float v2, v8, v7

    .line 86
    .line 87
    if-lez v2, :cond_7

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_7
    move v7, v8

    .line 91
    :goto_4
    mul-float/2addr v7, v1

    .line 92
    add-float/2addr v7, v6

    .line 93
    float-to-int v1, v7

    .line 94
    or-int/2addr v0, v1

    .line 95
    int-to-long v0, v0

    .line 96
    shl-long/2addr v0, v5

    .line 97
    sget v2, LV0/y;->j:I

    .line 98
    .line 99
    return-wide v0

    .line 100
    :cond_8
    sget v3, LW0/b;->e:I

    .line 101
    .line 102
    iget-wide v9, v0, LW0/c;->b:J

    .line 103
    .line 104
    shr-long/2addr v9, v5

    .line 105
    long-to-int v3, v9

    .line 106
    const/4 v9, 0x3

    .line 107
    if-ne v3, v9, :cond_9

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_9
    const-string v3, "Color only works with ColorSpaces with 3 components"

    .line 111
    .line 112
    invoke-static {v3}, LV0/Q;->a(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    :goto_5
    const/4 v3, -0x1

    .line 116
    iget v9, v0, LW0/c;->c:I

    .line 117
    .line 118
    if-eq v9, v3, :cond_a

    .line 119
    .line 120
    goto :goto_6

    .line 121
    :cond_a
    const-string v3, "Unknown color space, please use a color space in ColorSpaces"

    .line 122
    .line 123
    invoke-static {v3}, LV0/Q;->a(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :goto_6
    const/4 v3, 0x0

    .line 127
    invoke-virtual {v0, v3}, LW0/c;->c(I)F

    .line 128
    .line 129
    .line 130
    move-result v10

    .line 131
    invoke-virtual {v0, v3}, LW0/c;->b(I)F

    .line 132
    .line 133
    .line 134
    move-result v11

    .line 135
    cmpg-float v12, p0, v10

    .line 136
    .line 137
    if-gez v12, :cond_b

    .line 138
    .line 139
    goto :goto_7

    .line 140
    :cond_b
    move/from16 v10, p0

    .line 141
    .line 142
    :goto_7
    cmpl-float v12, v10, v11

    .line 143
    .line 144
    if-lez v12, :cond_c

    .line 145
    .line 146
    goto :goto_8

    .line 147
    :cond_c
    move v11, v10

    .line 148
    :goto_8
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 149
    .line 150
    .line 151
    move-result v10

    .line 152
    ushr-int/lit8 v11, v10, 0x1f

    .line 153
    .line 154
    ushr-int/lit8 v12, v10, 0x17

    .line 155
    .line 156
    const/16 v13, 0xff

    .line 157
    .line 158
    and-int/2addr v12, v13

    .line 159
    const v14, 0x7fffff

    .line 160
    .line 161
    .line 162
    and-int v15, v10, v14

    .line 163
    .line 164
    const/high16 v16, 0x800000

    .line 165
    .line 166
    const/16 v3, -0xa

    .line 167
    .line 168
    const/16 v17, 0x31

    .line 169
    .line 170
    const/16 v18, 0x200

    .line 171
    .line 172
    if-ne v12, v13, :cond_e

    .line 173
    .line 174
    if-eqz v15, :cond_d

    .line 175
    .line 176
    move/from16 v10, v18

    .line 177
    .line 178
    goto :goto_9

    .line 179
    :cond_d
    const/4 v10, 0x0

    .line 180
    :goto_9
    move v12, v2

    .line 181
    goto :goto_c

    .line 182
    :cond_e
    add-int/lit8 v12, v12, -0x70

    .line 183
    .line 184
    if-lt v12, v2, :cond_f

    .line 185
    .line 186
    move/from16 v12, v17

    .line 187
    .line 188
    const/4 v10, 0x0

    .line 189
    goto :goto_c

    .line 190
    :cond_f
    if-gtz v12, :cond_12

    .line 191
    .line 192
    if-lt v12, v3, :cond_11

    .line 193
    .line 194
    or-int v10, v15, v16

    .line 195
    .line 196
    rsub-int/lit8 v12, v12, 0x1

    .line 197
    .line 198
    shr-int/2addr v10, v12

    .line 199
    and-int/lit16 v12, v10, 0x1000

    .line 200
    .line 201
    if-eqz v12, :cond_10

    .line 202
    .line 203
    add-int/lit16 v10, v10, 0x2000

    .line 204
    .line 205
    :cond_10
    shr-int/lit8 v10, v10, 0xd

    .line 206
    .line 207
    :goto_a
    const/4 v12, 0x0

    .line 208
    goto :goto_c

    .line 209
    :cond_11
    const/4 v10, 0x0

    .line 210
    goto :goto_a

    .line 211
    :cond_12
    shr-int/lit8 v15, v15, 0xd

    .line 212
    .line 213
    and-int/lit16 v10, v10, 0x1000

    .line 214
    .line 215
    if-eqz v10, :cond_13

    .line 216
    .line 217
    shl-int/lit8 v10, v12, 0xa

    .line 218
    .line 219
    or-int/2addr v10, v15

    .line 220
    add-int/2addr v10, v1

    .line 221
    shl-int/lit8 v11, v11, 0xf

    .line 222
    .line 223
    or-int/2addr v10, v11

    .line 224
    :goto_b
    int-to-short v10, v10

    .line 225
    goto :goto_d

    .line 226
    :cond_13
    move v10, v15

    .line 227
    :goto_c
    shl-int/lit8 v11, v11, 0xf

    .line 228
    .line 229
    shl-int/lit8 v12, v12, 0xa

    .line 230
    .line 231
    or-int/2addr v11, v12

    .line 232
    or-int/2addr v10, v11

    .line 233
    goto :goto_b

    .line 234
    :goto_d
    invoke-virtual {v0, v1}, LW0/c;->c(I)F

    .line 235
    .line 236
    .line 237
    move-result v11

    .line 238
    invoke-virtual {v0, v1}, LW0/c;->b(I)F

    .line 239
    .line 240
    .line 241
    move-result v12

    .line 242
    cmpg-float v15, p1, v11

    .line 243
    .line 244
    if-gez v15, :cond_14

    .line 245
    .line 246
    goto :goto_e

    .line 247
    :cond_14
    move/from16 v11, p1

    .line 248
    .line 249
    :goto_e
    cmpl-float v15, v11, v12

    .line 250
    .line 251
    if-lez v15, :cond_15

    .line 252
    .line 253
    goto :goto_f

    .line 254
    :cond_15
    move v12, v11

    .line 255
    :goto_f
    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 256
    .line 257
    .line 258
    move-result v11

    .line 259
    ushr-int/lit8 v12, v11, 0x1f

    .line 260
    .line 261
    ushr-int/lit8 v15, v11, 0x17

    .line 262
    .line 263
    and-int/2addr v15, v13

    .line 264
    and-int v19, v11, v14

    .line 265
    .line 266
    if-ne v15, v13, :cond_17

    .line 267
    .line 268
    if-eqz v19, :cond_16

    .line 269
    .line 270
    move/from16 v11, v18

    .line 271
    .line 272
    goto :goto_10

    .line 273
    :cond_16
    const/4 v11, 0x0

    .line 274
    :goto_10
    move v15, v2

    .line 275
    goto :goto_13

    .line 276
    :cond_17
    add-int/lit8 v15, v15, -0x70

    .line 277
    .line 278
    if-lt v15, v2, :cond_18

    .line 279
    .line 280
    move/from16 v15, v17

    .line 281
    .line 282
    const/4 v11, 0x0

    .line 283
    goto :goto_13

    .line 284
    :cond_18
    if-gtz v15, :cond_1b

    .line 285
    .line 286
    if-lt v15, v3, :cond_1a

    .line 287
    .line 288
    or-int v11, v19, v16

    .line 289
    .line 290
    rsub-int/lit8 v15, v15, 0x1

    .line 291
    .line 292
    shr-int/2addr v11, v15

    .line 293
    and-int/lit16 v15, v11, 0x1000

    .line 294
    .line 295
    if-eqz v15, :cond_19

    .line 296
    .line 297
    add-int/lit16 v11, v11, 0x2000

    .line 298
    .line 299
    :cond_19
    shr-int/lit8 v11, v11, 0xd

    .line 300
    .line 301
    :goto_11
    const/4 v15, 0x0

    .line 302
    goto :goto_13

    .line 303
    :cond_1a
    const/4 v11, 0x0

    .line 304
    goto :goto_11

    .line 305
    :cond_1b
    shr-int/lit8 v19, v19, 0xd

    .line 306
    .line 307
    and-int/lit16 v11, v11, 0x1000

    .line 308
    .line 309
    if-eqz v11, :cond_1c

    .line 310
    .line 311
    shl-int/lit8 v11, v15, 0xa

    .line 312
    .line 313
    or-int v11, v11, v19

    .line 314
    .line 315
    add-int/2addr v11, v1

    .line 316
    shl-int/lit8 v12, v12, 0xf

    .line 317
    .line 318
    or-int/2addr v11, v12

    .line 319
    :goto_12
    int-to-short v11, v11

    .line 320
    goto :goto_14

    .line 321
    :cond_1c
    move/from16 v11, v19

    .line 322
    .line 323
    :goto_13
    shl-int/lit8 v12, v12, 0xf

    .line 324
    .line 325
    shl-int/lit8 v15, v15, 0xa

    .line 326
    .line 327
    or-int/2addr v12, v15

    .line 328
    or-int/2addr v11, v12

    .line 329
    goto :goto_12

    .line 330
    :goto_14
    const/4 v12, 0x2

    .line 331
    invoke-virtual {v0, v12}, LW0/c;->c(I)F

    .line 332
    .line 333
    .line 334
    move-result v15

    .line 335
    invoke-virtual {v0, v12}, LW0/c;->b(I)F

    .line 336
    .line 337
    .line 338
    move-result v0

    .line 339
    cmpg-float v12, p2, v15

    .line 340
    .line 341
    if-gez v12, :cond_1d

    .line 342
    .line 343
    goto :goto_15

    .line 344
    :cond_1d
    move/from16 v15, p2

    .line 345
    .line 346
    :goto_15
    cmpl-float v12, v15, v0

    .line 347
    .line 348
    if-lez v12, :cond_1e

    .line 349
    .line 350
    goto :goto_16

    .line 351
    :cond_1e
    move v0, v15

    .line 352
    :goto_16
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 353
    .line 354
    .line 355
    move-result v0

    .line 356
    ushr-int/lit8 v12, v0, 0x1f

    .line 357
    .line 358
    ushr-int/lit8 v15, v0, 0x17

    .line 359
    .line 360
    and-int/2addr v15, v13

    .line 361
    and-int/2addr v14, v0

    .line 362
    if-ne v15, v13, :cond_1f

    .line 363
    .line 364
    if-eqz v14, :cond_20

    .line 365
    .line 366
    move/from16 v3, v18

    .line 367
    .line 368
    goto :goto_19

    .line 369
    :cond_1f
    add-int/lit8 v15, v15, -0x70

    .line 370
    .line 371
    if-lt v15, v2, :cond_21

    .line 372
    .line 373
    move/from16 v2, v17

    .line 374
    .line 375
    :cond_20
    :goto_17
    const/4 v3, 0x0

    .line 376
    goto :goto_19

    .line 377
    :cond_21
    if-gtz v15, :cond_24

    .line 378
    .line 379
    if-lt v15, v3, :cond_23

    .line 380
    .line 381
    or-int v0, v14, v16

    .line 382
    .line 383
    sub-int/2addr v1, v15

    .line 384
    shr-int/2addr v0, v1

    .line 385
    and-int/lit16 v1, v0, 0x1000

    .line 386
    .line 387
    if-eqz v1, :cond_22

    .line 388
    .line 389
    add-int/lit16 v0, v0, 0x2000

    .line 390
    .line 391
    :cond_22
    shr-int/lit8 v0, v0, 0xd

    .line 392
    .line 393
    move v3, v0

    .line 394
    const/4 v2, 0x0

    .line 395
    goto :goto_19

    .line 396
    :cond_23
    const/4 v2, 0x0

    .line 397
    goto :goto_17

    .line 398
    :cond_24
    shr-int/lit8 v3, v14, 0xd

    .line 399
    .line 400
    and-int/lit16 v0, v0, 0x1000

    .line 401
    .line 402
    if-eqz v0, :cond_25

    .line 403
    .line 404
    shl-int/lit8 v0, v15, 0xa

    .line 405
    .line 406
    or-int/2addr v0, v3

    .line 407
    add-int/2addr v0, v1

    .line 408
    shl-int/lit8 v1, v12, 0xf

    .line 409
    .line 410
    or-int/2addr v0, v1

    .line 411
    :goto_18
    int-to-short v0, v0

    .line 412
    goto :goto_1a

    .line 413
    :cond_25
    move v2, v15

    .line 414
    :goto_19
    shl-int/lit8 v0, v12, 0xf

    .line 415
    .line 416
    shl-int/lit8 v1, v2, 0xa

    .line 417
    .line 418
    or-int/2addr v0, v1

    .line 419
    or-int/2addr v0, v3

    .line 420
    goto :goto_18

    .line 421
    :goto_1a
    cmpg-float v1, p3, v8

    .line 422
    .line 423
    if-gez v1, :cond_26

    .line 424
    .line 425
    goto :goto_1b

    .line 426
    :cond_26
    move/from16 v8, p3

    .line 427
    .line 428
    :goto_1b
    cmpl-float v1, v8, v7

    .line 429
    .line 430
    if-lez v1, :cond_27

    .line 431
    .line 432
    goto :goto_1c

    .line 433
    :cond_27
    move v7, v8

    .line 434
    :goto_1c
    const v1, 0x447fc000    # 1023.0f

    .line 435
    .line 436
    .line 437
    mul-float/2addr v7, v1

    .line 438
    add-float/2addr v7, v6

    .line 439
    float-to-int v1, v7

    .line 440
    int-to-long v2, v10

    .line 441
    const-wide/32 v6, 0xffff

    .line 442
    .line 443
    .line 444
    and-long/2addr v2, v6

    .line 445
    const/16 v8, 0x30

    .line 446
    .line 447
    shl-long/2addr v2, v8

    .line 448
    int-to-long v10, v11

    .line 449
    and-long/2addr v10, v6

    .line 450
    shl-long/2addr v10, v5

    .line 451
    or-long/2addr v2, v10

    .line 452
    int-to-long v10, v0

    .line 453
    and-long v5, v10, v6

    .line 454
    .line 455
    shl-long v4, v5, v4

    .line 456
    .line 457
    or-long/2addr v2, v4

    .line 458
    int-to-long v0, v1

    .line 459
    const-wide/16 v4, 0x3ff

    .line 460
    .line 461
    and-long/2addr v0, v4

    .line 462
    const/4 v4, 0x6

    .line 463
    shl-long/2addr v0, v4

    .line 464
    or-long/2addr v0, v2

    .line 465
    int-to-long v2, v9

    .line 466
    const-wide/16 v4, 0x3f

    .line 467
    .line 468
    and-long/2addr v2, v4

    .line 469
    or-long/2addr v0, v2

    .line 470
    sget v2, LV0/y;->j:I

    .line 471
    .line 472
    return-wide v0
.end method

.method public static final c(I)J
    .locals 2

    .line 1
    int-to-long v0, p0

    .line 2
    const/16 p0, 0x20

    .line 3
    .line 4
    shl-long/2addr v0, p0

    .line 5
    sget p0, LV0/y;->j:I

    .line 6
    .line 7
    return-wide v0
.end method

.method public static final d(IIII)J
    .locals 0

    .line 1
    and-int/lit16 p3, p3, 0xff

    .line 2
    .line 3
    shl-int/lit8 p3, p3, 0x18

    .line 4
    .line 5
    and-int/lit16 p0, p0, 0xff

    .line 6
    .line 7
    shl-int/lit8 p0, p0, 0x10

    .line 8
    .line 9
    or-int/2addr p0, p3

    .line 10
    and-int/lit16 p1, p1, 0xff

    .line 11
    .line 12
    shl-int/lit8 p1, p1, 0x8

    .line 13
    .line 14
    or-int/2addr p0, p1

    .line 15
    and-int/lit16 p1, p2, 0xff

    .line 16
    .line 17
    or-int/2addr p0, p1

    .line 18
    invoke-static {p0}, LF3/m;->c(I)J

    .line 19
    .line 20
    .line 21
    move-result-wide p0

    .line 22
    return-wide p0
.end method

.method public static final e(J)J
    .locals 1

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    shl-long/2addr p0, v0

    .line 4
    sget v0, LV0/y;->j:I

    .line 5
    .line 6
    return-wide p0
.end method

.method public static f(FFFFI)J
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x8

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/high16 p3, 0x3f800000    # 1.0f

    .line 6
    .line 7
    :cond_0
    sget-object p4, LW0/e;->e:LW0/o;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3, p4}, LF3/m;->b(FFFFLW0/c;)J

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    return-wide p0
.end method

.method public static synthetic g(III)J
    .locals 1

    .line 1
    const/16 v0, 0xff

    .line 2
    .line 3
    invoke-static {p0, p1, p2, v0}, LF3/m;->d(IIII)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public static final h(FFFFLW0/c;)J
    .locals 18

    .line 1
    move/from16 v0, p3

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    invoke-virtual/range {p4 .. p4}, LW0/c;->d()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/16 v3, 0x20

    .line 10
    .line 11
    const/16 v4, 0x10

    .line 12
    .line 13
    const/high16 v5, 0x3f000000    # 0.5f

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    const/high16 v1, 0x437f0000    # 255.0f

    .line 18
    .line 19
    mul-float/2addr v0, v1

    .line 20
    add-float/2addr v0, v5

    .line 21
    float-to-int v0, v0

    .line 22
    shl-int/lit8 v0, v0, 0x18

    .line 23
    .line 24
    mul-float v2, p0, v1

    .line 25
    .line 26
    add-float/2addr v2, v5

    .line 27
    float-to-int v2, v2

    .line 28
    shl-int/2addr v2, v4

    .line 29
    or-int/2addr v0, v2

    .line 30
    mul-float v2, p1, v1

    .line 31
    .line 32
    add-float/2addr v2, v5

    .line 33
    float-to-int v2, v2

    .line 34
    shl-int/lit8 v2, v2, 0x8

    .line 35
    .line 36
    or-int/2addr v0, v2

    .line 37
    mul-float v1, v1, p2

    .line 38
    .line 39
    add-float/2addr v1, v5

    .line 40
    float-to-int v1, v1

    .line 41
    or-int/2addr v0, v1

    .line 42
    int-to-long v0, v0

    .line 43
    shl-long/2addr v0, v3

    .line 44
    sget v2, LV0/y;->j:I

    .line 45
    .line 46
    return-wide v0

    .line 47
    :cond_0
    invoke-static/range {p0 .. p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    ushr-int/lit8 v6, v2, 0x1f

    .line 52
    .line 53
    ushr-int/lit8 v7, v2, 0x17

    .line 54
    .line 55
    const/16 v8, 0xff

    .line 56
    .line 57
    and-int/2addr v7, v8

    .line 58
    const v9, 0x7fffff

    .line 59
    .line 60
    .line 61
    and-int v10, v2, v9

    .line 62
    .line 63
    const/high16 v11, 0x800000

    .line 64
    .line 65
    const/16 v12, -0xa

    .line 66
    .line 67
    const/16 v13, 0x31

    .line 68
    .line 69
    const/16 v14, 0x200

    .line 70
    .line 71
    const/4 v15, 0x0

    .line 72
    if-ne v7, v8, :cond_2

    .line 73
    .line 74
    if-eqz v10, :cond_1

    .line 75
    .line 76
    move v2, v14

    .line 77
    goto :goto_0

    .line 78
    :cond_1
    move v2, v15

    .line 79
    :goto_0
    move v7, v1

    .line 80
    goto :goto_2

    .line 81
    :cond_2
    add-int/lit8 v7, v7, -0x70

    .line 82
    .line 83
    if-lt v7, v1, :cond_3

    .line 84
    .line 85
    move v7, v13

    .line 86
    move v2, v15

    .line 87
    goto :goto_2

    .line 88
    :cond_3
    if-gtz v7, :cond_6

    .line 89
    .line 90
    if-lt v7, v12, :cond_5

    .line 91
    .line 92
    or-int v2, v10, v11

    .line 93
    .line 94
    rsub-int/lit8 v7, v7, 0x1

    .line 95
    .line 96
    shr-int/2addr v2, v7

    .line 97
    and-int/lit16 v7, v2, 0x1000

    .line 98
    .line 99
    if-eqz v7, :cond_4

    .line 100
    .line 101
    add-int/lit16 v2, v2, 0x2000

    .line 102
    .line 103
    :cond_4
    shr-int/lit8 v2, v2, 0xd

    .line 104
    .line 105
    move v7, v15

    .line 106
    goto :goto_2

    .line 107
    :cond_5
    move v2, v15

    .line 108
    move v7, v2

    .line 109
    goto :goto_2

    .line 110
    :cond_6
    shr-int/lit8 v10, v10, 0xd

    .line 111
    .line 112
    and-int/lit16 v2, v2, 0x1000

    .line 113
    .line 114
    if-eqz v2, :cond_7

    .line 115
    .line 116
    shl-int/lit8 v2, v7, 0xa

    .line 117
    .line 118
    or-int/2addr v2, v10

    .line 119
    add-int/lit8 v2, v2, 0x1

    .line 120
    .line 121
    shl-int/lit8 v6, v6, 0xf

    .line 122
    .line 123
    or-int/2addr v2, v6

    .line 124
    :goto_1
    int-to-short v2, v2

    .line 125
    goto :goto_3

    .line 126
    :cond_7
    move v2, v10

    .line 127
    :goto_2
    shl-int/lit8 v6, v6, 0xf

    .line 128
    .line 129
    shl-int/lit8 v7, v7, 0xa

    .line 130
    .line 131
    or-int/2addr v6, v7

    .line 132
    or-int/2addr v2, v6

    .line 133
    goto :goto_1

    .line 134
    :goto_3
    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 135
    .line 136
    .line 137
    move-result v6

    .line 138
    ushr-int/lit8 v7, v6, 0x1f

    .line 139
    .line 140
    ushr-int/lit8 v10, v6, 0x17

    .line 141
    .line 142
    and-int/2addr v10, v8

    .line 143
    and-int v16, v6, v9

    .line 144
    .line 145
    if-ne v10, v8, :cond_9

    .line 146
    .line 147
    if-eqz v16, :cond_8

    .line 148
    .line 149
    move v6, v14

    .line 150
    goto :goto_4

    .line 151
    :cond_8
    move v6, v15

    .line 152
    :goto_4
    move v10, v1

    .line 153
    goto :goto_6

    .line 154
    :cond_9
    add-int/lit8 v10, v10, -0x70

    .line 155
    .line 156
    if-lt v10, v1, :cond_a

    .line 157
    .line 158
    move v10, v13

    .line 159
    move v6, v15

    .line 160
    goto :goto_6

    .line 161
    :cond_a
    if-gtz v10, :cond_d

    .line 162
    .line 163
    if-lt v10, v12, :cond_c

    .line 164
    .line 165
    or-int v6, v16, v11

    .line 166
    .line 167
    rsub-int/lit8 v10, v10, 0x1

    .line 168
    .line 169
    shr-int/2addr v6, v10

    .line 170
    and-int/lit16 v10, v6, 0x1000

    .line 171
    .line 172
    if-eqz v10, :cond_b

    .line 173
    .line 174
    add-int/lit16 v6, v6, 0x2000

    .line 175
    .line 176
    :cond_b
    shr-int/lit8 v6, v6, 0xd

    .line 177
    .line 178
    move v10, v15

    .line 179
    goto :goto_6

    .line 180
    :cond_c
    move v6, v15

    .line 181
    move v10, v6

    .line 182
    goto :goto_6

    .line 183
    :cond_d
    shr-int/lit8 v16, v16, 0xd

    .line 184
    .line 185
    and-int/lit16 v6, v6, 0x1000

    .line 186
    .line 187
    if-eqz v6, :cond_e

    .line 188
    .line 189
    shl-int/lit8 v6, v10, 0xa

    .line 190
    .line 191
    or-int v6, v6, v16

    .line 192
    .line 193
    add-int/lit8 v6, v6, 0x1

    .line 194
    .line 195
    shl-int/lit8 v7, v7, 0xf

    .line 196
    .line 197
    or-int/2addr v6, v7

    .line 198
    :goto_5
    int-to-short v6, v6

    .line 199
    goto :goto_7

    .line 200
    :cond_e
    move/from16 v6, v16

    .line 201
    .line 202
    :goto_6
    shl-int/lit8 v7, v7, 0xf

    .line 203
    .line 204
    shl-int/lit8 v10, v10, 0xa

    .line 205
    .line 206
    or-int/2addr v7, v10

    .line 207
    or-int/2addr v6, v7

    .line 208
    goto :goto_5

    .line 209
    :goto_7
    invoke-static/range {p2 .. p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 210
    .line 211
    .line 212
    move-result v7

    .line 213
    ushr-int/lit8 v10, v7, 0x1f

    .line 214
    .line 215
    move/from16 v16, v3

    .line 216
    .line 217
    ushr-int/lit8 v3, v7, 0x17

    .line 218
    .line 219
    and-int/2addr v3, v8

    .line 220
    and-int/2addr v9, v7

    .line 221
    if-ne v3, v8, :cond_10

    .line 222
    .line 223
    if-eqz v9, :cond_f

    .line 224
    .line 225
    goto :goto_8

    .line 226
    :cond_f
    move v14, v15

    .line 227
    :goto_8
    move v15, v14

    .line 228
    goto :goto_a

    .line 229
    :cond_10
    add-int/lit8 v3, v3, -0x70

    .line 230
    .line 231
    if-lt v3, v1, :cond_11

    .line 232
    .line 233
    move v1, v13

    .line 234
    goto :goto_a

    .line 235
    :cond_11
    if-gtz v3, :cond_14

    .line 236
    .line 237
    if-lt v3, v12, :cond_13

    .line 238
    .line 239
    or-int v1, v9, v11

    .line 240
    .line 241
    rsub-int/lit8 v3, v3, 0x1

    .line 242
    .line 243
    shr-int/2addr v1, v3

    .line 244
    and-int/lit16 v3, v1, 0x1000

    .line 245
    .line 246
    if-eqz v3, :cond_12

    .line 247
    .line 248
    add-int/lit16 v1, v1, 0x2000

    .line 249
    .line 250
    :cond_12
    shr-int/lit8 v1, v1, 0xd

    .line 251
    .line 252
    move/from16 v17, v15

    .line 253
    .line 254
    move v15, v1

    .line 255
    move/from16 v1, v17

    .line 256
    .line 257
    goto :goto_a

    .line 258
    :cond_13
    move v1, v15

    .line 259
    goto :goto_a

    .line 260
    :cond_14
    shr-int/lit8 v15, v9, 0xd

    .line 261
    .line 262
    and-int/lit16 v1, v7, 0x1000

    .line 263
    .line 264
    if-eqz v1, :cond_15

    .line 265
    .line 266
    shl-int/lit8 v1, v3, 0xa

    .line 267
    .line 268
    or-int/2addr v1, v15

    .line 269
    add-int/lit8 v1, v1, 0x1

    .line 270
    .line 271
    shl-int/lit8 v3, v10, 0xf

    .line 272
    .line 273
    or-int/2addr v1, v3

    .line 274
    :goto_9
    int-to-short v1, v1

    .line 275
    goto :goto_b

    .line 276
    :cond_15
    move v1, v3

    .line 277
    :goto_a
    shl-int/lit8 v3, v10, 0xf

    .line 278
    .line 279
    shl-int/lit8 v1, v1, 0xa

    .line 280
    .line 281
    or-int/2addr v1, v3

    .line 282
    or-int/2addr v1, v15

    .line 283
    goto :goto_9

    .line 284
    :goto_b
    const/high16 v3, 0x3f800000    # 1.0f

    .line 285
    .line 286
    invoke-static {v0, v3}, Ljava/lang/Math;->min(FF)F

    .line 287
    .line 288
    .line 289
    move-result v0

    .line 290
    const/4 v3, 0x0

    .line 291
    invoke-static {v3, v0}, Ljava/lang/Math;->max(FF)F

    .line 292
    .line 293
    .line 294
    move-result v0

    .line 295
    const v3, 0x447fc000    # 1023.0f

    .line 296
    .line 297
    .line 298
    mul-float/2addr v0, v3

    .line 299
    add-float/2addr v0, v5

    .line 300
    float-to-int v0, v0

    .line 301
    int-to-long v2, v2

    .line 302
    const-wide/32 v7, 0xffff

    .line 303
    .line 304
    .line 305
    and-long/2addr v2, v7

    .line 306
    const/16 v5, 0x30

    .line 307
    .line 308
    shl-long/2addr v2, v5

    .line 309
    int-to-long v5, v6

    .line 310
    and-long/2addr v5, v7

    .line 311
    shl-long v5, v5, v16

    .line 312
    .line 313
    or-long/2addr v2, v5

    .line 314
    int-to-long v5, v1

    .line 315
    and-long/2addr v5, v7

    .line 316
    shl-long v4, v5, v4

    .line 317
    .line 318
    or-long v1, v2, v4

    .line 319
    .line 320
    int-to-long v3, v0

    .line 321
    const-wide/16 v5, 0x3ff

    .line 322
    .line 323
    and-long/2addr v3, v5

    .line 324
    const/4 v0, 0x6

    .line 325
    shl-long/2addr v3, v0

    .line 326
    or-long v0, v1, v3

    .line 327
    .line 328
    move-object/from16 v2, p4

    .line 329
    .line 330
    iget v2, v2, LW0/c;->c:I

    .line 331
    .line 332
    int-to-long v2, v2

    .line 333
    const-wide/16 v4, 0x3f

    .line 334
    .line 335
    and-long/2addr v2, v4

    .line 336
    or-long/2addr v0, v2

    .line 337
    sget v2, LV0/y;->j:I

    .line 338
    .line 339
    return-wide v0
.end method

.method public static final i(Ljava/util/ArrayList;)Ljava/util/ArrayList;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LRf/v;

    .line 21
    .line 22
    new-instance v2, Landroid/os/Bundle;

    .line 23
    .line 24
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, LRf/v;->a()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    const-string v4, "event_type"

    .line 32
    .line 33
    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, LRf/v;->b()J

    .line 37
    .line 38
    .line 39
    move-result-wide v3

    .line 40
    const-string v1, "event_timestamp"

    .line 41
    .line 42
    invoke-virtual {v2, v1, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    return-object v0
.end method

.method public static j(IILjava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    if-gez p0, :cond_0

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    filled-new-array {p2, p0}, [Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string p1, "%s (%s) must not be negative"

    .line 12
    .line 13
    invoke-static {p1, p0}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    if-ltz p1, :cond_1

    .line 19
    .line 20
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    filled-new-array {p2, p0, p1}, [Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const-string p1, "%s (%s) must not be greater than size (%s)"

    .line 33
    .line 34
    invoke-static {p1, p0}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 40
    .line 41
    const/16 p2, 0x1a

    .line 42
    .line 43
    const-string v0, "negative size: "

    .line 44
    .line 45
    invoke-static {p2, p1, v0}, LJ3/q;->b(IILjava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0
.end method

.method public static k(ILjava/lang/String;Z)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 5
    .line 6
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p1, p0}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-direct {p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p2
.end method

.method public static l(Ljava/lang/String;IIZ)V
    .locals 0

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p3, Ljava/lang/IllegalArgumentException;

    .line 5
    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    filled-new-array {p1, p2}, [Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p0, p1}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-direct {p3, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p3
.end method

.method public static m(Ljava/lang/String;Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 5
    .line 6
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public static n(Z)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public static o(ZLjava/lang/String;J)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 5
    .line 6
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-static {p1, p2}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method

.method public static p(ZLjava/lang/String;JJ)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 5
    .line 6
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-static {p4, p5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    filled-new-array {p2, p3}, [Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-static {p1, p2}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0
.end method

.method public static q(ZLjava/lang/String;Ljava/lang/Comparable;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 5
    .line 6
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-static {p1, p2}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method public static r(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Comparable;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 5
    .line 6
    filled-new-array {p2, p3}, [Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-static {p1, p2}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method public static s(II)V
    .locals 2

    .line 1
    if-ltz p0, :cond_1

    .line 2
    .line 3
    if-lt p0, p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    return-void

    .line 7
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 8
    .line 9
    const-string v1, "index"

    .line 10
    .line 11
    if-ltz p0, :cond_3

    .line 12
    .line 13
    if-ltz p1, :cond_2

    .line 14
    .line 15
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    filled-new-array {v1, p0, p1}, [Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string p1, "%s (%s) must be less than size (%s)"

    .line 28
    .line 29
    invoke-static {p1, p0}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    goto :goto_1

    .line 34
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 35
    .line 36
    const/16 v0, 0x1a

    .line 37
    .line 38
    const-string v1, "negative size: "

    .line 39
    .line 40
    invoke-static {v0, p1, v1}, LJ3/q;->b(IILjava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_3
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    filled-new-array {v1, p0}, [Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    const-string p1, "%s (%s) must not be negative"

    .line 57
    .line 58
    invoke-static {p1, p0}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    :goto_1
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0
.end method

.method public static t(LI3/d0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static u(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 5
    .line 6
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public static v(II)V
    .locals 2

    .line 1
    if-ltz p0, :cond_0

    .line 2
    .line 3
    if-gt p0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 7
    .line 8
    const-string v1, "index"

    .line 9
    .line 10
    invoke-static {p0, p1, v1}, LF3/m;->j(IILjava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method public static w(III)V
    .locals 1

    .line 1
    if-ltz p0, :cond_1

    .line 2
    .line 3
    if-lt p1, p0, :cond_1

    .line 4
    .line 5
    if-le p1, p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    return-void

    .line 9
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 10
    .line 11
    if-ltz p0, :cond_4

    .line 12
    .line 13
    if-gt p0, p2, :cond_4

    .line 14
    .line 15
    if-ltz p1, :cond_3

    .line 16
    .line 17
    if-le p1, p2, :cond_2

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    filled-new-array {p1, p0}, [Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const-string p1, "end index (%s) must not be less than start index (%s)"

    .line 33
    .line 34
    invoke-static {p1, p0}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    goto :goto_2

    .line 39
    :cond_3
    :goto_1
    const-string p0, "end index"

    .line 40
    .line 41
    invoke-static {p1, p2, p0}, LF3/m;->j(IILjava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    goto :goto_2

    .line 46
    :cond_4
    const-string p1, "start index"

    .line 47
    .line 48
    invoke-static {p0, p2, p1}, LF3/m;->j(IILjava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    :goto_2
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v0
.end method

.method public static x(Ljava/lang/String;Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 5
    .line 6
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public static y(Z)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public static z(LF3/f;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-interface {p0}, LF3/f;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    :catch_0
    :cond_0
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget p0, p0, LF3/m;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/google/android/gms/internal/measurement/I4;->b:Lcom/google/android/gms/internal/measurement/I4;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/I4;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/google/android/gms/internal/measurement/L4;

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/L4;->j()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    long-to-int p0, v0

    .line 19
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :pswitch_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/I4;->b:Lcom/google/android/gms/internal/measurement/I4;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/I4;->get()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Lcom/google/android/gms/internal/measurement/L4;

    .line 31
    .line 32
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/L4;->D()J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    long-to-int p0, v0

    .line 37
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method
