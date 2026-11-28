.class public final La1/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements La1/k;
.implements La1/f;
.implements La1/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La1/a$a;
    }
.end annotation


# instance fields
.field public c:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "La1/a$a;",
            "La1/e;",
            ">;"
        }
    .end annotation
.end field

.field public d:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "La1/a$a;",
            "La1/h;",
            ">;"
        }
    .end annotation
.end field

.field public e:La1/a$a;


# virtual methods
.method public final a(LV0/f0;La1/j;)La1/g;
    .locals 1

    .line 1
    new-instance v0, La1/g;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0}, La1/g;-><init>(LV0/f0;La1/j;La1/i;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final b(LV0/f0;JLO1/n;LX0/e;La1/j;)La1/h;
    .locals 8

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, La1/a;->e:La1/a$a;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v1, La1/a$a;

    .line 7
    .line 8
    sget-object v2, LV0/a0;->a:LV0/a0$a;

    .line 9
    .line 10
    sget-object v5, LO1/n;->Ltr:LO1/n;

    .line 11
    .line 12
    const/4 v7, 0x0

    .line 13
    const-wide/16 v3, 0x0

    .line 14
    .line 15
    const/high16 v6, 0x3f800000    # 1.0f

    .line 16
    .line 17
    invoke-direct/range {v1 .. v7}, La1/a$a;-><init>(LV0/f0;JLO1/n;FLa1/j;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, La1/a;->e:La1/a$a;

    .line 21
    .line 22
    move-object v0, v1

    .line 23
    :cond_0
    iput-object p1, v0, La1/a$a;->a:LV0/f0;

    .line 24
    .line 25
    iput-wide p2, v0, La1/a$a;->b:J

    .line 26
    .line 27
    iput-object p4, v0, La1/a$a;->c:LO1/n;

    .line 28
    .line 29
    invoke-interface {p5}, LO1/c;->getDensity()F

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    iput v1, v0, La1/a$a;->d:F

    .line 34
    .line 35
    iput-object p6, v0, La1/a$a;->e:La1/j;

    .line 36
    .line 37
    iget-object v1, p0, La1/a;->d:LF/K;

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    if-nez v1, :cond_1

    .line 41
    .line 42
    new-instance v1, LF/K;

    .line 43
    .line 44
    invoke-direct {v1, v2}, LF/K;-><init>(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iput-object v1, p0, La1/a;->d:LF/K;

    .line 48
    .line 49
    :cond_1
    invoke-virtual {v1, v0}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, La1/h;

    .line 54
    .line 55
    if-nez v1, :cond_3

    .line 56
    .line 57
    invoke-interface {p1, p2, p3, p4, p5}, LV0/f0;->a(JLO1/n;LO1/c;)LV0/U;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    new-instance v1, La1/h;

    .line 62
    .line 63
    invoke-direct {v1, p6, p1}, La1/h;-><init>(La1/j;LV0/U;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, La1/a;->d:LF/K;

    .line 67
    .line 68
    if-nez p1, :cond_2

    .line 69
    .line 70
    new-instance p1, LF/K;

    .line 71
    .line 72
    invoke-direct {p1, v2}, LF/K;-><init>(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iput-object p1, p0, La1/a;->d:LF/K;

    .line 76
    .line 77
    :cond_2
    invoke-static {v0}, La1/a$a;->a(La1/a$a;)La1/a$a;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-virtual {p1, p2, v1}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :catchall_0
    move-exception v0

    .line 86
    move-object p1, v0

    .line 87
    goto :goto_1

    .line 88
    :cond_3
    :goto_0
    monitor-exit p0

    .line 89
    return-object v1

    .line 90
    :goto_1
    monitor-exit p0

    .line 91
    throw p1
.end method

.method public final c(LV0/f0;La1/j;)La1/d;
    .locals 1

    .line 1
    new-instance v0, La1/d;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0}, La1/d;-><init>(LV0/f0;La1/j;La1/f;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final d(LV0/f0;JLO1/n;LX0/e;La1/j;)La1/e;
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p6

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    iget-object v2, v1, La1/a;->e:La1/a$a;

    .line 7
    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    new-instance v3, La1/a$a;

    .line 11
    .line 12
    sget-object v4, LV0/a0;->a:LV0/a0$a;

    .line 13
    .line 14
    sget-object v7, LO1/n;->Ltr:LO1/n;

    .line 15
    .line 16
    const/4 v9, 0x0

    .line 17
    const-wide/16 v5, 0x0

    .line 18
    .line 19
    const/high16 v8, 0x3f800000    # 1.0f

    .line 20
    .line 21
    invoke-direct/range {v3 .. v9}, La1/a$a;-><init>(LV0/f0;JLO1/n;FLa1/j;)V

    .line 22
    .line 23
    .line 24
    iput-object v3, v1, La1/a;->e:La1/a$a;

    .line 25
    .line 26
    move-object v2, v3

    .line 27
    :cond_0
    move-object/from16 v3, p1

    .line 28
    .line 29
    iput-object v3, v2, La1/a$a;->a:LV0/f0;

    .line 30
    .line 31
    move-wide/from16 v4, p2

    .line 32
    .line 33
    iput-wide v4, v2, La1/a$a;->b:J

    .line 34
    .line 35
    move-object/from16 v6, p4

    .line 36
    .line 37
    iput-object v6, v2, La1/a$a;->c:LO1/n;

    .line 38
    .line 39
    invoke-interface/range {p5 .. p5}, LO1/c;->getDensity()F

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    iput v7, v2, La1/a$a;->d:F

    .line 44
    .line 45
    new-instance v8, La1/j;

    .line 46
    .line 47
    iget v7, v0, La1/j;->d:I

    .line 48
    .line 49
    iget v9, v0, La1/j;->a:F

    .line 50
    .line 51
    iget v10, v0, La1/j;->b:F

    .line 52
    .line 53
    iget-wide v13, v0, La1/j;->e:J

    .line 54
    .line 55
    iget v15, v0, La1/j;->f:F

    .line 56
    .line 57
    const-wide/16 v11, 0x0

    .line 58
    .line 59
    move/from16 v16, v7

    .line 60
    .line 61
    invoke-direct/range {v8 .. v16}, La1/j;-><init>(FFJJFI)V

    .line 62
    .line 63
    .line 64
    iput-object v8, v2, La1/a$a;->e:La1/j;

    .line 65
    .line 66
    iget-object v7, v1, La1/a;->c:LF/K;

    .line 67
    .line 68
    const/4 v8, 0x0

    .line 69
    if-nez v7, :cond_1

    .line 70
    .line 71
    new-instance v7, LF/K;

    .line 72
    .line 73
    invoke-direct {v7, v8}, LF/K;-><init>(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iput-object v7, v1, La1/a;->c:LF/K;

    .line 77
    .line 78
    :cond_1
    invoke-virtual {v7, v2}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    check-cast v7, La1/e;

    .line 83
    .line 84
    if-nez v7, :cond_3

    .line 85
    .line 86
    invoke-interface/range {p1 .. p5}, LV0/f0;->a(JLO1/n;LO1/c;)LV0/U;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    new-instance v7, La1/e;

    .line 91
    .line 92
    invoke-direct {v7, v0, v3}, La1/e;-><init>(La1/j;LV0/U;)V

    .line 93
    .line 94
    .line 95
    iget-object v0, v1, La1/a;->c:LF/K;

    .line 96
    .line 97
    if-nez v0, :cond_2

    .line 98
    .line 99
    new-instance v0, LF/K;

    .line 100
    .line 101
    invoke-direct {v0, v8}, LF/K;-><init>(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    iput-object v0, v1, La1/a;->c:LF/K;

    .line 105
    .line 106
    :cond_2
    invoke-static {v2}, La1/a$a;->a(La1/a$a;)La1/a$a;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-virtual {v0, v2, v7}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :catchall_0
    move-exception v0

    .line 115
    goto :goto_1

    .line 116
    :cond_3
    :goto_0
    monitor-exit p0

    .line 117
    return-object v7

    .line 118
    :goto_1
    monitor-exit p0

    .line 119
    throw v0
.end method
