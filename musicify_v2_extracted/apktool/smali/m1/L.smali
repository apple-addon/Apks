.class public final Lm1/L;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LH0/h;Lm1/a0;Lz0/n;I)V
    .locals 7
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    const v0, -0x63243d80

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    invoke-virtual {p3, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int/2addr v0, p4

    .line 18
    invoke-virtual {p3, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/16 v1, 0x100

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v1, 0x80

    .line 28
    .line 29
    :goto_1
    or-int/2addr v0, v1

    .line 30
    and-int/lit16 v1, v0, 0x93

    .line 31
    .line 32
    const/16 v2, 0x92

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-eq v1, v2, :cond_2

    .line 36
    .line 37
    move v1, v3

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/4 v1, 0x0

    .line 40
    :goto_2
    and-int/2addr v0, v3

    .line 41
    invoke-virtual {p3, v0, v1}, Lz0/q;->s(IZ)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_5

    .line 46
    .line 47
    invoke-interface {p3}, Lz0/n;->K()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-static {p0, p3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {p3}, Lz0/q;->T()Lz0/J0;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    sget-object v4, Lo1/E;->v0:Lo1/E$a;

    .line 64
    .line 65
    invoke-virtual {p3}, Lz0/q;->G()V

    .line 66
    .line 67
    .line 68
    iget-boolean v5, p3, Lz0/q;->S:Z

    .line 69
    .line 70
    if-eqz v5, :cond_3

    .line 71
    .line 72
    invoke-virtual {p3, v4}, Lz0/q;->H(Loi/a;)V

    .line 73
    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_3
    invoke-virtual {p3}, Lz0/q;->r()V

    .line 77
    .line 78
    .line 79
    :goto_3
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 80
    .line 81
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 85
    .line 86
    invoke-static {p2, v4, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 87
    .line 88
    .line 89
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 90
    .line 91
    invoke-static {v2, v4, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 92
    .line 93
    .line 94
    iget-boolean v2, p3, Lz0/q;->S:Z

    .line 95
    .line 96
    if-eqz v2, :cond_4

    .line 97
    .line 98
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 99
    .line 100
    new-instance v4, Loa/u;

    .line 101
    .line 102
    sget-object v5, Lm1/H;->a:Lm1/H;

    .line 103
    .line 104
    const/4 v6, 0x1

    .line 105
    invoke-direct {v4, v5, v6}, Loa/u;-><init>(Lai/f;I)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p3, v2, v4}, Lz0/q;->a(Ljava/lang/Object;Loi/p;)V

    .line 109
    .line 110
    .line 111
    :cond_4
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 112
    .line 113
    invoke-static {p3, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 114
    .line 115
    .line 116
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 117
    .line 118
    invoke-static {v1, v2, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 126
    .line 127
    invoke-static {p3, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 128
    .line 129
    .line 130
    const/4 v0, 0x6

    .line 131
    invoke-static {v0, p1, p3, v3}, LI/B0;->g(ILH0/h;Lz0/q;Z)V

    .line 132
    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_5
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 136
    .line 137
    .line 138
    :goto_4
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 139
    .line 140
    .line 141
    move-result-object p3

    .line 142
    if-eqz p3, :cond_6

    .line 143
    .line 144
    new-instance v0, Lm1/I;

    .line 145
    .line 146
    invoke-direct {v0, p0, p1, p2, p4}, Lm1/I;-><init>(LO0/i;LH0/h;Lm1/a0;I)V

    .line 147
    .line 148
    .line 149
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 150
    .line 151
    :cond_6
    return-void
.end method
