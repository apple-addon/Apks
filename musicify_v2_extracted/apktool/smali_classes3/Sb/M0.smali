.class public final LSb/M0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(JLz0/n;I)V
    .locals 9

    .line 1
    const v0, 0x2cc65ab1

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    invoke-virtual {v6, p0, p1}, Lz0/q;->f(J)Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const/4 v0, 0x2

    .line 13
    const/4 v1, 0x4

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    move p2, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move p2, v0

    .line 19
    :goto_0
    or-int/2addr p2, p3

    .line 20
    and-int/lit8 v2, p2, 0x3

    .line 21
    .line 22
    if-ne v2, v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 32
    .line 33
    .line 34
    goto :goto_3

    .line 35
    :cond_2
    :goto_1
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 36
    .line 37
    sget v2, LSb/J0;->a:F

    .line 38
    .line 39
    invoke-static {v0, v2}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const v0, -0x19bb8b9e

    .line 44
    .line 45
    .line 46
    invoke-virtual {v6, v0}, Lz0/q;->P(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 54
    .line 55
    if-ne v0, v3, :cond_3

    .line 56
    .line 57
    new-instance v0, LQ7/b;

    .line 58
    .line 59
    const/4 v4, 0x2

    .line 60
    invoke-direct {v0, v4}, LQ7/b;-><init>(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v6, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :cond_3
    check-cast v0, Loi/l;

    .line 67
    .line 68
    const/4 v4, 0x0

    .line 69
    const v5, -0x19bb6fcf

    .line 70
    .line 71
    .line 72
    invoke-static {v5, v6, v4}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    if-ne v5, v3, :cond_4

    .line 77
    .line 78
    new-instance v5, LSa/T;

    .line 79
    .line 80
    const/4 v7, 0x1

    .line 81
    invoke-direct {v5, v7}, LSa/T;-><init>(I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v6, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    :cond_4
    check-cast v5, Loi/l;

    .line 88
    .line 89
    invoke-virtual {v6, v4}, Lz0/q;->Y(Z)V

    .line 90
    .line 91
    .line 92
    const v7, -0x19bb839c

    .line 93
    .line 94
    .line 95
    invoke-virtual {v6, v7}, Lz0/q;->P(I)V

    .line 96
    .line 97
    .line 98
    and-int/lit8 p2, p2, 0xe

    .line 99
    .line 100
    if-ne p2, v1, :cond_5

    .line 101
    .line 102
    const/4 p2, 0x1

    .line 103
    goto :goto_2

    .line 104
    :cond_5
    move p2, v4

    .line 105
    :goto_2
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    if-nez p2, :cond_6

    .line 110
    .line 111
    if-ne v1, v3, :cond_7

    .line 112
    .line 113
    :cond_6
    new-instance v1, LSb/K0;

    .line 114
    .line 115
    invoke-direct {v1, p0, p1}, LSb/K0;-><init>(J)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v6, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    :cond_7
    check-cast v1, Loi/l;

    .line 122
    .line 123
    invoke-virtual {v6, v4}, Lz0/q;->Y(Z)V

    .line 124
    .line 125
    .line 126
    const/4 v8, 0x4

    .line 127
    const/4 v3, 0x0

    .line 128
    const/16 v7, 0xc36

    .line 129
    .line 130
    move-object v4, v5

    .line 131
    move-object v5, v1

    .line 132
    move-object v1, v0

    .line 133
    invoke-static/range {v1 .. v8}, LR1/e;->a(Loi/l;LO0/i;Loi/l;Loi/l;Loi/l;Lz0/n;II)V

    .line 134
    .line 135
    .line 136
    :goto_3
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    if-eqz p2, :cond_8

    .line 141
    .line 142
    new-instance v0, LSb/L0;

    .line 143
    .line 144
    invoke-direct {v0, p0, p1, p3}, LSb/L0;-><init>(JI)V

    .line 145
    .line 146
    .line 147
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 148
    .line 149
    :cond_8
    return-void
.end method
