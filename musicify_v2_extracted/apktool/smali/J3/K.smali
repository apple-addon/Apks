.class public final LJ3/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ3/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ3/K$a;
    }
.end annotation


# instance fields
.field public final a:LC3/j;

.field public final b:Lz3/M$b;

.field public final c:Lz3/M$d;

.field public final d:LJ3/K$a;

.field public final e:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "LJ3/b$a;",
            ">;"
        }
    .end annotation
.end field

.field public f:LC3/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC3/w<",
            "LJ3/b;",
            ">;"
        }
    .end annotation
.end field

.field public g:Landroidx/media3/exoplayer/c;

.field public h:LC3/t;

.field public i:Z


# direct methods
.method public constructor <init>(LC3/j;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, LJ3/K;->a:LC3/j;

    .line 8
    .line 9
    new-instance p1, LC3/w;

    .line 10
    .line 11
    sget v0, LC3/d0;->a:I

    .line 12
    .line 13
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-direct {p1, v0}, LC3/w;-><init>(Ljava/lang/Thread;)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, LJ3/K;->f:LC3/w;

    .line 32
    .line 33
    new-instance p1, Lz3/M$b;

    .line 34
    .line 35
    invoke-direct {p1}, Lz3/M$b;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, LJ3/K;->b:Lz3/M$b;

    .line 39
    .line 40
    new-instance v0, Lz3/M$d;

    .line 41
    .line 42
    invoke-direct {v0}, Lz3/M$d;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, LJ3/K;->c:Lz3/M$d;

    .line 46
    .line 47
    new-instance v0, LJ3/K$a;

    .line 48
    .line 49
    invoke-direct {v0, p1}, LJ3/K$a;-><init>(Lz3/M$b;)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, LJ3/K;->d:LJ3/K$a;

    .line 53
    .line 54
    new-instance p1, Landroid/util/SparseArray;

    .line 55
    .line 56
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, LJ3/K;->e:Landroid/util/SparseArray;

    .line 60
    .line 61
    return-void
.end method


# virtual methods
.method public final A(IIZ)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LA/e;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1, p2, p3}, LA/e;-><init>(LJ3/b$a;IIZ)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0x409

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final B(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LJ3/r;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v1, 0x405

    .line 11
    .line 12
    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final C(IJJ)V
    .locals 7

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    new-instance v0, LJ3/F;

    .line 6
    .line 7
    move v2, p1

    .line 8
    move-wide v3, p2

    .line 9
    move-wide v5, p4

    .line 10
    invoke-direct/range {v0 .. v6}, LJ3/F;-><init>(LJ3/b$a;IJJ)V

    .line 11
    .line 12
    .line 13
    const/16 p1, 0x3f3

    .line 14
    .line 15
    invoke-virtual {p0, v1, p1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final D()LJ3/b$a;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/K;->d:LJ3/K$a;

    .line 2
    .line 3
    iget-object v0, v0, LJ3/K$a;->d:LR3/v$b;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, LJ3/K;->E(LR3/v$b;)LJ3/b$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final E(LR3/v$b;)LJ3/b$a;
    .locals 3

    .line 1
    iget-object v0, p0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    move-object v1, v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v1, p0, LJ3/K;->d:LJ3/K$a;

    .line 12
    .line 13
    iget-object v1, v1, LJ3/K$a;->c:LUf/m0;

    .line 14
    .line 15
    invoke-virtual {v1, p1}, LUf/m0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lz3/M;

    .line 20
    .line 21
    :goto_0
    if-eqz p1, :cond_2

    .line 22
    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    iget-object v0, p1, LR3/v$b;->a:Ljava/lang/Object;

    .line 27
    .line 28
    iget-object v2, p0, LJ3/K;->b:Lz3/M$b;

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget v0, v0, Lz3/M$b;->c:I

    .line 35
    .line 36
    invoke-virtual {p0, v1, v0, p1}, LJ3/K;->F(Lz3/M;ILR3/v$b;)LJ3/b$a;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_2
    :goto_1
    iget-object p1, p0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 42
    .line 43
    invoke-virtual {p1}, Landroidx/media3/exoplayer/c;->Z()I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    iget-object v1, p0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 48
    .line 49
    invoke-virtual {v1}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1}, Lz3/M;->o()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-ge p1, v2, :cond_3

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_3
    sget-object v1, Lz3/M;->a:Lz3/M$a;

    .line 61
    .line 62
    :goto_2
    invoke-virtual {p0, v1, p1, v0}, LJ3/K;->F(Lz3/M;ILR3/v$b;)LJ3/b$a;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method

.method public final F(Lz3/M;ILR3/v$b;)LJ3/b$a;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    move/from16 v4, p2

    .line 6
    .line 7
    invoke-virtual {v3}, Lz3/M;->p()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    move-object v5, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object/from16 v5, p3

    .line 17
    .line 18
    :goto_0
    iget-object v1, v0, LJ3/K;->a:LC3/j;

    .line 19
    .line 20
    invoke-interface {v1}, LC3/j;->elapsedRealtime()J

    .line 21
    .line 22
    .line 23
    move-result-wide v1

    .line 24
    iget-object v6, v0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 25
    .line 26
    invoke-virtual {v6}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    invoke-virtual {v3, v6}, Lz3/M;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    if-eqz v6, :cond_1

    .line 35
    .line 36
    iget-object v6, v0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 37
    .line 38
    invoke-virtual {v6}, Landroidx/media3/exoplayer/c;->Z()I

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    if-ne v4, v6, :cond_1

    .line 43
    .line 44
    const/4 v6, 0x1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const/4 v6, 0x0

    .line 47
    :goto_1
    const-wide/16 v7, 0x0

    .line 48
    .line 49
    if-eqz v5, :cond_3

    .line 50
    .line 51
    invoke-virtual {v5}, LR3/v$b;->b()Z

    .line 52
    .line 53
    .line 54
    move-result v9

    .line 55
    if-eqz v9, :cond_3

    .line 56
    .line 57
    if-eqz v6, :cond_2

    .line 58
    .line 59
    iget-object v6, v0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 60
    .line 61
    invoke-virtual {v6}, Landroidx/media3/exoplayer/c;->getCurrentAdGroupIndex()I

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    iget v9, v5, LR3/v$b;->b:I

    .line 66
    .line 67
    if-ne v6, v9, :cond_2

    .line 68
    .line 69
    iget-object v6, v0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 70
    .line 71
    invoke-virtual {v6}, Landroidx/media3/exoplayer/c;->getCurrentAdIndexInAdGroup()I

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    iget v9, v5, LR3/v$b;->c:I

    .line 76
    .line 77
    if-ne v6, v9, :cond_2

    .line 78
    .line 79
    iget-object v6, v0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 80
    .line 81
    invoke-virtual {v6}, Landroidx/media3/exoplayer/c;->getCurrentPosition()J

    .line 82
    .line 83
    .line 84
    move-result-wide v7

    .line 85
    :cond_2
    :goto_2
    move-wide v6, v7

    .line 86
    goto :goto_3

    .line 87
    :cond_3
    if-eqz v6, :cond_4

    .line 88
    .line 89
    iget-object v6, v0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 90
    .line 91
    invoke-virtual {v6}, Landroidx/media3/exoplayer/c;->getContentPosition()J

    .line 92
    .line 93
    .line 94
    move-result-wide v7

    .line 95
    goto :goto_2

    .line 96
    :cond_4
    invoke-virtual {v3}, Lz3/M;->p()Z

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    if-eqz v6, :cond_5

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_5
    iget-object v6, v0, LJ3/K;->c:Lz3/M$d;

    .line 104
    .line 105
    invoke-virtual {v3, v4, v6, v7, v8}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    iget-wide v6, v6, Lz3/M$d;->m:J

    .line 110
    .line 111
    invoke-static {v6, v7}, LC3/d0;->e0(J)J

    .line 112
    .line 113
    .line 114
    move-result-wide v7

    .line 115
    goto :goto_2

    .line 116
    :goto_3
    iget-object v8, v0, LJ3/K;->d:LJ3/K$a;

    .line 117
    .line 118
    iget-object v10, v8, LJ3/K$a;->d:LR3/v$b;

    .line 119
    .line 120
    new-instance v8, LJ3/b$a;

    .line 121
    .line 122
    iget-object v9, v0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 123
    .line 124
    invoke-virtual {v9}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 125
    .line 126
    .line 127
    move-result-object v9

    .line 128
    iget-object v11, v0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 129
    .line 130
    invoke-virtual {v11}, Landroidx/media3/exoplayer/c;->Z()I

    .line 131
    .line 132
    .line 133
    move-result v11

    .line 134
    iget-object v12, v0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 135
    .line 136
    invoke-virtual {v12}, Landroidx/media3/exoplayer/c;->getCurrentPosition()J

    .line 137
    .line 138
    .line 139
    move-result-wide v12

    .line 140
    iget-object v0, v0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 141
    .line 142
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getTotalBufferedDuration()J

    .line 143
    .line 144
    .line 145
    move-result-wide v14

    .line 146
    move-object v0, v8

    .line 147
    move-object v8, v9

    .line 148
    move v9, v11

    .line 149
    move-wide v11, v12

    .line 150
    move-wide v13, v14

    .line 151
    invoke-direct/range {v0 .. v14}, LJ3/b$a;-><init>(JLz3/M;ILR3/v$b;JLz3/M;ILR3/v$b;JJ)V

    .line 152
    .line 153
    .line 154
    return-object v0
.end method

.method public final G(ILR3/v$b;)LJ3/b$a;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, LJ3/K;->d:LJ3/K$a;

    .line 9
    .line 10
    iget-object v0, v0, LJ3/K$a;->c:LUf/m0;

    .line 11
    .line 12
    invoke-virtual {v0, p2}, LUf/m0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lz3/M;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, p2}, LJ3/K;->E(LR3/v$b;)LJ3/b$a;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    sget-object v0, Lz3/M;->a:Lz3/M$a;

    .line 26
    .line 27
    invoke-virtual {p0, v0, p1, p2}, LJ3/K;->F(Lz3/M;ILR3/v$b;)LJ3/b$a;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_1
    iget-object p2, p0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 33
    .line 34
    invoke-virtual {p2}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {p2}, Lz3/M;->o()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-ge p1, v0, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    sget-object p2, Lz3/M;->a:Lz3/M$a;

    .line 46
    .line 47
    :goto_0
    const/4 v0, 0x0

    .line 48
    invoke-virtual {p0, p2, p1, v0}, LJ3/K;->F(Lz3/M;ILR3/v$b;)LJ3/b$a;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method

