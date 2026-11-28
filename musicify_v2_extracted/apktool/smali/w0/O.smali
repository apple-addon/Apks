.class public final Lw0/O;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(JJLz0/n;II)Lw0/N;
    .locals 20

    .line 1
    move-wide/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p4

    .line 4
    .line 5
    and-int/lit8 v3, p6, 0x2

    .line 6
    .line 7
    if-eqz v3, :cond_0

    .line 8
    .line 9
    invoke-static {v0, v1, v2}, Lw0/q0;->b(JLz0/n;)J

    .line 10
    .line 11
    .line 12
    move-result-wide v3

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-wide/from16 v3, p2

    .line 15
    .line 16
    :goto_0
    sget-wide v5, LV0/y;->i:J

    .line 17
    .line 18
    const v7, 0x3ec28f5c    # 0.38f

    .line 19
    .line 20
    .line 21
    invoke-static {v3, v4, v7}, LV0/y;->b(JF)J

    .line 22
    .line 23
    .line 24
    move-result-wide v7

    .line 25
    sget-object v9, Lw0/q0;->a:Lz0/E1;

    .line 26
    .line 27
    invoke-interface {v2, v9}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Lw0/o0;

    .line 32
    .line 33
    invoke-static {v2}, Lw0/O;->c(Lw0/o0;)Lw0/N;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    const-wide/16 v9, 0x10

    .line 38
    .line 39
    cmp-long v11, v0, v9

    .line 40
    .line 41
    if-eqz v11, :cond_1

    .line 42
    .line 43
    :goto_1
    move-wide v12, v0

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    iget-wide v0, v2, Lw0/N;->a:J

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :goto_2
    cmp-long v0, v3, v9

    .line 49
    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    :goto_3
    move-wide v14, v3

    .line 53
    goto :goto_4

    .line 54
    :cond_2
    iget-wide v3, v2, Lw0/N;->b:J

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :goto_4
    cmp-long v0, v5, v9

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    :goto_5
    move-wide/from16 v16, v5

    .line 62
    .line 63
    goto :goto_6

    .line 64
    :cond_3
    iget-wide v5, v2, Lw0/N;->c:J

    .line 65
    .line 66
    goto :goto_5

    .line 67
    :goto_6
    cmp-long v0, v7, v9

    .line 68
    .line 69
    if-eqz v0, :cond_4

    .line 70
    .line 71
    :goto_7
    move-wide/from16 v18, v7

    .line 72
    .line 73
    goto :goto_8

    .line 74
    :cond_4
    iget-wide v7, v2, Lw0/N;->d:J

    .line 75
    .line 76
    goto :goto_7

    .line 77
    :goto_8
    new-instance v11, Lw0/N;

    .line 78
    .line 79
    invoke-direct/range {v11 .. v19}, Lw0/N;-><init>(JJJJ)V

    .line 80
    .line 81
    .line 82
    return-object v11
.end method

.method public static b(FI)Lw0/P;
    .locals 7

    .line 1
    and-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    sget p0, Ly0/s;->b:F

    .line 6
    .line 7
    :cond_0
    move v1, p0

    .line 8
    sget v2, Ly0/s;->j:F

    .line 9
    .line 10
    sget v3, Ly0/s;->h:F

    .line 11
    .line 12
    sget v4, Ly0/s;->i:F

    .line 13
    .line 14
    sget v5, Ly0/s;->g:F

    .line 15
    .line 16
    sget v6, Ly0/s;->e:F

    .line 17
    .line 18
    new-instance v0, Lw0/P;

    .line 19
    .line 20
    invoke-direct/range {v0 .. v6}, Lw0/P;-><init>(FFFFFF)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public static c(Lw0/o0;)Lw0/N;
    .locals 10

    .line 1
    iget-object v0, p0, Lw0/o0;->a0:Lw0/N;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lw0/N;

    .line 6
    .line 7
    sget-object v0, Ly0/s;->a:Ly0/m;

    .line 8
    .line 9
    invoke-static {p0, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    invoke-static {p0, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v4

    .line 17
    invoke-static {p0, v4, v5}, Lw0/q0;->a(Lw0/o0;J)J

    .line 18
    .line 19
    .line 20
    move-result-wide v4

    .line 21
    sget-object v6, Ly0/s;->d:Ly0/m;

    .line 22
    .line 23
    invoke-static {p0, v6}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 24
    .line 25
    .line 26
    move-result-wide v6

    .line 27
    sget v8, Ly0/s;->f:F

    .line 28
    .line 29
    invoke-static {v6, v7, v8}, LV0/y;->b(JF)J

    .line 30
    .line 31
    .line 32
    move-result-wide v6

    .line 33
    invoke-static {p0, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 34
    .line 35
    .line 36
    move-result-wide v8

    .line 37
    invoke-static {v6, v7, v8, v9}, LF3/m;->A(JJ)J

    .line 38
    .line 39
    .line 40
    move-result-wide v6

    .line 41
    invoke-static {p0, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 42
    .line 43
    .line 44
    move-result-wide v8

    .line 45
    invoke-static {p0, v8, v9}, Lw0/q0;->a(Lw0/o0;J)J

    .line 46
    .line 47
    .line 48
    move-result-wide v8

    .line 49
    const v0, 0x3ec28f5c    # 0.38f

    .line 50
    .line 51
    .line 52
    invoke-static {v8, v9, v0}, LV0/y;->b(JF)J

    .line 53
    .line 54
    .line 55
    move-result-wide v8

    .line 56
    invoke-direct/range {v1 .. v9}, Lw0/N;-><init>(JJJJ)V

    .line 57
    .line 58
    .line 59
    iput-object v1, p0, Lw0/o0;->a0:Lw0/N;

    .line 60
    .line 61
    return-object v1

    .line 62
    :cond_0
    return-object v0
.end method
