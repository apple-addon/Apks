.class public final Lw0/q5;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(JJJJJLz0/n;I)Lw0/p5;
    .locals 33

    .line 1
    move-object/from16 v0, p10

    .line 2
    .line 3
    sget-wide v5, LV0/y;->h:J

    .line 4
    .line 5
    sget-object v1, Ly0/Q;->q:Ly0/m;

    .line 6
    .line 7
    invoke-static {v1, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 8
    .line 9
    .line 10
    move-result-wide v7

    .line 11
    and-int/lit8 v1, p11, 0x10

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    sget-object v1, Ly0/Q;->y:Ly0/m;

    .line 16
    .line 17
    invoke-static {v1, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    move-wide v9, v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-wide/from16 v9, p4

    .line 24
    .line 25
    :goto_0
    and-int/lit8 v1, p11, 0x20

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    sget-object v1, Ly0/Q;->B:Ly0/m;

    .line 30
    .line 31
    invoke-static {v1, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 32
    .line 33
    .line 34
    move-result-wide v1

    .line 35
    move-wide v11, v1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move-wide/from16 v11, p6

    .line 38
    .line 39
    :goto_1
    and-int/lit8 v1, p11, 0x40

    .line 40
    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    sget-object v1, Ly0/Q;->x:Ly0/m;

    .line 44
    .line 45
    invoke-static {v1, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 46
    .line 47
    .line 48
    move-result-wide v1

    .line 49
    move-wide v13, v1

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    move-wide/from16 v13, p8

    .line 52
    .line 53
    :goto_2
    sget-object v1, Ly0/Q;->A:Ly0/m;

    .line 54
    .line 55
    invoke-static {v1, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 56
    .line 57
    .line 58
    move-result-wide v15

    .line 59
    sget-object v1, Ly0/Q;->a:Ly0/m;

    .line 60
    .line 61
    invoke-static {v1, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 62
    .line 63
    .line 64
    move-result-wide v1

    .line 65
    sget v3, Ly0/Q;->b:F

    .line 66
    .line 67
    invoke-static {v1, v2, v3}, LV0/y;->b(JF)J

    .line 68
    .line 69
    .line 70
    move-result-wide v1

    .line 71
    sget-object v3, Lw0/q0;->a:Lz0/E1;

    .line 72
    .line 73
    invoke-interface {v0, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    check-cast v4, Lw0/o0;

    .line 78
    .line 79
    move-wide/from16 v17, v5

    .line 80
    .line 81
    iget-wide v4, v4, Lw0/o0;->p:J

    .line 82
    .line 83
    invoke-static {v1, v2, v4, v5}, LF3/m;->A(JJ)J

    .line 84
    .line 85
    .line 86
    move-result-wide v1

    .line 87
    sget-object v4, Ly0/Q;->e:Ly0/m;

    .line 88
    .line 89
    invoke-static {v4, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 90
    .line 91
    .line 92
    move-result-wide v4

    .line 93
    sget v6, Ly0/Q;->f:F

    .line 94
    .line 95
    invoke-static {v4, v5, v6}, LV0/y;->b(JF)J

    .line 96
    .line 97
    .line 98
    move-result-wide v4

    .line 99
    invoke-interface {v0, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v19

    .line 103
    move-wide/from16 p4, v1

    .line 104
    .line 105
    move-object/from16 v1, v19

    .line 106
    .line 107
    check-cast v1, Lw0/o0;

    .line 108
    .line 109
    iget-wide v1, v1, Lw0/o0;->p:J

    .line 110
    .line 111
    invoke-static {v4, v5, v1, v2}, LF3/m;->A(JJ)J

    .line 112
    .line 113
    .line 114
    move-result-wide v19

    .line 115
    sget-object v1, Ly0/Q;->c:Ly0/m;

    .line 116
    .line 117
    invoke-static {v1, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 118
    .line 119
    .line 120
    move-result-wide v1

    .line 121
    sget v4, Ly0/Q;->d:F

    .line 122
    .line 123
    invoke-static {v1, v2, v4}, LV0/y;->b(JF)J

    .line 124
    .line 125
    .line 126
    move-result-wide v1

    .line 127
    invoke-interface {v0, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    check-cast v4, Lw0/o0;

    .line 132
    .line 133
    iget-wide v4, v4, Lw0/o0;->p:J

    .line 134
    .line 135
    invoke-static {v1, v2, v4, v5}, LF3/m;->A(JJ)J

    .line 136
    .line 137
    .line 138
    move-result-wide v23

    .line 139
    sget-object v1, Ly0/Q;->g:Ly0/m;

    .line 140
    .line 141
    invoke-static {v1, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 142
    .line 143
    .line 144
    move-result-wide v1

    .line 145
    sget v4, Ly0/Q;->h:F

    .line 146
    .line 147
    invoke-static {v1, v2, v4}, LV0/y;->b(JF)J

    .line 148
    .line 149
    .line 150
    move-result-wide v1

    .line 151
    invoke-interface {v0, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    check-cast v4, Lw0/o0;

    .line 156
    .line 157
    iget-wide v4, v4, Lw0/o0;->p:J

    .line 158
    .line 159
    invoke-static {v1, v2, v4, v5}, LF3/m;->A(JJ)J

    .line 160
    .line 161
    .line 162
    move-result-wide v25

    .line 163
    sget-object v1, Ly0/Q;->k:Ly0/m;

    .line 164
    .line 165
    invoke-static {v1, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 166
    .line 167
    .line 168
    move-result-wide v1

    .line 169
    invoke-static {v1, v2, v6}, LV0/y;->b(JF)J

    .line 170
    .line 171
    .line 172
    move-result-wide v1

    .line 173
    invoke-interface {v0, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    check-cast v4, Lw0/o0;

    .line 178
    .line 179
    iget-wide v4, v4, Lw0/o0;->p:J

    .line 180
    .line 181
    invoke-static {v1, v2, v4, v5}, LF3/m;->A(JJ)J

    .line 182
    .line 183
    .line 184
    move-result-wide v27

    .line 185
    sget-object v1, Ly0/Q;->l:Ly0/m;

    .line 186
    .line 187
    invoke-static {v1, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 188
    .line 189
    .line 190
    move-result-wide v1

    .line 191
    invoke-static {v1, v2, v6}, LV0/y;->b(JF)J

    .line 192
    .line 193
    .line 194
    move-result-wide v1

    .line 195
    invoke-interface {v0, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    check-cast v4, Lw0/o0;

    .line 200
    .line 201
    iget-wide v4, v4, Lw0/o0;->p:J

    .line 202
    .line 203
    invoke-static {v1, v2, v4, v5}, LF3/m;->A(JJ)J

    .line 204
    .line 205
    .line 206
    move-result-wide v29

    .line 207
    sget-object v1, Ly0/Q;->i:Ly0/m;

    .line 208
    .line 209
    invoke-static {v1, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 210
    .line 211
    .line 212
    move-result-wide v1

    .line 213
    sget v4, Ly0/Q;->j:F

    .line 214
    .line 215
    invoke-static {v1, v2, v4}, LV0/y;->b(JF)J

    .line 216
    .line 217
    .line 218
    move-result-wide v1

    .line 219
    invoke-interface {v0, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    check-cast v0, Lw0/o0;

    .line 224
    .line 225
    iget-wide v3, v0, Lw0/o0;->p:J

    .line 226
    .line 227
    invoke-static {v1, v2, v3, v4}, LF3/m;->A(JJ)J

    .line 228
    .line 229
    .line 230
    move-result-wide v31

    .line 231
    new-instance v0, Lw0/p5;

    .line 232
    .line 233
    move-wide/from16 v21, v17

    .line 234
    .line 235
    move-wide/from16 v1, p0

    .line 236
    .line 237
    move-wide/from16 v3, p2

    .line 238
    .line 239
    move-wide/from16 v5, v17

    .line 240
    .line 241
    move-wide/from16 v17, p4

    .line 242
    .line 243
    invoke-direct/range {v0 .. v32}, Lw0/p5;-><init>(JJJJJJJJJJJJJJJJ)V

    .line 244
    .line 245
    .line 246
    return-object v0
.end method
