.class public final Li1/B;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lo1/E;

.field public final b:Li1/f;

.field public final c:Li1/y;

.field public final d:Lo1/u;

.field public e:Z


# direct methods
.method public constructor <init>(Lo1/E;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li1/B;->a:Lo1/E;

    .line 5
    .line 6
    new-instance v0, Li1/f;

    .line 7
    .line 8
    iget-object p1, p1, Lo1/E;->i0:Lo1/b0;

    .line 9
    .line 10
    iget-object p1, p1, Lo1/b0;->c:Lo1/v;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Li1/f;-><init>(Lm1/A;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Li1/B;->b:Li1/f;

    .line 16
    .line 17
    new-instance p1, Li1/y;

    .line 18
    .line 19
    invoke-direct {p1}, Li1/y;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Li1/B;->c:Li1/y;

    .line 23
    .line 24
    new-instance p1, Lo1/u;

    .line 25
    .line 26
    invoke-direct {p1}, Lo1/u;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Li1/B;->d:Lo1/u;

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final a(Li1/z;Landroidx/compose/ui/platform/a;Z)I
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iget-object v2, v1, Li1/B;->d:Lo1/u;

    .line 5
    .line 6
    iget-boolean v3, v1, Li1/B;->e:Z

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    return v4

    .line 12
    :cond_0
    :try_start_0
    iput-boolean v0, v1, Li1/B;->e:Z

    .line 13
    .line 14
    iget-object v3, v1, Li1/B;->c:Li1/y;

    .line 15
    .line 16
    move-object/from16 v5, p1

    .line 17
    .line 18
    move-object/from16 v6, p2

    .line 19
    .line 20
    invoke-virtual {v3, v5, v6}, Li1/y;->a(Li1/z;Landroidx/compose/ui/platform/a;)Li1/j;

    .line 21
    .line 22
    .line 23
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    iget-object v5, v3, Li1/j;->a:LF/u;

    .line 25
    .line 26
    :try_start_1
    invoke-virtual {v5}, LF/u;->k()I

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    move v7, v4

    .line 31
    :goto_0
    if-ge v7, v6, :cond_3

    .line 32
    .line 33
    invoke-virtual {v5, v7}, LF/u;->l(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v8

    .line 37
    check-cast v8, Li1/x;

    .line 38
    .line 39
    iget-boolean v9, v8, Li1/x;->d:Z

    .line 40
    .line 41
    if-nez v9, :cond_2

    .line 42
    .line 43
    iget-boolean v8, v8, Li1/x;->h:Z

    .line 44
    .line 45
    if-eqz v8, :cond_1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    add-int/2addr v7, v0

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    :goto_1
    move v6, v4

    .line 51
    goto :goto_2

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    goto/16 :goto_8

    .line 54
    .line 55
    :cond_3
    move v6, v0

    .line 56
    :goto_2
    invoke-virtual {v5}, LF/u;->k()I

    .line 57
    .line 58
    .line 59
    move-result v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    move v8, v4

    .line 61
    :goto_3
    iget-object v9, v1, Li1/B;->b:Li1/f;

    .line 62
    .line 63
    if-ge v8, v7, :cond_6

    .line 64
    .line 65
    :try_start_2
    invoke-virtual {v5, v8}, LF/u;->l(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v10

    .line 69
    check-cast v10, Li1/x;

    .line 70
    .line 71
    if-nez v6, :cond_4

    .line 72
    .line 73
    invoke-static {v10}, LOc/c;->e(Li1/x;)Z

    .line 74
    .line 75
    .line 76
    move-result v11

    .line 77
    if-eqz v11, :cond_5

    .line 78
    .line 79
    :cond_4
    iget-object v11, v1, Li1/B;->a:Lo1/E;

    .line 80
    .line 81
    iget-wide v12, v10, Li1/x;->c:J

    .line 82
    .line 83
    iget-object v14, v1, Li1/B;->d:Lo1/u;

    .line 84
    .line 85
    iget v15, v10, Li1/x;->i:I

    .line 86
    .line 87
    sget-object v16, Lo1/E;->u0:Lo1/E$c;

    .line 88
    .line 89
    const/16 v16, 0x1

    .line 90
    .line 91
    invoke-virtual/range {v11 .. v16}, Lo1/E;->L(JLo1/u;IZ)V

    .line 92
    .line 93
    .line 94
    iget-object v11, v2, Lo1/u;->a:LF/H;

    .line 95
    .line 96
    invoke-virtual {v11}, LF/P;->d()Z

    .line 97
    .line 98
    .line 99
    move-result v11

    .line 100
    if-nez v11, :cond_5

    .line 101
    .line 102
    iget-wide v11, v10, Li1/x;->a:J

    .line 103
    .line 104
    invoke-static {v10}, LOc/c;->e(Li1/x;)Z

    .line 105
    .line 106
    .line 107
    move-result v10

    .line 108
    invoke-virtual {v9, v11, v12, v2, v10}, Li1/f;->a(JLjava/util/List;Z)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2}, Lo1/u;->clear()V

    .line 112
    .line 113
    .line 114
    :cond_5
    add-int/2addr v8, v0

    .line 115
    goto :goto_3

    .line 116
    :cond_6
    move/from16 v2, p3

    .line 117
    .line 118
    invoke-virtual {v9, v3, v2}, Li1/f;->b(Li1/j;Z)Z

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    iget-boolean v3, v3, Li1/j;->c:Z

    .line 123
    .line 124
    if-eqz v3, :cond_8

    .line 125
    .line 126
    :cond_7
    move v3, v4

    .line 127
    goto :goto_5

    .line 128
    :cond_8
    invoke-virtual {v5}, LF/u;->k()I

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    move v6, v4

    .line 133
    :goto_4
    if-ge v6, v3, :cond_7

    .line 134
    .line 135
    invoke-virtual {v5, v6}, LF/u;->l(I)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v7

    .line 139
    check-cast v7, Li1/x;

    .line 140
    .line 141
    invoke-static {v7, v0}, LOc/c;->m(Li1/x;Z)J

    .line 142
    .line 143
    .line 144
    move-result-wide v8

    .line 145
    const-wide/16 v10, 0x0

    .line 146
    .line 147
    invoke-static {v8, v9, v10, v11}, LU0/c;->b(JJ)Z

    .line 148
    .line 149
    .line 150
    move-result v8

    .line 151
    if-nez v8, :cond_9

    .line 152
    .line 153
    invoke-virtual {v7}, Li1/x;->b()Z

    .line 154
    .line 155
    .line 156
    move-result v7

    .line 157
    if-eqz v7, :cond_9

    .line 158
    .line 159
    move v3, v0

    .line 160
    goto :goto_5

    .line 161
    :cond_9
    add-int/2addr v6, v0

    .line 162
    goto :goto_4

    .line 163
    :goto_5
    invoke-virtual {v5}, LF/u;->k()I

    .line 164
    .line 165
    .line 166
    move-result v6

    .line 167
    move v7, v4

    .line 168
    :goto_6
    if-ge v7, v6, :cond_b

    .line 169
    .line 170
    invoke-virtual {v5, v7}, LF/u;->l(I)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v8

    .line 174
    check-cast v8, Li1/x;

    .line 175
    .line 176
    invoke-virtual {v8}, Li1/x;->b()Z

    .line 177
    .line 178
    .line 179
    move-result v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 180
    if-eqz v8, :cond_a

    .line 181
    .line 182
    move v5, v0

    .line 183
    goto :goto_7

    .line 184
    :cond_a
    add-int/2addr v7, v0

    .line 185
    goto :goto_6

    .line 186
    :cond_b
    move v5, v4

    .line 187
    :goto_7
    shl-int/lit8 v0, v3, 0x1

    .line 188
    .line 189
    or-int/2addr v0, v2

    .line 190
    shl-int/lit8 v2, v5, 0x2

    .line 191
    .line 192
    or-int/2addr v0, v2

    .line 193
    iput-boolean v4, v1, Li1/B;->e:Z

    .line 194
    .line 195
    return v0

    .line 196
    :goto_8
    iput-boolean v4, v1, Li1/B;->e:Z

    .line 197
    .line 198
    throw v0
.end method
