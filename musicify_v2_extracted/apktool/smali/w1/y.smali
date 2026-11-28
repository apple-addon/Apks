.class public final Lw1/y;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LO0/i$c;

.field public final b:Z

.field public final c:Lo1/E;

.field public final d:Lw1/q;

.field public e:Z

.field public f:Lw1/y;

.field public final g:I


# direct methods
.method public constructor <init>(LO0/i$c;ZLo1/E;Lw1/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw1/y;->a:LO0/i$c;

    .line 5
    .line 6
    iput-boolean p2, p0, Lw1/y;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lw1/y;->c:Lo1/E;

    .line 9
    .line 10
    iput-object p4, p0, Lw1/y;->d:Lw1/q;

    .line 11
    .line 12
    iget p1, p3, Lo1/E;->b:I

    .line 13
    .line 14
    iput p1, p0, Lw1/y;->g:I

    .line 15
    .line 16
    return-void
.end method

.method public static synthetic j(ILw1/y;)Ljava/util/List;
    .locals 3

    .line 1
    and-int/lit8 v0, p0, 0x1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p1, Lw1/y;->b:Z

    .line 8
    .line 9
    xor-int/2addr v0, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    and-int/lit8 p0, p0, 0x2

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    move v1, v2

    .line 18
    :goto_1
    invoke-virtual {p1, v0, v1}, Lw1/y;->i(ZZ)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method


# virtual methods
.method public final a(Lo1/d0;)LU0/d;
    .locals 10

    .line 1
    invoke-virtual {p0}, Lw1/y;->l()Lw1/y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    sget-object p0, LU0/d;->e:LU0/d;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object v0, p0, Lw1/y;->c:Lo1/E;

    .line 11
    .line 12
    iget-object v0, v0, Lo1/E;->i0:Lo1/b0;

    .line 13
    .line 14
    iget-object v0, v0, Lo1/b0;->f:LO0/i$c;

    .line 15
    .line 16
    iget v1, v0, LO0/i$c;->d:I

    .line 17
    .line 18
    const/16 v2, 0x8

    .line 19
    .line 20
    and-int/2addr v1, v2

    .line 21
    const/4 v3, 0x1

    .line 22
    const/4 v4, 0x0

    .line 23
    if-eqz v1, :cond_9

    .line 24
    .line 25
    :goto_0
    if-eqz v0, :cond_9

    .line 26
    .line 27
    iget v1, v0, LO0/i$c;->c:I

    .line 28
    .line 29
    and-int/2addr v1, v2

    .line 30
    if-eqz v1, :cond_8

    .line 31
    .line 32
    move-object v1, v0

    .line 33
    move-object v5, v4

    .line 34
    :goto_1
    if-eqz v1, :cond_8

    .line 35
    .line 36
    instance-of v6, v1, Lo1/G0;

    .line 37
    .line 38
    if-eqz v6, :cond_1

    .line 39
    .line 40
    move-object v6, v1

    .line 41
    check-cast v6, Lo1/G0;

    .line 42
    .line 43
    invoke-interface {v6}, Lo1/G0;->w()Z

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    if-eqz v6, :cond_7

    .line 48
    .line 49
    goto :goto_4

    .line 50
    :cond_1
    iget v6, v1, LO0/i$c;->c:I

    .line 51
    .line 52
    and-int/2addr v6, v2

    .line 53
    if-eqz v6, :cond_7

    .line 54
    .line 55
    instance-of v6, v1, Lo1/m;

    .line 56
    .line 57
    if-eqz v6, :cond_7

    .line 58
    .line 59
    move-object v6, v1

    .line 60
    check-cast v6, Lo1/m;

    .line 61
    .line 62
    iget-object v6, v6, Lo1/m;->M:LO0/i$c;

    .line 63
    .line 64
    const/4 v7, 0x0

    .line 65
    move v8, v7

    .line 66
    :goto_2
    if-eqz v6, :cond_6

    .line 67
    .line 68
    iget v9, v6, LO0/i$c;->c:I

    .line 69
    .line 70
    and-int/2addr v9, v2

    .line 71
    if-eqz v9, :cond_5

    .line 72
    .line 73
    add-int/lit8 v8, v8, 0x1

    .line 74
    .line 75
    if-ne v8, v3, :cond_2

    .line 76
    .line 77
    move-object v1, v6

    .line 78
    goto :goto_3

    .line 79
    :cond_2
    if-nez v5, :cond_3

    .line 80
    .line 81
    new-instance v5, LB0/c;

    .line 82
    .line 83
    const/16 v9, 0x10

    .line 84
    .line 85
    new-array v9, v9, [LO0/i$c;

    .line 86
    .line 87
    invoke-direct {v5, v7, v9}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :cond_3
    if-eqz v1, :cond_4

    .line 91
    .line 92
    invoke-virtual {v5, v1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    move-object v1, v4

    .line 96
    :cond_4
    invoke-virtual {v5, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_5
    :goto_3
    iget-object v6, v6, LO0/i$c;->f:LO0/i$c;

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_6
    if-ne v8, v3, :cond_7

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_7
    invoke-static {v5}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    goto :goto_1

    .line 110
    :cond_8
    iget v1, v0, LO0/i$c;->d:I

    .line 111
    .line 112
    and-int/2addr v1, v2

    .line 113
    if-eqz v1, :cond_9

    .line 114
    .line 115
    iget-object v0, v0, LO0/i$c;->f:LO0/i$c;

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_9
    move-object v1, v4

    .line 119
    :goto_4
    check-cast v1, Lo1/G0;

    .line 120
    .line 121
    if-eqz v1, :cond_a

    .line 122
    .line 123
    invoke-static {v1, v2}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    :cond_a
    if-nez v4, :cond_b

    .line 128
    .line 129
    invoke-virtual {p0, p1}, Lw1/y;->a(Lo1/d0;)LU0/d;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    return-object p0

    .line 134
    :cond_b
    invoke-virtual {v4, p1, v3}, Lo1/d0;->N(Lm1/A;Z)LU0/d;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    return-object p0
.end method

.method public final b(Lw1/l;Loi/l;)Lw1/y;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw1/l;",
            "Loi/l<",
            "-",
            "Lw1/L;",
            "Lkotlin/Unit;",
            ">;)",
            "Lw1/y;"
        }
    .end annotation

    .line 1
    new-instance v0, Lw1/q;

    .line 2
    .line 3
    invoke-direct {v0}, Lw1/q;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, Lw1/q;->c:Z

    .line 8
    .line 9
    iput-boolean v1, v0, Lw1/q;->d:Z

    .line 10
    .line 11
    invoke-interface {p2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    new-instance v2, Lw1/y;

    .line 15
    .line 16
    new-instance v3, Lw1/y$a;

    .line 17
    .line 18
    invoke-direct {v3, p2}, Lw1/y$a;-><init>(Loi/l;)V

    .line 19
    .line 20
    .line 21
    new-instance p2, Lo1/E;

    .line 22
    .line 23
    iget v4, p0, Lw1/y;->g:I

    .line 24
    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    const p1, 0x3b9aca00

    .line 28
    .line 29
    .line 30
    :goto_0
    add-int/2addr v4, p1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    const p1, 0x77359400

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :goto_1
    const/4 p1, 0x1

    .line 37
    invoke-direct {p2, p1, v4}, Lo1/E;-><init>(ZI)V

    .line 38
    .line 39
    .line 40
    invoke-direct {v2, v3, v1, p2, v0}, Lw1/y;-><init>(LO0/i$c;ZLo1/E;Lw1/q;)V

    .line 41
    .line 42
    .line 43
    iput-boolean p1, v2, Lw1/y;->e:Z

    .line 44
    .line 45
    iput-object p0, v2, Lw1/y;->f:Lw1/y;

    .line 46
    .line 47
    return-object v2
.end method

.method public final c(Lo1/E;Ljava/util/ArrayList;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Lo1/E;->J()LB0/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p1, LB0/c;->a:[Ljava/lang/Object;

    .line 6
    .line 7
    iget p1, p1, LB0/c;->c:I

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, p1, :cond_2

    .line 11
    .line 12
    aget-object v2, v0, v1

    .line 13
    .line 14
    check-cast v2, Lo1/E;

    .line 15
    .line 16
    invoke-virtual {v2}, Lo1/E;->b()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    iget-boolean v3, v2, Lo1/E;->t0:Z

    .line 23
    .line 24
    if-nez v3, :cond_1

    .line 25
    .line 26
    iget-object v3, v2, Lo1/E;->i0:Lo1/b0;

    .line 27
    .line 28
    const/16 v4, 0x8

    .line 29
    .line 30
    invoke-virtual {v3, v4}, Lo1/b0;->d(I)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    iget-boolean v3, p0, Lw1/y;->b:Z

    .line 37
    .line 38
    invoke-static {v2, v3}, Lw1/z;->a(Lo1/E;Z)Lw1/y;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    invoke-virtual {p0, v2, p2}, Lw1/y;->c(Lo1/E;Ljava/util/ArrayList;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    return-void
.end method

.method public final d()Lo1/d0;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw1/y;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lw1/y;->l()Lw1/y;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lw1/y;->d()Lo1/d0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0

    .line 18
    :cond_1
    invoke-virtual {p0}, Lw1/y;->f()Lo1/G0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    const/16 p0, 0x8

    .line 25
    .line 26
    invoke-static {v0, p0}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_2
    iget-object p0, p0, Lw1/y;->c:Lo1/E;

    .line 32
    .line 33
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 34
    .line 35
    iget-object p0, p0, Lo1/b0;->c:Lo1/v;

    .line 36
    .line 37
    return-object p0
.end method

.method public final e(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, p1, v1}, Lw1/y;->q(Ljava/util/ArrayList;Z)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    :goto_0
    if-ge v0, p0, :cond_2

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lw1/y;

    .line 20
    .line 21
    invoke-virtual {v1}, Lw1/y;->n()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    iget-object v2, v1, Lw1/y;->d:Lw1/q;

    .line 32
    .line 33
    iget-boolean v2, v2, Lw1/q;->d:Z

    .line 34
    .line 35
    if-nez v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {v1, p1, p2}, Lw1/y;->e(Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    return-void
.end method

.method public final f()Lo1/G0;
    .locals 10

    .line 1
    iget-object v0, p0, Lw1/y;->d:Lw1/q;

    .line 2
    .line 3
    iget-boolean v0, v0, Lw1/q;->c:Z

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const/16 v2, 0x10

    .line 7
    .line 8
    iget-object p0, p0, Lw1/y;->c:Lo1/E;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    if-eqz v0, :cond_a

    .line 13
    .line 14
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 15
    .line 16
    iget-object p0, p0, Lo1/b0;->f:LO0/i$c;

    .line 17
    .line 18
    iget v0, p0, LO0/i$c;->d:I

    .line 19
    .line 20
    and-int/lit8 v0, v0, 0x8

    .line 21
    .line 22
    if-eqz v0, :cond_13

    .line 23
    .line 24
    move-object v0, v4

    .line 25
    :goto_0
    if-eqz p0, :cond_9

    .line 26
    .line 27
    iget v5, p0, LO0/i$c;->c:I

    .line 28
    .line 29
    and-int/lit8 v5, v5, 0x8

    .line 30
    .line 31
    if-eqz v5, :cond_8

    .line 32
    .line 33
    move-object v5, p0

    .line 34
    move-object v6, v4

    .line 35
    :goto_1
    if-eqz v5, :cond_8

    .line 36
    .line 37
    instance-of v7, v5, Lo1/G0;

    .line 38
    .line 39
    if-eqz v7, :cond_1

    .line 40
    .line 41
    check-cast v5, Lo1/G0;

    .line 42
    .line 43
    invoke-interface {v5}, Lo1/G0;->w()Z

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-eqz v7, :cond_7

    .line 48
    .line 49
    invoke-interface {v5}, Lo1/G0;->X1()Z

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    if-eqz v7, :cond_0

    .line 54
    .line 55
    return-object v5

    .line 56
    :cond_0
    if-nez v0, :cond_7

    .line 57
    .line 58
    move-object v0, v5

    .line 59
    goto :goto_4

    .line 60
    :cond_1
    iget v7, v5, LO0/i$c;->c:I

    .line 61
    .line 62
    and-int/lit8 v7, v7, 0x8

    .line 63
    .line 64
    if-eqz v7, :cond_7

    .line 65
    .line 66
    instance-of v7, v5, Lo1/m;

    .line 67
    .line 68
    if-eqz v7, :cond_7

    .line 69
    .line 70
    move-object v7, v5

    .line 71
    check-cast v7, Lo1/m;

    .line 72
    .line 73
    iget-object v7, v7, Lo1/m;->M:LO0/i$c;

    .line 74
    .line 75
    move v8, v3

    .line 76
    :goto_2
    if-eqz v7, :cond_6

    .line 77
    .line 78
    iget v9, v7, LO0/i$c;->c:I

    .line 79
    .line 80
    and-int/lit8 v9, v9, 0x8

    .line 81
    .line 82
    if-eqz v9, :cond_5

    .line 83
    .line 84
    add-int/lit8 v8, v8, 0x1

    .line 85
    .line 86
    if-ne v8, v1, :cond_2

    .line 87
    .line 88
    move-object v5, v7

    .line 89
    goto :goto_3

    .line 90
    :cond_2
    if-nez v6, :cond_3

    .line 91
    .line 92
    new-instance v6, LB0/c;

    .line 93
    .line 94
    new-array v9, v2, [LO0/i$c;

    .line 95
    .line 96
    invoke-direct {v6, v3, v9}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_3
    if-eqz v5, :cond_4

    .line 100
    .line 101
    invoke-virtual {v6, v5}, LB0/c;->e(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    move-object v5, v4

    .line 105
    :cond_4
    invoke-virtual {v6, v7}, LB0/c;->e(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_5
    :goto_3
    iget-object v7, v7, LO0/i$c;->f:LO0/i$c;

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_6
    if-ne v8, v1, :cond_7

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_7
    :goto_4
    invoke-static {v6}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    goto :goto_1

    .line 119
    :cond_8
    iget v5, p0, LO0/i$c;->d:I

    .line 120
    .line 121
    and-int/lit8 v5, v5, 0x8

    .line 122
    .line 123
    if-eqz v5, :cond_9

    .line 124
    .line 125
    iget-object p0, p0, LO0/i$c;->f:LO0/i$c;

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_9
    :goto_5
    move-object v4, v0

    .line 129
    goto/16 :goto_a

    .line 130
    .line 131
    :cond_a
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 132
    .line 133
    iget-object p0, p0, Lo1/b0;->f:LO0/i$c;

    .line 134
    .line 135
    iget v0, p0, LO0/i$c;->d:I

    .line 136
    .line 137
    and-int/lit8 v0, v0, 0x8

    .line 138
    .line 139
    if-eqz v0, :cond_13

    .line 140
    .line 141
    :goto_6
    if-eqz p0, :cond_13

    .line 142
    .line 143
    iget v0, p0, LO0/i$c;->c:I

    .line 144
    .line 145
    and-int/lit8 v0, v0, 0x8

    .line 146
    .line 147
    if-eqz v0, :cond_12

    .line 148
    .line 149
    move-object v0, p0

    .line 150
    move-object v5, v4

    .line 151
    :goto_7
    if-eqz v0, :cond_12

    .line 152
    .line 153
    instance-of v6, v0, Lo1/G0;

    .line 154
    .line 155
    if-eqz v6, :cond_b

    .line 156
    .line 157
    move-object v6, v0

    .line 158
    check-cast v6, Lo1/G0;

    .line 159
    .line 160
    invoke-interface {v6}, Lo1/G0;->w()Z

    .line 161
    .line 162
    .line 163
    move-result v6

    .line 164
    if-eqz v6, :cond_11

    .line 165
    .line 166
    goto :goto_5

    .line 167
    :cond_b
    iget v6, v0, LO0/i$c;->c:I

    .line 168
    .line 169
    and-int/lit8 v6, v6, 0x8

    .line 170
    .line 171
    if-eqz v6, :cond_11

    .line 172
    .line 173
    instance-of v6, v0, Lo1/m;

    .line 174
    .line 175
    if-eqz v6, :cond_11

    .line 176
    .line 177
    move-object v6, v0

    .line 178
    check-cast v6, Lo1/m;

    .line 179
    .line 180
    iget-object v6, v6, Lo1/m;->M:LO0/i$c;

    .line 181
    .line 182
    move v7, v3

    .line 183
    :goto_8
    if-eqz v6, :cond_10

    .line 184
    .line 185
    iget v8, v6, LO0/i$c;->c:I

    .line 186
    .line 187
    and-int/lit8 v8, v8, 0x8

    .line 188
    .line 189
    if-eqz v8, :cond_f

    .line 190
    .line 191
    add-int/lit8 v7, v7, 0x1

    .line 192
    .line 193
    if-ne v7, v1, :cond_c

    .line 194
    .line 195
    move-object v0, v6

    .line 196
    goto :goto_9

    .line 197
    :cond_c
    if-nez v5, :cond_d

    .line 198
    .line 199
    new-instance v5, LB0/c;

    .line 200
    .line 201
    new-array v8, v2, [LO0/i$c;

    .line 202
    .line 203
    invoke-direct {v5, v3, v8}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    :cond_d
    if-eqz v0, :cond_e

    .line 207
    .line 208
    invoke-virtual {v5, v0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    move-object v0, v4

    .line 212
    :cond_e
    invoke-virtual {v5, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    :cond_f
    :goto_9
    iget-object v6, v6, LO0/i$c;->f:LO0/i$c;

    .line 216
    .line 217
    goto :goto_8

    .line 218
    :cond_10
    if-ne v7, v1, :cond_11

    .line 219
    .line 220
    goto :goto_7

    .line 221
    :cond_11
    invoke-static {v5}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    goto :goto_7

    .line 226
    :cond_12
    iget v0, p0, LO0/i$c;->d:I

    .line 227
    .line 228
    and-int/lit8 v0, v0, 0x8

    .line 229
    .line 230
    if-eqz v0, :cond_13

    .line 231
    .line 232
    iget-object p0, p0, LO0/i$c;->f:LO0/i$c;

    .line 233
    .line 234
    goto :goto_6

    .line 235
    :cond_13
    :goto_a
    check-cast v4, Lo1/G0;

    .line 236
    .line 237
    return-object v4
.end method

.method public final g()LU0/d;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lw1/y;->d()Lo1/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    :goto_0
    if-eqz p0, :cond_1

    .line 18
    .line 19
    invoke-static {p0}, LGj/a;->m(Lm1/A;)Lm1/A;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-interface {v0, p0, v1}, Lm1/A;->N(Lm1/A;Z)LU0/d;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    sget-object p0, LU0/d;->e:LU0/d;

    .line 30
    .line 31
    return-object p0
.end method

.method public final h()LU0/d;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw1/y;->d()Lo1/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    :goto_0
    if-eqz p0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-static {p0, v0}, LGj/a;->g(Lm1/A;Z)LU0/d;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_1
    sget-object p0, LU0/d;->e:LU0/d;

    .line 26
    .line 27
    return-object p0
.end method

.method public final i(ZZ)Ljava/util/List;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lw1/y;->d:Lw1/q;

    .line 4
    .line 5
    iget-boolean p1, p1, Lw1/q;->d:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lw1/y;->n()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    new-instance p2, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1, p2}, Lw1/y;->e(Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 29
    .line 30
    .line 31
    return-object p2

    .line 32
    :cond_1
    invoke-virtual {p0, p1, p2}, Lw1/y;->q(Ljava/util/ArrayList;Z)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public final k()Lw1/q;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lw1/y;->n()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lw1/y;->d:Lw1/q;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Lw1/q;->f()Lw1/q;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v1, v0}, Lw1/y;->p(Ljava/util/ArrayList;Lw1/q;)V

    .line 19
    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    return-object v1
.end method

.method public final l()Lw1/y;
    .locals 5

    .line 1
    iget-object v0, p0, Lw1/y;->f:Lw1/y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lw1/y;->c:Lo1/E;

    .line 7
    .line 8
    iget-boolean p0, p0, Lw1/y;->b:Z

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz p0, :cond_2

    .line 12
    .line 13
    invoke-virtual {v0}, Lo1/E;->H()Lo1/E;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    :goto_0
    if-eqz v2, :cond_2

    .line 18
    .line 19
    invoke-virtual {v2}, Lo1/E;->u()Lw1/q;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    iget-boolean v3, v3, Lw1/q;->c:Z

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    if-ne v3, v4, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-virtual {v2}, Lo1/E;->H()Lo1/E;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    move-object v2, v1

    .line 37
    :goto_1
    if-nez v2, :cond_5

    .line 38
    .line 39
    invoke-virtual {v0}, Lo1/E;->H()Lo1/E;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :goto_2
    if-eqz v0, :cond_4

    .line 44
    .line 45
    iget-object v2, v0, Lo1/E;->i0:Lo1/b0;

    .line 46
    .line 47
    const/16 v3, 0x8

    .line 48
    .line 49
    invoke-virtual {v2, v3}, Lo1/b0;->d(I)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_3

    .line 54
    .line 55
    move-object v2, v0

    .line 56
    goto :goto_3

    .line 57
    :cond_3
    invoke-virtual {v0}, Lo1/E;->H()Lo1/E;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    goto :goto_2

    .line 62
    :cond_4
    move-object v2, v1

    .line 63
    :cond_5
    :goto_3
    if-nez v2, :cond_6

    .line 64
    .line 65
    return-object v1

    .line 66
    :cond_6
    invoke-static {v2, p0}, Lw1/z;->a(Lo1/E;Z)Lw1/y;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0
.end method

.method public final m()Lw1/q;
    .locals 0

    .line 1
    iget-object p0, p0, Lw1/y;->d:Lw1/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public final n()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw1/y;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lw1/y;->d:Lw1/q;

    .line 6
    .line 7
    iget-boolean p0, p0, Lw1/q;->c:Z

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final o()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lw1/y;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    const/4 v0, 0x4

    .line 6
    invoke-static {v0, p0}, Lw1/y;->j(ILw1/y;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    iget-object p0, p0, Lw1/y;->c:Lo1/E;

    .line 17
    .line 18
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :goto_0
    const/4 v0, 0x1

    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lo1/E;->u()Lw1/q;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    iget-boolean v1, v1, Lw1/q;->c:Z

    .line 32
    .line 33
    if-ne v1, v0, :cond_0

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 p0, 0x0

    .line 42
    :goto_1
    if-nez p0, :cond_2

    .line 43
    .line 44
    return v0

    .line 45
    :cond_2
    const/4 p0, 0x0

    .line 46
    return p0
.end method

.method public final p(Ljava/util/ArrayList;Lw1/q;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lw1/y;->d:Lw1/q;

    .line 2
    .line 3
    iget-boolean v0, v0, Lw1/q;->d:Z

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p0, p1, v1}, Lw1/y;->q(Ljava/util/ArrayList;Z)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    :goto_0
    if-ge v0, p0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lw1/y;

    .line 26
    .line 27
    invoke-virtual {v1}, Lw1/y;->n()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_0

    .line 32
    .line 33
    iget-object v2, v1, Lw1/y;->d:Lw1/q;

    .line 34
    .line 35
    invoke-virtual {p2, v2}, Lw1/q;->s(Lw1/q;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, p1, p2}, Lw1/y;->p(Ljava/util/ArrayList;Lw1/q;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    return-void
.end method

.method public final q(Ljava/util/ArrayList;Z)Ljava/util/List;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lw1/y;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    iget-object v0, p0, Lw1/y;->c:Lo1/E;

    .line 9
    .line 10
    invoke-virtual {p0, v0, p1}, Lw1/y;->c(Lo1/E;Ljava/util/ArrayList;)V

    .line 11
    .line 12
    .line 13
    if-eqz p2, :cond_3

    .line 14
    .line 15
    sget-object p2, Lw1/D;->y:Lw1/K;

    .line 16
    .line 17
    iget-object v0, p0, Lw1/y;->d:Lw1/q;

    .line 18
    .line 19
    invoke-static {v0, p2}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Lw1/l;

    .line 24
    .line 25
    if-eqz p2, :cond_1

    .line 26
    .line 27
    iget-boolean v1, v0, Lw1/q;->c:Z

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    new-instance v1, Lw1/w;

    .line 38
    .line 39
    invoke-direct {v1, p2}, Lw1/w;-><init>(Lw1/l;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, p2, v1}, Lw1/y;->b(Lw1/l;Loi/l;)Lw1/y;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    :cond_1
    sget-object p2, Lw1/D;->a:Lw1/K;

    .line 50
    .line 51
    iget-object v1, v0, Lw1/q;->a:LF/K;

    .line 52
    .line 53
    invoke-virtual {v1, p2}, LF/V;->b(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_3

    .line 58
    .line 59
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-nez v1, :cond_3

    .line 64
    .line 65
    iget-boolean v1, v0, Lw1/q;->c:Z

    .line 66
    .line 67
    if-eqz v1, :cond_3

    .line 68
    .line 69
    invoke-static {v0, p2}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    check-cast p2, Ljava/util/List;

    .line 74
    .line 75
    const/4 v0, 0x0

    .line 76
    if-eqz p2, :cond_2

    .line 77
    .line 78
    invoke-static {p2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    check-cast p2, Ljava/lang/String;

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    move-object p2, v0

    .line 86
    :goto_0
    if-eqz p2, :cond_3

    .line 87
    .line 88
    new-instance v1, Lw1/x;

    .line 89
    .line 90
    invoke-direct {v1, p2}, Lw1/x;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v0, v1}, Lw1/y;->b(Lw1/l;Loi/l;)Lw1/y;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    const/4 p2, 0x0

    .line 98
    invoke-virtual {p1, p2, p0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    :cond_3
    return-object p1
.end method
