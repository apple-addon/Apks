.class public final Lp0/c0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LH0/h;Lz0/n;I)V
    .locals 7

    .line 1
    const v0, -0x6e8e8303

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    :goto_0
    or-int/2addr v0, p3

    .line 18
    and-int/lit8 v1, v0, 0x13

    .line 19
    .line 20
    const/16 v2, 0x12

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    if-eq v1, v2, :cond_1

    .line 24
    .line 25
    move v1, v3

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/4 v1, 0x0

    .line 28
    :goto_1
    and-int/2addr v0, v3

    .line 29
    invoke-virtual {p2, v0, v1}, Lz0/q;->s(IZ)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_4

    .line 34
    .line 35
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 40
    .line 41
    if-ne v0, v1, :cond_2

    .line 42
    .line 43
    sget-object v0, Lp0/b0;->a:Lp0/b0;

    .line 44
    .line 45
    invoke-virtual {p2, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    :cond_2
    check-cast v0, Lm1/a0;

    .line 49
    .line 50
    iget-wide v1, p2, Lz0/q;->T:J

    .line 51
    .line 52
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    invoke-virtual {p2}, Lz0/q;->T()Lz0/J0;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-static {p0, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 65
    .line 66
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 70
    .line 71
    invoke-virtual {p2}, Lz0/q;->G()V

    .line 72
    .line 73
    .line 74
    iget-boolean v6, p2, Lz0/q;->S:Z

    .line 75
    .line 76
    if-eqz v6, :cond_3

    .line 77
    .line 78
    invoke-virtual {p2, v5}, Lz0/q;->H(Loi/a;)V

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_3
    invoke-virtual {p2}, Lz0/q;->r()V

    .line 83
    .line 84
    .line 85
    :goto_2
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 86
    .line 87
    invoke-static {v0, v5, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 88
    .line 89
    .line 90
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 91
    .line 92
    invoke-static {v2, v0, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 93
    .line 94
    .line 95
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 100
    .line 101
    invoke-static {p2, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 102
    .line 103
    .line 104
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 105
    .line 106
    invoke-static {p2, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 107
    .line 108
    .line 109
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 110
    .line 111
    invoke-static {v4, v0, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 112
    .line 113
    .line 114
    const/4 v0, 0x6

    .line 115
    invoke-static {v0, p1, p2, v3}, LI/B0;->g(ILH0/h;Lz0/q;Z)V

    .line 116
    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_4
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 120
    .line 121
    .line 122
    :goto_3
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    if-eqz p2, :cond_5

    .line 127
    .line 128
    new-instance v0, Lcom/apple/android/music/library3/i;

    .line 129
    .line 130
    const/4 v1, 0x2

    .line 131
    invoke-direct {v0, p0, p1, p3, v1}, Lcom/apple/android/music/library3/i;-><init>(Ljava/lang/Object;Lai/f;II)V

    .line 132
    .line 133
    .line 134
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 135
    .line 136
    :cond_5
    return-void
.end method
