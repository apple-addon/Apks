.class public final Lb1/o;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lb1/c;Lb1/k;)V
    .locals 7

    .line 1
    iget-object v0, p1, Lb1/k;->k:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_2

    .line 9
    .line 10
    iget-object v2, p1, Lb1/k;->k:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Lb1/m;

    .line 17
    .line 18
    instance-of v3, v2, Lb1/p;

    .line 19
    .line 20
    const/4 v4, 0x1

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    new-instance v3, Lb1/f;

    .line 24
    .line 25
    invoke-direct {v3}, Lb1/f;-><init>()V

    .line 26
    .line 27
    .line 28
    check-cast v2, Lb1/p;

    .line 29
    .line 30
    iget-object v5, v2, Lb1/p;->b:Ljava/lang/Object;

    .line 31
    .line 32
    iput-object v5, v3, Lb1/f;->d:Ljava/lang/Object;

    .line 33
    .line 34
    iput-boolean v4, v3, Lb1/f;->n:Z

    .line 35
    .line 36
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 37
    .line 38
    .line 39
    iget-object v5, v3, Lb1/f;->s:LV0/k;

    .line 40
    .line 41
    iget v6, v2, Lb1/p;->c:I

    .line 42
    .line 43
    invoke-virtual {v5, v6}, LV0/k;->y(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 50
    .line 51
    .line 52
    iget-object v5, v2, Lb1/p;->d:LV0/v;

    .line 53
    .line 54
    iput-object v5, v3, Lb1/f;->b:LV0/v;

    .line 55
    .line 56
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 57
    .line 58
    .line 59
    iget v5, v2, Lb1/p;->e:F

    .line 60
    .line 61
    iput v5, v3, Lb1/f;->c:F

    .line 62
    .line 63
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 64
    .line 65
    .line 66
    iget-object v5, v2, Lb1/p;->f:LV0/v;

    .line 67
    .line 68
    iput-object v5, v3, Lb1/f;->g:LV0/v;

    .line 69
    .line 70
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 71
    .line 72
    .line 73
    iget v5, v2, Lb1/p;->g:F

    .line 74
    .line 75
    iput v5, v3, Lb1/f;->e:F

    .line 76
    .line 77
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 78
    .line 79
    .line 80
    iget v5, v2, Lb1/p;->h:F

    .line 81
    .line 82
    iput v5, v3, Lb1/f;->f:F

    .line 83
    .line 84
    iput-boolean v4, v3, Lb1/f;->o:Z

    .line 85
    .line 86
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 87
    .line 88
    .line 89
    iget v5, v2, Lb1/p;->j:I

    .line 90
    .line 91
    iput v5, v3, Lb1/f;->h:I

    .line 92
    .line 93
    iput-boolean v4, v3, Lb1/f;->o:Z

    .line 94
    .line 95
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 96
    .line 97
    .line 98
    iget v5, v2, Lb1/p;->k:I

    .line 99
    .line 100
    iput v5, v3, Lb1/f;->i:I

    .line 101
    .line 102
    iput-boolean v4, v3, Lb1/f;->o:Z

    .line 103
    .line 104
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 105
    .line 106
    .line 107
    iget v5, v2, Lb1/p;->l:F

    .line 108
    .line 109
    iput v5, v3, Lb1/f;->j:F

    .line 110
    .line 111
    iput-boolean v4, v3, Lb1/f;->o:Z

    .line 112
    .line 113
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 114
    .line 115
    .line 116
    iget v5, v2, Lb1/p;->x:F

    .line 117
    .line 118
    iput v5, v3, Lb1/f;->k:F

    .line 119
    .line 120
    iput-boolean v4, v3, Lb1/f;->p:Z

    .line 121
    .line 122
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 123
    .line 124
    .line 125
    iget v5, v2, Lb1/p;->y:F

    .line 126
    .line 127
    iput v5, v3, Lb1/f;->l:F

    .line 128
    .line 129
    iput-boolean v4, v3, Lb1/f;->p:Z

    .line 130
    .line 131
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 132
    .line 133
    .line 134
    iget v2, v2, Lb1/p;->H:F

    .line 135
    .line 136
    iput v2, v3, Lb1/f;->m:F

    .line 137
    .line 138
    iput-boolean v4, v3, Lb1/f;->p:Z

    .line 139
    .line 140
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0, v1, v3}, Lb1/c;->e(ILb1/i;)V

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_0
    instance-of v3, v2, Lb1/k;

    .line 148
    .line 149
    if-eqz v3, :cond_1

    .line 150
    .line 151
    new-instance v3, Lb1/c;

    .line 152
    .line 153
    invoke-direct {v3}, Lb1/c;-><init>()V

    .line 154
    .line 155
    .line 156
    check-cast v2, Lb1/k;

    .line 157
    .line 158
    iget-object v5, v2, Lb1/k;->a:Ljava/lang/String;

    .line 159
    .line 160
    iput-object v5, v3, Lb1/c;->k:Ljava/lang/String;

    .line 161
    .line 162
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 163
    .line 164
    .line 165
    iget v5, v2, Lb1/k;->b:F

    .line 166
    .line 167
    iput v5, v3, Lb1/c;->l:F

    .line 168
    .line 169
    iput-boolean v4, v3, Lb1/c;->s:Z

    .line 170
    .line 171
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 172
    .line 173
    .line 174
    iget v5, v2, Lb1/k;->e:F

    .line 175
    .line 176
    iput v5, v3, Lb1/c;->o:F

    .line 177
    .line 178
    iput-boolean v4, v3, Lb1/c;->s:Z

    .line 179
    .line 180
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 181
    .line 182
    .line 183
    iget v5, v2, Lb1/k;->f:F

    .line 184
    .line 185
    iput v5, v3, Lb1/c;->p:F

    .line 186
    .line 187
    iput-boolean v4, v3, Lb1/c;->s:Z

    .line 188
    .line 189
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 190
    .line 191
    .line 192
    iget v5, v2, Lb1/k;->g:F

    .line 193
    .line 194
    iput v5, v3, Lb1/c;->q:F

    .line 195
    .line 196
    iput-boolean v4, v3, Lb1/c;->s:Z

    .line 197
    .line 198
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 199
    .line 200
    .line 201
    iget v5, v2, Lb1/k;->h:F

    .line 202
    .line 203
    iput v5, v3, Lb1/c;->r:F

    .line 204
    .line 205
    iput-boolean v4, v3, Lb1/c;->s:Z

    .line 206
    .line 207
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 208
    .line 209
    .line 210
    iget v5, v2, Lb1/k;->c:F

    .line 211
    .line 212
    iput v5, v3, Lb1/c;->m:F

    .line 213
    .line 214
    iput-boolean v4, v3, Lb1/c;->s:Z

    .line 215
    .line 216
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 217
    .line 218
    .line 219
    iget v5, v2, Lb1/k;->d:F

    .line 220
    .line 221
    iput v5, v3, Lb1/c;->n:F

    .line 222
    .line 223
    iput-boolean v4, v3, Lb1/c;->s:Z

    .line 224
    .line 225
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 226
    .line 227
    .line 228
    iget-object v5, v2, Lb1/k;->j:Ljava/util/List;

    .line 229
    .line 230
    iput-object v5, v3, Lb1/c;->f:Ljava/util/List;

    .line 231
    .line 232
    iput-boolean v4, v3, Lb1/c;->g:Z

    .line 233
    .line 234
    invoke-virtual {v3}, Lb1/i;->c()V

    .line 235
    .line 236
    .line 237
    invoke-static {v3, v2}, Lb1/o;->a(Lb1/c;Lb1/k;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0, v1, v3}, Lb1/c;->e(ILb1/i;)V

    .line 241
    .line 242
    .line 243
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 244
    .line 245
    goto/16 :goto_0

    .line 246
    .line 247
    :cond_2
    return-void
