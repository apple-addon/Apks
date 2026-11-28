.class public final LO2/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRe/Q;


# direct methods
.method public static final b(Lek/c;)Lgk/k;
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lgk/k;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move-object v0, p0

    .line 11
    check-cast v0, Lgk/k;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-eqz v0, :cond_1

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    const-string v2, "This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got "

    .line 23
    .line 24
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 32
    .line 33
    invoke-static {v2, p0, v1}, LJ3/c;->c(Lkotlin/jvm/internal/H;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0
.end method

.method public static final c(Lek/d;)Lgk/p;
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lgk/p;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move-object v0, p0

    .line 11
    check-cast v0, Lgk/p;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-eqz v0, :cond_1

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    const-string v2, "This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got "

    .line 23
    .line 24
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 32
    .line 33
    invoke-static {v2, p0, v1}, LJ3/c;->c(Lkotlin/jvm/internal/H;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0
.end method

.method public static final d(Ljava/util/ArrayList;Ljava/util/List;LBi/m;)Luj/z;
    .locals 1

    .line 1
    new-instance v0, Luj/P;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Luj/P;-><init>(Ljava/util/ArrayList;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Luj/k0;->e(Luj/g0;)Luj/k0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Luj/z;

    .line 15
    .line 16
    sget-object v0, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 17
    .line 18
    invoke-virtual {p0, p1, v0}, Luj/k0;->j(Luj/z;Luj/p0;)Luj/z;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-nez p0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p2}, LBi/m;->n()Luj/H;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    :cond_0
    return-object p0
.end method

.method public static final e(JLU0/d;)F
    .locals 9

    .line 1
    invoke-static {p0, p1, p2}, Lp0/Y;->a(JLU0/d;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    invoke-virtual {p2}, LU0/d;->f()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-static {v0, v1, p0, p1}, LU0/c;->e(JJ)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    invoke-static {v0, v1}, LU0/c;->d(J)F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 22
    .line 23
    .line 24
    cmpg-float v2, v0, v1

    .line 25
    .line 26
    if-gez v2, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move v0, v1

    .line 30
    :goto_0
    iget v1, p2, LU0/d;->c:F

    .line 31
    .line 32
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    int-to-long v2, v2

    .line 37
    iget v4, p2, LU0/d;->b:F

    .line 38
    .line 39
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    int-to-long v4, v4

    .line 44
    const/16 v6, 0x20

    .line 45
    .line 46
    shl-long/2addr v2, v6

    .line 47
    const-wide v7, 0xffffffffL

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    and-long/2addr v4, v7

    .line 53
    or-long/2addr v2, v4

    .line 54
    invoke-static {v2, v3, p0, p1}, LU0/c;->e(JJ)J

    .line 55
    .line 56
    .line 57
    move-result-wide v2

    .line 58
    invoke-static {v2, v3}, LU0/c;->d(J)F

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    cmpg-float v3, v2, v0

    .line 63
    .line 64
    if-gez v3, :cond_2

    .line 65
    .line 66
    move v0, v2

    .line 67
    :cond_2
    iget v2, p2, LU0/d;->a:F

    .line 68
    .line 69
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    int-to-long v2, v2

    .line 74
    iget p2, p2, LU0/d;->d:F

    .line 75
    .line 76
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    int-to-long v4, v4

    .line 81
    shl-long/2addr v2, v6

    .line 82
    and-long/2addr v4, v7

    .line 83
    or-long/2addr v2, v4

    .line 84
    invoke-static {v2, v3, p0, p1}, LU0/c;->e(JJ)J

    .line 85
    .line 86
    .line 87
    move-result-wide v2

    .line 88
    invoke-static {v2, v3}, LU0/c;->d(J)F

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    cmpg-float v3, v2, v0

    .line 93
    .line 94
    if-gez v3, :cond_3

    .line 95
    .line 96
    move v0, v2

    .line 97
    :cond_3
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    int-to-long v1, v1

    .line 102
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 103
    .line 104
    .line 105
    move-result p2

    .line 106
    int-to-long v3, p2

    .line 107
    shl-long/2addr v1, v6

    .line 108
    and-long/2addr v3, v7

    .line 109
    or-long/2addr v1, v3

    .line 110
    invoke-static {v1, v2, p0, p1}, LU0/c;->e(JJ)J

    .line 111
    .line 112
    .line 113
    move-result-wide p0

    .line 114
    invoke-static {p0, p1}, LU0/c;->d(J)F

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    cmpg-float p1, p0, v0

    .line 119
    .line 120
    if-gez p1, :cond_4

    .line 121
    .line 122
    return p0

    .line 123
    :cond_4
    return v0
.end method

.method public static final f(LK2/i;Loi/p;Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LO2/i;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1}, LO2/i;-><init>(Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p0, v0, p2}, LK2/i;->a(Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static g(Lcom/google/android/gms/common/api/Status;)Lke/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/common/api/Status;->c:Landroid/app/PendingIntent;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lke/j;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lke/b;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 8
    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    new-instance v0, Lke/b;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lke/b;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public static final h(Ldk/e;[Ldk/e;)I
    .locals 7

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeParams"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0}, Ldk/e;->h()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    mul-int/lit8 v0, v0, 0x1f

    .line 20
    .line 21
    invoke-static {p1}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    add-int/2addr v0, p1

    .line 26
    invoke-interface {p0}, Ldk/e;->d()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    const/4 v1, 0x1

    .line 31
    move v2, v1

    .line 32
    :goto_0
    const/4 v3, 0x0

    .line 33
    if-lez p1, :cond_0

    .line 34
    .line 35
    move v4, v1

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    move v4, v3

    .line 38
    :goto_1
    if-eqz v4, :cond_2

    .line 39
    .line 40
    invoke-interface {p0}, Ldk/e;->d()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    add-int/lit8 v5, p1, -0x1

    .line 45
    .line 46
    sub-int/2addr v4, p1

    .line 47
    invoke-interface {p0, v4}, Ldk/e;->g(I)Ldk/e;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    mul-int/lit8 v2, v2, 0x1f

    .line 52
    .line 53
    invoke-interface {p1}, Ldk/e;->h()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-eqz p1, :cond_1

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    :cond_1
    add-int/2addr v2, v3

    .line 64
    move p1, v5

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    invoke-interface {p0}, Ldk/e;->d()I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    move v4, v1

    .line 71
    :goto_2
    if-lez p1, :cond_3

    .line 72
    .line 73
    move v5, v1

    .line 74
    goto :goto_3

    .line 75
    :cond_3
    move v5, v3

    .line 76
    :goto_3
    if-eqz v5, :cond_5

    .line 77
    .line 78
    invoke-interface {p0}, Ldk/e;->d()I

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    add-int/lit8 v6, p1, -0x1

    .line 83
    .line 84
    sub-int/2addr v5, p1

    .line 85
    invoke-interface {p0, v5}, Ldk/e;->g(I)Ldk/e;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    mul-int/lit8 v4, v4, 0x1f

    .line 90
    .line 91
    invoke-interface {p1}, Ldk/e;->getKind()Ldk/i;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    if-eqz p1, :cond_4

    .line 96
    .line 97
    invoke-virtual {p1}, Ldk/i;->hashCode()I

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    goto :goto_4

    .line 102
    :cond_4
    move p1, v3

    .line 103
    :goto_4
    add-int/2addr v4, p1

    .line 104
    move p1, v6

    .line 105
    goto :goto_2

    .line 106
    :cond_5
    mul-int/lit8 v0, v0, 0x1f

    .line 107
    .line 108
    add-int/2addr v0, v2

    .line 109
    mul-int/lit8 v0, v0, 0x1f

    .line 110
    .line 111
    add-int/2addr v0, v4

    .line 112
    return v0
.end method

.method public static final i(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_7

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const/4 v2, 0x1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    array-length v1, v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    move v1, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v1, v0

    .line 17
    :goto_0
    xor-int/2addr v1, v2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    goto :goto_5

    .line 21
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getHttpStatusCode()Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-nez v1, :cond_2

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_2
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const/16 v3, 0xca

    .line 33
    .line 34
    if-eq v1, v3, :cond_6

    .line 35
    .line 36
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getHttpStatusCode()Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-nez v1, :cond_3

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_3
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    const/16 v3, 0xc8

    .line 48
    .line 49
    if-eq v1, v3, :cond_6

    .line 50
    .line 51
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getHttpStatusCode()Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    if-nez p0, :cond_4

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_4
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    const/16 v1, 0xcc

    .line 63
    .line 64
    if-ne p0, v1, :cond_5

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_5
    :goto_3
    return v0

    .line 68
    :cond_6
    :goto_4
    return v2

    .line 69
    :cond_7
    :goto_5
    return v0
.end method

.method public static final j(LS/T0;LS/R0;Lz0/n;)LS/T0;
    .locals 4

    .line 1
    const v0, 0xdbb2afa

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, LO1/n;->Ltr:LO1/n;

    .line 8
    .line 9
    invoke-static {p0, v0}, LS/O0;->d(LS/R0;LO1/n;)F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-static {p1, v0}, LS/O0;->d(LS/R0;LO1/n;)F

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    add-float/2addr v2, v1

    .line 18
    invoke-interface {p1}, LS/R0;->d()F

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iget v3, p0, LS/T0;->c:F

    .line 23
    .line 24
    add-float/2addr v1, v3

    .line 25
    invoke-static {p0, v0}, LS/O0;->c(LS/R0;LO1/n;)F

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    invoke-static {p1, v0}, LS/O0;->c(LS/R0;LO1/n;)F

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    add-float/2addr v0, v3

    .line 34
    invoke-interface {p1}, LS/R0;->a()F

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iget p0, p0, LS/T0;->e:F

    .line 39
    .line 40
    add-float/2addr p1, p0

    .line 41
    new-instance p0, LS/T0;

    .line 42
    .line 43
    invoke-direct {p0, v2, v1, v0, p1}, LS/T0;-><init>(FFFF)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p2}, Lz0/n;->J()V

    .line 47
    .line 48
    .line 49
    return-object p0
.end method

.method public static final k(Lcom/apple/android/music/ui/modal/u0;Loi/l;LI/R0;Loi/p;Lz0/n;I)Lxh/Q;
    .locals 19

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v4, p4

    .line 4
    .line 5
    const-string v1, "initialValue"

    .line 6
    .line 7
    move-object/from16 v6, p0

    .line 8
    .line 9
    invoke-static {v6, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "defineValues"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v1, 0x133ee85a

    .line 18
    .line 19
    .line 20
    invoke-interface {v4, v1}, Lz0/n;->z(I)V

    .line 21
    .line 22
    .line 23
    sget-object v1, Lw0/A;->a:Lw0/A;

    .line 24
    .line 25
    and-int/lit8 v1, p5, 0x10

    .line 26
    .line 27
    const/4 v11, 0x0

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    new-instance v1, LI/l0;

    .line 31
    .line 32
    const/4 v2, 0x7

    .line 33
    invoke-direct {v1, v11, v2}, LI/l0;-><init>(Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    move-object v9, v1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move-object/from16 v9, p2

    .line 39
    .line 40
    :goto_0
    and-int/lit8 v1, p5, 0x20

    .line 41
    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    sget-object v1, Lxh/S;->a:Lxh/S;

    .line 45
    .line 46
    move-object v15, v1

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move-object/from16 v15, p3

    .line 49
    .line 50
    :goto_1
    new-instance v16, Lkotlin/jvm/internal/F;

    .line 51
    .line 52
    invoke-direct/range {v16 .. v16}, Lkotlin/jvm/internal/F;-><init>()V

    .line 53
    .line 54
    .line 55
    new-instance v13, Lkotlin/jvm/internal/F;

    .line 56
    .line 57
    invoke-direct {v13}, Lkotlin/jvm/internal/F;-><init>()V

    .line 58
    .line 59
    .line 60
    const v1, 0x2e20b340

    .line 61
    .line 62
    .line 63
    invoke-interface {v4, v1}, Lz0/n;->z(I)V

    .line 64
    .line 65
    .line 66
    const v1, -0x1d58f75c

    .line 67
    .line 68
    .line 69
    invoke-interface {v4, v1}, Lz0/n;->z(I)V

    .line 70
    .line 71
    .line 72
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 77
    .line 78
    if-ne v2, v3, :cond_2

    .line 79
    .line 80
    sget-object v2, Lz0/V;->a:Lz0/S;

    .line 81
    .line 82
    invoke-interface {v4}, Lz0/n;->p()Lei/e;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    new-instance v5, Lz0/e1;

    .line 87
    .line 88
    invoke-direct {v5, v2}, Lz0/e1;-><init>(Lei/e;)V

    .line 89
    .line 90
    .line 91
    new-instance v2, Lz0/I;

    .line 92
    .line 93
    invoke-direct {v2, v5}, Lz0/I;-><init>(LNj/G;)V

    .line 94
    .line 95
    .line 96
    invoke-interface {v4, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_2
    invoke-interface {v4}, Lz0/n;->N()V

    .line 100
    .line 101
    .line 102
    check-cast v2, Lz0/I;

    .line 103
    .line 104
    iget-object v14, v2, Lz0/I;->a:LNj/G;

    .line 105
    .line 106
    invoke-interface {v4}, Lz0/n;->N()V

    .line 107
    .line 108
    .line 109
    invoke-interface {v4, v1}, Lz0/n;->z(I)V

    .line 110
    .line 111
    .line 112
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    if-ne v2, v3, :cond_3

    .line 117
    .line 118
    invoke-static {v11}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    invoke-interface {v4, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    :cond_3
    invoke-interface {v4}, Lz0/n;->N()V

    .line 126
    .line 127
    .line 128
    move-object/from16 v18, v2

    .line 129
    .line 130
    check-cast v18, Lz0/t0;

    .line 131
    .line 132
    invoke-interface {v4, v1}, Lz0/n;->z(I)V

    .line 133
    .line 134
    .line 135
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    if-ne v1, v3, :cond_4

    .line 140
    .line 141
    new-instance v1, Lz0/z0;

    .line 142
    .line 143
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 144
    .line 145
    invoke-direct {v1, v2}, Lz0/z0;-><init>(F)V

    .line 146
    .line 147
    .line 148
    invoke-interface {v4, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    :cond_4
    invoke-interface {v4}, Lz0/n;->N()V

    .line 152
    .line 153
    .line 154
    move-object/from16 v17, v1

    .line 155
    .line 156
    check-cast v17, Lz0/q0;

    .line 157
    .line 158
    new-instance v10, Lxh/U;

    .line 159
    .line 160
    move-object v12, v10

    .line 161
    invoke-direct/range {v12 .. v18}, Lxh/U;-><init>(Lkotlin/jvm/internal/F;LNj/G;Loi/p;Lkotlin/jvm/internal/F;Lz0/q0;Lz0/t0;)V

    .line 162
    .line 163
    .line 164
    move-object/from16 v12, v16

    .line 165
    .line 166
    move-object/from16 v14, v17

    .line 167
    .line 168
    const v1, -0x1fbc6fc8

    .line 169
    .line 170
    .line 171
    invoke-interface {v4, v1}, Lz0/n;->z(I)V

    .line 172
    .line 173
    .line 174
    const/4 v1, 0x0

    .line 175
    new-array v1, v1, [Ljava/lang/Object;

    .line 176
    .line 177
    const-string v2, "positionalThreshold"

    .line 178
    .line 179
    sget-object v7, Lxh/q;->a:Lxh/q;

    .line 180
    .line 181
    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    const-string v2, "velocityThreshold"

    .line 185
    .line 186
    sget-object v8, Lxh/r;->a:Lxh/r;

    .line 187
    .line 188
    invoke-static {v8, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    new-instance v2, Lxh/j;

    .line 192
    .line 193
    invoke-direct {v2, v7, v8, v9, v10}, Lxh/j;-><init>(Loi/l;Loi/a;LI/l;Loi/l;)V

    .line 194
    .line 195
    .line 196
    new-instance v15, LL0/u;

    .line 197
    .line 198
    sget-object v5, Lxh/i;->a:Lxh/i;

    .line 199
    .line 200
    invoke-direct {v15, v5, v2}, LL0/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    new-instance v5, Lxh/c;

    .line 204
    .line 205
    invoke-direct/range {v5 .. v10}, Lxh/c;-><init>(Lcom/apple/android/music/ui/modal/u0;Loi/l;Loi/a;LI/l;Loi/l;)V

    .line 206
    .line 207
    .line 208
    const/4 v6, 0x4

    .line 209
    move-object v2, v3

    .line 210
    move-object v3, v5

    .line 211
    const/16 v5, 0x48

    .line 212
    .line 213
    move-object v7, v2

    .line 214
    move-object v2, v15

    .line 215
    invoke-static/range {v1 .. v6}, LL0/d;->c([Ljava/lang/Object;LL0/u;Loi/a;Lz0/n;II)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    check-cast v1, Lxh/o;

    .line 220
    .line 221
    invoke-interface {v4}, Lz0/n;->N()V

    .line 222
    .line 223
    .line 224
    iput-object v1, v13, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 225
    .line 226
    const-string v2, "draggableState"

    .line 227
    .line 228
    if-eqz v1, :cond_9

    .line 229
    .line 230
    invoke-virtual {v1}, Lxh/o;->e()Lxh/Y;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    new-instance v3, Lxh/V;

    .line 235
    .line 236
    invoke-direct {v3, v13, v14, v11}, Lxh/V;-><init>(Lkotlin/jvm/internal/F;Lz0/q0;Lkotlin/coroutines/Continuation;)V

    .line 237
    .line 238
    .line 239
    invoke-static {v1, v3, v4}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 240
    .line 241
    .line 242
    iget-object v1, v13, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 243
    .line 244
    if-eqz v1, :cond_8

    .line 245
    .line 246
    check-cast v1, Lxh/o;

    .line 247
    .line 248
    const v2, 0x731b9004

    .line 249
    .line 250
    .line 251
    invoke-interface {v4, v2}, Lz0/n;->z(I)V

    .line 252
    .line 253
    .line 254
    sget-object v2, Lp1/o0;->h:Lz0/E1;

    .line 255
    .line 256
    invoke-interface {v4, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    check-cast v2, LO1/c;

    .line 261
    .line 262
    const v3, 0x44faf204

    .line 263
    .line 264
    .line 265
    invoke-interface {v4, v3}, Lz0/n;->z(I)V

    .line 266
    .line 267
    .line 268
    invoke-interface {v4, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v3

    .line 272
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v5

    .line 276
    if-nez v3, :cond_5

    .line 277
    .line 278
    if-ne v5, v7, :cond_6

    .line 279
    .line 280
    :cond_5
    new-instance v5, Lxh/Q;

    .line 281
    .line 282
    invoke-direct {v5, v1, v0, v2}, Lxh/Q;-><init>(Lxh/o;Loi/l;LO1/c;)V

    .line 283
    .line 284
    .line 285
    invoke-interface {v4, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    :cond_6
    invoke-interface {v4}, Lz0/n;->N()V

    .line 289
    .line 290
    .line 291
    check-cast v5, Lxh/Q;

    .line 292
    .line 293
    invoke-interface {v4}, Lz0/n;->N()V

    .line 294
    .line 295
    .line 296
    iput-object v5, v12, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 297
    .line 298
    if-eqz v5, :cond_7

    .line 299
    .line 300
    invoke-interface {v4}, Lz0/n;->N()V

    .line 301
    .line 302
    .line 303
    return-object v5

    .line 304
    :cond_7
    const-string v0, "state"

    .line 305
    .line 306
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    throw v11

    .line 310
    :cond_8
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    throw v11

    .line 314
    :cond_9
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    throw v11
.end method

.method public static final l(LEi/g0;)Luj/z;
    .locals 5

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LEi/k;->d()LEi/k;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "getContainingDeclaration(...)"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    instance-of v1, v0, LEi/i;

    .line 16
    .line 17
    const-string v2, "getUpperBounds(...)"

    .line 18
    .line 19
    const-string v3, "getTypeConstructor(...)"

    .line 20
    .line 21
    const/16 v4, 0xa

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    check-cast v0, LEi/i;

    .line 26
    .line 27
    invoke-interface {v0}, LEi/h;->i()Luj/Y;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0}, Luj/Y;->getParameters()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const-string v1, "getParameters(...)"

    .line 36
    .line 37
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    check-cast v0, Ljava/lang/Iterable;

    .line 41
    .line 42
    new-instance v1, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-static {v0, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_0

    .line 60
    .line 61
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    check-cast v4, LEi/g0;

    .line 66
    .line 67
    invoke-interface {v4}, LEi/g0;->i()Luj/Y;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    invoke-interface {p0}, LEi/g0;->getUpperBounds()Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-static {p0}, Lkj/d;->e(LEi/k;)LBi/m;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-static {v1, v0, p0}, LO2/j;->d(Ljava/util/ArrayList;Ljava/util/List;LBi/m;)Luj/z;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    :cond_1
    instance-of v1, v0, LEi/v;

    .line 95
    .line 96
    if-eqz v1, :cond_3

    .line 97
    .line 98
    check-cast v0, LEi/v;

    .line 99
    .line 100
    invoke-interface {v0}, LEi/a;->getTypeParameters()Ljava/util/List;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    const-string v1, "getTypeParameters(...)"

    .line 105
    .line 106
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    check-cast v0, Ljava/lang/Iterable;

    .line 110
    .line 111
    new-instance v1, Ljava/util/ArrayList;

    .line 112
    .line 113
    invoke-static {v0, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 118
    .line 119
    .line 120
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    if-eqz v4, :cond_2

    .line 129
    .line 130
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    check-cast v4, LEi/g0;

    .line 135
    .line 136
    invoke-interface {v4}, LEi/g0;->i()Luj/Y;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_2
    invoke-interface {p0}, LEi/g0;->getUpperBounds()Ljava/util/List;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-static {p0}, Lkj/d;->e(LEi/k;)LBi/m;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-static {v1, v0, p0}, LO2/j;->d(Ljava/util/ArrayList;Ljava/util/List;LBi/m;)Luj/z;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    return-object p0

    .line 163
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 164
    .line 165
    const-string v0, "Unsupported descriptor type to build star projection type based on type parameters of it"

    .line 166
    .line 167
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw p0
.end method

.method public static synthetic m(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Lcom/google/android/gms/internal/play_billing/m3;Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    .line 1
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_1
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eq v0, p2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eq v0, p2, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x0

    .line 22
    return p0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/android/gms/internal/measurement/a5;->b:Lcom/google/android/gms/internal/measurement/a5;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/a5;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/android/gms/internal/measurement/d5;

    .line 8
    .line 9
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/d5;->a()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
