.class public final Lw0/F0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:J

.field public final b:J

.field public final c:J

.field public final d:J

.field public final e:J

.field public final f:J

.field public final g:J

.field public final h:J

.field public final i:J

.field public final j:J

.field public final k:J

.field public final l:J

.field public final m:J

.field public final n:J

.field public final o:J

.field public final p:J

.field public final q:J

.field public final r:J

.field public final s:J

.field public final t:J

.field public final u:J

.field public final v:J

.field public final w:J

.field public final x:J

.field public final y:Lw0/u5;


# direct methods
.method public constructor <init>(JJJJJJJJJJJJJJJJJJJJJJJJLw0/u5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p1, p0, Lw0/F0;->a:J

    .line 3
    iput-wide p3, p0, Lw0/F0;->b:J

    .line 4
    iput-wide p5, p0, Lw0/F0;->c:J

    .line 5
    iput-wide p7, p0, Lw0/F0;->d:J

    .line 6
    iput-wide p9, p0, Lw0/F0;->e:J

    .line 7
    iput-wide p11, p0, Lw0/F0;->f:J

    .line 8
    iput-wide p13, p0, Lw0/F0;->g:J

    move-wide p1, p15

    .line 9
    iput-wide p1, p0, Lw0/F0;->h:J

    move-wide/from16 p1, p17

    .line 10
    iput-wide p1, p0, Lw0/F0;->i:J

    move-wide/from16 p1, p19

    .line 11
    iput-wide p1, p0, Lw0/F0;->j:J

    move-wide/from16 p1, p21

    .line 12
    iput-wide p1, p0, Lw0/F0;->k:J

    move-wide/from16 p1, p23

    .line 13
    iput-wide p1, p0, Lw0/F0;->l:J

    move-wide/from16 p1, p25

    .line 14
    iput-wide p1, p0, Lw0/F0;->m:J

    move-wide/from16 p1, p27

    .line 15
    iput-wide p1, p0, Lw0/F0;->n:J

    move-wide/from16 p1, p29

    .line 16
    iput-wide p1, p0, Lw0/F0;->o:J

    move-wide/from16 p1, p31

    .line 17
    iput-wide p1, p0, Lw0/F0;->p:J

    move-wide/from16 p1, p33

    .line 18
    iput-wide p1, p0, Lw0/F0;->q:J

    move-wide/from16 p1, p35

    .line 19
    iput-wide p1, p0, Lw0/F0;->r:J

    move-wide/from16 p1, p37

    .line 20
    iput-wide p1, p0, Lw0/F0;->s:J

    move-wide/from16 p1, p39

    .line 21
    iput-wide p1, p0, Lw0/F0;->t:J

    move-wide/from16 p1, p41

    .line 22
    iput-wide p1, p0, Lw0/F0;->u:J

    move-wide/from16 p1, p43

    .line 23
    iput-wide p1, p0, Lw0/F0;->v:J

    move-wide/from16 p1, p45

    .line 24
    iput-wide p1, p0, Lw0/F0;->w:J

    move-wide/from16 p1, p47

    .line 25
    iput-wide p1, p0, Lw0/F0;->x:J

    move-object/from16 p1, p49

    .line 26
    iput-object p1, p0, Lw0/F0;->y:Lw0/u5;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    instance-of v0, p1, Lw0/F0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Lw0/F0;

    .line 8
    .line 9
    iget-wide v2, p1, Lw0/F0;->a:J

    .line 10
    .line 11
    iget-wide v4, p0, Lw0/F0;->a:J

    .line 12
    .line 13
    invoke-static {v4, v5, v2, v3}, LV0/y;->c(JJ)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    return v1

    .line 20
    :cond_1
    iget-wide v2, p0, Lw0/F0;->b:J

    .line 21
    .line 22
    iget-wide v4, p1, Lw0/F0;->b:J

    .line 23
    .line 24
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_2

    .line 29
    .line 30
    return v1

    .line 31
    :cond_2
    iget-wide v2, p0, Lw0/F0;->c:J

    .line 32
    .line 33
    iget-wide v4, p1, Lw0/F0;->c:J

    .line 34
    .line 35
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_3

    .line 40
    .line 41
    return v1

    .line 42
    :cond_3
    iget-wide v2, p0, Lw0/F0;->d:J

    .line 43
    .line 44
    iget-wide v4, p1, Lw0/F0;->d:J

    .line 45
    .line 46
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_4

    .line 51
    .line 52
    return v1

    .line 53
    :cond_4
    iget-wide v2, p0, Lw0/F0;->e:J

    .line 54
    .line 55
    iget-wide v4, p1, Lw0/F0;->e:J

    .line 56
    .line 57
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_5

    .line 62
    .line 63
    return v1

    .line 64
    :cond_5
    iget-wide v2, p0, Lw0/F0;->g:J

    .line 65
    .line 66
    iget-wide v4, p1, Lw0/F0;->g:J

    .line 67
    .line 68
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_6

    .line 73
    .line 74
    return v1

    .line 75
    :cond_6
    iget-wide v2, p0, Lw0/F0;->h:J

    .line 76
    .line 77
    iget-wide v4, p1, Lw0/F0;->h:J

    .line 78
    .line 79
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-nez v0, :cond_7

    .line 84
    .line 85
    return v1

    .line 86
    :cond_7
    iget-wide v2, p0, Lw0/F0;->i:J

    .line 87
    .line 88
    iget-wide v4, p1, Lw0/F0;->i:J

    .line 89
    .line 90
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-nez v0, :cond_8

    .line 95
    .line 96
    return v1

    .line 97
    :cond_8
    iget-wide v2, p0, Lw0/F0;->j:J

    .line 98
    .line 99
    iget-wide v4, p1, Lw0/F0;->j:J

    .line 100
    .line 101
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_9

    .line 106
    .line 107
    return v1

    .line 108
    :cond_9
    iget-wide v2, p0, Lw0/F0;->k:J

    .line 109
    .line 110
    iget-wide v4, p1, Lw0/F0;->k:J

    .line 111
    .line 112
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-nez v0, :cond_a

    .line 117
    .line 118
    return v1

    .line 119
    :cond_a
    iget-wide v2, p0, Lw0/F0;->l:J

    .line 120
    .line 121
    iget-wide v4, p1, Lw0/F0;->l:J

    .line 122
    .line 123
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-nez v0, :cond_b

    .line 128
    .line 129
    return v1

    .line 130
    :cond_b
    iget-wide v2, p0, Lw0/F0;->m:J

    .line 131
    .line 132
    iget-wide v4, p1, Lw0/F0;->m:J

    .line 133
    .line 134
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-nez v0, :cond_c

    .line 139
    .line 140
    return v1

    .line 141
    :cond_c
    iget-wide v2, p0, Lw0/F0;->n:J

    .line 142
    .line 143
    iget-wide v4, p1, Lw0/F0;->n:J

    .line 144
    .line 145
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    if-nez v0, :cond_d

    .line 150
    .line 151
    return v1

    .line 152
    :cond_d
    iget-wide v2, p0, Lw0/F0;->o:J

    .line 153
    .line 154
    iget-wide v4, p1, Lw0/F0;->o:J

    .line 155
    .line 156
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-nez v0, :cond_e

    .line 161
    .line 162
    return v1

    .line 163
    :cond_e
    iget-wide v2, p0, Lw0/F0;->p:J

    .line 164
    .line 165
    iget-wide v4, p1, Lw0/F0;->p:J

    .line 166
    .line 167
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-nez v0, :cond_f

    .line 172
    .line 173
    return v1

    .line 174
    :cond_f
    iget-wide v2, p0, Lw0/F0;->q:J

    .line 175
    .line 176
    iget-wide v4, p1, Lw0/F0;->q:J

    .line 177
    .line 178
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    if-nez v0, :cond_10

    .line 183
    .line 184
    return v1

    .line 185
    :cond_10
    iget-wide v2, p0, Lw0/F0;->r:J

    .line 186
    .line 187
    iget-wide v4, p1, Lw0/F0;->r:J

    .line 188
    .line 189
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-nez v0, :cond_11

    .line 194
    .line 195
    return v1

    .line 196
    :cond_11
    iget-wide v2, p0, Lw0/F0;->s:J

    .line 197
    .line 198
    iget-wide v4, p1, Lw0/F0;->s:J

    .line 199
    .line 200
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    if-nez v0, :cond_12

    .line 205
    .line 206
    return v1

    .line 207
    :cond_12
    iget-wide v2, p0, Lw0/F0;->t:J

    .line 208
    .line 209
    iget-wide v4, p1, Lw0/F0;->t:J

    .line 210
    .line 211
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-nez v0, :cond_13

    .line 216
    .line 217
    return v1

    .line 218
    :cond_13
    iget-wide v2, p0, Lw0/F0;->u:J

    .line 219
    .line 220
    iget-wide v4, p1, Lw0/F0;->u:J

    .line 221
    .line 222
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    if-nez v0, :cond_14

    .line 227
    .line 228
    return v1

    .line 229
    :cond_14
    iget-wide v2, p0, Lw0/F0;->v:J

    .line 230
    .line 231
    iget-wide v4, p1, Lw0/F0;->v:J

    .line 232
    .line 233
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    if-nez v0, :cond_15

    .line 238
    .line 239
    return v1

    .line 240
    :cond_15
    iget-wide v2, p0, Lw0/F0;->w:J

    .line 241
    .line 242
    iget-wide p0, p1, Lw0/F0;->w:J

    .line 243
    .line 244
    invoke-static {v2, v3, p0, p1}, LV0/y;->c(JJ)Z

    .line 245
    .line 246
    .line 247
    move-result p0

    .line 248
    if-nez p0, :cond_16

    .line 249
    .line 250
    return v1

    .line 251
    :cond_16
    const/4 p0, 0x1

    .line 252
    return p0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    sget v0, LV0/y;->j:I

    .line 2
    .line 3
    iget-wide v0, p0, Lw0/F0;->a:J

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x1f

    .line 10
    .line 11
    mul-int/2addr v0, v1

    .line 12
    iget-wide v2, p0, Lw0/F0;->b:J

    .line 13
    .line 14
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-wide v2, p0, Lw0/F0;->c:J

    .line 19
    .line 20
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget-wide v2, p0, Lw0/F0;->d:J

    .line 25
    .line 26
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iget-wide v2, p0, Lw0/F0;->e:J

    .line 31
    .line 32
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    iget-wide v2, p0, Lw0/F0;->g:J

    .line 37
    .line 38
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    iget-wide v2, p0, Lw0/F0;->h:J

    .line 43
    .line 44
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    iget-wide v2, p0, Lw0/F0;->i:J

    .line 49
    .line 50
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iget-wide v2, p0, Lw0/F0;->j:J

    .line 55
    .line 56
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    iget-wide v2, p0, Lw0/F0;->k:J

    .line 61
    .line 62
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    iget-wide v2, p0, Lw0/F0;->l:J

    .line 67
    .line 68
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    iget-wide v2, p0, Lw0/F0;->m:J

    .line 73
    .line 74
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    iget-wide v2, p0, Lw0/F0;->n:J

    .line 79
    .line 80
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    iget-wide v2, p0, Lw0/F0;->o:J

    .line 85
    .line 86
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    iget-wide v2, p0, Lw0/F0;->p:J

    .line 91
    .line 92
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    iget-wide v2, p0, Lw0/F0;->q:J

    .line 97
    .line 98
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    iget-wide v2, p0, Lw0/F0;->r:J

    .line 103
    .line 104
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    iget-wide v2, p0, Lw0/F0;->s:J

    .line 109
    .line 110
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    iget-wide v2, p0, Lw0/F0;->t:J

    .line 115
    .line 116
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    iget-wide v2, p0, Lw0/F0;->u:J

    .line 121
    .line 122
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    iget-wide v2, p0, Lw0/F0;->v:J

    .line 127
    .line 128
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    iget-wide v1, p0, Lw0/F0;->w:J

    .line 133
    .line 134
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 135
    .line 136
    .line 137
    move-result p0

    .line 138
    add-int/2addr p0, v0

    .line 139
    return p0
.end method
