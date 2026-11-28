.class public final Lg3/f;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V
    .locals 8

    .line 1
    const v0, 0xd8870fc

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v0, p5, 0x1

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    or-int/lit8 v1, p4, 0x6

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-virtual {p3, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v1, 0x2

    .line 24
    :goto_0
    or-int/2addr v1, p4

    .line 25
    :goto_1
    and-int/lit8 v2, p5, 0x2

    .line 26
    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    or-int/lit8 v1, v1, 0x30

    .line 30
    .line 31
    goto :goto_3

    .line 32
    :cond_2
    invoke-virtual {p3, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_3

    .line 37
    .line 38
    const/16 v3, 0x20

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_3
    const/16 v3, 0x10

    .line 42
    .line 43
    :goto_2
    or-int/2addr v1, v3

    .line 44
    :goto_3
    and-int/lit16 v1, v1, 0x93

    .line 45
    .line 46
    const/16 v3, 0x92

    .line 47
    .line 48
    if-ne v1, v3, :cond_5

    .line 49
    .line 50
    invoke-virtual {p3}, Lz0/q;->j()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_4

    .line 55
    .line 56
    goto :goto_5

    .line 57
    :cond_4
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 58
    .line 59
    .line 60
    :goto_4
    move-object v3, p0

    .line 61
    move-object v4, p1

    .line 62
    goto :goto_7

    .line 63
    :cond_5
    :goto_5
    if-eqz v0, :cond_6

    .line 64
    .line 65
    sget-object p0, LX2/s$a;->a:LX2/s$a;

    .line 66
    .line 67
    :cond_6
    if-eqz v2, :cond_7

    .line 68
    .line 69
    sget-object p1, Lg3/a;->c:Lg3/a;

    .line 70
    .line 71
    :cond_7
    const v0, 0x6e3c21fe

    .line 72
    .line 73
    .line 74
    invoke-virtual {p3, v0}, Lz0/q;->z(I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 82
    .line 83
    if-ne v0, v1, :cond_8

    .line 84
    .line 85
    sget-object v0, Lg3/e;->a:Lg3/e;

    .line 86
    .line 87
    invoke-virtual {p3, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :cond_8
    check-cast v0, Lvi/g;

    .line 91
    .line 92
    const/4 v1, 0x0

    .line 93
    invoke-virtual {p3, v1}, Lz0/q;->Y(Z)V

    .line 94
    .line 95
    .line 96
    check-cast v0, Loi/a;

    .line 97
    .line 98
    const v2, -0x28c122f7

    .line 99
    .line 100
    .line 101
    invoke-virtual {p3, v2}, Lz0/q;->z(I)V

    .line 102
    .line 103
    .line 104
    const v2, -0x20ad3f64

    .line 105
    .line 106
    .line 107
    invoke-virtual {p3, v2}, Lz0/q;->z(I)V

    .line 108
    .line 109
    .line 110
    iget-object v2, p3, Lz0/q;->a:Lp/b;

    .line 111
    .line 112
    instance-of v2, v2, LX2/b;

    .line 113
    .line 114
    if-eqz v2, :cond_b

    .line 115
    .line 116
    invoke-virtual {p3}, Lz0/q;->l()V

    .line 117
    .line 118
    .line 119
    iget-boolean v2, p3, Lz0/q;->S:Z

    .line 120
    .line 121
    if-eqz v2, :cond_9

    .line 122
    .line 123
    invoke-virtual {p3, v0}, Lz0/q;->H(Loi/a;)V

    .line 124
    .line 125
    .line 126
    goto :goto_6

    .line 127
    :cond_9
    invoke-virtual {p3}, Lz0/q;->r()V

    .line 128
    .line 129
    .line 130
    :goto_6
    new-instance v0, Lg3/b;

    .line 131
    .line 132
    const/4 v2, 0x0

    .line 133
    invoke-direct {v0, v2}, Lg3/b;-><init>(I)V

    .line 134
    .line 135
    .line 136
    invoke-static {p0, v0, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 137
    .line 138
    .line 139
    new-instance v0, Lg3/c;

    .line 140
    .line 141
    const/4 v2, 0x0

    .line 142
    invoke-direct {v0, v2}, Lg3/c;-><init>(I)V

    .line 143
    .line 144
    .line 145
    invoke-static {p1, v0, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 146
    .line 147
    .line 148
    const/4 v0, 0x6

    .line 149
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-virtual {p2, p3, v0}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    const/4 v0, 0x1

    .line 157
    invoke-virtual {p3, v0}, Lz0/q;->Y(Z)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p3, v1}, Lz0/q;->Y(Z)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p3, v1}, Lz0/q;->Y(Z)V

    .line 164
    .line 165
    .line 166
    goto :goto_4

    .line 167
    :goto_7
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    if-eqz p0, :cond_a

    .line 172
    .line 173
    new-instance v2, Lg3/d;

    .line 174
    .line 175
    move-object v5, p2

    .line 176
    move v6, p4

    .line 177
    move v7, p5

    .line 178
    invoke-direct/range {v2 .. v7}, Lg3/d;-><init>(LX2/s;Lg3/a;LH0/h;II)V

    .line 179
    .line 180
    .line 181
    iput-object v2, p0, Lz0/S0;->d:Loi/p;

    .line 182
    .line 183
    :cond_a
    return-void

    .line 184
    :cond_b
    invoke-static {}, LNj/K;->g()V

    .line 185
    .line 186
    .line 187
    const/4 p0, 0x0

    .line 188
    throw p0
.end method
