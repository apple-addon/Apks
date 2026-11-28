.class public final Lcom/apple/android/music/player2/r0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;JLz0/n;I)V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v2, p1

    .line 4
    .line 5
    const v0, -0x2a579319

    .line 6
    .line 7
    .line 8
    move-object/from16 v4, p3

    .line 9
    .line 10
    invoke-interface {v4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    if-eqz v4, :cond_0

    .line 19
    .line 20
    const/4 v4, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v4, 0x2

    .line 23
    :goto_0
    or-int v4, p4, v4

    .line 24
    .line 25
    invoke-virtual {v0, v2, v3}, Lz0/q;->f(J)Z

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    if-eqz v5, :cond_1

    .line 30
    .line 31
    const/16 v5, 0x20

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/16 v5, 0x10

    .line 35
    .line 36
    :goto_1
    or-int/2addr v4, v5

    .line 37
    and-int/lit8 v5, v4, 0x13

    .line 38
    .line 39
    const/16 v6, 0x12

    .line 40
    .line 41
    if-ne v5, v6, :cond_3

    .line 42
    .line 43
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    if-nez v5, :cond_2

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 51
    .line 52
    .line 53
    move-object/from16 v21, v0

    .line 54
    .line 55
    goto/16 :goto_4

    .line 56
    .line 57
    :cond_3
    :goto_2
    invoke-static {v0}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    if-eqz v5, :cond_7

    .line 62
    .line 63
    instance-of v6, v5, Landroidx/lifecycle/q;

    .line 64
    .line 65
    if-eqz v6, :cond_4

    .line 66
    .line 67
    move-object v6, v5

    .line 68
    check-cast v6, Landroidx/lifecycle/q;

    .line 69
    .line 70
    invoke-interface {v6}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    goto :goto_3

    .line 75
    :cond_4
    sget-object v6, Ls3/a$a;->b:Ls3/a$a;

    .line 76
    .line 77
    :goto_3
    sget-object v7, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 78
    .line 79
    const-class v8, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 80
    .line 81
    invoke-virtual {v7, v8}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    invoke-static {v7, v5, v6, v0}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    check-cast v5, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 90
    .line 91
    sget v6, LHj/a;->d:I

    .line 92
    .line 93
    invoke-virtual {v5}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getTotalDurationMillis()J

    .line 94
    .line 95
    .line 96
    move-result-wide v6

    .line 97
    sub-long/2addr v6, v2

    .line 98
    const-wide/16 v8, 0x0

    .line 99
    .line 100
    cmp-long v10, v6, v8

    .line 101
    .line 102
    if-gez v10, :cond_5

    .line 103
    .line 104
    move-wide v6, v8

    .line 105
    :cond_5
    sget-object v8, LHj/c;->MILLISECONDS:LHj/c;

    .line 106
    .line 107
    invoke-static {v6, v7, v8}, LGj/a;->v(JLHj/c;)J

    .line 108
    .line 109
    .line 110
    move-result-wide v6

    .line 111
    invoke-virtual {v5}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getFormattedTimePattern()Lcom/apple/android/music/utils/U0;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    invoke-static {v6, v7, v5, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->z(JLcom/apple/android/music/utils/U0;Lz0/n;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    const-string v6, "-"

    .line 120
    .line 121
    invoke-virtual {v6, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 126
    .line 127
    invoke-virtual {v0, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    check-cast v6, Lbc/g;

    .line 132
    .line 133
    iget-object v7, v6, Lbc/g;->z:Lg8/a;

    .line 134
    .line 135
    const-wide/16 v10, 0x0

    .line 136
    .line 137
    const/16 v12, 0x1f

    .line 138
    .line 139
    const-wide/16 v8, 0x0

    .line 140
    .line 141
    invoke-static/range {v7 .. v12}, Lg8/a;->a(Lg8/a;JJI)Lg8/a;

    .line 142
    .line 143
    .line 144
    move-result-object v6

    .line 145
    const-string v7, "tnum"

    .line 146
    .line 147
    iput-object v7, v6, Lg8/a;->e:Ljava/lang/String;

    .line 148
    .line 149
    invoke-virtual {v6, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 150
    .line 151
    .line 152
    move-result-object v20

    .line 153
    sget-object v6, LRb/n;->d:Lz0/E1;

    .line 154
    .line 155
    invoke-virtual {v0, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v6

    .line 159
    check-cast v6, Lbc/a;

    .line 160
    .line 161
    iget-wide v6, v6, Lbc/a;->A:J

    .line 162
    .line 163
    shl-int/lit8 v4, v4, 0x3

    .line 164
    .line 165
    and-int/lit8 v22, v4, 0x70

    .line 166
    .line 167
    const/16 v18, 0x0

    .line 168
    .line 169
    const/16 v19, 0x0

    .line 170
    .line 171
    move-object/from16 v21, v0

    .line 172
    .line 173
    move-object v0, v5

    .line 174
    const-wide/16 v4, 0x0

    .line 175
    .line 176
    move-wide v2, v6

    .line 177
    const/4 v6, 0x0

    .line 178
    const/4 v7, 0x0

    .line 179
    const/4 v8, 0x0

    .line 180
    const-wide/16 v9, 0x0

    .line 181
    .line 182
    const/4 v11, 0x0

    .line 183
    const/4 v12, 0x0

    .line 184
    const-wide/16 v13, 0x0

    .line 185
    .line 186
    const/4 v15, 0x0

    .line 187
    const/16 v16, 0x0

    .line 188
    .line 189
    const/16 v17, 0x0

    .line 190
    .line 191
    const/16 v23, 0x0

    .line 192
    .line 193
    const v24, 0x1fff8

    .line 194
    .line 195
    .line 196
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 197
    .line 198
    .line 199
    :goto_4
    invoke-virtual/range {v21 .. v21}, Lz0/q;->a0()Lz0/S0;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    if-eqz v0, :cond_6

    .line 204
    .line 205
    new-instance v2, Lcom/apple/android/music/player2/q0;

    .line 206
    .line 207
    move-wide/from16 v3, p1

    .line 208
    .line 209
    move/from16 v5, p4

    .line 210
    .line 211
    invoke-direct {v2, v1, v3, v4, v5}, Lcom/apple/android/music/player2/q0;-><init>(LO0/i;JI)V

    .line 212
    .line 213
    .line 214
    iput-object v2, v0, Lz0/S0;->d:Loi/p;

    .line 215
    .line 216
    :cond_6
    return-void

    .line 217
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 218
    .line 219
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 220
    .line 221
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    throw v0
.end method
