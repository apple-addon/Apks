.class public final LI3/x0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroidx/media3/exoplayer/j;

.field public final b:I

.field public final c:Landroidx/media3/exoplayer/j;

.field public d:I

.field public e:Z

.field public f:Z


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/j;Landroidx/media3/exoplayer/j;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 5
    .line 6
    iput p3, p0, LI3/x0;->b:I

    .line 7
    .line 8
    iput-object p2, p0, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput p1, p0, LI3/x0;->d:I

    .line 12
    .line 13
    iput-boolean p1, p0, LI3/x0;->e:Z

    .line 14
    .line 15
    iput-boolean p1, p0, LI3/x0;->f:Z

    .line 16
    .line 17
    return-void
.end method

.method public static g(Landroidx/media3/exoplayer/j;)Z
    .locals 0

    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/j;->getState()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public static k(Landroidx/media3/exoplayer/j;J)V
    .locals 1

    .line 1
    invoke-interface {p0}, Landroidx/media3/exoplayer/j;->setCurrentStreamFinal()V

    .line 2
    .line 3
    .line 4
    instance-of v0, p0, LT3/e;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast p0, LT3/e;

    .line 9
    .line 10
    iget-boolean v0, p0, Landroidx/media3/exoplayer/a;->H:Z

    .line 11
    .line 12
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 13
    .line 14
    .line 15
    iput-wide p1, p0, LT3/e;->m0:J

    .line 16
    .line 17
    :cond_0
    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/exoplayer/j;LI3/h;)V
    .locals 2

    .line 1
    iget-object v0, p0, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, p1, :cond_1

    .line 5
    .line 6
    iget-object p0, p0, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 7
    .line 8
    if-ne p0, p1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    goto :goto_1

    .line 13
    :cond_1
    :goto_0
    move p0, v1

    .line 14
    :goto_1
    invoke-static {p0}, LF3/m;->y(Z)V

    .line 15
    .line 16
    .line 17
    invoke-static {p1}, LI3/x0;->g(Landroidx/media3/exoplayer/j;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_2

    .line 22
    .line 23
    return-void

    .line 24
    :cond_2
    iget-object p0, p2, LI3/h;->c:Landroidx/media3/exoplayer/j;

    .line 25
    .line 26
    if-ne p1, p0, :cond_3

    .line 27
    .line 28
    const/4 p0, 0x0

    .line 29
    iput-object p0, p2, LI3/h;->d:LI3/c0;

    .line 30
    .line 31
    iput-object p0, p2, LI3/h;->c:Landroidx/media3/exoplayer/j;

    .line 32
    .line 33
    iput-boolean v1, p2, LI3/h;->e:Z

    .line 34
    .line 35
    :cond_3
    invoke-interface {p1}, Landroidx/media3/exoplayer/j;->getState()I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    const/4 p2, 0x2

    .line 40
    if-ne p0, p2, :cond_4

    .line 41
    .line 42
    invoke-interface {p1}, Landroidx/media3/exoplayer/j;->stop()V

    .line 43
    .line 44
    .line 45
    :cond_4
    invoke-interface {p1}, Landroidx/media3/exoplayer/j;->disable()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final b()I
    .locals 1

    .line 1
    iget-object v0, p0, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 2
    .line 3
    invoke-static {v0}, LI3/x0;->g(Landroidx/media3/exoplayer/j;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object p0, p0, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-static {p0}, LI3/x0;->g(Landroidx/media3/exoplayer/j;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    :goto_0
    add-int/2addr v0, p0

    .line 21
    return v0
.end method

.method public final c(LI3/d0;)Landroidx/media3/exoplayer/j;
    .locals 4

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object p1, p1, LI3/d0;->c:[LR3/J;

    .line 4
    .line 5
    iget v0, p0, LI3/x0;->b:I

    .line 6
    .line 7
    aget-object v1, p1, v0

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, p0, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 13
    .line 14
    invoke-interface {v1}, Landroidx/media3/exoplayer/j;->getStream()LR3/J;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    aget-object v3, p1, v0

    .line 19
    .line 20
    if-ne v2, v3, :cond_1

    .line 21
    .line 22
    return-object v1

    .line 23
    :cond_1
    iget-object p0, p0, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 24
    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    invoke-interface {p0}, Landroidx/media3/exoplayer/j;->getStream()LR3/J;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    aget-object p1, p1, v0

    .line 32
    .line 33
    if-ne v1, p1, :cond_2

    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method

.method public final d(LI3/d0;Landroidx/media3/exoplayer/j;)Z
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    goto :goto_0

    .line 5
    :cond_0
    iget-object v1, p1, LI3/d0;->c:[LR3/J;

    .line 6
    .line 7
    iget p0, p0, LI3/x0;->b:I

    .line 8
    .line 9
    aget-object v1, v1, p0

    .line 10
    .line 11
    invoke-interface {p2}, Landroidx/media3/exoplayer/j;->getStream()LR3/J;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    if-eqz v2, :cond_4

    .line 16
    .line 17
    invoke-interface {p2}, Landroidx/media3/exoplayer/j;->getStream()LR3/J;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-ne v2, v1, :cond_2

    .line 22
    .line 23
    if-eqz v1, :cond_4

    .line 24
    .line 25
    invoke-interface {p2}, Landroidx/media3/exoplayer/j;->hasReadStreamToEnd()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_4

    .line 30
    .line 31
    iget-object v1, p1, LI3/d0;->m:LI3/d0;

    .line 32
    .line 33
    iget-object v2, p1, LI3/d0;->g:LI3/e0;

    .line 34
    .line 35
    iget-boolean v2, v2, LI3/e0;->h:Z

    .line 36
    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    iget-boolean v2, v1, LI3/d0;->e:Z

    .line 42
    .line 43
    if-eqz v2, :cond_2

    .line 44
    .line 45
    instance-of v2, p2, LT3/e;

    .line 46
    .line 47
    if-nez v2, :cond_1

    .line 48
    .line 49
    instance-of v2, p2, LP3/b;

    .line 50
    .line 51
    if-nez v2, :cond_1

    .line 52
    .line 53
    invoke-interface {p2}, Landroidx/media3/exoplayer/j;->getReadingPositionUs()J

    .line 54
    .line 55
    .line 56
    move-result-wide v2

    .line 57
    invoke-virtual {v1}, LI3/d0;->e()J

    .line 58
    .line 59
    .line 60
    move-result-wide v4

    .line 61
    cmp-long v1, v2, v4

    .line 62
    .line 63
    if-ltz v1, :cond_2

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    return v0

    .line 67
    :cond_2
    iget-object p1, p1, LI3/d0;->m:LI3/d0;

    .line 68
    .line 69
    if-eqz p1, :cond_3

    .line 70
    .line 71
    iget-object p1, p1, LI3/d0;->c:[LR3/J;

    .line 72
    .line 73
    aget-object p0, p1, p0

    .line 74
    .line 75
    invoke-interface {p2}, Landroidx/media3/exoplayer/j;->getStream()LR3/J;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-ne p0, p1, :cond_3

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_3
    const/4 p0, 0x0

    .line 83
    return p0

    .line 84
    :cond_4
    :goto_0
    return v0
.end method

.method public final e()Z
    .locals 1

    .line 1
    iget p0, p0, LI3/x0;->d:I

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    if-eq p0, v0, :cond_2

    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x3

    .line 11
    if-ne p0, v0, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public final f()Z
    .locals 2

    .line 1
    iget v0, p0, LI3/x0;->d:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    if-eq v0, v1, :cond_2

    .line 7
    .line 8
    const/4 v1, 0x4

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p0, p0, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-interface {p0}, Landroidx/media3/exoplayer/j;->getState()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return p0

    .line 27
    :cond_2
    :goto_0
    iget-object p0, p0, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 28
    .line 29
    invoke-static {p0}, LI3/x0;->g(Landroidx/media3/exoplayer/j;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0
.end method

.method public final h(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget-boolean p1, p0, LI3/x0;->e:Z

    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    iget-object p1, p0, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 9
    .line 10
    invoke-interface {p1}, Landroidx/media3/exoplayer/j;->reset()V

    .line 11
    .line 12
    .line 13
    iput-boolean v0, p0, LI3/x0;->e:Z

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-boolean p1, p0, LI3/x0;->f:Z

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    invoke-interface {p1}, Landroidx/media3/exoplayer/j;->reset()V

    .line 26
    .line 27
    .line 28
    iput-boolean v0, p0, LI3/x0;->f:Z

    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public final i(Landroidx/media3/exoplayer/j;LI3/d0;LU3/w;LI3/h;)I
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    const/4 v4, 0x1

    .line 2
    if-eqz p1, :cond_b

    .line 3
    .line 4
    invoke-interface {p1}, Landroidx/media3/exoplayer/j;->getState()I

    .line 5
    .line 6
    .line 7
    move-result v5

    .line 8
    if-eqz v5, :cond_b

    .line 9
    .line 10
    iget-object v5, p0, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 11
    .line 12
    if-ne p1, v5, :cond_1

    .line 13
    .line 14
    iget v6, p0, LI3/x0;->d:I

    .line 15
    .line 16
    const/4 v7, 0x2

    .line 17
    if-eq v6, v7, :cond_0

    .line 18
    .line 19
    const/4 v7, 0x4

    .line 20
    if-ne v6, v7, :cond_1

    .line 21
    .line 22
    :cond_0
    return v4

    .line 23
    :cond_1
    iget-object v6, p0, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 24
    .line 25
    const/4 v8, 0x3

    .line 26
    if-ne p1, v6, :cond_2

    .line 27
    .line 28
    iget v6, p0, LI3/x0;->d:I

    .line 29
    .line 30
    if-ne v6, v8, :cond_2

    .line 31
    .line 32
    return v4

    .line 33
    :cond_2
    invoke-interface {p1}, Landroidx/media3/exoplayer/j;->getStream()LR3/J;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    iget-object v7, p2, LI3/d0;->c:[LR3/J;

    .line 38
    .line 39
    iget v9, p0, LI3/x0;->b:I

    .line 40
    .line 41
    aget-object v7, v7, v9

    .line 42
    .line 43
    const/4 v10, 0x0

    .line 44
    if-eq v6, v7, :cond_3

    .line 45
    .line 46
    move v6, v4

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    move v6, v10

    .line 49
    :goto_0
    invoke-virtual {p3, v9}, LU3/w;->b(I)Z

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    if-eqz v7, :cond_4

    .line 54
    .line 55
    if-nez v6, :cond_4

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_4
    invoke-interface {p1}, Landroidx/media3/exoplayer/j;->isCurrentStreamFinal()Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-nez v6, :cond_7

    .line 63
    .line 64
    iget-object v0, p3, LU3/w;->c:[LU3/q;

    .line 65
    .line 66
    aget-object v0, v0, v9

    .line 67
    .line 68
    if-eqz v0, :cond_5

    .line 69
    .line 70
    invoke-interface {v0}, LU3/u;->length()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    goto :goto_1

    .line 75
    :cond_5
    move v3, v10

    .line 76
    :goto_1
    new-array v1, v3, [Lz3/r;

    .line 77
    .line 78
    :goto_2
    if-ge v10, v3, :cond_6

    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    invoke-interface {v0, v10}, LU3/u;->getFormat(I)Lz3/r;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    aput-object v4, v1, v10

    .line 88
    .line 89
    add-int/lit8 v10, v10, 0x1

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_6
    iget-object v0, p2, LI3/d0;->c:[LR3/J;

    .line 93
    .line 94
    aget-object v0, v0, v9

    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    invoke-virtual {p2}, LI3/d0;->e()J

    .line 100
    .line 101
    .line 102
    move-result-wide v3

    .line 103
    iget-wide v5, p2, LI3/d0;->p:J

    .line 104
    .line 105
    iget-object v2, p2, LI3/d0;->g:LI3/e0;

    .line 106
    .line 107
    iget-object v7, v2, LI3/e0;->a:LR3/v$b;

    .line 108
    .line 109
    move-object v2, v0

    .line 110
    move-object v0, p1

    .line 111
    invoke-interface/range {v0 .. v7}, Landroidx/media3/exoplayer/j;->f([Lz3/r;LR3/J;JJLR3/v$b;)V

    .line 112
    .line 113
    .line 114
    return v8

    .line 115
    :cond_7
    invoke-interface {p1}, Landroidx/media3/exoplayer/j;->isEnded()Z

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    if-eqz v2, :cond_a

    .line 120
    .line 121
    invoke-virtual {p0, p1, p4}, LI3/x0;->a(Landroidx/media3/exoplayer/j;LI3/h;)V

    .line 122
    .line 123
    .line 124
    if-eqz v7, :cond_8

    .line 125
    .line 126
    invoke-virtual {p0}, LI3/x0;->e()Z

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    if-eqz v2, :cond_b

    .line 131
    .line 132
    :cond_8
    if-ne p1, v5, :cond_9

    .line 133
    .line 134
    move v10, v4

    .line 135
    :cond_9
    invoke-virtual {p0, v10}, LI3/x0;->h(Z)V

    .line 136
    .line 137
    .line 138
    return v4

    .line 139
    :cond_a
    return v10

    .line 140
    :cond_b
    :goto_3
    return v4
.end method

.method public final j()V
    .locals 1

    .line 1
    iget-object v0, p0, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 2
    .line 3
    invoke-static {v0}, LI3/x0;->g(Landroidx/media3/exoplayer/j;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-virtual {p0, v0}, LI3/x0;->h(Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-interface {v0}, Landroidx/media3/exoplayer/j;->getState()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    const/4 v0, 0x0

    .line 25
    invoke-virtual {p0, v0}, LI3/x0;->h(Z)V

    .line 26
    .line 27
    .line 28
    :cond_2
    return-void
.end method

.method public final l()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 2
    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/j;->getState()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget v1, p0, LI3/x0;->d:I

    .line 11
    .line 12
    const/4 v3, 0x4

    .line 13
    if-eq v1, v3, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Landroidx/media3/exoplayer/j;->start()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v0, p0, LI3/x0;->c:Landroidx/media3/exoplayer/j;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {v0}, Landroidx/media3/exoplayer/j;->getState()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-ne v1, v2, :cond_1

    .line 28
    .line 29
    iget p0, p0, LI3/x0;->d:I

    .line 30
    .line 31
    const/4 v1, 0x3

    .line 32
    if-eq p0, v1, :cond_1

    .line 33
    .line 34
    invoke-interface {v0}, Landroidx/media3/exoplayer/j;->start()V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method
