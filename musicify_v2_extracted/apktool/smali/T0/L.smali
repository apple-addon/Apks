.class public final LT0/L;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LT0/L$a;
    }
.end annotation


# direct methods
.method public static final a(LT0/J;)LT0/J;
    .locals 1

    .line 1
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lo1/q0;->getFocusOwner()LT0/r;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0}, LT0/r;->f()LT0/J;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public static final b(LT0/J;)LU0/d;
    .locals 3

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    sget-object v1, LU0/d;->e:LU0/d;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, LO0/i$c;->h:Lo1/d0;

    .line 9
    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    invoke-static {v0}, LGj/a;->m(Lm1/A;)Lm1/A;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lm1/A;->b()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    :goto_0
    if-nez v0, :cond_2

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    invoke-virtual {p0, v0}, LT0/J;->u2(Lm1/A;)LU0/d;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_3
    :goto_1
    return-object v1
.end method

.method public static final c(LT0/J;)LT0/J;
    .locals 9

    .line 1
    iget-object v0, p0, LO0/i$c;->a:LO0/i$c;

    .line 2
    .line 3
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto/16 :goto_6

    .line 9
    .line 10
    :cond_0
    if-nez v0, :cond_1

    .line 11
    .line 12
    const-string v0, "visitChildren called on an unattached node"

    .line 13
    .line 14
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    new-instance v0, LB0/c;

    .line 18
    .line 19
    const/16 v2, 0x10

    .line 20
    .line 21
    new-array v3, v2, [LO0/i$c;

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    invoke-direct {v0, v4, v3}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, LO0/i$c;->a:LO0/i$c;

    .line 28
    .line 29
    iget-object v3, p0, LO0/i$c;->f:LO0/i$c;

    .line 30
    .line 31
    if-nez v3, :cond_2

    .line 32
    .line 33
    invoke-static {v0, p0}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-virtual {v0, v3}, LB0/c;->e(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :cond_3
    :goto_0
    iget p0, v0, LB0/c;->c:I

    .line 41
    .line 42
    if-eqz p0, :cond_f

    .line 43
    .line 44
    add-int/lit8 p0, p0, -0x1

    .line 45
    .line 46
    invoke-virtual {v0, p0}, LB0/c;->t(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, LO0/i$c;

    .line 51
    .line 52
    iget v3, p0, LO0/i$c;->d:I

    .line 53
    .line 54
    and-int/lit16 v3, v3, 0x400

    .line 55
    .line 56
    if-nez v3, :cond_4

    .line 57
    .line 58
    invoke-static {v0, p0}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_4
    :goto_1
    if-eqz p0, :cond_3

    .line 63
    .line 64
    iget v3, p0, LO0/i$c;->c:I

    .line 65
    .line 66
    and-int/lit16 v3, v3, 0x400

    .line 67
    .line 68
    if-eqz v3, :cond_e

    .line 69
    .line 70
    move-object v3, v1

    .line 71
    :goto_2
    if-eqz p0, :cond_3

    .line 72
    .line 73
    instance-of v5, p0, LT0/J;

    .line 74
    .line 75
    const/4 v6, 0x1

    .line 76
    if-eqz v5, :cond_7

    .line 77
    .line 78
    check-cast p0, LT0/J;

    .line 79
    .line 80
    iget-object v5, p0, LO0/i$c;->a:LO0/i$c;

    .line 81
    .line 82
    iget-boolean v5, v5, LO0/i$c;->H:Z

    .line 83
    .line 84
    if-eqz v5, :cond_d

    .line 85
    .line 86
    invoke-virtual {p0}, LT0/J;->w2()LT0/H;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    sget-object v7, LT0/L$a;->b:[I

    .line 91
    .line 92
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    aget v5, v7, v5

    .line 97
    .line 98
    if-eq v5, v6, :cond_6

    .line 99
    .line 100
    const/4 v6, 0x2

    .line 101
    if-eq v5, v6, :cond_6

    .line 102
    .line 103
    const/4 v6, 0x3

    .line 104
    if-eq v5, v6, :cond_6

    .line 105
    .line 106
    const/4 p0, 0x4

    .line 107
    if-ne v5, p0, :cond_5

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_5
    new-instance p0, Lai/n;

    .line 111
    .line 112
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 113
    .line 114
    .line 115
    throw p0

    .line 116
    :cond_6
    return-object p0

    .line 117
    :cond_7
    iget v5, p0, LO0/i$c;->c:I

    .line 118
    .line 119
    and-int/lit16 v5, v5, 0x400

    .line 120
    .line 121
    if-eqz v5, :cond_d

    .line 122
    .line 123
    instance-of v5, p0, Lo1/m;

    .line 124
    .line 125
    if-eqz v5, :cond_d

    .line 126
    .line 127
    move-object v5, p0

    .line 128
    check-cast v5, Lo1/m;

    .line 129
    .line 130
    iget-object v5, v5, Lo1/m;->M:LO0/i$c;

    .line 131
    .line 132
    move v7, v4

    .line 133
    :goto_3
    if-eqz v5, :cond_c

    .line 134
    .line 135
    iget v8, v5, LO0/i$c;->c:I

    .line 136
    .line 137
    and-int/lit16 v8, v8, 0x400

    .line 138
    .line 139
    if-eqz v8, :cond_b

    .line 140
    .line 141
    add-int/lit8 v7, v7, 0x1

    .line 142
    .line 143
    if-ne v7, v6, :cond_8

    .line 144
    .line 145
    move-object p0, v5

    .line 146
    goto :goto_4

    .line 147
    :cond_8
    if-nez v3, :cond_9

    .line 148
    .line 149
    new-instance v3, LB0/c;

    .line 150
    .line 151
    new-array v8, v2, [LO0/i$c;

    .line 152
    .line 153
    invoke-direct {v3, v4, v8}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    :cond_9
    if-eqz p0, :cond_a

    .line 157
    .line 158
    invoke-virtual {v3, p0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    move-object p0, v1

    .line 162
    :cond_a
    invoke-virtual {v3, v5}, LB0/c;->e(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    :cond_b
    :goto_4
    iget-object v5, v5, LO0/i$c;->f:LO0/i$c;

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_c
    if-ne v7, v6, :cond_d

    .line 169
    .line 170
    goto :goto_2

    .line 171
    :cond_d
    :goto_5
    invoke-static {v3}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    goto :goto_2

    .line 176
    :cond_e
    iget-object p0, p0, LO0/i$c;->f:LO0/i$c;

    .line 177
    .line 178
    goto :goto_1

    .line 179
    :cond_f
    :goto_6
    return-object v1
.end method

.method public static final d(LT0/J;)Z
    .locals 2

    .line 1
    iget-object v0, p0, LO0/i$c;->h:Lo1/d0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lo1/d0;->M:Lo1/E;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lo1/E;->h()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, LO0/i$c;->h:Lo1/d0;

    .line 17
    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 21
    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, Lo1/E;->b()Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-ne p0, v1, :cond_0

    .line 29
    .line 30
    return v1

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return p0
.end method
