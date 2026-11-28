.class public final LQ9/a;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Lz0/n;I)V
    .locals 11

    .line 1
    const-string v0, "modifier"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x4bec5e25

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v8

    .line 13
    and-int/lit8 p1, p2, 0x3

    .line 14
    .line 15
    const/4 v0, 0x2

    .line 16
    if-ne p1, v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 26
    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_1
    :goto_0
    sget-object p1, La0/h;->a:La0/g;

    .line 30
    .line 31
    invoke-static {p0, p1}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-static {v0, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget-wide v1, v8, Lz0/q;->T:J

    .line 43
    .line 44
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {p1, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 62
    .line 63
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 64
    .line 65
    .line 66
    iget-boolean v4, v8, Lz0/q;->S:Z

    .line 67
    .line 68
    if-eqz v4, :cond_2

    .line 69
    .line 70
    invoke-virtual {v8, v3}, Lz0/q;->H(Loi/a;)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_2
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 75
    .line 76
    .line 77
    :goto_1
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 78
    .line 79
    invoke-static {v0, v3, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 80
    .line 81
    .line 82
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 83
    .line 84
    invoke-static {v2, v0, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 85
    .line 86
    .line 87
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 92
    .line 93
    invoke-static {v8, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 94
    .line 95
    .line 96
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 97
    .line 98
    invoke-static {v8, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 99
    .line 100
    .line 101
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 102
    .line 103
    invoke-static {p1, v0, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 104
    .line 105
    .line 106
    const p1, 0x7f08034c

    .line 107
    .line 108
    .line 109
    const/4 v0, 0x6

    .line 110
    invoke-static {p1, v8, v0}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 115
    .line 116
    const/high16 v0, 0x3f800000    # 1.0f

    .line 117
    .line 118
    invoke-static {p1, v0}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    const/4 v6, 0x0

    .line 123
    const/4 v7, 0x0

    .line 124
    const/4 v2, 0x0

    .line 125
    const/4 v4, 0x0

    .line 126
    const/4 v5, 0x0

    .line 127
    const/16 v9, 0x1b8

    .line 128
    .line 129
    const/16 v10, 0x78

    .line 130
    .line 131
    invoke-static/range {v1 .. v10}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 132
    .line 133
    .line 134
    const/4 p1, 0x1

    .line 135
    invoke-virtual {v8, p1}, Lz0/q;->Y(Z)V

    .line 136
    .line 137
    .line 138
    :goto_2
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    if-eqz p1, :cond_3

    .line 143
    .line 144
    new-instance v0, LI/N;

    .line 145
    .line 146
    const/4 v1, 0x2

    .line 147
    invoke-direct {v0, p2, v1, p0}, LI/N;-><init>(IILjava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 151
    .line 152
    :cond_3
    return-void
.end method
