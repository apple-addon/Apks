.class public final Lle/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/e;


# instance fields
.field public final a:Lle/e;

.field public final b:I

.field public final c:Lle/a;

.field public final d:J

.field public final e:J


# direct methods
.method public constructor <init>(Lle/e;ILle/a;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lle/F;->a:Lle/e;

    .line 5
    .line 6
    iput p2, p0, Lle/F;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lle/F;->c:Lle/a;

    .line 9
    .line 10
    iput-wide p4, p0, Lle/F;->d:J

    .line 11
    .line 12
    iput-wide p6, p0, Lle/F;->e:J

    .line 13
    .line 14
    return-void
.end method

.method public static a(Lle/y;Lne/b;I)Lne/e;
    .locals 4

    .line 1
    iget-object p1, p1, Lne/b;->Z:Lne/Y;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    move-object p1, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p1, p1, Lne/Y;->d:Lne/e;

    .line 9
    .line 10
    :goto_0
    if-eqz p1, :cond_6

    .line 11
    .line 12
    iget-boolean v1, p1, Lne/e;->b:Z

    .line 13
    .line 14
    if-eqz v1, :cond_6

    .line 15
    .line 16
    iget-object v1, p1, Lne/e;->d:[I

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    if-nez v1, :cond_3

    .line 20
    .line 21
    iget-object v1, p1, Lne/e;->f:[I

    .line 22
    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    goto :goto_3

    .line 26
    :cond_1
    :goto_1
    array-length v3, v1

    .line 27
    if-ge v2, v3, :cond_4

    .line 28
    .line 29
    aget v3, v1, v2

    .line 30
    .line 31
    if-ne v3, p2, :cond_2

    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_3
    :goto_2
    array-length v3, v1

    .line 38
    if-ge v2, v3, :cond_6

    .line 39
    .line 40
    aget v3, v1, v2

    .line 41
    .line 42
    if-ne v3, p2, :cond_5

    .line 43
    .line 44
    :cond_4
    :goto_3
    iget p0, p0, Lle/y;->q:I

    .line 45
    .line 46
    iget p2, p1, Lne/e;->e:I

    .line 47
    .line 48
    if-ge p0, p2, :cond_6

    .line 49
    .line 50
    return-object p1

    .line 51
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_6
    return-object v0
.end method


# virtual methods
.method public final b(LVe/k;)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lle/F;->a:Lle/e;

    .line 4
    .line 5
    invoke-virtual {v1}, Lle/e;->f()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    goto/16 :goto_8

    .line 12
    .line 13
    :cond_0
    invoke-static {}, Lne/n;->a()Lne/n;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object v2, v2, Lne/n;->a:Lne/o;

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    iget-boolean v3, v2, Lne/o;->b:Z

    .line 22
    .line 23
    if-eqz v3, :cond_c

    .line 24
    .line 25
    :cond_1
    iget-object v3, v0, Lle/F;->c:Lle/a;

    .line 26
    .line 27
    iget-object v4, v1, Lle/e;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 28
    .line 29
    invoke-virtual {v4, v3}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Lle/y;

    .line 34
    .line 35
    if-eqz v3, :cond_c

    .line 36
    .line 37
    iget-object v4, v3, Lle/y;->g:Lke/a$f;

    .line 38
    .line 39
    instance-of v5, v4, Lne/b;

    .line 40
    .line 41
    if-eqz v5, :cond_c

    .line 42
    .line 43
    check-cast v4, Lne/b;

    .line 44
    .line 45
    iget-wide v5, v0, Lle/F;->d:J

    .line 46
    .line 47
    const-wide/16 v7, 0x0

    .line 48
    .line 49
    cmp-long v9, v5, v7

    .line 50
    .line 51
    const/4 v10, 0x0

    .line 52
    const/4 v11, 0x1

    .line 53
    if-lez v9, :cond_2

    .line 54
    .line 55
    move v12, v11

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    move v12, v10

    .line 58
    :goto_0
    iget v13, v4, Lne/b;->T:I

    .line 59
    .line 60
    const/16 v14, 0x64

    .line 61
    .line 62
    if-eqz v2, :cond_6

    .line 63
    .line 64
    iget-boolean v15, v2, Lne/o;->c:Z

    .line 65
    .line 66
    and-int/2addr v12, v15

    .line 67
    iget-object v15, v4, Lne/b;->Z:Lne/Y;

    .line 68
    .line 69
    if-eqz v15, :cond_3

    .line 70
    .line 71
    move v15, v11

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    move v15, v10

    .line 74
    :goto_1
    iget v7, v2, Lne/o;->d:I

    .line 75
    .line 76
    iget v8, v2, Lne/o;->a:I

    .line 77
    .line 78
    if-eqz v15, :cond_5

    .line 79
    .line 80
    invoke-virtual {v4}, Lne/b;->b()Z

    .line 81
    .line 82
    .line 83
    move-result v15

    .line 84
    if-nez v15, :cond_5

    .line 85
    .line 86
    iget v2, v0, Lle/F;->b:I

    .line 87
    .line 88
    invoke-static {v3, v4, v2}, Lle/F;->a(Lle/y;Lne/b;I)Lne/e;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    if-eqz v2, :cond_c

    .line 93
    .line 94
    iget-boolean v3, v2, Lne/e;->c:Z

    .line 95
    .line 96
    if-eqz v3, :cond_4

    .line 97
    .line 98
    if-lez v9, :cond_4

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_4
    move v11, v10

    .line 102
    :goto_2
    iget v2, v2, Lne/e;->e:I

    .line 103
    .line 104
    move v12, v11

    .line 105
    goto :goto_3

    .line 106
    :cond_5
    iget v2, v2, Lne/o;->e:I

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_6
    const/16 v7, 0x1388

    .line 110
    .line 111
    move v8, v10

    .line 112
    move v2, v14

    .line 113
    :goto_3
    invoke-virtual/range {p1 .. p1}, LVe/k;->o()Z

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    const/4 v4, -0x1

    .line 118
    if-eqz v3, :cond_7

    .line 119
    .line 120
    move v15, v10

    .line 121
    goto :goto_5

    .line 122
    :cond_7
    invoke-virtual/range {p1 .. p1}, LVe/k;->m()Z

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    if-eqz v3, :cond_8

    .line 127
    .line 128
    move v10, v4

    .line 129
    move v15, v14

    .line 130
    goto :goto_5

    .line 131
    :cond_8
    invoke-virtual/range {p1 .. p1}, LVe/k;->j()Ljava/lang/Exception;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    instance-of v9, v3, Lke/b;

    .line 136
    .line 137
    if-eqz v9, :cond_a

    .line 138
    .line 139
    check-cast v3, Lke/b;

    .line 140
    .line 141
    iget-object v3, v3, Lke/b;->a:Lcom/google/android/gms/common/api/Status;

    .line 142
    .line 143
    iget v10, v3, Lcom/google/android/gms/common/api/Status;->a:I

    .line 144
    .line 145
    iget-object v3, v3, Lcom/google/android/gms/common/api/Status;->d:Lje/b;

    .line 146
    .line 147
    if-nez v3, :cond_9

    .line 148
    .line 149
    :goto_4
    move v15, v10

    .line 150
    move v10, v4

    .line 151
    goto :goto_5

    .line 152
    :cond_9
    iget v3, v3, Lje/b;->b:I

    .line 153
    .line 154
    move v15, v10

    .line 155
    move v10, v3

    .line 156
    goto :goto_5

    .line 157
    :cond_a
    const/16 v10, 0x65

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :goto_5
    if-eqz v12, :cond_b

    .line 161
    .line 162
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 163
    .line 164
    .line 165
    move-result-wide v3

    .line 166
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 167
    .line 168
    .line 169
    move-result-wide v11

    .line 170
    move v9, v2

    .line 171
    move-wide/from16 v16, v3

    .line 172
    .line 173
    iget-wide v2, v0, Lle/F;->e:J

    .line 174
    .line 175
    sub-long/2addr v11, v2

    .line 176
    long-to-int v4, v11

    .line 177
    move-wide/from16 v19, v16

    .line 178
    .line 179
    move-wide/from16 v17, v5

    .line 180
    .line 181
    :goto_6
    move/from16 v24, v4

    .line 182
    .line 183
    move/from16 v23, v13

    .line 184
    .line 185
    goto :goto_7

    .line 186
    :cond_b
    move v9, v2

    .line 187
    const-wide/16 v17, 0x0

    .line 188
    .line 189
    const-wide/16 v19, 0x0

    .line 190
    .line 191
    goto :goto_6

    .line 192
    :goto_7
    new-instance v13, Lne/k;

    .line 193
    .line 194
    const/16 v22, 0x0

    .line 195
    .line 196
    iget v14, v0, Lle/F;->b:I

    .line 197
    .line 198
    const/16 v21, 0x0

    .line 199
    .line 200
    move/from16 v16, v10

    .line 201
    .line 202
    invoke-direct/range {v13 .. v24}, Lne/k;-><init>(IIIJJLjava/lang/String;Ljava/lang/String;II)V

    .line 203
    .line 204
    .line 205
    move-object/from16 v19, v13

    .line 206
    .line 207
    int-to-long v2, v7

    .line 208
    new-instance v18, Lle/G;

    .line 209
    .line 210
    move-wide/from16 v21, v2

    .line 211
    .line 212
    move/from16 v20, v8

    .line 213
    .line 214
    move/from16 v23, v9

    .line 215
    .line 216
    invoke-direct/range {v18 .. v23}, Lle/G;-><init>(Lne/k;IJI)V

    .line 217
    .line 218
    .line 219
    move-object/from16 v0, v18

    .line 220
    .line 221
    iget-object v1, v1, Lle/e;->H:LGe/f;

    .line 222
    .line 223
    const/16 v2, 0x12

    .line 224
    .line 225
    invoke-virtual {v1, v2, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 230
    .line 231
    .line 232
    :cond_c
    :goto_8
    return-void
.end method
