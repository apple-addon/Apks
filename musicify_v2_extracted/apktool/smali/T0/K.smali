.class public final LT0/K;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LT0/K$a;
    }
.end annotation


# direct methods
.method public static final a(LT0/J;Z)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, LT0/J;->w2()LT0/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LT0/K$a;->a:[I

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_5

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    if-eq v0, v2, :cond_4

    .line 18
    .line 19
    const/4 v2, 0x3

    .line 20
    if-eq v0, v2, :cond_1

    .line 21
    .line 22
    const/4 p0, 0x4

    .line 23
    if-ne v0, p0, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    new-instance p0, Lai/n;

    .line 27
    .line 28
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    invoke-static {p0}, LT0/L;->c(LT0/J;)LT0/J;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    invoke-static {v0, p1}, LT0/K;->a(LT0/J;Z)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    move p1, v1

    .line 44
    :goto_0
    if-eqz p1, :cond_3

    .line 45
    .line 46
    sget-object p1, LT0/H;->ActiveParent:LT0/H;

    .line 47
    .line 48
    sget-object v0, LT0/H;->Inactive:LT0/H;

    .line 49
    .line 50
    invoke-virtual {p0, p1, v0}, LT0/J;->s2(LT0/H;LT0/H;)V

    .line 51
    .line 52
    .line 53
    return v1

    .line 54
    :cond_3
    const/4 p0, 0x0

    .line 55
    return p0

    .line 56
    :cond_4
    return p1

    .line 57
    :cond_5
    :goto_1
    return v1
.end method

.method public static final b(LT0/J;I)LT0/c;
    .locals 5

    .line 1
    invoke-virtual {p0}, LT0/J;->w2()LT0/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LT0/K$a;->a:[I

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_a

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    if-eq v0, v2, :cond_9

    .line 18
    .line 19
    const/4 v2, 0x3

    .line 20
    if-eq v0, v2, :cond_1

    .line 21
    .line 22
    const/4 p0, 0x4

    .line 23
    if-ne v0, p0, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    new-instance p0, Lai/n;

    .line 27
    .line 28
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    invoke-static {p0}, LT0/L;->c(LT0/J;)LT0/J;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_8

    .line 37
    .line 38
    invoke-static {v0, p1}, LT0/K;->b(LT0/J;I)LT0/c;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sget-object v2, LT0/c;->None:LT0/c;

    .line 43
    .line 44
    if-ne v0, v2, :cond_2

    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    :cond_2
    if-nez v0, :cond_7

    .line 48
    .line 49
    iget-boolean v0, p0, LT0/J;->Q:Z

    .line 50
    .line 51
    if-nez v0, :cond_6

    .line 52
    .line 53
    iput-boolean v1, p0, LT0/J;->Q:Z

    .line 54
    .line 55
    const/4 v0, 0x0

    .line 56
    :try_start_0
    invoke-virtual {p0}, LT0/J;->t2()LT0/y;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    new-instance v3, LT0/b;

    .line 61
    .line 62
    invoke-direct {v3, p1}, LT0/b;-><init>(I)V

    .line 63
    .line 64
    .line 65
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-interface {p1}, Lo1/q0;->getFocusOwner()LT0/r;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-interface {p1}, LT0/r;->f()LT0/J;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    iget-object v1, v1, LT0/y;->k:Lkotlin/jvm/internal/n;

    .line 78
    .line 79
    invoke-interface {v1, v3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    invoke-interface {p1}, LT0/r;->f()LT0/J;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iget-boolean v1, v3, LT0/b;->b:Z

    .line 87
    .line 88
    if-eqz v1, :cond_3

    .line 89
    .line 90
    sget-object p1, LT0/A;->b:LT0/A;

    .line 91
    .line 92
    sget-object p1, LT0/c;->Cancelled:LT0/c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    .line 94
    iput-boolean v0, p0, LT0/J;->Q:Z

    .line 95
    .line 96
    return-object p1

    .line 97
    :catchall_0
    move-exception p1

    .line 98
    goto :goto_0

    .line 99
    :cond_3
    if-eq v4, p1, :cond_5

    .line 100
    .line 101
    if-eqz p1, :cond_5

    .line 102
    .line 103
    :try_start_1
    sget-object p1, LT0/A;->d:LT0/A;

    .line 104
    .line 105
    sget-object v1, LT0/A;->c:LT0/A;

    .line 106
    .line 107
    if-ne p1, v1, :cond_4

    .line 108
    .line 109
    sget-object p1, LT0/c;->Cancelled:LT0/c;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 110
    .line 111
    iput-boolean v0, p0, LT0/J;->Q:Z

    .line 112
    .line 113
    return-object p1

    .line 114
    :cond_4
    :try_start_2
    sget-object p1, LT0/c;->Redirected:LT0/c;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 115
    .line 116
    iput-boolean v0, p0, LT0/J;->Q:Z

    .line 117
    .line 118
    return-object p1

    .line 119
    :cond_5
    iput-boolean v0, p0, LT0/J;->Q:Z

    .line 120
    .line 121
    return-object v2

    .line 122
    :goto_0
    iput-boolean v0, p0, LT0/J;->Q:Z

    .line 123
    .line 124
    throw p1

    .line 125
    :cond_6
    return-object v2

    .line 126
    :cond_7
    return-object v0

    .line 127
    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 128
    .line 129
    const-string p1, "ActiveParent with no focused child"

    .line 130
    .line 131
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    throw p0

    .line 135
    :cond_9
    sget-object p0, LT0/c;->Cancelled:LT0/c;

    .line 136
    .line 137
    return-object p0

    .line 138
    :cond_a
    :goto_1
    sget-object p0, LT0/c;->None:LT0/c;

    .line 139
    .line 140
    return-object p0
.end method

.method public static final c(LT0/J;I)LT0/c;
    .locals 4

    .line 1
    iget-boolean v0, p0, LT0/J;->T:Z

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LT0/J;->T:Z

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    :try_start_0
    invoke-virtual {p0}, LT0/J;->t2()LT0/y;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, LT0/b;

    .line 14
    .line 15
    invoke-direct {v2, p1}, LT0/b;-><init>(I)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p1}, Lo1/q0;->getFocusOwner()LT0/r;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p1}, LT0/r;->f()LT0/J;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    iget-object v1, v1, LT0/y;->j:Lkotlin/jvm/internal/n;

    .line 31
    .line 32
    invoke-interface {v1, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    invoke-interface {p1}, LT0/r;->f()LT0/J;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iget-boolean v1, v2, LT0/b;->b:Z

    .line 40
    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    sget-object p1, LT0/A;->b:LT0/A;

    .line 44
    .line 45
    sget-object p1, LT0/c;->Cancelled:LT0/c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    iput-boolean v0, p0, LT0/J;->T:Z

    .line 48
    .line 49
    return-object p1

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    if-eq v3, p1, :cond_2

    .line 53
    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    :try_start_1
    sget-object p1, LT0/A;->d:LT0/A;

    .line 57
    .line 58
    sget-object v1, LT0/A;->c:LT0/A;

    .line 59
    .line 60
    if-ne p1, v1, :cond_1

    .line 61
    .line 62
    sget-object p1, LT0/c;->Cancelled:LT0/c;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    .line 64
    iput-boolean v0, p0, LT0/J;->T:Z

    .line 65
    .line 66
    return-object p1

    .line 67
    :cond_1
    :try_start_2
    sget-object p1, LT0/c;->Redirected:LT0/c;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 68
    .line 69
    iput-boolean v0, p0, LT0/J;->T:Z

    .line 70
    .line 71
    return-object p1

    .line 72
    :cond_2
    iput-boolean v0, p0, LT0/J;->T:Z

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :goto_0
    iput-boolean v0, p0, LT0/J;->T:Z

    .line 76
    .line 77
    throw p1

    .line 78
    :cond_3
    :goto_1
    sget-object p0, LT0/c;->None:LT0/c;

    .line 79
    .line 80
    return-object p0
.end method

.method public static final d(LT0/J;I)LT0/c;
    .locals 12

    .line 1
    invoke-virtual {p0}, LT0/J;->w2()LT0/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LT0/K$a;->a:[I

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_16

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    if-eq v0, v2, :cond_16

    .line 18
    .line 19
    const/4 v3, 0x3

    .line 20
    if-eq v0, v3, :cond_14

    .line 21
    .line 22
    const/4 v4, 0x4

    .line 23
    if-ne v0, v4, :cond_13

    .line 24
    .line 25
    iget-object v0, p0, LO0/i$c;->a:LO0/i$c;

    .line 26
    .line 27
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 28
    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    const-string v0, "visitAncestors called on an unattached node"

    .line 32
    .line 33
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v0, p0, LO0/i$c;->a:LO0/i$c;

    .line 37
    .line 38
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 39
    .line 40
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    :goto_0
    const/4 v5, 0x0

    .line 45
    if-eqz p0, :cond_b

    .line 46
    .line 47
    iget-object v6, p0, Lo1/E;->i0:Lo1/b0;

    .line 48
    .line 49
    iget-object v6, v6, Lo1/b0;->f:LO0/i$c;

    .line 50
    .line 51
    iget v6, v6, LO0/i$c;->d:I

    .line 52
    .line 53
    and-int/lit16 v6, v6, 0x400

    .line 54
    .line 55
    if-eqz v6, :cond_9

    .line 56
    .line 57
    :goto_1
    if-eqz v0, :cond_9

    .line 58
    .line 59
    iget v6, v0, LO0/i$c;->c:I

    .line 60
    .line 61
    and-int/lit16 v6, v6, 0x400

    .line 62
    .line 63
    if-eqz v6, :cond_8

    .line 64
    .line 65
    move-object v6, v0

    .line 66
    move-object v7, v5

    .line 67
    :goto_2
    if-eqz v6, :cond_8

    .line 68
    .line 69
    instance-of v8, v6, LT0/J;

    .line 70
    .line 71
    if-eqz v8, :cond_1

    .line 72
    .line 73
    goto :goto_5

    .line 74
    :cond_1
    iget v8, v6, LO0/i$c;->c:I

    .line 75
    .line 76
    and-int/lit16 v8, v8, 0x400

    .line 77
    .line 78
    if-eqz v8, :cond_7

    .line 79
    .line 80
    instance-of v8, v6, Lo1/m;

    .line 81
    .line 82
    if-eqz v8, :cond_7

    .line 83
    .line 84
    move-object v8, v6

    .line 85
    check-cast v8, Lo1/m;

    .line 86
    .line 87
    iget-object v8, v8, Lo1/m;->M:LO0/i$c;

    .line 88
    .line 89
    const/4 v9, 0x0

    .line 90
    move v10, v9

    .line 91
    :goto_3
    if-eqz v8, :cond_6

    .line 92
    .line 93
    iget v11, v8, LO0/i$c;->c:I

    .line 94
    .line 95
    and-int/lit16 v11, v11, 0x400

    .line 96
    .line 97
    if-eqz v11, :cond_5

    .line 98
    .line 99
    add-int/lit8 v10, v10, 0x1

    .line 100
    .line 101
    if-ne v10, v1, :cond_2

    .line 102
    .line 103
    move-object v6, v8

    .line 104
    goto :goto_4

    .line 105
    :cond_2
    if-nez v7, :cond_3

    .line 106
    .line 107
    new-instance v7, LB0/c;

    .line 108
    .line 109
    const/16 v11, 0x10

    .line 110
    .line 111
    new-array v11, v11, [LO0/i$c;

    .line 112
    .line 113
    invoke-direct {v7, v9, v11}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    :cond_3
    if-eqz v6, :cond_4

    .line 117
    .line 118
    invoke-virtual {v7, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    move-object v6, v5

    .line 122
    :cond_4
    invoke-virtual {v7, v8}, LB0/c;->e(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    :cond_5
    :goto_4
    iget-object v8, v8, LO0/i$c;->f:LO0/i$c;

    .line 126
    .line 127
    goto :goto_3

    .line 128
    :cond_6
    if-ne v10, v1, :cond_7

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_7
    invoke-static {v7}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    goto :goto_2

    .line 136
    :cond_8
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_9
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    if-eqz p0, :cond_a

    .line 144
    .line 145
    iget-object v0, p0, Lo1/E;->i0:Lo1/b0;

    .line 146
    .line 147
    if-eqz v0, :cond_a

    .line 148
    .line 149
    iget-object v0, v0, Lo1/b0;->e:Lo1/I0;

    .line 150
    .line 151
    goto :goto_0

    .line 152
    :cond_a
    move-object v0, v5

    .line 153
    goto :goto_0

    .line 154
    :cond_b
    move-object v6, v5

    .line 155
    :goto_5
    check-cast v6, LT0/J;

    .line 156
    .line 157
    if-nez v6, :cond_c

    .line 158
    .line 159
    sget-object p0, LT0/c;->None:LT0/c;

    .line 160
    .line 161
    return-object p0

    .line 162
    :cond_c
    invoke-virtual {v6}, LT0/J;->w2()LT0/H;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    sget-object v0, LT0/K$a;->a:[I

    .line 167
    .line 168
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 169
    .line 170
    .line 171
    move-result p0

    .line 172
    aget p0, v0, p0

    .line 173
    .line 174
    if-eq p0, v1, :cond_12

    .line 175
    .line 176
    if-eq p0, v2, :cond_11

    .line 177
    .line 178
    if-eq p0, v3, :cond_10

    .line 179
    .line 180
    if-ne p0, v4, :cond_f

    .line 181
    .line 182
    invoke-static {v6, p1}, LT0/K;->d(LT0/J;I)LT0/c;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    sget-object v0, LT0/c;->None:LT0/c;

    .line 187
    .line 188
    if-ne p0, v0, :cond_d

    .line 189
    .line 190
    goto :goto_6

    .line 191
    :cond_d
    move-object v5, p0

    .line 192
    :goto_6
    if-nez v5, :cond_e

    .line 193
    .line 194
    invoke-static {v6, p1}, LT0/K;->c(LT0/J;I)LT0/c;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    return-object p0

    .line 199
    :cond_e
    return-object v5

    .line 200
    :cond_f
    new-instance p0, Lai/n;

    .line 201
    .line 202
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 203
    .line 204
    .line 205
    throw p0

    .line 206
    :cond_10
    invoke-static {v6, p1}, LT0/K;->d(LT0/J;I)LT0/c;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    return-object p0

    .line 211
    :cond_11
    sget-object p0, LT0/c;->Cancelled:LT0/c;

    .line 212
    .line 213
    return-object p0

    .line 214
    :cond_12
    invoke-static {v6, p1}, LT0/K;->c(LT0/J;I)LT0/c;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    return-object p0

    .line 219
    :cond_13
    new-instance p0, Lai/n;

    .line 220
    .line 221
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 222
    .line 223
    .line 224
    throw p0

    .line 225
    :cond_14
    invoke-static {p0}, LT0/L;->c(LT0/J;)LT0/J;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    if-eqz p0, :cond_15

    .line 230
    .line 231
    invoke-static {p0, p1}, LT0/K;->b(LT0/J;I)LT0/c;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    return-object p0

    .line 236
    :cond_15
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 237
    .line 238
    const-string p1, "ActiveParent with no focused child"

    .line 239
    .line 240
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    throw p0

    .line 244
    :cond_16
    sget-object p0, LT0/c;->None:LT0/c;

    .line 245
    .line 246
    return-object p0
.end method

.method public static final e(LT0/J;)Z
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static {v0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Lo1/q0;->getFocusOwner()LT0/r;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, LT0/r;->f()LT0/J;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v0}, LT0/J;->w2()LT0/H;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    const/4 v4, 0x1

    .line 20
    if-ne v2, v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0, v3, v3}, LT0/J;->s2(LT0/H;LT0/H;)V

    .line 23
    .line 24
    .line 25
    return v4

    .line 26
    :cond_0
    const/4 v5, 0x0

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    iget-boolean v6, v2, LT0/J;->L:Z

    .line 30
    .line 31
    if-nez v6, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-boolean v6, v0, LT0/J;->L:Z

    .line 35
    .line 36
    if-nez v6, :cond_2

    .line 37
    .line 38
    invoke-static {v0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    invoke-interface {v6}, Lo1/q0;->getFocusOwner()LT0/r;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    invoke-interface {v6}, LT0/r;->n()Z

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-nez v6, :cond_2

    .line 51
    .line 52
    goto/16 :goto_15

    .line 53
    .line 54
    :cond_2
    :goto_0
    const-string v7, "visitAncestors called on an unattached node"

    .line 55
    .line 56
    const/16 v8, 0x10

    .line 57
    .line 58
    if-eqz v2, :cond_e

    .line 59
    .line 60
    new-instance v9, LB0/c;

    .line 61
    .line 62
    new-array v10, v8, [LT0/J;

    .line 63
    .line 64
    invoke-direct {v9, v5, v10}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object v10, v2, LO0/i$c;->a:LO0/i$c;

    .line 68
    .line 69
    iget-boolean v10, v10, LO0/i$c;->H:Z

    .line 70
    .line 71
    if-nez v10, :cond_3

    .line 72
    .line 73
    invoke-static {v7}, Ll1/a;->b(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :cond_3
    iget-object v10, v2, LO0/i$c;->a:LO0/i$c;

    .line 77
    .line 78
    iget-object v10, v10, LO0/i$c;->e:LO0/i$c;

    .line 79
    .line 80
    invoke-static {v2}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 81
    .line 82
    .line 83
    move-result-object v11

    .line 84
    :goto_1
    if-eqz v11, :cond_f

    .line 85
    .line 86
    iget-object v12, v11, Lo1/E;->i0:Lo1/b0;

    .line 87
    .line 88
    iget-object v12, v12, Lo1/b0;->f:LO0/i$c;

    .line 89
    .line 90
    iget v12, v12, LO0/i$c;->d:I

    .line 91
    .line 92
    and-int/lit16 v12, v12, 0x400

    .line 93
    .line 94
    if-eqz v12, :cond_c

    .line 95
    .line 96
    :goto_2
    if-eqz v10, :cond_c

    .line 97
    .line 98
    iget v12, v10, LO0/i$c;->c:I

    .line 99
    .line 100
    and-int/lit16 v12, v12, 0x400

    .line 101
    .line 102
    if-eqz v12, :cond_b

    .line 103
    .line 104
    move-object v12, v10

    .line 105
    const/4 v13, 0x0

    .line 106
    :goto_3
    if-eqz v12, :cond_b

    .line 107
    .line 108
    instance-of v14, v12, LT0/J;

    .line 109
    .line 110
    if-eqz v14, :cond_4

    .line 111
    .line 112
    check-cast v12, LT0/J;

    .line 113
    .line 114
    invoke-virtual {v9, v12}, LB0/c;->e(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_4
    iget v14, v12, LO0/i$c;->c:I

    .line 119
    .line 120
    and-int/lit16 v14, v14, 0x400

    .line 121
    .line 122
    if-eqz v14, :cond_a

    .line 123
    .line 124
    instance-of v14, v12, Lo1/m;

    .line 125
    .line 126
    if-eqz v14, :cond_a

    .line 127
    .line 128
    move-object v14, v12

    .line 129
    check-cast v14, Lo1/m;

    .line 130
    .line 131
    iget-object v14, v14, Lo1/m;->M:LO0/i$c;

    .line 132
    .line 133
    move v15, v5

    .line 134
    :goto_4
    if-eqz v14, :cond_9

    .line 135
    .line 136
    iget v6, v14, LO0/i$c;->c:I

    .line 137
    .line 138
    and-int/lit16 v6, v6, 0x400

    .line 139
    .line 140
    if-eqz v6, :cond_8

    .line 141
    .line 142
    add-int/lit8 v15, v15, 0x1

    .line 143
    .line 144
    if-ne v15, v4, :cond_5

    .line 145
    .line 146
    move-object v12, v14

    .line 147
    goto :goto_5

    .line 148
    :cond_5
    if-nez v13, :cond_6

    .line 149
    .line 150
    new-instance v13, LB0/c;

    .line 151
    .line 152
    new-array v6, v8, [LO0/i$c;

    .line 153
    .line 154
    invoke-direct {v13, v5, v6}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    :cond_6
    if-eqz v12, :cond_7

    .line 158
    .line 159
    invoke-virtual {v13, v12}, LB0/c;->e(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    const/4 v12, 0x0

    .line 163
    :cond_7
    invoke-virtual {v13, v14}, LB0/c;->e(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    :cond_8
    :goto_5
    iget-object v14, v14, LO0/i$c;->f:LO0/i$c;

    .line 167
    .line 168
    goto :goto_4

    .line 169
    :cond_9
    if-ne v15, v4, :cond_a

    .line 170
    .line 171
    goto :goto_3

    .line 172
    :cond_a
    :goto_6
    invoke-static {v13}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 173
    .line 174
    .line 175
    move-result-object v12

    .line 176
    goto :goto_3

    .line 177
    :cond_b
    iget-object v10, v10, LO0/i$c;->e:LO0/i$c;

    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_c
    invoke-virtual {v11}, Lo1/E;->H()Lo1/E;

    .line 181
    .line 182
    .line 183
    move-result-object v11

    .line 184
    if-eqz v11, :cond_d

    .line 185
    .line 186
    iget-object v6, v11, Lo1/E;->i0:Lo1/b0;

    .line 187
    .line 188
    if-eqz v6, :cond_d

    .line 189
    .line 190
    iget-object v6, v6, Lo1/b0;->e:Lo1/I0;

    .line 191
    .line 192
    move-object v10, v6

    .line 193
    goto :goto_1

    .line 194
    :cond_d
    const/4 v10, 0x0

    .line 195
    goto :goto_1

    .line 196
    :cond_e
    const/4 v9, 0x0

    .line 197
    :cond_f
    new-array v6, v8, [LT0/J;

    .line 198
    .line 199
    iget-object v10, v0, LO0/i$c;->a:LO0/i$c;

    .line 200
    .line 201
    iget-boolean v10, v10, LO0/i$c;->H:Z

    .line 202
    .line 203
    if-nez v10, :cond_10

    .line 204
    .line 205
    invoke-static {v7}, Ll1/a;->b(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    :cond_10
    iget-object v7, v0, LO0/i$c;->a:LO0/i$c;

    .line 209
    .line 210
    iget-object v7, v7, LO0/i$c;->e:LO0/i$c;

    .line 211
    .line 212
    invoke-static {v0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 213
    .line 214
    .line 215
    move-result-object v10

    .line 216
    move v11, v4

    .line 217
    move v12, v5

    .line 218
    :goto_7
    if-eqz v10, :cond_20

    .line 219
    .line 220
    iget-object v13, v10, Lo1/E;->i0:Lo1/b0;

    .line 221
    .line 222
    iget-object v13, v13, Lo1/b0;->f:LO0/i$c;

    .line 223
    .line 224
    iget v13, v13, LO0/i$c;->d:I

    .line 225
    .line 226
    and-int/lit16 v13, v13, 0x400

    .line 227
    .line 228
    if-eqz v13, :cond_1e

    .line 229
    .line 230
    :goto_8
    if-eqz v7, :cond_1e

    .line 231
    .line 232
    iget v13, v7, LO0/i$c;->c:I

    .line 233
    .line 234
    and-int/lit16 v13, v13, 0x400

    .line 235
    .line 236
    if-eqz v13, :cond_1d

    .line 237
    .line 238
    move-object v13, v7

    .line 239
    const/4 v14, 0x0

    .line 240
    :goto_9
    if-eqz v13, :cond_1d

    .line 241
    .line 242
    instance-of v15, v13, LT0/J;

    .line 243
    .line 244
    if-eqz v15, :cond_16

    .line 245
    .line 246
    check-cast v13, LT0/J;

    .line 247
    .line 248
    if-eqz v9, :cond_11

    .line 249
    .line 250
    invoke-virtual {v9, v13}, LB0/c;->s(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v15

    .line 254
    invoke-static {v15}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 255
    .line 256
    .line 257
    move-result-object v15

    .line 258
    goto :goto_a

    .line 259
    :cond_11
    const/4 v15, 0x0

    .line 260
    :goto_a
    if-eqz v15, :cond_12

    .line 261
    .line 262
    invoke-virtual {v15}, Ljava/lang/Boolean;->booleanValue()Z

    .line 263
    .line 264
    .line 265
    move-result v15

    .line 266
    if-nez v15, :cond_14

    .line 267
    .line 268
    :cond_12
    add-int/lit8 v15, v12, 0x1

    .line 269
    .line 270
    array-length v8, v6

    .line 271
    if-ge v8, v15, :cond_13

    .line 272
    .line 273
    array-length v8, v6

    .line 274
    mul-int/lit8 v4, v8, 0x2

    .line 275
    .line 276
    invoke-static {v15, v4}, Ljava/lang/Math;->max(II)I

    .line 277
    .line 278
    .line 279
    move-result v4

    .line 280
    new-array v4, v4, [Ljava/lang/Object;

    .line 281
    .line 282
    invoke-static {v6, v5, v4, v5, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 283
    .line 284
    .line 285
    move-object v6, v4

    .line 286
    :cond_13
    aput-object v13, v6, v12

    .line 287
    .line 288
    move v12, v15

    .line 289
    :cond_14
    if-ne v13, v2, :cond_15

    .line 290
    .line 291
    move v11, v5

    .line 292
    :cond_15
    move-object/from16 v16, v1

    .line 293
    .line 294
    const/16 v15, 0x10

    .line 295
    .line 296
    goto :goto_f

    .line 297
    :cond_16
    iget v4, v13, LO0/i$c;->c:I

    .line 298
    .line 299
    and-int/lit16 v4, v4, 0x400

    .line 300
    .line 301
    if-eqz v4, :cond_15

    .line 302
    .line 303
    instance-of v4, v13, Lo1/m;

    .line 304
    .line 305
    if-eqz v4, :cond_15

    .line 306
    .line 307
    move-object v4, v13

    .line 308
    check-cast v4, Lo1/m;

    .line 309
    .line 310
    iget-object v4, v4, Lo1/m;->M:LO0/i$c;

    .line 311
    .line 312
    move v8, v5

    .line 313
    :goto_b
    if-eqz v4, :cond_1b

    .line 314
    .line 315
    iget v15, v4, LO0/i$c;->c:I

    .line 316
    .line 317
    and-int/lit16 v15, v15, 0x400

    .line 318
    .line 319
    if-eqz v15, :cond_1a

    .line 320
    .line 321
    add-int/lit8 v8, v8, 0x1

    .line 322
    .line 323
    const/4 v15, 0x1

    .line 324
    if-ne v8, v15, :cond_17

    .line 325
    .line 326
    move-object/from16 v16, v1

    .line 327
    .line 328
    move-object v13, v4

    .line 329
    :goto_c
    const/16 v15, 0x10

    .line 330
    .line 331
    goto :goto_e

    .line 332
    :cond_17
    if-nez v14, :cond_18

    .line 333
    .line 334
    new-instance v14, LB0/c;

    .line 335
    .line 336
    move-object/from16 v16, v1

    .line 337
    .line 338
    const/16 v15, 0x10

    .line 339
    .line 340
    new-array v1, v15, [LO0/i$c;

    .line 341
    .line 342
    invoke-direct {v14, v5, v1}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 343
    .line 344
    .line 345
    goto :goto_d

    .line 346
    :cond_18
    move-object/from16 v16, v1

    .line 347
    .line 348
    const/16 v15, 0x10

    .line 349
    .line 350
    :goto_d
    if-eqz v13, :cond_19

    .line 351
    .line 352
    invoke-virtual {v14, v13}, LB0/c;->e(Ljava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    const/4 v13, 0x0

    .line 356
    :cond_19
    invoke-virtual {v14, v4}, LB0/c;->e(Ljava/lang/Object;)V

    .line 357
    .line 358
    .line 359
    goto :goto_e

    .line 360
    :cond_1a
    move-object/from16 v16, v1

    .line 361
    .line 362
    goto :goto_c

    .line 363
    :goto_e
    iget-object v4, v4, LO0/i$c;->f:LO0/i$c;

    .line 364
    .line 365
    move-object/from16 v1, v16

    .line 366
    .line 367
    goto :goto_b

    .line 368
    :cond_1b
    move-object/from16 v16, v1

    .line 369
    .line 370
    const/4 v1, 0x1

    .line 371
    const/16 v15, 0x10

    .line 372
    .line 373
    if-ne v8, v1, :cond_1c

    .line 374
    .line 375
    move v4, v1

    .line 376
    move v8, v15

    .line 377
    move-object/from16 v1, v16

    .line 378
    .line 379
    goto/16 :goto_9

    .line 380
    .line 381
    :cond_1c
    :goto_f
    invoke-static {v14}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 382
    .line 383
    .line 384
    move-result-object v13

    .line 385
    move v8, v15

    .line 386
    move-object/from16 v1, v16

    .line 387
    .line 388
    const/4 v4, 0x1

    .line 389
    goto/16 :goto_9

    .line 390
    .line 391
    :cond_1d
    move-object/from16 v16, v1

    .line 392
    .line 393
    move v15, v8

    .line 394
    iget-object v7, v7, LO0/i$c;->e:LO0/i$c;

    .line 395
    .line 396
    move v8, v15

    .line 397
    move-object/from16 v1, v16

    .line 398
    .line 399
    const/4 v4, 0x1

    .line 400
    goto/16 :goto_8

    .line 401
    .line 402
    :cond_1e
    move-object/from16 v16, v1

    .line 403
    .line 404
    move v15, v8

    .line 405
    invoke-virtual {v10}, Lo1/E;->H()Lo1/E;

    .line 406
    .line 407
    .line 408
    move-result-object v10

    .line 409
    if-eqz v10, :cond_1f

    .line 410
    .line 411
    iget-object v1, v10, Lo1/E;->i0:Lo1/b0;

    .line 412
    .line 413
    if-eqz v1, :cond_1f

    .line 414
    .line 415
    iget-object v1, v1, Lo1/b0;->e:Lo1/I0;

    .line 416
    .line 417
    move-object v7, v1

    .line 418
    goto :goto_10

    .line 419
    :cond_1f
    const/4 v7, 0x0

    .line 420
    :goto_10
    move v8, v15

    .line 421
    move-object/from16 v1, v16

    .line 422
    .line 423
    const/4 v4, 0x1

    .line 424
    goto/16 :goto_7

    .line 425
    .line 426
    :cond_20
    move-object/from16 v16, v1

    .line 427
    .line 428
    if-eqz v11, :cond_21

    .line 429
    .line 430
    if-eqz v2, :cond_21

    .line 431
    .line 432
    invoke-static {v2, v5}, LT0/K;->a(LT0/J;Z)Z

    .line 433
    .line 434
    .line 435
    move-result v1

    .line 436
    if-nez v1, :cond_21

    .line 437
    .line 438
    goto/16 :goto_15

    .line 439
    .line 440
    :cond_21
    new-instance v1, LK2/O;

    .line 441
    .line 442
    const/4 v4, 0x1

    .line 443
    invoke-direct {v1, v0, v4}, LK2/O;-><init>(Ljava/lang/Object;I)V

    .line 444
    .line 445
    .line 446
    invoke-static {v0, v1}, Lo1/l0;->a(LO0/i$c;Loi/a;)V

    .line 447
    .line 448
    .line 449
    invoke-virtual {v0}, LT0/J;->w2()LT0/H;

    .line 450
    .line 451
    .line 452
    move-result-object v1

    .line 453
    sget-object v4, LT0/K$a;->a:[I

    .line 454
    .line 455
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 456
    .line 457
    .line 458
    move-result v1

    .line 459
    aget v1, v4, v1

    .line 460
    .line 461
    const/4 v15, 0x1

    .line 462
    if-eq v1, v15, :cond_24

    .line 463
    .line 464
    const/4 v4, 0x2

    .line 465
    if-eq v1, v4, :cond_24

    .line 466
    .line 467
    const/4 v4, 0x3

    .line 468
    if-eq v1, v4, :cond_23

    .line 469
    .line 470
    const/4 v4, 0x4

    .line 471
    if-ne v1, v4, :cond_22

    .line 472
    .line 473
    goto :goto_11

    .line 474
    :cond_22
    new-instance v0, Lai/n;

    .line 475
    .line 476
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 477
    .line 478
    .line 479
    throw v0

    .line 480
    :cond_23
    :goto_11
    invoke-static {v0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 481
    .line 482
    .line 483
    move-result-object v1

    .line 484
    invoke-interface {v1}, Lo1/q0;->getFocusOwner()LT0/r;

    .line 485
    .line 486
    .line 487
    move-result-object v1

    .line 488
    invoke-interface {v1, v0}, LT0/r;->s(LT0/J;)V

    .line 489
    .line 490
    .line 491
    :cond_24
    if-eqz v11, :cond_25

    .line 492
    .line 493
    if-eqz v2, :cond_25

    .line 494
    .line 495
    sget-object v1, LT0/H;->Active:LT0/H;

    .line 496
    .line 497
    sget-object v4, LT0/H;->Inactive:LT0/H;

    .line 498
    .line 499
    invoke-virtual {v2, v1, v4}, LT0/J;->s2(LT0/H;LT0/H;)V

    .line 500
    .line 501
    .line 502
    :cond_25
    if-eqz v9, :cond_27

    .line 503
    .line 504
    iget v1, v9, LB0/c;->c:I

    .line 505
    .line 506
    const/16 v17, 0x1

    .line 507
    .line 508
    add-int/lit8 v1, v1, -0x1

    .line 509
    .line 510
    iget-object v4, v9, LB0/c;->a:[Ljava/lang/Object;

    .line 511
    .line 512
    array-length v7, v4

    .line 513
    if-ge v1, v7, :cond_27

    .line 514
    .line 515
    :goto_12
    if-ltz v1, :cond_27

    .line 516
    .line 517
    aget-object v7, v4, v1

    .line 518
    .line 519
    check-cast v7, LT0/J;

    .line 520
    .line 521
    invoke-interface/range {v16 .. v16}, LT0/r;->f()LT0/J;

    .line 522
    .line 523
    .line 524
    move-result-object v8

    .line 525
    if-eq v8, v0, :cond_26

    .line 526
    .line 527
    goto :goto_15

    .line 528
    :cond_26
    sget-object v8, LT0/H;->ActiveParent:LT0/H;

    .line 529
    .line 530
    sget-object v9, LT0/H;->Inactive:LT0/H;

    .line 531
    .line 532
    invoke-virtual {v7, v8, v9}, LT0/J;->s2(LT0/H;LT0/H;)V

    .line 533
    .line 534
    .line 535
    add-int/lit8 v1, v1, -0x1

    .line 536
    .line 537
    goto :goto_12

    .line 538
    :cond_27
    const/16 v17, 0x1

    .line 539
    .line 540
    add-int/lit8 v12, v12, -0x1

    .line 541
    .line 542
    array-length v1, v6

    .line 543
    if-ge v12, v1, :cond_2a

    .line 544
    .line 545
    :goto_13
    if-ltz v12, :cond_2a

    .line 546
    .line 547
    aget-object v1, v6, v12

    .line 548
    .line 549
    check-cast v1, LT0/J;

    .line 550
    .line 551
    invoke-interface/range {v16 .. v16}, LT0/r;->f()LT0/J;

    .line 552
    .line 553
    .line 554
    move-result-object v4

    .line 555
    if-eq v4, v0, :cond_28

    .line 556
    .line 557
    goto :goto_15

    .line 558
    :cond_28
    if-ne v1, v2, :cond_29

    .line 559
    .line 560
    sget-object v4, LT0/H;->Active:LT0/H;

    .line 561
    .line 562
    goto :goto_14

    .line 563
    :cond_29
    sget-object v4, LT0/H;->Inactive:LT0/H;

    .line 564
    .line 565
    :goto_14
    sget-object v7, LT0/H;->ActiveParent:LT0/H;

    .line 566
    .line 567
    invoke-virtual {v1, v4, v7}, LT0/J;->s2(LT0/H;LT0/H;)V

    .line 568
    .line 569
    .line 570
    add-int/lit8 v12, v12, -0x1

    .line 571
    .line 572
    goto :goto_13

    .line 573
    :cond_2a
    invoke-interface/range {v16 .. v16}, LT0/r;->f()LT0/J;

    .line 574
    .line 575
    .line 576
    move-result-object v1

    .line 577
    if-eq v1, v0, :cond_2b

    .line 578
    .line 579
    goto :goto_15

    .line 580
    :cond_2b
    sget-object v1, LT0/H;->Active:LT0/H;

    .line 581
    .line 582
    invoke-virtual {v0, v3, v1}, LT0/J;->s2(LT0/H;LT0/H;)V

    .line 583
    .line 584
    .line 585
    invoke-interface/range {v16 .. v16}, LT0/r;->f()LT0/J;

    .line 586
    .line 587
    .line 588
    move-result-object v1

    .line 589
    if-eq v1, v0, :cond_2c

    .line 590
    .line 591
    :goto_15
    return v5

    .line 592
    :cond_2c
    const/16 v17, 0x1

    .line 593
    .line 594
    return v17
.end method
