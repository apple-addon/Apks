.class public final LSb/j1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ZJLoi/a;LO0/i$a;ZLH0/h;Lz0/n;I)V
    .locals 25

    .line 1
    move/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p3

    .line 4
    .line 5
    const-string v0, "onClick"

    .line 6
    .line 7
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v0, -0x2b829365

    .line 11
    .line 12
    .line 13
    move-object/from16 v3, p7

    .line 14
    .line 15
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    invoke-virtual {v6, v1}, Lz0/q;->c(Z)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x2

    .line 28
    :goto_0
    or-int v0, p8, v0

    .line 29
    .line 30
    move-wide/from16 v8, p1

    .line 31
    .line 32
    invoke-virtual {v6, v8, v9}, Lz0/q;->f(J)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_1

    .line 37
    .line 38
    const/16 v3, 0x20

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/16 v3, 0x10

    .line 42
    .line 43
    :goto_1
    or-int/2addr v0, v3

    .line 44
    invoke-virtual {v6, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_2

    .line 49
    .line 50
    const/16 v3, 0x100

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v3, 0x80

    .line 54
    .line 55
    :goto_2
    or-int/2addr v0, v3

    .line 56
    or-int/lit16 v0, v0, 0x6c00

    .line 57
    .line 58
    const v3, 0x12493

    .line 59
    .line 60
    .line 61
    and-int/2addr v3, v0

    .line 62
    const v4, 0x12492

    .line 63
    .line 64
    .line 65
    if-ne v3, v4, :cond_4

    .line 66
    .line 67
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-nez v3, :cond_3

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_3
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 75
    .line 76
    .line 77
    move-object/from16 v5, p4

    .line 78
    .line 79
    move-object v0, v6

    .line 80
    move/from16 v6, p5

    .line 81
    .line 82
    goto/16 :goto_5

    .line 83
    .line 84
    :cond_4
    :goto_3
    sget-object v15, LO0/i$a;->a:LO0/i$a;

    .line 85
    .line 86
    const/4 v3, 0x0

    .line 87
    if-eqz v1, :cond_6

    .line 88
    .line 89
    const v4, -0x63c3e824

    .line 90
    .line 91
    .line 92
    invoke-virtual {v6, v4}, Lz0/q;->P(I)V

    .line 93
    .line 94
    .line 95
    sget-object v4, Lw0/q0;->a:Lz0/E1;

    .line 96
    .line 97
    invoke-interface {v6, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    check-cast v4, Lw0/o0;

    .line 102
    .line 103
    iget-object v5, v4, Lw0/o0;->g0:Lw0/H1;

    .line 104
    .line 105
    if-nez v5, :cond_5

    .line 106
    .line 107
    new-instance v16, Lw0/H1;

    .line 108
    .line 109
    sget-object v5, Ly0/v;->a:Ly0/m;

    .line 110
    .line 111
    invoke-static {v4, v5}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 112
    .line 113
    .line 114
    move-result-wide v17

    .line 115
    sget-object v5, Ly0/v;->f:Ly0/m;

    .line 116
    .line 117
    invoke-static {v4, v5}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 118
    .line 119
    .line 120
    move-result-wide v19

    .line 121
    sget-object v5, Ly0/v;->b:Ly0/m;

    .line 122
    .line 123
    invoke-static {v4, v5}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 124
    .line 125
    .line 126
    move-result-wide v10

    .line 127
    sget v5, Ly0/v;->c:F

    .line 128
    .line 129
    invoke-static {v10, v11, v5}, LV0/y;->b(JF)J

    .line 130
    .line 131
    .line 132
    move-result-wide v21

    .line 133
    sget-object v5, Ly0/v;->d:Ly0/m;

    .line 134
    .line 135
    invoke-static {v4, v5}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 136
    .line 137
    .line 138
    move-result-wide v10

    .line 139
    sget v5, Ly0/v;->e:F

    .line 140
    .line 141
    invoke-static {v10, v11, v5}, LV0/y;->b(JF)J

    .line 142
    .line 143
    .line 144
    move-result-wide v23

    .line 145
    invoke-direct/range {v16 .. v24}, Lw0/H1;-><init>(JJJJ)V

    .line 146
    .line 147
    .line 148
    move-object/from16 v5, v16

    .line 149
    .line 150
    iput-object v5, v4, Lw0/o0;->g0:Lw0/H1;

    .line 151
    .line 152
    :cond_5
    move-object v7, v5

    .line 153
    const-wide/16 v10, 0x0

    .line 154
    .line 155
    const-wide/16 v12, 0x0

    .line 156
    .line 157
    const/16 v14, 0xe

    .line 158
    .line 159
    invoke-static/range {v7 .. v14}, Lw0/H1;->a(Lw0/H1;JJJI)Lw0/H1;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    invoke-virtual {v6, v3}, Lz0/q;->Y(Z)V

    .line 164
    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_6
    const v4, -0x63c23054

    .line 168
    .line 169
    .line 170
    invoke-virtual {v6, v4}, Lz0/q;->P(I)V

    .line 171
    .line 172
    .line 173
    invoke-static {v6}, Lw0/I1;->a(Lz0/n;)Lw0/H1;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    invoke-virtual {v6, v3}, Lz0/q;->Y(Z)V

    .line 178
    .line 179
    .line 180
    :goto_4
    shr-int/lit8 v0, v0, 0x6

    .line 181
    .line 182
    and-int/lit16 v0, v0, 0x3fe

    .line 183
    .line 184
    const/high16 v3, 0x180000

    .line 185
    .line 186
    or-int v7, v0, v3

    .line 187
    .line 188
    const/4 v3, 0x0

    .line 189
    move-object/from16 v5, p6

    .line 190
    .line 191
    invoke-static/range {v2 .. v7}, Lw0/N1;->a(Loi/a;LV0/f0;Lw0/H1;LH0/h;Lz0/n;I)V

    .line 192
    .line 193
    .line 194
    const/4 v0, 0x1

    .line 195
    move-object v5, v6

    .line 196
    move v6, v0

    .line 197
    move-object v0, v5

    .line 198
    move-object v5, v15

    .line 199
    :goto_5
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 200
    .line 201
    .line 202
    move-result-object v9

    .line 203
    if-eqz v9, :cond_7

    .line 204
    .line 205
    new-instance v0, LSb/i1;

    .line 206
    .line 207
    move-wide/from16 v2, p1

    .line 208
    .line 209
    move-object/from16 v4, p3

    .line 210
    .line 211
    move-object/from16 v7, p6

    .line 212
    .line 213
    move/from16 v8, p8

    .line 214
    .line 215
    invoke-direct/range {v0 .. v8}, LSb/i1;-><init>(ZJLoi/a;LO0/i$a;ZLH0/h;I)V

    .line 216
    .line 217
    .line 218
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 219
    .line 220
    :cond_7
    return-void
.end method
