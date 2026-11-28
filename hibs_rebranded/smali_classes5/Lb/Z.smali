.class public LLb/Z;
.super LLb/T;
.source "SourceFile"


# instance fields
.field public n:LLb/X;


# direct methods
.method public constructor <init>(LLb/X;LLb/m0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LLb/X;->f()LLb/W;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {p0, v0, p2, v1}, LLb/T;-><init>(LLb/P;LLb/m0;LLb/S;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LLb/Z;->n:LLb/X;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public available()I
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LLb/Z;->n:LLb/X;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/X;->c()LLb/S;

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    :try_start_1
    invoke-virtual {v0}, LLb/S;->i()LLb/m0;

    .line 8
    .line 9
    .line 10
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 11
    :try_start_2
    invoke-virtual {v1}, LLb/m0;->o()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x1

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    new-instance v2, Lzb/a;

    .line 20
    .line 21
    invoke-virtual {v1}, LLb/m0;->b()Ldb/i;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    invoke-virtual {v0}, LLb/S;->g()[B

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    const v7, 0x11400c

    .line 30
    .line 31
    .line 32
    invoke-direct {v2, v5, v7, v6}, Lzb/a;-><init>(Ldb/i;I[B)V

    .line 33
    .line 34
    .line 35
    const/16 v5, 0x10

    .line 36
    .line 37
    invoke-virtual {v2, v5}, Lzb/a;->i1(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, v4}, Lzb/a;->f1(I)V

    .line 41
    .line 42
    .line 43
    new-array v4, v4, [LLb/B;

    .line 44
    .line 45
    sget-object v5, LLb/B;->c:LLb/B;

    .line 46
    .line 47
    aput-object v5, v4, v3

    .line 48
    .line 49
    invoke-virtual {v1, v2, v4}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Lzb/b;

    .line 54
    .line 55
    invoke-virtual {v2}, Lzb/b;->h1()Ldb/k;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Lzb/f;

    .line 60
    .line 61
    invoke-virtual {v2}, Lzb/f;->k()I

    .line 62
    .line 63
    .line 64
    move-result v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 65
    :try_start_3
    invoke-virtual {v1}, LLb/m0;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 66
    .line 67
    .line 68
    :try_start_4
    invoke-virtual {v0}, LLb/S;->close()V
    :try_end_4
    .catch LLb/O; {:try_start_4 .. :try_end_4} :catch_0

    .line 69
    .line 70
    .line 71
    return v2

    .line 72
    :catch_0
    move-exception v0

    .line 73
    goto :goto_5

    .line 74
    :catchall_0
    move-exception v1

    .line 75
    goto :goto_3

    .line 76
    :catchall_1
    move-exception v2

    .line 77
    goto :goto_1

    .line 78
    :cond_0
    :try_start_5
    new-instance v2, Lsb/e;

    .line 79
    .line 80
    invoke-virtual {v1}, LLb/m0;->b()Ldb/i;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    iget-object v6, p0, LLb/Z;->n:LLb/X;

    .line 85
    .line 86
    invoke-virtual {v6}, LLb/X;->g()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    invoke-virtual {v0}, LLb/S;->f()I

    .line 91
    .line 92
    .line 93
    move-result v7

    .line 94
    invoke-direct {v2, v5, v6, v7}, Lsb/e;-><init>(Ldb/i;Ljava/lang/String;I)V

    .line 95
    .line 96
    .line 97
    new-instance v5, Lsb/f;

    .line 98
    .line 99
    invoke-virtual {v1}, LLb/m0;->b()Ldb/i;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    invoke-direct {v5, v6}, Lsb/f;-><init>(Ldb/i;)V

    .line 104
    .line 105
    .line 106
    new-array v6, v4, [LLb/B;

    .line 107
    .line 108
    sget-object v7, LLb/B;->c:LLb/B;

    .line 109
    .line 110
    aput-object v7, v6, v3

    .line 111
    .line 112
    invoke-virtual {v1, v2, v5, v6}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v5}, Lsb/b;->b1()I

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    if-eq v2, v4, :cond_2

    .line 120
    .line 121
    invoke-virtual {v5}, Lsb/b;->b1()I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    const/4 v4, 0x4

    .line 126
    if-ne v2, v4, :cond_1

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_1
    invoke-virtual {v5}, Lsb/f;->r1()I

    .line 130
    .line 131
    .line 132
    move-result v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 133
    :try_start_6
    invoke-virtual {v1}, LLb/m0;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 134
    .line 135
    .line 136
    :try_start_7
    invoke-virtual {v0}, LLb/S;->close()V
    :try_end_7
    .catch LLb/O; {:try_start_7 .. :try_end_7} :catch_0

    .line 137
    .line 138
    .line 139
    return v2

    .line 140
    :cond_2
    :goto_0
    :try_start_8
    invoke-virtual {v0}, LLb/S;->j()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 141
    .line 142
    .line 143
    :try_start_9
    invoke-virtual {v1}, LLb/m0;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 144
    .line 145
    .line 146
    :try_start_a
    invoke-virtual {v0}, LLb/S;->close()V
    :try_end_a
    .catch LLb/O; {:try_start_a .. :try_end_a} :catch_0

    .line 147
    .line 148
    .line 149
    return v3

    .line 150
    :goto_1
    :try_start_b
    throw v2
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 151
    :catchall_2
    move-exception v3

    .line 152
    if-eqz v1, :cond_3

    .line 153
    .line 154
    :try_start_c
    invoke-virtual {v1}, LLb/m0;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 155
    .line 156
    .line 157
    goto :goto_2

    .line 158
    :catchall_3
    move-exception v1

    .line 159
    :try_start_d
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 160
    .line 161
    .line 162
    :cond_3
    :goto_2
    throw v3
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 163
    :goto_3
    :try_start_e
    throw v1
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    .line 164
    :catchall_4
    move-exception v2

    .line 165
    if-eqz v0, :cond_4

    .line 166
    .line 167
    :try_start_f
    invoke-virtual {v0}, LLb/S;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_5

    .line 168
    .line 169
    .line 170
    goto :goto_4

    .line 171
    :catchall_5
    move-exception v0

    .line 172
    :try_start_10
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 173
    .line 174
    .line 175
    :cond_4
    :goto_4
    throw v2
    :try_end_10
    .catch LLb/O; {:try_start_10 .. :try_end_10} :catch_0

    .line 176
    :goto_5
    invoke-static {v0}, LLb/T;->i(LLb/O;)Ljava/io/IOException;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    throw v0
.end method

.method public declared-synchronized c()LLb/S;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LLb/Z;->n:LLb/X;

    .line 3
    .line 4
    invoke-virtual {v0}, LLb/X;->c()LLb/S;

    .line 5
    .line 6
    .line 7
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return-object v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    monitor-exit p0

    .line 12
    throw v0
.end method

.method public close()V
    .locals 0

    .line 1
    return-void
.end method

.method public declared-synchronized j()LLb/m0;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LLb/Z;->n:LLb/X;

    .line 3
    .line 4
    invoke-virtual {v0}, LLb/X;->e()LLb/m0;

    .line 5
    .line 6
    .line 7
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return-object v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    monitor-exit p0

    .line 12
    throw v0
.end method
