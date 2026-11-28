.class public final Lc2/a;
.super Lc2/j;
.source "MusicApp"


# instance fields
.field public A0:Z

.field public x0:I

.field public y0:Z

.field public z0:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lc2/j;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lc2/a;->x0:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, p0, Lc2/a;->y0:Z

    .line 9
    .line 10
    iput v0, p0, Lc2/a;->z0:I

    .line 11
    .line 12
    iput-boolean v0, p0, Lc2/a;->A0:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final F()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lc2/a;->A0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final G()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lc2/a;->A0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final a0()Z
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    move v3, v0

    .line 4
    move v2, v1

    .line 5
    :goto_0
    iget v4, p0, Lc2/j;->w0:I

    .line 6
    .line 7
    const/4 v5, 0x3

    .line 8
    const/4 v6, 0x2

    .line 9
    if-ge v2, v4, :cond_5

    .line 10
    .line 11
    iget-object v4, p0, Lc2/j;->v0:[Lc2/e;

    .line 12
    .line 13
    aget-object v4, v4, v2

    .line 14
    .line 15
    iget-boolean v7, p0, Lc2/a;->y0:Z

    .line 16
    .line 17
    if-nez v7, :cond_0

    .line 18
    .line 19
    invoke-virtual {v4}, Lc2/e;->g()Z

    .line 20
    .line 21
    .line 22
    move-result v7

    .line 23
    if-nez v7, :cond_0

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_0
    iget v7, p0, Lc2/a;->x0:I

    .line 27
    .line 28
    if-eqz v7, :cond_1

    .line 29
    .line 30
    if-ne v7, v0, :cond_2

    .line 31
    .line 32
    :cond_1
    invoke-virtual {v4}, Lc2/e;->F()Z

    .line 33
    .line 34
    .line 35
    move-result v7

    .line 36
    if-nez v7, :cond_2

    .line 37
    .line 38
    :goto_1
    move v3, v1

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    iget v7, p0, Lc2/a;->x0:I

    .line 41
    .line 42
    if-eq v7, v6, :cond_3

    .line 43
    .line 44
    if-ne v7, v5, :cond_4

    .line 45
    .line 46
    :cond_3
    invoke-virtual {v4}, Lc2/e;->G()Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-nez v4, :cond_4

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_4
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_5
    if-eqz v3, :cond_13

    .line 57
    .line 58
    if-lez v4, :cond_13

    .line 59
    .line 60
    move v2, v1

    .line 61
    move v3, v2

    .line 62
    :goto_3
    iget v4, p0, Lc2/j;->w0:I

    .line 63
    .line 64
    if-ge v1, v4, :cond_10

    .line 65
    .line 66
    iget-object v4, p0, Lc2/j;->v0:[Lc2/e;

    .line 67
    .line 68
    aget-object v4, v4, v1

    .line 69
    .line 70
    iget-boolean v7, p0, Lc2/a;->y0:Z

    .line 71
    .line 72
    if-nez v7, :cond_6

    .line 73
    .line 74
    invoke-virtual {v4}, Lc2/e;->g()Z

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    if-nez v7, :cond_6

    .line 79
    .line 80
    goto/16 :goto_5

    .line 81
    .line 82
    :cond_6
    if-nez v3, :cond_b

    .line 83
    .line 84
    iget v3, p0, Lc2/a;->x0:I

    .line 85
    .line 86
    if-nez v3, :cond_7

    .line 87
    .line 88
    sget-object v2, Lc2/d$a;->LEFT:Lc2/d$a;

    .line 89
    .line 90
    invoke-virtual {v4, v2}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v2}, Lc2/d;->d()I

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    goto :goto_4

    .line 99
    :cond_7
    if-ne v3, v0, :cond_8

    .line 100
    .line 101
    sget-object v2, Lc2/d$a;->RIGHT:Lc2/d$a;

    .line 102
    .line 103
    invoke-virtual {v4, v2}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v2}, Lc2/d;->d()I

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    goto :goto_4

    .line 112
    :cond_8
    if-ne v3, v6, :cond_9

    .line 113
    .line 114
    sget-object v2, Lc2/d$a;->TOP:Lc2/d$a;

    .line 115
    .line 116
    invoke-virtual {v4, v2}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v2}, Lc2/d;->d()I

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    goto :goto_4

    .line 125
    :cond_9
    if-ne v3, v5, :cond_a

    .line 126
    .line 127
    sget-object v2, Lc2/d$a;->BOTTOM:Lc2/d$a;

    .line 128
    .line 129
    invoke-virtual {v4, v2}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    invoke-virtual {v2}, Lc2/d;->d()I

    .line 134
    .line 135
    .line 136
    move-result v2

    .line 137
    :cond_a
    :goto_4
    move v3, v0

    .line 138
    :cond_b
    iget v7, p0, Lc2/a;->x0:I

    .line 139
    .line 140
    if-nez v7, :cond_c

    .line 141
    .line 142
    sget-object v7, Lc2/d$a;->LEFT:Lc2/d$a;

    .line 143
    .line 144
    invoke-virtual {v4, v7}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    invoke-virtual {v4}, Lc2/d;->d()I

    .line 149
    .line 150
    .line 151
    move-result v4

    .line 152
    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    goto :goto_5

    .line 157
    :cond_c
    if-ne v7, v0, :cond_d

    .line 158
    .line 159
    sget-object v7, Lc2/d$a;->RIGHT:Lc2/d$a;

    .line 160
    .line 161
    invoke-virtual {v4, v7}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    invoke-virtual {v4}, Lc2/d;->d()I

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    goto :goto_5

    .line 174
    :cond_d
    if-ne v7, v6, :cond_e

    .line 175
    .line 176
    sget-object v7, Lc2/d$a;->TOP:Lc2/d$a;

    .line 177
    .line 178
    invoke-virtual {v4, v7}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    invoke-virtual {v4}, Lc2/d;->d()I

    .line 183
    .line 184
    .line 185
    move-result v4

    .line 186
    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    goto :goto_5

    .line 191
    :cond_e
    if-ne v7, v5, :cond_f

    .line 192
    .line 193
    sget-object v7, Lc2/d$a;->BOTTOM:Lc2/d$a;

    .line 194
    .line 195
    invoke-virtual {v4, v7}, Lc2/e;->n(Lc2/d$a;)Lc2/d;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    invoke-virtual {v4}, Lc2/d;->d()I

    .line 200
    .line 201
    .line 202
    move-result v4

    .line 203
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 204
    .line 205
    .line 206
    move-result v2

    .line 207
    :cond_f
    :goto_5
    add-int/lit8 v1, v1, 0x1

    .line 208
    .line 209
    goto/16 :goto_3

    .line 210
    .line 211
    :cond_10
    iget v1, p0, Lc2/a;->z0:I

    .line 212
    .line 213
    add-int/2addr v2, v1

    .line 214
    iget v1, p0, Lc2/a;->x0:I

    .line 215
    .line 216
    if-eqz v1, :cond_12

    .line 217
    .line 218
    if-ne v1, v0, :cond_11

    .line 219
    .line 220
    goto :goto_6

    .line 221
    :cond_11
    invoke-virtual {p0, v2, v2}, Lc2/e;->Q(II)V

    .line 222
    .line 223
    .line 224
    goto :goto_7

    .line 225
    :cond_12
    :goto_6
    invoke-virtual {p0, v2, v2}, Lc2/e;->P(II)V

    .line 226
    .line 227
    .line 228
    :goto_7
    iput-boolean v0, p0, Lc2/a;->A0:Z

    .line 229
    .line 230
    return v0

    .line 231
    :cond_13
    return v1
