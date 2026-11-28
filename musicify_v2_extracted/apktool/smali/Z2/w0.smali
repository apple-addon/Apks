.class public final LZ2/w0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lz0/n;I)V
    .locals 2

    .line 1
    const v0, 0x4af006c4    # 7865186.0f

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lz0/q;->A()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 26
    .line 27
    if-ne v0, v1, :cond_2

    .line 28
    .line 29
    sget-object v0, LZ2/w0$b;->a:LZ2/w0$b;

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_2
    check-cast v0, Lvi/g;

    .line 35
    .line 36
    check-cast v0, Loi/a;

    .line 37
    .line 38
    const v1, -0x428332f6

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v1}, Lz0/q;->z(I)V

    .line 42
    .line 43
    .line 44
    const v1, 0x7076b8d0

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v1}, Lz0/q;->z(I)V

    .line 48
    .line 49
    .line 50
    iget-object v1, p0, Lz0/q;->a:Lp/b;

    .line 51
    .line 52
    instance-of v1, v1, LX2/b;

    .line 53
    .line 54
    if-eqz v1, :cond_5

    .line 55
    .line 56
    invoke-virtual {p0}, Lz0/q;->l()V

    .line 57
    .line 58
    .line 59
    iget-boolean v1, p0, Lz0/q;->S:Z

    .line 60
    .line 61
    if-eqz v1, :cond_3

    .line 62
    .line 63
    new-instance v1, LZ2/w0$a;

    .line 64
    .line 65
    invoke-direct {v1, v0}, LZ2/w0$a;-><init>(Loi/a;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v1}, Lz0/q;->H(Loi/a;)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_3
    invoke-virtual {p0}, Lz0/q;->r()V

    .line 73
    .line 74
    .line 75
    :goto_1
    const/4 v0, 0x1

    .line 76
    const/4 v1, 0x0

    .line 77
    invoke-static {p0, v0, v1, v1}, LF9/k;->g(Lz0/q;ZZZ)V

    .line 78
    .line 79
    .line 80
    :goto_2
    invoke-virtual {p0}, Lz0/q;->a0()Lz0/S0;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    if-eqz p0, :cond_4

    .line 85
    .line 86
    new-instance v0, LZ2/v0;

    .line 87
    .line 88
    invoke-direct {v0, p1}, LZ2/v0;-><init>(I)V

    .line 89
    .line 90
    .line 91
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 92
    .line 93
    :cond_4
    return-void

    .line 94
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 95
    .line 96
    .line 97
    const/4 p0, 0x0

    .line 98
    throw p0
.end method

.method public static final b(LX2/k;)Z
    .locals 2

    .line 1
    instance-of v0, p0, LZ2/O;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    instance-of v0, p0, LX2/p;

    .line 8
    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    check-cast p0, LX2/p;

    .line 12
    .line 13
    iget-object p0, p0, LX2/p;->c:Ljava/util/ArrayList;

    .line 14
    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, LX2/k;

    .line 39
    .line 40
    invoke-static {v0}, LZ2/w0;->b(LX2/k;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    return v1

    .line 47
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 48
    return p0
.end method
