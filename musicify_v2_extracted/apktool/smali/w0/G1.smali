.class public final Lw0/G1;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget v0, Ly0/w;->a:F

    .line 2
    .line 3
    sput v0, Lw0/G1;->a:F

    .line 4
    .line 5
    return-void
.end method

.method public static a(JJJJJJLz0/n;I)Lw0/V3;
    .locals 62

    .line 1
    sget-wide v0, LV0/y;->i:J

    .line 2
    .line 3
    and-int/lit8 v2, p13, 0x10

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    move-wide v2, v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-wide/from16 v2, p4

    .line 10
    .line 11
    :goto_0
    sget-object v4, Lw0/q0;->a:Lz0/E1;

    .line 12
    .line 13
    move-object/from16 v5, p12

    .line 14
    .line 15
    invoke-interface {v5, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    check-cast v4, Lw0/o0;

    .line 20
    .line 21
    iget-object v5, v4, Lw0/o0;->b0:Lw0/V3;

    .line 22
    .line 23
    if-nez v5, :cond_1

    .line 24
    .line 25
    new-instance v6, Lw0/V3;

    .line 26
    .line 27
    sget-wide v7, LV0/y;->h:J

    .line 28
    .line 29
    sget-object v5, Ly0/w;->s:Ly0/m;

    .line 30
    .line 31
    invoke-static {v4, v5}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 32
    .line 33
    .line 34
    move-result-wide v9

    .line 35
    sget-object v5, Ly0/w;->w:Ly0/m;

    .line 36
    .line 37
    invoke-static {v4, v5}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 38
    .line 39
    .line 40
    move-result-wide v11

    .line 41
    sget-object v5, Ly0/w;->A:Ly0/m;

    .line 42
    .line 43
    invoke-static {v4, v5}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 44
    .line 45
    .line 46
    move-result-wide v13

    .line 47
    sget-object v5, Ly0/w;->b:Ly0/m;

    .line 48
    .line 49
    move-wide/from16 v33, v0

    .line 50
    .line 51
    invoke-static {v4, v5}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    sget v5, Ly0/w;->c:F

    .line 56
    .line 57
    invoke-static {v0, v1, v5}, LV0/y;->b(JF)J

    .line 58
    .line 59
    .line 60
    move-result-wide v17

    .line 61
    sget-object v0, Ly0/w;->t:Ly0/m;

    .line 62
    .line 63
    invoke-static {v4, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 64
    .line 65
    .line 66
    move-result-wide v0

    .line 67
    sget v5, Ly0/w;->u:F

    .line 68
    .line 69
    invoke-static {v0, v1, v5}, LV0/y;->b(JF)J

    .line 70
    .line 71
    .line 72
    move-result-wide v19

    .line 73
    sget-object v0, Ly0/w;->x:Ly0/m;

    .line 74
    .line 75
    invoke-static {v4, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 76
    .line 77
    .line 78
    move-result-wide v0

    .line 79
    sget v5, Ly0/w;->y:F

    .line 80
    .line 81
    invoke-static {v0, v1, v5}, LV0/y;->b(JF)J

    .line 82
    .line 83
    .line 84
    move-result-wide v21

    .line 85
    sget-object v0, Ly0/w;->j:Ly0/m;

    .line 86
    .line 87
    invoke-static {v4, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 88
    .line 89
    .line 90
    move-result-wide v23

    .line 91
    sget-object v0, Ly0/w;->f:Ly0/m;

    .line 92
    .line 93
    invoke-static {v4, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 94
    .line 95
    .line 96
    move-result-wide v0

    .line 97
    sget v5, Ly0/w;->g:F

    .line 98
    .line 99
    invoke-static {v0, v1, v5}, LV0/y;->b(JF)J

    .line 100
    .line 101
    .line 102
    move-result-wide v25

    .line 103
    sget-object v0, Ly0/w;->r:Ly0/m;

    .line 104
    .line 105
    invoke-static {v4, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 106
    .line 107
    .line 108
    move-result-wide v27

    .line 109
    sget-object v0, Ly0/w;->v:Ly0/m;

    .line 110
    .line 111
    invoke-static {v4, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 112
    .line 113
    .line 114
    move-result-wide v29

    .line 115
    sget-object v0, Ly0/w;->z:Ly0/m;

    .line 116
    .line 117
    invoke-static {v4, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 118
    .line 119
    .line 120
    move-result-wide v31

    .line 121
    move-wide v15, v7

    .line 122
    invoke-direct/range {v6 .. v32}, Lw0/V3;-><init>(JJJJJJJJJJJJJ)V

    .line 123
    .line 124
    .line 125
    iput-object v6, v4, Lw0/o0;->b0:Lw0/V3;

    .line 126
    .line 127
    move-object v5, v6

    .line 128
    goto :goto_1

    .line 129
    :cond_1
    move-wide/from16 v33, v0

    .line 130
    .line 131
    :goto_1
    const-wide/16 v0, 0x10

    .line 132
    .line 133
    cmp-long v4, p0, v0

    .line 134
    .line 135
    if-eqz v4, :cond_2

    .line 136
    .line 137
    move-wide/from16 v36, p0

    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_2
    iget-wide v6, v5, Lw0/V3;->a:J

    .line 141
    .line 142
    move-wide/from16 v36, v6

    .line 143
    .line 144
    :goto_2
    cmp-long v4, p2, v0

    .line 145
    .line 146
    if-eqz v4, :cond_3

    .line 147
    .line 148
    move-wide/from16 v38, p2

    .line 149
    .line 150
    goto :goto_3

    .line 151
    :cond_3
    iget-wide v6, v5, Lw0/V3;->b:J

    .line 152
    .line 153
    move-wide/from16 v38, v6

    .line 154
    .line 155
    :goto_3
    cmp-long v4, v33, v0

    .line 156
    .line 157
    if-eqz v4, :cond_4

    .line 158
    .line 159
    move-wide/from16 v40, v33

    .line 160
    .line 161
    goto :goto_4

    .line 162
    :cond_4
    iget-wide v6, v5, Lw0/V3;->c:J

    .line 163
    .line 164
    move-wide/from16 v40, v6

    .line 165
    .line 166
    :goto_4
    if-eqz v4, :cond_5

    .line 167
    .line 168
    move-wide/from16 v42, v33

    .line 169
    .line 170
    goto :goto_5

    .line 171
    :cond_5
    iget-wide v6, v5, Lw0/V3;->d:J

    .line 172
    .line 173
    move-wide/from16 v42, v6

    .line 174
    .line 175
    :goto_5
    cmp-long v4, v33, v0

    .line 176
    .line 177
    if-eqz v4, :cond_6

    .line 178
    .line 179
    move-wide/from16 v44, v33

    .line 180
    .line 181
    goto :goto_6

    .line 182
    :cond_6
    iget-wide v6, v5, Lw0/V3;->e:J

    .line 183
    .line 184
    move-wide/from16 v44, v6

    .line 185
    .line 186
    :goto_6
    cmp-long v4, v2, v0

    .line 187
    .line 188
    if-eqz v4, :cond_7

    .line 189
    .line 190
    :goto_7
    move-wide/from16 v46, v2

    .line 191
    .line 192
    goto :goto_8

    .line 193
    :cond_7
    iget-wide v2, v5, Lw0/V3;->f:J

    .line 194
    .line 195
    goto :goto_7

    .line 196
    :goto_8
    cmp-long v2, v33, v0

    .line 197
    .line 198
    if-eqz v2, :cond_8

    .line 199
    .line 200
    move-wide/from16 v48, v33

    .line 201
    .line 202
    goto :goto_9

    .line 203
    :cond_8
    iget-wide v2, v5, Lw0/V3;->g:J

    .line 204
    .line 205
    move-wide/from16 v48, v2

    .line 206
    .line 207
    :goto_9
    cmp-long v2, v33, v0

    .line 208
    .line 209
    if-eqz v2, :cond_9

    .line 210
    .line 211
    move-wide/from16 v50, v33

    .line 212
    .line 213
    goto :goto_a

    .line 214
    :cond_9
    iget-wide v2, v5, Lw0/V3;->h:J

    .line 215
    .line 216
    move-wide/from16 v50, v2

    .line 217
    .line 218
    :goto_a
    cmp-long v2, p6, v0

    .line 219
    .line 220
    if-eqz v2, :cond_a

    .line 221
    .line 222
    move-wide/from16 v52, p6

    .line 223
    .line 224
    goto :goto_b

    .line 225
    :cond_a
    iget-wide v2, v5, Lw0/V3;->i:J

    .line 226
    .line 227
    move-wide/from16 v52, v2

    .line 228
    .line 229
    :goto_b
    cmp-long v2, v33, v0

    .line 230
    .line 231
    if-eqz v2, :cond_b

    .line 232
    .line 233
    move-wide/from16 v54, v33

    .line 234
    .line 235
    goto :goto_c

    .line 236
    :cond_b
    iget-wide v2, v5, Lw0/V3;->j:J

    .line 237
    .line 238
    move-wide/from16 v54, v2

    .line 239
    .line 240
    :goto_c
    cmp-long v2, p8, v0

    .line 241
    .line 242
    if-eqz v2, :cond_c

    .line 243
    .line 244
    move-wide/from16 v56, p8

    .line 245
    .line 246
    goto :goto_d

    .line 247
    :cond_c
    iget-wide v2, v5, Lw0/V3;->k:J

    .line 248
    .line 249
    move-wide/from16 v56, v2

    .line 250
    .line 251
    :goto_d
    cmp-long v2, p10, v0

    .line 252
    .line 253
    if-eqz v2, :cond_d

    .line 254
    .line 255
    move-wide/from16 v58, p10

    .line 256
    .line 257
    goto :goto_e

    .line 258
    :cond_d
    iget-wide v2, v5, Lw0/V3;->l:J

    .line 259
    .line 260
    move-wide/from16 v58, v2

    .line 261
    .line 262
    :goto_e
    cmp-long v0, v33, v0

    .line 263
    .line 264
    if-eqz v0, :cond_e

    .line 265
    .line 266
    move-wide/from16 v60, v33

    .line 267
    .line 268
    goto :goto_f

    .line 269
    :cond_e
    iget-wide v0, v5, Lw0/V3;->m:J

    .line 270
    .line 271
    move-wide/from16 v60, v0

    .line 272
    .line 273
    :goto_f
    new-instance v35, Lw0/V3;

    .line 274
    .line 275
    invoke-direct/range {v35 .. v61}, Lw0/V3;-><init>(JJJJJJJJJJJJJ)V

    .line 276
    .line 277
    .line 278
    return-object v35
.end method
