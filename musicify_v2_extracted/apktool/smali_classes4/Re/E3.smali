.class public final synthetic LRe/E3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public synthetic a:LRe/F3;


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object p0, p0, LRe/E3;->a:LRe/F3;

    .line 2
    .line 3
    iget-object v0, p0, LRe/F3;->c:LRe/C3;

    .line 4
    .line 5
    iget-object v1, v0, LRe/C3;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, LRe/B3;

    .line 8
    .line 9
    invoke-virtual {v1}, LRe/O;->g()V

    .line 10
    .line 11
    .line 12
    iget-object v0, v0, LRe/C3;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, LRe/B3;

    .line 15
    .line 16
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, "Application going to the background"

    .line 21
    .line 22
    iget-object v1, v1, LRe/m0;->y:LRe/o0;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, LRe/u1;->d()LRe/x0;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object v1, v1, LRe/x0;->V:LRe/w0;

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    invoke-virtual {v1, v2}, LRe/w0;->a(Z)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, LRe/O;->g()V

    .line 38
    .line 39
    .line 40
    iput-boolean v2, v0, LRe/B3;->d:Z

    .line 41
    .line 42
    iget-object v1, v0, LRe/u1;->a:LRe/R0;

    .line 43
    .line 44
    iget-object v3, v1, LRe/R0;->g:LRe/j;

    .line 45
    .line 46
    invoke-virtual {v3}, LRe/j;->t()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-nez v3, :cond_0

    .line 51
    .line 52
    iget-wide v3, p0, LRe/F3;->b:J

    .line 53
    .line 54
    iget-object v5, v0, LRe/B3;->f:LRe/H3;

    .line 55
    .line 56
    const/4 v6, 0x0

    .line 57
    invoke-virtual {v5, v3, v4, v6, v6}, LRe/H3;->a(JZZ)Z

    .line 58
    .line 59
    .line 60
    iget-object v3, v5, LRe/H3;->c:LRe/G3;

    .line 61
    .line 62
    invoke-virtual {v3}, LRe/v;->a()V

    .line 63
    .line 64
    .line 65
    :cond_0
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    iget-wide v4, p0, LRe/F3;->a:J

    .line 70
    .line 71
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    iget-object v3, v3, LRe/m0;->x:LRe/o0;

    .line 76
    .line 77
    const-string v4, "Application backgrounded at: timestamp_millis"

    .line 78
    .line 79
    invoke-virtual {v3, p0, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, LRe/O;->h()LRe/I1;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-virtual {p0}, LRe/O;->g()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 90
    .line 91
    .line 92
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 93
    .line 94
    invoke-static {p0}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-virtual {v3}, LRe/K2;->y()Z

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    if-nez v4, :cond_1

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_1
    invoke-virtual {v3}, LRe/u1;->e()LRe/o4;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-virtual {v3}, LRe/o4;->n0()I

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    const v4, 0x3b3a8

    .line 114
    .line 115
    .line 116
    if-lt v3, v4, :cond_2

    .line 117
    .line 118
    :goto_0
    invoke-static {p0}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-virtual {p0, v2}, LRe/K2;->B(Z)LRe/k4;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    new-instance v3, LRe/b3;

    .line 127
    .line 128
    invoke-direct {v3, p0, v2}, LRe/b3;-><init>(LRe/K2;LRe/k4;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0, v3}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 132
    .line 133
    .line 134
    :cond_2
    sget-object p0, LRe/I;->R0:LRe/S;

    .line 135
    .line 136
    const/4 v2, 0x0

    .line 137
    iget-object v3, v1, LRe/R0;->g:LRe/j;

    .line 138
    .line 139
    invoke-virtual {v3, v2, p0}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 140
    .line 141
    .line 142
    move-result p0

    .line 143
    if-eqz p0, :cond_4

    .line 144
    .line 145
    invoke-virtual {v0}, LRe/u1;->e()LRe/o4;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    iget-object v2, v1, LRe/R0;->a:Landroid/content/Context;

    .line 150
    .line 151
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    iget-object v5, v3, LRe/j;->c:Ljava/lang/String;

    .line 156
    .line 157
    invoke-virtual {p0, v4, v5}, LRe/o4;->k0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 158
    .line 159
    .line 160
    move-result p0

    .line 161
    if-eqz p0, :cond_3

    .line 162
    .line 163
    const-wide/16 v2, 0x3e8

    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_3
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    sget-object v2, LRe/I;->E:LRe/S;

    .line 171
    .line 172
    invoke-virtual {v3, p0, v2}, LRe/j;->n(Ljava/lang/String;LRe/S;)J

    .line 173
    .line 174
    .line 175
    move-result-wide v2

    .line 176
    :goto_1
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 185
    .line 186
    const-string v4, "[sgtm] Scheduling batch upload with minimum latency in millis"

    .line 187
    .line 188
    invoke-virtual {p0, v0, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v1}, LRe/R0;->r()LRe/z2;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    invoke-virtual {p0, v2, v3}, LRe/z2;->p(J)V

    .line 196
    .line 197
    .line 198
    :cond_4
    return-void
.end method
