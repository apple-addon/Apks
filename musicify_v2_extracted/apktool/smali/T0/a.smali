.class public final LT0/a;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LT0/J;ILoi/l;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LT0/J;",
            "I",
            "Loi/l<",
            "-",
            "Lm1/g$a;",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO0/i$c;->a:LO0/i$c;

    .line 2
    .line 3
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "visitAncestors called on an unattached node"

    .line 8
    .line 9
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LO0/i$c;->a:LO0/i$c;

    .line 13
    .line 14
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 15
    .line 16
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    :goto_0
    const/4 v2, 0x1

    .line 21
    const/4 v3, 0x0

    .line 22
    if-eqz v1, :cond_b

    .line 23
    .line 24
    iget-object v4, v1, Lo1/E;->i0:Lo1/b0;

    .line 25
    .line 26
    iget-object v4, v4, Lo1/b0;->f:LO0/i$c;

    .line 27
    .line 28
    iget v4, v4, LO0/i$c;->d:I

    .line 29
    .line 30
    and-int/lit16 v4, v4, 0x400

    .line 31
    .line 32
    if-eqz v4, :cond_9

    .line 33
    .line 34
    :goto_1
    if-eqz v0, :cond_9

    .line 35
    .line 36
    iget v4, v0, LO0/i$c;->c:I

    .line 37
    .line 38
    and-int/lit16 v4, v4, 0x400

    .line 39
    .line 40
    if-eqz v4, :cond_8

    .line 41
    .line 42
    move-object v4, v0

    .line 43
    move-object v5, v3

    .line 44
    :goto_2
    if-eqz v4, :cond_8

    .line 45
    .line 46
    instance-of v6, v4, LT0/J;

    .line 47
    .line 48
    if-eqz v6, :cond_1

    .line 49
    .line 50
    goto :goto_5

    .line 51
    :cond_1
    iget v6, v4, LO0/i$c;->c:I

    .line 52
    .line 53
    and-int/lit16 v6, v6, 0x400

    .line 54
    .line 55
    if-eqz v6, :cond_7

    .line 56
    .line 57
    instance-of v6, v4, Lo1/m;

    .line 58
    .line 59
    if-eqz v6, :cond_7

    .line 60
    .line 61
    move-object v6, v4

    .line 62
    check-cast v6, Lo1/m;

    .line 63
    .line 64
    iget-object v6, v6, Lo1/m;->M:LO0/i$c;

    .line 65
    .line 66
    const/4 v7, 0x0

    .line 67
    move v8, v7

    .line 68
    :goto_3
    if-eqz v6, :cond_6

    .line 69
    .line 70
    iget v9, v6, LO0/i$c;->c:I

    .line 71
    .line 72
    and-int/lit16 v9, v9, 0x400

    .line 73
    .line 74
    if-eqz v9, :cond_5

    .line 75
    .line 76
    add-int/lit8 v8, v8, 0x1

    .line 77
    .line 78
    if-ne v8, v2, :cond_2

    .line 79
    .line 80
    move-object v4, v6

    .line 81
    goto :goto_4

    .line 82
    :cond_2
    if-nez v5, :cond_3

    .line 83
    .line 84
    new-instance v5, LB0/c;

    .line 85
    .line 86
    const/16 v9, 0x10

    .line 87
    .line 88
    new-array v9, v9, [LO0/i$c;

    .line 89
    .line 90
    invoke-direct {v5, v7, v9}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    :cond_3
    if-eqz v4, :cond_4

    .line 94
    .line 95
    invoke-virtual {v5, v4}, LB0/c;->e(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    move-object v4, v3

    .line 99
    :cond_4
    invoke-virtual {v5, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    :cond_5
    :goto_4
    iget-object v6, v6, LO0/i$c;->f:LO0/i$c;

    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_6
    if-ne v8, v2, :cond_7

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_7
    invoke-static {v5}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    goto :goto_2

    .line 113
    :cond_8
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_9
    invoke-virtual {v1}, Lo1/E;->H()Lo1/E;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    if-eqz v1, :cond_a

    .line 121
    .line 122
    iget-object v0, v1, Lo1/E;->i0:Lo1/b0;

    .line 123
    .line 124
    if-eqz v0, :cond_a

    .line 125
    .line 126
    iget-object v0, v0, Lo1/b0;->e:Lo1/I0;

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_a
    move-object v0, v3

    .line 130
    goto :goto_0

    .line 131
    :cond_b
    move-object v4, v3

    .line 132
    :goto_5
    check-cast v4, LT0/J;

    .line 133
    .line 134
    if-eqz v4, :cond_c

    .line 135
    .line 136
    invoke-virtual {v4}, LT0/J;->v2()Lm1/g;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-virtual {p0}, LT0/J;->v2()Lm1/g;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-eqz v0, :cond_c

    .line 149
    .line 150
    goto :goto_8

    .line 151
    :cond_c
    invoke-virtual {p0}, LT0/J;->v2()Lm1/g;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    if-eqz p0, :cond_13

    .line 156
    .line 157
    const/4 v0, 0x5

    .line 158
    if-ne p1, v0, :cond_d

    .line 159
    .line 160
    :goto_6
    move v2, v0

    .line 161
    goto :goto_7

    .line 162
    :cond_d
    const/4 v0, 0x6

    .line 163
    if-ne p1, v0, :cond_e

    .line 164
    .line 165
    goto :goto_6

    .line 166
    :cond_e
    const/4 v0, 0x3

    .line 167
    if-ne p1, v0, :cond_f

    .line 168
    .line 169
    goto :goto_6

    .line 170
    :cond_f
    const/4 v0, 0x4

    .line 171
    if-ne p1, v0, :cond_10

    .line 172
    .line 173
    goto :goto_6

    .line 174
    :cond_10
    const/4 v0, 0x2

    .line 175
    if-ne p1, v2, :cond_11

    .line 176
    .line 177
    goto :goto_6

    .line 178
    :cond_11
    if-ne p1, v0, :cond_12

    .line 179
    .line 180
    :goto_7
    invoke-interface {p0, p2, v2}, Lm1/g;->X0(Loi/l;I)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    return-object p0

    .line 185
    :cond_12
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 186
    .line 187
    const-string p1, "Unsupported direction for beyond bounds layout"

    .line 188
    .line 189
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    throw p0

    .line 193
    :cond_13
    :goto_8
    return-object v3
.end method
