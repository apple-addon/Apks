.class public final Lg3/D;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LX2/s;Lz0/n;I)V
    .locals 3

    .line 1
    const v0, 0x524845ee

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x2

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v0, v1

    .line 18
    :goto_0
    or-int/2addr v0, p2

    .line 19
    and-int/lit8 v0, v0, 0x3

    .line 20
    .line 21
    if-ne v0, v1, :cond_2

    .line 22
    .line 23
    invoke-virtual {p1}, Lz0/q;->j()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_3

    .line 34
    :cond_2
    :goto_1
    const v0, 0x6e3c21fe

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Lz0/q;->z(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Lz0/q;->A()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 45
    .line 46
    if-ne v0, v1, :cond_3

    .line 47
    .line 48
    sget-object v0, Lg3/C;->a:Lg3/C;

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_3
    check-cast v0, Lvi/g;

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-virtual {p1, v1}, Lz0/q;->Y(Z)V

    .line 57
    .line 58
    .line 59
    check-cast v0, Loi/a;

    .line 60
    .line 61
    const v2, -0x428332f6

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v2}, Lz0/q;->z(I)V

    .line 65
    .line 66
    .line 67
    const v2, 0x7076b8d0

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v2}, Lz0/q;->z(I)V

    .line 71
    .line 72
    .line 73
    iget-object v2, p1, Lz0/q;->a:Lp/b;

    .line 74
    .line 75
    instance-of v2, v2, LX2/b;

    .line 76
    .line 77
    if-eqz v2, :cond_6

    .line 78
    .line 79
    invoke-virtual {p1}, Lz0/q;->l()V

    .line 80
    .line 81
    .line 82
    iget-boolean v2, p1, Lz0/q;->S:Z

    .line 83
    .line 84
    if-eqz v2, :cond_4

    .line 85
    .line 86
    new-instance v2, LX2/t;

    .line 87
    .line 88
    invoke-direct {v2, v0}, LX2/t;-><init>(Loi/a;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, v2}, Lz0/q;->H(Loi/a;)V

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_4
    invoke-virtual {p1}, Lz0/q;->r()V

    .line 96
    .line 97
    .line 98
    :goto_2
    new-instance v0, LQ7/c;

    .line 99
    .line 100
    const/4 v2, 0x2

    .line 101
    invoke-direct {v0, v2}, LQ7/c;-><init>(I)V

    .line 102
    .line 103
    .line 104
    invoke-static {p0, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 105
    .line 106
    .line 107
    const/4 v0, 0x1

    .line 108
    invoke-virtual {p1, v0}, Lz0/q;->Y(Z)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, v1}, Lz0/q;->Y(Z)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, v1}, Lz0/q;->Y(Z)V

    .line 115
    .line 116
    .line 117
    :goto_3
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    if-eqz p1, :cond_5

    .line 122
    .line 123
    new-instance v0, Lcom/apple/android/music/library3/N;

    .line 124
    .line 125
    const/4 v1, 0x1

    .line 126
    invoke-direct {v0, p2, v1, p0}, Lcom/apple/android/music/library3/N;-><init>(IILjava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 130
    .line 131
    :cond_5
    return-void

    .line 132
    :cond_6
    invoke-static {}, LNj/K;->g()V

    .line 133
    .line 134
    .line 135
    const/4 p0, 0x0

    .line 136
    throw p0
.end method