.method public final H()LJ3/b$a;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/K;->d:LJ3/K$a;

    .line 2
    .line 3
    iget-object v0, v0, LJ3/K$a;->f:LR3/v$b;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, LJ3/K;->E(LR3/v$b;)LJ3/b$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final I(LJ3/b$a;ILC3/w$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ3/b$a;",
            "I",
            "LC3/w$a<",
            "LJ3/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/K;->e:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p2, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJ3/K;->f:LC3/w;

    .line 7
    .line 8
    invoke-virtual {p0, p2, p3}, LC3/w;->f(ILC3/w$a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final a(LI3/e;)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ3/K;->d:LJ3/K$a;

    .line 2
    .line 3
    iget-object v0, v0, LJ3/K$a;->e:LR3/v$b;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, LJ3/K;->E(LR3/v$b;)LJ3/b$a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LG8/r;

    .line 10
    .line 11
    invoke-direct {v1, v0, p1}, LG8/r;-><init>(LJ3/b$a;LI3/e;)V

    .line 12
    .line 13
    .line 14
    const/16 p1, 0x3fc

    .line 15
    .line 16
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final b(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LF9/j;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1}, LF9/j;-><init>(LJ3/b$a;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0x3fb

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final c(Landroidx/media3/exoplayer/c;Landroid/os/Looper;)V
    .locals 10

    .line 1
    iget-object v0, p0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, LJ3/K;->d:LJ3/K$a;

    .line 8
    .line 9
    iget-object v0, v0, LJ3/K$a;->b:LUf/E;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v2

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    move v0, v1

    .line 21
    :goto_1
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 28
    .line 29
    iget-object v0, p0, LJ3/K;->a:LC3/j;

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-interface {v0, p2, v3}, LC3/j;->createHandler(Landroid/os/Looper;Landroid/os/Handler$Callback;)LC3/S;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, LJ3/K;->h:LC3/t;

    .line 37
    .line 38
    iget-object v0, p0, LJ3/K;->f:LC3/w;

    .line 39
    .line 40
    new-instance v8, LJ3/d;

    .line 41
    .line 42
    invoke-direct {v8, p0, p1}, LJ3/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    iget-object v7, p0, LJ3/K;->a:LC3/j;

    .line 49
    .line 50
    if-nez v7, :cond_2

    .line 51
    .line 52
    move v1, v2

    .line 53
    :cond_2
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 54
    .line 55
    .line 56
    new-instance v3, LC3/w;

    .line 57
    .line 58
    invoke-virtual {p2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    iget-boolean v9, v0, LC3/w;->j:Z

    .line 63
    .line 64
    iget-object v4, v0, LC3/w;->e:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 65
    .line 66
    move-object v5, p2

    .line 67
    invoke-direct/range {v3 .. v9}, LC3/w;-><init>(Ljava/util/concurrent/CopyOnWriteArraySet;Landroid/os/Looper;Ljava/lang/Thread;LC3/j;LC3/w$b;Z)V

    .line 68
    .line 69
    .line 70
    iput-object v3, p0, LJ3/K;->f:LC3/w;

    .line 71
    .line 72
    return-void
.end method

.method public final d(LJ3/O0;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ3/K;->f:LC3/w;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LC3/w;->a(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e()V
    .locals 3

    .line 1
    iget-boolean v0, p0, LJ3/K;->i:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    iput-boolean v1, p0, LJ3/K;->i:Z

    .line 11
    .line 12
    new-instance v1, LI3/d;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    const/4 v2, -0x1

    .line 18
    invoke-virtual {p0, v0, v2, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final f(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LJ3/H;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v1, 0x3f4

    .line 11
    .line 12
    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final g(LI3/e;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LB3/b;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v1, 0x3ef

    .line 11
    .line 12
    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final h(Lz3/r;LI3/f;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LHd/b;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1, p2}, LHd/b;-><init>(LJ3/b$a;Lz3/r;LI3/f;)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0x3f9

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final i(ILR3/v$b;LR3/q;LR3/t;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LJ3/K;->G(ILR3/v$b;)LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, LI/B0;

    .line 6
    .line 7
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 p3, 0x3ea

    .line 11
    .line 12
    invoke-virtual {p0, p1, p3, p2}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final j(ILR3/v$b;LR3/t;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LJ3/K;->G(ILR3/v$b;)LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, LG4/f;

    .line 6
    .line 7
    invoke-direct {p2, p1, p3}, LG4/f;-><init>(LJ3/b$a;LR3/t;)V

    .line 8
    .line 9
    .line 10
    const/16 p3, 0x3ed

    .line 11
    .line 12
    invoke-virtual {p0, p1, p3, p2}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final k(LUf/l0;LR3/v$b;)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJ3/K;->d:LJ3/K$a;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iput-object v1, p0, LJ3/K$a;->b:LUf/E;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-virtual {p1, v1}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, LR3/v$b;

    .line 29
    .line 30
    iput-object p1, p0, LJ3/K$a;->e:LR3/v$b;

    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    iput-object p2, p0, LJ3/K$a;->f:LR3/v$b;

    .line 36
    .line 37
    :cond_0
    iget-object p1, p0, LJ3/K$a;->d:LR3/v$b;

    .line 38
    .line 39
    if-nez p1, :cond_1

    .line 40
    .line 41
    iget-object p1, p0, LJ3/K$a;->b:LUf/E;

    .line 42
    .line 43
    iget-object p2, p0, LJ3/K$a;->e:LR3/v$b;

    .line 44
    .line 45
    iget-object v1, p0, LJ3/K$a;->a:Lz3/M$b;

    .line 46
    .line 47
    invoke-static {v0, p1, p2, v1}, LJ3/K$a;->b(Landroidx/media3/exoplayer/c;LUf/E;LR3/v$b;Lz3/M$b;)LR3/v$b;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, LJ3/K$a;->d:LR3/v$b;

    .line 52
    .line 53
    :cond_1
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p0, p1}, LJ3/K$a;->d(Lz3/M;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public final l(ILR3/v$b;LR3/t;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LJ3/K;->G(ILR3/v$b;)LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, LJ3/u;

    .line 6
    .line 7
    invoke-direct {p2, p1, p3}, LJ3/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    const/16 p3, 0x3ec

    .line 11
    .line 12
    invoke-virtual {p0, p1, p3, p2}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final m(ILR3/v$b;LR3/q;LR3/t;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LJ3/K;->G(ILR3/v$b;)LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, LHd/a;

    .line 6
    .line 7
    invoke-direct {p2, p1, p3, p4}, LHd/a;-><init>(LJ3/b$a;LR3/q;LR3/t;)V

    .line 8
    .line 9
    .line 10
    const/16 p3, 0x3e9

    .line 11
    .line 12
    invoke-virtual {p0, p1, p3, p2}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final n(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LJ3/C;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v1, 0x3f6

    .line 11
    .line 12
    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final o(J)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LJ3/G;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1, p2}, LJ3/G;-><init>(LJ3/b$a;J)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0x3f2

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onAudioAttributesChanged(Lz3/f;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LI6/P;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v1, 0x14

    .line 11
    .line 12
    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onAudioDecoderInitialized(Ljava/lang/String;JJ)V
    .locals 7

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    new-instance v0, LF9/h;

    .line 6
    .line 7
    move-object v2, p1

    .line 8
    move-wide v5, p2

    .line 9
    move-wide v3, p4

    .line 10
    invoke-direct/range {v0 .. v6}, LF9/h;-><init>(LJ3/b$a;Ljava/lang/String;JJ)V

    .line 11
    .line 12
    .line 13
    const/16 p1, 0x3f0

    .line 14
    .line 15
    invoke-virtual {p0, v1, p1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onAudioSessionIdChanged(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LG3/f;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v1, 0x15

    .line 11
    .line 12
    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onAvailableCommandsChanged(Lz3/F$a;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LJ3/J;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1}, LJ3/J;-><init>(LJ3/b$a;Lz3/F$a;)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0xd

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onBandwidthSample(IJJ)V
    .locals 8

    .line 1
    iget-object v0, p0, LJ3/K;->d:LJ3/K$a;

    .line 2
    .line 3
    iget-object v1, v0, LJ3/K$a;->b:LUf/E;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, v0, LJ3/K$a;->b:LUf/E;

    .line 14
    .line 15
    invoke-static {v0}, LRe/M;->d(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, LR3/v$b;

    .line 20
    .line 21
    :goto_0
    invoke-virtual {p0, v0}, LJ3/K;->E(LR3/v$b;)LJ3/b$a;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    new-instance v1, LJ3/D;

    .line 26
    .line 27
    move v3, p1

    .line 28
    move-wide v4, p2

    .line 29
    move-wide v6, p4

    .line 30
    invoke-direct/range {v1 .. v7}, LJ3/D;-><init>(LJ3/b$a;IJJ)V

    .line 31
    .line 32
    .line 33
    const/16 p1, 0x3ee

    .line 34
    .line 35
    invoke-virtual {p0, v2, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final onCues(LB3/c;)V
    .locals 2

    .line 3
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    move-result-object p1

    .line 4
    new-instance v0, LJ3/l;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/16 v1, 0x1b

    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    return-void
.end method

.method public final onCues(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LB3/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    move-result-object p1

    .line 2
    new-instance v0, LJ3/e;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/16 v1, 0x1b

    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    return-void
.end method

.method public final onDeviceInfoChanged(Lz3/o;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LJ3/j;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v1, 0x1d

    .line 11
    .line 12
    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onDeviceVolumeChanged(IZ)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, LA/b;

    .line 6
    .line 7
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v0, 0x1e

    .line 11
    .line 12
    invoke-virtual {p0, p1, v0, p2}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onDrmKeysLoaded(ILR3/v$b;Landroidx/media3/exoplayer/drm/v;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LJ3/K;->G(ILR3/v$b;)LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, LF9/g;

    .line 6
    .line 7
    invoke-direct {p2, p1, p3}, LF9/g;-><init>(LJ3/b$a;Landroidx/media3/exoplayer/drm/v;)V

    .line 8
    .line 9
    .line 10
    const/16 p3, 0x3ff

    .line 11
    .line 12
    invoke-virtual {p0, p1, p3, p2}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onDrmKeysRestored(ILR3/v$b;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, LJ3/K;->G(ILR3/v$b;)LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, LJ3/m;

    .line 6
    .line 7
    invoke-direct {p2, p1}, LJ3/m;-><init>(LJ3/b$a;)V

    .line 8
    .line 9
    .line 10
    const/16 v0, 0x401

    .line 11
    .line 12
    invoke-virtual {p0, p1, v0, p2}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onDrmSessionAcquired(ILR3/v$b;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LJ3/K;->G(ILR3/v$b;)LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, LJ3/i;

    .line 6
    .line 7
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 p3, 0x3fe

    .line 11
    .line 12
    invoke-virtual {p0, p1, p3, p2}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onDrmSessionManagerError(ILR3/v$b;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LJ3/K;->G(ILR3/v$b;)LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, LJ3/k;

    .line 6
    .line 7
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 p3, 0x400

    .line 11
    .line 12
    invoke-virtual {p0, p1, p3, p2}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onDrmSessionReleased(ILR3/v$b;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, LJ3/K;->G(ILR3/v$b;)LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, LG8/m;

    .line 6
    .line 7
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v0, 0x403

    .line 11
    .line 12
    invoke-virtual {p0, p1, v0, p2}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onDroppedFrames(IJ)V
    .locals 0

    .line 1
    iget-object p1, p0, LJ3/K;->d:LJ3/K$a;

    .line 2
    .line 3
    iget-object p1, p1, LJ3/K$a;->e:LR3/v$b;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LJ3/K;->E(LR3/v$b;)LJ3/b$a;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance p2, LJ3/x;

    .line 10
    .line 11
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    const/16 p3, 0x3fa

    .line 15
    .line 16
    invoke-virtual {p0, p1, p3, p2}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onEvents(Lz3/F;Lz3/F$b;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onIsLoadingChanged(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LA6/f;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1}, LA6/f;-><init>(LJ3/b$a;Z)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x3

    .line 11
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onIsPlayingChanged(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LF9/f;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x7

    .line 11
    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onLoadingChanged(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onMaxSeekToPreviousPositionChanged(J)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LJ3/E;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1, p2}, LJ3/E;-><init>(LJ3/b$a;J)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0x12

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onMediaItemTransition(Lz3/w;I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LF9/b;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1, p2}, LF9/b;-><init>(LJ3/b$a;Lz3/w;I)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onMediaMetadataChanged(Lz3/y;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LJ3/t;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v1, 0xe

    .line 11
    .line 12
    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onMetadata(Lz3/z;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LF9/e;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1}, LF9/e;-><init>(LJ3/b$a;Lz3/z;)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0x1c

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onPlayWhenReadyChanged(ZI)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, LA/c;

    .line 6
    .line 7
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x5

    .line 11
    invoke-virtual {p0, p1, v0, p2}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onPlaybackParametersChanged(Lz3/E;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LJ3/c;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1}, LJ3/c;-><init>(LJ3/b$a;Lz3/E;)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0xc

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onPlaybackStateChanged(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LJ3/h;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x4

    .line 11
    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onPlaybackSuppressionReasonChanged(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LF9/i;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x6

    .line 11
    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onPlayerError(Lz3/D;)V
    .locals 2

    .line 1
    instance-of v0, p1, LI3/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LI3/k;

    .line 7
    .line 8
    iget-object v0, v0, LI3/k;->L:LR3/v$b;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v0}, LJ3/K;->E(LR3/v$b;)LJ3/b$a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    new-instance v1, LJ3/g;

    .line 22
    .line 23
    invoke-direct {v1, v0, p1}, LJ3/g;-><init>(LJ3/b$a;Lz3/D;)V

    .line 24
    .line 25
    .line 26
    const/16 p1, 0xa

    .line 27
    .line 28
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final onPlayerErrorChanged(Lz3/D;)V
    .locals 2

    .line 1
    instance-of v0, p1, LI3/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LI3/k;

    .line 7
    .line 8
    iget-object v0, v0, LI3/k;->L:LR3/v$b;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v0}, LJ3/K;->E(LR3/v$b;)LJ3/b$a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    new-instance v1, LF9/k;

    .line 22
    .line 23
    invoke-direct {v1, v0, p1}, LF9/k;-><init>(LJ3/b$a;Lz3/D;)V

    .line 24
    .line 25
    .line 26
    const/16 p1, 0xa

    .line 27
    .line 28
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final onPlayerStateChanged(ZI)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LF9/d;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1, p2}, LF9/d;-><init>(LJ3/b$a;ZI)V

    .line 8
    .line 9
    .line 10
    const/4 p1, -0x1

    .line 11
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onPlaylistMetadataChanged(Lz3/y;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LJ3/A;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1}, LJ3/A;-><init>(LJ3/b$a;Lz3/y;)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0xf

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onPositionDiscontinuity(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onPositionDiscontinuity(Lz3/F$d;Lz3/F$d;I)V
    .locals 5

    const/4 v0, 0x1

    if-ne p3, v0, :cond_0

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LJ3/K;->i:Z

    .line 3
    :cond_0
    iget-object v0, p0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    iget-object v1, p0, LJ3/K;->d:LJ3/K$a;

    iget-object v2, v1, LJ3/K$a;->b:LUf/E;

    .line 6
    iget-object v3, v1, LJ3/K$a;->e:LR3/v$b;

    iget-object v4, v1, LJ3/K$a;->a:Lz3/M$b;

    .line 7
    invoke-static {v0, v2, v3, v4}, LJ3/K$a;->b(Landroidx/media3/exoplayer/c;LUf/E;LR3/v$b;Lz3/M$b;)LR3/v$b;

    move-result-object v0

    iput-object v0, v1, LJ3/K$a;->d:LR3/v$b;

    .line 8
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    move-result-object v0

    .line 9
    new-instance v1, LJ3/o;

    invoke-direct {v1, v0, p3, p1, p2}, LJ3/o;-><init>(LJ3/b$a;ILz3/F$d;Lz3/F$d;)V

    const/16 p1, 0xb

    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    return-void
.end method

.method public final onRenderedFirstFrame()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onRepeatModeChanged(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LJ3/q;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v1, 0x8

    .line 11
    .line 12
    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onSeekBackIncrementChanged(J)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LG4/A;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1, p2}, LG4/A;-><init>(LJ3/b$a;J)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0x10

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onSeekForwardIncrementChanged(J)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, LA6/m;

    .line 6
    .line 7
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v0, 0x11

    .line 11
    .line 12
    invoke-virtual {p0, p1, v0, p2}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onShuffleModeEnabledChanged(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LJ3/s;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v1, 0x9

    .line 11
    .line 12
    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onSkipSilenceEnabledChanged(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LG4/I;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1}, LG4/I;-><init>(LJ3/b$a;Z)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0x17

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onSurfaceSizeChanged(II)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, LH4/a;

    .line 6
    .line 7
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v0, 0x18

    .line 11
    .line 12
    invoke-virtual {p0, p1, v0, p2}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onTimelineChanged(Lz3/M;I)V
    .locals 4

    .line 1
    iget-object p1, p0, LJ3/K;->g:Landroidx/media3/exoplayer/c;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ3/K;->d:LJ3/K$a;

    .line 7
    .line 8
    iget-object v1, v0, LJ3/K$a;->b:LUf/E;

    .line 9
    .line 10
    iget-object v2, v0, LJ3/K$a;->e:LR3/v$b;

    .line 11
    .line 12
    iget-object v3, v0, LJ3/K$a;->a:Lz3/M$b;

    .line 13
    .line 14
    invoke-static {p1, v1, v2, v3}, LJ3/K$a;->b(Landroidx/media3/exoplayer/c;LUf/E;LR3/v$b;Lz3/M$b;)LR3/v$b;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, v0, LJ3/K$a;->d:LR3/v$b;

    .line 19
    .line 20
    invoke-virtual {p1}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, p1}, LJ3/K$a;->d(Lz3/M;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance v0, LJ3/c;

    .line 32
    .line 33
    invoke-direct {v0, p1, p2}, LJ3/c;-><init>(LJ3/b$a;I)V

    .line 34
    .line 35
    .line 36
    const/4 p2, 0x0

    .line 37
    invoke-virtual {p0, p1, p2, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final onTrackSelectionParametersChanged(Lz3/P;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LJ3/y;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v1, 0x13

    .line 11
    .line 12
    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onTracksChanged(Lz3/Q;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LC3/k;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onVideoDecoderInitialized(Ljava/lang/String;JJ)V
    .locals 7

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    new-instance v0, LI/W;

    .line 6
    .line 7
    move-object v2, p1

    .line 8
    move-wide v5, p2

    .line 9
    move-wide v3, p4

    .line 10
    invoke-direct/range {v0 .. v6}, LI/W;-><init>(LJ3/b$a;Ljava/lang/String;JJ)V

    .line 11
    .line 12
    .line 13
    const/16 p1, 0x3f8

    .line 14
    .line 15
    invoke-virtual {p0, v1, p1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onVideoSizeChanged(Lz3/W;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LJ3/n;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1}, LJ3/n;-><init>(LJ3/b$a;Lz3/W;)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0x19

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onVolumeChanged(F)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LH6/c;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v1, 0x16

    .line 11
    .line 12
    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final p(LC4/f;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LJ3/z;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1}, LJ3/z;-><init>(LJ3/b$a;LC4/f;)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0x407

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final q(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LF9/b;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1}, LF9/b;-><init>(LJ3/b$a;Ljava/lang/Exception;)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0x406

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final r(LI3/e;)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ3/K;->d:LJ3/K$a;

    .line 2
    .line 3
    iget-object v0, v0, LJ3/K$a;->e:LR3/v$b;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, LJ3/K;->E(LR3/v$b;)LJ3/b$a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LA3/f;

    .line 10
    .line 11
    invoke-direct {v1, v0, p1}, LA3/f;-><init>(LJ3/b$a;LI3/e;)V

    .line 12
    .line 13
    .line 14
    const/16 p1, 0x3f5

    .line 15
    .line 16
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final release()V
    .locals 3

    .line 1
    iget-object v0, p0, LJ3/K;->h:LC3/t;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v1, LJ3/p;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, p0, v2}, LJ3/p;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final s(JLjava/lang/Object;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LA6/g;

    .line 6
    .line 7
    invoke-direct {v1, v0, p3, p1, p2}, LA6/g;-><init>(LJ3/b$a;Ljava/lang/Object;J)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0x1a

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final t(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LJ3/f;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v1, 0x40a

    .line 11
    .line 12
    invoke-virtual {p0, p1, v1, v0}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final u(ILR3/v$b;LR3/q;LR3/t;Ljava/io/IOException;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LJ3/K;->G(ILR3/v$b;)LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance p1, LG8/v;

    .line 6
    .line 7
    invoke-direct/range {p1 .. p6}, LG8/v;-><init>(LJ3/b$a;LR3/q;LR3/t;Ljava/io/IOException;Z)V

    .line 8
    .line 9
    .line 10
    const/16 p3, 0x3eb

    .line 11
    .line 12
    invoke-virtual {p0, p2, p3, p1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final v(LC4/f;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LJ3/I;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1}, LJ3/I;-><init>(LJ3/b$a;LC4/f;)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0x408

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final w(IJ)V
    .locals 0

    .line 1
    iget-object p1, p0, LJ3/K;->d:LJ3/K$a;

    .line 2
    .line 3
    iget-object p1, p1, LJ3/K$a;->e:LR3/v$b;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LJ3/K;->E(LR3/v$b;)LJ3/b$a;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance p2, LI8/a;

    .line 10
    .line 11
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    const/16 p3, 0x3fd

    .line 15
    .line 16
    invoke-virtual {p0, p1, p3, p2}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final x(LI3/e;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LHd/w;

    .line 6
    .line 7
    invoke-direct {v1, v0, p1}, LHd/w;-><init>(LJ3/b$a;LI3/e;)V

    .line 8
    .line 9
    .line 10
    const/16 p1, 0x3f7

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final y(ILR3/v$b;LR3/q;LR3/t;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LJ3/K;->G(ILR3/v$b;)LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, LJ3/v;

    .line 6
    .line 7
    invoke-direct {p2, p1, p3, p4, p5}, LJ3/v;-><init>(LJ3/b$a;LR3/q;LR3/t;I)V

    .line 8
    .line 9
    .line 10
    const/16 p3, 0x3e8

    .line 11
    .line 12
    invoke-virtual {p0, p1, p3, p2}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final z(Lz3/r;LI3/f;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ3/K;->H()LJ3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, LJ3/B;

    .line 6
    .line 7
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/16 v0, 0x3f1

    .line 11
    .line 12
    invoke-virtual {p0, p1, v0, p2}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
