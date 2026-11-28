.class public final Lw0/q0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw0/q0$a;
    }
.end annotation


# static fields
.field public static final a:Lz0/E1;

.field public static final b:Lz0/E1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lw0/p0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lz0/E1;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Lz0/C;-><init>(Loi/a;)V

    .line 9
    .line 10
    .line 11
    sput-object v1, Lw0/q0;->a:Lz0/E1;

    .line 12
    .line 13
    new-instance v0, LJ0/b;

    .line 14
    .line 15
    const/4 v1, 0x5

    .line 16
    invoke-direct {v0, v1}, LJ0/b;-><init>(I)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Lz0/E1;

    .line 20
    .line 21
    invoke-direct {v1, v0}, Lz0/C;-><init>(Loi/a;)V

    .line 22
    .line 23
    .line 24
    sput-object v1, Lw0/q0;->b:Lz0/E1;

    .line 25
    .line 26
    return-void
.end method

.method public static final a(Lw0/o0;J)J
    .locals 5

    .line 1
    iget-wide v0, p0, Lw0/o0;->a:J

    .line 2
    .line 3
    invoke-static {p1, p2, v0, v1}, LV0/y;->c(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-wide p0, p0, Lw0/o0;->b:J

    .line 10
    .line 11
    return-wide p0

    .line 12
    :cond_0
    iget-wide v0, p0, Lw0/o0;->f:J

    .line 13
    .line 14
    invoke-static {p1, p2, v0, v1}, LV0/y;->c(JJ)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-wide p0, p0, Lw0/o0;->g:J

    .line 21
    .line 22
    return-wide p0

    .line 23
    :cond_1
    iget-wide v0, p0, Lw0/o0;->j:J

    .line 24
    .line 25
    invoke-static {p1, p2, v0, v1}, LV0/y;->c(JJ)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget-wide p0, p0, Lw0/o0;->k:J

    .line 32
    .line 33
    return-wide p0

    .line 34
    :cond_2
    iget-wide v0, p0, Lw0/o0;->n:J

    .line 35
    .line 36
    invoke-static {p1, p2, v0, v1}, LV0/y;->c(JJ)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    iget-wide p0, p0, Lw0/o0;->o:J

    .line 43
    .line 44
    return-wide p0

    .line 45
    :cond_3
    iget-wide v0, p0, Lw0/o0;->w:J

    .line 46
    .line 47
    invoke-static {p1, p2, v0, v1}, LV0/y;->c(JJ)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_4

    .line 52
    .line 53
    iget-wide p0, p0, Lw0/o0;->x:J

    .line 54
    .line 55
    return-wide p0

    .line 56
    :cond_4
    iget-wide v0, p0, Lw0/o0;->c:J

    .line 57
    .line 58
    invoke-static {p1, p2, v0, v1}, LV0/y;->c(JJ)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_5

    .line 63
    .line 64
    iget-wide p0, p0, Lw0/o0;->d:J

    .line 65
    .line 66
    return-wide p0

    .line 67
    :cond_5
    iget-wide v0, p0, Lw0/o0;->h:J

    .line 68
    .line 69
    invoke-static {p1, p2, v0, v1}, LV0/y;->c(JJ)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_6

    .line 74
    .line 75
    iget-wide p0, p0, Lw0/o0;->i:J

    .line 76
    .line 77
    return-wide p0

    .line 78
    :cond_6
    iget-wide v0, p0, Lw0/o0;->l:J

    .line 79
    .line 80
    invoke-static {p1, p2, v0, v1}, LV0/y;->c(JJ)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_7

    .line 85
    .line 86
    iget-wide p0, p0, Lw0/o0;->m:J

    .line 87
    .line 88
    return-wide p0

    .line 89
    :cond_7
    iget-wide v0, p0, Lw0/o0;->y:J

    .line 90
    .line 91
    invoke-static {p1, p2, v0, v1}, LV0/y;->c(JJ)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_8

    .line 96
    .line 97
    iget-wide p0, p0, Lw0/o0;->z:J

    .line 98
    .line 99
    return-wide p0

    .line 100
    :cond_8
    iget-wide v0, p0, Lw0/o0;->u:J

    .line 101
    .line 102
    invoke-static {p1, p2, v0, v1}, LV0/y;->c(JJ)Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-eqz v0, :cond_9

    .line 107
    .line 108
    iget-wide p0, p0, Lw0/o0;->v:J

    .line 109
    .line 110
    return-wide p0

    .line 111
    :cond_9
    iget-wide v0, p0, Lw0/o0;->p:J

    .line 112
    .line 113
    invoke-static {p1, p2, v0, v1}, LV0/y;->c(JJ)Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    iget-wide v1, p0, Lw0/o0;->q:J

    .line 118
    .line 119
    if-eqz v0, :cond_a

    .line 120
    .line 121
    return-wide v1

    .line 122
    :cond_a
    iget-wide v3, p0, Lw0/o0;->r:J

    .line 123
    .line 124
    invoke-static {p1, p2, v3, v4}, LV0/y;->c(JJ)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_b

    .line 129
    .line 130
    iget-wide p0, p0, Lw0/o0;->s:J

    .line 131
    .line 132
    return-wide p0

    .line 133
    :cond_b
    iget-wide v3, p0, Lw0/o0;->D:J

    .line 134
    .line 135
    invoke-static {p1, p2, v3, v4}, LV0/y;->c(JJ)Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_c

    .line 140
    .line 141
    return-wide v1

    .line 142
    :cond_c
    iget-wide v3, p0, Lw0/o0;->F:J

    .line 143
    .line 144
    invoke-static {p1, p2, v3, v4}, LV0/y;->c(JJ)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-eqz v0, :cond_d

    .line 149
    .line 150
    return-wide v1

    .line 151
    :cond_d
    iget-wide v3, p0, Lw0/o0;->G:J

    .line 152
    .line 153
    invoke-static {p1, p2, v3, v4}, LV0/y;->c(JJ)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_e

    .line 158
    .line 159
    return-wide v1

    .line 160
    :cond_e
    iget-wide v3, p0, Lw0/o0;->H:J

    .line 161
    .line 162
    invoke-static {p1, p2, v3, v4}, LV0/y;->c(JJ)Z

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    if-eqz v0, :cond_f

    .line 167
    .line 168
    return-wide v1

    .line 169
    :cond_f
    iget-wide v3, p0, Lw0/o0;->I:J

    .line 170
    .line 171
    invoke-static {p1, p2, v3, v4}, LV0/y;->c(JJ)Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-eqz v0, :cond_10

    .line 176
    .line 177
    return-wide v1

    .line 178
    :cond_10
    iget-wide v3, p0, Lw0/o0;->J:J

    .line 179
    .line 180
    invoke-static {p1, p2, v3, v4}, LV0/y;->c(JJ)Z

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    if-eqz v0, :cond_11

    .line 185
    .line 186
    return-wide v1

    .line 187
    :cond_11
    iget-wide v3, p0, Lw0/o0;->E:J

    .line 188
    .line 189
    invoke-static {p1, p2, v3, v4}, LV0/y;->c(JJ)Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-eqz v0, :cond_12

    .line 194
    .line 195
    return-wide v1

    .line 196
    :cond_12
    iget-wide v0, p0, Lw0/o0;->K:J

    .line 197
    .line 198
    invoke-static {p1, p2, v0, v1}, LV0/y;->c(JJ)Z

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    iget-wide v1, p0, Lw0/o0;->M:J

    .line 203
    .line 204
    if-eqz v0, :cond_13

    .line 205
    .line 206
    return-wide v1

    .line 207
    :cond_13
    iget-wide v3, p0, Lw0/o0;->L:J

    .line 208
    .line 209
    invoke-static {p1, p2, v3, v4}, LV0/y;->c(JJ)Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    if-eqz v0, :cond_14

    .line 214
    .line 215
    return-wide v1

    .line 216
    :cond_14
    iget-wide v0, p0, Lw0/o0;->O:J

    .line 217
    .line 218
    invoke-static {p1, p2, v0, v1}, LV0/y;->c(JJ)Z

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    iget-wide v1, p0, Lw0/o0;->Q:J

    .line 223
    .line 224
    if-eqz v0, :cond_15

    .line 225
    .line 226
    return-wide v1

    .line 227
    :cond_15
    iget-wide v3, p0, Lw0/o0;->P:J

    .line 228
    .line 229
    invoke-static {p1, p2, v3, v4}, LV0/y;->c(JJ)Z

    .line 230
    .line 231
    .line 232
    move-result v0

    .line 233
    if-eqz v0, :cond_16

    .line 234
    .line 235
    return-wide v1

    .line 236
    :cond_16
    iget-wide v0, p0, Lw0/o0;->S:J

    .line 237
    .line 238
    invoke-static {p1, p2, v0, v1}, LV0/y;->c(JJ)Z

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    iget-wide v1, p0, Lw0/o0;->U:J

    .line 243
    .line 244
    if-eqz v0, :cond_17

    .line 245
    .line 246
    return-wide v1

    .line 247
    :cond_17
    iget-wide v3, p0, Lw0/o0;->T:J

    .line 248
    .line 249
    invoke-static {p1, p2, v3, v4}, LV0/y;->c(JJ)Z

    .line 250
    .line 251
    .line 252
    move-result p0

    .line 253
    if-eqz p0, :cond_18

    .line 254
    .line 255
    return-wide v1

    .line 256
    :cond_18
    sget p0, LV0/y;->j:I

    .line 257
    .line 258
    sget-wide p0, LV0/y;->i:J

    .line 259
    .line 260
    return-wide p0
.end method

.method public static final b(JLz0/n;)J
    .locals 2

    .line 1
    const v0, 0x553c0da

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lw0/q0;->a:Lz0/E1;

    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lw0/o0;

    .line 14
    .line 15
    invoke-static {v0, p0, p1}, Lw0/q0;->a(Lw0/o0;J)J

    .line 16
    .line 17
    .line 18
    move-result-wide p0

    .line 19
    const-wide/16 v0, 0x10

    .line 20
    .line 21
    cmp-long v0, p0, v0

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object p0, Lw0/w0;->a:Lz0/T;

    .line 27
    .line 28
    invoke-interface {p2, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, LV0/y;

    .line 33
    .line 34
    iget-wide p0, p0, LV0/y;->a:J

    .line 35
    .line 36
    :goto_0
    invoke-interface {p2}, Lz0/n;->J()V

    .line 37
    .line 38
    .line 39
    return-wide p0
.end method

.method public static c(JJJJJJJJJJJJJJJI)Lw0/o0;
    .locals 100

    .line 1
    move/from16 v0, p30

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x2

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    sget-wide v1, Ly0/k;->i:J

    .line 8
    .line 9
    move-wide v6, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-wide/from16 v6, p2

    .line 12
    .line 13
    :goto_0
    and-int/lit8 v1, v0, 0x4

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    sget-wide v1, Ly0/k;->y:J

    .line 18
    .line 19
    move-wide v8, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-wide/from16 v8, p4

    .line 22
    .line 23
    :goto_1
    and-int/lit8 v1, v0, 0x8

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    sget-wide v1, Ly0/k;->j:J

    .line 28
    .line 29
    move-wide v10, v1

    .line 30
    goto :goto_2

    .line 31
    :cond_2
    move-wide/from16 v10, p6

    .line 32
    .line 33
    :goto_2
    sget-wide v12, Ly0/k;->e:J

    .line 34
    .line 35
    and-int/lit8 v1, v0, 0x40

    .line 36
    .line 37
    if-eqz v1, :cond_3

    .line 38
    .line 39
    sget-wide v1, Ly0/k;->m:J

    .line 40
    .line 41
    move-wide/from16 v16, v1

    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_3
    move-wide/from16 v16, p10

    .line 45
    .line 46
    :goto_3
    and-int/lit16 v1, v0, 0x80

    .line 47
    .line 48
    if-eqz v1, :cond_4

    .line 49
    .line 50
    sget-wide v1, Ly0/k;->C:J

    .line 51
    .line 52
    move-wide/from16 v18, v1

    .line 53
    .line 54
    goto :goto_4

    .line 55
    :cond_4
    move-wide/from16 v18, p12

    .line 56
    .line 57
    :goto_4
    and-int/lit16 v1, v0, 0x100

    .line 58
    .line 59
    if-eqz v1, :cond_5

    .line 60
    .line 61
    sget-wide v1, Ly0/k;->n:J

    .line 62
    .line 63
    move-wide/from16 v20, v1

    .line 64
    .line 65
    goto :goto_5

    .line 66
    :cond_5
    move-wide/from16 v20, p14

    .line 67
    .line 68
    :goto_5
    and-int/lit16 v1, v0, 0x400

    .line 69
    .line 70
    if-eqz v1, :cond_6

    .line 71
    .line 72
    sget-wide v1, Ly0/k;->s:J

    .line 73
    .line 74
    move-wide/from16 v24, v1

    .line 75
    .line 76
    goto :goto_6

    .line 77
    :cond_6
    move-wide/from16 v24, p18

    .line 78
    .line 79
    :goto_6
    and-int/lit16 v1, v0, 0x800

    .line 80
    .line 81
    if-eqz v1, :cond_7

    .line 82
    .line 83
    sget-wide v1, Ly0/k;->O:J

    .line 84
    .line 85
    move-wide/from16 v26, v1

    .line 86
    .line 87
    goto :goto_7

    .line 88
    :cond_7
    move-wide/from16 v26, p20

    .line 89
    .line 90
    :goto_7
    and-int/lit16 v1, v0, 0x1000

    .line 91
    .line 92
    if-eqz v1, :cond_8

    .line 93
    .line 94
    sget-wide v1, Ly0/k;->t:J

    .line 95
    .line 96
    move-wide/from16 v28, v1

    .line 97
    .line 98
    goto :goto_8

    .line 99
    :cond_8
    move-wide/from16 v28, p22

    .line 100
    .line 101
    :goto_8
    and-int/lit16 v1, v0, 0x2000

    .line 102
    .line 103
    if-eqz v1, :cond_9

    .line 104
    .line 105
    sget-wide v1, Ly0/k;->a:J

    .line 106
    .line 107
    move-wide/from16 v30, v1

    .line 108
    .line 109
    goto :goto_9

    .line 110
    :cond_9
    move-wide/from16 v30, p24

    .line 111
    .line 112
    :goto_9
    sget-wide v34, Ly0/k;->F:J

    .line 113
    .line 114
    const/high16 v1, 0x10000

    .line 115
    .line 116
    and-int/2addr v0, v1

    .line 117
    if-eqz v0, :cond_a

    .line 118
    .line 119
    sget-wide v0, Ly0/k;->q:J

    .line 120
    .line 121
    move-wide/from16 v36, v0

    .line 122
    .line 123
    goto :goto_a

    .line 124
    :cond_a
    move-wide/from16 v36, p28

    .line 125
    .line 126
    :goto_a
    sget-wide v38, Ly0/k;->N:J

    .line 127
    .line 128
    sget-wide v40, Ly0/k;->r:J

    .line 129
    .line 130
    sget-wide v44, Ly0/k;->f:J

    .line 131
    .line 132
    sget-wide v46, Ly0/k;->d:J

    .line 133
    .line 134
    sget-wide v48, Ly0/k;->b:J

    .line 135
    .line 136
    sget-wide v50, Ly0/k;->g:J

    .line 137
    .line 138
    sget-wide v52, Ly0/k;->c:J

    .line 139
    .line 140
    sget-wide v54, Ly0/k;->h:J

    .line 141
    .line 142
    sget-wide v56, Ly0/k;->w:J

    .line 143
    .line 144
    sget-wide v58, Ly0/k;->x:J

    .line 145
    .line 146
    sget-wide v60, Ly0/k;->B:J

    .line 147
    .line 148
    sget-wide v62, Ly0/k;->G:J

    .line 149
    .line 150
    sget-wide v66, Ly0/k;->H:J

    .line 151
    .line 152
    sget-wide v68, Ly0/k;->I:J

    .line 153
    .line 154
    sget-wide v70, Ly0/k;->J:J

    .line 155
    .line 156
    sget-wide v72, Ly0/k;->K:J

    .line 157
    .line 158
    sget-wide v74, Ly0/k;->L:J

    .line 159
    .line 160
    sget-wide v64, Ly0/k;->M:J

    .line 161
    .line 162
    sget-wide v76, Ly0/k;->z:J

    .line 163
    .line 164
    sget-wide v78, Ly0/k;->A:J

    .line 165
    .line 166
    sget-wide v80, Ly0/k;->k:J

    .line 167
    .line 168
    sget-wide v82, Ly0/k;->l:J

    .line 169
    .line 170
    sget-wide v84, Ly0/k;->D:J

    .line 171
    .line 172
    sget-wide v86, Ly0/k;->E:J

    .line 173
    .line 174
    sget-wide v88, Ly0/k;->o:J

    .line 175
    .line 176
    sget-wide v90, Ly0/k;->p:J

    .line 177
    .line 178
    sget-wide v92, Ly0/k;->P:J

    .line 179
    .line 180
    sget-wide v94, Ly0/k;->Q:J

    .line 181
    .line 182
    sget-wide v96, Ly0/k;->u:J

    .line 183
    .line 184
    sget-wide v98, Ly0/k;->v:J

    .line 185
    .line 186
    new-instance v3, Lw0/o0;

    .line 187
    .line 188
    move-wide/from16 v42, p0

    .line 189
    .line 190
    move-wide/from16 v4, p0

    .line 191
    .line 192
    move-wide/from16 v14, p8

    .line 193
    .line 194
    move-wide/from16 v22, p16

    .line 195
    .line 196
    move-wide/from16 v32, p26

    .line 197
    .line 198
    invoke-direct/range {v3 .. v99}, Lw0/o0;-><init>(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)V

    .line 199
    .line 200
    .line 201
    return-object v3
.end method

.method public static final d(Lw0/o0;Ly0/m;)J
    .locals 1

    .line 1
    sget-object v0, Lw0/q0$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    packed-switch p1, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    new-instance p0, Lai/n;

    .line 13
    .line 14
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0

    .line 18
    :pswitch_0
    iget-wide p0, p0, Lw0/o0;->V:J

    .line 19
    .line 20
    return-wide p0

    .line 21
    :pswitch_1
    iget-wide p0, p0, Lw0/o0;->U:J

    .line 22
    .line 23
    return-wide p0

    .line 24
    :pswitch_2
    iget-wide p0, p0, Lw0/o0;->T:J

    .line 25
    .line 26
    return-wide p0

    .line 27
    :pswitch_3
    iget-wide p0, p0, Lw0/o0;->S:J

    .line 28
    .line 29
    return-wide p0

    .line 30
    :pswitch_4
    iget-wide p0, p0, Lw0/o0;->R:J

    .line 31
    .line 32
    return-wide p0

    .line 33
    :pswitch_5
    iget-wide p0, p0, Lw0/o0;->Q:J

    .line 34
    .line 35
    return-wide p0

    .line 36
    :pswitch_6
    iget-wide p0, p0, Lw0/o0;->P:J

    .line 37
    .line 38
    return-wide p0

    .line 39
    :pswitch_7
    iget-wide p0, p0, Lw0/o0;->O:J

    .line 40
    .line 41
    return-wide p0

    .line 42
    :pswitch_8
    iget-wide p0, p0, Lw0/o0;->N:J

    .line 43
    .line 44
    return-wide p0

    .line 45
    :pswitch_9
    iget-wide p0, p0, Lw0/o0;->M:J

    .line 46
    .line 47
    return-wide p0

    .line 48
    :pswitch_a
    iget-wide p0, p0, Lw0/o0;->L:J

    .line 49
    .line 50
    return-wide p0

    .line 51
    :pswitch_b
    iget-wide p0, p0, Lw0/o0;->K:J

    .line 52
    .line 53
    return-wide p0

    .line 54
    :pswitch_c
    iget-wide p0, p0, Lw0/o0;->l:J

    .line 55
    .line 56
    return-wide p0

    .line 57
    :pswitch_d
    iget-wide p0, p0, Lw0/o0;->j:J

    .line 58
    .line 59
    return-wide p0

    .line 60
    :pswitch_e
    iget-wide p0, p0, Lw0/o0;->E:J

    .line 61
    .line 62
    return-wide p0

    .line 63
    :pswitch_f
    iget-wide p0, p0, Lw0/o0;->J:J

    .line 64
    .line 65
    return-wide p0

    .line 66
    :pswitch_10
    iget-wide p0, p0, Lw0/o0;->I:J

    .line 67
    .line 68
    return-wide p0

    .line 69
    :pswitch_11
    iget-wide p0, p0, Lw0/o0;->H:J

    .line 70
    .line 71
    return-wide p0

    .line 72
    :pswitch_12
    iget-wide p0, p0, Lw0/o0;->G:J

    .line 73
    .line 74
    return-wide p0

    .line 75
    :pswitch_13
    iget-wide p0, p0, Lw0/o0;->F:J

    .line 76
    .line 77
    return-wide p0

    .line 78
    :pswitch_14
    iget-wide p0, p0, Lw0/o0;->D:J

    .line 79
    .line 80
    return-wide p0

    .line 81
    :pswitch_15
    iget-wide p0, p0, Lw0/o0;->r:J

    .line 82
    .line 83
    return-wide p0

    .line 84
    :pswitch_16
    iget-wide p0, p0, Lw0/o0;->p:J

    .line 85
    .line 86
    return-wide p0

    .line 87
    :pswitch_17
    iget-wide p0, p0, Lw0/o0;->h:J

    .line 88
    .line 89
    return-wide p0

    .line 90
    :pswitch_18
    iget-wide p0, p0, Lw0/o0;->f:J

    .line 91
    .line 92
    return-wide p0

    .line 93
    :pswitch_19
    iget-wide p0, p0, Lw0/o0;->C:J

    .line 94
    .line 95
    return-wide p0

    .line 96
    :pswitch_1a
    iget-wide p0, p0, Lw0/o0;->c:J

    .line 97
    .line 98
    return-wide p0

    .line 99
    :pswitch_1b
    iget-wide p0, p0, Lw0/o0;->a:J

    .line 100
    .line 101
    return-wide p0

    .line 102
    :pswitch_1c
    iget-wide p0, p0, Lw0/o0;->B:J

    .line 103
    .line 104
    return-wide p0

    .line 105
    :pswitch_1d
    iget-wide p0, p0, Lw0/o0;->A:J

    .line 106
    .line 107
    return-wide p0

    .line 108
    :pswitch_1e
    iget-wide p0, p0, Lw0/o0;->m:J

    .line 109
    .line 110
    return-wide p0

    .line 111
    :pswitch_1f
    iget-wide p0, p0, Lw0/o0;->k:J

    .line 112
    .line 113
    return-wide p0

    .line 114
    :pswitch_20
    iget-wide p0, p0, Lw0/o0;->t:J

    .line 115
    .line 116
    return-wide p0

    .line 117
    :pswitch_21
    iget-wide p0, p0, Lw0/o0;->s:J

    .line 118
    .line 119
    return-wide p0

    .line 120
    :pswitch_22
    iget-wide p0, p0, Lw0/o0;->q:J

    .line 121
    .line 122
    return-wide p0

    .line 123
    :pswitch_23
    iget-wide p0, p0, Lw0/o0;->i:J

    .line 124
    .line 125
    return-wide p0

    .line 126
    :pswitch_24
    iget-wide p0, p0, Lw0/o0;->g:J

    .line 127
    .line 128
    return-wide p0

    .line 129
    :pswitch_25
    iget-wide p0, p0, Lw0/o0;->d:J

    .line 130
    .line 131
    return-wide p0

    .line 132
    :pswitch_26
    iget-wide p0, p0, Lw0/o0;->b:J

    .line 133
    .line 134
    return-wide p0

    .line 135
    :pswitch_27
    iget-wide p0, p0, Lw0/o0;->z:J

    .line 136
    .line 137
    return-wide p0

    .line 138
    :pswitch_28
    iget-wide p0, p0, Lw0/o0;->x:J

    .line 139
    .line 140
    return-wide p0

    .line 141
    :pswitch_29
    iget-wide p0, p0, Lw0/o0;->o:J

    .line 142
    .line 143
    return-wide p0

    .line 144
    :pswitch_2a
    iget-wide p0, p0, Lw0/o0;->u:J

    .line 145
    .line 146
    return-wide p0

    .line 147
    :pswitch_2b
    iget-wide p0, p0, Lw0/o0;->e:J

    .line 148
    .line 149
    return-wide p0

    .line 150
    :pswitch_2c
    iget-wide p0, p0, Lw0/o0;->v:J

    .line 151
    .line 152
    return-wide p0

    .line 153
    :pswitch_2d
    iget-wide p0, p0, Lw0/o0;->y:J

    .line 154
    .line 155
    return-wide p0

    .line 156
    :pswitch_2e
    iget-wide p0, p0, Lw0/o0;->w:J

    .line 157
    .line 158
    return-wide p0

    .line 159
    :pswitch_2f
    iget-wide p0, p0, Lw0/o0;->n:J

    .line 160
    .line 161
    return-wide p0

    .line 162
    nop

    .line 163
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final e(Ly0/m;Lz0/n;)J
    .locals 1

    .line 1
    sget-object v0, Lw0/q0;->a:Lz0/E1;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lw0/o0;

    .line 8
    .line 9
    invoke-static {p1, p0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    return-wide p0
.end method

.method public static f(JJJJJJJJJJJJJJJI)Lw0/o0;
    .locals 100

    .line 1
    move/from16 v0, p30

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    sget-wide v1, Ly0/l;->z:J

    .line 8
    .line 9
    move-wide v4, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-wide/from16 v4, p0

    .line 12
    .line 13
    :goto_0
    and-int/lit8 v1, v0, 0x2

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    sget-wide v1, Ly0/l;->j:J

    .line 18
    .line 19
    move-wide v6, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-wide/from16 v6, p2

    .line 22
    .line 23
    :goto_1
    and-int/lit8 v1, v0, 0x4

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    sget-wide v1, Ly0/l;->A:J

    .line 28
    .line 29
    move-wide v8, v1

    .line 30
    goto :goto_2

    .line 31
    :cond_2
    move-wide/from16 v8, p4

    .line 32
    .line 33
    :goto_2
    and-int/lit8 v1, v0, 0x8

    .line 34
    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    sget-wide v1, Ly0/l;->k:J

    .line 38
    .line 39
    move-wide v10, v1

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    move-wide/from16 v10, p6

    .line 42
    .line 43
    :goto_3
    sget-wide v12, Ly0/l;->e:J

    .line 44
    .line 45
    and-int/lit8 v1, v0, 0x20

    .line 46
    .line 47
    if-eqz v1, :cond_4

    .line 48
    .line 49
    sget-wide v1, Ly0/l;->E:J

    .line 50
    .line 51
    move-wide v14, v1

    .line 52
    goto :goto_4

    .line 53
    :cond_4
    move-wide/from16 v14, p8

    .line 54
    .line 55
    :goto_4
    and-int/lit8 v1, v0, 0x40

    .line 56
    .line 57
    if-eqz v1, :cond_5

    .line 58
    .line 59
    sget-wide v1, Ly0/l;->n:J

    .line 60
    .line 61
    move-wide/from16 v16, v1

    .line 62
    .line 63
    goto :goto_5

    .line 64
    :cond_5
    move-wide/from16 v16, p10

    .line 65
    .line 66
    :goto_5
    and-int/lit16 v1, v0, 0x80

    .line 67
    .line 68
    if-eqz v1, :cond_6

    .line 69
    .line 70
    sget-wide v1, Ly0/l;->F:J

    .line 71
    .line 72
    move-wide/from16 v18, v1

    .line 73
    .line 74
    goto :goto_6

    .line 75
    :cond_6
    move-wide/from16 v18, p12

    .line 76
    .line 77
    :goto_6
    and-int/lit16 v1, v0, 0x100

    .line 78
    .line 79
    if-eqz v1, :cond_7

    .line 80
    .line 81
    sget-wide v1, Ly0/l;->o:J

    .line 82
    .line 83
    move-wide/from16 v20, v1

    .line 84
    .line 85
    goto :goto_7

    .line 86
    :cond_7
    move-wide/from16 v20, p14

    .line 87
    .line 88
    :goto_7
    and-int/lit16 v1, v0, 0x200

    .line 89
    .line 90
    if-eqz v1, :cond_8

    .line 91
    .line 92
    sget-wide v1, Ly0/l;->R:J

    .line 93
    .line 94
    move-wide/from16 v22, v1

    .line 95
    .line 96
    goto :goto_8

    .line 97
    :cond_8
    move-wide/from16 v22, p16

    .line 98
    .line 99
    :goto_8
    and-int/lit16 v1, v0, 0x400

    .line 100
    .line 101
    if-eqz v1, :cond_9

    .line 102
    .line 103
    sget-wide v1, Ly0/l;->t:J

    .line 104
    .line 105
    move-wide/from16 v24, v1

    .line 106
    .line 107
    goto :goto_9

    .line 108
    :cond_9
    move-wide/from16 v24, p18

    .line 109
    .line 110
    :goto_9
    and-int/lit16 v1, v0, 0x800

    .line 111
    .line 112
    if-eqz v1, :cond_a

    .line 113
    .line 114
    sget-wide v1, Ly0/l;->S:J

    .line 115
    .line 116
    move-wide/from16 v26, v1

    .line 117
    .line 118
    goto :goto_a

    .line 119
    :cond_a
    move-wide/from16 v26, p20

    .line 120
    .line 121
    :goto_a
    and-int/lit16 v1, v0, 0x1000

    .line 122
    .line 123
    if-eqz v1, :cond_b

    .line 124
    .line 125
    sget-wide v1, Ly0/l;->u:J

    .line 126
    .line 127
    move-wide/from16 v28, v1

    .line 128
    .line 129
    goto :goto_b

    .line 130
    :cond_b
    move-wide/from16 v28, p22

    .line 131
    .line 132
    :goto_b
    and-int/lit16 v1, v0, 0x2000

    .line 133
    .line 134
    if-eqz v1, :cond_c

    .line 135
    .line 136
    sget-wide v1, Ly0/l;->a:J

    .line 137
    .line 138
    move-wide/from16 v30, v1

    .line 139
    .line 140
    goto :goto_c

    .line 141
    :cond_c
    move-wide/from16 v30, p24

    .line 142
    .line 143
    :goto_c
    and-int/lit16 v1, v0, 0x4000

    .line 144
    .line 145
    if-eqz v1, :cond_d

    .line 146
    .line 147
    sget-wide v1, Ly0/l;->g:J

    .line 148
    .line 149
    move-wide/from16 v32, v1

    .line 150
    .line 151
    goto :goto_d

    .line 152
    :cond_d
    move-wide/from16 v32, p26

    .line 153
    .line 154
    :goto_d
    sget-wide v34, Ly0/l;->I:J

    .line 155
    .line 156
    const/high16 v1, 0x10000

    .line 157
    .line 158
    and-int/2addr v0, v1

    .line 159
    if-eqz v0, :cond_e

    .line 160
    .line 161
    sget-wide v0, Ly0/l;->r:J

    .line 162
    .line 163
    move-wide/from16 v36, v0

    .line 164
    .line 165
    goto :goto_e

    .line 166
    :cond_e
    move-wide/from16 v36, p28

    .line 167
    .line 168
    :goto_e
    sget-wide v38, Ly0/l;->Q:J

    .line 169
    .line 170
    sget-wide v40, Ly0/l;->s:J

    .line 171
    .line 172
    sget-wide v44, Ly0/l;->f:J

    .line 173
    .line 174
    sget-wide v46, Ly0/l;->d:J

    .line 175
    .line 176
    sget-wide v48, Ly0/l;->b:J

    .line 177
    .line 178
    sget-wide v50, Ly0/l;->h:J

    .line 179
    .line 180
    sget-wide v52, Ly0/l;->c:J

    .line 181
    .line 182
    sget-wide v54, Ly0/l;->i:J

    .line 183
    .line 184
    sget-wide v56, Ly0/l;->x:J

    .line 185
    .line 186
    sget-wide v58, Ly0/l;->y:J

    .line 187
    .line 188
    sget-wide v60, Ly0/l;->D:J

    .line 189
    .line 190
    sget-wide v62, Ly0/l;->J:J

    .line 191
    .line 192
    sget-wide v66, Ly0/l;->K:J

    .line 193
    .line 194
    sget-wide v68, Ly0/l;->L:J

    .line 195
    .line 196
    sget-wide v70, Ly0/l;->M:J

    .line 197
    .line 198
    sget-wide v72, Ly0/l;->N:J

    .line 199
    .line 200
    sget-wide v74, Ly0/l;->O:J

    .line 201
    .line 202
    sget-wide v64, Ly0/l;->P:J

    .line 203
    .line 204
    sget-wide v76, Ly0/l;->B:J

    .line 205
    .line 206
    sget-wide v78, Ly0/l;->C:J

    .line 207
    .line 208
    sget-wide v80, Ly0/l;->l:J

    .line 209
    .line 210
    sget-wide v82, Ly0/l;->m:J

    .line 211
    .line 212
    sget-wide v84, Ly0/l;->G:J

    .line 213
    .line 214
    sget-wide v86, Ly0/l;->H:J

    .line 215
    .line 216
    sget-wide v88, Ly0/l;->p:J

    .line 217
    .line 218
    sget-wide v90, Ly0/l;->q:J

    .line 219
    .line 220
    sget-wide v92, Ly0/l;->T:J

    .line 221
    .line 222
    sget-wide v94, Ly0/l;->U:J

    .line 223
    .line 224
    sget-wide v96, Ly0/l;->v:J

    .line 225
    .line 226
    sget-wide v98, Ly0/l;->w:J

    .line 227
    .line 228
    new-instance v3, Lw0/o0;

    .line 229
    .line 230
    move-wide/from16 v42, v4

    .line 231
    .line 232
    invoke-direct/range {v3 .. v99}, Lw0/o0;-><init>(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)V

    .line 233
    .line 234
    .line 235
    return-object v3
.end method