.end method

.method public final b0()I
    .locals 2

    .line 1
    iget p0, p0, Lc2/a;->x0:I

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p0, v0, :cond_1

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq p0, v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq p0, v1, :cond_0

    .line 13
    .line 14
    const/4 p0, -0x1

    .line 15
    return p0

    .line 16
    :cond_0
    return v0

    .line 17
    :cond_1
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public final f(LV1/d;Z)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lc2/e;->S:[Lc2/d;

    .line 6
    .line 7
    iget-object v3, v0, Lc2/e;->K:Lc2/d;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    aput-object v3, v2, v4

    .line 11
    .line 12
    iget-object v5, v0, Lc2/e;->L:Lc2/d;

    .line 13
    .line 14
    const/4 v6, 0x2

    .line 15
    aput-object v5, v2, v6

    .line 16
    .line 17
    iget-object v7, v0, Lc2/e;->M:Lc2/d;

    .line 18
    .line 19
    const/4 v8, 0x1

    .line 20
    aput-object v7, v2, v8

    .line 21
    .line 22
    iget-object v9, v0, Lc2/e;->N:Lc2/d;

    .line 23
    .line 24
    const/4 v10, 0x3

    .line 25
    aput-object v9, v2, v10

    .line 26
    .line 27
    move v11, v4

    .line 28
    :goto_0
    array-length v12, v2

    .line 29
    if-ge v11, v12, :cond_0

    .line 30
    .line 31
    aget-object v12, v2, v11

    .line 32
    .line 33
    invoke-virtual {v1, v12}, LV1/d;->k(Ljava/lang/Object;)LV1/g;

    .line 34
    .line 35
    .line 36
    move-result-object v13

    .line 37
    iput-object v13, v12, Lc2/d;->i:LV1/g;

    .line 38
    .line 39
    add-int/lit8 v11, v11, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget v11, v0, Lc2/a;->x0:I

    .line 43
    .line 44
    if-ltz v11, :cond_1d

    .line 45
    .line 46
    const/4 v12, 0x4

    .line 47
    if-ge v11, v12, :cond_1d

    .line 48
    .line 49
    aget-object v2, v2, v11

    .line 50
    .line 51
    iget-boolean v11, v0, Lc2/a;->A0:Z

    .line 52
    .line 53
    if-nez v11, :cond_1

    .line 54
    .line 55
    invoke-virtual {v0}, Lc2/a;->a0()Z

    .line 56
    .line 57
    .line 58
    :cond_1
    iget-boolean v11, v0, Lc2/a;->A0:Z

    .line 59
    .line 60
    if-eqz v11, :cond_5

    .line 61
    .line 62
    iput-boolean v4, v0, Lc2/a;->A0:Z

    .line 63
    .line 64
    iget v2, v0, Lc2/a;->x0:I

    .line 65
    .line 66
    if-eqz v2, :cond_4

    .line 67
    .line 68
    if-ne v2, v8, :cond_2

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    if-eq v2, v6, :cond_3

    .line 72
    .line 73
    if-ne v2, v10, :cond_1d

    .line 74
    .line 75
    :cond_3
    iget-object v2, v5, Lc2/d;->i:LV1/g;

    .line 76
    .line 77
    iget v3, v0, Lc2/e;->c0:I

    .line 78
    .line 79
    invoke-virtual {v1, v2, v3}, LV1/d;->d(LV1/g;I)V

    .line 80
    .line 81
    .line 82
    iget-object v2, v9, Lc2/d;->i:LV1/g;

    .line 83
    .line 84
    iget v0, v0, Lc2/e;->c0:I

    .line 85
    .line 86
    invoke-virtual {v1, v2, v0}, LV1/d;->d(LV1/g;I)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_4
    :goto_1
    iget-object v2, v3, Lc2/d;->i:LV1/g;

    .line 91
    .line 92
    iget v3, v0, Lc2/e;->b0:I

    .line 93
    .line 94
    invoke-virtual {v1, v2, v3}, LV1/d;->d(LV1/g;I)V

    .line 95
    .line 96
    .line 97
    iget-object v2, v7, Lc2/d;->i:LV1/g;

    .line 98
    .line 99
    iget v0, v0, Lc2/e;->b0:I

    .line 100
    .line 101
    invoke-virtual {v1, v2, v0}, LV1/d;->d(LV1/g;I)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_5
    move v11, v4

    .line 106
    :goto_2
    iget v13, v0, Lc2/j;->w0:I

    .line 107
    .line 108
    if-ge v11, v13, :cond_b

    .line 109
    .line 110
    iget-object v13, v0, Lc2/j;->v0:[Lc2/e;

    .line 111
    .line 112
    aget-object v13, v13, v11

    .line 113
    .line 114
    iget-boolean v14, v0, Lc2/a;->y0:Z

    .line 115
    .line 116
    if-nez v14, :cond_6

    .line 117
    .line 118
    invoke-virtual {v13}, Lc2/e;->g()Z

    .line 119
    .line 120
    .line 121
    move-result v14

    .line 122
    if-nez v14, :cond_6

    .line 123
    .line 124
    goto :goto_4

    .line 125
    :cond_6
    iget v14, v0, Lc2/a;->x0:I

    .line 126
    .line 127
    if-eqz v14, :cond_7

    .line 128
    .line 129
    if-ne v14, v8, :cond_8

    .line 130
    .line 131
    :cond_7
    iget-object v15, v13, Lc2/e;->V:[Lc2/e$b;

    .line 132
    .line 133
    aget-object v15, v15, v4

    .line 134
    .line 135
    sget-object v12, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 136
    .line 137
    if-ne v15, v12, :cond_8

    .line 138
    .line 139
    iget-object v12, v13, Lc2/e;->K:Lc2/d;

    .line 140
    .line 141
    iget-object v12, v12, Lc2/d;->f:Lc2/d;

    .line 142
    .line 143
    if-eqz v12, :cond_8

    .line 144
    .line 145
    iget-object v12, v13, Lc2/e;->M:Lc2/d;

    .line 146
    .line 147
    iget-object v12, v12, Lc2/d;->f:Lc2/d;

    .line 148
    .line 149
    if-eqz v12, :cond_8

    .line 150
    .line 151
    :goto_3
    move v11, v8

    .line 152
    goto :goto_5

    .line 153
    :cond_8
    if-eq v14, v6, :cond_9

    .line 154
    .line 155
    if-ne v14, v10, :cond_a

    .line 156
    .line 157
    :cond_9
    iget-object v12, v13, Lc2/e;->V:[Lc2/e$b;

    .line 158
    .line 159
    aget-object v12, v12, v8

    .line 160
    .line 161
    sget-object v14, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 162
    .line 163
    if-ne v12, v14, :cond_a

    .line 164
    .line 165
    iget-object v12, v13, Lc2/e;->L:Lc2/d;

    .line 166
    .line 167
    iget-object v12, v12, Lc2/d;->f:Lc2/d;

    .line 168
    .line 169
    if-eqz v12, :cond_a

    .line 170
    .line 171
    iget-object v12, v13, Lc2/e;->N:Lc2/d;

    .line 172
    .line 173
    iget-object v12, v12, Lc2/d;->f:Lc2/d;

    .line 174
    .line 175
    if-eqz v12, :cond_a

    .line 176
    .line 177
    goto :goto_3

    .line 178
    :cond_a
    :goto_4
    add-int/lit8 v11, v11, 0x1

    .line 179
    .line 180
    const/4 v12, 0x4

    .line 181
    goto :goto_2

    .line 182
    :cond_b
    move v11, v4

    .line 183
    :goto_5
    invoke-virtual {v3}, Lc2/d;->g()Z

    .line 184
    .line 185
    .line 186
    move-result v12

    .line 187
    if-nez v12, :cond_d

    .line 188
    .line 189
    invoke-virtual {v7}, Lc2/d;->g()Z

    .line 190
    .line 191
    .line 192
    move-result v12

    .line 193
    if-eqz v12, :cond_c

    .line 194
    .line 195
    goto :goto_6

    .line 196
    :cond_c
    move v12, v4

    .line 197
    goto :goto_7

    .line 198
    :cond_d
    :goto_6
    move v12, v8

    .line 199
    :goto_7
    invoke-virtual {v5}, Lc2/d;->g()Z

    .line 200
    .line 201
    .line 202
    move-result v13

    .line 203
    if-nez v13, :cond_f

    .line 204
    .line 205
    invoke-virtual {v9}, Lc2/d;->g()Z

    .line 206
    .line 207
    .line 208
    move-result v13

    .line 209
    if-eqz v13, :cond_e

    .line 210
    .line 211
    goto :goto_8

    .line 212
    :cond_e
    move v13, v4

    .line 213
    goto :goto_9

    .line 214
    :cond_f
    :goto_8
    move v13, v8

    .line 215
    :goto_9
    if-nez v11, :cond_14

    .line 216
    .line 217
    iget v11, v0, Lc2/a;->x0:I

    .line 218
    .line 219
    if-nez v11, :cond_10

    .line 220
    .line 221
    if-nez v12, :cond_13

    .line 222
    .line 223
    :cond_10
    if-ne v11, v6, :cond_11

    .line 224
    .line 225
    if-nez v13, :cond_13

    .line 226
    .line 227
    :cond_11
    if-ne v11, v8, :cond_12

    .line 228
    .line 229
    if-nez v12, :cond_13

    .line 230
    .line 231
    :cond_12
    if-ne v11, v10, :cond_14

    .line 232
    .line 233
    if-eqz v13, :cond_14

    .line 234
    .line 235
    :cond_13
    const/4 v11, 0x5

    .line 236
    goto :goto_a

    .line 237
    :cond_14
    const/4 v11, 0x4

    .line 238
    :goto_a
    move v12, v4

    .line 239
    :goto_b
    iget v13, v0, Lc2/j;->w0:I

    .line 240
    .line 241
    if-ge v12, v13, :cond_19

    .line 242
    .line 243
    iget-object v13, v0, Lc2/j;->v0:[Lc2/e;

    .line 244
    .line 245
    aget-object v13, v13, v12

    .line 246
    .line 247
    iget-boolean v14, v0, Lc2/a;->y0:Z

    .line 248
    .line 249
    if-nez v14, :cond_15

    .line 250
    .line 251
    invoke-virtual {v13}, Lc2/e;->g()Z

    .line 252
    .line 253
    .line 254
    move-result v14

    .line 255
    if-nez v14, :cond_15

    .line 256
    .line 257
    goto :goto_f

    .line 258
    :cond_15
    iget-object v14, v13, Lc2/e;->S:[Lc2/d;

    .line 259
    .line 260
    iget v15, v0, Lc2/a;->x0:I

    .line 261
    .line 262
    aget-object v14, v14, v15

    .line 263
    .line 264
    invoke-virtual {v1, v14}, LV1/d;->k(Ljava/lang/Object;)LV1/g;

    .line 265
    .line 266
    .line 267
    move-result-object v14

    .line 268
    iget v15, v0, Lc2/a;->x0:I

    .line 269
    .line 270
    iget-object v13, v13, Lc2/e;->S:[Lc2/d;

    .line 271
    .line 272
    aget-object v13, v13, v15

    .line 273
    .line 274
    iput-object v14, v13, Lc2/d;->i:LV1/g;

    .line 275
    .line 276
    iget-object v10, v13, Lc2/d;->f:Lc2/d;

    .line 277
    .line 278
    if-eqz v10, :cond_16

    .line 279
    .line 280
    iget-object v10, v10, Lc2/d;->d:Lc2/e;

    .line 281
    .line 282
    if-ne v10, v0, :cond_16

    .line 283
    .line 284
    iget v10, v13, Lc2/d;->g:I

    .line 285
    .line 286
    goto :goto_c

    .line 287
    :cond_16
    move v10, v4

    .line 288
    :goto_c
    if-eqz v15, :cond_18

    .line 289
    .line 290
    if-ne v15, v6, :cond_17

    .line 291
    .line 292
    goto :goto_d

    .line 293
    :cond_17
    iget-object v13, v2, Lc2/d;->i:LV1/g;

    .line 294
    .line 295
    iget v15, v0, Lc2/a;->z0:I

    .line 296
    .line 297
    add-int/2addr v15, v10

    .line 298
    invoke-virtual {v1}, LV1/d;->l()LV1/b;

    .line 299
    .line 300
    .line 301
    move-result-object v6

    .line 302
    invoke-virtual {v1}, LV1/d;->m()LV1/g;

    .line 303
    .line 304
    .line 305
    move-result-object v8

    .line 306
    iput v4, v8, LV1/g;->d:I

    .line 307
    .line 308
    invoke-virtual {v6, v13, v14, v8, v15}, LV1/b;->c(LV1/g;LV1/g;LV1/g;I)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v1, v6}, LV1/d;->c(LV1/b;)V

    .line 312
    .line 313
    .line 314
    goto :goto_e

    .line 315
    :cond_18
    :goto_d
    iget-object v6, v2, Lc2/d;->i:LV1/g;

    .line 316
    .line 317
    iget v8, v0, Lc2/a;->z0:I

    .line 318
    .line 319
    sub-int/2addr v8, v10

    .line 320
    invoke-virtual {v1}, LV1/d;->l()LV1/b;

    .line 321
    .line 322
    .line 323
    move-result-object v13

    .line 324
    invoke-virtual {v1}, LV1/d;->m()LV1/g;

    .line 325
    .line 326
    .line 327
    move-result-object v15

    .line 328
    iput v4, v15, LV1/g;->d:I

    .line 329
    .line 330
    invoke-virtual {v13, v6, v14, v15, v8}, LV1/b;->d(LV1/g;LV1/g;LV1/g;I)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v1, v13}, LV1/d;->c(LV1/b;)V

    .line 334
    .line 335
    .line 336
    :goto_e
    iget-object v6, v2, Lc2/d;->i:LV1/g;

    .line 337
    .line 338
    iget v8, v0, Lc2/a;->z0:I

    .line 339
    .line 340
    add-int/2addr v8, v10

    .line 341
    invoke-virtual {v1, v6, v14, v8, v11}, LV1/d;->e(LV1/g;LV1/g;II)V

    .line 342
    .line 343
    .line 344
    :goto_f
    add-int/lit8 v12, v12, 0x1

    .line 345
    .line 346
    const/4 v6, 0x2

    .line 347
    const/4 v8, 0x1

    .line 348
    const/4 v10, 0x3

    .line 349
    goto :goto_b

    .line 350
    :cond_19
    iget v2, v0, Lc2/a;->x0:I

    .line 351
    .line 352
    const/16 v6, 0x8

    .line 353
    .line 354
    if-nez v2, :cond_1a

    .line 355
    .line 356
    iget-object v2, v7, Lc2/d;->i:LV1/g;

    .line 357
    .line 358
    iget-object v5, v3, Lc2/d;->i:LV1/g;

    .line 359
    .line 360
    invoke-virtual {v1, v2, v5, v4, v6}, LV1/d;->e(LV1/g;LV1/g;II)V

    .line 361
    .line 362
    .line 363
    iget-object v2, v3, Lc2/d;->i:LV1/g;

    .line 364
    .line 365
    iget-object v5, v0, Lc2/e;->W:Lc2/e;

    .line 366
    .line 367
    iget-object v5, v5, Lc2/e;->M:Lc2/d;

    .line 368
    .line 369
    iget-object v5, v5, Lc2/d;->i:LV1/g;

    .line 370
    .line 371
    const/4 v6, 0x4

    .line 372
    invoke-virtual {v1, v2, v5, v4, v6}, LV1/d;->e(LV1/g;LV1/g;II)V

    .line 373
    .line 374
    .line 375
    iget-object v2, v3, Lc2/d;->i:LV1/g;

    .line 376
    .line 377
    iget-object v0, v0, Lc2/e;->W:Lc2/e;

    .line 378
    .line 379
    iget-object v0, v0, Lc2/e;->K:Lc2/d;

    .line 380
    .line 381
    iget-object v0, v0, Lc2/d;->i:LV1/g;

    .line 382
    .line 383
    invoke-virtual {v1, v2, v0, v4, v4}, LV1/d;->e(LV1/g;LV1/g;II)V

    .line 384
    .line 385
    .line 386
    return-void

    .line 387
    :cond_1a
    const/4 v8, 0x1

    .line 388
    if-ne v2, v8, :cond_1b

    .line 389
    .line 390
    iget-object v2, v3, Lc2/d;->i:LV1/g;

    .line 391
    .line 392
    iget-object v5, v7, Lc2/d;->i:LV1/g;

    .line 393
    .line 394
    invoke-virtual {v1, v2, v5, v4, v6}, LV1/d;->e(LV1/g;LV1/g;II)V

    .line 395
    .line 396
    .line 397
    iget-object v2, v3, Lc2/d;->i:LV1/g;

    .line 398
    .line 399
    iget-object v5, v0, Lc2/e;->W:Lc2/e;

    .line 400
    .line 401
    iget-object v5, v5, Lc2/e;->K:Lc2/d;

    .line 402
    .line 403
    iget-object v5, v5, Lc2/d;->i:LV1/g;

    .line 404
    .line 405
    const/4 v6, 0x4

    .line 406
    invoke-virtual {v1, v2, v5, v4, v6}, LV1/d;->e(LV1/g;LV1/g;II)V

    .line 407
    .line 408
    .line 409
    iget-object v2, v3, Lc2/d;->i:LV1/g;

    .line 410
    .line 411
    iget-object v0, v0, Lc2/e;->W:Lc2/e;

    .line 412
    .line 413
    iget-object v0, v0, Lc2/e;->M:Lc2/d;

    .line 414
    .line 415
    iget-object v0, v0, Lc2/d;->i:LV1/g;

    .line 416
    .line 417
    invoke-virtual {v1, v2, v0, v4, v4}, LV1/d;->e(LV1/g;LV1/g;II)V

    .line 418
    .line 419
    .line 420
    return-void

    .line 421
    :cond_1b
    const/4 v3, 0x2

    .line 422
    if-ne v2, v3, :cond_1c

    .line 423
    .line 424
    iget-object v2, v9, Lc2/d;->i:LV1/g;

    .line 425
    .line 426
    iget-object v3, v5, Lc2/d;->i:LV1/g;

    .line 427
    .line 428
    invoke-virtual {v1, v2, v3, v4, v6}, LV1/d;->e(LV1/g;LV1/g;II)V

    .line 429
    .line 430
    .line 431
    iget-object v2, v5, Lc2/d;->i:LV1/g;

    .line 432
    .line 433
    iget-object v3, v0, Lc2/e;->W:Lc2/e;

    .line 434
    .line 435
    iget-object v3, v3, Lc2/e;->N:Lc2/d;

    .line 436
    .line 437
    iget-object v3, v3, Lc2/d;->i:LV1/g;

    .line 438
    .line 439
    const/4 v6, 0x4

    .line 440
    invoke-virtual {v1, v2, v3, v4, v6}, LV1/d;->e(LV1/g;LV1/g;II)V

    .line 441
    .line 442
    .line 443
    iget-object v2, v5, Lc2/d;->i:LV1/g;

    .line 444
    .line 445
    iget-object v0, v0, Lc2/e;->W:Lc2/e;

    .line 446
    .line 447
    iget-object v0, v0, Lc2/e;->L:Lc2/d;

    .line 448
    .line 449
    iget-object v0, v0, Lc2/d;->i:LV1/g;

    .line 450
    .line 451
    invoke-virtual {v1, v2, v0, v4, v4}, LV1/d;->e(LV1/g;LV1/g;II)V

    .line 452
    .line 453
    .line 454
    return-void

    .line 455
    :cond_1c
    const/4 v3, 0x3

    .line 456
    if-ne v2, v3, :cond_1d

    .line 457
    .line 458
    iget-object v2, v5, Lc2/d;->i:LV1/g;

    .line 459
    .line 460
    iget-object v3, v9, Lc2/d;->i:LV1/g;

    .line 461
    .line 462
    invoke-virtual {v1, v2, v3, v4, v6}, LV1/d;->e(LV1/g;LV1/g;II)V

    .line 463
    .line 464
    .line 465
    iget-object v2, v5, Lc2/d;->i:LV1/g;

    .line 466
    .line 467
    iget-object v3, v0, Lc2/e;->W:Lc2/e;

    .line 468
    .line 469
    iget-object v3, v3, Lc2/e;->L:Lc2/d;

    .line 470
    .line 471
    iget-object v3, v3, Lc2/d;->i:LV1/g;

    .line 472
    .line 473
    const/4 v6, 0x4

    .line 474
    invoke-virtual {v1, v2, v3, v4, v6}, LV1/d;->e(LV1/g;LV1/g;II)V

    .line 475
    .line 476
    .line 477
    iget-object v2, v5, Lc2/d;->i:LV1/g;

    .line 478
    .line 479
    iget-object v0, v0, Lc2/e;->W:Lc2/e;

    .line 480
    .line 481
    iget-object v0, v0, Lc2/e;->N:Lc2/d;

    .line 482
    .line 483
    iget-object v0, v0, Lc2/d;->i:LV1/g;

    .line 484
    .line 485
    invoke-virtual {v1, v2, v0, v4, v4}, LV1/d;->e(LV1/g;LV1/g;II)V

    .line 486
    .line 487
    .line 488
    :cond_1d
    return-void
.end method

.method public final g()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final k(Lc2/e;Ljava/util/HashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc2/e;",
            "Ljava/util/HashMap<",
            "Lc2/e;",
            "Lc2/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lc2/j;->k(Lc2/e;Ljava/util/HashMap;)V

    .line 2
    .line 3
    .line 4
    check-cast p1, Lc2/a;

    .line 5
    .line 6
    iget p2, p1, Lc2/a;->x0:I

    .line 7
    .line 8
    iput p2, p0, Lc2/a;->x0:I

    .line 9
    .line 10
    iget-boolean p2, p1, Lc2/a;->y0:Z

    .line 11
    .line 12
    iput-boolean p2, p0, Lc2/a;->y0:Z

    .line 13
    .line 14
    iget p1, p1, Lc2/a;->z0:I

    .line 15
    .line 16
    iput p1, p0, Lc2/a;->z0:I

    .line 17
    .line 18
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "[Barrier] "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lc2/e;->l0:Ljava/lang/String;

    .line 9
    .line 10
    const-string v2, " {"

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    iget v2, p0, Lc2/j;->w0:I

    .line 18
    .line 19
    if-ge v1, v2, :cond_1

    .line 20
    .line 21
    iget-object v2, p0, Lc2/j;->v0:[Lc2/e;

    .line 22
    .line 23
    aget-object v2, v2, v1

    .line 24
    .line 25
    if-lez v1, :cond_0

    .line 26
    .line 27
    const-string v3, ", "

    .line 28
    .line 29
    invoke-static {v0, v3}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :cond_0
    invoke-static {v0}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v2, v2, Lc2/e;->l0:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    add-int/lit8 v1, v1, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const-string p0, "}"

    .line 50
    .line 51
    invoke-static {v0, p0}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method