.end method

.method public static final b(Lb1/d;Lz0/n;)Lb1/n;
    .locals 12

    .line 1
    sget-object v0, Lp1/o0;->h:Lz0/E1;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LO1/c;

    .line 8
    .line 9
    iget v1, p0, Lb1/d;->j:I

    .line 10
    .line 11
    int-to-float v1, v1

    .line 12
    invoke-interface {v0}, LO1/c;->getDensity()F

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    int-to-long v3, v1

    .line 21
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    int-to-long v1, v1

    .line 26
    const/16 v5, 0x20

    .line 27
    .line 28
    shl-long/2addr v3, v5

    .line 29
    const-wide v6, 0xffffffffL

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    and-long/2addr v1, v6

    .line 35
    or-long/2addr v1, v3

    .line 36
    invoke-interface {p1, v1, v2}, Lz0/n;->f(J)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-nez v1, :cond_0

    .line 45
    .line 46
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 47
    .line 48
    if-ne v2, v1, :cond_4

    .line 49
    .line 50
    :cond_0
    new-instance v1, Lb1/c;

    .line 51
    .line 52
    invoke-direct {v1}, Lb1/c;-><init>()V

    .line 53
    .line 54
    .line 55
    iget-object v2, p0, Lb1/d;->f:Lb1/k;

    .line 56
    .line 57
    invoke-static {v1, v2}, Lb1/o;->a(Lb1/c;Lb1/k;)V

    .line 58
    .line 59
    .line 60
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    iget v2, p0, Lb1/d;->b:F

    .line 63
    .line 64
    invoke-interface {v0, v2}, LO1/c;->A1(F)F

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    iget v3, p0, Lb1/d;->c:F

    .line 69
    .line 70
    invoke-interface {v0, v3}, LO1/c;->A1(F)F

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    int-to-long v2, v2

    .line 79
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    int-to-long v8, v0

    .line 84
    shl-long/2addr v2, v5

    .line 85
    and-long/2addr v8, v6

    .line 86
    or-long/2addr v2, v8

    .line 87
    iget v0, p0, Lb1/d;->d:F

    .line 88
    .line 89
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_1

    .line 94
    .line 95
    shr-long v8, v2, v5

    .line 96
    .line 97
    long-to-int v0, v8

    .line 98
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    :cond_1
    iget v4, p0, Lb1/d;->e:F

    .line 103
    .line 104
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 105
    .line 106
    .line 107
    move-result v8

    .line 108
    if-eqz v8, :cond_2

    .line 109
    .line 110
    and-long v8, v2, v6

    .line 111
    .line 112
    long-to-int v4, v8

    .line 113
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    :cond_2
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    int-to-long v8, v0

    .line 122
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    int-to-long v10, v0

    .line 127
    shl-long v4, v8, v5

    .line 128
    .line 129
    and-long/2addr v6, v10

    .line 130
    or-long/2addr v4, v6

    .line 131
    new-instance v0, Lb1/n;

    .line 132
    .line 133
    invoke-direct {v0, v1}, Lb1/n;-><init>(Lb1/c;)V

    .line 134
    .line 135
    .line 136
    const-wide/16 v6, 0x10

    .line 137
    .line 138
    iget-wide v8, p0, Lb1/d;->g:J

    .line 139
    .line 140
    cmp-long v1, v8, v6

    .line 141
    .line 142
    if-eqz v1, :cond_3

    .line 143
    .line 144
    new-instance v1, LV0/r;

    .line 145
    .line 146
    iget v6, p0, Lb1/d;->h:I

    .line 147
    .line 148
    invoke-direct {v1, v8, v9, v6}, LV0/r;-><init>(JI)V

    .line 149
    .line 150
    .line 151
    goto :goto_0

    .line 152
    :cond_3
    const/4 v1, 0x0

    .line 153
    :goto_0
    new-instance v6, LU0/f;

    .line 154
    .line 155
    invoke-direct {v6, v2, v3}, LU0/f;-><init>(J)V

    .line 156
    .line 157
    .line 158
    iget-object v2, v0, Lb1/n;->f:Lz0/C0;

    .line 159
    .line 160
    invoke-virtual {v2, v6}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    iget-boolean v2, p0, Lb1/d;->i:Z

    .line 164
    .line 165
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    iget-object v3, v0, Lb1/n;->g:Lz0/C0;

    .line 170
    .line 171
    invoke-virtual {v3, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    iget-object v2, v0, Lb1/n;->h:Lb1/j;

    .line 175
    .line 176
    iget-object v3, v2, Lb1/j;->g:Lz0/C0;

    .line 177
    .line 178
    invoke-virtual {v3, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    new-instance v1, LU0/f;

    .line 182
    .line 183
    invoke-direct {v1, v4, v5}, LU0/f;-><init>(J)V

    .line 184
    .line 185
    .line 186
    iget-object v3, v2, Lb1/j;->i:Lz0/C0;

    .line 187
    .line 188
    invoke-virtual {v3, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    iget-object p0, p0, Lb1/d;->a:Ljava/lang/String;

    .line 192
    .line 193
    iput-object p0, v2, Lb1/j;->c:Ljava/lang/String;

    .line 194
    .line 195
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    move-object v2, v0

    .line 199
    :cond_4
    check-cast v2, Lb1/n;

    .line 200
    .line 201
    return-object v2
.end method
