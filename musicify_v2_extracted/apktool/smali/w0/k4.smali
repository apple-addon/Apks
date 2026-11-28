.class public final Lw0/k4;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:LI/R0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/16 v0, 0x16

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lw0/k4;->a:F

    .line 5
    .line 6
    sget-object v0, LI/D;->a:LI/w;

    .line 7
    .line 8
    const/16 v1, 0x12c

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x2

    .line 12
    invoke-static {v1, v2, v0, v3}, LI/m;->f(IILI/B;I)LI/R0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lw0/k4;->b:LI/R0;

    .line 17
    .line 18
    return-void
.end method

.method public static final a(LH0/h;Lz0/n;I)V
    .locals 9

    .line 1
    const v0, 0x3d9bae7c

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v7

    .line 8
    and-int/lit8 p1, p2, 0x13

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    const/16 v1, 0x12

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    if-eq p1, v1, :cond_0

    .line 15
    .line 16
    move p1, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move p1, v2

    .line 19
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 20
    .line 21
    invoke-virtual {v7, v1, p1}, Lz0/q;->s(IZ)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_4

    .line 26
    .line 27
    const p1, 0x7f14066a

    .line 28
    .line 29
    .line 30
    invoke-static {v7, p1}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    sget-object v1, LO0/c$a;->n:LO0/e$a;

    .line 35
    .line 36
    new-instance v3, LS/e0;

    .line 37
    .line 38
    invoke-direct {v3, v1}, LS/e0;-><init>(LO0/e$a;)V

    .line 39
    .line 40
    .line 41
    sget-object v1, LO0/c$a;->a:LO0/e;

    .line 42
    .line 43
    invoke-static {v1, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v7}, Lz0/n;->K()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-static {v3, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 60
    .line 61
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 65
    .line 66
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 67
    .line 68
    .line 69
    iget-boolean v6, v7, Lz0/q;->S:Z

    .line 70
    .line 71
    if-eqz v6, :cond_1

    .line 72
    .line 73
    invoke-virtual {v7, v5}, Lz0/q;->H(Loi/a;)V

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_1
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 78
    .line 79
    .line 80
    :goto_1
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 81
    .line 82
    invoke-static {v1, v5, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 83
    .line 84
    .line 85
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 86
    .line 87
    invoke-static {v4, v1, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 88
    .line 89
    .line 90
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 91
    .line 92
    iget-boolean v4, v7, Lz0/q;->S:Z

    .line 93
    .line 94
    if-nez v4, :cond_2

    .line 95
    .line 96
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    if-nez v4, :cond_3

    .line 109
    .line 110
    :cond_2
    invoke-static {v2, v7, v2, v1}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 111
    .line 112
    .line 113
    :cond_3
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 114
    .line 115
    invoke-static {v3, v1, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 116
    .line 117
    .line 118
    invoke-static {v7}, Lw0/V5;->a(Lz0/n;)Lw0/d6;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    new-instance v2, Lw0/j4;

    .line 123
    .line 124
    invoke-direct {v2, p1}, Lw0/j4;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    const p1, 0x7ac6d537

    .line 128
    .line 129
    .line 130
    invoke-static {p1, v0, v2, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-static {v7}, Lw0/c6;->c(Lz0/n;)Lw0/i6;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    const/4 v4, 0x0

    .line 139
    const/4 v5, 0x0

    .line 140
    const v8, 0x6000030

    .line 141
    .line 142
    .line 143
    move-object v6, p0

    .line 144
    invoke-static/range {v1 .. v8}, Lw0/c6;->b(Lw0/d6;LH0/h;Lw0/i6;LO0/i$a;ZLH0/h;Lz0/n;I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v7, v0}, Lz0/q;->Y(Z)V

    .line 148
    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_4
    move-object v6, p0

    .line 152
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 153
    .line 154
    .line 155
    :goto_2
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    if-eqz p0, :cond_5

    .line 160
    .line 161
    new-instance p1, Lq0/b0;

    .line 162
    .line 163
    invoke-direct {p1, v6, p2}, Lq0/b0;-><init>(LH0/h;I)V

    .line 164
    .line 165
    .line 166
    iput-object p1, p0, Lz0/S0;->d:Loi/p;

    .line 167
    .line 168
    :cond_5
    return-void
.end method
