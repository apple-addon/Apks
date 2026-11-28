.class public final LX3/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LX3/J;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX3/e$a;
    }
.end annotation


# instance fields
.field public final a:LX3/o;

.field public final b:LX3/p;

.field public final c:LX3/y;

.field public final d:Ljava/util/ArrayDeque;

.field public e:Landroid/view/Surface;

.field public f:Lz3/r;

.field public g:J

.field public h:LX3/J$a;

.field public i:Ljava/util/concurrent/Executor;

.field public j:LX3/n;


# direct methods
.method public constructor <init>(LX3/o;LX3/p;LC3/Q;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX3/e;->a:LX3/o;

    .line 5
    .line 6
    iput-object p2, p0, LX3/e;->b:LX3/p;

    .line 7
    .line 8
    iput-object p3, p1, LX3/o;->l:LC3/Q;

    .line 9
    .line 10
    new-instance p3, LX3/y;

    .line 11
    .line 12
    new-instance v0, LX3/e$a;

    .line 13
    .line 14
    invoke-direct {v0, p0}, LX3/e$a;-><init>(LX3/e;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p3, v0, p1, p2}, LX3/y;-><init>(LX3/e$a;LX3/o;LX3/p;)V

    .line 18
    .line 19
    .line 20
    iput-object p3, p0, LX3/e;->c:LX3/y;

    .line 21
    .line 22
    new-instance p1, Ljava/util/ArrayDeque;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, LX3/e;->d:Ljava/util/ArrayDeque;

    .line 28
    .line 29
    new-instance p1, Lz3/r$a;

    .line 30
    .line 31
    invoke-direct {p1}, Lz3/r$a;-><init>()V

    .line 32
    .line 33
    .line 34
    new-instance p2, Lz3/r;

    .line 35
    .line 36
    invoke-direct {p2, p1}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 37
    .line 38
    .line 39
    iput-object p2, p0, LX3/e;->f:Lz3/r;

    .line 40
    .line 41
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    iput-wide p1, p0, LX3/e;->g:J

    .line 47
    .line 48
    sget-object p1, LX3/J$a;->a:LX3/J$a$a;

    .line 49
    .line 50
    iput-object p1, p0, LX3/e;->h:LX3/J$a;

    .line 51
    .line 52
    new-instance p1, LX3/b;

    .line 53
    .line 54
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, LX3/e;->i:Ljava/util/concurrent/Executor;

    .line 58
    .line 59
    new-instance p1, LX3/c;

    .line 60
    .line 61
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, LX3/e;->j:LX3/n;

    .line 65
    .line 66
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final c()Landroid/view/Surface;
    .locals 0

    .line 1
    iget-object p0, p0, LX3/e;->e:Landroid/view/Surface;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final e(J)V
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final f()V
    .locals 4

    .line 1
    iget-object p0, p0, LX3/e;->c:LX3/y;

    .line 2
    .line 3
    iget-wide v0, p0, LX3/y;->h:J

    .line 4
    .line 5
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long v0, v0, v2

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    const-wide/high16 v0, -0x8000000000000000L

    .line 15
    .line 16
    iput-wide v0, p0, LX3/y;->h:J

    .line 17
    .line 18
    iput-wide v0, p0, LX3/y;->i:J

    .line 19
    .line 20
    :cond_0
    iget-wide v0, p0, LX3/y;->h:J

    .line 21
    .line 22
    iput-wide v0, p0, LX3/y;->j:J

    .line 23
    .line 24
    return-void
.end method

.method public final g(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final h(Z)Z
    .locals 0

    .line 1
    iget-object p0, p0, LX3/e;->a:LX3/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LX3/o;->b(Z)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final i()V
    .locals 1

    .line 1
    iget-object p0, p0, LX3/e;->a:LX3/o;

    .line 2
    .line 3
    iget v0, p0, LX3/o;->e:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput v0, p0, LX3/o;->e:I

    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final isEnded()Z
    .locals 4

    .line 1
    iget-object p0, p0, LX3/e;->c:LX3/y;

    .line 2
    .line 3
    iget-wide v0, p0, LX3/y;->j:J

    .line 4
    .line 5
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long v2, v0, v2

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    iget-wide v2, p0, LX3/y;->i:J

    .line 15
    .line 16
    cmp-long p0, v2, v0

    .line 17
    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    const/4 p0, 0x1

    .line 21
    return p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public final isInitialized()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final j(F)V
    .locals 0

    .line 1
    iget-object p0, p0, LX3/e;->a:LX3/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LX3/o;->h(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final k(Lz3/r;JILjava/util/List;)V
    .locals 9

    .line 1
    invoke-interface {p5}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result p5

    .line 5
    invoke-static {p5}, LF3/m;->y(Z)V

    .line 6
    .line 7
    .line 8
    iget p5, p1, Lz3/r;->v:I

    .line 9
    .line 10
    iget-object v0, p0, LX3/e;->f:Lz3/r;

    .line 11
    .line 12
    iget v1, v0, Lz3/r;->v:I

    .line 13
    .line 14
    const-wide/16 v2, 0x1

    .line 15
    .line 16
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    iget-object v6, p0, LX3/e;->c:LX3/y;

    .line 22
    .line 23
    iget v7, p1, Lz3/r;->w:I

    .line 24
    .line 25
    if-ne p5, v1, :cond_0

    .line 26
    .line 27
    iget v0, v0, Lz3/r;->w:I

    .line 28
    .line 29
    if-eq v7, v0, :cond_2

    .line 30
    .line 31
    :cond_0
    iget-wide v0, v6, LX3/y;->h:J

    .line 32
    .line 33
    cmp-long v8, v0, v4

    .line 34
    .line 35
    if-nez v8, :cond_1

    .line 36
    .line 37
    const-wide/16 v0, 0x0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    add-long/2addr v0, v2

    .line 41
    :goto_0
    new-instance v8, Lz3/W;

    .line 42
    .line 43
    invoke-direct {v8, p5, v7}, Lz3/W;-><init>(II)V

    .line 44
    .line 45
    .line 46
    iget-object p5, v6, LX3/y;->d:LC3/T;

    .line 47
    .line 48
    invoke-virtual {p5, v0, v1, v8}, LC3/T;->a(JLjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    iget-object p5, p0, LX3/e;->f:Lz3/r;

    .line 52
    .line 53
    iget p5, p5, Lz3/r;->z:F

    .line 54
    .line 55
    iget v0, p1, Lz3/r;->z:F

    .line 56
    .line 57
    cmpl-float p5, v0, p5

    .line 58
    .line 59
    if-eqz p5, :cond_3

    .line 60
    .line 61
    iget-object p5, p0, LX3/e;->a:LX3/o;

    .line 62
    .line 63
    invoke-virtual {p5, v0}, LX3/o;->f(F)V

    .line 64
    .line 65
    .line 66
    :cond_3
    iput-object p1, p0, LX3/e;->f:Lz3/r;

    .line 67
    .line 68
    iget-wide v0, p0, LX3/e;->g:J

    .line 69
    .line 70
    cmp-long p1, p2, v0

    .line 71
    .line 72
    if-eqz p1, :cond_6

    .line 73
    .line 74
    iget-object p1, v6, LX3/y;->f:LC3/z;

    .line 75
    .line 76
    iget p1, p1, LC3/z;->c:I

    .line 77
    .line 78
    if-nez p1, :cond_4

    .line 79
    .line 80
    iget-object p1, v6, LX3/y;->b:LX3/o;

    .line 81
    .line 82
    invoke-virtual {p1, p4}, LX3/o;->e(I)V

    .line 83
    .line 84
    .line 85
    iput-wide p2, v6, LX3/y;->l:J

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_4
    iget-wide p4, v6, LX3/y;->h:J

    .line 89
    .line 90
    cmp-long p1, p4, v4

    .line 91
    .line 92
    if-nez p1, :cond_5

    .line 93
    .line 94
    const-wide/high16 p4, -0x4000000000000000L    # -2.0

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_5
    add-long/2addr p4, v2

    .line 98
    :goto_1
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    iget-object v0, v6, LX3/y;->e:LC3/T;

    .line 103
    .line 104
    invoke-virtual {v0, p4, p5, p1}, LC3/T;->a(JLjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :goto_2
    iput-wide p2, p0, LX3/e;->g:J

    .line 108
    .line 109
    :cond_6
    return-void
.end method

.method public final l()V
    .locals 3

    .line 1
    iget-object v0, p0, LX3/e;->b:LX3/p;

    .line 2
    .line 3
    invoke-virtual {v0}, LX3/p;->b()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LX3/e;->a:LX3/o;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, LX3/o;->d:Z

    .line 10
    .line 11
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    iput-wide v1, p0, LX3/o;->i:J

    .line 17
    .line 18
    iget-object p0, p0, LX3/o;->b:LX3/q;

    .line 19
    .line 20
    iput-boolean v0, p0, LX3/q;->d:Z

    .line 21
    .line 22
    iget-object v0, p0, LX3/q;->c:LX3/q$a;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, LX3/q$a;->b()V

    .line 27
    .line 28
    .line 29
    :cond_0
    invoke-virtual {p0}, LX3/q;->a()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final m()V
    .locals 1

    .line 1
    iget-object v0, p0, LX3/e;->b:LX3/p;

    .line 2
    .line 3
    invoke-virtual {v0}, LX3/p;->b()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LX3/e;->a:LX3/o;

    .line 7
    .line 8
    invoke-virtual {p0}, LX3/o;->d()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final n(I)V
    .locals 1

    .line 1
    iget-object p0, p0, LX3/e;->a:LX3/o;

    .line 2
    .line 3
    iget-object p0, p0, LX3/o;->b:LX3/q;

    .line 4
    .line 5
    iget v0, p0, LX3/q;->j:I

    .line 6
    .line 7
    if-ne v0, p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iput p1, p0, LX3/q;->j:I

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    invoke-virtual {p0, p1}, LX3/q;->d(Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final o()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LX3/e;->e:Landroid/view/Surface;

    .line 3
    .line 4
    iget-object p0, p0, LX3/e;->a:LX3/o;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LX3/o;->g(Landroid/view/Surface;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final p(Landroid/view/Surface;LC3/L;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX3/e;->e:Landroid/view/Surface;

    .line 2
    .line 3
    iget-object p0, p0, LX3/e;->a:LX3/o;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LX3/o;->g(Landroid/view/Surface;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final q(Z)V
    .locals 6

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, LX3/e;->a:LX3/o;

    .line 11
    .line 12
    iget-object v4, p1, LX3/o;->b:LX3/q;

    .line 13
    .line 14
    invoke-virtual {v4}, LX3/q;->b()V

    .line 15
    .line 16
    .line 17
    iput-wide v0, p1, LX3/o;->h:J

    .line 18
    .line 19
    iput-wide v0, p1, LX3/o;->f:J

    .line 20
    .line 21
    iget v4, p1, LX3/o;->e:I

    .line 22
    .line 23
    invoke-static {v4, v2}, Ljava/lang/Math;->min(II)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    iput v4, p1, LX3/o;->e:I

    .line 28
    .line 29
    iput-wide v0, p1, LX3/o;->i:J

    .line 30
    .line 31
    iput-boolean v3, p1, LX3/o;->n:Z

    .line 32
    .line 33
    :cond_0
    iget-object p1, p0, LX3/e;->b:LX3/p;

    .line 34
    .line 35
    invoke-virtual {p1}, LX3/p;->b()V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, LX3/e;->c:LX3/y;

    .line 39
    .line 40
    iget-object v4, p1, LX3/y;->f:LC3/z;

    .line 41
    .line 42
    iput v3, v4, LC3/z;->a:I

    .line 43
    .line 44
    const/4 v5, -0x1

    .line 45
    iput v5, v4, LC3/z;->b:I

    .line 46
    .line 47
    iput v3, v4, LC3/z;->c:I

    .line 48
    .line 49
    iput-wide v0, p1, LX3/y;->h:J

    .line 50
    .line 51
    iput-wide v0, p1, LX3/y;->i:J

    .line 52
    .line 53
    iput-wide v0, p1, LX3/y;->j:J

    .line 54
    .line 55
    iget-object v0, p1, LX3/y;->e:LC3/T;

    .line 56
    .line 57
    invoke-virtual {v0}, LC3/T;->h()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-lez v1, :cond_3

    .line 62
    .line 63
    invoke-virtual {v0}, LC3/T;->h()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-lez v1, :cond_1

    .line 68
    .line 69
    move v1, v2

    .line 70
    goto :goto_0

    .line 71
    :cond_1
    move v1, v3

    .line 72
    :goto_0
    invoke-static {v1}, LF3/m;->n(Z)V

    .line 73
    .line 74
    .line 75
    :goto_1
    invoke-virtual {v0}, LC3/T;->h()I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-le v1, v2, :cond_2

    .line 80
    .line 81
    invoke-virtual {v0}, LC3/T;->e()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_2
    invoke-virtual {v0}, LC3/T;->e()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    check-cast v0, Ljava/lang/Long;

    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 95
    .line 96
    .line 97
    move-result-wide v0

    .line 98
    iput-wide v0, p1, LX3/y;->l:J

    .line 99
    .line 100
    :cond_3
    iget-object p1, p1, LX3/y;->d:LC3/T;

    .line 101
    .line 102
    invoke-virtual {p1}, LC3/T;->h()I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-lez v0, :cond_6

    .line 107
    .line 108
    invoke-virtual {p1}, LC3/T;->h()I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-lez v0, :cond_4

    .line 113
    .line 114
    move v3, v2

    .line 115
    :cond_4
    invoke-static {v3}, LF3/m;->n(Z)V

    .line 116
    .line 117
    .line 118
    :goto_2
    invoke-virtual {p1}, LC3/T;->h()I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-le v0, v2, :cond_5

    .line 123
    .line 124
    invoke-virtual {p1}, LC3/T;->e()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_5
    invoke-virtual {p1}, LC3/T;->e()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    check-cast v0, Lz3/W;

    .line 136
    .line 137
    const-wide/16 v1, 0x0

    .line 138
    .line 139
    invoke-virtual {p1, v1, v2, v0}, LC3/T;->a(JLjava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_6
    iget-object p0, p0, LX3/e;->d:Ljava/util/ArrayDeque;

    .line 143
    .line 144
    invoke-virtual {p0}, Ljava/util/ArrayDeque;->clear()V

    .line 145
    .line 146
    .line 147
    return-void
.end method

.method public final r(JLX3/i$a;)Z
    .locals 8

    .line 1
    iget-object v0, p0, LX3/e;->d:Ljava/util/ArrayDeque;

    .line 2
    .line 3
    invoke-virtual {v0, p3}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object p3, p0, LX3/e;->c:LX3/y;

    .line 7
    .line 8
    iget-object v0, p3, LX3/y;->f:LC3/z;

    .line 9
    .line 10
    iget v1, v0, LC3/z;->c:I

    .line 11
    .line 12
    iget-object v2, v0, LC3/z;->d:[J

    .line 13
    .line 14
    array-length v3, v2

    .line 15
    const/4 v4, 0x1

    .line 16
    if-ne v1, v3, :cond_1

    .line 17
    .line 18
    array-length v1, v2

    .line 19
    shl-int/2addr v1, v4

    .line 20
    if-ltz v1, :cond_0

    .line 21
    .line 22
    new-array v3, v1, [J

    .line 23
    .line 24
    array-length v5, v2

    .line 25
    iget v6, v0, LC3/z;->a:I

    .line 26
    .line 27
    sub-int/2addr v5, v6

    .line 28
    const/4 v7, 0x0

    .line 29
    invoke-static {v2, v6, v3, v7, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 30
    .line 31
    .line 32
    iget-object v2, v0, LC3/z;->d:[J

    .line 33
    .line 34
    invoke-static {v2, v7, v3, v5, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 35
    .line 36
    .line 37
    iput v7, v0, LC3/z;->a:I

    .line 38
    .line 39
    iget v2, v0, LC3/z;->c:I

    .line 40
    .line 41
    sub-int/2addr v2, v4

    .line 42
    iput v2, v0, LC3/z;->b:I

    .line 43
    .line 44
    iput-object v3, v0, LC3/z;->d:[J

    .line 45
    .line 46
    sub-int/2addr v1, v4

    .line 47
    iput v1, v0, LC3/z;->e:I

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_1
    :goto_0
    iget v1, v0, LC3/z;->b:I

    .line 57
    .line 58
    add-int/2addr v1, v4

    .line 59
    iget v2, v0, LC3/z;->e:I

    .line 60
    .line 61
    and-int/2addr v1, v2

    .line 62
    iput v1, v0, LC3/z;->b:I

    .line 63
    .line 64
    iget-object v2, v0, LC3/z;->d:[J

    .line 65
    .line 66
    aput-wide p1, v2, v1

    .line 67
    .line 68
    iget v1, v0, LC3/z;->c:I

    .line 69
    .line 70
    add-int/2addr v1, v4

    .line 71
    iput v1, v0, LC3/z;->c:I

    .line 72
    .line 73
    iput-wide p1, p3, LX3/y;->h:J

    .line 74
    .line 75
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    iput-wide p1, p3, LX3/y;->j:J

    .line 81
    .line 82
    iget-object p1, p0, LX3/e;->i:Ljava/util/concurrent/Executor;

    .line 83
    .line 84
    new-instance p2, LX3/d;

    .line 85
    .line 86
    const/4 p3, 0x0

    .line 87
    invoke-direct {p2, p0, p3}, LX3/d;-><init>(Ljava/lang/Object;I)V

    .line 88
    .line 89
    .line 90
    invoke-interface {p1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 91
    .line 92
    .line 93
    return v4
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method

.method public final render(JJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LX3/J$c;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LX3/e;->c:LX3/y;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, LX3/y;->a(JJ)V
    :try_end_0
    .catch LI3/k; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    new-instance p2, LX3/J$c;

    .line 9
    .line 10
    iget-object p0, p0, LX3/e;->f:Lz3/r;

    .line 11
    .line 12
    invoke-direct {p2, p1, p0}, LX3/J$c;-><init>(Ljava/lang/Exception;Lz3/r;)V

    .line 13
    .line 14
    .line 15
    throw p2
.end method

.method public final s(LX3/h;LZf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX3/e;->h:LX3/J$a;

    .line 2
    .line 3
    iput-object p2, p0, LX3/e;->i:Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    return-void
.end method

.method public final t(LX3/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX3/e;->j:LX3/n;

    .line 2
    .line 3
    return-void
.end method

.method public final u(Lz3/r;)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final v(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, LX3/e;->a:LX3/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LX3/o;->c(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
